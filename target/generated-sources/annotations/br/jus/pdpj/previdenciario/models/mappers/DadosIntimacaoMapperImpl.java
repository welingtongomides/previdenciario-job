package br.jus.pdpj.previdenciario.models.mappers;

import br.jus.pdpj.previdenciario.models.dtos.input.intimacaojudicial.Beneficio;
import br.jus.pdpj.previdenciario.models.dtos.input.intimacaojudicial.InputIntimacaoJudicial;
import br.jus.pdpj.previdenciario.models.dtos.input.intimacaojudicial.Titular;
import br.jus.pdpj.previdenciario.models.entities.intimacaojudicial.AbrangenciaProcesso;
import br.jus.pdpj.previdenciario.models.entities.intimacaojudicial.DadosIntimacao;
import br.jus.pdpj.previdenciario.models.entities.intimacaojudicial.ProcessoJudicial;
import br.jus.pdpj.previdenciario.models.entities.intimacaojudicial.RepresentanteLegal;
import br.jus.pdpj.previdenciario.models.entities.intimacaojudicial.Sentenca;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2023-02-15T15:28:07-0300",
    comments = "version: 1.3.1.Final, compiler: Eclipse JDT (IDE) 1.4.100.v20220318-0906, environment: Java 17.0.3 (Eclipse Adoptium)"
)
@Component
public class DadosIntimacaoMapperImpl extends DadosIntimacaoMapper {

    @Override
    public DadosIntimacao toEntity(InputIntimacaoJudicial model) {
        if ( model == null ) {
            return null;
        }

        DadosIntimacao dadosIntimacao = new DadosIntimacao();

        dadosIntimacao.setOrigem( model.getOrigem() );
        dadosIntimacao.setServico( model.getServico() );
        dadosIntimacao.setProcesso( processoJudicialToProcessoJudicial( model.getProcesso() ) );
        dadosIntimacao.setBeneficio( beneficioToBeneficio( model.getBeneficio() ) );

        return dadosIntimacao;
    }

    @Override
    public InputIntimacaoJudicial toModel(DadosIntimacao arg0) {
        if ( arg0 == null ) {
            return null;
        }

        InputIntimacaoJudicial inputIntimacaoJudicial = new InputIntimacaoJudicial();

        inputIntimacaoJudicial.setOrigem( arg0.getOrigem() );
        inputIntimacaoJudicial.setServico( arg0.getServico() );
        inputIntimacaoJudicial.setProcesso( processoJudicialToProcessoJudicial1( arg0.getProcesso() ) );
        inputIntimacaoJudicial.setBeneficio( beneficioToBeneficio1( arg0.getBeneficio() ) );

        return inputIntimacaoJudicial;
    }

    protected br.jus.pdpj.previdenciario.models.entities.intimacaojudicial.Titular titularToTitular(Titular titular) {
        if ( titular == null ) {
            return null;
        }

        br.jus.pdpj.previdenciario.models.entities.intimacaojudicial.Titular titular1 = new br.jus.pdpj.previdenciario.models.entities.intimacaojudicial.Titular();

        titular1.setCpf( titular.getCpf() );
        titular1.setCnpj( titular.getCnpj() );
        titular1.setNome( titular.getNome() );
        titular1.setNomeFantasia( titular.getNomeFantasia() );
        titular1.setRazaoSocial( titular.getRazaoSocial() );
        titular1.setEndereco( titular.getEndereco() );
        titular1.setCep( titular.getCep() );
        titular1.setCodigoIbgeMunicipio( titular.getCodigoIbgeMunicipio() );
        titular1.setMunicipio( titular.getMunicipio() );

        return titular1;
    }

    protected RepresentanteLegal representanteLegalToRepresentanteLegal(br.jus.pdpj.previdenciario.models.dtos.input.intimacaojudicial.RepresentanteLegal representanteLegal) {
        if ( representanteLegal == null ) {
            return null;
        }

        RepresentanteLegal representanteLegal1 = new RepresentanteLegal();

        representanteLegal1.setCpf( representanteLegal.getCpf() );
        representanteLegal1.setNome( representanteLegal.getNome() );
        representanteLegal1.setTipo( representanteLegal.getTipo() );
        representanteLegal1.setTipoRepresentacao( representanteLegal.getTipoRepresentacao() );
        representanteLegal1.setDataInicioRepresentacao( representanteLegal.getDataInicioRepresentacao() );

        return representanteLegal1;
    }

    protected AbrangenciaProcesso abrangenciaProcessoToAbrangenciaProcesso(br.jus.pdpj.previdenciario.models.dtos.input.intimacaojudicial.AbrangenciaProcesso abrangenciaProcesso) {
        if ( abrangenciaProcesso == null ) {
            return null;
        }

        AbrangenciaProcesso abrangenciaProcesso1 = new AbrangenciaProcesso();

        abrangenciaProcesso1.setCodigoForum( abrangenciaProcesso.getCodigoForum() );
        abrangenciaProcesso1.setNomeForum( abrangenciaProcesso.getNomeForum() );
        abrangenciaProcesso1.setCodigoIBGEMunicipioForum( abrangenciaProcesso.getCodigoIBGEMunicipioForum() );
        abrangenciaProcesso1.setNumeroVara( abrangenciaProcesso.getNumeroVara() );
        abrangenciaProcesso1.setOrgaoJulgador( abrangenciaProcesso.getOrgaoJulgador() );

        return abrangenciaProcesso1;
    }

    protected Sentenca sentencaToSentenca(br.jus.pdpj.previdenciario.models.dtos.input.intimacaojudicial.Sentenca sentenca) {
        if ( sentenca == null ) {
            return null;
        }

        Sentenca sentenca1 = new Sentenca();

        sentenca1.setTransitadoEmJulgado( sentenca.getTransitadoEmJulgado() );
        sentenca1.setAcordo( sentenca.getAcordo() );
        sentenca1.setDataInicioPrazo( sentenca.getDataInicioPrazo() );
        sentenca1.setDataFinalPrazo( sentenca.getDataFinalPrazo() );

        return sentenca1;
    }

    protected ProcessoJudicial processoJudicialToProcessoJudicial(br.jus.pdpj.previdenciario.models.dtos.input.intimacaojudicial.ProcessoJudicial processoJudicial) {
        if ( processoJudicial == null ) {
            return null;
        }

        ProcessoJudicial processoJudicial1 = new ProcessoJudicial();

        processoJudicial1.setOrdem( processoJudicial.getOrdem() );
        processoJudicial1.setNumero( processoJudicial.getNumero() );
        processoJudicial1.setInstancia( processoJudicial.getInstancia() );
        processoJudicial1.setTitular( titularToTitular( processoJudicial.getTitular() ) );
        processoJudicial1.setRepresentanteLegal( representanteLegalToRepresentanteLegal( processoJudicial.getRepresentanteLegal() ) );
        processoJudicial1.setAbrangencia( abrangenciaProcessoToAbrangenciaProcesso( processoJudicial.getAbrangencia() ) );
        processoJudicial1.setSentenca( sentencaToSentenca( processoJudicial.getSentenca() ) );

        return processoJudicial1;
    }

    protected br.jus.pdpj.previdenciario.models.entities.intimacaojudicial.Beneficio beneficioToBeneficio(Beneficio beneficio) {
        if ( beneficio == null ) {
            return null;
        }

        br.jus.pdpj.previdenciario.models.entities.intimacaojudicial.Beneficio beneficio1 = new br.jus.pdpj.previdenciario.models.entities.intimacaojudicial.Beneficio();

        beneficio1.setNb( beneficio.getNb() );
        beneficio1.setEspecie( beneficio.getEspecie() );
        beneficio1.setDataInicio( beneficio.getDataInicio() );
        beneficio1.setDataInicioPagamento( beneficio.getDataInicioPagamento() );
        beneficio1.setDataCessacao( beneficio.getDataCessacao() );
        if ( beneficio.getRendaMensalInicial() != null ) {
            beneficio1.setRendaMensalInicial( Double.parseDouble( beneficio.getRendaMensalInicial() ) );
        }
        beneficio1.setImplantacaoPadrao( beneficio.getImplantacaoPadrao() );
        beneficio1.setDataInicioIncapacidade( beneficio.getDataInicioIncapacidade() );
        beneficio1.setCid( beneficio.getCid() );
        beneficio1.setSeguradoEspecial( beneficio.getSeguradoEspecial() );

        return beneficio1;
    }

    protected Titular titularToTitular1(br.jus.pdpj.previdenciario.models.entities.intimacaojudicial.Titular titular) {
        if ( titular == null ) {
            return null;
        }

        Titular titular1 = new Titular();

        titular1.setCpf( titular.getCpf() );
        titular1.setCnpj( titular.getCnpj() );
        titular1.setNome( titular.getNome() );
        titular1.setNomeFantasia( titular.getNomeFantasia() );
        titular1.setRazaoSocial( titular.getRazaoSocial() );
        titular1.setEndereco( titular.getEndereco() );
        titular1.setCep( titular.getCep() );
        titular1.setCodigoIbgeMunicipio( titular.getCodigoIbgeMunicipio() );
        titular1.setMunicipio( titular.getMunicipio() );

        return titular1;
    }

    protected br.jus.pdpj.previdenciario.models.dtos.input.intimacaojudicial.RepresentanteLegal representanteLegalToRepresentanteLegal1(RepresentanteLegal representanteLegal) {
        if ( representanteLegal == null ) {
            return null;
        }

        br.jus.pdpj.previdenciario.models.dtos.input.intimacaojudicial.RepresentanteLegal representanteLegal1 = new br.jus.pdpj.previdenciario.models.dtos.input.intimacaojudicial.RepresentanteLegal();

        representanteLegal1.setCpf( representanteLegal.getCpf() );
        representanteLegal1.setNome( representanteLegal.getNome() );
        representanteLegal1.setTipo( representanteLegal.getTipo() );
        representanteLegal1.setTipoRepresentacao( representanteLegal.getTipoRepresentacao() );
        representanteLegal1.setDataInicioRepresentacao( representanteLegal.getDataInicioRepresentacao() );

        return representanteLegal1;
    }

    protected br.jus.pdpj.previdenciario.models.dtos.input.intimacaojudicial.AbrangenciaProcesso abrangenciaProcessoToAbrangenciaProcesso1(AbrangenciaProcesso abrangenciaProcesso) {
        if ( abrangenciaProcesso == null ) {
            return null;
        }

        br.jus.pdpj.previdenciario.models.dtos.input.intimacaojudicial.AbrangenciaProcesso abrangenciaProcesso1 = new br.jus.pdpj.previdenciario.models.dtos.input.intimacaojudicial.AbrangenciaProcesso();

        abrangenciaProcesso1.setCodigoForum( abrangenciaProcesso.getCodigoForum() );
        abrangenciaProcesso1.setNomeForum( abrangenciaProcesso.getNomeForum() );
        abrangenciaProcesso1.setCodigoIBGEMunicipioForum( abrangenciaProcesso.getCodigoIBGEMunicipioForum() );
        abrangenciaProcesso1.setNumeroVara( abrangenciaProcesso.getNumeroVara() );
        abrangenciaProcesso1.setOrgaoJulgador( abrangenciaProcesso.getOrgaoJulgador() );

        return abrangenciaProcesso1;
    }

    protected br.jus.pdpj.previdenciario.models.dtos.input.intimacaojudicial.Sentenca sentencaToSentenca1(Sentenca sentenca) {
        if ( sentenca == null ) {
            return null;
        }

        br.jus.pdpj.previdenciario.models.dtos.input.intimacaojudicial.Sentenca sentenca1 = new br.jus.pdpj.previdenciario.models.dtos.input.intimacaojudicial.Sentenca();

        sentenca1.setTransitadoEmJulgado( sentenca.getTransitadoEmJulgado() );
        sentenca1.setAcordo( sentenca.getAcordo() );
        sentenca1.setDataInicioPrazo( sentenca.getDataInicioPrazo() );
        sentenca1.setDataFinalPrazo( sentenca.getDataFinalPrazo() );

        return sentenca1;
    }

    protected br.jus.pdpj.previdenciario.models.dtos.input.intimacaojudicial.ProcessoJudicial processoJudicialToProcessoJudicial1(ProcessoJudicial processoJudicial) {
        if ( processoJudicial == null ) {
            return null;
        }

        br.jus.pdpj.previdenciario.models.dtos.input.intimacaojudicial.ProcessoJudicial processoJudicial1 = new br.jus.pdpj.previdenciario.models.dtos.input.intimacaojudicial.ProcessoJudicial();

        processoJudicial1.setOrdem( processoJudicial.getOrdem() );
        processoJudicial1.setNumero( processoJudicial.getNumero() );
        processoJudicial1.setInstancia( processoJudicial.getInstancia() );
        processoJudicial1.setTitular( titularToTitular1( processoJudicial.getTitular() ) );
        processoJudicial1.setRepresentanteLegal( representanteLegalToRepresentanteLegal1( processoJudicial.getRepresentanteLegal() ) );
        processoJudicial1.setAbrangencia( abrangenciaProcessoToAbrangenciaProcesso1( processoJudicial.getAbrangencia() ) );
        processoJudicial1.setSentenca( sentencaToSentenca1( processoJudicial.getSentenca() ) );

        return processoJudicial1;
    }

    protected Beneficio beneficioToBeneficio1(br.jus.pdpj.previdenciario.models.entities.intimacaojudicial.Beneficio beneficio) {
        if ( beneficio == null ) {
            return null;
        }

        Beneficio beneficio1 = new Beneficio();

        beneficio1.setNb( beneficio.getNb() );
        beneficio1.setEspecie( beneficio.getEspecie() );
        beneficio1.setDataInicio( beneficio.getDataInicio() );
        beneficio1.setDataInicioPagamento( beneficio.getDataInicioPagamento() );
        beneficio1.setDataCessacao( beneficio.getDataCessacao() );
        if ( beneficio.getRendaMensalInicial() != null ) {
            beneficio1.setRendaMensalInicial( String.valueOf( beneficio.getRendaMensalInicial() ) );
        }
        beneficio1.setImplantacaoPadrao( beneficio.getImplantacaoPadrao() );
        beneficio1.setDataInicioIncapacidade( beneficio.getDataInicioIncapacidade() );
        beneficio1.setCid( beneficio.getCid() );
        beneficio1.setSeguradoEspecial( beneficio.getSeguradoEspecial() );

        return beneficio1;
    }
}
