package br.jus.pdpj.previdenciario.models.mappers;

import java.util.HashMap;
import java.util.Map;

import org.mapstruct.Mapper;

import br.jus.pdpj.previdenciario.models.dtos.input.intimacaojudicial.OutputIntimacaoJudicial;
import br.jus.pdpj.previdenciario.models.entities.intimacaojudicial.IntimacaoJudicial;
import br.jus.pdpj.starter.base.IMapper;

@Mapper(componentModel = "spring")
public abstract class DadosIntimacaoOutputMapper implements IMapper<OutputIntimacaoJudicial, IntimacaoJudicial> {

	@SuppressWarnings("serial")
	private Map<String, String> map = new HashMap<String, String>() {
		{
			put("urlDownloadSentenca", "urlDownloadSentenca");
			put("sentencaBase64", "sentencaBase64");
			put("dataTransitadoJulgado", "dataTransitadoJulgado");
			put("creation", "creation");
			
			put("origem", "origem");
			put("servico", "servico");
			put("processo", "processo");
			put("beneficio", "beneficio");
		}
	};
	
	public Map<String, String> getMap() {
		return map;
	}

//	@Mapping(source = "origem", target = "origem")
//	@Mapping(source = "servico", target = "servico")	
//	@Mapping(source = "processo", target = "processo")
//	@Mapping(source = "beneficio", target = "beneficio")
//	public abstract InputIntimacaoJudicial toEntity(DadosIntimacao dadosIntimacao,
//			InputIntimacaoJudicial inputIntimacaoJudicial);

}
