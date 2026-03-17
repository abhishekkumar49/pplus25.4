package com.csc.fsg.life.rest.pplus.model;

/* Modifications:ENH1385 */
public class ServicingProducerPrintHierarchy {

	private Integer level;
	private String producer_profileId;
	private String producerName;
	private String contractType;
	private String superiorAgent;
	private String superiorProducer_profileId;


	public Integer getLevel() {
		return level;
	}

	public void setLevel(Integer level) {
		this.level = level;
	}
	
	public String getProducer_profileId() {
		return producer_profileId;
	}

	public void setProducer_profileId(String producer_profileId) {
		this.producer_profileId = producer_profileId;
	}

	public String getProducerName() {
		return producerName;
	}

	public void setProducerName(String producerName) {
		this.producerName = producerName;
	}

	public String getContractType() {
		return contractType;
	}

	public void setContractType(String contractType) {
		this.contractType = contractType;
	}

	public String getSuperiorAgent() {
		return superiorAgent;
	}

	public void setSuperiorAgent(String superiorAgent) {
		this.superiorAgent = superiorAgent;
	}

	public String getSuperiorProducer_profileId() {
		return superiorProducer_profileId;
	}

	public void setSuperiorProducer_profileId(String superiorProducer_profileId) {
		this.superiorProducer_profileId = superiorProducer_profileId;
	}
	
}
