package com.csc.fsg.life.junit.testcase;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.junit.support.InputManager;
import com.csc.fsg.life.junit.support.TestCaseInput;
import com.csc.fsg.life.junit.support.UnitTestBase;
import com.csc.fsg.life.pplus.arch.bo.AgthistModel;
import com.csc.fsg.life.pplus.arch.bo.InfohistModel;
import com.csc.fsg.life.pplus.arch.service.ProducerHistoryDetailService;

/* Modifications: PPLUSDEV-19231 */

public class ProducerHistoryDetailTests extends UnitTestBase {

	@Test
	@Tag("producer")
	public void ProducerHistoryDetailInquiry() throws BusinessException {
		log.debug("Running producer detail History inquiry test...");

		final String CASE_ID = "producer-history-detail";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agentId = testCaseInput.getPropertyValue("agentId");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		AgthistModel agthistModel = getBean(AgthistModel.class);
		agthistModel.setCompanyCode(companyCode);
		agthistModel.setAgentId(agentId);

		ProducerHistoryDetailService searchService = getBean(ProducerHistoryDetailService.class);
		AgthistModel results = searchService.retrieveDetail(serviceParam, agthistModel);
		assertNull(results, "Producer History details returned from Producer History");
	}

	@Test
	public void ProducerHistoryDetail() throws BusinessException {
		final String CASE_ID = "producer-history-detail";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agentId = testCaseInput.getPropertyValue("agentId");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		InfohistModel infohistModel = getBean(InfohistModel.class);
		infohistModel.setCompanyCode(companyCode);
		infohistModel.setAgentId(agentId);

		ProducerHistoryDetailService searchService = getBean(ProducerHistoryDetailService.class);
		List<InfohistModel> results = searchService.getInfohistRecords(infohistModel, context);
		assertTrue(results == null || results.isEmpty());

	}

}
