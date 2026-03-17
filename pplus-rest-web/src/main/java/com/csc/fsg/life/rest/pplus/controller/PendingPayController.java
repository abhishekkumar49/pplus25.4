package com.csc.fsg.life.rest.pplus.controller;

import org.springframework.http.ResponseEntity;

import com.csc.fsg.life.rest.model.CollectionResponse;
import com.csc.fsg.life.rest.pplus.model.Payment;

/* Modifications: ENH1332 */

public interface PendingPayController {

	public ResponseEntity<CollectionResponse<Payment>> getPendingPayData(String agentId, String producerType,
			String payHoldIndicator, String dateBasedOn, String startDate, String endDate, String policyNumber);

}
