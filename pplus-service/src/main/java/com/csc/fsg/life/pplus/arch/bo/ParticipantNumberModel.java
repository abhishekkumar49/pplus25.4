package com.csc.fsg.life.pplus.arch.bo;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

/* Modifications: ENH1319 */

public interface ParticipantNumberModel extends UserContextAware {
	
	@MetaData (size=3, avref="StatCompanyCode")
	public String getStatCompanycode();

	public void setStatCompanycode(String statCompanycode);
	
	@MetaData (size=10, required=false, avref="CompExtractType")
	public String getExtractType();

	public void setExtractType(String extractType);
	
	@MetaData (size=10)
	public String getPartNumber();

	public void setPartNumber(String partNo);
	
	@MetaData (size=3)
	public String getCompanyCode();

	public void setCompanyCode(String companyCode);
}
