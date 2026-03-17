package com.csc.fsg.life.webapp.export;

import com.csc.fsg.life.webapp.util.StringUtility;

public class Advance extends CommonData {

	private String generatingTrxCode;
	private String billOptionCode;
	private String premBasisForAdvance;
	private String totalPolicyAdvances;
	private String totalPolicyRecoupments;
	private String coverageQualifier;
	private String targetBasisForAdvance;
	private String mipBasisForAdvance;
	private String advanceBasis;
	private String cvgType;
	private String cvgEffDte;
	private String cvgAppSignDte;

	public String getGeneratingTrxCode() {
		return StringUtility.getLeftJustifiedString(generatingTrxCode, 4);
	}

	public void setGeneratingTrxCode(String generatingTrxCode) {
		this.generatingTrxCode = generatingTrxCode;
	}

	public String getBillOptionCode() {
		return StringUtility.getLeftJustifiedString(billOptionCode, 1);
	}

	public void setBillOptionCode(String billOptionCode) {
		this.billOptionCode = billOptionCode;
	}

	public String getPremBasisForAdvance(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(premBasisForAdvance, 9, 2, "0", formatForCSV);
	}

	public void setPremBasisForAdvance(String premBasisForAdvance) {
		this.premBasisForAdvance = premBasisForAdvance;
	}

	public String getTotalPolicyAdvances(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(totalPolicyAdvances, 9, 2, "0", formatForCSV);
	}

	public void setTotalPolicyAdvances(String totalPolicyAdvances) {
		this.totalPolicyAdvances = totalPolicyAdvances;
	}

	public String getTotalPolicyRecoupments(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(totalPolicyRecoupments, 9, 2, "0", formatForCSV);
	}

	public void setTotalPolicyRecoupments(String totalPolicyRecoupments) {
		this.totalPolicyRecoupments = totalPolicyRecoupments;
	}

	public String getCoverageQualifier() {
		return StringUtility.getLeftJustifiedString(coverageQualifier, 40);
	}

	public void setCoverageQualifier(String coverageQualifier) {
		this.coverageQualifier = coverageQualifier;
	}

	public String getTargetBasisForAdvance(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(targetBasisForAdvance, 9, 2, "0", formatForCSV);
	}

	public void setTargetBasisForAdvance(String targetBasisForAdvance) {
		this.targetBasisForAdvance = targetBasisForAdvance;
	}

	public String getMipBasisForAdvance(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(mipBasisForAdvance, 9, 2, "0", formatForCSV);
	}

	public void setMipBasisForAdvance(String mipBasisForAdvance) {
		this.mipBasisForAdvance = mipBasisForAdvance;
	}

	public String getAdvanceBasis(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(advanceBasis, 9, 2, "0", formatForCSV);
	}

	public void setAdvanceBasis(String advanceBasis) {
		this.advanceBasis = advanceBasis;
	}

	public String getCvgType() {
		return StringUtility.getLeftJustifiedString(cvgType, 2);
	}

	public void setCvgType(String cvgType) {
		this.cvgType = cvgType;
	}

	public String getCvgEffDte() {
		return StringUtility.getLeftJustifiedString(cvgEffDte, 8);
	}

	public void setCvgEffDte(String cvgEffDte) {
		this.cvgEffDte = cvgEffDte;
	}

	public String getCvgAppSignDte() {
		return StringUtility.getLeftJustifiedString(cvgAppSignDte, 8);
	}

	public void setCvgAppSignDte(String cvgAppSignDte) {
		this.cvgAppSignDte = cvgAppSignDte;
	}
	
	public String getCvgPlanCode() {
		return StringUtility.getLeftJustifiedString("", 6);
	}
	
	public String getCvgPiece() {
		return StringUtility.getLeftJustifiedString("", 1);
	}
}
