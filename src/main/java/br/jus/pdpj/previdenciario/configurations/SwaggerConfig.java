package br.jus.pdpj.previdenciario.configurations;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.web.bind.annotation.RequestMethod;

import com.google.common.base.Predicates;

import springfox.documentation.builders.ParameterBuilder;
import springfox.documentation.builders.PathSelectors;
import springfox.documentation.builders.RequestHandlerSelectors;
import springfox.documentation.schema.ModelRef;
import springfox.documentation.service.ApiInfo;
import springfox.documentation.service.ApiKey;
import springfox.documentation.service.AuthorizationScope;
import springfox.documentation.service.Contact;
import springfox.documentation.service.SecurityReference;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spi.service.contexts.SecurityContext;
import springfox.documentation.spring.web.plugins.ApiSelectorBuilder;
import springfox.documentation.spring.web.plugins.Docket;
import springfox.documentation.swagger2.annotations.EnableSwagger2;

@Configuration
@EnableSwagger2
@Profile("!prod")
public class SwaggerConfig {

	//	@Value("${pdpj.swagger-profile}")
	//	private String swaggerProfile;

	@Value("${pdpj.swagger.profile.cabecalhoProcessual.enabled}")
	private boolean cabecalhoProcessual;
	
	@Value("${pdpj.swagger.profile.intimacaoJudicial.enabled}")
	private boolean intimacaoJudicial;

	@Value("${pdpj.swagger.profile.dossiePrevidenciario.enabled}")
	private boolean dossiePrevidenciario;

	@Value("${pdpj.swagger.profile.dossieMedico.enabled}")
	private boolean dossieMedico;

	@Value("${pdpj.swagger.profile.previdenciario.enabled}")
	private boolean previdenciario;

	@Value("${pdpj.swagger.profile.pap.enabled}")
	private boolean pap;

	@Bean
	public Docket api() {

		ApiSelectorBuilder docket = new Docket(DocumentationType.SWAGGER_2).select()
				.apis(RequestHandlerSelectors.basePackage("br.jus.pdpj.previdenciario.controllers"));

		if (!cabecalhoProcessual) {
			docket
			.apis(Predicates.not(RequestHandlerSelectors
					.basePackage("br.jus.pdpj.previdenciario.controllers.cabecalhoprocessual")));
		}

		if (!dossieMedico) {
			docket
			.apis(Predicates.not(RequestHandlerSelectors
					.basePackage("br.jus.pdpj.previdenciario.controllers.dossiemedico")));
		}

		if (!dossiePrevidenciario) {
			docket
			.apis(Predicates.not(RequestHandlerSelectors
					.basePackage("br.jus.pdpj.previdenciario.controllers.dossieprevidenciario")));
		}

		if (!previdenciario) {
			docket
			.apis(Predicates.not(RequestHandlerSelectors
					.basePackage("br.jus.pdpj.previdenciario.controllers.previdenciario")));
		}

		if (!intimacaoJudicial) {
			docket
			.apis(Predicates.not(RequestHandlerSelectors
					.basePackage("br.jus.pdpj.previdenciario.controllers.intimacaojudicial")));
		}

		if (!pap) {
			docket
			.apis(Predicates.not(RequestHandlerSelectors
					.basePackage("br.jus.pdpj.previdenciario.controllers.pap")));
		}


		docket.paths(PathSelectors.any()).build().apiInfo(this.getApiInfo())
		.globalResponseMessage(RequestMethod.GET, new ArrayList<>())
		.globalResponseMessage(RequestMethod.POST, new ArrayList<>()).securitySchemes(Arrays.asList(jwt()))
		.securityContexts(securityContexts())
		.globalOperationParameters(Arrays.asList(
				new ParameterBuilder().name("X-PDPJ-CPF-USUARIO-OPERADOR").description("CPF do operador")
				.modelRef(new ModelRef("string")).parameterType("header").required(true).build()));

		return docket.build();
	}

	private ApiInfo getApiInfo() {
		return new ApiInfo("PDPJ - Implementação do Previdenciario", "Aplicação do Modulo Previdenciario da PDPJ", "1",
				"TERMS OF SERVICE URL", new Contact("CNJ", "URL", "EMAIL"), "LICENSE", "LICENSE URL",
				Collections.emptyList());
	}

	private ApiKey jwt() {
		return new ApiKey("JWT", "Authorization", "header");
	}

	private List<SecurityContext> securityContexts() {
		List<SecurityContext> contexts = new ArrayList<>();
		contexts.add(SecurityContext.builder().securityReferences(defaultAuth())
				.forPaths(PathSelectors.regex("/api/v1/.*")).build());
		return contexts;
	}

	private List<SecurityReference> defaultAuth() {
		AuthorizationScope authorizationScope = new AuthorizationScope("global", "accessEverything");
		AuthorizationScope[] authorizationScopes = new AuthorizationScope[1];
		authorizationScopes[0] = authorizationScope;
		return Arrays.asList(new SecurityReference("JWT", authorizationScopes));
	}

}
