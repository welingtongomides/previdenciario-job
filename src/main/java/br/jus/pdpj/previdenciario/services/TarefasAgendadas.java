package br.jus.pdpj.previdenciario.services;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.jus.pdpj.previdenciario.enums.StatusDossieEnum;
import br.jus.pdpj.previdenciario.enums.TipoDossieEnum;
import br.jus.pdpj.previdenciario.repositories.IntimacaoJudicialRepository;

@Service
// @Configuration
//@EnableScheduling
//@ConditionalOnProperty(prefix = "pdpj.tarefasAgendadas.scheduling", name = "enabled", havingValue = "true", matchIfMissing = true)
public class TarefasAgendadas {

	@Autowired
	private PedidoDossieService pedidoDossieService;

	@Autowired
	private DossiePrevidenciarioService dossiePrevidenciarioService;

	@Autowired
	private DossieMedicoService dossieMedicoService;

	@Autowired
	private IntimacaoJudicialService intimacaoJudicialService;

	@Autowired
	private IntimacaoJudicialRepository intimacaoJudicialRepository;

	@Transactional
	public void iniciarProcessoDeRegistro() {

		List<StatusDossieEnum> statusDossies = Stream.of(StatusDossieEnum.values()).filter(
				c -> c.equals(StatusDossieEnum.AGUARDANDO_PROCESSAMENTO) || c.equals(StatusDossieEnum.PROCESSANDO))
				.collect(Collectors.toList());

		pedidoDossieService.recuperarPedidosDossie(Boolean.TRUE, statusDossies, TipoDossieEnum.PREVIDENCIARIO)
				.forEach(pedidoDossie -> {
					try {
						if (TipoDossieEnum.PREVIDENCIARIO.equals(pedidoDossie.getTipo())) {
							dossiePrevidenciarioService.taferasAgendadasPrevidenciario(pedidoDossie);
						}
					} catch (Exception e) {
							e.printStackTrace();
							pedidoDossieService.salvarErrorAoRealizarUmPedidoDossie(pedidoDossie, e);
					}
				});

		pedidoDossieService.recuperarPedidosDossie(Boolean.TRUE, statusDossies, TipoDossieEnum.MEDICO)
				.forEach(pedidoDossie -> {
					try {
						if (TipoDossieEnum.MEDICO.equals(pedidoDossie.getTipo())) {
							dossieMedicoService.taferasAgendadasMedico(pedidoDossie);
						}
					} catch (Exception e) {
						e.printStackTrace();
						pedidoDossieService.salvarErrorAoRealizarUmPedidoDossie(pedidoDossie, e);
					}
				});
	}

	@Transactional
	public void iniciarProcessoDownloadSentencas() {

		intimacaoJudicialService.recuperaIntimacoesParaDownload().forEach(intimacaoJudicial -> {
			try {
				// String sentenca =
				// intimacaoJudicialService.setencaFromURL(intimacaoJudicial.getUrlDownloadSentencaS3Aws());
				String sentenca = intimacaoJudicialService
						.recuperaUrlDocumentoRepositorio(intimacaoJudicial.getUrlDownloadSentencaS3Aws());

				String urlDownload = intimacaoJudicialService.armazenarDocumentoRepositorio(sentenca,
						intimacaoJudicial.getMimetype());

				intimacaoJudicial.setUrlDownloadSentencaS3Aws(urlDownload);

				intimacaoJudicialRepository.saveAndFlush(intimacaoJudicial);

			} catch (IllegalAccessException e) {				
				e.printStackTrace();
			}
		});
	}
	
	@Transactional
	public void iniciarProcessoAtualizacaoServicosAtivos() {
		try {
			intimacaoJudicialService.atulizaServicosAtivos();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
