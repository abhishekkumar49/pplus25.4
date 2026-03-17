package com.csc.fsg.life.rest.pplus.controller;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import java.io.IOException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.IanaLinkRelations;
import org.springframework.hateoas.MediaTypes;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.rest.exception.ErrorDetails;
import com.csc.fsg.life.rest.exception.InternalServerErrorException;
import com.csc.fsg.life.rest.exception.RestServiceException;
import com.csc.fsg.life.rest.model.CollectionItem;
import com.csc.fsg.life.rest.model.CollectionResponse;
import com.csc.fsg.life.rest.model.CollectionResponse.Links;
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.csc.fsg.life.rest.pplus.id.ProducerId;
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
import com.csc.fsg.life.rest.pplus.response.DistributorLineResponse;
import com.csc.fsg.life.rest.pplus.response.ProducerAchievementResponse;
import com.csc.fsg.life.rest.pplus.response.ProducerDetailsResponse;
import com.csc.fsg.life.rest.pplus.response.ProducerGoalResponse;
import com.csc.fsg.life.rest.pplus.response.ProducerResponse;
import com.csc.fsg.life.rest.pplus.response.ProducerSummaryResponse;
import com.csc.fsg.life.rest.pplus.response.TemplateAgreementResponse;
import com.csc.fsg.life.rest.pplus.response.TemplateContractResponse;
import com.csc.fsg.life.rest.pplus.response.TemplateProducerResponse;
import com.csc.fsg.life.rest.pplus.response.TemplateResponse;
import com.csc.fsg.life.rest.pplus.service.ProducerRestService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;

/* Modifications: ENH1299, ENH1332, ENH1323, ENH1359 */

@RestController
@RequestMapping(value = "")
@Tag(name = "Producer")
public class ProducerControllerImpl extends PPlusBaseController implements ProducerController {

	@Autowired
	private ProducerRestService producerService = null;

	private final String csr = "CSR_ROLE";
	private final String producer = "PRODUCER_ROLE";
	private final String policyadmin = "POLICYADMIN_ROLE";
	
	@GetMapping(value = "/producer/{producerId}/summary", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch the producer summary for CSR")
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
	public @ResponseBody ResponseEntity<CollectionResponse<ProducerFinancialRecord>> getProducerSummaryForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId){

			try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerControllerImpl.class).getProducerSummaryForCSR(producerId))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			CollectionResponse<ProducerFinancialRecord> response = fetchProducerFinancialrecords(restParam, producerId,
					csr, href);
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

	@GetMapping(value = "/producers/{producerId}/summary", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch the producer summary")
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
	public @ResponseBody ResponseEntity<CollectionResponse<ProducerFinancialRecord>> getProducerSummary(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId){

		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerControllerImpl.class).getProducerSummary(producerId))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			CollectionResponse<ProducerFinancialRecord> response = fetchProducerFinancialrecords(restParam, producerId,
					producer, href);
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
	
	public CollectionResponse<ProducerFinancialRecord> fetchProducerFinancialrecords(RestServiceParam restParam, String producerId,
			String role, String href)
			throws RestServiceException, BusinessException, ClassNotFoundException, IOException {
		ProducerId decryptedProducerKey = new ProducerId(producerId);
		ProducerSummaryResponse res = producerService.getProducerSummary(restParam, decryptedProducerKey.getCompanyCode(),
				decryptedProducerKey.getProducerId());
		List<CollectionItem<ProducerFinancialRecord>> items = new ArrayList<>();
		List<ProducerFinancialRecord> financialRec = res.getProducerFinancialRecords();
		CollectionResponse<ProducerFinancialRecord> response = null;
		if (role == "CSR_ROLE") {
			if (financialRec != null) {
				for (ProducerFinancialRecord producerFinancialRecord : financialRec) {
					CollectionItem<ProducerFinancialRecord> item = new CollectionItem<>();
					item.setSummary(producerFinancialRecord);
					items.add(item);
				}
			}
			response = buildProducerSummaryctInfoCollectionWrapper(producerId, role);
			response.set_count(Integer.valueOf(items.size()));
			Links<ProducerFinancialRecord> links = response.get_links();
			links.setItem(items);
		} else if (role == "PRODUCER_ROLE") {
			if (financialRec != null) {
				for (ProducerFinancialRecord producerFinancialRecord : financialRec) {
					CollectionItem<ProducerFinancialRecord> item = new CollectionItem<>();
					item.setSummary(producerFinancialRecord);
					items.add(item);
				}
			}
			response = buildProducerSummaryctInfoCollectionWrapper(producerId, role);
			response.set_count(Integer.valueOf(items.size()));
			Links<ProducerFinancialRecord> links = response.get_links();
			links.setItem(items);
		}
		return response;
	}

	public CollectionResponse<ProducerFinancialRecord> buildProducerSummaryctInfoCollectionWrapper(String producerId,
			String role) {
		CollectionResponse<ProducerFinancialRecord> response = new CollectionResponse<>();
		CollectionResponse.Links<ProducerFinancialRecord> _links = new CollectionResponse.Links<>();
		response.set_links(_links);
		if (role == "PRODUCER_ROLE") {
			_links.setSelf(simplifyLink(linkTo(methodOn(ProducerControllerImpl.class).getProducerSummary(producerId))
					.withRel(IanaLinkRelations.SELF_VALUE)));
		} else if (role == "CSR_ROLE") {
			_links.setSelf(
					simplifyLink(linkTo(methodOn(ProducerControllerImpl.class).getProducerSummaryForCSR(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE)));
		}
		return response;
	}
	
	@GetMapping(value = "/producers", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch the producer list by Tax Id")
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
	public @ResponseBody ResponseEntity<CollectionResponse<ProducerDetailsRecord>> getProducersFromTaxId(
		@Parameter(description = "Tax Id", required = true) @RequestHeader(value = "taxId", required = true) String taxId){

		try {
			RestServiceParam restParam = init();
			ProducerDetailsResponse res = producerService.getProducersFromTaxId(restParam, taxId);
			
			List<CollectionItem<ProducerDetailsRecord>> items = new ArrayList<>();
			List<ProducerDetailsRecord> prodDetailRec = res.getProducerDetailsRecords();
			if (prodDetailRec != null) {
				for (ProducerDetailsRecord producerDetailsRecord : prodDetailRec) {
					CollectionItem<ProducerDetailsRecord> item = new CollectionItem<>();
					ProducerId producerId = new ProducerId(producerDetailsRecord.getCompanyCode(),
							producerDetailsRecord.getAgentId());
					producerDetailsRecord.add(linkTo(
							methodOn(ProducerControllerImpl.class).getProducerSummary(producerId.getEncryptedId()))
									.withRel("producers"));
					producerDetailsRecord.add(linkTo(methodOn(ProducerContactControllerImpl.class)
							.getProducerContacts(producerId.getEncryptedId())).withRel("contacts"));
					producerDetailsRecord.add(linkTo(methodOn(ProducerAddressControllerImpl.class)
							.getProducerAddresses(producerId.getEncryptedId())).withRel("addresses"));
					producerDetailsRecord.add(linkTo(
							methodOn(ProducerNoteControllerImpl.class).getProducerNotes(producerId.getEncryptedId()))
									.withRel("notes"));
					producerDetailsRecord.add(linkTo(methodOn(PendingPayControllerImpl.class)
							.getPendingPayData(producerId.getEncryptedId(), "", "", "", "", "", ""))
									.withRel("pendingPay"));
					producerDetailsRecord.add(linkTo(methodOn(PayOnDemandControllerImpl.class)
							.getPotentialCompensationByProducerId(producerId.getEncryptedId())).withRel("payOnDemand"));
					producerDetailsRecord.add(linkTo(
							methodOn(ProducerAuthorizationControllerImpl.class).getProducerLicenses(producerId.getEncryptedId()))
									.withRel("licenses"));
					producerDetailsRecord.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class)
							.getProducerAppointments(producerId.getEncryptedId()))
									.withRel("appointments"));
					producerDetailsRecord.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class)
							.getProducerCountyData(producerId.getEncryptedId()))
									.withRel("county"));
					producerDetailsRecord.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class)
							.getProducerFinraData(producerId.getEncryptedId()))
									.withRel("finra"));
					producerDetailsRecord.add(linkTo(methodOn(ProducerControllerImpl.class)
							.getProducerDetails(producerId.getEncryptedId()))
									.withRel("producer"));
					producerDetailsRecord.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class)
							.getProducerCETrainingData(producerId.getEncryptedId()))
									.withRel("ceTraining"));
					producerDetailsRecord.add(linkTo(methodOn(ProducerAdjustmentsControllerImpl.class)
							.getProducerBalanceAdjDataFromPendingEvents(producerId.getEncryptedId()))
									.withRel("prodBalAdjustment"));
					producerDetailsRecord.add(linkTo(methodOn(ProducerAdjustmentsControllerImpl.class)
							.getProducerPreCalcAdjDataFromPendingEvents(producerId.getEncryptedId()))
									.withRel("prodPreCalcAdjustment"));
					producerDetailsRecord.add(linkTo(methodOn(ProducerControllerImpl.class)
							.getProducerGoals(producerId.getEncryptedId()))
									.withRel("goal"));
					producerDetailsRecord.add(linkTo(methodOn(ProducerDemographicsControllerImpl.class)
							.getProducerAlternateNames(producerId.getEncryptedId()))
									.withRel("producerAltNames"));
					item.setSummary(producerDetailsRecord);
					items.add(item);
				}
			}
			CollectionResponse<ProducerDetailsRecord> response = buildProducerDetailsCollectionWrapper(taxId);
			response.set_count(Integer.valueOf(items.size()));
			Links<ProducerDetailsRecord> links = response.get_links();
			links.setItem(items);
			return new ResponseEntity<>(response, HttpStatus.OK);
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
	
	public CollectionResponse<ProducerDetailsRecord> buildProducerDetailsCollectionWrapper(String taxId) {
		CollectionResponse<ProducerDetailsRecord> response = new CollectionResponse<>();
		Links<ProducerDetailsRecord> _links = new CollectionResponse.Links<>();
		response.set_links(_links);
		_links.setSelf(simplifyLink(linkTo(methodOn(ProducerControllerImpl.class).getProducersFromTaxId(taxId))
						.withRel(IanaLinkRelations.SELF_VALUE)));
		return response;
	}
	
	@PostMapping(value = "admin/producer/validation", produces = { MediaTypes.HAL_JSON_VALUE }, consumes = {
			MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Validate Agent for Policy Admin")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Success", content = {
				@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = AgentValidationResource.class)) }),
				@ApiResponse(responseCode = "400", description = "Bad Request", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "401", description = "Unauthorized", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "404", description = "Not Found", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "500", description = "Internal Server Error", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }) })
	public @ResponseBody ResponseEntity<AgentValidationResource> agentValidation(
			@RequestBody AgentValidationInputData inputData) {
		AgentValidationResource response = new AgentValidationResource();
		try {
			RestServiceParam restParam = init();
			response = producerService.validateAgent(restParam, inputData);
			if (response != null) {
				response.add(linkTo(methodOn(ProducerControllerImpl.class).agentValidation(null))
						.withRel(IanaLinkRelations.SELF_VALUE));
				return new ResponseEntity<>(response, HttpStatus.OK);
			} else
				return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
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
	
	@GetMapping(value = "/producer/verification", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Verify The Producer")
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
	public @ResponseBody ResponseEntity<RestOutput> producerVerification(
			@Parameter(description = "Company Code", required = true) @RequestHeader(value = "companyCode", required = true) String companyCode,
			@Parameter(description = "Producer Id", required = true) @RequestHeader(value = "producerId", required = true) String producerId,
			@Parameter(description = "Tax Id", required = true) @RequestHeader(value = "taxId", required = true) String taxId){
		
		try {
			RestServiceParam restParam = init();
			producerService.verifyProducer(restParam, companyCode, producerId, taxId);
			RestOutput response = new RestOutput();
			
			
			ProducerId prodId = new ProducerId(companyCode.toUpperCase().trim(), producerId.trim().toUpperCase());

			// Self Link
			response.add(
					linkTo(methodOn(ProducerControllerImpl.class).producerVerification(companyCode, producerId, taxId))
							.withRel(IanaLinkRelations.SELF_VALUE));
			// Others Links
			response.add(linkTo(methodOn(ProducerControllerImpl.class).getProducerSummaryForCSR(prodId.getEncryptedId()))
					.withRel("producersummary"));
			response.add(
					linkTo(methodOn(ProducerContactControllerImpl.class).getProducerContactsForCSR(prodId.getEncryptedId()))
							.withRel("contacts"));
			response.add(
					linkTo(methodOn(ProducerAddressControllerImpl.class).getProducerAddressesForCSR(prodId.getEncryptedId()))
							.withRel("addresses"));
			response.add(linkTo(methodOn(ProducerNoteControllerImpl.class).getProducerNotesForCSR(prodId.getEncryptedId()))
					.withRel("notes"));
			response.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class).getProducerLicensesForCSR(prodId.getEncryptedId()))
							.withRel("licenses"));
			response.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class).getProducerAppointmentsForCSR(prodId.getEncryptedId()))
					.withRel("appointmens"));
			response.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class).getProducerCountyDataForCSR(prodId.getEncryptedId()))
					.withRel("county"));

			return new ResponseEntity<>(response, HttpStatus.OK);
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
	
	@GetMapping(value = "/producers/{producerId}", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch the Producer details of a Producer")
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
	public @ResponseBody ResponseEntity<CollectionResponse<Producer>> getProducerDetails(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId){

		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerControllerImpl.class).getProducerDetails(producerId))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			CollectionResponse<Producer> response = fetchProducers(restParam, producerId, href, producer);

			HttpHeaders headers = new HttpHeaders();
			return ResponseEntity.ok().headers(headers).body(response);

		} catch (RestServiceException e) {
			e.printStackTrace();
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			String errorMessage = buildErrorMessage(e);
			if (errorMessage != null) {
				throw new InternalServerErrorException(errorMessage);
			} else
				throw new InternalServerErrorException(e);
		}
	}
	
	private CollectionResponse<Producer> fetchProducers(RestServiceParam restParam, String producerId,
			String href, String role) throws BusinessException, ClassNotFoundException, IOException {
		ProducerResponse producerResponse = null;
		ProducerId decrypt = new ProducerId(producerId);
		String decryptCompanyCode = decrypt.getCompanyCode();
		String decryptProducerId = DAOUtils.getJustifiedString(decrypt.getProducerId(), 10);
		List<CollectionItem<Producer>> items = new ArrayList<>();
		CollectionResponse<Producer> response = null;

		if (role.equals("PRODUCER_ROLE")) {
			producerResponse = producerService.getProducerDetails(restParam, decryptCompanyCode,
					decryptProducerId);
			List<Producer> producerList = new ArrayList<>();
			Producer producer = producerResponse.getProducerData();
			producerList.add(producer);
			for (Producer producerRecord : producerList) {
				CollectionItem<Producer> item = new CollectionItem<>();
				item.setSummary(producerRecord);
				items.add(item);
			}
			response = buildProducerCollectionWrapper(producerId, role);
			response.set_count(Integer.valueOf(items.size()));
			Links<Producer> links = response.get_links();
			links.setItem(items);
		} else if (role.equals("CSR_ROLE")) {
			producerResponse = producerService.getProducerDetails(restParam, decryptCompanyCode,
					decryptProducerId);
			List<Producer> producerList = new ArrayList<>();
			Producer producer = producerResponse.getProducerData();
			producerList.add(producer);
			for (Producer producerRecord : producerList) {
				CollectionItem<Producer> item = new CollectionItem<>();
				item.setSummary(producerRecord);
				items.add(item);
			}
			response = buildProducerCollectionWrapper(producerId, role);
			response.set_count(Integer.valueOf(items.size()));
			Links<Producer> links = response.get_links();
			links.setItem(items);
		}
		return response;
	}

	public CollectionResponse<Producer> buildProducerCollectionWrapper(String producerId, String role) {

		CollectionResponse<Producer> response = new CollectionResponse<>();
		if (role.equals("PRODUCER_ROLE")) {
			CollectionResponse.Links<Producer> _links = new CollectionResponse.Links<>();
			response.set_links(_links);
			_links.setSelf(simplifyLink(linkTo(methodOn(ProducerControllerImpl.class).getProducerDetails(producerId))
					.withRel(IanaLinkRelations.SELF_VALUE)));
		} else if (role.equals("CSR_ROLE")) {
			CollectionResponse.Links<Producer> _links = new CollectionResponse.Links<>();
			response.set_links(_links);
			_links.setSelf(simplifyLink(linkTo(methodOn(ProducerControllerImpl.class).getProducerDetails(producerId))
					.withRel(IanaLinkRelations.SELF_VALUE)));
		}

		return response;
	}
	
	@PostMapping(value = "/producers/producer", produces = { MediaTypes.HAL_JSON_VALUE }, consumes = {
			MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Add Producer ")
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
	public @ResponseBody ResponseEntity<RestOutput> addProducer(
			@Parameter(description = "ProducerAdd", required = true) @RequestBody(required = true) ProducerAddInput producerAddInput){

			try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerControllerImpl.class).addProducer( null))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			ResponseEntity<RestOutput> response = addProducer(restParam,  producerAddInput, href, producer);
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
					errorMessage = "Producer Already exist";

				throw new InternalServerErrorException(errorMessage);
			} else
				throw new InternalServerErrorException(e);
		}
	}
	
	private ResponseEntity<RestOutput> addProducer(RestServiceParam restParam, 
			ProducerAddInput producer, String href, String role)
			throws RestServiceException, BusinessException {
		
		String producerId = producerService.addProducer(restParam, producer);
		RestOutput response = new RestOutput();
		List<String> messages = new ArrayList<>();
		if (producerId != null) {
			messages.add("Producer (" + producerId + ") Added successfully");
			response.set_messages(messages);
			if (role == "PRODUCER_ROLE") {
				response.add(linkTo(methodOn(ProducerControllerImpl.class).addProducer(null))
						.withRel(IanaLinkRelations.SELF_VALUE));
			}
			return new ResponseEntity<>(response, HttpStatus.CREATED);
		} else {
			messages.add("Fail To Add Producer ");
			response.set_messages(messages);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
	}
	
	@GetMapping(value = "/producers/masterproducer", produces = { MediaTypes.HAL_JSON_VALUE })
@Operation(summary = "Fetch the Master Producer data by TaxId")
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
	public @ResponseBody ResponseEntity<CollectionResponse<MasterProducer>> getMasterProducerData(
			@Parameter(description = "Company Code", required = true) @RequestHeader(value = "companyCode", required = true) String companyCode,
			@Parameter(description = "Tax Id", required = true) @RequestHeader(value = "taxId", required = true) String taxId){
		
			try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerControllerImpl.class).getMasterProducerData(companyCode, taxId))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			CollectionResponse<MasterProducer> response = fetchMasterProducerDataByMasterAgentId(restParam, companyCode,
					taxId, href);

			HttpHeaders headers = new HttpHeaders();
			return ResponseEntity.ok().headers(headers).body(response);

		} catch (RestServiceException e) {
			e.printStackTrace();
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			String errorMessage = buildErrorMessage(e);
			if (errorMessage != null) {
				throw new InternalServerErrorException(errorMessage);
			} else
				throw new InternalServerErrorException(e);
		}
	}

	private CollectionResponse<MasterProducer> fetchMasterProducerDataByMasterAgentId(RestServiceParam restParam,
			String companyCode, String taxId, String href)
			throws BusinessException, ClassNotFoundException, IOException {
		ProducerResponse producerResponse = null;

		List<CollectionItem<MasterProducer>> items = new ArrayList<>();
		CollectionResponse<MasterProducer> response = null;

		producerResponse = producerService.getMasterProducerDataByMasterAgentId(restParam, companyCode, taxId);
		List<MasterProducer> masterProducerList = new ArrayList<>();
		masterProducerList.add(producerResponse.getMasterProducer());
		for (MasterProducer producerRecord : masterProducerList) {
			CollectionItem<MasterProducer> item = new CollectionItem<>();
			item.setSummary(producerRecord);
			items.add(item);
		}
		response = buildTaxIdCollectionWrapper(companyCode, taxId);
		response.set_count(Integer.valueOf(items.size()));
		Links<MasterProducer> links = response.get_links();
		links.setItem(items);
		return response;
	}

	public CollectionResponse<MasterProducer> buildTaxIdCollectionWrapper(String companyCode, String taxId) {

		CollectionResponse<MasterProducer> response = new CollectionResponse<>();
		CollectionResponse.Links<MasterProducer> _links = new CollectionResponse.Links<>();
		response.set_links(_links);
		_links.setSelf(
				simplifyLink(linkTo(methodOn(ProducerControllerImpl.class).getMasterProducerData(companyCode, taxId))
						.withRel(IanaLinkRelations.SELF_VALUE)));

		return response;
	}
	
	@GetMapping(value = "/producers/templates", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch the Template details")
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
	public @ResponseBody ResponseEntity<CollectionResponse<Template>> getProducerTemplates(
			@Parameter(description = "Company Code", required = true) @RequestHeader(value = "companyCode", required = true) String companyCode){

			try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerControllerImpl.class).getProducerTemplates(companyCode))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			CollectionResponse<Template> response = fetchTemplates(restParam, companyCode, href);

			HttpHeaders headers = new HttpHeaders();
			return ResponseEntity.ok().headers(headers).body(response);

		} catch (RestServiceException e) {
			e.printStackTrace();
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			String errorMessage = buildErrorMessage(e);
			if (errorMessage != null) {
				throw new InternalServerErrorException(errorMessage);
			} else
				throw new InternalServerErrorException(e);
		}
	}

	private CollectionResponse<Template> fetchTemplates(RestServiceParam restParam, String companyCode, String href)
			throws BusinessException, ClassNotFoundException, IOException {
		TemplateResponse templateResponse = null;
		List<CollectionItem<Template>> items = new ArrayList<>();
		CollectionResponse<Template> response = null;
		templateResponse = producerService.getTemplatesByCompanyCode(restParam, companyCode);
		List<Template> template = new ArrayList<>();
		template.addAll(templateResponse.getTemplateList());
		for (Template templateRecord : template) {
			CollectionItem<Template> item = new CollectionItem<>();
			item.setSummary(templateRecord);
			items.add(item);
		}
		response = buildTemplateCollectionWrapper(companyCode);
		response.set_count(Integer.valueOf(items.size()));
		Links<Template> links = response.get_links();
		links.setItem(items);
		return response;
	}

	public CollectionResponse<Template> buildTemplateCollectionWrapper(String companyCode) {

		CollectionResponse<Template> response = new CollectionResponse<>();

		CollectionResponse.Links<Template> _links = new CollectionResponse.Links<>();
		response.set_links(_links);
		_links.setSelf(simplifyLink(linkTo(methodOn(ProducerControllerImpl.class).getProducerTemplates(companyCode))
				.withRel(IanaLinkRelations.SELF_VALUE)));

		return response;
	}

	@GetMapping(value = "/producers/producer-template-contracts", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch the Producer Template Contracts")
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
	public @ResponseBody ResponseEntity<CollectionResponse<TemplateContract>> getProducerTemplateContracts(
			@Parameter(description = "Company Code", required = true) @RequestHeader(value = "companyCode", required = true) String companyCode,
			@Parameter(description = "Template Id", required = true) @RequestHeader(value = "templateId", required = true) String templateId){
		try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerControllerImpl.class).getProducerTemplateContracts(companyCode, templateId))
							.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			CollectionResponse<TemplateContract> response = fetchContractsData(restParam, companyCode, templateId,
					href);

			HttpHeaders headers = new HttpHeaders();
			return ResponseEntity.ok().headers(headers).body(response);

		} catch (RestServiceException e) {
			e.printStackTrace();
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			String errorMessage = buildErrorMessage(e);
			if (errorMessage != null) {
				throw new InternalServerErrorException(errorMessage);
			} else
				throw new InternalServerErrorException(e);
		}
	}

	private CollectionResponse<TemplateContract> fetchContractsData(RestServiceParam restParam, String companyCode,
			String templateId, String href) throws BusinessException, ClassNotFoundException, IOException {
		TemplateContractResponse templateResponse = null;
		List<CollectionItem<TemplateContract>> items = new ArrayList<>();
		CollectionResponse<TemplateContract> response = null;
		templateResponse = producerService.getTemplateContractsByCompanyCodeAgentId(restParam, companyCode,
				templateId);
		List<TemplateContract> template = new ArrayList<>();
		template.addAll(templateResponse.getTemplateList());
		for (TemplateContract templateRecord : template) {
			CollectionItem<TemplateContract> item = new CollectionItem<>();
			item.setSummary(templateRecord);
			items.add(item);
		}
		response = buildTemplateContractsCollectionWrapper(companyCode, templateId);
		response.set_count(Integer.valueOf(items.size()));
		Links<TemplateContract> links = response.get_links();
		links.setItem(items);
		return response;
	}

	public CollectionResponse<TemplateContract> buildTemplateContractsCollectionWrapper(String companyCode,
			String templateId) {
		CollectionResponse<TemplateContract> response = new CollectionResponse<>();
		CollectionResponse.Links<TemplateContract> _links = new CollectionResponse.Links<>();
		response.set_links(_links);
		_links.setSelf(simplifyLink(
				linkTo(methodOn(ProducerControllerImpl.class).getProducerTemplateContracts(companyCode, templateId))
						.withRel(IanaLinkRelations.SELF_VALUE)));

		return response;
	}

	@GetMapping(value = "/producers/producer-template-agreements", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch the Producer Template Agreements")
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
	public @ResponseBody ResponseEntity<CollectionResponse<TemplateAgreement>> getProducerTemplateAgreements(
			@Parameter(description = "Company Code", required = true) @RequestHeader(value = "companyCode", required = true) String companyCode,
			@Parameter(description = "Template Id", required = true) @RequestHeader(value = "templateId", required = true) String templateId,
			@Parameter(description = "Contract", required = true) @RequestHeader(value = "contract", required = true) String contractId){
			try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerControllerImpl.class).getProducerTemplateAgreements(companyCode,
					templateId, contractId)).withRel(IanaLinkRelations.SELF_VALUE).getHref();
			CollectionResponse<TemplateAgreement> response = fetchAgreementsData(restParam, companyCode, templateId,
					contractId, href);

			HttpHeaders headers = new HttpHeaders();
			return ResponseEntity.ok().headers(headers).body(response);

		} catch (RestServiceException e) {
			e.printStackTrace();
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			String errorMessage = buildErrorMessage(e);
			if (errorMessage != null) {
				throw new InternalServerErrorException(errorMessage);
			} else
				throw new InternalServerErrorException(e);
		}
	}

	private CollectionResponse<TemplateAgreement> fetchAgreementsData(RestServiceParam restParam, String companyCode,
			String templateId, String contractId, String href)
			throws BusinessException, ClassNotFoundException, IOException {
		TemplateAgreementResponse templateResponse = null;
		List<CollectionItem<TemplateAgreement>> items = new ArrayList<>();
		CollectionResponse<TemplateAgreement> response = null;
		templateResponse = producerService.getTemplateAgreementsByCompanyCodeAgentId(restParam, companyCode,
				templateId, contractId);
		List<TemplateAgreement> template = new ArrayList<>();
		template.addAll(templateResponse.getTemplateAgreementList());
		for (TemplateAgreement templateRecord : template) {
			CollectionItem<TemplateAgreement> item = new CollectionItem<>();
			item.setSummary(templateRecord);
			items.add(item);
		}

		response = buildTemplateAgreementsCollectionWrapper(companyCode, templateId, contractId);
		response.set_count(Integer.valueOf(items.size()));
		Links<TemplateAgreement> links = response.get_links();
		links.setItem(items);
		return response;
	}

	public CollectionResponse<TemplateAgreement> buildTemplateAgreementsCollectionWrapper(String companyCode,
			String templateId, String contractId) {
		CollectionResponse<TemplateAgreement> response = new CollectionResponse<>();
		CollectionResponse.Links<TemplateAgreement> _links = new CollectionResponse.Links<>();
		response.set_links(_links);
		_links.setSelf(
				simplifyLink(linkTo(methodOn(ProducerControllerImpl.class).getProducerTemplateAgreements(companyCode,
						templateId, contractId)).withRel(IanaLinkRelations.SELF_VALUE)));

		return response;
	}

	@GetMapping(value = "/producers/producer-template", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch the Producer Template Data")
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
	public @ResponseBody ResponseEntity<CollectionResponse<TemplateProducer>> getProducerTemplateData(
			@Parameter(description = "Company Code", required = true) @RequestHeader(value = "companyCode", required = true) String companyCode,
			@Parameter(description = "Template Id", required = true) @RequestHeader(value = "templateId", required = true) String templateId){
		try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerControllerImpl.class).getProducerTemplateData(companyCode, templateId))
							.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			CollectionResponse<TemplateProducer> response = fetchTemplateProducerData(restParam, companyCode,
					templateId, href);

			HttpHeaders headers = new HttpHeaders();
			return ResponseEntity.ok().headers(headers).body(response);

		} catch (RestServiceException e) {
			e.printStackTrace();
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			String errorMessage = buildErrorMessage(e);
			if (errorMessage != null) {
				throw new InternalServerErrorException(errorMessage);
			} else
				throw new InternalServerErrorException(e);
		}
	}

	private CollectionResponse<TemplateProducer> fetchTemplateProducerData(RestServiceParam restParam,
			String companyCode, String templateId, String href)
			throws BusinessException, ClassNotFoundException, IOException {
		TemplateProducerResponse templateResponse = null;
		List<CollectionItem<TemplateProducer>> items = new ArrayList<>();
		CollectionResponse<TemplateProducer> response = null;
		templateResponse = producerService.getTemplateProducerDataByCompanyCodeAgentId(restParam, companyCode,
				templateId);
		List<TemplateProducer> template = new ArrayList<>();
		template.addAll(templateResponse.getTemplateProducerList());
		for (TemplateProducer templateRecord : template) {
			CollectionItem<TemplateProducer> item = new CollectionItem<>();
			item.setSummary(templateRecord);
			items.add(item);
		}
		response = buildTemplateProducerCollectionWrapper(companyCode, templateId);
		response.set_count(Integer.valueOf(items.size()));
		Links<TemplateProducer> links = response.get_links();
		links.setItem(items);
		return response;
	}

	public CollectionResponse<TemplateProducer> buildTemplateProducerCollectionWrapper(String companyCode,
			String templateId) {
		CollectionResponse<TemplateProducer> response = new CollectionResponse<>();
		CollectionResponse.Links<TemplateProducer> _links = new CollectionResponse.Links<>();
		response.set_links(_links);
		_links.setSelf(simplifyLink(
				linkTo(methodOn(ProducerControllerImpl.class).getProducerTemplateData(companyCode, templateId))
						.withRel(IanaLinkRelations.SELF_VALUE)));

		return response;
	}

	
	@PatchMapping(value = "/producers/{producerId}", produces = { MediaTypes.HAL_JSON_VALUE }, consumes = {
			MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Update the details of a Producer")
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
	public ResponseEntity<RestOutput> updateProducer(String producerId, ProducerUpdateInput producerUpdateInput) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerControllerImpl.class).updateProducer(producerId, null))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			return updateProducerDetails(restParam, producerUpdateInput, producerId, href, producer);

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
		
	private ResponseEntity<RestOutput> updateProducerDetails(RestServiceParam restParam, ProducerUpdateInput producerUpdateInput,
			String producerId, String href, String role)
			throws RestServiceException, BusinessException, ParseException {
		ProducerId decryptedProducerKey = new ProducerId(producerId);
		String decryptedCompanyCode = decryptedProducerKey.getCompanyCode();
		String decryptedProducerId = DAOUtils.getJustifiedString(decryptedProducerKey.getProducerId(), 10);
		boolean status = producerService.updateProducerData(restParam, producerUpdateInput,
				decryptedCompanyCode, decryptedProducerId);
		RestOutput response = new RestOutput();
		List<String> messages = new ArrayList<>();
		if (status) {
			messages.add("Producer Updated successfully");
			response.set_messages(messages);
			if (role == "CSR_ROLE") {
				response.add(linkTo(methodOn(ProducerControllerImpl.class)
						.updateProducer(producerId, producerUpdateInput)).withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(
						methodOn(ProducerControllerImpl.class).getProducerSummaryForCSR(producerId))
								.withRel("get"));
			} else if (role == "PRODUCER_ROLE") {
				response.add(linkTo(methodOn(ProducerControllerImpl.class)
						.updateProducer(producerId, producerUpdateInput)).withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(
						methodOn(ProducerControllerImpl.class).getProducerSummary(producerId))
								.withRel("get"));
			}
			return new ResponseEntity<>(response, HttpStatus.CREATED);
		} else {
			messages.add("Fail To Update Producer Details");
			response.set_messages(messages);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
	}
	
	@DeleteMapping(value = "/producers/{producerId}", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Delete Producer Details")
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
	public ResponseEntity<RestOutput> deleteProducer(
			@Parameter(description = "Producer Id", required = true) @RequestHeader(value = "producerId", required = true) String producerId){

		try {
			RestServiceParam restParam = init();

			return deleteProducerRecord(restParam, producerId, producer);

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

	private ResponseEntity<RestOutput> deleteProducerRecord(RestServiceParam restParam, String producerId, String role)
			throws RestServiceException, BusinessException, ParseException {

		ProducerId decryptedKey = new ProducerId(producerId);
		String decryptedCompanyCode = decryptedKey.getCompanyCode();
		String decryptedProducerId = DAOUtils.getJustifiedString(decryptedKey.getProducerId(), 10);
		restParam.getUserContext().setCompanyCode(decryptedCompanyCode.toUpperCase());
		boolean status = producerService.deleteProducerFromApr(restParam, decryptedCompanyCode, decryptedProducerId);

		RestOutput response = new RestOutput();
		List<String> messages = new ArrayList<>();

		if (status) {
			messages.add("Transaction Processed successfully");
			response.set_messages(messages);
			if (role == "PRODUCER_ROLE") {
				response.add(linkTo(methodOn(ProducerControllerImpl.class).deleteProducer(producerId))
						.withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(methodOn(ProducerControllerImpl.class).updateProducer(producerId, null))
						.withRel("update"));
				response.add(
						linkTo(methodOn(ProducerControllerImpl.class).getProducerDetails(producerId)).withRel("get"));

			} else if (role == "CSR_ROLE") {
				response.add(linkTo(methodOn(ProducerControllerImpl.class).deleteProducer(producerId))
						.withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(methodOn(ProducerControllerImpl.class).updateProducer(producerId, null))
						.withRel("update"));
				response.add(
						linkTo(methodOn(ProducerControllerImpl.class).getProducerDetails(producerId)).withRel("get"));
			}

			return new ResponseEntity<>(response, HttpStatus.OK);
		} else {
			messages.add("Fail To Delete Producer Record");
			response.set_messages(messages);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
	}
	
	@GetMapping(value = "/admin/producers", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch the producer list by Tax Id for Policy Admin")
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
	public @ResponseBody ResponseEntity<CollectionResponse<ProducerDetailsRecord>> getProducersFromTaxIdForAdmin(
			@Parameter(description = "Tax Id", required = true) @RequestHeader(value = "producerId", required = true) String taxId){

		try {
			RestServiceParam restParam = init();
			ProducerDetailsResponse res = producerService.getProducersFromTaxId(restParam, taxId);

			List<CollectionItem<ProducerDetailsRecord>> items = new ArrayList<>();
			List<ProducerDetailsRecord> prodDetailRec = res.getProducerDetailsRecords();
			if (prodDetailRec != null) {
				for (ProducerDetailsRecord producerDetailsRecord : prodDetailRec) {
					CollectionItem<ProducerDetailsRecord> item = new CollectionItem<>();
					ProducerId producerId = new ProducerId(producerDetailsRecord.getCompanyCode(),
							producerDetailsRecord.getAgentId());
					producerDetailsRecord.add(linkTo(
							methodOn(ProducerControllerImpl.class).getProducerSummary(producerId.getEncryptedId()))
									.withRel("producers"));
					producerDetailsRecord.add(linkTo(methodOn(ProducerContactControllerImpl.class)
							.getProducerContacts(producerId.getEncryptedId())).withRel("contacts"));
					producerDetailsRecord.add(linkTo(methodOn(ProducerAddressControllerImpl.class)
							.getProducerAddresses(producerId.getEncryptedId())).withRel("addresses"));
					producerDetailsRecord.add(linkTo(
							methodOn(ProducerNoteControllerImpl.class).getProducerNotes(producerId.getEncryptedId()))
									.withRel("notes"));
					producerDetailsRecord.add(linkTo(methodOn(PendingPayControllerImpl.class)
							.getPendingPayData(producerId.getEncryptedId(), "", "", "", "", "", ""))
									.withRel("pendingPay"));
					producerDetailsRecord.add(linkTo(methodOn(PayOnDemandControllerImpl.class)
							.getPotentialCompensationByProducerId(producerId.getEncryptedId())).withRel("payOnDemand"));
					producerDetailsRecord.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class)
							.getProducerLicenses(producerId.getEncryptedId())).withRel("licenses"));
					producerDetailsRecord.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class)
							.getProducerAppointments(producerId.getEncryptedId())).withRel("appointments"));
					producerDetailsRecord.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class)
							.getProducerCountyData(producerId.getEncryptedId())).withRel("county"));
					producerDetailsRecord.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class)
							.getProducerFinraData(producerId.getEncryptedId())).withRel("finra"));
					producerDetailsRecord.add(linkTo(
							methodOn(ProducerControllerImpl.class).getProducerDetails(producerId.getEncryptedId()))
									.withRel("producer"));
					producerDetailsRecord.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class)
							.getProducerCETrainingData(producerId.getEncryptedId())).withRel("ceTraining"));
					producerDetailsRecord.add(linkTo(methodOn(ProducerAdjustmentsControllerImpl.class)
							.getProducerBalanceAdjDataFromPendingEvents(producerId.getEncryptedId()))
									.withRel("prodBalAdjustment"));
					producerDetailsRecord.add(linkTo(methodOn(ProducerAdjustmentsControllerImpl.class)
							.getProducerPreCalcAdjDataFromPendingEvents(producerId.getEncryptedId()))
									.withRel("prodPreCalcAdjustment"));
					item.setSummary(producerDetailsRecord);
					items.add(item);
				}
			}
			CollectionResponse<ProducerDetailsRecord> response = buildProducerDetailsCollectionWrapperForAdmin(taxId);
			response.set_count(Integer.valueOf(items.size()));
			Links<ProducerDetailsRecord> links = response.get_links();
			links.setItem(items);
			return new ResponseEntity<>(response, HttpStatus.OK);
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
	
	public CollectionResponse<ProducerDetailsRecord> buildProducerDetailsCollectionWrapperForAdmin(String taxId) {
		CollectionResponse<ProducerDetailsRecord> response = new CollectionResponse<>();
		Links<ProducerDetailsRecord> _links = new CollectionResponse.Links<>();
		response.set_links(_links);
		_links.setSelf(simplifyLink(linkTo(methodOn(ProducerControllerImpl.class).getProducersFromTaxIdForAdmin(taxId))
				.withRel(IanaLinkRelations.SELF_VALUE)));
		return response;
	}

	@DeleteMapping(value = "/producers/{producerId}/goal", produces = { MediaTypes.HAL_JSON_VALUE }, consumes = {
			MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Delete Producer Goal")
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
	public ResponseEntity<RestOutput> deleteGoal(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,
			@RequestBody GoalDeleteInput goalDeleteInput) {
		try {
			RestServiceParam restParam = init();
			return deleteGoalRecord(restParam, producerId, goalDeleteInput, producer);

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
	
	private ResponseEntity<RestOutput> deleteGoalRecord(RestServiceParam restParam, String producerId,
			GoalDeleteInput goalDeleteInput, String role)
			throws ServiceManagerException, BusinessException, ParseException {

		ProducerId decryptedKey = new ProducerId(producerId);
		String decryptedCompanyCode = decryptedKey.getCompanyCode();
		String decryptedProducerId = DAOUtils.getJustifiedString(decryptedKey.getProducerId(), 10);
		boolean status = producerService.deleteGoalRecord(restParam, goalDeleteInput, decryptedProducerId,
				decryptedCompanyCode);

		RestOutput response = new RestOutput();
		List<String> messages = new ArrayList<>();

		if (status) {
			messages.add("Transaction Processed successfully");
			response.set_messages(messages);
			if (role == "PRODUCER_ROLE") {
				response.add(
						linkTo(methodOn(ProducerControllerImpl.class).deleteGoal(producerId, new GoalDeleteInput()))
								.withRel(IanaLinkRelations.SELF_VALUE));
				response.add(
						linkTo(methodOn(ProducerControllerImpl.class).addGoalRecordForProducerPersona(producerId, new ProducerGoalInput()))
								.withRel("add"));

			} else if (role == "CSR_ROLE") {
				response.add(
						linkTo(methodOn(ProducerControllerImpl.class).deleteGoalForCSRPersona(producerId, new GoalDeleteInput()))
								.withRel(IanaLinkRelations.SELF_VALUE));
				response.add(
						linkTo(methodOn(ProducerControllerImpl.class).addGoalRecordForCSRPersona(producerId, new ProducerGoalInput()))
								.withRel("add"));

			}

			return new ResponseEntity<>(response, HttpStatus.OK);
		} else {
			messages.add("Fail To Delete Producer Goal");
			response.set_messages(messages);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
	}
	
	@PostMapping(value = "/producers/{producerId}/goal", produces = { MediaTypes.HAL_JSON_VALUE }, consumes = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Add the producer goal details")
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
	public ResponseEntity<RestOutput> addGoalRecordForProducerPersona(String producerId,
			ProducerGoalInput producerGoalInput) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerControllerImpl.class).addGoalRecordForProducerPersona(producerId, null))
							.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			return addGoal(restParam, producerId, producerGoalInput, href, producer);
		} catch (RestServiceException e) {
			e.printStackTrace();
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			String errorMessage = buildErrorMessage(e);
			if (errorMessage != null) {
				String[] arrStr = errorMessage.split(" ");
				if (arrStr[0].trim().equals("E614"))
					errorMessage = "Record Already exist";

				throw new InternalServerErrorException(errorMessage);
			} else
				throw new InternalServerErrorException(e);
		}
	}
	
	private ResponseEntity<RestOutput> addGoal(RestServiceParam restParam, String producerId,
			ProducerGoalInput goalInput, String href, String role)
			throws RestServiceException, BusinessException {
		ProducerId decryptedProducerKey = new ProducerId(producerId);
		String decryptedCompanyCode = decryptedProducerKey.getCompanyCode();
		String decryptedProducerId = DAOUtils.getJustifiedString(decryptedProducerKey.getProducerId(), 10);
		boolean status = producerService.addGoal(restParam, goalInput, decryptedCompanyCode, decryptedProducerId);
		RestOutput response = new RestOutput();
		List<String> messages = new ArrayList<>();
		if (status) {
			messages.add("Producer Goal Added successfully");
			response.set_messages(messages);
			if (role == "CSR_ROLE") {
				response.add(
						linkTo(methodOn(ProducerControllerImpl.class).addGoalRecordForCSRPersona(producerId, null))
								.withRel(IanaLinkRelations.SELF_VALUE));
				response.add(
						linkTo(methodOn(ProducerControllerImpl.class).updateGoalRecordForCSRPersona(producerId, null))
								.withRel("update"));

			} else if (role == "PRODUCER_ROLE") {
				response.add(
						linkTo(methodOn(ProducerControllerImpl.class).addGoalRecordForProducerPersona(producerId, null))
								.withRel(IanaLinkRelations.SELF_VALUE));
				response.add(
						linkTo(methodOn(ProducerControllerImpl.class).updateGoalRecordForProducerPersona(producerId, null))
								.withRel("update"));
			}
			return new ResponseEntity<>(response, HttpStatus.CREATED);
		} else {
			messages.add("Fail To Add Producer Goal");
			response.set_messages(messages);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
	}
	
	@GetMapping(value = "/producers/{producerId}/goal", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch the Producer Goals")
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
	public ResponseEntity<CollectionResponse<Goal>> getProducerGoals(String producerId) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerControllerImpl.class).getProducerGoals(producerId))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			CollectionResponse<Goal> response = fetchGoalsData(restParam, producerId, href, producer);

			HttpHeaders headers = new HttpHeaders();
			return ResponseEntity.ok().headers(headers).body(response);

		} catch (RestServiceException e) {
			e.printStackTrace();
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			String errorMessage = buildErrorMessage(e);
			if (errorMessage != null) {
				throw new InternalServerErrorException(errorMessage);
			} else
				throw new InternalServerErrorException(e);
		}
	}

	private CollectionResponse<Goal> fetchGoalsData(RestServiceParam restParam, String producerId,
			String href, String role) throws BusinessException {
		ProducerGoalResponse goalResponse;
		ProducerId decrypt = new ProducerId(producerId);
		String decryptCompanyCode = decrypt.getCompanyCode();
		String decryptProducerId = DAOUtils.getJustifiedString(decrypt.getProducerId(), 10);
		List<CollectionItem<Goal>> items = new ArrayList<>();
		CollectionResponse<Goal> response = null;
		if (role.equals("PRODUCER_ROLE")) {
			goalResponse = producerService.getProducerGoalData(restParam, decryptCompanyCode, decryptProducerId);
			List<Goal> goals = new ArrayList<>();
			goals.addAll(goalResponse.getGoalList());
			for (Goal goalRecord : goals) {
				CollectionItem<Goal> item = new CollectionItem<>();
				item.setSummary(goalRecord);
				items.add(item);
			}
			response = buildGoalCollectionWrapper(producerId, role);
			response.set_count(Integer.valueOf(items.size()));
			Links<Goal> links = response.get_links();
			links.setItem(items);
		} else if (role.equals("CSR_ROLE")) {
			goalResponse = producerService.getProducerGoalData(restParam, decryptCompanyCode, decryptProducerId);
			List<Goal> goals = new ArrayList<>();
			goals.addAll(goalResponse.getGoalList());
			for (Goal goalRecord : goals) {
				CollectionItem<Goal> item = new CollectionItem<>();
				item.setSummary(goalRecord);
				items.add(item);
			}
			response = buildGoalCollectionWrapper(producerId, role);
			response.set_count(Integer.valueOf(items.size()));
			Links<Goal> links = response.get_links();
			links.setItem(items);
		}
		return response;
	}

	public CollectionResponse<Goal> buildGoalCollectionWrapper(String producerId,
			String role) {
		CollectionResponse<Goal> response = new CollectionResponse<>();

		if (role == "PRODUCER_ROLE") {
			CollectionResponse.Links<Goal> _links = new CollectionResponse.Links<>();
			response.set_links(_links);
			_links.setSelf(simplifyLink(linkTo(methodOn(ProducerControllerImpl.class).getProducerGoals(producerId))
					.withRel(IanaLinkRelations.SELF_VALUE)));
			_links.setSelf(simplifyLink(linkTo(methodOn(ProducerControllerImpl.class).addGoalRecordForProducerPersona(producerId, null))
					.withRel("add")));

		} else if (role.equals("CSR_ROLE")) {
			CollectionResponse.Links<Goal> _links = new CollectionResponse.Links<>();
			response.set_links(_links);
			_links.setSelf(simplifyLink(linkTo(methodOn(ProducerControllerImpl.class).getProducerGoalsForCSRPersona(producerId))
					.withRel(IanaLinkRelations.SELF_VALUE)));
			
			_links.setSelf(simplifyLink(linkTo(methodOn(ProducerControllerImpl.class).addGoalRecordForCSRPersona(producerId, null))
					.withRel("add")));
		}
		return response;
	}
	
	@PatchMapping(value = "/producers/{producerId}/goal", produces = { MediaTypes.HAL_JSON_VALUE }, consumes = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Update the producer goal details")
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
	public ResponseEntity<RestOutput> updateGoalRecordForProducerPersona(String producerId,
			ProducerGoalInput producerGoalInput) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerControllerImpl.class).updateGoalRecordForProducerPersona(producerId, null))
							.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			return updateGoal(restParam, producerId, producerGoalInput, href, producer);
		} catch (RestServiceException e) {
			e.printStackTrace();
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			String errorMessage = buildErrorMessage(e);
			if (errorMessage != null) {
				String[] arrStr = errorMessage.split(" ");
				if (arrStr[0].trim().equals("E614"))
					errorMessage = "Record Already exist";

				throw new InternalServerErrorException(errorMessage);
			} else
				throw new InternalServerErrorException(e);
		}
	}
	
	private ResponseEntity<RestOutput> updateGoal(RestServiceParam restParam, String producerId,
			ProducerGoalInput goalInput, String href, String role)
			throws RestServiceException, BusinessException, ParseException {
		ProducerId decryptedProducerKey = new ProducerId(producerId);
		String decryptedCompanyCode = decryptedProducerKey.getCompanyCode();
		String decryptedProducerId = DAOUtils.getJustifiedString(decryptedProducerKey.getProducerId(), 10);
		boolean status = producerService.updateGoal(restParam, goalInput, decryptedCompanyCode, decryptedProducerId);
		RestOutput response = new RestOutput();
		List<String> messages = new ArrayList<>();
		if (status) {
			messages.add("Producer Goal Updated successfully");
			response.set_messages(messages);
			if (role == "CSR_ROLE") {
				response.add(
						linkTo(methodOn(ProducerControllerImpl.class).updateGoalRecordForCSRPersona(producerId, null))
								.withRel(IanaLinkRelations.SELF_VALUE));
				response.add(
						linkTo(methodOn(ProducerControllerImpl.class).addGoalRecordForCSRPersona(producerId, null))
								.withRel("add"));

			} else if (role == "PRODUCER_ROLE") {
				response.add(
						linkTo(methodOn(ProducerControllerImpl.class).updateGoalRecordForProducerPersona(producerId, null))
								.withRel(IanaLinkRelations.SELF_VALUE));
				response.add(
						linkTo(methodOn(ProducerControllerImpl.class).addGoalRecordForProducerPersona(producerId, null))
								.withRel("add"));
			}
			return new ResponseEntity<>(response, HttpStatus.CREATED);
		} else {
			messages.add("Fail To Update Producer Goal");
			response.set_messages(messages);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
	}
	
	@PostMapping(value = "/producer/{producerId}/goal", produces = { MediaTypes.HAL_JSON_VALUE }, consumes = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Add the producer goal details for CSR")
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
	public ResponseEntity<RestOutput> addGoalRecordForCSRPersona(String producerId,
			ProducerGoalInput producerGoalInput) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerControllerImpl.class).addGoalRecordForProducerPersona(producerId, null))
							.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			return addGoal(restParam, producerId, producerGoalInput, href, csr);
		} catch (RestServiceException e) {
			e.printStackTrace();
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			String errorMessage = buildErrorMessage(e);
			if (errorMessage != null) {
				String[] arrStr = errorMessage.split(" ");
				if (arrStr[0].trim().equals("E614"))
					errorMessage = "Record Already exist";

				throw new InternalServerErrorException(errorMessage);
			} else
				throw new InternalServerErrorException(e);
		}
	}
	
	@PatchMapping(value = "/producer/{producerId}/goal", produces = { MediaTypes.HAL_JSON_VALUE }, consumes = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Update the producer goal details for CSR")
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
	public ResponseEntity<RestOutput> updateGoalRecordForCSRPersona(String producerId,
			ProducerGoalInput producerGoalInput) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerControllerImpl.class).updateGoalRecordForCSRPersona(producerId, null))
							.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			return updateGoal(restParam, producerId, producerGoalInput, href, csr);
		} catch (RestServiceException e) {
			e.printStackTrace();
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			String errorMessage = buildErrorMessage(e);
			if (errorMessage != null) {
				String[] arrStr = errorMessage.split(" ");
				if (arrStr[0].trim().equals("E614"))
					errorMessage = "Record Already exist";

				throw new InternalServerErrorException(errorMessage);
			} else
				throw new InternalServerErrorException(e);
		}
	}
	
	@DeleteMapping(value = "/producer/{producerId}/goal", produces = { MediaTypes.HAL_JSON_VALUE }, consumes = {
			MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Delete Producer Goal for CSR")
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
	public ResponseEntity<RestOutput> deleteGoalForCSRPersona(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,

			@RequestBody GoalDeleteInput goalDeleteInput) {
		try {
			RestServiceParam restParam = init();
			return deleteGoalRecord(restParam, producerId, goalDeleteInput, csr);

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
	
	@GetMapping(value = "/producer/{producerId}/goals", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch the producer goals  for CSR")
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
	public @ResponseBody ResponseEntity<CollectionResponse<Goal>> getProducerGoalsForCSRPersona(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId){

		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerControllerImpl.class).getProducerGoalsForCSRPersona(producerId))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			CollectionResponse<Goal> response = fetchGoalsData(restParam, producerId, href, csr);
			
			HttpHeaders headers = new HttpHeaders();
			return ResponseEntity.ok().headers(headers).body(response);
			
		} catch (RestServiceException e) {
			e.printStackTrace();
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			String errorMessage = buildErrorMessage(e);
			if (errorMessage != null) {
				throw new InternalServerErrorException(errorMessage);
			} else
				throw new InternalServerErrorException(e);
		}
	}
	
	@GetMapping(value = "/producers/{producerId}/achievements", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch the producer achievements")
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
	public @ResponseBody ResponseEntity<CollectionResponse<Achievement>> getProducerAchievementsForProducerPersona(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId){

		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerControllerImpl.class).getProducerAchievementsForProducerPersona(producerId))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			CollectionResponse<Achievement> response = fetchAchievemetsData(restParam, producerId, href, producer);
			
			HttpHeaders headers = new HttpHeaders();
			return ResponseEntity.ok().headers(headers).body(response);
			
		} catch (RestServiceException e) {
			e.printStackTrace();
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			String errorMessage = buildErrorMessage(e);
			if (errorMessage != null) {
				throw new InternalServerErrorException(errorMessage);
			} else
				throw new InternalServerErrorException(e);
		}
	}

	private CollectionResponse<Achievement> fetchAchievemetsData(RestServiceParam restParam, String producerId,
			String href, String role) throws BusinessException {
		ProducerAchievementResponse achievementResponse;
		ProducerId decrypt = new ProducerId(producerId);
		String decryptCompanyCode = decrypt.getCompanyCode();
		String decryptProducerId = DAOUtils.getJustifiedString(decrypt.getProducerId(), 10);
		List<CollectionItem<Achievement>> items = new ArrayList<>();
		CollectionResponse<Achievement> response = null;
		if (role.equals("PRODUCER_ROLE")) {
			achievementResponse = producerService.getProducerAchievementData(restParam, decryptCompanyCode, decryptProducerId);
			List<Achievement> achievements = new ArrayList<>();
			achievements.addAll(achievementResponse.getAchievementList());
			for (Achievement achievementRecord : achievements) {
				CollectionItem<Achievement> item = new CollectionItem<>();
				item.setSummary(achievementRecord);
				items.add(item);
			}
			response = buildAchievementCollectionWrapper(producerId, role);
			response.set_count(Integer.valueOf(items.size()));
			Links<Achievement> links = response.get_links();
			links.setItem(items);
		} else if (role.equals("CSR_ROLE")) {
			achievementResponse = producerService.getProducerAchievementData(restParam, decryptCompanyCode, decryptProducerId);
			List<Achievement> achievements = new ArrayList<>();
			achievements.addAll(achievementResponse.getAchievementList());
			for (Achievement achievementRecord : achievements) {
				CollectionItem<Achievement> item = new CollectionItem<>();
				item.setSummary(achievementRecord);
				items.add(item);
			}
			response = buildAchievementCollectionWrapper(producerId, role);
			response.set_count(Integer.valueOf(items.size()));
			Links<Achievement> links = response.get_links();
			links.setItem(items);
		}
		return response;
	}

	public CollectionResponse<Achievement> buildAchievementCollectionWrapper(String producerId,
			String role) {
		CollectionResponse<Achievement> response = new CollectionResponse<>();

		if (role == "PRODUCER_ROLE") {
			CollectionResponse.Links<Achievement> _links = new CollectionResponse.Links<>();
			response.set_links(_links);
			_links.setSelf(simplifyLink(linkTo(methodOn(ProducerControllerImpl.class).getProducerAchievementsForProducerPersona(producerId))
					.withRel(IanaLinkRelations.SELF_VALUE)));
			/*
			 * _links.setSelf(simplifyLink(linkTo(methodOn(ProducerControllerImpl.class).
			 * addGoalRecordForProducerPersona(producerId, null)) .withRel("add")));
			 */

		} else if (role.equals("CSR_ROLE")) {
			CollectionResponse.Links<Achievement> _links = new CollectionResponse.Links<>();
			response.set_links(_links);
			/*
			 * _links.setSelf(simplifyLink(linkTo(methodOn(ProducerControllerImpl.class).
			 * getProducerGoalsForCSRPersona(producerId))
			 * .withRel(IanaLinkRelations.SELF_VALUE)));
			 * 
			 * _links.setSelf(simplifyLink(linkTo(methodOn(ProducerControllerImpl.class).
			 * addGoalRecordForCSRPersona(producerId, null)) .withRel("add")));
			 */
		}
		return response;
	}
	
	@PostMapping(value = "/producers/{producerId}/achievement", produces = { MediaTypes.HAL_JSON_VALUE }, consumes = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Add the producer achievement details")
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
	public ResponseEntity<RestOutput> addAchievementForProducerPersona(String producerId,
			ProducerAchievementInput producerAchievementInput) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerControllerImpl.class).addAchievementForProducerPersona(producerId, null))
							.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			return addAchievement(restParam, producerId, producerAchievementInput, href, producer);
		} catch (RestServiceException e) {
			e.printStackTrace();
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			String errorMessage = buildErrorMessage(e);
			if (errorMessage != null) {
				throw new InternalServerErrorException(errorMessage);
			} else
				throw new InternalServerErrorException(e);
		}
	}
	
	private ResponseEntity<RestOutput> addAchievement(RestServiceParam restParam, String producerId,
			ProducerAchievementInput achievementInput, String href, String role)
			throws RestServiceException, BusinessException {
		ProducerId decryptedProducerKey = new ProducerId(producerId);
		String decryptedCompanyCode = decryptedProducerKey.getCompanyCode();
		String decryptedProducerId = DAOUtils.getJustifiedString(decryptedProducerKey.getProducerId(), 10);
		boolean status = producerService.addAchievement(restParam, achievementInput, decryptedCompanyCode, decryptedProducerId);
		RestOutput response = new RestOutput();
		List<String> messages = new ArrayList<>();
		if (status) {
			messages.add("Producer Achievement Added successfully");
			response.set_messages(messages);
			if (role == "CSR_ROLE") {
				response.add(
						linkTo(methodOn(ProducerControllerImpl.class).addAchievementForProducerPersona(producerId, null))
								.withRel(IanaLinkRelations.SELF_VALUE));

			} else if (role == "PRODUCER_ROLE") {
				response.add(
						linkTo(methodOn(ProducerControllerImpl.class).addAchievementForProducerPersona(producerId, null))
								.withRel(IanaLinkRelations.SELF_VALUE));
			}
			return new ResponseEntity<>(response, HttpStatus.CREATED);
		} else {
			messages.add("Fail To Add Producer Achievement");
			response.set_messages(messages);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
	}
	
	@DeleteMapping(value = "/producers/{producerId}/achievement", produces = { MediaTypes.HAL_JSON_VALUE }, consumes = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Delete the producer achievement details")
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
	public ResponseEntity<RestOutput> deleteAchievementForProducerPersona(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,
			@RequestBody AchievementDeleteInp achievementInput) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerControllerImpl.class).deleteAchievementForProducerPersona(producerId, null))
							.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			return deleteAchievement(restParam, producerId, achievementInput, href, producer);
		} catch (RestServiceException e) {
			e.printStackTrace();
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			String errorMessage = buildErrorMessage(e);
			if (errorMessage != null) {
				throw new InternalServerErrorException(errorMessage);
			} else
				throw new InternalServerErrorException(e);
		}
	}
	
	private ResponseEntity<RestOutput> deleteAchievement(RestServiceParam restParam, String producerId,
			AchievementDeleteInp achievementInput, String href, String role)
			throws RestServiceException, BusinessException {
		ProducerId decryptedProducerKey = new ProducerId(producerId);
		String decryptedCompanyCode = decryptedProducerKey.getCompanyCode();
		String decryptedProducerId = DAOUtils.getJustifiedString(decryptedProducerKey.getProducerId(), 10);
		boolean status = producerService.deleteAchievementRecord(restParam, achievementInput, decryptedCompanyCode, decryptedProducerId);
		RestOutput response = new RestOutput();
		List<String> messages = new ArrayList<>();
		if (status) {
			messages.add("Producer Achievement deleted successfully");
			response.set_messages(messages);
			if (role == "CSR_ROLE") {
				response.add(
						linkTo(methodOn(ProducerControllerImpl.class).deleteAchievementForProducerPersona(producerId, null))
								.withRel(IanaLinkRelations.SELF_VALUE));

			} else if (role == "PRODUCER_ROLE") {
				response.add(
						linkTo(methodOn(ProducerControllerImpl.class).deleteAchievementForProducerPersona(producerId, null))
								.withRel(IanaLinkRelations.SELF_VALUE));
				response.add(
						linkTo(methodOn(ProducerControllerImpl.class).addAchievementForProducerPersona(producerId, null))
								.withRel("add"));
			}
			return new ResponseEntity<>(response, HttpStatus.CREATED);
		} else {
			messages.add("Fail To delete Producer Achievement");
			response.set_messages(messages);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}

	}
	
	@PatchMapping(value = "/producers/{producerId}/achievement", produces = { MediaTypes.HAL_JSON_VALUE }, consumes = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Update the producer achievement details")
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
	public ResponseEntity<RestOutput> updateAchievementForProducerPersona(String producerId,
			AchievementUpdateInput achievementInput) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerControllerImpl.class).updateAchievementForProducerPersona(producerId, null))
							.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			return updateAchievement(restParam, producerId, achievementInput, href, producer);
		} catch (RestServiceException e) {
			e.printStackTrace();
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			String errorMessage = buildErrorMessage(e);
			if (errorMessage != null) {
				throw new InternalServerErrorException(errorMessage);
			} else
				throw new InternalServerErrorException(e);
		}
	}
	
	private ResponseEntity<RestOutput> updateAchievement(RestServiceParam restParam, String producerId,
			AchievementUpdateInput achievementInput, String href, String role)
			throws RestServiceException, BusinessException {
		ProducerId decryptedProducerKey = new ProducerId(producerId);
		String decryptedCompanyCode = decryptedProducerKey.getCompanyCode();
		String decryptedProducerId = DAOUtils.getJustifiedString(decryptedProducerKey.getProducerId(), 10);
		boolean status = producerService.updateAchievement(restParam, achievementInput, decryptedCompanyCode,
				decryptedProducerId);
		RestOutput response = new RestOutput();
		List<String> messages = new ArrayList<>();
		if (status) {
			messages.add("Producer Achievement Updated successfully");
			response.set_messages(messages);
			if (role == "CSR_ROLE") {
				response.add(linkTo(
						methodOn(ProducerControllerImpl.class).updateAchievementForProducerPersona(producerId, null))
								.withRel(IanaLinkRelations.SELF_VALUE));

			} else if (role == "PRODUCER_ROLE") {
				response.add(linkTo(
						methodOn(ProducerControllerImpl.class).updateAchievementForProducerPersona(producerId, null))
								.withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(
						methodOn(ProducerControllerImpl.class).addAchievementForProducerPersona(producerId, null))
								.withRel("add"));
			}
			return new ResponseEntity<>(response, HttpStatus.CREATED);
		} else {
			messages.add("Fail To Update Producer Achievement");
			response.set_messages(messages);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
	}
	
	@GetMapping(value = "/producers/{producerId}/distributor", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch the producer distributor Product line")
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
	public @ResponseBody ResponseEntity<CollectionResponse<DistributorProdLine>> getProducerDistributorLineForProducerPersona(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId){

		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerControllerImpl.class).getProducerDistributorLineForProducerPersona(producerId))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			CollectionResponse<DistributorProdLine> response = fetchDistributorProdLineData(restParam, producerId, href, producer );
			
			HttpHeaders headers = new HttpHeaders();
			return ResponseEntity.ok().headers(headers).body(response);
			
		} catch (RestServiceException e) {
			e.printStackTrace();
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			String errorMessage = buildErrorMessage(e);
			if (errorMessage != null) {
				throw new InternalServerErrorException(errorMessage);
			} else
				throw new InternalServerErrorException(e);
		}
	}

	private CollectionResponse<DistributorProdLine> fetchDistributorProdLineData(RestServiceParam restParam, String producerId,
			String href, String role) throws BusinessException {
		DistributorLineResponse distributorResponse;
		ProducerId decrypt = new ProducerId(producerId);
		String decryptCompanyCode = decrypt.getCompanyCode();
		String decryptProducerId = DAOUtils.getJustifiedString(decrypt.getProducerId(), 10);
		List<CollectionItem<DistributorProdLine>> items = new ArrayList<>();
		CollectionResponse<DistributorProdLine> response = null;
		if (role.equals("PRODUCER_ROLE")) {
			distributorResponse = producerService.getProducerDistributorData(restParam, decryptCompanyCode, decryptProducerId);
			List<DistributorProdLine> distributors = new ArrayList<>();
			distributors.addAll(distributorResponse.getDistributorList());
			for (DistributorProdLine distributorRecord : distributors) {
				CollectionItem<DistributorProdLine> item = new CollectionItem<>();
				item.setSummary(distributorRecord);
				items.add(item);
			}
			response = buildDistributorLineCollectionWrapper(producerId, role);
			response.set_count(Integer.valueOf(items.size()));
			Links<DistributorProdLine> links = response.get_links();
			links.setItem(items);
		} else if (role.equals("CSR_ROLE")) {
			distributorResponse = producerService.getProducerDistributorData(restParam, decryptCompanyCode, decryptProducerId);
			List<DistributorProdLine> distributors = new ArrayList<>();
			distributors.addAll(distributorResponse.getDistributorList());
			for (DistributorProdLine distributorRecord : distributors) {
				CollectionItem<DistributorProdLine> item = new CollectionItem<>();
				item.setSummary(distributorRecord);
				items.add(item);
			}
			response = buildDistributorLineCollectionWrapper(producerId, role);
			response.set_count(Integer.valueOf(items.size()));
			Links<DistributorProdLine> links = response.get_links();
			links.setItem(items);
		}
		return response;
	}

	public CollectionResponse<DistributorProdLine> buildDistributorLineCollectionWrapper(String producerId,
			String role) {
		CollectionResponse<DistributorProdLine> response = new CollectionResponse<>();

		if (role == "PRODUCER_ROLE") {
			CollectionResponse.Links<DistributorProdLine> _links = new CollectionResponse.Links<>();
			response.set_links(_links);
			_links.setSelf(simplifyLink(linkTo(methodOn(ProducerControllerImpl.class).getProducerDistributorLineForProducerPersona(producerId))
					.withRel(IanaLinkRelations.SELF_VALUE)));
			/*
			 * _links.setSelf(simplifyLink(linkTo(methodOn(ProducerControllerImpl.class).
			 * addGoalRecordForProducerPersona(producerId, null)) .withRel("add")));
			 */

		} else if (role.equals("CSR_ROLE")) {
			CollectionResponse.Links<DistributorProdLine> _links = new CollectionResponse.Links<>();
			response.set_links(_links);
			/*
			 * _links.setSelf(simplifyLink(linkTo(methodOn(ProducerControllerImpl.class).
			 * getProducerGoalsForCSRPersona(producerId))
			 * .withRel(IanaLinkRelations.SELF_VALUE)));
			 * 
			 * _links.setSelf(simplifyLink(linkTo(methodOn(ProducerControllerImpl.class).
			 * addGoalRecordForCSRPersona(producerId, null)) .withRel("add")));
			 */
		}
		return response;
		
	}
	
	@PostMapping(value = "/producers/{producerId}/distributor", produces = { MediaTypes.HAL_JSON_VALUE }, consumes = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Add the producer distributor details")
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
	public ResponseEntity<RestOutput> addDistributorLineForProducerPersona(String producerId,
			DistributorInput distributorInput) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerControllerImpl.class).addDistributorLineForProducerPersona(producerId, null))
							.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			return addDistributor(restParam, producerId, distributorInput, href, producer);
		} catch (RestServiceException e) {
			e.printStackTrace();
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			String errorMessage = buildErrorMessage(e);
			if (errorMessage != null) {
				throw new InternalServerErrorException(errorMessage);
			} else
				throw new InternalServerErrorException(e);
		}
	}
	
	private ResponseEntity<RestOutput> addDistributor(RestServiceParam restParam, String producerId,
			DistributorInput distributorInput, String href, String role)
			throws RestServiceException, BusinessException {
		ProducerId decryptedProducerKey = new ProducerId(producerId);
		String decryptedCompanyCode = decryptedProducerKey.getCompanyCode();
		String decryptedProducerId = DAOUtils.getJustifiedString(decryptedProducerKey.getProducerId(), 10);
		boolean status = producerService.addDistributor(restParam, distributorInput, decryptedCompanyCode, decryptedProducerId);
		RestOutput response = new RestOutput();
		List<String> messages = new ArrayList<>();
		if (status) {
			messages.add("Producer Distributor Line Added successfully");
			response.set_messages(messages);
			if (role == "CSR_ROLE") {
				response.add(
						linkTo(methodOn(ProducerControllerImpl.class).addDistributorLineForProducerPersona(producerId, null))
								.withRel(IanaLinkRelations.SELF_VALUE));

			} else if (role == "PRODUCER_ROLE") {
				response.add(
						linkTo(methodOn(ProducerControllerImpl.class).addDistributorLineForProducerPersona(producerId, null))
								.withRel(IanaLinkRelations.SELF_VALUE));
			}
			return new ResponseEntity<>(response, HttpStatus.CREATED);
		} else {
			messages.add("Fail To Add Producer Distributor Line");
			response.set_messages(messages);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
	}
	
	@PostMapping(value = "/producer/{producerId}/achievement", produces = { MediaTypes.HAL_JSON_VALUE }, consumes = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "FAdd the producer achievement details for CSR")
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
	public ResponseEntity<RestOutput> addAchievementForCSRPersona(String producerId,
			ProducerAchievementInput producerAchievementInput) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerControllerImpl.class).addAchievementForProducerPersona(producerId, null))
							.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			return addAchievement(restParam, producerId, producerAchievementInput, href, csr);
		} catch (RestServiceException e) {
			e.printStackTrace();
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			String errorMessage = buildErrorMessage(e);
			if (errorMessage != null) {
				throw new InternalServerErrorException(errorMessage);
			} else
				throw new InternalServerErrorException(e);
		}
	}
	
	@DeleteMapping(value = "/producers/{producerId}/distributor", produces = { MediaTypes.HAL_JSON_VALUE }, consumes = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Delete the producer distributor details")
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
	public ResponseEntity<RestOutput> deleteDistributorLineForProducerPersona(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,
			@RequestBody DistributorInput achievementInput) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerControllerImpl.class).deleteDistributorLineForProducerPersona(producerId, null))
							.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			return deletDistributorLine(restParam, producerId, achievementInput, href, producer);
		} catch (RestServiceException e) {
			e.printStackTrace();
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			String errorMessage = buildErrorMessage(e);
			if (errorMessage != null) {
				throw new InternalServerErrorException(errorMessage);
			} else
				throw new InternalServerErrorException(e);
		}
	}
	
	private ResponseEntity<RestOutput> deletDistributorLine(RestServiceParam restParam, String producerId,
			DistributorInput distributorInput, String href, String role)
			throws RestServiceException, BusinessException {
		ProducerId decryptedProducerKey = new ProducerId(producerId);
		String decryptedCompanyCode = decryptedProducerKey.getCompanyCode();
		String decryptedProducerId = DAOUtils.getJustifiedString(decryptedProducerKey.getProducerId(), 10);
		boolean status = producerService.deleteDistributorRecord(restParam, distributorInput, decryptedCompanyCode, decryptedProducerId);
		RestOutput response = new RestOutput();
		List<String> messages = new ArrayList<>();
		if (status) {
			messages.add("Producer Distributor deleted successfully");
			response.set_messages(messages);
			if (role == "CSR_ROLE") {
				response.add(
						linkTo(methodOn(ProducerControllerImpl.class).deleteDistributorLineForProducerPersona(producerId, null))
								.withRel(IanaLinkRelations.SELF_VALUE));

			} else if (role == "PRODUCER_ROLE") {
				response.add(
						linkTo(methodOn(ProducerControllerImpl.class).deleteDistributorLineForProducerPersona(producerId, null))
								.withRel(IanaLinkRelations.SELF_VALUE));
				response.add(
						linkTo(methodOn(ProducerControllerImpl.class).addDistributorLineForProducerPersona(producerId, null))
								.withRel("add"));
			}
			return new ResponseEntity<>(response, HttpStatus.CREATED);
		} else {
			messages.add("Fail To delete Producer Distributor");
			response.set_messages(messages);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}

	}
	
	@PatchMapping(value = "/producer/{producerId}/achievement", produces = { MediaTypes.HAL_JSON_VALUE }, consumes = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Update the producer achievement details for CSR")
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
	public ResponseEntity<RestOutput> updateAchievementForCSRPersona(String producerId,
			AchievementUpdateInput achievementInput) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerControllerImpl.class).updateAchievementForProducerPersona(producerId, null))
							.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			return updateAchievement(restParam, producerId, achievementInput, href, csr);
		} catch (RestServiceException e) {
			e.printStackTrace();
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			String errorMessage = buildErrorMessage(e);
			if (errorMessage != null) {
				throw new InternalServerErrorException(errorMessage);
			} else
				throw new InternalServerErrorException(e);
		}
	}
	
	@GetMapping(value = "/producer/{producerId}/achievements", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch the producer achievements for CSR")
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
	public @ResponseBody ResponseEntity<CollectionResponse<Achievement>> getProducerAchievementsForCSRPersona(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId){

		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerControllerImpl.class).getProducerAchievementsForProducerPersona(producerId))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			CollectionResponse<Achievement> response = fetchAchievemetsData(restParam, producerId, href, csr);
			
			HttpHeaders headers = new HttpHeaders();
			return ResponseEntity.ok().headers(headers).body(response);
			
		} catch (RestServiceException e) {
			e.printStackTrace();
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			String errorMessage = buildErrorMessage(e);
			if (errorMessage != null) {
				throw new InternalServerErrorException(errorMessage);
			} else
				throw new InternalServerErrorException(e);
		}
	}
	
	@DeleteMapping(value = "/producer/{producerId}/achievement", produces = { MediaTypes.HAL_JSON_VALUE }, consumes = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Delete the producer achievement details for CSR")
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
	public ResponseEntity<RestOutput> deleteAchievementForCSRPersona(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,
			@RequestBody AchievementDeleteInp achievementInput) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerControllerImpl.class).deleteAchievementForProducerPersona(producerId, null))
							.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			return deleteAchievement(restParam, producerId, achievementInput, href, csr);
		} catch (RestServiceException e) {
			e.printStackTrace();
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			String errorMessage = buildErrorMessage(e);
			if (errorMessage != null) {
				throw new InternalServerErrorException(errorMessage);
			} else
				throw new InternalServerErrorException(e);
		}
	}
}
