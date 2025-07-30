package br.jus.pdpj.previdenciario.pdpjinfo;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AuditoriaService {

    private static final Logger logger = LoggerFactory.getLogger(AuditoriaService.class);

    @Autowired
    private RabbitMetricsSender rabbitMetricsSender;

    public void registrar(MetricaRequisicaoRequestDTO dto) {
        // Pode mapear para entidade e salvar no banco
        logger.info("Requisição auditada: {}", dto);
        rabbitMetricsSender.sendMetrics(dto);
    }
}
