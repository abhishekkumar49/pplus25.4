package com.csc.fsg.life.rest.pplus.response;

import java.util.List;

import com.csc.fsg.life.rest.pplus.model.ApptLoa;

/* Modifications: ENH1323 */

public class AppointmentLoaResponse extends PPlusBaseResponse {
	
	private List<ApptLoa> apptLoaList;

	public List<ApptLoa> getApptLoaList() {
		return apptLoaList;
	}

	public void setApptLoaList(List<ApptLoa> apptLoaList) {
		this.apptLoaList = apptLoaList;
	}

}
