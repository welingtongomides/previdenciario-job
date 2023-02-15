package br.jus.pdpj.previdenciario.amqp;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class PrevidenciarioConsumer {

	private static final Logger logger = LoggerFactory.getLogger(PrevidenciarioConsumer.class);

	public final static String SERVICE_DEFAULT_QUEUE = "pdpj.previdenciario";
//	public final static String DEFAULT_EXCHANGE = "pdpj.exchange";
//	public final static String ROUTING_KEY_PATTERN = "#";

//	@RabbitListener(queues = SERVICE_DEFAULT_QUEUE)
	public void receiveEventFromBroker(String event) throws Exception {
		logger.info("[PDPJ-CLOUD-EVENT] " + event);
	}

}
