package com.csc.fsg.life.rest.pplus.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.ResponseBody;

import com.csc.fsg.life.rest.model.CollectionResponse;
import com.csc.fsg.life.rest.pplus.model.Achievement;
import com.csc.fsg.life.rest.pplus.model.AchievementDeleteInp;
import com.csc.fsg.life.rest.pplus.model.AchievementUpdateInput;
import com.csc.fsg.life.rest.pplus.model.AgentValidationInputData;
import com.csc.fsg.life.rest.pplus.model.AgentValidationResource;
import com.csc.fsg.life.rest.pplus.model.DistributorInput;
import com.csc.fsg.life.rest.pplus.model.DistributorProdLine;
import com.csc.fsg.life.rest.pplus.model.Goal;
import com.csc.fsg.life.rest.pplus.model.GoalDeleteInput;
import com.csc.fsg.life.rest.pplus.model.MasterProducer;
import com.csc.fsg.life.rest.pplus.model.Producer;
import com.csc.fsg.life.rest.pplus.model.ProducerAchievementInput;
import com.csc.fsg.life.rest.pplus.model.ProducerAddInput;
import com.csc.fsg.life.rest.pplus.model.ProducerDetailsRecord;
import com.csc.fsg.life.rest.pplus.model.ProducerFinancialRecord;
import com.csc.fsg.life.rest.pplus.model.ProducerGoalInput;
import com.csc.fsg.life.rest.pplus.model.ProducerUpdateInput;
import com.csc.fsg.life.rest.pplus.model.RestOutput;
import com.csc.fsg.life.rest.pplus.model.Template;
import com.csc.fsg.life.rest.pplus.model.TemplateAgreement;
import com.csc.fsg.life.rest.pplus.model.TemplateContract;
import com.csc.fsg.life.rest.pplus.model.TemplateProducer;
import io.swagger.v3.oas.annotations.Parameter;

/* Modifications: ENH1299, ENH1332, ENH1323, ENH1359 */

public interface ProducerController {

	public ResponseEntity<CollectionResponse<ProducerFinancialRecord>>  getProducerSummaryForCSR(String agentId);
	
	public ResponseEntity<CollectionResponse<ProducerFinancialRecord>>  getProducerSummary(String agentId);

	public ResponseEntity<CollectionResponse<ProducerDetailsRecord>> getProducersFromTaxId(String taxId);

	public ResponseEntity<AgentValidationResource> agentValidation(AgentValidationInputData agentsValidatingDataModel);
	
	public ResponseEntity<RestOutput> producerVerification(String companyCode, String agentId,String taxIfd);
	
	public @ResponseBody ResponseEntity<CollectionResponse<Producer>> getProducerDetails(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId);

	public ResponseEntity<RestOutput> addProducer(@RequestBody(required = true) ProducerAddInput producerAddInput);
	
	public ResponseEntity<CollectionResponse<MasterProducer>> getMasterProducerData(String companyCode, String taxId);
	
	public ResponseEntity<CollectionResponse<Template>> getProducerTemplates(String companyCode);

	public ResponseEntity<CollectionResponse<TemplateContract>> getProducerTemplateContracts(String companyCode, String templateId);
	
	public ResponseEntity<CollectionResponse<TemplateAgreement>> getProducerTemplateAgreements(String companyCode, String templateId, String contractType);

	public ResponseEntity<CollectionResponse<TemplateProducer>> getProducerTemplateData(String companyCode, String templateId);
	
	public @ResponseBody ResponseEntity<RestOutput> updateProducer(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody ProducerUpdateInput producerUpdateInput);
	
	public ResponseEntity<RestOutput> deleteProducer(String producerId);
	
	public @ResponseBody ResponseEntity<CollectionResponse<ProducerDetailsRecord>> getProducersFromTaxIdForAdmin( String taxId) ;

	public @ResponseBody ResponseEntity<RestOutput> deleteGoal(String producerId , GoalDeleteInput goalInput);
	
	public @ResponseBody ResponseEntity<RestOutput> addGoalRecordForProducerPersona(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody ProducerGoalInput producerGoalInput);

	public ResponseEntity<CollectionResponse<Goal>> getProducerGoals(String producerId);
	

	public @ResponseBody ResponseEntity<RestOutput> updateGoalRecordForProducerPersona(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody ProducerGoalInput producerGoalInput);
	
	public @ResponseBody ResponseEntity<RestOutput> addGoalRecordForCSRPersona(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody ProducerGoalInput producerGoalInput);
	
	public @ResponseBody ResponseEntity<RestOutput> updateGoalRecordForCSRPersona(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody ProducerGoalInput producerGoalInput);
	
	public ResponseEntity<CollectionResponse<Goal>> getProducerGoalsForCSRPersona(String producerId);
	
	public @ResponseBody ResponseEntity<RestOutput> deleteGoalForCSRPersona(String producerId , GoalDeleteInput goalInput);

	public ResponseEntity<CollectionResponse<Achievement>> getProducerAchievementsForProducerPersona(String producerId);

	public @ResponseBody ResponseEntity<RestOutput> addAchievementForProducerPersona(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody ProducerAchievementInput producerAchievvementInput);
	
	public @ResponseBody ResponseEntity<RestOutput> deleteAchievementForProducerPersona(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody AchievementDeleteInp achievementInput);
	
	public @ResponseBody ResponseEntity<RestOutput> updateAchievementForProducerPersona(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody AchievementUpdateInput producerAchievvementInput);
	
	public ResponseEntity<CollectionResponse<DistributorProdLine>> getProducerDistributorLineForProducerPersona(String producerId);
	
	
	public @ResponseBody ResponseEntity<RestOutput> addDistributorLineForProducerPersona(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody DistributorInput distributorInput);
	
	public @ResponseBody ResponseEntity<RestOutput> addAchievementForCSRPersona(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody ProducerAchievementInput producerAchievvementInput);
	
	public @ResponseBody ResponseEntity<RestOutput> deleteDistributorLineForProducerPersona(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody DistributorInput distributorInput);
	
	public @ResponseBody ResponseEntity<RestOutput> updateAchievementForCSRPersona(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody AchievementUpdateInput producerAchievvementInput);
	
	public ResponseEntity<CollectionResponse<Achievement>> getProducerAchievementsForCSRPersona(String producerId);
	
	public @ResponseBody ResponseEntity<RestOutput> deleteAchievementForCSRPersona(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody AchievementDeleteInp achievementInput);
}
