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
import com.csc.fsg.life.pplus.arch.service.ProducerHistoryNonFinancialService;

/* Modifications: PPLUSDEV-19222 */

public class ProducerHistoryNonFinancialTests extends UnitTestBase {

	@Test
	@Tag("producer")
	public void ProducerHistoryNonFinancialInquiry() throws BusinessException {
		log.debug("Running producer History NonFinancial inquiry test...");

		final String CASE_ID = "producer-history-nonfinancial";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agencyId = testCaseInput.getPropertyValue("agencyId");
		ServiceParam serviceParam = inputManager.buildServiceParam();
		InquiryRequest inquiryRequest = getBean(InquiryRequest.class);
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setAgencyId(agencyId);

		ProducerHistoryNonFinancialService searchService = getBean(ProducerHistoryNonFinancialService.class);
		Object results = searchService.inquire(serviceParam, inquiryRequest);
		assertNotNull(results, "Producer History NonFinancial details returned from Producer History");
		
	}
}
