package com.csc.fsg.life.aa.arch.bo;

/*Modifications: ENH1524*/

import java.util.Date;
import java.util.List;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

public interface NatrxModel extends UserContextAware {
	
	@MetaData (size=8)
	public Long getSeqNum() ;

	public void setSeqNum(Long seqNum) ;

	@MetaData (size=20)
	public String getCyclNo() ;

	public void setCyclNo(String cyclNo) ;

	@MetaData (size=3)
	public String getCompanyCode() ;

	public void setCompanyCode(String companyCode) ;

	@MetaData (size=15)
	public String getPolicyNumber() ;

	public void setPolicyNumber(String policyNumber) ;

	@MetaData (size=4, avref="AAPayTrx")
	public String getTrxCode() ;

	public void setTrxCode(String trxCode) ;

	@MetaData (size=4)
	public Date getEffectiveDate() ;

	public void setEffectiveDate(Date effectiveDate) ;

	@MetaData (size=1,avref="GroupProcessIndicator")
	public String getGroupProcessInd() ;

	public void setGroupProcessInd(String groupProcessInd) ;

	@MetaData (size=8)
	public String getOriginatorCode() ;

	public void setOriginatorCode(String originatorCode) ;

	@MetaData (size=1)
	public String getOnlineDelRevInd() ;

	public void setOnlineDelRevInd(String onlineDelRevInd) ;

	@MetaData (size=4)
	public Date getProcessDate() ;

	public void setProcessDate(Date processDate) ;

	@MetaData (size=2,avref="SystemSourceCode")
	public String getSystemSorceCode() ;

	public void setSystemSorceCode(String systemSorceCode) ;

	@MetaData (size=1)
	public String getReversalCode() ;

	public void setReversalCode(String reversalCode) ;

	@MetaData (size=4)
	public String getReversalDate() ;

	public void setReversalDate(String reversalDate) ;

	@MetaData (size=11)
	public Double getTrxAmount() ;

	public void setTrxAmount(Double trxAmount) ;

	@MetaData (size=11)
	public Long getAdminSequenceNo() ;

	public void setAdminSequenceNo(Long adminSequenceNo) ;

	@MetaData (size=2)
	public String getCoverageSeqNo() ;

	public void setCoverageSeqNo(String coverageSeqNo) ;

	@MetaData (size=2,avref="ProductCode")
	public String getProductCode() ;

	public void setProductCode(String productCode) ;

	@MetaData (size=3)
	public String getFundNumber() ;

	public void setFundNumber(String fundNumber) ;

	@MetaData (size=35)
	public String getInsuredLastName() ;

	public void setInsuredLastName(String insuredLastName) ;

	@MetaData (size=1,avref="PolicyStatus")
	public String getPolicyStatus() ;

	public void setPolicyStatus(String policyStatus) ;

	@MetaData (size=40)
	public String getCoverageQualifier() ;

	public void setCoverageQualifier(String coverageQualifier) ;

	@MetaData (size=1,avref="PremiumCategory")
	public String getPremiumCategory() ;

	public void setPremiumCategory(String premiumCategory) ;

	@MetaData (size=1)
	public String getCommissionInd() ;

	public void setCommissionInd(String commissionInd) ;

	@MetaData (size=2)
	public Long getMultiplePaymtInd() ;

	public void setMultiplePaymtInd(Long multiplePaymtInd) ;

	@MetaData (size=1,avref="Indicator1035")
	public String getTen35Indicator() ;

	public void setTen35Indicator(String ten35Indicator) ;

	@MetaData (size=1)
	public String getInitialPayInd() ;

	public void setInitialPayInd(String initialPayInd) ;

	@MetaData (size=5)
	public Double getPercentOverride() ;

	public void setPercentOverride(Double percentOverride) ;

	@MetaData (size=3)
	public Long getDurationOver() ;

	public void setDurationOver(Long durationOver) ;

	@MetaData (size=3)
	public Long getDurationAdj() ;

	public void setDurationAdj(Long durationAdj) ;

	@MetaData (size=11)
	public Long getSurrenderedAmt() ;

	public void setSurrenderedAmt(Long surrenderedAmt) ;

	@MetaData (size=5)
	public Long getSurrdByFileCD() ;

	public void setSurrdByFileCD(Long surrdByFileCD) ;

	@MetaData (size=60)
	public String getUserArea1() ;

	public void setUserArea1(String userArea1) ;

	@MetaData (size=60)
	public String getUserArea2() ;

	public void setUserArea2(String userArea2) ;

	@MetaData (size=40)
	public String getTrxDescription() ;

	public void setTrxDescription(String trxDescription) ;

	@MetaData (size=1)
	public String getPercentOverInd() ;

	public void setPercentOverInd(String percentOverInd) ;

	@MetaData (size=2)
	public String getSpecialClassCode() ;

	public void setSpecialClassCode(String specialClassCode) ;

	@MetaData (size=1,avref="PREMIUM_CLASS_CODE")
	public String getPremiumClassCode() ;

	public void setPremiumClassCode(String premiumClassCode) ;

	@MetaData (size=1)
	public String getSequenceCapInd() ;

	public void setSequenceCapInd(String sequenceCapInd) ;

	@MetaData (size=4)
	public String getPlan1stDepDate() ;

	public void setPlan1stDepDate(String plan1stDepDate) ;

	@MetaData (size=5)
	public Long getPremRateFactor() ;

	public void setPremRateFactor(Long premRateFactor) ;

	@MetaData (size=1)
	public String getContraPremiumInd() ;

	public void setContraPremiumInd(String contraPremiumInd) ;

	@MetaData (size=2)
	public String getCommRteVarCodeA() ;

	public void setCommRteVarCodeA(String commRteVarCodeA) ;

	@MetaData (size=2)
	public String getCommRteVarCodeB() ;

	public void setCommRteVarCodeB(String commRteVarCodeB) ;

	@MetaData (size=2)
	public String getCommRteVarCodeC() ;

	public void setCommRteVarCodeC(String commRteVarCodeC) ;

	@MetaData (size=1)
	public String getSpecClassComCd() ;

	public void setSpecClassComCd(String specClassComCd) ;

	@MetaData (size=1)
	public String getSpecClassComInd() ;

	public void setSpecClassComInd(String specClassComInd) ;

	@MetaData (size=11)
	public Long getSpecClassPrem() ;

	public void setSpecClassPrem(Long specClassPrem) ;

	@MetaData (size=1)
	public String getRatFactCommCode() ;

	public void setRatFactCommCode(String ratFactCommCode) ;

	@MetaData (size=1)
	public String getRatFactCommInd() ;

	public void setRatFactCommInd(String ratFactCommInd) ;

	@MetaData (size=11)
	public Long getRatFactPremium() ;

	public void setRatFactPremium(Long ratFactPremium) ;

	@MetaData (size=11)
	public Double getBasisAmount() ;

	public void setBasisAmount(Double basisAmount) ;

	@MetaData (size=4)
	public Date getPriorPaidtoDate() ;

	public void setPriorPaidtoDate(Date priorPaidtoDate) ;

	@MetaData (size=4)
	public Date getPaidtoDate() ;

	public void setPaidtoDate(Date paidtoDate) ;

	@MetaData (size=1)
	public String getConfirmationIdInd() ;

	public void setConfirmationIdInd(String confirmationIdInd) ;

	@MetaData (size=11)
	public String getConfirmationId() ;

	public void setConfirmationId(String confirmationId) ;

	@MetaData (size=1)
	public String getNonStandardInd() ;

	public void setNonStandardInd(String nonStandardInd) ;

	@MetaData (size=10)
	public String getRetAgentID() ;

	public void setRetAgentID(String retAgentID) ;

	@MetaData (size=3)
	public String getRetAgentPro() ;

	public void setRetAgentPro(String retAgentPro) ;

	public String getSearchInd();

	public void setSearchInd(String searchInd);
	
	public List<NatrxModel> getNatrxList();
	
	public void setNatrxList(List<NatrxModel> value);
	
	public Date getOrigProcessDate();

	public void setOrigProcessDate(Date origProcessDate);
}