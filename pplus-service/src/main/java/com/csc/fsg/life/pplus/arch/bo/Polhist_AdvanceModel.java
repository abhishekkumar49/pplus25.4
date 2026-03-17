package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import com.csc.fsg.life.context.UserContextAware;

public interface Polhist_AdvanceModel extends UserContextAware{

	public String getCompanyCode();
	public void setCompanyCode(String companyCode);
	public String getPolicyNumber();
	public void setPolicyNumber(String policyNumber);
	public Integer getFileCode();
	public void setFileCode(Integer integer);
	public String getGeneratingTrxCode();
	public void setGeneratingTrxCode(String generatingTrxCode);
	public String getBillOptionCode();
	public void setBillOptionCode(String billOptionCode);
	public Double getPremiumBasicsForAdvance();
	public void setPremiumBasicsForAdvance(Double premiumBasicsForAdvance);
	public Double getTotalPolicyAdvance();
	public void setTotalPolicyAdvance(Double totalPolicyAdvance);
	public Double getTotalPolicyRecoupments();
	public void setTotalPolicyRecoupments(Double totalPolicyRecoupments);
	public String getCoverageQualifier();
	public void setCoverageQualifier(String coverageQualifier);
	public Double getTargetBasicForAdvance();
	public void setTargetBasicForAdvance(Double targetBasicForAdvance);
	public Double getMipBasicsForAdvance();
	public void setMipBasicsForAdvance(Double mipBasicsForAdvance);
	public Double getAdvanceBasics();
	public void setAdvanceBasics(Double advanceBasics);
	public String getCvgType();
	public void setCvgType(String cvgType);
	public Date getCvgEffDte();
	public void setCvgEffDte(Date cvgEffDte);
	public Date getCvgAppSignDate();
	public void setCvgAppSignDate(Date cvgAppSignDate);
	public String getCvgPlanCode();
	public void setCvgPlanCode(String cvgPlanCode);
	public String getCvgPiece();
	public void setCvgPiece(String cvgPiece);
	public Date getLastFinActivityDate();
	public void setLastFinActivityDate(Date lastFinActivityDate);
	public Date getProcessDate();
	public void setProcessDate(Date processDate);
	
}
