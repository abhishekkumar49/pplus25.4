package com.csc.fsg.life.aa.arch.bo;

/*Modifications: ENH1524*/

import java.util.Date;

import org.apache.ibatis.type.Alias;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;

@Component("xatrxModel")
@Alias("XATRX")
@Scope("prototype")
public class XatrxModelImpl extends BaseBusinessObject implements XatrxModel {

	private Long seqNum;
	private String cyclNo;
	private String companyCode;
	private String policyNumber;
	private String trxCode;
	private Date effectiveDate;
	private String groupProcessInd;
	private String originatorCode;
	private Date processDate;
	private Date origProcessDate;
	private String systemSorceCode;
	private String reversalCode;
	private Double trxAmount;
	private Double adminSequenceNo;
	private String coverageSeqNo;
	private String productCode1;
	private String fundNumber;
	private String insuredLastName;
	private String policyStatus;
	private String coverageQualifier;
	private String userArea1;
	private String userArea2;
	private String specialClassCode;
	private String premiumClassCode;
	private String commRteVarCodeA;
	private String commRteVarCodeB;
	private String commRteVarCodeC;
	private String confirmationIdInd;
	private String confirmationIdName;
	private String searchInd;

	public XatrxModelImpl() {

	}

	public XatrxModelImpl(XatrxModel model) {
		seqNum = model.getSeqNum();
		cyclNo = model.getCyclNo();
		companyCode = model.getCompanyCode();
		policyNumber = model.getPolicyNumber();
		trxCode = model.getTrxCode();
		effectiveDate = model.getEffectiveDate();
		groupProcessInd = model.getGroupProcessInd();
		originatorCode = model.getOriginatorCode();
		processDate = model.getProcessDate();
		systemSorceCode = model.getSystemSorceCode();
		reversalCode = model.getReversalCode();
		trxAmount = model.getTrxAmount();
		adminSequenceNo = model.getAdminSequenceNo();
		coverageSeqNo = model.getCoverageSeqNo();
		productCode1 = model.getProductCode1();
		fundNumber = model.getFundNumber();
		insuredLastName = model.getInsuredLastName();
		policyStatus = model.getPolicyStatus();
		coverageQualifier = model.getCoverageQualifier();
		userArea1 = model.getUserArea1();
		userArea2 = model.getUserArea2();
		specialClassCode = model.getSpecialClassCode();
		premiumClassCode = model.getPremiumClassCode();
		commRteVarCodeA = model.getCommRteVarCodeA();
		commRteVarCodeB = model.getCommRteVarCodeB();
		commRteVarCodeC = model.getCommRteVarCodeC();
		confirmationIdInd = model.getConfirmationIdInd();
		confirmationIdName = model.getConfirmationIdName();
		searchInd = model.getSearchInd();
		origProcessDate = model.getOrigProcessDate();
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

	public String getGroupProcessInd() {
		return groupProcessInd;
	}

	public void setGroupProcessInd(String groupProcessInd) {
		this.groupProcessInd = groupProcessInd;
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

	public String getSystemSorceCode() {
		return systemSorceCode;
	}

	public void setSystemSorceCode(String systemSorceCode) {
		this.systemSorceCode = systemSorceCode;
	}

	public String getReversalCode() {
		return reversalCode;
	}

	public void setReversalCode(String reversalCode) {
		this.reversalCode = reversalCode;
	}

	public Double getTrxAmount() {
		return trxAmount;
	}

	public void setTrxAmount(Double trxAmount) {
		this.trxAmount = trxAmount;
	}

	public Double getAdminSequenceNo() {
		return adminSequenceNo;
	}

	public void setAdminSequenceNo(Double adminSequenceNo) {
		this.adminSequenceNo = adminSequenceNo;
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

	public String getFundNumber() {
		return fundNumber;
	}

	public void setFundNumber(String fundNumber) {
		this.fundNumber = fundNumber;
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

	public String getCommRteVarCodeA() {
		return commRteVarCodeA;
	}

	public void setCommRteVarCodeA(String commRteVarCodeA) {
		this.commRteVarCodeA = commRteVarCodeA;
	}

	public String getCommRteVarCodeB() {
		return commRteVarCodeB;
	}

	public void setCommRteVarCodeB(String commRteVarCodeB) {
		this.commRteVarCodeB = commRteVarCodeB;
	}

	public String getCommRteVarCodeC() {
		return commRteVarCodeC;
	}

	public void setCommRteVarCodeC(String commRteVarCodeC) {
		this.commRteVarCodeC = commRteVarCodeC;
	}

	public String getConfirmationIdInd() {
		return confirmationIdInd;
	}

	public void setConfirmationIdInd(String confirmationIdInd) {
		this.confirmationIdInd = confirmationIdInd;
	}

	public String getConfirmationIdName() {
		return confirmationIdName;
	}

	public void setConfirmationIdName(String confirmationIdName) {
		this.confirmationIdName = confirmationIdName;
	}

	public String getSearchInd() {
		return searchInd;
	}

	public void setSearchInd(String searchInd) {
		this.searchInd = searchInd;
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
		buf.append("\neffectiveDate: ");
		buf.append(effectiveDate);
		buf.append("\ngroupProcessesInd: ");
		buf.append(groupProcessInd);
		buf.append("\noriginatorCode: ");
		buf.append(originatorCode);
		buf.append("\nprocessDate: ");
		buf.append(processDate);
		buf.append("\nsystemSourceCode: ");
		buf.append(systemSorceCode);
		buf.append("\nreversalCode: ");
		buf.append(reversalCode);
		buf.append("\ntrxAmt: ");
		buf.append(trxAmount);
		buf.append("\nadminSeqNo: ");
		buf.append(adminSequenceNo);
		buf.append("\ncoverageSeqNo: ");
		buf.append(coverageSeqNo);
		buf.append("\nproductCode1: ");
		buf.append(productCode1);
		buf.append("\nfundNo: ");
		buf.append(fundNumber);
		buf.append("\ninsuredLastName: ");
		buf.append(insuredLastName);
		buf.append("\npolicyStatus: ");
		buf.append(policyStatus);
		buf.append("\ncoverageQualifier: ");
		buf.append(coverageQualifier);
		buf.append("\nuserArea1: ");
		buf.append(userArea1);
		buf.append("\nuserArea2: ");
		buf.append(userArea2);
		buf.append("\npremiumClassCode: ");
		buf.append(premiumClassCode);
		buf.append("\nspecialClassCode: ");
		buf.append(specialClassCode);
		buf.append("\ncommRteVarCodeA: ");
		buf.append(commRteVarCodeA);
		buf.append("\ncommRteVarCodeB: ");
		buf.append(commRteVarCodeB);
		buf.append("\ncommRteVarCodeC: ");
		buf.append(commRteVarCodeC);
		buf.append("\nconfirmationIdInd: ");
		buf.append(confirmationIdInd);
		buf.append("\nconfirmationIdName: ");
		buf.append(confirmationIdName);
		buf.append("\norigProcessDate: ");
		buf.append(origProcessDate);
		return buf.toString();
	}

}
