package com.csc.fsg.life.junit.testcase;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.junit.support.InputManager;
import com.csc.fsg.life.junit.support.TestCaseInput;
import com.csc.fsg.life.junit.support.UnitTestBase;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.service.TaxIdSearchService;

/* Modifications: PPLUSDEV-19241 */

public class TaxIdSearchTests extends UnitTestBase {

	@Test
	@Tag("producer")
	public void taxIdSearchInquiry() throws BusinessException {
		log.debug("Running tax Id search inquiry test...");

		final String CASE_ID = "taxId-search";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String masterAgentId = testCaseInput.getPropertyValue("masterAgentId");
		
		ServiceParam serviceParam = inputManager.buildServiceParam();
		InquiryRequest inquiryRequest = getBean(InquiryRequest.class);
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setMasterAgentId(DAOUtils.getJustifiedString(masterAgentId,10));

		TaxIdSearchService searchService = getBean(TaxIdSearchService.class);
		Object results = searchService.getAgentByTaxId(serviceParam, inquiryRequest);
		assertNotNull(results, "Agent Id details");

	}
}




