package br.jus.pdpj.previdenciario.models.mappers;

import br.jus.pdpj.previdenciario.models.dtos.input.dossiemedico.InputDossieMedico;
import br.jus.pdpj.previdenciario.models.entities.PedidoDossie;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2023-02-21T16:02:58-0300",
    comments = "version: 1.3.1.Final, compiler: javac, environment: Java 18.0.1.1 (Oracle Corporation)"
)
@Component
public class DossieMedicoMapperImpl extends DossieMedicoMapper {

    @Override
    public PedidoDossie toEntity(InputDossieMedico model) {
        if ( model == null ) {
            return null;
        }

        PedidoDossie pedidoDossie = new PedidoDossie();

        pedidoDossie.setCpf( model.getCpf() );
        pedidoDossie.setNumeroProcesso( model.getNumeroProcesso() );

        return pedidoDossie;
    }

    @Override
    public InputDossieMedico toModel(PedidoDossie entity) {
        if ( entity == null ) {
            return null;
        }

        InputDossieMedico inputDossieMedico = new InputDossieMedico();

        inputDossieMedico.setCpf( entity.getCpf() );
        inputDossieMedico.setNumeroProcesso( entity.getNumeroProcesso() );

        return inputDossieMedico;
    }
}
