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
import com.csc.fsg.life.pplus.arch.bo.AdvanceModel;
import com.csc.fsg.life.pplus.arch.bo.AdvanceModelImpl;
import com.csc.fsg.life.pplus.arch.service.PolicyAdvancesQTService;

/* Modifications: PPLUSDEV-19234 */

public class PolicyAdvanceQTTests extends UnitTestBase {

	@Test
	@Tag("policy")
	public void policyAdvanceQTInquiry() throws BusinessException {
		log.debug("Running policy Advance inquiry test...");

		final String CASE_ID = "policy-advanceQT";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String policyNumber = testCaseInput.getPropertyValue("policyNumber");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		AdvanceModel advanceModel = new AdvanceModelImpl();
		advanceModel.init(context);
		advanceModel.setCompanyCode(companyCode);
		advanceModel.setPolicyNumber(DAOUtils.getJustifiedString(policyNumber, 15));

		PolicyAdvancesQTService searchService = getBean(PolicyAdvancesQTService.class);
		List<AdvanceModel> results = searchService.findAdvances(advanceModel,serviceParam);
		assertNotNull(results, "Policy Advance Details");

	}
}