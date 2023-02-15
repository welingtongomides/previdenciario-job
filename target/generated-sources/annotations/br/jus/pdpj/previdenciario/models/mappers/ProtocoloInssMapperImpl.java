package br.jus.pdpj.previdenciario.models.mappers;

import br.jus.pdpj.previdenciario.enums.StatusDossieEnum;
import br.jus.pdpj.previdenciario.enums.TipoDossieEnum;
import br.jus.pdpj.previdenciario.models.ProtocoloTO;
import br.jus.pdpj.previdenciario.models.entities.ProtocoloDossie;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2023-02-15T12:52:58-0300",
    comments = "version: 1.3.1.Final, compiler: Eclipse JDT (IDE) 1.4.100.v20220318-0906, environment: Java 17.0.3 (Eclipse Adoptium)"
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
    public ProtocoloDossie toModel(ProtocoloTO arg0) {
        if ( arg0 == null ) {
            return null;
        }

        ProtocoloDossie protocoloDossie = new ProtocoloDossie();

        protocoloDossie.setProtocolo( arg0.getProtocolo() );
        if ( arg0.getStatusDossie() != null ) {
            protocoloDossie.setStatusDossie( Enum.valueOf( StatusDossieEnum.class, arg0.getStatusDossie() ) );
        }
        if ( arg0.getTipoDossie() != null ) {
            protocoloDossie.setTipoDossie( Enum.valueOf( TipoDossieEnum.class, arg0.getTipoDossie() ) );
        }
        protocoloDossie.setParametro( arg0.getParametro() );
        protocoloDossie.setTipoParametro( arg0.getTipoParametro() );

        return protocoloDossie;
    }
}
