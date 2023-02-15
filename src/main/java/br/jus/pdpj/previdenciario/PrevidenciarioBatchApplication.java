package br.jus.pdpj.previdenciario;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PrevidenciarioBatchApplication {

	public static void main(String[] args) {
		SpringApplication.run(PrevidenciarioBatchApplication.class, args);
	}

//	@Bean
//	public OpenAPI CustomOpenAPI(@Value("${info.app.name}") String appDescription,
//			@Value("${info.app.version}") String appVersion) {
//		return new OpenAPI().info(new Info().title(appDescription).version(appVersion)
//				.description("Documentação " + appDescription)
//				.contact(new io.swagger.v3.oas.models.info.Contact().url(
//						"https://docs.pje.jus.br/manuais/manual-referencia-desenvolvedor/manual_ref_desenvolvedor.html#_processo_judicial_eletr%C3%B4nico_pje"))
//				.termsOfService("http://swagger.io/terms/")
//				.license(new License().name("Apache 2.0").url("http://springdoc.org")));
//	}
//
//		
//	@Bean
//	public GroupedOpenApi PrevidenciarioGroup() {
//		String packagesToscan[] = { "br.jus.pdpj.previdenciario.controllers" };
//		return GroupedOpenApi.builder().group("PDPJ-API-Previdenciário").packagesToScan(packagesToscan).build();
//	}
//
//	@Bean
//	public GroupedOpenApi DossieMedicoGroup() {
//		String packagesToscan[] = { "br.jus.pdpj.previdenciario.controllers.dossiemedico" };
//		return GroupedOpenApi.builder().group("Previdenciário-DossiêMedico").packagesToScan(packagesToscan).build();
//	}
//
//	@Bean
//	public GroupedOpenApi DossiePrevidenciarioGroup() {
//		String packagesToscan[] = { "br.jus.pdpj.previdenciario.controllers.dossieprevidenciario" + "" };
//		return GroupedOpenApi.builder().group("Previdenciário-DossiêPrevidenciário").packagesToScan(packagesToscan)
//				.build();
//	}
//
//	@Bean
//	public GroupedOpenApi LaudoMedicoGroup() {
//		String packagesToscan[] = { "br.jus.pdpj.previdenciario.controllers.laudomedico" + "" };
//		return GroupedOpenApi.builder().group("Previdenciário-LaudoMédico(Sincrono)").packagesToScan(packagesToscan)
//				.build();
//	}
//
//	@Bean
//	public GroupedOpenApi OrdemJudicialGroup() {
//		String packagesToscan[] = { "br.jus.pdpj.previdenciario.controllers.ordemjudicial" + "" };
//		return GroupedOpenApi.builder().group("Previdenciário-OrdemJudicial").packagesToScan(packagesToscan).build();
//	}
//
//	@Bean
//	public GroupedOpenApi RelatorioGroup() {
//		String packagesToscan[] = { "br.jus.pdpj.previdenciario.controllers.relatorios" };
//		return GroupedOpenApi.builder().group("Previdenciário-Relatórios").packagesToScan(packagesToscan).build();
//	}
}
