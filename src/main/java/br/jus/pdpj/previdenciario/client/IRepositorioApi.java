package br.jus.pdpj.previdenciario.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.cloud.openfeign.FeignClientProperties.FeignClientConfiguration;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import br.jus.pdpj.previdenciario.models.repositorio.DownloadDTO;

@FeignClient(name = "repositorio-config", url = "${cnj-config.repositorio.url}", configuration = FeignClientConfiguration.class)
public interface IRepositorioApi {

	@RequestMapping(value = "/api/v1/arquivos/uploads/url", produces = { "*/*" }, method = RequestMethod.GET)
	public ResponseEntity<String> getUrlParaUpload(@RequestHeader("Authorization") String basicAuth,
			@RequestParam(value = "hash") String hash, @RequestParam(value = "contentType") String contentType,
			@RequestParam(value = "jtr") String jtr);

	@RequestMapping(value = "/api/v1/arquivos/downloads/url", produces = { "*/*" }, method = RequestMethod.GET)
	public ResponseEntity<DownloadDTO> getUrlParaDownload(@RequestHeader("Authorization") String basicAuth,
			@RequestParam(value = "hash") String hash);

}
