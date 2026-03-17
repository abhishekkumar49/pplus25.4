package com.csc.fsg.life.junit.testcase;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.text.ParseException;
import java.util.ArrayList;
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
import com.csc.fsg.life.pplus.arch.bo.Acrs1Model;
import com.csc.fsg.life.pplus.arch.bo.AddrModel;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.AprpfModel;
import com.csc.fsg.life.pplus.arch.bo.ContractModel;
import com.csc.fsg.life.pplus.arch.bo.DistModel;
import com.csc.fsg.life.pplus.arch.bo.Flexible_compensation_schemaModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.OnlineMaintenanceHistoryModel;
import com.csc.fsg.life.pplus.arch.bo.RiaBillingGroupModel;
import com.csc.fsg.life.pplus.arch.bo.RiaBillingGroupPolicyModel;
import com.csc.fsg.life.pplus.arch.bo.Tob2oModel;
import com.csc.fsg.life.pplus.arch.bo.Tob3oModel;
import com.csc.fsg.life.pplus.arch.bo.Tob4oModel;
import com.csc.fsg.life.pplus.arch.bo.Tob5oModel;
import com.csc.fsg.life.pplus.arch.bo.TobaoModel;
import com.csc.fsg.life.pplus.arch.bo.TobcoModel;
import com.csc.fsg.life.pplus.arch.bo.TobeoModel;
import com.csc.fsg.life.pplus.arch.bo.TobtoModel;
import com.csc.fsg.life.pplus.arch.bo.TobvrModel;
import com.csc.fsg.life.pplus.arch.bo.TobwoModel;
import com.csc.fsg.life.pplus.arch.bo.TobxoModel;
import com.csc.fsg.life.pplus.arch.bo.Toc2oModel;
import com.csc.fsg.life.pplus.arch.service.AgreementInquiryMaintenanceService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.AgentCommissions;
import com.csc.fsg.life.pplus.producer.bo.CommissionHierarchyIndex;
import com.csc.fsg.life.pplus.producer.bo.ContractInq;
import com.csc.fsg.life.pplus.producer.bo.HierValidation;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.pplus.policy.bo.AgentCommission;

/* Modifications: PPLUSDEV-20444,PPLUSDEV-20445 */

public class AgreementInquiryMaintenanceTests extends UnitTestBase {

	@Tag("producer")
	@Test
	public void fetchAgentCommission() throws BusinessException, ParseException {

		final String CASE_ID = "agreement-maintenance";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agentId = testCaseInput.getPropertyValue("agentId");
		String agentProfile = testCaseInput.getPropertyValue("agentProfile");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		InquiryRequest inquiryRequest = getBean(InquiryRequest.class);
		inquiryRequest.init(context);
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setAgentId(agentId);
		inquiryRequest.setAgentProfile(agentProfile);
		inquiryRequest.setPplusTermDate(DateHelper.parseDate9s("99991231", "yyyy-MM-dd"));

		AgreementInquiryMaintenanceService searchService = getBean(AgreementInquiryMaintenanceService.class);
		Object results = (AgentCommission) searchService.inquireAgentCommission(serviceParam, inquiryRequest);
		assertNotNull(results, "agent commission details");

	}

	@Test
	public void inquire() throws BusinessException {

		final String CASE_ID = "agreement-maintenance";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agentId = testCaseInput.getPropertyValue("agentId");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		InquiryRequest inquiryRequest = getBean(InquiryRequest.class);
		inquiryRequest.init(context);
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setAgentId(DAOUtils.getJustifiedString(agentId, 10));
		AgreementInquiryMaintenanceService searchService = getBean(AgreementInquiryMaintenanceService.class);
		Object results = searchService.inquire(serviceParam, inquiryRequest);
		assertNotNull(results);

	}

	@Test
	public void inquireHierarchyIndex() throws BusinessException, ParseException {

		final String CASE_ID = "agreement-maintenance";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agentId = testCaseInput.getPropertyValue("agentId");
		String agentProfile = testCaseInput.getPropertyValue("agentProfile");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		InquiryRequest inquiryRequest = getBean(InquiryRequest.class);
		inquiryRequest.init(context);
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setAgentId(DAOUtils.getJustifiedString(agentId, 10).toUpperCase());
		inquiryRequest.setAgentProfile(agentProfile);
		inquiryRequest.setEffectiveDate(DateHelper.parseDate9s("20170222", "yyyy-MM-dd"));
		inquiryRequest.setPplusTermDate(DateHelper.parseDate9s("99991231", "yyyy-MM-dd"));
		inquiryRequest.setPplusDateKey(DateHelper.parseDate9s("99991231", "yyyy-MM-dd"));
		inquiryRequest.setStartDate(DateHelper.parseDate9s("20170222", "yyyy-MM-dd"));

		AgreementInquiryMaintenanceService searchService = getBean(AgreementInquiryMaintenanceService.class);
		Object results = (CommissionHierarchyIndex) searchService.inquireHierarchyIndex(serviceParam, inquiryRequest);
		assertNotNull(results, "Hierarchy details");

	}

	@Test
	public void selectListFromACR() throws BusinessException {

		final String CASE_ID = "agreement-maintenance";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agentId = "AKA008";
		String agentProfile = "003";

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		AcrModel acrModel = getBean(AcrModel.class);
		acrModel.setCompanyCode(companyCode);
		acrModel.setAgentId(DAOUtils.getJustifiedString(agentId, 10));
		acrModel.setAgentProfile(agentProfile);
		AgreementInquiryMaintenanceService searchService = getBean(AgreementInquiryMaintenanceService.class);
		List<AcrModel> results = searchService.selectListFromACR(acrModel, context);
		assertNotNull(results, "ACR details");

	}

	@Test
	public void inquireContracts() throws BusinessException {

		final String CASE_ID = "agreement-maintenance";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agentId = testCaseInput.getPropertyValue("agentId");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		InquiryRequest inquiryRequest = getBean(InquiryRequest.class);
		inquiryRequest.init(context);
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setAgentId(DAOUtils.getJustifiedString(agentId, 10));
		AgreementInquiryMaintenanceService searchService = getBean(AgreementInquiryMaintenanceService.class);
		Object results = (ContractInq) searchService.inquireContracts(serviceParam, inquiryRequest);
		assertNotNull(results, "Contracts details");

	}

	@Test
	public void inquireTOBTO() throws BusinessException {

		final String CASE_ID = "agreement-maintenance";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		TobtoModel tobto = getBean(TobtoModel.class);
		tobto.init(context);
		tobto.setContractType("FLX001");
		tobto.setCompanyCode(companyCode);
		tobto.setCompArrangemnt("01");

		AgreementInquiryMaintenanceService searchService = getBean(AgreementInquiryMaintenanceService.class);
		List<TobtoModel> results = searchService.inquireTOBTO(tobto, context);
		assertNotNull(results);

	}

	@Test
	public void inquireTOBWO() throws BusinessException {

		final String CASE_ID = "agreement-maintenance";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		TobwoModel tobwoModel = getBean(TobwoModel.class);
		tobwoModel.setProductGrouping("01");
		tobwoModel.setCompanyCode(companyCode);

		AgreementInquiryMaintenanceService searchService = getBean(AgreementInquiryMaintenanceService.class);
		List<TobwoModel> results = searchService.inquireTOBWO(tobwoModel, context);
		assertNotNull(results);

	}

	@Test
	public void findActiveAcr() throws BusinessException {

		final String CASE_ID = "agreement-maintenance";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String superiorAgentId = "SAR003";

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		InquiryRequest inquiryRequest = getBean(InquiryRequest.class);
		inquiryRequest.init(context);
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setAgentId(DAOUtils.getJustifiedString(superiorAgentId, 10).toUpperCase());
		inquiryRequest.setAgentProfile("301");

		AgreementInquiryMaintenanceService searchService = getBean(AgreementInquiryMaintenanceService.class);
		Object results = (AgentCommissions) searchService.findActiveAcr(serviceParam, inquiryRequest);
		assertNotNull(results);
	}

	@Test
	public void inquireACRHINDEX() throws BusinessException {

		final String CASE_ID = "agreement-maintenance";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agentId = testCaseInput.getPropertyValue("agentId");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		AcrHindexModel acrHindexMod = getBean(AcrHindexModel.class);
		acrHindexMod.init(context);
		acrHindexMod.setCompanyCode(companyCode);
		acrHindexMod.setAgentId("    SAR001");
		acrHindexMod.setRecordType("CX");

		AgreementInquiryMaintenanceService searchService = getBean(AgreementInquiryMaintenanceService.class);
		List<AcrHindexModel> results = searchService.inquireACRHINDEX(acrHindexMod, context);
		assertNotNull(results, "ACRHINDEX details");

	}

	@Test
	public void getMaxSchemaId() throws BusinessException {

		InputManager inputManager = getBean(InputManager.class);

		ServiceParam serviceParam = inputManager.buildServiceParam();
		Flexible_compensation_schemaModel model = getBean(Flexible_compensation_schemaModel.class);

		AgreementInquiryMaintenanceService searchService = getBean(AgreementInquiryMaintenanceService.class);
		List<Flexible_compensation_schemaModel> schemaList = searchService.inquireMaxSchemaId(model, serviceParam);
		assertNotNull(schemaList, "SchemaId details");

	}

	@Test
	public void getSchemaNameBySchemaId() throws BusinessException {

		InputManager inputManager = getBean(InputManager.class);

		ServiceParam serviceParam = inputManager.buildServiceParam();
		Flexible_compensation_schemaModel model = getBean(Flexible_compensation_schemaModel.class);
		model.setSchemaId(22);

		AgreementInquiryMaintenanceService searchService = getBean(AgreementInquiryMaintenanceService.class);
		Flexible_compensation_schemaModel results = searchService.getSchemaNameBySchemaId(model, serviceParam);
		assertNotNull(results);
	}

	@Test
	public void inquireSchemaNames() throws BusinessException {

		InputManager inputManager = getBean(InputManager.class);

		ServiceParam serviceParam = inputManager.buildServiceParam();
		Flexible_compensation_schemaModel model = getBean(Flexible_compensation_schemaModel.class);
		model.setSchemaName("15.0000-9.0000-76.0000");

		AgreementInquiryMaintenanceService searchService = getBean(AgreementInquiryMaintenanceService.class);
		List<Flexible_compensation_schemaModel> results = searchService.inquireSchemaNames(model, serviceParam);
		assertFalse(results == null || results.isEmpty());
	}

	@Test
	public void inquireSchemaNames_null() throws BusinessException {

		InputManager inputManager = getBean(InputManager.class);

		ServiceParam serviceParam = inputManager.buildServiceParam();
		Flexible_compensation_schemaModel model = getBean(Flexible_compensation_schemaModel.class);
		model.setSchemaName("1.0000-8.0000-76.0000");

		AgreementInquiryMaintenanceService searchService = getBean(AgreementInquiryMaintenanceService.class);
		List<Flexible_compensation_schemaModel> results = searchService.inquireSchemaNames(model, serviceParam);
		assertTrue(results == null || results.isEmpty());
	}

	@Test
	public void selectBySchemaIdFromFLEXIBLE_COMPENSATION_SCHEMA() throws BusinessException {

		InputManager inputManager = getBean(InputManager.class);

		Long schemaId = (long) 1;
		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		Flexible_compensation_schemaModel model = getBean(Flexible_compensation_schemaModel.class);
		model.setSchemaId(schemaId.intValue());

		AgreementInquiryMaintenanceService searchService = getBean(AgreementInquiryMaintenanceService.class);
		Flexible_compensation_schemaModel results = searchService
				.selectBySchemaIdFromFLEXIBLE_COMPENSATION_SCHEMA(model, context);
		assertNotNull(results);
	}

	@Test
	public void uplineValidation() throws BusinessException, ParseException {

		final String CASE_ID = "agreement-maintenance";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agentId = testCaseInput.getPropertyValue("agentId");
		String agentProfile = testCaseInput.getPropertyValue("agentProfile");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		InquiryRequest inquiryRequest = getBean(InquiryRequest.class);
		inquiryRequest.init(context);
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setAgentId(DAOUtils.getJustifiedString(agentId, 10).toUpperCase());
		inquiryRequest.setAgentProfile(agentProfile);
		inquiryRequest.setEffectiveDate(DateHelper.parseDate9s("20110103", "yyyy-MM-dd"));

		AgreementInquiryMaintenanceService searchService = getBean(AgreementInquiryMaintenanceService.class);
		Object results = (HierValidation) searchService.uplineValidation(serviceParam, inquiryRequest);
		assertNotNull(results);
	}

	@Test
	public void selectListFromCONTRACT() throws BusinessException {
		final String CASE_ID = "agreement-maintenance";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String producerId = testCaseInput.getPropertyValue("agentId");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		ContractModel contractModel = getBean(ContractModel.class);
		contractModel.init(context);
		contractModel.setCompanyCode(companyCode);
		contractModel.setAgentId(DAOUtils.getJustifiedString(producerId.trim().toUpperCase(), 10));

		AgreementInquiryMaintenanceService searchService = getBean(AgreementInquiryMaintenanceService.class);
		List<ContractModel> contractList = searchService.selectListFromCONTRACT(context, contractModel);
		assertNotNull(contractList, "Contract details of a Producer");

	}

	@Test
	public void selectListFromAPR() throws BusinessException {

		final String CASE_ID = "agreement-maintenance";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agentId = testCaseInput.getPropertyValue("agentId");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		AprModel requestData = getBean(AprModel.class);
		requestData.setCompanyCode(companyCode);
		requestData.setAgentId(agentId);

		AgreementInquiryMaintenanceService searchService = getBean(AgreementInquiryMaintenanceService.class);
		List<AprModel> results = searchService.selectListFromAPR(serviceParam, requestData);
		assertNotNull(results.isEmpty());
	}

	@Test
	public void selectListFromADDR() throws BusinessException {

		final String CASE_ID = "agreement-maintenance";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agentId = testCaseInput.getPropertyValue("agentId");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		AddrModel addrRequestData = getBean(AddrModel.class);
		addrRequestData.setCompanyCode(companyCode);
		addrRequestData.setAddressId(agentId);

		AgreementInquiryMaintenanceService searchService = getBean(AgreementInquiryMaintenanceService.class);
		List<AddrModel> results = searchService.selectListFromADDR(serviceParam, addrRequestData);
		assertNotNull(results.isEmpty(), "Address details of a producer");
	}

	@Test
	public void getPlanCodes() throws BusinessException {
		final String CASE_ID = "agreement-maintenance";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		ServiceParam serviceParam = inputManager.buildServiceParam();
		Tob2oModel tob2oModel = getBean(Tob2oModel.class);
		tob2oModel.setCompanyCode(companyCode);
		tob2oModel.setContractType("100000");

		AgreementInquiryMaintenanceService searchService = getBean(AgreementInquiryMaintenanceService.class);
		List<String> planCodes = searchService.getPlanCodes(serviceParam, tob2oModel);
		assertNotNull(planCodes, "Plan Codes details");

	}

	@Test
	public void getLookupOb2Rules() throws BusinessException, ParseException {
		final String CASE_ID = "agreement-maintenance";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		ServiceParam serviceParam = inputManager.buildServiceParam();
		Tob2oModel tob2oModel = getBean(Tob2oModel.class);
		tob2oModel.setCompanyCode(companyCode);
		tob2oModel.setContractType("AGM01");

		AgreementInquiryMaintenanceService searchService = getBean(AgreementInquiryMaintenanceService.class);
		List<Tob2oModel> results = searchService.lookupOb2Rules(serviceParam, tob2oModel);
		assertNotNull(results, "lookupOb2Rules details");

	}

	@Test
	public void getLookupOb3Rules() throws BusinessException, ParseException {
		final String CASE_ID = "agreement-maintenance";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		Tob3oModel tob3oModel = getBean(Tob3oModel.class);
		tob3oModel.setCompanyCode(companyCode);
		tob3oModel.setEffectiveDate(DateHelper.parseDate9s("20250623", "yyyy-MM-dd"));

		AgreementInquiryMaintenanceService searchService = getBean(AgreementInquiryMaintenanceService.class);
		List<Tob3oModel> results = searchService.lookupOb3Rules(serviceParam, tob3oModel);
		assertNotNull(results, "lookupOb3Rules details");

	}

	@Test
	public void getLookupOb4Rules() throws BusinessException {

		InputManager inputManager = getBean(InputManager.class);

		ServiceParam serviceParam = inputManager.buildServiceParam();
		Tob4oModel tob4oModel = getBean(Tob4oModel.class);
		tob4oModel.setCompanyCode("ABC");
		tob4oModel.setAdvPlanCode("ADV004");

		AgreementInquiryMaintenanceService searchService = getBean(AgreementInquiryMaintenanceService.class);
		List<Tob4oModel> results = searchService.lookupOb4Rules(serviceParam, tob4oModel);
		assertNotNull(results, "LookupOb4Rules details");

	}

	@Test
	public void getLookupO5Rules() throws BusinessException {

		final String CASE_ID = "agreement-maintenance";
		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		ServiceParam serviceParam = inputManager.buildServiceParam();
		Tob5oModel tob5oModel = getBean(Tob5oModel.class);
		tob5oModel.setCompanyCode(companyCode);
		tob5oModel.setContractType("AGM01");

		AgreementInquiryMaintenanceService searchService = getBean(AgreementInquiryMaintenanceService.class);
		List<Tob5oModel> results = searchService.lookupOb5Rules(serviceParam, tob5oModel);
		assertNotNull(results, "LookupO5Rules details");

	}

	@Test
	public void getLookupObaRules() throws BusinessException, ParseException {

		final String CASE_ID = "agreement-maintenance";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		ServiceParam serviceParam = inputManager.buildServiceParam();
		TobaoModel tobaoModel = getBean(TobaoModel.class);
		tobaoModel.setCompanyCode(companyCode);
		tobaoModel.setEffectiveDate(DateHelper.parseDate9s("20250623", "yyyy-MM-dd"));

		AgreementInquiryMaintenanceService searchService = getBean(AgreementInquiryMaintenanceService.class);
		List<TobaoModel> results = searchService.lookupObaRules(serviceParam, tobaoModel);
		assertNotNull(results, "LookupObaRules details");

	}

	@Test
	public void getLookupObcRules() throws BusinessException, ParseException {

		final String CASE_ID = "agreement-maintenance";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		ServiceParam serviceParam = inputManager.buildServiceParam();

		TobcoModel tobcoModel = getBean(TobcoModel.class);
		tobcoModel.setCompanyCode(companyCode);
		tobcoModel.setContractType("AGM01");

		AgreementInquiryMaintenanceService searchService = getBean(AgreementInquiryMaintenanceService.class);
		List<TobcoModel> results = searchService.lookupObcRules(serviceParam, tobcoModel);
		assertNotNull(results, "LookupObcRules details");

	}

	@Test
	public void getLookupObeRules() throws BusinessException, ParseException {

		final String CASE_ID = "agreement-maintenance";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		ServiceParam serviceParam = inputManager.buildServiceParam();
		TobeoModel tobeoModel = getBean(TobeoModel.class);
		tobeoModel.setCompanyCode(companyCode);
		tobeoModel.setEffectiveDate(DateHelper.parseDate9s("20250623", "yyyy-MM-dd"));

		AgreementInquiryMaintenanceService searchService = getBean(AgreementInquiryMaintenanceService.class);
		List<TobeoModel> results = searchService.lookupObeRules(serviceParam, tobeoModel);
		assertNotNull(results, "LookupObeRules details");

	}

	@Test
	public void getLookupObvRules() throws BusinessException, ParseException {

		final String CASE_ID = "agreement-maintenance";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		ServiceParam serviceParam = inputManager.buildServiceParam();

		TobvrModel tobvrModel = getBean(TobvrModel.class);
		tobvrModel.setCompanyCode(companyCode);
		tobvrModel.setContractType("AGM01");

		AgreementInquiryMaintenanceService searchService = getBean(AgreementInquiryMaintenanceService.class);
		List<TobvrModel> results = searchService.lookupObvRules(serviceParam, tobvrModel);
		assertNotNull(results, "LookupObvRules details");

	}

	@Test
	public void getLookupObxRules() throws BusinessException, ParseException {

		InputManager inputManager = getBean(InputManager.class);

		ServiceParam serviceParam = inputManager.buildServiceParam();

		TobxoModel tobxoModel = getBean(TobxoModel.class);
		tobxoModel.setCompanyCode("TCC");
		tobxoModel.setAdvancePlanCode("ADV001");

		AgreementInquiryMaintenanceService searchService = getBean(AgreementInquiryMaintenanceService.class);
		List<TobxoModel> results = searchService.lookupObxRules(serviceParam, tobxoModel);
		assertNotNull(results, "LookupObxRules details");

	}

	@Test
	public void getLookupOc2Rules() throws BusinessException, ParseException {

		final String CASE_ID = "agreement-maintenance";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		ServiceParam serviceParam = inputManager.buildServiceParam();
		Toc2oModel toc2oModel = getBean(Toc2oModel.class);
		toc2oModel.setCompanyCode(companyCode);
		toc2oModel.setOriginatingTrx("ABC");
		toc2oModel.setEffectiveDate(DateHelper.parseDate9s("20250623", "yyyy-MM-dd"));

		AgreementInquiryMaintenanceService searchService = getBean(AgreementInquiryMaintenanceService.class);
		List<Toc2oModel> results = searchService.lookupOc2Rules(serviceParam, toc2oModel);
		assertNotNull(results, "LookupOc2Rules details");

	}

	@Test
	public void getLookupCommissionRateOverrides() throws BusinessException, ParseException {

		final String CASE_ID = "agreement-maintenance";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agentId = testCaseInput.getPropertyValue("agentId");
		ServiceParam serviceParam = inputManager.buildServiceParam();

		Acrs1Model acrs1Model = getBean(Acrs1Model.class);
		acrs1Model.setCompanyCode(companyCode);
		acrs1Model.setAgentId(agentId);
		acrs1Model.setAgentProfile("110");
		acrs1Model.setTerminationDte(DateHelper.parseDate9s("99991231", "yyyy-MM-dd"));

		AgreementInquiryMaintenanceService searchService = getBean(AgreementInquiryMaintenanceService.class);
		List<Acrs1Model> results = searchService.lookupCommissionRateOverrides(serviceParam, acrs1Model);
		assertNotNull(results, "LookupCommissionRateOverrides details");

	}

	@Test
	public void inquirePaymentMethodFromAPRPF() throws BusinessException {

		final String CASE_ID = "agreement-maintenance";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agentId = testCaseInput.getPropertyValue("agentId");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		AprpfModel model = getBean(AprpfModel.class);
		model.setCompanyCode(companyCode);
		model.setAgentId(DAOUtils.getJustifiedString(agentId, 10));

		AgreementInquiryMaintenanceService searchService = getBean(AgreementInquiryMaintenanceService.class);
		List<AprpfModel> results = searchService.inquirePaymentMethodFromAPRPF(model, context);
		assertNotNull(results.isEmpty());
	}

	@Test
	public void inquireTemplateNameFromAPR() throws BusinessException {

		final String CASE_ID = "agreement-maintenance";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String templateId = testCaseInput.getPropertyValue("templateId");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		AprModel request = getBean(AprModel.class);
		request.setCompanyCode(companyCode);
		request.setAgentId(DAOUtils.getJustifiedString(templateId, 10));
		AgreementInquiryMaintenanceService searchService = getBean(AgreementInquiryMaintenanceService.class);
		Object results = searchService.inquireTemplateNameFromAPR(request, context);
		assertNotNull(results);

	}

	@Test
	public void getACRBillingGroups() throws BusinessException {

		final String CASE_ID = "agreement-maintenance";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		RiaBillingGroupModel billingGroupModel = getBean(RiaBillingGroupModel.class);
		billingGroupModel.setCompanyCode(companyCode);
		billingGroupModel.setAgentId("ABCRIA01");
		billingGroupModel.setAgentProfile("A01");

		AgreementInquiryMaintenanceService searchService = getBean(AgreementInquiryMaintenanceService.class);
		List<RiaBillingGroupModel> results = searchService.getACRBillingGroups(billingGroupModel, context);
		assertNotNull(results);

	}

	@Test
	public void getACRPolicies() throws BusinessException {

		final String CASE_ID = "agreement-maintenance";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		RiaBillingGroupModel billingGroupModel = getBean(RiaBillingGroupModel.class);
		billingGroupModel.setCompanyCode(companyCode);
		billingGroupModel.setAgentId("ABCRIA01");
		billingGroupModel.setAgentProfile("A01");

		AgreementInquiryMaintenanceService searchService = getBean(AgreementInquiryMaintenanceService.class);
		List<RiaBillingGroupPolicyModel> results = searchService.getACRPolicies(billingGroupModel, context);
		assertNotNull(results);

	}

	@Test
	public void selectDistIDFromDIST() throws BusinessException {
		final String CASE_ID = "agreement-maintenance";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agentId = testCaseInput.getPropertyValue("agentId");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		DistModel dist = getBean(DistModel.class);
		dist.setCompanyCode(companyCode);
		dist.setAgentId(DAOUtils.getJustifiedString(agentId.trim().toUpperCase(), 10));

		AgreementInquiryMaintenanceService searchService = getBean(AgreementInquiryMaintenanceService.class);
		List<DistModel> distList = searchService.selectDistIDFromDIST(context, dist);
		assertNotNull(distList, "Contract details of a Producer");

	}

	@Test
	public void selectAgentNameFromAPR() throws BusinessException {
		final String CASE_ID = "agreement-maintenance";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agentId = testCaseInput.getPropertyValue("agentId");
		ServiceParam serviceParam = inputManager.buildServiceParam();
		AprModel aprModel = getBean(AprModel.class);
		aprModel.setCompanyCode(companyCode);
		aprModel.setAgentId(agentId);

		AgreementInquiryMaintenanceService searchService = getBean(AgreementInquiryMaintenanceService.class);
		ArrayList<AprModel> results = searchService.selectAgentNameFromAPR(serviceParam, aprModel);
		assertNotNull(results, "Agent Name details");

	}

	@Test
	public void inquireAgentCommissionTemplate() throws BusinessException {

		final String CASE_ID = "agreement-template";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agentId = testCaseInput.getPropertyValue("agentId");
		String agentProfile = testCaseInput.getPropertyValue("agentProfile");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		InquiryRequest inquiryRequest = getBean(InquiryRequest.class);
		inquiryRequest.init(context);
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setAgentId(DAOUtils.getJustifiedString(agentId, 10));
		inquiryRequest.setAgentProfile(agentProfile);

		AgreementInquiryMaintenanceService searchService = getBean(AgreementInquiryMaintenanceService.class);
		Object results = searchService.inquireAgentCommissionTemplate(serviceParam, inquiryRequest);
		assertNotNull(results, "agent commission template details");

	}

	@Test
	public void inquireAPRByCompanyCodeAgentId() throws BusinessException, ParseException {

		final String CASE_ID = "agreement-maintenance";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agentId = testCaseInput.getPropertyValue("agentId");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		PPlusUserContext userContext = (PPlusUserContext) serviceParam.getUserContext();
		AprModel requestData = getBean(AprModel.class);
		requestData.setCompanyCode(companyCode);
		requestData.setAgentId(DAOUtils.getJustifiedString(agentId.trim().toUpperCase(), 10));

		AgreementInquiryMaintenanceService searchService = getBean(AgreementInquiryMaintenanceService.class);
		AprModel results = searchService.inquireAPRByCompanyCodeAgentId(requestData, userContext);
		assertNotNull(results);

	}

	@Test
	public void getMaxGroupNumFromRiaBillingGroupByCompanyCode() throws BusinessException {

		final String CASE_ID = "agreement-maintenance";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		RiaBillingGroupModel billingGroupModel = getBean(RiaBillingGroupModel.class);
		billingGroupModel.setCompanyCode(companyCode);

		AgreementInquiryMaintenanceService searchService = getBean(AgreementInquiryMaintenanceService.class);
		Long result = searchService.getMaxGroupNumFromRiaBillingGroupByCompanyCode(context, billingGroupModel);
		assertNotNull(result);

	}

	@Test
	public void getSchemaGroupsFromTOBWO() throws BusinessException {

		final String CASE_ID = "agreement-maintenance";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		TobwoModel tobwoModel = getBean(TobwoModel.class);
		tobwoModel.setCompanyCode(companyCode);
		tobwoModel.setProductGrouping("01");
		List<String> schemaTypes = new ArrayList<String>();
		schemaTypes.add("01");
		tobwoModel.setSchemaTypes(schemaTypes);

		AgreementInquiryMaintenanceService searchService = getBean(AgreementInquiryMaintenanceService.class);
		List<TobwoModel> result = searchService.getSchemaGroupsFromTOBWO(tobwoModel, context);
		assertNotNull(result);

	}

	@Test
	public void getPoliciesList() throws BusinessException {

		InputManager inputManager = getBean(InputManager.class);
		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();

		AgreementInquiryMaintenanceService searchService = getBean(AgreementInquiryMaintenanceService.class);
		List<RiaBillingGroupPolicyModel> result = searchService.getPoliciesList(context);
		assertNotNull(result);

	}

	@Test
	public void getPoliciesListFromRiaBillingPolicy() throws BusinessException {

		InputManager inputManager = getBean(InputManager.class);
		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		RiaBillingGroupPolicyModel policyModel = getBean(RiaBillingGroupPolicyModel.class);
		policyModel.setCompanyCode("ABC");
		policyModel.setGroupNum(07);

		AgreementInquiryMaintenanceService searchService = getBean(AgreementInquiryMaintenanceService.class);
		List<RiaBillingGroupPolicyModel> result = searchService.getPoliciesListFromRiaBillingPolicy(policyModel,
				context);
		assertNotNull(result);

	}

	@Test
	public void getPoliciesListFromOnlineHistory() throws BusinessException {

		InputManager inputManager = getBean(InputManager.class);

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		OnlineMaintenanceHistoryModel model = getBean(OnlineMaintenanceHistoryModel.class);
		model.setCompanyCode("ABC");
		model.setAgentId("ABCRIA01");
		model.setAgentProfile("A01");

		AgreementInquiryMaintenanceService searchService = getBean(AgreementInquiryMaintenanceService.class);
		List<OnlineMaintenanceHistoryModel> result = searchService.getPoliciesListFromOnlineHistory(model, context);
		assertNotNull(result);

	}
}
