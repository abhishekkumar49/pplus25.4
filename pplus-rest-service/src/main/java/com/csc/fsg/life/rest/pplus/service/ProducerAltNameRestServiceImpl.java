package com.csc.fsg.life.rest.pplus.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.service.ProducerAlternateNameService;
import com.csc.fsg.life.pplus.producer.bo.ProducerAlternateNames;
import com.csc.fsg.life.pplus.producer.bo.ProducerAlternateNamesNameRecords;
import com.csc.fsg.life.rest.exception.ErrorDetails;
import com.csc.fsg.life.rest.exception.RestServiceException;
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.csc.fsg.life.rest.pplus.model.ProducerAltNames;
import com.csc.fsg.life.rest.pplus.model.ProducerAltNamesDeleteInput;
import com.csc.fsg.life.rest.pplus.model.ProducerAltNamesInput;
import com.csc.fsg.life.rest.pplus.response.ProdAltNamesResponse;

/* Modifications : ENH1359 */

@Service
public class ProducerAltNameRestServiceImpl extends PPlusBaseServiceImpl implements ProducerAltNameRestService {

	@Autowired
	private ProducerAlternateNameService producerAlternateNameService = null;
	
	List<ProducerAlternateNamesNameRecords> altNameList = new ArrayList<ProducerAlternateNamesNameRecords>();
	
	boolean isValid = false;

	@Override
	public ProdAltNamesResponse getProducerAltNames(RestServiceParam restParam, String companyCode, String producerId)
			throws DataAccessException, BusinessException {

		ProdAltNamesResponse prodAltNameResponse = null;
		ServiceParam param = restParam.getServiceParam();
		InquiryRequest altNamesInquiryRequest = (InquiryRequest) getBean("inquiryRequest");
		altNamesInquiryRequest.init(restParam.getUserContext());
		altNamesInquiryRequest.setCompanyCode(companyCode);
		altNamesInquiryRequest.setNameId(DAOUtils.getJustifiedString(producerId, 10));
		altNamesInquiryRequest.setNameRecordType(1L);

		ProducerAlternateNames producerAlternateNames = (ProducerAlternateNames) producerAlternateNameService
				.inquire(param, altNamesInquiryRequest);

		prodAltNameResponse = buildData(producerAlternateNames);

		return prodAltNameResponse;

	}

	private ProdAltNamesResponse buildData(ProducerAlternateNames producerAlternateNames) {
		ProdAltNamesResponse prodAltNameResponse = new ProdAltNamesResponse();
		List<ProducerAltNames> prodAltList = new ArrayList<ProducerAltNames>();
		for (ProducerAlternateNamesNameRecords prodAltFetchData : producerAlternateNames
				.getProducerAlternateNamesNameRecords()) {
			ProducerAltNames prodAltRecord = new ProducerAltNames();
			prodAltRecord.setCompanyCode(prodAltFetchData.getCompanyCode());
			prodAltRecord.setFirstName(prodAltFetchData.getFirstName());
			prodAltRecord.setProducerNameType(prodAltFetchData.getAprNameTypeR());
			prodAltRecord.setProducerType(prodAltFetchData.getIndvCorpAgcyInd());
			prodAltRecord.setPrefix(prodAltFetchData.getPrefix());
			prodAltRecord.setMiddleName(prodAltFetchData.getMiddleName());
			prodAltRecord.setLastName(prodAltFetchData.getLastName());
			prodAltRecord.setSuffix(prodAltFetchData.getSuffix());
			prodAltRecord.setCorporateName(prodAltFetchData.getCorporateName());
			prodAltRecord.setLastChangedBy(prodAltFetchData.getLastChgOperator());
			prodAltRecord.setLastChangedDate(prodAltFetchData.getLastChgDate());

			prodAltList.add(prodAltRecord);
		}
		prodAltNameResponse.setProdAltNameList(prodAltList);
		return prodAltNameResponse;
	}
	
	@Override
	public boolean addProducerAltName(RestServiceParam restParam, ProducerAltNamesInput producerAltNamesInput,
			String companyCode, String producerId) throws BusinessException, DataAccessException {
		ProducerAlternateNamesNameRecords producerAlternateNamesNameRecord = (ProducerAlternateNamesNameRecords) getBean(
				"producerAlternateNamesNameRecords");
		boolean status = false;

		try {
			if (validateProducerAltName(restParam, producerAltNamesInput, producerId)) {
				producerAlternateNamesNameRecord = buildInputData(restParam, producerAltNamesInput, producerId,
						companyCode);
				restParam.getUserContext().setCompanyCode(producerAltNamesInput.getCompanyCode().toUpperCase());
				producerAlternateNameService.addProdAltNames(restParam.getServiceParam(),
						producerAlternateNamesNameRecord);
				status = true;
			} else {
				throw new RestServiceException(new ErrorDetails("Invalid Data", HttpStatus.BAD_REQUEST));
			}
		} finally {
			restParam.getUserContext().setProductCode(null);
		}
		return status;

	}

	private boolean validateProducerAltName(RestServiceParam restParam, ProducerAltNamesInput producerAltNamesInput,
			String producerId) {
		boolean isValidData = true;
		if (producerAltNamesInput.getProducerNameType().trim().equals("")) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Please enter a Producer Name Type", HttpStatus.BAD_REQUEST));
		} else if (!validateFieldValueFromAVM(restParam.getUserContext(), ProducerAltNamesInput.class,
				"ProducerNameType", producerAltNamesInput.getProducerNameType())) {
			isValidData = false;
			throw new RestServiceException(new ErrorDetails("Invalid Producer Name Type", HttpStatus.BAD_REQUEST));
		}

		if (producerAltNamesInput.getProducerType().trim().equals("")) {
			isValidData = false;
			throw new RestServiceException(new ErrorDetails("Please enter a Producer Type", HttpStatus.BAD_REQUEST));
		} else if (!validateFieldValueFromAVM(restParam.getUserContext(), ProducerAltNamesInput.class, "ProducerType",
				producerAltNamesInput.getProducerType())) {
			isValidData = false;
			throw new RestServiceException(new ErrorDetails("Invalid Producer Type", HttpStatus.BAD_REQUEST));
		}

		if (producerAltNamesInput.getProducerType() != null && producerAltNamesInput.getProducerType().equals("I")) {
			producerAltNamesInput.setCorporateName("");
			if (producerAltNamesInput.getLastName() == null
					|| producerAltNamesInput.getLastName().trim().equalsIgnoreCase("")) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Please enter a last name", HttpStatus.BAD_REQUEST));
			}
		} else if (producerAltNamesInput.getProducerType() != null
				&& producerAltNamesInput.getProducerType().equals("C")) {
			producerAltNamesInput.setPrefix("");
			producerAltNamesInput.setFirstName("");
			producerAltNamesInput.setMiddleName("");
			producerAltNamesInput.setLastName("");
			producerAltNamesInput.setSuffix("");
			if (producerAltNamesInput.getCorporateName() == null
					|| producerAltNamesInput.getCorporateName().trim().equalsIgnoreCase("")) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Please enter the corporation name", HttpStatus.BAD_REQUEST));
			}
		}
		return isValidData;
	}

	private ProducerAlternateNamesNameRecords buildInputData(RestServiceParam param,
			ProducerAltNamesInput producerAltNamesInput, String producerId, String companyCode)
			throws BusinessException {
		ProducerAlternateNamesNameRecords producerAlternateNamesNameRecord = (ProducerAlternateNamesNameRecords) getBean(
				"producerAlternateNamesNameRecords");
		producerAlternateNamesNameRecord.setCompanyCode(companyCode);
		producerAlternateNamesNameRecord.setRecordId(DAOUtils.getJustifiedString(producerId, 10));
		producerAlternateNamesNameRecord.setRecordType(1L);
		producerAlternateNamesNameRecord.setAprNameType(Long.valueOf(producerAltNamesInput.getProducerNameType()));
		producerAlternateNamesNameRecord.setIndvCorpAgcyInd(producerAltNamesInput.getProducerType());
		if (producerAltNamesInput.getProducerType().equals("I")) {
			producerAlternateNamesNameRecord.setPrefix(producerAltNamesInput.getPrefix());
			producerAlternateNamesNameRecord.setFirstName(producerAltNamesInput.getFirstName());
			producerAlternateNamesNameRecord.setMiddleName(producerAltNamesInput.getMiddleName());
			producerAlternateNamesNameRecord.setLastName(producerAltNamesInput.getLastName());
			producerAlternateNamesNameRecord.setSuffix(producerAltNamesInput.getSuffix());
			producerAlternateNamesNameRecord.setCorporateName("");
		} else if (producerAltNamesInput.getProducerType().equals("C")) {
			producerAlternateNamesNameRecord.setCorporateName(producerAltNamesInput.getCorporateName());
			producerAlternateNamesNameRecord.setPrefix("");
			producerAlternateNamesNameRecord.setFirstName("");
			producerAlternateNamesNameRecord.setMiddleName("");
			producerAlternateNamesNameRecord.setLastName("");
			producerAlternateNamesNameRecord.setSuffix("");
		}
		return producerAlternateNamesNameRecord;
	}

	@Override
	public boolean updateProducerAltName(RestServiceParam restParam, ProducerAltNamesInput producerAltNamesInput,
			String companyCode, String producerId) throws BusinessException, DataAccessException {
		ProducerAlternateNamesNameRecords producerAlternateNamesNameRecord = (ProducerAlternateNamesNameRecords) getBean(
				"producerAlternateNamesNameRecords");
		boolean status = false;

		try {
			if (validateProducerAltName(restParam, producerAltNamesInput, producerId)) {
				inquireProducerNameType(restParam, producerAltNamesInput, producerId, companyCode);
				producerAlternateNamesNameRecord = buildInputData(restParam, producerAltNamesInput, producerId,
						companyCode);

				if (altNameList.size() > 0) {
					for (int i = 0; i < altNameList.size(); i++) {
						ProducerAlternateNamesNameRecords altNameRecord = (ProducerAlternateNamesNameRecords) altNameList
								.get(i);
						producerAlternateNamesNameRecord.setTimeStamp(altNameRecord.getTimeStamp());
					}
				}

				restParam.getUserContext().setCompanyCode(producerAltNamesInput.getCompanyCode().toUpperCase());
				producerAlternateNameService.updateProdAltNames(restParam.getServiceParam(),
						producerAlternateNamesNameRecord);
				status = true;
			} else {
				throw new RestServiceException(new ErrorDetails("Invalid Data", HttpStatus.BAD_REQUEST));
			}
		} finally {
			restParam.getUserContext().setProductCode(null);
		}
		return status;
	}

	public void inquireProducerNameType(RestServiceParam restParam, ProducerAltNamesInput producerAltNamesInput,
			String producerId, String companyCode) throws BusinessException {
		InquiryRequest altNamesInquiryRequest;
		ServiceParam param = restParam.getServiceParam();
		altNamesInquiryRequest = (InquiryRequest) getBean("inquiryRequest");
		altNamesInquiryRequest.init(restParam.getUserContext());
		altNamesInquiryRequest.setCompanyCode(companyCode);
		altNamesInquiryRequest.setNameId(DAOUtils.getJustifiedString(producerId, 10));
		altNamesInquiryRequest.setNameRecordType(1L);

		ProducerAlternateNames producerAlternateNames = (ProducerAlternateNames) producerAlternateNameService
				.inquire(param, altNamesInquiryRequest);
		if (producerAlternateNames != null) {
			for (ProducerAlternateNamesNameRecords prodAltFetchData : producerAlternateNames
					.getProducerAlternateNamesNameRecords()) {
				if (prodAltFetchData.getAprNameTypeR().equalsIgnoreCase(producerAltNamesInput.getProducerNameType())) {
					altNameList.add(prodAltFetchData);
					isValid = true;
					break;
				}
			}

		}
		if (!isValid)
			throw new RestServiceException(
					new ErrorDetails("Producer Alternate Name does not exist", HttpStatus.BAD_REQUEST));

	}
	
	@Override
	public boolean deleteProducerAltNames(RestServiceParam restParam, String decryptedCompanyCode,
			String decryptedProducerId, ProducerAltNamesDeleteInput producerAltNamesDeleteInput)
			throws ServiceManagerException, BusinessException {
		ServiceParam param = restParam.getServiceParam();
		UserContext userContext = restParam.getUserContext();
		boolean status = false;
		try {
			if (producerAltNamesDeleteInput.getProducerNameType().trim().equals("")) {
				throw new RestServiceException(
						new ErrorDetails("Please enter a Producer Name Type", HttpStatus.BAD_REQUEST));
			} else if (!validateFieldValueFromAVM(restParam.getUserContext(), ProducerAltNamesInput.class,
					"ProducerNameType", producerAltNamesDeleteInput.getProducerNameType())) {
				throw new RestServiceException(new ErrorDetails("Invalid Producer Name Type", HttpStatus.BAD_REQUEST));
			}
			InquiryRequest altNamesInquiryRequest;
			altNamesInquiryRequest = (InquiryRequest) getBean("inquiryRequest");
			altNamesInquiryRequest.init(restParam.getUserContext());
			altNamesInquiryRequest.setCompanyCode(decryptedCompanyCode);
			altNamesInquiryRequest.setNameId(DAOUtils.getJustifiedString(decryptedProducerId, 10));
			altNamesInquiryRequest.setNameRecordType(1L);

			ProducerAlternateNames producerAlternateNames = (ProducerAlternateNames) producerAlternateNameService
					.inquire(param, altNamesInquiryRequest);
			if (producerAlternateNames != null) {
				for (ProducerAlternateNamesNameRecords prodAltFetchData : producerAlternateNames
						.getProducerAlternateNamesNameRecords()) {
					if (prodAltFetchData.getAprNameTypeR()
							.equalsIgnoreCase(producerAltNamesDeleteInput.getProducerNameType())) {
						altNameList.add(prodAltFetchData);
					}
				}
			}
			ProducerAlternateNamesNameRecords producerAlternateNamesNameRecord = (ProducerAlternateNamesNameRecords) getBean(
					"producerAlternateNamesNameRecords");
			if (altNameList.size() > 0) {
				for (int i = 0; i < altNameList.size(); i++) {
					ProducerAlternateNamesNameRecords altNameRecord = (ProducerAlternateNamesNameRecords) altNameList
							.get(i);
					producerAlternateNamesNameRecord.setTimeStamp(altNameRecord.getTimeStamp());
				}
			}

			producerAlternateNamesNameRecord.setCompanyCode(decryptedCompanyCode);
			producerAlternateNamesNameRecord.setRecordId(DAOUtils.getJustifiedString(decryptedProducerId, 10));
			producerAlternateNamesNameRecord
					.setAprNameType(Long.valueOf(producerAltNamesDeleteInput.getProducerNameType()));
			producerAlternateNamesNameRecord.setRecordType(1L);
			param.getUserContext().setCompanyCode(decryptedCompanyCode.toUpperCase());
			producerAlternateNameService.deleteProdAltNames(param, producerAlternateNamesNameRecord);
			status = true;
		}

		finally {
			userContext.setProductCode(null);
		}
		return status;
	}
}