package br.jus.pdpj.previdenciario.annotations;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import org.apache.http.HttpStatus;

import br.jus.pdpj.commons.models.dtos.api.Response;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;

/**
 * 
 * @author adriano.silva
 *
 */
@Documented
@Target({ ElementType.TYPE })
@Retention(RetentionPolicy.RUNTIME)
@ApiResponses({
		@ApiResponse(code = HttpStatus.SC_OK, message = "Sucesso na opração ou consulta. Consultas com resultado vazio também retornam este código"),
		@ApiResponse(code = HttpStatus.SC_CREATED, message = "Nos métodos POST, indica que a entidade foi criada com sucesso"),
		@ApiResponse(code = HttpStatus.SC_UNAUTHORIZED, message = "Usuário não autenticado"),
		@ApiResponse(code = HttpStatus.SC_FORBIDDEN, message = "Acesso negado"),
		@ApiResponse(code = HttpStatus.SC_BAD_REQUEST, message = "Ocorreu um erro negocial (por exemplo, de valição)"),
		@ApiResponse(code = HttpStatus.SC_NOT_FOUND, message = "Entidade inexistente"),
		@ApiResponse(code = HttpStatus.SC_INTERNAL_SERVER_ERROR, message = "Ocorreu um erro inesperado. O erro foi logado e será investigado pela equipe técnica", response = Response.class) })
public @interface PdpjAPiResponses {
}
