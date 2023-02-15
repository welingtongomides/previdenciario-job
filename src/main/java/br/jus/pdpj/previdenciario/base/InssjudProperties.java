package br.jus.pdpj.previdenciario.base;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "inssjud")
public class InssjudProperties {

	private String version;
	private String apiUrl;
	private String password;
	private String username;
	private String tokenUrl;
	private String clientId;
	private String secret;
	private String aplicacao;
	private Boolean mock;
	
	public String getVersion() {
		return version;
	}
	
	public void setVersion(String version) {
		this.version = version;
	}
	
	public String getApiUrl() {
		return apiUrl;
	}
	
	public void setApiUrl(String apiUrl) {
		this.apiUrl = apiUrl;
	}
	
	public String getPassword() {
		return password;
	}
	
	public void setPassword(String password) {
		this.password = password;
	}
	
	public String getUsername() {
		return username;
	}
	
	public void setUsername(String username) {
		this.username = username;
	}
	
	public String getTokenUrl() {
		return tokenUrl;
	}
	
	public void setTokenUrl(String tokenUrl) {
		this.tokenUrl = tokenUrl;
	}
	
	public String getClientId() {
		return clientId;
	}
	
	public void setClientId(String clientId) {
		this.clientId = clientId;
	}
	
	public String getSecret() {
		return secret;
	}
	
	public void setSecret(String secret) {
		this.secret = secret;
	}
	
	public String getAplicacao() {
		return aplicacao;
	}
	
	public void setAplicacao(String aplicacao) {
		this.aplicacao = aplicacao;
	}
	
	public Boolean getMock() {
		return mock;
	}
	
	public void setMock(Boolean mock) {
		this.mock = mock;
	}
	
}
