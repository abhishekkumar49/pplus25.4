package com.csc.fsg.life.pplus.arch.bo;

import com.csc.fsg.life.context.UserContextAware;

/* Modifications:  ENH1382 */

public interface NiprLicense extends UserContextAware{

	
	public String getLicenseClassCode() ;
	
	public void setLicenseClassCode(String licenseClassCode) ;
	
	public String getLicenseClassDescr() ;
	
	public void setLicenseClassDescr(String licenseClassDescr) ;
	
	public String getLicenseExcludeInd() ;
	
	public void setLicenseExcludeInd(String licenseExcludeInd) ;
	
	public String getResOrNonResStateInd() ;
	
	public void setResOrNonResStateInd(String resOrNonResStateInd) ;
}
