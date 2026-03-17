package com.csc.fsg.life.rest.pplus.service;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AppointmentLoaModel;
import com.csc.fsg.life.pplus.arch.bo.AppointmentLoaModelImpl;
import com.csc.fsg.life.pplus.arch.bo.ApptModel;
import com.csc.fsg.life.pplus.arch.bo.ApptModelImpl;
import com.csc.fsg.life.pplus.arch.bo.ApptloaModel;
import com.csc.fsg.life.pplus.arch.bo.ApptloaModelImpl;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.CompModel;
import com.csc.fsg.life.pplus.arch.bo.LicenseModel;
import com.csc.fsg.life.pplus.arch.bo.LicenseModelImpl;
import com.csc.fsg.life.pplus.arch.bo.LicloaModel;
import com.csc.fsg.life.pplus.arch.bo.LicloaModelImpl;
import com.csc.fsg.life.pplus.arch.service.AuthorizationAppointmentService;
import com.csc.fsg.life.pplus.arch.service.DetailedSearchService;
import com.csc.fsg.life.pplus.producer.bo.AppointmentRecord;
import com.csc.fsg.life.pplus.producer.bo.ProducerAppointmentLoaSegment;
import com.csc.fsg.life.rest.exception.ErrorDetails;
import com.csc.fsg.life.rest.exception.InternalServerErrorException;
import com.csc.fsg.life.rest.exception.NotFoundException;
import com.csc.fsg.life.rest.exception.RestServiceException;
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.csc.fsg.life.rest.pplus.model.Appointment;
import com.csc.fsg.life.rest.pplus.model.AppointmentInput;
import com.csc.fsg.life.rest.pplus.model.AppointmentLoaDeleteInput;
import com.csc.fsg.life.rest.pplus.model.AppointmentLoaUpdateInput;
import com.csc.fsg.life.rest.pplus.model.ApptLoa;
import com.csc.fsg.life.rest.pplus.response.AppointmentLoaResponse;
import com.csc.fsg.life.rest.pplus.response.AppointmentResponse;

/* Modifications: ENH1323 */

@Service
public class AuthorizationAppointmentRestServiceImpl extends PPlusBaseServiceImpl implements AuthorizationAppointmentRestService {

	@Autowired
	CoreService coreService = null;

	@Autowired
	private AuthorizationAppointmentService authorizationAppointmentService = null;

	@Autowired
	private DetailedSearchService detailedSearchService = null;

	public AppointmentResponse getProducerAppointments(RestServiceParam restParam, String companyCode,
			String producerId) throws BusinessException {
		AppointmentResponse apptResponse = null;
		String apptInd = null;
		AprModel aprModel = getProducerData(restParam, companyCode, producerId);
		if (aprModel != null) {
			// Comp table validation
			apptInd = getAppointmentIndicator(restParam, companyCode);
			AppointmentLoaModel requestData = (AppointmentLoaModelImpl) coreService.getBean("appointmentLoaModel");
			if (apptInd != null && apptInd.equals("O")) {
				requestData.setMstrCompanyCode(aprModel.getCompanyCode());
			} else if (apptInd != null && apptInd.equals("A")) {
				requestData.setMstrCompanyCode(aprModel.getMstrCompanyCode());
			}
			requestData.setMstrAgentId(DAOUtils.getJustifiedString(aprModel.getMstrAgentId().trim().toUpperCase(), 10));
			List<AppointmentLoaModel> indexList = authorizationAppointmentService
					.selectListFromAppointmentLoa(requestData, restParam.getUserContext());
			apptResponse = buildData(indexList);
		}
		return apptResponse;
	}

	private AppointmentResponse buildData(List<AppointmentLoaModel> indexList) {
		AppointmentResponse apptResponse = new AppointmentResponse();
		List<Appointment> appointments = new ArrayList<Appointment>();
		for (AppointmentLoaModel appointmentLoaModel : indexList) {
			Appointment appointment = new Appointment();
			appointment.setAgentId(appointmentLoaModel.getAgentId());
			appointment.setAppointmentLoaCompletionDate(appointmentLoaModel.getApptCompDate());
			appointment.setAppointmentLoaEffDate(appointmentLoaModel.getApptLoaEffDate());
			appointment.setAppointmentLoaStatus(appointmentLoaModel.getApptLoaStatus());
			appointment.setAppointmentLoaTermDate(appointmentLoaModel.getApptLoaTermDate());
			appointment.setApptRequestStatus(appointmentLoaModel.getApptRequestStatus());
			appointment.setAppointmentLoaSubmitDate(appointmentLoaModel.getApptSubmitDate());
			appointment.setAppointmentType(appointmentLoaModel.getApptType());
			appointment.setCompanyCode(appointmentLoaModel.getCompanyCode());
			appointment.setCorporateTaxOrAgentId(appointmentLoaModel.getCorporateAgentId());
			appointment.setApptLastChangedDate(appointmentLoaModel.getLastChangeDte());
			appointment.setApptLastChangedId(appointmentLoaModel.getLastChangeOper());
			appointment.setLoaLastChangeOperator(appointmentLoaModel.getLastChgOperator());
			appointment.setLicenseNumber(appointmentLoaModel.getLicenseNumber());
			appointment.setLoaCode(appointmentLoaModel.getLoaCode());
			appointment.setLoaLastChangedDte(appointmentLoaModel.getLoaLastChangeDte());
			appointment.setAppointmentLoaTermReason(appointmentLoaModel.getLoaTermReason());
			appointment.setLoaComment(appointmentLoaModel.getLoaUserArea());
			appointment.setStatutoryCompanyCode(appointmentLoaModel.getStatCompanyCode());
			appointment.setStateCode(appointmentLoaModel.getStateCode());
			appointment.setAppointmentComment(appointmentLoaModel.getUserArea());
			appointments.add(appointment);
		}
		apptResponse.setAppointments(appointments);
		return apptResponse;
	}

	private AprModel getProducerData(RestServiceParam restParam, String companyCode, String producerId)
			throws DataAccessException, BusinessException {
		AprModel request = (AprModel) coreService.getBean("aprModel");
		request.setCompanyCode(companyCode);
		request.setAgentId(DAOUtils.getJustifiedString(producerId.trim().toUpperCase(), 10));
		AprModel aprResult = null;
		aprResult = detailedSearchService.inquireAPRByCompanyCodeAgentId(request, restParam.getUserContext());

		if (aprResult == null || aprResult.getMstrAgentId() == null) {
			throw new RestServiceException(new ErrorDetails("Producer does not exist", HttpStatus.BAD_REQUEST));
		} else
			return aprResult;

	}

	private String getAppointmentIndicator(RestServiceParam restParam, String companyCode)
			throws DataAccessException, BusinessException {
		CompModel compModel = (CompModel) coreService.getBean("compModel");
		compModel.setCompanyCd(companyCode);
		compModel = authorizationAppointmentService.getAppointmentIndicator(restParam.getUserContext(), compModel);
		if (compModel != null) {
			return compModel.getApptInd();
		}

		return null;
	}

	@Override
	public boolean addProducerAppointment(RestServiceParam restParam, AppointmentInput appointmentInput,
			String companyCode, String producerId) throws DataAccessException, BusinessException {
		boolean status = false;
		AprModel aprModel = getProducerData(restParam, companyCode, producerId);
		
		if (aprModel == null)
			throw new NotFoundException("APR not found");
		try {
			AppointmentRecord apptModel = (AppointmentRecord) coreService.getBean("appointmentRecord");
			if (appointmentInput != null) {

				if (validate(restParam, apptModel, appointmentInput)) {
					if (appointmentInput.getAction().equals("A")) {
						// call build Input
						// call add appt and loa
						status = createAppointmentAddInputAndPerformAdd(restParam, apptModel, appointmentInput,
								companyCode, aprModel);
					} else if (appointmentInput.getAction().equals("B")) {
						// call build input
						status = createAppointmentAddInputAndPerformAdd(restParam, apptModel, appointmentInput,
								companyCode, aprModel);
					} else if (appointmentInput.getAction().equals("G")) {
						// Action G only specific loa's
						status = createAppointmentAddInputAndPerformAdd(restParam, apptModel, appointmentInput,
								companyCode, aprModel);
					}
				} else {
					throw new RestServiceException(new ErrorDetails("Invalid Data", HttpStatus.BAD_REQUEST));
				}
			}

		} 
		finally {
			restParam.getUserContext().setProductCode(null);
		}
		return status;
	} 
	
	public boolean createAppointmentAddInputAndPerformAdd(RestServiceParam restParam, AppointmentRecord apptModel,
			AppointmentInput appointmentInput, String companyCode, AprModel aprModel)
			throws ServiceManagerException, BusinessException {
		String apptInd = null;
		List<LicloaModel> producerApptLoaList = new ArrayList<>();
		List<ProducerAppointmentLoaSegment> appointmentLoaList = new ArrayList<>();
		boolean status = false;
		apptInd = getAppointmentIndicator(restParam, companyCode);
		if (apptInd != null && apptInd.equals("O")) {
			apptModel.setMstrCompanyCode(aprModel.getCompanyCode());
		} else if (apptInd != null && apptInd.equals("A")) {
			apptModel.setMstrCompanyCode(aprModel.getMstrCompanyCode());
		}
		
		apptModel.setMstrAgentId(aprModel.getMstrAgentId());
		apptModel.setRecordType("APPT");
		apptModel.setStateCode(appointmentInput.getStateCode());
		apptModel.setAppointmentType(appointmentInput.getAppointmentType());
		apptModel.setStatutoryCompanyCode(appointmentInput.getStatutoryCompanyCode());
		apptModel.setUserArea(appointmentInput.getAppointmentComments());
		// validations
		producerApptLoaList = getLicLoaList(restParam, aprModel, appointmentInput.getAppointmentType(),
				appointmentInput.getStateCode());
		
		if (appointmentInput.getAction().equals("A")) {
			appointmentLoaList = createLoaListForActionAllLOA(aprModel, appointmentInput, producerApptLoaList);
		} else if (appointmentInput.getAction().equals("B")) {
			appointmentLoaList = createLoaListForActionSpecificLOA(aprModel, appointmentInput, producerApptLoaList);
		} else if (appointmentInput.getAction().equals("G")) {
			status = createOnlyLoaInputAndAdd(restParam, appointmentInput, companyCode, aprModel);
		}
		
		if (!appointmentInput.getAction().equals("G")) {
			if (appointmentLoaList.size() == 0) {
				throw new RestServiceException(new ErrorDetails("No Loa", HttpStatus.BAD_REQUEST));
			}
			restParam.getUserContext().setCompanyCode(companyCode.toUpperCase());

			authorizationAppointmentService.addAppointments(restParam.getServiceParam(), apptModel, appointmentLoaList);
			status = true;
		}

		return status;
	}

	private boolean createOnlyLoaInputAndAdd(RestServiceParam restParam, AppointmentInput appointmentInput,
			String companyCode, AprModel aprModel) throws ServiceManagerException, BusinessException {
		boolean status = false;
		for (int i = 0; i < appointmentInput.getAppointmentLoaInput().size(); i++) {
			ProducerAppointmentLoaSegment appointmentLOA = (ProducerAppointmentLoaSegment) coreService
					.getBean("producerAppointmentLoaSegment");

			appointmentLOA.setMstrCompanyCode(aprModel.getMstrCompanyCode());
			appointmentLOA.setMstrAgentId(aprModel.getMstrAgentId());
			appointmentLOA.setStateCode(appointmentInput.getStateCode());
			appointmentLOA.setStatutoryCompanyCode(appointmentInput.getStatutoryCompanyCode());
			appointmentLOA.setAppointmentType(appointmentInput.getAppointmentType());
			try {
				if (appointmentInput.getAppointmentLoaInput().get(i).getTerminationDate() != "") {
					appointmentLOA.setAloaTerminationDate(DateHelper.parseDate9s(
							appointmentInput.getAppointmentLoaInput().get(i).getTerminationDate(), "yyyyMMdd"));
				} else {
					appointmentLOA.setAloaTerminationDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
				}
				appointmentLOA.setAloaEffectiveDate(DateHelper
						.parseDate9s(appointmentInput.getAppointmentLoaInput().get(i).getEffectiveDate(), "yyyyMMdd"));
			} catch (ParseException pex) {
				throw new InternalServerErrorException(pex.getMessage());
			}
			appointmentLOA.setAloaApptStatus(appointmentInput.getAppointmentLoaInput().get(i).getStatus());
			appointmentLOA.setAloaCode(appointmentInput.getAppointmentLoaInput().get(i).getApptLoa());
			appointmentLOA
					.setAloaTerminationReason(appointmentInput.getAppointmentLoaInput().get(i).getTerminationReason());
			appointmentLOA.setUserArea(appointmentInput.getAppointmentLoaInput().get(i).getLoaComment());
			appointmentLOA.setRecordType("APPTLOA");
			appointmentLOA.setApptRequestStatus(appointmentInput.getRequestStatus());
			restParam.getUserContext().setCompanyCode(companyCode.toUpperCase());
			authorizationAppointmentService.addLoas(restParam.getServiceParam(), appointmentLOA);
			status = true;
		}
		return status;
	}

	private List<ProducerAppointmentLoaSegment> createLoaListForActionSpecificLOA(AprModel aprModel,
			AppointmentInput appointmentInput, List<LicloaModel> producerApptLoaList) throws BusinessObjectException {
		List<ProducerAppointmentLoaSegment> appointmentLoaList = new ArrayList<>();
		for (int i = 0; i < appointmentInput.getAppointmentLoaInput().size(); i++) {
			String loaCode = appointmentInput.getAppointmentLoaInput().get(i).getApptLoa();
			for (int j = 0; j < producerApptLoaList.size(); j++) {
				if (loaCode.trim().equals(producerApptLoaList.get(j).getLicenseLoa().trim())) {
					ProducerAppointmentLoaSegment appointmentLOA = (ProducerAppointmentLoaSegment) coreService
							.getBean("producerAppointmentLoaSegment");

					appointmentLOA.setMstrCompanyCode(aprModel.getMstrCompanyCode());
					appointmentLOA.setMstrAgentId(aprModel.getMstrAgentId());
					appointmentLOA.setStateCode(appointmentInput.getStateCode());
					appointmentLOA.setStatutoryCompanyCode(appointmentInput.getStatutoryCompanyCode());
					appointmentLOA.setAppointmentType(appointmentInput.getAppointmentType());
					try {
						if (appointmentInput.getAppointmentLoaInput().get(i).getTerminationDate() != "") {
							appointmentLOA.setAloaTerminationDate(DateHelper.parseDate9s(
									appointmentInput.getAppointmentLoaInput().get(i).getTerminationDate(), "yyyyMMdd"));
						} else
							appointmentLOA.setAloaTerminationDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
						
						appointmentLOA.setAloaEffectiveDate(DateHelper.parseDate9s(
								appointmentInput.getAppointmentLoaInput().get(i).getEffectiveDate(), "yyyyMMdd"));
						appointmentLOA.setApptCompDate(
								DateHelper.parseDate9s(appointmentInput.getCompletionDate(), "yyyyMMdd"));
						appointmentLOA.setApptSubmitDate(
								DateHelper.parseDate9s(appointmentInput.getSubmitDate(), "yyyyMMdd"));
					} catch (ParseException pex) {
						throw new InternalServerErrorException(pex.getMessage());
					}
					appointmentLOA.setUserArea(appointmentInput.getAppointmentLoaInput().get(i).getLoaComment());
					appointmentLOA.setAloaApptStatus(appointmentInput.getAppointmentLoaInput().get(i).getStatus());

					appointmentLOA.setApptRequestStatus(appointmentInput.getRequestStatus());
					appointmentLOA.setAloaTerminationReason(
							appointmentInput.getAppointmentLoaInput().get(i).getTerminationReason());
					
					appointmentLOA.setAloaCode(appointmentInput.getAppointmentLoaInput().get(i).getApptLoa());
					appointmentLOA.setRecordType("APPTLOA");
					appointmentLoaList.add(appointmentLOA);
				}
			}

		}
		return appointmentLoaList;
	}

	private List<ProducerAppointmentLoaSegment> createLoaListForActionAllLOA(AprModel aprModel,
			AppointmentInput appointmentInput, List<LicloaModel> producerApptLoaList) throws BusinessObjectException {
		List<ProducerAppointmentLoaSegment> appointmentLoaList = new ArrayList<>();
		for (int i = 0; i < producerApptLoaList.size(); i++) {
			ProducerAppointmentLoaSegment appointmentLOA = (ProducerAppointmentLoaSegment) coreService
					.getBean("producerAppointmentLoaSegment");
			appointmentLOA.setMstrCompanyCode(aprModel.getMstrCompanyCode());
			appointmentLOA.setMstrAgentId(aprModel.getMstrAgentId());
			appointmentLOA.setStateCode(appointmentInput.getStateCode());
			appointmentLOA.setStatutoryCompanyCode(appointmentInput.getStatutoryCompanyCode());
			appointmentLOA.setAppointmentType(appointmentInput.getAppointmentType());
			try {
				appointmentLOA.setAloaTerminationDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
				appointmentLOA.setAloaEffectiveDate(DateHelper
						.parseDate9s(appointmentInput.getAppointmentLoaInput().get(0).getEffectiveDate(), "yyyyMMdd"));
				appointmentLOA
						.setApptCompDate(DateHelper.parseDate9s(appointmentInput.getCompletionDate(), "yyyyMMdd"));
				appointmentLOA.setApptSubmitDate(DateHelper.parseDate9s(appointmentInput.getSubmitDate(), "yyyyMMdd"));
			} catch (ParseException pex) {
				throw new InternalServerErrorException(pex.getMessage());
			}
			appointmentLOA.setUserArea(appointmentInput.getAppointmentLoaInput().get(0).getLoaComment());

			appointmentLOA.setAloaApptStatus(appointmentInput.getAppointmentLoaInput().get(0).getStatus());

			appointmentLOA.setApptRequestStatus(appointmentInput.getRequestStatus());
			appointmentLOA
					.setAloaTerminationReason(appointmentInput.getAppointmentLoaInput().get(0).getTerminationReason());
			if (producerApptLoaList.get(i).getLicLoaTermDt().after(new Date())) {
				appointmentLOA.setAloaCode(producerApptLoaList.get(i).getLicenseLoa());
				appointmentLOA.setRecordType("APPTLOA");
				appointmentLoaList.add(appointmentLOA);
			}
		}
		
		return appointmentLoaList;
	}

	private boolean validate(RestServiceParam restParam, AppointmentRecord apptModel, AppointmentInput appointmentInput)
			throws BusinessObjectException {
		boolean isValidData = false;
		if (appointmentInput.getAction().equals("")) {
			throw new RestServiceException(
					new ErrorDetails("Missing Value in the Field Action ", HttpStatus.BAD_REQUEST));
		}
		if (appointmentInput.getStateCode() == null || appointmentInput.getStateCode().equals("")) {
			throw new RestServiceException(
					new ErrorDetails("Missing Value in the Field State Code ", HttpStatus.BAD_REQUEST));
		} else {
			isValidData = true;
			apptModel.setStateCode(appointmentInput.getStateCode());
		}
		if (appointmentInput.getStatutoryCompanyCode() == null
				|| appointmentInput.getStatutoryCompanyCode().equals("")) {
			throw new RestServiceException(
					new ErrorDetails("Missing Value in the Field Statutory Company Code ", HttpStatus.BAD_REQUEST));
		} else {
			isValidData = true;
			apptModel.setStatutoryCompanyCode(appointmentInput.getStatutoryCompanyCode());
		}
		if (appointmentInput.getAppointmentType() == null || appointmentInput.getAppointmentType().equals("")) {
			throw new RestServiceException(
					new ErrorDetails("Missing Value in the Field Appointment Type ", HttpStatus.BAD_REQUEST));
		} else {
			
			isValidData = true;
			apptModel.setAppointmentType(appointmentInput.getAppointmentType());
		}
		return isValidData;
	}
	
	public List<LicloaModel> getLicLoaList(RestServiceParam restParam,  AprModel aprModel, String apptType,
			String stateCode) throws DataAccessException, BusinessException {
		List<LicloaModel> producerApptLoaList = new ArrayList<>();
		LicloaModel requestData = (LicloaModelImpl) coreService.getBean("licloaModel");
		
		requestData.setMstrAgentId(DAOUtils.getJustifiedString(aprModel.getMstrAgentId().trim().toUpperCase(), 10));
		requestData.setMstrCompanyCode(aprModel.getMstrCompanyCode());
		requestData.setLicenseType(apptType);
		requestData.setStateCode(stateCode);
		producerApptLoaList = authorizationAppointmentService.getApptLoaList(requestData, restParam.getUserContext());
		return producerApptLoaList;
	}
	
	//used for update
	public List<ApptloaModel> getApptLoaList(RestServiceParam restParam,  AprModel aprModel, String apptType,
			String stateCode) throws DataAccessException, BusinessException {
		List<ApptloaModel> producerApptLoaList = new ArrayList<>();
		ApptloaModel requestData = (ApptloaModel) coreService.getBean("apptloaModel");
		
		requestData.setMstrAgentId(DAOUtils.getJustifiedString(aprModel.getMstrAgentId().trim().toUpperCase(), 10));
		
		String apptInd = getAppointmentIndicator(restParam, aprModel.getCompanyCode());
		if (apptInd != null && apptInd.equals("O")) {
			requestData.setMstrCompanyCode(aprModel.getCompanyCode());
		} else if (apptInd != null && apptInd.equals("A")) {
			requestData.setMstrCompanyCode(aprModel.getMstrCompanyCode());
		}
		//requestData.setMstrCompanyCode(aprModel.getMstrCompanyCode());
		requestData.setApptType(apptType);
		requestData.setStateCode(stateCode);
		producerApptLoaList = authorizationAppointmentService.getAppointmentIndex(requestData, restParam.getUserContext());

		return producerApptLoaList;
	}
	
	@Override
	public AppointmentLoaResponse getProducerAppointmentLoa(RestServiceParam restParam,
			String decryptedCompanyCode, String decryptedProducerId, String apptType, String stateCode)
			throws DataAccessException, BusinessException {
		List<ApptloaModel> producerApptLoaList = new ArrayList<ApptloaModel>();
		List<ApptLoa> apptLoaList = new ArrayList<ApptLoa>();
		AprModel aprModel = getProducerData(restParam, decryptedCompanyCode, decryptedProducerId);

		if (aprModel == null)
			throw new NotFoundException("APR not found");

		producerApptLoaList = getApptLoaList(restParam, aprModel, apptType, stateCode);

		if (producerApptLoaList.size() > 0) {
			apptLoaList = buildResult(producerApptLoaList);
			AppointmentLoaResponse appointmentLoaResponse =new AppointmentLoaResponse();
			appointmentLoaResponse.setApptLoaList(apptLoaList);
			return appointmentLoaResponse;
		} else
			throw new NotFoundException("LOA not found");

	}

	private List<ApptLoa> buildResult(List<ApptloaModel> producerApptLoaList) {
		List<ApptLoa> apptLoaList = new ArrayList<ApptLoa>();
		for (ApptloaModel apptloaModel : producerApptLoaList) {
			ApptLoa apptLoa = new ApptLoa();
			apptLoa.setMstrAgentId(apptloaModel.getMstrAgentId());
			apptLoa.setMstrCompanyCode(apptloaModel.getMstrCompanyCode());
			apptLoa.setStateCode(apptloaModel.getStateCode());
			apptLoa.setApptType(apptloaModel.getApptType());
			apptLoa.setApptLoaTermDt(apptloaModel.getApptLoaTermDt());
			apptLoa.setApptLoaEffDt(apptloaModel.getApptLoaEffDt());
			apptLoa.setLastChangeDte(apptloaModel.getLastChangeDte());
			apptLoa.setLastChangeOper(apptloaModel.getLastChangeOper());
			apptLoa.setLoaTermReason(apptloaModel.getLoaTermReason());
			apptLoa.setApptLoaStatus(apptloaModel.getApptLoaStatus());
			apptLoa.setUserArea(apptloaModel.getUserArea());
			apptLoa.setTimeStamp(apptloaModel.getTimeStamp());
			apptLoa.setLoaCode(apptloaModel.getLoaCode());
			apptLoaList.add(apptLoa);
		}
		return apptLoaList;
	}
	
	@Override
	public boolean deleteAppointment(RestServiceParam restParam, String companyCode, String producerId, String action,
			AppointmentLoaDeleteInput appointmentLoaDeleteInput) throws ServiceManagerException, BusinessException {

		boolean status = false;
		boolean loaDelStatus = false;
		boolean apptDelSataus = false;
		String statCompanyCode = null;
		String apptType = null;
		String stateCode = null;
		String loaCode = null;
		String terminationDate = null;

		AprModel aprModel = getProducerData(restParam, companyCode, producerId);

		if (appointmentLoaDeleteInput.getStateCode().equals("")) {
			throw new RestServiceException(
					new ErrorDetails("Missing Value in the Field State Code ", HttpStatus.BAD_REQUEST));
		} else {
			stateCode = appointmentLoaDeleteInput.getStateCode();
		}

		if (appointmentLoaDeleteInput.getAppointmentType().equals("")) {
			throw new RestServiceException(
					new ErrorDetails("Missing Value in the Field Appointment Type ", HttpStatus.BAD_REQUEST));
		} else {
			apptType = appointmentLoaDeleteInput.getAppointmentType();
		}

		if (appointmentLoaDeleteInput.getStatutoryCompanyCode().equals("")) {
			throw new RestServiceException(
					new ErrorDetails("Missing Value in the Field Statutory Company Code ", HttpStatus.BAD_REQUEST));
		} else {
			statCompanyCode = appointmentLoaDeleteInput.getStatutoryCompanyCode();
		}

		if (action.equalsIgnoreCase("H")) {
			// delete Appt and LOA
			restParam.getUserContext().setCompanyCode(companyCode.toUpperCase());
			loaDelStatus = deleteApptLoa(restParam, aprModel, stateCode, apptType, statCompanyCode, action, companyCode,
					loaCode, terminationDate);
			if (loaDelStatus == true)
				apptDelSataus = deleteAppt(restParam, aprModel, stateCode, apptType, statCompanyCode, companyCode);

			if (loaDelStatus == true && apptDelSataus == true)
				status = true;
		} else if (action.equalsIgnoreCase("I")) {
			// delete specific LOA
			loaCode = appointmentLoaDeleteInput.getLoaCode();
			terminationDate = appointmentLoaDeleteInput.getTerminationDate();

			restParam.getUserContext().setCompanyCode(companyCode.toUpperCase());
			loaDelStatus = deleteApptLoa(restParam, aprModel, stateCode, apptType, statCompanyCode, action, companyCode,
					loaCode, terminationDate);
			if (loaDelStatus == true)
				status = true;
		}
		return status;
	}

	private boolean deleteAppt(RestServiceParam restServiceParam, AprModel aprModel, String stateCode, String apptType,
			String statCompanyCode, String companyCode) throws ServiceManagerException, BusinessException {
		boolean status = false;
		AppointmentRecord appointmentRecord = (AppointmentRecord) coreService.getBean("appointmentRecord");
		appointmentRecord.setMstrAgentId(aprModel.getMstrAgentId());
		String apptInd = getAppointmentIndicator(restServiceParam, companyCode);
		
		if (apptInd != null && apptInd.equals("O")) {
			appointmentRecord.setMstrCompanyCode(aprModel.getCompanyCode());
		} else if (apptInd != null && apptInd.equals("A")) {
			appointmentRecord.setMstrCompanyCode(aprModel.getMstrCompanyCode());
		}
		appointmentRecord.setStateCode(stateCode);
		appointmentRecord.setStatutoryCompanyCode(statCompanyCode);
		appointmentRecord.setAppointmentType(apptType);
		appointmentRecord.setRecordType("APPT");
		authorizationAppointmentService.deleteAppointments(restServiceParam.getServiceParam(), appointmentRecord);
		status = true;
		return status;

	}

	private boolean deleteApptLoa(RestServiceParam restServiceParam, AprModel aprModel, String stateCode,
			String apptType, String statCompanyCode, String action, String companyCode, String loaCode,
			String terminationdate) throws ServiceManagerException, BusinessException {

		boolean status = false;
		// delegate to business service for update processing
		ApptloaModel requestData = (ApptloaModelImpl) coreService.getBean("apptloaModel");
		String apptInd = getAppointmentIndicator(restServiceParam, companyCode);
		if (apptInd != null && apptInd.equals("O")) {
			requestData.setMstrCompanyCode(aprModel.getCompanyCode());
		} else if (apptInd != null && apptInd.equals("A")) {
			requestData.setMstrCompanyCode(aprModel.getMstrCompanyCode());
		}
		requestData.setMstrAgentId(aprModel.getMstrAgentId());
		requestData.setStateCode(stateCode);
		requestData.setStatCompanyCode(statCompanyCode);
		requestData.setApptType(apptType);

		// Inquires the number of loas corresponding to a particular appointment
		List<ApptloaModel> loasList = authorizationAppointmentService.getAppointmentIndex(requestData,
				restServiceParam.getUserContext());
		if (loasList.size() > 0) {
			if (action.equalsIgnoreCase("I")) {
				if (loasList.size() == 1)
					throw new NotFoundException("Appointment should have atleast one loa");
				else {
					for (ApptloaModel apptloaModel : loasList) {
						if (apptloaModel.getLoaCode().equals(loaCode.trim())) {
							ProducerAppointmentLoaSegment producerAppointmentLoaSegment = (ProducerAppointmentLoaSegment) coreService
									.getBean("producerAppointmentLoaSegment");
							producerAppointmentLoaSegment.setMstrAgentId(apptloaModel.getMstrAgentId());
							producerAppointmentLoaSegment.setMstrCompanyCode(apptloaModel.getMstrCompanyCode());
							producerAppointmentLoaSegment.setStateCode(apptloaModel.getStateCode());
							producerAppointmentLoaSegment.setStatutoryCompanyCode(apptloaModel.getStatCompanyCode());
							producerAppointmentLoaSegment.setAppointmentType(apptloaModel.getApptType());
							producerAppointmentLoaSegment.setAloaCode(apptloaModel.getLoaCode());
							producerAppointmentLoaSegment.setAloaTerminationDate(apptloaModel.getApptLoaTermDt());
							producerAppointmentLoaSegment.setRecordType("APPTLOA");

							authorizationAppointmentService.deleteLoas(producerAppointmentLoaSegment,
									restServiceParam.getServiceParam());
							status = true;
						}
					}
				}

			} else if (action.equalsIgnoreCase("H")) {
				for (ApptloaModel apptloaModel : loasList) {

					ProducerAppointmentLoaSegment producerAppointmentLoaSegment = (ProducerAppointmentLoaSegment) coreService
							.getBean("producerAppointmentLoaSegment");
					producerAppointmentLoaSegment.setMstrAgentId(apptloaModel.getMstrAgentId());
					producerAppointmentLoaSegment.setMstrCompanyCode(apptloaModel.getMstrCompanyCode());
					producerAppointmentLoaSegment.setStateCode(apptloaModel.getStateCode());
					producerAppointmentLoaSegment.setStatutoryCompanyCode(apptloaModel.getStatCompanyCode());
					producerAppointmentLoaSegment.setAppointmentType(apptloaModel.getApptType());
					producerAppointmentLoaSegment.setAloaCode(apptloaModel.getLoaCode());
					producerAppointmentLoaSegment.setAloaTerminationDate(apptloaModel.getApptLoaTermDt());
					producerAppointmentLoaSegment.setRecordType("APPTLOA");

					authorizationAppointmentService.deleteLoas(producerAppointmentLoaSegment,
							restServiceParam.getServiceParam());
					status = true;
				}
			}
		} else {
			throw new NotFoundException("Record not found");
		}

		return status;
	}
	
	// update Appointment and appointmentLOA

	public boolean updateProducerAppointmentLoa(RestServiceParam restParam, String decryptedCompanyCode,
			String decryptedProducerId, AppointmentLoaUpdateInput appointmentLoaUpdateInput)
			throws DataAccessException, BusinessException {
		boolean status = false;
		if (validateAppointmentLoaUpdateInput(restParam, appointmentLoaUpdateInput)) {
			if (appointmentLoaUpdateInput.getAction().trim().equals("C")) {
				// update appointment Record
				status = updateAppointmetrecord(restParam, decryptedCompanyCode, decryptedProducerId,
						appointmentLoaUpdateInput);
			} else if (appointmentLoaUpdateInput.getAction().trim().equals("D")) {
				// update Appt Loa record
				status = updateLoaRecord(restParam, decryptedCompanyCode, decryptedProducerId,
						appointmentLoaUpdateInput);
			} else if (appointmentLoaUpdateInput.getAction().trim().equals("E")) {
				// terminate Appointment record
				status = terminateAppointmentRecord(restParam, decryptedCompanyCode, decryptedProducerId,
						appointmentLoaUpdateInput);
			} else if (appointmentLoaUpdateInput.getAction().trim().equals("F")) {
				// terminate Loa Record
				status = terminateLoaRecord(restParam, decryptedCompanyCode, decryptedProducerId,
						appointmentLoaUpdateInput);
			}
		}

		return status;
	}

	private boolean validateAppointmentLoaUpdateInput(RestServiceParam restParam,
			AppointmentLoaUpdateInput appointmentLoaUpdateInput) {
		boolean status = false;
		if (appointmentLoaUpdateInput.getAction().equals("")) {
			throw new RestServiceException(
					new ErrorDetails("Missing Value in the Field Action ", HttpStatus.BAD_REQUEST));
		} else
			status = true;

		if (appointmentLoaUpdateInput.getAppointmentLoa().equals("") && (!appointmentLoaUpdateInput.getAction().equalsIgnoreCase("C") && !appointmentLoaUpdateInput.getAction().equalsIgnoreCase("E")))  {
			throw new RestServiceException(
					new ErrorDetails("Missing Value in the Field Appointment LOA ", HttpStatus.BAD_REQUEST));
		} else
			status = true;

		if (appointmentLoaUpdateInput.getAppointmentType().equals("")) {
			throw new RestServiceException(
					new ErrorDetails("Missing Value in the Field Appointment Type ", HttpStatus.BAD_REQUEST));
		} else
			status = true;

		if (appointmentLoaUpdateInput.getStateCode().equals("")) {
			throw new RestServiceException(
					new ErrorDetails("Missing Value in the Field State Code", HttpStatus.BAD_REQUEST));
		} else
			status = true;

		if (appointmentLoaUpdateInput.getStatutoryCompanyCode().equals("")) {
			throw new RestServiceException(
					new ErrorDetails("Missing Value in the Field Statutory Company Code", HttpStatus.BAD_REQUEST));
		} else
			status = true;

		return status;
	}

	private boolean terminateLoaRecord(RestServiceParam restParam, String decryptedCompanyCode,
			String decryptedProducerId, AppointmentLoaUpdateInput appointmentLoaUpdateInput)
			throws ServiceManagerException, BusinessException {
		AprModel aprModel = getProducerData(restParam, decryptedCompanyCode, decryptedProducerId);
		boolean status = false;
		ApptloaModel requestData = (ApptloaModelImpl) coreService.getBean("apptloaModel");
		requestData.setMstrAgentId(DAOUtils.getJustifiedString(aprModel.getMstrAgentId().trim().toUpperCase(), 10));
		String apptInd = getAppointmentIndicator(restParam, decryptedCompanyCode);

		if (apptInd != null && apptInd.equalsIgnoreCase("A"))
			requestData.setMstrCompanyCode(aprModel.getMstrCompanyCode());
		else if (apptInd != null && apptInd.equalsIgnoreCase("O"))
			requestData.setMstrCompanyCode(decryptedCompanyCode);

		requestData.setStateCode(appointmentLoaUpdateInput.getStateCode());
		requestData.setStatCompanyCode(appointmentLoaUpdateInput.getStatutoryCompanyCode());
		requestData.setApptType(appointmentLoaUpdateInput.getAppointmentType());
		
		if (appointmentLoaUpdateInput.getAppointmentLoa().equalsIgnoreCase(""))
			requestData.setLoaCode(null);
		else
			requestData.setLoaCode(appointmentLoaUpdateInput.getAppointmentLoa());
		
		// Inquires the number of loas corresponding to a particular appointment
		List<ApptloaModel> loaList = authorizationAppointmentService.getAppointmentIndex(requestData,
				restParam.getUserContext());
		if (loaList.size() == 0)
			throw new RestServiceException(new ErrorDetails("No Loa", HttpStatus.BAD_REQUEST));
		else {
			for (ApptloaModel apptLoaLocal : loaList) {
				ProducerAppointmentLoaSegment producerAppointmentLoaSegment = (ProducerAppointmentLoaSegment) coreService
						.getBean("producerAppointmentLoaSegment");
				// setting record's old value
				producerAppointmentLoaSegment.setOldMstrAgentId(
						DAOUtils.getJustifiedString(apptLoaLocal.getMstrAgentId().trim().toUpperCase(), 10));
				producerAppointmentLoaSegment.setOldMstrCompanyCode(apptLoaLocal.getMstrCompanyCode());
				producerAppointmentLoaSegment.setOldStateCode(apptLoaLocal.getStateCode());
				producerAppointmentLoaSegment.setOldStatutoryCompanyCode(apptLoaLocal.getStatCompanyCode());
				producerAppointmentLoaSegment.setOldAppointmentType(apptLoaLocal.getApptType());
				producerAppointmentLoaSegment.setOldAloaCode(apptLoaLocal.getLoaCode());
				producerAppointmentLoaSegment.setAloaEffectiveDate(apptLoaLocal.getApptLoaEffDt());
				try {
					producerAppointmentLoaSegment.setApptCompDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
					producerAppointmentLoaSegment.setApptSubmitDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
					if (appointmentLoaUpdateInput.getTerminationDate().trim().equals("")) {
						throw new RestServiceException(
								new ErrorDetails("Termination date is require", HttpStatus.BAD_REQUEST));
					} else {
						producerAppointmentLoaSegment.setAloaTerminationDate(
								DateHelper.parseDate9s(appointmentLoaUpdateInput.getTerminationDate(), "yyyy-MM-dd"));
					}
					producerAppointmentLoaSegment
							.setAloaTerminationReason(appointmentLoaUpdateInput.getTerminationReason());
					producerAppointmentLoaSegment.setUserArea(appointmentLoaUpdateInput.getLoaComment());
					producerAppointmentLoaSegment.setOldAloaTerminationDate(apptLoaLocal.getApptLoaTermDt());

				} catch (ParseException pex) {
					throw new InternalServerErrorException(pex.getMessage());
				}
				// setting new values
				producerAppointmentLoaSegment.setLastChangeDate(apptLoaLocal.getLastChangeDte());
				producerAppointmentLoaSegment
						.setTimeStamp(format(apptLoaLocal.getTimeStamp(), apptLoaLocal.getTimeStamp().getNanos()));
				producerAppointmentLoaSegment.setMstrAgentId(
						DAOUtils.getJustifiedString(apptLoaLocal.getMstrAgentId().trim().toUpperCase(), 10));
				producerAppointmentLoaSegment.setMstrCompanyCode(apptLoaLocal.getMstrCompanyCode());
				producerAppointmentLoaSegment.setStateCode(apptLoaLocal.getStateCode());
				producerAppointmentLoaSegment.setStatutoryCompanyCode(apptLoaLocal.getStatCompanyCode());
				producerAppointmentLoaSegment.setAppointmentType(apptLoaLocal.getApptType());
				producerAppointmentLoaSegment.setAloaCode(apptLoaLocal.getLoaCode());
				producerAppointmentLoaSegment.setAloaApptStatus("T");
				producerAppointmentLoaSegment.setLastChangeOperator(apptLoaLocal.getLastChangeOper());
				producerAppointmentLoaSegment.setRecordType("APPTLOA");
				restParam.getUserContext().setCompanyCode(decryptedCompanyCode.toUpperCase());
				authorizationAppointmentService.updateLoas(restParam.getServiceParam(), producerAppointmentLoaSegment);
				status = true;
			}
		}
		return status;
	}

	private boolean terminateAppointmentRecord(RestServiceParam restParam, String companyCode, String producerId,
			AppointmentLoaUpdateInput appointmentLoaUpdateInput) throws DataAccessException, BusinessException {
		boolean status = false;
		try {
			ApptloaModel requestData = (ApptloaModelImpl) coreService.getBean("apptloaModel");
			AprModel aprModel = getProducerData(restParam, companyCode, producerId);

			requestData.setMstrAgentId(DAOUtils.getJustifiedString(aprModel.getMstrAgentId().trim().toUpperCase(), 10));
			String apptInd = getAppointmentIndicator(restParam, companyCode);

			if (apptInd != null && apptInd.equalsIgnoreCase("A"))
				requestData.setMstrCompanyCode(aprModel.getMstrCompanyCode());
			else if (apptInd != null && apptInd.equalsIgnoreCase("O"))
				requestData.setMstrCompanyCode(aprModel.getCompanyCode());

			requestData.setStateCode(appointmentLoaUpdateInput.getStateCode());
			requestData.setStatCompanyCode(appointmentLoaUpdateInput.getStatutoryCompanyCode());
			requestData.setApptType(appointmentLoaUpdateInput.getAppointmentType());

			if (appointmentLoaUpdateInput.getAppointmentLoa().trim().equals(""))
				requestData.setLoaCode(null);
			else
				requestData.setLoaCode(appointmentLoaUpdateInput.getAppointmentLoa());

			// Inquires the number of loas corresponding to a particular
			// appointment
			List<ApptloaModel> loaList = authorizationAppointmentService.getAppointmentIndex(requestData,
					restParam.getUserContext());

			List<ProducerAppointmentLoaSegment> producerAppointmentLoaSegmentList = new ArrayList<ProducerAppointmentLoaSegment>();
			for (ApptloaModel loa : loaList) {
				ProducerAppointmentLoaSegment appointmentLOA = (ProducerAppointmentLoaSegment) getBean(
						"producerAppointmentLoaSegment");

				appointmentLOA.setMstrAgentId(
						DAOUtils.getJustifiedString(aprModel.getMstrAgentId().trim().toUpperCase(), 10));
				appointmentLOA.setMstrCompanyCode(aprModel.getMstrCompanyCode());
				appointmentLOA.setStateCode(appointmentLoaUpdateInput.getStateCode());
				appointmentLOA.setStatutoryCompanyCode(appointmentLoaUpdateInput.getStatutoryCompanyCode());
				appointmentLOA.setAppointmentType(appointmentLoaUpdateInput.getAppointmentType());
				appointmentLOA.setAloaCode(loa.getLoaCode());
				appointmentLOA.setAloaApptStatus("T");
				appointmentLOA.setTimeStamp(format(loa.getTimeStamp(), loa.getTimeStamp().getNanos()));
				appointmentLOA.setRecordType("APPTLOA");

				if (appointmentLoaUpdateInput.getTerminationDate().trim().equals("")) {
					throw new RestServiceException(
							new ErrorDetails("Termination date is require", HttpStatus.BAD_REQUEST));
				} else {
					appointmentLOA.setAloaTerminationDate(
							DateHelper.parseDate9s(appointmentLoaUpdateInput.getTerminationDate(), "yyyy-MM-dd"));
				}
				appointmentLOA.setAloaTerminationReason(appointmentLoaUpdateInput.getTerminationReason());
				appointmentLOA.setAloaEffectiveDate(loa.getApptLoaEffDt());
				appointmentLOA.setUserArea(appointmentLoaUpdateInput.getLoaComment());
				// setting record's old value
				appointmentLOA.setOldMstrAgentId(
						DAOUtils.getJustifiedString(aprModel.getMstrAgentId().trim().toUpperCase(), 10));
				appointmentLOA.setOldMstrCompanyCode(aprModel.getMstrCompanyCode());
				appointmentLOA.setOldStateCode(appointmentLoaUpdateInput.getStateCode());
				appointmentLOA.setOldStatutoryCompanyCode(appointmentLoaUpdateInput.getStatutoryCompanyCode());
				appointmentLOA.setOldAppointmentType(appointmentLoaUpdateInput.getAppointmentType());
				appointmentLOA.setOldAloaCode(loa.getLoaCode());
				appointmentLOA.setOldAloaTerminationDate(loa.getApptLoaTermDt());
				appointmentLOA.setLastChangeDate(loa.getLastChangeDte());
				appointmentLOA.setLastChangeOperator(loa.getLastChangeOper());
				producerAppointmentLoaSegmentList.add(appointmentLOA);
			}
			// Checking if there is any change in the Appointment record.
			ApptModel requestApptData = (ApptModelImpl) coreService.getBean("apptModel");

			if (apptInd != null && apptInd.equalsIgnoreCase("A"))
				requestApptData.setMstrCompanyCode(aprModel.getMstrCompanyCode());
			else if (apptInd != null && apptInd.equalsIgnoreCase("O"))
				requestApptData.setMstrCompanyCode(aprModel.getCompanyCode());

			requestApptData
					.setMstrAgentId(DAOUtils.getJustifiedString(aprModel.getMstrAgentId().trim().toUpperCase(), 10));
			requestApptData.setStateCode(appointmentLoaUpdateInput.getStateCode());
			requestApptData.setStatCompanyCode(appointmentLoaUpdateInput.getStatutoryCompanyCode());
			requestApptData.setApptType(appointmentLoaUpdateInput.getAppointmentType());
			ApptModel apptModel = authorizationAppointmentService.getApptDetails(requestApptData,
					restParam.getUserContext());
			if (apptModel == null && loaList.size() == 0)
				throw new RestServiceException(new ErrorDetails("Record not found", HttpStatus.BAD_REQUEST));
			else {
				String comments = apptModel.getUserArea();

				AppointmentRecord appointmentRecord = (AppointmentRecord) coreService.getBean("appointmentRecord");
				// updating appointment
				appointmentRecord.setMstrAgentId(
						DAOUtils.getJustifiedString(apptModel.getMstrAgentId().trim().toUpperCase(), 10));
				appointmentRecord.setMstrCompanyCode(apptModel.getMstrCompanyCode());
				appointmentRecord.setStateCode(apptModel.getStateCode());
				appointmentRecord.setStatutoryCompanyCode(apptModel.getStatCompanyCode());
				appointmentRecord.setAppointmentType(apptModel.getApptType());
				appointmentRecord.setUserArea(appointmentLoaUpdateInput.getAppointmentComment());

				appointmentRecord.setLastChangeDate(apptModel.getLastChangeDte());
				appointmentRecord.setLastChangeOperator(apptModel.getLastChgOperator());
				appointmentRecord.setCorporateAgentId(apptModel.getCorporateAgentId());

				String licNo = getLicenceNo(restParam, apptModel);
				appointmentRecord.setCorporateAgentLicenseNo(licNo);
				appointmentRecord.setTimeStamp(format(apptModel.getTimeStamp(), apptModel.getTimeStamp().getNanos()));
				appointmentRecord.setRecordType("APPT");

				// Service call
				if (!comments.equalsIgnoreCase(appointmentRecord.getUserArea())) {
					restParam.getUserContext().setCompanyCode(companyCode.toUpperCase());
					authorizationAppointmentService.updateAppointments(restParam.getServiceParam(), appointmentRecord,
							producerAppointmentLoaSegmentList);
				} else {
					restParam.getUserContext().setCompanyCode(companyCode.toUpperCase());
					authorizationAppointmentService.updateAppointments(restParam.getServiceParam(),
							producerAppointmentLoaSegmentList);
				}
				status = true;
			}
		} catch (ParseException pex) {
			throw new InternalServerErrorException(pex.getMessage());
		}

		return status;
	}

	/**
	 * Formats the time stamp
	 * 
	 * @param date
	 * @return
	 */
	private String format(Date date, int nanos) {
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd-HH.mm.ss");
		String[] zeroes = { "0", "0", "0", "0", "0", "0" };
		String zeroesString = "";
		char[] nanoSec = (date.toString().substring(date.toString().lastIndexOf(".") + 1)).toCharArray();
		for (int i = 0; i < nanoSec.length; i++)
			zeroes[i] = (nanoSec[i] + "").trim();
		for (int i = 0; i < zeroes.length; i++)
			zeroesString += zeroes[i];
		return dateFormat.format(date) + "." + zeroesString.trim();

	}

	private boolean updateLoaRecord(RestServiceParam restParam, String decryptedCompanyCode, String decryptedProducerId,
			AppointmentLoaUpdateInput appointmentLoaUpdateInput) throws ServiceManagerException, BusinessException {
		boolean status = false;
		AprModel aprModel = getProducerData(restParam, decryptedCompanyCode, decryptedProducerId);
		// fetch existing unique data
		List<ProducerAppointmentLoaSegment> producerAppointmentLoaSegmentList = fetchApptLoa(restParam, aprModel,
				appointmentLoaUpdateInput);
	
		restParam.getUserContext().setCompanyCode(decryptedCompanyCode.toUpperCase());
		authorizationAppointmentService.updateLoas(restParam.getServiceParam(), producerAppointmentLoaSegmentList.get(0));
		status = true;

		return status;
	}

	private boolean updateAppointmetrecord(RestServiceParam restParam, String decryptedCompanyCode,
			String decryptedProducerId, AppointmentLoaUpdateInput appointmentLoaUpdateInput)
			throws DataAccessException, BusinessException {
		boolean status = false;
		AprModel aprModel = getProducerData(restParam, decryptedCompanyCode, decryptedProducerId);
		if (!aprModel.equals(null)) {
			// fetch APPT
			ApptModel apptModel = fetchAppt(restParam, aprModel, appointmentLoaUpdateInput);
			
			// fetchAPPTLOA
			List<ProducerAppointmentLoaSegment> appointmentLoaList =  new ArrayList<ProducerAppointmentLoaSegment>();
			
			if (apptModel != null ) {
				AppointmentRecord appointmentRecord = (AppointmentRecord) coreService.getBean("appointmentRecord");
				appointmentRecord.setMstrAgentId(DAOUtils.getJustifiedString(apptModel.getMstrAgentId().trim().toUpperCase(), 10));
				appointmentRecord.setMstrCompanyCode(apptModel.getMstrCompanyCode());
				appointmentRecord.setStateCode(apptModel.getStateCode());
				appointmentRecord.setStatutoryCompanyCode(apptModel.getStatCompanyCode());
				appointmentRecord.setAppointmentType(apptModel.getApptType());
				appointmentRecord.setTimeStamp(format(apptModel.getTimeStamp(), apptModel.getTimeStamp().getNanos()));
				appointmentRecord.setCorporateAgentId(apptModel.getCorporateAgentId());
				
				String licNo = getLicenceNo(restParam, apptModel);
				appointmentRecord.setCorporateAgentLicenseNo(licNo);
				
				appointmentRecord.setLastChangeOperator(apptModel.getLastChgOperator());
				appointmentRecord.setLastChangeDate(apptModel.getLastChangeDte());
				appointmentRecord.setUserArea(appointmentLoaUpdateInput.getAppointmentComment());
				
				appointmentRecord.setRecordType("APPT");
				restParam.getUserContext().setCompanyCode(decryptedCompanyCode.toUpperCase());
				authorizationAppointmentService.updateAppointments(restParam.getServiceParam(), appointmentRecord,
						appointmentLoaList);
				status = true;
				return status;
			} else {
				throw new InternalServerErrorException("Appointment not found Not Found");
			}
		} else {
			throw new InternalServerErrorException("APR Not Found");
		}
	}

	private String getLicenceNo(RestServiceParam restParam, ApptModel apptModel) throws BusinessException {
		LicenseModel licData = (LicenseModelImpl) coreService.getBean("licenseModel");
		licData.setMstrCompanyCode(apptModel.getMstrCompanyCode());
		licData.setMstrAgentId(DAOUtils.getJustifiedString(apptModel.getMstrAgentId().trim().toUpperCase(), 10));
		licData.setStateCode(apptModel.getStateCode());
		licData.setLicenseType(apptModel.getApptType());

		LicenseModel licModel = authorizationAppointmentService.getPrimaryLicense(licData, restParam.getUserContext());
		if (licModel != null)
			return licModel.getLicenseNumber();
		else
			return null;
	}

	private List<ProducerAppointmentLoaSegment> fetchApptLoa(RestServiceParam restParam, AprModel aprModel,
			AppointmentLoaUpdateInput appointmentLoaUpdateInput) throws DataAccessException, BusinessException {
		ApptloaModel loaRequestData = (ApptloaModelImpl) coreService.getBean("apptloaModel");

		String apptInd = getAppointmentIndicator(restParam, aprModel.getCompanyCode());

		if (apptInd != null && apptInd.equalsIgnoreCase("A"))
			loaRequestData.setMstrCompanyCode(aprModel.getMstrCompanyCode());
		else if (apptInd != null && apptInd.equalsIgnoreCase("O"))
			loaRequestData.setMstrCompanyCode(aprModel.getCompanyCode());
		//loaRequestData.setMstrCompanyCode(aprModel.getMstrCompanyCode());
		loaRequestData.setMstrAgentId(DAOUtils.getJustifiedString(aprModel.getMstrAgentId().trim().toUpperCase(), 10));
		loaRequestData.setStateCode(appointmentLoaUpdateInput.getStateCode());
		loaRequestData.setStatCompanyCode(appointmentLoaUpdateInput.getStatutoryCompanyCode());
		loaRequestData.setApptType(appointmentLoaUpdateInput.getAppointmentType());
		loaRequestData.setLoaCode(appointmentLoaUpdateInput.getAppointmentLoa());

		List<ApptloaModel> loasList = authorizationAppointmentService.getAppointmentIndex(loaRequestData,
				restParam.getUserContext());
		if (loasList.size() > 0) {
			List<ProducerAppointmentLoaSegment> loaSegList = new ArrayList<ProducerAppointmentLoaSegment>();
			for (ApptloaModel apptloaModel : loasList) {
				ProducerAppointmentLoaSegment producerAppointmentLoaSegment = (ProducerAppointmentLoaSegment) coreService
						.getBean("producerAppointmentLoaSegment");
				producerAppointmentLoaSegment.setOldMstrAgentId(DAOUtils.getJustifiedString(apptloaModel.getMstrAgentId().trim().toUpperCase(), 10));
				producerAppointmentLoaSegment.setOldMstrCompanyCode(apptloaModel.getMstrCompanyCode());
				producerAppointmentLoaSegment.setOldStateCode(apptloaModel.getStateCode());
				producerAppointmentLoaSegment.setOldStatutoryCompanyCode(apptloaModel.getStatCompanyCode());
				producerAppointmentLoaSegment.setOldAppointmentType(apptloaModel.getApptType());
				producerAppointmentLoaSegment.setOldAloaTerminationDate(apptloaModel.getApptLoaTermDt());
				producerAppointmentLoaSegment.setOldAloaCode(apptloaModel.getLoaCode());
				producerAppointmentLoaSegment.setMstrAgentId(DAOUtils.getJustifiedString(apptloaModel.getMstrAgentId().trim().toUpperCase(), 10));
				producerAppointmentLoaSegment.setMstrCompanyCode(apptloaModel.getMstrCompanyCode());
				producerAppointmentLoaSegment.setStateCode(apptloaModel.getStateCode());
				producerAppointmentLoaSegment.setStatutoryCompanyCode(apptloaModel.getStatCompanyCode());
				producerAppointmentLoaSegment.setAppointmentType(apptloaModel.getApptType());
				producerAppointmentLoaSegment.setAloaCode(apptloaModel.getLoaCode());
				producerAppointmentLoaSegment.setUserArea(appointmentLoaUpdateInput.getLoaComment());
				producerAppointmentLoaSegment.setAloaEffectiveDate(apptloaModel.getApptLoaEffDt());
				producerAppointmentLoaSegment.setAloaApptStatus(appointmentLoaUpdateInput.getStatus());
				producerAppointmentLoaSegment.setAloaTerminationReason(appointmentLoaUpdateInput.getTerminationReason());
				producerAppointmentLoaSegment.setLastChangeDate(apptloaModel.getLastChangeDte());
				producerAppointmentLoaSegment.setLastChangeOperator(apptloaModel.getLastChangeOper());
				producerAppointmentLoaSegment.setTimeStamp(format(apptloaModel.getTimeStamp(), apptloaModel.getTimeStamp().getNanos()));
				try {
					if (appointmentLoaUpdateInput.getTerminationDate().trim().equals("")) {
						producerAppointmentLoaSegment
								.setAloaTerminationDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
					} else {
						producerAppointmentLoaSegment.setAloaTerminationDate(
								DateHelper.parseDate9s(appointmentLoaUpdateInput.getTerminationDate(), "yyyyMMdd"));
					}
					producerAppointmentLoaSegment.setApptSubmitDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
					producerAppointmentLoaSegment.setApptCompDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
				} catch (ParseException pex) {
					throw new InternalServerErrorException(pex.getMessage());
				}
				
				producerAppointmentLoaSegment.setApptRequestStatus(appointmentLoaUpdateInput.getRequestStatus());
				producerAppointmentLoaSegment.setRecordType("APPTLOA");
				loaSegList.add(producerAppointmentLoaSegment);
			}
			return loaSegList;
		} else {
			throw new RestServiceException(
					new ErrorDetails("No LOA record found", HttpStatus.BAD_REQUEST));
		}
	}

	private ApptModel fetchAppt(RestServiceParam restParam, AprModel aprModel,
			AppointmentLoaUpdateInput appointmentLoaUpdateInput) throws DataAccessException, BusinessException {
		ApptModel requestData = (ApptModelImpl) coreService.getBean("apptModel");
		String apptInd = getAppointmentIndicator(restParam, aprModel.getCompanyCode());

		if (apptInd != null && apptInd.equalsIgnoreCase("A"))
			requestData.setMstrCompanyCode(aprModel.getMstrCompanyCode());
		else if (apptInd != null && apptInd.equalsIgnoreCase("O"))
			requestData.setMstrCompanyCode(aprModel.getCompanyCode());
		
		//requestData.setMstrCompanyCode(aprModel.getMstrCompanyCode());
		requestData.setMstrAgentId(DAOUtils.getJustifiedString(aprModel.getMstrAgentId().trim().toUpperCase(), 10));
		requestData.setStateCode(appointmentLoaUpdateInput.getStateCode());
		requestData.setStatCompanyCode(appointmentLoaUpdateInput.getStatutoryCompanyCode());
		requestData.setApptType(appointmentLoaUpdateInput.getAppointmentType());

		// Inquires the number of loas corresponding to a particular appointment
		List<ApptModel> apptList = authorizationAppointmentService.getAppointmentList(requestData,
				restParam.getUserContext());
		if (apptList.size() > 0)
			return apptList.get(0);
		else
			return null;
	}

}
