package com.csc.fsg.life.rest.pplus.model;

import java.util.List;

public class ProducerAgreementResource extends ResourceWrapper {

	private List<ProducerAgreement> allActiveAgreementList;
	private List<ProducerAgreementBillingInfo> activeAgreementBillingInfo;
	private List<ProducerAgreementFlexCompData> activeAgreementFlexCompData;
	private List<ProducerAgreement> allTerminatedAgreementList;
	private List<ProducerAgreementBillingInfo> terminatedAgreementBillingInfo;
	private List<ProducerAgreementFlexCompData> terminatedAgreementFlexCompData;

	public List<ProducerAgreement> getAllActiveAgreementList() {
		return allActiveAgreementList;
	}
	
	public void setAllActiveAgreementList(List<ProducerAgreement> allActiveAgreementList) {
		this.allActiveAgreementList = allActiveAgreementList;
	}

	public List<ProducerAgreementBillingInfo> getActiveAgreementBillingInfo() {
		return activeAgreementBillingInfo;
	}

	public void setActiveAgreementBillingInfo(List<ProducerAgreementBillingInfo> activeAgreementBillingInfo) {
		this.activeAgreementBillingInfo = activeAgreementBillingInfo;
	}

	public List<ProducerAgreementFlexCompData> getActiveAgreementFlexCompData() {
		return activeAgreementFlexCompData;
	}

	public void setActiveAgreementFlexCompData(List<ProducerAgreementFlexCompData> activeAgreementFlexCompData) {
		this.activeAgreementFlexCompData = activeAgreementFlexCompData;
	}

	public List<ProducerAgreement> getAllTerminatedAgreementList() {
		return allTerminatedAgreementList;
	}

	public void setAllTerminatedAgreementList(List<ProducerAgreement> allTerminatedAgreementList) {
		this.allTerminatedAgreementList = allTerminatedAgreementList;
	}

	public List<ProducerAgreementBillingInfo> getTerminatedAgreementBillingInfo() {
		return terminatedAgreementBillingInfo;
	}

	public void setTerminatedAgreementBillingInfo(List<ProducerAgreementBillingInfo> terminatedAgreementBillingInfo) {
		this.terminatedAgreementBillingInfo = terminatedAgreementBillingInfo;
	}

	public List<ProducerAgreementFlexCompData> getTerminatedAgreementFlexCompData() {
		return terminatedAgreementFlexCompData;
	}

	public void setTerminatedAgreementFlexCompData(List<ProducerAgreementFlexCompData> terminatedAgreementFlexCompData) {
		this.terminatedAgreementFlexCompData = terminatedAgreementFlexCompData;
	}
}
