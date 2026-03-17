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
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.junit.support.InputManager;
import com.csc.fsg.life.junit.support.TestCaseInput;
import com.csc.fsg.life.junit.support.UnitTestBase;
import com.csc.fsg.life.pplus.arch.bo.AcrHindexModel;
import com.csc.fsg.life.pplus.arch.bo.AcrModel;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.MprModel;
import com.csc.fsg.life.pplus.arch.service.PolicyServicingProducerService;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.pplus.producer.bo.CommissionHierarchyIndex;

/* Modifications: PPLUSDEV-20431 */

public class PolicyServicingProducerTests extends UnitTestBase {

	@Test
	@Tag("policy")
	public void getAgreementList() throws BusinessException {

		final String CASE_ID = "policy-servicingProducer";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String servicingAgentId = testCaseInput.getPropertyValue("servicingAgentId");
		String servicingAgentProfile = testCaseInput.getPropertyValue("servicingAgentProfile");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();

		AcrHindexModel model = getBean(AcrHindexModel.class);
		model.init(context);
		model.setCompanyCode(companyCode);
		model.setAgentId(servicingAgentId);
		model.setAgentProfile(servicingAgentProfile);
		model.setRecordType("CX");
		PolicyServicingProducerService searchService = getBean(PolicyServicingProducerService.class);
		List<AcrHindexModel> results = searchService.getAgreementListByAgentIdProfile(model, context);
		assertNotNull(results, "Agreement List details by AgentIdprofile");

	}

	@Test
	public void findPolicy() throws BusinessException {

		final String CASE_ID = "policy-servicingProducer";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String policyNumber = testCaseInput.getPropertyValue("policyNumber");

		ServiceParam serviceParam = inputManager.buildServiceParam();

		InquiryRequest inquiryRequest = getBean(InquiryRequest.class);
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setMasterId(DAOUtils.getJustifiedString(policyNumber, 15));
		PolicyServicingProducerService searchService = getBean(PolicyServicingProducerService.class);
		PolicyCommission results = (PolicyCommission) searchService.findPolicy(serviceParam, inquiryRequest);
		assertNotNull(results, "Policy Details");

	}

	@Test
	public void selectListFromACR() throws BusinessException {

		final String CASE_ID = "policy-servicingProducer";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String servicingAgentId = testCaseInput.getPropertyValue("servicingAgentId");
		String servicingAgentProfile = testCaseInput.getPropertyValue("servicingAgentProfile");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		AcrModel acrModel = getBean(AcrModel.class);
		acrModel.setCompanyCode(companyCode);
		acrModel.setAgentId(DAOUtils.getJustifiedString(servicingAgentId.trim().toUpperCase(), 10));
		acrModel.setAgentProfile(servicingAgentProfile);
		PolicyServicingProducerService searchService = getBean(PolicyServicingProducerService.class);
		List<AcrModel> results = searchService.selectListFromACR(acrModel, context);
		assertNotNull(results, "ACR Details");

	}

	@Test
	public void inquireAPRByCompanyCodeAgentId() throws BusinessException {

		final String CASE_ID = "policy-servicingProducer";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String servicingAgentId = testCaseInput.getPropertyValue("servicingAgentId");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		AprModel aprModel = getBean(AprModel.class);
		aprModel.setCompanyCode(companyCode);
		aprModel.setAgentId(DAOUtils.getJustifiedString(servicingAgentId.trim().toUpperCase(), 10));
		PolicyServicingProducerService searchService = getBean(PolicyServicingProducerService.class);
		AprModel results = searchService.inquireAPRByCompanyCodeAgentId(aprModel, context);
		assertNotNull(results);

	}

	@Test
	public void inquireMPRByMasterCompanyCodeAgentId() throws BusinessException {

		final String CASE_ID = "policy-servicingProducer";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String mstrCompanyCode = testCaseInput.getPropertyValue("mstrCompanyCode");
		String mstrAgentId = testCaseInput.getPropertyValue("mstrAgentId");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		MprModel mprModel = getBean(MprModel.class);
		mprModel.setMstrCompanyCode(mstrCompanyCode);
		mprModel.setMstrAgentId(DAOUtils.getJustifiedString(mstrAgentId.trim().toUpperCase(), 10));
		PolicyServicingProducerService searchService = getBean(PolicyServicingProducerService.class);
		MprModel results = searchService.inquireMPRByMasterCompanyCodeAgentId(mprModel, context);
		assertNotNull(results);

	}

	@Test
	public void inquireHierarchyIndex() throws BusinessException, ParseException {

		final String CASE_ID = "policy-servicingProducer";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String servicingAgentId = testCaseInput.getPropertyValue("servicingAgentId");
		String servicingAgentProfile = testCaseInput.getPropertyValue("servicingAgentProfile");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		InquiryRequest inquiryRequest = getBean(InquiryRequest.class);
		inquiryRequest.init(context);
		CommissionHierarchyIndex commissionHierarchyIndex = getBean(CommissionHierarchyIndex.class);
		commissionHierarchyIndex.init(context);
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setAgentId(DAOUtils.getJustifiedString(servicingAgentId.trim(), 10).toUpperCase());
		inquiryRequest.setAgentProfile(servicingAgentProfile);
		inquiryRequest.setEffectiveDate(DateHelper.parseDate9s("20150101", "yyyy-MM-dd"));
		inquiryRequest.setPplusTermDate(DateHelper.parseDate9s("99991231", "yyyy-MM-dd"));
		inquiryRequest.setPplusDateKey(DateHelper.parseDate9s("99991231", "yyyy-MM-dd"));
		inquiryRequest.setStartDate(DateHelper.parseDate9s("20150101", "yyyy-MM-dd"));
		PolicyServicingProducerService searchService = getBean(PolicyServicingProducerService.class);
		Object results = (CommissionHierarchyIndex) searchService.inquireHierarchyIndex(serviceParam, inquiryRequest);
		assertNotNull(results, "Hierarchy Details");

	}
}
