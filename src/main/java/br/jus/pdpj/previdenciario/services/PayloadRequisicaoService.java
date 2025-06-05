package br.jus.pdpj.previdenciario.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import br.jus.pdpj.previdenciario.models.entities.PayloadRequisicao;
import br.jus.pdpj.previdenciario.models.entities.ProtocoloDossie;
import br.jus.pdpj.previdenciario.repositories.PayloadRequisicaoRepository;

@Service
public class PayloadRequisicaoService {

	@Autowired
	private PayloadRequisicaoRepository payloadRequisicaoRepository;

	@Autowired
	private ObjectMapper objectMapper;

	@Transactional
	public <T> void salvarRequisicao(T inputDTO, ProtocoloDossie protocoloDossie) throws JsonProcessingException {
		String payload = objectMapper.writeValueAsString(inputDTO);
		salvarPayload(payload, protocoloDossie);
	}

	private void salvarPayload(String payload, ProtocoloDossie protocoloDossie) {
		PayloadRequisicao payloadRequisicao = new PayloadRequisicao();
		payloadRequisicao.setPayload(payload);
		payloadRequisicao.setProtocolo(protocoloDossie);
		payloadRequisicaoRepository.save(payloadRequisicao);
	}

}
