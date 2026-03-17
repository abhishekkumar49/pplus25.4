package com.csc.fsg.life.rest.pplus.model;

import java.util.Date;

/* Modifications:ENH1385 */

public class ServicingProducerDisplayHierarchy {

	private Long level;
	private String producerId;
	private String profile;
	private String producerName;
	private String contract;
	private Date effectiveDate;
	private Date terminationDate;
	private Date hierarchyDate;

	public Long getLevel() {
		return level;
	}

	public void setLevel(Long level) {
		this.level = level;
	}

	public String getProducerId() {
		return producerId;
	}

	public void setProducerId(String producerId) {
		this.producerId = producerId;
	}

	public String getProfile() {
		return profile;
	}

	public void setProfile(String profile) {
		this.profile = profile;
	}

	public String getProducerName() {
		return producerName;
	}

	public void setProducerName(String producerName) {
		this.producerName = producerName;
	}

	public String getContract() {
		return contract;
	}

	public void setContract(String contract) {
		this.contract = contract;
	}

	public Date getEffectiveDate() {
		return effectiveDate;
	}

	public void setEffectiveDate(Date effectiveDate) {
		this.effectiveDate = effectiveDate;
	}

	public Date getTerminationDate() {
		return terminationDate;
	}

	public void setTerminationDate(Date terminationDate) {
		this.terminationDate = terminationDate;
	}

	public Date getHierarchyDate() {
		return hierarchyDate;
	}

	public void setHierarchyDate(Date hierarchyDate) {
		this.hierarchyDate = hierarchyDate;
	}
}
