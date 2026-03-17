package com.csc.fsg.life.aa.arch.bo;

import java.util.Date;

import org.apache.ibatis.type.Alias;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

/* Modification: ENH0789 , ENH1524*/

@Scope("prototype")
@Component("gstrxModel")
@Alias("GSTRX")
public class GstrxModelImpl implements GstrxModel {

	private Long seqNum;
	private String cyclNo;
	private String companyCode;
	private String policyNumber;
	private String trxCode;
	private Date effectiveDate;
	private String groupProcessesInd;
	private String originatorCode;
	private Date processDate;
	private Date origProcessDate;
	private String systemSourceCode;
	private String reversalCode;
	private Double trxAmt;
	private Double adminSeqNo;
	private String coverageSeqNo;
	private String productCode1;
	private String fundNo;
	private String insuredLastName;
	private String policyStatus;
	private String coverageQualifier;
	private String oldCoverageQualifier;
	private String coverageType;
	private Double modelPremium;
	private Double coverageFace;
	private Integer issueAge;
	private String advanceInd;
	private String specialCaseInd;
	private Date issueDate;
	private String coveragePlan;
	private String specialClassCode;
	private String premiumClassCode;
	private String producerGroupCode;
	private Date appSignedDate;
	private Double totalAdvances;
	private Double totalRecoupments;
	private String nonStandardInd;
	private Double nonStandardPrem;
	private String specialClassCommCode;
	private Double specialClassPrem;
	private String rateFactCommCode;
	private Double rateFactPrem;
	private Double flatExtraPremium;
	private String underwrtStatCode;
	private String agentConfoverInd;
	private String commoptionCode;
	private Date insuredDob;
	private String signingAgt;
	private String planId;
	private Date homeOffcRecDate;
	private String issueState;
	private String residentState;
	private String applicationState;
	private String deliveryState;
	private String issueCounty;
	private String userArea1;
	private String userArea2;
	private String confirmationIdind;
	private String confirmationIdName;
	private String l1AgentId;
	private String l1AgentProfile;
	private String searchInd;
	private String teamId;
	
	public GstrxModelImpl() {

	}

	public GstrxModelImpl(GstrxModel gstrxModel) {
		seqNum = gstrxModel.getSeqNum();
		cyclNo = gstrxModel.getCyclNo();
		companyCode = gstrxModel.getCompanyCode();
		policyNumber = gstrxModel.getPolicyNumber();
		trxCode = gstrxModel.getTrxCode();
		effectiveDate = gstrxModel.getEffectiveDate();
		groupProcessesInd = gstrxModel.getGroupProcessesInd();
		originatorCode = gstrxModel.getOriginatorCode();
		processDate = gstrxModel.getProcessDate();
		systemSourceCode = gstrxModel.getSystemSourceCode();
		reversalCode = gstrxModel.getReversalCode();
		trxAmt = gstrxModel.getTrxAmt();
		adminSeqNo = gstrxModel.getAdminSeqNo();
		coverageSeqNo = gstrxModel.getCoverageSeqNo();
		productCode1 = gstrxModel.getProductCode1();
		fundNo = gstrxModel.getFundNo();
		insuredLastName = gstrxModel.getInsuredLastName();
		policyStatus = gstrxModel.getPolicyStatus();
		coverageQualifier = gstrxModel.getCoverageQualifier();
		oldCoverageQualifier = gstrxModel.getOldCoverageQualifier();
		coverageType = gstrxModel.getCoverageType();
		modelPremium = gstrxModel.getModelPremium();
		coverageFace = gstrxModel.getCoverageFace();
		issueAge = gstrxModel.getIssueAge();
		advanceInd = gstrxModel.getAdvanceInd();
		specialCaseInd = gstrxModel.getSpecialCaseInd();
		issueDate = gstrxModel.getIssueDate();
		coveragePlan = gstrxModel.getCoveragePlan();
		specialClassCode = gstrxModel.getSpecialClassCode();
		premiumClassCode = gstrxModel.getPremiumClassCode();
		producerGroupCode = gstrxModel.getProducerGroupCode();
		appSignedDate = gstrxModel.getAppSignedDate();
		totalAdvances = gstrxModel.getTotalAdvances();
		totalRecoupments = gstrxModel.getTotalRecoupments();
		nonStandardInd = gstrxModel.getNonStandardInd();
		nonStandardPrem = gstrxModel.getNonStandardPrem();
		specialClassCommCode = gstrxModel.getSpecialClassCommCode();
		specialClassPrem = gstrxModel.getSpecialClassPrem();
		rateFactCommCode = gstrxModel.getRateFactCommCode();
		rateFactPrem = gstrxModel.getRateFactPrem();
		flatExtraPremium = gstrxModel.getFlatExtraPremium();
		underwrtStatCode = gstrxModel.getUnderwrtStatCode();
		agentConfoverInd = gstrxModel.getAgentConfoverInd();
		commoptionCode = gstrxModel.getCommoptionCode();
		insuredDob = gstrxModel.getInsuredDob();
		signingAgt = gstrxModel.getSigningAgt();
		planId = gstrxModel.getPlanId();
		homeOffcRecDate = gstrxModel.getHomeOffcRecDate();
		issueState = gstrxModel.getIssueState();
		residentState = gstrxModel.getResidentState();
		applicationState = gstrxModel.getApplicationState();
		deliveryState = gstrxModel.getDeliveryState();
		issueCounty = gstrxModel.getIssueCounty();
		userArea1 = gstrxModel.getUserArea1();
		userArea2 = gstrxModel.getUserArea2();
		confirmationIdind = gstrxModel.getConfirmationIdind();
		confirmationIdName = gstrxModel.getConfirmationIdName();
		l1AgentId = gstrxModel.getL1AgentId();
		l1AgentProfile = gstrxModel.getL1AgentProfile();
		teamId=gstrxModel.getTeamId();
		origProcessDate = gstrxModel.getOrigProcessDate();
	}

	public Long getSeqNum() {
		return seqNum;
	}

	public void setSeqNum(Long seqNum) {
		this.seqNum = seqNum;
	}

	public String getCyclNo() {
		return cyclNo;
	}

	public void setCyclNo(String cyclNo) {
		this.cyclNo = cyclNo;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public String getPolicyNumber() {
		return policyNumber;
	}

	public void setPolicyNumber(String policyNumber) {
		this.policyNumber = policyNumber;
	}

	public String getTrxCode() {
		return trxCode;
	}

	public void setTrxCode(String trxCode) {
		this.trxCode = trxCode;
	}

	public Date getEffectiveDate() {
		return effectiveDate;
	}

	public void setEffectiveDate(Date effectiveDate) {
		this.effectiveDate = effectiveDate;
	}

	public String getGroupProcessesInd() {
		return groupProcessesInd;
	}

	public void setGroupProcessesInd(String groupProcessesInd) {
		this.groupProcessesInd = groupProcessesInd;
	}

	public String getOriginatorCode() {
		return originatorCode;
	}

	public void setOriginatorCode(String originatorCode) {
		this.originatorCode = originatorCode;
	}

	public Date getProcessDate() {
		return processDate;
	}

	public void setProcessDate(Date processDate) {
		this.processDate = processDate;
	}

	public String getSystemSourceCode() {
		return systemSourceCode;
	}

	public void setSystemSourceCode(String systemSourceCode) {
		this.systemSourceCode = systemSourceCode;
	}

	public String getReversalCode() {
		return reversalCode;
	}

	public void setReversalCode(String reversalCode) {
		this.reversalCode = reversalCode;
	}

	public Double getTrxAmt() {
		return trxAmt;
	}

	public void setTrxAmt(Double trxAmt) {
		this.trxAmt = trxAmt;
	}

	public Double getAdminSeqNo() {
		return adminSeqNo;
	}

	public void setAdminSeqNo(Double adminSeqNo) {
		this.adminSeqNo = adminSeqNo;
	}

	public String getCoverageSeqNo() {
		return coverageSeqNo;
	}

	public void setCoverageSeqNo(String coverageSeqNo) {
		this.coverageSeqNo = coverageSeqNo;
	}

	public String getProductCode1() {
		return productCode1;
	}

	public void setProductCode1(String productCode1) {
		this.productCode1 = productCode1;
	}

	public String getFundNo() {
		return fundNo;
	}

	public void setFundNo(String fundNo) {
		this.fundNo = fundNo;
	}

	public String getInsuredLastName() {
		return insuredLastName;
	}

	public void setInsuredLastName(String insuredLastName) {
		this.insuredLastName = insuredLastName;
	}

	public String getPolicyStatus() {
		return policyStatus;
	}

	public void setPolicyStatus(String policyStatus) {
		this.policyStatus = policyStatus;
	}

	public String getCoverageQualifier() {
		return coverageQualifier;
	}

	public void setCoverageQualifier(String coverageQualifier) {
		this.coverageQualifier = coverageQualifier;
	}

	public String getOldCoverageQualifier() {
		return oldCoverageQualifier;
	}

	public void setOldCoverageQualifier(String oldCoverageQualifier) {
		this.oldCoverageQualifier = oldCoverageQualifier;
	}

	public String getCoverageType() {
		return coverageType;
	}

	public void setCoverageType(String coverageType) {
		this.coverageType = coverageType;
	}

	public Double getModelPremium() {
		return modelPremium;
	}

	public void setModelPremium(Double modelPremium) {
		this.modelPremium = modelPremium;
	}

	public Double getCoverageFace() {
		return coverageFace;
	}

	public void setCoverageFace(Double coverageFace) {
		this.coverageFace = coverageFace;
	}

	public Integer getIssueAge() {
		return issueAge;
	}

	public void setIssueAge(Integer issueAge) {
		this.issueAge = issueAge;
	}

	public String getAdvanceInd() {
		return advanceInd;
	}

	public void setAdvanceInd(String advanceInd) {
		this.advanceInd = advanceInd;
	}

	public String getSpecialCaseInd() {
		return specialCaseInd;
	}

	public void setSpecialCaseInd(String specialCaseInd) {
		this.specialCaseInd = specialCaseInd;
	}

	public Date getIssueDate() {
		return issueDate;
	}

	public void setIssueDate(Date issueDate) {
		this.issueDate = issueDate;
	}

	public String getCoveragePlan() {
		return coveragePlan;
	}

	public void setCoveragePlan(String coveragePlan) {
		this.coveragePlan = coveragePlan;
	}

	public String getSpecialClassCode() {
		return specialClassCode;
	}

	public void setSpecialClassCode(String specialClassCode) {
		this.specialClassCode = specialClassCode;
	}

	public String getPremiumClassCode() {
		return premiumClassCode;
	}

	public void setPremiumClassCode(String premiumClassCode) {
		this.premiumClassCode = premiumClassCode;
	}

	public String getProducerGroupCode() {
		return producerGroupCode;
	}

	public void setProducerGroupCode(String producerGroupCode) {
		this.producerGroupCode = producerGroupCode;
	}

	public Date getAppSignedDate() {
		return appSignedDate;
	}

	public void setAppSignedDate(Date appSignedDate) {
		this.appSignedDate = appSignedDate;
	}

	public Double getTotalAdvances() {
		return totalAdvances;
	}

	public void setTotalAdvances(Double totalAdvances) {
		this.totalAdvances = totalAdvances;
	}

	public Double getTotalRecoupments() {
		return totalRecoupments;
	}

	public void setTotalRecoupments(Double totalRecoupments) {
		this.totalRecoupments = totalRecoupments;
	}

	public String getNonStandardInd() {
		return nonStandardInd;
	}

	public void setNonStandardInd(String nonStandardInd) {
		this.nonStandardInd = nonStandardInd;
	}

	public Double getNonStandardPrem() {
		return nonStandardPrem;
	}

	public void setNonStandardPrem(Double nonStandardPrem) {
		this.nonStandardPrem = nonStandardPrem;
	}

	public String getSpecialClassCommCode() {
		return specialClassCommCode;
	}

	public void setSpecialClassCommCode(String specialClassCommCode) {
		this.specialClassCommCode = specialClassCommCode;
	}

	public Double getSpecialClassPrem() {
		return specialClassPrem;
	}

	public void setSpecialClassPrem(Double specialClassPrem) {
		this.specialClassPrem = specialClassPrem;
	}

	public String getRateFactCommCode() {
		return rateFactCommCode;
	}

	public void setRateFactCommCode(String rateFactCommCode) {
		this.rateFactCommCode = rateFactCommCode;
	}

	public Double getRateFactPrem() {
		return rateFactPrem;
	}

	public void setRateFactPrem(Double rateFactPrem) {
		this.rateFactPrem = rateFactPrem;
	}

	public Double getFlatExtraPremium() {
		return flatExtraPremium;
	}

	public void setFlatExtraPremium(Double flatExtraPremium) {
		this.flatExtraPremium = flatExtraPremium;
	}

	public String getUnderwrtStatCode() {
		return underwrtStatCode;
	}

	public void setUnderwrtStatCode(String underwrtStatCode) {
		this.underwrtStatCode = underwrtStatCode;
	}

	public String getAgentConfoverInd() {
		return agentConfoverInd;
	}

	public void setAgentConfoverInd(String agentConfoverInd) {
		this.agentConfoverInd = agentConfoverInd;
	}

	public String getCommoptionCode() {
		return commoptionCode;
	}

	public void setCommoptionCode(String commoptionCode) {
		this.commoptionCode = commoptionCode;
	}

	public Date getInsuredDob() {
		return insuredDob;
	}

	public void setInsuredDob(Date insuredDob) {
		this.insuredDob = insuredDob;
	}

	public String getSigningAgt() {
		return signingAgt;
	}

	public void setSigningAgt(String signingAgt) {
		this.signingAgt = signingAgt;
	}

	public String getPlanId() {
		return planId;
	}

	public void setPlanId(String planId) {
		this.planId = planId;
	}

	public Date getHomeOffcRecDate() {
		return homeOffcRecDate;
	}

	public void setHomeOffcRecDate(Date homeOffcRecDate) {
		this.homeOffcRecDate = homeOffcRecDate;
	}

	public String getIssueState() {
		return issueState;
	}

	public void setIssueState(String issueState) {
		this.issueState = issueState;
	}

	public String getResidentState() {
		return residentState;
	}

	public void setResidentState(String residentState) {
		this.residentState = residentState;
	}

	public String getApplicationState() {
		return applicationState;
	}

	public void setApplicationState(String applicationState) {
		this.applicationState = applicationState;
	}

	public String getDeliveryState() {
		return deliveryState;
	}

	public void setDeliveryState(String deliveryState) {
		this.deliveryState = deliveryState;
	}

	public String getIssueCounty() {
		return issueCounty;
	}

	public void setIssueCounty(String issueCounty) {
		this.issueCounty = issueCounty;
	}

	public String getUserArea1() {
		return userArea1;
	}

	public void setUserArea1(String userArea1) {
		this.userArea1 = userArea1;
	}

	public String getUserArea2() {
		return userArea2;
	}

	public void setUserArea2(String userArea2) {
		this.userArea2 = userArea2;
	}

	public String getConfirmationIdind() {
		return confirmationIdind;
	}

	public void setConfirmationIdind(String confirmationIdind) {
		this.confirmationIdind = confirmationIdind;
	}

	public String getConfirmationIdName() {
		return confirmationIdName;
	}

	public void setConfirmationIdName(String confirmationIdName) {
		this.confirmationIdName = confirmationIdName;
	}

	public String getL1AgentId() {
		return l1AgentId;
	}

	public void setL1AgentId(String l1AgentId) {
		this.l1AgentId = l1AgentId;
	}

	public String getL1AgentProfile() {
		return l1AgentProfile;
	}

	public void setL1AgentProfile(String l1AgentProfile) {
		this.l1AgentProfile = l1AgentProfile;
	}
	
	public String getSearchInd() {
		return searchInd;
	}

	public void setSearchInd(String searchInd) {
		this.searchInd = searchInd;
	}
	
	public String getTeamId() {
		return teamId;
	}

	public void setTeamId(String teamId) {
		this.teamId = teamId;
	}
	
	public Date getOrigProcessDate() {
		return origProcessDate;
	}

	public void setOrigProcessDate(Date origProcessDate) {
		this.origProcessDate = origProcessDate;
	}
	

	public String toString() {
		StringBuffer buf = new StringBuffer();

		buf.append("\nseqNum: ");
		buf.append(seqNum);
		buf.append("\ncyclNo: ");
		buf.append(cyclNo);
		buf.append("\ncompanyCode: ");
		buf.append(companyCode);
		buf.append("\npolicyNumber: ");
		buf.append(policyNumber);
		buf.append("\ntrxCode: ");
		buf.append(trxCode);
		buf.append("\nplanCode: ");
		buf.append(coveragePlan);
		buf.append("\neffectiveDate: ");
		buf.append(effectiveDate);
		buf.append("\ngroupProcessesInd: ");
		buf.append(groupProcessesInd);
		buf.append("\noriginatorCode: ");
		buf.append(originatorCode);
		buf.append("\nprocessDate: ");
		buf.append(processDate);
		buf.append("\nsystemSourceCode: ");
		buf.append(systemSourceCode);
		buf.append("\nreversalCode: ");
		buf.append(reversalCode);
		buf.append("\ntrxAmt: ");
		buf.append(trxAmt);
		buf.append("\nadminSeqNo: ");
		buf.append(adminSeqNo);
		buf.append("\ncoverageSeqNo: ");
		buf.append(coverageSeqNo);
		buf.append("\nproductCode1: ");
		buf.append(productCode1);
		buf.append("\nfundNo: ");
		buf.append(fundNo);
		buf.append("\ninsuredLastName: ");
		buf.append(insuredLastName);
		buf.append("\nmodelPremium: ");
		buf.append(modelPremium);
		buf.append("\ncoverageFaceAmt: ");
		buf.append(coverageFace);
		buf.append("\nissueState: ");
		buf.append(issueState);
		buf.append("\nissueDate: ");
		buf.append(issueDate);
		buf.append("\npolicyStatus: ");
		buf.append(policyStatus);
		buf.append("\nuserArea1: ");
		buf.append(userArea1);
		buf.append("\nuserArea2: ");
		buf.append(userArea2);
		buf.append("\nissueAge: ");
		buf.append(issueAge);
		buf.append("\ncoveragePlan: ");
		buf.append(coveragePlan);
		buf.append("\nappSignedDate: ");
		buf.append(appSignedDate);
		buf.append("\nspecialCaseInd: ");
		buf.append(specialCaseInd);
		buf.append("\npremiumClassCode: ");
		buf.append(premiumClassCode);
		buf.append("\nspecialClassCode: ");
		buf.append(specialClassCode);
		buf.append("\ncoverageQualifier: ");
		buf.append(coverageQualifier);
		buf.append("\nnonStdInd: ");
		buf.append(nonStandardInd);
		buf.append("\nnonStandardPrem: ");
		buf.append(nonStandardPrem);
		buf.append("\nresidentState: ");
		buf.append(residentState);
		buf.append("\nissueCounty: ");
		buf.append(issueCounty);
		buf.append("\ninsuredDob: ");
		buf.append(insuredDob);
		buf.append("\nsigningAgt: ");
		buf.append(signingAgt);
		buf.append("\nplanId: ");
		buf.append(planId);
		buf.append("\ncommoptionCode: ");
		buf.append(commoptionCode);
		buf.append("\nhomeOffcRecDate: ");
		buf.append(homeOffcRecDate);
		buf.append("\napplicationState: ");
		buf.append(applicationState);
		buf.append("\ndeliveryState: ");
		buf.append(deliveryState);
		buf.append("\nconfirmationIdind: ");
		buf.append(confirmationIdind);
		buf.append("\nconfirmationIdName: ");
		buf.append(confirmationIdName);
		buf.append("\nl1AgentId: ");
		buf.append(l1AgentId);
		buf.append("\nl1AgentProfile: ");
		buf.append(l1AgentProfile);
		buf.append("\nsearchInd: ");
		buf.append(searchInd);
		buf.append("\nteamId: ");
		buf.append(teamId);
		buf.append("\norigProcessDate: ");
		buf.append(origProcessDate);
		return buf.toString();
	}
}
