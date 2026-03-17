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
import com.csc.fsg.life.pplus.arch.service.ProducerAchievementsService;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalAchievementArea;

/* Modifications: PPLUSDEV-19242 */

public class ProducerAchievementsTests extends UnitTestBase {

	@Test
	@Tag("producer")
	public void producerAchievementsInquiry() throws BusinessException {
		log.debug("Running producer Achievements inquiry test...");

		final String CASE_ID = "producer-achievements";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agentId = testCaseInput.getPropertyValue("agentId");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		InquiryRequest inquiryRequest = getBean(InquiryRequest.class);
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setAgentId(agentId);

		ProducerAchievementsService searchService = getBean(ProducerAchievementsService.class);
		Object results = searchService.inquireAgent(serviceParam, inquiryRequest);
		assertNotNull(results, "A producer Achievements details");

	}

	@Test
	public void producerAchievementsUpdate() throws BusinessException {

		final String CASE_ID = "producer-achievements";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agentId = testCaseInput.getPropertyValue("agentId");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		AgentPersonal agentPersonal = fetchAgentPersonalData(serviceParam, companyCode, agentId);
		agentPersonal.init(context);

		AgentPersonalAchievementArea agentPersonalAchievementArea = getBean(AgentPersonalAchievementArea.class);
		agentPersonalAchievementArea.setAchievementCode("01");
		agentPersonalAchievementArea.setAchievementYyyyR("2023");
		agentPersonalAchievementArea.setAchievementMmR("02");
		agentPersonalAchievementArea.setAchievementYears((long) 02);
		agentPersonal.getAgentPersonalAchievementArea().add(agentPersonalAchievementArea);

		serviceParam.getUserContext().setCompanyCode(companyCode.toUpperCase());
		ProducerAchievementsService searchService = getBean(ProducerAchievementsService.class);
		searchService.update(serviceParam, agentPersonal);

	}

	private AgentPersonal fetchAgentPersonalData(ServiceParam serviceParam, String companyCode, String producerId)
			throws BusinessException {

		InputManager inputManager = getBean(InputManager.class);
		ServiceParam param = inputManager.buildServiceParam();
		InquiryRequest inquiryRequest = getBean(InquiryRequest.class);
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setAgentId(DAOUtils.getJustifiedString(producerId, 10));

		AgentPersonal agentPersonal = getBean(AgentPersonal.class);
		ProducerAchievementsService producerAchievementsService = getBean(ProducerAchievementsService.class);
		agentPersonal = (AgentPersonal) producerAchievementsService.inquireAgent(param, inquiryRequest);
		return agentPersonal;
	}
}