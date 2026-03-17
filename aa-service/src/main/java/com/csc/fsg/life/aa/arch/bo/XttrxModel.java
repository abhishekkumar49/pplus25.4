package com.csc.fsg.life.aa.arch.bo;

/*Modifications: ENH1524*/

import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;

public interface XttrxModel {

	@MetaData(size = 8)
	public Long getSeqNumber();

	public void setSeqNumber(Long seqNumber);

	@MetaData(size = 20)
	public String getCycleNumber();

	public void setCycleNumber(String cycleNumber);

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

	@MetaData(size = 2)
	public String getSystemSourceCode();

	public void setSystemSourceCode(String systemSourceCode);

	@MetaData(size = 1)
	public String getReversalCode();

	public void setReversalCode(String reversalCode);

	@MetaData(size = 11)
	public Double getTrxAmount();

	public void setTrxAmount(Double trxAmount);

	@MetaData(size = 11)
	public Double getAdminSeqNo();

	public void setAdminSeqNo(Double adminSeqNo);

	@MetaData(size = 2)
	public String getCoverageSeqNumber();

	public void setCoverageSeqNumber(String coverageSeqNumber);

	@MetaData(size = 2)
	public String getProductCode1();

	public void setProductCode1(String productCode1);

	@MetaData(size = 3)
	public String getFundNo();

	public void setFundNo(String fundNo);

	@MetaData(size = 35)
	public String getInsuredLastName();

	public void setInsuredLastName(String insuredLastName);

	@MetaData(size = 1)
	public String getPolicyStatus();

	public void setPolicyStatus(String policyStatus);

	@MetaData(size = 1)
	public String getTen35Indicator();

	public void setTen35Indicator(String ten35Indicator);

	@MetaData(size = 11)
	public Double getFreeWithdrawAmt();

	public void setFreeWithdrawAmt(Double freeWithdrawAmt);

	@MetaData(size = 11)
	public Double getProcessAmount();

	public void setProcessAmount(Double processAmount);

	@MetaData(size = 60)
	public String getUserArea1();

	public void setUserArea1(String userArea1);

	@MetaData(size = 60)
	public String getUserArea2();

	public void setUserArea2(String userArea2);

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
