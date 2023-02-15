package br.jus.pdpj.previdenciario.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

import br.jus.pdpj.previdenciario.configurations.FeignClientConfiguration;
import br.jus.pdpj.previdenciario.models.dtos.input.intimacaojudicial.InputIntimacaoJudicialDataPrev;
import br.jus.pdpj.previdenciario.models.dtos.input.intimacaojudicial.ProtocoloRecebimentoIntimacao;
import br.jus.pdpj.previdenciario.models.dtos.input.intimacaojudicial.Servico;

/**
 * 
 * @author Murillo Pontes
 *
 */
@FeignClient(name = "intimacao-judicial", url = "${dataprev-config.intimacaojudicial.url}", configuration = FeignClientConfiguration.class)
public interface IIntimacaoJudicialApi {

	@PostMapping(value = "/intimacao", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	ResponseEntity<ProtocoloRecebimentoIntimacao> incluirIntimacao(@RequestHeader("Authorization") String basicAuth,
			@RequestBody InputIntimacaoJudicialDataPrev intimacaoDto);
	
	@GetMapping(value = "/servico-ativo", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	ResponseEntity<List<Servico>> getServicosAtivos(@RequestHeader("Authorization") String basicAuth,
			@RequestParam(value = "limit", required = false, defaultValue = "20") Integer limit,
			@RequestParam(value = "offset", required = false, defaultValue = "0") Integer offset);

	
	// ResponseEntity<DownloadSentencaJudicial> obterPdfSentencaJudicial(String urlDownloadSentenca);

}
