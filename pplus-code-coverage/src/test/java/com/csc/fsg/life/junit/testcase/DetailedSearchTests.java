package com.csc.fsg.life.junit.testcase;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.List;

import org.junit.jupiter.api.Test;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.junit.support.InputManager;
import com.csc.fsg.life.junit.support.TestCaseInput;
import com.csc.fsg.life.junit.support.UnitTestBase;
import com.csc.fsg.life.pplus.arch.bo.AddrModel;
import com.csc.fsg.life.pplus.arch.bo.Agency;
import com.csc.fsg.life.pplus.arch.bo.AgtccModel;
import com.csc.fsg.life.pplus.arch.bo.AgthistModel;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.ContractModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.MprModel;
import com.csc.fsg.life.pplus.arch.bo.PolhistModel;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.service.DetailedSearchService;

/* Modifications: PPLUSDEV-19243 */

public class DetailedSearchTests extends UnitTestBase {

	@Test
	public void detailedSearchInquiry() throws BusinessException {
		log.debug("Running Detail search inquiry test...");

		final String CASE_ID = "detail-search";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String producerId = testCaseInput.getPropertyValue("producerId");
		ServiceParam serviceParam = inputManager.buildServiceParam();
		Producer requestData = getBean(Producer.class);
		requestData.setCompanyCode(companyCode);
		requestData.setProducerId(producerId);

		DetailedSearchService searchService = getBean(DetailedSearchService.class);
		Producer results = searchService.findProducer(serviceParam, requestData);
		assertNotNull(results, "Agent Id details");

	}

	@Test
	public void findProducer_NullCheck() throws BusinessException {
		log.debug("Running Detail search inquiry test...");

		final String CASE_ID = "detail-search";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		ServiceParam serviceParam = inputManager.buildServiceParam();
		Producer requestData = getBean(Producer.class);
		requestData.setCompanyCode(companyCode);
		requestData.setProducerId("SAR0020");

		DetailedSearchService searchService = getBean(DetailedSearchService.class);
		Producer results = searchService.findProducer(serviceParam, requestData);
		assertNull(results, "A Null Agent Id details returned from Detailed search");

	}

	@Test
	public void findNameRecords() throws BusinessException {
		final String CASE_ID = "detail-search";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		InquiryRequest inquiryRequest = getBean(InquiryRequest.class);
		inquiryRequest.init(context);
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setEnteredName("COOPERATION");
		inquiryRequest.setEnteredRecordType("X");

		DetailedSearchService searchService = getBean(DetailedSearchService.class);
		Object results = searchService.findNameRecords(serviceParam, inquiryRequest);
		assertNotNull(results, "Name details");

	}

	@Test
	public void findPolicyHistory() throws BusinessException {
		log.debug("Running Detail search inquiry test...");

		final String CASE_ID = "detail-search";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String policyNumber = testCaseInput.getPropertyValue("policyNumber");
		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		PolhistModel polhistModel = getBean(PolhistModel.class);
		polhistModel.init(context);
		polhistModel.setCompanyCode(companyCode);
		polhistModel.setPolicyNumber(policyNumber);

		DetailedSearchService searchService = getBean(DetailedSearchService.class);
		List<PolhistModel> polhistRecords = searchService.findPolicyHistory(polhistModel, serviceParam);
		assertNotNull(polhistRecords, "Policy History details");

	}

	@Test
	public void findPolicy() throws BusinessException {
		log.debug("Running Detail search inquiry test...");

		final String CASE_ID = "detail-search";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String policyNumber = testCaseInput.getPropertyValue("policyNumber");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		InquiryRequest inquiryReq = getBean(InquiryRequest.class);
		inquiryReq.setCompanyCode(companyCode);
		inquiryReq.setMasterId(DAOUtils.getJustifiedString(policyNumber, 15));

		DetailedSearchService searchService = getBean(DetailedSearchService.class);
		Object polhistRecords = searchService.findPolicy(serviceParam, inquiryReq);
		assertNotNull(polhistRecords, "Policy Id details");

	}

	@Test
	public void inquireNotepads() throws BusinessException {
		log.debug("Running Detail search inquiry test...");

		final String CASE_ID = "detail-search";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String policyNumber = testCaseInput.getPropertyValue("policyNumber");
		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		InquiryRequest inquiryReq = getBean(InquiryRequest.class);
		inquiryReq.init(context);
		inquiryReq.setCompanyCode(companyCode);
		inquiryReq.setPplusPolNum(DAOUtils.getJustifiedString(policyNumber, 15));

		DetailedSearchService searchService = getBean(DetailedSearchService.class);
		Object results = searchService.inquireNotepads(serviceParam, inquiryReq);
		assertNotNull(results, "Notepad Id details");

	}

	@Test
	public void selectByNpnFromMPR() throws BusinessException {
		log.debug("Running Detail search inquiry test...");

		InputManager inputManager = getBean(InputManager.class);
		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		MprModel requestData = getBean(MprModel.class);
		requestData.init(context);
		requestData.setNationalProdNo("9999999999");

		DetailedSearchService searchService = getBean(DetailedSearchService.class);
		List<MprModel> results = searchService.selectByNpnFromMPR(context, requestData);
		assertNotNull(results, "Agent Id details");

	}

	@Test
	public void selectByCrdFromAPR() throws BusinessException {
		log.debug("Running Detail search inquiry test...");

		InputManager inputManager = getBean(InputManager.class);
		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		AprModel requestData = getBean(AprModel.class);
		requestData.init(context);
		requestData.setCrdNumber("888");

		DetailedSearchService searchService = getBean(DetailedSearchService.class);
		List<AprModel> aprList = searchService.selectByCrdFromAPR(context, requestData);
		assertNotNull(aprList, "Agent Id details");

	}

	@Test
	public void findOfficeAgency() throws BusinessException {
		final String CASE_ID = "detail-search";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		ServiceParam serviceParam = inputManager.buildServiceParam();
		Agency requestData = getBean(Agency.class);
		requestData.setAgencyNumber("OFFBCD");
		requestData.setCompanyCode(companyCode);

		DetailedSearchService searchService = getBean(DetailedSearchService.class);
		Agency office = searchService.findOfficeAgency(serviceParam, requestData);
		assertNotNull(office, "Office Id details");

	}

	@Test
	public void selectListFromAGTHIST() throws BusinessException {
		final String CASE_ID = "detail-search";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		AgthistModel agthistModel = getBean(AgthistModel.class);
		agthistModel.setCompanyCode(companyCode);
		agthistModel.setPolicyNumber("NEYADVS002");
		agthistModel.setOriginalTrxCode("CAJX");

		DetailedSearchService searchService = getBean(DetailedSearchService.class);
		List<AgthistModel> agthistRecords = searchService.selectListFromAGTHIST(context, agthistModel);
		assertNotNull(agthistRecords);

	}

	@Test
	public void selectByTaxIdFromAPR() throws BusinessException {

		InputManager inputManager = getBean(InputManager.class);
		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		AprModel requestData = getBean(AprModel.class);
		requestData.setTaxNumber("321321369");

		DetailedSearchService searchService = getBean(DetailedSearchService.class);
		List<AprModel> aprList = searchService.selectByTaxIdFromAPR(context, requestData);
		assertNotNull(aprList.isEmpty(), "APR table details");
	}

	@Test
	public void selectByMstrAgtIdFromAPR() throws BusinessException {

		final String CASE_ID = "detail-search";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String mstrAgentId = testCaseInput.getPropertyValue("mstrAgentId");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		AprModel requestData = getBean(AprModel.class);
		requestData.setMstrAgentId(mstrAgentId);

		DetailedSearchService searchService = getBean(DetailedSearchService.class);
		List<AprModel> aprList = searchService.selectByMstrAgtIdFromAPR(context, requestData);
		assertNotNull(aprList.isEmpty(), "Agent details");
	}

	@Test
	public void selectListFromCONTRACT() throws BusinessException {
		final String CASE_ID = "detail-search";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String producerId = testCaseInput.getPropertyValue("producerId");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		ContractModel contractModel = getBean(ContractModel.class);
		contractModel.init(context);
		contractModel.setCompanyCode(companyCode);
		contractModel.setAgentId(DAOUtils.getJustifiedString(producerId.trim().toUpperCase(), 10));

		DetailedSearchService searchService = getBean(DetailedSearchService.class);
		List<ContractModel> contractList = searchService.selectListFromCONTRACT(context, contractModel);
		assertNotNull(contractList, "Contract details of a Producer");

	}

	@Test
	public void selectListFromAGTCC() throws BusinessException {

		final String CASE_ID = "detail-search";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agentId = testCaseInput.getPropertyValue("producerId");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		AgtccModel requestData = getBean(AgtccModel.class);
		requestData.setCompanyCode(companyCode);
		requestData.setAgentId(agentId);

		DetailedSearchService searchService = getBean(DetailedSearchService.class);
		List<AgtccModel> results = searchService.selectListFromAGTCC(context, requestData);
		assertNotNull(results.isEmpty(), "communication number details of a producer");
	}

	@Test
	public void selectListFromADDR() throws BusinessException {

		final String CASE_ID = "detail-search";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agentId = testCaseInput.getPropertyValue("producerId");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		AddrModel addrRequestData = getBean(AddrModel.class);
		addrRequestData.setCompanyCode(companyCode);
		addrRequestData.setAddressId(agentId);

		DetailedSearchService searchService = getBean(DetailedSearchService.class);
		List<AddrModel> results = searchService.selectListFromADDR(context, addrRequestData);
		assertNotNull(results.isEmpty(), "Address details of a producer");
	}

	@Test
	public void inquireAPRByCompanyCodeAgentId() throws BusinessException {
		log.debug("Running Detail search inquiry test...");

		final String CASE_ID = "detail-search";
		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agentId = testCaseInput.getPropertyValue("producerId");
		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		AprModel aprModel = getBean(AprModel.class);
		aprModel.init(context);
		aprModel.setCompanyCode(companyCode);
		aprModel.setAgentId(agentId);

		DetailedSearchService searchService = getBean(DetailedSearchService.class);
		AprModel aprList = searchService.inquireAPRByCompanyCodeAgentId(aprModel, context);
		assertNotNull(aprList, "Agent Id details");

	}

	@Test
	public void inquireMPRByMasterCompanyCodeAgentId() throws BusinessException {
		log.debug("Running Detail search inquiry test...");

		final String CASE_ID = "detail-search";
		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String mstrCompanyCode = testCaseInput.getPropertyValue("mstrCompanyCode");
		String mstrAgentId = testCaseInput.getPropertyValue("mstrAgentId");
		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		MprModel mprModel = getBean(MprModel.class);
		mprModel.init(context);
		mprModel.setMstrCompanyCode(mstrCompanyCode);
		mprModel.setMstrAgentId(mstrAgentId);

		DetailedSearchService searchService = getBean(DetailedSearchService.class);
		MprModel results = searchService.inquireMPRByMasterCompanyCodeAgentId(mprModel, context);
		assertNotNull(results, "Agent Id details");

	}

	@Test
	public void findTemplateInfo() throws BusinessException {
		log.debug("Running Detail search inquiry test...");

		final String CASE_ID = "detail-search";
		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agentId = testCaseInput.getPropertyValue("producerId");
		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		AprModel aprModel = getBean(AprModel.class);
		aprModel.init(context);
		aprModel.setCompanyCode(companyCode);
		aprModel.setAgentId(agentId);

		DetailedSearchService searchService = getBean(DetailedSearchService.class);
		searchService.findTemplateInfo(aprModel, serviceParam);

	}

	@Test
	public void findSuperiorNameInfo() throws BusinessException {
		log.debug("Running Detail search inquiry test...");

		final String CASE_ID = "detail-search";
		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agentId = testCaseInput.getPropertyValue("producerId");
		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		AprModel aprModel = getBean(AprModel.class);
		aprModel.init(context);
		aprModel.setCompanyCode(companyCode);
		aprModel.setAgentId(agentId);

		DetailedSearchService searchService = getBean(DetailedSearchService.class);
		searchService.findSuperiorNameInfo(aprModel, serviceParam);

	}

	@Test
	public void findTemplateInfoNull() throws BusinessException {
		log.debug("Running Detail search inquiry test...");

		final String CASE_ID = "detail-search";
		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		AprModel aprModel = getBean(AprModel.class);
		aprModel.init(context);
		aprModel.setCompanyCode(companyCode);
		aprModel.setAgentId("SAR0090");

		DetailedSearchService searchService = getBean(DetailedSearchService.class);
		searchService.findTemplateInfo(aprModel, serviceParam);

	}

	@Test
	public void findSuperiorNameInfoNull() throws BusinessException {
		log.debug("Running Detail search inquiry test...");

		final String CASE_ID = "detail-search";
		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		AprModel aprModel = getBean(AprModel.class);
		aprModel.init(context);
		aprModel.setCompanyCode(companyCode);
		aprModel.setAgentId("SAR0090");

		DetailedSearchService searchService = getBean(DetailedSearchService.class);
		searchService.findSuperiorNameInfo(aprModel, serviceParam);

	}
}
