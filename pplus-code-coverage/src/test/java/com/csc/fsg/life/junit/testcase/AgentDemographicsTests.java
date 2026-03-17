package com.csc.fsg.life.junit.testcase;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.junit.support.InputManager;
import com.csc.fsg.life.junit.support.TestCaseInput;
import com.csc.fsg.life.junit.support.UnitTestBase;
import com.csc.fsg.life.pplus.arch.service.AgentDemographicsService;
import com.csc.fsg.life.pplus.producer.bo.AgentDemographics;
import com.csc.fsg.life.pplus.producer.copyobject.AgentDemographicsCopyObject;


public class AgentDemographicsTests extends UnitTestBase {
	
	@Test
	@Tag("producer")
	public void inquire()
			throws BusinessException{
		final String CASE_ID = "agent-Demographic";
		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);
		
		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String producerId = testCaseInput.getPropertyValue("producerId");
		
		ServiceParam serviceParam = inputManager.buildServiceParam();
		AgentDemographics AgentDemographicskey = new AgentDemographicsCopyObject();
		AgentDemographicskey.setWsCompanyCode(companyCode);
		AgentDemographicskey.setWsAgentId(producerId);
		
		AgentDemographicsService searchService = getBean(AgentDemographicsService.class);
		AgentDemographics results = searchService.inquire(serviceParam, AgentDemographicskey);
		assertNotNull(results, "Agent Demographic details");
	}

}
