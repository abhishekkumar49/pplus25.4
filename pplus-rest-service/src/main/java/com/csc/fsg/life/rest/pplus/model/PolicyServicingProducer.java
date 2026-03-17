package com.csc.fsg.life.rest.pplus.model;

import java.util.Date;
import java.util.List;

/* Modifications: ENH1385*/

public class PolicyServicingProducer extends ResourceWrapper {

	private String servicingProducerId;
	private String servicingProducerprofile;
	private String servicingProducerName;
	private Date effectiveDate;
	private Date terminationDate;
	private String lastChangeBy;
	private Date lastChangeDate;

	//Agreement information fields
	private List<PolicyServicingProducerAgreement> policyServicingProducerAgreement;

	public String getServicingProducerId() {
		return servicingProducerId;
	}

	public void setServicingProducerId(String servicingProducerId) {
		this.servicingProducerId = servicingProducerId;
	}

	public String getServicingProducerName() {
		return servicingProducerName;
	}

	public void setServicingProducerName(String servicingProducerName) {
		this.servicingProducerName = servicingProducerName;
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

	public String getServicingProducerprofile() {
		return servicingProducerprofile;
	}

	public void setServicingProducerprofile(String servicingProducerprofile) {
		this.servicingProducerprofile = servicingProducerprofile;
	}

	public String getLastChangeBy() {
		return lastChangeBy;
	}

	public void setLastChangeBy(String lastChangeBy) {
		this.lastChangeBy = lastChangeBy;
	}

	public Date getLastChangeDate() {
		return lastChangeDate;
	}

	public void setLastChangeDate(Date lastChangeDate) {
		this.lastChangeDate = lastChangeDate;
	}

	public List<PolicyServicingProducerAgreement> getPolicyServicingProducerAgreement() {
		return policyServicingProducerAgreement;
	}

	public void setPolicyServicingProducerAgreement(
			List<PolicyServicingProducerAgreement> policyServicingProducerAgreement) {
		this.policyServicingProducerAgreement = policyServicingProducerAgreement;
	}

}
