package com.csc.fsg.life.junit.testcase;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.junit.support.InputManager;
import com.csc.fsg.life.junit.support.TestCaseInput;
import com.csc.fsg.life.junit.support.UnitTestBase;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.service.PolicyHistoryNonFinancialService;

/* Modifications: PPLUSDEV-19222 */

public class PolicyHistoryNonFinancialTests extends UnitTestBase {

	@Test
	@Tag("policy")
	public void policyHistoryNonFinancialInquiry() throws BusinessException {
		log.debug("Running policy History NonFinancial inquiry test...");

		final String CASE_ID = "policy-history-nonfinancial";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String pplusPolNum = testCaseInput.getPropertyValue("pplusPolNum");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		InquiryRequest inquiryRequest = getBean(InquiryRequest.class);
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setPplusPolNum(pplusPolNum);

		PolicyHistoryNonFinancialService searchService = getBean(PolicyHistoryNonFinancialService.class);
		Object results = searchService.inquire(serviceParam, inquiryRequest);
		assertNotNull(results, "Policy history nonFinancial details returned from Policy History NonFinancial search");

	}
}
