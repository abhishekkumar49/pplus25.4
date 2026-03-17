package com.csc.fsg.life.junit.testcase;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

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
import com.csc.fsg.life.pplus.arch.bo.AppointmentLoaModel;
import com.csc.fsg.life.pplus.arch.bo.ApptModel;
import com.csc.fsg.life.pplus.arch.bo.ApptloaModel;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.CompModel;
import com.csc.fsg.life.pplus.arch.bo.LicenseModel;
import com.csc.fsg.life.pplus.arch.bo.LicloaModel;
import com.csc.fsg.life.pplus.arch.bo.NiprModel;
import com.csc.fsg.life.pplus.arch.bo.TobdoModel;
import com.csc.fsg.life.pplus.arch.service.AuthorizationAppointmentService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;

/* Modifications: PPLUSDEV-19499 */

public class AuthorizationAppointmentTests extends UnitTestBase {

	@Test
	public void appointmentIndex() throws BusinessException {

		final String CASE_ID = "authorization-appt";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String mstrAgentId = testCaseInput.getPropertyValue("mstrAgentId");
		String mstrCompanyCode = testCaseInput.getPropertyValue("mstrCompanyCode");
		String stateCode = testCaseInput.getPropertyValue("stateCode");
		String statCompanyCode = testCaseInput.getPropertyValue("statCompanyCode");
		String apptType = testCaseInput.getPropertyValue("apptType");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		PPlusUserContext userContext = (PPlusUserContext) serviceParam.getUserContext();
		ApptloaModel apptloaModel = getBean(ApptloaModel.class);
		apptloaModel.setMstrAgentId(mstrAgentId);
		apptloaModel.setMstrCompanyCode(mstrCompanyCode);
		apptloaModel.setStateCode(stateCode);
		apptloaModel.setStatCompanyCode(statCompanyCode);
		apptloaModel.setApptType(apptType);

		AuthorizationAppointmentService searchService = getBean(AuthorizationAppointmentService.class);
		List<ApptloaModel> results = searchService.getAppointmentIndex(apptloaModel, userContext);
		assertNotNull(results, "Appointment details");

	}

	@Test
	public void appointmentList() throws BusinessException {

		InputManager inputManager = getBean(InputManager.class);

		String mstrAgentId = "001010139";
		String mstrCompanyCode = "ABC";
		String stateCode = "AK";
		String statCompanyCode = "001";

		ServiceParam serviceParam = inputManager.buildServiceParam();
		PPlusUserContext userContext = (PPlusUserContext) serviceParam.getUserContext();
		ApptModel apptModel = getBean(ApptModel.class);
		apptModel.setMstrAgentId(mstrAgentId);
		apptModel.setMstrCompanyCode(mstrCompanyCode);
		apptModel.setStateCode(stateCode);
		apptModel.setStatCompanyCode(statCompanyCode);

		AuthorizationAppointmentService searchService = getBean(AuthorizationAppointmentService.class);
		List<ApptModel> results = searchService.getAppointmentList(apptModel, userContext);
		assertNotNull(results, "AppointmentList details");

	}

	@Test
	public void apptloaDetails() throws BusinessException, ParseException {

		final String CASE_ID = "authorization-appt";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String mstrAgentId = testCaseInput.getPropertyValue("mstrAgentId");
		String mstrCompanyCode = testCaseInput.getPropertyValue("mstrCompanyCode");
		String stateCode = testCaseInput.getPropertyValue("stateCode");
		String statCompanyCode = testCaseInput.getPropertyValue("statCompanyCode");
		String apptType = testCaseInput.getPropertyValue("apptType");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		PPlusUserContext userContext = (PPlusUserContext) serviceParam.getUserContext();
		ApptloaModel apptloaModel = getBean(ApptloaModel.class);
		apptloaModel.setMstrAgentId(mstrAgentId);
		apptloaModel.setMstrCompanyCode(mstrCompanyCode);
		apptloaModel.setStateCode(stateCode);
		apptloaModel.setStatCompanyCode(statCompanyCode);
		apptloaModel.setApptType(apptType);
		apptloaModel.setLoaCode("ANN");
		apptloaModel.setApptLoaTermDt(DateHelper.parseDate9s("99991231", "yyyy-MM-dd"));

		AuthorizationAppointmentService searchService = getBean(AuthorizationAppointmentService.class);
		ApptloaModel results = searchService.getApptloaDetails(apptloaModel, userContext);
		assertNotNull(results, "Appointment Loa details");

	}

	@Test
	public void tobdoDetails() throws BusinessException, ParseException {

		final String CASE_ID = "authorization-appt";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String mstrCompanyCode = testCaseInput.getPropertyValue("mstrCompanyCode");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext userContext = serviceParam.getUserContext();
		TobdoModel tobdoModel = getBean(TobdoModel.class);
		tobdoModel.setCompanyCode(mstrCompanyCode);
		tobdoModel.setStateCode("AK");

		AuthorizationAppointmentService searchService = getBean(AuthorizationAppointmentService.class);
		List<TobdoModel> results = searchService.getTobdoDetails(tobdoModel, userContext);
		assertNotNull(results, "Tobdo details");

	}

	// Checking if there is any change in the Appointment record.

	@Test
	public void apptDetails() throws BusinessException, ParseException {

		InputManager inputManager = getBean(InputManager.class);

		String mstrAgentId = "001010113";
		String mstrCompanyCode = "ABC";
		String stateCode = "AK";
		String statCompanyCode = "001";
		String apptType = "I";

		ServiceParam serviceParam = inputManager.buildServiceParam();
		PPlusUserContext userContext = (PPlusUserContext) serviceParam.getUserContext();
		ApptModel requestApptData = getBean(ApptModel.class);
		requestApptData.setMstrAgentId(mstrAgentId);
		requestApptData.setMstrCompanyCode(mstrCompanyCode);
		requestApptData.setStateCode(stateCode);
		requestApptData.setStatCompanyCode(statCompanyCode);
		requestApptData.setApptType(apptType);

		AuthorizationAppointmentService searchService = getBean(AuthorizationAppointmentService.class);
		ApptModel results = searchService.getApptDetails(requestApptData, userContext);
		assertNull(results, "Appointment details");

	}

	@Test
	public void apptDetails1() throws BusinessException, ParseException {

		InputManager inputManager = getBean(InputManager.class);

		String mstrAgentId = "001010113";
		String mstrCompanyCode = "ABC";
		String stateCode = "AK";
		String statCompanyCode = "001";
		String apptType = "I";

		ServiceParam serviceParam = inputManager.buildServiceParam();
		PPlusUserContext userContext = (PPlusUserContext) serviceParam.getUserContext();
		ApptModel requestApptData = getBean(ApptModel.class);
		requestApptData.setMstrAgentId(mstrAgentId);
		requestApptData.setMstrCompanyCode(mstrCompanyCode);
		requestApptData.setStateCode(stateCode);
		requestApptData.setStatCompanyCode(statCompanyCode);
		requestApptData.setApptType(apptType);

		AuthorizationAppointmentService searchService = getBean(AuthorizationAppointmentService.class);
		ApptModel results = searchService.getApptDetails1(requestApptData, userContext);
		assertNull(results, "Appointment details");

	}

	@Test
	public void getPrimaryLicense() throws BusinessException, ParseException {

		final String CASE_ID = "authorization-appt";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String mstrAgentId = "543257917";
		String mstrCompanyCode = testCaseInput.getPropertyValue("mstrCompanyCode");
		String stateCode = "OK";
		String apptType = "I";

		ServiceParam serviceParam = inputManager.buildServiceParam();
		PPlusUserContext userContext = (PPlusUserContext) serviceParam.getUserContext();
		LicenseModel licData = getBean(LicenseModel.class);
		licData.setMstrAgentId(mstrAgentId);
		licData.setMstrCompanyCode(mstrCompanyCode);
		licData.setStateCode(stateCode);
		licData.setLicenseType(apptType);

		AuthorizationAppointmentService searchService = getBean(AuthorizationAppointmentService.class);
		LicenseModel results = searchService.getPrimaryLicense(licData, userContext);
		assertNotNull(results, "License details");

	}

	@Test
	public void selectListFromAppointmentLoa() throws BusinessException, ParseException {

		final String CASE_ID = "authorization-appt";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String mstrAgentId = testCaseInput.getPropertyValue("mstrAgentId");
		String mstrCompanyCode = testCaseInput.getPropertyValue("mstrCompanyCode");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		PPlusUserContext userContext = (PPlusUserContext) serviceParam.getUserContext();
		AppointmentLoaModel loaModel = getBean(AppointmentLoaModel.class);
		loaModel.setMstrAgentId(DAOUtils.getJustifiedString(mstrAgentId.trim().toUpperCase(), 10));
		;
		loaModel.setMstrCompanyCode(mstrCompanyCode);

		AuthorizationAppointmentService searchService = getBean(AuthorizationAppointmentService.class);
		List<AppointmentLoaModel> results = searchService.selectListFromAppointmentLoa(loaModel, userContext);
		assertNotNull(results, "Details");

	}

	@Test
	public void getApptLoaList() throws BusinessException, ParseException {

		final String CASE_ID = "authorization-appt";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String mstrAgentId = testCaseInput.getPropertyValue("mstrAgentId");
		String mstrCompanyCode = testCaseInput.getPropertyValue("mstrCompanyCode");
		String stateCode = testCaseInput.getPropertyValue("stateCode");
		String apptType = testCaseInput.getPropertyValue("apptType");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		PPlusUserContext userContext = (PPlusUserContext) serviceParam.getUserContext();
		LicloaModel requestData = getBean(LicloaModel.class);
		requestData.setMstrAgentId(mstrAgentId);
		requestData.setMstrCompanyCode(mstrCompanyCode);
		requestData.setStateCode(stateCode);
		requestData.setLicenseType(apptType);

		AuthorizationAppointmentService searchService = getBean(AuthorizationAppointmentService.class);
		List<LicloaModel> results = searchService.getApptLoaList(requestData, userContext);
		assertNotNull(results, "ApptLoa details");

	}

	@Test
	public void inquireAPRByCompanyCodeAgentId() throws BusinessException, ParseException {

		final String CASE_ID = "authorization-appt";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agentId = testCaseInput.getPropertyValue("agentId");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		PPlusUserContext userContext = (PPlusUserContext) serviceParam.getUserContext();
		AprModel requestData = getBean(AprModel.class);
		requestData.setCompanyCode(companyCode);
		requestData.setAgentId(DAOUtils.getJustifiedString(agentId.trim().toUpperCase(), 10));

		AuthorizationAppointmentService searchService = getBean(AuthorizationAppointmentService.class);
		AprModel results = searchService.inquireAPRByCompanyCodeAgentId(requestData, userContext);
		assertNotNull(results);

	}

	@Test
	public void selectListFromACR() throws BusinessException {

		final String CASE_ID = "agreement-template";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agentId = testCaseInput.getPropertyValue("agentId");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		AcrModel acrModel = getBean(AcrModel.class);
		acrModel.setCompanyCode(companyCode);
		acrModel.setAgentId(DAOUtils.getJustifiedString(agentId, 10));
		AuthorizationAppointmentService searchService = getBean(AuthorizationAppointmentService.class);
		List<AcrModel> results = searchService.selectListFromACR(acrModel, context);
		assertNotNull(results, "ACR details");

	}

	@Test
	public void inquireSelectListFromLICENSE() throws BusinessException, ParseException {

		final String CASE_ID = "authorization-appt";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String mstrAgentId = testCaseInput.getPropertyValue("mstrAgentId");
		String mstrCompanyCode = testCaseInput.getPropertyValue("mstrCompanyCode");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext userContext = serviceParam.getUserContext();
		LicenseModel licData = getBean(LicenseModel.class);
		licData.setMstrAgentId(mstrAgentId);
		licData.setMstrCompanyCode(mstrCompanyCode);

		AuthorizationAppointmentService searchService = getBean(AuthorizationAppointmentService.class);
		List<LicenseModel> results = searchService.inquireSelectListFromLICENSE(licData, userContext);
		assertNotNull(results, "License details");

	}

	@Test
	public void getAppointmentIndicator() throws BusinessException, ParseException {

		final String CASE_ID = "authorization-appt";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		PPlusUserContext userContext = (PPlusUserContext) serviceParam.getUserContext();
		CompModel compModel = getBean(CompModel.class);
		compModel.setCompanyCd(companyCode);

		AuthorizationAppointmentService searchService = getBean(AuthorizationAppointmentService.class);
		CompModel results = searchService.getAppointmentIndicator(userContext, compModel);
		assertNotNull(results, "Appointment Indicator Detail");

	}

	@Test
	public void selectListXmlDataFromNipr() throws BusinessException, ParseException {

		InputManager inputManager = getBean(InputManager.class);

		String nationalProdNo = "1072341";

		ServiceParam serviceParam = inputManager.buildServiceParam();
		PPlusUserContext userContext = (PPlusUserContext) serviceParam.getUserContext();

		AuthorizationAppointmentService searchService = getBean(AuthorizationAppointmentService.class);
		List<NiprModel> results = searchService.selectListXmlDataFromNipr(userContext, nationalProdNo);
		assertNotNull(results);

	}

	@Test
	public void selectListFromAPPTEXT() throws BusinessException, ParseException {

		final String CASE_ID = "authorization-appt";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agentId = testCaseInput.getPropertyValue("agentId");
		String mstrAgentId = testCaseInput.getPropertyValue("mstrAgentId");
		String mstrCompanyCode = testCaseInput.getPropertyValue("mstrCompanyCode");
		String stateCode = testCaseInput.getPropertyValue("stateCode");
		String statCompanyCode = testCaseInput.getPropertyValue("statCompanyCode");
		String apptType = testCaseInput.getPropertyValue("apptType");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		PPlusUserContext userContext = (PPlusUserContext) serviceParam.getUserContext();
		AppointmentLoaModel apptLoaModel = getBean(AppointmentLoaModel.class);
		apptLoaModel.setCompanyCode(companyCode);
		apptLoaModel.setAgentId(DAOUtils.getJustifiedString(agentId.trim().toUpperCase(), 10));
		apptLoaModel.setMstrAgentId(mstrAgentId);
		apptLoaModel.setMstrCompanyCode(mstrCompanyCode);
		apptLoaModel.setStateCode(stateCode);
		apptLoaModel.setStatCompanyCode(statCompanyCode);
		apptLoaModel.setApptType(apptType);
		apptLoaModel.setLoaCode("ANN");

		AuthorizationAppointmentService searchService = getBean(AuthorizationAppointmentService.class);
		List<AppointmentLoaModel> results = searchService.selectListFromAPPTEXT(apptLoaModel, userContext);
		assertNotNull(results);

	}

	@Test
	public void exportAppointmentData() throws BusinessException, ParseException {

		final String CASE_ID = "authorization-appt";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agentId = testCaseInput.getPropertyValue("agentId");
		String mstrAgentId = testCaseInput.getPropertyValue("mstrAgentId");
		String mstrCompanyCode = testCaseInput.getPropertyValue("mstrCompanyCode");
		String stateCode = testCaseInput.getPropertyValue("stateCode");
		String statCompanyCode = testCaseInput.getPropertyValue("statCompanyCode");
		String apptType = testCaseInput.getPropertyValue("apptType");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		PPlusUserContext userContext = (PPlusUserContext) serviceParam.getUserContext();
		AppointmentLoaModel apptLoaModel = getBean(AppointmentLoaModel.class);
		apptLoaModel.setCompanyCode(companyCode);
		apptLoaModel.setAgentId(DAOUtils.getJustifiedString(agentId.trim().toUpperCase(), 10));
		apptLoaModel.setMstrCompanyCode(mstrCompanyCode);
		apptLoaModel.setMstrAgentId(mstrAgentId);
		apptLoaModel.setStateCode(stateCode);
		apptLoaModel.setStatCompanyCode(statCompanyCode);
		apptLoaModel.setApptType(apptType);
		apptLoaModel.setLoaCode("ANN");
		apptLoaModel.setApptLoaTermDate(DateHelper.parseDate9s("99991231", "yyyyMMdd"));
		apptLoaModel.setLicenseNumber("5345345");
		apptLoaModel.setLoaTermReason("");

		AuthorizationAppointmentService searchService = getBean(AuthorizationAppointmentService.class);
		searchService.exportAppointmentData(apptLoaModel, userContext);

	}

}
