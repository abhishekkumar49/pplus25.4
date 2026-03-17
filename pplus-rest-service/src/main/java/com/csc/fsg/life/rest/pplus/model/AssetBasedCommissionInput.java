package com.csc.fsg.life.rest.pplus.model;

import com.csc.fsg.life.biz.meta.MetaData;

/* Modifications : ENH1359 */

public class AssetBasedCommissionInput {
	
	private String abcQualifier;
	private String numberOfMonths;
	private String numberOfYears;
	
	public String getAbcQualifier() {
		return abcQualifier;
	}

	public void setAbcQualifier(String abcQualifier) {
		this.abcQualifier = abcQualifier;
	}
	
	@MetaData (avref="Number1Through99")
	public String getNumberOfMonths() {
		return numberOfMonths;
	}

	public void setNumberOfMonths(String numberOfMonths) {
		this.numberOfMonths = numberOfMonths;
	}
	
	@MetaData (avref="Number1Through99")
	public String getNumberOfYears() {
		return numberOfYears;
	}

	public void setNumberOfYears(String numberOfYears) {
		this.numberOfYears = numberOfYears;
	}

}
