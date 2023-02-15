package br.gov.dataprev.centralservice.util;

//import br.gov.dataprev.centralservice.cnis.extrato.to.ExtratoPrevidenciarioTO;
//import br.gov.dataprev.centralservice.to.ws.DadosConsultaTO;
//import br.gov.dataprev.centralservice.to.ws.v1.dec.ExtratoConsignacaoTO;
//import br.gov.dataprev.centralservice.to.ws.v1.sabi.LaudoSABITOS;
//import br.gov.dataprev.centralservice.to.ws.v1.sibe.hiscre.HistoricoCreditoCidadaoTO;
//import br.gov.dataprev.centralservice.v1.enums.Consultas;
//import net.sf.jasperreports.engine.JRException;
//import net.sf.jasperreports.engine.JasperExportManager;
//import net.sf.jasperreports.engine.JasperFillManager;
//import net.sf.jasperreports.engine.JasperPrint;
//import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;

public class JasperUtil {

//	public static byte[] gerarPdf(InputStream inputStreamRelatorioPrincipal, Consultas consulta,
//			DadosConsultaTO dadosConsultaTO, Map<String, Object> parametros) throws JRException {
//
////		parametros.put(Constants.TITULO, ConsultaTOUtil.obterTituloRelatorioPorConsulta(consulta));
////		parametros.put(Constants.LOGO_INSS, CentralServiceUtil.getLogoINSS());
////		parametros.put(Constants.ASSINATURA_PRESIDENTE, CentralServiceUtil.getAssinaturaPresidente());
////		parametros.put(Constants.LOCAL_DATA, CentralServiceUtil.getLocalEDataBrasilia());
////		parametros.put(Constants.DATE_TIME, DateUtils.formataData(new Date(), Constants.DATE_FORMAT_RELATORIO));
//
//		JRBeanCollectionDataSource jrBeanCollectionDataSource = retornaFonteDeDados(consulta, dadosConsultaTO);
//
//		JasperPrint jasperPrint = JasperFillManager.fillReport(inputStreamRelatorioPrincipal, parametros,
//				jrBeanCollectionDataSource);
//
//		return JasperExportManager.exportReportToPdf(jasperPrint);
//	}
//
//	// FIXME método utilizado apenas pelo CTC (O json retorna uma lista, e não um objeto encapsulador de lista)
//	public static byte[] gerarPdf(InputStream inputStreamRelatorioPrincipal, Consultas consulta,
//			Collection<? extends DadosConsultaTO> dadosConsultaTOs, Map<String, Object> parametros) throws JRException {
//
//		parametros.put(Constants.TITULO, ConsultaTOUtil.obterTituloRelatorioPorConsulta(consulta));
//		parametros.put(Constants.LOGO_INSS, CentralServiceUtil.getLogoINSS());
//		parametros.put(Constants.ASSINATURA_PRESIDENTE, CentralServiceUtil.getAssinaturaPresidente());
//		parametros.put(Constants.LOCAL_DATA, CentralServiceUtil.getLocalEDataBrasilia());
//		parametros.put(Constants.DATE_TIME, DateUtils.formataData(new Date(), Constants.DATE_FORMAT_RELATORIO));
//
//		JRBeanCollectionDataSource jrBeanCollectionDataSource = new JRBeanCollectionDataSource(dadosConsultaTOs);
//
//		JasperPrint jasperPrint = JasperFillManager.fillReport(inputStreamRelatorioPrincipal, parametros,
//				jrBeanCollectionDataSource);
//
//		return JasperExportManager.exportReportToPdf(jasperPrint);
//	}
//
//	private static JRBeanCollectionDataSource retornaFonteDeDados(Consultas consulta, DadosConsultaTO dadosConsultaTO) {
//		ArrayList<DadosConsultaTO> listaDados = new ArrayList<DadosConsultaTO>();
//		switch (consulta) {
//			case ATIVIDADES_CNIS:
//				if (dadosConsultaTO instanceof ExtratoPrevidenciarioTO) {
//					ExtratoPrevidenciarioTO extratoPrevidenciarioTO = (ExtratoPrevidenciarioTO) dadosConsultaTO;
//					listaDados.addAll(extratoPrevidenciarioTO.getListaAtividadesTO());
//				}
//				break;
//			case ATIVIDADES_CNIS_V2:
//				if (dadosConsultaTO instanceof br.gov.dataprev.centralservice.cnis.extrato.v2.to.ExtratoPrevidenciarioTO) {
//					br.gov.dataprev.centralservice.cnis.extrato.v2.to.ExtratoPrevidenciarioTO extratoPrevidenciarioTO = (br.gov.dataprev.centralservice.cnis.extrato.v2.to.ExtratoPrevidenciarioTO) dadosConsultaTO;
//					listaDados.addAll(extratoPrevidenciarioTO.getListaAtividadesTO());
//				}
//				break;
//			case DADOS_CADASTRAIS_CNIS:
//			case ELOS_CNIS:
//			case MICROFICHAS_CNIS:
//			case MICROFICHAS_CNIS_V2:
//			case REMUNERACOES_CNIS:
//			case REMUNERACOES_CNIS_V2:
//			case VINCULOS_CNIS:
//			case VINCULOS_CNIS_V2:
//			case REQUERIMENTOS_SIBE:
//			case SIMULADOR_TEMPO_CONTRIBUICAO:
//			case SIMULADOR_APOSENTADORIA:
//			case SIMULADOR_APOSENTADORIA_EC103:
//			case CRER_SABI:
//			case PESSOA_JURIDICA_CNIS:
//			case DECLARACAO_BENEFICIO:
//			case CARTA_CONCESSAO:
//			case REVISAO_ARTIGO_29:
//			case EXTRATO_IR:
//			case DRSCI:
//				listaDados.add(dadosConsultaTO);
//				break;
//			case EXTRATO_CONSIGNACOES:
//				if (dadosConsultaTO instanceof ExtratoConsignacaoTO) {
//					listaDados.addAll(((ExtratoConsignacaoTO) dadosConsultaTO).getListaExtratosConsignados());
//				}
//				break;
//			case LAUDOS_SABI:
//				if (dadosConsultaTO instanceof LaudoSABITOS) {
//					listaDados.addAll(((LaudoSABITOS) dadosConsultaTO).getListaLaudoSABITO());
//				}
//				break;
//			case HISTORICO_CREDITOS:
//				if (dadosConsultaTO instanceof HistoricoCreditoCidadaoTO) {
//					HistoricoCreditoCidadaoTO historicoCreditoCidadaoTO = (HistoricoCreditoCidadaoTO) dadosConsultaTO;
//					listaDados.addAll(historicoCreditoCidadaoTO.getCreditosTO());
//				}
//				break;
//			default:
//				break;
//		}
//		return new JRBeanCollectionDataSource(listaDados);
//	}
}
