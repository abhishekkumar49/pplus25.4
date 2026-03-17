package com.csc.fsg.life.rest.pplus.controller;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.IanaLinkRelations;
import org.springframework.hateoas.MediaTypes;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.rest.exception.ErrorDetails;
import com.csc.fsg.life.rest.exception.InternalServerErrorException;
import com.csc.fsg.life.rest.exception.RestServiceException;
import com.csc.fsg.life.rest.model.CollectionItem;
import com.csc.fsg.life.rest.model.CollectionResponse;
import com.csc.fsg.life.rest.model.CollectionResponse.Links;
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.csc.fsg.life.rest.pplus.model.Policy;
import com.csc.fsg.life.rest.pplus.model.PolicyAddInput;
import com.csc.fsg.life.rest.pplus.model.PolicyCoverage;
import com.csc.fsg.life.rest.pplus.model.PolicyServicingProducer;
import com.csc.fsg.life.rest.pplus.model.PolicyServicingProducerHierarchy;
import com.csc.fsg.life.rest.pplus.model.PolicySubmitInput;
import com.csc.fsg.life.rest.pplus.model.RestOutput;
import com.csc.fsg.life.rest.pplus.response.PolicyCoverageSequenceResponse;
import com.csc.fsg.life.rest.pplus.response.PolicyServicingProducerResponse;
import com.csc.fsg.life.rest.pplus.response.PolicySummaryResponse;
import com.csc.fsg.life.rest.pplus.service.PolicyRestService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
/* Modifications: ENH1359,ENH1371,ENH1385 */

@RestController
@RequestMapping(value = "")
@Tag(name = "Policy")
public class PolicyControllerImpl extends PPlusBaseController implements PolicyController {

	@Autowired
	private PolicyRestService policyService = null;

	private final String producer = "PRODUCER_ROLE";
	private final String policyadmin = "POLICYADMIN_ROLE";

	@GetMapping(value = "/policies/policy_summary", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch the policy summary")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Success", content = {
				@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = CollectionResponse.class)) }),
				@ApiResponse(responseCode = "400", description = "Bad Request", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "401", description = "Unauthorized", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "404", description = "Not Found", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "500", description = "Internal Server Error", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }) })
	public @ResponseBody ResponseEntity<CollectionResponse<Policy>> getPolicySummaryForProducer(
			@Parameter(description = "Company Code", required = true) @RequestHeader(value = "companyCode", required = true) String companyCode,
			@Parameter(description = "Policy Number", required = true) @RequestHeader(value = "policyNumber", required = true) String policyNumber){
		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(PolicyControllerImpl.class).getPolicySummaryForProducer(null, policyNumber))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			CollectionResponse<Policy> response = fetchPolicyData(restParam, companyCode, policyNumber, producer, href);
			HttpHeaders headers = new HttpHeaders();
			return ResponseEntity.ok().headers(headers).body(response);
		} catch (RestServiceException e) {
			e.printStackTrace();
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			String errorMessage = buildErrorMessage(e);
			if (errorMessage != null)
				throw new InternalServerErrorException(errorMessage);
			else
				throw new InternalServerErrorException(e);
		}
	}

	public CollectionResponse<Policy> fetchPolicyData(RestServiceParam restParam, String companyCode,
			String policyNumber, String role, String href)
			throws RestServiceException, BusinessException, ClassNotFoundException, IOException {

		List<CollectionItem<Policy>> items = new ArrayList<>();
		CollectionResponse<Policy> response = null;
		PolicySummaryResponse policyResp = policyService.getPolicySummary(restParam, companyCode, policyNumber);
		List<Policy> policyList = new ArrayList<>();
		policyList.add(policyResp.getPolicyData());
		if ((role == "CSR_ROLE")) {

		} else if (role == "PRODUCER_ROLE") {
			if (policyResp != null) {
				for (Policy policyRec : policyList) {
					CollectionItem<Policy> item = new CollectionItem<>();
					item.setSummary(policyRec);
					items.add(item);
				}
			}
			response = buildPolicyInfoCollectionWrapper(companyCode, policyNumber, role);
			response.set_count(Integer.valueOf(items.size()));
			Links<Policy> links = response.get_links();
			links.setItem(items);
		} else if (role == "POLICYADMIN_ROLE") {
			if (policyResp != null) {
				for (Policy policyRec : policyList) {
					CollectionItem<Policy> item = new CollectionItem<>();
					item.setSummary(policyRec);
					items.add(item);
				}
			}
			response = buildPolicyInfoCollectionWrapper(companyCode, policyNumber, role);
			response.set_count(Integer.valueOf(items.size()));
			Links<Policy> links = response.get_links();
			links.setItem(items);
		}
		return response;
	}

	public CollectionResponse<Policy> buildPolicyInfoCollectionWrapper(String companyCode, String policyNum,
			String role) {

		CollectionResponse<Policy> response = new CollectionResponse<>();
		if (role.equals("PRODUCER_ROLE")) {
			CollectionResponse.Links<Policy> _links = new CollectionResponse.Links<>();
			response.set_links(_links);
			_links.setSelf(simplifyLink(
					linkTo(methodOn(PolicyControllerImpl.class).getPolicySummaryForProducer(companyCode, policyNum))
							.withRel(IanaLinkRelations.SELF_VALUE)));
		} else if (role.equals("POLICYADMIN_ROLE")) {
			CollectionResponse.Links<Policy> _links = new CollectionResponse.Links<>();
			response.set_links(_links);
			_links.setSelf(simplifyLink(linkTo(
					methodOn(PolicyControllerImpl.class).getPolicySummaryForPolicyAdmin(companyCode, policyNum))
							.withRel(IanaLinkRelations.SELF_VALUE)));
		}
		return response;
	}

	@PostMapping(value = "/admin/policy", produces = { MediaTypes.HAL_JSON_VALUE }, consumes = {
			MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Add Policy For PolicyAdmin")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Success", content = {
				@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = RestOutput.class)) }),
				@ApiResponse(responseCode = "400", description = "Bad Request", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "401", description = "Unauthorized", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "404", description = "Not Found", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "500", description = "Internal Server Error", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }) })
	public @ResponseBody ResponseEntity<RestOutput> addPolicy(
			@Parameter(description = "PolicyAdd", required = true) @RequestBody( required = true) PolicyAddInput policyAddInput){
		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(PolicyControllerImpl.class).addPolicy(null))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			ResponseEntity<RestOutput> response = addPolicyRecord(restParam,  policyAddInput, href, policyadmin);
			return response;
		} catch (RestServiceException e) {
			e.printStackTrace();
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			String errorMessage = buildErrorMessage(e);
			if (errorMessage != null) {
				String[] arrStr = errorMessage.split(" ");
				if (arrStr[0].trim().equals("C126"))
					errorMessage = "Policy Already exist";

				throw new InternalServerErrorException(errorMessage);
			} else
				throw new InternalServerErrorException(e);
		}
	}
	
	private ResponseEntity<RestOutput> addPolicyRecord(RestServiceParam restParam, 
			PolicyAddInput policy, String href, String role)
			throws RestServiceException, BusinessException {
		
		String policyId = policyService.addPolicy(restParam, policy);
		RestOutput response = new RestOutput();
		List<String> messages = new ArrayList<>();
		if (policyId != null) {
			messages.add("Policy (" + policyId + ") Added successfully");
			response.set_messages(messages);
			if (role == "POLICYADMIN_ROLE") {
				response.add(linkTo(methodOn(PolicyControllerImpl.class).addPolicy(null))
						.withRel(IanaLinkRelations.SELF_VALUE));
			}
			return new ResponseEntity<>(response, HttpStatus.CREATED);
		} else {
			messages.add("Fail To Add Policy ");
			response.set_messages(messages);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
	}

	@GetMapping(value = "admin/policies/policy_summary", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch the policy summary for Policy Admin")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Success", content = {
				@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = CollectionResponse.class)) }),
				@ApiResponse(responseCode = "400", description = "Bad Request", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "401", description = "Unauthorized", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "404", description = "Not Found", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "500", description = "Internal Server Error", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }) })
	public @ResponseBody ResponseEntity<CollectionResponse<Policy>> getPolicySummaryForPolicyAdmin(
			@Parameter(description = "Company Code", required = true) @RequestHeader(value = "companyCode", required = true) String companyCode,
			@Parameter(description = "Policy Number", required = true) @RequestHeader(value = "policyNumber", required = true) String policyNumber){
		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(PolicyControllerImpl.class).getPolicySummaryForPolicyAdmin(null, policyNumber))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			CollectionResponse<Policy> response = fetchPolicyData(restParam, companyCode, policyNumber, policyadmin, href);
			HttpHeaders headers = new HttpHeaders();
			return ResponseEntity.ok().headers(headers).body(response);
		} catch (RestServiceException e) {
			e.printStackTrace();
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			String errorMessage = buildErrorMessage(e);
			if (errorMessage != null)
				throw new InternalServerErrorException(errorMessage);
			else
				throw new InternalServerErrorException(e);
		}
	}
	
	@GetMapping(value = "/admin/policies/policy_coverage_sequence", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch the policy coverage/sequence For Policy Admin")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Success", content = {
				@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = CollectionResponse.class)) }),
				@ApiResponse(responseCode = "400", description = "Bad Request", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "401", description = "Unauthorized", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "404", description = "Not Found", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "500", description = "Internal Server Error", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }) })
	public @ResponseBody ResponseEntity<CollectionResponse<PolicyCoverage>> getPolicyCoverageSequence(
			@Parameter(description = "Company Number", required = true) @RequestHeader(value = "companyCode", required = true) String companyCode,
			@Parameter(description = "Policy Number", required = true) @RequestHeader(value = "policyNumber", required = true) String policyNumber){
		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(PolicyControllerImpl.class).getPolicyCoverageSequence(null, policyNumber))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			CollectionResponse<PolicyCoverage> response = fetchPolicyCoverageData(restParam, companyCode, policyNumber,
					policyadmin, href);
			HttpHeaders headers = new HttpHeaders();
			return ResponseEntity.ok().headers(headers).body(response);
		} catch (RestServiceException e) {
			e.printStackTrace();
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			String errorMessage = buildErrorMessage(e);
			if (errorMessage != null)
				throw new InternalServerErrorException(errorMessage);
			else
				throw new InternalServerErrorException(e);
		}
	}

	public CollectionResponse<PolicyCoverage> fetchPolicyCoverageData(RestServiceParam restParam, String companyCode,
			String policyNumber, String role, String href)
			throws RestServiceException, BusinessException, ClassNotFoundException, IOException {

		List<CollectionItem<PolicyCoverage>> items = new ArrayList<>();
		CollectionResponse<PolicyCoverage> response = null;
		PolicyCoverageSequenceResponse policyResp = policyService.getPolicyCoverageSequence(restParam, companyCode,
				policyNumber);
		List<PolicyCoverage> policyList = new ArrayList<>();
		policyList.addAll(policyResp.getPolicyCoverageList());
		if ((role == "CSR_ROLE")) {

		} else if (role == "PRODUCER_ROLE") {

		} else if (role == "POLICYADMIN_ROLE") {
			if (policyResp != null) {
				for (PolicyCoverage policyRec : policyList) {
					CollectionItem<PolicyCoverage> item = new CollectionItem<>();
					item.setSummary(policyRec);
					items.add(item);
				}
			}
			response = buildPolicyCoverageInfoCollectionWrapper(companyCode, policyNumber, role);
			response.set_count(Integer.valueOf(items.size()));
			Links<PolicyCoverage> links = response.get_links();
			links.setItem(items);
		}
		return response;
	}

	public CollectionResponse<PolicyCoverage> buildPolicyCoverageInfoCollectionWrapper(String companyCode,
			String policyNum, String role) {

		CollectionResponse<PolicyCoverage> response = new CollectionResponse<>();
		if (role.equals("PRODUCER_ROLE")) {

		} else if (role.equals("POLICYADMIN_ROLE")) {
			CollectionResponse.Links<PolicyCoverage> _links = new CollectionResponse.Links<>();
			response.set_links(_links);
			_links.setSelf(simplifyLink(
					linkTo(methodOn(PolicyControllerImpl.class).getPolicyCoverageSequence(companyCode, policyNum))
							.withRel(IanaLinkRelations.SELF_VALUE)));
		}
		return response;
	}
	
	@PostMapping(value = "/admin/submitPolicy", produces = { MediaTypes.HAL_JSON_VALUE }, consumes = {
			MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Submit Policy For PolicyAdmin")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Success", content = {
				@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = RestOutput.class)) }),
				@ApiResponse(responseCode = "400", description = "Bad Request", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "401", description = "Unauthorized", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "404", description = "Not Found", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "500", description = "Internal Server Error", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }) })
	public @ResponseBody ResponseEntity<RestOutput> submitPolicy(
			@Parameter(description = "PolicySubmit", required = true) @RequestBody(required = true) PolicySubmitInput policySubmitInput){
		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(PolicyControllerImpl.class).addPolicy(null))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			ResponseEntity<RestOutput> response = submitPolicyRecord(restParam,  policySubmitInput, href, policyadmin);
			return response;
		} catch (RestServiceException e) {
			e.printStackTrace();
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			String errorMessage = buildErrorMessage(e);
			if (errorMessage != null) {
				String[] arrStr = errorMessage.split(" ");
				if (arrStr[0].trim().equals("C126"))
					errorMessage = "Policy Already exist";

				throw new InternalServerErrorException(errorMessage);
			} else
				throw new InternalServerErrorException(e);
		}
	}
	
	private ResponseEntity<RestOutput> submitPolicyRecord(RestServiceParam restParam, 
			PolicySubmitInput policy, String href, String role)
			throws RestServiceException, BusinessException {
		
		String policyId = policyService.submitPolicy(restParam, policy);
		RestOutput response = new RestOutput();
		List<String> messages = new ArrayList<>();
		if (policyId != null) {
			messages.add("Policy (" + policyId + ") Submited successfully");
			response.set_messages(messages);
			if (role == "POLICYADMIN_ROLE") {
				response.add(linkTo(methodOn(PolicyControllerImpl.class).submitPolicy(null))
						.withRel(IanaLinkRelations.SELF_VALUE));
			}
			return new ResponseEntity<>(response, HttpStatus.CREATED);
		} else {
			messages.add("Fail To Submit Policy ");
			response.set_messages(messages);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
	}

	@GetMapping(value = "admin/policies/{defaultServProd}/servicingProducers", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch the Primary servicing Agent for a Policy")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Success", content = {
			@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = CollectionResponse.class)) }),
			@ApiResponse(responseCode = "400", description = "Bad Request", content = {
					@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
			@ApiResponse(responseCode = "401", description = "Unauthorized", content = {
					@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
			@ApiResponse(responseCode = "404", description = "Not Found", content = {
					@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
			@ApiResponse(responseCode = "500", description = "Internal Server Error", content = {
					@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }) })
	public @ResponseBody ResponseEntity<CollectionResponse<PolicyServicingProducer>> getPrimaryServicingAgent(
			@Parameter(description = "Company Code", required = true) @RequestHeader(value = "companyCode", required = true) String companyCode,
			@Parameter(description = "Policy Number", required = true) @RequestHeader(value = "policyNumber", required = true) String policyNumber,
			@Parameter(description = "ShowDefaultServicingProducer", required = true) @RequestHeader(value = "ShowDefaultServicingProducer", required = true) String defaultServProd)
	{
		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(PolicyControllerImpl.class).getPrimaryServicingAgent(null, policyNumber, defaultServProd))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			CollectionResponse<PolicyServicingProducer> response = fetchServicingProducerData(restParam, companyCode, policyNumber, defaultServProd, policyadmin, href);
			HttpHeaders headers = new HttpHeaders();
			return ResponseEntity.ok().headers(headers).body(response);
		} catch (RestServiceException e) {
			e.printStackTrace();
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			String errorMessage = buildErrorMessage(e);
			if (errorMessage != null)
				throw new InternalServerErrorException(errorMessage);
			else
				throw new InternalServerErrorException(e);
		}
		}
	public CollectionResponse<PolicyServicingProducer> fetchServicingProducerData(RestServiceParam restParam, String companyCode,
			String policyNumber, String defaultServProd, String role, String href)
			throws RestServiceException, BusinessException, ClassNotFoundException, IOException {
	
		List<CollectionItem<PolicyServicingProducer>> items = new ArrayList<>();
		CollectionResponse<PolicyServicingProducer> response = null;
		PolicyServicingProducerResponse policyServicingProducerResponse = policyService.getPolicyServicingProducer(restParam, companyCode, policyNumber, defaultServProd);
		List<PolicyServicingProducer> policyServicingProducerList = policyServicingProducerResponse.getPolicyServicingProducerList();

		if ((role == "CSR_ROLE")) {
			
		} else if (role == "PRODUCER_ROLE") {

		} else if (role == "POLICYADMIN_ROLE") {
			if (policyServicingProducerResponse != null) {
				for (PolicyServicingProducer policyServcicingProducer : policyServicingProducerList) {
					CollectionItem<PolicyServicingProducer> item = new CollectionItem<>();
					item.setSummary(policyServcicingProducer);
					items.add(item);
				}
			}
			response = buildServicingProducerInfoCollectionWrapper(companyCode, policyNumber, defaultServProd,role);
			response.set_count(Integer.valueOf(items.size()));
			Links<PolicyServicingProducer> links = response.get_links();
			links.setItem(items);
		}
		return response;
	}

	public CollectionResponse<PolicyServicingProducer> buildServicingProducerInfoCollectionWrapper(String companyCode, String policyNum, String defaultServProd,
			String role) {

		CollectionResponse<PolicyServicingProducer> response = new CollectionResponse<>();
		if (role.equals("PRODUCER_ROLE")) {

		} else if (role.equals("POLICYADMIN_ROLE")) {
			CollectionResponse.Links<PolicyServicingProducer> _links = new CollectionResponse.Links<>();
			response.set_links(_links);
			_links.setSelf(simplifyLink(linkTo(
					methodOn(PolicyControllerImpl.class).getPrimaryServicingAgent(companyCode, policyNum, defaultServProd))
							.withRel(IanaLinkRelations.SELF_VALUE)));
		}
		return response;
	}
	
	@GetMapping(value = "admin/policies/{displayHierarchy}/{printHierarchy}/servicingProducers", produces = {
			MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch complete Hierarchy for servicing agents in a policy")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Success", content = {
			@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = CollectionResponse.class)) }),
			@ApiResponse(responseCode = "400", description = "Bad Request", content = {
					@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
			@ApiResponse(responseCode = "401", description = "Unauthorized", content = {
					@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
			@ApiResponse(responseCode = "404", description = "Not Found", content = {
					@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
			@ApiResponse(responseCode = "500", description = "Internal Server Error", content = {
					@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }) })
	public @ResponseBody ResponseEntity<CollectionResponse<PolicyServicingProducerHierarchy>> getServicingAgentHierarchy(
			@Parameter(description = "Company Code", required = true) @RequestHeader(value = "companyCode", required = true) String companyCode,
			@Parameter(description = "Policy Number", required = true) @RequestHeader(value = "policyNumber", required = true) String policyNumber,	
			@Parameter(description = "ShowDefaultServicingProducer", required = true) @RequestHeader(value = "ShowDefaultServicingProducer", required = true) String defaultServProd,
			@Parameter(description = "showDisplayHierarchy", required = true) @RequestHeader(value = "showDisplayHierarchy", required = true) String displayHierarchy,
			@Parameter(description = "showPrintHierarchy", required = true) @RequestHeader(value = "showPrintHierarchy", required = true) String printHierarchy){
		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(PolicyControllerImpl.class).getServicingAgentHierarchy(null, policyNumber,
					defaultServProd, displayHierarchy, printHierarchy)).withRel(IanaLinkRelations.SELF_VALUE).getHref();
			CollectionResponse<PolicyServicingProducerHierarchy> response = fetchServicingProducerHierarchy(restParam,
					companyCode, policyNumber, defaultServProd, displayHierarchy, printHierarchy, policyadmin, href);
			HttpHeaders headers = new HttpHeaders();
			return ResponseEntity.ok().headers(headers).body(response);
		} catch (RestServiceException e) {
			e.printStackTrace();
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			String errorMessage = buildErrorMessage(e);
			if (errorMessage != null)
				throw new InternalServerErrorException(errorMessage);
			else
				throw new InternalServerErrorException(e);
		}
	}

	public CollectionResponse<PolicyServicingProducerHierarchy> fetchServicingProducerHierarchy(
			RestServiceParam restParam, String companyCode, String policyNumber, String defaultServProd,
			String displayHierarchy, String printHierarchy, String role, String href)
			throws RestServiceException, BusinessException, ClassNotFoundException, IOException {

		List<CollectionItem<PolicyServicingProducerHierarchy>> items = new ArrayList<>();
		CollectionResponse<PolicyServicingProducerHierarchy> response = null;
		PolicyServicingProducerResponse policyServicingProducerResponse = policyService.getServicingProducerHierarchy(
				restParam, companyCode, policyNumber, defaultServProd, displayHierarchy, printHierarchy);
		List<PolicyServicingProducerHierarchy> policyServicingProducerHierarchyList = policyServicingProducerResponse
				.getPolicyServicingProducerHierarchyList();

		if ((role == "CSR_ROLE")) {

		} else if (role == "PRODUCER_ROLE") {

		} else if (role == "POLICYADMIN_ROLE") {
			if (policyServicingProducerResponse != null) {
				for (PolicyServicingProducerHierarchy policyServicingProducerHierarchy : policyServicingProducerHierarchyList) {
					CollectionItem<PolicyServicingProducerHierarchy> item = new CollectionItem<>();
					item.setSummary(policyServicingProducerHierarchy);
					items.add(item);
				}
			}
			response = buildServicingProducerHierarchyCollectionWrapper(companyCode, policyNumber, defaultServProd,
					displayHierarchy, printHierarchy, role);
			response.set_count(Integer.valueOf(items.size()));
			Links<PolicyServicingProducerHierarchy> links = response.get_links();
			links.setItem(items);
		}
		return response;
	}

	public CollectionResponse<PolicyServicingProducerHierarchy> buildServicingProducerHierarchyCollectionWrapper(
			String companyCode, String policyNum, String defaultServProd, String displayHierarchy,
			String printHierarchy, String role) {

		CollectionResponse<PolicyServicingProducerHierarchy> response = new CollectionResponse<>();
		if (role.equals("PRODUCER_ROLE")) {

		} else if (role.equals("POLICYADMIN_ROLE")) {
			CollectionResponse.Links<PolicyServicingProducerHierarchy> _links = new CollectionResponse.Links<>();
			response.set_links(_links);
			_links.setSelf(simplifyLink(
					linkTo(methodOn(PolicyControllerImpl.class).getServicingAgentHierarchy(companyCode, policyNum,
							defaultServProd, displayHierarchy, printHierarchy)).withRel(IanaLinkRelations.SELF_VALUE)));
		}
		return response;
	}
}
