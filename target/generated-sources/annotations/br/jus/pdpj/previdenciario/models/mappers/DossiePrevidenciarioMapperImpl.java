package br.jus.pdpj.previdenciario.models.mappers;

import br.jus.pdpj.previdenciario.models.dtos.input.dossieprevidenciario.InputDossiePrevidenciario;
import br.jus.pdpj.previdenciario.models.entities.PedidoDossie;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2023-02-15T15:28:07-0300",
    comments = "version: 1.3.1.Final, compiler: Eclipse JDT (IDE) 1.4.100.v20220318-0906, environment: Java 17.0.3 (Eclipse Adoptium)"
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
    public InputDossiePrevidenciario toModel(PedidoDossie arg0) {
        if ( arg0 == null ) {
            return null;
        }

        InputDossiePrevidenciario inputDossiePrevidenciario = new InputDossiePrevidenciario();

        inputDossiePrevidenciario.setCpf( arg0.getCpf() );
        inputDossiePrevidenciario.setNumeroProcesso( arg0.getNumeroProcesso() );

        return inputDossiePrevidenciario;
    }
}
