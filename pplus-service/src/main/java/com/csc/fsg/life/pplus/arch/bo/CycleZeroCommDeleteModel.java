package com.csc.fsg.life.pplus.arch.bo;

import java.util.List;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

/* Modifications: ENH1301 */

public interface CycleZeroCommDeleteModel extends UserContextAware{

	@MetaData(size = 3)
	public String getMasterCompanyCode() ;


	public void setMasterCompanyCode(String masterCompanyCode) ;

	@MetaData(size = 10)
	public String getCycleQualifier() ;


	public void setCycleQualifier(String cycleQualifier) ;

	
	@MetaData(size = 3)
	public String getZeroCommCompanyCode() ;


	public void setZeroCommCompanyCode(String zeroCommCompanyCode) ;
	
	
}
