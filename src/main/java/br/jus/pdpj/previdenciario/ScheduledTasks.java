package br.jus.pdpj.previdenciario;

import br.jus.pdpj.previdenciario.services.DossieMedicoService;
import br.jus.pdpj.previdenciario.services.DossiePrevidenciarioService;
import br.jus.pdpj.previdenciario.services.PedidoDossieService;
import net.javacrumbs.shedlock.spring.annotation.SchedulerLock;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class ScheduledTasks {

    @Autowired
    private DossieMedicoService dossieMedicoService;

    @Autowired
    private DossiePrevidenciarioService dossiePrevidenciarioService;

    private static final Logger log = LoggerFactory.getLogger(ScheduledTasks.class);

    // Primeira tarefa agendada
    @Scheduled(cron = "0 0/15 * * * ?") // Executa a cada 15 minutos
    @SchedulerLock(name = "dossie-medico-job-local", lockAtMostFor = "4M", lockAtLeastFor = "1M")
    public void executarDossieMedico() {
        LocalDateTime startTime = LocalDateTime.now();
        log.info("Iniciando DossieMedicoService no node " + getNodeName() + " às " + startTime);

        try {
            dossieMedicoService.process();
            log.info("DossieMedicoService concluído.");

        } catch (Exception e) {
            log.error("Erro durante a execução do DossieMedicoService: " + e.getMessage(), e);
        }

        LocalDateTime endTime = LocalDateTime.now();
        log.info("Finalizando DossieMedicoService no node " + getNodeName() + " às " + endTime);
    }

    // Segunda tarefa agendada
    @Scheduled(cron = "0 0/15 * * * ?") // Executa a cada 15 minutos
    @SchedulerLock(name = "dossie-previdenciario-job-local", lockAtMostFor = "4M", lockAtLeastFor = "1M")
    public void executarDossiePrevidenciario() {
        LocalDateTime startTime = LocalDateTime.now();
        log.info("Iniciando DossiePrevidenciarioService no node " + getNodeName() + " às " + startTime);

        try {
            dossiePrevidenciarioService.process();
            log.info("DossiePrevidenciarioService concluído.");

        } catch (Exception e) {
            log.error("Erro durante a execução do DossiePrevidenciarioService: " + e.getMessage(), e);
        }

        LocalDateTime endTime = LocalDateTime.now();
        log.info("Finalizando DossiePrevidenciarioService no node " + getNodeName() + " às " + endTime);
    }

    private String getNodeName() {
        return System.getenv("HOSTNAME") != null ? System.getenv("HOSTNAME") : "localhost";
    }
}
