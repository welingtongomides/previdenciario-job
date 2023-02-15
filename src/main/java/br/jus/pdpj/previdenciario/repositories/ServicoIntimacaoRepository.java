package br.jus.pdpj.previdenciario.repositories;

import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import br.jus.pdpj.previdenciario.models.entities.intimacaojudicial.ServicoIntimacao;
import br.jus.pdpj.starter.base.IRepository;

/**
 * 
 * @author Murillo Pontes
 *
 */
public interface ServicoIntimacaoRepository
		extends IRepository<ServicoIntimacao, Long>, JpaSpecificationExecutor<ServicoIntimacao> {
	
}
