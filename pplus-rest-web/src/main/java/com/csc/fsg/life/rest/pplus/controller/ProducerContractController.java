package com.csc.fsg.life.rest.pplus.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.ResponseBody;

import com.csc.fsg.life.rest.model.CollectionResponse;
import com.csc.fsg.life.rest.pplus.model.ProducerContract;
import com.csc.fsg.life.rest.pplus.model.ProducerContractAddInput;
import com.csc.fsg.life.rest.pplus.model.ProducerContractDeleteInput;
import com.csc.fsg.life.rest.pplus.model.ProducerContractUpdate;
import com.csc.fsg.life.rest.pplus.model.RestOutput;

import io.swagger.v3.oas.annotations.Parameter;


/* Modifications : ENH1359 */

public interface ProducerContractController {
	
	public @ResponseBody ResponseEntity<RestOutput> addProducerContract(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody ProducerContractAddInput producerContractInput);
	
	public ResponseEntity<RestOutput> deleteProducerContract(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,
			@RequestBody ProducerContractDeleteInput contractDeleteInput);

	public ResponseEntity<CollectionResponse<ProducerContract>> getProducerContractData(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId);

	public ResponseEntity<RestOutput> updateProducerContract(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,
			@RequestBody(required = true) ProducerContractUpdate producerContractUpdate);
	
	public @ResponseBody ResponseEntity<RestOutput> addProducerContractForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody ProducerContractAddInput producerContractInput);
	
	public ResponseEntity<CollectionResponse<ProducerContract>> getProducerContractDataForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId);

	public ResponseEntity<RestOutput> updateProducerContractForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,
			@RequestBody(required = true) ProducerContractUpdate producerContractUpdate);
	
	public ResponseEntity<RestOutput> deleteProducerContractForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,
			@RequestBody ProducerContractDeleteInput contractDeleteInput);
}
