package br.jus.pdpj.previdenciario.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.jus.pdpj.previdenciario.models.EnvelopeResponse;
import br.jus.pdpj.previdenciario.models.ProtocoloTO;
import br.jus.pdpj.previdenciario.models.dtos.PdpjInfoDTO;
import br.jus.pdpj.previdenciario.repositories.PedidoDossieRepository;
import br.jus.pdpj.previdenciario.services.DossieMedicoService;
import br.jus.pdpj.previdenciario.services.DossiePrevidenciarioService;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;

/**
 * @deprecated
 * @author murillo.marinho
 *
 */
//@RestController
//@RequestMapping("/pdpj")
public class PdpjRestController {

//	@Value("${pdpj.nomeServico}")
	private String nomeServico;

//	@Value("${pdpj.descricao}")
	private String descricao;

//	@Value("${pdpj.iconePequenoUrl}")
	private String iconePequenoUrl;

//	@Value("${pdpj.iconeGrandeUrl}")
	private String iconeGrandeUrl;
	
//	@Value("${pdpj.frontendUrl}")
	private String frontendUrl;

//	@Value("${pdpj.swaggerUrl}")
	private String swaggerUrl;

//	@Value("${pdpj.documentacaoUsuarioUrl}")
	private String documentacaoUsuarioUrl;

//	@Value("${pdpj.documentacaoTecnicaUrl}")
	private String documentacaoTecnicaUrl;

//	@Value("${eureka.instance.homePageUrl}")
	private String homePageUrl;

//	@Autowired
	private DossiePrevidenciarioService dossiePrevidenciarioService;

//	@Autowired
	private DossieMedicoService dossieMedicoService;

//	@Autowired
	private PedidoDossieRepository pedidoDossieRepository;

//	@ApiOperation(value = "Retorna as informações da aplicacação necessárias à integração com a Plataforma Digital do Poder Judiciário - PDPJ")
//	@ApiResponses({
//			@ApiResponse(code = 403, message = "Usuário não tem permissão para obter as informações do sistema.") })
//	@GetMapping(path = "/info")
	public PdpjInfoDTO obterInfo() {
		PdpjInfoDTO info = new PdpjInfoDTO();
		info.setNomeServico(nomeServico);
		info.setDescricao(descricao);
		info.setIconePequenoUrl(iconePequenoUrl);
		info.setIconeGrandeUrl(iconeGrandeUrl);
		info.setFrontendUrl(frontendUrl);
		info.setSwaggerUrl(swaggerUrl);
		info.setDocumentacaoTecnicaUrl(documentacaoTecnicaUrl);
		info.setDocumentacaoUsuarioUrl(documentacaoUsuarioUrl);
		info.setServicosDataPrevAtivos(obterStatusServicosDataPrev());
		return info;
	}

	private PdpjInfoDTO.ServicosDataPrevAtivos obterStatusServicosDataPrev() {

		PdpjInfoDTO.ServicosDataPrevAtivos servicosDataPrevAtivos = new PdpjInfoDTO.ServicosDataPrevAtivos();

		this.testaConexaoBancoDados(servicosDataPrevAtivos);

		this.testaGeracaoTokenDataPrev(servicosDataPrevAtivos);

		this.testaExecucaoDossieMedico(servicosDataPrevAtivos);

		this.testaExecucaoDossiPrevidenciario(servicosDataPrevAtivos);

		return servicosDataPrevAtivos;

	}

	private void testaExecucaoDossiPrevidenciario(PdpjInfoDTO.ServicosDataPrevAtivos servicosDataPrevAtivos) {
		try {

			EnvelopeResponse<ProtocoloTO> envelopeResponse = dossiePrevidenciarioService
					.obterStatusSolicitacao("549a2e41-6bd0-4a10-b3f7-4523b");

			if (envelopeResponse.getCode() == 200 || envelopeResponse.getCode() == 404) {
				servicosDataPrevAtivos.setDossiePrevidenciarioAtivo(1);
			} else {
				servicosDataPrevAtivos.setDossiePrevidenciarioAtivo(0);
			}

		} catch (Exception e) {
			servicosDataPrevAtivos.setDossiePrevidenciarioAtivo(0);
			e.printStackTrace();
		}
	}

	private void testaExecucaoDossieMedico(PdpjInfoDTO.ServicosDataPrevAtivos servicosDataPrevAtivos) {
		
		/*Abordagem que solicita um protocolo: DESATIVADO*/
//		try {
//			InputDossieMedico input = new InputDossieMedico();
//			input.setCpf("83428542720");
//			input.setNomeCliente("PDPJ-PrevidenciarioInfo");
//			EnvelopeResponse<ProtocoloTO> envelopeResponse = dossieMedicoService.obterDossieMedicoPorCpf(input);
//				
//			if (envelopeResponse.getError() == true) {
//				servicosDataPrevAtivos.setDossieMedicoAtivo(0);
//			} else {
//				servicosDataPrevAtivos.setDossieMedicoAtivo(1);
//			}
//
//		} catch (Exception e) {
//			servicosDataPrevAtivos.setDossieMedicoAtivo(0);
//			e.printStackTrace();
//		}
		
		try {

			EnvelopeResponse<ProtocoloTO> envelopeResponse = dossieMedicoService
					.obterStatusPorProtocolo("549a2e41-6bd0-4a10-b3f7-4523b");
			
			if (envelopeResponse.getCode() == 200 || envelopeResponse.getCode() == 404) {
				servicosDataPrevAtivos.setDossieMedicoAtivo(1);
			} else {
				servicosDataPrevAtivos.setDossieMedicoAtivo(0);
			}

		} catch (Exception e) {
			servicosDataPrevAtivos.setDossieMedicoAtivo(0);
			e.printStackTrace();
		}
		
	}

	private void testaGeracaoTokenDataPrev(PdpjInfoDTO.ServicosDataPrevAtivos servicosDataPrevAtivos) {
		try {
			
			String accessToken = dossiePrevidenciarioService.getBearerAccessToken(true);
						
			if (accessToken != null) {
				servicosDataPrevAtivos.setAccessTokeAtivo(1);
			} else {
				servicosDataPrevAtivos.setAccessTokeAtivo(0);
			}
		} catch (Exception e) {
			servicosDataPrevAtivos.setAccessTokeAtivo(0);
			e.printStackTrace();
		}
	}

	private void testaConexaoBancoDados(PdpjInfoDTO.ServicosDataPrevAtivos servicosDataPrevAtivos) {
		try {

			pedidoDossieRepository.count();
			servicosDataPrevAtivos.setBancoDadosAtivo(1);

		} catch (Exception e) {
			servicosDataPrevAtivos.setBancoDadosAtivo(0);
			e.printStackTrace();
		}
	}

}
