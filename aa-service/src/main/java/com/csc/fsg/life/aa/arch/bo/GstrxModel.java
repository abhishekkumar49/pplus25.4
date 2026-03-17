package com.csc.fsg.life.aa.arch.bo;

import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;

/* Modification: ENH0789, ENH1524 */

public interface GstrxModel {

	@MetaData (size=8)
	public Long getSeqNum() ;
	
	public void setSeqNum(Long seqNum) ;
	
	@MetaData (size=20)
	public String getCyclNo() ;
	
	public void setCyclNo(String cyclNo) ;
	
	@MetaData (size=3)
	public String getCompanyCode() ;
	
	public void setCompanyCode(String companyCode) ;
	
	@MetaData (size=15)
	public String getPolicyNumber() ;
	
	public void setPolicyNumber(String policyNumber) ;
	
	@MetaData (size=4,avref="AAPolAddTrx")
	public String getTrxCode() ;
	
	public void setTrxCode(String trxCode) ;
	
	@MetaData (size=4)
	public Date getEffectiveDate() ;
	
	public void setEffectiveDate(Date effectiveDate) ;
	
	@MetaData (size=1)
	public String getGroupProcessesInd() ;
	
	public void setGroupProcessesInd(String groupProcessesInd) ;
	
	@MetaData (size=8)
	public String getOriginatorCode() ;
	
	public void setOriginatorCode(String originatorCode) ;
	
	@MetaData (size=4)
	public Date getProcessDate() ;
	
	public void setProcessDate(Date processDate) ;
	
	@MetaData (size=2,avref="SystemSourceCode")
	public String getSystemSourceCode() ;
	
	public void setSystemSourceCode(String systemSourceCode) ;
	
	@MetaData (size=1)
	public String getReversalCode() ;
	
	public void setReversalCode(String reversalCode) ;
	
	@MetaData (size=11)
	public Double getTrxAmt() ;
	
	public void setTrxAmt(Double trxAmt) ;
	
	@MetaData (size=11)
	public Double getAdminSeqNo() ;
	
	public void setAdminSeqNo(Double adminSeqNo) ;
	
	@MetaData (size=2)
	public String getCoverageSeqNo() ;
	
	public void setCoverageSeqNo(String coverageSeqNo) ;
	
	@MetaData (size=2, avref ="ProductCode")
	public String getProductCode1() ;
	
	public void setProductCode1(String productCode1) ;
	
	@MetaData (size=3)
	public String getFundNo() ;
	
	public void setFundNo(String fundNo) ;
	
	@MetaData (size=35)
	public String getInsuredLastName() ;
	
	public void setInsuredLastName(String insuredLastName) ;
	
	@MetaData (size=1)
	public String getPolicyStatus() ;
	
	public void setPolicyStatus(String policyStatus) ;
	
	@MetaData (size=40)
	public String getCoverageQualifier() ;
	
	public void setCoverageQualifier(String coverageQualifier) ;
	
	@MetaData (size=40)
	public String getOldCoverageQualifier() ;
	
	public void setOldCoverageQualifier(String oldCoverageQualifier) ;
	
	@MetaData (size=2,avref="AACovType")
	public String getCoverageType() ;
	
	public void setCoverageType(String coverageType) ;
	
	@MetaData (size=11)
	public Double getModelPremium() ;
	
	public void setModelPremium(Double modelPremium) ;
	
	@MetaData (size=11)
	public Double getCoverageFace() ;
	
	public void setCoverageFace(Double coverageFace) ;
	
	@MetaData (size=3)
	public Integer getIssueAge() ;
	
	public void setIssueAge(Integer issueAge) ;
	
	@MetaData (size=1)
	public String getAdvanceInd() ;
	
	public void setAdvanceInd(String advanceInd) ;
	
	@MetaData (size=1)
	public String getSpecialCaseInd() ;
	
	public void setSpecialCaseInd(String specialCaseInd) ;
	
	@MetaData (size=4)
	public Date getIssueDate() ;
	
	public void setIssueDate(Date issueDate) ;
	
	@MetaData (size=6)
	public String getCoveragePlan() ;
	
	public void setCoveragePlan(String coveragePlan) ;
	
	@MetaData (size=2)
	public String getSpecialClassCode() ;
	
	
	public void setSpecialClassCode(String specialClassCode) ;
	
	@MetaData (size=1)
	public String getPremiumClassCode() ;
	
	public void setPremiumClassCode(String premiumClassCode) ;
	
	@MetaData (size=2)
	public String getProducerGroupCode() ;
	
	public void setProducerGroupCode(String producerGroupCode) ;
	
	@MetaData (size=4)
	public Date getAppSignedDate() ;
	
	public void setAppSignedDate(Date appSignedDate) ;
	
	@MetaData (size=11)
	public Double getTotalAdvances() ;
	
	public void setTotalAdvances(Double totalAdvances) ;
	
	@MetaData (size=11)
	public Double getTotalRecoupments() ;
	
	public void setTotalRecoupments(Double totalRecoupments) ;
	
	@MetaData (size=1)
	public String getNonStandardInd() ;
	
	public void setNonStandardInd(String nonStandardInd) ;
	
	@MetaData (size=11)
	public Double getNonStandardPrem() ;
	
	public void setNonStandardPrem(Double nonStandardPrem) ;
	
	@MetaData (size=1)
	public String getSpecialClassCommCode() ;
	
	public void setSpecialClassCommCode(String specialClassCommCode) ;
	
	@MetaData (size=11)
	public Double getSpecialClassPrem() ;
	
	public void setSpecialClassPrem(Double specialClassPrem) ;
	
	@MetaData (size=1)
	public String getRateFactCommCode() ;
	
	public void setRateFactCommCode(String rateFactCommCode) ;
	
	@MetaData (size=11)
	public Double getRateFactPrem() ;
	
	public void setRateFactPrem(Double rateFactPrem) ;
	
	@MetaData (size=11)
	public Double getFlatExtraPremium() ;
	
	public void setFlatExtraPremium(Double flatExtraPremium) ;
	
	@MetaData (size=2)
	public String getUnderwrtStatCode() ;
	
	public void setUnderwrtStatCode(String underwrtStatCode) ;
	
	@MetaData (size=1)
	public String getAgentConfoverInd() ;
	
	public void setAgentConfoverInd(String agentConfoverInd) ;
	
	@MetaData (size=4)
	public String getCommoptionCode() ;
	
	public void setCommoptionCode(String commoptionCode) ;
	
	@MetaData (size=4)
	public Date getInsuredDob() ;
	
	public void setInsuredDob(Date insuredDob) ;
	
	@MetaData (size=10)
	public String getSigningAgt() ;
	
	public void setSigningAgt(String signingAgt) ;
	
	@MetaData (size=15)
	public String getPlanId() ;
	
	public void setPlanId(String planId) ;
	
	@MetaData (size=4)
	public Date getHomeOffcRecDate() ;
	
	public void setHomeOffcRecDate(Date homeOffcRecDate) ;
	
	@MetaData (size=3,avref="StateCode")
	public String getIssueState() ;
	
	public void setIssueState(String issueState) ;
	
	@MetaData (size=3,avref="StateCode")
	public String getResidentState() ;
	
	public void setResidentState(String residentState) ;
	
	@MetaData (size=3,avref="StateCode")
	public String getApplicationState() ;
	
	public void setApplicationState(String applicationState) ;
	
	@MetaData (size=3,avref="StateCode")
	public String getDeliveryState() ;
	
	public void setDeliveryState(String deliveryState) ;
	
	@MetaData (size=6)
	public String getIssueCounty() ;
	
	public void setIssueCounty(String issueCounty) ;
	
	@MetaData (size=60)
	public String getUserArea1() ;
	
	public void setUserArea1(String userArea1) ;
	
	@MetaData (size=60)
	public String getUserArea2() ;
	
	public void setUserArea2(String userArea2) ;
	
	@MetaData (size=1)
	public String getConfirmationIdind() ;
	
	public void setConfirmationIdind(String confirmationIdind) ;
	
	@MetaData (size=11)
	public String getConfirmationIdName() ;
	
	public void setConfirmationIdName(String confirmationIdName) ;

	@MetaData (size=10)
	public String getL1AgentId() ;

	public void setL1AgentId(String l1AgentId) ;

	@MetaData (size=3)
	public String getL1AgentProfile() ;

	public void setL1AgentProfile(String l1AgentProfile) ;
	
	public String getSearchInd();

	public void setSearchInd(String searchInd);
	
	@MetaData(size=10)
	public String getTeamId();

	public void setTeamId(String teamId) ;
	
	public Date getOrigProcessDate();

	public void setOrigProcessDate(Date origProcessDate);
	
}

