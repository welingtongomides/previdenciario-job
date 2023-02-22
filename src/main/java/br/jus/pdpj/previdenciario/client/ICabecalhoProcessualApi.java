package br.jus.pdpj.previdenciario.client;

import javax.validation.Valid;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import br.jus.pdpj.previdenciario.configurations.FeignClientConfiguration;
import br.jus.pdpj.previdenciario.models.dtos.input.cabecalhoprocessual.ProcessoDTO;
import io.swagger.annotations.ApiParam;

/**
 * @deprecated
 * @author murillo.marinho
 *
 */
//@FeignClient(name = "cabecalhoprocessual-config", url = "${cnj-config.cabecalhoprocessual.url}", configuration = FeignClientConfiguration.class)
public interface ICabecalhoProcessualApi {

	@RequestMapping(value = "/api/v1/processos/{numeroProcesso}", produces = { "*/*" }, method = RequestMethod.GET)
	ResponseEntity<ProcessoDTO> getProcessoByNumeroProcesso(@RequestHeader("Authorization") String basicAuth,
			@ApiParam(value = "CPF do operador", required = true) @RequestHeader(value = "X-PDPJ-CPF-USUARIO-OPERADOR", required = true) String X_PDPJ_CPF_USUARIO_OPERADOR,
			@ApiParam(value = "Número do processo", required = true) @PathVariable("numeroProcesso") String numeroProcesso,
			@ApiParam(value = "loadMovimentos", defaultValue = "false") @Valid @RequestParam(value = "loadMovimentos", required = false, defaultValue = "false") Boolean loadMovimentos);

}
