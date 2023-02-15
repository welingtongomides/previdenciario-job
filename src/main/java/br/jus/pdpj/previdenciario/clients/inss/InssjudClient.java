package br.jus.pdpj.previdenciario.clients.inss;

// @Component
public class InssjudClient {

//	@Autowired(required=true)
//	private WebClient webClient;

//	@Autowired
//	private InssjudProperties inssjudProperties;
//
//	@Autowired
//	private ObjectMapper mapper;
//
//	private Logger log = LoggerFactory.getLogger(this.getClass());
//
//	public ProtocoloDemanda createDemanda(InputOrdemJudicial demanda) {
//		demanda.setOrigem(inssjudProperties.getAplicacao());
//
//		try {
//			log.debug(mapper.writeValueAsString(demanda));
//		} catch (JsonProcessingException e) {
//			e.printStackTrace();
//		}
//
//		if (this.inssjudProperties.getMock()) {
//			log.debug("THIS IS A MOCKED RESPONSE!!!");
//			return this.buildMockResponse(demanda);
//		}
//
//		ProtocoloDemanda response = WebClient.create().post().uri(this.demandaEndpoint()).bodyValue(demanda)
//				.attributes(ServletOAuth2AuthorizedClientExchangeFilterFunction.clientRegistrationId("inssjud"))
//				.attribute("PASSWORD", null).attribute("USER", null).retrieve().bodyToMono(ProtocoloDemanda.class)
//				.onErrorResume(WebClientResponseException.class, ex -> {
//					Mono<ProtocoloDemanda> monoFallback = Mono.empty();
//					try {
//						if (ex.getStatusCode().value() == 400) {
//							ProtocoloDemanda protocoloErro = mapper.readValue(ex.getResponseBodyAsByteArray(),
//									ProtocoloDemanda.class);
//							monoFallback = Mono
//									.error(new BusinessException(protocoloErro.getErro().getMensagem()));
//						} else {
//							monoFallback = Mono
//									.error(new BusinessException(ex.getResponseBodyAsString()));
//						}
//						log.error(ex.getResponseBodyAsString());
//					} catch (IOException e) {
//						log.error(e.getLocalizedMessage());
//						e.printStackTrace();
//					}
//
//					return monoFallback;
//				}).block();
//
//		return response;
//	}
//
//	private String demandaEndpoint() {
//		return this.inssjudProperties.getApiUrl() + "/" + this.inssjudProperties.getVersion() + "/demanda";
//	}
//
//	private ProtocoloDemanda buildMockResponse(InputOrdemJudicial demanda) {
//		ProtocoloDemanda protocoloDemanda = new ProtocoloDemanda();
//
//		protocoloDemanda.setNumero(UUID.randomUUID().toString());
//		protocoloDemanda.setNumeroProcesso(demanda.getInputProcessoJudicial().getNumero());
//		protocoloDemanda.setOrdem(1L);
//		protocoloDemanda.setStatus(StatusDemandaEnum.ORDEM_CUMPRIDA);
//		protocoloDemanda.setTarefa(this.buildTarefa());
//
//		return protocoloDemanda;
//	}
//
//	private Tarefa buildTarefa() {
//		Tarefa tarefa = new Tarefa();
//
//		tarefa.setDataCessacao(new Date());
//		tarefa.setDataConclusao(new Date());
//		tarefa.setDataInicio(new Date());
//		tarefa.setDataInicioPagamentoRevisao(new Date());
//
//		return tarefa;
//	}
//
}
