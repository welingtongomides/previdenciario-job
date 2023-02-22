package br.jus.pdpj.previdenciario.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import br.jus.pdpj.previdenciario.configurations.FeignClientConfiguration;
import br.jus.pdpj.previdenciario.models.dtos.input.cadastropessoas.PessoaFisicaDTO;
import io.swagger.annotations.ApiParam;

/**
 * @deprecated
 * @author murillo.marinho
 *
 */
// @FeignClient(name = "cadastropessoas-config", url = "${cnj-config.cadastropessoas.url}", configuration = FeignClientConfiguration.class)
public interface ICadastroPessoasApi {

	@RequestMapping(value = "/api/v1/pessoas-fisicas/{id}", produces = { "*/*" }, method = RequestMethod.GET)
	ResponseEntity<PessoaFisicaDTO> getPessoaFisicaPorId(@RequestHeader("Authorization") String basicAuth,
			@ApiParam(value = "CPF do operador", required = true) @RequestHeader(value = "X-PDPJ-CPF-USUARIO-OPERADOR", required = true) String X_PDPJ_CPF_USUARIO_OPERADOR,
			@ApiParam(value = "Id da pessoa física neste serviço.", required = true) @PathVariable("id") Long id);

	@RequestMapping(value = "/api/v1/pessoas-fisicas?cpf={cpf}", produces = { "*/*" }, method = RequestMethod.GET)
	ResponseEntity<PessoaFisicaDTO> getPessoaFisicaPorCpf(@RequestHeader("Authorization") String basicAuth,
			@ApiParam(value = "CPF do operador", required = true) @RequestHeader(value = "X-PDPJ-CPF-USUARIO-OPERADOR", required = true) String X_PDPJ_CPF_USUARIO_OPERADOR,
			@ApiParam(value = "Cpf da pessoa física neste serviço.", required = true) @PathVariable("cpf") String cpf);

}
