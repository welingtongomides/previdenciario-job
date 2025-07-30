package br.jus.pdpj.previdenciario.pdpjinfo;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.listener.SimpleMessageListenerContainer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ConfigureRabbitMq {

    public static final String QUEUE_NAME = "prevjud-pdpjinfo";
    public static final String EXCHANGE_NAME = "pdpj.exchange";
    public static final String ROUTING_KEY = "Prevjud.PDPJInfo";

    @Bean
    Queue createQueue() {
        // Define a fila como durável e do tipo 'quorum'
        return QueueBuilder.durable(QUEUE_NAME)
                .withArgument("x-queue-type", "quorum")
                .build();
    }

    @Bean
    TopicExchange exchange() {
        return new TopicExchange(EXCHANGE_NAME);
    }

    @Bean
    Binding binding(Queue queue, TopicExchange exchange) {
        return BindingBuilder.bind(queue).to(exchange).with(ROUTING_KEY);
    }

    @Bean
    SimpleMessageListenerContainer container(ConnectionFactory connectionFactory) {
        SimpleMessageListenerContainer container = new SimpleMessageListenerContainer();
        container.setConnectionFactory(connectionFactory);
        return container;
    }
}
