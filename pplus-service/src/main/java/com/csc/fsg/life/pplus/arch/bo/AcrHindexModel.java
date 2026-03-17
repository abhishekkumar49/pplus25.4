package com.csc.fsg.life.pplus.arch.bo;

/* Modifications: ENH1267*/
import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

public interface AcrHindexModel extends UserContextAware{

	public String getCompanyCode();
	public void setCompanyCode(String companyCode); 
	public String getAgentId(); 
	public void setAgentId(String agentId); 
	public String getAgentProfile(); 
	public void setAgentProfile(String agentProfile); 
	public Date getTerminationDte(); 
	public void setTerminationDte(Date terminationDte); 
	public Date getEffectiveDte(); 
	public void setEffectiveDte(Date effectiveDte); 
	public Integer getHierarchyLevel(); 
	public void setHierarchyLevel(Integer hierarchyLevel); 
	
	@MetaData (avref="ContractTypeCode")
	public String getContractTypeCode(); 
	public void setContractTypeCode(String contractTypeCode); 
	public String getSuperiorAgentId(); 
	public void setSuperiorAgentId(String superiorAgentId); 
	public String getSuperiorAgtPro(); 
	public void setSuperiorAgtPro(String superiorAgtPro); 
	public String getUserArea1();
	public void setUserArea1(String userArea1);
	public void setRecordType(String value);
	public String getRecordType();
	public String getTerminationReason();
	public void setTerminationReason(String terminationReason);
	@MetaData(size=6, avref="advancePlanCode")
	public String getAdvancePlanCode();
	public void setAdvancePlanCode(String advancePlanCode);
}
