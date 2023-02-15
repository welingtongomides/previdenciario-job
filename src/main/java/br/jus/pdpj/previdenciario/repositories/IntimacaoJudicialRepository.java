package br.jus.pdpj.previdenciario.repositories;

import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import br.jus.pdpj.previdenciario.models.entities.intimacaojudicial.IntimacaoJudicial;
import br.jus.pdpj.starter.base.IRepository;

/**
 * 
 * @author Murillo Pontes
 *
 */
public interface IntimacaoJudicialRepository
		extends IRepository<IntimacaoJudicial, Long>, JpaSpecificationExecutor<IntimacaoJudicial> {

}
