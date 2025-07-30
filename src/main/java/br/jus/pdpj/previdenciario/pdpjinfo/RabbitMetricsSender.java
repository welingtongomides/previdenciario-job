package br.jus.pdpj.previdenciario.pdpjinfo;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.AmqpIOException;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;


@Service
public class RabbitMetricsSender {

    private final RabbitTemplate rabbitTemplate;
    private final ObjectMapper objectMapper;


    private static final Logger log = LoggerFactory.getLogger(RabbitMetricsSender.class);


    public RabbitMetricsSender(RabbitTemplate rabbitTemplate, ObjectMapper objectMapper) {
        this.rabbitTemplate = rabbitTemplate;
        this.objectMapper = objectMapper;
    }

    public void sendMetrics(MetricaRequisicaoRequestDTO metric) {



        try {
            String json = objectMapper.writeValueAsString(metric);
            rabbitTemplate.convertAndSend(ConfigureRabbitMq.EXCHANGE_NAME, ConfigureRabbitMq.ROUTING_KEY, json);
        } catch (AmqpIOException | JsonProcessingException e) {
            log.info("RabbitMQ fora do ar: {}", e.getMessage());
        }
    }
}
