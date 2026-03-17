package com.csc.fsg.life.junit.testcase;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.junit.support.InputManager;
import com.csc.fsg.life.junit.support.TestCaseInput;
import com.csc.fsg.life.junit.support.UnitTestBase;
import com.csc.fsg.life.pplus.arch.bo.Agency;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.service.NameSearchService;

/* Modifications: Automation Code Coverage Tool for PP-24.4 release */

public class NameSearchTests extends UnitTestBase {

	@Test
	@Tag("office")
	public void findOfficeAgency() throws DataAccessException, BusinessException {
		log.debug("Running Name Search inquiry test...");

		final String CASE_ID = "name-search";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agencyNumber = testCaseInput.getPropertyValue("agencyNumber");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		Agency agency = getBean(Agency.class);
		agency.setCompanyCode(companyCode);
		agency.setAgencyNumber(agencyNumber);

		NameSearchService searchService = getBean(NameSearchService.class);
		Agency results = searchService.findOfficeAgency(serviceParam, agency);
		assertNotNull(results, "A Name Search details returned from findOfficeAgency search");
	}

	@Test

	public void inquireNotepads() throws BusinessException {
		log.debug("Running Name Search inquiry test...");

		final String CASE_ID = "name-search";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		InquiryRequest inquiryRequest = getBean(InquiryRequest.class);
		inquiryRequest.init(context);
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setAgencyId("OFFCT");

		NameSearchService searchService = getBean(NameSearchService.class);
		Object results = searchService.inquireNotepads(serviceParam, inquiryRequest);
		assertNotNull(results, "A Name Search details returned from inquireNotepads search");

	}

	@Test
	public void findProducer() throws DataAccessException, BusinessException {
		log.debug("Running Name Search inquiry test...");

		final String CASE_ID = "name-search";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String producerId = testCaseInput.getPropertyValue("producerId");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		Producer producer = getBean(Producer.class);
		producer.setCompanyCode(companyCode);
		producer.setProducerId(producerId);

		NameSearchService searchService = getBean(NameSearchService.class);
		Producer results = searchService.findProducer(serviceParam, producer);
		assertNotNull(results, "A Name Search details returned from findProducer search");

	}
}
