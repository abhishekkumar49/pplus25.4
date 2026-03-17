package com.csc.fsg.life.rest.pplus.model;

import java.util.List;

/* Modifications: ENH1385*/

public class PolicyServicingProducerHierarchy extends ResourceWrapper {

	private String policyServicingProducerprofile;
	private String policyServicingProducerid;
	private String policyServicingProducername;

	// Agreement information fields
	private List<PolicyServicingProducerAgreement> policyServicingProducerAgreements;

	public String getPolicyServicingProducerprofile() {
		return policyServicingProducerprofile;
	}

	public void setPolicyServicingProducerprofile(String policyServicingProducerprofile) {
		this.policyServicingProducerprofile = policyServicingProducerprofile;
	}

	public String getPolicyServicingProducerid() {
		return policyServicingProducerid;
	}

	public void setPolicyServicingProducerid(String policyServicingProducerid) {
		this.policyServicingProducerid = policyServicingProducerid;
	}

	public String getPolicyServicingProducername() {
		return policyServicingProducername;
	}

	public void setPolicyServicingProducername(String policyServicingProducername) {
		this.policyServicingProducername = policyServicingProducername;
	}

	public List<PolicyServicingProducerAgreement> getPolicyServicingProducerAgreements() {
		return policyServicingProducerAgreements;
	}

	public void setPolicyServicingProducerAgreements(
			List<PolicyServicingProducerAgreement> policyServicingProducerAgreements) {
		this.policyServicingProducerAgreements = policyServicingProducerAgreements;
	}
}
