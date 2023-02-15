package br.jus.pdpj.previdenciario.configurations;

import org.springframework.context.annotation.Bean;

import feign.codec.Encoder;
import feign.form.FormEncoder;

/**
 * Configuração espcífica para os Clientes REST dos fluxos de segurança.
 *
 * @see https://cloud.spring.io/spring-cloud-netflix/multi/multi_spring-cloud-feign.html#spring-cloud-feign-overriding-defaults
 */
public class FeignSecuritySpecificConfiguration {

	@Bean
	public Encoder encoder() {
		return new FormEncoder();
	}
}
