package br.jus.pdpj.previdenciario.configurations;

import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import br.jus.pdpj.starter.base.BaseRepository;

@Configuration
@EnableJpaRepositories(basePackages = { "br.jus.pdpj.previdenciario.base",
		"br.jus.pdpj.previdenciario.repositories" }, repositoryBaseClass = BaseRepository.class)
@EntityScan(basePackages = { "br.jus.pdpj.previdenciario.models.entities" })
public class JPAConfig {

}
