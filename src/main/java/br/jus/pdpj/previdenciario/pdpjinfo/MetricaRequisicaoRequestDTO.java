package br.jus.pdpj.previdenciario.pdpjinfo;

import lombok.*;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class MetricaRequisicaoRequestDTO {

    private SistemaOrigem sistemaOrigem;

    private String url;

    private String metodoHttp;

    private Long tempoRespostaMs;

    private Integer statusHttp;

    private String erro;

    private String payloadResumido;

    private LocalDateTime timestampRequisicao;



}
