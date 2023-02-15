package br.jus.pdpj.previdenciario.client;

import javax.validation.Valid;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import br.jus.pdpj.previdenciario.configurations.FeignClientConfiguration;
import br.jus.pdpj.previdenciario.models.pap.ProtocoloRequerimento;
import br.jus.pdpj.previdenciario.models.pap.RequerimentoPap;

/**
 * 
 * @author Murillo Pontes
 *
 */
@FeignClient(name = "processo-administrativo-previdenciario", url = "${dataprev-config.pap.url}", configuration = FeignClientConfiguration.class)
public interface IPapApi {

	@RequestMapping(value = "/pap", produces = { "*/*", "application/json" }, consumes = {
			"application/json" }, method = RequestMethod.POST)
	ResponseEntity<ProtocoloRequerimento> requererUsingPOST(@RequestHeader("Authorization") String basicAuth,
			@Valid @RequestBody RequerimentoPap requerimento);

}