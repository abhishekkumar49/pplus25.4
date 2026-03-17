package com.csc.fsg.life.aa.arch.bo;

/*Modifications: ENH1524*/

import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;

public interface AatrxModel {

	@MetaData(size = 8)
	public Long getSeqNumber();

	public void setSeqNumber(Long seqNumber);

	@MetaData(size = 20)
	public String getCyclNumber();

	public void setCyclNumber(String cyclNumber);

	@MetaData(size = 3)
	public String getCompanyCode();

	public void setCompanyCode(String companyCode);

	@MetaData(size = 15)
	public String getPolicyNumber();

	public void setPolicyNumber(String policyNumber);

	@MetaData(size = 4)
	public String getTrxCode();

	public void setTrxCode(String trxCode);

	@MetaData(size = 8)
	public Date getEffectiveDate();

	public void setEffectiveDate(Date effectiveDate);

	@MetaData(size = 1)
	public String getGroupProcessInd();

	public void setGroupProcessInd(String groupProcessInd);

	@MetaData(size = 8)
	public String getOriginatorCode();

	public void setOriginatorCode(String originatorCode);

	@MetaData(size = 8)
	public Date getProcessDate();

	public void setProcessDate(Date processDate);

	@MetaData(size = 2)
	public String getSystemSorceCode();

	public void setSystemSorceCode(String systemSorceCode);

	@MetaData(size = 1)
	public String getReversalCode();

	public void setReversalCode(String reversalCode);

	@MetaData(size = 11)
	public Double getTrxAmount();

	public void setTrxAmount(Double trxAmount);

	@MetaData(size = 11)
	public Double getAdminSequenceNumber();

	public void setAdminSequenceNumber(Double adminSequenceNumber);

	@MetaData(size = 2)
	public String getCoverageSeqNumber();

	public void setCoverageSeqNumber(String coverageSeqNumber);

	@MetaData(size = 2)
	public String getProductCode1();

	public void setProductCode1(String productCode1);

	@MetaData(size = 4)
	public String getGeneratingTrxCode();

	public void setGeneratingTrxCode(String generatingTrxCode);

	@MetaData(size = 1)
	public String getBillOptionCode();

	public void setBillOptionCode(String billOptionCode);

	@MetaData(size = 11)
	public Double getPremBasicForAdvance();

	public void setPremBasicForAdvance(Double premBasicForAdvance);

	@MetaData(size = 40)
	public String getCoverageQualifier();

	public void setCoverageQualifier(String coverageQualifier);

	@MetaData(size = 11)
	public Double getTargetBasicForAdvance();

	public void setTargetBasicForAdvance(Double targetBasicForAdvance);

	@MetaData(size = 11)
	public Double getMipBasicForAdvance();

	public void setMipBasicForAdvance(Double mipBasicForAdvance);

	@MetaData(size = 11)
	public Double getAdvanceBasic();

	public void setAdvanceBasic(Double advanceBasic);

	@MetaData(size = 3)
	public String getFundNumber();

	public void setFundNumber(String fundNumber);

	@MetaData(size = 1)
	public String getConfirmationIdInd();

	public void setConfirmationIdInd(String confirmationIdInd);

	@MetaData(size = 11)
	public String getConfirmationId();

	public void setConfirmationId(String confirmationId);
	
	public String getSearchInd();

	public void setSearchInd(String searchInd);
	
	public Date getOrigProcessDate();

	public void setOrigProcessDate(Date origProcessDate);
}
