package com.csc.fsg.life.pplus.arch.bo;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/*modification ENH1382*/

@Alias("NIPR_APPT")
public class NiprAppointmentImpl extends BaseBusinessObject
implements NiprAppointment{
	
	private String state;
    private String statutoryCompanyCode;
    private String pplusCompanyCode;
    private String statutoryCompanyName;
    private String appointmentType;
    private String apptLoaCode;
    private String apptLoa;
    private String pplusApptLoa;
	

    public NiprAppointmentImpl()
 	{
 	}
     public void init(UserContext userContext) 
    	        throws BusinessObjectException
    	    {
    	        if (isInitialized())
    	        	return;
    	        	
    	        setUserContext(userContext);

    			// Initialize all fields to their default values from AVM.
    		}
     public NiprAppointmentImpl(NiprAppointment model){
    	 state = model.getState();
    	 statutoryCompanyCode = model.getStatutoryCompanyCode();
    	 pplusCompanyCode = model.getPplusCompanyCode();
    	 statutoryCompanyName = model.getStatutoryCompanyName();
    	 appointmentType = model.getAppointmentType();
    	 apptLoaCode = model.getApptLoaCode();
    	 apptLoa = model.getApptLoa();
    	 pplusApptLoa = model.getPplusApptLoa();
    	
     }
     
	public String toString(){
		StringBuffer buf = new StringBuffer();
		
		buf.append("\nstate: ");
        buf.append(state);
        buf.append("\nstatutoryCompanyCode: ");
        buf.append(statutoryCompanyCode);
        buf.append("\npplusCompanyCode: ");
        buf.append(pplusCompanyCode);
        buf.append("\nstatutoryCompanyName: ");
        buf.append(statutoryCompanyName);
        buf.append("\nappointmentType: ");
        buf.append(appointmentType);
        buf.append("\napptLoaCode: ");
        buf.append(apptLoaCode);
        buf.append("\napptLoa: ");
        buf.append(apptLoa);
        buf.append("\npplusApptLoa: ");
        buf.append(pplusApptLoa);
        
		return buf.toString();
	}
	
	
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	public String getStatutoryCompanyCode() {
		return statutoryCompanyCode;
	}
	public void setStatutoryCompanyCode(String statutoryCompanyCode) {
		this.statutoryCompanyCode = statutoryCompanyCode;
	}
	public String getPplusCompanyCode() {
		return pplusCompanyCode;
	}
	public void setPplusCompanyCode(String pplusCompanyCode) {
		this.pplusCompanyCode = pplusCompanyCode;
	}
	public String getStatutoryCompanyName() {
		return statutoryCompanyName;
	}
	public void setStatutoryCompanyName(String statutoryCompanyName) {
		this.statutoryCompanyName = statutoryCompanyName;
	}
	public String getAppointmentType() {
		return appointmentType;
	}
	public void setAppointmentType(String appointmentType) {
		this.appointmentType = appointmentType;
	}
	public String getApptLoaCode() {
		return apptLoaCode;
	}
	public void setApptLoaCode(String apptLoaCode) {
		this.apptLoaCode = apptLoaCode;
	}
	public String getApptLoa() {
		return apptLoa;
	}
	public void setApptLoa(String apptLoa) {
		this.apptLoa = apptLoa;
	}
	public String getPplusApptLoa() {
		return pplusApptLoa;
	}
	public void setPplusApptLoa(String pplusApptLoa) {
		this.pplusApptLoa = pplusApptLoa;
	}
	
	
	
	
}
