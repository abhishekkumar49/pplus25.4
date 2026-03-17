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
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.ContedModel;
import com.csc.fsg.life.pplus.arch.bo.ContedModelImpl;
import com.csc.fsg.life.pplus.arch.service.ProducerAuthorizationContEducationService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.ProducerContEducationSegment;
import com.csc.fsg.life.rest.exception.ErrorDetails;
import com.csc.fsg.life.rest.exception.InternalServerErrorException;
import com.csc.fsg.life.rest.exception.NotFoundException;
import com.csc.fsg.life.rest.exception.RestServiceException;
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.csc.fsg.life.rest.pplus.model.Conted;
import com.csc.fsg.life.rest.pplus.model.ContedDeleteInput;
import com.csc.fsg.life.rest.pplus.model.ContedInput;
import com.csc.fsg.life.rest.pplus.response.ContedResponse;

/* Modifications: ENH1323 */

@Service
public class AuthorizationContedRestServiceImpl extends PPlusBaseServiceImpl implements AuthorizationContedRestService {

	@Autowired
	CoreService coreService = null;

	@Autowired
	private ProducerAuthorizationContEducationService producerAuthorizationContEducationService = null;

	private Timestamp timeStamp;
	
	public ContedResponse getProducerContedData(RestServiceParam restParam, String companyCode, String producerId)
			throws BusinessException {

		ContedResponse contedResponse = null;

		AprModel aprModel = getProducerByCompanyCodeAgentId(restParam, companyCode, producerId);
		if (aprModel != null) {
			ContedModelImpl requestData = new ContedModelImpl();
			requestData.setMstrCompanyCode(aprModel.getMstrCompanyCode());
			requestData.setMstrAgentId(DAOUtils.getJustifiedString(aprModel.getMstrAgentId().trim(), 10).toUpperCase());
			List<ContedModel> indexList = producerAuthorizationContEducationService.getContedIndex(requestData,
					restParam.getUserContext());
			contedResponse = buildData(indexList);
		}
		return contedResponse;
	}

	private AprModel getProducerByCompanyCodeAgentId(RestServiceParam restParam, String companyCode, String producerId)
			throws DataAccessException, BusinessException {
		AprModel request = (AprModel) coreService.getBean("aprModel");
		request.setCompanyCode(companyCode);
		request.setAgentId(DAOUtils.getJustifiedString(producerId.trim().toUpperCase(), 10));
		AprModel aprResult = null;
		aprResult = producerAuthorizationContEducationService.inquireAPRByCompanyCodeAgentId(request,
				restParam.getUserContext());

		if (aprResult == null || aprResult.getMstrAgentId() == null) {
			throw new RestServiceException(new ErrorDetails("Producer does not exist", HttpStatus.BAD_REQUEST));
		} else
			return aprResult;

	}

	private ContedResponse buildData(List<ContedModel> indexList) {
		ContedResponse contedResponse = new ContedResponse();
		List<Conted> contedList = new ArrayList<Conted>();
		for (ContedModel contedModel : indexList) {
			Conted conted = new Conted();
			conted.setState(contedModel.getStateCode());
			conted.setProductTraining(contedModel.getProductTraining());
			conted.setNumberOfHours(contedModel.getCourseHours().toString());
			conted.setEffectiveDate(contedModel.getCeuEffectiveDt());
			conted.setExpirationDate(contedModel.getCeuExpirationDt());
			conted.setRegistrationSubmitDate(contedModel.getRegSubmitDate());
			conted.setRegistrationStatus(contedModel.getRegistrationStatus());
			conted.setCourseCompletionDate(contedModel.getCourCompDate());
			conted.setUserId(contedModel.getUserId());
			conted.setLastChangeDte(contedModel.getLastChangeDte());
			conted.setLastChangeOper(contedModel.getLastChangeOper());
			contedList.add(conted);
		}
		contedResponse.setContedList(contedList);
		return contedResponse;
	}
	
	@Override
	public boolean addProducerCETrainingData(RestServiceParam restParam, ContedInput contedInput,
			String companyCode, String producerId) throws DataAccessException, BusinessException {
		boolean status = false;
		AprModel aprModel = getProducerByCompanyCodeAgentId(restParam, companyCode, producerId);

		if (aprModel == null)
			throw new NotFoundException("APR not found");
		try {
			if (validate(restParam, contedInput)) {

				ProducerContEducationSegment contedRecord = (ProducerContEducationSegment) coreService
						.getBean("producerContEducationSegment");
				contedRecord.setMstrCompanyCode(aprModel.getMstrCompanyCode());
				contedRecord.setMstrAgentId(
						DAOUtils.getJustifiedString(aprModel.getMstrAgentId().trim(), 10).toUpperCase());
				contedRecord.setStateCode(contedInput.getState());
				contedRecord.setProductTraining(contedInput.getProductTraining());
				contedRecord.setCourseHours(new Long(contedInput.getNumberOfHours()));
				contedRecord.setCeuEffectiveDate(DateHelper.parseDate9s(contedInput.getEffectiveDate(), "yyyyMMdd"));
				if (contedInput.getExpirationDate().equalsIgnoreCase(""))
					contedRecord.setCeuExpirationDate(DateHelper.parseDate9s("99991231", "yyyyMMdd"));
				else
					contedRecord
							.setCeuExpirationDate(DateHelper.parseDate9s(contedInput.getExpirationDate(), "yyyyMMdd"));

				if (contedInput.getRegistrationSubmitDate().equalsIgnoreCase(""))
					contedRecord.setRegistrationSubmitDate(DateHelper.parseDate9s("99991231", "yyyyMMdd"));
				else
					contedRecord.setRegistrationSubmitDate(
							DateHelper.parseDate9s(contedInput.getRegistrationSubmitDate(), "yyyyMMdd"));

				contedRecord.setRegistrationStatus(contedInput.getRegistrationStatus());
				if (contedInput.getCourseCompletionDate().equalsIgnoreCase(""))
					contedRecord.setCourseCompletionDate(DateHelper.parseDate9s("99991231", "yyyyMMdd"));
				else
					contedRecord.setCourseCompletionDate(
							DateHelper.parseDate9s(contedInput.getCourseCompletionDate(), "yyyyMMdd"));

				contedRecord.setUserId(contedInput.getUserId());

				restParam.getUserContext().setCompanyCode(companyCode.toUpperCase());
				producerAuthorizationContEducationService.add(restParam.getServiceParam(), contedRecord);
				status = true;
			} else {
				throw new RestServiceException(new ErrorDetails("Invalid Data", HttpStatus.BAD_REQUEST));
			}

		} catch (ParseException e) {
			throw new InternalServerErrorException(e);
		} finally {
			restParam.getUserContext().setProductCode(null);
		}
		return status;

	}

	private boolean validate(RestServiceParam restParam, ContedInput contedInput) throws BusinessObjectException {
		boolean isValidData = true;
		if (contedInput.getEffectiveDate() == null || contedInput.getEffectiveDate().equalsIgnoreCase("")) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Missing Value in the Field Effective Date ", HttpStatus.BAD_REQUEST));
		}

		if (contedInput.getState() == null || contedInput.getState().equalsIgnoreCase("")) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Missing Value in the Field State", HttpStatus.BAD_REQUEST));
		} else if (!validateFieldValueFromAVM(restParam.getUserContext(), ProducerContEducationSegment.class,
				"StateCode", contedInput.getState())) {
			isValidData = false;
			throw new RestServiceException(new ErrorDetails("Invalid State Code", HttpStatus.BAD_REQUEST));
		}

		if (contedInput.getProductTraining() == null || contedInput.getProductTraining().equalsIgnoreCase("")) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Missing Value in the Field Product Training", HttpStatus.BAD_REQUEST));
		} else if (!validateFieldValueFromAVM(restParam.getUserContext(), ProducerContEducationSegment.class,
				"ProductTraining", contedInput.getProductTraining())) {
			isValidData = false;
			throw new RestServiceException(new ErrorDetails("Invalid Product Training", HttpStatus.BAD_REQUEST));
		}

		if (contedInput.getNumberOfHours() == null || contedInput.getNumberOfHours().equalsIgnoreCase("")) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Missing Value in the Field No. Of Hours", HttpStatus.BAD_REQUEST));
		} else if (!contedInput.getNumberOfHours().equalsIgnoreCase("")) {
			int noOfHours = 0;
			noOfHours = Integer.parseInt(contedInput.getNumberOfHours());
			if (noOfHours < 0 || noOfHours > 99) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Invalid No. Of Hours", HttpStatus.BAD_REQUEST));
			}
		}

		if (!contedInput.getEffectiveDate().equalsIgnoreCase("")
				&& !contedInput.getExpirationDate().equalsIgnoreCase("")) {
			Date effDate = null;
			try {
				effDate = DateHelper.parseDate9s(contedInput.getEffectiveDate(), "yyyyMMdd");
			} catch (ParseException e) {
				e.printStackTrace();
			}
			Date expDate = null;
			try {
				expDate = DateHelper.parseDate9s(contedInput.getExpirationDate(), "yyyyMMdd");
			} catch (ParseException e) {
				e.printStackTrace();
			}
			if (expDate.before(effDate)) {
				throw new RestServiceException(new ErrorDetails("Invalid Date", HttpStatus.BAD_REQUEST));
			}
		}

		if (!contedInput.getRegistrationStatus().equalsIgnoreCase("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), ProducerContEducationSegment.class,
					"RegistrationStatus", contedInput.getRegistrationStatus())) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Invalid Registration Status", HttpStatus.BAD_REQUEST));
			}
		}
		return isValidData;
	}
	
	@Override
	public boolean updateProducerCETrainingRecord(RestServiceParam restParam, ContedInput contedInput,
			String companyCode, String producerId) throws BusinessException {
		ServiceParam param = restParam.getServiceParam();
		boolean status = false;

		AprModel aprModel = getProducerByCompanyCodeAgentId(restParam, companyCode, producerId);
		try {
			if (aprModel != null) {
				if (validate(restParam, contedInput)) {

					ContedModelImpl requestData = new ContedModelImpl();
					requestData.setMstrCompanyCode(aprModel.getMstrCompanyCode());
					requestData.setMstrAgentId(
							DAOUtils.getJustifiedString(aprModel.getMstrAgentId().trim(), 10).toUpperCase());
					requestData.setStateCode(contedInput.getState());
					requestData.setProductTraining(contedInput.getProductTraining());
					requestData.setCeuEffectiveDt(DateHelper.parseDate9s(contedInput.getEffectiveDate(), "yyyyMMdd"));
					ContedModel responseRecord = producerAuthorizationContEducationService.getContedDetails(requestData,
							(PPlusUserContext) restParam.getUserContext());

					if (responseRecord.getMstrAgentId() == null)
						throw new NotFoundException("CE/Training Record not found");
					else {

						ProducerContEducationSegment contedRecord = (ProducerContEducationSegment) coreService
								.getBean("producerContEducationSegment");
						contedRecord.setMstrCompanyCode(aprModel.getMstrCompanyCode());
						contedRecord.setMstrAgentId(
								DAOUtils.getJustifiedString(aprModel.getMstrAgentId().trim(), 10).toUpperCase());
						contedRecord.setStateCode(contedInput.getState());
						contedRecord.setProductTraining(contedInput.getProductTraining());
						contedRecord.setCourseHours(new Long(contedInput.getNumberOfHours()));
						contedRecord.setCeuEffectiveDate(
								DateHelper.parseDate9s(contedInput.getEffectiveDate(), "yyyyMMdd"));
						if (contedInput.getExpirationDate().equalsIgnoreCase(""))
							contedRecord.setCeuExpirationDate(DateHelper.parseDate9s("99991231", "yyyyMMdd"));
						else
							contedRecord.setCeuExpirationDate(
									DateHelper.parseDate9s(contedInput.getExpirationDate(), "yyyyMMdd"));

						if (contedInput.getRegistrationSubmitDate().equalsIgnoreCase(""))
							contedRecord.setRegistrationSubmitDate(DateHelper.parseDate9s("99991231", "yyyyMMdd"));
						else
							contedRecord.setRegistrationSubmitDate(
									DateHelper.parseDate9s(contedInput.getRegistrationSubmitDate(), "yyyyMMdd"));

						contedRecord.setRegistrationStatus(contedInput.getRegistrationStatus());
						if (contedInput.getCourseCompletionDate().equalsIgnoreCase(""))
							contedRecord.setCourseCompletionDate(DateHelper.parseDate9s("99991231", "yyyyMMdd"));
						else
							contedRecord.setCourseCompletionDate(
									DateHelper.parseDate9s(contedInput.getCourseCompletionDate(), "yyyyMMdd"));

						contedRecord.setUserId(contedInput.getUserId());
						timeStamp = responseRecord.getTimeStamp();
						contedRecord.setTimeStamp(format(timeStamp, timeStamp.getNanos()));
						contedRecord.setOldMstrCompanyCode(responseRecord.getMstrCompanyCode());
						contedRecord.setOldMstrAgentId(DAOUtils.getJustifiedString(responseRecord.getMstrAgentId().trim(), 10).toUpperCase());
						contedRecord.setOldProductTraining(responseRecord.getProductTraining());
						contedRecord.setOldStateCode(responseRecord.getStateCode());
						contedRecord.setOldCeuEffectiveDate(responseRecord.getCeuEffectiveDt());
						restParam.getUserContext().setCompanyCode(companyCode.toUpperCase());
						producerAuthorizationContEducationService.update(param, contedRecord);
						status = true;
					}
				}
			}
		} catch (ParseException e) {
			throw new InternalServerErrorException(e);
		} finally {
			restParam.getUserContext().setProductCode(null);
		}
		return status;      

	}

	private String format(Date date, int nanos) {
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd-HH.mm.ss");
		return dateFormat.format(date) + "." + String.valueOf(nanos).substring(0, 6);

	}

	@Override
	public boolean deleteCETrainingRecord(RestServiceParam restParam, String decryptedCompanyCode, String decryptedProducerId,
			ContedDeleteInput contedDeleteInput) throws ServiceManagerException, BusinessException {

		boolean status = false;
		AprModel aprModel = getProducerByCompanyCodeAgentId(restParam, decryptedCompanyCode, decryptedProducerId);

		ProducerContEducationSegment contedRecord = (ProducerContEducationSegment) coreService
				.getBean("producerContEducationSegment");

		
		contedRecord.setMstrCompanyCode(aprModel.getMstrCompanyCode());
		contedRecord
				.setMstrAgentId(DAOUtils.getJustifiedString(aprModel.getMstrAgentId().trim().toUpperCase(), 10));
		
		if (contedDeleteInput.getEffectiveDate() == null || contedDeleteInput.getEffectiveDate().equalsIgnoreCase("")) {
			throw new RestServiceException(
					new ErrorDetails("Missing Value in the Field Effective Date ", HttpStatus.BAD_REQUEST));
		}
		else {
			try {
				contedRecord.setCeuEffectiveDate(DateHelper.parseDate9s(contedDeleteInput.getEffectiveDate(), "yyyyMMdd"));
			} catch (BusinessObjectException e) {
				e.printStackTrace();
			} catch (ParseException e) {
				e.printStackTrace();
			}
		}

		boolean isvalidState = true;
		if (contedDeleteInput.getState() == null || contedDeleteInput.getState().equalsIgnoreCase("")) {
			isvalidState = false;
			throw new RestServiceException(
					new ErrorDetails("Missing Value in the Field State", HttpStatus.BAD_REQUEST));
		} else if (!validateFieldValueFromAVM(restParam.getUserContext(), ProducerContEducationSegment.class,
				"StateCode", contedDeleteInput.getState())) {
				isvalidState = false;
				throw new RestServiceException(new ErrorDetails("Invalid State Code", HttpStatus.BAD_REQUEST));
		}
		if(isvalidState)
			contedRecord.setStateCode(contedDeleteInput.getState());
		
		boolean isValidPT = true;
		if (contedDeleteInput.getProductTraining() == null || contedDeleteInput.getProductTraining().equalsIgnoreCase("")) {
			isValidPT = false;
			throw new RestServiceException(
					new ErrorDetails("Missing Value in the Field Product Training", HttpStatus.BAD_REQUEST));
		} else if (!validateFieldValueFromAVM(restParam.getUserContext(), ProducerContEducationSegment.class,
				"ProductTraining", contedDeleteInput.getProductTraining())) {
			isValidPT = false;
			throw new RestServiceException(new ErrorDetails("Invalid Product Training", HttpStatus.BAD_REQUEST));
		}
		if(isValidPT)
			contedRecord.setProductTraining(contedDeleteInput.getProductTraining());
		
		restParam.getUserContext().setCompanyCode(decryptedCompanyCode.toUpperCase());
		producerAuthorizationContEducationService.delete(restParam.getServiceParam(), contedRecord);
		status = true;
		return status;
	}
	
}
