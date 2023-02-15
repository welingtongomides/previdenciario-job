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
    date = "2023-02-15T15:28:07-0300",
    comments = "version: 1.3.1.Final, compiler: Eclipse JDT (IDE) 1.4.100.v20220318-0906, environment: Java 17.0.3 (Eclipse Adoptium)"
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
    public IntimacaoJudicial toModel(OutputIntimacaoJudicial arg0) {
        if ( arg0 == null ) {
            return null;
        }

        IntimacaoJudicial intimacaoJudicial = new IntimacaoJudicial();

        intimacaoJudicial.setId( arg0.getId() );
        intimacaoJudicial.setCreation( arg0.getCreation() );
        List<ProtocoloIntimacao> list = arg0.getProtocolos();
        if ( list != null ) {
            intimacaoJudicial.setProtocolos( new ArrayList<ProtocoloIntimacao>( list ) );
        }
        intimacaoJudicial.setDataTransitadoJulgado( arg0.getDataTransitadoJulgado() );
        intimacaoJudicial.setOrigem( arg0.getOrigem() );
        intimacaoJudicial.setServico( arg0.getServico() );

        return intimacaoJudicial;
    }
}
