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
import com.csc.fsg.life.pplus.arch.bo.FinraModel;
import com.csc.fsg.life.pplus.arch.bo.FinraModelImpl;
import com.csc.fsg.life.pplus.arch.service.ProducerAuthorizationFinraService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.ProducerFinraLicenseSegment;
import com.csc.fsg.life.rest.exception.ErrorDetails;
import com.csc.fsg.life.rest.exception.InternalServerErrorException;
import com.csc.fsg.life.rest.exception.RestServiceException;
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.csc.fsg.life.rest.pplus.model.Finra;
import com.csc.fsg.life.rest.pplus.model.FinraDeleteInput;
import com.csc.fsg.life.rest.pplus.model.FinraInput;
import com.csc.fsg.life.rest.pplus.model.FinraUpdateInput;
import com.csc.fsg.life.rest.pplus.response.FinraResponse;

/* Modifications: ENH1323 */

@Service
public class AuthorizationFinraRestServiceImpl extends PPlusBaseServiceImpl implements AuthorizationFinraRestService{
	
	@Autowired
	CoreService coreService = null;

	@Autowired
	private ProducerAuthorizationFinraService authorizationFinraService = null;
	
	private Timestamp timeStampFinra;
	
	public FinraResponse getProducerFinraData(RestServiceParam restParam, String companyCode, String producerId)
			throws BusinessException {
		FinraResponse finraResponse = null;

		FinraModel requestData = (FinraModelImpl) coreService.getBean("finraModel");
		AprModel aprModel = getProducerByCompanyCodeAgentId(restParam, companyCode, producerId);

		requestData.setMstrCompanyCode(aprModel.getMstrCompanyCode());
		requestData.setMstrAgentId(DAOUtils.getJustifiedString(aprModel.getMstrAgentId().trim().toUpperCase(), 10));
		List<FinraModel> indexList = authorizationFinraService.getFinraIndex(requestData, restParam.getUserContext());
		finraResponse = buildData(indexList);

		return finraResponse;
	}

	private AprModel getProducerByCompanyCodeAgentId(RestServiceParam restParam, String companyCode, String producerId)
			throws DataAccessException, BusinessException {
		AprModel requestData = (AprModel) coreService.getBean("aprModel");
		requestData.setCompanyCode(companyCode);
		requestData.setAgentId(DAOUtils.getJustifiedString(producerId.trim().toUpperCase(), 10));
		AprModel aprResult = null;
		aprResult = authorizationFinraService.inquireAPRByCompanyCodeAgentId(requestData, restParam.getUserContext());

		if (aprResult == null || aprResult.getMstrAgentId() == null) {
			throw new RestServiceException(new ErrorDetails("Producer does not exist", HttpStatus.BAD_REQUEST));
		} else
			return aprResult;

	}

	private FinraResponse buildData(List<FinraModel> indexList) {
		FinraResponse finraResponse = new FinraResponse();
		List<Finra> finraList = new ArrayList<Finra>();
		for (FinraModel finraModel : indexList) {
			Finra finra = new Finra();
			finra.setSeriesCode(finraModel.getFinraSeriesCode());
			finra.setFinraEffDt(finraModel.getFinraEffDt());
			finra.setFinraTermDt(finraModel.getFinraTermDt());
			finra.setFinraTermReason(finraModel.getFinraTermReason());
			finra.setLastChangeDte(finraModel.getLastChangeDte());
			finra.setLastChangeOper(finraModel.getLastChgOperator());
			finra.setUserArea(finraModel.getUserArea());
			finra.setStateCode(finraModel.getStateCode());
			finra.setLicenseNumber(finraModel.getLicenseNumber());
			finraList.add(finra);
		}
		finraResponse.setFinraList(finraList);
		return finraResponse;
	}
	
	@Override
	public boolean deleteFinra(RestServiceParam restParam, String decryptedCompanyCode, String decryptedProducerId,
			FinraDeleteInput finraDeleteInput) throws ServiceManagerException, BusinessException {

		boolean status = false;
		AprModel aprModel = getProducerByCompanyCodeAgentId(restParam, decryptedCompanyCode, decryptedProducerId);

		ProducerFinraLicenseSegment finraRecord = (ProducerFinraLicenseSegment) coreService
				.getBean("producerFinraLicenseSegment");
		finraRecord.setMstrCompanyCode(aprModel.getMstrCompanyCode());
		finraRecord.setMstrAgentId(DAOUtils.getJustifiedString(aprModel.getMstrAgentId().trim().toUpperCase(), 10));
		finraRecord.setStateCode(finraDeleteInput.getStateCode());
		finraRecord.setFinraSeriesCode(new Long(finraDeleteInput.getSeriesCode()));

		if (finraDeleteInput.getTerminationDate() == null
				|| finraDeleteInput.getTerminationDate().equalsIgnoreCase("")) {

			try {
				finraRecord.setFinraTermDate(DateHelper.parseDate("12/31/9999", "mmddyyyy"));
			} catch (ParseException pex) {
				throw new InternalServerErrorException(pex.getMessage());
			}

		} else {
			try {
				finraRecord.setFinraTermDate(DateHelper.parseDate9s(finraDeleteInput.getTerminationDate(), "yyyyMMdd"));
			} catch (ParseException pex) {
				throw new InternalServerErrorException(pex.getMessage());
			}
		}

		restParam.getUserContext().setCompanyCode(decryptedCompanyCode.toUpperCase());
		authorizationFinraService.delete(restParam.getServiceParam(), finraRecord);
		status = true;
		return status;
	}

	@Override
	public boolean addProducerFinraRecord(RestServiceParam restParam, FinraInput finraInput,
			String decryptedCompanyCode, String decryptedProducerId) throws DataAccessException, BusinessException {
		boolean status = false;
		ServiceParam param = restParam.getServiceParam();
		try {
			AprModel aprModel = getProducerByCompanyCodeAgentId(restParam, decryptedCompanyCode, decryptedProducerId);
			ProducerFinraLicenseSegment finraRecord = (ProducerFinraLicenseSegment) coreService
					.getBean("producerFinraLicenseSegment");
			if (validate(restParam, finraInput, aprModel)) {
				finraRecord.setMstrCompanyCode(aprModel.getMstrCompanyCode());
				finraRecord.setMstrAgentId(
						DAOUtils.getJustifiedString(aprModel.getMstrAgentId().trim().toUpperCase(), 10));
				finraRecord.setFinraTermDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
				
				if (validateFieldValueFromAVM(param.getUserContext(), ProducerFinraLicenseSegment.class, "StateCode",
						finraInput.getStateCode()))
					finraRecord.setStateCode(finraInput.getStateCode());
				else
					throw new RestServiceException(
							new ErrorDetails("Please enter valid State Code", HttpStatus.BAD_REQUEST));
				
				if (validateFieldValueFromAVM(param.getUserContext(), ProducerFinraLicenseSegment.class,
						"FinraSeriesCode", finraInput.getFinraSeriesCode()))
					finraRecord.setFinraSeriesCode(new Long(finraInput.getFinraSeriesCode()));
				else
					throw new RestServiceException(
							new ErrorDetails("Please enter valid Series Code", HttpStatus.BAD_REQUEST));
				
				finraRecord.setLicenseNumber(finraInput.getLicenseNumber());
				finraRecord.setFinraEffDate(DateHelper.parseDate9s(finraInput.getEffectiveDate(),"yyyyMMdd"));
				finraRecord.setUserArea(finraInput.getUserArea());

				restParam.getUserContext().setCompanyCode(decryptedCompanyCode.toUpperCase());
				authorizationFinraService.add(restParam.getServiceParam(), finraRecord);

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

	private boolean validate(RestServiceParam restParam, FinraInput finraInput, AprModel aprModel) throws BusinessException {
		boolean isValidData = true;
		if (finraInput.getEffectiveDate().equalsIgnoreCase("")) {
			isValidData = false;
			throw new RestServiceException(new ErrorDetails("Missing Value in the Field Effective Date", HttpStatus.BAD_REQUEST));
		}

		if (finraInput.getFinraSeriesCode().equalsIgnoreCase("")) {
			isValidData = false;
			throw new RestServiceException(new ErrorDetails("Missing Value in the Field Finra Series Code", HttpStatus.BAD_REQUEST));
		}

		if (finraInput.getStateCode().equalsIgnoreCase("")) {
			isValidData = false;
			throw new RestServiceException(new ErrorDetails("Missing Value in the Field State Code", HttpStatus.BAD_REQUEST));
		}

		if (finraInput.getLicenseNumber().equalsIgnoreCase("")) {
			isValidData = false;
			throw new RestServiceException(new ErrorDetails("Missing Value in the Field License Number", HttpStatus.BAD_REQUEST));
		}
		
		return isValidData;
	}
	
	private boolean validateForUpdate(RestServiceParam restParam, FinraUpdateInput finraUpdateInput)
			throws BusinessObjectException {
		boolean validationResult = true;

		if (!finraUpdateInput.getFinraTerminationDate().equalsIgnoreCase("")
				&& !finraUpdateInput.getEffectiveDate().equalsIgnoreCase("")) {
			try {
				if (DateHelper.parseDate9s(finraUpdateInput.getFinraTerminationDate(), "yyyyMMdd")
						.before(DateHelper.parseDate9s(finraUpdateInput.getEffectiveDate(), "yyyyMMdd"))) {
					validationResult = false;
					throw new RestServiceException(new ErrorDetails(
							"Termination Date should be greater than Effective Date", HttpStatus.BAD_REQUEST));
				}
			} catch (ParseException e) {
				e.printStackTrace();
			}
		}
		
		if(!finraUpdateInput.getTerminationReason().equalsIgnoreCase("") && finraUpdateInput.getFinraTerminationDate().equalsIgnoreCase("")){
			validationResult = false;
			throw new RestServiceException(new ErrorDetails("Termination Date is required", HttpStatus.BAD_REQUEST));
		}
		
		if(finraUpdateInput.getTerminationReason().equalsIgnoreCase("") && !finraUpdateInput.getFinraTerminationDate().equalsIgnoreCase("")){
			validationResult = false;
			throw new RestServiceException(new ErrorDetails("Termination reason is required", HttpStatus.BAD_REQUEST));
		}
		
		if (finraUpdateInput.getEffectiveDate().equalsIgnoreCase("")) {
			validationResult = false;
			throw new RestServiceException(new ErrorDetails("Missing Value in the Field Effective Date", HttpStatus.BAD_REQUEST));
		}

		if (finraUpdateInput.getFinraSeriesCode().equalsIgnoreCase("")) {
			validationResult = false;
			throw new RestServiceException(new ErrorDetails("Missing Value in the Field Finra Series Code", HttpStatus.BAD_REQUEST));
		}

		if (finraUpdateInput.getStateCode().equalsIgnoreCase("")) {
			validationResult = false;
			throw new RestServiceException(new ErrorDetails("Missing Value in the Field State Code", HttpStatus.BAD_REQUEST));
		}

		if (finraUpdateInput.getLicenseNumber().equalsIgnoreCase("")) {
			validationResult = false;
			throw new RestServiceException(new ErrorDetails("Missing Value in the Field License Number", HttpStatus.BAD_REQUEST));
		}
		return validationResult;
	}
	
	@Override
	public boolean updateProducerFinraRecord(RestServiceParam restParam, FinraUpdateInput finraUpdateInput,
			String decryptedCompanyCode, String decryptedProducerId) throws BusinessException {
		ServiceParam param = restParam.getServiceParam();
		boolean status = false;

		AprModel aprModel = getProducerByCompanyCodeAgentId(restParam, decryptedCompanyCode, decryptedProducerId);
		if (aprModel != null) {

			if (validateForUpdate(restParam, finraUpdateInput)) {
				FinraModel requestData = (FinraModel) coreService.getBean("finraModel");
				requestData.setMstrCompanyCode(aprModel.getMstrCompanyCode());
				requestData.setMstrAgentId(
						DAOUtils.getJustifiedString(aprModel.getMstrAgentId().trim().toUpperCase(), 10));
				requestData.setFinraSeriesCode(finraUpdateInput.getFinraSeriesCode());
				requestData.setStateCode(finraUpdateInput.getStateCode());
				try {
					if (finraUpdateInput.getOldFinraTerminationDate().equalsIgnoreCase("")) {
						requestData.setFinraTermDt(DateHelper.parseDate9s("99999999", "yyyyMMdd"));

					} else
						requestData.setFinraTermDt(
								DateHelper.parseDate9s(finraUpdateInput.getOldFinraTerminationDate(), "yyyyMMdd"));
				} catch (ParseException e) {
					e.printStackTrace();
				}
				FinraModel finraResponse = authorizationFinraService.getFinraDetails(requestData,(PPlusUserContext) restParam.getUserContext());

				if (finraResponse == null || finraResponse.getMstrAgentId() == null) {
					throw new RestServiceException(new ErrorDetails("Record not Found", HttpStatus.BAD_REQUEST));
				} else {
					String effDate = finraUpdateInput.getEffectiveDate();
					try {
						if(finraResponse.getFinraEffDt().compareTo(DateHelper.parseDate9s(effDate,"yyyyMMdd")) != 0){
							throw new RestServiceException(new ErrorDetails("Record not Found", HttpStatus.BAD_REQUEST));
						}
					} catch (ParseException e1) {
						e1.printStackTrace();
					}
					
					if(!finraResponse.getLicenseNumber().equalsIgnoreCase(finraUpdateInput.getLicenseNumber()))
						throw new RestServiceException(new ErrorDetails("Record not Found", HttpStatus.BAD_REQUEST));
				
					ProducerFinraLicenseSegment finraRecord = (ProducerFinraLicenseSegment) coreService
						.getBean("producerFinraLicenseSegment");
					timeStampFinra = finraResponse.getTimeStamp();
					try {
						buildFinraDataForUpdate(param, decryptedCompanyCode,
								DAOUtils.getJustifiedString(decryptedProducerId.trim(), 10), finraResponse, finraUpdateInput,
								finraRecord);
					} catch (ParseException e) {
						e.printStackTrace();
					}

					finraRecord.setOldMstrCompanyCode(aprModel.getMstrCompanyCode());
					finraRecord.setOldMstrAgentId(
							DAOUtils.getJustifiedString(aprModel.getMstrAgentId().trim().toUpperCase(), 10));

					finraRecord.setMstrCompanyCode(aprModel.getMstrCompanyCode());
					finraRecord.setMstrAgentId(
							DAOUtils.getJustifiedString(aprModel.getMstrAgentId().trim().toUpperCase(), 10));

					restParam.getUserContext().setCompanyCode(decryptedCompanyCode.toUpperCase());
					authorizationFinraService.update(restParam.getServiceParam(), finraRecord);
					status = true;

				}
			}
		}
		return status;
	}

	private void buildFinraDataForUpdate(ServiceParam param, String companyCode, String producerId,
			FinraModel finraResponse, FinraUpdateInput finraUpdateInput, ProducerFinraLicenseSegment finraRecord)
			throws BusinessException, ParseException {
		finraRecord.setOldStateCode(finraResponse.getStateCode());
		finraRecord.setOldFinraSeriesCode(new Long(finraResponse.getFinraSeriesCode()));
		finraRecord.setOldFinraTermDate(finraResponse.getFinraTermDt());
		if (finraUpdateInput.getFinraTerminationDate().equalsIgnoreCase(""))
			try {
				finraRecord.setFinraTermDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
			} catch (ParseException e) {
				e.printStackTrace();
			}
		else
			try {
				finraRecord
						.setFinraTermDate(DateHelper.parseDate9s(finraUpdateInput.getFinraTerminationDate(), "yyyyMMdd"));
			} catch (ParseException e) {
				e.printStackTrace();
			}

		if (validateFieldValueFromAVM(param.getUserContext(), ProducerFinraLicenseSegment.class,
				"FinraTermReasonCode", finraUpdateInput.getTerminationReason()))
			finraRecord.setFinraTermReasonCode(finraUpdateInput.getTerminationReason());
		else
			throw new RestServiceException(
					new ErrorDetails("Please enter valid Termination Code", HttpStatus.BAD_REQUEST));

		if (validateFieldValueFromAVM(param.getUserContext(), ProducerFinraLicenseSegment.class, "StateCode",
				finraUpdateInput.getStateCode()))
			finraRecord.setStateCode(finraUpdateInput.getStateCode());
		else
			throw new RestServiceException(
					new ErrorDetails("Please enter valid State Code", HttpStatus.BAD_REQUEST));

		if (validateFieldValueFromAVM(param.getUserContext(), ProducerFinraLicenseSegment.class,
				"FinraSeriesCode", finraUpdateInput.getFinraSeriesCode()))
			finraRecord.setFinraSeriesCode(new Long(finraUpdateInput.getFinraSeriesCode()));
		else
			throw new RestServiceException(
					new ErrorDetails("Please enter valid Series Code", HttpStatus.BAD_REQUEST));

		finraRecord.setLicenseNumber(finraUpdateInput.getLicenseNumber());
		try {
			finraRecord.setFinraEffDate(DateHelper.parseDate9s(finraUpdateInput.getEffectiveDate(), "yyyyMMdd"));
		} catch (ParseException e) {
			e.printStackTrace();
		}
		
		finraRecord.setUserArea(finraUpdateInput.getUserArea());
		finraRecord.setTimeStamp(format(timeStampFinra, timeStampFinra.getNanos()));
	}

	private String format(Date date, int nanos) {
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd-HH.mm.ss");
		return dateFormat.format(date) + "." + String.valueOf(nanos).substring(0, 6);
	}
}
