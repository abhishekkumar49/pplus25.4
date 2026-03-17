package com.csc.fsg.life.rest.pplus.response;

import java.util.List;

import com.csc.fsg.life.rest.pplus.model.County;

/* Modifications: ENH1323 */

public class CountyResponse extends PPlusBaseResponse {

	private List<County> countyList;

	public List<County> getCountyList() {
		return countyList;
	}

	public void setCountyList(List<County> countyList) {
		this.countyList = countyList;
	}
}
