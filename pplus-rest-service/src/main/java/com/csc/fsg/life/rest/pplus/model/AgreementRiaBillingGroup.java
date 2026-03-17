package com.csc.fsg.life.rest.pplus.model;

/* Modifications: ENH1371*/

public class AgreementRiaBillingGroup extends ResourceWrapper{

	private Integer groupNumber;
	private String groupName;
	private String groupFrequency;

	public Integer getGroupNumber() {
		return groupNumber;
	}
	public void setGroupNumber(Integer groupNumber) {
		this.groupNumber = groupNumber;
	}
	public String getGroupName() {
		return groupName;
	}
	public void setGroupName(String groupName) {
		this.groupName = groupName;
	}
	public String getGroupFrequency() {
		return groupFrequency;
	}
	public void setGroupFrequency(String groupFrequency) {
		this.groupFrequency = groupFrequency;
	}	
} 
