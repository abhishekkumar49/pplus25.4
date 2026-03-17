package com.csc.fsg.life.webapp.export;

import com.csc.fsg.life.webapp.util.StringUtility;

/* Modifications : PPLUSDEV-13571, ENH1452*/

public class PolicyAdd extends CommonData {

	private String insuredLastName;
	private String antAnnualPrem;
	private String modalPremium;
	private String coverageFaceAmt;
	private String issueState;
	private String issueDate;
	private String policyStatus;
	private String statCompanyCode;
	private String productCode2;
	private String commissionInd;
	private String advanceIndicator;
	private String billingClientNum;
	private String billingFrequency;
	private String billOptionCode;
	private String beginSkipDate1;
	private String numberOfskips1;
	private String restartBillingDate1;
	private String beginSkipDate2;
	private String numberOfskips2;
	private String restartBillingDate2;
	private String userArea1;
	private String userArea2;
	private String issueAge;
	private String coveragePlanCd;
	private String l1AgentId1;
	private String l1AgentPro1;
	private String commPct1st1;
	private String commPctRnl1;
	private String prodPct1st1;
	private String prodPctRnl1;
	private String salesGroup;
	private String l1AgentId2;
	private String l1AgentPro2;
	private String commPct1st2;
	private String commPctRnl2;
	private String prodPct1st2;
	private String prodPctRnl2;
	private String l1AgentId3;
	private String l1AgentPro3;
	private String commPct1st3;
	private String commPctRnl3;
	private String prodPct1st3;
	private String prodPctRnl3;
	private String l1AgentId4;
	private String l1AgentPro4;
	private String commPct1st4;
	private String commPctRnl4;
	private String prodPct1st4;
	private String prodPctRnl4;
	private String l1AgentId5;
	private String l1AgentPro5;
	private String commPct1st5;
	private String commPctRnl5;
	private String prodPct1st5;
	private String prodPctRnl5;
	private String l1AgentId6;
	private String l1AgentPro6;
	private String commPct1st6;
	private String commPctRnl6;
	private String prodPct1st6;
	private String prodPctRnl6;
	private String l1AgentId7;
	private String l1AgentPro7;
	private String commPct1st7;
	private String commPctRnl7;
	private String prodPct1st7;
	private String prodPctRnl7;
	private String l1AgentId8;
	private String l1AgentPro8;
	private String commPct1st8;
	private String commPctRnl8;
	private String prodPct1st8;
	private String prodPctRnl8;
	private String l1AgentId9;
	private String l1AgentPro9;
	private String commPct1st9;
	private String commPctRnl9;
	private String prodPct1st9;
	private String prodPctRnl9;
	private String l1AgentId10;
	private String l1AgentPro10;
	private String commPct1st10;
	private String commPctRnl10;
	private String prodPct1st10;
	private String prodPctRnl10;
	private String lineOfBusinessCode;
	private String servicingAgencyCode;
	private String servicingAgent;
	private String servicingAgentProfile;
	private String applicationSignedDate;
	private String totalPolicyAdvances;
	private String totalRecoupmnets;
	private String marketGroupCode;
	private String commissionMethod;
	private String specialCaseIndicator;
	private String participationCode;
	private String pensionCode;
	private String qualificationCode;
	private String groupIndividualCode;
	private String targetIndicator;
	private String insuredSex;
	private String numberOfLives;
	private String filler;
	private String jointInd;
	private String premiumClassCode;
	private String specialClassCode;
	private String replacementType;
	private String coverageQualifier;
	private String nonStandardInd;
	private String nonStandardPremium;
	private String specialClassCommissionCode;
	private String specialClassPremium;
	private String ratingFactorCommissionCode;
	private String ratingFactorPremium;
	private String flatExtraCommissionCode1;
	private String flatExtraCommissionCode2;
	private String flatExtraCommissionCode;
	private String flatExtraCommissionCode4;
	private String flatExtraCommissionCode5;
	private String flatExtraCommissionCode6;
	private String flatExtraPremium;
	private String paidToDate;
	private String underwritingStatusCode;
	private String agentConflictOverrideInd;
	private String deleteOriginationCode;
	private String residentState;
	private String issueCounty;
	private String adminPolNumber;
	private String planEffectiveDate;
	private String underwritingAcceptDate;
	private String planName;
	private String adminClassCode;
	private String insuredDob;
	private String signingAgent;
	private String planId;
	private String concurrencyCode;
	private String commOptionCode;
	private String origLevel1Id1;
	private String origLevel1Profile1;
	private String origLevel1Id2;
	private String origLevel1Profile2;
	private String origLevel1Id3;
	private String origLevel1Profile3;
	private String origLevel1Id4;
	private String origLevel1Profile4;
	private String origLevel1Id5;
	private String origLevel1Profile5;
	private String origLevel1Id6;
	private String origLevel1Profile6;
	private String origLevel1Id7;
	private String origLevel1Profile7;
	private String origLevel1Id8;
	private String origLevel1Profile8;
	private String origLevel1Id9;
	private String origLevel1Profile9;
	private String origLevel1Id10;
	private String origLevel1Profile10;
	private String pcrHoRecvdDate;
	private String pcrApplnState;
	private String pcrDeliveryState;
	private String flatExtraCommissionCode3;
	private String adminCompanyCd;

	public String getInsuredLastName() {
		return StringUtility.getLeftJustifiedString(insuredLastName, 35);
	}

	public void setInsuredLastName(String insuredLastName) {
		this.insuredLastName = insuredLastName;
	}

	public String getAntAnnualPrem(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(antAnnualPrem, 9, 2, "0", formatForCSV);
	}

	public void setAntAnnualPrem(String antAnnualPrem) {
		this.antAnnualPrem = antAnnualPrem;
	}

	public String getModalPremium(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(modalPremium, 9, 2, "0", formatForCSV);
	}

	public void setModalPremium(String modalPremium) {
		this.modalPremium = modalPremium;
	}

	public String getCoverageFaceAmt(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(coverageFaceAmt, 9, 2, "0", formatForCSV);
	}

	public void setCoverageFaceAmt(String coverageFaceAmt) {
		this.coverageFaceAmt = coverageFaceAmt;
	}

	public String getIssueState() {
		return StringUtility.getLeftJustifiedString(issueState, 3);
	}

	public void setIssueState(String issueState) {
		this.issueState = issueState;
	}

	public String getIssueDate() {
		return StringUtility.getLeftJustifiedString(issueDate, 8, "0");
	}

	public void setIssueDate(String issueDate) {
		this.issueDate = issueDate;
	}

	public String getPolicyStatus() {
		return StringUtility.getLeftJustifiedString(policyStatus, 1);
	}

	public void setPolicyStatus(String policyStatus) {
		this.policyStatus = policyStatus;
	}

	public String getStatCompanyCode() {
		return StringUtility.getLeftJustifiedString(statCompanyCode, 3);
	}

	public void setStatCompanyCode(String statCompanyCode) {
		this.statCompanyCode = statCompanyCode;
	}

	public String getProductCode2() {
		return StringUtility.getLeftJustifiedString(productCode2, 2);
	}

	public void setProductCode2(String productCode2) {
		this.productCode2 = productCode2;
	}

	public String getCommissionInd() {
		return StringUtility.getLeftJustifiedString(commissionInd, 1);
	}

	public void setCommissionInd(String commissionInd) {
		this.commissionInd = commissionInd;
	}

	public String getAdvanceIndicator() {
		return StringUtility.getLeftJustifiedString(advanceIndicator, 1);
	}

	public void setAdvanceIndicator(String advanceIndicator) {
		this.advanceIndicator = advanceIndicator;
	}

	public String getBillingClientNum() {
		return StringUtility.getLeftJustifiedString(billingClientNum, 15);
	}

	public void setBillingClientNum(String billingClientNum) {
		this.billingClientNum = billingClientNum;
	}

	public String getBillingFrequency() {
		return StringUtility.getLeftJustifiedString(billingFrequency, 2);
	}

	public void setBillingFrequency(String billingFrequency) {
		this.billingFrequency = billingFrequency;
	}

	public String getBillOptionCode() {
		return StringUtility.getLeftJustifiedString(billOptionCode, 1);
	}

	public void setBillOptionCode(String billOptionCode) {
		this.billOptionCode = billOptionCode;
	}

	public String getBeginSkipDate1() {
		return StringUtility.getLeftJustifiedString(beginSkipDate1, 4, "0");
	}

	public void setBeginSkipDate1(String beginSkipDate1) {
		this.beginSkipDate1 = beginSkipDate1;
	}

	public String getNumberOfskips1() {
		return StringUtility.getLeftJustifiedString(numberOfskips1, 2, "0");
	}

	public void setNumberOfskips1(String numberOfskips1) {
		this.numberOfskips1 = numberOfskips1;
	}

	public String getRestartBillingDate1() {
		return StringUtility.getLeftJustifiedString(restartBillingDate1, 4, "0");
	}

	public void setRestartBillingDate1(String restartBillingDate1) {
		this.restartBillingDate1 = restartBillingDate1;
	}

	public String getBeginSkipDate2() {
		return StringUtility.getLeftJustifiedString(beginSkipDate2, 4, "0");
	}

	public void setBeginSkipDate2(String beginSkipDate2) {
		this.beginSkipDate2 = beginSkipDate2;
	}

	public String getNumberOfskips2() {
		return StringUtility.getLeftJustifiedString(numberOfskips2, 2, "0");
	}

	public void setNumberOfskips2(String numberOfskips2) {
		this.numberOfskips2 = numberOfskips2;
	}

	public String getRestartBillingDate2() {
		return StringUtility.getLeftJustifiedString(restartBillingDate2, 4, "0");
	}

	public void setRestartBillingDate2(String restartBillingDate2) {
		this.restartBillingDate2 = restartBillingDate2;
	}

	public String getUserArea1() {
		return StringUtility.getLeftJustifiedString(userArea1, 60);
	}

	public void setUserArea1(String userArea1) {
		this.userArea1 = userArea1;
	}

	public String getUserArea2() {
		return StringUtility.getLeftJustifiedString(userArea2, 60);
	}

	public void setUserArea2(String userArea2) {
		this.userArea2 = userArea2;
	}

	public String getIssueAge() {
		return StringUtility.getDecimalAsJustifiedString(issueAge, 3, 0, "0", false);
	}

	public void setIssueAge(String issueAge) {
		this.issueAge = issueAge;
	}

	public String getCoveragePlanCd() {
		return StringUtility.getLeftJustifiedString(coveragePlanCd, 6);
	}

	public void setCoveragePlanCd(String coveragePlanCd) {
		this.coveragePlanCd = coveragePlanCd;
	}

	public String getL1AgentId1() {
		return StringUtility.getRightJustifiedString(l1AgentId1, 10);
	}

	public void setL1AgentId1(String l1AgentId1) {
		this.l1AgentId1 = l1AgentId1;
	}

	public String getL1AgentPro1() {
		return StringUtility.getLeftJustifiedString(l1AgentPro1, 3);
	}

	public void setL1AgentPro1(String l1AgentPro1) {
		this.l1AgentPro1 = l1AgentPro1;
	}

	public String getCommPct1st1(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(commPct1st1, 3, 2, "0", formatForCSV);
	}

	public void setCommPct1st1(String commPct1st1) {
		this.commPct1st1 = commPct1st1;
	}

	public String getCommPctRnl1(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(commPctRnl1, 3, 2, "0", formatForCSV);
	}

	public void setCommPctRnl1(String commPctRnl1) {
		this.commPctRnl1 = commPctRnl1;
	}

	public String getProdPct1st1(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(prodPct1st1, 3, 2, "0", formatForCSV);
	}

	public void setProdPct1st1(String prodPct1st1) {
		this.prodPct1st1 = prodPct1st1;
	}

	public String getProdPctRnl1(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(prodPctRnl1, 3, 2, "0", formatForCSV);
	}

	public void setProdPctRnl1(String prodPctRnl1) {
		this.prodPctRnl1 = prodPctRnl1;
	}

	public String getSalesGroup() {
		return StringUtility.getLeftJustifiedString(salesGroup, 3);
	}

	public void setSalesGroup(String salesGroup) {
		this.salesGroup = salesGroup;
	}

	public String getL1AgentId2() {
		return StringUtility.getRightJustifiedString(l1AgentId2, 10);
	}

	public void setL1AgentId2(String l1AgentId2) {
		this.l1AgentId2 = l1AgentId2;
	}

	public String getL1AgentPro2() {
		return StringUtility.getLeftJustifiedString(l1AgentPro2, 3);
	}

	public void setL1AgentPro2(String l1AgentPro2) {
		this.l1AgentPro2 = l1AgentPro2;
	}

	public String getCommPct1st2(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(commPct1st2, 3, 2, "0", formatForCSV);
	}

	public void setCommPct1st2(String commPct1st2) {
		this.commPct1st2 = commPct1st2;
	}

	public String getCommPctRnl2(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(commPctRnl2, 3, 2, "0", formatForCSV);
	}

	public void setCommPctRnl2(String commPctRnl2) {
		this.commPctRnl2 = commPctRnl2;
	}

	public String getProdPct1st2(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(prodPct1st2, 3, 2, "0", formatForCSV);
	}

	public void setProdPct1st2(String prodPct1st2) {
		this.prodPct1st2 = prodPct1st2;
	}

	public String getProdPctRnl2(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(prodPctRnl2, 3, 2, "0", formatForCSV);
	}

	public void setProdPctRnl2(String prodPctRnl2) {
		this.prodPctRnl2 = prodPctRnl2;
	}

	public String getL1AgentId3() {
		return StringUtility.getRightJustifiedString(l1AgentId3, 10);
	}

	public void setL1AgentId3(String l1AgentId3) {
		this.l1AgentId3 = l1AgentId3;
	}

	public String getL1AgentPro3() {
		return StringUtility.getLeftJustifiedString(l1AgentPro3, 3);
	}

	public void setL1AgentPro3(String l1AgentPro3) {
		this.l1AgentPro3 = l1AgentPro3;
	}

	public String getCommPct1st3(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(commPct1st3, 3, 2, "0", formatForCSV);
	}

	public void setCommPct1st3(String commPct1st3) {
		this.commPct1st3 = commPct1st3;
	}

	public String getCommPctRnl3(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(commPctRnl3, 3, 2, "0", formatForCSV);
	}

	public void setCommPctRnl3(String commPctRnl3) {
		this.commPctRnl3 = commPctRnl3;
	}

	public String getProdPct1st3(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(prodPct1st3, 3, 2, "0", formatForCSV);
	}

	public void setProdPct1st3(String prodPct1st3) {
		this.prodPct1st3 = prodPct1st3;
	}

	public String getProdPctRnl3(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(prodPctRnl3, 3, 2, "0", formatForCSV);
	}

	public void setProdPctRnl3(String prodPctRnl3) {
		this.prodPctRnl3 = prodPctRnl3;
	}

	public String getL1AgentId4() {
		return StringUtility.getRightJustifiedString(l1AgentId4, 10);
	}

	public void setL1AgentId4(String l1AgentId4) {
		this.l1AgentId4 = l1AgentId4;
	}

	public String getL1AgentPro4() {
		return StringUtility.getLeftJustifiedString(l1AgentPro4, 3);
	}

	public void setL1AgentPro4(String l1AgentPro4) {
		this.l1AgentPro4 = l1AgentPro4;
	}

	public String getCommPct1st4(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(commPct1st4, 3, 2, "0", formatForCSV);
	}

	public void setCommPct1st4(String commPct1st4) {
		this.commPct1st4 = commPct1st4;
	}

	public String getCommPctRnl4(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(commPctRnl4, 3, 2, "0", formatForCSV);
	}

	public void setCommPctRnl4(String commPctRnl4) {
		this.commPctRnl4 = commPctRnl4;
	}

	public String getProdPct1st4(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(prodPct1st4, 3, 2, "0", formatForCSV);
	}

	public void setProdPct1st4(String prodPct1st4) {
		this.prodPct1st4 = prodPct1st4;
	}

	public String getProdPctRnl4(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(prodPctRnl4, 3, 2, "0", formatForCSV);
	}

	public void setProdPctRnl4(String prodPctRnl4) {
		this.prodPctRnl4 = prodPctRnl4;
	}

	public String getL1AgentId5() {
		return StringUtility.getRightJustifiedString(l1AgentId5, 10);
	}

	public void setL1AgentId5(String l1AgentId5) {
		this.l1AgentId5 = l1AgentId5;
	}

	public String getL1AgentPro5() {
		return StringUtility.getLeftJustifiedString(l1AgentPro5, 3);
	}

	public void setL1AgentPro5(String l1AgentPro5) {
		this.l1AgentPro5 = l1AgentPro5;
	}

	public String getCommPct1st5(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(commPct1st5, 3, 2, "0", formatForCSV);
	}

	public void setCommPct1st5(String commPct1st5) {
		this.commPct1st5 = commPct1st5;
	}

	public String getCommPctRnl5(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(commPctRnl5, 3, 2, "0", formatForCSV);
	}

	public void setCommPctRnl5(String commPctRnl5) {
		this.commPctRnl5 = commPctRnl5;
	}

	public String getProdPct1st5(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(prodPct1st5, 3, 2, "0", formatForCSV);
	}

	public void setProdPct1st5(String prodPct1st5) {
		this.prodPct1st5 = prodPct1st5;
	}

	public String getProdPctRnl5(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(prodPctRnl5, 3, 2, "0", formatForCSV);
	}

	public void setProdPctRnl5(String prodPctRnl5) {
		this.prodPctRnl5 = prodPctRnl5;
	}

	public String getL1AgentId6() {
		return StringUtility.getRightJustifiedString(l1AgentId6, 10);
	}

	public void setL1AgentId6(String l1AgentId6) {
		this.l1AgentId6 = l1AgentId6;
	}

	public String getL1AgentPro6() {
		return StringUtility.getLeftJustifiedString(l1AgentPro6, 3);
	}

	public void setL1AgentPro6(String l1AgentPro6) {
		this.l1AgentPro6 = l1AgentPro6;
	}

	public String getCommPct1st6(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(commPct1st6, 3, 2, "0", formatForCSV);
	}

	public void setCommPct1st6(String commPct1st6) {
		this.commPct1st6 = commPct1st6;
	}

	public String getCommPctRnl6(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(commPctRnl6, 3, 2, "0", formatForCSV);
	}

	public void setCommPctRnl6(String commPctRnl6) {
		this.commPctRnl6 = commPctRnl6;
	}

	public String getProdPct1st6(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(prodPct1st6, 3, 2, "0", formatForCSV);
	}

	public void setProdPct1st6(String prodPct1st6) {
		this.prodPct1st6 = prodPct1st6;
	}

	public String getProdPctRnl6(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(prodPctRnl6, 3, 2, "0", formatForCSV);
	}

	public void setProdPctRnl6(String prodPctRnl6) {
		this.prodPctRnl6 = prodPctRnl6;
	}

	public String getL1AgentId7() {
		return StringUtility.getRightJustifiedString(l1AgentId7, 10);
	}

	public void setL1AgentId7(String l1AgentId7) {
		this.l1AgentId7 = l1AgentId7;
	}

	public String getL1AgentPro7() {
		return StringUtility.getLeftJustifiedString(l1AgentPro7, 3);
	}

	public void setL1AgentPro7(String l1AgentPro7) {
		this.l1AgentPro7 = l1AgentPro7;
	}

	public String getCommPct1st7(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(commPct1st7, 3, 2, "0", formatForCSV);
	}

	public void setCommPct1st7(String commPct1st7) {
		this.commPct1st7 = commPct1st7;
	}

	public String getCommPctRnl7(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(commPctRnl7, 3, 2, "0", formatForCSV);
	}

	public void setCommPctRnl7(String commPctRnl7) {
		this.commPctRnl7 = commPctRnl7;
	}

	public String getProdPct1st7(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(prodPct1st7, 3, 2, "0", formatForCSV);
	}

	public void setProdPct1st7(String prodPct1st7) {
		this.prodPct1st7 = prodPct1st7;
	}

	public String getProdPctRnl7(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(prodPctRnl7, 3, 2, "0", formatForCSV);
	}

	public void setProdPctRnl7(String prodPctRnl7) {
		this.prodPctRnl7 = prodPctRnl7;
	}

	public String getL1AgentId8() {
		return StringUtility.getRightJustifiedString(l1AgentId8, 10);
	}

	public void setL1AgentId8(String l1AgentId8) {
		this.l1AgentId8 = l1AgentId8;
	}

	public String getL1AgentPro8() {
		return StringUtility.getLeftJustifiedString(l1AgentPro8, 3);
	}

	public void setL1AgentPro8(String l1AgentPro8) {
		this.l1AgentPro8 = l1AgentPro8;
	}

	public String getCommPct1st8(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(commPct1st8, 3, 2, "0", formatForCSV);
	}

	public void setCommPct1st8(String commPct1st8) {
		this.commPct1st8 = commPct1st8;
	}

	public String getCommPctRnl8(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(commPctRnl8, 3, 2, "0", formatForCSV);
	}

	public void setCommPctRnl8(String commPctRnl8) {
		this.commPctRnl8 = commPctRnl8;
	}

	public String getProdPct1st8(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(prodPct1st8, 3, 2, "0", formatForCSV);
	}

	public void setProdPct1st8(String prodPct1st8) {
		this.prodPct1st8 = prodPct1st8;
	}

	public String getProdPctRnl8(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(prodPctRnl8, 3, 2, "0", formatForCSV);
	}

	public void setProdPctRnl8(String prodPctRnl8) {
		this.prodPctRnl8 = prodPctRnl8;
	}

	public String getL1AgentId9() {
		return StringUtility.getRightJustifiedString(l1AgentId9, 10);
	}

	public void setL1AgentId9(String l1AgentId9) {
		this.l1AgentId9 = l1AgentId9;
	}

	public String getL1AgentPro9() {
		return StringUtility.getLeftJustifiedString(l1AgentPro9, 3);
	}

	public void setL1AgentPro9(String l1AgentPro9) {
		this.l1AgentPro9 = l1AgentPro9;
	}

	public String getCommPct1st9(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(commPct1st9, 3, 2, "0", formatForCSV);
	}

	public void setCommPct1st9(String commPct1st9) {
		this.commPct1st9 = commPct1st9;
	}

	public String getCommPctRnl9(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(commPctRnl9, 3, 2, "0", formatForCSV);
	}

	public void setCommPctRnl9(String commPctRnl9) {
		this.commPctRnl9 = commPctRnl9;
	}

	public String getProdPct1st9(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(prodPct1st9, 3, 2, "0", formatForCSV);
	}

	public void setProdPct1st9(String prodPct1st9) {
		this.prodPct1st9 = prodPct1st9;
	}

	public String getProdPctRnl9(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(prodPctRnl9, 3, 2, "0", formatForCSV);
	}

	public void setProdPctRnl9(String prodPctRnl9) {
		this.prodPctRnl9 = prodPctRnl9;
	}

	public String getL1AgentId10() {
		return StringUtility.getRightJustifiedString(l1AgentId10, 10);
	}

	public void setL1AgentId10(String l1AgentId10) {
		this.l1AgentId10 = l1AgentId10;
	}

	public String getL1AgentPro10() {
		return StringUtility.getLeftJustifiedString(l1AgentPro10, 3);
	}

	public void setL1AgentPro10(String l1AgentPro10) {
		this.l1AgentPro10 = l1AgentPro10;
	}

	public String getCommPct1st10(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(commPct1st10, 3, 2, "0", formatForCSV);
	}

	public void setCommPct1st10(String commPct1st10) {
		this.commPct1st10 = commPct1st10;
	}

	public String getCommPctRnl10(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(commPctRnl10, 3, 2, "0", formatForCSV);
	}

	public void setCommPctRnl10(String commPctRnl10) {
		this.commPctRnl10 = commPctRnl10;
	}

	public String getProdPct1st10(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(prodPct1st10, 3, 2, "0", formatForCSV);
	}

	public void setProdPct1st10(String prodPct1st10) {
		this.prodPct1st10 = prodPct1st10;
	}

	public String getProdPctRnl10(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(prodPctRnl10, 3, 2, "0", formatForCSV);
	}

	public void setProdPctRnl10(String prodPctRnl10) {
		this.prodPctRnl10 = prodPctRnl10;
	}

	public String getLineOfBusinessCode() {
		return StringUtility.getLeftJustifiedString(lineOfBusinessCode, 3);
	}

	public void setLineOfBusinessCode(String lineOfBusinessCode) {
		this.lineOfBusinessCode = lineOfBusinessCode;
	}

	public String getServicingAgencyCode() {
		return StringUtility.getRightJustifiedString(servicingAgencyCode, 6);
	}

	public void setServicingAgencyCode(String servicingAgencyCode) {
		this.servicingAgencyCode = servicingAgencyCode;
	}

	public String getServicingAgent() {
		return StringUtility.getRightJustifiedString(servicingAgent, 10);
	}

	public void setServicingAgent(String servicingAgent) {
		this.servicingAgent = servicingAgent;
	}

	public String getServicingAgentProfile() {
		return StringUtility.getLeftJustifiedString(servicingAgentProfile, 3);
	}

	public void setServicingAgentProfile(String servicingAgentProfile) {
		this.servicingAgentProfile = servicingAgentProfile;
	}

	public String getApplicationSignedDate() {
		return StringUtility.getLeftJustifiedString(applicationSignedDate, 8);
	}

	public void setApplicationSignedDate(String applicationSignedDate) {
		this.applicationSignedDate = applicationSignedDate;
	}

	public String getTotalPolicyAdvances() {
		return StringUtility.getDecimalAsJustifiedString(totalPolicyAdvances, 9, 2, "0", false);
	}

	public void setTotalPolicyAdvances(String totalPolicyAdvances) {
		this.totalPolicyAdvances = totalPolicyAdvances;
	}

	public String getTotalRecoupmnets() {
		return StringUtility.getDecimalAsJustifiedString(totalRecoupmnets, 9, 2, "0", false);
	}

	public void setTotalRecoupmnets(String totalRecoupmnets) {
		this.totalRecoupmnets = totalRecoupmnets;
	}

	public String getMarketGroupCode() {
		return StringUtility.getLeftJustifiedString(marketGroupCode, 4);
	}

	public void setMarketGroupCode(String marketGroupCode) {
		this.marketGroupCode = marketGroupCode;
	}

	public String getCommissionMethod() {
		return StringUtility.getLeftJustifiedString(commissionMethod, 1);
	}

	public void setCommissionMethod(String commissionMethod) {
		this.commissionMethod = commissionMethod;
	}

	public String getSpecialCaseIndicator() {
		return StringUtility.getLeftJustifiedString(specialCaseIndicator, 1);
	}

	public void setSpecialCaseIndicator(String specialCaseIndicator) {
		this.specialCaseIndicator = specialCaseIndicator;
	}

	public String getParticipationCode() {
		return StringUtility.getLeftJustifiedString(participationCode, 1);
	}

	public void setParticipationCode(String participationCode) {
		this.participationCode = participationCode;
	}

	public String getPensionCode() {
		return StringUtility.getLeftJustifiedString(pensionCode, 1);
	}

	public void setPensionCode(String pensionCode) {
		this.pensionCode = pensionCode;
	}

	public String getQualificationCode() {
		return StringUtility.getLeftJustifiedString(qualificationCode, 1);
	}

	public void setQualificationCode(String qualificationCode) {
		this.qualificationCode = qualificationCode;
	}

	public String getGroupIndividualCode() {
		return StringUtility.getLeftJustifiedString(groupIndividualCode, 1);
	}

	public void setGroupIndividualCode(String groupIndividualCode) {
		this.groupIndividualCode = groupIndividualCode;
	}

	public String getTargetIndicator() {
		return StringUtility.getLeftJustifiedString(targetIndicator, 1);
	}

	public void setTargetIndicator(String targetIndicator) {
		this.targetIndicator = targetIndicator;
	}

	public String getInsuredSex() {
		return StringUtility.getLeftJustifiedString(insuredSex, 1);
	}

	public void setInsuredSex(String insuredSex) {
		this.insuredSex = insuredSex;
	}

	public String getNumberOfLives() {
		//return StringUtility.getLeftJustifiedString(numberOfLives, 7, "0");
		return StringUtility.getDecimalAsJustifiedString(numberOfLives, 7, 0, "0", false);
	}

	public void setNumberOfLives(String numberOfLives) {
		this.numberOfLives = numberOfLives;
	}

	public String getFiller(int size) {
		return StringUtility.getLeftJustifiedString("", size);
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	public String getJointInd() {
		return StringUtility.getLeftJustifiedString(jointInd, 1);
	}

	public void setJointInd(String jointInd) {
		this.jointInd = jointInd;
	}

	public String getPremiumClassCode() {
		return StringUtility.getLeftJustifiedString(premiumClassCode, 1);
	}

	public void setPremiumClassCode(String premiumClassCode) {
		this.premiumClassCode = premiumClassCode;
	}

	public String getSpecialClassCode() {
		return StringUtility.getLeftJustifiedString(specialClassCode, 2);
	}

	public void setSpecialClassCode(String specialClassCode) {
		this.specialClassCode = specialClassCode;
	}

	public String getReplacementType() {
		return StringUtility.getLeftJustifiedString(replacementType, 1);
	}

	public void setReplacementType(String replacementType) {
		this.replacementType = replacementType;
	}

	public String getCoverageQualifier() {
		return StringUtility.getLeftJustifiedString(coverageQualifier, 40);
	}

	public void setCoverageQualifier(String coverageQualifier) {
		this.coverageQualifier = coverageQualifier;
	}

	public String getNonStandardInd() {
		return StringUtility.getLeftJustifiedString(nonStandardInd, 1);
	}

	public void setNonStandardInd(String nonStandardInd) {
		this.nonStandardInd = nonStandardInd;
	}

	public String getNonStandardPremium() {
		return StringUtility.getDecimalAsJustifiedString(nonStandardPremium, 9, 2, "0", false);
	}

	public void setNonStandardPremium(String nonStandardPremium) {
		this.nonStandardPremium = nonStandardPremium;
	}

	public String getSpecialClassCommissionCode() {
		return StringUtility.getLeftJustifiedString(specialClassCommissionCode, 1);
	}

	public void setSpecialClassCommissionCode(String specialClassCommissionCode) {
		this.specialClassCommissionCode = specialClassCommissionCode;
	}

	public String getSpecialClassPremium() {
		return StringUtility.getDecimalAsJustifiedString(specialClassPremium, 9, 2, "0", false);
	}

	public void setSpecialClassPremium(String specialClassPremium) {
		this.specialClassPremium = specialClassPremium;
	}

	public String getRatingFactorCommissionCode() {
		return StringUtility.getLeftJustifiedString(ratingFactorCommissionCode, 1);
	}

	public void setRatingFactorCommissionCode(String ratingFactorCommissionCode) {
		this.ratingFactorCommissionCode = ratingFactorCommissionCode;
	}

	public String getRatingFactorPremium() {
		return StringUtility.getDecimalAsJustifiedString(ratingFactorPremium, 9, 2, "0", false);
	}

	public void setRatingFactorPremium(String ratingFactorPremium) {
		this.ratingFactorPremium = ratingFactorPremium;
	}

	public String getFlatExtraCommissionCode1() {
		return StringUtility.getLeftJustifiedString(flatExtraCommissionCode1, 1);
	}

	public void setFlatExtraCommissionCode1(String flatExtraCommissionCode1) {
		this.flatExtraCommissionCode1 = flatExtraCommissionCode1;
	}

	public String getFlatExtraCommissionCode2() {
		return StringUtility.getLeftJustifiedString(flatExtraCommissionCode2, 1);
	}

	public void setFlatExtraCommissionCode2(String flatExtraCommissionCode2) {
		this.flatExtraCommissionCode2 = flatExtraCommissionCode2;
	}

	public String getFlatExtraCommissionCode() {
		return flatExtraCommissionCode;
	}

	public void setFlatExtraCommissionCode(String flatExtraCommissionCode) {
		this.flatExtraCommissionCode = flatExtraCommissionCode;
	}

	public String getFlatExtraCommissionCode4() {
		return StringUtility.getLeftJustifiedString(flatExtraCommissionCode4, 1);
	}

	public void setFlatExtraCommissionCode4(String flatExtraCommissionCode4) {
		this.flatExtraCommissionCode4 = flatExtraCommissionCode4;
	}

	public String getFlatExtraCommissionCode5() {
		return StringUtility.getLeftJustifiedString(flatExtraCommissionCode5, 1);
	}

	public void setFlatExtraCommissionCode5(String flatExtraCommissionCode5) {
		this.flatExtraCommissionCode5 = flatExtraCommissionCode5;
	}

	public String getFlatExtraCommissionCode6() {
		return StringUtility.getLeftJustifiedString(flatExtraCommissionCode6, 1);
	}

	public void setFlatExtraCommissionCode6(String flatExtraCommissionCode6) {
		this.flatExtraCommissionCode6 = flatExtraCommissionCode6;
	}

	public String getFlatExtraPremium() {
		return StringUtility.getDecimalAsJustifiedString(flatExtraPremium, 9, 2, "0", false);
	}

	public void setFlatExtraPremium(String flatExtraPremium) {
		this.flatExtraPremium = flatExtraPremium;
	}

	public String getPaidToDate() {
		return StringUtility.getLeftJustifiedString(paidToDate, 8, " ");
	}

	public void setPaidToDate(String paidToDate) {
		this.paidToDate = paidToDate;
	}

	public String getUnderwritingStatusCode() {
		return StringUtility.getLeftJustifiedString(underwritingStatusCode, 2);
	}

	public void setUnderwritingStatusCode(String underwritingStatusCode) {
		this.underwritingStatusCode = underwritingStatusCode;
	}

	public String getAgentConflictOverrideInd() {
		return StringUtility.getLeftJustifiedString(agentConflictOverrideInd, 1);
	}

	public void setAgentConflictOverrideInd(String agentConflictOverrideInd) {
		this.agentConflictOverrideInd = agentConflictOverrideInd;
	}

	public String getDeleteOriginationCode() {
		return StringUtility.getLeftJustifiedString(deleteOriginationCode, 1);
	}

	public void setDeleteOriginationCode(String deleteOriginationCode) {
		this.deleteOriginationCode = deleteOriginationCode;
	}

	public String getResidentState() {
		return StringUtility.getLeftJustifiedString(residentState, 3);
	}

	public void setResidentState(String residentState) {
		this.residentState = residentState;
	}

	public String getIssueCounty() {
		return StringUtility.getLeftJustifiedString(issueCounty, 6);
	}

	public void setIssueCounty(String issueCounty) {
		this.issueCounty = issueCounty;
	}

	public String getAdminPolNumber() {
		/*return StringUtility.getRightJustifiedString(adminPolNumber, 15);*/
		return StringUtility.getLeftJustifiedString(adminPolNumber, 15);
	}

	public void setAdminPolNumber(String adminPolNumber) {
		this.adminPolNumber = adminPolNumber;
	}

	public String getPlanEffectiveDate() {
		return StringUtility.getLeftJustifiedString(planEffectiveDate, 8, " ");
	}

	public void setPlanEffectiveDate(String planEffectiveDate) {
		this.planEffectiveDate = planEffectiveDate;
	}

	public String getUnderwritingAcceptDate() {
		return StringUtility.getLeftJustifiedString(underwritingAcceptDate, 8, " ");
	}

	public void setUnderwritingAcceptDate(String underwritingAcceptDate) {
		this.underwritingAcceptDate = underwritingAcceptDate;
	}

	public String getPlanName() {
		return StringUtility.getLeftJustifiedString(planName, 80);
	}

	public void setPlanName(String planName) {
		this.planName = planName;
	}

	public String getAdminClassCode() {
		return StringUtility.getLeftJustifiedString(adminClassCode, 2);
	}

	public void setAdminClassCode(String adminClassCode) {
		this.adminClassCode = adminClassCode;
	}

	public String getInsuredDob() {
		return StringUtility.getLeftJustifiedString(insuredDob, 8, " ");
	}

	public void setInsuredDob(String insuredDob) {
		this.insuredDob = insuredDob;
	}

	public String getSigningAgent() {
		return StringUtility.getRightJustifiedString(signingAgent, 10);
	}

	public void setSigningAgent(String signingAgent) {
		this.signingAgent = signingAgent;
	}

	public String getPlanId() {
		return StringUtility.getRightJustifiedString(planId, 15);
	}

	public void setPlanId(String planId) {
		this.planId = planId;
	}

	public String getConcurrencyCode() {
		return StringUtility.getLeftJustifiedString(concurrencyCode, 2);
	}

	public void setConcurrencyCode(String concurrencyCode) {
		this.concurrencyCode = concurrencyCode;
	}

	public String getCommOptionCode() {
		return StringUtility.getLeftJustifiedString(commOptionCode, 4);
	}

	public void setCommOptionCode(String commOptionCode) {
		this.commOptionCode = commOptionCode;
	}

	public String getOrigLevel1Id1() {
		return StringUtility.getLeftJustifiedString(origLevel1Id1, 10);
	}

	public void setOrigLevel1Id1(String origLevel1Id1) {
		this.origLevel1Id1 = origLevel1Id1;
	}

	public String getOrigLevel1Profile1() {
		return StringUtility.getLeftJustifiedString(origLevel1Profile1, 3);
	}

	public void setOrigLevel1Profile1(String origLevel1Profile1) {
		this.origLevel1Profile1 = origLevel1Profile1;
	}

	public String getOrigLevel1Id2() {
		return StringUtility.getLeftJustifiedString(origLevel1Id2, 10);
	}

	public void setOrigLevel1Id2(String origLevel1Id2) {
		this.origLevel1Id2 = origLevel1Id2;
	}

	public String getOrigLevel1Profile2() {
		return StringUtility.getLeftJustifiedString(origLevel1Profile2, 3);
	}

	public void setOrigLevel1Profile2(String origLevel1Profile2) {
		this.origLevel1Profile2 = origLevel1Profile2;
	}

	public String getOrigLevel1Id3() {
		return StringUtility.getLeftJustifiedString(origLevel1Id3, 10);
	}

	public void setOrigLevel1Id3(String origLevel1Id3) {
		this.origLevel1Id3 = origLevel1Id3;
	}

	public String getOrigLevel1Profile3() {
		return StringUtility.getLeftJustifiedString(origLevel1Profile3, 3);
	}

	public void setOrigLevel1Profile3(String origLevel1Profile3) {
		this.origLevel1Profile3 = origLevel1Profile3;
	}

	public String getOrigLevel1Id4() {
		return StringUtility.getLeftJustifiedString(origLevel1Id4, 10);
	}

	public void setOrigLevel1Id4(String origLevel1Id4) {
		this.origLevel1Id4 = origLevel1Id4;
	}

	public String getOrigLevel1Profile4() {
		return StringUtility.getLeftJustifiedString(origLevel1Profile4, 3);
	}

	public void setOrigLevel1Profile4(String origLevel1Profile4) {
		this.origLevel1Profile4 = origLevel1Profile4;
	}

	public String getOrigLevel1Id5() {
		return StringUtility.getLeftJustifiedString(origLevel1Id5, 10);
	}

	public void setOrigLevel1Id5(String origLevel1Id5) {
		this.origLevel1Id5 = origLevel1Id5;
	}

	public String getOrigLevel1Profile5() {
		return StringUtility.getLeftJustifiedString(origLevel1Profile5, 3);
	}

	public void setOrigLevel1Profile5(String origLevel1Profile5) {
		this.origLevel1Profile5 = origLevel1Profile5;
	}

	public String getOrigLevel1Id6() {
		return StringUtility.getLeftJustifiedString(origLevel1Id6, 10);
	}

	public void setOrigLevel1Id6(String origLevel1Id6) {
		this.origLevel1Id6 = origLevel1Id6;
	}

	public String getOrigLevel1Profile6() {
		return StringUtility.getLeftJustifiedString(origLevel1Profile6, 3);
	}

	public void setOrigLevel1Profile6(String origLevel1Profile6) {
		this.origLevel1Profile6 = origLevel1Profile6;
	}

	public String getOrigLevel1Id7() {
		return StringUtility.getLeftJustifiedString(origLevel1Id7, 10);
	}

	public void setOrigLevel1Id7(String origLevel1Id7) {
		this.origLevel1Id7 = origLevel1Id7;
	}

	public String getOrigLevel1Profile7() {
		return StringUtility.getLeftJustifiedString(origLevel1Profile7, 3);
	}

	public void setOrigLevel1Profile7(String origLevel1Profile7) {
		this.origLevel1Profile7 = origLevel1Profile7;
	}

	public String getOrigLevel1Id8() {
		return StringUtility.getLeftJustifiedString(origLevel1Id8, 10);
	}

	public void setOrigLevel1Id8(String origLevel1Id8) {
		this.origLevel1Id8 = origLevel1Id8;
	}

	public String getOrigLevel1Profile8() {
		return StringUtility.getLeftJustifiedString(origLevel1Profile8, 3);
	}

	public void setOrigLevel1Profile8(String origLevel1Profile8) {
		this.origLevel1Profile8 = origLevel1Profile8;
	}

	public String getOrigLevel1Id9() {
		return StringUtility.getLeftJustifiedString(origLevel1Id9, 10);
	}

	public void setOrigLevel1Id9(String origLevel1Id9) {
		this.origLevel1Id9 = origLevel1Id9;
	}

	public String getOrigLevel1Profile9() {
		return StringUtility.getLeftJustifiedString(origLevel1Profile9, 3);
	}

	public void setOrigLevel1Profile9(String origLevel1Profile9) {
		this.origLevel1Profile9 = origLevel1Profile9;
	}

	public String getOrigLevel1Id10() {
		return StringUtility.getLeftJustifiedString(origLevel1Id10, 10);
	}

	public void setOrigLevel1Id10(String origLevel1Id10) {
		this.origLevel1Id10 = origLevel1Id10;
	}

	public String getOrigLevel1Profile10() {
		return StringUtility.getLeftJustifiedString(origLevel1Profile10, 3);
	}

	public void setOrigLevel1Profile10(String origLevel1Profile10) {
		this.origLevel1Profile10 = origLevel1Profile10;
	}

	public String getPcrHoRecvdDate() {
		return StringUtility.getLeftJustifiedString(pcrHoRecvdDate, 8);
	}

	public void setPcrHoRecvdDate(String pcrHoRecvdDate) {
		this.pcrHoRecvdDate = pcrHoRecvdDate;
	}

	public String getPcrApplnState() {
		return StringUtility.getLeftJustifiedString(pcrApplnState, 3);
	}

	public void setPcrApplnState(String pcrApplnState) {
		this.pcrApplnState = pcrApplnState;
	}

	public String getPcrDeliveryState() {
		return StringUtility.getLeftJustifiedString(pcrDeliveryState, 3);
	}

	public void setPcrDeliveryState(String pcrDeliveryState) {
		this.pcrDeliveryState = pcrDeliveryState;
	}

	public String getFlatExtraCommissionCode3() {
		return StringUtility.getLeftJustifiedString(flatExtraCommissionCode3, 1);
	}

	public void setFlatExtraCommissionCode3(String flatExtraCommissionCode3) {
		this.flatExtraCommissionCode3 = flatExtraCommissionCode3;
	}
	
	public String getAdminCompanyCd() {
		return StringUtility.getLeftJustifiedString(adminCompanyCd, 3);
	}

	public void setAdminCompanyCd(String adminCompanyCd) {
		this.adminCompanyCd = adminCompanyCd;
	}

}
