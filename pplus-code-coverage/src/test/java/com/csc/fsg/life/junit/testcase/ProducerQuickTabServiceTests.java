package com.csc.fsg.life.junit.testcase;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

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
import com.csc.fsg.life.pplus.arch.bo.AddrMprAprpfModel;
import com.csc.fsg.life.pplus.arch.bo.AgtccModel;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.AprpfModel;
import com.csc.fsg.life.pplus.arch.bo.PcrxrefModel;
import com.csc.fsg.life.pplus.arch.service.ProducerQuickTabService;

/* Modifications: PPLUSDEV-19264 */

public class ProducerQuickTabServiceTests extends UnitTestBase {

	@Test
	@Tag("producer")
	public void producerQuicktabInquiry() throws BusinessException {
		log.debug("Running producer QuickTab inquiry test...");

		final String CASE_ID = "producer-quicktab";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String companyCode = testCaseInput.getPropertyValue("companyCode");
		String mstrAgentId = testCaseInput.getPropertyValue("mstrAgentId");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		AprModel aprModel = getBean(AprModel.class);
		aprModel.setCompanyCode(companyCode);
		aprModel.setMstrAgentId(mstrAgentId);

		ProducerQuickTabService producerQuickTabService = getBean(ProducerQuickTabService.class);
		List<AprModel> results = producerQuickTabService.selectListFromAPR(context, aprModel);
		assertNotNull(results, "Get all APRs with the same MSTR_AGENT_ID");

	}

	@Test
	public void selectListFromPcrxref() throws BusinessException {

		final String CASE_ID = "producer-quicktab";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String agentId = testCaseInput.getPropertyValue("agentId");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		PcrxrefModel pcrxrefModel = getBean(PcrxrefModel.class);
		pcrxrefModel.setCompanyCode(context.getCompanyCode());
		pcrxrefModel.setAgentID(agentId);

		ProducerQuickTabService producerQuickTabService = getBean(ProducerQuickTabService.class);
		List<PcrxrefModel> results = producerQuickTabService.selectListFromPcrxref(pcrxrefModel, context);
		assertNotNull(results, "Get all Account details with the AGENT_ID");

	}

	@Test
	public void selectFromAddrMprAprpf() throws BusinessException {

		final String CASE_ID = "producer-quicktab";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String agentId = testCaseInput.getPropertyValue("agentId");
		String mstrAgentId = testCaseInput.getPropertyValue("mstrAgentId");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		AddrMprAprpfModel model = getBean(AddrMprAprpfModel.class);
		model.setCompanyCode(context.getCompanyCode());
		model.setAgentId(agentId);
		model.setMstrAgentId(mstrAgentId);

		ProducerQuickTabService producerQuickTabService = getBean(ProducerQuickTabService.class);
		AddrMprAprpfModel results = producerQuickTabService.selectFromAddrMprAprpf(model, context);
		assertNull(results, "Populating APR Details");

	}

	@Test
	public void selectListFromAGTCC() throws BusinessException {

		final String CASE_ID = "producer-quicktab";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String agentId = testCaseInput.getPropertyValue("agentId");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		AgtccModel agtccMod = getBean(AgtccModel.class);
		agtccMod.setCompanyCode(context.getCompanyCode());
		agtccMod.setAgentId(agentId);

		ProducerQuickTabService producerQuickTabService = getBean(ProducerQuickTabService.class);
		List<AgtccModel> results = producerQuickTabService.selectListFromAGTCC(agtccMod, context);
		assertNotNull(results, "communication number details of a producer");

	}

	@Test
	public void selectListPcrxref() throws BusinessException {

		final String CASE_ID = "producer-quicktab";

		InputManager inputManager = getBean(InputManager.class);
		TestCaseInput testCaseInput = inputManager.getTestCaseInput(CASE_ID);

		String agentId = testCaseInput.getPropertyValue("agentId");

		ServiceParam serviceParam = inputManager.buildServiceParam();
		UserContext context = serviceParam.getUserContext();
		AprpfModel aprpfModel = getBean(AprpfModel.class);
		aprpfModel.setCompanyCode(context.getCompanyCode());
		aprpfModel.setAgentId(DAOUtils.getJustifiedString(agentId, 10));

		ProducerQuickTabService producerQuickTabService = getBean(ProducerQuickTabService.class);
		List<AprpfModel> results = producerQuickTabService.selectListFromPcrxref(aprpfModel, context);
		assertNotNull(results, "Get all details with the AGENT_ID");

	}
}
