package com.csc.fsg.life.pplus.arch.bo;

import com.csc.fsg.life.context.UserContextAware;

/* Modifications:  ENH1382 */
public interface NiprLoa extends UserContextAware{

	
	public String getLicLoaCode() ;
		
	public void setLicLoaCode(String licLoaCode) ;
		
	public String getNiprLicLoa() ;
		
	public void setNiprLicLoa(String niprLicLoa) ;
		
	public String getPplusLicLoa() ;
		
	public void setPplusLicLoa(String pplusLicLoa) ;
		
}
