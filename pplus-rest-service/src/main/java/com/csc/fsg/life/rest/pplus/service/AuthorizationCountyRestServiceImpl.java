package com.csc.fsg.life.rest.pplus.service;

import java.sql.Timestamp;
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
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.ApptModel;
import com.csc.fsg.life.pplus.arch.bo.ApptModelImpl;
import com.csc.fsg.life.pplus.arch.bo.ApptctyModel;
import com.csc.fsg.life.pplus.arch.bo.ApptctyModelImpl;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.CompModel;
import com.csc.fsg.life.pplus.arch.service.AuthorizationAppointmentService;
import com.csc.fsg.life.pplus.arch.service.DetailedSearchService;
import com.csc.fsg.life.pplus.arch.service.ProducerAuthorizationCountyService;
import com.csc.fsg.life.pplus.producer.bo.ProducerCountyAppointmentSegment;
import com.csc.fsg.life.rest.exception.ErrorDetails;
import com.csc.fsg.life.rest.exception.InternalServerErrorException;
import com.csc.fsg.life.rest.exception.NotFoundException;
import com.csc.fsg.life.rest.exception.RestServiceException;
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.csc.fsg.life.rest.pplus.model.County;
import com.csc.fsg.life.rest.pplus.model.CountyDeleteInput;
import com.csc.fsg.life.rest.pplus.model.CountyInput;
import com.csc.fsg.life.rest.pplus.response.CountyResponse;

/* Modifications: ENH1323 */

@Service
public class AuthorizationCountyRestServiceImpl extends PPlusBaseServiceImpl implements AuthorizationCountyRestService {

	@Autowired
	CoreService coreService = null;

	@Autowired
	private ProducerAuthorizationCountyService authorizationCountyService = null;

	@Autowired
	private AuthorizationAppointmentService authorizationAppointmentService = null;

	@Autowired
	private DetailedSearchService detailedSearchService = null;
	
	private Timestamp timeStampCty;

	public CountyResponse getProducerCountyData(RestServiceParam restParam, String companyCode, String producerId)
			throws BusinessException {
		CountyResponse countyResponse = null;
		String apptInd = null;
		AprModel aprModel = getProducerByCompanyCodeAgentId(restParam, companyCode, producerId);
		if (aprModel != null) {
			// Comp table validation
			apptInd = getAppointmentIndicator(restParam, companyCode);
			ApptctyModel requestData = (ApptctyModelImpl) coreService.getBean("apptctyModel");
			if (apptInd != null && apptInd.equals("O")) {
				requestData.setMstrCompanyCode(aprModel.getCompanyCode());
			} else if (apptInd != null && apptInd.equals("A")) {
				requestData.setMstrCompanyCode(aprModel.getMstrCompanyCode());
			}
			requestData.setMstrAgentId(DAOUtils.getJustifiedString(aprModel.getMstrAgentId().trim().toUpperCase(), 10));
			List<ApptctyModel> indexList = authorizationCountyService.inquireSelectListFromAPPTCTY(requestData,
					restParam.getUserContext());
			countyResponse = buildData(indexList);
		}
		return countyResponse;
	}

	private AprModel getProducerByCompanyCodeAgentId(RestServiceParam restParam, String companyCode, String producerId)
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

	private CountyResponse buildData(List<ApptctyModel> indexList) {
		CountyResponse countyResponse = new CountyResponse();
		List<County> countyList = new ArrayList<County>();
		for (ApptctyModel apptctyModel : indexList) {
			County county = new County();
			county.setApptType(apptctyModel.getApptType());
			county.setCountyCode(apptctyModel.getCountyCode());
			county.setCountyEffDt(apptctyModel.getCountyEffDt());
			county.setCountyStatus(apptctyModel.getCountyStatus());
			county.setCountyTermDt(apptctyModel.getCountyTermDt());
			county.setCountyTermReason(apptctyModel.getCountyTermReason());
			county.setLastChangeDte(apptctyModel.getLastChangeDte());
			county.setLastChangeOper(apptctyModel.getLastChangeOper());
			county.setStatCompanyCode(apptctyModel.getStatCompanyCode());
			county.setStateCode(apptctyModel.getStateCode());
			county.setUserArea(apptctyModel.getUserArea());
			countyList.add(county);
		}
		countyResponse.setCountyList(countyList);
		return countyResponse;
	}
	
	@Override
	public boolean addProducerCountyRecord(RestServiceParam restParam, CountyInput countyInput,
			String decryptedCompanyCode, String decryptedProducerId) throws DataAccessException, BusinessException {
		boolean status = false;
		AprModel aprModel = getProducerByCompanyCodeAgentId(restParam, decryptedCompanyCode, decryptedProducerId);
		String apptInd = null;

		if (aprModel == null)
			throw new NotFoundException("APR not found");
		try {
			ApptctyModel apptCountyRecord = (ApptctyModelImpl) coreService.getBean("apptctyModel");

			if (countyInput != null) {

				if (validate(restParam, countyInput)) {
					apptInd = getAppointmentIndicator(restParam, decryptedCompanyCode);
					if (apptInd != null && apptInd.equals("O")) {
						apptCountyRecord.setMstrCompanyCode(aprModel.getCompanyCode());
					} else if (apptInd != null && apptInd.equals("A")) {
						apptCountyRecord.setMstrCompanyCode(aprModel.getMstrCompanyCode());
					}
					apptCountyRecord.setMstrAgentId(
							DAOUtils.getJustifiedString(aprModel.getMstrAgentId().trim().toUpperCase(), 10));
					apptCountyRecord.setStateCode(countyInput.getStateCode());
					apptCountyRecord.setApptType(countyInput.getAppointmentType());
					apptCountyRecord.setStatCompanyCode(countyInput.getStatutoryCompanyCode());
					apptCountyRecord.setCountyCode(countyInput.getCountyCode());
					apptCountyRecord.setCountyStatus(countyInput.getCountyStatus());
					apptCountyRecord.setCountyTermDt(DateHelper.parseDate9s("99999999", "yyyyMMdd"));

					// validations
					ApptctyModel apptctyModel = authorizationCountyService.getApptctyPrimaryDetails(apptCountyRecord,
							restParam.getUserContext());

					if (apptctyModel != null) {
						throw new RestServiceException(
								new ErrorDetails("Record Already Exists", HttpStatus.BAD_REQUEST));
					}

					ApptModel apptRecord = (ApptModelImpl) coreService.getBean("apptModel");

					if (apptInd != null && apptInd.equalsIgnoreCase("O"))
						apptRecord.setMstrCompanyCode(aprModel.getCompanyCode());
					else if (apptInd != null && apptInd.equalsIgnoreCase("A"))
						apptRecord.setMstrCompanyCode(aprModel.getMstrCompanyCode());

					apptRecord.setMstrAgentId(
							DAOUtils.getJustifiedString(aprModel.getMstrAgentId().trim().toUpperCase(), 10));
					apptRecord.setStateCode(countyInput.getStateCode());
					apptRecord.setStatCompanyCode(countyInput.getStatutoryCompanyCode());
					apptRecord.setApptType(countyInput.getAppointmentType());

					List<ApptModel> apptList = authorizationCountyService.inquireAPPT(apptRecord,
							restParam.getUserContext());

					if (apptList.size() == 0) {
						throw new RestServiceException(
								new ErrorDetails("No appointment exists", HttpStatus.BAD_REQUEST));
					}

					ProducerCountyAppointmentSegment countyApptRecord = (ProducerCountyAppointmentSegment) coreService
							.getBean("producerCountyAppointmentSegment");

					countyApptRecord.setMstrAgentId(aprModel.getMstrAgentId());
					countyApptRecord.setMstrCompanyCode(aprModel.getMstrCompanyCode());
					countyApptRecord.setStateCode(countyInput.getStateCode());
					countyApptRecord.setStatutoryCompanyCode(countyInput.getStatutoryCompanyCode());
					countyApptRecord.setAppointmentType(countyInput.getAppointmentType());
					countyApptRecord.setCountyCode(countyInput.getCountyCode());
					countyApptRecord
							.setCountyEffDate(DateHelper.parseDate9s(countyInput.getCountyEffectiveDate(), "yyyyMMdd"));
					countyApptRecord.setCountyStatus(countyInput.getCountyStatus());
					if (!(countyInput.getCountyStatus().equalsIgnoreCase("T"))) {

						countyApptRecord.setCountyTermDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
						countyApptRecord.setCountyTermReasonCode("");

					} else {
						countyApptRecord.setCountyTermDate(
								DateHelper.parseDate9s(countyInput.getCountyTerminationDate(), "yyyyMMdd"));
						countyApptRecord.setCountyTermReasonCode(countyInput.getCountyTerminationReason());
					}
					countyApptRecord.setUserArea(countyInput.getUserArea());

					restParam.getUserContext().setCompanyCode(decryptedCompanyCode.toUpperCase());
					authorizationCountyService.add(restParam.getServiceParam(), countyApptRecord);
					status = true;
				} else {
					throw new RestServiceException(new ErrorDetails("Invalid Data", HttpStatus.BAD_REQUEST));
				}
			}

		} catch (ParseException e) {
			throw new InternalServerErrorException(e);
		} finally {
			restParam.getUserContext().setProductCode(null);
		}
		return status;
	}

	private boolean validate(RestServiceParam restParam, CountyInput countyInput) throws BusinessObjectException {
		boolean isValidData = true;

		if (countyInput.getStateCode() == null || countyInput.getStateCode().equals("")) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Missing Value in the Field State Code ", HttpStatus.BAD_REQUEST));
		}

		if (countyInput.getStatutoryCompanyCode() == null || countyInput.getStatutoryCompanyCode().equals("")) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Missing Value in the Field Statutory Company Code ", HttpStatus.BAD_REQUEST));
		}

		if (countyInput.getAppointmentType() == null || countyInput.getAppointmentType().equals("")) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Missing Value in the Field Appointment Type ", HttpStatus.BAD_REQUEST));
		}

		if (countyInput.getCountyCode() == null || countyInput.getCountyCode().equals("")) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Missing Value in the Field County Code ", HttpStatus.BAD_REQUEST));
		} else if (!validateFieldValueFromAVM(restParam.getUserContext(), ProducerCountyAppointmentSegment.class,
				"CountyCode", countyInput.getCountyCode())) {
			isValidData = false;
			throw new RestServiceException(new ErrorDetails("Invalid County Code", HttpStatus.BAD_REQUEST));
		}

		if (countyInput.getCountyStatus() != null) {
			if (countyInput.getCountyStatus().equalsIgnoreCase("")
					|| countyInput.getCountyStatus().equalsIgnoreCase(" ")) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Enter a valid value for Status", HttpStatus.BAD_REQUEST));
			}
		}

		if (countyInput.getCountyStatus().equalsIgnoreCase("T")) {
			isValidData = false;
			throw new RestServiceException(new ErrorDetails("Enter a valid value for Status", HttpStatus.BAD_REQUEST));

		}

		return isValidData;
	}
	
	@Override
	public boolean deleteCounty(RestServiceParam restParam, String decryptedCompanyCode, String decryptedProducerId,
			CountyDeleteInput countyDeleteInput) throws ServiceManagerException, BusinessException {

		boolean status = false;
		AprModel aprModel = getProducerByCompanyCodeAgentId(restParam, decryptedCompanyCode, decryptedProducerId);

		ProducerCountyAppointmentSegment countyApptRecord = (ProducerCountyAppointmentSegment) coreService
				.getBean("producerCountyAppointmentSegment");

		String apptInd = getAppointmentIndicator(restParam, decryptedCompanyCode);
		if (apptInd != null && apptInd.equals("O")) {
			countyApptRecord.setMstrCompanyCode(aprModel.getCompanyCode());
		} else if (apptInd != null && apptInd.equals("A")) {
			countyApptRecord.setMstrCompanyCode(aprModel.getMstrCompanyCode());
		}
		countyApptRecord
				.setMstrAgentId(DAOUtils.getJustifiedString(aprModel.getMstrAgentId().trim().toUpperCase(), 10));
		countyApptRecord.setStateCode(countyDeleteInput.getStateCode());
		countyApptRecord.setAppointmentType(countyDeleteInput.getAppointmentType());
		countyApptRecord.setStatutoryCompanyCode(countyDeleteInput.getStatutoryCompanyCode());
		countyApptRecord.setCountyCode(countyDeleteInput.getCountyCode());
		if (countyDeleteInput.getTerminationDate() == null
				|| countyDeleteInput.getTerminationDate().equalsIgnoreCase("")) {

			try {
				countyApptRecord.setCountyTermDate(DateHelper.parseDate("12/31/9999", "mmddyyyy"));
			} catch (ParseException pex) {
				throw new InternalServerErrorException(pex.getMessage());
			}

		} else {
			try {
				countyApptRecord
						.setCountyTermDate(DateHelper.parseDate9s(countyDeleteInput.getTerminationDate(), "yyyyMMdd"));
			} catch (ParseException pex) {
				throw new InternalServerErrorException(pex.getMessage());
			}
		}

		restParam.getUserContext().setCompanyCode(decryptedCompanyCode.toUpperCase());
		authorizationCountyService.delete(restParam.getServiceParam(), countyApptRecord);
		status = true;
		return status;
	}
	
	@Override
	public boolean updateProducerCountyRecord(RestServiceParam restParam, CountyInput countyInput,
			String decryptedCompanyCode, String decryptedProducerId) throws BusinessException {
		ServiceParam param = restParam.getServiceParam();
		boolean status = false;

		String apptInd = null;
		AprModel aprModel = getProducerByCompanyCodeAgentId(restParam, decryptedCompanyCode, decryptedProducerId);
		if (aprModel != null) {
			if (validateForUpdate(restParam, countyInput)) {
				apptInd = getAppointmentIndicator(restParam, decryptedCompanyCode);
				ApptctyModel requestData = (ApptctyModelImpl) coreService.getBean("apptctyModel");
				if (apptInd != null && apptInd.equals("O")) {
					requestData.setMstrCompanyCode(aprModel.getCompanyCode());
				} else if (apptInd != null && apptInd.equals("A")) {
					requestData.setMstrCompanyCode(aprModel.getMstrCompanyCode());
				}

				requestData.setMstrAgentId(
						DAOUtils.getJustifiedString(aprModel.getMstrAgentId().trim().toUpperCase(), 10));
				requestData.setStateCode(countyInput.getStateCode());
				requestData.setStatCompanyCode(countyInput.getStatutoryCompanyCode());
				requestData.setApptType(countyInput.getAppointmentType());
				requestData.setCountyCode(countyInput.getCountyCode());
				try {
					requestData
							.setCountyEffDt(DateHelper.parseDate9s(countyInput.getCountyEffectiveDate(), "yyyyMMdd"));
				} catch (ParseException e1) {
					e1.printStackTrace();
				}

				ApptctyModel responseRecord = authorizationCountyService.getApptctyPrimaryDetailsForAPI(requestData,
						restParam.getUserContext());

				ProducerCountyAppointmentSegment countyApptRecord = (ProducerCountyAppointmentSegment) coreService
						.getBean("producerCountyAppointmentSegment");

				if (responseRecord == null)
					throw new NotFoundException("County Details not found");
				else
					try {
						timeStampCty = responseRecord.getTimeStamp();
						buildCountyDataForUpdate(param, decryptedCompanyCode,
								DAOUtils.getJustifiedString(decryptedProducerId.trim(), 10), responseRecord,
								countyInput, countyApptRecord);
					} catch (ParseException e) {
						e.printStackTrace();
					}

				if (apptInd != null && apptInd.equals("O")) {
					countyApptRecord.setMstrCompanyCode(aprModel.getCompanyCode());
				} else if (apptInd != null && apptInd.equals("A")) {
					countyApptRecord.setMstrCompanyCode(aprModel.getMstrCompanyCode());
				}
				countyApptRecord.setOldMstrAgentId(
						DAOUtils.getJustifiedString(aprModel.getMstrAgentId().trim().toUpperCase(), 10));
				countyApptRecord.setMstrAgentId(
						DAOUtils.getJustifiedString(aprModel.getMstrAgentId().trim().toUpperCase(), 10));

				restParam.getUserContext().setCompanyCode(decryptedCompanyCode.toUpperCase());
				authorizationCountyService.update(restParam.getServiceParam(), countyApptRecord);
				status = true;

			}
		}

		return status;
	}

	private void buildCountyDataForUpdate(ServiceParam param, String companyCode, String producerId,
			ApptctyModel responseRecord, CountyInput countyInput, ProducerCountyAppointmentSegment countyApptRecord)
			throws BusinessException, ParseException {

		countyApptRecord.setOldStateCode(responseRecord.getStateCode());
		countyApptRecord.setOldStatutoryCompanyCode(responseRecord.getStatCompanyCode());

		countyApptRecord.setOldAppointmentType(responseRecord.getApptType());
		countyApptRecord.setOldCountyCode(responseRecord.getCountyCode());
		countyApptRecord.setOldCountyTermDate(responseRecord.getCountyTermDt());
		// setting updated record
		countyApptRecord.setStateCode(countyInput.getStateCode());
		countyApptRecord.setStatutoryCompanyCode(countyInput.getStatutoryCompanyCode());
		countyApptRecord.setAppointmentType(countyInput.getAppointmentType());
		countyApptRecord.setCountyCode(countyInput.getCountyCode());
		countyApptRecord.setTimeStamp(format(timeStampCty, timeStampCty.getNanos()));
		countyApptRecord.setUserArea(countyInput.getUserArea());
		countyApptRecord.setCountyEffDate(DateHelper.parseDate9s(countyInput.getCountyEffectiveDate(), "yyyyMMdd"));

		if (!(countyInput.getCountyStatus().equalsIgnoreCase("T"))) {

			countyApptRecord.setCountyTermDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
			countyApptRecord.setCountyTermReasonCode("");
		} else {
			countyApptRecord
					.setCountyTermDate(DateHelper.parseDate9s(countyInput.getCountyTerminationDate(), "yyyyMMdd"));
			if (validateFieldValueFromAVM(param.getUserContext(), ProducerCountyAppointmentSegment.class, "CountyTermReasonCode",
					countyInput.getCountyTerminationReason()))
				countyApptRecord.setCountyTermReasonCode(countyInput.getCountyTerminationReason());
			else
				throw new RestServiceException(
						new ErrorDetails("Please enter a valid Termination Reason", HttpStatus.BAD_REQUEST));
		}

		countyApptRecord.setCountyStatus(countyInput.getCountyStatus());

	}

	private String format(Date date, int nanos) {
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd-HH.mm.ss");
		return dateFormat.format(date) + "." + String.valueOf(nanos).substring(0, 6);

	}

	private boolean validateForUpdate(RestServiceParam restParam, CountyInput countyInput)
			throws BusinessObjectException {
		boolean isValidData = true;

		if (countyInput.getStateCode() == null || countyInput.getStateCode().equals("")) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Missing Value in the Field State Code ", HttpStatus.BAD_REQUEST));
		}

		if (countyInput.getStatutoryCompanyCode() == null || countyInput.getStatutoryCompanyCode().equals("")) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Missing Value in the Field Statutory Company Code ", HttpStatus.BAD_REQUEST));
		}

		if (countyInput.getAppointmentType() == null || countyInput.getAppointmentType().equals("")) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Missing Value in the Field Appointment Type ", HttpStatus.BAD_REQUEST));
		}

		if (countyInput.getCountyCode() == null || countyInput.getCountyCode().equals("")) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Missing Value in the Field County Code ", HttpStatus.BAD_REQUEST));
		}

		if (countyInput.getCountyStatus() != null) {
			if (countyInput.getCountyStatus().equalsIgnoreCase("")
					|| countyInput.getCountyStatus().equalsIgnoreCase(" ")) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Enter a valid value for Status", HttpStatus.BAD_REQUEST));
			}
		}

		if (countyInput.getCountyStatus().equalsIgnoreCase("T")) {
			if (countyInput.getCountyTerminationDate() == null
					|| countyInput.getCountyTerminationDate().equalsIgnoreCase("")) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails(
						"Termination Date is required when the status is terminated", HttpStatus.BAD_REQUEST));
			}

		}

		if (countyInput.getCountyStatus().equalsIgnoreCase("T")) {
			if (countyInput.getCountyTerminationReason() == null
					|| countyInput.getCountyTerminationReason().equalsIgnoreCase("")) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails(
						"Termination Reason is required when the status is terminated", HttpStatus.BAD_REQUEST));
			}

		}

		if (countyInput.getCountyEffectiveDate() == null || countyInput.getCountyEffectiveDate().equalsIgnoreCase("")) {
			isValidData = false;
			throw new RestServiceException(new ErrorDetails("Invalid effective date", HttpStatus.BAD_REQUEST));
		}
		return isValidData;
	}

}
