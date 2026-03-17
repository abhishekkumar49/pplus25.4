package com.csc.fsg.life.webapp.export;

import com.csc.fsg.life.webapp.util.StringUtility;

public class CoverageAdd extends CommonData {

	private String insuredLastName;
	private String policyStatus;
	private String coverageQualifier;
	private String oldCoverageQualifier;
	private String oldCoverageType;
	private String oldCvgeffDate;
	private String oldCvgAppSignDte;
	private String oldCvgPlanCode;
	private String filler;
	private String coverageType;
	private String modalPremium;
	private String coverageFace;
	private String issueAge;
	private String advanceIndicator;
	private String specialCaseIndicator;
	private String issueDate;
	private String coveragePlanCode;
	private String specialClassCode;
	private String premiumClassCode;
	private String producerGroupCode;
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
	private String applicationSignedDate;
	private String totalPolicyAdvances;
	private String totalRecoupments;
	private String nonStandardInd;
	private String nonStandardPremium;
	private String specialClassCommissionCode;
	private String specialClassPremium;
	private String ratingFactorCommissionCode;
	private String ratingFactorPremium;
	private String flatExtraCommissionCode1;
	private String flatExtraCommissionCode2;
	private String flatExtraCommissionCode3;
	private String flatExtraCommissionCode4;
	private String flatExtraCommissionCode5;
	private String flatExtraCommissionCode6;
	private String flatExtraPremium;
	private String underwritingStatusCode;
	private String agentConflictOverrideInd;
	private String commOptionCode;
	private String insuredDob;
	private String signingAgent;
	private String planId;
	private String covHoRecvdDate;
	private String covIssueState;
	private String covResidentState;
	private String covApplnState;
	private String covDeliveryState;
	private String covIssueCounty;
	private String userArea1;
	private String userArea2;

	public String getInsuredLastName() {
		return StringUtility.getLeftJustifiedString(insuredLastName, 35);
	}

	public void setInsuredLastName(String insuredLastName) {
		this.insuredLastName = insuredLastName;
	}

	public String getPolicyStatus() {
		return StringUtility.getLeftJustifiedString(policyStatus, 1);
	}

	public void setPolicyStatus(String policyStatus) {
		this.policyStatus = policyStatus;
	}

	public String getCoverageQualifier() {
		return StringUtility.getLeftJustifiedString(coverageQualifier, 40);
	}

	public void setCoverageQualifier(String coverageQualifier) {
		this.coverageQualifier = coverageQualifier;
	}

	public String getOldCoverageQualifier() {
		return StringUtility.getLeftJustifiedString(oldCoverageQualifier, 40);
	}

	public void setOldCoverageQualifier(String oldCoverageQualifier) {
		this.oldCoverageQualifier = oldCoverageQualifier;
	}

	public String getOldCoverageType() {
		return StringUtility.getLeftJustifiedString(oldCoverageType, 2);
	}

	public void setOldCoverageType(String oldCoverageType) {
		this.oldCoverageType = oldCoverageType;
	}

	public String getOldCvgeffDate() {
		return StringUtility.getLeftJustifiedString(oldCvgeffDate, 8);
	}

	public void setOldCvgeffDate(String oldCvgeffDate) {
		this.oldCvgeffDate = oldCvgeffDate;
	}

	public String getOldCvgAppSignDte() {
		return StringUtility.getLeftJustifiedString(oldCvgAppSignDte, 8);
	}

	public void setOldCvgAppSignDte(String oldCvgAppSignDte) {
		this.oldCvgAppSignDte = oldCvgAppSignDte;
	}

	public String getOldCvgPlanCode() {
		return StringUtility.getLeftJustifiedString(oldCvgPlanCode, 6);
	}

	public void setOldCvgPlanCode(String oldCvgPlanCode) {
		this.oldCvgPlanCode = oldCvgPlanCode;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	public String getCoverageType() {
		return StringUtility.getLeftJustifiedString(coverageType, 2);
	}

	public void setCoverageType(String coverageType) {
		this.coverageType = coverageType;
	}

	public String getModalPremium(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(modalPremium, 9, 2, "0", formatForCSV);
	}

	public void setModalPremium(String modalPremium) {
		this.modalPremium = modalPremium;
	}

	public String getCoverageFace(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(coverageFace, 9, 2, "0", formatForCSV);
	}

	public void setCoverageFace(String coverageFace) {
		this.coverageFace = coverageFace;
	}

	public String getIssueAge() {
		return StringUtility.getDecimalAsJustifiedString(issueAge, 3, 0, "0", false);
	}

	public void setIssueAge(String issueAge) {
		this.issueAge = issueAge;
	}

	public String getAdvanceIndicator() {
		return StringUtility.getLeftJustifiedString(advanceIndicator, 1);
	}

	public void setAdvanceIndicator(String advanceIndicator) {
		this.advanceIndicator = advanceIndicator;
	}

	public String getSpecialCaseIndicator() {
		return StringUtility.getLeftJustifiedString(specialCaseIndicator, 1);
	}

	public void setSpecialCaseIndicator(String specialCaseIndicator) {
		this.specialCaseIndicator = specialCaseIndicator;
	}

	public String getIssueDate() {
		return StringUtility.getLeftJustifiedString(issueDate, 8);
	}

	public void setIssueDate(String issueDate) {
		this.issueDate = issueDate;
	}

	public String getCoveragePlanCode() {
		return StringUtility.getLeftJustifiedString(coveragePlanCode, 6);
	}

	public void setCoveragePlanCode(String coveragePlanCode) {
		this.coveragePlanCode = coveragePlanCode;
	}

	public String getSpecialClassCode() {
		return StringUtility.getLeftJustifiedString(specialClassCode, 2);
	}

	public void setSpecialClassCode(String specialClassCode) {
		this.specialClassCode = specialClassCode;
	}

	public String getPremiumClassCode() {
		return StringUtility.getLeftJustifiedString(premiumClassCode, 1);
	}

	public void setPremiumClassCode(String premiumClassCode) {
		this.premiumClassCode = premiumClassCode;
	}

	public String getProducerGroupCode() {
		return StringUtility.getLeftJustifiedString(producerGroupCode, 2);
	}

	public void setProducerGroupCode(String producerGroupCode) {
		this.producerGroupCode = producerGroupCode;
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

	public String getCommPct1st1() {
		return StringUtility.getDecimalAsJustifiedString(commPct1st1, 3, 2, "0", false);
	}

	public void setCommPct1st1(String commPct1st1) {
		this.commPct1st1 = commPct1st1;
	}

	public String getCommPctRnl1() {
		return StringUtility.getDecimalAsJustifiedString(commPctRnl1, 3, 2, "0", false);
	}

	public void setCommPctRnl1(String commPctRnl1) {
		this.commPctRnl1 = commPctRnl1;
	}

	public String getProdPct1st1() {
		return StringUtility.getDecimalAsJustifiedString(prodPct1st1, 3, 2, "0", false);
	}

	public void setProdPct1st1(String prodPct1st1) {
		this.prodPct1st1 = prodPct1st1;
	}

	public String getProdPctRnl1() {
		return StringUtility.getDecimalAsJustifiedString(prodPctRnl1, 3, 2, "0", false);
	}

	public void setProdPctRnl1(String prodPctRnl1) {
		this.prodPctRnl1 = prodPctRnl1;
	}

	public String getSalesGroup() {
		return salesGroup;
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

	public String getCommPct1st2() {
		return StringUtility.getDecimalAsJustifiedString(commPct1st2, 3, 2, "0", false);
	}

	public void setCommPct1st2(String commPct1st2) {
		this.commPct1st2 = commPct1st2;
	}

	public String getCommPctRnl2() {
		return StringUtility.getDecimalAsJustifiedString(commPctRnl2, 3, 2, "0", false);
	}

	public void setCommPctRnl2(String commPctRnl2) {
		this.commPctRnl2 = commPctRnl2;
	}

	public String getProdPct1st2() {
		return StringUtility.getDecimalAsJustifiedString(prodPct1st2, 3, 2, "0", false);
	}

	public void setProdPct1st2(String prodPct1st2) {
		this.prodPct1st2 = prodPct1st2;
	}

	public String getProdPctRnl2() {
		return StringUtility.getDecimalAsJustifiedString(prodPctRnl2, 3, 2, "0", false);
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

	public String getCommPct1st3() {
		return StringUtility.getDecimalAsJustifiedString(commPct1st3, 3, 2, "0", false);
	}

	public void setCommPct1st3(String commPct1st3) {
		this.commPct1st3 = commPct1st3;
	}

	public String getCommPctRnl3() {
		return StringUtility.getDecimalAsJustifiedString(commPctRnl3, 3, 2, "0", false);
	}

	public void setCommPctRnl3(String commPctRnl3) {
		this.commPctRnl3 = commPctRnl3;
	}

	public String getProdPct1st3() {
		return StringUtility.getDecimalAsJustifiedString(prodPct1st3, 3, 2, "0", false);
	}

	public void setProdPct1st3(String prodPct1st3) {
		this.prodPct1st3 = prodPct1st3;
	}

	public String getProdPctRnl3() {
		return StringUtility.getDecimalAsJustifiedString(prodPctRnl3, 3, 2, "0", false);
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

	public String getCommPct1st4() {
		return StringUtility.getDecimalAsJustifiedString(commPct1st4, 3, 2, "0", false);
	}

	public void setCommPct1st4(String commPct1st4) {
		this.commPct1st4 = commPct1st4;
	}

	public String getCommPctRnl4() {
		return StringUtility.getDecimalAsJustifiedString(commPctRnl4, 3, 2, "0", false);
	}

	public void setCommPctRnl4(String commPctRnl4) {
		this.commPctRnl4 = commPctRnl4;
	}

	public String getProdPct1st4() {
		return StringUtility.getDecimalAsJustifiedString(prodPct1st4, 3, 2, "0", false);
	}

	public void setProdPct1st4(String prodPct1st4) {
		this.prodPct1st4 = prodPct1st4;
	}

	public String getProdPctRnl4() {
		return StringUtility.getDecimalAsJustifiedString(prodPctRnl4, 3, 2, "0", false);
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

	public String getCommPct1st5() {
		return StringUtility.getDecimalAsJustifiedString(commPct1st5, 3, 2, "0", false);
	}

	public void setCommPct1st5(String commPct1st5) {
		this.commPct1st5 = commPct1st5;
	}

	public String getCommPctRnl5() {
		return StringUtility.getDecimalAsJustifiedString(commPctRnl5, 3, 2, "0", false);
	}

	public void setCommPctRnl5(String commPctRnl5) {
		this.commPctRnl5 = commPctRnl5;
	}

	public String getProdPct1st5() {
		return StringUtility.getDecimalAsJustifiedString(prodPct1st5, 3, 2, "0", false);
	}

	public void setProdPct1st5(String prodPct1st5) {
		this.prodPct1st5 = prodPct1st5;
	}

	public String getProdPctRnl5() {
		return StringUtility.getDecimalAsJustifiedString(prodPctRnl5, 3, 2, "0", false);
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

	public String getCommPct1st6() {
		return StringUtility.getDecimalAsJustifiedString(commPct1st6, 3, 2, "0", false);
	}

	public void setCommPct1st6(String commPct1st6) {
		this.commPct1st6 = commPct1st6;
	}

	public String getCommPctRnl6() {
		return StringUtility.getDecimalAsJustifiedString(commPctRnl6, 3, 2, "0", false);
	}

	public void setCommPctRnl6(String commPctRnl6) {
		this.commPctRnl6 = commPctRnl6;
	}

	public String getProdPct1st6() {
		return StringUtility.getDecimalAsJustifiedString(prodPct1st6, 3, 2, "0", false);
	}

	public void setProdPct1st6(String prodPct1st6) {
		this.prodPct1st6 = prodPct1st6;
	}

	public String getProdPctRnl6() {
		return StringUtility.getDecimalAsJustifiedString(prodPctRnl6, 3, 2, "0", false);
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

	public String getCommPct1st7() {
		return StringUtility.getDecimalAsJustifiedString(commPct1st7, 3, 2, "0", false);
	}

	public void setCommPct1st7(String commPct1st7) {
		this.commPct1st7 = commPct1st7;
	}

	public String getCommPctRnl7() {
		return StringUtility.getDecimalAsJustifiedString(commPctRnl7, 3, 2, "0", false);
	}

	public void setCommPctRnl7(String commPctRnl7) {
		this.commPctRnl7 = commPctRnl7;
	}

	public String getProdPct1st7() {
		return StringUtility.getDecimalAsJustifiedString(prodPct1st7, 3, 2, "0", false);
	}

	public void setProdPct1st7(String prodPct1st7) {
		this.prodPct1st7 = prodPct1st7;
	}

	public String getProdPctRnl7() {
		return StringUtility.getDecimalAsJustifiedString(prodPctRnl7, 3, 2, "0", false);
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

	public String getCommPct1st8() {
		return StringUtility.getDecimalAsJustifiedString(commPct1st8, 3, 2, "0", false);
	}

	public void setCommPct1st8(String commPct1st8) {
		this.commPct1st8 = commPct1st8;
	}

	public String getCommPctRnl8() {
		return StringUtility.getDecimalAsJustifiedString(commPctRnl8, 3, 2, "0", false);
	}

	public void setCommPctRnl8(String commPctRnl8) {
		this.commPctRnl8 = commPctRnl8;
	}

	public String getProdPct1st8() {
		return StringUtility.getDecimalAsJustifiedString(prodPct1st8, 3, 2, "0", false);
	}

	public void setProdPct1st8(String prodPct1st8) {
		this.prodPct1st8 = prodPct1st8;
	}

	public String getProdPctRnl8() {
		return StringUtility.getDecimalAsJustifiedString(prodPctRnl8, 3, 2, "0", false);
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

	public String getCommPct1st9() {
		return StringUtility.getDecimalAsJustifiedString(commPct1st9, 3, 2, "0", false);
	}

	public void setCommPct1st9(String commPct1st9) {
		this.commPct1st9 = commPct1st9;
	}

	public String getCommPctRnl9() {
		return StringUtility.getDecimalAsJustifiedString(commPctRnl9, 3, 2, "0", false);
	}

	public void setCommPctRnl9(String commPctRnl9) {
		this.commPctRnl9 = commPctRnl9;
	}

	public String getProdPct1st9() {
		return StringUtility.getDecimalAsJustifiedString(prodPct1st9, 3, 2, "0", false);
	}

	public void setProdPct1st9(String prodPct1st9) {
		this.prodPct1st9 = prodPct1st9;
	}

	public String getProdPctRnl9() {
		return StringUtility.getDecimalAsJustifiedString(prodPctRnl9, 3, 2, "0", false);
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

	public String getCommPct1st10() {
		return StringUtility.getDecimalAsJustifiedString(commPct1st10, 3, 2, "0", false);
	}

	public void setCommPct1st10(String commPct1st10) {
		this.commPct1st10 = commPct1st10;
	}

	public String getCommPctRnl10() {
		return StringUtility.getDecimalAsJustifiedString(commPctRnl10, 3, 2, "0", false);
	}

	public void setCommPctRnl10(String commPctRnl10) {
		this.commPctRnl10 = commPctRnl10;
	}

	public String getProdPct1st10() {
		return StringUtility.getDecimalAsJustifiedString(prodPct1st10, 3, 2, "0", false);
	}

	public void setProdPct1st10(String prodPct1st10) {
		this.prodPct1st10 = prodPct1st10;
	}

	public String getProdPctRnl10() {
		return StringUtility.getDecimalAsJustifiedString(prodPctRnl10, 3, 2, "0", false);
	}

	public void setProdPctRnl10(String prodPctRnl10) {
		this.prodPctRnl10 = prodPctRnl10;
	}

	public String getApplicationSignedDate() {
		return StringUtility.getLeftJustifiedString(applicationSignedDate, 8);
	}

	public void setApplicationSignedDate(String applicationSignedDate) {
		this.applicationSignedDate = applicationSignedDate;
	}

	public String getTotalPolicyAdvances(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(totalPolicyAdvances, 9, 2, "0", formatForCSV);
	}

	public void setTotalPolicyAdvances(String totalPolicyAdvances) {
		this.totalPolicyAdvances = totalPolicyAdvances;
	}

	public String getTotalRecoupments(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(totalRecoupments, 9, 2, "0", formatForCSV);
	}

	public void setTotalRecoupments(String totalRecoupments) {
		this.totalRecoupments = totalRecoupments;
	}

	public String getNonStandardInd() {
		return StringUtility.getLeftJustifiedString(nonStandardInd, 1);
	}

	public void setNonStandardInd(String nonStandardInd) {
		this.nonStandardInd = nonStandardInd;
	}

	public String getNonStandardPremium(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(nonStandardPremium, 9, 2, "0", formatForCSV);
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

	public String getSpecialClassPremium(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(specialClassPremium, 9, 2, "0", formatForCSV);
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

	public String getRatingFactorPremium(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(ratingFactorPremium, 9, 2, "0", formatForCSV);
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

	public String getFlatExtraCommissionCode3() {
		return StringUtility.getLeftJustifiedString(flatExtraCommissionCode3, 1);
	}

	public void setFlatExtraCommissionCode3(String flatExtraCommissionCode3) {
		this.flatExtraCommissionCode3 = flatExtraCommissionCode3;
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

	public String getFlatExtraPremium(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(flatExtraPremium, 9, 2, "0", formatForCSV);
	}

	public void setFlatExtraPremium(String flatExtraPremium) {
		this.flatExtraPremium = flatExtraPremium;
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

	public String getCommOptionCode() {
		return StringUtility.getLeftJustifiedString(commOptionCode, 4);
	}

	public void setCommOptionCode(String commOptionCode) {
		this.commOptionCode = commOptionCode;
	}

	public String getInsuredDob() {
		return StringUtility.getLeftJustifiedString(insuredDob, 8);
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

	public String getCovHoRecvdDate() {
		return StringUtility.getLeftJustifiedString(covHoRecvdDate, 8);
	}

	public void setCovHoRecvdDate(String covHoRecvdDate) {
		this.covHoRecvdDate = covHoRecvdDate;
	}

	public String getCovIssueState() {
		return StringUtility.getLeftJustifiedString(covIssueState, 3);
	}

	public void setCovIssueState(String covIssueState) {
		this.covIssueState = covIssueState;
	}

	public String getCovResidentState() {
		return StringUtility.getLeftJustifiedString(covResidentState, 3);
	}

	public void setCovResidentState(String covResidentState) {
		this.covResidentState = covResidentState;
	}

	public String getCovApplnState() {
		return StringUtility.getLeftJustifiedString(covApplnState, 3);
	}

	public void setCovApplnState(String covApplnState) {
		this.covApplnState = covApplnState;
	}

	public String getCovDeliveryState() {
		return StringUtility.getLeftJustifiedString(covDeliveryState, 3);
	}

	public void setCovDeliveryState(String covDeliveryState) {
		this.covDeliveryState = covDeliveryState;
	}

	public String getCovIssueCounty() {
		return StringUtility.getLeftJustifiedString(covIssueCounty, 6);
	}

	public void setCovIssueCounty(String covIssueCounty) {
		this.covIssueCounty = covIssueCounty;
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
}
