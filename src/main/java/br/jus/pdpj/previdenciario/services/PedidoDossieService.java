package br.jus.pdpj.previdenciario.services;

import java.lang.reflect.InvocationTargetException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import javax.persistence.criteria.Join;
import javax.persistence.criteria.JoinType;
import javax.persistence.criteria.Predicate;
import javax.validation.constraints.NotNull;

import br.jus.pdpj.commons.utils.NumeroProcessoUtil;
import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.convert.QueryByExamplePredicateBuilder;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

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
import br.jus.pdpj.previdenciario.models.EnvelopeResponse;
import br.jus.pdpj.previdenciario.models.entities.PedidoDossie;
import br.jus.pdpj.previdenciario.models.entities.ProtocoloDossie;
import br.jus.pdpj.previdenciario.repositories.PedidoDossieRepository;
import br.jus.pdpj.previdenciario.repositories.ProtocoloDossieRepository;
import br.jus.pdpj.previdenciario.utils.Util;

@Service
public class PedidoDossieService extends PrevidenciarioBaseService {

	private static final Logger logger = LoggerFactory.getLogger(PedidoDossieService.class);

	@Autowired
	private RabbitTemplate rabbitTemplate;

	@Autowired
	private ObjectMapper mapper;

	@Autowired
	private PedidoDossieRepository repository;

	@Autowired
	private ProtocoloDossieRepository protocoloDossieRepository;

	public List<PedidoDossie> recuperarPedidosDossie(@NotNull Boolean flagAtivo,
			@NotNull List<StatusDossieEnum> statusDossies, TipoDossieEnum tipo) {
		return this.pesquisarPedidosDossiePor(tipo, flagAtivo, statusDossies);
	}

	public PedidoDossie pesquisarPedidosDossiePorProtocolo(@NotNull Boolean flagAtivo, @NotNull String protocolo,
			@NotNull TipoDossieEnum tipo) {

		PedidoDossie filtro = new PedidoDossie();

		ExampleMatcher matcher = ExampleMatcher.matching().withNullHandler(ExampleMatcher.NullHandler.IGNORE)
				.withStringMatcher(ExampleMatcher.StringMatcher.CONTAINING).withIgnoreCase().withIgnoreNullValues();

		Specification<PedidoDossie> spec = getSpecFrom(tipo, flagAtivo, protocolo, null, Example.of(filtro, matcher));

		return repository.findOne(spec).orElse(null);
	}

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    private void inativarProtocolosAnteriores(PedidoDossie pedidoDossie) {
        pedidoDossie.getProtocolos().stream().filter(pd -> pd.getActive() == true).forEach(protocoloDossie -> {
            protocoloDossie.setActive(false);
        });
        repository.saveAndFlush(pedidoDossie);
    }

	private List<PedidoDossie> pesquisarPedidosDossiePor(@NotNull TipoDossieEnum tipo, @NotNull Boolean flagAtivo,
			@NotNull List<StatusDossieEnum> statusDossies) {

		PedidoDossie filtro = new PedidoDossie();

		ExampleMatcher matcher = ExampleMatcher.matching().withNullHandler(ExampleMatcher.NullHandler.IGNORE)
				.withStringMatcher(ExampleMatcher.StringMatcher.CONTAINING).withIgnoreCase().withIgnoreNullValues();



        Specification<PedidoDossie> spec = getSpecFrom(tipo, flagAtivo, statusDossies, Example.of(filtro, matcher));


        PageRequest pageRequest = PageRequest.of(0, 2500, Sort.by(Sort.Direction.ASC, "id"));

        return repository.findAll(spec, pageRequest).getContent();
	}

	private Specification<PedidoDossie> getSpecFrom(@NotNull TipoDossieEnum tipo, @NotNull Boolean flagAtivo,
			@NotNull List<StatusDossieEnum> statusDossies, Example<PedidoDossie> example) {


        return (Specification<PedidoDossie>) (root, query, builder) -> {
			final List<Predicate> predicates = new ArrayList<>();

			predicates.add(builder.equal(root.get("ativo"), flagAtivo));

			predicates.add(builder.equal(root.get("tipo"), tipo));

			Join<PedidoDossie, ProtocoloDossie> pedidoProtocolo = root.join("protocolos", JoinType.INNER);

			Predicate predicateForAguardandoProcessamento = builder.in(pedidoProtocolo.get("statusDossie"))
					.value(statusDossies);
			Predicate predicateForProtocolo = builder.equal(pedidoProtocolo.get("active"), flagAtivo);



			predicates.add(predicateForProtocolo);
			predicates.add(predicateForAguardandoProcessamento);


			predicates.add(QueryByExamplePredicateBuilder.getPredicate(root, builder, example));

			return builder.and(predicates.toArray(new Predicate[predicates.size()]));
		};
	}

	public List<PedidoDossie> pesquisarPedidosDossiePor(@NotNull TipoDossieEnum tipo, @NotNull Boolean flagAtivo,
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

				Predicate predicateForAguardandoProcessamento = builder.equal(pedidoProtocolo.get("statusDossie"),
						statusDossie);
				Predicate predicateForProcessando = builder.equal(pedidoProtocolo.get("statusDossie"),
						StatusDossieEnum.PROCESSANDO);

				Predicate aguardandoOrProcessando = builder.or(predicateForAguardandoProcessamento,
						predicateForProcessando);

				predicates.add(aguardandoOrProcessando);

			}

			predicates.add(QueryByExamplePredicateBuilder.getPredicate(root, builder, example));

			return builder.and(predicates.toArray(new Predicate[predicates.size()]));
		};
	}

    @Transactional
    public void atualizarStatusAtivo(Long id) {
        protocoloDossieRepository.updateActiveStatusById(false, id);
    }



    @Transactional(propagation = Propagation.REQUIRED)
	public void salvarErrorAoRealizarUmPedidoDossie(PedidoDossie pedidoDossie, Exception e) {

		try {
			
			ProtocoloDossie novoProtocolo = new ProtocoloDossie();
			BeanUtils.copyProperties(novoProtocolo, pedidoDossie.getProtocoloDossieAtivo());

			novoProtocolo.setId(null);
			novoProtocolo.setStatusDossie(StatusDossieEnum.PROCESSADO_COM_ERROR_PDPJ);

            inativarProtocolosAnteriores(pedidoDossie);

			pedidoDossie.setJsonResponse(Util.stringToJsonString(e.getMessage()));
			pedidoDossie.setErrorChamada(true);

			novoProtocolo.setActive(true);
			novoProtocolo.setCreation(new Date());
			
			pedidoDossie.addProtocoloDossie(novoProtocolo);

			this.save(pedidoDossie, false);
			
		} catch (IllegalAccessException | InvocationTargetException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}

	}

    @Transactional(propagation = Propagation.REQUIRED)
	public void salvar(@NotNull PedidoDossie pedidoDossie, boolean flush) {
		if (flush) {
			repository.saveAndFlush(pedidoDossie);
			return;
		}
		repository.save(pedidoDossie);
	}

	public List<PedidoDossie> find(@NotNull Boolean flagAtivo, @NotNull List<StatusDossieEnum> statusDossies,
			TipoDossieEnum tipo) {
		return this.findBy(tipo, flagAtivo, statusDossies);
	}

    @Transactional(propagation = Propagation.REQUIRED)
	public void save(@NotNull PedidoDossie pedidoDossie, boolean flush) {
		if (flush) {
			repository.saveAndFlush(pedidoDossie);
			return;
		}
		repository.save(pedidoDossie);
	}

	private List<PedidoDossie> findBy(@NotNull TipoDossieEnum tipo, @NotNull Boolean flagAtivo,
			@NotNull List<StatusDossieEnum> statusDossies) {

		PedidoDossie filtro = new PedidoDossie();

		ExampleMatcher matcher = ExampleMatcher.matching().withNullHandler(ExampleMatcher.NullHandler.IGNORE)
				.withStringMatcher(ExampleMatcher.StringMatcher.CONTAINING).withIgnoreCase().withIgnoreNullValues();

		Specification<PedidoDossie> spec = getSpecFrom(tipo, flagAtivo, statusDossies, Example.of(filtro, matcher));

		return repository.findAll(spec);
	}

	public List<PedidoDossie> findBy(@NotNull TipoDossieEnum tipo, @NotNull Boolean flagAtivo, String protocolo,
			StatusDossieEnum statusDossie) {

		PedidoDossie filtro = new PedidoDossie();

		ExampleMatcher matcher = ExampleMatcher.matching().withNullHandler(ExampleMatcher.NullHandler.IGNORE)
				.withStringMatcher(ExampleMatcher.StringMatcher.CONTAINING).withIgnoreCase().withIgnoreNullValues();

		Specification<PedidoDossie> spec = getSpecFrom(tipo, flagAtivo, protocolo, statusDossie,
				Example.of(filtro, matcher));

		return repository.findAll(spec);
	}

	@Transactional
	public void criaProtocoloError(PedidoDossie pedidoDossie, Exception e) {

		ProtocoloDossie protocoloDossieNovo = new ProtocoloDossie();

		try {
			BeanUtils.copyProperties(protocoloDossieNovo, pedidoDossie.getProtocoloDossieAtivo()); // pedidoDossie.getProtocoloDossieAtivo();
		} catch (Exception ex) {
			logger.error(ex.getMessage(), ex);
		}

		protocoloDossieNovo.setId(null);

		pedidoDossie.setJsonResponse(e.getMessage());
		pedidoDossie.setErrorChamada(true);

		pedidoDossie.getProtocolos().stream().filter(pd -> pd.getActive() == true).forEach(protocoloDossie -> {
			protocoloDossie.setActive(false);
		});

		protocoloDossieNovo.setStatusDossie(StatusDossieEnum.PROCESSADO_COM_ERROR_PDPJ);
		protocoloDossieNovo.setActive(true);
		protocoloDossieNovo.setCreation(new Date());
		pedidoDossie.addProtocoloDossie(protocoloDossieNovo);

		repository.save(pedidoDossie);

	}

	@Transactional
	public void publicarMessagemRabbitMQAtualizaStatusPedido(PedidoDossie pedidoDossie, EnvelopeResponse<?> dossie,
			TribunalEnum tribunal, String eventName) {

		String routingKey = null;

		ObjectMapper mapper = new ObjectMapper();
		try {

			String json = mapper.writeValueAsString(dossie.getBody());
			pedidoDossie.setJsonResponse(json);

			var payLoad = createPayload(pedidoDossie.getNumeroProcesso(),
					pedidoDossie.getProtocoloDossieAtivo().getProtocolo());

			logger.info("Payload MessagemRabbitMQ: numeroProcesso '{}'", pedidoDossie.getNumeroProcesso());
			logger.info("Payload MessagemRabbitMQ: numeroProtocolo: '{}'",
					pedidoDossie.getProtocoloDossieAtivo().getProtocolo());
			logger.info("Payload MessagemRabbitMQ: eventName: '{}'", eventName);
			logger.info("Payload MessagemRabbitMQ: CPF: '{}'", pedidoDossie.getCpf());
			logger.info("Payload MessagemRabbitMQ: payload: {}", mapper.writeValueAsString(payLoad));

			routingKey = realizarNotificaoDossie(payLoad, tribunal, eventName, pedidoDossie.getxPdpjCpfUsuarioOperado(),
					pedidoDossie.getNumeroProcesso());

			pedidoDossie.setDataEntregaResposta(new Date());
			pedidoDossie.setRoutingKey(routingKey);
			pedidoDossie.getProtocoloDossieAtivo().setStatusDossie(StatusDossieEnum.PROCESSADO_ENTREGUE);

			pedidoDossie.setErrorChamada(false);
			repository.saveAndFlush(pedidoDossie);

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	protected static Map<String, Object> createPayload(String numeroProcesso, String protocolo) {
		try {
			var payload = Map.<String, Object>of("numeroProcesso", numeroProcesso, "numeroProtocolo", protocolo);

			return payload;
		} catch (Exception ignore) {
			return Map.of();
		}
	}

	private String realizarNotificaoDossie(Map<String, Object> payLoad, TribunalEnum tribunal, String eventName, String documentoIdentificacao,
			// private String realizarNotificaoDossie(String payLoad, String eventName,
			// String documentoIdentificacao,
			String numeroProcesso) {

        String jtr = NumeroProcessoUtil.getJtr(numeroProcesso);


        if(jtr.equals("401") && NumeroProcessoUtil.retiraMascaraNumeroProcesso(numeroProcesso).substring(16, 18).equals("38")){
            jtr = "406";
        }


        int instancia =  2;
        if(TribunalEnum.findByJTR(jtr).getSigla().equals("STJ")){
            instancia = 3;
        }else if(TribunalEnum.findByJTR(jtr).getSigla().equals("STF")){
            instancia = 4;
        }


        try {

			DomainEventMessage message = DomainEventMessageBuilder.instance("")
					.withAppName(getAppName())
					.withEventName(eventName)
					.withAppVersion("1.0")
					.withPayload(payLoad)
					.withInstanciaTribunalAcao(TribunalEnum.findByJTR(jtr), InstanciaJusticaEnum.findByInstancia(instancia), "NÃO SE APLICA")
					.withAutor(new PessoaSimples(UUID.randomUUID(), "previdenciario.userSystem",
							new DocumentoIdentificacao("CPF", StringUtils.leftPad(documentoIdentificacao, 11, "0"))))
					.withNivelSigiloEvento(NivelSigiloEnum.SIGILO_MEDIO).withNumeroUnicoProcesso(numeroProcesso)
					.build();

			sendMessage(message);

			return message.getRoutingKey();

		} catch (Exception e) {
			e.printStackTrace();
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
			e.printStackTrace();
//		              throw new ErroInternoException("Erro ao tentar converter a mensagem em uma String em formato JSON. Mensagem do erro: "+e.getMessage(), e);
		}
	}

	public ProtocoloDossie createProtocol(PedidoDossie pedidoDossie, StatusDossieEnum status, TipoDossieEnum type,
			String protocolo) {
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

	public boolean isNumberOfAttemptsExceeded(PedidoDossie pedidoDossie) {

		List<StatusDossieEnum> statusDossies = Stream.of(StatusDossieEnum.values())
				.filter(c -> c.equals(StatusDossieEnum.PROCESSADO_COM_ERROR_PDPJ)
						|| c.equals(StatusDossieEnum.ERROR_AO_RECEBER_PEDIDO_PDPJ)
						|| c.equals(StatusDossieEnum.FINALIZADO_COM_FALHA)
						|| c.equals(StatusDossieEnum.FINALIZADO_POR_FALHA)
						|| c.equals(StatusDossieEnum.PROCESSANDO_COM_FALHA))
				.collect(Collectors.toList());

		ProtocoloDossie filtro = new ProtocoloDossie();

		ExampleMatcher matcher = ExampleMatcher.matching().withNullHandler(ExampleMatcher.NullHandler.IGNORE)
				.withStringMatcher(ExampleMatcher.StringMatcher.CONTAINING).withIgnoreCase().withIgnoreNullValues();

		Specification<ProtocoloDossie> spec = getSpecFrom(pedidoDossie, statusDossies, Example.of(filtro, matcher));

		return protocoloDossieRepository.count(spec) >= 10 ? true : false;

	}

	private Specification<ProtocoloDossie> getSpecFrom(PedidoDossie pedidoDossie,
			@NotNull List<StatusDossieEnum> statusDossies, Example<ProtocoloDossie> example) {

		return (Specification<ProtocoloDossie>) (root, query, builder) -> {
			final List<Predicate> predicates = new ArrayList<>();

			predicates.add(builder.equal(root.get("pedidoDossie"), pedidoDossie));

			Predicate predicateForAguardandoProcessamento = builder.in(root.get("statusDossie")).value(statusDossies);
			predicates.add(predicateForAguardandoProcessamento);

			predicates.add(QueryByExamplePredicateBuilder.getPredicate(root, builder, example));

			return builder.and(predicates.toArray(new Predicate[predicates.size()]));
		};
	}

	public void inativaProtocolosAnteriores(PedidoDossie pedidoDossie) {
		pedidoDossie.getProtocolos().stream().filter(pd -> pd.getActive() == true).forEach(protocoloDossie -> {
			protocoloDossie.setActive(false);
		});
	}
}
