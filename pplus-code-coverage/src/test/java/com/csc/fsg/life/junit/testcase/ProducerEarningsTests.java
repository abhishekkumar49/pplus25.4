package com.csc.fsg.life.junit.testcase;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.text.ParseException;
import java.util.List;

import org.junit.jupiter.api.Test;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.junit.support.InputManager;
import com.csc.fsg.life.junit.support.TestCaseInput;
import com.csc.fsg.life.junit.support.UnitTestBase;
import com.csc.fsg.life.pplus.arch.bo.AcrModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.service.ProducerEarningsService;
import com.csc.fsg.life.pplus.producer.bo.MiscellaneousEarnings;

public class ProducerEarningsTests extends UnitTestBase {

	@Test
	public void earningsInquiry() throws BusinessException {

		final String CASE_ID = "producer-earnings";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agentId = testCaseInput.getPropertyValue("producerId");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		InquiryRequest inquiryRequest = getBean(InquiryRequest.class);
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setAgentId(DAOUtils.getJustifiedString(agentId, 10));
		ProducerEarningsService searchService = getBean(ProducerEarningsService.class);
		MiscellaneousEarnings results = (MiscellaneousEarnings) searchService.inquire(serviceParam, inquiryRequest);
		assertNotNull(results, "Producer Earnings details returned from Producer Earnings inquiry");
	}

	@Test
	public void earningsIndexEarns() throws BusinessException {

		final String CASE_ID = "producer-earnings";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String mstrAgentId = testCaseInput.getPropertyValue("mstrAgentId");
		String companyCode = testCaseInput.getPropertyValue("companyCode");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		InquiryRequest inquiryRequest = getBean(InquiryRequest.class);
		inquiryRequest.init(context);
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setMasterAgentId(DAOUtils.getJustifiedString(mstrAgentId, 10));
		ProducerEarningsService searchService = getBean(ProducerEarningsService.class);
		Object results = searchService.inquireEarningsIndexEarns(serviceParam, inquiryRequest);
		assertNotNull(results, "Producer Earnings details returned from Producer Earnings inquiry");
	}

	@Test
	public void earningsStateIndexEarns() throws BusinessException, ParseException {

		final String CASE_ID = "producer-earnings";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agentId = testCaseInput.getPropertyValue("producerId");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		InquiryRequest inquiryRequest = getBean(InquiryRequest.class);
		inquiryRequest.init(context);
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setAgentId(DAOUtils.getJustifiedString(agentId, 10));
		inquiryRequest.setSegmentId("CP");
		inquiryRequest.setPeriodEndDate(DateHelper.parseDate9s("99991231", "yyyy-MM-dd"));
		ProducerEarningsService searchService = getBean(ProducerEarningsService.class);
		Object results = searchService.inquireProducerStateEarnings(serviceParam, inquiryRequest);
		assertNotNull(results, "Producer Earnings details returned from Producer Earnings inquiry");
	}

	@Test
	public void earningsProfileStateIndexEarns() throws BusinessException {

		final String CASE_ID = "producer-earnings";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String mstrAgentId = testCaseInput.getPropertyValue("mstrAgentId");
		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agentId = testCaseInput.getPropertyValue("producerId");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		InquiryRequest inquiryRequest = getBean(InquiryRequest.class);
		inquiryRequest.init(context);
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setAgentId(DAOUtils.getJustifiedString(agentId, 10));
		inquiryRequest.setSegmentId("CP");
		inquiryRequest.setAgentProfile("Q01");
		inquiryRequest.setMasterAgentId(DAOUtils.getJustifiedString(mstrAgentId, 10));
		ProducerEarningsService searchService = getBean(ProducerEarningsService.class);
		Object results = searchService.inquireProfileStateEarning(serviceParam, inquiryRequest);
		assertNotNull(results, "Producer Earnings details returned from Producer Earnings inquiry");
	}

	@Test
	public void inquireAcrModel() throws BusinessException {

		final String CASE_ID = "producer-earnings";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);
		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agentId = testCaseInput.getPropertyValue("producerId");
		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		AcrModel acrModel = (AcrModel) getBean("acrModel");
		acrModel.setCompanyCode(companyCode);
		acrModel.setAgentId(DAOUtils.getJustifiedString(agentId, 10));
		List<AcrModel> profileList = null;
		ProducerEarningsService searchService = getBean(ProducerEarningsService.class);
		profileList = searchService.inquireAcrModel(acrModel, context);
		assertNotNull(profileList, "AcrModel details returned from Producer Earnings Service");
	}
}
