package com.csc.fsg.life.aa.arch.bo;

import java.util.Date;

import org.apache.ibatis.type.Alias;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

/* Modifications: ENH0789, ENH1524, ENH1452 */

@Scope("prototype")
@Component("eatrxModel")
@Alias("EATRX")
public class EatrxModelImpl implements EatrxModel {
	private Long seqNo;
	private String cyclNo;
	private String companyCode;
	private String policyNumber;
	private String trxCode;
	private String adminCompanyCd;
	private String planCode;
	private Date effectiveDate;
	private String groupProcessesInd;
	private String originatorCode;
	private Date processDate;
	private String systemSourceCode;
	private String reversalCode;
	private Double trxAmt;
	private Double adminSeqNo;
	private String coverageSeqNo;
	private String productCode1;
	private String fundNo;
	private String insuredLastName;
	private Double antAnualPrem;
	private Double modelPremium;
	private Double coverageFaceAmt;
	private String issueState;
	private Date issueDate;
	private String policyStatus;
	private String stateCompanyCode;
	private String productCode2;
	private String commisionInd;
	private String advanceInd;
	private String billingCountNo;
	private String billingFreq;
	private String billOptionCode;
	private String userArea1;
	private String userArea2;
	private Integer issueAge;
	private String coveragePlan;
	private String lobCode;
	private String serviceAgency;
	private String serviceAgent;
	private String serviceAgentpro;
	private Date appSignedDate;
	private String marketGroupCode;
	private String commisionMethod;
	private String specialCaseInd;
	private String participationCode;
	private String pensionCode;
	private String qualificationCode;
	private String groupIndCode;
	private String targetInd;
	private Double noOflives;
	private String premiumClassCode;
	private String specialClassCode;
	private String replacementType;
	private String coverageQualifier;
	private String nonStdInd;
	private String specialClassCommison;
	private String ratingFactorcommison;
	private Date paidToDate;
	private String underWritingState;
	private String agtConfolOver;
	private String deleteOrigCode;
	private String residentState;
	private String issueCountry;
	private String adminPolicyNo;
	private Date planEffDate;
	private Date underAcceptDate;
	private String planName;
	private String adminClassCode;
	private Date insuredDob;
	private String signingAgt;
	private String planId;
	private String concurrencuyCode;
	private String commoptionCode;
	private Date homeOffcRecDate;
	private String applicationState;
	private String deliveryState;
	private String confirmationIdind;
	private String confirmationIdName;
	private String insureerSex;
	private String joinedId;
	private String l1AgentId;
	private String l1AgentProfile;
	private String searchInd;
	private String teamId;
	private Date origProcessDate;
	
	public EatrxModelImpl() {
		
	}

	public EatrxModelImpl(EatrxModel model) {
		seqNo = model.getSeqNo();
		cyclNo = model.getCyclNo();
		companyCode = model.getCompanyCode();
		policyNumber = model.getPolicyNumber();
		trxCode = model.getTrxCode();
		adminCompanyCd = model.getAdminCompanyCd();
		planCode=model.getPlanCode();
		effectiveDate = model.getEffectiveDate();
		groupProcessesInd = model.getGroupProcessesInd();
		originatorCode = model.getOriginatorCode();
		processDate = model.getProcessDate();
		origProcessDate = model.getOrigProcessDate();
		systemSourceCode = model.getSystemSourceCode();
		reversalCode = model.getReversalCode();
		trxAmt = model.getTrxAmt();
		adminSeqNo = model.getAdminSeqNo();
		coverageSeqNo = model.getCoverageSeqNo();
		productCode1 = model.getProductCode1();
		fundNo = model.getFundNo();
		insuredLastName = model.getInsuredLastName();
		antAnualPrem = model.getAntAnualPrem();
		modelPremium = model.getModelPremium();
		coverageFaceAmt = model.getCoverageFaceAmt();
		issueState = model.getIssueState();
		issueDate = model.getIssueDate();
		policyStatus = model.getPolicyStatus();
		stateCompanyCode = model.getStateCompanyCode();
		productCode2 = model.getProductCode2();
		commisionInd = model.getCommisionInd();
		advanceInd = model.getAdvanceInd();
		billingCountNo = model.getBillingCountNo();
		billingFreq = model.getBillingFreq();
		billOptionCode = model.getBillOptionCode();
		userArea1 = model.getUserArea1();
		userArea2 = model.getUserArea2();
		issueAge = model.getIssueAge();
		coveragePlan = model.getCoveragePlan();
		lobCode = model.getLobCode();
		serviceAgency = model.getServiceAgency();
		serviceAgent = model.getServiceAgent();
		serviceAgentpro = model.getServiceAgentpro();
		appSignedDate = model.getAppSignedDate();
		marketGroupCode = model.getMarketGroupCode();
		commisionMethod = model.getCommisionMethod();
		specialCaseInd = model.getSpecialCaseInd();
		participationCode = model.getParticipationCode();
		pensionCode = model.getPensionCode();
		qualificationCode = model.getQualificationCode();
		groupIndCode = model.getGroupIndCode();
		targetInd = model.getTargetInd();
		noOflives = model.getNoOflives();
		premiumClassCode = model.getPremiumClassCode();
		specialClassCode = model.getSpecialClassCode();
		replacementType = model.getReplacementType();
		coverageQualifier = model.getCoverageQualifier();
		nonStdInd = model.getNonStdInd();
		specialClassCommison = model.getSpecialClassCommison();
		ratingFactorcommison = model.getRatingFactorcommison();
		paidToDate = model.getPaidToDate();
		underWritingState = model.getUnderWritingState();
		agtConfolOver = model.getAgtConfolOver();
		deleteOrigCode = model.getDeleteOrigCode();
		residentState = model.getResidentState();
		issueCountry = model.getIssueCountry();
		adminPolicyNo = model.getAdminPolicyNo();
		planEffDate = model.getPlanEffDate();
		underAcceptDate = model.getUnderAcceptDate();
		planName = model.getPlanName();
		adminClassCode = model.getAdminClassCode();
		insuredDob = model.getInsuredDob();
		signingAgt = model.getSigningAgt();
		planId = model.getPlanId();
		concurrencuyCode = model.getConcurrencuyCode();
		commoptionCode = model.getCommoptionCode();
		homeOffcRecDate = model.getHomeOffcRecDate();
		applicationState = model.getApplicationState();
		deliveryState = model.getDeliveryState();
		confirmationIdind = model.getConfirmationIdind();
		confirmationIdName = model.getConfirmationIdName();
		insureerSex = model.getInsureerSex();
		joinedId = model.getJoinedId();
		l1AgentId = model.getL1AgentId();
		l1AgentProfile = model.getL1AgentProfile();
		searchInd = model.getSearchInd();
		teamId = model.getTeamId();
	}

	public Long getSeqNo() {
		return seqNo;
	}

	public void setSeqNo(Long seqNo) {
		this.seqNo = seqNo;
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
	
	public String getAdminCompanyCd() {
		return adminCompanyCd;
	}
	
	public void setAdminCompanyCd(String adminCompanyCd) {
		this.adminCompanyCd = adminCompanyCd;
	}
	
	public String getPlanCode() {
		return planCode;
	}

	public void setPlanCode(String planCode) {
		this.planCode = planCode;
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

	public Double getAntAnualPrem() {
		return antAnualPrem;
	}

	public void setAntAnualPrem(Double antAnualPrem) {
		this.antAnualPrem = antAnualPrem;
	}

	public Double getModelPremium() {
		return modelPremium;
	}

	public void setModelPremium(Double modelPremium) {
		this.modelPremium = modelPremium;
	}

	public Double getCoverageFaceAmt() {
		return coverageFaceAmt;
	}

	public void setCoverageFaceAmt(Double coverageFaceAmt) {
		this.coverageFaceAmt = coverageFaceAmt;
	}

	public String getIssueState() {
		return issueState;
	}

	public void setIssueState(String issueState) {
		this.issueState = issueState;
	}

	public Date getIssueDate() {
		return issueDate;
	}

	public void setIssueDate(Date issueDate) {
		this.issueDate = issueDate;
	}

	public String getPolicyStatus() {
		return policyStatus;
	}

	public void setPolicyStatus(String policyStatus) {
		this.policyStatus = policyStatus;
	}

	public String getStateCompanyCode() {
		return stateCompanyCode;
	}

	public void setStateCompanyCode(String stateCompanyCode) {
		this.stateCompanyCode = stateCompanyCode;
	}

	public String getProductCode2() {
		return productCode2;
	}

	public void setProductCode2(String productCode2) {
		this.productCode2 = productCode2;
	}

	public String getCommisionInd() {
		return commisionInd;
	}

	public void setCommisionInd(String commisionInd) {
		this.commisionInd = commisionInd;
	}

	public String getAdvanceInd() {
		return advanceInd;
	}

	public void setAdvanceInd(String advanceInd) {
		this.advanceInd = advanceInd;
	}

	public String getBillingCountNo() {
		return billingCountNo;
	}

	public void setBillingCountNo(String billingCountNo) {
		this.billingCountNo = billingCountNo;
	}

	public String getBillingFreq() {
		return billingFreq;
	}

	public void setBillingFreq(String billingFreq) {
		this.billingFreq = billingFreq;
	}

	public String getBillOptionCode() {
		return billOptionCode;
	}

	public void setBillOptionCode(String billOptionCode) {
		this.billOptionCode = billOptionCode;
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

	public Integer getIssueAge() {
		return issueAge;
	}

	public void setIssueAge(Integer issueAge) {
		this.issueAge = issueAge;
	}

	public String getCoveragePlan() {
		return coveragePlan;
	}

	public void setCoveragePlan(String coveragePlan) {
		this.coveragePlan = coveragePlan;
	}

	public String getLobCode() {
		return lobCode;
	}

	public void setLobCode(String lobCode) {
		this.lobCode = lobCode;
	}

	public String getServiceAgency() {
		return serviceAgency;
	}

	public void setServiceAgency(String serviceAgency) {
		this.serviceAgency = serviceAgency;
	}

	public String getServiceAgent() {
		return serviceAgent;
	}

	public void setServiceAgent(String serviceAgent) {
		this.serviceAgent = serviceAgent;
	}

	public String getServiceAgentpro() {
		return serviceAgentpro;
	}

	public void setServiceAgentpro(String serviceAgentpro) {
		this.serviceAgentpro = serviceAgentpro;
	}

	public Date getAppSignedDate() {
		return appSignedDate;
	}

	public void setAppSignedDate(Date appSignedDate) {
		this.appSignedDate = appSignedDate;
	}

	public String getMarketGroupCode() {
		return marketGroupCode;
	}

	public void setMarketGroupCode(String marketGroupCode) {
		this.marketGroupCode = marketGroupCode;
	}

	public String getCommisionMethod() {
		return commisionMethod;
	}

	public void setCommisionMethod(String commisionMethod) {
		this.commisionMethod = commisionMethod;
	}

	public String getSpecialCaseInd() {
		return specialCaseInd;
	}

	public void setSpecialCaseInd(String specialCaseInd) {
		this.specialCaseInd = specialCaseInd;
	}

	public String getParticipationCode() {
		return participationCode;
	}

	public void setParticipationCode(String participationCode) {
		this.participationCode = participationCode;
	}

	public String getPensionCode() {
		return pensionCode;
	}

	public void setPensionCode(String pensionCode) {
		this.pensionCode = pensionCode;
	}

	public String getQualificationCode() {
		return qualificationCode;
	}

	public void setQualificationCode(String qualificationCode) {
		this.qualificationCode = qualificationCode;
	}

	public String getGroupIndCode() {
		return groupIndCode;
	}

	public void setGroupIndCode(String groupIndCode) {
		this.groupIndCode = groupIndCode;
	}

	public String getTargetInd() {
		return targetInd;
	}

	public void setTargetInd(String targetInd) {
		this.targetInd = targetInd;
	}

	public Double getNoOflives() {
		return noOflives;
	}

	public void setNoOflives(Double noOflives) {
		this.noOflives = noOflives;
	}

	public String getPremiumClassCode() {
		return premiumClassCode;
	}

	public void setPremiumClassCode(String premiumClassCode) {
		this.premiumClassCode = premiumClassCode;
	}

	public String getSpecialClassCode() {
		return specialClassCode;
	}

	public void setSpecialClassCode(String specialClassCode) {
		this.specialClassCode = specialClassCode;
	}

	public String getReplacementType() {
		return replacementType;
	}

	public void setReplacementType(String replacementType) {
		this.replacementType = replacementType;
	}

	public String getCoverageQualifier() {
		return coverageQualifier;
	}

	public void setCoverageQualifier(String coverageQualifier) {
		this.coverageQualifier = coverageQualifier;
	}

	public String getNonStdInd() {
		return nonStdInd;
	}

	public void setNonStdInd(String nonStdInd) {
		this.nonStdInd = nonStdInd;
	}

	public String getSpecialClassCommison() {
		return specialClassCommison;
	}

	public void setSpecialClassCommison(String specialClassCommison) {
		this.specialClassCommison = specialClassCommison;
	}

	public String getRatingFactorcommison() {
		return ratingFactorcommison;
	}

	public void setRatingFactorcommison(String ratingFactorcommison) {
		this.ratingFactorcommison = ratingFactorcommison;
	}

	public Date getPaidToDate() {
		return paidToDate;
	}

	public void setPaidToDate(Date paidToDate) {
		this.paidToDate = paidToDate;
	}

	public String getUnderWritingState() {
		return underWritingState;
	}

	public void setUnderWritingState(String underWritingState) {
		this.underWritingState = underWritingState;
	}

	public String getAgtConfolOver() {
		return agtConfolOver;
	}

	public void setAgtConfolOver(String agtConfolOver) {
		this.agtConfolOver = agtConfolOver;
	}

	public String getDeleteOrigCode() {
		return deleteOrigCode;
	}

	public void setDeleteOrigCode(String deleteOrigCode) {
		this.deleteOrigCode = deleteOrigCode;
	}

	public String getResidentState() {
		return residentState;
	}

	public void setResidentState(String residentState) {
		this.residentState = residentState;
	}

	public String getIssueCountry() {
		return issueCountry;
	}

	public void setIssueCountry(String issueCountry) {
		this.issueCountry = issueCountry;
	}

	public String getAdminPolicyNo() {
		return adminPolicyNo;
	}

	public void setAdminPolicyNo(String adminPolicyNo) {
		this.adminPolicyNo = adminPolicyNo;
	}

	public Date getPlanEffDate() {
		return planEffDate;
	}

	public void setPlanEffDate(Date planEffDate) {
		this.planEffDate = planEffDate;
	}

	public Date getUnderAcceptDate() {
		return underAcceptDate;
	}

	public void setUnderAcceptDate(Date underAcceptDate) {
		this.underAcceptDate = underAcceptDate;
	}

	public String getPlanName() {
		return planName;
	}

	public void setPlanName(String planName) {
		this.planName = planName;
	}

	public String getAdminClassCode() {
		return adminClassCode;
	}

	public void setAdminClassCode(String adminClassCode) {
		this.adminClassCode = adminClassCode;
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

	public String getConcurrencuyCode() {
		return concurrencuyCode;
	}

	public void setConcurrencuyCode(String concurrencuyCode) {
		this.concurrencuyCode = concurrencuyCode;
	}

	public String getCommoptionCode() {
		return commoptionCode;
	}

	public void setCommoptionCode(String commoptionCode) {
		this.commoptionCode = commoptionCode;
	}

	public Date getHomeOffcRecDate() {
		return homeOffcRecDate;
	}

	public void setHomeOffcRecDate(Date homeOffcRecDate) {
		this.homeOffcRecDate = homeOffcRecDate;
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

	public String getInsureerSex() {
		return insureerSex;
	}

	public void setInsureerSex(String insureerSex) {
		this.insureerSex = insureerSex;
	}

	public String getJoinedId() {
		return joinedId;
	}

	public void setJoinedId(String joinedId) {
		this.joinedId = joinedId;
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

	// toString
	
	public String toString() {
		StringBuffer buf = new StringBuffer();
		// -----------\
		buf.append("\ncyclNo: ");
		buf.append(cyclNo);
		buf.append("\ncompanyCode: ");
		buf.append(companyCode);
		buf.append("\npolicyNumber: ");
		buf.append(policyNumber);
		buf.append("\ntrxCode: ");
		buf.append(trxCode);
		buf.append("\nadminCompanyCd: ");
		buf.append(adminCompanyCd);
		buf.append("\nplanCode: ");
		buf.append(planCode);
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
		buf.append("\nantAnualPrem: ");
		buf.append(antAnualPrem);
		buf.append("\nmodelPremium: ");
		buf.append(modelPremium);
		buf.append("\ncoverageFaceAmt: ");
		buf.append(coverageFaceAmt);
		buf.append("\nissueState: ");
		buf.append(issueState);
		buf.append("\nissueDate: ");
		buf.append(issueDate);
		buf.append("\npolicyStatus: ");
		buf.append(policyStatus);
		buf.append("\nstateCompanyCode: ");
		buf.append(stateCompanyCode);
		buf.append("\nproductCode2: ");
		buf.append(productCode2);
		buf.append("\ncommisionInd: ");
		buf.append(commisionInd);
		buf.append("\nadvanceIndn: ");
		buf.append(advanceInd);
		buf.append("\nbillingCountNo: ");
		buf.append(billingCountNo);
		buf.append("\nbillingFreq: ");
		buf.append(billingFreq);
		buf.append("\nbillOptionCode: ");
		buf.append(billOptionCode);
		buf.append("\nuserArea1: ");
		buf.append(userArea1);
		buf.append("\nuserArea2: ");
		buf.append(userArea2);
		buf.append("\nissueAge: ");
		buf.append(issueAge);
		buf.append("\ncoveragePlan: ");
		buf.append(coveragePlan);
		buf.append("\nlobCode: ");
		buf.append(lobCode);
		buf.append("\nserviceAgency: ");
		buf.append(serviceAgency);
		buf.append("\nserviceAgent: ");
		buf.append(serviceAgent);
		buf.append("\nserviceAgentpro: ");
		buf.append(serviceAgentpro);
		buf.append("\nappSignedDate: ");
		buf.append(appSignedDate);
		buf.append("\nmarketGroupCode: ");
		buf.append(marketGroupCode);
		buf.append("\ncommisionMethod: ");
		buf.append(commisionMethod);
		buf.append("\nspecialCaseInd: ");
		buf.append(specialCaseInd);
		buf.append("\nparticipationCode: ");
		buf.append(participationCode);
		buf.append("\npensionCode: ");
		buf.append(pensionCode);
		buf.append("\nqualificationCode: ");
		buf.append(qualificationCode);
		buf.append("\ngroupIndCode: ");
		buf.append(groupIndCode);
		buf.append("\ntargetInd: ");
		buf.append(targetInd);
		buf.append("\nnoOflives: ");
		buf.append(noOflives);
		buf.append("\npremiumClassCode: ");
		buf.append(premiumClassCode);
		buf.append("\nspecialClassCode: ");
		buf.append(specialClassCode);
		buf.append("\nreplacementType: ");
		buf.append(replacementType);
		buf.append("\ncoverageQualifier: ");
		buf.append(coverageQualifier);
		buf.append("\nnonStdInd: ");
		buf.append(nonStdInd);
		buf.append("\nspecialClassCommison: ");
		buf.append(specialClassCommison);
		buf.append("\nratingFactorcommison: ");
		buf.append(ratingFactorcommison);
		buf.append("\npaidToDate: ");
		buf.append(paidToDate);
		buf.append("\nunderWritingState: ");
		buf.append(underWritingState);
		buf.append("\nagtConfolOver: ");
		buf.append(agtConfolOver);
		buf.append("\ndeleteOrigCode: ");
		buf.append(deleteOrigCode);
		buf.append("\nresidentState: ");
		buf.append(residentState);
		buf.append("\nissueCountry: ");
		buf.append(issueCountry);
		buf.append("\nadminPolicyNo: ");
		buf.append(adminPolicyNo);
		buf.append("\nplanEffDate: ");
		buf.append(planEffDate);
		buf.append("\nunderAcceptDate: ");
		buf.append(underAcceptDate);
		buf.append("\nplanName: ");
		buf.append(planName);
		buf.append("\nadminClassCode: ");
		buf.append(adminClassCode);
		buf.append("\ninsuredDob: ");
		buf.append(insuredDob);
		buf.append("\nsigningAgt: ");
		buf.append(signingAgt);
		buf.append("\nplanId: ");
		buf.append(planId);
		buf.append("\nconcurrencuyCode: ");
		buf.append(concurrencuyCode);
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
		buf.append("\ninsureerSex: ");
		buf.append(insureerSex);
		buf.append("\njoinedId: ");
		buf.append(joinedId);
		buf.append("\nl1AgentId: ");
		buf.append(l1AgentId);
		buf.append("\nl1AgentProfile: ");
		buf.append(l1AgentProfile);
		buf.append("\nteamId: ");
		buf.append(teamId);
		buf.append("\norigProcessDate: ");
		buf.append(origProcessDate);
		return buf.toString();
	}
	
}
