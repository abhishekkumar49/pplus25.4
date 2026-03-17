package com.csc.fsg.life.pplus.arch.bo;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;
/* Modifications:  ENH1382 */

@Alias("NIPR_LICENSE")
public class NiprLicenseImpl extends BaseBusinessObject
implements NiprLicense{
	
	private String licenseClassCode;
    private String licenseClassDescr;
    private String licenseExcludeInd;
    private String resOrNonResStateInd;
    
    public NiprLicenseImpl()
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
     public NiprLicenseImpl(NiprLicense model){
    	 licenseClassCode = model.getLicenseClassCode();
    	 licenseClassDescr = model.getLicenseClassDescr();
    	 licenseExcludeInd = model.getLicenseExcludeInd();
    	 resOrNonResStateInd = model.getResOrNonResStateInd();
    	
     }
     
	
	public String toString(){
		StringBuffer buf = new StringBuffer();
		
		buf.append("\nlicenseClassCode: ");
        buf.append(licenseClassCode);
        buf.append("\nlicenseClassDescr: ");
        buf.append(licenseClassDescr);
        buf.append("\nlicenseExcludeInd: ");
        buf.append(licenseExcludeInd);
        buf.append("\nresOrNonResStateInd: ");
        buf.append(resOrNonResStateInd);
        
		return buf.toString();
	}
	
	
	public String getLicenseClassCode() {
		return licenseClassCode;
	}
	public void setLicenseClassCode(String licenseClassCode) {
		this.licenseClassCode = licenseClassCode;
	}
	public String getLicenseClassDescr() {
		return licenseClassDescr;
	}
	public void setLicenseClassDescr(String licenseClassDescr) {
		this.licenseClassDescr = licenseClassDescr;
	}
	public String getLicenseExcludeInd() {
		return licenseExcludeInd;
	}
	public void setLicenseExcludeInd(String licenseExcludeInd) {
		this.licenseExcludeInd = licenseExcludeInd;
	}
	public String getResOrNonResStateInd() {
		return resOrNonResStateInd;
	}
	public void setResOrNonResStateInd(String resOrNonResStateInd) {
		this.resOrNonResStateInd = resOrNonResStateInd;
	}
	
	

}
