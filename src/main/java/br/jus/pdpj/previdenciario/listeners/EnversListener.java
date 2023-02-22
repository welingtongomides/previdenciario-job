package br.jus.pdpj.previdenciario.listeners;

import javax.servlet.http.HttpServletRequest;

import org.hibernate.envers.RevisionListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;

import br.jus.pdpj.previdenciario.models.entities.RevisionInfo;
import br.jus.pdpj.previdenciario.services.PrevidenciarioBaseService;
import br.jus.pdpj.previdenciario.utils.Util;

/**
 * @deprecated
 * @author murillo.marinho
 *
 */
public class EnversListener implements RevisionListener {

	@Autowired
	private HttpServletRequest request;

	public void newRevision(Object revisionEntity) {
		RevisionInfo revision = (RevisionInfo) revisionEntity;
		revision.setIp(Util.getIp(request));
		revision.setUseragent(request.getHeader("user-agent"));
		revision.setUsername(SecurityContextHolder.getContext().getAuthentication().getPrincipal().toString());
		revision.setCpfoperador(Util.limpaCpfCnpj(request.getHeader(PrevidenciarioBaseService.CPF_USUARIO_OPERADOR_HEADER)));
	}

}