package br.jus.pdpj.previdenciario.models.mappers;

import br.jus.pdpj.previdenciario.models.dtos.input.intimacaojudicial.OutputIntimacaoJudicial;
import br.jus.pdpj.previdenciario.models.entities.intimacaojudicial.IntimacaoJudicial;
import br.jus.pdpj.previdenciario.models.entities.intimacaojudicial.ProtocoloIntimacao;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2023-02-21T16:02:58-0300",
    comments = "version: 1.3.1.Final, compiler: javac, environment: Java 18.0.1.1 (Oracle Corporation)"
)
@Component
public class DadosIntimacaoOutputMapperImpl extends DadosIntimacaoOutputMapper {

    @Override
    public OutputIntimacaoJudicial toEntity(IntimacaoJudicial model) {
        if ( model == null ) {
            return null;
        }

        OutputIntimacaoJudicial outputIntimacaoJudicial = new OutputIntimacaoJudicial();

        List<ProtocoloIntimacao> list = model.getProtocolos();
        if ( list != null ) {
            outputIntimacaoJudicial.setProtocolos( new ArrayList<ProtocoloIntimacao>( list ) );
        }
        outputIntimacaoJudicial.setId( model.getId() );
        outputIntimacaoJudicial.setServico( model.getServico() );
        outputIntimacaoJudicial.setDataTransitadoJulgado( model.getDataTransitadoJulgado() );
        outputIntimacaoJudicial.setOrigem( model.getOrigem() );
        outputIntimacaoJudicial.setCreation( model.getCreation() );

        return outputIntimacaoJudicial;
    }

    @Override
    public IntimacaoJudicial toModel(OutputIntimacaoJudicial entity) {
        if ( entity == null ) {
            return null;
        }

        IntimacaoJudicial intimacaoJudicial = new IntimacaoJudicial();

        intimacaoJudicial.setId( entity.getId() );
        intimacaoJudicial.setCreation( entity.getCreation() );
        List<ProtocoloIntimacao> list = entity.getProtocolos();
        if ( list != null ) {
            intimacaoJudicial.setProtocolos( new ArrayList<ProtocoloIntimacao>( list ) );
        }
        intimacaoJudicial.setDataTransitadoJulgado( entity.getDataTransitadoJulgado() );
        intimacaoJudicial.setOrigem( entity.getOrigem() );
        intimacaoJudicial.setServico( entity.getServico() );

        return intimacaoJudicial;
    }
}
