package com.csc.fsg.life.rest.pplus.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import com.csc.fsg.life.rest.model.CollectionResponse;
import com.csc.fsg.life.rest.pplus.model.Policy;
import com.csc.fsg.life.rest.pplus.model.PolicyAddInput;
import com.csc.fsg.life.rest.pplus.model.PolicyCoverage;
import com.csc.fsg.life.rest.pplus.model.PolicyServicingProducer;
import com.csc.fsg.life.rest.pplus.model.PolicyServicingProducerHierarchy;
import com.csc.fsg.life.rest.pplus.model.PolicySubmitInput;
import com.csc.fsg.life.rest.pplus.model.RestOutput;

/* Modifications: ENH1359,ENH1371,ENH1385*/

public interface PolicyController {

	public ResponseEntity<CollectionResponse<Policy>> getPolicySummaryForProducer(String companyCode,
			String policyNumber);

	public ResponseEntity<RestOutput> addPolicy(@RequestBody(required = true) PolicyAddInput policyAddInput);

	public ResponseEntity<CollectionResponse<Policy>> getPolicySummaryForPolicyAdmin(String companyCode,
			String policyNumber);

	public ResponseEntity<CollectionResponse<PolicyCoverage>> getPolicyCoverageSequence(String companyCode,
			String policyNumber);

	public ResponseEntity<RestOutput> submitPolicy(@RequestBody(required = true) PolicySubmitInput policySubmitInput);

	public @ResponseBody ResponseEntity<CollectionResponse<PolicyServicingProducer>> getPrimaryServicingAgent(String companyCode,
			String policyNumber, String defaultServProd);

	public @ResponseBody ResponseEntity<CollectionResponse<PolicyServicingProducerHierarchy>> getServicingAgentHierarchy(
			String companyCode, String policyNumber, String defaultServProd, String displayHierarchy,
			String printHierarchy);
}
