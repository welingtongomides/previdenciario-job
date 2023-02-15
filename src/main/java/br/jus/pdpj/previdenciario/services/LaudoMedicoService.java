package br.jus.pdpj.previdenciario.services;

/**
 * 
 * @author Murillo Pontes
 *
 */
//@Service
@Deprecated
public class LaudoMedicoService extends PrevidenciarioBaseService {

//	private static final Logger logger = LoggerFactory.getLogger(LaudoMedicoService.class);
//
//	private DossieMedicoMapper dossieMedicoMapper = MapperFactory.build(DossieMedicoMapper.class);
//
//	@Value("${laudomedico-config.tamanhoMaximoElementos}")
//	private int tamanhoMaximoElementos;
//
//	@Autowired
//	private ILaudoMedicoApi dossieMedicoApi;
//
//	@Autowired
//	private PedidoDossieRepository repository;
//
//	/**
//	 * 
//	 * @param input
//	 * @return
//	 * @throws BusinessException
//	 * @throws JsonProcessingException
//	 * @throws JsonMappingException
//	 */
//	@Transactional
//	public EnvelopeResponse<LaudoSabiTOS> obterLaudomedico(InputLaudoMedico input)
//			throws BusinessException, JsonMappingException, JsonProcessingException {
//
//		PedidoDossie pedidoDossie = this.criarPedidoLaudoLaudo(input);
//
//		try {
//
//			ignoreCertificates();
//
//			ResponseEntity<LaudoSabiTOS> responseEntity = dossieMedicoApi.obterLaudoMedico(input.getCpf().toString(),
//					getBearerAccessToken());
//
//			if (responseEntity != null && responseEntity.getBody() != null) {
//
//				LaudoSabiTOS laudoSabiTOS = responseEntity.getBody();
//
//				laudoSabiTOS.setHistorioPedidosDossie(this.buscarHistoricoPedidosLaudoMedico(input));
//
//				if (input.getEmitirRelatorioPDF()) {
//					byte[] relatorio = (new ReportDossieMedicoManager()).fillReportLaudoMedico(laudoSabiTOS);
//					laudoSabiTOS.setRelatorioPrevidenciarioB64(Base64.getEncoder().encodeToString(relatorio));
//				}
//				return new EnvelopeResponse<LaudoSabiTOS>(laudoSabiTOS, responseEntity.getStatusCodeValue());
//
//			}
////				throw new BusinessException("obterDossiePrevidenciarioSincrono(...)" + responseEntity.getBody(),
////						responseEntity.getStatusCodeValue());
//			return new EnvelopeResponse<LaudoSabiTOS>(HttpStatus.NOT_FOUND.value(),
//					HttpStatus.NOT_FOUND.getReasonPhrase());
//
//		} catch (HttpClientErrorException | HttpServerErrorException e) {
//			logger.error(e.getMessage(), e);
//			salvarError(pedidoDossie, e);
//			throw new BusinessException(e.getResponseBodyAsString() + " Detail MSG [ " + e.getMessage() + " ]",
//					e.getRawStatusCode());
//
//		} catch (final FeignException e) {
//			salvarError(pedidoDossie, e);
//			return extrairMensagemFeignException(e);
//		}
//
//	}
//
//	@Transactional
//	private PedidoDossie criarPedidoLaudoLaudo(@NotNull InputLaudoMedico input) throws BusinessException {
//
//		PedidoDossie pedidoDossie = this.dossieMedicoMapper.toEntity(input);
//
//		pedidoDossie.setxPdpjCpfUsuarioOperado(getCpfUsuarioOperador());
//		pedidoDossie.setDataCriacao(new Date());
//		pedidoDossie.setAtivo(true);
//		pedidoDossie.setTipoRequisicao(TipoRequisicaoEnum.SINCRONO);
//
//		repository.save(pedidoDossie);
//
//		return pedidoDossie;
//	}
//
//	@Transactional
//	public void salvarError(PedidoDossie pedidoDossie, Exception e) {
//		pedidoDossie.setJsonResponse(e.getMessage());
//		pedidoDossie.setErrorChamada(true);
//		repository.save(pedidoDossie);
//	}
//
//	private LaudoSabiTOS.HistorioPedidosDossie buscarHistoricoPedidosLaudoMedico(@NotNull InputLaudoMedico dto) {
//
//		PedidoDossie pedidoDossieMedico = this.dossieMedicoMapper.toEntity(dto);
//
//		LaudoSabiTOS.HistorioPedidosDossie historioPedidosDossie = new LaudoSabiTOS.HistorioPedidosDossie();
//
//		List<PedidoDossie> listaDossieMedico = repository.findByCpfOrderByDataCriacaoDesc(pedidoDossieMedico.getCpf());
//
//		if (!listaDossieMedico.isEmpty()) {
//			historioPedidosDossie.setTotalPedidosRealizados(listaDossieMedico.size());
//			historioPedidosDossie
//					.setPedidos(listaDossieMedico.stream().limit(tamanhoMaximoElementos).collect(Collectors.toList()));
//
//		}
//
//		return historioPedidosDossie;
//	}

}
