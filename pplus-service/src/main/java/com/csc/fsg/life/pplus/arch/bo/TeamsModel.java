package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

/* Modifications: ENH0789 */

public interface TeamsModel extends UserContextAware {

	@MetaData (size=10)
	public String getTeamID();

	public void setTeamID(String teamID);

	@MetaData (size=35)
	public String getTeamName();

	public void setTeamName(String teamName);

	@MetaData (size=3)
	public String getCompanyCode();

	public void setCompanyCode(String companyCode);

	public Date getEffectiveDate();

	public void setEffectiveDate(Date effectiveDate);

	public Date getEndDate();

	public void setEndDate(Date endDate);

}
