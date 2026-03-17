package com.csc.fsg.life.junit.testcase;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.List;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.junit.support.InputManager;
import com.csc.fsg.life.junit.support.TestCaseInput;
import com.csc.fsg.life.junit.support.UnitTestBase;
import com.csc.fsg.life.pplus.arch.bo.ApptctyModel;
import com.csc.fsg.life.pplus.arch.bo.ApptloaModel;
import com.csc.fsg.life.pplus.arch.bo.ContedModel;
import com.csc.fsg.life.pplus.arch.bo.FinraModel;
import com.csc.fsg.life.pplus.arch.bo.LicloaModel;
import com.csc.fsg.life.pplus.arch.service.ProducerLicenseQTService;

/* Modifications: PPLUSDEV-19263 */

public class ProducerLicenseQTTests extends UnitTestBase {

	@Test
	@Tag("producer")
	public void selectListFromLICLOA() throws BusinessException {
		log.debug("Running producer license inquiry test...");

		final String CASE_ID = "producer-licenseQT";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String mstrAgentId = testCaseInput.getPropertyValue("mstrAgentId");
		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		LicloaModel liclaoModel = getBean(LicloaModel.class);
		liclaoModel.setMstrAgentId(mstrAgentId);

		ProducerLicenseQTService producerLicenseQTService = getBean(ProducerLicenseQTService.class);
		List<LicloaModel> results = producerLicenseQTService.selectListFromLICLOA(context, liclaoModel);
		assertNotNull(results, "Producer License details returned from Producer License");

	}

	@Test
	public void selectListFromAPPTLOA() throws BusinessException {

		final String CASE_ID = "producer-licenseQT";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String mstrAgentId = testCaseInput.getPropertyValue("mstrAgentId");
		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		ApptloaModel apptloaModel = getBean(ApptloaModel.class);
		apptloaModel.setMstrAgentId(mstrAgentId);

		ProducerLicenseQTService producerLicenseQTService = getBean(ProducerLicenseQTService.class);
		List<ApptloaModel> results = producerLicenseQTService.selectListFromAPPTLOA(context, apptloaModel);
		assertNotNull(results, "Producer License details returned from Producer License");

	}

	@Test
	public void selectListFromFINRA() throws BusinessException {

		final String CASE_ID = "producer-licenseQT";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);
		String mstrAgentId = testCaseInput.getPropertyValue("mstrAgentId");
		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		FinraModel finraModel = getBean(FinraModel.class);
		finraModel.setMstrAgentId(mstrAgentId);

		ProducerLicenseQTService producerLicenseQTService = getBean(ProducerLicenseQTService.class);
		List<FinraModel> results = producerLicenseQTService.selectListFromFINRA(context, finraModel);
		assertNotNull(results, "Producer License details returned from Producer License");

	}

	@Test
	public void selectListFromCONTED() throws BusinessException {

		final String CASE_ID = "producer-licenseQT";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);
		String mstrAgentId = testCaseInput.getPropertyValue("mstrAgentId");
		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		ContedModel contedModel = getBean(ContedModel.class);
		contedModel.setMstrAgentId(mstrAgentId);

		ProducerLicenseQTService producerLicenseQTService = getBean(ProducerLicenseQTService.class);
		List<ContedModel> results = producerLicenseQTService.selectListFromCONTED(context, contedModel);
		assertNotNull(results, "Producer License details returned from Producer License");

	}

	@Test
	public void selectListFromAPPTCTY() throws BusinessException {

		final String CASE_ID = "producer-licenseQT";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);
		String mstrAgentId = testCaseInput.getPropertyValue("mstrAgentId");
		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		ApptctyModel apptctyModel = getBean(ApptctyModel.class);
		apptctyModel.setMstrAgentId(mstrAgentId);

		ProducerLicenseQTService producerLicenseQTService = getBean(ProducerLicenseQTService.class);
		List<ApptctyModel> results = producerLicenseQTService.selectListFromAPPTCTY(context, apptctyModel);
		assertNotNull(results, "Producer License details returned from Producer License");

	}

}
