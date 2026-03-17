package com.csc.fsg.life.rest.pplus.model;

import java.util.List;

/* Modifications: ENH1323 */

public class TemplateAgreementInput {

	private String profile;
	private String level;
	private String companyCode;
	private String contract;
	private String agreementEffectiveDate;
	private String userArea1;
	private String advancePlanCode;
	private Long revertLevel;
	private String reversionCode;
	private String userArea2;
	private String referralFeeInd;
	private String netCommissionInd;
	private String netCommEligDte;
	private String templateId;
	private String serviceFeeInd;
	private String expenseAllowInd;
	private String regionNumber;
	private String waccIndicator;
	private String dartEffectiveDte;
	private String dartTerminDte;
	private String agentTerminStat;
	private String skipCommissionInd;
	private String templateSupId;
	private String templateSupPro;
	private String houseAccount;
	private String positionTypeInd;
	private String distTableId;
	private String revertAgentId;
	private String revertAgentPro;
	private String serviceDate;
	private String overrideInd;
	private String noSuperiorProducerId;
	private List<TemplateAgreementFlexComp> templateAgreementFlexComp;
	private List<TemplateAgreementOverrideData> templateAgreementOverrideData;

	public void setProfile(String value) {
		this.profile = value;
	}

	public String getProfile() {
		return this.profile;
	}

	public void setCompanyCode(String value) {
		this.companyCode = value;
	}

	public String getCompanyCode() {
		return this.companyCode;
	}

	public void setSkipCommissionInd(String value) {
		this.skipCommissionInd = value;
	}

	public String getSkipCommissionInd() {
		return this.skipCommissionInd;
	}

	public void setNoSuperiorProducerId(String value) {
		this.noSuperiorProducerId = value;
	}

	public String getNoSuperiorProducerId() {
		return this.noSuperiorProducerId;
	}

	public void setLevel(String value) {
		this.level = value;
	}

	public String getLevel() {
		return this.level;
	}

	public void setContract(String value) {
		this.contract = value;
	}

	public String getContract() {
		return this.contract;
	}

	public void setUserArea1(String value) {
		this.userArea1 = value;
	}

	public String getUserArea1() {
		return this.userArea1;
	}

	public void setAdvancePlanCode(String value) {
		this.advancePlanCode = value;
	}

	public String getAdvancePlanCode() {
		return this.advancePlanCode;
	}

	public void setRevertLevel(Long value) {
		this.revertLevel = value;
	}

	public Long getRevertLevel() {
		return this.revertLevel;
	}

	public void setReversionCode(String value) {
		this.reversionCode = value;
	}

	public String getReversionCode() {
		return this.reversionCode;
	}

	public void setUserArea2(String value) {
		this.userArea2 = value;
	}

	public String getUserArea2() {
		return this.userArea2;
	}

	public void setReferralFeeInd(String value) {
		this.referralFeeInd = value;
	}

	public String getReferralFeeInd() {
		return this.referralFeeInd;
	}

	public void setNetCommissionInd(String value) {
		this.netCommissionInd = value;
	}

	public String getNetCommissionInd() {
		return this.netCommissionInd;
	}

	public void setNetCommEligDte(String value) {
		this.netCommEligDte = value;
	}

	public String getNetCommEligDte() {
		return this.netCommEligDte;
	}

	public void setServiceFeeInd(String value) {
		this.serviceFeeInd = value;
	}

	public String getServiceFeeInd() {
		return this.serviceFeeInd;
	}

	public void setExpenseAllowInd(String value) {
		this.expenseAllowInd = value;
	}

	public String getExpenseAllowInd() {
		return this.expenseAllowInd;
	}

	public void setRegionNumber(String value) {
		this.regionNumber = value;
	}

	public String getRegionNumber() {
		return this.regionNumber;
	}

	public void setWaccIndicator(String value) {
		this.waccIndicator = value;
	}

	public String getWaccIndicator() {
		return this.waccIndicator;
	}

	public void setDartEffectiveDte(String value) {
		this.dartEffectiveDte = value;
	}

	public String getDartEffectiveDte() {
		return this.dartEffectiveDte;
	}

	public void setDartTerminDte(String value) {
		this.dartTerminDte = value;
	}

	public String getDartTerminDte() {
		return this.dartTerminDte;
	}

	public void setAgentTerminStat(String value) {
		this.agentTerminStat = value;
	}

	public String getAgentTerminStat() {
		return this.agentTerminStat;
	}

	public void setTemplateSupId(String value) {
		this.templateSupId = value;
	}

	public String getTemplateSupId() {
		return this.templateSupId;
	}

	public void setTemplateSupPro(String value) {
		this.templateSupPro = value;
	}

	public String getTemplateSupPro() {
		return this.templateSupPro;
	}

	public void setHouseAccount(String value) {
		this.houseAccount = value;
	}

	public String getHouseAccount() {
		return this.houseAccount;
	}

	public void setPositionTypeInd(String value) {
		this.positionTypeInd = value;
	}

	public String getPositionTypeInd() {
		return this.positionTypeInd;
	}

	public void setDistTableId(String value) {
		this.distTableId = value;
	}

	public String getDistTableId() {
		return this.distTableId;
	}

	/**
	 * Sets a new value to the revertAgentId property.
	 * 
	 * @param value New value for revertAgentId property.
	 * @see #getRevertAgentId
	 */
	public void setRevertAgentId(String value) {
		this.revertAgentId = value;
	}

	public String getRevertAgentId() {
		return this.revertAgentId;
	}

	public void setRevertAgentPro(String value) {
		this.revertAgentPro = value;
	}

	public String getRevertAgentPro() {
		return this.revertAgentPro;
	}

	public void setTemplateId(String value) {
		this.templateId = value;
	}

	public String getTemplateId() {
		return this.templateId;
	}

	public void setServiceDate(String value) {
		this.serviceDate = value;
	}

	public String getServiceDate() {
		return this.serviceDate;
	}

	public void setOverrideInd(String value) {
		this.overrideInd = value;
	}

	public String getOverrideInd() {
		return this.overrideInd;
	}

	public void setAgreementEffectiveDate(String value) {
		this.agreementEffectiveDate = value;
	}

	public String getAgreementEffectiveDate() {
		return this.agreementEffectiveDate;
	}

	public List<TemplateAgreementFlexComp> getTemplateAgreementFlexComp() {
		return templateAgreementFlexComp;
	}

	public void setTemplateAgreementFlexComp(List<TemplateAgreementFlexComp> templateAgreementFlexComp) {
		this.templateAgreementFlexComp = templateAgreementFlexComp;
	}

	public List<TemplateAgreementOverrideData> getTemplateAgreementOverrideData() {
		return templateAgreementOverrideData;
	}

	public void setTemplateAgreementOverrideData(List<TemplateAgreementOverrideData> templateAgreementOverrideData) {
		this.templateAgreementOverrideData = templateAgreementOverrideData;
	}
}
