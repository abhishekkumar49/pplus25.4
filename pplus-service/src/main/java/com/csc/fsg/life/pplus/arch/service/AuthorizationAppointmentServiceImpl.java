package com.csc.fsg.life.pplus.arch.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessServiceException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AcrModel;
import com.csc.fsg.life.pplus.arch.bo.AppointmentLoaModel;
import com.csc.fsg.life.pplus.arch.bo.ApptModel;
import com.csc.fsg.life.pplus.arch.bo.ApptModelImpl;
import com.csc.fsg.life.pplus.arch.bo.ApptloaModel;
import com.csc.fsg.life.pplus.arch.bo.ApptloaModelImpl;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.CompModel;
import com.csc.fsg.life.pplus.arch.bo.LicenseModel;
import com.csc.fsg.life.pplus.arch.bo.LicenseModelImpl;
import com.csc.fsg.life.pplus.arch.bo.LicloaModel;
import com.csc.fsg.life.pplus.arch.bo.NiprAppointment;
import com.csc.fsg.life.pplus.arch.bo.NiprLoa;
import com.csc.fsg.life.pplus.arch.bo.NiprModel;
import com.csc.fsg.life.pplus.arch.bo.TobdoModel;
import com.csc.fsg.life.pplus.arch.dao.AppointmentLoaDAO;
import com.csc.fsg.life.pplus.arch.dao.AppointmentLoaDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.ApptDAO;
import com.csc.fsg.life.pplus.arch.dao.ApptDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.ApptloaDAO;
import com.csc.fsg.life.pplus.arch.dao.ApptloaDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.LicenseDAO;
import com.csc.fsg.life.pplus.arch.dao.LicenseDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.LicloaDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.NiprDAO;
import com.csc.fsg.life.pplus.arch.dao.NiprDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.TobdoDAOImpl;
import com.csc.fsg.life.pplus.producer.bo.AppointmentRecord;
import com.csc.fsg.life.pplus.producer.bo.ProducerAppointmentLoaSegment;

/**
 * Modification ENH905B, ENH1249, T0202, ENH1312 ,ENH1382
 */

@Service("authorizationAppointmentService")
public class AuthorizationAppointmentServiceImpl extends MasterProducerService
		implements AuthorizationAppointmentService {
	
	public AuthorizationAppointmentServiceImpl() {
		eventId = "E0506";
	}

	// Inquires a list of records from Apptloa Table
	public List<ApptloaModel> getAppointmentIndex(ApptloaModel model,
			UserContext context) throws DataAccessException {
		return getApptloaDAO(context).selectListFromAPPTLOA(model);
	}

	private ApptloaDAO getApptloaDAO(UserContext userContext) {
		return (new ApptloaDAOImpl(userContext));
	}

	//inquires a list of record from appt table
	
	public List<ApptModel> getAppointmentList(ApptModel model,
			UserContext context) throws DataAccessException {
		return getApptDAO(context).selectListFromAPPT(model);
	}

	private ApptDAO getApptDAO(UserContext userContext) {
		return (new ApptDAOImpl(userContext));
	}

	// Inquires a unique record from ApptLoa Table
	public ApptloaModel getApptloaDetails(ApptloaModel model,
			UserContext context) throws BusinessException {
		ApptloaModel result = new ApptloaModelImpl();

		try {
			ApptloaDAOImpl dao = new ApptloaDAOImpl(context);
			result = dao.selectByPrimaryKey(model);

		} catch (DataAccessException e) {
			throw new BusinessServiceException(e.getMostSpecificCause()
					.getMessage());
		}

		/*
		 * if (result == null) result = new ApptloaModelImpl();
		 */

		return result;
	}

	public List<TobdoModel> getTobdoDetails(TobdoModel model, UserContext context)
			throws BusinessException {
		List<TobdoModel> result = new ArrayList<TobdoModel>();

		try {
			TobdoDAOImpl dao = new TobdoDAOImpl(context);
			result = dao.selectListFromTOBDO(model);
		} catch (DataAccessException e) {
			throw new BusinessServiceException(e.getMostSpecificCause()
					.getMessage());
		}

		if (result == null)
			result = new ArrayList<TobdoModel>();

		return result;
	}

	// Inquires a unique record from Appt Table
	public ApptModel getApptDetails(ApptModel model, UserContext context)
			throws BusinessException {
		ApptModel result = new ApptModelImpl();

		try {
			ApptDAOImpl dao = new ApptDAOImpl(context);
			result = dao.selectByPrimaryKey(model);
		} catch (DataAccessException e) {
			throw new BusinessServiceException(e.getMostSpecificCause()
					.getMessage());
		}

		/*
		 * if (result == null) result = new ApptModelImpl();
		 */

		return result;
	}
	
	public ApptModel getApptDetails1(ApptModel model, UserContext context)
			throws BusinessException {
		ApptModel result = new ApptModelImpl();

		try {
			ApptDAOImpl dao = new ApptDAOImpl(context);
			result = dao.selectByPrimaryKeyWithCorp(model);
		} catch (DataAccessException e) {
			throw new BusinessServiceException(e.getMostSpecificCause()
					.getMessage());
		}

		/*
		 * if (result == null) result = new ApptModelImpl();
		 */

		return result;
	}

	// Inquires a unige record fronm license table
	public LicenseModel getPrimaryLicense(LicenseModel model,
			UserContext context) throws BusinessException {
		LicenseModel result = new LicenseModelImpl();

		try {
			LicenseDAOImpl dao = new LicenseDAOImpl(context);
			result = dao.selectByPrimaryKey(model);
		} catch (DataAccessException e) {
			throw new BusinessServiceException(e.getMostSpecificCause()
					.getMessage());
		}

		if (result == null)
			result = new LicenseModelImpl();

		return result;
	}
	
	 //inquire AppointmentLOA
    public List<AppointmentLoaModel> selectListFromAppointmentLoa(AppointmentLoaModel model, UserContext context)
	throws DataAccessException
	{
    	return getAppointmentLoaDAO(context).selectListFromAppointmentLoa(model);
	}
    
    private AppointmentLoaDAO getAppointmentLoaDAO(UserContext userContext) {
		return (new AppointmentLoaDAOImpl(userContext));
	}

	// Fetches Appt Loa DropDown
	public List<LicloaModel> getApptLoaList(LicloaModel model,
			UserContext context) throws DataAccessException {
		List<LicloaModel> result = null;

		try {
			LicloaDAOImpl dao = new LicloaDAOImpl(context);
			result = dao.selectListFromLICLOA(model);

		} catch (DataAccessException e) {
			try {
				throw new BusinessServiceException(e.getMostSpecificCause()
						.getMessage());
			} catch (BusinessServiceException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		}

		if (result == null)
			result = new ArrayList<LicloaModel>();

		return result;
	}

	// Add Appointment
	public void addAppointments(ServiceParam param,
			AppointmentRecord appointmentAuthorizationRecord,List<ProducerAppointmentLoaSegment> appointmentLoaList)
			throws BusinessException, ServiceManagerException {
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this,
				ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("AuthorizationAppointmentService.add");
		smi.addInputObject(appointmentAuthorizationRecord);
		for(int i=0;i<appointmentLoaList.size();i++){
			smi.addInputObject(appointmentLoaList.get(i));
		}
		

		// invoke the event using Service Manager
		invoke(param, smi);
	}

	// Add Loa
	public void addLoas(ServiceParam param,
			ProducerAppointmentLoaSegment appointmentLOARecord)
			throws BusinessException, ServiceManagerException {
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this,
				ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("AuthorizationAppointmentService.add");
		smi.addInputObject(appointmentLOARecord);

		// invoke the event using Service Manager
		invoke(param, smi);
	}

	// Delete Appointment
	public void deleteAppointments(ServiceParam param,
			AppointmentRecord appointmentAuthorizationRecord)
			throws BusinessException, ServiceManagerException {
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this,
				ServiceManagerInput.EVENT_MODE_DELETE);
		smi.setEventName("AuthorizationAppointmentService.delete");
		smi.addInputObject(appointmentAuthorizationRecord);

		// invoke the event using Service Manager
		invoke(param, smi);
	}

	// Delete Appointment
	public void deleteLoas(ProducerAppointmentLoaSegment appointmentLOARecord,
			ServiceParam param) throws BusinessException,
			ServiceManagerException {
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this,
				ServiceManagerInput.EVENT_MODE_DELETE);
		smi.setEventName("AuthorizationAppointmentService.delete");
		smi.addInputObject(appointmentLOARecord);

		// invoke the event using Service Manager
		invoke(param, smi);
	}

	// Update Appointments
	public void updateAppointments(ServiceParam param,
			AppointmentRecord appointmentAuthorizationRecord,List<ProducerAppointmentLoaSegment> appointmentLoaList)
			throws BusinessException, ServiceManagerException {
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this,
				ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("AuthorizationAppointmentService.update");

		smi.addInputObject(appointmentAuthorizationRecord);
		for(int i=0;i<appointmentLoaList.size();i++){
			smi.addInputObject(appointmentLoaList.get(i));
		}

		// invoke the event using Service Manager
		invoke(param, smi);
	}
	public void updateAppointments(ServiceParam param,List<ProducerAppointmentLoaSegment> appointmentLoaList)
			throws BusinessException, ServiceManagerException {
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this,
				ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("AuthorizationAppointmentService.update");

		for(int i=0;i<appointmentLoaList.size();i++){
			smi.addInputObject(appointmentLoaList.get(i));
		}

		// invoke the event using Service Manager
		invoke(param, smi);
	}

	// Update Appointments loas
	public void updateLoas(ServiceParam param,
			ProducerAppointmentLoaSegment appointmentLOARecord)
			throws BusinessException, ServiceManagerException {
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this,
				ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("AuthorizationAppointmentService.update");
		smi.addInputObject(appointmentLOARecord);

		// invoke the event using Service Manager
		invoke(param, smi);
	}
	
	@Override
	public AprModel inquireAPRByCompanyCodeAgentId(AprModel model,
			UserContext context) throws DataAccessException {
		return this.masterInquireAPRByCompanyCodeAgentId(model, context);
	}

	@Override
	public List<AcrModel> selectListFromACR(AcrModel acrmodel,
			UserContext userContext) throws DataAccessException {
		return this.masterSelectListFromACR(acrmodel, userContext);
	}

	@Override
	public List<LicenseModel> inquireSelectListFromLICENSE(LicenseModel model,
			UserContext context) throws DataAccessException {
		return getLicenseDAO(context).selectListFromLICENSE(model);
	}

    private LicenseDAO getLicenseDAO(UserContext userContext) {
		return (new LicenseDAOImpl(userContext));
	}
	
	// Export Appointment Data
	public void exportAppointmentData(AppointmentLoaModel model,
			UserContext context) throws DataAccessException {
		getAppointmentLoaDAO(context).insertDataAppointment(model);

	}
	
	 //Select records from APPTEXT table
    public List<AppointmentLoaModel> selectListFromAPPTEXT(AppointmentLoaModel model, UserContext context)
    throws DataAccessException	{
    	List<AppointmentLoaModel> result = null;

    	AppointmentLoaDAO appointmentLoaDAO = new AppointmentLoaDAOImpl(context);
    	result = appointmentLoaDAO.selectListFromAPPTEXT(model);
    			
    	if (result == null)
    		result = new ArrayList<AppointmentLoaModel>();

    	return result;
    }
    
    // Inquire
 	public CompModel getAppointmentIndicator(UserContext context, CompModel model)
 			throws DataAccessException {
 		return masterGetAppointmentIndicator(context, model);
 	}

	@Override
	public List<NiprModel> selectListXmlDataWithDate(UserContext context, String npnNumber) {
		NiprDAO niprDao = new NiprDAOImpl(context);
		return niprDao.selectListXmlDataWithDate(npnNumber);
	}

	@Override
	public NiprLoa selectDataFromNiprLoa(UserContext context, String licenseClassCode) {
		NiprDAO niprDao = new NiprDAOImpl(context);
		return niprDao.selectDataFromNiprLoa(licenseClassCode);
	}

	@Override
	public List<NiprAppointment> selectDataFromNiprApptmnt(UserContext context, String StatCompCode)
			throws BusinessException, DataAccessException {
		NiprDAO niprDao = new NiprDAOImpl(context);
		return niprDao.selectDataFromNiprAppt(StatCompCode);
	}
	
	@Override
	public List<NiprModel> selectListXmlDataFromNipr(UserContext context, String npnNumber) {
		NiprDAO niprDao = new NiprDAOImpl(context);
		return niprDao.selectListXmlDataFromNipr(npnNumber);
	}
	
}
