package br.jus.pdpj.previdenciario.models.mappers;

import br.jus.pdpj.previdenciario.models.dtos.input.dossieprevidenciario.InputDossiePrevidenciario;
import br.jus.pdpj.previdenciario.models.entities.PedidoDossie;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2023-02-21T16:02:58-0300",
    comments = "version: 1.3.1.Final, compiler: javac, environment: Java 18.0.1.1 (Oracle Corporation)"
)
@Component
public class DossiePrevidenciarioMapperImpl extends DossiePrevidenciarioMapper {

    @Override
    public PedidoDossie toEntity(InputDossiePrevidenciario model) {
        if ( model == null ) {
            return null;
        }

        PedidoDossie pedidoDossie = new PedidoDossie();

        pedidoDossie.setCpf( model.getCpf() );
        pedidoDossie.setNumeroProcesso( model.getNumeroProcesso() );

        return pedidoDossie;
    }

    @Override
    public InputDossiePrevidenciario toModel(PedidoDossie entity) {
        if ( entity == null ) {
            return null;
        }

        InputDossiePrevidenciario inputDossiePrevidenciario = new InputDossiePrevidenciario();

        inputDossiePrevidenciario.setCpf( entity.getCpf() );
        inputDossiePrevidenciario.setNumeroProcesso( entity.getNumeroProcesso() );

        return inputDossiePrevidenciario;
    }
}
