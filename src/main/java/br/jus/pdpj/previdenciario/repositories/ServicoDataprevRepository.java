package br.jus.pdpj.previdenciario.repositories;

import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import br.jus.pdpj.previdenciario.models.entities.intimacaojudicial.ServicoDataPrev;
import br.jus.pdpj.starter.base.IRepository;

/**
 * 
 * @author Murillo Pontes
 *
 */
public interface ServicoDataprevRepository
		extends IRepository<ServicoDataPrev, Long>, JpaSpecificationExecutor<ServicoDataPrev> {

}
