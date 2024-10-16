package br.jus.pdpj.previdenciario.models.entities;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

import javax.persistence.*;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import br.jus.pdpj.previdenciario.enums.TipoDossieEnum;
import br.jus.pdpj.previdenciario.enums.TipoRequisicaoEnum;

@Entity
@Table(name = PedidoDossie.TABLE_NAME, schema = "previdenciario")
public class PedidoDossie implements Serializable {

    private static final long serialVersionUID = 1L;
    public static final String TABLE_NAME = "pedido_dossie";

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "gen_" + TABLE_NAME)
    @SequenceGenerator(name = "gen_" + TABLE_NAME, sequenceName = "sq_" + TABLE_NAME, schema = "previdenciario", allocationSize = 1)
    @JsonIgnore
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "cpf", nullable = false)
    private String cpf;

    @NotNull
    @Column(name = "xPdpjCpfUsuarioOperado", nullable = false)
    private String xPdpjCpfUsuarioOperado;

    @Column(name = "xPdpjCpfUsuarioAutenticado", nullable = true)
    private String xPdpjCpfUsuarioAutenticado;

    @NotNull
    @Column(name = "data_criacao", nullable = false)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
    private Date dataCriacao;

    @NotNull
    @Column(name = "ativo")
    @JsonIgnore
    private Boolean ativo;

    @Column(name = "tipo")
    @Enumerated(EnumType.STRING)
    private TipoDossieEnum tipo;

    @NotNull
    @Column(name = "tipo_requisicao")
    @Enumerated(EnumType.STRING)
    private TipoRequisicaoEnum tipoRequisicao;

    @Transient
    private String jsonResponse;

    @Column(name = "erro_chamada")
    @JsonIgnore
    private Boolean errorChamada;

    @Column(name = "data_entrega")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
    private Date dataEntregaResposta;

    @Column(name = "routing_key")
    private String routingKey;

    @NotNull
    @Column(name = "numero_processo")
    private String numeroProcesso;

    @Column(name = "client_id")
    @JsonIgnore
    private String clientId;

//    @Column(name = "real_ip")
//    @JsonIgnore
//    private String realIp;
//
//    @Column(name = "nivel_pep")
//    @JsonIgnore
//    private String nivelPep;
//
//    public String getRealIp() {
//        return realIp;
//    }
//
//    public void setRealIp(String realIp) {
//        this.realIp = realIp;
//    }
//
//    public String getNivelPep() {
//        return nivelPep;
//    }
//
//    public void setNivelPep(String nivelPep) {
//        this.nivelPep = nivelPep;
//    }

    public String getClientId() {
        return clientId;
    }

    public void setClientId(String clientId) {
        this.clientId = clientId;
    }
//	@OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
//	@JoinColumn(name = "pedido_dossie_id")
//	@JsonManagedReference

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY,mappedBy="pedidoDossie")
    @JsonManagedReference
    private List<ProtocoloDossie> protocolos;


    public PedidoDossie() {
        super();
    }

    public PedidoDossie(Long id, @NotNull String cpf, @NotNull String xPdpjCpfUsuarioOperado, @NotNull Date dataCriacao,
                        @NotNull Boolean ativo, TipoDossieEnum tipo, @NotNull TipoRequisicaoEnum tipoRequisicao,
                        String jsonResponse, Boolean errorChamada, Date dataEntregaResposta, List<ProtocoloDossie> protocolos,
                        String routingKey, @NotNull String numeroProcesso) {
        super();
        this.id = id;
        this.cpf = cpf;
        this.xPdpjCpfUsuarioOperado = xPdpjCpfUsuarioOperado;
        this.dataCriacao = dataCriacao;
        this.ativo = ativo;
        this.tipo = tipo;
        this.tipoRequisicao = tipoRequisicao;
        this.jsonResponse = jsonResponse;
        this.errorChamada = errorChamada;
        this.dataEntregaResposta = dataEntregaResposta;
        this.protocolos = protocolos;
        this.routingKey = routingKey;
        this.numeroProcesso = numeroProcesso;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getxPdpjCpfUsuarioOperado() {
        return xPdpjCpfUsuarioOperado;
    }

    public void setxPdpjCpfUsuarioOperado(String xPdpjCpfUsuarioOperado) {
        this.xPdpjCpfUsuarioOperado = xPdpjCpfUsuarioOperado;
    }

    public Date getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(Date dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public Boolean getAtivo() {
        return ativo;
    }

    public void setAtivo(Boolean ativo) {
        this.ativo = ativo;
    }

    public Boolean getErrorChamada() {
        return errorChamada;
    }

    public void setErrorChamada(Boolean errorChamada) {
        this.errorChamada = errorChamada;
    }

    public TipoDossieEnum getTipo() {
        return tipo;
    }

    public void setTipo(TipoDossieEnum tipo) {
        this.tipo = tipo;
    }

    public TipoRequisicaoEnum getTipoRequisicao() {
        return tipoRequisicao;
    }

    public void setTipoRequisicao(TipoRequisicaoEnum tipoRequisicao) {
        this.tipoRequisicao = tipoRequisicao;
    }

    public String getJsonResponse() {
        return jsonResponse;
    }

    public void setJsonResponse(String jsonResponse) {
        this.jsonResponse = jsonResponse;
    }

    public Date getDataEntregaResposta() {
        return dataEntregaResposta;
    }

    public void setDataEntregaResposta(Date dataEntregaResposta) {
        this.dataEntregaResposta = dataEntregaResposta;
    }

    public List<ProtocoloDossie> getProtocolos() {
        if (protocolos == null) {
            protocolos = new ArrayList<ProtocoloDossie>();
        }
        return protocolos;
    }

    public void setProtocolos(List<ProtocoloDossie> protocolos) {
        this.protocolos = protocolos;
    }

    public void addProtocoloDossie(ProtocoloDossie protocoloDossie) {
        if (protocolos == null) {
            protocolos = new ArrayList<ProtocoloDossie>();
        }
        protocoloDossie.setPedidoDossie(this);
        protocolos.add(protocoloDossie);
    }


    public ProtocoloDossie getProtocoloDossieAtivo() {

        long totalProtocolos = this.getProtocolos().stream().distinct().filter(pd -> pd.getActive() == true).count();

        if (totalProtocolos == 1) {
            return this.getProtocolos().stream().distinct().filter(pd -> pd.getActive() == true)
                .collect(Collectors.toList()).get(0);

        } else if (totalProtocolos > 1) {

            return setActiveForLastProtocoloAndReturn(this.getProtocolos());

        }
        return null;
    }

    private ProtocoloDossie setActiveForLastProtocoloAndReturn(List<ProtocoloDossie> protocolos) {

        protocolos.stream().forEach(pd -> pd.setActive(false));

        Optional<ProtocoloDossie> protocoloDossieOptional =
            this.getProtocolos().stream().reduce(  (p1 ,p2 ) -> p1.getId() > p2.getId() ? p1 : p2);

        protocoloDossieOptional.get().setActive(true);

        return protocoloDossieOptional.get();
    }

    public String getRoutingKey() {
        return routingKey;
    }

    public void setRoutingKey(String routingKey) {
        this.routingKey = routingKey;
    }

    public String getNumeroProcesso() {
        return numeroProcesso;
    }

    public void setNumeroProcesso(String numeroProcesso) {
        this.numeroProcesso = numeroProcesso;
    }

    @Override
    public int hashCode() {
        return Objects.hash(ativo, cpf, dataCriacao, dataEntregaResposta, errorChamada, id, jsonResponse, protocolos,
            routingKey, tipo, tipoRequisicao, xPdpjCpfUsuarioOperado);
    }



    public String getxPdpjCpfUsuarioAutenticado() {
        return xPdpjCpfUsuarioAutenticado;
    }

    public void setxPdpjCpfUsuarioAutenticado(String xPdpjCpfUsuarioAutenticado) {
        this.xPdpjCpfUsuarioAutenticado = xPdpjCpfUsuarioAutenticado;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        PedidoDossie other = (PedidoDossie) obj;
        return Objects.equals(ativo, other.ativo) && Objects.equals(cpf, other.cpf)
            && Objects.equals(dataCriacao, other.dataCriacao)
            && Objects.equals(dataEntregaResposta, other.dataEntregaResposta)
            && Objects.equals(errorChamada, other.errorChamada) && Objects.equals(id, other.id)
            && Objects.equals(jsonResponse, other.jsonResponse) && Objects.equals(protocolos, other.protocolos)
            && Objects.equals(routingKey, other.routingKey) && tipo == other.tipo
            && tipoRequisicao == other.tipoRequisicao
            && Objects.equals(xPdpjCpfUsuarioOperado, other.xPdpjCpfUsuarioOperado);
    }

    @Override
    public String toString() {
        return "PedidoDossie [id=" + id + ", cpf=" + cpf + ", xPdpjCpfUsuarioOperado=" + xPdpjCpfUsuarioOperado
            + ", dataCriacao=" + dataCriacao + ", ativo=" + ativo + ", tipo=" + tipo + ", tipoRequisicao="
            + tipoRequisicao + ", jsonResponse=" + jsonResponse + ", errorChamada=" + errorChamada
            + ", dataEntregaResposta=" + dataEntregaResposta + ", routingKey=" + routingKey + ", protocolos="
            + protocolos + "]";
    }

}
