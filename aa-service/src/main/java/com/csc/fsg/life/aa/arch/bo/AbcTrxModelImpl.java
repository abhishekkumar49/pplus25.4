package com.csc.fsg.life.aa.arch.bo;

/* Modifications PPLUSDEV-16460 , ENH1524*/
import java.math.BigDecimal;
import java.util.Date;

import org.apache.ibatis.type.Alias;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;

@Scope("prototype")
@Component("abcTrxModel")
@Alias("ABCTRX")
public class AbcTrxModelImpl extends BaseBusinessObject implements AbcTrxModel {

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
	private Double priorAccountValue;
	private Double currentAccountValue;
	private String statutoryCompanyCode;
	private String planCode;
	private String lineOfBusiness;
	private String abcValuationMethod;
	private String abcValuationFrequency;
	private Date lastValuationDate;
	private Date nextValuationDate;
	private Long waitingPeriod;
	private BigDecimal minimumAssetValue;
	private String commissionIndicator;
	private String confirmationIdind;
	private String confirmationIdName;
	private String searchInd;

	public AbcTrxModelImpl() {

	}

	public AbcTrxModelImpl(AbcTrxModel model) {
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
		priorAccountValue = model.getPriorAccountValue();
		currentAccountValue = model.getCurrentAccountValue();
		statutoryCompanyCode = model.getStatutoryCompanyCode();
		planCode = model.getPlanCode();
		lineOfBusiness = model.getLineOfBusiness();
		abcValuationMethod = model.getAbcValuationMethod();
		abcValuationFrequency = model.getAbcValuationFrequency();
		lastValuationDate = model.getLastValuationDate();
		nextValuationDate = model.getNextValuationDate();
		waitingPeriod = model.getWaitingPeriod();
		minimumAssetValue = model.getMinimumAssetValue();
		commissionIndicator = model.getCommissionIndicator();
		confirmationIdind = model.getConfirmationIdind();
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

	public Double getPriorAccountValue() {
		return priorAccountValue;
	}

	public void setPriorAccountValue(Double priorAccountValue) {
		this.priorAccountValue = priorAccountValue;
	}

	public Double getCurrentAccountValue() {
		return currentAccountValue;
	}

	public void setCurrentAccountValue(Double currentAccountValue) {
		this.currentAccountValue = currentAccountValue;
	}

	public String getStatutoryCompanyCode() {
		return statutoryCompanyCode;
	}

	public void setStatutoryCompanyCode(String statutoryCompanyCode) {
		this.statutoryCompanyCode = statutoryCompanyCode;
	}

	public String getPlanCode() {
		return planCode;
	}

	public void setPlanCode(String planCode) {
		this.planCode = planCode;
	}

	public String getLineOfBusiness() {
		return lineOfBusiness;
	}

	public void setLineOfBusiness(String lineOfBusiness) {
		this.lineOfBusiness = lineOfBusiness;
	}

	public String getAbcValuationMethod() {
		return abcValuationMethod;
	}

	public void setAbcValuationMethod(String abcValuationMethod) {
		this.abcValuationMethod = abcValuationMethod;
	}

	public String getAbcValuationFrequency() {
		return abcValuationFrequency;
	}

	public void setAbcValuationFrequency(String abcValuationFrequency) {
		this.abcValuationFrequency = abcValuationFrequency;
	}

	public Date getLastValuationDate() {
		return lastValuationDate;
	}

	public void setLastValuationDate(Date lastValuationDate) {
		this.lastValuationDate = lastValuationDate;
	}

	public Date getNextValuationDate() {
		return nextValuationDate;
	}

	public void setNextValuationDate(Date nextValuationDate) {
		this.nextValuationDate = nextValuationDate;
	}

	public Long getWaitingPeriod() {
		return waitingPeriod;
	}

	public void setWaitingPeriod(Long waitingPeriod) {
		this.waitingPeriod = waitingPeriod;
	}

	/*
	 * public Double getMinimumAssetValue() { return minimumAssetValue; }
	 * 
	 * public void setMinimumAssetValue(Double minimumAssetValue) {
	 * this.minimumAssetValue = minimumAssetValue; }
	 */

	public String getCommissionIndicator() {
		return commissionIndicator;
	}

	public BigDecimal getMinimumAssetValue() {
		return minimumAssetValue;
	}

	public void setMinimumAssetValue(BigDecimal minimumAssetValue) {
		this.minimumAssetValue = minimumAssetValue;
	}

	public void setCommissionIndicator(String commissionIndicator) {
		this.commissionIndicator = commissionIndicator;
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
		buf.append("\npriorAccountValue: ");
		buf.append(priorAccountValue);
		buf.append("\ncurrentAccountValue: ");
		buf.append(currentAccountValue);
		buf.append("\nstatutoryCompanyCode: ");
		buf.append(statutoryCompanyCode);
		buf.append("\nplanCode: ");
		buf.append(planCode);
		buf.append("\nlineOfBusiness: ");
		buf.append(lineOfBusiness);
		buf.append("\nabcValuationMethod: ");
		buf.append(abcValuationMethod);
		buf.append("\nabcValuationFrequency: ");
		buf.append(abcValuationFrequency);
		buf.append("\nlastValuationDate: ");
		buf.append(lastValuationDate);
		buf.append("\nnextValuationDate: ");
		buf.append(nextValuationDate);
		buf.append("\nwaitingPeriod: ");
		buf.append(waitingPeriod);
		buf.append("\nminimumAssetValue: ");
		buf.append(minimumAssetValue);
		buf.append("\ncommissionIndicator: ");
		buf.append(commissionIndicator);
		buf.append("\npremiumClassCode: ");
		buf.append("\nconfirmationIdind: ");
		buf.append(confirmationIdind);
		buf.append("\nconfirmationIdName: ");
		buf.append(confirmationIdName);
		buf.append("\norigProcessDate: ");
		buf.append(origProcessDate);
		return buf.toString();
	}

}
