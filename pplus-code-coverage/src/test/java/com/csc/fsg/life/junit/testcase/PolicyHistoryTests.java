package com.csc.fsg.life.junit.testcase;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.List;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.junit.support.InputManager;
import com.csc.fsg.life.junit.support.TestCaseInput;
import com.csc.fsg.life.junit.support.UnitTestBase;
import com.csc.fsg.life.pplus.arch.bo.AgthistModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.PolHistPremiumModel;
import com.csc.fsg.life.pplus.arch.bo.PolhistValidationModel;
import com.csc.fsg.life.pplus.arch.bo.Polhist_AdvanceModel;
import com.csc.fsg.life.pplus.arch.bo.Polhist_asset_based_commModel;
import com.csc.fsg.life.pplus.arch.bo.Polhist_contract_changeModel;
import com.csc.fsg.life.pplus.arch.bo.Polhist_coverage_addModel;
import com.csc.fsg.life.pplus.arch.bo.Polhist_policy_addModel;
import com.csc.fsg.life.pplus.arch.bo.Polhist_premiumModel;
import com.csc.fsg.life.pplus.arch.bo.Polhist_premiumModelImpl;
import com.csc.fsg.life.pplus.arch.service.PolicyHistoryService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
/* Modifications: PPLUSDEV-19495 */

public class PolicyHistoryTests extends UnitTestBase {

	@Test
	@Tag("policy")
	public void policyHistoryQTInquiry() throws BusinessException {
		log.debug("Running policy History inquiry test...");

		final String CASE_ID = "policy-history";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String policyNumber = testCaseInput.getPropertyValue("policyNumber");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		PPlusUserContext userContext = (PPlusUserContext) serviceParam.getUserContext();

		PolHistPremiumModel polHistPremiumModel = getBean(PolHistPremiumModel.class);
		polHistPremiumModel.setCompanyCode(companyCode);
		polHistPremiumModel.setPolicyNumber(DAOUtils.getJustifiedString(policyNumber, 15));

		PolicyHistoryService searchService = getBean(PolicyHistoryService.class);
		List<PolHistPremiumModel> results = searchService.getPolicyHistoryIndexRecords(polHistPremiumModel,
				userContext);
		assertNotNull(results, "Policy history Index records");

	}

	@Test
	public void getfetchProducerHistoryRecords() throws BusinessException {

		final String CASE_ID = "policy-history";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String policyNum = testCaseInput.getPropertyValue("policyNum");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		PPlusUserContext userContext = (PPlusUserContext) serviceParam.getUserContext();
		AgthistModel inquiryRequest = getBean(AgthistModel.class);
		inquiryRequest.init(context);
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setPolicyNumber(DAOUtils.getJustifiedString(policyNum.trim(), 15));
		inquiryRequest.setPolicyFileCode(15);

		PolicyHistoryService searchService = getBean(PolicyHistoryService.class);
		List<AgthistModel> results = searchService.getfetchProducerHistoryRecords(inquiryRequest, userContext);
		assertNotNull(results, "Producer history records");

	}

	@Test
	public void getPolicyDetails() throws BusinessException {

		final String CASE_ID = "policy-history";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String policyNumber = testCaseInput.getPropertyValue("policyNumber");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		PPlusUserContext userContext = (PPlusUserContext) serviceParam.getUserContext();
		Polhist_premiumModelImpl polhist_premiumModel = new Polhist_premiumModelImpl();
		polhist_premiumModel.setCompanyCode(companyCode);
		polhist_premiumModel.setPolicyNumber(DAOUtils.getJustifiedString(policyNumber.trim(), 15));
		PolicyHistoryService searchService = getBean(PolicyHistoryService.class);
		Polhist_premiumModel results = searchService.getPolicyDetails(polhist_premiumModel, userContext);
		assertNull(results, "Policy details");

	}

	@Test
	public void getPolicyContractDetails() throws BusinessException {

		final String CASE_ID = "policy-history";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		PPlusUserContext userContext = (PPlusUserContext) serviceParam.getUserContext();
		Polhist_contract_changeModel inquiryRequest = getBean(Polhist_contract_changeModel.class);
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setPolicyNumber("         RJ1111");
		inquiryRequest.setFileCode(5);
		PolicyHistoryService searchService = getBean(PolicyHistoryService.class);
		Polhist_contract_changeModel results = searchService.getPolicyContractDetails(inquiryRequest, userContext);
		assertNotNull(results, "Policy contract details");

	}

	@Test
	public void getPolicyCoverageDetails() throws BusinessException {

		final String CASE_ID = "policy-history";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		PPlusUserContext userContext = (PPlusUserContext) serviceParam.getUserContext();
		Polhist_coverage_addModel inquiryRequest = getBean(Polhist_coverage_addModel.class);
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setPolicyNumber("       VSS00121");
		inquiryRequest.setFileCode(2);

		PolicyHistoryService searchService = getBean(PolicyHistoryService.class);
		Polhist_coverage_addModel results = searchService.getPolicyCoverageDetails(inquiryRequest, userContext);
		assertNotNull(results, "Policy coverage details");

	}

	@Test
	public void getPolicyAssetBasedCommDetails() throws BusinessException {

		final String CASE_ID = "policy-history";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		PPlusUserContext userContext = (PPlusUserContext) serviceParam.getUserContext();
		Polhist_asset_based_commModel inquiryRequest = getBean(Polhist_asset_based_commModel.class);
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setPolicyNumber("         SAR099");
		inquiryRequest.setFileCode(5);

		PolicyHistoryService searchService = getBean(PolicyHistoryService.class);
		Polhist_asset_based_commModel results = searchService.getPolicyAssetBasedCommDetails(inquiryRequest,
				userContext);
		assertNotNull(results, "Policy AssetBased Commission details");

	}

	@Test
	public void inquiryTrxArea() throws BusinessException {

		final String CASE_ID = "policy-history";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String policy = testCaseInput.getPropertyValue("policy");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();

		InquiryRequest inquiryRequest = getBean(InquiryRequest.class);
		inquiryRequest.init(context);
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setPplusPolNum(DAOUtils.getJustifiedString(policy.trim(), 15));
		inquiryRequest.setRecordType("P");// for event reversal
//		inquiryRequest.setPplusPolNum("        MET0001");
		inquiryRequest.setPolicyFileCode((long) 41);
//		inquiryRequest.setHistoryProcessDate(data.getProcessDate());

		PolicyHistoryService searchService = getBean(PolicyHistoryService.class);
		Object results = searchService.inquiryTrxArea(serviceParam, inquiryRequest);
		assertNotNull(results, "Policy history details");

	}

	@Test
	public void getPolicyHistoryAdvace() throws BusinessException {

		final String CASE_ID = "policy-history";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		PPlusUserContext userContext = (PPlusUserContext) serviceParam.getUserContext();
		Polhist_AdvanceModel inquiryRequest = getBean(Polhist_AdvanceModel.class);
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setPolicyNumber("   NEY1077A-REG");
		inquiryRequest.setFileCode(3);

		PolicyHistoryService searchService = getBean(PolicyHistoryService.class);
		Polhist_AdvanceModel results = searchService.getPolicyHistoryAdvace(inquiryRequest, userContext);
		assertNotNull(results, "Policy history Advance details");

	}

	@Test
	public void getPolicyAddDetails() throws BusinessException {

		InputManager inputManager = getBean(InputManager.class);

		ServiceParam serviceParam = inputManager.buildServiceParam();
		PPlusUserContext userContext = (PPlusUserContext) serviceParam.getUserContext();

		Polhist_policy_addModel inquiryRequest = getBean(Polhist_policy_addModel.class);
		inquiryRequest.setCompanyCode("ABC");
		inquiryRequest.setPolicyNumber("        VSS0001");
		inquiryRequest.setFileCode(1);
		PolicyHistoryService searchService = getBean(PolicyHistoryService.class);
		Polhist_policy_addModel results = searchService.getPolicyAddDetails(inquiryRequest, userContext);
		assertNotNull(results, "Policy Add details");

	}

	@Test
	public void getValidationErrors() throws BusinessException {

		InputManager inputManager = getBean(InputManager.class);

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		PPlusUserContext userContext = (PPlusUserContext) serviceParam.getUserContext();

		PolhistValidationModel inquiryRequest = getBean(PolhistValidationModel.class);
		inquiryRequest.init(context);
		inquiryRequest.setCompanyCode("ABC");
		inquiryRequest.setPolicyNumber("        VSS0001");
		inquiryRequest.setFileCode(1);
		PolicyHistoryService searchService = getBean(PolicyHistoryService.class);
		List<PolhistValidationModel> results = searchService.getValidationErrors(inquiryRequest, userContext);
		assertNotNull(results);

	}

	@Test
	public void showValidationErrors() throws BusinessException {

		InputManager inputManager = getBean(InputManager.class);

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		PPlusUserContext userContext = (PPlusUserContext) serviceParam.getUserContext();

		PolhistValidationModel inquiryRequest = getBean(PolhistValidationModel.class);
		inquiryRequest.init(context);
		inquiryRequest.setCompanyCode("ABC");
		inquiryRequest.setPolicyNumber("        VSS0001");
		inquiryRequest.setFileCode(1);
		PolicyHistoryService searchService = getBean(PolicyHistoryService.class);
		List<PolhistValidationModel> results = searchService.showValidationErrors(inquiryRequest, userContext);
		assertNotNull(results);

	}
}
