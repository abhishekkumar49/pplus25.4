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
import com.csc.fsg.life.pplus.arch.service.PolicyNotepadQTService;

/* Modifications: PPLUSDEV-19230 */

public class PolicyNotepadQTTests extends UnitTestBase {

	@Test
	@Tag("policy")
	public void policyNotepadQTInquiry() throws BusinessException {
		log.debug("Running policy NotepadQT inquiry test...");

		final String CASE_ID = "policy-notepadQT";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String policyNumber = testCaseInput.getPropertyValue("policyNumber");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		InquiryRequest inquiryRequest = getBean(InquiryRequest.class);
		inquiryRequest.init(context);
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setPplusPolNum(DAOUtils.getJustifiedString(policyNumber, 15));

		PolicyNotepadQTService searchService = getBean(PolicyNotepadQTService.class);
		Object results = searchService.inquireNotepads(serviceParam, inquiryRequest);
		assertNotNull(results, "Policy Notepad details");

	}

	@Test
	public void policyNotepad() throws BusinessException {
		final String CASE_ID = "policy-notepadQT";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String policyNumber = testCaseInput.getPropertyValue("policyNumber");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		InquiryRequest inquiryRequest = getBean(InquiryRequest.class);
		inquiryRequest.init(context);
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setPplusPolNum(DAOUtils.getJustifiedString(policyNumber, 15));
		inquiryRequest.setNoteType("LIC");

		PolicyNotepadQTService searchService = getBean(PolicyNotepadQTService.class);
		Object results = searchService.inquireNotepad(serviceParam, inquiryRequest);
		assertNotNull(results, "policy notepad details");

	}
}
