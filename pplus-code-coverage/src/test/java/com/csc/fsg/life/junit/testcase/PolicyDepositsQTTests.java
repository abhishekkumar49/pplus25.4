package com.csc.fsg.life.junit.testcase;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.List;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.junit.support.InputManager;
import com.csc.fsg.life.junit.support.TestCaseInput;
import com.csc.fsg.life.junit.support.UnitTestBase;
import com.csc.fsg.life.pplus.arch.bo.PcrModel;
import com.csc.fsg.life.pplus.arch.service.PolicyDepositsQTService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;

/* Modifications: PPLUSDEV-19235 */

public class PolicyDepositsQTTests extends UnitTestBase {

	@Test
	@Tag("policy")
	public void policyDepositsQTInquiry() throws BusinessException {
		log.debug("Running policy Deposits inquiry test...");

		final String CASE_ID = "policy-depositsQT";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String policyNumber = testCaseInput.getPropertyValue("policyNumber");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		PPlusUserContext userContext = (PPlusUserContext) serviceParam.getUserContext();
		PcrModel pcrModel = getBean(PcrModel.class);
		pcrModel.setCompanyCode(companyCode);
		pcrModel.setPolicyNumber(DAOUtils.getJustifiedString(policyNumber, 15));

		PolicyDepositsQTService searchService = getBean(PolicyDepositsQTService.class);
		List<PcrModel> results = searchService.selectListFromPCR(pcrModel,userContext);
		assertNotNull(results, "Policy Deposits Details");

	}
}