package br.jus.pdpj.previdenciario.services;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import javax.validation.constraints.NotNull;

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
import br.jus.pdpj.previdenciario.client.IDossiePrevidenciarioApi;
import br.jus.pdpj.previdenciario.client.input.dossieprevidenciario.RetornoDossiePrevidenciarioTO;
import br.jus.pdpj.previdenciario.enums.StatusDossieEnum;
import br.jus.pdpj.previdenciario.enums.TipoDossieEnum;
import br.jus.pdpj.previdenciario.models.EnvelopeResponse;
import br.jus.pdpj.previdenciario.models.entities.PedidoDossie;
import br.jus.pdpj.previdenciario.models.entities.ProtocoloDossie;
import br.jus.pdpj.starter.exceptions.BusinessException;
import feign.FeignException.FeignServerException;

@Service
public class DossiePrevidenciarioService extends PedidoDossieService {

	private static final Logger logger = LoggerFactory.getLogger(DossiePrevidenciarioService.class);

	@Autowired
	private IDossiePrevidenciarioApi api;

	@Value("${pdpj.eventName.prevjud-dossie-previdenciario-v1}")
	private String eventName;

    @Qualifier("pedidoDossieService")
    @Autowired
    private PedidoDossieService pedidoDossieService;

	@Autowired
	private PayloadRequisicaoService payloadRequisicaoService;

    @Transactional
	public void process() {

		List<StatusDossieEnum> statusDossies = Stream.of(StatusDossieEnum.values()).filter(
				c -> c.equals(StatusDossieEnum.AGUARDANDO_PROCESSAMENTO) || c.equals(StatusDossieEnum.PROCESSANDO))
				.collect(Collectors.toList());

        List<PedidoDossie> listaDossies = recuperarPedidosDossie(Boolean.TRUE, statusDossies, TipoDossieEnum.PREVIDENCIARIO);
        logger.info("JOB para pedidos AGUARDANDO_PROCESSAMENTO ou PROCESSANDO com total de {} ", listaDossies!=null?listaDossies.size():0);

        listaDossies.forEach(pedidoDossie -> {

			try {
				taferasAgendadasPrevidenciario(pedidoDossie);
			} catch (Exception e) {
                logger.info("Erro no processamento {}", e.getMessage());

                salvarErrorAoRealizarUmPedidoDossie(pedidoDossie, e);
			}

		});

	}


   @Transactional(propagation = Propagation.REQUIRES_NEW)
	public void taferasAgendadasPrevidenciario(@NotNull PedidoDossie pedidoDossie)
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
            ResponseEntity<RetornoDossiePrevidenciarioTO> responseEntity;
//            logger.info(" pedidoDossie.getNivelPep() == null - {}", pedidoDossie.getNivelPep() == null);
//            if(pedidoDossie.getNivelPep() == null){
                responseEntity = api
                    .obterConsultaDiferidaPorProtocolo(this.getBearerAccessToken(), protocolo);
//            }else{
//                responseEntity = api
//                    .obterConsultaDiferidaPorProtocolo(this.getBearerAccessToken(), pedidoDossie.getNivelPep(),"PrevJud","DossiePrevidenciario",
//                        pedidoDossie.getxPdpjCpfUsuarioOperado(), pedidoDossie.getRealIp(), protocolo);
//            }


            if (isRespostaSucesso(responseEntity)) {
            	
				salvarPayload(api.obterConsultaDiferidaPorProtocoloString(this.getBearerAccessToken(), protocolo),
						pedidoDossie.getProtocoloDossieAtivo());

                // realiza a publicação da msg
                if (StatusDossieEnum.isDossieFinalizado(responseEntity.getBody().getCabecalho().getStatus())) {

                    logger.info("A consulta do protocolo {} retornou {} e será finalizado", protocolo, responseEntity.getBody().getCabecalho().getStatus());

                    adicionarNovoProtocoloAoDossieTarefas(pedidoDossie, responseEntity);

                    EnvelopeResponse<RetornoDossiePrevidenciarioTO> response = new EnvelopeResponse<RetornoDossiePrevidenciarioTO>(
                        responseEntity.getBody(), responseEntity.getStatusCodeValue());

                    String jtr = NumeroProcessoUtil.getJtr(pedidoDossie.getNumeroProcesso());

                    publicarMessagemRabbitMQAtualizaStatusPedido(pedidoDossie, response, TribunalEnum.findByJTR(jtr), eventName);

                } else if (StatusDossieEnum.isDossieErroOrFalha(responseEntity.getBody().getCabecalho().getStatus())) {

                    logger.info("A consulta do protocolo {} retornou {}", protocolo, responseEntity.getBody().getCabecalho().getStatus());
                    adicionarNovoProtocoloAoDossieTarefas(pedidoDossie, responseEntity);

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

	@Transactional(propagation = Propagation.REQUIRED)
	private void salvarPayload(ResponseEntity<String> response,
			ProtocoloDossie protocoloDossie) {
		try {
			payloadRequisicaoService.salvarRequisicao(response.getBody(), protocoloDossie);
		} catch (Exception e) {

		}
	}

	private void adicionarNovoProtocoloAoDossieTarefas(PedidoDossie pedidoDossie,
			ResponseEntity<RetornoDossiePrevidenciarioTO> responseEntity) {

        String protocolo = pedidoDossie.getProtocoloDossieAtivo().getProtocolo();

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
		protocoloDossie.setxPdpjCpfUsuarioAutenticado(pedidoDossie.getxPdpjCpfUsuarioAutenticado());
		protocoloDossie.setStatusDossie(StatusDossieEnum.valueOf(responseEntity.getBody().getCabecalho().getStatus()));
		pedidoDossie.addProtocoloDossie(protocoloDossie);

		salvar(pedidoDossie, true);

	}

}
