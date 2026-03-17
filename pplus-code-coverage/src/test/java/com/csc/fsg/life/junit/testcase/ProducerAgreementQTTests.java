package com.csc.fsg.life.junit.testcase;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.text.ParseException;
import java.util.List;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.junit.support.InputManager;
import com.csc.fsg.life.junit.support.TestCaseInput;
import com.csc.fsg.life.junit.support.UnitTestBase;
import com.csc.fsg.life.pplus.arch.bo.AcrHindexModel;
import com.csc.fsg.life.pplus.arch.bo.Acrs1Model;
import com.csc.fsg.life.pplus.arch.bo.HindexModel;
import com.csc.fsg.life.pplus.arch.service.ProducerAgreementQTService;

/* Modifications: PPLUSDEV-19264 */

public class ProducerAgreementQTTests extends UnitTestBase {

	@Test
	@Tag("producer")
	public void findSuperiorAgentInfo() throws BusinessException {
		log.debug("Running producer agreement inquiry test...");

		InputManager inputManager = getBean(InputManager.class);

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		HindexModel hindexModel = getBean(HindexModel.class);
		hindexModel.setCompanyCode(context.getCompanyCode());
		hindexModel.setAgentId("SAR001");
		ProducerAgreementQTService producerAgreementQTService = getBean(ProducerAgreementQTService.class);
		producerAgreementQTService.findSuperiorAgentInfo(hindexModel, serviceParam);

	}

	@Test
	public void inquireACRS1() throws BusinessException {

		final String CASE_ID = "producer-agreementQT";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agentId = testCaseInput.getPropertyValue("agentId");
		String agentProfile = testCaseInput.getPropertyValue("agentProfile");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		Acrs1Model acrs1Model = getBean(Acrs1Model.class);
		acrs1Model.init(context);
		acrs1Model.setCompanyCode(companyCode);
		acrs1Model.setAgentId(agentId);
		acrs1Model.setAgentProfile(agentProfile);
		try {
			acrs1Model.setTerminationDte(DateHelper.parseDate9s("99999999", "yyyy-MM-dd"));
		} catch (ParseException e1) {
			e1.printStackTrace();
		}

		ProducerAgreementQTService producerAgreementQTService = getBean(ProducerAgreementQTService.class);
		List<Acrs1Model> results = producerAgreementQTService.inquireACRS1(acrs1Model, context);
		assertNotNull(results, "Producer agreement details returned from Producer agreement");

	}

	@Test
	public void inquireACRHINDEX() throws BusinessException {

		final String CASE_ID = "producer-agreementQT";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String agentId = testCaseInput.getPropertyValue("agentId");
		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		AcrHindexModel acrHindexModel = getBean(AcrHindexModel.class);
		acrHindexModel.init(context);
		acrHindexModel.setAgentId(agentId);
		acrHindexModel.setCompanyCode(context.getCompanyCode());
		acrHindexModel.setRecordType("CX");

		ProducerAgreementQTService producerAgreementQTService = getBean(ProducerAgreementQTService.class);
		List<AcrHindexModel> results = producerAgreementQTService.inquireACRHINDEX(acrHindexModel, context);
		assertNotNull(results, "Agreement details");

	}

}
