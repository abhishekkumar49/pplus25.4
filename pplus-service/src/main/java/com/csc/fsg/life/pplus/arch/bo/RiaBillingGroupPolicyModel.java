package com.csc.fsg.life.pplus.arch.bo;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

/* Modifications: ENH1322 */

public interface RiaBillingGroupPolicyModel extends UserContextAware {
	
	public void setPolicyInSelectedGroup(boolean policyInSelectedGroup);

	public boolean isPolicyInSelectedGroup();
	
	public void setCompanyCode(String value);

	@MetaData(size = 3, required = true)
	public String getCompanyCode();

	public void setGroupNum(Integer groupNum);

	@MetaData(required = true)
	public Integer getGroupNum();

	public void setPolicyNumber(String value);

	@MetaData(size = 15)
	public String getPolicyNumber();

	public void setPolicyStatus(String value);

	@MetaData(size = 1, required = true, avref = "PolicyStatus")
	public String getPolicyStatus();

	public void setGroupName(String groupName);

	@MetaData(size = 50, required = false)
	public String getGroupName();
	
	public void setRiaBillingFrequency(String riaBillingFrequency);

	@MetaData(size = 2, required = true, avref = "RIABillingFrequency")
	public String getRiaBillingFrequency();

}
