package com.csc.fsg.life.pplus.arch.bo;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/* Modifications: ENH1322 */

@Alias("RIA_BILLING_GROUP")
public class RiaBillingGroupModelImpl extends BaseBusinessObject implements RiaBillingGroupModel {

	private String companyCode;
	private Integer groupNum;
	private String agentId;
	private String agentProfile;
	private String groupName;
	private String riaBillingFrequency;

	/**
	 * Creates a new RiaBillingGroupModelImpl object.
	 **/
	public RiaBillingGroupModelImpl() {
	}

	/**
	 * Creates this object and initializes all fields and sub-objects with default
	 * values. In addition, initializes the user context.
	 * 
	 * @param userContext the user context.
	 * @throws BusinessObjectException If there is an initialization problem.
	 **/
	public void init(UserContext userContext) throws BusinessObjectException {
		if (isInitialized())
			return;

		setUserContext(userContext);
		// Initialize all fields to their default values from AVM.
	}

	/**
	 * Creates a new RiaBillingGroupModelImpl object as a clone of the specified
	 * model.
	 * 
	 * @param model the model object to copy.
	 **/
	public RiaBillingGroupModelImpl(RiaBillingGroupModel model) {
		companyCode = model.getCompanyCode();
		groupNum = model.getGroupNum();
		agentId = model.getAgentId();
		agentProfile = model.getAgentProfile();
		groupName = model.getGroupName();
		riaBillingFrequency = model.getRiaBillingFrequency();

	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public Integer getGroupNum() {
		return groupNum;
	}

	public void setGroupNum(Integer groupNum) {
		this.groupNum = groupNum;
	}

	public String getAgentId() {
		return agentId;
	}

	public void setAgentId(String agentId) {
		this.agentId = agentId;
	}

	public String getAgentProfile() {
		return agentProfile;
	}

	public void setAgentProfile(String agentProfile) {
		this.agentProfile = agentProfile;
	}

	public String getGroupName() {
		return groupName;
	}

	public void setGroupName(String groupName) {
		this.groupName = groupName;
	}

	public String getRiaBillingFrequency() {
		if (riaBillingFrequency != null && riaBillingFrequency.length() == 1)
			riaBillingFrequency = "0" + riaBillingFrequency;
		return riaBillingFrequency;
	}

	public void setRiaBillingFrequency(String riaBillingFrequency) {
		this.riaBillingFrequency = riaBillingFrequency;
	}

}
