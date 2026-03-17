package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

public interface PolHistPremiumModel extends UserContextAware{

    public String getCompanyCode(); 
	
	public void setCompanyCode(String companyCode); 	
	
    public String getPolicyNumber(); 
	
	public void setPolicyNumber(String policyNumber);
	
    public Integer getFileCode(); 
	
	public void setFileCode(Integer fileCode); 	
	
	public String getTrxCode(); 
	
	public void setTrxCode(String trxCode); 
	
	public Long getReversalFileCode(); 
	
	public void setReversalFileCode(Long reversalFileCode); 
	
    public String getReversalCode(); 
	
	public void setReversalCode(String reversalCode); 
	
	public Double getTrxAmount(); 
	
	public void setTrxAmount(Double trxAmount);	
	
	
	public String getCoverageSequenceNo(); 
	
	public void setCoverageSequenceNo(String coverageSequenceNo); 
	
	public String getAdmnPostNumber(); 
	
	public void setAdmnPostNumber(String admnPostNumber); 
	
	public Date getEffectiveDate(); 
	
	public void setEffectiveDate(Date effectiveDate); 
	
	public Date getProcessDate(); 
	
	public void setProcessDate(Date processDate);
				
	public String getFundNumber(); 
	
	public void setFundNumber(String fundNumber); 
	
	public String getInsuredLastName(); 
	
	public void setInsuredLastName(String insuredLastName); 
	
	public String getTen35Indicator(); 
	
	public void setTen35Indicator(String ten35Indicator);	
	
    public Double getBasisAmount(); 
	
	public void setBasisAmount(Double basisAmount); 
	
	public String getContraPremiumInd(); 
	
	public void setContraPremiumInd(String contraPremiumInd); 	
	
		
	
}
