package br.jus.pdpj.previdenciario.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import br.jus.pdpj.previdenciario.clients.inss.model.OutputDataPrevToken;
import br.jus.pdpj.previdenciario.configurations.FeignClientConfiguration;

/**
 * @deprecated
 * @author murillo.marinho
 *
 */
@FeignClient(name = "integracao-cabecalho", url = "https://sso.stg.cloud.pje.jus.br/auth/realms/pje/protocol/openid-connect/token", configuration = FeignClientConfiguration.class)
public interface IAccessTokenApi {

	@RequestMapping(method = RequestMethod.POST, value = "?client_id=previdenciario,client_secret=b48aa6cc-fc5e-4742-882b-2468ba323dba,grant_type=client_credentials", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
	OutputDataPrevToken obterTokenClientCredentials();

}
