package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;
import java.util.List;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

/* Modifications: ENH1301 */

public interface CycleCompExAccComLiabilityModel extends UserContextAware {

	@MetaData(size = 3)
	public String getMasterCompanyCode();

	public void setMasterCompanyCode(String masterCompanyCode);

	@MetaData(size = 10, avref = "CYCLEQUALIFIER")
	public String getCycleQualifier();

	public void setCycleQualifier(String cycleQualifier);

	@MetaData(size = 3, avref = "CompanyCode")
	public String getCompanyCD();

	public void setCompanyCD(String companyCD);

	@MetaData(size = 2, avref = "CE_AC_REQUESTTYPE")
	public String getProcessReqType();

	public void setProcessReqType(String processReqType);

	@MetaData(size = 4)
	public Date getProcessDate();

	public void setProcessDate(Date processDate);
	
	public List<CycleCompExAccComLiabilityModel> getLiabilityList() ;

	public void setLiabilityList(List<CycleCompExAccComLiabilityModel> liabilityList) ;
}
