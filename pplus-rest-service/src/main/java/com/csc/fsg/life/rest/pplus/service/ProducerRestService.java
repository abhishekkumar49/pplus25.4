package com.csc.fsg.life.rest.pplus.service;

import java.text.ParseException;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.csc.fsg.life.rest.pplus.model.AchievementDeleteInp;
import com.csc.fsg.life.rest.pplus.model.AchievementUpdateInput;
import com.csc.fsg.life.rest.pplus.model.AgentValidationInputData;
import com.csc.fsg.life.rest.pplus.model.AgentValidationResource;
import com.csc.fsg.life.rest.pplus.model.DistributorInput;
import com.csc.fsg.life.rest.pplus.model.GoalDeleteInput;
import com.csc.fsg.life.rest.pplus.model.ProducerAchievementInput;
import com.csc.fsg.life.rest.pplus.model.ProducerAddInput;
import com.csc.fsg.life.rest.pplus.model.ProducerGoalInput;
import com.csc.fsg.life.rest.pplus.model.ProducerUpdateInput;
import com.csc.fsg.life.rest.pplus.response.DistributorLineResponse;
import com.csc.fsg.life.rest.pplus.response.MasterRecordChangeResponse;
import com.csc.fsg.life.rest.pplus.response.ProducerAchievementResponse;
import com.csc.fsg.life.rest.pplus.response.ProducerDetailsResponse;
import com.csc.fsg.life.rest.pplus.response.ProducerGoalResponse;
import com.csc.fsg.life.rest.pplus.response.ProducerResponse;
import com.csc.fsg.life.rest.pplus.response.ProducerSummaryResponse;
import com.csc.fsg.life.rest.pplus.response.TemplateAgreementResponse;
import com.csc.fsg.life.rest.pplus.response.TemplateContractResponse;
import com.csc.fsg.life.rest.pplus.response.TemplateProducerResponse;
import com.csc.fsg.life.rest.pplus.response.TemplateResponse;

/* Modifications: ENH1299, ENH1332, ENH1323, ENH1359 */

public interface ProducerRestService {

	public ProducerSummaryResponse getProducerSummary(RestServiceParam restParam, String companyCode, String producerId)
			throws BusinessException;

	public ProducerDetailsResponse getProducersFromTaxId(RestServiceParam restParam, String taxId)
			throws BusinessException;

	public AgentValidationResource validateAgent(RestServiceParam restParam,
			AgentValidationInputData agentsValidatingDataModel)throws BusinessException;
	
	public void verifyProducer(RestServiceParam restParam, String companyCode, String producerId, String taxId)
			throws BusinessException;
	
	public ProducerResponse getProducerDetails(RestServiceParam restParam, String companyCode,
			String producerId) throws BusinessException;
	
	public String addProducer(RestServiceParam restParam, ProducerAddInput producer) throws BusinessException;

	public ProducerResponse getMasterProducerDataByMasterAgentId(RestServiceParam restParam, String companyCode, String masterAgentId) throws BusinessException;

	public TemplateResponse getTemplatesByCompanyCode(RestServiceParam restParam, String companyCode) throws BusinessException;
	
	public TemplateContractResponse getTemplateContractsByCompanyCodeAgentId(RestServiceParam restParam, String companyCode, String templateId)
			throws BusinessException;
	
	public TemplateAgreementResponse getTemplateAgreementsByCompanyCodeAgentId(RestServiceParam restParam, String companyCode, String templateId, String contractId)
			throws BusinessException;
	
	public TemplateProducerResponse getTemplateProducerDataByCompanyCodeAgentId(RestServiceParam restParam, String companyCode, String templateId)
			throws BusinessException;
	
	public boolean updateProducerData(RestServiceParam restParam,  ProducerUpdateInput producerUpdateInput, String decryptedCompanyCode,
			String decryptedProducerId)
			throws DataAccessException, BusinessException;
	
	public boolean deleteProducerFromApr(RestServiceParam restParam, String decryptedCompanyCode,
			String decryptedProducerId) throws BusinessException;
	
	public boolean deleteGoalRecord(RestServiceParam restParam , GoalDeleteInput goalInput,String companyCode, String producerId) throws  BusinessException, ParseException;

	public boolean addGoal(RestServiceParam restParam, ProducerGoalInput goal, String companyCode, String agentId) throws BusinessException;

	public ProducerGoalResponse getProducerGoalData(RestServiceParam param, String companyCode, String producerId) throws BusinessException;
	
	public boolean updateGoal(RestServiceParam restParam, ProducerGoalInput goal, String companyCode, String agentId) throws BusinessException, ParseException;
	
	public ProducerAchievementResponse getProducerAchievementData(RestServiceParam param, String companyCode, String producerId) throws BusinessException;

	public boolean addAchievement(RestServiceParam restParam, ProducerAchievementInput achievement, String companyCode, String agentId) throws BusinessException;

	public boolean deleteAchievementRecord(RestServiceParam restParam , AchievementDeleteInp achievementInput,String companyCode, String producerId) throws  BusinessException;

	public boolean updateAchievement(RestServiceParam restParam, AchievementUpdateInput achievement, String companyCode, String agentId) throws BusinessException;
	
	public DistributorLineResponse getProducerDistributorData(RestServiceParam param, String companyCode, String producerId) throws BusinessException;
	
	public boolean addDistributor(RestServiceParam restParam, DistributorInput distributorInput, String companyCode, String agentId) throws BusinessException;

	public boolean deleteDistributorRecord(RestServiceParam restParam , DistributorInput distributorInput,String companyCode, String producerId) throws  BusinessException;

	public MasterRecordChangeResponse getMasterRecordChangeData(RestServiceParam restParam, String companyCode, String producerId)
			throws DataAccessException, BusinessException;

}
