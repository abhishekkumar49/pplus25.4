package com.csc.fsg.life.rest.pplus.model;

/* Modifications: ENH1359 */

public class PolicyServicingProducerAddInput {

	private String servicingOfficeId;
	private String servicingProducerId;
	private String profile;
	private String effectiveDate;
	
	
	public String getServicingOfficeId() {
		return servicingOfficeId;
	}

	public void setServicingOfficeId(String servicingOfficeId) {
		this.servicingOfficeId = servicingOfficeId;
	}

	public String getServicingProducerId() {
		return servicingProducerId;
	}

	public void setServicingProducerId(String servicingProducerId) {
		this.servicingProducerId = servicingProducerId;
	}

	public String getProfile() {
		return profile;
	}

	public void setProfile(String profile) {
		this.profile = profile;
	}

	public String getEffectiveDate() {
		return effectiveDate;
	}

	public void setEffectiveDate(String effectiveDate) {
		this.effectiveDate = effectiveDate;
	}

}
