package com.csc.fsg.life.rest.pplus.model;

/* Modifications: ENH1323 */

public class FinraDeleteInput {

	protected String stateCode;
	protected String seriesCode;
	protected String terminationDate;
	
	public String getStateCode() {
		return stateCode;
	}

	public void setStateCode(String stateCode) {
		this.stateCode = stateCode;
	}
	
	public String getSeriesCode() {
		return seriesCode;
	}

	public void setSeriesCode(String seriesCode) {
		this.seriesCode = seriesCode;
	}
	
	public String getTerminationDate() {
		return terminationDate;
	}

	public void setTerminationDate(String terminationDate) {
		this.terminationDate = terminationDate;
	}
}
