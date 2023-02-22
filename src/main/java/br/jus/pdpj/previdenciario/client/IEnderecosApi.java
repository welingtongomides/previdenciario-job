package br.jus.pdpj.previdenciario.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import br.jus.pdpj.previdenciario.configurations.FeignClientConfiguration;
import br.jus.pdpj.previdenciario.models.dtos.input.enderecos.EnderecoDTO;
import io.swagger.annotations.ApiParam;

/**
 * @deprecated
 * 
 * @author murillo.marinho
 *
 */
//@FeignClient(name = "endereco-config", url = "${cnj-config.endereco.url}", configuration = FeignClientConfiguration.class)
public interface IEnderecosApi {

	@RequestMapping(value = "/api/v1/enderecos/{id}", produces = { "*/*" }, method = RequestMethod.GET)
	ResponseEntity<EnderecoDTO> getEnderecoById(
			@RequestHeader("Authorization") String basicAuth,
			@ApiParam(value = "CPF do operador" ,required=true) @RequestHeader(value="X-PDPJ-CPF-USUARIO-OPERADOR", required=true) String X_PDPJ_CPF_USUARIO_OPERADOR,
			@ApiParam(value = "Id do endereÃ§o neste serviÃ§o.",required=true) @PathVariable("id") Long id);
}
