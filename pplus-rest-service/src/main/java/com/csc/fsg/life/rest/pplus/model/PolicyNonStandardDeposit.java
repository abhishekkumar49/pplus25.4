package com.csc.fsg.life.rest.pplus.model;

/* Modifications: ENH1359 */

public class PolicyNonStandardDeposit {

	private Double standardDeposit;
	private Double specialClassDeposit;
	private Double flatExtraDeposit;
	private Double ratingDeposit;
	private String specialClassCode;
	private String flatExtraCode;
	private String ratingCode;
	
	public Double getStandardDeposit() {
		return standardDeposit;
	}
	
	public void setStandardDeposit(Double standardDeposit) {
		this.standardDeposit = standardDeposit;
	}

	public Double getSpecialClassDeposit() {
		return specialClassDeposit;
	}
	
	public void setSpecialClassDeposit(Double specialClassDeposit) {
		this.specialClassDeposit = specialClassDeposit;
	}
	
	public Double getFlatExtraDeposit() {
		return flatExtraDeposit;
	}
	
	public void setFlatExtraDeposit(Double flatExtraDeposit) {
		this.flatExtraDeposit = flatExtraDeposit;
	}
	
	public Double getRatingDeposit() {
		return ratingDeposit;
	}
	
	public void setRatingDeposit(Double ratingDeposit) {
		this.ratingDeposit = ratingDeposit;
	}
	
	public String getSpecialClassCode() {
		return specialClassCode;
	}
	
	public void setSpecialClassCode(String specialClassCode) {
		this.specialClassCode = specialClassCode;
	}
	
	public String getFlatExtraCode() {
		return flatExtraCode;
	}
	
	public void setFlatExtraCode(String flatExtraCode) {
		this.flatExtraCode = flatExtraCode;
	}
	
	public String getRatingCode() {
		return ratingCode;
	}
	
	public void setRatingCode(String ratingCode) {
		this.ratingCode = ratingCode;
	}
}
