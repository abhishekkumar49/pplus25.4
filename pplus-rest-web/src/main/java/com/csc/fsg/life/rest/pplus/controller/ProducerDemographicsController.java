package com.csc.fsg.life.rest.pplus.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.ResponseBody;

import com.csc.fsg.life.rest.model.CollectionResponse;
import com.csc.fsg.life.rest.pplus.model.PaymentInformationDelEftAllocation;
import com.csc.fsg.life.rest.pplus.model.ProducerAltNames;
import com.csc.fsg.life.rest.pplus.model.ProducerAltNamesDeleteInput;
import com.csc.fsg.life.rest.pplus.model.ProducerAltNamesInput;
import com.csc.fsg.life.rest.pplus.model.ProducerMasterRecordChange;
import com.csc.fsg.life.rest.pplus.model.ProducerMasterRecordChangeUpdate;
import com.csc.fsg.life.rest.pplus.model.ProducerPayInformation;
import com.csc.fsg.life.rest.pplus.model.ProducerPayInformationUpdate;
import com.csc.fsg.life.rest.pplus.model.RestOutput;
import io.swagger.v3.oas.annotations.Parameter;
/* Modifications : ENH1359, ENH1371 */

public interface ProducerDemographicsController {

	public @ResponseBody ResponseEntity<CollectionResponse<ProducerAltNames>> getProducerAlternateNames(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId);

	
	public @ResponseBody ResponseEntity<RestOutput> addProducerAlternateNames(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody ProducerAltNamesInput producerAltNamesInput);
	
	public @ResponseBody ResponseEntity<RestOutput> updateProducerAlternateNames(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody ProducerAltNamesInput producerAltNamesInput);
	
	public ResponseEntity<RestOutput> deleteProducerAlternateNames(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,
			@RequestBody ProducerAltNamesDeleteInput producerAltNamesDeleteInput);
	
	public @ResponseBody ResponseEntity<CollectionResponse<ProducerPayInformation>> getProducerPayInformation(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId);

	
	public @ResponseBody ResponseEntity<RestOutput> updateProducerPayInformation(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody ProducerPayInformationUpdate producerPayInformation);
	
	public @ResponseBody ResponseEntity<CollectionResponse<ProducerMasterRecordChange>> getMasterRecordChangeData(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId);

	/**
	 * Update Master Record Change Details
	 * @param producerId
	 * @param producerMasterRecordChangeUpdate
	 * @return
	 */
	
	public @ResponseBody ResponseEntity<RestOutput> updateMasterRecordChange(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody ProducerMasterRecordChangeUpdate producerMasterRecordChangeUpdate);
	
	public @ResponseBody ResponseEntity<CollectionResponse<ProducerAltNames>> getProducerAlternateNamesForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId);

	public ResponseEntity<RestOutput> deleteProducerAlternateNamesForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,
			@RequestBody ProducerAltNamesDeleteInput producerAltNamesDeleteInput);

	public @ResponseBody ResponseEntity<RestOutput> addProducerAlternateNamesForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody ProducerAltNamesInput producerAltNamesInput);
	
	public @ResponseBody ResponseEntity<RestOutput> updateProducerAlternateNamesForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody ProducerAltNamesInput producerAltNamesInput);

	public @ResponseBody ResponseEntity<RestOutput> updateMasterRecordChangeForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody ProducerMasterRecordChangeUpdate producerMasterRecordChangeUpdate);

	public @ResponseBody ResponseEntity<CollectionResponse<ProducerPayInformation>> getProducerPayInformationWithEFTForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId);

	public @ResponseBody ResponseEntity<RestOutput> updateProducerPayInformationForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,
			@RequestBody ProducerPayInformationUpdate producerPayInformation);
	
	public @ResponseBody ResponseEntity<RestOutput> updateProdPayInfoDelEFTAllocation(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody PaymentInformationDelEftAllocation prodPayInfoDelEftAllocation);
	

}
