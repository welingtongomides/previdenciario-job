package br.jus.pdpj.previdenciario.services;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import javax.persistence.criteria.Join;
import javax.persistence.criteria.JoinType;
import javax.persistence.criteria.Predicate;
import javax.validation.constraints.NotNull;

import org.apache.commons.beanutils.BeanUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.data.jpa.convert.QueryByExamplePredicateBuilder;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import br.jus.pdpj.previdenciario.enums.StatusDossieEnum;
import br.jus.pdpj.previdenciario.enums.TipoDossieEnum;
import br.jus.pdpj.previdenciario.models.EnvelopeResponse;
import br.jus.pdpj.previdenciario.models.entities.PedidoDossie;
import br.jus.pdpj.previdenciario.models.entities.ProtocoloDossie;
import br.jus.pdpj.previdenciario.repositories.PedidoDossieRepository;
import br.jus.pdpj.previdenciario.repositories.ProtocoloDossieRepository;

@Service
public class PedidoDossieService extends PrevidenciarioBaseService {

	private static final Logger logger = LoggerFactory.getLogger(PedidoDossieService.class);
	
	@Autowired
	private ObjectMapper mapper;

	@Autowired
	private PedidoDossieRepository repository;
	
	@Autowired
	private ProtocoloDossieRepository protocoloDossieRepository;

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

	@Transactional
	public void criaProtocoloError(PedidoDossie pedidoDossie, Exception e)   {
		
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
	
	public boolean isNumberOfAttemptsExceeded(PedidoDossie pedidoDossie) {
		
		List<StatusDossieEnum> statusDossies = Stream.of(StatusDossieEnum.values())
				.filter(c -> c.equals(
						StatusDossieEnum.PROCESSADO_COM_ERROR_PDPJ)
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
	
	private Specification<ProtocoloDossie> getSpecFrom(PedidoDossie pedidoDossie, @NotNull List<StatusDossieEnum> statusDossies, Example<ProtocoloDossie> example) {						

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
