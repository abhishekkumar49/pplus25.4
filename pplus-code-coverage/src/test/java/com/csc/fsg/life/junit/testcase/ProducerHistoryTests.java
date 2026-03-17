package com.csc.fsg.life.junit.testcase;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.List;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.junit.support.InputManager;
import com.csc.fsg.life.junit.support.TestCaseInput;
import com.csc.fsg.life.junit.support.UnitTestBase;
import com.csc.fsg.life.pplus.arch.bo.AgthistAhfs1Model;
import com.csc.fsg.life.pplus.arch.bo.AgthistAhfs1ModelImpl;
import com.csc.fsg.life.pplus.arch.bo.Ahfs1Model;
import com.csc.fsg.life.pplus.arch.bo.InfohistModelImpl;
import com.csc.fsg.life.pplus.arch.service.ProducerHistoryService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;

/* Modifications: PPLUSDEV-19496 */

public class ProducerHistoryTests extends UnitTestBase {

	@Test
	@Tag("producer")
	public void producerHistoryQTInquiry() throws BusinessException {
		log.debug("Running producer History inquiry test...");

		final String CASE_ID = "producer-history";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agentId = testCaseInput.getPropertyValue("agentId");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		PPlusUserContext userContext = (PPlusUserContext) serviceParam.getUserContext();
		AgthistAhfs1ModelImpl requestData = new AgthistAhfs1ModelImpl();
		requestData.setCompanyCode(companyCode);
		requestData.setAgentId(agentId);

		ProducerHistoryService searchService = getBean(ProducerHistoryService.class);
		List<AgthistAhfs1Model> results = searchService.getProducerHistoryRecords(requestData,userContext);
		assertNotNull(results, "Producer history records");

	}
	
	@Test
	public void getDistributionHistoryRecords() throws BusinessException {

		final String CASE_ID = "producer-history";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agentId = testCaseInput.getPropertyValue("agentId");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		PPlusUserContext userContext = (PPlusUserContext) serviceParam.getUserContext();;
		AgthistAhfs1ModelImpl requestData = new AgthistAhfs1ModelImpl();
		requestData.setCompanyCode(companyCode);
		requestData.setAgentId(agentId);

		ProducerHistoryService searchService = getBean(ProducerHistoryService.class);
		List<AgthistAhfs1Model> results = searchService.getDistributionHistoryRecords(requestData,userContext);
		assertNotNull(results, "Distribution history records");

	}
	
	@Test
	public void getProducerHistoryAndDistributionHistoryRecords() throws BusinessException {

		final String CASE_ID = "producer-history";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agentId = testCaseInput.getPropertyValue("agentId");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		PPlusUserContext userContext = (PPlusUserContext) serviceParam.getUserContext();
		AgthistAhfs1ModelImpl requestData = new AgthistAhfs1ModelImpl();
		requestData.setCompanyCode(companyCode);
		requestData.setAgentId(agentId);

		ProducerHistoryService searchService = getBean(ProducerHistoryService.class);
		List<AgthistAhfs1Model> results = searchService.getProducerHistoryAndDistributionHistoryRecords(requestData,userContext);
		assertNotNull(results, "Producer history and Distribution history records");

	}
	
	@Test
	public void selectByPrimaryKeyAhfs1Model() throws BusinessException {

		InputManager inputManager = getBean(InputManager.class);
		ServiceParam serviceParam = inputManager.buildServiceParam();
		PPlusUserContext userContext = (PPlusUserContext) serviceParam.getUserContext();
		Ahfs1Model ahfs1Model = getBean(Ahfs1Model.class);
		ahfs1Model.setCompanyCode("CSC");
		ahfs1Model.setAgentId("AB0002");
		ahfs1Model.setPolicyNumber("NEY1301001");
		ahfs1Model.setPolicyFileCode(12);
		ahfs1Model.setAgentFileCode(1);
		ahfs1Model.setDistribAcctId("100000");
		ahfs1Model.setDistribAgentId("AB0002");
		ahfs1Model.setDistribFileCode(1);

		ProducerHistoryService searchService = getBean(ProducerHistoryService.class);
		Ahfs1Model results = searchService.selectByPrimaryKeyAhfs1Model(ahfs1Model,userContext);
		assertNotNull(results);
	}
	
	@Test
	public void getInfohistRecords() throws BusinessException {

		final String CASE_ID = "producer-history";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agentId = testCaseInput.getPropertyValue("agentId");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		PPlusUserContext userContext = (PPlusUserContext) serviceParam.getUserContext();
		InfohistModelImpl requestData = new InfohistModelImpl();
		requestData.setCompanyCode(companyCode);
		requestData.setAgentId(agentId);

		ProducerHistoryService searchService = getBean(ProducerHistoryService.class);
		List<InfohistModelImpl> results = searchService.getInfohistRecords(requestData,userContext);
		assertNotNull(results, "Info history records");
	}
}
