package com.csc.fsg.life.rest.pplus.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.ResponseBody;

import com.csc.fsg.life.rest.pplus.model.AgreementProfileChangeInput;
import com.csc.fsg.life.rest.pplus.model.OfficeIdChangeInput;
import com.csc.fsg.life.rest.pplus.model.ProducerAddInput;
import com.csc.fsg.life.rest.pplus.model.ProducerIdChangeInput;
import com.csc.fsg.life.rest.pplus.model.RestOutput;
import com.csc.fsg.life.rest.pplus.model.TaxIdChangeInput;
import io.swagger.v3.oas.annotations.Parameter;

/* Modifications: ENH1405 */

public interface PendingEventsController {

	public @ResponseBody ResponseEntity<RestOutput> addAgreementProChange(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody AgreementProfileChangeInput agreementProfileChangeInput);

	public @ResponseBody ResponseEntity<RestOutput> addProducerIdChange(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody ProducerIdChangeInput producerIdChangeInput);

	public @ResponseBody ResponseEntity<RestOutput> addTaxIdChange(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody TaxIdChangeInput taxIdChangeInput);

	public @ResponseBody ResponseEntity<RestOutput> addOfficeIdChange(
			@RequestBody OfficeIdChangeInput officeIdChangeInput);

}
