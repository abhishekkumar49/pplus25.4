package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

/* Modifications: ENH1301 */

public interface CyclePendPayPurgeModel extends UserContextAware {

	public String getCycleQualifier();

	public void setCycleQualifier(String cycleQualifier);

	public String getMasterCompanyCode();

	public void setMasterCompanyCode(String masterCompanyCode);

	@MetaData(avref= "CompanyCode")
	public String getPendPayCompanyCode();

	public void setPendPayCompanyCode(String pendPayCompanyCode);

	public Date getPurgeDate();

	public void setPurgeDate(Date purgeDate);

}
