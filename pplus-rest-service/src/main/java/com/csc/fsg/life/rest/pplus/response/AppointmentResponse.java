package com.csc.fsg.life.rest.pplus.response;

import java.util.List;

import com.csc.fsg.life.rest.pplus.model.Appointment;

/* Modifications: ENH1323 */

public class AppointmentResponse extends PPlusBaseResponse {

	private List<Appointment> appointments;

	public List<Appointment> getAppointments() {
		return appointments;
	}

	public void setAppointments(List<Appointment> appointments) {
		this.appointments = appointments;
	}

}
