package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

/* Modifications: ENH1322 */

public interface AdvisorBillingAbility extends UserContextAware {
	
	public void setCompanyCode(String value);
	
	@MetaData (size=3)	
	public String getCompanyCode();

	public String getAgentId();

	public void setAgentId(String agentId);

	public String getAgentProfile();

	public void setAgentProfile(String agentProfile);

	public Date getEffectiveDte();

	public void setEffectiveDte(Date effectiveDte);

	public Integer getHierarchyLevel();

	public void setHierarchyLevel(Integer hierarchyLevel);

	public String getSuperiorAgentId();

	public void setSuperiorAgentId(String superiorAgentId);

	public String getSuperiorAgtPro();

	public void setSuperiorAgtPro(String superiorAgtPro);

	public void setBillingPermission(String value);

	@MetaData(size = 1, required = false)
	public String getBillingPermission();
	
	public boolean isDisabledBillingAbility();

	public void setDisabledBillingAbility(boolean disabledBillingAbility);
	
	@MetaData (avref="ContractTypeCode")
	public String getContractTypeCode(); 
	
	public void setContractTypeCode(String contractTypeCode); 
	
	public boolean isBillingAbility();

	public void setBillingAbility(boolean billingAbility);
}
