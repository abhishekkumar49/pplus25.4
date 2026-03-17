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
@Component("aatrxModel")
@Alias("AATRX")
public class AatrxModelImpl extends BaseBusinessObject implements AatrxModel {

	private Long seqNumber;
	private String cyclNumber;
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
	private Double adminSequenceNumber;
	private String coverageSeqNumber;
	private String productCode1;
	private String generatingTrxCode;
	private String billOptionCode;
	private Double premBasicForAdvance;
	private String coverageQualifier;
	private Double targetBasicForAdvance;
	private Double mipBasicForAdvance;
	private Double advanceBasic;
	private String fundNumber;
	private String confirmationIdInd;
	private String confirmationId;
	private String searchInd;

	public AatrxModelImpl() {
	}

	public void init(UserContext userContext) throws BusinessObjectException {
		if (isInitialized())
			return;

		setUserContext(userContext);
	}

	public AatrxModelImpl(AatrxModel aatrxModel) {
		seqNumber = aatrxModel.getSeqNumber();
		cyclNumber = aatrxModel.getCyclNumber();
		companyCode = aatrxModel.getCompanyCode();
		policyNumber = aatrxModel.getPolicyNumber();
		trxCode = aatrxModel.getTrxCode();
		effectiveDate = aatrxModel.getEffectiveDate();
		groupProcessInd = aatrxModel.getGroupProcessInd();
		originatorCode = aatrxModel.getOriginatorCode();
		processDate = aatrxModel.getProcessDate();
		systemSorceCode = aatrxModel.getSystemSorceCode();
		reversalCode = aatrxModel.getReversalCode();
		trxAmount = aatrxModel.getTrxAmount();
		adminSequenceNumber = aatrxModel.getAdminSequenceNumber();
		coverageSeqNumber = aatrxModel.getCoverageSeqNumber();
		productCode1 = aatrxModel.getProductCode1();
		generatingTrxCode = aatrxModel.getGeneratingTrxCode();
		billOptionCode = aatrxModel.getBillOptionCode();
		premBasicForAdvance = aatrxModel.getPremBasicForAdvance();
		coverageQualifier = aatrxModel.getCoverageQualifier();
		targetBasicForAdvance = aatrxModel.getTargetBasicForAdvance();
		mipBasicForAdvance = aatrxModel.getMipBasicForAdvance();
		advanceBasic = aatrxModel.getAdvanceBasic();
		fundNumber = aatrxModel.getFundNumber();
		confirmationIdInd = aatrxModel.getConfirmationIdInd();
		confirmationId = aatrxModel.getConfirmationId();
		searchInd = aatrxModel.getSearchInd();
		origProcessDate = aatrxModel.getOrigProcessDate();
	}

	public Long getSeqNumber() {
		return seqNumber;
	}

	public void setSeqNumber(Long seqNumber) {
		this.seqNumber = seqNumber;
	}

	public String getCyclNumber() {
		return cyclNumber;
	}

	public void setCyclNumber(String cyclNumber) {
		this.cyclNumber = cyclNumber;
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

	public Double getAdminSequenceNumber() {
		return adminSequenceNumber;
	}

	public void setAdminSequenceNumber(Double adminSequenceNumber) {
		this.adminSequenceNumber = adminSequenceNumber;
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

	public String getGeneratingTrxCode() {
		return generatingTrxCode;
	}

	public void setGeneratingTrxCode(String generatingTrxCode) {
		this.generatingTrxCode = generatingTrxCode;
	}

	public String getBillOptionCode() {
		return billOptionCode;
	}

	public void setBillOptionCode(String billOptionCode) {
		this.billOptionCode = billOptionCode;
	}

	public Double getPremBasicForAdvance() {
		return premBasicForAdvance;
	}

	public void setPremBasicForAdvance(Double premBasicForAdvance) {
		this.premBasicForAdvance = premBasicForAdvance;
	}

	public String getCoverageQualifier() {
		return coverageQualifier;
	}

	public void setCoverageQualifier(String coverageQualifier) {
		this.coverageQualifier = coverageQualifier;
	}

	public Double getTargetBasicForAdvance() {
		return targetBasicForAdvance;
	}

	public void setTargetBasicForAdvance(Double targetBasicForAdvance) {
		this.targetBasicForAdvance = targetBasicForAdvance;
	}

	public Double getMipBasicForAdvance() {
		return mipBasicForAdvance;
	}

	public void setMipBasicForAdvance(Double mipBasicForAdvance) {
		this.mipBasicForAdvance = mipBasicForAdvance;
	}

	public Double getAdvanceBasic() {
		return advanceBasic;
	}

	public void setAdvanceBasic(Double advanceBasic) {
		this.advanceBasic = advanceBasic;
	}

	public String getFundNumber() {
		return fundNumber;
	}

	public void setFundNumber(String fundNumber) {
		this.fundNumber = fundNumber;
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
	
	
	public String toString() {
		StringBuffer buf = new StringBuffer();

		buf.append("\nseqNum: ");
		buf.append(seqNumber);
		buf.append("\ncyclNo: ");
		buf.append(cyclNumber);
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
		buf.append(adminSequenceNumber);
		buf.append("\ncoverageSeqNo: ");
		buf.append(coverageSeqNumber);
		buf.append("\nproductCode1: ");
		buf.append(productCode1);
		buf.append("\nfundNo: ");
		buf.append(fundNumber);
		buf.append("\ncoverageQualifier: ");
		buf.append(coverageQualifier);
		buf.append("\nconfirmationIdind: ");
		buf.append(confirmationIdInd);
		buf.append("\nconfirmationIdName: ");
		buf.append(confirmationId);
		buf.append("\nmipBasicForAdvance: ");
		buf.append(mipBasicForAdvance);
		buf.append("\nadvanceBasic: ");
		buf.append(advanceBasic);
		buf.append("\nbillOptionCode: ");
		buf.append(billOptionCode);
		buf.append("\ntargetBasicForAdvance: ");
		buf.append(targetBasicForAdvance);
		buf.append("\npremBasicForAdvance: ");
		buf.append(premBasicForAdvance);
		buf.append("\ngeneratingTrxCode: ");
		buf.append(generatingTrxCode);
		buf.append("\norigProcessDate: ");
		buf.append(origProcessDate);
		
		return buf.toString();
	}
}
