package br.gov.dataprev.centralservice.to.ws.v1.sibe.hiscre;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

@JsonInclude(Include.NON_NULL)
public class APSTO extends UnidadeOrganicaINSSTO {

	private static final long serialVersionUID = 1L;

	private ProcuradoriaTO procuradoria;
	private AAPTO aap;
	private short hrFimAtendimento;
	private short hrFimMenorAtendimento;
	private short hrInicAtendimento;
	private short hrInicMenorAtendimento;

	public void setHrFimAtendimento(short hrFimAtendimento) {
		this.hrFimAtendimento = hrFimAtendimento;
	}

	public short getHrFimAtendimento() {
		return this.hrFimAtendimento;
	}

	@Deprecated
	public void setHrFimMenorAtendimento(short hrFimMenorAtendimento) {
		this.hrFimMenorAtendimento = hrFimMenorAtendimento;
	}

	@Deprecated
	public short getHrFimMenorAtendimento() {
		return this.hrFimMenorAtendimento;
	}

	public void setHrInicAtendimento(short hrInicAtendimento) {
		this.hrInicAtendimento = hrInicAtendimento;
	}

	public short getHrInicAtendimento() {
		return this.hrInicAtendimento;
	}

	@Deprecated
	public void setHrInicMenorAtendimento(short hrInicMenorAtendimento) {
		this.hrInicMenorAtendimento = hrInicMenorAtendimento;
	}

	@Deprecated
	public short getHrInicMenorAtendimento() {
		return this.hrInicMenorAtendimento;
	}

	public void setAap(AAPTO aap) {
		this.aap = aap;
	}

	public AAPTO getAap() {
		return this.aap;
	}

	public ProcuradoriaTO getProcuradoria() {
		return this.procuradoria;
	}

	public void setProcuradoria(ProcuradoriaTO procuradoria) {
		this.procuradoria = procuradoria;
	}
}
