package com.csc.fsg.life.rest.pplus.controller;

import org.springframework.http.ResponseEntity;

import com.csc.fsg.life.rest.pplus.model.PotentialCompensationRecord;
import com.csc.fsg.life.rest.pplus.model.PotentialCompensationResource;
import com.csc.fsg.life.rest.pplus.model.RestOutput;

/* Modifications: ENH1332 */

public interface PayOnDemandController {
	
	public ResponseEntity<PotentialCompensationResource> getPotentialCompensationByProducerId(String agentId);

	public ResponseEntity<RestOutput> addPotentialCompensation(String agentId,
			PotentialCompensationRecord potentialCompensationRecord);
}
