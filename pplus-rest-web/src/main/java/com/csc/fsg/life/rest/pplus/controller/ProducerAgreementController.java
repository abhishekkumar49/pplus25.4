package com.csc.fsg.life.rest.pplus.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.ResponseBody;

import com.csc.fsg.life.rest.model.CollectionResponse;
import com.csc.fsg.life.rest.pplus.model.AgreementResource;
import com.csc.fsg.life.rest.pplus.model.DeleteRateOvverideUpdate;
import com.csc.fsg.life.rest.pplus.model.ProdAgreementUpdateInput;
import com.csc.fsg.life.rest.pplus.model.ProducerAgreement;
import com.csc.fsg.life.rest.pplus.model.ProducerAgreementBillingInfo;
import com.csc.fsg.life.rest.pplus.model.ProducerAgreementFlexCompData;
import com.csc.fsg.life.rest.pplus.model.ProducerAgreementAddInput;
import com.csc.fsg.life.rest.pplus.model.RestOutput;

import io.swagger.v3.oas.annotations.Parameter;

/* Modifications: ENH1299 ,ENH1371,ENH1405*/

public interface ProducerAgreementController {

	public ResponseEntity<AgreementResource> getActiveAgreements(String companyCode, String producerId,
			String policyNumber, String effectiveDate, String signedDate);
	
	public @ResponseBody ResponseEntity<CollectionResponse<ProducerAgreement>> getAllActiveAgreements(
			 String producerId);
	
	public @ResponseBody ResponseEntity<CollectionResponse<ProducerAgreement>> getAllActiveAgreementsForCSR(
			 String producerId);
	
	public @ResponseBody ResponseEntity<CollectionResponse<ProducerAgreementBillingInfo>> getActiveAgreementsBillingInfo(
			 String producerId);

	public @ResponseBody ResponseEntity<CollectionResponse<ProducerAgreementFlexCompData>> getActiveAgreementsFlexCompData(
			 String producerId);
	
	public @ResponseBody ResponseEntity<CollectionResponse<ProducerAgreementFlexCompData>> getActiveAgreementsFlexCompDataForCSR(
			 String producerId);
	
	public @ResponseBody ResponseEntity<CollectionResponse<ProducerAgreementBillingInfo>> getActiveAgreementsBillingInfoForCSR(
			 String producerId);
	
	public ResponseEntity<RestOutput> deleteActiveAgreement(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@Parameter(description = "Agent Profile", required = true) @PathVariable(value = "Agent Profile", required = true) String agentProfile);

	public @ResponseBody ResponseEntity<RestOutput> addProdAgreement(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@Parameter(description = "Rate Override", required = true) @PathVariable(value = "rateOverride", required = true) String rateOverride,
			
			@RequestBody ProducerAgreementAddInput producerAgreementAddInput);
	
	public @ResponseBody ResponseEntity<RestOutput> addProdAgreementForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@Parameter(description = "Rate Override", required = true) @PathVariable(value = "rateOverride", required = true) String rateOverride,
			@RequestBody ProducerAgreementAddInput producerAgreementAddInput);

	public @ResponseBody ResponseEntity<RestOutput> updateProdAgreement(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@Parameter(description = "Rate Override", required = true) @PathVariable(value = "rateOverride", required = true) String rateOverride,
			@RequestBody ProdAgreementUpdateInput prodAgreementUpdateInput);
	
	public @ResponseBody ResponseEntity<RestOutput> updateProdAgreementForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@Parameter(description = "Rate Override", required = true) @PathVariable(value = "rateOverride", required = true) String rateOverride,
			@RequestBody ProdAgreementUpdateInput prodAgreementUpdateInput);
	
	public @ResponseBody ResponseEntity<RestOutput> deleteRateOverride(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@Parameter(description = "Rate Override", required = true) @PathVariable(value = "rateOverride", required = true) String rateOverride,
			@RequestBody DeleteRateOvverideUpdate deleteRateOvverideUpdate);

	
	public @ResponseBody ResponseEntity<CollectionResponse<ProducerAgreement>> getTerminatedAgreements(
			 String producerId);
	 	
	public @ResponseBody ResponseEntity<CollectionResponse<ProducerAgreement>> getTerminatedAgreementsForCSR(
			 String producerId);
	
	public @ResponseBody ResponseEntity<CollectionResponse<ProducerAgreementBillingInfo>> getTerminatedAgreementsBillingInfo(
			 String producerId);
	
	public @ResponseBody ResponseEntity<CollectionResponse<ProducerAgreementFlexCompData>> getTerminatedAgreementsFlexCompData(
			 String producerId);
	
	public @ResponseBody ResponseEntity<CollectionResponse<ProducerAgreementFlexCompData>> getTerminatedAgreementsFlexCompDataForCSR(
			 String producerId);
	
	public @ResponseBody ResponseEntity<CollectionResponse<ProducerAgreementBillingInfo>> getTerminatedAgreementsBillingInfoForCSR(
			 String producerId);

}
