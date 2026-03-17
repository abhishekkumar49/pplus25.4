package com.csc.fsg.life.webapp.export;

import com.csc.fsg.life.webapp.util.StringUtility;

public class PolicyDeleteAndKeyChange extends PolicyAdd {

	private String oldPolicyNumber;
	private String newPpolicyNumber;

	public String getOldPolicyNumber() {
		return StringUtility.getRightJustifiedString(oldPolicyNumber, 15);
	}

	public void setOldPolicyNumber(String oldPolicyNumber) {
		this.oldPolicyNumber = oldPolicyNumber;
	}

	public String getNewPolicyNumber() {
		return StringUtility.getRightJustifiedString(newPpolicyNumber, 15);
	}

	public void setNewPolicyNumber(String newPpolicyNumber) {
		this.newPpolicyNumber = newPpolicyNumber;
	}

}
