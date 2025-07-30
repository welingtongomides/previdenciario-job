package br.jus.pdpj.previdenciario.configurations;

import br.jus.pdpj.previdenciario.pdpjinfo.AuditoriaService;
import br.jus.pdpj.previdenciario.pdpjinfo.FeignAuditorClient;
import feign.Client;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableFeignClients("br.jus.pdpj.previdenciario.client")
public class FeignClientConfiguration {
    @Bean
    public Client feignClient(AuditoriaService auditoriaService) {
        return new FeignAuditorClient(new Client.Default(null, null), auditoriaService);
    }
}
