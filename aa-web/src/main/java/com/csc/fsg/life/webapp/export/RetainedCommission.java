package com.csc.fsg.life.webapp.export;

import com.csc.fsg.life.webapp.util.StringUtility;

public class RetainedCommission extends CommonData {

	private String retAgentRole;
	private String retAgentId;
	private String retAgentPro;
	private String retAmount;
	private String retJournalInd;

	public String getRetAgentRole() {
		return StringUtility.getLeftJustifiedString(retAgentRole, 2);
	}

	public void setRetAgentRole(String retAgentRole) {
		this.retAgentRole = retAgentRole;
	}

	public String getRetAgentId() {
		return StringUtility.getRightJustifiedString(retAgentId, 10);
	}

	public void setRetAgentId(String retAgentId) {
		this.retAgentId = retAgentId;
	}

	public String getRetAgentPro() {
		return StringUtility.getRightJustifiedString(retAgentPro, 3);
	}

	public void setRetAgentPro(String retAgentPro) {
		this.retAgentPro = retAgentPro;
	}

	public String getRetAmount(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(retAmount, 9, 2, "0", formatForCSV);
	}

	public void setRetAmount(String retAmount) {
		this.retAmount = retAmount;
	}

	public String getRetJournalInd() {
		return StringUtility.getRightJustifiedString(retJournalInd, 1);
	}

	public void setRetJournalInd(String retJournalInd) {
		this.retJournalInd = retJournalInd;
	}
}
