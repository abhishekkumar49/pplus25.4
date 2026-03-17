package com.csc.fsg.life.rest.pplus.service;

import java.text.ParseException;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.service.AgreementInquiryMaintenanceService;
import com.csc.fsg.life.pplus.arch.service.DetailedSearchService;
import com.csc.fsg.life.pplus.arch.service.OfficeService;
import com.csc.fsg.life.pplus.arch.service.OfficeServiceImpl;
import com.csc.fsg.life.pplus.arch.service.ProducerInqChgDelService;
import com.csc.fsg.life.pplus.arch.service.ProducerTemplateAddInitService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.office.bo.AgencyCB;
import com.csc.fsg.life.pplus.policy.bo.AgentCommission;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplate;
import com.csc.fsg.life.rest.exception.ErrorDetails;
import com.csc.fsg.life.rest.exception.InternalServerErrorException;
import com.csc.fsg.life.rest.exception.NotFoundException;
import com.csc.fsg.life.rest.exception.RestServiceException;
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.csc.fsg.life.rest.pplus.id.ProducerId;
import com.csc.fsg.life.rest.pplus.model.AgreementProfileChangeInput;
import com.csc.fsg.life.rest.pplus.model.OfficeIdChangeInput;
import com.csc.fsg.life.rest.pplus.model.ProducerIdChangeInput;
import com.csc.fsg.life.rest.pplus.model.TaxIdChangeInput;
import com.csc.fsg.life.pplus.arch.bo.AcrHindexModel;
import com.csc.fsg.life.pplus.arch.bo.Agency;
import com.csc.fsg.life.pplus.arch.bo.IdChange;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.Producer;

/* Modifications: ENH1405 */

@Service
public class PendingEventsRestServiceImpl extends PPlusBaseServiceImpl implements PendingEventsRestService {

	@Autowired
	protected AgreementInquiryMaintenanceService agreementInquiryMaintenanceService = null;

	@Autowired
	protected ProducerInqChgDelService producerInqChgDelService = null;

	@Autowired
	protected DetailedSearchService detailedSearchService = null;

	@Autowired
	protected ProducerTemplateAddInitService producerTemplateAddInitService = null;

	@Autowired
	protected OfficeService officeService = null;

	// Agreement Profile key Change(CKCC)
	@Override
	public boolean addAgreementProChange(RestServiceParam restParam,
			AgreementProfileChangeInput agreementProfileChangeInput, String companyCode, String producerId)
			throws BusinessException, DataAccessException, ParseException {
		IdChange idChange = (IdChange) getBean("idChange");
		boolean status = false;

		AcrHindexModel acrHindexMod = (AcrHindexModel) getBean("acrHindexModel");
		acrHindexMod.init(restParam.getUserContext());
		acrHindexMod.setAgentId(producerId);
		acrHindexMod.setCompanyCode(companyCode);
		acrHindexMod.setRecordType("CX");
		List<AcrHindexModel> acrHindexModelList = agreementInquiryMaintenanceService.inquireACRHINDEX(acrHindexMod,
				restParam.getUserContext());
		if (agreementProfileChangeInput.getOldAgentProfile() == null
				|| agreementProfileChangeInput.getOldAgentProfile().trim().equals(""))
			throw new RestServiceException(
					new ErrorDetails("Missing Value in the field OldAgentProfile", HttpStatus.BAD_REQUEST));
		if (agreementProfileChangeInput.getNewAgentProfile() == null
				|| agreementProfileChangeInput.getNewAgentProfile().trim().equals(""))
			throw new RestServiceException(
					new ErrorDetails("Missing Value in the field NewAgentProfile", HttpStatus.BAD_REQUEST));
		if (agreementProfileChangeInput.getOldAgentProfile().trim()
				.equalsIgnoreCase(agreementProfileChangeInput.getNewAgentProfile()))
			throw new RestServiceException(
					new ErrorDetails("OldAgentProfile and NewAgentProfile cannot be the same", HttpStatus.BAD_REQUEST));

		if (agreementProfileChangeInput.getOldAgentProfile() != null
				|| !agreementProfileChangeInput.getOldAgentProfile().trim().equalsIgnoreCase("")) {
			if (!acrHindexModelList.isEmpty()) {
				int found = 0;
				for (Iterator<AcrHindexModel> iterator = acrHindexModelList.iterator(); iterator.hasNext();) {
					AcrHindexModel acrHindex = (AcrHindexModel) iterator.next();
					if ((agreementProfileChangeInput.getOldAgentProfile()
							.equalsIgnoreCase(acrHindex.getAgentProfile()))) {
						found = 1;
						break;

					}
				}
				if (found == 0) {
					throw new RestServiceException(
							new ErrorDetails("OldAgentProfile Not Found", HttpStatus.BAD_REQUEST));
				}
			} else {
				throw new RestServiceException(
						new ErrorDetails("No Agreements Exist for this Producer", HttpStatus.BAD_REQUEST));
			}
		}
		if (agreementProfileChangeInput.getNewAgentProfile().trim().length() != 3) {
			if (agreementProfileChangeInput.getNewAgentProfile().trim().length() == 1)
				idChange.setNewAgentProfile("00" + agreementProfileChangeInput.getNewAgentProfile());
			else if (agreementProfileChangeInput.getNewAgentProfile().trim().length() == 2)
				idChange.setNewAgentProfile("0" + agreementProfileChangeInput.getNewAgentProfile());
			else if (agreementProfileChangeInput.getNewAgentProfile().trim().length() > 3)
				throw new RestServiceException(
						new ErrorDetails("NewAgentProfile should't be more than 3 characters", HttpStatus.BAD_REQUEST));
		}
		else {
			idChange.setNewAgentProfile(agreementProfileChangeInput.getNewAgentProfile());
		}
		idChange.init(restParam.getUserContext());
		idChange.setCompanyCode(companyCode);
		idChange.setOldAgentId(producerId);
		idChange.setTrxCode("Ckcc");
		idChange.setAgentId(producerId);
		idChange.setNewAgentId(producerId);
		idChange.setOldAgentProfile(agreementProfileChangeInput.getOldAgentProfile());
		idChange.setActionInd("A");
		idChange.setEffectiveDate(new Date(System.currentTimeMillis()));
		try {
			ServiceParam param = restParam.getServiceParam();
			param.getUserContext().setCompanyCode(companyCode.toUpperCase());
			agreementInquiryMaintenanceService.addIdChange(param, idChange);
			status = true;
		} catch (ServiceManagerException e) {
			throw new InternalServerErrorException(e);
		} finally {
			restParam.getUserContext().setProductCode(null);
		}
		return status;

	}

	// Producer ID key Change(CKCB)
	@Override
	public boolean addProducerIdChange(RestServiceParam restParam, ProducerIdChangeInput producerIdChangeInput,
			String companyCode, String producerId) throws BusinessException, DataAccessException, ParseException {
		IdChange idChange = (IdChange) getBean("idChange");
		boolean status = false;

		if (producerIdChangeInput.getOldProducerId() == null
				|| producerIdChangeInput.getOldProducerId().trim().equals(""))
			throw new RestServiceException(
					new ErrorDetails("Missing Value in the field OldProducerId", HttpStatus.BAD_REQUEST));
		if (producerIdChangeInput.getNewProducerId() == null
				|| producerIdChangeInput.getNewProducerId().trim().equals(""))
			throw new RestServiceException(
					new ErrorDetails("Missing Value in the field NewProducerId", HttpStatus.BAD_REQUEST));
		if (producerIdChangeInput.getOldProducerId().trim().equalsIgnoreCase(producerIdChangeInput.getNewProducerId()))
			throw new RestServiceException(
					new ErrorDetails("OldProducerId and NewProducerId cannot be the same", HttpStatus.BAD_REQUEST));
		if (producerIdChangeInput.getNewProducerId().trim().length() > 10)
			throw new RestServiceException(
					new ErrorDetails("NewProducerId should't be more than 10 characters", HttpStatus.BAD_REQUEST));

		if (!producerIdChangeInput.getOldProducerId().trim().equalsIgnoreCase(producerId.trim()))
			throw new RestServiceException(new ErrorDetails("Incorrect OldProducerId", HttpStatus.BAD_REQUEST));

		idChange.init(restParam.getUserContext());
		idChange.setCompanyCode(companyCode);
		idChange.setOldAgentId(producerId);
		idChange.setTrxCode("Ckcb");
		idChange.setAgentId(producerId);
		idChange.setNewAgentId(producerIdChangeInput.getNewProducerId());
		idChange.setActionInd("A");
		idChange.setEffectiveDate(new Date(System.currentTimeMillis()));
		try {
			ServiceParam param = restParam.getServiceParam();
			param.getUserContext().setCompanyCode(companyCode.toUpperCase());
			producerInqChgDelService.addIdChange(param, idChange);
			status = true;
		} catch (ServiceManagerException e) {
			throw new InternalServerErrorException(e);
		} finally {
			restParam.getUserContext().setProductCode(null);
		}
		return status;

	}

	// Tax ID key Change(CKCD)
	@Override
	public boolean addTaxIdChange(RestServiceParam restParam, TaxIdChangeInput taxIdChangeInput, String companyCode,
			String producerId) throws BusinessException, DataAccessException, ParseException {
		IdChange idChange = (IdChange) getBean("idChange");
		boolean status = false;

		if (taxIdChangeInput.getOldTaxId() == null || taxIdChangeInput.getOldTaxId().trim().equals(""))
			throw new RestServiceException(
					new ErrorDetails("Missing Value in the field OldTaxId", HttpStatus.BAD_REQUEST));
		if (taxIdChangeInput.getNewTaxId() == null || taxIdChangeInput.getNewTaxId().trim().equals("")) {
			throw new RestServiceException(
					new ErrorDetails("Missing Value in the field NewTaxId", HttpStatus.BAD_REQUEST));
		} else if (!taxIdChangeInput.getNewTaxId().trim().matches("[0-9]+")) {
			throw new RestServiceException(new ErrorDetails("NewTaxId must be numeric", HttpStatus.BAD_REQUEST));
		}
		if (taxIdChangeInput.getNewTaxId().trim().length() != 9)
			throw new RestServiceException(
					new ErrorDetails("NewTaxId must be of 9 characters", HttpStatus.BAD_REQUEST));
		if (taxIdChangeInput.getOldTaxId().trim().equalsIgnoreCase(taxIdChangeInput.getNewTaxId()))
			throw new RestServiceException(
					new ErrorDetails("OldTaxId and NewTaxId cannot be the same", HttpStatus.BAD_REQUEST));

		AgentPersonal agentPersonal = getAgentPersonalInfo(restParam, companyCode, producerId);
		if (agentPersonal.getSexCode().equalsIgnoreCase("E")) {
			if (!taxIdChangeInput.getOldTaxId().trim().equalsIgnoreCase(agentPersonal.getCorpTaxNumber().trim()))
				throw new RestServiceException(new ErrorDetails("Incorrect OldTaxId", HttpStatus.BAD_REQUEST));
		} else if (!taxIdChangeInput.getOldTaxId().trim().equalsIgnoreCase(agentPersonal.getTaxNumber().trim())) {
			throw new RestServiceException(new ErrorDetails("Incorrect OldTaxId", HttpStatus.BAD_REQUEST));
		}
		idChange.init(restParam.getUserContext());
		idChange.setCompanyCode(companyCode);
		idChange.setOldAgentId(producerId);
		if (agentPersonal.getSexCode().equalsIgnoreCase("E"))
			idChange.setOldTaxIdNumber19(DAOUtils.getJustifiedString(agentPersonal.getCorpTaxNumber(), 10));
		else
			idChange.setOldTaxIdNumber19(DAOUtils.getJustifiedString(agentPersonal.getTaxNumber(), 10));
		idChange.setTrxCode("Ckcd");
		idChange.setAgentId(producerId);
		idChange.setNewTaxIdNumber19(taxIdChangeInput.getNewTaxId());
		idChange.setActionInd("A");
		idChange.setEffectiveDate(new Date(System.currentTimeMillis()));
		try {
			ServiceParam param = restParam.getServiceParam();
			param.getUserContext().setCompanyCode(companyCode.toUpperCase());
			producerInqChgDelService.addIdChange(param, idChange);
			status = true;
		} catch (ServiceManagerException e) {
			throw new InternalServerErrorException(e);
		} finally {
			restParam.getUserContext().setProductCode(null);
		}
		return status;

	}

	/**
	 * Get the Producer Information.
	 */
	public AgentPersonal getAgentPersonalInfo(RestServiceParam restParam, String companyCode, String agentId)
			throws ServiceManagerException, BusinessException {

		AgentPersonal agentPersonal = null;
		InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
		inquiryRequest.init(restParam.getUserContext());

		if (companyCode != null && agentId != null) {
			inquiryRequest.setCompanyCode(companyCode);
			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(agentId.trim(), 10));
			agentPersonal = (AgentPersonal) producerTemplateAddInitService.inquireAgent(restParam.getServiceParam(),
					inquiryRequest);
		} else {
			agentPersonal = (AgentPersonal) getBean("agentPersonal");
			agentPersonal.init(restParam.getUserContext());
		}
		return agentPersonal;
	}

	// Office ID key Change(CKCA)
	@Override
	public boolean addOfficeIdChange(RestServiceParam restParam, OfficeIdChangeInput officeIdChangeInput)
			throws BusinessException, DataAccessException, ParseException {
		IdChange idChange = (IdChange) getBean("idChange");

		boolean status = false;

		if (officeIdChangeInput.getOldOfficeId() == null || officeIdChangeInput.getOldOfficeId().trim().equals(""))
			throw new RestServiceException(
					new ErrorDetails("Missing Value in the field OldOfficeId", HttpStatus.BAD_REQUEST));
		if (officeIdChangeInput.getNewOfficeId() == null || officeIdChangeInput.getNewOfficeId().trim().equals(""))
			throw new RestServiceException(
					new ErrorDetails("Missing Value in the field NewOfficeId", HttpStatus.BAD_REQUEST));
		if (officeIdChangeInput.getOldOfficeId().trim().equalsIgnoreCase(officeIdChangeInput.getNewOfficeId()))
			throw new RestServiceException(
					new ErrorDetails("OldOfficeId and NewOfficeId cannot be the same", HttpStatus.BAD_REQUEST));
		if (officeIdChangeInput.getNewOfficeId().trim().length() > 6)
			throw new RestServiceException(
					new ErrorDetails("NewOfficeId should't be more than 6 characters", HttpStatus.BAD_REQUEST));
		if (officeIdChangeInput.getCompanyCode().trim().equals(""))
			throw new NotFoundException("Missing value in the field Company Code ");
		else if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentTemplate.class, "companyCode",
				officeIdChangeInput.getCompanyCode())) {
			throw new RestServiceException(new ErrorDetails("Invalid Company Code ", HttpStatus.BAD_REQUEST));
		}
		
		ServiceParam param = restParam.getServiceParam();
		AgencyCB agencyCB = (AgencyCB) getBean("agencyCB");
		InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
		inquiryRequest.init(restParam.getUserContext());
		inquiryRequest.setCompanyCode(officeIdChangeInput.getCompanyCode());
		inquiryRequest.setAgencyId(DAOUtils.getJustifiedString(officeIdChangeInput.getNewOfficeId(), 6));
		try {
			agencyCB = (AgencyCB) officeService.inquire(param, inquiryRequest);
		} catch (BusinessException e) {
			if (!e.getMessage().equalsIgnoreCase("AGENCY DOES NOT EXIST")) {
				throw new RestServiceException(new ErrorDetails("Agency Does Not Exist", HttpStatus.BAD_REQUEST));
			}
		}
		if (!agencyCB.getAgencyNumber().equalsIgnoreCase("")) {
			throw new RestServiceException(new ErrorDetails("The Record Already Exists", HttpStatus.BAD_REQUEST));
		}

		idChange.init(restParam.getUserContext());
		idChange.setCompanyCode(officeIdChangeInput.getCompanyCode());
		idChange.setAgentId("");
		idChange.setTrxCode("Ckca");
		idChange.setOldAgencyNumber(DAOUtils.getJustifiedString(officeIdChangeInput.getOldOfficeId(), 6));
		idChange.setAgencyNumber(DAOUtils.getJustifiedString(officeIdChangeInput.getOldOfficeId(), 6));
		idChange.setNewAgencyNumber(DAOUtils.getJustifiedString(officeIdChangeInput.getNewOfficeId(), 6));
		idChange.setActionInd("A");
		idChange.setEffectiveDate(new Date(System.currentTimeMillis()));

		try {
			param.getUserContext().setCompanyCode(officeIdChangeInput.getCompanyCode().toUpperCase());
			officeService.addIdChange(param, idChange);
			status = true;
		} catch (ServiceManagerException e) {
			throw new InternalServerErrorException(e);
		} finally {
			restParam.getUserContext().setProductCode(null);
		}
		return status;

	}
}
