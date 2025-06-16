package br.jus.pdpj.previdenciario.repositories;


import org.springframework.data.jpa.repository.JpaRepository;

import br.jus.pdpj.previdenciario.models.entities.PayloadRequisicao;

public interface PayloadRequisicaoRepository extends JpaRepository<PayloadRequisicao, Long> {

}
