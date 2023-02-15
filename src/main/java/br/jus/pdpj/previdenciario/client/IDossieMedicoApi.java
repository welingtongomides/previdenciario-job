package br.jus.pdpj.previdenciario.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

import br.jus.pdpj.previdenciario.client.input.dossiemedico.InputDossieMedicoDataPrev;
import br.jus.pdpj.previdenciario.client.input.dossiemedico.RetornoDossieMedicoTO;
import br.jus.pdpj.previdenciario.configurations.FeignClientConfiguration;
import br.jus.pdpj.previdenciario.models.ProtocoloTO;

/**
 * 
 * @author Murillo Pontes
 *
 */
@FeignClient(name = "dossie-medico", url = "${dataprev-config.dossiemedico.url}", configuration = FeignClientConfiguration.class)
public interface IDossieMedicoApi {

	@PostMapping(value = "/solicitarDossie/cpf", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<ProtocoloTO> obterDossieMedicoPorCpf(@RequestHeader("Authorization") String basicAuth,
			@RequestBody InputDossieMedicoDataPrev body);

	@GetMapping(value = "/statusDossie/{protocolo}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<ProtocoloTO> obterStatusPorProtocolo(@RequestHeader("Authorization") String basicAuth,
			@PathVariable("protocolo") String protocolo);

	@GetMapping(value = "/obterDossie/{protocolo}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<RetornoDossieMedicoTO> obterConsultaDiferidaPorProtocolo(
			@RequestHeader("Authorization") String basicAuth, @PathVariable("protocolo") String protocolo);

	@GetMapping(value = "/cancelarPedidoDossie/{protocolo}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<ProtocoloTO> cancelarDossiePorProtocolo(@RequestHeader("Authorization") String basicAuth,
			@PathVariable("protocolo") String protocolo);
}
