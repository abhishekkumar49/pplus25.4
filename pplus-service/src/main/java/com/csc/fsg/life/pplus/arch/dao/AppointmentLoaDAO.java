package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.AppointmentLoaModel;

/* Modifications: ENH1249 */

public interface AppointmentLoaDAO {
	
	public List <AppointmentLoaModel> selectListFromAppointmentLoa(AppointmentLoaModel model)
	throws DataAccessException;
	
	public void insertDataAppointment(AppointmentLoaModel model) ;

	/**
	 *	Query APPTEXT for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromAPPTEXT(AppointmentLoaModel model);
}