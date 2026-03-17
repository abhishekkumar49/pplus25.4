package com.csc.fsg.life.rest.pplus.model;

/* Modifications: ENH1323 */

public class DebtManagementGroupInfo extends ResourceWrapper {

	private String debtMgmtGroupNum;
	private String debtMgmtGroupName;

	public void setDebtMgmtGroupNum(String value) {
		this.debtMgmtGroupNum = value;
	}

	public String getDebtMgmtGroupNum() {
		return this.debtMgmtGroupNum;
	}

	public void setDebtMgmtGroupName(String value) {
		this.debtMgmtGroupName = value;
	}

	public String getDebtMgmtGroupName() {
		return this.debtMgmtGroupName;
	}
}
