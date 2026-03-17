package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;
import java.util.Date;

import com.csc.fsg.life.context.UserContextAware;

/*Modifications: ENH-1322*/
public interface OnlineMaintenanceHistoryModel extends UserContextAware{

	public String getCompanyCode() ;

	public void setCompanyCode(String companyCode) ;

	public String getPolicyNumber() ;

	public void setPolicyNumber(String policyNumber) ;

	public String getAgentId() ;

	public void setAgentId(String agentId) ;

	public String getStatCompanyCode() ;

	public void setStatCompanyCode(String statCompanyCode) ;

	public String getAgentProfile() ;

	public void setAgentProfile(String agentProfile) ;

	public String getHierarchyLevel() ;

	public void setHierarchyLevel(String hierarchyLevel) ;

	public String getHistRecType() ;

	public void setHistRecType(String histRecType) ;

	public String getFieldLabel() ;

	public void setFieldLabel(String fieldLabel) ;

	public String getOriginatorCode() ;

	public void setOriginatorCode(String originatorCode) ;

	public Date getProcessedDte() ;

	public void setProcessedDte(Date date) ;

	public Timestamp getTimeStamp() ;

	public void setTimeStamp(Timestamp timestamp) ;

	public String getOldData() ;

	public void setOldData(String oldData) ;

	public String getNewData() ;

	public void setNewData(String newData) ;
}
