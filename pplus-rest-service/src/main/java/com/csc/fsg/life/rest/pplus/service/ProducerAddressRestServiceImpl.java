package com.csc.fsg.life.rest.pplus.service;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.service.OfficeMaintenanceMultiAddressService;
import com.csc.fsg.life.pplus.arch.service.ProducerDemographicsService;
import com.csc.fsg.life.pplus.producer.bo.AddressDetail;
import com.csc.fsg.life.pplus.producer.bo.AddressMain;
import com.csc.fsg.life.pplus.producer.bo.AddressMainAgentAddress;
import com.csc.fsg.life.pplus.producer.copyobject.AddressMainCopyObject;
import com.csc.fsg.life.rest.exception.ErrorDetails;
import com.csc.fsg.life.rest.exception.NotFoundException;
import com.csc.fsg.life.rest.exception.RestServiceException;
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.csc.fsg.life.rest.pplus.model.Address;
import com.csc.fsg.life.rest.pplus.model.ProducerAddressInput;
import com.csc.fsg.life.rest.pplus.response.ProducerAddressResponse;
import com.csc.fsg.life.rest.util.RestDateHelper;

/* Modifications: ENH1332 */

@Service
public class ProducerAddressRestServiceImpl extends PPlusBaseServiceImpl implements ProducerAddressRestService {

	@Autowired
	CoreService coreService = null;

	@Autowired
	protected OfficeMaintenanceMultiAddressService multiAddressService;

	@Autowired
	protected ProducerDemographicsService producerDemographicsService;

	public ProducerAddressResponse getProducerAddresses(RestServiceParam restParam, String companyCode,
			String producerId) throws BusinessException {

		ServiceParam param = restParam.getServiceParam();
		UserContext userContext = param.getUserContext();

		InquiryRequest inquiryRequest = (InquiryRequest) coreService.getBean("inquiryRequest");
		inquiryRequest.init(userContext);
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setAddressId(producerId);
		// inquiryRequest.setAgencyId(producerId);
		inquiryRequest.setAddressRecordType(Long.valueOf("01"));

		AddressMain addressMain = (AddressMainCopyObject) multiAddressService.inquireAddresses(param, inquiryRequest);

		if (addressMain == null || addressMain.getAddressMainAgentAddress() == null
				|| addressMain.getAddressMainAgentAddress().size() == 0)
			throw new NotFoundException("Address List Details not found");

		try {
			// Product Code is required for construction of AVM keys
			userContext.setProductCode("C");

			ProducerAddressResponse addressResource = new ProducerAddressResponse();
			List<Address> addressList = new ArrayList<Address>();

			for (AddressMainAgentAddress addressMainAgentAddress : addressMain.getAddressMainAgentAddress()) {

				Address address = new Address();
				//address.setAddressId(addressMainAgentAddress.getAddressId());
				address.setAddressLine1(addressMainAgentAddress.getAddressLine1());
				address.setAddressLine2(addressMainAgentAddress.getAddressLine2());
				address.setAddressLine3(addressMainAgentAddress.getAddressLine3());
				address.setAddressLine4(addressMainAgentAddress.getAddressLine4());
				address.setAddressType(addressMainAgentAddress.getAddressType());

				address.setCityCode(addressMainAgentAddress.getCityCode());
				//address.setCompanyCode(addressMainAgentAddress.getCompanyCode());
				address.setCountryCode(addressMainAgentAddress.getCountryCode());

				address.setPhysicalRefInd(addressMainAgentAddress.getPhysicalRefInd());
				address.setRecordType(addressMainAgentAddress.getRecordType());

				address.setStateCode(addressMainAgentAddress.getStateCode());
				if (addressMainAgentAddress.getZipSuffix() != null && !addressMainAgentAddress.getZipSuffix().isEmpty())
					address.setZip(addressMainAgentAddress.getZipPrefix() + addressMainAgentAddress.getZipSuffix());
				else
					address.setZip(addressMainAgentAddress.getZipPrefix());

				//address.setTimeStamp(addressMainAgentAddress.getTimeStamp());
				addressList.add(address);
			}
			addressResource.setAddressList(addressList);

			return addressResource;

		} finally {
			userContext.setProductCode(null);
		}
	}

	public boolean addAddress(RestServiceParam restParam,String companyCode, String producerId, ProducerAddressInput producerAddress) throws BusinessException {
		ServiceParam param = restParam.getServiceParam();
		UserContext userContext = param.getUserContext();
		boolean counter = false;
		try {
			AddressDetail addressDetail = (AddressDetail) coreService.getBean("addressDetail");
			buildServiceInput(param, addressDetail, producerAddress, companyCode, DAOUtils.getJustifiedString(producerId.trim(), 10));
			if (addressDetail.getCountryCode().equals(null) == true && addressDetail.getCountryCode().isEmpty()) {
				throw new NotFoundException("Please enter a valid country code");
			} else if (addressDetail.getCompanyCode().equals(null) == true
					&& addressDetail.getCompanyCode().isEmpty()) {
				throw new NotFoundException("Please enter a valid company code");
			} else if (addressDetail.getZipPostalCode().equals(null) == true
					&& addressDetail.getZipPostalCode().isEmpty()) {
				throw new NotFoundException("Please enter a valid zip");
			} else {

				addressDetail.setLastChgOperator(param.getUserContext().getUserId());
				param.getUserContext().setCompanyCode(addressDetail.getCompanyCode());
				multiAddressService.add(param, addressDetail);
				counter = true;
				return counter;
			}
		} finally {
			userContext.setProductCode(null);
		}
	}

	public boolean updateAddress(RestServiceParam restParam, String companyCode, String producerId,
			ProducerAddressInput producerAddress) throws BusinessException {
		ServiceParam param = restParam.getServiceParam();
		UserContext userContext = param.getUserContext();
		boolean counter = false;
		try {
			InquiryRequest inquiryRequest = (InquiryRequest) coreService.getBean("inquiryRequest");
			inquiryRequest.init(userContext);
			/*if (companyCode.equals(null) == true
					&& companyCode.isEmpty())
				throw new NotFoundException("Enter a valid company code");*/
			inquiryRequest.setCompanyCode(companyCode);
			inquiryRequest.setAddressId(DAOUtils.getJustifiedString(producerId.trim() , 10));
			inquiryRequest.setAddressType(Long.parseLong(producerAddress.getAddressType()));
			inquiryRequest.setAddressRecordType(Long.valueOf("01"));

			AddressDetail addressDetail = (AddressDetail) producerDemographicsService.inquire(param, inquiryRequest);
			if (addressDetail == null)
				throw new NotFoundException("Address List Details not found");
			else
				buildEditServiceInput(param,companyCode,DAOUtils.getJustifiedString(producerId.trim() , 10), addressDetail, producerAddress);
			if (addressDetail.getCountryCode().equals(null) == true && addressDetail.getCountryCode().isEmpty())
				throw new NotFoundException("Enter a valid country code");
			if (addressDetail.getZipPostalCode().equals(null) == true
					&& addressDetail.getZipPostalCode().isEmpty())
				throw new NotFoundException("Enter a valid zip");
			addressDetail.setLastChgOperator(param.getUserContext().getUserId());
			param.getUserContext().setCompanyCode(addressDetail.getCompanyCode().toUpperCase());
			addressDetail.setLastChgOperator(param.getUserContext().getUserId());
			producerDemographicsService.update(param, addressDetail);
			counter = true;
			return counter;
		} finally {
			userContext.setProductCode(null);
		}
	}

	public boolean deleteAddress(RestServiceParam restParam, String companyCode, String producerId, Long addressType)
			throws BusinessException {
		ServiceParam param = restParam.getServiceParam();
		UserContext userContext = param.getUserContext();
		boolean counter = false;
		try {
			InquiryRequest inquiryRequest = (InquiryRequest) coreService.getBean("inquiryRequest");
			inquiryRequest.init(userContext);
			inquiryRequest.setCompanyCode(companyCode);
			inquiryRequest.setAddressId(producerId);
			inquiryRequest.setAddressType(addressType);
			inquiryRequest.setAddressRecordType(Long.valueOf("01"));

			AddressDetail addressDetail = (AddressDetail) producerDemographicsService.inquire(param, inquiryRequest);
			if (addressDetail == null)
				throw new NotFoundException("Address List Details not found");
			else
				// perform the delete here

				param.getUserContext().setCompanyCode(addressDetail.getCompanyCode().toUpperCase());
			producerDemographicsService.delete(param, addressDetail);
			counter = true;
			return counter;
		} finally {
			userContext.setProductCode(null);
		}
	}

	private void buildServiceInput(ServiceParam param, AddressDetail addressDetail, ProducerAddressInput producerAddress, String companyCode, String agentId)
			throws BusinessException {
		if (agentId != null && !agentId.trim().equals(""))
			addressDetail.setAddressId(agentId);
		else
			addressDetail.setAddressId("");

		if (companyCode != null && !companyCode.trim().equals(""))
			addressDetail.setCompanyCode(companyCode);
		else
			addressDetail.setCompanyCode("");

		if (producerAddress.getCountryCode() == null && producerAddress.getCountryCode().isEmpty())
			addressDetail.setCountryCode("");
		else {
			if (validateFieldValueFromAVM(param.getUserContext(), AddressDetail.class, "CountryCode",
					producerAddress.getCountryCode()))
				addressDetail.setCountryCode(producerAddress.getCountryCode());
			else
				throw new RestServiceException(
						new ErrorDetails("Please enter a valid Country Code", HttpStatus.BAD_REQUEST));
		}

		if (producerAddress.getAddressLine1() == null && producerAddress.getAddressLine1().isEmpty())
			addressDetail.setAddressLine1("");
		else
			addressDetail.setAddressLine1(producerAddress.getAddressLine1());

		if (producerAddress.getAddressLine2() == null && producerAddress.getAddressLine2().isEmpty())
			addressDetail.setAddressLine2("");
		else
			addressDetail.setAddressLine2(producerAddress.getAddressLine2());
		if (producerAddress.getAddressLine3() == null && producerAddress.getAddressLine3().isEmpty())
			addressDetail.setAddressLine3("");
		else
			addressDetail.setAddressLine3(producerAddress.getAddressLine3());

		if (producerAddress.getAddressLine4() == null && producerAddress.getAddressLine4().isEmpty())
			addressDetail.setAddressLine4("");
		else
			addressDetail.setAddressLine4(producerAddress.getAddressLine4());

		if (producerAddress.getAddressType().toString().length() != 2) {
			String addressType = "0" + producerAddress.getAddressType();
			if (producerAddress.getAddressType() != null) {
				if (validateFieldValueFromAVM(param.getUserContext(), AddressMainAgentAddress.class, "AddressTypeR",
						addressType))
					addressDetail.setAddressType(Long.parseLong(addressType));
				else
					throw new RestServiceException(
							new ErrorDetails("Please enter a valid Address Type", HttpStatus.BAD_REQUEST));
			}
		} else {
			if (producerAddress.getAddressType() != null)
				if (validateFieldValueFromAVM(param.getUserContext(), AddressMainAgentAddress.class, "AddressTypeR",
						producerAddress.getAddressType()))
					addressDetail.setAddressType(Long.parseLong(producerAddress.getAddressType()));
				else
					throw new RestServiceException(
							new ErrorDetails("Please enter a valid Address Type", HttpStatus.BAD_REQUEST));
		}

		if (producerAddress.getEffectiveDate() != null && !producerAddress.getEffectiveDate().isEmpty()) {
			try {
				addressDetail.setEffectiveDate(RestDateHelper.toDate(producerAddress.getEffectiveDate()));
			} catch (ParseException e) {
				throw new RestServiceException(
						new ErrorDetails("Please enter a valid  date  format", HttpStatus.BAD_REQUEST));
			}
		} else {
			throw new RestServiceException(
					new ErrorDetails("Please enter a valid Effective date", HttpStatus.BAD_REQUEST));
		}

		if (producerAddress.getPhysicalRefInd() == null && producerAddress.getPhysicalRefInd().isEmpty())
			addressDetail.setPhysicalRefer("");
		else
			addressDetail.setPhysicalRefer(producerAddress.getPhysicalRefInd());

		if (producerAddress.getStateCode() == null && producerAddress.getStateCode().isEmpty())
			addressDetail.setStateCode("");
		else {
			if (validateFieldValueFromAVM(param.getUserContext(), AddressDetail.class, "StateCode",
					producerAddress.getStateCode()))
				addressDetail.setStateCode(producerAddress.getStateCode());
			else
				throw new RestServiceException(
						new ErrorDetails("Please enter a valid State Code", HttpStatus.BAD_REQUEST));
		}

		// if (producerAddress.getZip() == null ||
		// producerAddress.getZip().trim().equals("")||!(
		// producerAddress.getZip().length()== 5))
		if (producerAddress.getZip() == null && producerAddress.getZip().isEmpty())
			addressDetail.setZipPostalCode("");
		else
			addressDetail.setZipPostalCode(producerAddress.getZip());

		if (producerAddress.getCityCode() == null && producerAddress.getCityCode().isEmpty())
			addressDetail.setCityCode("");
		else
			addressDetail.setCityCode(producerAddress.getCityCode());

		addressDetail.setInvalidAddInd("N");
		addressDetail.setRecordType(Long.valueOf("1"));
		addressDetail.setReferAddressId("");
		addressDetail.setReferAddressType(Long.valueOf("0"));
		addressDetail.setReferCompCode("");
		addressDetail.setReferRecordType(Long.valueOf("0"));

	}

	private void buildEditServiceInput(ServiceParam param,String companyCode, String producerId, AddressDetail addressDetail, ProducerAddressInput producerAddress)
			throws BusinessException {
		if (producerAddress.getAddressType().equals(null)) {
			addressDetail.setAddressType(null);
		} else {
			if (Long.parseLong(producerAddress.getAddressType()) == addressDetail.getAddressType())
				addressDetail.setAddressType(addressDetail.getAddressType());
		}

		if (producerAddress.getAddressLine1().equals(null) && producerAddress.getAddressLine1().equals("")) {
			addressDetail.setAddressLine1("");
		} else {
			if (producerAddress.getAddressLine1() != addressDetail.getAddressLine1())
				addressDetail.setAddressLine1(producerAddress.getAddressLine1());
			else
				addressDetail.setAddressLine1(addressDetail.getAddressLine1());
		}

		if (producerAddress.getAddressLine2().equals(null) && producerAddress.getAddressLine2().equals("")) {
			addressDetail.setAddressLine2("");
		} else {

			if (producerAddress.getAddressLine2() != addressDetail.getAddressLine2())
				addressDetail.setAddressLine2(producerAddress.getAddressLine2());
			else
				addressDetail.setAddressLine2(addressDetail.getAddressLine2());
		}

		if (producerAddress.getAddressLine3().equals(null) && producerAddress.getAddressLine3().equals("")) {
			addressDetail.setAddressLine3("");
		} else {

			if (producerAddress.getAddressLine3() != addressDetail.getAddressLine3())
				addressDetail.setAddressLine3(producerAddress.getAddressLine3());
			else
				addressDetail.setAddressLine3(addressDetail.getAddressLine3());
		}
		if (producerAddress.getAddressLine4().equals(null) && producerAddress.getAddressLine4().equals("")) {
			addressDetail.setAddressLine4("");

		} else {
			if (producerAddress.getAddressLine4() != addressDetail.getAddressLine4())
				addressDetail.setAddressLine4(producerAddress.getAddressLine4());
			else
				addressDetail.setAddressLine4(addressDetail.getAddressLine4());

		}
		if (producerAddress.getCityCode().equals(null) && producerAddress.getCityCode().equals("")) {
			addressDetail.setCityCode("");
		} else {
			if (producerAddress.getCityCode() != addressDetail.getCityCode())
				addressDetail.setCityCode(producerAddress.getCityCode());
			else
				addressDetail.setCityCode(addressDetail.getCityCode());
		}
		if (producerAddress.getCountryCode().equals(null) && producerAddress.getCountryCode().equals("")) {
			addressDetail.setCountryCode("");
		} else {
			if (producerAddress.getCountryCode() != addressDetail.getCountryCode()) {
				if (validateFieldValueFromAVM(param.getUserContext(), AddressDetail.class, "CountryCode",
						producerAddress.getCountryCode()))
					addressDetail.setCountryCode(producerAddress.getCountryCode());
				else
					throw new RestServiceException(
							new ErrorDetails("Please enter a valid Country Code", HttpStatus.BAD_REQUEST));
			} else
				addressDetail.setCountryCode(addressDetail.getCountryCode());

		}

		if (producerAddress.getEffectiveDate() != null && !producerAddress.getEffectiveDate().isEmpty()) {
			try {
				addressDetail.setEffectiveDate(RestDateHelper.toDate(producerAddress.getEffectiveDate()));
			} catch (ParseException e) {
				throw new RestServiceException(
						new ErrorDetails("Please enter a valid  date  format", HttpStatus.BAD_REQUEST));
			}
		} else {
			addressDetail.setEffectiveDate(addressDetail.getEffectiveDate());
		}

		if (producerAddress.getPhysicalRefInd().equals(null) && producerAddress.getPhysicalRefInd().equals("")) {
			addressDetail.setPhysicalRefer("");
		} else {
			if (producerAddress.getPhysicalRefInd() != addressDetail.getPhysicalRefer())
				addressDetail.setPhysicalRefer(producerAddress.getPhysicalRefInd());
			else
				addressDetail.setPhysicalRefer(addressDetail.getPhysicalRefer());

		}
		if (producerAddress.getStateCode().equals(null) && producerAddress.getStateCode().equals("")) {
			addressDetail.setStateCode("");
		} else {
			if (producerAddress.getStateCode() != addressDetail.getStateCode()) {
				if (validateFieldValueFromAVM(param.getUserContext(), AddressDetail.class, "StateCode",
						producerAddress.getStateCode()))
					addressDetail.setStateCode(producerAddress.getStateCode());
				else
					throw new RestServiceException(
							new ErrorDetails("Please enter a valid State Code", HttpStatus.BAD_REQUEST));
			} else
				addressDetail.setStateCode(addressDetail.getStateCode());
		}

		addressDetail.setLastChgDate(new Date());

		if (producerAddress.getZip().equals(null) && producerAddress.getZip().equals("")) {
			addressDetail.setZipPostalCode("");
		} else {
			if (producerAddress.getZip() != addressDetail.getZipPostalCode())
				addressDetail.setZipPostalCode(producerAddress.getZip());
			else
				addressDetail.setZipPostalCode(addressDetail.getZipPostalCode());
		}
		if (addressDetail.getInvalidAddInd() == "Y" || addressDetail.getInvalidAddInd() == "N") {
			addressDetail.setInvalidAddInd(addressDetail.getInvalidAddInd());
		} else {
			addressDetail.setInvalidAddInd("N");
		}
	
		addressDetail.setInvalidAddInd("N");
		addressDetail.setRecordType(Long.valueOf("1"));
		addressDetail.setReferAddressId("");
		addressDetail.setReferAddressType(Long.valueOf("0"));
		addressDetail.setReferCompCode("");
		addressDetail.setReferRecordType(Long.valueOf("0"));
	}
}