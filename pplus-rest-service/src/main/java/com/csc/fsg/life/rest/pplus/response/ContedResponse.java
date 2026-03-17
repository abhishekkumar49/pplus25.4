package com.csc.fsg.life.rest.pplus.response;

import java.util.List;

/* Modifications: ENH1323 */

import com.csc.fsg.life.rest.pplus.model.Conted;

public class ContedResponse extends PPlusBaseResponse{

	private List<Conted> contedList;

	public List<Conted> getContedList() {
		return contedList;
	}

	public void setContedList(List<Conted> contedList) {
		this.contedList = contedList;
	}
}
