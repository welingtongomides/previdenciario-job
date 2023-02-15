package br.jus.pdpj.previdenciario.models.mappers;

import java.util.HashMap;
import java.util.Map;

import org.mapstruct.Mapper;

import br.jus.pdpj.previdenciario.models.dtos.input.dossieprevidenciario.InputDossiePrevidenciario;
import br.jus.pdpj.previdenciario.models.entities.PedidoDossie;
import br.jus.pdpj.starter.base.IMapper;

@Mapper(componentModel = "spring")
public abstract class DossiePrevidenciarioMapper implements IMapper<PedidoDossie, InputDossiePrevidenciario> {

	@SuppressWarnings("serial")
	private Map<String, String> map = new HashMap<String, String>() {
		{
			put("cpf", "cpf");
		}
	};

	public Map<String, String> getMap() {
		return map;
	}

}
