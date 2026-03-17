package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.AppointmentApptLoaMprLicenseModel;

/* Modifications: ENH1246 */

public interface AppointmentApptLoaMprLicenseDAO {

	public List<AppointmentApptLoaMprLicenseModel> selectListFromAppointmentApptLoaAprMprLicense(
			AppointmentApptLoaMprLicenseModel model) throws DataAccessException;

}
