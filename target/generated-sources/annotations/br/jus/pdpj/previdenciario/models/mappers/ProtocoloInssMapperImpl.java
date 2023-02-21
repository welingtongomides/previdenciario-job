package br.jus.pdpj.previdenciario.models.mappers;

import br.jus.pdpj.previdenciario.enums.StatusDossieEnum;
import br.jus.pdpj.previdenciario.enums.TipoDossieEnum;
import br.jus.pdpj.previdenciario.models.ProtocoloTO;
import br.jus.pdpj.previdenciario.models.entities.ProtocoloDossie;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2023-02-21T16:02:58-0300",
    comments = "version: 1.3.1.Final, compiler: javac, environment: Java 18.0.1.1 (Oracle Corporation)"
)
@Component
public class ProtocoloInssMapperImpl extends ProtocoloInssMapper {

    @Override
    public ProtocoloTO toEntity(ProtocoloDossie model) {
        if ( model == null ) {
            return null;
        }

        ProtocoloTO protocoloTO = new ProtocoloTO();

        protocoloTO.setProtocolo( model.getProtocolo() );
        if ( model.getStatusDossie() != null ) {
            protocoloTO.setStatusDossie( model.getStatusDossie().name() );
        }
        if ( model.getTipoDossie() != null ) {
            protocoloTO.setTipoDossie( model.getTipoDossie().name() );
        }
        protocoloTO.setParametro( model.getParametro() );
        protocoloTO.setTipoParametro( model.getTipoParametro() );

        return protocoloTO;
    }

    @Override
    public ProtocoloDossie toModel(ProtocoloTO entity) {
        if ( entity == null ) {
            return null;
        }

        ProtocoloDossie protocoloDossie = new ProtocoloDossie();

        protocoloDossie.setProtocolo( entity.getProtocolo() );
        if ( entity.getStatusDossie() != null ) {
            protocoloDossie.setStatusDossie( Enum.valueOf( StatusDossieEnum.class, entity.getStatusDossie() ) );
        }
        if ( entity.getTipoDossie() != null ) {
            protocoloDossie.setTipoDossie( Enum.valueOf( TipoDossieEnum.class, entity.getTipoDossie() ) );
        }
        protocoloDossie.setParametro( entity.getParametro() );
        protocoloDossie.setTipoParametro( entity.getTipoParametro() );

        return protocoloDossie;
    }
}
