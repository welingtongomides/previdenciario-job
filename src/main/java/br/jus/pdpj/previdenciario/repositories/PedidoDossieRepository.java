package br.jus.pdpj.previdenciario.repositories;

import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import br.jus.pdpj.previdenciario.models.entities.PedidoDossie;
import br.jus.pdpj.starter.base.IRepository;

/**
 * 
 * @author Murillo Pontes
 *
 */
public interface PedidoDossieRepository
		extends IRepository<PedidoDossie, Long>, JpaSpecificationExecutor<PedidoDossie> {

	public Boolean existsByCpf(String cpf);
		

}
