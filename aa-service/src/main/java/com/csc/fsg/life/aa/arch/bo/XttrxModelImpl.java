package com.csc.fsg.life.aa.arch.bo;

/*Modifications: ENH1524*/

import java.util.Date;
import org.apache.ibatis.type.Alias;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import com.csc.fsg.life.biz.bo.BaseBusinessObject;

@Scope("prototype")
@Component("xttrxModel")
@Alias("XTTRX")
public class XttrxModelImpl extends BaseBusinessObject implements XttrxModel {

	private Long seqNumber;
	private String cycleNumber;
	private String companyCode;
	private String policyNumber;
	private String trxCode;
	private Date effectiveDate;
	private String groupProcessInd;
	private String originatorCode;
	private Date processDate;
	private Date origProcessDate;
	private String systemSourceCode;
	private String reversalCode;
	private Double trxAmount;
	private Double adminSeqNo;
	private String coverageSeqNumber;
	private String productCode1;
	private String fundNo;
	private String insuredLastName;
	private String policyStatus;
	private String ten35Indicator;
	private Double freeWithdrawAmt;
	private Double processAmount;
	private String userArea1;
	private String userArea2;
	private String confirmationIdInd;
	private String confirmationId;
	private String searchInd;
	
	public XttrxModelImpl() {

	}

	public XttrxModelImpl(XttrxModel model) {
		seqNumber = model.getSeqNumber();
		cycleNumber = model.getCycleNumber();
		companyCode = model.getCompanyCode();
		policyNumber = model.getPolicyNumber();
		trxCode = model.getTrxCode();
		effectiveDate = model.getEffectiveDate();
		groupProcessInd = model.getGroupProcessInd();
		originatorCode = model.getOriginatorCode();
		processDate = model.getProcessDate();
		systemSourceCode = model.getSystemSourceCode();
		reversalCode = model.getReversalCode();
		trxAmount = model.getTrxAmount();
		adminSeqNo = model.getAdminSeqNo();
		coverageSeqNumber = model.getCoverageSeqNumber();
		productCode1 = model.getProductCode1();
		fundNo = model.getFundNo();
		insuredLastName = model.getInsuredLastName();
		policyStatus = model.getPolicyStatus();
		ten35Indicator = model.getTen35Indicator();
		freeWithdrawAmt = model.getFreeWithdrawAmt();
		processAmount = model.getProcessAmount();
		userArea1 = model.getUserArea1();
		userArea2 = model.getUserArea2();
		confirmationIdInd = model.getConfirmationIdInd();
		confirmationId = model.getConfirmationId();
		searchInd = model.getSearchInd();
		origProcessDate = model.getOrigProcessDate();
	}

	public Long getSeqNumber() {
		return seqNumber;
	}

	public void setSeqNumber(Long seqNumber) {
		this.seqNumber = seqNumber;
	}

	public String getCycleNumber() {
		return cycleNumber;
	}

	public void setCycleNumber(String cycleNumber) {
		this.cycleNumber = cycleNumber;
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

	public Double getTrxAmount() {
		return trxAmount;
	}

	public void setTrxAmount(Double trxAmount) {
		this.trxAmount = trxAmount;
	}

	public Double getAdminSeqNo() {
		return adminSeqNo;
	}

	public void setAdminSeqNo(Double adminSeqNo) {
		this.adminSeqNo = adminSeqNo;
	}

	public String getCoverageSeqNumber() {
		return coverageSeqNumber;
	}

	public void setCoverageSeqNumber(String coverageSeqNumber) {
		this.coverageSeqNumber = coverageSeqNumber;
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

	public String getTen35Indicator() {
		return ten35Indicator;
	}

	public void setTen35Indicator(String ten35Indicator) {
		this.ten35Indicator = ten35Indicator;
	}

	public Double getFreeWithdrawAmt() {
		return freeWithdrawAmt;
	}

	public void setFreeWithdrawAmt(Double freeWithdrawAmt) {
		this.freeWithdrawAmt = freeWithdrawAmt;
	}

	public Double getProcessAmount() {
		return processAmount;
	}

	public void setProcessAmount(Double processAmount) {
		this.processAmount = processAmount;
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

	public String getConfirmationIdInd() {
		return confirmationIdInd;
	}

	public void setConfirmationIdInd(String confirmationIdInd) {
		this.confirmationIdInd = confirmationIdInd;
	}

	public String getConfirmationId() {
		return confirmationId;
	}

	public void setConfirmationId(String confirmationId) {
		this.confirmationId = confirmationId;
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
	
	
}
