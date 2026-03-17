package com.csc.fsg.life.pplus.arch.service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessServiceException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceManagerResult;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AcrHindexModel;
import com.csc.fsg.life.pplus.arch.bo.AcrModel;
import com.csc.fsg.life.pplus.arch.bo.Acrs1Model;
import com.csc.fsg.life.pplus.arch.bo.AddrModel;
import com.csc.fsg.life.pplus.arch.bo.Address;
import com.csc.fsg.life.pplus.arch.bo.AddressImpl;
import com.csc.fsg.life.pplus.arch.bo.Agency;
import com.csc.fsg.life.pplus.arch.bo.AgencyImpl;
import com.csc.fsg.life.pplus.arch.bo.AgencyModel;
import com.csc.fsg.life.pplus.arch.bo.AgencyModelImpl;
import com.csc.fsg.life.pplus.arch.bo.AgtccModel;
import com.csc.fsg.life.pplus.arch.bo.AgthistModel;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.AprMprModel;
import com.csc.fsg.life.pplus.arch.bo.AprMprModelImpl;
import com.csc.fsg.life.pplus.arch.bo.AprpfModel;
import com.csc.fsg.life.pplus.arch.bo.CgrpModel;
import com.csc.fsg.life.pplus.arch.bo.CompModel;
import com.csc.fsg.life.pplus.arch.bo.CompfaModel;
import com.csc.fsg.life.pplus.arch.bo.ContractModel;
import com.csc.fsg.life.pplus.arch.bo.DistModel;
import com.csc.fsg.life.pplus.arch.bo.Flexible_compensation_schemaModel;
import com.csc.fsg.life.pplus.arch.bo.IdChange;
import com.csc.fsg.life.pplus.arch.bo.InfohistModel;
import com.csc.fsg.life.pplus.arch.bo.InfohistModelImpl;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.MprModel;
import com.csc.fsg.life.pplus.arch.bo.PrhiModel;
import com.csc.fsg.life.pplus.arch.bo.ProdfaModel;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.bo.ProducerImpl;
import com.csc.fsg.life.pplus.arch.bo.Tob2oModel;
import com.csc.fsg.life.pplus.arch.bo.Tob3oModel;
import com.csc.fsg.life.pplus.arch.bo.Tob4oModel;
import com.csc.fsg.life.pplus.arch.bo.Tob5oModel;
import com.csc.fsg.life.pplus.arch.bo.TobaoModel;
import com.csc.fsg.life.pplus.arch.bo.TobcoModel;
import com.csc.fsg.life.pplus.arch.bo.TobeoModel;
import com.csc.fsg.life.pplus.arch.bo.TobroModel;
import com.csc.fsg.life.pplus.arch.bo.TobvrModel;
import com.csc.fsg.life.pplus.arch.bo.TobxoModel;
import com.csc.fsg.life.pplus.arch.dao.AcrDAO;
import com.csc.fsg.life.pplus.arch.dao.AcrDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.AcrHindexDAO;
import com.csc.fsg.life.pplus.arch.dao.AcrHindexDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.Acrs1DAO;
import com.csc.fsg.life.pplus.arch.dao.Acrs1DAOImpl;
import com.csc.fsg.life.pplus.arch.dao.AddrDAO;
import com.csc.fsg.life.pplus.arch.dao.AddrDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.AgencyDAO;
import com.csc.fsg.life.pplus.arch.dao.AgencyDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.AgtccDAO;
import com.csc.fsg.life.pplus.arch.dao.AgtccDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.AgthistDAO;
import com.csc.fsg.life.pplus.arch.dao.AgthistDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.AprDAO;
import com.csc.fsg.life.pplus.arch.dao.AprDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.AprMprDAO;
import com.csc.fsg.life.pplus.arch.dao.AprMprDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.AprpfDAO;
import com.csc.fsg.life.pplus.arch.dao.AprpfDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.CgrpDAO;
import com.csc.fsg.life.pplus.arch.dao.CgrpDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.CompDAO;
import com.csc.fsg.life.pplus.arch.dao.CompDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.CompfaDAO;
import com.csc.fsg.life.pplus.arch.dao.CompfaDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.ContractDAO;
import com.csc.fsg.life.pplus.arch.dao.ContractDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.DistDAO;
import com.csc.fsg.life.pplus.arch.dao.DistDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.Flexible_compensation_schemaDAO;
import com.csc.fsg.life.pplus.arch.dao.Flexible_compensation_schemaDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.InfohistDAO;
import com.csc.fsg.life.pplus.arch.dao.InfohistDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.MprDAO;
import com.csc.fsg.life.pplus.arch.dao.MprDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.PrhiDAO;
import com.csc.fsg.life.pplus.arch.dao.PrhiDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.ProdfaDAO;
import com.csc.fsg.life.pplus.arch.dao.ProdfaDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.Tob2oDAO;
import com.csc.fsg.life.pplus.arch.dao.Tob2oDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.Tob3oDAO;
import com.csc.fsg.life.pplus.arch.dao.Tob3oDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.Tob4oDAO;
import com.csc.fsg.life.pplus.arch.dao.Tob4oDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.Tob5oDAO;
import com.csc.fsg.life.pplus.arch.dao.Tob5oDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.TobaoDAO;
import com.csc.fsg.life.pplus.arch.dao.TobaoDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.TobcoDAO;
import com.csc.fsg.life.pplus.arch.dao.TobcoDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.TobeoDAO;
import com.csc.fsg.life.pplus.arch.dao.TobeoDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.TobroDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.TobvrDAO;
import com.csc.fsg.life.pplus.arch.dao.TobvrDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.TobxoDAO;
import com.csc.fsg.life.pplus.arch.dao.TobxoDAOImpl;
import com.csc.fsg.life.pplus.office.bo.MassSupProdChange;
import com.csc.fsg.life.pplus.producer.bo.AddressDetail;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplate;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplateUpdate;
import com.csc.fsg.life.pplus.producer.bo.BalanceAdjustment;
import com.csc.fsg.life.pplus.producer.bo.CoverageAddTrx;
import com.csc.fsg.life.pplus.producer.bo.FinancialMaintenance;
import com.csc.fsg.life.pplus.producer.bo.MailingLabelRequestAdd;
import com.csc.fsg.life.pplus.producer.bo.MassPolicyProducerOfficeChange;
import com.csc.fsg.life.pplus.producer.bo.MasterRecordChange;
import com.csc.fsg.life.pplus.producer.bo.Notepad;
import com.csc.fsg.life.pplus.producer.bo.PendingMassTerminationRecord;
import com.csc.fsg.life.pplus.producer.bo.PolicyAddTrx;
import com.csc.fsg.life.pplus.producer.bo.PreCalculatedAdjustment;
import com.csc.fsg.life.pplus.producer.bo.ProducerGoalRecord;

/* Modifications: T0202, PPLUS-2701, ENH1273, ENH1271, ENH1290 */

public class MasterProducerService extends BatchEventsIndexServiceImpl {
	
	/**
	 * Retrieve Agent Personal record
	 * 
	 * @param param
	 *            User session-specific run-time information.
	 * 
	 * @param inquiryRequest
	 *            Data container holding the key information used to identify
	 *            the fetched Agent Personal record.
	 * 
	 * @return The retrieved instance of AgentPersonal.
	 * 
	 * @exception BusinessException
	 * @exception ServiceManagerException
	 */
	public Object masterInquireAgent(ServiceParam param, InquiryRequest inquiryRequest) 
			throws BusinessException, ServiceManagerException {
		
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0026", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("Producer.inquire");
		smi.addInputObject(inquiryRequest);

		// invoke the event using Service Manager
		ServiceManagerResult result = invoke(param, smi);

		// verify that we have a result
		List returnObjects = result.getReturnObjects();
		if (returnObjects == null || returnObjects.size() == 0)
			throw new BusinessServiceException("No record found");

		// return the first return object
		return returnObjects.get(0);
	}

	public void masterUpdateAgent(ServiceParam param, AgentPersonal agentPersonal) 
			throws BusinessException, ServiceManagerException {
		
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0026", this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("Producer.update");
		smi.addInputObject(agentPersonal);

		// invoke the event using Service Manager
		invoke(param, smi);
	}

	// Inquire Contracts
	public Object masterInquireContracts(ServiceParam param, InquiryRequest inquiryRequest) 
			throws BusinessException, ServiceManagerException {
		
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0035", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("Contracts.inquire");
		smi.addInputObject(inquiryRequest);

		// invoke the event using Service Manager
		ServiceManagerResult result = invoke(param, smi);

		// verify that we have a result
		List returnObjects = result.getReturnObjects();
		if (returnObjects == null || returnObjects.size() == 0)
			throw new BusinessServiceException("No record found");

		// return the first return object
		return returnObjects.get(0);
	}

	/**
	 * Fetches CommissionHierarchyIndex
	 * 
	 * @param param
	 *            User session-specific run-time information
	 * @param inquiryRequest
	 *            Data container holding the key information used to identify
	 *            the fetched CommissionHierarchyIndex
	 * @return An instance of CommissionHierarchyIndex object
	 * @throws BusinessException
	 * @throws ServiceManagerException
	 */
	public Object masterInquireHierarchyIndex(ServiceParam param, InquiryRequest inquiryRequest) 
			throws BusinessException, ServiceManagerException {
		
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0184", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("HierarchyIndex.inquire");
		smi.addInputObject(inquiryRequest);

		// invoke the event using Service Manager
		ServiceManagerResult result = invoke(param, smi);

		// verify that we have a result
		List returnObjects = result.getReturnObjects();
		if (returnObjects == null || returnObjects.size() == 0)
			throw new BusinessServiceException("No record found");

		// return the first return object
		return returnObjects.get(0);
	}

	// Add
	public void masterAddIdChange(ServiceParam param, IdChange idChange)
			throws BusinessException, ServiceManagerException {
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0201", this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("IdChange.add");
		smi.addInputObject(idChange);

		// invoke the event using Service Manager
		invoke(param, smi);
	}

	/**
	 * Fetches a APR record based upon Company Code and Agent ID
	 * 
	 * @param userContext
	 *            User session-specific run-time information
	 * @param model
	 *            Object containing query parameters
	 * @return AprModel APR record present in the database
	 * @throws DataAccessException
	 */
	public AprModel masterInquireAPRByCompanyCodeAgentId(AprModel model, UserContext context) 
			throws DataAccessException {
		return getAprDAO(context).selectByCompanyCodeAgentId(model);
	}

	public AprModel masterSelectAgentNameFromAPR(AprModel model, UserContext context) 
			throws DataAccessException {
		return getAprDAO(context).selectAgentNameFromAPR(model);
	}

	private AprDAO getAprDAO(UserContext userContext) {
		return (new AprDAOImpl(userContext));
	}

	private AcrDAO getAcrDao(UserContext userContext) {
		return (new AcrDAOImpl(userContext));
	}

	// Inquire
	public Object masterInquireAgentCommission(ServiceParam param, InquiryRequest inquiryRequest) 
			throws BusinessException, ServiceManagerException {
		
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0029", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("Agreement.inquire");
		smi.addInputObject(inquiryRequest);

		// invoke the event using Service Manager
		ServiceManagerResult result = invoke(param, smi);

		// verify that we have a result
		List returnObjects = result.getReturnObjects();
		if (returnObjects == null || returnObjects.size() == 0)
			throw new BusinessServiceException("No record found");

		// return the first return object
		return returnObjects.get(0);
	}

	// Inquire
	public Object masterInquireAgentCommissionTemplate(ServiceParam param, InquiryRequest inquiryRequest) 
			throws BusinessException, ServiceManagerException {
		
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0244", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("AgreementTemplate.inquire");
		smi.addInputObject(inquiryRequest);

		// invoke the event using Service Manager
		ServiceManagerResult result = invoke(param, smi);

		// verify that we have a result
		List returnObjects = result.getReturnObjects();
		if (returnObjects == null || returnObjects.size() == 0)
			throw new BusinessServiceException("No record found");

		// return the first return object
		return returnObjects.get(0);
	}

	/**
	 * Fetches a list of CONTRACT records
	 * 
	 * @param userContext
	 *            User session-specific run-time information
	 * @param request
	 *            Object containing query parameters
	 * @return List containing CONTRACT records
	 * @throws DataAccessException
	 */
	public List<ContractModel> masterSelectListFromCONTRACT(UserContext userContext, ContractModel model)
			throws DataAccessException {
		return getContractDAO(userContext).selectListFromCONTRACT(model);
	}

	private ContractDAO getContractDAO(UserContext userContext) {
		return (new ContractDAOImpl(userContext));
	}

	/**
	 * Find matching Agreement.
	 **/
	public List<AcrModel> masterSelectListFromACR(AcrModel acrmodel, UserContext context) {
		return getAcrDao(context).selectListFromACR(acrmodel);
	}
	
	public List<AcrModel> masterSelectAgentProfileFromACR(UserContext userContext, AcrModel model) throws DataAccessException {
		return getAcrDao(userContext).selectAgentProfileFromACR(model);
	}
	
	public AcrModel masterSelectHierarchyLevelFromACR(AcrModel acrmodel, UserContext context) {
		return getAcrDao(context).selectHierarchyLevelFromACR(acrmodel);
	}

	public ArrayList<AprModel> masterSelectListFromAPR(ServiceParam param, AprModel aprModel) 
			throws DataAccessException {
		return (ArrayList<AprModel>) getAprDAO(param.getUserContext()).selectListFromAPR(aprModel);
	}

	public ArrayList<AddrModel> masterSelectListFromADDR(ServiceParam param, AddrModel addrModel) 
			throws DataAccessException {
		AddrDAO addrDAO = new AddrDAOImpl(param.getUserContext());
		return (ArrayList<AddrModel>) addrDAO.selectListFromADDR(addrModel);
	}

	/**
	 * Returns a Producer Object from the database on the basis of the query
	 * parameters
	 * 
	 * @param param
	 *            User session-specific run-time information
	 * @param producer
	 *            Object containing query parameters
	 * @return An instance of a new producer object
	 * @throws DataAccessException
	 */
	public Producer masterfindProducer(ServiceParam param, Producer request)
			throws DataAccessException {

		// Setup key fields.
		AprMprModel requestData = new AprMprModelImpl();
		requestData.setCompanyCode(request.getCompanyCode());
		requestData.setAgentId(request.getProducerId());

		/**
		 * Get APR and MPR-- JOIN
		 */
		AprMprDAO aprMprDao = new AprMprDAOImpl(param.getUserContext());
		AprMprModel aprMprModel = aprMprDao.selectAgentFromAprMpr(requestData);

		// Bail if not found.
		if (aprMprModel == null)
			return null;

		// Comment the fetching of Address and ATCC records for the Producer
		//
		// Get all addresses for this producer.
		//
		/*
		 * AddrModel addrRequestData = new AddrModelImpl();
		 * addrRequestData.setCompanyCode(aprMprModel.getCompanyCode());
		 * addrRequestData.setAddressId(aprMprModel.getAgentId());
		 * 
		 * // 1 means Agent, 2 Agency .. TODO: handle all types.
		 * addrRequestData.setRecordType(new Integer(1));
		 * 
		 * List<AddrModel> addresses = masterSelectListFromADDR(param,
		 * addrRequestData); if (addresses == null) addresses = new
		 * ArrayList<AddrModel>();
		 */
		List<AddrModel> addresses = new ArrayList<AddrModel>();
		//
		// Get all communication numbers for this producer
		//
		/*
		 * AgtccModel agtccRequestData = new AgtccModelImpl();
		 * agtccRequestData.setCompanyCode(aprMprModel.getCompanyCode());
		 * agtccRequestData.setAgentId(aprMprModel.getAgentId());
		 * List<AgtccModel> numbers =
		 * masterSelectListFromAGTCC(param.getUserContext(), agtccRequestData);
		 * if (numbers == null) numbers = new ArrayList<AgtccModel>();
		 */

		List<AgtccModel> numbers = new ArrayList<AgtccModel>();

		// Build the response.
		Producer responseProducer = new ProducerImpl();
		copyApr(responseProducer, aprMprModel, addresses, numbers);

		return responseProducer;
	}

	/**
	 * Copies APR data from AprModel to Producer object.
	 **/
	private void copyApr(Producer producer, AprMprModel aprMprModel,
			List<AddrModel> addresses, List<AgtccModel> numbers) {
		if (producer == null)
			return;

		// Copy key fields.
		String companyCode = aprMprModel.getCompanyCode();
		if (companyCode != null)
			producer.setCompanyCode(companyCode.trim());
		producer.setProducerId(aprMprModel.getAgentId());

		// Copy Personal Info
		String firstName = aprMprModel.getFirstName();
		if (firstName != null)
			producer.setFirstName(firstName);
		String middleName = aprMprModel.getMiddleName();
		if (middleName != null)
			producer.setMiddleName(middleName);
		String lastName = aprMprModel.getLastName();
		if (lastName != null)
			producer.setLastName(lastName);
		String nameSuffix = aprMprModel.getNameSuffix();
		if (nameSuffix != null)
			producer.setSuffix(nameSuffix);
		String namePrefix = aprMprModel.getNamePrefix();
		if (namePrefix != null)
			producer.setPrefix(namePrefix);
		String agencyNumber = aprMprModel.getAgencyNumber();
		if (agencyNumber != null)
			producer.setAgencyNumber(agencyNumber);
		String agentStatus = aprMprModel.getAgentStatus();
		if (agentStatus != null)
			producer.setAgentStatus(agentStatus);
		String agentType = aprMprModel.getAgentType();
		if (agentType != null)
			producer.setAgentType(agentType);
		String corporateName = aprMprModel.getCorporateName();
		if (corporateName != null)
			producer.setCorporateName(corporateName);
		producer.setSexCode(aprMprModel.getSexCode());
		String taxId = null;
		String taxSuffix = null;
		if (producer.isCorporation()) {
			taxId = aprMprModel.getCorpTaxNumber();
			taxSuffix = aprMprModel.getCorpTaxSuffix();
		} else {
			taxId = aprMprModel.getTaxNumber();
			taxSuffix = aprMprModel.getTaxSuffix();
		}
		producer.setTaxId(taxId);
		producer.setTaxSuffix(taxSuffix);
		String DOB = aprMprModel.getBirthDte();
		if (DOB != null)
			producer.setBirthDate(DateHelper.parseDate(DOB));

		String nationalProdNo = aprMprModel.getNationalProdNo();
		if (nationalProdNo != null)
			producer.setNationalProdNo(nationalProdNo);

		String mstrAgentId = aprMprModel.getMstrAgentId();
		if (mstrAgentId != null)
			producer.setMstrAgentId(mstrAgentId);

		String trxPendingInd = aprMprModel.getTrxPendingInd();
		if (trxPendingInd != null && !trxPendingInd.equals(""))
			producer.setTrxPendingInd(trxPendingInd);

		String payNameCode = aprMprModel.getPayNameCode();
		if (payNameCode != null && !payNameCode.equals(""))
			producer.setPayNameCode(payNameCode);

		// Copy Addresses.
		List<Address> aList = producer.getAddress();
		for (Iterator<AddrModel> itt = addresses.iterator(); itt.hasNext();) {
			AddrModel a = itt.next();
			Address addr = buildAddress(a);
			aList.add(addr);
		}

		// Copy Numbers
		producer.getAgtccModel().addAll(numbers);
	}

	private Address buildAddress(AddrModel a) {
		AddressImpl addr = new AddressImpl();

		Integer recordType = a.getRecordType();
		if (recordType != null)
			addr.setRecordType(recordType.intValue());
		Integer addressType = a.getAddressType();
		if (addressType != null)
			addr.setAddressType(addressType.intValue());
		addr.setPhysicalRefer(a.getPhysicalRefer());
		addr.setEffectiveDate(a.getEffectiveDate());
		String addressLine1 = a.getAddressLine1();
		if (addressLine1 != null)
			addr.setAddressLine1(addressLine1);
		String addressLine2 = a.getAddressLine2();
		if (addressLine2 != null)
			addr.setAddressLine2(addressLine2);
		String addressLine3 = a.getAddressLine3();
		if (addressLine3 != null)
			addr.setAddressLine3(addressLine3);
		String addressLine4 = a.getAddressLine4();
		if (addressLine4 != null)
			addr.setAddressLine4(addressLine4);

		/*
		 * String line5 = a.getAddressLine5(); if (line5 == null) line5 = "";
		 * else line5 = line5.trim(); if (line5.length() > 30) {
		 * addr.setCity(line5.substring(0, 30).trim());
		 * addr.setState(line5.substring(30)); } else { addr.setCity(line5); }
		 */

		if (a.getCityCode() != null)
			addr.setCity(a.getCityCode());
		if (a.getStateCode() != null)
			addr.setState(a.getStateCode());

		String zip = a.getZipPostalCode();
		if (zip != null) {
			addr.setZipPrefix(getZipCode5(zip));
			addr.setZipSuffix(getZipCode4(zip));
		}
		addr.setCountryCode(a.getCountryCode());
		addr.setReferCompCode(a.getReferCompCode());
		addr.setReferAddressId(a.getReferAddressId());
		Integer referRecordType = a.getReferRecordType();
		if (referRecordType != null)
			addr.setReferRecordType(referRecordType.intValue());
		Integer referAddressType = a.getReferAddressType();
		if (referAddressType != null)
			addr.setReferAddressType(referAddressType.intValue());

		return addr;
	}

	/**
	 * This method returns the 5 digit US zip code.
	 * 
	 * @return the 5 digit US zip code.
	 **/
	private String getZipCode5(String zipPostalCode) {
		int stop = 0;
		int start = 0;

		if (zipPostalCode != null)
			stop = (zipPostalCode.length() > 5 ? 5 : zipPostalCode.length());

		if (stop > 0)
			return zipPostalCode.substring(start, stop);
		else
			return null;
	}

	/**
	 * This method returns the 4 digit US specific zip code.
	 * 
	 * @return the 4 digit US specific zip code.
	 */
	private String getZipCode4(String zipPostalCode) {
		int stop = 0;

		if (zipPostalCode != null)
			stop = (zipPostalCode.length() > 9 ? 9 : zipPostalCode.length());

		if (stop > 5)
			return zipPostalCode.substring(5, stop);
		else
			return null;
	}

	/**
	 * Fetches a list of AGTCC records
	 * 
	 * @param userContext
	 *            User session-specific run-time information
	 * @param model
	 *            Object containing query parameters
	 * @return List containing AGTCC records
	 * @throws DataAccessException
	 */
	public List<AgtccModel> masterSelectListFromAGTCC(UserContext context, AgtccModel model) {
		return getAgtccDAO(context).selectListFromAGTCC(model);
	}

	private AgtccDAO getAgtccDAO(UserContext context) {
		return (new AgtccDAOImpl(context));
	}

	/**
	 * @param param
	 *            User session-specific run-time information.
	 * 
	 * @param model
	 *            Encapsulated key data to be used for Plan Codes inquiry.
	 * 
	 * @return A list of plan codes matching key data supplied in
	 *         <em>model,</em> and retrieved from <em>TOB2O</em>.
	 * 
	 * @exception BusinessException
	 */
	public List<String> masterGetPlanCodes(ServiceParam param, Tob2oModel model)
			throws BusinessException {
		Tob2oDAO dao = new Tob2oDAOImpl(param.getUserContext());
		Set<String> planCodes = new HashSet<String>();

		try {
			List<Tob2oModel> results = dao.selectWildcardListFromTOB2O(model);
			for (Tob2oModel result : results)
				planCodes.add(result.getBaseCovPlanCd());
		} catch (DataAccessException e) {
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		return new ArrayList<String>(planCodes);
	}

	/**
	 * Retrieve from table TOB2O business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *            User session-specific run-time information.
	 * 
	 * @param model
	 *            Encapsulated key data to be used for the business rules
	 *            lookup.
	 * 
	 * @exception BusinessException
	 */
	public List<Tob2oModel> masterLookupOb2Rules(ServiceParam param, Tob2oModel model) 
			throws BusinessException {

		Tob2oDAO dao = new Tob2oDAOImpl(param.getUserContext());
		List<Tob2oModel> rules = null;

		try {
			rules = dao.selectWildcardListFromTOB2O(model);
		} catch (DataAccessException e) {
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}
		if (rules == null)
			rules = new ArrayList<Tob2oModel>();

		// There is no need to remove obsolete rules here, because the SQL query
		// used to produce the result returns at most one database row.
		return rules;
	}

	/**
	 * Retrieve from table TOB3O business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *            User session-specific run-time information.
	 * 
	 * @param model
	 *            Encapsulated key data to be used for the business rules
	 *            lookup.
	 * 
	 * @exception BusinessException
	 */
	public List<Tob3oModel> masterLookupOb3Rules(ServiceParam param, Tob3oModel model) 
			throws BusinessException {

		Tob3oDAO dao = new Tob3oDAOImpl(param.getUserContext());
		List<Tob3oModel> rules = null;

		try {
			rules = dao.selectListByTableSubsetFromTOB3O(model);
		} catch (DataAccessException e) {
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		if (rules == null) {
			return new ArrayList<Tob3oModel>();
		} else {
			// removeObsoleteRules(rules);
			return rules;
		}
	}

	/**
	 * Retrieve from table TOB4O business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *            User session-specific run-time information.
	 * 
	 * @param model
	 *            Encapsulated key data to be used for the business rules
	 *            lookup.
	 * 
	 * @exception BusinessException
	 */
	public List<Tob4oModel> masterLookupOb4Rules(ServiceParam param, Tob4oModel model) 
			throws BusinessException {

		Tob4oDAO dao = new Tob4oDAOImpl(param.getUserContext());
		List<Tob4oModel> rules = null;

		try {
			rules = dao.selectWildcardListFromTOB4O(model);
		} catch (DataAccessException e) {
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		if (rules == null) {
			return new ArrayList<Tob4oModel>();
		} else {
			// removeObsoleteRules(rules);
			return rules;
		}
	}

	/**
	 * Retrieve from table TOB5O business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *            User session-specific run-time information.
	 * 
	 * @param model
	 *            Encapsulated key data to be used for the business rules
	 *            lookup.
	 * 
	 * @exception BusinessException
	 */
	public List<Tob5oModel> masterLookupOb5Rules(ServiceParam param, Tob5oModel model) 
			throws BusinessException {

		Tob5oDAO dao = new Tob5oDAOImpl(param.getUserContext());
		List<Tob5oModel> rules = null;

		try {
			rules = dao.selectWildcardListFromTOB5O(model);
		} catch (DataAccessException e) {
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		if (rules == null) {
			return new ArrayList<Tob5oModel>();
		} else {
			// removeObsoleteRules(rules);
			return rules;
		}
	}

	/**
	 * Retrieve from table TOBAO business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *            User session-specific run-time information.
	 * 
	 * @param model
	 *            Encapsulated key data to be used for the business rules
	 *            lookup.
	 * 
	 * @exception BusinessException
	 */
	public List<TobaoModel> masterLookupObaRules(ServiceParam param, TobaoModel model) 
			throws BusinessException {

		TobaoDAO dao = new TobaoDAOImpl(param.getUserContext());
		List<TobaoModel> rules = null;

		try {
			rules = dao.selectWildcardFromTOBAO(model);

		} catch (DataAccessException e) {
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		if (rules == null) {
			return new ArrayList<TobaoModel>();
		} else {
			// removeObsoleteRules(rules);
			return rules;
		}
	}

	/**
	 * Retrieve from table TOBCO business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *            User session-specific run-time information.
	 * 
	 * @param model
	 *            Encapsulated key data to be used for the business rules
	 *            lookup.
	 * 
	 * @exception BusinessException
	 */
	public List<TobcoModel> masterLookupObcRules(ServiceParam param, TobcoModel model) 
			throws BusinessException {

		TobcoDAO dao = new TobcoDAOImpl(param.getUserContext());
		List<TobcoModel> rules = null;

		try {
			rules = dao.selectWildcardFromTOBCO(model);

		} catch (DataAccessException e) {
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		if (rules == null) {
			return new ArrayList<TobcoModel>();
		} else {
			// removeObsoleteRules(rules);
			return rules;
		}
	}

	/**
	 * Retrieve from table TOBEO business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *            User session-specific run-time information.
	 * 
	 * @param model
	 *            Encapsulated key data to be used for the business rules
	 *            lookup.
	 * 
	 * @exception BusinessException
	 */
	public List<TobeoModel> masterLookupObeRules(ServiceParam param, TobeoModel model) 
			throws BusinessException {

		TobeoDAO dao = new TobeoDAOImpl(param.getUserContext());
		List<TobeoModel> rules = null;

		try {
			rules = dao.selectWildcardListFromTOBEO(model);
		} catch (DataAccessException e) {
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		if (rules == null) {
			return new ArrayList<TobeoModel>();
		} else {
			// removeObsoleteRules(rules);
			return rules;
		}
	}

	/**
	 * Retrieve from table TOBVR business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *            User session-specific run-time information.
	 * 
	 * @param model
	 *            Encapsulated key data to be used for the business rules
	 *            lookup.
	 * 
	 * @exception BusinessException
	 */
	public List<TobvrModel> masterLookupObvRules(ServiceParam param, TobvrModel model) 
			throws BusinessException {

		TobvrDAO dao = new TobvrDAOImpl(param.getUserContext());
		List<TobvrModel> rules = null;

		try {
			rules = dao.selectWildcardListFromTOBVR(model);
		} catch (DataAccessException e) {
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		if (rules == null) {
			return new ArrayList<TobvrModel>();
		} else {
			// removeObsoleteRules(rules);
			return rules;
		}
	}
	
	/**
	 * Retrieve from table TOBXO business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	public List<TobxoModel> masterLookupObxRules(ServiceParam param, TobxoModel model)
			throws BusinessException {
		TobxoDAO dao = new TobxoDAOImpl(param.getUserContext());
		List<TobxoModel> rules = null;

		try {
			rules = dao.selectListFromTOBXO(model);
		} catch (DataAccessException e) {
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}
		return rules;
	}

	/**
	 * Retrieve from table ACRS1 Commission Rate Overrides matching the key data
	 * in <em>model</em>.<br>
	 * 
	 * @param param
	 *            User session-specific run-time information.
	 * 
	 * @param model
	 *            Encapsulated key data to be used for the rate overrides
	 *            lookup.
	 * 
	 * @exception BusinessException
	 */
	public List<Acrs1Model> masterLookupCommissionRateOverrides(ServiceParam param, Acrs1Model model) 
			throws BusinessException {

		Acrs1DAO dao = new Acrs1DAOImpl(param.getUserContext());
		List<Acrs1Model> overrides = null;

		try {
			overrides = dao.selectWildcardListFromACRS1(model);
		} catch (DataAccessException e) {
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		if (overrides == null)
			return new ArrayList<Acrs1Model>();
		else
			return overrides;
	}

	public List<DistModel> masterSelectDistIDFromDIST(UserContext context, DistModel distModel) 
			throws DataAccessException {
		return getDistDao(context).selectDistIDFromDIST(distModel);
	}

	private DistDAO getDistDao(UserContext context) {
		return (new DistDAOImpl(context));
	}

	// Inquire Agents
	public Object masterInquireAgents(ServiceParam param, InquiryRequest inquiryRequest) 
			throws BusinessException, ServiceManagerException {
		
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0032", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("Goals.inquire");
		smi.addInputObject(inquiryRequest);

		// invoke the event using Service Manager
		ServiceManagerResult result = invoke(param, smi);

		// verify that we have a result
		List returnObjects = result.getReturnObjects();
		if (returnObjects == null || returnObjects.size() == 0)
			throw new BusinessServiceException("No record found");

		// return the first return object
		return returnObjects.get(0);
	}

	public void masterUpdateProducerGoalRecord(ServiceParam param, ProducerGoalRecord producerGoalRecord) 
			throws BusinessException, ServiceManagerException {
		
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0039", this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("Goals.update");
		smi.addInputObject(producerGoalRecord);

		// invoke the event using Service Manager
		invoke(param, smi);
	}

	public void masterAddProducerGoalRecord(ServiceParam param, ProducerGoalRecord producerGoalRecord) 
			throws BusinessException, ServiceManagerException {
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0039", this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("Goals.add");
		smi.addInputObject(producerGoalRecord);

		// invoke the event using Service Manager
		invoke(param, smi);
	}

	public void masterDeleteProducerGoalRecord(ServiceParam param, ProducerGoalRecord producerGoalRecord) 
			throws BusinessException, ServiceManagerException {
		
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0039", this, ServiceManagerInput.EVENT_MODE_DELETE);
		smi.setEventName("Goals.delete");
		smi.addInputObject(producerGoalRecord);

		// invoke the event using Service Manager
		invoke(param, smi);
	}

	public AprModel masterInquireTemplateNameFromAPR(AprModel model, UserContext context) 
			throws DataAccessException {
		AprModel result = null;
		AprDAO aprDao = getAprDAO(context);
		result = aprDao.selectTemplateNameFromAPR(model);

		return result;
	}

	/**
	 * Fetches a list of APR records based on Master Agent ID
	 * 
	 * @param userContext
	 *            User session-specific run-time information
	 * @param requestData
	 *            Object containing query parameters
	 * @return List containing APR records
	 * @throws DataAccessException
	 */
	public List<AprModel> masterSelectByMstrAgtIdFromAPR(UserContext userContext, AprModel aprModel)
			throws DataAccessException {
		return getAprDAO(userContext).selectByMstrAgtIdFromAPR(aprModel);
	}
	
	/**
	 * Fetches a list of APR records based on Tax ID
	 * 
	 * @param userContext
	 *            User session-specific run-time information
	 * @param requestData
	 *            Object containing query parameters
	 * @return List containing APR records
	 * @throws DataAccessException
	 */
	public List<AprModel> masterSelectByTaxIdFromAPR(UserContext userContext, AprModel aprModel)
			throws DataAccessException {
		return getAprDAO(userContext).selectByTaxIdFromAPR(aprModel);
	}

	/**
	 * Retrieve Agent details from APRPF Table.
	 * 
	 * @param UserContext
	 *            User session-specific run-time information.
	 * @param AprpfModel
	 *            Data container holding the key information for fetching the
	 *            record.
	 * 
	 * @return List of AprpfModel records.
	 */
	public List<AprpfModel> masterSelectListFromPcrxref(AprpfModel model, UserContext context) 
			throws DataAccessException {
		List<AprpfModel> result = null;

		AprpfDAO aprpfDao = new AprpfDAOImpl(context);
		result = aprpfDao.selectListFromAPRPF(model);

		if (result == null)
			result = new ArrayList<AprpfModel>();

		return result;
	}

	/**
	 * Finds Alpha Records based upon the query parameters provided in the
	 * Inquiry request object
	 * 
	 * @param param
	 *            User session-specific run-time information
	 * @param inquiryRequest
	 *            Object containing query parameters
	 * @return Object An instance of the AlphaSearch object
	 * @throws BusinessException
	 * @throws ServiceManagerException
	 */
	public Object masterFindNameRecords(ServiceParam param, InquiryRequest inquiryRequest) 
			throws BusinessException, ServiceManagerException {
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0027", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("NameSearch.inquire");
		smi.addInputObject(inquiryRequest);

		// invoke the event using Service Manager
		ServiceManagerResult result = invoke(param, smi);

		// verify that we have a result
		List returnObjects = result.getReturnObjects();
		if (returnObjects == null || returnObjects.size() == 0)
			throw new BusinessServiceException("No record found");

		// return the first return object
		return returnObjects.get(0);
	}

	// inquire
	public List<AcrHindexModel> masterInquireACRHINDEX(AcrHindexModel model, UserContext context) 
			throws DataAccessException {
		List<AcrHindexModel> result = null;

		AcrHindexDAO acrHindexDao = getAcrHindexDAO(context);
		result = acrHindexDao.selectListFromAcrHindex(model);

		if (result == null)
			result = new ArrayList<AcrHindexModel>();

		return result;
	}

	private AcrHindexDAO getAcrHindexDAO(UserContext context) {
		return (new AcrHindexDAOImpl(context));
	}

	// Add
	public void masterAddAgentPersonal(ServiceParam param, AgentPersonal agentPersonal) 
			throws BusinessException, ServiceManagerException {
		
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0026", this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("Producer.add");
		smi.addInputObject(agentPersonal);

		// invoke the event using Service Manager
		invoke(param, smi);
	}

	/**
	 * Retrieve Agent Personal record
	 * 
	 * @param param
	 *            User session-specific run-time information.
	 * 
	 * @param inquiryRequest
	 *            Data container holding the key information used to identify
	 *            the fetched Agent Personal record.
	 * 
	 * @return The retrieved instance of AgentPersonal.
	 * 
	 * @exception BusinessException
	 * @exception ServiceManagerException
	 */
	public Object masterInquireAgentByTemplate(ServiceParam param, InquiryRequest inquiryRequest) 
			throws BusinessException, ServiceManagerException {
		
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0026", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("ProducerTemplate.inquire");
		smi.addInputObject(inquiryRequest);

		// invoke the event using Service Manager
		ServiceManagerResult result = invoke(param, smi);

		// verify that we have a result
		List returnObjects = result.getReturnObjects();
		if (returnObjects == null || returnObjects.size() == 0)
			throw new BusinessServiceException("No record found");

		// return the first return object
		return returnObjects.get(0);
	}

	/**
	 * Adds a new AddressDetail
	 * 
	 * @param param
	 *            User session-specific run-time information.
	 * @param addressDetail
	 *            AddressDetail to be added
	 * @throws BusinessException
	 * @throws ServiceManagerException
	 */
	public void masterAddAddressPanel(ServiceParam param, AddressDetail addressDetail) 
			throws BusinessException, ServiceManagerException {
		
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0260", this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("Address.add");
		smi.addInputObject(addressDetail);

		// invoke the event using Service Manager
		invoke(param, smi);
	}

	/**
	 * Updates a selected AddressDetail
	 * 
	 * @param param
	 *            User session-specific run-time information.
	 * @param addressDetail
	 *            AddressDetail to be updated
	 * @throws BusinessException
	 * @throws ServiceManagerException
	 */
	public void masterUpdateAddressPanel(ServiceParam param, AddressDetail addressDetail) 
			throws BusinessException, ServiceManagerException {
		
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0260", this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("Address.update");
		smi.addInputObject(addressDetail);

		// invoke the event using Service Manager
		invoke(param, smi);
	}

	/**
	 * Deletes a selected AddressDetail
	 * 
	 * @param param
	 *            User session-specific run-time information.
	 * @param addressDetail
	 *            AddressDetail to be deleted
	 * @throws BusinessException
	 * @throws ServiceManagerException
	 */
	public void masterDeleteAddressPanel(ServiceParam param, AddressDetail addressDetail) 
			throws BusinessException, ServiceManagerException {
		
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0260", this, ServiceManagerInput.EVENT_MODE_DELETE);
		smi.setEventName("Address.delete");
		smi.addInputObject(addressDetail);

		// invoke the event using Service Manager
		invoke(param, smi);
	}

	public void masterDeleteAgentPersonal(ServiceParam param, AgentPersonal agentPersonal) 
			throws BusinessException, ServiceManagerException {
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0026", this, ServiceManagerInput.EVENT_MODE_DELETE);
		smi.setEventName("Producer.delete");
		smi.addInputObject(agentPersonal);

		// invoke the event using Service Manager
		invoke(param, smi);
	}

	// Inquire Templates
	public Object masterInquireProducerTemplateMaintenance(ServiceParam param, InquiryRequest inquiryRequest) 
			throws BusinessException, ServiceManagerException {
		
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0247", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("ProducerTemplates.inquire");
		smi.addInputObject(inquiryRequest);

		// invoke the event using Service Manager
		ServiceManagerResult result = invoke(param, smi);

		// verify that we have a result
		List returnObjects = result.getReturnObjects();
		if (returnObjects == null || returnObjects.size() == 0)
			throw new BusinessServiceException("No record found");

		// return the first return object
		return returnObjects.get(0);
	}

	public Object masterInquireAddress(ServiceParam param, InquiryRequest inquiryRequest) 
			throws BusinessException, ServiceManagerException {
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0260", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("Address.inquire");
		smi.addInputObject(inquiryRequest);

		// invoke the event using Service Manager
		ServiceManagerResult result = invoke(param, smi);

		// verify that we have a result
		List returnObjects = result.getReturnObjects();
		if (returnObjects == null || returnObjects.size() == 0)
			throw new BusinessServiceException("No record found");

		return returnObjects.get(0);
	}

	// Inquire
	public Object masterRecordChangeInquire(ServiceParam param, InquiryRequest masterRecordChange) 
			throws BusinessException, ServiceManagerException {
		
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0163", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("ProducerMasterRecordChange.inquire");
		smi.addInputObject(masterRecordChange);

		// invoke the event using Service Manager
		ServiceManagerResult result = invoke(param, smi);

		// verify that we have a result
		List returnObjects = result.getReturnObjects();
		if (returnObjects == null || returnObjects.size() == 0)
			throw new BusinessServiceException("No record found");

		// return the first return object
		return returnObjects.get(0);
	}

	// Update
	public void masterRecordChangeUpdate(ServiceParam param, MasterRecordChange masterRecordChange) 
			throws BusinessException, ServiceManagerException {
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0163", this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("ProducerMasterRecordChange.update");
		smi.addInputObject(masterRecordChange);

		// invoke the event using Service Manager
		invoke(param, smi);
	}

	// Inquire
	public Object masterInquireOfficeAddresses(ServiceParam param, InquiryRequest inquiryRequest) 
			throws BusinessException, ServiceManagerException {
		
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0261", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("OfficeAddress.inquire");
		smi.addInputObject(inquiryRequest);

		// invoke the event using Service Manager
		ServiceManagerResult result = invoke(param, smi);

		// verify that we have a result
		List returnObjects = result.getReturnObjects();
		if (returnObjects == null || returnObjects.size() == 0)
			throw new BusinessServiceException("No record found");

		// return the first return object
		return returnObjects.get(0);
	}

	/**
	 * Retrieve Agent Template record
	 * 
	 * @param param
	 *            User session-specific run-time information.
	 * 
	 * @param inquiryRequest
	 *            Data container holding the key information used to identify
	 *            the fetched Agent Template record.
	 * 
	 * @return The retrieved instance of AgentTemplateCopyObject.
	 * 
	 * @exception BusinessException
	 * @exception ServiceManagerException
	 */
	public Object masterInquireTemplate(ServiceParam param, InquiryRequest inquiryRequest) 
			throws BusinessException, ServiceManagerException {
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0246", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("Template.inquire");
		smi.addInputObject(inquiryRequest);

		// invoke the event using Service Manager
		ServiceManagerResult result = invoke(param, smi);

		// verify that we have a result
		List returnObjects = result.getReturnObjects();
		if (returnObjects == null || returnObjects.size() == 0)
			throw new BusinessServiceException("No record found");

		// return the first return object
		return returnObjects.get(0);
	}

	public List<ProdfaModel> masterSelectListFromPRODFA(ProdfaModel prodfaModel, UserContext context)
			throws DataAccessException {
		List<ProdfaModel> result = null;

		ProdfaDAO prodfaDao = new ProdfaDAOImpl(context);
		result = prodfaDao.selectListFromPRODFA(prodfaModel);

		if (result == null)
			result = new ArrayList<ProdfaModel>();

		return result;
	}

	public List<InfohistModel> masterGetInfohistRecords(InfohistModel model, UserContext context) 
			throws BusinessException {
		List<InfohistModel> result = null;

		try {
			InfohistDAO infoDao = new InfohistDAOImpl(context);
			result = infoDao.selectListFromINFOHIST(model);
		} catch (DataAccessException e) {
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		if (result == null)
			result = new ArrayList<InfohistModel>();

		return result;
	}

	// Inquire Agent Name
	public Object masterInquireAgentName(ServiceParam param, InquiryRequest inquiryRequest) 
			throws BusinessException, ServiceManagerException {
		
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0224", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("ProducerName.inquire");
		smi.addInputObject(inquiryRequest);

		// invoke the event using Service Manager
		ServiceManagerResult result = invoke(param, smi);

		// verify that we have a result
		List returnObjects = result.getReturnObjects();
		if (returnObjects == null || returnObjects.size() == 0)
			throw new BusinessServiceException("No record found");

		// return the first return object
		return returnObjects.get(0);
	}

	public List<InfohistModelImpl> masterGetInfohistRecords(InfohistModelImpl model, UserContext context)
			throws BusinessException {
		List<InfohistModelImpl> result = null;

		try {
			InfohistDAOImpl infoDao = new InfohistDAOImpl(context);
			result = infoDao.selectListFromINFOHIST(model);
		} catch (DataAccessException e) {
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		if (result == null)
			result = new ArrayList<InfohistModelImpl>();

		return result;
	}

	// Inquire
	public Object masterInquireNotepads(ServiceParam param, InquiryRequest inquiryRequest) 
			throws BusinessException, ServiceManagerException {
		
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0100", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("Notepads.inquire");
		smi.addInputObject(inquiryRequest);

		// invoke the event using Service Manager
		ServiceManagerResult result = invoke(param, smi);

		// verify that we have a result
		List returnObjects = result.getReturnObjects();
		if (returnObjects == null || returnObjects.size() == 0)
			throw new BusinessServiceException("No record found");

		// return the first return object
		return returnObjects.get(0);
	}

	// Inquire
	public Object masterInquireNotepad(ServiceParam param, InquiryRequest inquiryRequest) 
			throws BusinessException, ServiceManagerException {
		
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0243", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("Notepad.inquire");
		smi.addInputObject(inquiryRequest);

		// invoke the event using Service Manager
		ServiceManagerResult result = invoke(param, smi);

		// verify that we have a result
		List returnObjects = result.getReturnObjects();
		if (returnObjects == null || returnObjects.size() == 0)
			throw new BusinessServiceException("No record found");

		// return the first return object
		return returnObjects.get(0);
	}

	// Add
	public void masterAddNotepad(ServiceParam param, Notepad notepad)
			throws BusinessException, ServiceManagerException {
		
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0243", this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("Notepad.add");
		smi.addInputObject(notepad);

		// invoke the event using Service Manager
		invoke(param, smi);
	}

	// Update
	public void masterUpdateNotepad(ServiceParam param, Notepad notepad)
			throws BusinessException, ServiceManagerException {
		
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0243", this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("Notepad.update");
		smi.addInputObject(notepad);

		// invoke the event using Service Manager
		invoke(param, smi);
	}

	// Delete
	public void masterDeleteNotepad(ServiceParam param, Notepad notepad)
			throws BusinessException, ServiceManagerException {
		
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0243", this, ServiceManagerInput.EVENT_MODE_DELETE);
		smi.setEventName("Notepad.delete");
		smi.addInputObject(notepad);

		// invoke the event using Service Manager
		invoke(param, smi);
	}

	/**
	 * Inquiry from Apr
	 * 
	 * @param aprModel
	 * @return
	 */

	public List<AprModel> masterGetListFromAPR(AprModel aprModel, UserContext context) {
		return getAprDAO(context).selectListFromAPR(aprModel);
	}

	public List<CgrpModel> masterSelectListFromCGRP(UserContext userContext, CgrpModel requestModel) 
			throws DataAccessException {
		return getCgrpDao(userContext).selectListFromCGRP(requestModel);
	}

	private CgrpDAO getCgrpDao(UserContext userContext) {
		return (new CgrpDAOImpl(userContext));
	}

	public List<PrhiModel> masterSelectListFromPRHI(UserContext userContext, PrhiModel model) 
			throws DataAccessException {
		return getPrhiDao(userContext).selectListFromPRHI(model);
	}

	private PrhiDAO getPrhiDao(UserContext userContext) {
		return (new PrhiDAOImpl(userContext));
	}

	public List<CompfaModel> masterSelectListFromCOMPFA(CompfaModel model, UserContext context) 
			throws DataAccessException {
		List<CompfaModel> result = null;

		CompfaDAO compfaDao = new CompfaDAOImpl(context);
		result = compfaDao.selectListFromCOMPFA(model);

		if (result == null)
			result = new ArrayList<CompfaModel>();

		return result;
	}

	public Agency masterFindOfficeAgency(ServiceParam param, Agency requestData)
			throws DataAccessException {

		AgencyModel requestModel = new AgencyModelImpl();
		requestModel.setAgencyNumber(requestData.getAgencyNumber());
		requestModel.setCompanyCode(requestData.getCompanyCode());
		AgencyModel agencyModel = selectByPrimaryKey(param.getUserContext(), requestModel);
		if (agencyModel == null)
			return null;

		return getAgencyMaintainInfo(agencyModel);
	}

	private Agency getAgencyMaintainInfo(AgencyModel agencyModel) {
		Agency agency = new AgencyImpl();
		if (agencyModel.getAdvIntRateCode() != null) {
			agency.setAdvIntRateCode(agencyModel.getAdvIntRateCode());
		}
		if (agencyModel.getAgencyName() != null) {
			agency.setAgencyName(agencyModel.getAgencyName());
		}
		if (agencyModel.getAgencyNumber() != null) {
			agency.setAgencyNumber(agencyModel.getAgencyNumber());
		}
		if (agencyModel.getAgencyState() != null) {
			agency.setAgencyState(agencyModel.getAgencyState());
		}
		if (agencyModel.getAgencyType() != null) {
			agency.setAgencyType(agencyModel.getAgencyType());
		}
		if (agencyModel.getAprCounter() != null) {
			agency.setAprCounter(agencyModel.getAprCounter());
		}
		if (agencyModel.getCompanyCode() != null) {
			agency.setCompanyCode(agencyModel.getCompanyCode());
		}
		if (agencyModel.getDartEffectiveDte() != null) {
			agency.setDartEffectiveDte(agencyModel.getDartEffectiveDte());
		}
		if (agencyModel.getDartTerminDte() != null) {
			agency.setDartTerminDte(agencyModel.getDartTerminDte());
		}
		if (agencyModel.getDartTranslate() != null) {
			agency.setDartTranslate(agencyModel.getDartTranslate());
		}
		if (agencyModel.getEffectiveDte() != null) {
			agency.setEffectiveDte(agencyModel.getEffectiveDte());
		}
		if (agencyModel.getLastChangeDte() != null) {
			agency.setLastChangeDte(agencyModel.getLastChangeDte());
		}
		if (agencyModel.getLastChgOperator() != null) {
			agency.setLastChgOperator(agencyModel.getLastChgOperator());
		}
		if (agencyModel.getManagementAgent() != null) {
			agency.setManagementAgent(agencyModel.getManagementAgent());
		}
		if (agencyModel.getSecIntRateCode() != null) {
			agency.setSecIntRateCode(agencyModel.getSecIntRateCode());
		}
		if (agencyModel.getTerminationDte() != null) {
			agency.setTerminationDte(agencyModel.getTerminationDte());
		}
		if (agencyModel.getTimeStamp() != null) {
			agency.setTimeStamp(agencyModel.getTimeStamp());
		}
		if (agencyModel.getUserArea1() != null) {
			agency.setUserArea1(agencyModel.getUserArea1());
		}
		if (agencyModel.getUserArea2() != null) {
			agency.setUserArea2(agencyModel.getUserArea2());
		}
		return agency;
	}

	private AgencyModel selectByPrimaryKey(UserContext context, AgencyModel requestModel) 
			throws DataAccessException {
		return getAgencyDao(context).selectByPrimaryKey(requestModel);
	}

	private AgencyDAO getAgencyDao(UserContext context) {
		return (new AgencyDAOImpl(context));
	}

	// Inquire
	public Object masterInquireMasterAgentByTaxId(ServiceParam param, InquiryRequest inquiryRequest) 
			throws BusinessException, ServiceManagerException {
		
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0163", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("MasterAgentId.inquire");
		smi.addInputObject(inquiryRequest);

		// invoke the event using Service Manager
		ServiceManagerResult result = invoke(param, smi);

		// verify that we have a result
		List returnObjects = result.getReturnObjects();
		if (returnObjects == null || returnObjects.size() == 0)
			throw new BusinessServiceException("No record found");

		// return the first return object
		return returnObjects.get(0);
	}

	// Inquire
	public Object masterInquireOffice(ServiceParam param, InquiryRequest inquiryRequest) 
			throws BusinessException, ServiceManagerException {
		
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0025", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("Office.inquire");
		inquiryRequest.setUserContext(param.getUserContext());
		smi.addInputObject(inquiryRequest);

		// invoke the event using Service Manager
		ServiceManagerResult result = invoke(param, smi);

		// verify that we have a result
		List returnObjects = result.getReturnObjects();
		if (returnObjects == null || returnObjects.size() == 0)
			throw new BusinessServiceException("No record found");

		// return the first return object
		return returnObjects.get(0);
	}

	public Object masterFindActiveAcr(ServiceParam param, InquiryRequest inquiryRequest) 
			throws BusinessException, ServiceManagerException {
		
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0186", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("Agreement.findActiveAcr");
		smi.addInputObject(inquiryRequest);

		// invoke the event using Service Manager
		ServiceManagerResult result = invoke(param, smi);

		// verify that we have a result
		List returnObjects = result.getReturnObjects();
		if (returnObjects == null || returnObjects.size() == 0)
			throw new BusinessServiceException("No record found");

		// return the first return object
		return returnObjects.get(0);
	}

	// inquire MPR
	public List<MprModel> masterInquireMPR(MprModel model, UserContext context)
			throws DataAccessException {
		return getMprDAO(context).selectListFromMPR(model);
	}

	public MprModel masterInquireMPRByMasterCompanyCodeAgentId(MprModel model, UserContext context) 
			throws DataAccessException {
		return getMprDAO(context).selectByPrimaryKey(model);
	}

	private MprDAO getMprDAO(UserContext userContext) {
		return (new MprDAOImpl(userContext));
	}

	// Delete
	public void masterMailingLabelsDelete(ServiceParam param, MailingLabelRequestAdd mailingLabelRequestAdd)
			throws BusinessException, ServiceManagerException {
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0202", this, ServiceManagerInput.EVENT_MODE_DELETE);
		smi.setEventName("MailingLabels.delete");
		smi.addInputObject(mailingLabelRequestAdd);

		// invoke the event using Service Manager
		invoke(param, smi);
	}

	public void masterUpdateMassPolicyProducerOfficeChange(ServiceParam param, MassPolicyProducerOfficeChange massPolicyProducerOfficeChange) 
			throws BusinessException, ServiceManagerException {
		
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0196", this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("MassPolicyProducerOfficeChangeService.update");
		smi.addInputObject(massPolicyProducerOfficeChange);

		// invoke the event using Service Manager
		invoke(param, smi);
	}

	public void masterMassProducerTerminationDelete(ServiceParam param, PendingMassTerminationRecord massTerminationRecord)
			throws BusinessException, ServiceManagerException {
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0221", this, ServiceManagerInput.EVENT_MODE_DELETE);
		smi.setEventName("MassProducerTermination.delete");
		smi.addInputObject(massTerminationRecord);

		// invoke the event using Service Manager
		invoke(param, smi);
	}

	// Update Mass Superior Producer
	public void masterMassSuperiorProducerChangeUpdate(ServiceParam param, MassSupProdChange massSupProdChange) 
			throws BusinessException, ServiceManagerException {
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0197", this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("MassSuperiorProducerChange.update");
		smi.addInputObject(massSupProdChange);

		// invoke the event using Service Manager
		invoke(param, smi);
	}

	public void masterDeleteBalAdj(ServiceParam param, BalanceAdjustment balanceAdjustment) 
			throws BusinessException, ServiceManagerException {
		
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0191", this, ServiceManagerInput.EVENT_MODE_DELETE);
		smi.setEventName("FinBalAdj.delete");
		smi.addInputObject(balanceAdjustment);

		// invoke the event using Service Manager
		invoke(param, smi);
	}

	public void masterDeleteFinMain(ServiceParam param, FinancialMaintenance financialMaintenance)
			throws BusinessException, ServiceManagerException {
		
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0192", this, ServiceManagerInput.EVENT_MODE_DELETE);
		smi.setEventName("ProdFinMaintenance.delete");
		smi.addInputObject(financialMaintenance);

		// invoke the event using Service Manager
		invoke(param, smi);
	}

	public void masterDeleteCoverageAddTransaction(ServiceParam param, CoverageAddTrx coverageAddTrx) 
			throws BusinessException, ServiceManagerException {
		
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0200", this, ServiceManagerInput.EVENT_MODE_DELETE);
		smi.setEventName("ProducerCorrection.deleteCoverageAdd");
		smi.addInputObject(coverageAddTrx);

		// invoke the event using Service Manager
		invoke(param, smi);
	}

	public void masterDeletePolicyAddTransaction(ServiceParam param, PolicyAddTrx policyAddTrx) 
			throws BusinessException, ServiceManagerException {
		
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0198", this, ServiceManagerInput.EVENT_MODE_DELETE);
		smi.setEventName("ProducerCorrection.deletePolicyAdd");
		smi.addInputObject(policyAddTrx);

		// invoke the event using Service Manager
		invoke(param, smi);
	}

	public void masterIdChangeUpdate(ServiceParam param, IdChange idChange)
			throws BusinessException, ServiceManagerException {
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0201", this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("IdChange.update");
		smi.addInputObject(idChange);

		// invoke the event using Service Manager
		invoke(param, smi);
	}

	public void masterDeletePreCalc(ServiceParam param, PreCalculatedAdjustment preCalculatedAdjustment)
			throws BusinessException, ServiceManagerException {
		
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0216", this, ServiceManagerInput.EVENT_MODE_DELETE);
		smi.setEventName("PreCalcAdjustments.delete");
		smi.addInputObject(preCalculatedAdjustment);

		// invoke the event using Service Manager
		invoke(param, smi);
	}

	// Update Template
	public void masterUpdateTemplate(ServiceParam param, AgentTemplateUpdate agentTemplateUpdateObj) 
			throws BusinessException, ServiceManagerException {
		
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0246", this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("Template.update");
		smi.addInputObject(agentTemplateUpdateObj);

		// invoke the event using Service Manager
		invoke(param, smi);
	}

	// Delete Template
	public void masterDeleteTemplate(ServiceParam param, AgentTemplate agentTemplate) 
			throws BusinessException, ServiceManagerException {
		
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0246", this, ServiceManagerInput.EVENT_MODE_DELETE);
		smi.setEventName("Template.delete");
		smi.addInputObject(agentTemplate);

		// invoke the event using Service Manager
		invoke(param, smi);
	}

	// Inquire Contracts
	public Object masterInquireContractsTemplate(ServiceParam param, InquiryRequest inquiryRequest) 
			throws BusinessException, ServiceManagerException {
		
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0249", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("TemplateContracts.inquire");
		smi.addInputObject(inquiryRequest);
		// invoke the event using Service Manager
		ServiceManagerResult result = invoke(param, smi);

		// verify that we have a result
		List returnObjects = result.getReturnObjects();
		if (returnObjects == null || returnObjects.size() == 0)
			throw new BusinessServiceException("No record found");

		// return the first return object
		return returnObjects.get(0);
	}

	/**
	 * Fetches a list of AGTHIST records
	 * 
	 * @param userContext
	 *            User session-specific run-time information
	 * @param agthistModel
	 *            Object containing query parameters
	 * @return List containing AGTHIST records
	 * @throws DataAccessException
	 */
	public List<AgthistModel> masterSelectListFromAGTHIST(UserContext userContext, AgthistModel model)
			throws DataAccessException {
		return getAgthistDAO(userContext).selectListFromAGTHIST(model);
	}
	
	public Flexible_compensation_schemaModel masterGetSchemaNameBySchemaId(Flexible_compensation_schemaModel model, ServiceParam param)
			throws DataAccessException {
		return getFlexible_compensation_schemaDAO(param.getUserContext()).selectByPrimaryKey(model);
	}
	
	private Flexible_compensation_schemaDAO getFlexible_compensation_schemaDAO(UserContext userContext) {
		return (new Flexible_compensation_schemaDAOImpl(userContext));
	}

	private AgthistDAO getAgthistDAO(UserContext userContext) {
		return (new AgthistDAOImpl(userContext));
	}
	
	// Inquire
	public CompModel masterGetAppointmentIndicator(UserContext context, CompModel model)
			throws DataAccessException {
		CompDAO compDao = new CompDAOImpl(context);
		return compDao.selectAppointmentIndFromCOMP(model);
	}
	
	public List<TobroModel> masterGetErrorMessagesByCompanyCodeAndErrorCodes(TobroModel model, UserContext context) throws DataAccessException {

		TobroDAOImpl tobroDao = new TobroDAOImpl(context);
		return tobroDao.selectErrorMessagesFromTOBROByCompanyCodeAndErrorCodes(model);

	}

}