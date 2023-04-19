package br.jus.pdpj.previdenciario.repositories;

import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import br.jus.pdpj.previdenciario.models.entities.ProtocoloDossie;
import br.jus.pdpj.starter.base.IRepository;

public interface ProtocoloDossieRepository
		extends IRepository<ProtocoloDossie, Long>, JpaSpecificationExecutor<ProtocoloDossie> {
}
