package br.gov.dataprev.centralservice.extratocnis.to;

public class CacheExtratoTO {
	private Long nit;
	private String json;
	private String dtcache;
	private Long tempoRespostaCnis;

	public Long getNit() {
		return nit;
	}

	public void setNit(Long nit) {
		this.nit = nit;
	}

	public String getJson() {
		return json;
	}

	public void setJson(String json) {
		this.json = json;
	}

	public String getDtcache() {
		return dtcache;
	}

	public void setDtcache(String dtcache) {
		this.dtcache = dtcache;
	}

	public Long getTempoRespostaCnis() {
		return tempoRespostaCnis;
	}

	public void setTempoRespostaCnis(Long tempoRespostaCnis) {
		this.tempoRespostaCnis = tempoRespostaCnis;
	}
}
