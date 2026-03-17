package com.csc.fsg.life.rest.pplus.model;

/* Modifications: ENH1299 */

public class Agreement {
	String companyCode;
	String producerId;
	String producerProfile;
	String AgreementDescription;

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public String getProducerId() {
		return producerId;
	}

	public void setProducerId(String producerId) {
		this.producerId = producerId;
	}

	public String getProducerProfile() {
		return producerProfile;
	}

	public void setProducerProfile(String producerProfile) {
		this.producerProfile = producerProfile;
	}

	public String getAgreementDescription() {
		return AgreementDescription;
	}

	public void setAgreementDescription(String agreementDescription) {
		AgreementDescription = agreementDescription;
	}

}
