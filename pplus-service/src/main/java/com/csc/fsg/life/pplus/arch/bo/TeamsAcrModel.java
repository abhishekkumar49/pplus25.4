package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;
import com.csc.fsg.life.biz.meta.MetaData;

/* Modifications: ENH0789 */

public interface TeamsAcrModel {

	@MetaData (size=3)	
	public String getCompanyCode();

	public void setCompanyCode(String companyCode);
	
	@MetaData (size=10)
	public String getTeamID();

	public void setTeamID(String teamID);

	public Date getTermDate();

	public void setTermDate(Date value);

	public void setAgentId(String value);
	
	@MetaData (size=10)	
	public String getAgentId();
	
	public void setAgentProfile(String value);
	
	@MetaData (size=3)	
	public String getAgentProfile();
	
	public void setEffectiveDte(Date value);
	
	public Date getEffectiveDte();
	
	public void setCommPctSplit1st(Double value);
	
	@MetaData (size=5, scale=2)	
	public Double getCommPctSplit1st();
	
	public void setCommPctSplitRnl(Double value);
	
	@MetaData (size=5, scale=2)
	public Double getCommPctSplitRnl();
	
	public void setProdPctSplit1st(Double value);
	
	@MetaData (size=5, scale=2)	
	public Double getProdPctSplit1st();
	
	public void setProdPctSplitRnl(Double value);
	
	@MetaData (size=5, scale=2)	
	public Double getProdPctSplitRnl();
	
	public void setLastChgOperator(String value);
	
	@MetaData (size=8)	
	public String getLastChgOperator();
	
	public void setLastChangeDte(Date value);
	

	public Date getLastChangeDte();
	
}
