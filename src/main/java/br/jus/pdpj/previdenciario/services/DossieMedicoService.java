package br.jus.pdpj.previdenciario.services;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import javax.validation.constraints.NotNull;

import br.jus.pdpj.previdenciario.repositories.PedidoDossieRepository;
import br.jus.pdpj.previdenciario.utils.HashUtils;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;

import br.jus.pdpj.commons.models.enums.TribunalEnum;
import br.jus.pdpj.commons.utils.NumeroProcessoUtil;
import br.jus.pdpj.previdenciario.client.IDossieMedicoApi;
import br.jus.pdpj.previdenciario.client.input.dossiemedico.RetornoDossieMedicoTO;
import br.jus.pdpj.previdenciario.enums.StatusDossieEnum;
import br.jus.pdpj.previdenciario.enums.TipoDossieEnum;
import br.jus.pdpj.previdenciario.models.EnvelopeResponse;
import br.jus.pdpj.previdenciario.models.entities.PedidoDossie;
import br.jus.pdpj.previdenciario.models.entities.ProtocoloDossie;
import br.jus.pdpj.starter.exceptions.BusinessException;
import feign.FeignException.FeignServerException;

@Service
public class DossieMedicoService extends PedidoDossieService {

	private static final Logger logger = LoggerFactory.getLogger(DossieMedicoService.class);

	@Autowired
	private IDossieMedicoApi api;

	@Value("${pdpj.eventName.prevjud-dossie-medico-v1}")
	private String eventName;
    @Autowired
    private PedidoDossieRepository pedidoDossieRepository;
    @Qualifier("pedidoDossieService")
    @Autowired
    private PedidoDossieService pedidoDossieService;
    @Qualifier("pedidoDossieService")
    @Autowired
    private PedidoDossieService pedidoDossieService;


    @Transactional
	public void process() {

		List<StatusDossieEnum> statusDossies = Stream.of(StatusDossieEnum.values()).filter(
				c -> c.equals(StatusDossieEnum.AGUARDANDO_PROCESSAMENTO) || c.equals(StatusDossieEnum.PROCESSANDO))
				.collect(Collectors.toList());

        List<PedidoDossie> listaDossies = recuperarPedidosDossie(Boolean.TRUE, statusDossies, TipoDossieEnum.MEDICO);

		listaDossies.forEach(pedidoDossie -> {
			try {
                logger.info("JOB para pedidos AGUARDANDO_PROCESSAMENTO ou PROCESSANDO com total de {} ", listaDossies!=null?listaDossies.size():0);
				taferasAgendadasMedico(pedidoDossie);				
			} catch (Exception e) {
                logger.info("Erro no processamento {}", e.getMessage());
				salvarErrorAoRealizarUmPedidoDossie(pedidoDossie, e);
			}
		});		
	}
    @Transactional(propagation = Propagation.REQUIRES_NEW)
	public void taferasAgendadasMedico(@NotNull PedidoDossie pedidoDossie)
			throws BusinessException, JsonMappingException, JsonProcessingException {

        String protocolo = null;
        if(isCreationMoreThanTenDaysOld(pedidoDossie.getProtocoloDossieAtivo().getCreation())){
            logger.info("Protocolo parado a mais de 10 dias, invalidando o registro {}", protocolo);

            protocolo = pedidoDossie.getProtocoloDossieAtivo().getProtocolo();

            String parametro = pedidoDossie.getProtocoloDossieAtivo().getParametro();


           String protocoloDataprev = pedidoDossie.getProtocoloDossieAtivo().getProtocoloDataprev();

            pedidoDossie.getProtocoloDossieAtivo().setActive(false);
            salvar(pedidoDossie, true);

            ProtocoloDossie protocoloDossie = new ProtocoloDossie();
            protocoloDossie.setTipoParametro(parametro);
            protocoloDossie.setTipoDossie(TipoDossieEnum.MEDICO);
            protocoloDossie.setProtocolo(protocolo);
            protocoloDossie.setProtocoloDataprev(protocoloDataprev);
            protocoloDossie.setActive(true);
            protocoloDossie.setParametro(pedidoDossie.getCpf());
            protocoloDossie.setCreation(new Date());
            protocoloDossie.setxPdpjCpfUsuarioOperado(pedidoDossie.getxPdpjCpfUsuarioOperado());
            protocoloDossie.setStatusDossie(StatusDossieEnum.PROCESSAMENTO_COM_FALHA_NA_DATAPREV_ENVIE_UMA_NOVA_REQUISICAO);
            pedidoDossie.addProtocoloDossie(protocoloDossie);

            salvar(pedidoDossie, true);
        }

		try {

			ignoreCertificates();

            String protocoloAtivoDataprev =  pedidoDossie.getProtocoloDossieAtivo().getProtocoloDataprev();
            protocolo = pedidoDossie.getProtocoloDossieAtivo().getProtocolo();

            if (StringUtils.isNotBlank(protocoloAtivoDataprev)) {
                protocolo = pedidoDossie.getProtocoloDossieAtivo().getProtocoloDataprev();
            }

            logger.info("Iniciando consulta do protocolo {} ", protocolo);

			ResponseEntity<RetornoDossieMedicoTO> responseEntity = api.obterConsultaDiferidaPorProtocolo(
					this.getBearerAccessToken(), protocolo);

            if (isRespostaSucesso(responseEntity)) {

                if (StatusDossieEnum.isDossieFinalizado(responseEntity.getBody().getCabecalho().getStatus())) {

                    logger.info("A consulta do protocolo {} retornou {} e será finalizado", protocolo, responseEntity.getBody().getCabecalho().getStatus());

                    adicionarNovoProtocoloAoDossie(pedidoDossie, responseEntity);

                    EnvelopeResponse<RetornoDossieMedicoTO> response = new EnvelopeResponse<RetornoDossieMedicoTO>(
                        responseEntity.getBody(), responseEntity.getStatusCodeValue());

                    String jtr = NumeroProcessoUtil.getJtr(pedidoDossie.getNumeroProcesso());

                    publicarMessagemRabbitMQAtualizaStatusPedido(pedidoDossie, response, TribunalEnum.findByJTR(jtr), eventName);

                    return;

                } else if (StatusDossieEnum.isDossieErroOrFalha(responseEntity.getBody().getCabecalho().getStatus())) {

                    logger.info("A consulta do protocolo {} retornou {}", protocolo, responseEntity.getBody().getCabecalho().getStatus());

                    adicionarNovoProtocoloAoDossie(pedidoDossie, responseEntity);

                } else {
                    logger.info("A consulta do protocolo {} não houve alteração no seu status {} e será mantido para proxima consulta.", protocolo, responseEntity.getBody().getCabecalho().getStatus());
                }

            }

		} catch (FeignServerException e) {
            logger.info("Ocorreu um problema com a consulta do protocolo {}.", protocolo);
			e.printStackTrace();			
		} catch (HttpClientErrorException | HttpServerErrorException e) {
			e.printStackTrace();
			throw new BusinessException(e.getResponseBodyAsString() + " Protocolo[]"+protocolo+" Detail MSG [ " + e.getMessage() + " ]",
					e.getRawStatusCode());
		}
	}

	private void adicionarNovoProtocoloAoDossie(PedidoDossie pedidoDossie,
			ResponseEntity<RetornoDossieMedicoTO> responseEntity) {

        String protocolo = pedidoDossie.getProtocoloDossieAtivo().getProtocolo();

        pedidoDossieService.atualizarStatusAtivo(pedidoDossie.getProtocoloDossieAtivo().getId());
		pedidoDossieService.atualizarStatusAtivo(pedidoDossie.getProtocoloDossieAtivo().getId());

		ProtocoloDossie protocoloDossie = new ProtocoloDossie();
		protocoloDossie.setTipoParametro(responseEntity.getBody().getCabecalho().getTipoParametro());
		protocoloDossie.setTipoDossie(TipoDossieEnum.valueOf(responseEntity.getBody().getCabecalho().getTipoDossie()));
		protocoloDossie.setProtocolo(protocolo);
        protocoloDossie.setProtocoloDataprev(responseEntity.getBody().getCabecalho().getProtocolo());
		protocoloDossie.setActive(true);
		protocoloDossie.setParametro(pedidoDossie.getCpf());
		protocoloDossie.setCreation(new Date());
		protocoloDossie.setxPdpjCpfUsuarioOperado(pedidoDossie.getxPdpjCpfUsuarioOperado());
		protocoloDossie.setStatusDossie(StatusDossieEnum.valueOf(responseEntity.getBody().getCabecalho().getStatus()));
		pedidoDossie.addProtocoloDossie(protocoloDossie);

		salvar(pedidoDossie, true);

	}

}
