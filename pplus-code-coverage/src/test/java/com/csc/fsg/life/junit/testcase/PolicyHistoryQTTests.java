package com.csc.fsg.life.junit.testcase;

import static org.junit.jupiter.api.Assertions.assertNotNull;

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
import com.csc.fsg.life.pplus.arch.bo.PolHistPremiumModel;
import com.csc.fsg.life.pplus.arch.bo.PolhistModel;
import com.csc.fsg.life.pplus.arch.service.PolicyHistoryQTService;

/* Modifications: PPLUSDEV-19235 */

public class PolicyHistoryQTTests extends UnitTestBase {

	@Test
	@Tag("policy")
	public void policyHistoryQTInquiry() throws BusinessException {
		log.debug("Running policy History inquiry test...");

		final String CASE_ID = "policy-historyQT";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String policyNumber = testCaseInput.getPropertyValue("policyNumber");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		PolHistPremiumModel polHistPremiumModel = getBean(PolHistPremiumModel.class);
		polHistPremiumModel.init(context);
		polHistPremiumModel.setCompanyCode(companyCode);
		polHistPremiumModel.setPolicyNumber(DAOUtils.getJustifiedString(policyNumber, 15));

		PolicyHistoryQTService searchService = getBean(PolicyHistoryQTService.class);
		List<PolHistPremiumModel> results = searchService.getPolicyHistoryIndexRecords(polHistPremiumModel,context);
		assertNotNull(results, "Policy history Index records");

	}
	
	@Test
	public void policyHistoryQT() throws BusinessException {

		final String CASE_ID = "policy-historyQT";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String policyNumber = testCaseInput.getPropertyValue("policyNumber");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		PolhistModel polhistModel = getBean(PolhistModel.class);
		polhistModel.init(context);
		polhistModel.setCompanyCode(companyCode);
		polhistModel.setPolicyNumber(DAOUtils.getJustifiedString(policyNumber, 15));

		PolicyHistoryQTService searchService = getBean(PolicyHistoryQTService.class);
		List<PolhistModel> results = searchService.findPolicyHistory(polhistModel,serviceParam);
		assertNotNull(results, "Policy history details");

	}
	
	

}

