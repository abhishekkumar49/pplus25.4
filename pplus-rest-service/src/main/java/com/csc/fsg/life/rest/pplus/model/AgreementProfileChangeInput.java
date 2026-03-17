package com.csc.fsg.life.rest.pplus.model;

/* Modifications: ENH1405 */

public class AgreementProfileChangeInput {

	private String oldAgentProfile;
	private String newAgentProfile;

	public String getOldAgentProfile() {
		return oldAgentProfile;
	}

	public void setOldAgentProfile(String oldAgentProfile) {
		this.oldAgentProfile = oldAgentProfile;
	}

	public String getNewAgentProfile() {
		return newAgentProfile;
	}

	public void setNewAgentProfile(String newAgentProfile) {
		this.newAgentProfile = newAgentProfile;
	}

}
