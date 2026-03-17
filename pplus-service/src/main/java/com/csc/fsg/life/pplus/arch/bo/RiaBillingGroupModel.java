package com.csc.fsg.life.pplus.arch.bo;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

/* Modifications: ENH1322 */

/**
 * Data transfer interface that represents data in the RIA_BILLING_GROUP table.
 **/
public interface RiaBillingGroupModel extends UserContextAware {

	public void setCompanyCode(String value);

	@MetaData(size = 3, required = true)
	public String getCompanyCode();

	public void setGroupNum(Integer groupNum);

	@MetaData(required = true)
	public Integer getGroupNum();

	public void setAgentId(String agentId);

	@MetaData(size = 10, required = true)
	public String getAgentId();

	public void setAgentProfile(String agentProfile);

	@MetaData(size = 3, required = true)
	public String getAgentProfile();

	public void setGroupName(String groupName);

	@MetaData(size = 50, required = false)
	public String getGroupName();

	public void setRiaBillingFrequency(String riaBillingFrequency);

	@MetaData(size = 2, required = true, avref = "RIABillingFrequency")
	public String getRiaBillingFrequency();

}
