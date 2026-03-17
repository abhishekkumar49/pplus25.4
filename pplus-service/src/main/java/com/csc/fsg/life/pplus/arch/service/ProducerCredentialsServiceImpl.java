package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AppointmentApptLoaMprLicenseModel;
import com.csc.fsg.life.pplus.arch.bo.ContedMprModel;
import com.csc.fsg.life.pplus.arch.bo.LicenseLicLoaMprModel;
import com.csc.fsg.life.pplus.arch.dao.AppointmentApptLoaMprLicenseDAO;
import com.csc.fsg.life.pplus.arch.dao.AppointmentApptLoaMprLicenseDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.ContedMprDAO;
import com.csc.fsg.life.pplus.arch.dao.ContedMprDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.LicenseLicLoaMprDAO;
import com.csc.fsg.life.pplus.arch.dao.LicenseLicLoaMprDAOImpl;


/* Modifications: ENH1246 */

@Service("producerCredentialsService")
public class ProducerCredentialsServiceImpl extends BusinessService implements
		ProducerCredentialsService {

	public List<ContedMprModel> getContedReport(ContedMprModel model, UserContext context) throws DataAccessException {
		return getContedMprDAO(context).selectListFromContedAprMpr(model);
	}

	public List<LicenseLicLoaMprModel> getLicenseReport(LicenseLicLoaMprModel model, UserContext context) throws DataAccessException {
		return getLicenseLicLoaMprDAO(context).selectListFromLicenseLicLoaAprMpr(model);
	}

	public List<AppointmentApptLoaMprLicenseModel> getAppointmentReport(AppointmentApptLoaMprLicenseModel model, UserContext context) throws DataAccessException {
		return getAppointmentApptLoaMprLicenseDAO(context).selectListFromAppointmentApptLoaAprMprLicense(model);
	}

	private ContedMprDAO getContedMprDAO(UserContext userContext) {
		return (new ContedMprDAOImpl(userContext));
	}

	private LicenseLicLoaMprDAO getLicenseLicLoaMprDAO(
			UserContext userContext) {
		return (new LicenseLicLoaMprDAOImpl(userContext));
	}

	private AppointmentApptLoaMprLicenseDAO getAppointmentApptLoaMprLicenseDAO(
			UserContext userContext) {
		return (new AppointmentApptLoaMprLicenseDAOImpl(userContext));
	}

}
