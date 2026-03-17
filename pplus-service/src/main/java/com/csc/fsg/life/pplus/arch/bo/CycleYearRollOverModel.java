package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;
import java.util.List;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

/* Modifications: ENH1301 */

public interface CycleYearRollOverModel extends UserContextAware{

	public String getCycleQualifier() ;
		
	public void setCycleQualifier(String cycleQualifier) ;
		
	public String getMasterCompanyCode() ;
		
	public void setMasterCompanyCode(String masterCompanyCode) ;
		
	@MetaData(avref= "CompanyCode")
	public String getCompanyCode() ;
		
	public void setCompanyCode(String companyCd) ;
		
	public Date getRolloverDate() ;
		
	public void setRolloverDate(Date rolloverDate) ;
	
	public List<CycleYearRollOverModel> getRollOverList();
	
	public void setRollOverList(List<CycleYearRollOverModel> value);
}
	
