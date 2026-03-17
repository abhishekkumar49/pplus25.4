package com.csc.fsg.life.rest.pplus.model;

import java.util.Date;

/* Modifications: ENH1359 */

public class PolicyServicingOfficeProducer {

	private String servicingOfficeId;
	private String servicingProducerId;
	private String servicingOfficeName;
	private String profile;
	private String servicingProducerName;
	private Date effectiveDate;
	private Date terminationDate;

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

	public String getServicingOfficeName() {
		return servicingOfficeName;
	}

	public void setServicingOfficeName(String servicingOfficeName) {
		this.servicingOfficeName = servicingOfficeName;
	}

	public String getProfile() {
		return profile;
	}

	public void setProfile(String profile) {
		this.profile = profile;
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
}
