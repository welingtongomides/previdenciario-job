package br.jus.pdpj.previdenciario.models.mappers;

import java.util.HashMap;
import java.util.Map;

import org.mapstruct.Mapper;

import br.jus.pdpj.previdenciario.models.ProtocoloTO;
import br.jus.pdpj.previdenciario.models.entities.ProtocoloDossie;
import br.jus.pdpj.starter.base.IMapper;

@Mapper(componentModel = "spring")
public abstract class ProtocoloInssMapper implements IMapper<ProtocoloTO, ProtocoloDossie> {

	@SuppressWarnings("serial")
	private Map<String, String> map = new HashMap<String, String>() {
		{
		}
	};

	public Map<String, String> getMap() {
		return map;
	}
}
