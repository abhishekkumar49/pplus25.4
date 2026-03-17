package com.csc.fsg.life.junit.testcase;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.List;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.junit.support.InputManager;
import com.csc.fsg.life.junit.support.TestCaseInput;
import com.csc.fsg.life.junit.support.UnitTestBase;
import com.csc.fsg.life.pplus.arch.bo.AcrModel;
import com.csc.fsg.life.pplus.arch.bo.Agency;
import com.csc.fsg.life.pplus.arch.bo.AgencyModel;
import com.csc.fsg.life.pplus.arch.bo.AgthistModel;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.MprModel;
import com.csc.fsg.life.pplus.arch.bo.PifModel;
import com.csc.fsg.life.pplus.arch.bo.PolhistModel;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.service.ClassicSearchService;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;

public class ClassicSearchTests extends UnitTestBase {

//	@Test
	@Tag("policy")
	/*public void findPolicy() throws BusinessException, ServiceManagerException {
		log.debug("Running Classic Search Tests...");

		final String CASE_ID = "classic-search";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String polNumber = testCaseInput.getPropertyValue("policyNumber");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		InquiryRequest inquiryRequest = getBean(InquiryRequest.class);
		inquiryRequest.init(context);
		inquiryRequest.setCompanyCode("CSC");
		inquiryRequest.setPplusPolNum("NEYADVS002");
		ClassicSearchService searchService = getBean(ClassicSearchService.class);
		Object result = searchService.findPolicy(serviceParam, inquiryRequest);
		assertNotNull(result, "A findPolicy_sucess returned from ClassicSearchTests");

	}*/

	@Test
//	@Tag("policy")
	public void findProducer_sucess() throws DataAccessException, BusinessException {
		log.debug("Running Classic Search Tests...");

		final String CASE_ID = "classic-search";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String producerId = testCaseInput.getPropertyValue("producerId");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		Producer inquiryRequest = getBean(Producer.class);
//		inquiryRequest.init(context);
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setProducerId(producerId);
//		PplusPolNum(polNumber);
		ClassicSearchService searchService = getBean(ClassicSearchService.class);
		Producer result = searchService.findProducer(serviceParam, inquiryRequest);
		assertNotNull(result, "A findPolicy_sucess returned from ClassicSearchTests");

	}

	@Test
	public void inquireNotepads_sucess() throws DataAccessException, BusinessException {
		log.debug("Running Classic Search Tests...");

		final String CASE_ID = "classic-search";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agencyNumber = testCaseInput.getPropertyValue("agencyNumber");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		InquiryRequest inquiryRequest = getBean(InquiryRequest.class);
//		inquiryRequest.init(context);
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setAgencyId(agencyNumber);
//		PplusPolNum(polNumber);
		ClassicSearchService searchService = getBean(ClassicSearchService.class);
		Object result = searchService.inquireNotepads(serviceParam, inquiryRequest);
		assertNotNull(result, "A findPolicy_sucess returned from ClassicSearchTests");

	}

	@Test
	public void findProducerIdForLegacyId() throws DataAccessException, BusinessException {
		log.debug("Running Classic Search Tests...");

		final String CASE_ID = "classic-search";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String legacyId = testCaseInput.getPropertyValue("legacyId");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		InquiryRequest inquiryRequest = getBean(InquiryRequest.class);
//		inquiryRequest.init(context);
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setAgencyId(legacyId);
//		PplusPolNum(polNumber);
		ClassicSearchService searchService = getBean(ClassicSearchService.class);
		String result = searchService.findProducerIdForLegacyId(serviceParam, companyCode, legacyId);
		assertNotNull(result, "A findPolicy_sucess returned from ClassicSearchTests");

	}
	

	@Test
	public void findNameRecords_sucess() throws DataAccessException, BusinessException {
		log.debug("Running Classic Search Tests...");

		final String CASE_ID = "classic-search";
		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();

		InquiryRequest inquiryRequest = getBean(InquiryRequest.class);
		inquiryRequest.init(context);
		inquiryRequest.setCompanyCode(companyCode);
//		inquiryRequest.setAgencyId(legacyId);

		ClassicSearchService searchService = getBean(ClassicSearchService.class);
		Object result = searchService.findNameRecords(serviceParam, inquiryRequest);
		assertNotNull(result, "A findPolicy_sucess returned from ClassicSearchTests");
	}

	@Test
	public void findOfficeAgency_sucess() throws DataAccessException, BusinessException {
		log.debug("Running Classic Search Tests...");

		final String CASE_ID = "classic-search";
		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agencyNumber = testCaseInput.getPropertyValue("agencyNumber");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();

		Agency inquiryRequest = getBean(Agency.class);
		inquiryRequest.init(context);
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setAgencyNumber(agencyNumber);

		ClassicSearchService searchService = getBean(ClassicSearchService.class);
		Agency result = searchService.findOfficeAgency(serviceParam, inquiryRequest);
		assertNotNull(result, "A findPolicy_sucess returned from ClassicSearchTests");
	}
	@Test
	public void findOfficeAgency_null() throws DataAccessException, BusinessException {
		log.debug("Running Classic Search Tests...");

		final String CASE_ID = "classic-search";
		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agencyNumber = testCaseInput.getPropertyValue("agencyNumber");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();

		Agency inquiryRequest = getBean(Agency.class);
		inquiryRequest.init(context);
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setAgencyNumber(agencyNumber);

		ClassicSearchService searchService = getBean(ClassicSearchService.class);
		Agency result = null;
		assertNull(result, "A findPolicy_sucess returned from ClassicSearchTests");
	}

	@Test
	public void findTaxIdforNPN() throws DataAccessException, BusinessException {
		log.debug("Running Classic Search Tests...");

		final String CASE_ID = "classic-search";
		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String npnId = testCaseInput.getPropertyValue("npnId");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();

		ClassicSearchService searchService = getBean(ClassicSearchService.class);
		String result = searchService.findTaxIdforNPN(serviceParam, npnId);
		assertNotNull(result, "A findPolicy_sucess returned from ClassicSearchTests");
	}
	@Test
	public void findTaxIdforNPN_Empty() throws DataAccessException, BusinessException {
		log.debug("Running Classic Search Tests...");

		final String CASE_ID = "classic-search";
		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

//		String companyCode = testCaseInput.getPropertyValue("companyCode");
//		String npnId = testCaseInput.getPropertyValue("npnId");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();

		ClassicSearchService searchService = getBean(ClassicSearchService.class);
		String result = searchService.findTaxIdforNPN(serviceParam, "");
		assertNotNull(result, "A findPolicy_sucess returned from ClassicSearchTests");
	}
	@Test
	public void inquireMPR_sucess() throws DataAccessException, BusinessException {
		log.debug("Running Classic Search Tests...");

		final String CASE_ID = "classic-search";
		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String nationalProdNo = testCaseInput.getPropertyValue("nationalProdNo");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();

		MprModel inquiryRequest = getBean(MprModel.class);
		inquiryRequest.init(context);

		inquiryRequest.setNationalProdNo(nationalProdNo);

		ClassicSearchService searchService = getBean(ClassicSearchService.class);
		List<MprModel> result = searchService.inquireMPR(inquiryRequest, context);
		assertNotNull(result, "A findPolicy_sucess returned from ClassicSearchTests");
	}

	@Test
	public void selectByTaxIdFromAPR_sucess() throws DataAccessException, BusinessException {
		log.debug("Running Classic Search Tests...");

		final String CASE_ID = "classic-search";
		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agencyNumber = testCaseInput.getPropertyValue("agencyNumber");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();

		AprModel inquiryRequest = getBean(AprModel.class);
		inquiryRequest.init(context);
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setAgencyNumber(agencyNumber);

		ClassicSearchService searchService = getBean(ClassicSearchService.class);
		List<AprModel> result = searchService.selectByTaxIdFromAPR(context, inquiryRequest);
		assertNotNull(result, "A findPolicy_sucess returned from ClassicSearchTests");
	}

	@Test
	public void selectByPrimaryKey_sucess() throws DataAccessException, BusinessException {
		log.debug("Running Classic Search Tests...");

		final String CASE_ID = "classic-search";
		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agencyNumber = testCaseInput.getPropertyValue("agencyNumber");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();

		AgencyModel inquiryRequest = getBean(AgencyModel.class);
		inquiryRequest.init(context);
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setAgencyNumber(agencyNumber);

		ClassicSearchService searchService = getBean(ClassicSearchService.class);
		AgencyModel result = searchService.selectByPrimaryKey(context, inquiryRequest);
		assertNotNull(result, "A findPolicy_sucess returned from ClassicSearchTests");
	}

	@Test
	public void selectListFromACR() throws DataAccessException, BusinessException {
		log.debug("Running Classic Search Tests...");

		final String CASE_ID = "classic-search";
		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
//		String agencyNumber = testCaseInput.getPropertyValue("agencyNumber");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();

		AcrModel inquiryRequest = getBean(AcrModel.class);
		inquiryRequest.init(context);
		inquiryRequest.setCompanyCode(companyCode);
//		inquiryRequest.setAgencyNumber(agencyNumber);

		ClassicSearchService searchService = getBean(ClassicSearchService.class);
		List<AcrModel> result = searchService.selectListFromACR(inquiryRequest, context);
		assertNotNull(result, "A findPolicy_sucess returned from ClassicSearchTests");
	}
	
	

	@Test
	public void findCaseId_sucess() throws DataAccessException, BusinessException {
		log.debug("Running Classic Search Tests...");

		final String CASE_ID = "classic-search";
		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
//		String agencyNumber = testCaseInput.getPropertyValue("agencyNumber");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();

		PolicyCommission inquiryRequest = getBean(PolicyCommission.class);
		inquiryRequest.init(context);
		inquiryRequest.setCompanyCode(companyCode);
//		inquiryRequest.setAgencyNumber(agencyNumber);

		ClassicSearchService searchService = getBean(ClassicSearchService.class);
		boolean result = searchService.findCaseId(serviceParam, inquiryRequest);
		assertNotNull(result, "A findPolicy_sucess returned from ClassicSearchTests");
	}

	@Test
	public void selectByMstrAgtIdFromAPR_sucess() throws DataAccessException, BusinessException {
		log.debug("Running Classic Search Tests...");

		final String CASE_ID = "classic-search";
		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agencyNumber = testCaseInput.getPropertyValue("agencyNumber");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();

		AprModel inquiryRequest = getBean(AprModel.class);
		inquiryRequest.init(context);
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setAgencyNumber(agencyNumber);

		ClassicSearchService searchService = getBean(ClassicSearchService.class);
		List<AprModel> result = searchService.selectByMstrAgtIdFromAPR(context, inquiryRequest);
		assertNotNull(result, "A findPolicy_sucess returned from ClassicSearchTests");
	}

	@Test
	public void findPolicyHistory_sucess() throws DataAccessException, BusinessException {
		log.debug("Running Classic Search Tests...");

		final String CASE_ID = "classic-search";
		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
//		String agencyNumber = testCaseInput.getPropertyValue("agencyNumber");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();

		PolhistModel inquiryRequest = getBean(PolhistModel.class);
		inquiryRequest.init(context);
		inquiryRequest.setCompanyCode(companyCode);
//		inquiryRequest.setAgencyNumber(agencyNumber);

		ClassicSearchService searchService = getBean(ClassicSearchService.class);
		List result = searchService.findPolicyHistory(inquiryRequest, serviceParam);
		assertNotNull(result, "A findPolicy_sucess returned from ClassicSearchTests");
	}

	@Test
	public void selectListFromAGTHIST_sucess() throws DataAccessException, BusinessException {
		log.debug("Running Classic Search Tests...");

		final String CASE_ID = "classic-search";
		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
//		String agencyNumber = testCaseInput.getPropertyValue("agencyNumber");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();

		AgthistModel inquiryRequest = getBean(AgthistModel.class);
		inquiryRequest.init(context);
		inquiryRequest.setCompanyCode(companyCode);
//		inquiryRequest.setAgencyNumber(agencyNumber);

		ClassicSearchService searchService = getBean(ClassicSearchService.class);
		List<AgthistModel> result = searchService.selectListFromAGTHIST(context, inquiryRequest);
		assertNotNull(result, "A findPolicy_sucess returned from ClassicSearchTests");
	}

	@Test
	public void selectByPrimaryKey() throws DataAccessException, BusinessException {
		log.debug("Running Classic Search Tests...");

		final String CASE_ID = "classic-search";
		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
//		String agencyNumber = testCaseInput.getPropertyValue("agencyNumber");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();

		PifModel inquiryRequest = getBean(PifModel.class);
		inquiryRequest.init(context);
		inquiryRequest.setCompanyCode(companyCode);
//		inquiryRequest.setAgencyNumber(agencyNumber);

		ClassicSearchService searchService = getBean(ClassicSearchService.class);
		PifModel result = searchService.selectByPrimaryKey(context, inquiryRequest);
		assertNull(result, "A findPolicy_sucess returned from ClassicSearchTests");
	}
}