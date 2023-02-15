package br.jus.pdpj.previdenciario.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import br.jus.pdpj.previdenciario.clients.inss.model.OutputDataPrevToken;
import br.jus.pdpj.previdenciario.configurations.FeignClientConfiguration;

/**
 * 
 * @author Murillo Pontes~
 * 
 *
 */
@FeignClient(name = "integracao-dataprev", url = "${dataprev-config.authorization.prd.url}", configuration = FeignClientConfiguration.class)
public interface IIntegracaoDataPrevApi {
	
    //XXX: Interface para gerar tokens de produção do DATAPREV
	@RequestMapping(method = RequestMethod.POST, value = "/token?grant_type=client_credentials", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
	OutputDataPrevToken obterTokenClientCredentials(@RequestHeader("Authorization") String basicAuth);
	
}
