package com.csc.fsg.life.aa.arch.bo;

/*Modifications: ENH1524*/

import java.util.Date;

import org.apache.ibatis.type.Alias;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

@Scope("prototype")
@Component("betrxModel")
@Alias("BETRX")
public class BetrxModelImpl extends BaseBusinessObject implements BetrxModel {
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
	private String coverageSeqNo;
	private String productCode1;
	private String fundNo;
	private String oldPolicyNumber;
	private String newPolicyNumber;
	private String confirmationIdInd;
	private String confirmationId;
	private String searchInd;
	
	public BetrxModelImpl() {
	}

	public void init(UserContext userContext) throws BusinessObjectException {
		if (isInitialized())
			return;

		setUserContext(userContext);
	}

	public BetrxModelImpl(BetrxModel model) {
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
		coverageSeqNo = model.getCoverageSeqNo();
		productCode1 = model.getProductCode1();
		oldPolicyNumber = model.getOldPolicyNumber();
		newPolicyNumber = model.getNewPolicyNumber();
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

	public String getOldPolicyNumber() {
		return oldPolicyNumber;
	}

	public void setOldPolicyNumber(String oldPolicyNumber) {
		this.oldPolicyNumber = oldPolicyNumber;
	}

	public String getNewPolicyNumber() {
		return newPolicyNumber;
	}

	public void setNewPolicyNumber(String newPolicyNumber) {
		this.newPolicyNumber = newPolicyNumber;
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
