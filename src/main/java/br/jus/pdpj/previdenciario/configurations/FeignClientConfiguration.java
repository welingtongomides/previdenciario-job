package br.jus.pdpj.previdenciario.configurations;

import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableFeignClients("br.jus.pdpj.previdenciario.client")
public class FeignClientConfiguration {

}
