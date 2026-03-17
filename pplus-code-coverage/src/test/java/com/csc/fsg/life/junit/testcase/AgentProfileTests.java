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
import com.csc.fsg.life.pplus.arch.service.AgentProfileService;
import com.csc.fsg.life.pplus.producer.bo.AgentProfile;
import com.csc.fsg.life.pplus.producer.bo.AgentProfileKey;
import com.csc.fsg.life.pplus.producer.copyobject.AgentProfileKeyCopyObject;

/* Modifications: PPLUSDEV-19241 */

public class AgentProfileTests extends UnitTestBase {

	@Test
	@Tag("producer")
	public void agentProfileInquiry() throws BusinessException {
		log.debug("Running agent Profile inquiry test...");

		final String CASE_ID = "agent-profile";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String producerId = testCaseInput.getPropertyValue("producerId");
		String policyNumber = testCaseInput.getPropertyValue("policyNumber");
		
		ServiceParam serviceParam = inputManager.buildServiceParam();
		AgentProfileKey agentProfilekey = new AgentProfileKeyCopyObject();
		agentProfilekey.setCompanyCode(companyCode);
		agentProfilekey.setProducerId(producerId);
		agentProfilekey.setRequestId(DAOUtils.getJustifiedString(policyNumber, 15));

		AgentProfileService searchService = getBean(AgentProfileService.class);
		AgentProfile results = searchService.inquire(serviceParam, agentProfilekey);
		assertNotNull(results, "Agent profile details");

	}
}