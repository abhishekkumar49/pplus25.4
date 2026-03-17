package com.csc.fsg.life.pplus.arch.bo;
import java.sql.Timestamp;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

/*modification ENH1382*/

public interface NiprModel 
extends UserContextAware{
public void setCompanyCode(String value);
	
	@MetaData (size=3)	
	public String getCompanyCode();
	
	public void setSsn(String value);
	
	@MetaData (size=10)	
	public String getSsn();
	
	public void setNpnNumber(String value);
	
	@MetaData (size=9)	
	public String getNpnNumber();
	
    public void setXmlData(String value);
		
	public String getXmlData();
		
		
    public void setRequestDate(Timestamp value);
    
    @MetaData (size=26)
	public Timestamp getRequestDate();

}
