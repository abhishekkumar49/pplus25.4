package com.csc.fsg.life.junit.testcase;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.junit.support.InputManager;
import com.csc.fsg.life.junit.support.TestCaseInput;
import com.csc.fsg.life.junit.support.UnitTestBase;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.service.PolicyCoverageService;

/* Modifications: PPLUSDEV-19242 */

public class PolicyCoverageTests extends UnitTestBase {

	@Test
	@Tag("policy")
	public void policyCoverageInquiry() throws BusinessException {
		log.debug("Running policy coverage inquiry test...");

		final String CASE_ID = "policy-coverage";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String policyNumber = testCaseInput.getPropertyValue("policyNumber");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		InquiryRequest inquiryRequest = getBean(InquiryRequest.class);
		inquiryRequest.init(context);
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setMasterId(DAOUtils.getJustifiedString(policyNumber, 15));
		PolicyCoverageService searchService = getBean(PolicyCoverageService.class);
		Object policyCoverageInq = searchService.inquire(serviceParam, inquiryRequest);
		assertNotNull(policyCoverageInq, "Policy Coverage Details");

	}
}



