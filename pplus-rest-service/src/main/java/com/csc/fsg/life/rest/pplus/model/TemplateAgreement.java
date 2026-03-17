package com.csc.fsg.life.rest.pplus.model;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* Modifications: ENH1323 
 * 
 */
public class TemplateAgreement extends ResourceWrapper {

	private String profile;
	private String level;
	private String contract;
	private Date effectiveDate;
	private String superiorProducerId;
	private String superiorProducerProfile;
	private Date terminationDate;
	private String userArea1;
	private String templateId;
	private String advancePlanCode;
	private Long revertLevel;
	private String reversionCode;
	private String userArea2;
	private String referralFeeInd;
	private String netCommissionInd;
	private Date netCommEligDte;
	private String terminationReason;
	private String serviceFeeInd;
	private String expenseAllowInd;
	private String regionNumber;
	private String waccIndicator;
	private Date dartEffectiveDte;
	private Date dartTerminDte;
	private String agentTerminStat;
	private String translNumber;
	private Timestamp timeStamp;
	private String templateInd;
	private String templateSupId;
	private String templateSupPro;
	private String brokerDealerNum;
	private String bdBranchNum;
	private String otherBdCode;
	private String osjInd;
	private String houseAccount;
	private String positionTypeInd;
	private String distTableId;
	private String revertAgentId;
	private String revertAgentPro;
	private Date serviceDate;
	private String lastChgOperator;
	private Date lastChangeDte;
	private String coveragePlanCode;
	private String productCode;
	private String commissionRateOverride;
	private String tableEntryOverride;
	private String overrideInd;
	//private List<TemplateOverride> templateOverride = new ArrayList<TemplateOverride>();
	private List<TemplateAgreementOverrideData> templateAgreementOverrideData = new ArrayList<TemplateAgreementOverrideData>();
	

	public void setContract(String value) {
		this.contract = value;
	}

	public String getContract() {
		return this.contract;
	}

	public void setProfile(String value) {
		this.profile = value;
	}

	public String getProfile() {
		return this.profile;
	}

	public void setLevel(String value) {
		this.level = value;
	}

	public String getLevel() {
		return this.level;
	}

	public void setSuperiorProducerId(String value) {
		this.superiorProducerId = value;
	}

	public String getSuperiorProducerId() {
		return this.superiorProducerId;
	}

	public void setSuperiorProducerProfile(String value) {
		this.superiorProducerProfile = value;
	}

	public String getSuperiorProducerProfile() {
		return this.superiorProducerProfile;
	}

	public void setUserArea1(String value) {
		this.userArea1 = value;
	}

	public String getUserArea1() {
		return this.userArea1;
	}

	public void setEffectiveDate(Date value) {
		this.effectiveDate = value;
	}

	public Date getEffectiveDate() {
		return this.effectiveDate;
	}

	public void setTerminationDate(Date value) {
		this.terminationDate = value;
	}

	public Date getTerminationDate() {
		return this.terminationDate;
	}

	public void setTemplateId(String value) {
		this.templateId = value;
	}

	public String getTemplateId() {
		return this.templateId;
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

	public void setNetCommEligDte(Date value) {
		this.netCommEligDte = value;
	}

	public Date getNetCommEligDte() {
		return this.netCommEligDte;
	}

	public void setTerminationReason(String value) {
		this.terminationReason = value;
	}

	public String getTerminationReason() {
		return this.terminationReason;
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

	public void setDartEffectiveDte(Date value) {
		this.dartEffectiveDte = value;
	}

	public Date getDartEffectiveDte() {
		return this.dartEffectiveDte;
	}

	public void setDartTerminDte(Date value) {
		this.dartTerminDte = value;
	}

	public Date getDartTerminDte() {
		return this.dartTerminDte;
	}

	public void setAgentTerminStat(String value) {
		this.agentTerminStat = value;
	}

	public String getAgentTerminStat() {
		return this.agentTerminStat;
	}

	public void setTranslNumber(String value) {
		this.translNumber = value;
	}

	public String getTranslNumber() {
		return this.translNumber;
	}

	public void setTimeStamp(Timestamp value) {
		this.timeStamp = value;
	}

	public Timestamp getTimeStamp() {
		return this.timeStamp;
	}

	public void setTemplateInd(String value) {
		this.templateInd = value;
	}

	public String getTemplateInd() {
		return this.templateInd;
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

	public void setBrokerDealerNum(String value) {
		this.brokerDealerNum = value;
	}

	public String getBrokerDealerNum() {
		return this.brokerDealerNum;
	}

	public void setBdBranchNum(String value) {
		this.bdBranchNum = value;
	}

	public String getBdBranchNum() {
		return this.bdBranchNum;
	}

	public void setOtherBdCode(String value) {
		this.otherBdCode = value;
	}

	public String getOtherBdCode() {
		return this.otherBdCode;
	}

	public void setOsjInd(String value) {
		this.osjInd = value;
	}

	public String getOsjInd() {
		return this.osjInd;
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

	public void setServiceDate(Date value) {
		this.serviceDate = value;
	}

	public Date getServiceDate() {
		return this.serviceDate;
	}

	public void setLastChgOperator(String value) {
		this.lastChgOperator = value;
	}

	public String getLastChgOperator() {
		return this.lastChgOperator;
	}

	public void setLastChangeDte(Date value) {
		this.lastChangeDte = value;
	}

	public Date getLastChangeDte() {
		return this.lastChangeDte;
	}

	public void setCoveragePlanCode(String value) {
		this.coveragePlanCode = value;
	}

	public String getCoveragePlanCode() {
		return this.coveragePlanCode;
	}

	public void setProductCode(String value) {
		this.productCode = value;
	}

	public String getProductCode() {
		return this.productCode;
	}

	public void setCommissionRateOverride(String value) {
		this.commissionRateOverride = value;
	}

	public String getCommissionRateOverride() {
		return this.commissionRateOverride;
	}

	public void setTableEntryOverride(String value) {
		this.tableEntryOverride = value;
	}

	public String getTableEntryOverride() {
		return this.tableEntryOverride;
	}

	public void setOverrideInd(String value) {
		this.overrideInd = value;
	}

	public String getOverrideInd() {
		return this.overrideInd;
	}
	
/*	public List<TemplateOverride> getTemplateOverride() {
		return templateOverride;
	}

	public void setTemplateOverride(List<TemplateOverride> templateOverride) {
		this.templateOverride = templateOverride;
	}*/
	
	public List<TemplateAgreementOverrideData> getTemplateAgreementOverrideData() {
		return templateAgreementOverrideData;
	}

	public void setTemplateAgreementOverrideDataList(List<TemplateAgreementOverrideData> templateAgreementOverrideData) {
		this.templateAgreementOverrideData = templateAgreementOverrideData;
	}

}
