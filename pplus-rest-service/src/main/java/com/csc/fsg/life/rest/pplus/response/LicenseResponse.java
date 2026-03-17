package com.csc.fsg.life.rest.pplus.response;

import java.util.List;
import java.util.Map;

import com.csc.fsg.life.rest.pplus.model.License;


/* Modifications: ENH1323 */

public class LicenseResponse extends PPlusBaseResponse {

	private List<License> licenseList;
	private Map<String, String> loaList;

	public List<License> getLicenseList() {
		return licenseList;
	}

	public void setLicenseList(List<License> licenseList) {
		this.licenseList = licenseList;
	}

	public Map<String, String> getLoaList() {
		return loaList;
	}

	public void setLoaList(Map<String, String> loaList) {
		this.loaList = loaList;
	}
}
