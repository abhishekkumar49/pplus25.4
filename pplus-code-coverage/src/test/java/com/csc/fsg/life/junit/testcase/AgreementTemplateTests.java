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
import com.csc.fsg.life.pplus.arch.bo.AprAprPfContractAcrAddrModel;
import com.csc.fsg.life.pplus.arch.bo.Flexible_compensation_schemaModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.TobtoModel;
import com.csc.fsg.life.pplus.arch.bo.TobwoModel;
import com.csc.fsg.life.pplus.arch.service.AgreementTemplateMaintenanceService;
import com.csc.fsg.life.pplus.producer.bo.AgentCommissionTemplate;
import com.csc.fsg.life.pplus.producer.bo.AgentCommissionTemplates;
import com.csc.fsg.life.pplus.template.bo.ContractsTemplate;
import com.csc.fsg.life.pplus.policy.bo.AgentCommissions;
import com.csc.fsg.life.pplus.producer.bo.CommissionHierarchyIndex;

/* Modifications: PPLUSDEV-19497,PPLUSDEV-19498 */

public class AgreementTemplateTests extends UnitTestBase {

	@Test
	public void fetchAgentCommissionTemplate() throws BusinessException {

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

		AgreementTemplateMaintenanceService searchService = getBean(AgreementTemplateMaintenanceService.class);
		Object results = searchService.inquireAgentCommissionTemplate(serviceParam, inquiryRequest);
		assertNotNull(results, "agent commission template details");

	}

	@Test
	public void inquireTOBTO() throws BusinessException {

		final String CASE_ID = "agreement-template";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		TobtoModel tobto = getBean(TobtoModel.class);
		tobto.init(context);
		tobto.setContractType("TRN001");
		tobto.setCompanyCode(companyCode);
		tobto.setCompArrangemnt("01");

		AgreementTemplateMaintenanceService searchService = getBean(AgreementTemplateMaintenanceService.class);
		List<TobtoModel> results = searchService.inquireTOBTO(tobto, context);
		assertNotNull(results);

	}

	@Test
	public void inquireTOBWO() throws BusinessException {

		final String CASE_ID = "agreement-template";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		TobwoModel tobwoModel = getBean(TobwoModel.class);
		tobwoModel.setProductGrouping("01");
		tobwoModel.setCompanyCode(companyCode);

		AgreementTemplateMaintenanceService searchService = getBean(AgreementTemplateMaintenanceService.class);
		List<TobwoModel> results = searchService.inquireTOBWO(tobwoModel, context);
		assertNotNull(results);

	}

	@Test
	public void inquireContracts() throws BusinessException {

		final String CASE_ID = "agreement-template";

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
		AgreementTemplateMaintenanceService searchService = getBean(AgreementTemplateMaintenanceService.class);
		Object results = (ContractsTemplate) searchService.inquireContracts(serviceParam, inquiryRequest);
		assertNotNull(results, "Contracts details");

	}

	@Test
	public void inquire() throws BusinessException {

		final String CASE_ID = "agreement-template";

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
		AgreementTemplateMaintenanceService searchService = getBean(AgreementTemplateMaintenanceService.class);
		Object results = (AgentCommissionTemplates) searchService.inquire(serviceParam, inquiryRequest);
		assertNotNull(results, "AgentCommission Template details");

	}

	@Test
	public void inquireHierarchyIndex() throws BusinessException, ParseException {

		final String CASE_ID = "agreement-template";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String templateSupId = testCaseInput.getPropertyValue("templateSupId");
		String templateSupPro = testCaseInput.getPropertyValue("templateSupPro");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		InquiryRequest inquiryRequest = getBean(InquiryRequest.class);
		inquiryRequest.init(context);
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setAgentId(DAOUtils.getJustifiedString(templateSupId, 10).toUpperCase());
		inquiryRequest.setAgentProfile(templateSupPro);
		inquiryRequest.setEffectiveDate(DateHelper.parseDate9s("20110103", "yyyy-MM-dd"));
		inquiryRequest.setPplusTermDate(DateHelper.parseDate9s("99991231", "yyyy-MM-dd"));
		inquiryRequest.setPplusDateKey(DateHelper.parseDate9s("99991231", "yyyy-MM-dd"));
		inquiryRequest.setStartDate(DateHelper.parseDate9s("20110103", "yyyy-MM-dd"));

		AgreementTemplateMaintenanceService searchService = getBean(AgreementTemplateMaintenanceService.class);
		Object results = (CommissionHierarchyIndex) searchService.inquireHierarchyIndex(serviceParam, inquiryRequest);
		assertNotNull(results, "Hierarchy details");

	}

	@Test
	public void selectListFromACR() throws BusinessException {

		final String CASE_ID = "agreement-template";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agentId = testCaseInput.getPropertyValue("agentId");
		String agentProfile = testCaseInput.getPropertyValue("agentProfile");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		AcrModel acrModel = getBean(AcrModel.class);
		acrModel.setCompanyCode(companyCode);
		acrModel.setAgentId(DAOUtils.getJustifiedString(agentId, 10));
		acrModel.setAgentProfile(agentProfile);
		AgreementTemplateMaintenanceService searchService = getBean(AgreementTemplateMaintenanceService.class);
		List<AcrModel> results = searchService.selectListFromACR(acrModel, context);
		assertNotNull(results, "ACR details");

	}

	@Test
	public void getMaxSchemaId() throws BusinessException {

		InputManager inputManager = getBean(InputManager.class);

		ServiceParam serviceParam = inputManager.buildServiceParam();
		Flexible_compensation_schemaModel model = getBean(Flexible_compensation_schemaModel.class);

		AgreementTemplateMaintenanceService searchService = getBean(AgreementTemplateMaintenanceService.class);
		List<Flexible_compensation_schemaModel> schemaList = searchService.inquireMaxSchemaId(model, serviceParam);
		assertNotNull(schemaList, "SchemaId details");

	}

	@Test
	public void getAgreementTemplateProducerFilterData() throws BusinessException {

		final String CASE_ID = "agreement-template";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agentId = testCaseInput.getPropertyValue("agentId");
		String agentProfile = testCaseInput.getPropertyValue("agentProfile");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		AprAprPfContractAcrAddrModel model = getBean(AprAprPfContractAcrAddrModel.class);
		model.setCompanyCode(companyCode);
		model.setProfile(agentProfile);
		model.setContractType("TRN001");
		model.setTemplateId(DAOUtils.getJustifiedString(agentId, 10).toUpperCase());

		AgreementTemplateMaintenanceService searchService = getBean(AgreementTemplateMaintenanceService.class);
		List<AprAprPfContractAcrAddrModel> results = searchService.getAgreementTemplateProducerFilterData(context,
				model);
		assertNotNull(results);
	}

	@Test
	public void getAgreementTemplateProducerFilterDataAddSearch() throws BusinessException {

		final String CASE_ID = "agreement-template";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agentId = testCaseInput.getPropertyValue("agentId");
		String agentProfile = testCaseInput.getPropertyValue("agentProfile");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		AprAprPfContractAcrAddrModel model = getBean(AprAprPfContractAcrAddrModel.class);
		model.setCompanyCode(companyCode);
		model.setProfile(agentProfile);
		model.setContractType("TRN001");
		model.setTemplateId(DAOUtils.getJustifiedString(agentId, 10).toUpperCase());

		AgreementTemplateMaintenanceService searchService = getBean(AgreementTemplateMaintenanceService.class);
		List<AprAprPfContractAcrAddrModel> results = searchService
				.getAgreementTemplateProducerFilterDataAddSearch(context, model);
		assertNotNull(results);
	}

	@Test
	public void selectAgentProfileAndIdFromACR() throws BusinessException {

		final String CASE_ID = "agreement-template";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agentId = testCaseInput.getPropertyValue("agentId");
		String agentProfile = testCaseInput.getPropertyValue("agentProfile");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		AcrModel model = getBean(AcrModel.class);
		model.setCompanyCode(companyCode);
		model.setAgentProfile(agentProfile);
		model.setAgentId(DAOUtils.getJustifiedString(agentId, 10).toUpperCase());

		AgreementTemplateMaintenanceService searchService = getBean(AgreementTemplateMaintenanceService.class);
		List<AcrModel> results = searchService.selectAgentProfileAndIdFromACR(model, context);
		assertNotNull(results);
	}

	@Test
	public void selectAgentProfileAndAgentIdFromACR() throws BusinessException {

		final String CASE_ID = "agreement-template";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agentId = testCaseInput.getPropertyValue("agentId");
		String agentProfile = testCaseInput.getPropertyValue("agentProfile");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		AcrModel model = getBean(AcrModel.class);
		model.setCompanyCode(companyCode);
		model.setAgentProfile(agentProfile);
		model.setAgentId(DAOUtils.getJustifiedString(agentId, 10).toUpperCase());

		AgreementTemplateMaintenanceService searchService = getBean(AgreementTemplateMaintenanceService.class);
		List<AcrModel> results = searchService.selectAgentProfileAndAgentIdFromACR(model, context);
		assertNotNull(results, "Record Details");
	}

	@Test
	public void selectEffDateFromACR() throws BusinessException {

		final String CASE_ID = "agreement-template";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agentId = testCaseInput.getPropertyValue("agentId");
		String agentProfile = testCaseInput.getPropertyValue("agentProfile");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		AcrModel model = getBean(AcrModel.class);
		model.setCompanyCode(companyCode);
		model.setAgentProfile(agentProfile);
		model.setAgentId(DAOUtils.getJustifiedString(agentId, 10).toUpperCase());

		AgreementTemplateMaintenanceService searchService = getBean(AgreementTemplateMaintenanceService.class);
		List<AcrModel> results = searchService.selectEffDateFromACR(model, context);
		assertNotNull(results);
	}

	@Test
	public void findActiveAcr() throws BusinessException {

		final String CASE_ID = "agreement-template";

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

		AgreementTemplateMaintenanceService searchService = getBean(AgreementTemplateMaintenanceService.class);
		Object results = (AgentCommissions) searchService.findActiveAcr(serviceParam, inquiryRequest);
		assertNotNull(results);
	}

	@Test
	public void getSchemaNameBySchemaId() throws BusinessException {

		InputManager inputManager = getBean(InputManager.class);

		ServiceParam serviceParam = inputManager.buildServiceParam();
		Flexible_compensation_schemaModel model = getBean(Flexible_compensation_schemaModel.class);
		model.setSchemaId(101);

		AgreementTemplateMaintenanceService searchService = getBean(AgreementTemplateMaintenanceService.class);
		Flexible_compensation_schemaModel results = searchService.getSchemaNameBySchemaId(model, serviceParam);
		assertNotNull(results);
	}

	@Test
	public void inquireSchemaNames() throws BusinessException {

		InputManager inputManager = getBean(InputManager.class);

		ServiceParam serviceParam = inputManager.buildServiceParam();
		Flexible_compensation_schemaModel model = getBean(Flexible_compensation_schemaModel.class);
		model.setSchemaName("15.0000-9.0000-76.0000");

		AgreementTemplateMaintenanceService searchService = getBean(AgreementTemplateMaintenanceService.class);
		List<Flexible_compensation_schemaModel> results = searchService.inquireSchemaNames(model, serviceParam);
		assertNotNull(results);
	}

	
	@Test
	public void delete() throws BusinessException, ParseException {

		final String CASE_ID = "agreement-template";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String agentId = "AL101";

		ServiceParam serviceParam = inputManager.buildServiceParam();
		AgentCommissionTemplate agentCommissionTemplate = getBean(AgentCommissionTemplate.class);
		agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().setCompanyCode(companyCode);
		agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData()
				.setAgentId(DAOUtils.getJustifiedString(agentId.trim(), 10));
		agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().setAgentProfile("A01");
		agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData()
				.setTerminationDate(DateHelper.parseDate9s("99991231", "yyyy-MM-dd"));
		agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().setTemplateInd("Y");
		AgreementTemplateMaintenanceService searchService = getBean(AgreementTemplateMaintenanceService.class);
		searchService.delete(serviceParam, agentCommissionTemplate);
	}
}