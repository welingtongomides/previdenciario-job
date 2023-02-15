package br.jus.pdpj.previdenciario.configurations;

import org.aspectj.lang.Aspects;
import org.springframework.amqp.rabbit.config.SimpleRabbitListenerContainerFactory;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;

import br.jus.pdpj.previdenciario.aspects.DomainEventMessageAspect;

//@EnableRabbit
//@Configuration
public class AmqpConfig {

//	@Autowired
	private ConnectionFactory connectionFactory;

//	@Autowired
	private RabbitTemplate rabbitTemplate;

//	@Bean
	public SimpleRabbitListenerContainerFactory rabbitListenerContainerFactory() {
		SimpleRabbitListenerContainerFactory factory = new SimpleRabbitListenerContainerFactory();
		factory.setConnectionFactory(connectionFactory);
		factory.setMessageConverter(new Jackson2JsonMessageConverter());
		return factory;
	}

//	@Bean
	public DomainEventMessageAspect domainEventMessageAspect() {
		return Aspects.aspectOf(DomainEventMessageAspect.class);
	}

//	@PostConstruct
	protected void init() {
		this.rabbitTemplate.setChannelTransacted(true);
	}

}
