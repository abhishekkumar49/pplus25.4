package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;
import java.util.Date;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/*Modification: ENH-1322*/
@Alias("ONLINE_MAINTENANCE_HISTORY")
public class OnlineMaintenanceHistoryModelImpl extends BaseBusinessObject implements OnlineMaintenanceHistoryModel {

	private String companyCode;
	private String policyNumber;
	private String agentId;
	private String statCompanyCode;
	private String agentProfile;
	private String hierarchyLevel;
	private String histRecType;
	private String fieldLabel;
	private String originatorCode;
	private Date processedDte;
	private Timestamp timeStamp;
	private String oldData;
	private String newData;

	
	public OnlineMaintenanceHistoryModelImpl() {
		
	}

	public void init(UserContext userContext)throws BusinessObjectException{
		if (isInitialized())
			return;

		setUserContext(userContext);
		// Initialize all fields to their default values from AVM.
	}
	
	public OnlineMaintenanceHistoryModelImpl(OnlineMaintenanceHistoryModel model) {
		companyCode = model.getCompanyCode();
		policyNumber = model.getPolicyNumber();
		agentId = model.getAgentId();
		statCompanyCode = model.getStatCompanyCode();
		agentProfile = model.getAgentProfile();
		hierarchyLevel = model.getHierarchyLevel();
		histRecType = model.getHistRecType();
		fieldLabel = model.getFieldLabel();
		originatorCode = model.getOriginatorCode();
		processedDte = model.getProcessedDte();
		timeStamp = model.getTimeStamp();
		oldData = model.getOldData();
		newData = model.getNewData();
	}

	
	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public String getPolicyNumber() {
		return policyNumber;
	}

	public void setPolicyNumber(String policyNumber) {
		this.policyNumber = policyNumber;
	}

	public String getAgentId() {
		return agentId;
	}

	public void setAgentId(String agentId) {
		this.agentId = agentId;
	}

	public String getStatCompanyCode() {
		return statCompanyCode;
	}

	public void setStatCompanyCode(String statCompanyCode) {
		this.statCompanyCode = statCompanyCode;
	}

	public String getAgentProfile() {
		return agentProfile;
	}

	public void setAgentProfile(String agentProfile) {
		this.agentProfile = agentProfile;
	}

	public String getHierarchyLevel() {
		return hierarchyLevel;
	}

	public void setHierarchyLevel(String hierarchyLevel) {
		this.hierarchyLevel = hierarchyLevel;
	}

	public String getHistRecType() {
		return histRecType;
	}

	public void setHistRecType(String histRecType) {
		this.histRecType = histRecType;
	}

	public String getFieldLabel() {
		return fieldLabel;
	}

	public void setFieldLabel(String fieldLabel) {
		this.fieldLabel = fieldLabel;
	}

	public String getOriginatorCode() {
		return originatorCode;
	}

	public void setOriginatorCode(String originatorCode) {
		this.originatorCode = originatorCode;
	}

	public Date getProcessedDte() {
		return processedDte;
	}

	public void setProcessedDte(Date processedDte) {
		this.processedDte = processedDte;
	}

	public Timestamp getTimeStamp() {
		return timeStamp;
	}

	public void setTimeStamp(Timestamp timeStamp) {
		this.timeStamp = timeStamp;
	}

	public String getOldData() {
		return oldData;
	}

	public void setOldData(String oldData) {
		this.oldData = oldData;
	}

	public String getNewData() {
		return newData;
	}

	public void setNewData(String newData) {
		this.newData = newData;
	}

}
