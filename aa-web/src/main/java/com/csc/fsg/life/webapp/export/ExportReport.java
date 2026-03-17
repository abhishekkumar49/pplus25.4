package com.csc.fsg.life.webapp.export;

import com.csc.fsg.life.webapp.util.StringUtility;

public class ExportReport {

	private String trxName;
	private int totalTrxs;
	private String totalDollars;
	private String totalReveralDollars;

	public String getTrxName() {
		return trxName;
	}

	public void setTrxName(String trxName) {
		this.trxName = trxName;
	}

	public int getTotalTrxs() {
		return totalTrxs;
	}

	public void setTotalTrxs(int totalTrxs) {
		this.totalTrxs = totalTrxs;
	}

	public String getTotalDollars() {
		return "$" + StringUtility.decimalFormatter(totalDollars, 9, 2);
	}

	public void setTotalDollars(String totalDollars) {
		this.totalDollars = totalDollars;
	}

	public String getTotalReveralDollars() {
		return "$" + StringUtility.decimalFormatter(totalReveralDollars, 9, 2);
	}

	public void setTotalReveralDollars(String totalReveralDollars) {
		this.totalReveralDollars = totalReveralDollars;
	}
}
