package br.jus.pdpj.previdenciario.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import br.jus.pdpj.previdenciario.clients.inss.model.OutputDataPrevToken;
import br.jus.pdpj.previdenciario.configurations.FeignClientConfiguration;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * 
 * @author Murillo Pontes
 * 
 *
 */
@FeignClient(name = "integracao-dataprev", url = "${dataprev-config.authorization.url}", configuration = FeignClientConfiguration.class)
public interface IIntegracaoDataPrevApi {

    @RequestMapping(method = RequestMethod.POST, consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    OutputDataPrevToken obterTokenClientCredentials(
        @RequestHeader("Authorization") String authorizationHeader,
        @RequestParam("grant_type") String grantType,
        @RequestParam("username") String username,
        @RequestParam("password") String password
    );
}
