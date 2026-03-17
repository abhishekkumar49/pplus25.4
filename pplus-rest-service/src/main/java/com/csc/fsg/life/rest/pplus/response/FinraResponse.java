package com.csc.fsg.life.rest.pplus.response;

import java.util.List;

import com.csc.fsg.life.rest.pplus.model.Finra;

/* Modifications: ENH1323 */

public class FinraResponse extends PPlusBaseResponse{

	private List<Finra> finraList;

	public List<Finra> getFinraList() {
		return finraList;
	}

	public void setFinraList(List<Finra> finraList) {
		this.finraList = finraList;
	}
}
