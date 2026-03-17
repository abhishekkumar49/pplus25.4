package com.csc.fsg.life.junit.testcase;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.junit.support.InputManager;
import com.csc.fsg.life.junit.support.TestCaseInput;
import com.csc.fsg.life.junit.support.UnitTestBase;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.service.ProducerNotepadQTService;

/* Modifications: PPLUSDEV-19230 */
public class ProducerNotepadQTTests extends UnitTestBase {

	@Test
	@Tag("producer")
	public void producerNotepadQTInquiry() throws BusinessException {
		log.debug("Running Producer NotepadQT inquiry test...");

		final String CASE_ID = "producer-notepadQT";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agentId = testCaseInput.getPropertyValue("agentId");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		InquiryRequest inquiryRequest = getBean(InquiryRequest.class);
		inquiryRequest.init(context);
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setAgentId(agentId);

		ProducerNotepadQTService searchService = getBean(ProducerNotepadQTService.class);
		Object results = searchService.inquireNotepads(serviceParam, inquiryRequest);
		assertNotNull(results, "Producer Notepad details");
		
	}
	
	@Test
	public void producerNotepad() throws BusinessException {
		final String CASE_ID = "producer-notepadQT";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agentId = testCaseInput.getPropertyValue("agentId");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		InquiryRequest inquiryRequest = getBean(InquiryRequest.class);
		inquiryRequest.init(context);
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setAgentId(agentId);
		inquiryRequest.setNoteType("LIC");

		ProducerNotepadQTService searchService = getBean(ProducerNotepadQTService.class);
		Object results = searchService.inquireNotepad(serviceParam, inquiryRequest);
		assertNotNull(results, "Producer Notepad detail");
		
	}
}
