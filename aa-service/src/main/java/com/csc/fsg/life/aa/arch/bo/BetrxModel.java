package com.csc.fsg.life.aa.arch.bo;

/*Modifications: ENH1524*/

import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

public interface BetrxModel extends UserContextAware {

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

	@MetaData(size = 4, avref = "AAPolAddTrx")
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
	public String getCoverageSeqNo();

	public void setCoverageSeqNo(String coverageSeqNo);

	@MetaData(size = 2, avref = "ProductCode")
	public String getProductCode1();

	public void setProductCode1(String productCode1);

	@MetaData(size = 3)
	public String getFundNo();

	public void setFundNo(String fundNo);

	@MetaData(size = 15)
	public String getOldPolicyNumber();

	public void setOldPolicyNumber(String oldPolicyNumber);

	@MetaData(size = 15)
	public String getNewPolicyNumber();

	public void setNewPolicyNumber(String newPolicyNumber);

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
