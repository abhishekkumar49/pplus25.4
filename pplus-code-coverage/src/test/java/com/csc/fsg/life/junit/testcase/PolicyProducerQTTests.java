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
import com.csc.fsg.life.pplus.arch.bo.PolhierPprModel;
import com.csc.fsg.life.pplus.arch.bo.PolhierPprModelImpl;
import com.csc.fsg.life.pplus.arch.service.PolicyProducerQTService;

/* Modifications: PPLUSDEV-19234 */

public class PolicyProducerQTTests extends UnitTestBase {

	@Test
	@Tag("policy")
	public void policyProducerQTInquiry() throws BusinessException {
		log.debug("Running policy producer inquiry test...");

		final String CASE_ID = "policy-producerQT";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String policyNumber = testCaseInput.getPropertyValue("policyNumber");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		PolhierPprModel polhierPprModel = new PolhierPprModelImpl();
		polhierPprModel.init(context);
		polhierPprModel.setCompanyCode(companyCode);
		polhierPprModel.setPolicyNumber(DAOUtils.getJustifiedString(policyNumber, 15));

		PolicyProducerQTService searchService = getBean(PolicyProducerQTService.class);
		List results = searchService.findPolicyProducer(polhierPprModel, serviceParam);
		assertNotNull(results, "Policy Producer Details");

	}
}
