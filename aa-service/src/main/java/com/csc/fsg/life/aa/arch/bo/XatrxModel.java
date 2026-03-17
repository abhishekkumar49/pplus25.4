package com.csc.fsg.life.aa.arch.bo;

/*Modifications: ENH1524*/

import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;

public interface XatrxModel {

	@MetaData (size=8)
	public Long getSeqNum();

	public void setSeqNum(Long seqNum);

	@MetaData (size=20)
	public String getCyclNo();

	public void setCyclNo(String cyclNo);

	@MetaData (size=3)
	public String getCompanyCode();

	public void setCompanyCode(String companyCode);

	@MetaData (size=15)
	public String getPolicyNumber();

	public void setPolicyNumber(String policyNumber);

	@MetaData (size=4)
	public String getTrxCode();

	public void setTrxCode(String trxCode);

	@MetaData (size=4)
	public Date getEffectiveDate();

	public void setEffectiveDate(Date effectiveDate);

	@MetaData (size=1)
	public String getGroupProcessInd();

	public void setGroupProcessInd(String groupProcessInd);

	@MetaData (size=8)
	public String getOriginatorCode();

	public void setOriginatorCode(String originatorCode);

	@MetaData (size=4)
	public Date getProcessDate();

	public void setProcessDate(Date processDate);

	@MetaData (size=2)
	public String getSystemSorceCode();

	public void setSystemSorceCode(String systemSorceCode);

	@MetaData (size=1)
	public String getReversalCode();

	public void setReversalCode(String reversalCode);

	@MetaData (size=11)
	public Double getTrxAmount();

	public void setTrxAmount(Double trxAmount);

	@MetaData (size=11)
	public Double getAdminSequenceNo();

	public void setAdminSequenceNo(Double adminSequenceNo);

	@MetaData (size=2)
	public String getCoverageSeqNo();

	public void setCoverageSeqNo(String coverageSeqNo);

	@MetaData (size=2)
	public String getProductCode1();

	public void setProductCode1(String productCode1);

	@MetaData (size=3)
	public String getFundNumber();

	public void setFundNumber(String fundNumber);

	@MetaData (size=35)
	public String getInsuredLastName();

	public void setInsuredLastName(String insuredLastName);

	@MetaData (size=1)
	public String getPolicyStatus();

	public void setPolicyStatus(String policyStatus);

	@MetaData (size=40)
	public String getCoverageQualifier();

	public void setCoverageQualifier(String coverageQualifier);

	@MetaData (size=60)
	public String getUserArea1();

	public void setUserArea1(String userArea1);

	@MetaData (size=60)
	public String getUserArea2();

	public void setUserArea2(String userArea2);

	@MetaData (size=2)
	public String getSpecialClassCode();

	public void setSpecialClassCode(String specialClassCode);

	@MetaData (size=1)
	public String getPremiumClassCode();

	public void setPremiumClassCode(String premiumClassCode);

	@MetaData (size=2)
	public String getCommRteVarCodeA();


	public void setCommRteVarCodeA(String commRteVarCodeA);

	@MetaData (size=2)
	public String getCommRteVarCodeB();

	public void setCommRteVarCodeB(String commRteVarCodeB);

	@MetaData (size=2)
	public String getCommRteVarCodeC();

	public void setCommRteVarCodeC(String commRteVarCodeC);

	@MetaData (size=1)
	public String getConfirmationIdInd();

	public void setConfirmationIdInd(String confirmationIdInd);

	@MetaData (size=11)
	public String getConfirmationIdName();

	public void setConfirmationIdName(String confirmationIdName);
	
	public String getSearchInd();

	public void setSearchInd(String searchInd);
	
	public Date getOrigProcessDate();

	public void setOrigProcessDate(Date origProcessDate);

}
