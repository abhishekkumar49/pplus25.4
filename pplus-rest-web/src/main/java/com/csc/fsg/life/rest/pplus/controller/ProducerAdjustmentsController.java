package com.csc.fsg.life.rest.pplus.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.ResponseBody;

import com.csc.fsg.life.rest.model.CollectionResponse;
import com.csc.fsg.life.rest.pplus.model.ProducerBalanceAdjustment;
import com.csc.fsg.life.rest.pplus.model.ProducerBalanceAdjustmentInitData;
import com.csc.fsg.life.rest.pplus.model.ProducerBalanceAdjustmentInput;
import com.csc.fsg.life.rest.pplus.model.ProducerPreCalcAdjustment;
import com.csc.fsg.life.rest.pplus.model.ProducerPreCalcAdjustmentInput;
import com.csc.fsg.life.rest.pplus.model.RestOutput;
import io.swagger.v3.oas.annotations.Parameter;

/* Modifications : ENH1359 */

public interface ProducerAdjustmentsController {

	public ResponseEntity<CollectionResponse<ProducerBalanceAdjustmentInitData>> getProducerBalanceAdjustmentInitData(
			String producerId);

	public @ResponseBody ResponseEntity<RestOutput> addProducerBalAdj(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,

			@RequestBody ProducerBalanceAdjustmentInput producerBalAdjInput);

	public ResponseEntity<CollectionResponse<ProducerBalanceAdjustment>> getProducerBalanceAdjDataFromPendingEvents(
			String producerId);

	public @ResponseBody ResponseEntity<RestOutput> addProducerPreCalcAdjustmentRecord(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,

			@RequestBody ProducerPreCalcAdjustmentInput producerPreCalcAdjustmentInput);

	public @ResponseBody ResponseEntity<RestOutput> addProducerBalAdjForAdmin(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,

			@RequestBody ProducerBalanceAdjustmentInput producerBalAdjInput);

	public ResponseEntity<CollectionResponse<ProducerBalanceAdjustmentInitData>> getProducerBalanceAdjustmentInitDataForAdmin(
			String producerId);

	public ResponseEntity<CollectionResponse<ProducerBalanceAdjustment>> getProducerBalanceAdjDataFromPendingEventsForAdmin(
			String producerId);

	public ResponseEntity<CollectionResponse<ProducerPreCalcAdjustment>> getProducerPreCalcAdjDataFromPendingEvents(
			String producerId);

	public @ResponseBody ResponseEntity<RestOutput> addProducerPreCalcAdjustmentRecordForAdmin(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,

			@RequestBody ProducerPreCalcAdjustmentInput producerPreCalcAdjustmentInput);

	public ResponseEntity<CollectionResponse<ProducerPreCalcAdjustment>> getProducerPreCalcAdjDataFromPendingEventsForAdmin(
			String producerId);

}
