package br.jus.pdpj.previdenciario.services;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import javax.transaction.Transactional;
import javax.validation.constraints.NotNull;

import br.jus.pdpj.previdenciario.utils.HashUtils;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;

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
	private PedidoDossieService pedidoDossieService;

	@Autowired
	private IDossiePrevidenciarioApi api;

	@Value("${pdpj.eventName.prevjud-dossie-previdenciario-v1}")
	private String eventName;

	@Transactional
	public void process() {

		List<StatusDossieEnum> statusDossies = Stream.of(StatusDossieEnum.values()).filter(
				c -> c.equals(StatusDossieEnum.AGUARDANDO_PROCESSAMENTO) || c.equals(StatusDossieEnum.PROCESSANDO))
				.collect(Collectors.toList());

		recuperarPedidosDossie(Boolean.TRUE, statusDossies, TipoDossieEnum.PREVIDENCIARIO).forEach(pedidoDossie -> {

			try {
				taferasAgendadasPrevidenciario(pedidoDossie);
			} catch (Exception e) {
				e.printStackTrace();
				pedidoDossieService.salvarErrorAoRealizarUmPedidoDossie(pedidoDossie, e);
			}

		});

	}

	public void taferasAgendadasPrevidenciario(@NotNull PedidoDossie pedidoDossie)
			throws BusinessException, JsonMappingException, JsonProcessingException {

		try {

			ignoreCertificates();

            String protocoloAtivoDataprev =  pedidoDossie.getProtocoloDossieAtivo().getProtocoloDataprev();
            String protocolo = pedidoDossie.getProtocoloDossieAtivo().getProtocolo();

            if (StringUtils.isNotBlank(protocoloAtivoDataprev)) {
                protocolo = pedidoDossie.getProtocoloDossieAtivo().getProtocoloDataprev();
            }

			ResponseEntity<RetornoDossiePrevidenciarioTO> responseEntity = api.obterConsultaDiferidaPorProtocolo(
					this.getBearerAccessToken(), protocolo);

			if (isRespostaSucesso(responseEntity)) {

				// realiza a publicação da msg
				if (StatusDossieEnum.isDossieFinalizado(responseEntity.getBody().getCabecalho().getStatus())) {

					adicionarNovoProtocoloAoDossieTarefas(pedidoDossie, responseEntity);

					EnvelopeResponse<RetornoDossiePrevidenciarioTO> response = new EnvelopeResponse<RetornoDossiePrevidenciarioTO>(
							responseEntity.getBody(), responseEntity.getStatusCodeValue());

					pedidoDossieService.publicarMessagemRabbitMQAtualizaStatusPedido(pedidoDossie, response, eventName);

				} else if (StatusDossieEnum.isDossieErroOrFalha(responseEntity.getBody().getCabecalho().getStatus())) {

					adicionarNovoProtocoloAoDossieTarefas(pedidoDossie, responseEntity);

				}

			}

		} catch (FeignServerException e) {
			e.printStackTrace();

		} catch (HttpClientErrorException | HttpServerErrorException e) {
			e.printStackTrace();
			throw new BusinessException(e.getResponseBodyAsString() + " Detail MSG [ " + e.getMessage() + " ]",
					e.getRawStatusCode());
		}
	}

	private void adicionarNovoProtocoloAoDossieTarefas(PedidoDossie pedidoDossie,
			ResponseEntity<RetornoDossiePrevidenciarioTO> responseEntity) {

        String protocolo = responseEntity.getBody().getCabecalho().getProtocolo();

        if (ObjectUtils.isNotEmpty(pedidoDossie.getProtocoloDossieAtivo())) {
            protocolo = pedidoDossie.getProtocoloDossieAtivo().getProtocolo();
        } else {
            protocolo = HashUtils.gerarProtocoloPDPJ();
        }

		pedidoDossie.getProtocoloDossieAtivo().setActive(false);
		pedidoDossieService.salvar(pedidoDossie, true);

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

		pedidoDossieService.salvar(pedidoDossie, true);

	}

}
