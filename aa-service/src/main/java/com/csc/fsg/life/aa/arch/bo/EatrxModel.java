package com.csc.fsg.life.aa.arch.bo;

/* Modifications: ENH0789, ENH1524, ENH1452 */

import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;

public interface EatrxModel {

	@MetaData (size=8)
	public Long getSeqNo();

	public void setSeqNo(Long seqNo);

	@MetaData (size=20)
	public String getCyclNo();

	public void setCyclNo(String cyclNo);

	@MetaData (size=3)
	public String getCompanyCode();

	public void setCompanyCode(String companyCode);

	@MetaData (size=15)
	public String getPolicyNumber();

	public void setPolicyNumber(String policyNumber);

	@MetaData (size=4,avref="AAPolAddTrx")
	public String getTrxCode();

	public void setTrxCode(String trxCode);
	
	@MetaData (size=6)
	public String getPlanCode() ;

	public void setPlanCode(String planCode) ;

	@MetaData (size=4)
	public Date getEffectiveDate();

	public void setEffectiveDate(Date effectiveDate);

	@MetaData (size=1)
	public String getGroupProcessesInd();

	public void setGroupProcessesInd(String groupProcessesInd);

	@MetaData (size=8)
	public String getOriginatorCode();

	public void setOriginatorCode(String originatorCode);

	@MetaData (size=4)
	public Date getProcessDate();

	public void setProcessDate(Date processDate);

	@MetaData (size=2,avref="SystemSourceCode")
	public String getSystemSourceCode();

	public void setSystemSourceCode(String systemSourceCode);

	@MetaData (size=1)
	public String getReversalCode();

	public void setReversalCode(String reversalCode);

	@MetaData (size=11)
	public Double getTrxAmt();

	public void setTrxAmt(Double trxAmt);

	@MetaData (size=11)
	public Double getAdminSeqNo();

	public void setAdminSeqNo(Double adminSeqNo);

	@MetaData (size=2)
	public String getCoverageSeqNo();

	public void setCoverageSeqNo(String coverageSeqNo);

	@MetaData (size=2, avref ="ProductCode")
	public String getProductCode1();

	public void setProductCode1(String productCode1);

	@MetaData (size=3)
	public String getFundNo();

	public void setFundNo(String fundNo);

	@MetaData (size=35)
	public String getInsuredLastName();

	public void setInsuredLastName(String insuredLastName);

	@MetaData (size=11)
	public Double getAntAnualPrem();

	public void setAntAnualPrem(Double antAnualPrem);

	@MetaData (size=11)
	public Double getModelPremium();

	public void setModelPremium(Double modelPremium);

	@MetaData (size=11)
	public Double getCoverageFaceAmt();

	public void setCoverageFaceAmt(Double coverageFaceAmt);

	@MetaData (size=3,avref="StateCode")
	public String getIssueState();

	public void setIssueState(String issueState);

	@MetaData (size=3,avref="AdminCompCode")
	public String getAdminCompanyCd();

	public void setAdminCompanyCd(String adminCompanyCd);
	
	@MetaData (size=4)
	public Date getIssueDate();

	public void setIssueDate(Date issueDate);

	@MetaData (size=1)
	public String getPolicyStatus();

	public void setPolicyStatus(String policyStatus);

	@MetaData (size=3)
	public String getStateCompanyCode();

	public void setStateCompanyCode(String stateCompanyCode);

	@MetaData (size=2)
	public String getProductCode2();

	public void setProductCode2(String productCode2);

	@MetaData (size=1)
	public String getCommisionInd();

	public void setCommisionInd(String commisionInd);

	@MetaData (size=1)
	public String getAdvanceInd();

	public void setAdvanceInd(String advanceInd);

	@MetaData (size=15)
	public String getBillingCountNo();

	public void setBillingCountNo(String billingCountNo);

	@MetaData (size=2,avref="BillingFrequency")
	public String getBillingFreq();

	public void setBillingFreq(String billingFreq);

	@MetaData (size=1,avref="BillOptionCode")
	public String getBillOptionCode();

	public void setBillOptionCode(String billOptionCode);

	@MetaData (size=60)
	public String getUserArea1();

	public void setUserArea1(String userArea1);

	@MetaData (size=60)
	public String getUserArea2();

	public void setUserArea2(String userArea2);

	@MetaData (size=3)
	public Integer getIssueAge();

	public void setIssueAge(Integer issueAge);

	@MetaData (size=6)
	public String getCoveragePlan();

	public void setCoveragePlan(String coveragePlan);

	@MetaData (size=3)
	public String getLobCode();

	public void setLobCode(String lobCode);

	@MetaData (size=6)
	public String getServiceAgency();

	public void setServiceAgency(String serviceAgency);

	@MetaData (size=10)
	public String getServiceAgent();

	public void setServiceAgent(String serviceAgent);

	@MetaData (size=3)
	public String getServiceAgentpro();

	public void setServiceAgentpro(String serviceAgentpro);

	@MetaData (size=4)
	public Date getAppSignedDate();

	public void setAppSignedDate(Date appSignedDate);

	@MetaData (size=4)
	public String getMarketGroupCode();

	public void setMarketGroupCode(String marketGroupCode);

	@MetaData (size=1)
	public String getCommisionMethod();

	public void setCommisionMethod(String commisionMethod);

	@MetaData (size=1)
	public String getSpecialCaseInd();

	public void setSpecialCaseInd(String specialCaseInd);

	@MetaData (size=1, avref="ParticipationCode")
	public String getParticipationCode();

	public void setParticipationCode(String participationCode);

	@MetaData (size=1, avref="PensionCode")
	public String getPensionCode();

	public void setPensionCode(String pensionCode);

	@MetaData (size=1, avref="QualificationCode")
	public String getQualificationCode();

	public void setQualificationCode(String qualificationCode);

	@MetaData (size=1,avref="GroupIndividualCode")
	public String getGroupIndCode();

	public void setGroupIndCode(String groupIndCode);

	@MetaData (size=1)
	public String getTargetInd();

	public void setTargetInd(String targetInd);

	@MetaData (size=7)
	public Double getNoOflives();

	public void setNoOflives(Double noOflives);

	@MetaData (size=1, avref="PREMIUM_CLASS_CODE")
	public String getPremiumClassCode();

	public void setPremiumClassCode(String premiumClassCode);

	@MetaData (size=2)
	public String getSpecialClassCode();

	public void setSpecialClassCode(String specialClassCode);

	@MetaData (size=1)
	public String getReplacementType();

	public void setReplacementType(String replacementType);

	@MetaData (size=40)
	public String getCoverageQualifier();

	public void setCoverageQualifier(String coverageQualifier);

	@MetaData (size=1)
	public String getNonStdInd();

	public void setNonStdInd(String nonStdInd);

	@MetaData (size=1)
	public String getSpecialClassCommison();

	public void setSpecialClassCommison(String specialClassCommison);

	@MetaData (size=1)
	public String getRatingFactorcommison();

	public void setRatingFactorcommison(String ratingFactorcommison);

	@MetaData (size=4)
	public Date getPaidToDate();

	public void setPaidToDate(Date paidToDate);

	@MetaData (size=2)
	public String getUnderWritingState();

	public void setUnderWritingState(String underWritingState);

	@MetaData (size=1)
	public String getAgtConfolOver();

	public void setAgtConfolOver(String agtConfolOver);

	@MetaData (size=1)
	public String getDeleteOrigCode();

	public void setDeleteOrigCode(String deleteOrigCode);

	@MetaData (size=3, avref="StateCode")
	public String getResidentState();

	public void setResidentState(String residentState);

	@MetaData (size=6)
	public String getIssueCountry();

	public void setIssueCountry(String issueCountry);

	@MetaData (size=15)
	public String getAdminPolicyNo();

	public void setAdminPolicyNo(String adminPolicyNo);

	@MetaData (size=4)
	public Date getPlanEffDate();

	public void setPlanEffDate(Date planEffDate);

	@MetaData (size=4)
	public Date getUnderAcceptDate();

	public void setUnderAcceptDate(Date underAcceptDate);

	@MetaData (size=80)
	public String getPlanName();

	public void setPlanName(String planName);

	@MetaData (size=2)
	public String getAdminClassCode();

	public void setAdminClassCode(String adminClassCode);

	@MetaData (size=4)
	public Date getInsuredDob();

	public void setInsuredDob(Date insuredDob);

	@MetaData (size=10)
	public String getSigningAgt();

	public void setSigningAgt(String signingAgt);

	@MetaData (size=15)
	public String getPlanId();

	public void setPlanId(String planId);

	@MetaData (size=2)
	public String getConcurrencuyCode();

	public void setConcurrencuyCode(String concurrencuyCode);

	@MetaData (size=4)
	public String getCommoptionCode();

	public void setCommoptionCode(String commoptionCode);

	@MetaData (size=4)
	public Date getHomeOffcRecDate();

	public void setHomeOffcRecDate(Date homeOffcRecDate);

	@MetaData (size=3,avref="StateCode")
	public String getApplicationState();

	public void setApplicationState(String applicationState);

	@MetaData (size=3,avref="StateCode")
	public String getDeliveryState();

	public void setDeliveryState(String deliveryState);

	@MetaData (size=1)
	public String getConfirmationIdind();

	public void setConfirmationIdind(String confirmationIdind);

	@MetaData (size=11)
	public String getConfirmationIdName();

	public void setConfirmationIdName(String confirmationIdName);

	@MetaData (size=1)
	public String getInsureerSex();

	public void setInsureerSex(String insureerSex);

	@MetaData (size=1)
	public String getJoinedId();

	public void setJoinedId(String joinedId);
	
	@MetaData (size=10)
	public String getL1AgentId();

	public void setL1AgentId(String l1AgentId);
	
	@MetaData (size=3)
	public String getL1AgentProfile();

	public void setL1AgentProfile(String l1AgentProfile);
	
	public String getSearchInd();

	public void setSearchInd(String searchInd);

	@MetaData (size=10)
	public String getTeamId();
	
	public void setTeamId(String teamId);
	
	public Date getOrigProcessDate() ;

	public void setOrigProcessDate(Date origProcessDate) ;
	
}
