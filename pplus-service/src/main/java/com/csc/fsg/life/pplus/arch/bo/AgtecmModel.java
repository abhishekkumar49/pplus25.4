package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

/* Modifications: ENH1319 */

public interface AgtecmModel extends UserContextAware{

	@MetaData (size=3)
	public String getCompanyCode();
		
	public void setCompanyCode(String companyCode) ;
	
	@MetaData (size=10)	
	public String getAgentId();
	
	public void setAgentId(String agentId) ;

	@MetaData (size=6)	
	public Date getStartDate() ;
	
	public void setStartDate(Date startDate);
	
	@MetaData (size=30)
	public String getClearingHouseName();
		
	public void setClearingHouseName(String clearingHouseName);

	@MetaData (size=30)
	public String getTradePartnerIdNumber();
	
	public void setTradePartnerIdNumber(String tradePartnerIdNumber);
	
	@MetaData (size=20)
	public Date getEndDate() ;
	
	public void setEndDate(Date endDate) ;
	
	public Date getCurrentdate();

	public void setCurrentdate(Date currentdate);
}
