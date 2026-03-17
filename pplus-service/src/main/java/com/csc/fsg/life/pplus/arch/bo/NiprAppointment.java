package com.csc.fsg.life.pplus.arch.bo;

import com.csc.fsg.life.context.UserContextAware;

/* Modifications:  ENH1382 */
public interface NiprAppointment extends UserContextAware{

	public String getState() ;
	
	public void setState(String state) ;
	
	public String getStatutoryCompanyCode() ;
	
	public void setStatutoryCompanyCode(String statutoryCompanyCode) ;
	
	public String getPplusCompanyCode() ;
	
	public void setPplusCompanyCode(String pplusCompanyCode) ;
	
	public String getStatutoryCompanyName() ;
	
	public void setStatutoryCompanyName(String statutoryCompanyName) ;
	
	public String getAppointmentType() ;
	
	public void setAppointmentType(String appointmentType) ;
	
	public String getApptLoaCode() ;
	
	public void setApptLoaCode(String apptLoaCode) ;
	
	public String getApptLoa() ;
	
	public void setApptLoa(String apptLoa) ;
	
	public String getPplusApptLoa() ;
	
	public void setPplusApptLoa(String pplusApptLoa) ;
}
