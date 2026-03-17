package com.csc.fsg.life.pplus.arch.bo;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/* Modifications: ENH1322 */

@Alias("RIA_BILLING_GROUP_POLICY")
public class RiaBillingGroupPolicyModelImpl extends BaseBusinessObject implements RiaBillingGroupPolicyModel {

	private String companyCode;
	private Integer groupNum;
	private String policyNumber;
	private String policyStatus;
	private String groupName;
	private boolean policyInSelectedGroup;
	private String riaBillingFrequency;
	
	/**
	 * Creates a new RiaBillingGroupPolicyModelImpl object.
	 **/
	public RiaBillingGroupPolicyModelImpl() {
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
	 * Creates a new RiaBillingGroupPolicyModelImpl object as a clone of the
	 * specified model.
	 * 
	 * @param model the model object to copy.
	 **/
	public RiaBillingGroupPolicyModelImpl(RiaBillingGroupPolicyModel model) {
		companyCode = model.getCompanyCode();
		groupNum = model.getGroupNum();
		policyNumber = model.getPolicyNumber();
		policyStatus = model.getPolicyStatus();
		groupName = model.getGroupName();
		policyInSelectedGroup = model.isPolicyInSelectedGroup();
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

	public String getPolicyNumber() {
		return policyNumber;
	}

	public void setPolicyNumber(String policyNumber) {
		this.policyNumber = policyNumber;
	}

	public String getPolicyStatus() {
		return policyStatus;
	}

	public void setPolicyStatus(String policyStatus) {
		this.policyStatus = policyStatus;
	}

	public String getGroupName() {
		return groupName;
	}

	public void setGroupName(String groupName) {
		this.groupName = groupName;
	}
	
	public boolean isPolicyInSelectedGroup() {
		return policyInSelectedGroup;
	}

	public void setPolicyInSelectedGroup(boolean policyInSelectedGroup) {
		this.policyInSelectedGroup = policyInSelectedGroup;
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
