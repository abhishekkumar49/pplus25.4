package com.csc.fsg.life.pplus.arch.bo;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/*modification ENH1382*/

@Alias("NIPR_LOA")
public class NiprLoaImpl extends BaseBusinessObject
implements NiprLoa{
	
	private String licLoaCode;
    private String niprLicLoa;
    private String pplusLicLoa;
    
    public NiprLoaImpl()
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
     public NiprLoaImpl(NiprLoa model){
    	 licLoaCode = model.getLicLoaCode();
    	 niprLicLoa = model.getNiprLicLoa();
    	 pplusLicLoa = model.getPplusLicLoa();
    	
     }
     
	public String toString(){
		StringBuffer buf = new StringBuffer();
		
		buf.append("\nlicLoaCode: ");
        buf.append(licLoaCode);
        buf.append("\nniprLicLoa: ");
        buf.append(niprLicLoa);
        buf.append("\npplusLicLoa: ");
        buf.append(pplusLicLoa);
        
		return buf.toString();
	}
	public String getLicLoaCode() {
		return licLoaCode;
	}
	public void setLicLoaCode(String licLoaCode) {
		this.licLoaCode = licLoaCode;
	}
	public String getNiprLicLoa() {
		return niprLicLoa;
	}
	public void setNiprLicLoa(String niprLicLoa) {
		this.niprLicLoa = niprLicLoa;
	}
	public String getPplusLicLoa() {
		return pplusLicLoa;
	}
	public void setPplusLicLoa(String pplusLicLoa) {
		this.pplusLicLoa = pplusLicLoa;
	}
	
	

}
