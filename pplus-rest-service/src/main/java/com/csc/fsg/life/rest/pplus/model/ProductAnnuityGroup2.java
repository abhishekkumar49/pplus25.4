package com.csc.fsg.life.rest.pplus.model;

/* Modifications: ENH1371*/

public class ProductAnnuityGroup2 {
	
	private String Level;
	private String producerName;
	private String FirstYear;
	
	public String getFirstYear() {
		return FirstYear;
	}
	public void setFirstYear(String firstYear) {
		FirstYear = firstYear;
	}
	public String getRenewal() {
		return Renewal;
	}
	public void setRenewal(String renewal) {
		Renewal = renewal;
	}
	private String Renewal;
	
	public String getLevel() {
		return Level;
	}
	public void setLevel(String level) {
		Level = level;
	}
	public String getProducerName() {
		return producerName;
	}
	public void setProducerName(String producerName) {
		this.producerName = producerName;
	}
		
		
}
