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
import com.csc.fsg.life.pplus.arch.bo.Agency;
import com.csc.fsg.life.pplus.arch.bo.AgthistModel;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.ContractModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.bo.Tob2oModel;
import com.csc.fsg.life.pplus.arch.service.CompRuleLookupService;

/* Modifications: PPLUSDEV-19262 */

public class CompRuleLookupTests extends UnitTestBase {

	@Test
	public void CompRuleLookupInquiry() throws BusinessException {
		log.debug("Running Detail search inquiry test...");

		final String CASE_ID = "compRuleLookup-search";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String producerId = testCaseInput.getPropertyValue("producerId");
		ServiceParam serviceParam = inputManager.buildServiceParam();
		Producer requestData = getBean(Producer.class);
		requestData.setCompanyCode(companyCode);
		requestData.setProducerId(producerId);

		CompRuleLookupService searchService = getBean(CompRuleLookupService.class);
		Producer results = searchService.findProducer(serviceParam, requestData);
		assertNotNull(results, "Agent Id details");

	}
	
	@Test
	public void compRuleLookupSearch() throws BusinessException {
		log.debug("Running Detail search inquiry test...");

		final String CASE_ID = "compRuleLookup-search";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		ServiceParam serviceParam = inputManager.buildServiceParam();
		Producer requestData = getBean(Producer.class);
		requestData.setCompanyCode(companyCode);
		requestData.setProducerId("SAR0020");

		CompRuleLookupService searchService = getBean(CompRuleLookupService.class);
		Producer results = searchService.findProducer(serviceParam, requestData);
		assertNull(results, "A Null Agent Id details returned from Detailed search");

	}

	@Test
	public void findAlphaRecords() throws BusinessException {
		final String CASE_ID = "compRuleLookup-search";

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

		CompRuleLookupService searchService = getBean(CompRuleLookupService.class);
		Object results = searchService.findAlphaRecords(serviceParam, inquiryRequest);
		assertNotNull(results, "Name details");

	}

	@Test
	public void selectAgentNameFromAPR() throws BusinessException {
		final String CASE_ID = "compRuleLookup-search";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agentId = testCaseInput.getPropertyValue("producerId");
		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		AprModel aprModel = getBean(AprModel.class);
		aprModel.setCompanyCode(companyCode);
		aprModel.setAgentId(agentId);

		CompRuleLookupService searchService = getBean(CompRuleLookupService.class);
		AprModel results = searchService.selectAgentNameFromAPR(aprModel, context);
		assertNotNull(results, "Agent Name details");

	}

	@Test
	public void getPlanCodes() throws BusinessException {
		final String CASE_ID = "compRuleLookup-search";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		Tob2oModel tob2oModel = getBean(Tob2oModel.class);
		tob2oModel.setCompanyCode(companyCode);
		tob2oModel.setContractType("100000");

		CompRuleLookupService searchService = getBean(CompRuleLookupService.class);
		List<String> planCodes = searchService.getPlanCodes(serviceParam, tob2oModel);
		assertNotNull(planCodes,"Plan Codes details");

	}

	@Test
	public void findOfficeAgency() throws BusinessException {
		final String CASE_ID = "compRuleLookup-search";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		ServiceParam serviceParam = inputManager.buildServiceParam();
		Agency requestData = getBean(Agency.class);
		requestData.setAgencyNumber("OFFBCD");
		requestData.setCompanyCode(companyCode);

		CompRuleLookupService searchService = getBean(CompRuleLookupService.class);
		Agency office = searchService.findOfficeAgency(serviceParam, requestData);
		assertNotNull(office, "Office Id details");

	}

	@Test
	public void selectListFromAGTHIST() throws BusinessException {
		final String CASE_ID = "compRuleLookup-search";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		AgthistModel agthistModel = getBean(AgthistModel.class);
		agthistModel.setCompanyCode(companyCode);
		agthistModel.setPolicyNumber("NEYADVS002");
		agthistModel.setOriginalTrxCode("CAJX");

		CompRuleLookupService searchService = getBean(CompRuleLookupService.class);
		List<AgthistModel> agthistRecords = searchService.selectListFromAGTHIST(context, agthistModel);
		assertNotNull(agthistRecords);

	}

	@Test
	public void selectByMstrAgtIdFromAPR() throws BusinessException {

		final String CASE_ID = "compRuleLookup-search";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String mstrAgentId = testCaseInput.getPropertyValue("mstrAgentId");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		AprModel requestData = getBean(AprModel.class);
		requestData.setMstrAgentId(mstrAgentId);

		CompRuleLookupService searchService = getBean(CompRuleLookupService.class);
		List<AprModel> aprList = searchService.selectByMstrAgtIdFromAPR(context, requestData);
		assertNotNull(aprList.isEmpty(), "Agent details");
	}

	@Test
	public void selectListFromCONTRACT() throws BusinessException {
		final String CASE_ID = "compRuleLookup-search";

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

		CompRuleLookupService searchService = getBean(CompRuleLookupService.class);
		List<ContractModel> contractList = searchService.selectListFromCONTRACT(context, contractModel);
		assertNotNull(contractList, "Contract details of a Producer");

	}

	@Test
	public void inquireAPRByCompanyCodeAgentId() throws BusinessException {
		log.debug("Running Detail search inquiry test...");

		final String CASE_ID = "compRuleLookup-search";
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

		CompRuleLookupService searchService = getBean(CompRuleLookupService.class);
		AprModel aprList = searchService.inquireAPRByCompanyCodeAgentId(aprModel, context);
		assertNotNull(aprList, "Agent Id details");

	}

	@Test
	public void findTemplateInfo() throws BusinessException {
		log.debug("Running Detail search inquiry test...");

		final String CASE_ID = "compRuleLookup-search";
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

		CompRuleLookupService searchService = getBean(CompRuleLookupService.class);
		searchService.findTemplateInfo(aprModel, serviceParam);

	}

	@Test
	public void findSuperiorNameInfo() throws BusinessException {
		log.debug("Running Detail search inquiry test...");

		final String CASE_ID = "compRuleLookup-search";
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

		CompRuleLookupService searchService = getBean(CompRuleLookupService.class);
		searchService.findSuperiorNameInfo(aprModel, serviceParam);

	}

	@Test
	public void findTemplateInfoNull() throws BusinessException {
		log.debug("Running Detail search inquiry test...");

		final String CASE_ID = "compRuleLookup-search";
		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		AprModel aprModel = getBean(AprModel.class);
		aprModel.init(context);
		aprModel.setCompanyCode(companyCode);
		aprModel.setAgentId("SAR0090");

		CompRuleLookupService searchService = getBean(CompRuleLookupService.class);
		searchService.findTemplateInfo(aprModel, serviceParam);

	}

	@Test
	public void findSuperiorNameInfoNull() throws BusinessException {
		log.debug("Running Detail search inquiry test...");

		final String CASE_ID = "compRuleLookup-search";
		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		AprModel aprModel = getBean(AprModel.class);
		aprModel.init(context);
		aprModel.setCompanyCode(companyCode);
		aprModel.setAgentId("SAR0090");

		CompRuleLookupService searchService = getBean(CompRuleLookupService.class);
		searchService.findSuperiorNameInfo(aprModel, serviceParam);

	}
}
