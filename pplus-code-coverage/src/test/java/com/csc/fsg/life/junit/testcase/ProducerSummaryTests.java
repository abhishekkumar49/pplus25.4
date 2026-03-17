package com.csc.fsg.life.junit.testcase;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.List;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.junit.support.InputManager;
import com.csc.fsg.life.junit.support.TestCaseInput;
import com.csc.fsg.life.junit.support.UnitTestBase;
import com.csc.fsg.life.pplus.arch.bo.AcrModel;
import com.csc.fsg.life.pplus.arch.bo.DebtManagementGroupModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.NpadModel;
import com.csc.fsg.life.pplus.arch.service.ProducerSummaryService;

/* Modifications: PPLUSDEV-20441 */

public class ProducerSummaryTests extends UnitTestBase {

	@Test
	@Tag("producer")
	public void inquireNPAD() throws BusinessException {

		final String CASE_ID = "producer-summary";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agentId = testCaseInput.getPropertyValue("agentId");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();

		NpadModel npadModel = getBean(NpadModel.class);
		npadModel.setCompanyCd(companyCode);
		npadModel.setAgentId(DAOUtils.getJustifiedString(agentId, 10));
		ProducerSummaryService searchService = getBean(ProducerSummaryService.class);
		List<NpadModel> results = searchService.inquireNPAD(npadModel, context);
		assertNotNull(results);

	}

	@Test
	public void inquireProducerSummaryRecord() throws BusinessException {

		final String CASE_ID = "producer-summary";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agentId = testCaseInput.getPropertyValue("agentId");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		InquiryRequest inquiryRequest = getBean(InquiryRequest.class);
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setAgentId(DAOUtils.getJustifiedString(agentId, 10));
		inquiryRequest.setTranslNumber("");
		ProducerSummaryService searchService = getBean(ProducerSummaryService.class);
		Object results = searchService.inquireProducerSummaryRecord(serviceParam, inquiryRequest);
		assertNotNull(results, "producer summary records");

	}

	@Test
	public void selectListFromACR() throws BusinessException {

		final String CASE_ID = "producer-summary";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agentId = testCaseInput.getPropertyValue("agentId");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();

		AcrModel acrModel = getBean(AcrModel.class);
		acrModel.setCompanyCode(companyCode);
		acrModel.setAgentId(DAOUtils.getJustifiedString(agentId, 10));
		ProducerSummaryService searchService = getBean(ProducerSummaryService.class);
		List<AcrModel> results = searchService.selectListFromACR(acrModel, context);
		assertNotNull(results, "ACR details");

	}

	@Test
	public void getDebtManagementGroupName() throws BusinessException {

		final String CASE_ID = "producer-summary";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String debtMgmtGroupNum = testCaseInput.getPropertyValue("debtMgmtGroupNum");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();

		DebtManagementGroupModel model = getBean(DebtManagementGroupModel.class);
		model.setCompanyCode(companyCode);
		model.setDebtManagementGroup(debtMgmtGroupNum.toString());
		ProducerSummaryService searchService = getBean(ProducerSummaryService.class);
		DebtManagementGroupModel results = searchService.getDebtManagementGroupName(context, model);
		assertNotNull(results);

	}
}
