package br.jus.pdpj.previdenciario.services;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

import javax.persistence.criteria.Join;
import javax.persistence.criteria.JoinType;
import javax.persistence.criteria.Order;
import javax.persistence.criteria.Predicate;
import javax.validation.constraints.NotNull;

import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.convert.QueryByExamplePredicateBuilder;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import br.jus.pdpj.commons.builders.DomainEventMessageBuilder;
import br.jus.pdpj.commons.models.dtos.amqp.DomainEventMessage;
import br.jus.pdpj.commons.models.enums.InstanciaJusticaEnum;
import br.jus.pdpj.commons.models.enums.NivelSigiloEnum;
import br.jus.pdpj.commons.models.enums.TribunalEnum;
import br.jus.pdpj.commons.models.vo.DocumentoIdentificacao;
import br.jus.pdpj.commons.models.vo.PessoaSimples;
import br.jus.pdpj.previdenciario.enums.StatusDossieEnum;
import br.jus.pdpj.previdenciario.enums.TipoDossieEnum;
import br.jus.pdpj.previdenciario.models.DossieFiltro;
import br.jus.pdpj.previdenciario.models.EnvelopeResponse;
import br.jus.pdpj.previdenciario.models.entities.PedidoDossie;
import br.jus.pdpj.previdenciario.models.entities.ProtocoloDossie;
import br.jus.pdpj.previdenciario.repositories.PedidoDossieRepository;

@Service
public class PedidoDossieService extends PrevidenciarioBaseService {

	private static final Logger logger = LoggerFactory.getLogger(PedidoDossieService.class);
	
	@Autowired
	private ObjectMapper mapper;

	@Autowired
	private RabbitTemplate rabbitTemplate;

	@Autowired
	private PedidoDossieRepository repository;
	
	@Value("${pdpj.publishRabbitMQ.enabled}")
	private boolean publishRabbitMQ;
    
	@Value("${pdpj.publishRabbitMQ.messageAppName}")
	private String messageAppName;    


	/**
	 * @deprecated
	 * @param flagAtivo
	 * @param statusDossie
	 * @param tipo
	 * @return
	 */
	public List<PedidoDossie> find(@NotNull Boolean flagAtivo, @NotNull StatusDossieEnum statusDossie,
			TipoDossieEnum tipo) {
		return this.findBy(tipo, flagAtivo, null, statusDossie);
	}
	
	// TODO manter
	public List<PedidoDossie> find(@NotNull Boolean flagAtivo, @NotNull List<StatusDossieEnum> statusDossies,
			TipoDossieEnum tipo) {
		return this.findBy(tipo, flagAtivo, statusDossies);
	}

	// TODO manter
	public void save(@NotNull PedidoDossie pedidoDossie, boolean flush) {
		if (flush) {			
			repository.saveAndFlush(pedidoDossie);
			return;
		}
		repository.save(pedidoDossie);
	}

	/**
	 * @deprecated
	 * @param cpf
	 * @param tipo
	 * @param xPdpjCpfUsuarioOperado
	 * @param statusDossie
	 * @return
	 */
	public PedidoDossie find(@NotNull String cpf, @NotNull TipoDossieEnum tipo, String xPdpjCpfUsuarioOperado, StatusDossieEnum statusDossie) {
				
		PedidoDossie filtro = new PedidoDossie();

		ExampleMatcher matcher = ExampleMatcher.matching().withNullHandler(ExampleMatcher.NullHandler.IGNORE)
				.withStringMatcher(ExampleMatcher.StringMatcher.CONTAINING).withIgnoreCase().withIgnoreNullValues();

		Specification<PedidoDossie> spec = getSpecFrom(cpf, tipo, xPdpjCpfUsuarioOperado, true, statusDossie,
				Example.of(filtro, matcher));

		return repository.findOne(spec).orElse(null);
		
	}
	
	private Specification<PedidoDossie> getSpecFrom(@NotNull String cpf, @NotNull TipoDossieEnum tipo, String xPdpjCpfUsuarioOperado, 
			@NotNull Boolean flagAtivo, StatusDossieEnum statusDossie, Example<PedidoDossie> example) {

		return (Specification<PedidoDossie>) (root, query, builder) -> {
			final List<Predicate> predicates = new ArrayList<>();

			predicates.add(builder.equal(root.get("ativo"), flagAtivo));
			predicates.add(builder.equal(root.get("cpf"), cpf));
			predicates.add(builder.equal(root.get("tipo"), tipo));

			Join<PedidoDossie, ProtocoloDossie> pedidoProtocolo = root.join("protocolos", JoinType.INNER);
			
			predicates.add(builder.equal(pedidoProtocolo.get("parametro"), cpf));
			predicates.add(builder.equal(pedidoProtocolo.get("active"), flagAtivo));
			
//			predicates.add(builder.equal(pedidoProtocolo.get("statusDossie"), statusDossie));	
			
			if (!StatusDossieEnum.AGUARDANDO_PROCESSAMENTO.equals(statusDossie)) {
				predicates.add(builder.equal(root.get("xPdpjCpfUsuarioOperado"), xPdpjCpfUsuarioOperado));
				predicates.add(builder.equal(pedidoProtocolo.get("xPdpjCpfUsuarioOperado"), xPdpjCpfUsuarioOperado));
			} else {
				Predicate predicateForAguardandoProcessamento = builder.equal(pedidoProtocolo.get("statusDossie"), statusDossie);
				Predicate predicateForProcessando = builder.equal(pedidoProtocolo.get("statusDossie"), StatusDossieEnum.PROCESSANDO);
				Predicate AguardandoOrProcessando = builder.or(predicateForAguardandoProcessamento, predicateForProcessando);
				predicates.add(AguardandoOrProcessando);	
			}
						
			predicates.add(QueryByExamplePredicateBuilder.getPredicate(root, builder, example));

			return builder.and(predicates.toArray(new Predicate[predicates.size()]));
		};
	}

	public PedidoDossie findBy(@NotNull Boolean flagAtivo, @NotNull String protocolo,
			@NotNull TipoDossieEnum tipo) {

		PedidoDossie filtro = new PedidoDossie();

		ExampleMatcher matcher = ExampleMatcher.matching().withNullHandler(ExampleMatcher.NullHandler.IGNORE)
				.withStringMatcher(ExampleMatcher.StringMatcher.CONTAINING).withIgnoreCase().withIgnoreNullValues();

		Specification<PedidoDossie> spec = getSpecFrom(tipo, flagAtivo, protocolo, null, Example.of(filtro, matcher));

		return repository.findOne(spec).orElse(null);
	}
	
	// TODO manter
	private List<PedidoDossie> findBy(@NotNull TipoDossieEnum tipo, @NotNull Boolean flagAtivo,
			@NotNull List<StatusDossieEnum> statusDossies) {
		
		PedidoDossie filtro = new PedidoDossie();

		ExampleMatcher matcher = ExampleMatcher.matching().withNullHandler(ExampleMatcher.NullHandler.IGNORE)
				.withStringMatcher(ExampleMatcher.StringMatcher.CONTAINING).withIgnoreCase().withIgnoreNullValues();

		Specification<PedidoDossie> spec = getSpecFrom(tipo, flagAtivo, statusDossies, Example.of(filtro, matcher));

		return repository.findAll(spec);
	}
	
	private Specification<PedidoDossie> getSpecFrom(@NotNull TipoDossieEnum tipo, @NotNull Boolean flagAtivo, 
			@NotNull List<StatusDossieEnum> statusDossies, Example<PedidoDossie> example) {						

		return (Specification<PedidoDossie>) (root, query, builder) -> {
			final List<Predicate> predicates = new ArrayList<>();

			predicates.add(builder.equal(root.get("ativo"), flagAtivo));

			predicates.add(builder.equal(root.get("tipo"), tipo));

			Join<PedidoDossie, ProtocoloDossie> pedidoProtocolo = root.join("protocolos", JoinType.INNER);
			
			Predicate predicateForAguardandoProcessamento = builder.in(pedidoProtocolo.get("statusDossie")).value(statusDossies);
			Predicate predicateForProtocolo = builder.equal(pedidoProtocolo.get("active"), flagAtivo);
			
			predicates.add(predicateForProtocolo);
			predicates.add(predicateForAguardandoProcessamento);
			
			
			predicates.add(QueryByExamplePredicateBuilder.getPredicate(root, builder, example));

			return builder.and(predicates.toArray(new Predicate[predicates.size()]));
		};
	}

	public List<PedidoDossie> findBy(@NotNull TipoDossieEnum tipo, @NotNull Boolean flagAtivo,
			String protocolo, StatusDossieEnum statusDossie) {

		PedidoDossie filtro = new PedidoDossie();

		ExampleMatcher matcher = ExampleMatcher.matching().withNullHandler(ExampleMatcher.NullHandler.IGNORE)
				.withStringMatcher(ExampleMatcher.StringMatcher.CONTAINING).withIgnoreCase().withIgnoreNullValues();

		Specification<PedidoDossie> spec = getSpecFrom(tipo, flagAtivo, protocolo, statusDossie,
				Example.of(filtro, matcher));

		return repository.findAll(spec);
	}

	private Specification<PedidoDossie> getSpecFrom(@NotNull TipoDossieEnum tipo, @NotNull Boolean flagAtivo,
			String protocolo, StatusDossieEnum statusDossie, Example<PedidoDossie> example) {

		return (Specification<PedidoDossie>) (root, query, builder) -> {
			final List<Predicate> predicates = new ArrayList<>();

			predicates.add(builder.equal(root.get("ativo"), flagAtivo));

			predicates.add(builder.equal(root.get("tipo"), tipo));

			Join<PedidoDossie, ProtocoloDossie> pedidoProtocolo = root.join("protocolos", JoinType.INNER);

			if (protocolo != null) {
				predicates.add(builder.equal(pedidoProtocolo.get("protocolo"), protocolo));
			}

			if (statusDossie != null) {
				predicates.add(builder.equal(pedidoProtocolo.get("statusDossie"), statusDossie));
			}
			
			predicates.add(builder.equal(pedidoProtocolo.get("active"), flagAtivo));
			
			if (StatusDossieEnum.AGUARDANDO_PROCESSAMENTO.equals(statusDossie)) {
								
				Predicate predicateForAguardandoProcessamento = builder.equal(pedidoProtocolo.get("statusDossie"), statusDossie);
				Predicate predicateForProcessando = builder.equal(pedidoProtocolo.get("statusDossie"), StatusDossieEnum.PROCESSANDO);
				
				Predicate aguardandoOrProcessando = builder.or(predicateForAguardandoProcessamento, predicateForProcessando);
				
				predicates.add(aguardandoOrProcessando);
			}

			predicates.add(QueryByExamplePredicateBuilder.getPredicate(root, builder, example));

			return builder.and(predicates.toArray(new Predicate[predicates.size()]));
		};
	}

	/**
	 * @deprecated
	 * @param page
	 * @param size
	 * @param dossieFiltro
	 * @return
	 */
	public Page<PedidoDossie> pesquisaPaginada(int page, int size, DossieFiltro dossieFiltro) {

		PedidoDossie filtro = new PedidoDossie();

		ExampleMatcher matcher = ExampleMatcher.matching().withNullHandler(ExampleMatcher.NullHandler.IGNORE)
				.withStringMatcher(ExampleMatcher.StringMatcher.CONTAINING).withIgnoreCase().withIgnoreNullValues();

		Specification<PedidoDossie> spec = getSpecFrom(dossieFiltro, Example.of(filtro, matcher));

		Pageable pageable = PageRequest.of(page, size);

		return repository.findAll(spec, pageable);

	}

	private Specification<PedidoDossie> getSpecFrom(DossieFiltro dossieFiltro, Example<PedidoDossie> example) {

		return (Specification<PedidoDossie>) (root, query, builder) -> {
			final List<Predicate> predicates = new ArrayList<>();

			predicates.add(builder.equal(root.get("ativo"), true));

			predicates.add(builder.equal(root.get("xPdpjCpfUsuarioOperado"), getCpfUsuarioOperador()));

			if (dossieFiltro.getDataCriacaoInicial() != null) {
				predicates.add(
						builder.greaterThanOrEqualTo(root.get("dataCriacao"), dossieFiltro.getDataCriacaoInicial()));
			}

			if (dossieFiltro.getDataCriacaoFinal() != null) {
				predicates.add(
						builder.lessThanOrEqualTo(root.get("dataCriacao"), dossieFiltro.getDataCriacaoFinal()));
			}

//			if (dossieFiltro.getDataEntregaResposta() != null) {
//				predicates.add(builder.greaterThanOrEqualTo(root.get("dataEntregaResposta"),
//						dossieFiltro.getDataEntregaResposta()));
//				predicates.add(builder.lessThanOrEqualTo(root.get("dataEntregaResposta"),
//						dossieFiltro.getDataEntregaResposta()));
//			}

			if (dossieFiltro.getTipo() != null) {
				predicates.add(builder.equal(root.get("tipo"), dossieFiltro.getTipo()));
			}

			if (dossieFiltro.getRoutingKey() != null) {
				predicates.add(builder.equal(root.get("routingKey"), dossieFiltro.getRoutingKey()));
			}

			if (dossieFiltro.getStatusDossie() != null || dossieFiltro.getParametro() != null) {
				
				Join<PedidoDossie, ProtocoloDossie> pedidoProtocolo = root.join("protocolos", JoinType.INNER);
				
				if (dossieFiltro.getStatusDossie() != null) {
					predicates.add(builder.equal(pedidoProtocolo.get("statusDossie"), dossieFiltro.getStatusDossie()));
				}
				
				if (dossieFiltro.getParametro() != null) {
					predicates.add(builder.equal(pedidoProtocolo.get("parametro"), dossieFiltro.getParametro()));
				}
				
			}
			
			//Ordenando registros por id decrescente
			List<Order> orderList = new ArrayList<Order>();
			orderList.add(builder.desc(root.get("id")));
			query.orderBy(orderList);

			predicates.add(QueryByExamplePredicateBuilder.getPredicate(root, builder, example));

			return builder.and(predicates.toArray(new Predicate[predicates.size()]));
		};
	}

	// TODO manter
	private String realizarNotificaoDossie(String urlDownload, String eventName, String documentoIdentificacao, String numeroProcesso) {

		try {
			
			DomainEventMessage message = DomainEventMessageBuilder.instance("").withAppName(messageAppName)
					.withAppVersion("1.0").withPayload(urlDownload).withEventName(eventName)
					.withInstanciaTribunalAcao(TribunalEnum.CNJ, InstanciaJusticaEnum.NAO_SE_APLICA, "NÃO SE APLICA")
					.withAutor(new PessoaSimples(UUID.randomUUID(), "previdenciario.userSystem",
							new DocumentoIdentificacao("CPF", StringUtils.leftPad(documentoIdentificacao, 11, "0"))))
					.withNivelSigiloEvento(NivelSigiloEnum.SIGILO_MEDIO)
					.withNumeroUnicoProcesso(numeroProcesso).build();

			System.out.println(" ################# ...PUBLISHING RABBITMQ... ################# ");
			sendMessage(message);
			System.out.println(" ################# ...DONE... ################# ");
			
			return message.getRoutingKey();

		} catch (Exception e) {
			logger.error(e.getMessage(), e);
			return null;
		}

	}

	private void sendMessage(DomainEventMessage message) {
		try {
			String json = this.mapper.writeValueAsString(message);
			this.rabbitTemplate.convertAndSend(message.getRoutingKey(), json, m -> {
				m.getMessageProperties().setContentType("application/json");
				return m;
			});
		} catch (Exception e) {
			logger.error(e.getMessage(), e);
//              throw new ErroInternoException("Erro ao tentar converter a mensagem em uma String em formato JSON. Mensagem do erro: "+e.getMessage(), e);
		}
	}

	// TODO manter
	@Transactional
	public void salvarErrorAoRealizarUmPedidoDossie(PedidoDossie pedidoDossie, Exception e)   {
		
		/*
		 * Cria novo protocolo com base no protocolo ativo e persiste na base com o status antes 
		 * do retorno da Exception. 
		 * */
		ProtocoloDossie protocoloDossieNovo = new ProtocoloDossie();
		try {
			BeanUtils.copyProperties(protocoloDossieNovo, pedidoDossie.getProtocoloDossieAtivo()); // pedidoDossie.getProtocoloDossieAtivo();
		} catch (Exception ex) {
			logger.error(ex.getMessage(), ex);
		}
		protocoloDossieNovo.setId(null);
		 
		
		//String json = Util.stringToJsonString(e.getMessage());
		String json = e.getMessage();

		/*Captura atual status do dossie para persistir na base para futura consultas*/
		StatusDossieEnum statusDossie = pedidoDossie.getProtocoloDossieAtivo().getStatusDossie();

		pedidoDossie.getProtocoloDossieAtivo();
		pedidoDossie.setJsonResponse(json);
		pedidoDossie.setErrorChamada(true);
		
		/*
		 * Seta protocolos ativos como inativo atualizando seu status para PROCESADO_COM_ERROR_PDPJ
		 * */
		pedidoDossie.getProtocolos().stream().filter(pd -> pd.getActive() == true).forEach(protocoloDossie -> {
			protocoloDossie.setActive(false);
			protocoloDossie.setStatusDossie(StatusDossieEnum.PROCESSADO_COM_ERROR_PDPJ);
		});

		// atualiza o novo protocolo para se reprocessado.
		protocoloDossieNovo.setStatusDossie(statusDossie);
		protocoloDossieNovo.setActive(true);
		protocoloDossieNovo.setCreation(new Date());
		pedidoDossie.addProtocoloDossie(protocoloDossieNovo);
		
		repository.save(pedidoDossie);
		
	}

	// TODO manter
	@Transactional
	public void publicarMessagemRabbitMQAtualizaStatusPedido(PedidoDossie pedidoDossie, EnvelopeResponse<?> dossie,
			String eventName) {
		
		String routingKey = null;
		
		ObjectMapper mapper = new ObjectMapper();
		try {
			
			String json = mapper.writeValueAsString(dossie.getBody());
			pedidoDossie.setJsonResponse(json);
			
//			String urlDownload = armazenarDocumentoRepositorio(json, "application/json");
//			
//			if (publishRabbitMQ) {			
//				routingKey = realizarNotificaoDossie(urlDownload, eventName, pedidoDossie.getCpf(), pedidoDossie.getNumeroProcesso());	
//			}

			pedidoDossie.setDataEntregaResposta(new Date());
			pedidoDossie.setRoutingKey(routingKey);		
			pedidoDossie.getProtocoloDossieAtivo().setStatusDossie(StatusDossieEnum.PROCESSADO_ENTREGUE);
			
			pedidoDossie.setErrorChamada(false);
			repository.saveAndFlush(pedidoDossie);
			
			
		} catch (JsonProcessingException e) {//| IllegalAccessException e
			logger.error(e.getMessage(), e);
		}		
	} 
	
	
	public ProtocoloDossie createProtocol(PedidoDossie pedidoDossie, StatusDossieEnum status, TipoDossieEnum type, String protocolo) {
		ProtocoloDossie protocoloDossie = new ProtocoloDossie();
		protocoloDossie.setTipoParametro("CPF");
		protocoloDossie.setTipoDossie(type);
		protocoloDossie.setProtocolo(protocolo);
		protocoloDossie.setActive(true);
		protocoloDossie.setParametro(pedidoDossie.getCpf());
		protocoloDossie.setCreation(new Date());
		protocoloDossie.setxPdpjCpfUsuarioOperado(pedidoDossie.getxPdpjCpfUsuarioOperado());
		protocoloDossie.setxPdpjCpfUsuarioAutenticado(pedidoDossie.getxPdpjCpfUsuarioAutenticado());
		protocoloDossie.setStatusDossie(status);
		return protocoloDossie;
	}
}
