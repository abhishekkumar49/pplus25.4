package com.csc.fsg.life.aa.arch.bo;

/* Modifications PPLUSDEV-16460 ,ENH1524 */
import java.math.BigDecimal;
import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;

public interface AbcTrxModel {

	@MetaData(size = 8)
	public Long getSeqNum();

	public void setSeqNum(Long seqNum);

	@MetaData(size = 20)
	public String getCyclNo();

	public void setCyclNo(String cyclNo);

	@MetaData(size = 3)
	public String getCompanyCode();

	public void setCompanyCode(String companyCode);

	@MetaData(size = 15)
	public String getPolicyNumber();

	public void setPolicyNumber(String policyNumber);

	@MetaData(size = 4)
	public String getTrxCode();

	public void setTrxCode(String trxCode);

	@MetaData(size = 4)
	public Date getEffectiveDate();

	public void setEffectiveDate(Date effectiveDate);

	@MetaData(size = 1)
	public String getGroupProcessInd();

	public void setGroupProcessInd(String groupProcessInd);

	@MetaData(size = 8)
	public String getOriginatorCode();

	public void setOriginatorCode(String originatorCode);

	@MetaData(size = 4)
	public Date getProcessDate();

	public void setProcessDate(Date processDate);

	@MetaData(size = 2, avref = "SystemSourceCode")
	public String getSystemSorceCode();

	public void setSystemSorceCode(String systemSorceCode);

	@MetaData(size = 1)
	public String getReversalCode();

	public void setReversalCode(String reversalCode);

	@MetaData(size = 11)
	public Double getTrxAmount();

	public void setTrxAmount(Double trxAmount);

	@MetaData(size = 11)
	public Double getAdminSequenceNo();

	public void setAdminSequenceNo(Double adminSequenceNo);

	@MetaData(size = 2)
	public String getCoverageSeqNo();

	public void setCoverageSeqNo(String coverageSeqNo);

	@MetaData(size = 2, avref = "ProductCode")
	public String getProductCode1();

	public void setProductCode1(String productCode1);

	@MetaData(size = 3)
	public String getFundNumber();

	public void setFundNumber(String fundNumber);

	@MetaData(size = 11)
	public Double getPriorAccountValue();

	public void setPriorAccountValue(Double priorAccountValue);

	@MetaData(size = 11)
	public Double getCurrentAccountValue();

	public void setCurrentAccountValue(Double currentAccountValue);

	@MetaData(size = 3)
	public String getStatutoryCompanyCode();

	public void setStatutoryCompanyCode(String statutoryCompanyCode);

	@MetaData(size = 6)
	public String getPlanCode();

	public void setPlanCode(String planCode);

	@MetaData(size = 3)
	public String getLineOfBusiness();

	public void setLineOfBusiness(String lineOfBusiness);

	@MetaData(size = 1, avref = "ABC_VAL_METHOD")
	public String getAbcValuationMethod();

	public void setAbcValuationMethod(String abcValuationMethod);

	@MetaData(size = 2, avref = "ABC_VAL_FREQ")
	public String getAbcValuationFrequency();

	public void setAbcValuationFrequency(String abcValuationFrequency);

	@MetaData(size = 4)
	public Date getLastValuationDate();

	public void setLastValuationDate(Date lastValuationDate);

	@MetaData(size = 4)
	public Date getNextValuationDate();

	public void setNextValuationDate(Date nextValuationDate);

	@MetaData(size = 3)
	public Long getWaitingPeriod();

	public void setWaitingPeriod(Long waitingPeriod);

	@MetaData (size=13, scale=2)
	public BigDecimal getMinimumAssetValue();

	public void setMinimumAssetValue(BigDecimal minimumAssetValue);

	@MetaData(size = 1)
	public String getCommissionIndicator();

	public void setCommissionIndicator(String commissionIndicator);

	@MetaData(size = 1)
	public String getConfirmationIdind();

	public void setConfirmationIdind(String confirmationIdind);

	@MetaData(size = 11)
	public String getConfirmationIdName();

	public void setConfirmationIdName(String confirmationIdName);

	public String getSearchInd();

	public void setSearchInd(String searchInd);
	
	public Date getOrigProcessDate();

	public void setOrigProcessDate(Date origProcessDate);
}
