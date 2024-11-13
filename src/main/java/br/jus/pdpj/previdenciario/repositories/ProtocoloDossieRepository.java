package br.jus.pdpj.previdenciario.repositories;

import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import br.jus.pdpj.previdenciario.models.entities.ProtocoloDossie;
import br.jus.pdpj.starter.base.IRepository;

public interface ProtocoloDossieRepository
		extends IRepository<ProtocoloDossie, Long>, JpaSpecificationExecutor<ProtocoloDossie> {

    @Modifying
    @Query("UPDATE ProtocoloDossie p SET p.active = :status WHERE p.id = :id")
    void updateActiveStatusById(@Param("status") boolean status, @Param("id") Long id);
    @Modifying
    @Query("UPDATE ProtocoloDossie p SET p.active = :status WHERE p.id = :id")
    void updateActiveStatusById(@Param("status") boolean status, @Param("id") Long id);

}
