package br.jus.pdpj.previdenciario.aspects;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import br.jus.pdpj.previdenciario.amqp.DomainEventMessageService;
//import br.jus.pdpj.previdenciario.aspects.annotations.DomainEventMessage;

//@Aspect
//@Configurable(autowire = Autowire.BY_TYPE)
public class DomainEventMessageAspect {

	private static final Logger logger = LoggerFactory.getLogger(DomainEventMessageAspect.class);

	//@Autowired
	private DomainEventMessageService demService;
	
	//@AfterReturning(value = "@annotation(domainEventMessage)", returning = "domainObject")
//	public void dispatchDomainEventMessage(JoinPoint joinPoint, Object domainObject,
//			DomainEventMessage domainEventMessage) throws Throwable {
//		logger.debug("Domain event message dispatcher: " + domainObject.getClass().getCanonicalName());
//		try {
//			this.demService.sendDomainEventMessage(domainObject);
//		} catch (JsonProcessingException e) {
//			e.printStackTrace();
//		} catch (DomainEventMessageBuilderException e) {
//			e.printStackTrace();
//		}
//	}

}
