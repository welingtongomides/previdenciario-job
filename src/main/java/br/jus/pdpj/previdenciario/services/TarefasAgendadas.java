package br.jus.pdpj.previdenciario.services;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import br.jus.pdpj.previdenciario.enums.StatusDossieEnum;
import br.jus.pdpj.previdenciario.enums.TipoDossieEnum;
import br.jus.pdpj.previdenciario.repositories.IntimacaoJudicialRepository;
import br.jus.pdpj.previdenciario.services.DossieMedicoService;
import br.jus.pdpj.previdenciario.services.DossiePrevidenciarioService;
import br.jus.pdpj.previdenciario.services.IntimacaoJudicialService;
import br.jus.pdpj.previdenciario.services.PedidoDossieService;

@Service
@Configuration
@EnableScheduling
@ConditionalOnProperty(prefix = "pdpj.tarefasAgendadas.scheduling", name = "enabled", havingValue = "true", matchIfMissing = true)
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

	@Value("${pdpj.tarefasAgendadas.scheduling.dossies.enabled}")
	private boolean tarefaDossie;

	@Value("${pdpj.tarefasAgendadas.scheduling.downloadSentenca.enabled}")
	private boolean tarefaDownloadSentenca;

	@Value("${pdpj.tarefasAgendadas.scheduling.servicosativos.enabled}")
	private boolean servicosAtivos;

	@Scheduled(fixedRateString = "${pdpj.tarefasAgendadas.scheduling.dossies.fixedRate}", initialDelay = 300000)
	@Transactional
	public void iniciarProcessoDeRegistro() {

		if (tarefaDossie) {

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

	}

	@Scheduled(fixedRateString = "${pdpj.tarefasAgendadas.scheduling.downloadSentenca.fixedRate}", initialDelay = 300000)
	@Transactional
	public void iniciarProcessoDownloadSentencas() {

		if (tarefaDownloadSentenca) {

			intimacaoJudicialService.recuperaIntimacoesParaDownload().forEach(intimacaoJudicial -> {

				try {

					String sentenca = intimacaoJudicialService
							.setencaFromURL(intimacaoJudicial.getUrlDownloadSentencaS3Aws());

					String urlDownload = intimacaoJudicialService.armazenarDocumentoRepositorio(sentenca,
							intimacaoJudicial.getMimetype());

					intimacaoJudicial.setUrlDownloadSentencaS3Aws(urlDownload);

					intimacaoJudicialRepository.saveAndFlush(intimacaoJudicial);

					// **TODO verificar com requisito se ao realizar download da sentença deverá
					// publicar que a sentença foi baixada???

				} catch (IllegalAccessException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}

			});

		}

	}

	@Scheduled(fixedRateString = "${pdpj.tarefasAgendadas.scheduling.servicosativos.fixedRate}", initialDelay = 300000)
	@Transactional
	public void iniciarProcessoAtualizacaoServicosAtivos() {

		if (servicosAtivos) {

			try {
				intimacaoJudicialService.atulizaServicosAtivos();
			} catch (Exception e) {
				 
				e.printStackTrace();
			}
		}

	}

}
