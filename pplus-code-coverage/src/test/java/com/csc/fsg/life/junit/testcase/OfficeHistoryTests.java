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
import com.csc.fsg.life.pplus.arch.service.OfficeHistoryService;

/* Modifications: PPLUSDEV-19221 */

public class OfficeHistoryTests extends UnitTestBase {

	@Test
	@Tag("office")
	public void officeHistoryInquiry() throws BusinessException {
		log.debug("Running office History inquiry test...");

		final String CASE_ID = "office-history-search";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agencyId = testCaseInput.getPropertyValue("agencyId");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		InquiryRequest inquiryRequest = getBean(InquiryRequest.class);
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setAgencyId(agencyId);

		OfficeHistoryService searchService = getBean(OfficeHistoryService.class);
		Object results = searchService.inquire(serviceParam, inquiryRequest);
		assertNotNull(results, "Office details returned from Office History search");

	}
}
