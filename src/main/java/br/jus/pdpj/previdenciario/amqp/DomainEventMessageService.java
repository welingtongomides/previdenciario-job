package br.jus.pdpj.previdenciario.amqp;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import br.jus.pdpj.commons.builders.DomainEventMessageBuilder;
import br.jus.pdpj.commons.exceptions.DomainEventMessageBuilderException;
import br.jus.pdpj.commons.models.dtos.amqp.DomainEventMessage;
import br.jus.pdpj.starter.configurations.properties.PDPJProperties;

@Service
public class DomainEventMessageService {

	@Autowired
	private RabbitTemplate rabbitTemplate;
	
	@Autowired
	private ObjectMapper mapper;
	
	@Autowired
	private PDPJProperties pdpjProperties;
	
	public void sendDomainEventMessage(Object domainObject) throws JsonProcessingException, DomainEventMessageBuilderException {
		DomainEventMessage message = this.buildDomainEventMessage(domainObject);
		String json = this.mapper.writeValueAsString(message);
		this.rabbitTemplate.convertAndSend(message.getRoutingKey(), json);
	}
	
	private DomainEventMessage buildDomainEventMessage(Object domainObject) throws JsonProcessingException, DomainEventMessageBuilderException {
		DomainEventMessage message = DomainEventMessageBuilder
				.instance(this.pdpjProperties.getInstancia())
				.withAppName(this.pdpjProperties.getAppName())
				.withAppVersion(this.pdpjProperties.getAppVersion().toString())
				//.withEvent(DomainEventMessageVerbEnum.POST)
				//.withInstanciaJustica(InstanciaJusticaEnum.NAO_SE_APLICA)
				//.withJtr(TribunalEnum.fromString(this.pdpjProperties.getJtr()))
				.withPayload(domainObject)
				.withEntityName(domainObject.getClass().getCanonicalName())
				.build();
		return message;
	}
	
}
