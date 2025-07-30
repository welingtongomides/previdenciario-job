package br.jus.pdpj.previdenciario.pdpjinfo;

import feign.Client;
import feign.Request;
import feign.Response;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.stream.Collectors;

@Slf4j
@RequiredArgsConstructor
public class FeignAuditorClient implements Client {

    private final Client delegate;
    private final AuditoriaService auditoriaService; // responsável por salvar os dados

    @Override
    public Response execute(Request request, Request.Options options) throws IOException {
        LocalDateTime inicio = LocalDateTime.now();
        long start = System.currentTimeMillis();


        MetricaRequisicaoRequestDTO registroBuilder =  MetricaRequisicaoRequestDTO.builder()
                .sistemaOrigem(SistemaOrigem.PREVIDENCIARIO_JOB)
                .url(sanitizeUrl(request.url()))  // Aplica a sanitização aqui
                .metodoHttp(request.httpMethod().name())
                .timestampRequisicao(inicio)
                .payloadResumido(resumirPayload(request))
                .build();

        try {
            Response response = delegate.execute(request, options);
            long tempoResposta = System.currentTimeMillis() - start;

            registroBuilder.setTempoRespostaMs(tempoResposta);
            registroBuilder.setStatusHttp(response.status());

            String statusMessage = response.reason();

            registroBuilder.setErro(statusMessage);

            auditoriaService.registrar(registroBuilder);

            return response;
        } catch (Exception e) {
            long tempoResposta = System.currentTimeMillis() - start;
            registroBuilder.setTempoRespostaMs(tempoResposta);
            registroBuilder.setStatusHttp(null);
            registroBuilder.setErro(e.getMessage());


            auditoriaService.registrar(registroBuilder);
e.printStackTrace();
            throw e; // importante relançar a exceção

        }
    }

    private String resumirPayload(Request request) {
        try {
            if (request.body() == null) return null;
            return new String(request.body(), StandardCharsets.UTF_8);
        } catch (Exception e) {
            return "Erro ao extrair payload";
        }
    }

    public String sanitizeUrl(String originalUrl) {
        try {
            URI uri = new URI(originalUrl);

            // Remove query parameters sensíveis
            String query = uri.getQuery();
            if (query != null && query.contains("password=")) {
                query = Arrays.stream(query.split("&"))
                        .filter(param -> !param.startsWith("password=") && !param.startsWith("username="))
                        .collect(Collectors.joining("&"));
            }

            // Reconstrói a URI sem os parâmetros sensíveis
            return new URI(uri.getScheme(),
                    uri.getUserInfo(),
                    uri.getHost(),
                    uri.getPort(),
                    uri.getPath(),
                    query,
                    uri.getFragment())
                    .toString();
        } catch (URISyntaxException e) {
            return originalUrl; // Retorna original em caso de erro
        }
    }
}
