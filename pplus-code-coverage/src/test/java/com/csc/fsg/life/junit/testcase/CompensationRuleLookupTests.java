package com.csc.fsg.life.junit.testcase;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import java.text.ParseException;
import java.util.List;
import org.junit.jupiter.api.Test;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.junit.support.InputManager;
import com.csc.fsg.life.junit.support.TestCaseInput;
import com.csc.fsg.life.junit.support.UnitTestBase;
import com.csc.fsg.life.pplus.arch.bo.Acrs1Model;
import com.csc.fsg.life.pplus.arch.bo.Tob2oModel;
import com.csc.fsg.life.pplus.arch.bo.Tob3oModel;
import com.csc.fsg.life.pplus.arch.bo.Tob4oModel;
import com.csc.fsg.life.pplus.arch.bo.Tob5oModel;
import com.csc.fsg.life.pplus.arch.bo.Tob8oModel;
import com.csc.fsg.life.pplus.arch.bo.Tob9oModel;
import com.csc.fsg.life.pplus.arch.bo.TobaoModel;
import com.csc.fsg.life.pplus.arch.bo.TobboModel;
import com.csc.fsg.life.pplus.arch.bo.TobcoModel;
import com.csc.fsg.life.pplus.arch.bo.TobdoModel;
import com.csc.fsg.life.pplus.arch.bo.TobeoModel;
import com.csc.fsg.life.pplus.arch.bo.TobfoModel;
import com.csc.fsg.life.pplus.arch.bo.TobgoModel;
import com.csc.fsg.life.pplus.arch.bo.TobhoModel;
import com.csc.fsg.life.pplus.arch.bo.TobioModel;
import com.csc.fsg.life.pplus.arch.bo.TobjoModel;
import com.csc.fsg.life.pplus.arch.bo.TobnoModel;
import com.csc.fsg.life.pplus.arch.bo.TobpoModel;
import com.csc.fsg.life.pplus.arch.bo.TobqoModel;
import com.csc.fsg.life.pplus.arch.bo.TobvrModel;
import com.csc.fsg.life.pplus.arch.bo.TobxoModel;
import com.csc.fsg.life.pplus.arch.bo.Toc2oModel;
import com.csc.fsg.life.pplus.arch.service.CompensationRuleLookupService;

/* Modifications: PPLUSDEV-19493,PPLUSDEV-19494 */

public class CompensationRuleLookupTests extends UnitTestBase {

	@Test
	public void getPlanCodes() throws BusinessException {
		final String CASE_ID = "compensationRuleLookup";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		ServiceParam serviceParam = inputManager.buildServiceParam();
		Tob2oModel tob2oModel = getBean(Tob2oModel.class);
		tob2oModel.setCompanyCode(companyCode);
		tob2oModel.setContractType("100000");

		CompensationRuleLookupService searchService = getBean(CompensationRuleLookupService.class);
		List<String> planCodes = searchService.getPlanCodes(serviceParam, tob2oModel);
		assertNotNull(planCodes, "Plan Codes details");

	}

	@Test
	public void getLookupOb2Rules() throws BusinessException {
		final String CASE_ID = "compensationRuleLookup";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		ServiceParam serviceParam = inputManager.buildServiceParam();
		Tob2oModel tob2oModel = getBean(Tob2oModel.class);
		tob2oModel.setCompanyCode(companyCode);
		tob2oModel.setContractType("AUT01");

		CompensationRuleLookupService searchService = getBean(CompensationRuleLookupService.class);
		List<Tob2oModel> results = searchService.lookupOb2Rules(serviceParam, tob2oModel);
		assertNotNull(results, "lookupOb2Rules details");

	}

	@Test
	public void getLookupOb3Rules() throws BusinessException, ParseException {
		final String CASE_ID = "compensationRuleLookup";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String trxType = testCaseInput.getPropertyValue("trxType");
		String fundNumber = testCaseInput.getPropertyValue("fundNumber");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		Tob3oModel tob3oModel = getBean(Tob3oModel.class);
		tob3oModel.setCompanyCode(companyCode);
		tob3oModel.setTrxType(trxType);
		tob3oModel.setFundNumber(fundNumber);

		CompensationRuleLookupService searchService = getBean(CompensationRuleLookupService.class);
		List<Tob3oModel> results = searchService.lookupOb3Rules(serviceParam, tob3oModel);
		assertNotNull(results, "lookupOb3Rules details");

	}

	@Test
	public void getLookupOb3RulesRateOverride() throws BusinessException, ParseException {
		final String CASE_ID = "compensationRuleLookup";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		ServiceParam serviceParam = inputManager.buildServiceParam();
		Tob3oModel tob3oModel = getBean(Tob3oModel.class);
		tob3oModel.setCompanyCode(companyCode);
		tob3oModel.setEffectiveDate(DateHelper.parseDate9s("20220101", "yyyy-MM-dd"));

		CompensationRuleLookupService searchService = getBean(CompensationRuleLookupService.class);
		List<Tob3oModel> results = searchService.lookupRateoverrideOb3Rules(serviceParam, tob3oModel);
		assertNotNull(results, "lookupOb3RulesRateOverride details");

	}

	@Test
	public void getLookupOb4Rules() throws BusinessException {

		final String CASE_ID = "compensationRuleLookup";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String advPlanCode = testCaseInput.getPropertyValue("advPlanCode");
		ServiceParam serviceParam = inputManager.buildServiceParam();
		Tob4oModel tob4oModel = getBean(Tob4oModel.class);
		tob4oModel.setCompanyCode("ABC");
		tob4oModel.setAdvPlanCode(advPlanCode);

		CompensationRuleLookupService searchService = getBean(CompensationRuleLookupService.class);
		List<Tob4oModel> results = searchService.lookupOb4Rules(serviceParam, tob4oModel);
		assertNotNull(results, "LookupOb4Rules details");

	}

	@Test
	public void getLookupO5Rules() throws BusinessException {

		InputManager inputManager = getBean(InputManager.class);

		ServiceParam serviceParam = inputManager.buildServiceParam();
		Tob5oModel tob5oModel = getBean(Tob5oModel.class);
		tob5oModel.setCompanyCode("ABC");
		tob5oModel.setBaseCovPlanCd("E1154N");
		tob5oModel.setContractType("TRN001");

		CompensationRuleLookupService searchService = getBean(CompensationRuleLookupService.class);
		List<Tob5oModel> results = searchService.lookupOb5Rules(serviceParam, tob5oModel);
		assertNotNull(results, "LookupO5Rules details");

	}

	@Test
	public void getLookupObaRules() throws BusinessException, ParseException {

		InputManager inputManager = getBean(InputManager.class);

		ServiceParam serviceParam = inputManager.buildServiceParam();
		TobaoModel tobaoModel = getBean(TobaoModel.class);
		tobaoModel.setCompanyCode("ABC");
		tobaoModel.setBasePlanCode("E1154N");
		tobaoModel.setEffectiveDate(DateHelper.parseDate9s("20220101", "yyyy-MM-dd"));

		CompensationRuleLookupService searchService = getBean(CompensationRuleLookupService.class);
		List<TobaoModel> results = searchService.lookupObaRules(serviceParam, tobaoModel);
		assertNotNull(results, "LookupObaRules details");

	}

	@Test
	public void getLookupObcRules() throws BusinessException, ParseException {

		InputManager inputManager = getBean(InputManager.class);

		ServiceParam serviceParam = inputManager.buildServiceParam();
		TobcoModel tobcoModel = getBean(TobcoModel.class);
		tobcoModel.setCompanyCode("ABC");
		tobcoModel.setBaseCovPlanCd("E1154N");

		CompensationRuleLookupService searchService = getBean(CompensationRuleLookupService.class);
		List<TobcoModel> results = searchService.lookupObcRules(serviceParam, tobcoModel);
		assertNotNull(results, "LookupObcRules details");

	}

	@Test
	public void getLookupObeRules() throws BusinessException, ParseException {

		InputManager inputManager = getBean(InputManager.class);

		ServiceParam serviceParam = inputManager.buildServiceParam();
		TobeoModel tobeoModel = getBean(TobeoModel.class);
		tobeoModel.setCompanyCode("ABC");
		tobeoModel.setCovPlanCode("AUT01");
		tobeoModel.setStatCoCode("SDF");

		CompensationRuleLookupService searchService = getBean(CompensationRuleLookupService.class);
		List<TobeoModel> results = searchService.lookupObeRules(serviceParam, tobeoModel);
		assertNotNull(results, "LookupObeRules details");

	}

	@Test
	public void getLookupObfRules() throws BusinessException, ParseException {

		InputManager inputManager = getBean(InputManager.class);

		ServiceParam serviceParam = inputManager.buildServiceParam();
		TobfoModel tobfoModel = getBean(TobfoModel.class);
		tobfoModel.setCompanyCode("TCC");
		tobfoModel.setLicenseLoa("FUL");
		tobfoModel.setStateCode("AK");
		tobfoModel.setTableSubset("LO2");

		CompensationRuleLookupService searchService = getBean(CompensationRuleLookupService.class);
		List<TobfoModel> results = searchService.lookupObfRules(serviceParam, tobfoModel);
		assertNotNull(results, "LookupObfRules details");

	}

	@Test
	public void getLookupObgRules() throws BusinessException, ParseException {

		InputManager inputManager = getBean(InputManager.class);

		ServiceParam serviceParam = inputManager.buildServiceParam();
		TobgoModel tobgoModel = getBean(TobgoModel.class);
		tobgoModel.setCompanyCode("TCC");
		tobgoModel.setStateCode("NV");

		CompensationRuleLookupService searchService = getBean(CompensationRuleLookupService.class);
		List<TobgoModel> results = searchService.lookupObgRules(serviceParam, tobgoModel);
		assertNotNull(results, "LookupObgRules details");

	}

	@Test
	public void getLookupObhRules() throws BusinessException, ParseException {

		InputManager inputManager = getBean(InputManager.class);

		ServiceParam serviceParam = inputManager.buildServiceParam();
		TobhoModel tobhoModel = getBean(TobhoModel.class);
		tobhoModel.setCompanyCode("TCC");
		tobhoModel.setStatCompanyCode("001");
		tobhoModel.setIssueState("CA");
		tobhoModel.setPlanCode("E1154F");
		tobhoModel.setBusinessEvent("EA");

		CompensationRuleLookupService searchService = getBean(CompensationRuleLookupService.class);
		List<TobhoModel> results = searchService.lookupObhRules(serviceParam, tobhoModel);
		assertNotNull(results, "LookupObhRules details");

	}

	@Test
	public void getLookupObiRules() throws BusinessException, ParseException {

		InputManager inputManager = getBean(InputManager.class);

		ServiceParam serviceParam = inputManager.buildServiceParam();
		TobioModel tobioModel = getBean(TobioModel.class);
		tobioModel.setCompanyCode("TCC");
		tobioModel.setPlanCode("E1154F");

		CompensationRuleLookupService searchService = getBean(CompensationRuleLookupService.class);
		List<TobioModel> results = searchService.lookupObiRules(serviceParam, tobioModel);
		assertNotNull(results, "LookupObiRules details");

	}

	@Test
	public void getLookupObjRules() throws BusinessException, ParseException {

		InputManager inputManager = getBean(InputManager.class);

		ServiceParam serviceParam = inputManager.buildServiceParam();
		TobjoModel tobjoModel = getBean(TobjoModel.class);
		tobjoModel.setCompanyCode("TCC");
		tobjoModel.setPlanCode("E1154F");
		tobjoModel.setStateCode("FL");

		CompensationRuleLookupService searchService = getBean(CompensationRuleLookupService.class);
		List<TobjoModel> results = searchService.lookupObjRules(serviceParam, tobjoModel);
		assertNotNull(results, "LookupObjRules details");

	}

	@Test
	public void getLookupObvRules() throws BusinessException, ParseException {

		InputManager inputManager = getBean(InputManager.class);

		ServiceParam serviceParam = inputManager.buildServiceParam();
		TobvrModel tobvrModel = getBean(TobvrModel.class);
		tobvrModel.setCompanyCode("ABC");
		tobvrModel.setPlanCode("AUT01");
		tobvrModel.setContractType("AUTO01");

		CompensationRuleLookupService searchService = getBean(CompensationRuleLookupService.class);
		List<TobvrModel> results = searchService.lookupObvRules(serviceParam, tobvrModel);
		assertNotNull(results, "LookupObvRules details");

	}

	@Test
	public void getLookupCommissionRateOverrides() throws BusinessException, ParseException {

		InputManager inputManager = getBean(InputManager.class);

		ServiceParam serviceParam = inputManager.buildServiceParam();
		Acrs1Model acrs1Model = getBean(Acrs1Model.class);
		acrs1Model.setCompanyCode("ABC");
		acrs1Model.setAgentId("1275001");
		acrs1Model.setAgentProfile("N01");
		acrs1Model.setCoveragePlanCode("MFND02");
		acrs1Model.setProductCode("A2");

		CompensationRuleLookupService searchService = getBean(CompensationRuleLookupService.class);
		List<Acrs1Model> results = searchService.lookupCommissionRateOverrides(serviceParam, acrs1Model);
		assertNotNull(results, "LookupCommissionRateOverrides details");

	}

	@Test
	public void getLookupObdRules() throws BusinessException, ParseException {

		InputManager inputManager = getBean(InputManager.class);

		ServiceParam serviceParam = inputManager.buildServiceParam();
		TobdoModel tobdoModel = getBean(TobdoModel.class);
		tobdoModel.setCompanyCode("TCC");
		tobdoModel.setStateCode("OH");
		tobdoModel.setEffectiveDate(DateHelper.parseDate9s("20200301", "yyyy-MM-dd"));

		CompensationRuleLookupService searchService = getBean(CompensationRuleLookupService.class);
		List<TobdoModel> results = searchService.lookupObdRules(serviceParam, tobdoModel);
		assertNotNull(results, "LookupObdRules details");

	}

	@Test
	public void getLookupOb8Rules() throws BusinessException, ParseException {

		InputManager inputManager = getBean(InputManager.class);

		ServiceParam serviceParam = inputManager.buildServiceParam();
		Tob8oModel tob8oModel = getBean(Tob8oModel.class);
		tob8oModel.setCompanyCode("TCC");
		tob8oModel.setStateCode("CA");
		tob8oModel.setPlanCode("N18011");

		CompensationRuleLookupService searchService = getBean(CompensationRuleLookupService.class);
		List<Tob8oModel> results = searchService.lookupOb8Rules(serviceParam, tob8oModel);
		assertNotNull(results, "LookupOb8Rules details");

	}

	@Test
	public void getLookupOb9Rules() throws BusinessException, ParseException {

		InputManager inputManager = getBean(InputManager.class);

		ServiceParam serviceParam = inputManager.buildServiceParam();
		Tob9oModel tob9oModel = getBean(Tob9oModel.class);
		tob9oModel.setCompanyCode("TCC");
		tob9oModel.setStateCode("AK");
		tob9oModel.setCovPlanCode("E1154E");

		CompensationRuleLookupService searchService = getBean(CompensationRuleLookupService.class);
		List<Tob9oModel> results = searchService.lookupOb9Rules(serviceParam, tob9oModel);
		assertNotNull(results, "LookupOb9Rules details");

	}

	@Test
	public void getLookupObbRules() throws BusinessException, ParseException {

		InputManager inputManager = getBean(InputManager.class);

		ServiceParam serviceParam = inputManager.buildServiceParam();
		TobboModel tobboModel = getBean(TobboModel.class);
		tobboModel.setCompanyCode("TCC");
		tobboModel.setBasePlanCode("LIFE05");
		tobboModel.setCoveragePlanCd("LIFE");

		CompensationRuleLookupService searchService = getBean(CompensationRuleLookupService.class);
		List<TobboModel> results = searchService.lookupObbRules(serviceParam, tobboModel);
		assertNotNull(results, "LookupObbRules details");

	}

	@Test
	public void getLookupObnRules() throws BusinessException, ParseException {

		InputManager inputManager = getBean(InputManager.class);

		ServiceParam serviceParam = inputManager.buildServiceParam();
		TobnoModel tobnoModel = getBean(TobnoModel.class);
		tobnoModel.setCompanyCode("TCC");
		tobnoModel.setStateCode("CT");
		tobnoModel.setEffectiveDate(DateHelper.parseDate9s("20020101", "yyyy-MM-dd"));

		CompensationRuleLookupService searchService = getBean(CompensationRuleLookupService.class);
		List<TobnoModel> results = searchService.lookupObnRules(serviceParam, tobnoModel);
		assertNotNull(results, "LookupObnRules details");

	}

	@Test
	public void getLookupObpRules() throws BusinessException, ParseException {

		InputManager inputManager = getBean(InputManager.class);

		ServiceParam serviceParam = inputManager.buildServiceParam();
		TobpoModel tobpoModel = getBean(TobpoModel.class);
		tobpoModel.setCompanyCode("TCC");
		tobpoModel.setStateCode("AL");
		tobpoModel.setPlanCode("E1154G");

		CompensationRuleLookupService searchService = getBean(CompensationRuleLookupService.class);
		List<TobpoModel> results = searchService.lookupObpRules(serviceParam, tobpoModel);
		assertNotNull(results, "LookupObpRules details");

	}

	@Test
	public void getLookupOc2Rules() throws BusinessException, ParseException {

		InputManager inputManager = getBean(InputManager.class);

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();

		Toc2oModel toc2oModel = getBean(Toc2oModel.class);
		toc2oModel.setCompanyCode("TCC");
		toc2oModel.setPayEvent("AE");
		toc2oModel.setPlanCode("E1154E");
		toc2oModel.setPremCategory("2");

		CompensationRuleLookupService searchService = getBean(CompensationRuleLookupService.class);
		List<Toc2oModel> results = searchService.lookupOc2Rules(context, toc2oModel);
		assertNotNull(results, "LookupOc2Rules details");

	}

	@Test
	public void getLookupObxRules() throws BusinessException, ParseException {

		InputManager inputManager = getBean(InputManager.class);

		ServiceParam serviceParam = inputManager.buildServiceParam();

		TobxoModel tobxoModel = getBean(TobxoModel.class);
		tobxoModel.setCompanyCode("TCC");
		tobxoModel.setAdvancePlanCode("ADV001");
		tobxoModel.setCovPlanCode("E1154E");
		tobxoModel.setTrxType("TL");

		CompensationRuleLookupService searchService = getBean(CompensationRuleLookupService.class);
		List<TobxoModel> results = searchService.lookupObxRules(serviceParam, tobxoModel);
		assertNotNull(results, "LookupObxRules details");

	}

	@Test
	public void getLookupObqRules() throws BusinessException, ParseException {

		InputManager inputManager = getBean(InputManager.class);

		ServiceParam serviceParam = inputManager.buildServiceParam();

		TobqoModel tobqoModel = getBean(TobqoModel.class);
		tobqoModel.setCompanyCode("TCC");
		tobqoModel.setPayCode("AB");
		tobqoModel.setTrxType("ABC");

		CompensationRuleLookupService searchService = getBean(CompensationRuleLookupService.class);
		List<TobqoModel> results = searchService.lookupObqRules(serviceParam, tobqoModel);
		assertNotNull(results, "LookupObqRules details");

	}

}
