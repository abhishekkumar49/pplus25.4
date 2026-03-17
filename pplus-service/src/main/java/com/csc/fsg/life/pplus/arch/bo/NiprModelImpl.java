package com.csc.fsg.life.pplus.arch.bo;
import java.sql.Timestamp;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/*modification ENH1382*/

@Alias("NIPR_XML_DATA")
public class NiprModelImpl extends BaseBusinessObject
implements NiprModel{
     private String companyCode;
     private String ssn;
     private String npnNumber;
     private String xmlData;
     private Timestamp requestDate;
     
     
     public NiprModelImpl()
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
     public NiprModelImpl(NiprModel model){
    	 companyCode = model.getCompanyCode();
    	 ssn = model.getSsn();
    	 npnNumber = model.getNpnNumber();
    	 xmlData = model.getXmlData();
    	 requestDate = model.getRequestDate();
    	
     }
     
	
	public String toString(){
		StringBuffer buf = new StringBuffer();
		
		buf.append("\ncompanyCode: ");
        buf.append(companyCode);
        buf.append("\nssn: ");
        buf.append(ssn);
        buf.append("\nnpnNumber: ");
        buf.append(npnNumber);
        buf.append("\nxmlData: ");
        buf.append(xmlData);
        buf.append("\nrequestDate: ");
        buf.append(requestDate);
        
		return buf.toString();
	}

	@Override
	public void setCompanyCode(String value) {
		// TODO Auto-generated method stub
		this.companyCode = value;
	}
	@Override
	public String getCompanyCode() {
		// TODO Auto-generated method stub
		return this.companyCode;
	}
	@Override
	public void setSsn(String value) {
		// TODO Auto-generated method stub
		this.ssn = value;
	}
	@Override
	public String getSsn() {
		// TODO Auto-generated method stub
		return this.ssn;
	}
	@Override
	public void setNpnNumber(String value) {
		// TODO Auto-generated method stub
		this.npnNumber = value;
	}
	@Override
	public String getNpnNumber() {
		// TODO Auto-generated method stub
		return this.npnNumber;
	}
	@Override
	public void setXmlData(String value) {
		// TODO Auto-generated method stub
		this.xmlData = value;
	}
	@Override
	public String getXmlData() {
		// TODO Auto-generated method stub
		return this.xmlData;
	}
	@Override
	public void setRequestDate(Timestamp value) {
		// TODO Auto-generated method stub
		this.requestDate = value;
	}
	@Override
	public Timestamp getRequestDate() {
		// TODO Auto-generated method stub
		return this.requestDate;
	}

}