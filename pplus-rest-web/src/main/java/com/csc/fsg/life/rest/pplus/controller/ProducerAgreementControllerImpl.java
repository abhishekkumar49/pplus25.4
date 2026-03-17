package com.csc.fsg.life.rest.pplus.controller;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import java.io.IOException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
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
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.rest.exception.ErrorDetails;
import com.csc.fsg.life.rest.exception.InternalServerErrorException;
import com.csc.fsg.life.rest.exception.RestServiceException;
import com.csc.fsg.life.rest.model.CollectionItem;
import com.csc.fsg.life.rest.model.CollectionResponse;
import com.csc.fsg.life.rest.model.CollectionResponse.Links;
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.csc.fsg.life.rest.pplus.id.ProducerId;
import com.csc.fsg.life.rest.pplus.model.AgreementResource;
import com.csc.fsg.life.rest.pplus.model.DeleteRateOvverideUpdate;
import com.csc.fsg.life.rest.pplus.model.ProdAgreementUpdateInput;
import com.csc.fsg.life.rest.pplus.model.ProducerAgreement;
import com.csc.fsg.life.rest.pplus.model.ProducerAgreementBillingInfo;
import com.csc.fsg.life.rest.pplus.model.ProducerAgreementAddInput;
import com.csc.fsg.life.rest.pplus.model.ProducerAgreementResource;
import com.csc.fsg.life.rest.pplus.model.ProducerSummaryResource;
import com.csc.fsg.life.rest.pplus.model.RestOutput;
import com.csc.fsg.life.rest.pplus.service.ProducerAgreementRestService;
import com.csc.fsg.life.rest.pplus.model.ProducerAgreementFlexCompData;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
/* Modifications: ENH1299, ENH1332, ENH1371,ENH1405 */

@RestController
@RequestMapping(value = "")
@Tag(name = "ProducerAgreement")
public class ProducerAgreementControllerImpl extends PPlusBaseController implements ProducerAgreementController {

	private final String producer = "PRODUCER_ROLE";
	private final String csr = "CSR_ROLE";
	
	@Autowired
	private ProducerAgreementRestService producerAgreementService = null;


	@GetMapping(value = "/admin/producer/agreements", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch the active agreements by Agent ID")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Success", content = {
				@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ProducerSummaryResource.class)) }),
				@ApiResponse(responseCode = "400", description = "Bad Request", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "401", description = "Unauthorized", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "404", description = "Not Found", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "500", description = "Internal Server Error", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }) })
	public @ResponseBody ResponseEntity<AgreementResource> getActiveAgreements(
			@Parameter(description = "Company Code", required = true) @RequestHeader(value = "companyCode", required = true) String companyCode,
			@Parameter(description = "Producer Id", required = true) @RequestHeader(value = "producerId", required = true) String producerId,
			@Parameter(description = "Policy number", required = true) @RequestHeader(value = "policyNumber", required = true) String policyNumber,
			@Parameter(description = "Effective Date", required = true) @RequestHeader(value = "effectiveDate", required = true) String effectiveDate,
			@Parameter(description = "Signed Date", required = true) @RequestHeader(value = "signedDate", required = true) String signedDate){
		try {
			RestServiceParam restParam = init();
			AgreementResource res = producerAgreementService.getActiveAgreements(restParam, companyCode, producerId, policyNumber,
					effectiveDate, signedDate);
			res.add(linkTo(methodOn(ProducerAgreementControllerImpl.class).getActiveAgreements("","","","",""))
						.withRel(IanaLinkRelations.SELF_VALUE));
			return new ResponseEntity<>(res, HttpStatus.OK);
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
	@GetMapping(value = "producers/allActiveAgreements", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch the All Active Agreements of a producer")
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
	public @ResponseBody ResponseEntity<CollectionResponse<ProducerAgreement>> getAllActiveAgreements(
			@Parameter(description = "Producer Id", required = true) @RequestHeader(value = "producerId", required = true) String producerId){
		try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerAgreementControllerImpl.class).getAllActiveAgreements(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			CollectionResponse<ProducerAgreement> response = fetchAllActiveAgreements(restParam, producerId, producer, href);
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
	
	@GetMapping(value = "producer/allActiveAgreements", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch the All Active Agreements of a producer for CSR")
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
	public @ResponseBody ResponseEntity<CollectionResponse<ProducerAgreement>> getAllActiveAgreementsForCSR(
			@Parameter(description = "Producer Id", required = true) @RequestHeader(value = "producerId", required = true) String producerId){
		try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerAgreementControllerImpl.class).getAllActiveAgreementsForCSR(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			CollectionResponse<ProducerAgreement> response = fetchAllActiveAgreements(restParam, producerId, csr, href);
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
	
	@GetMapping(value = "producers/agreementsBillingInfo", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch All the Active Agreements of Billing Info by producer ID")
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
public @ResponseBody ResponseEntity<CollectionResponse<ProducerAgreementBillingInfo>> getActiveAgreementsBillingInfo(
		@Parameter(description = "Producer Id", required = true) @RequestHeader(value = "producerId", required = true) String producerId){
		try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerAgreementControllerImpl.class).getActiveAgreementsBillingInfo(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			CollectionResponse<ProducerAgreementBillingInfo> response = fetchActiveAgreementsBillingInfo(restParam, producerId, producer, href);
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

	@GetMapping(value = "producers/agreementsFlexCompData", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch All the Active Agreements of FlexComp Data by producer ID")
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
	public @ResponseBody ResponseEntity<CollectionResponse<ProducerAgreementFlexCompData>> getActiveAgreementsFlexCompData(
			@Parameter(description = "Producer Id", required = true) @RequestHeader(value = "producerId", required = true) String producerId){
			try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerAgreementControllerImpl.class).getActiveAgreementsFlexCompData(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			CollectionResponse<ProducerAgreementFlexCompData> response = fetchActiveAgreementsFlexCompData(restParam, producerId, producer, href);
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

		private CollectionResponse<ProducerAgreement> fetchAllActiveAgreements(RestServiceParam restParam, String producerId,
			String role, String href)
			throws RestServiceException, BusinessException, ClassNotFoundException, IOException, ParseException {
		
		
		ProducerId decrypt = new ProducerId(producerId);
		String decryptCompanyCode = decrypt.getCompanyCode();
		String decryptProducerId = DAOUtils.getJustifiedString(decrypt.getProducerId(), 10);
		ProducerAgreementResource ProducerAgreementDetails = producerAgreementService.getAllActiveAgreements(restParam,
				decryptCompanyCode, decryptProducerId);
		List<CollectionItem<ProducerAgreement>> items = new ArrayList<>();
		List<ProducerAgreement> producerAgreementList = ProducerAgreementDetails.getAllActiveAgreementList();
		CollectionResponse<ProducerAgreement> response = null;

		if (role.equals("CSR_ROLE")) {
			if (producerAgreementList != null) {
				for (ProducerAgreement prodAltName : producerAgreementList) {
					CollectionItem<ProducerAgreement> item = new CollectionItem<>();
					item.setSummary(prodAltName);
					items.add(item);
				}
			}
		} else if (role.equals("PRODUCER_ROLE")) {
			if (producerAgreementList != null) {
				for (ProducerAgreement prodAltName : producerAgreementList) {
					CollectionItem<ProducerAgreement> item = new CollectionItem<>();
					item.setSummary(prodAltName);
					items.add(item);
				}
			}
		}
		response = buildProdAllActAgreementsCollectionWrapper(producerId, role);
		response.set_count(Integer.valueOf(items.size()));
		Links<ProducerAgreement> links = response.get_links();
		links.setItem(items);
		return response;
	}
	
	private CollectionResponse<ProducerAgreementBillingInfo> fetchActiveAgreementsBillingInfo(RestServiceParam restParam, String producerId,
			String role, String href)
			throws RestServiceException, BusinessException, ClassNotFoundException, IOException, ParseException {

		ProducerId decrypt = new ProducerId(producerId);
		String decryptCompanyCode = decrypt.getCompanyCode();
		String decryptProducerId = DAOUtils.getJustifiedString(decrypt.getProducerId(), 10);
		ProducerAgreementResource ProducerAgreementDetails = producerAgreementService.getActiveAgreementsBillingInfo(restParam,
				decryptCompanyCode, decryptProducerId);
		List<CollectionItem<ProducerAgreementBillingInfo>> items = new ArrayList<>();
		List<ProducerAgreementBillingInfo> producerAgreementList = ProducerAgreementDetails.getActiveAgreementBillingInfo();
		CollectionResponse<ProducerAgreementBillingInfo> response = null;

		if (role.equals("CSR_ROLE")) {
			if (producerAgreementList != null) {
				for (ProducerAgreementBillingInfo prodAltName : producerAgreementList) {
					CollectionItem<ProducerAgreementBillingInfo> item = new CollectionItem<>();
					item.setSummary(prodAltName);
					items.add(item);
				}
			}
		} else if (role.equals("PRODUCER_ROLE")) {
			if (producerAgreementList != null) {
				for (ProducerAgreementBillingInfo prodAltName : producerAgreementList) {
					CollectionItem<ProducerAgreementBillingInfo> item = new CollectionItem<>();
					item.setSummary(prodAltName);
					items.add(item);
				}
			}
		}
		response = buildProdAllActAgreementsBillingCollectionWrapper(producerId, role);
		response.set_count(Integer.valueOf(items.size()));

		Links<ProducerAgreementBillingInfo> links = response.get_links();
		links.setItem(items);

		return response;
	}
	
	private CollectionResponse<ProducerAgreementFlexCompData> fetchActiveAgreementsFlexCompData(RestServiceParam restParam, String producerId,
			String role, String href)
			throws RestServiceException, BusinessException, ClassNotFoundException, IOException, ParseException {

		ProducerId decrypt = new ProducerId(producerId);
		String decryptCompanyCode = decrypt.getCompanyCode();
		String decryptProducerId = DAOUtils.getJustifiedString(decrypt.getProducerId(), 10);
		ProducerAgreementResource ProducerAgreementDetails = producerAgreementService.getActiveAgreementsFlexCompData(restParam,
				decryptCompanyCode, decryptProducerId);
		List<CollectionItem<ProducerAgreementFlexCompData>> items = new ArrayList<>();
		List<ProducerAgreementFlexCompData> producerAgreementList = ProducerAgreementDetails.getActiveAgreementFlexCompData();
		CollectionResponse<ProducerAgreementFlexCompData> response = null;

		if (role.equals("CSR_ROLE")) {
			if (producerAgreementList != null) {
				for (ProducerAgreementFlexCompData prodAltName : producerAgreementList) {
					CollectionItem<ProducerAgreementFlexCompData> item = new CollectionItem<>();
					item.setSummary(prodAltName);
					items.add(item);
				}
			}
		} else if (role.equals("PRODUCER_ROLE")) {
			if (producerAgreementList != null) {
				for (ProducerAgreementFlexCompData prodAltName : producerAgreementList) {
					CollectionItem<ProducerAgreementFlexCompData> item = new CollectionItem<>();
					item.setSummary(prodAltName);
					items.add(item);
				}
			}
		}
		response = buildProdAllActAgreementsFlexCompCollectionWrapper(producerId, role);
		response.set_count(Integer.valueOf(items.size()));

		Links<ProducerAgreementFlexCompData> links = response.get_links();
		links.setItem(items);

		return response;
	}
	
	
	public CollectionResponse<ProducerAgreement> buildProdAllActAgreementsCollectionWrapper(String producerId, String role) {
		CollectionResponse<ProducerAgreement> response = new CollectionResponse<>();
		if (role.equals("PRODUCER_ROLE")) {
			CollectionResponse.Links<ProducerAgreement> _links = new CollectionResponse.Links<>();
			response.set_links(_links);
			_links.setSelf(simplifyLink(
					linkTo(methodOn(ProducerAgreementControllerImpl.class).getAllActiveAgreements(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE)));
		} else if (role.equals("CSR_ROLE")) {
			CollectionResponse.Links<ProducerAgreement> _links = new CollectionResponse.Links<>();
			response.set_links(_links);
			_links.setSelf(simplifyLink(
					linkTo(methodOn(ProducerAgreementControllerImpl.class).getAllActiveAgreementsForCSR(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE)));
		}
		return response;
	}
	
	public CollectionResponse<ProducerAgreementBillingInfo> buildProdAllActAgreementsBillingCollectionWrapper(String producerId, String role) {
		CollectionResponse<ProducerAgreementBillingInfo> response = new CollectionResponse<>();
		if (role.equals("PRODUCER_ROLE")) {
			CollectionResponse.Links<ProducerAgreementBillingInfo> _links = new CollectionResponse.Links<>();
			response.set_links(_links);
			_links.setSelf(simplifyLink(
					linkTo(methodOn(ProducerAgreementControllerImpl.class).getActiveAgreementsBillingInfo(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE)));
		} else if (role.equals("CSR_ROLE")) {
			CollectionResponse.Links<ProducerAgreementBillingInfo> _links = new CollectionResponse.Links<>();
			response.set_links(_links);
			_links.setSelf(simplifyLink(
					linkTo(methodOn(ProducerAgreementControllerImpl.class).getActiveAgreementsBillingInfoForCSR(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE)));
		}
		return response;
	}
	
	public CollectionResponse<ProducerAgreementFlexCompData> buildProdAllActAgreementsFlexCompCollectionWrapper(String producerId, String role) {
		CollectionResponse<ProducerAgreementFlexCompData> response = new CollectionResponse<>();
		if (role.equals("PRODUCER_ROLE")) {
			CollectionResponse.Links<ProducerAgreementFlexCompData> _links = new CollectionResponse.Links<>();
			response.set_links(_links);
			_links.setSelf(simplifyLink(
					linkTo(methodOn(ProducerAgreementControllerImpl.class).getActiveAgreementsFlexCompData(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE)));
		} else if (role.equals("CSR_ROLE")) {
			CollectionResponse.Links<ProducerAgreementFlexCompData> _links = new CollectionResponse.Links<>();
			response.set_links(_links);
			_links.setSelf(simplifyLink(
					linkTo(methodOn(ProducerAgreementControllerImpl.class).getActiveAgreementsFlexCompDataForCSR(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE)));
		}
		return response;
	}
	
	@PostMapping(value = "producers/{producerId}/rateOverride/{rateOverride}/addAgreements", produces = {
			MediaTypes.HAL_JSON_VALUE }, consumes = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Add Agreement")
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
	public @ResponseBody ResponseEntity<RestOutput> addProdAgreement(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,
			@Parameter(description = "Rate Override", required = true) @PathVariable String rateOverride,
			@RequestBody(required = true) ProducerAgreementAddInput producerAgreementAddInput) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerAgreementControllerImpl.class)
					.addProdAgreement(producerId, rateOverride, null))
							.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			ResponseEntity<RestOutput> response = addProdAgreementRecord(restParam,
					producerAgreementAddInput, producerId, rateOverride, href, producer);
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

	private ResponseEntity<RestOutput> addProdAgreementRecord(RestServiceParam restParam,
			ProducerAgreementAddInput producerAgreementAddInput, String encryptedProducerId,
			String rateOverride, String href, String role) throws RestServiceException, BusinessException {
		ProducerId decryptedProducerKey = new ProducerId(encryptedProducerId);
		String decryptedCompanyCode = decryptedProducerKey.getCompanyCode();
		String decryptedProducerId = DAOUtils.getJustifiedString(decryptedProducerKey.getProducerId(), 10);
		boolean status = producerAgreementService.addProdAgreement(restParam,
				producerAgreementAddInput, decryptedCompanyCode, decryptedProducerId, rateOverride);
		RestOutput response = new RestOutput();
		List<String> messages = new ArrayList<>();
		if (status) {
			messages.add("Transaction Processed successfully");
			response.set_messages(messages);
			if (role == "PRODUCER_ROLE") {
				response.add(linkTo(methodOn(ProducerAgreementControllerImpl.class)
						.addProdAgreement(encryptedProducerId, rateOverride, null))
								.withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(
						methodOn(ProducerAgreementControllerImpl.class).getAllActiveAgreements(encryptedProducerId))
								.withRel(IanaLinkRelations.SELF_VALUE));
			} else if (role.equals("CSR_ROLE")) {
				response.add(linkTo(methodOn(ProducerAgreementControllerImpl.class)
						.addProdAgreementForCSR(encryptedProducerId, rateOverride, null))
								.withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(
						methodOn(ProducerAgreementControllerImpl.class).getAllActiveAgreementsForCSR(encryptedProducerId))
								.withRel(IanaLinkRelations.SELF_VALUE));
			}
			return new ResponseEntity<>(response, HttpStatus.CREATED);
		} else {
			messages.add("Fail To Add Prod Agreement ");
			response.set_messages(messages);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
	}

	@PostMapping(value = "producer/{producerId}/rateOverride/{rateOverride}/addAgreements", produces = {
			MediaTypes.HAL_JSON_VALUE }, consumes = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Add Agreement for CSR")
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
	public @ResponseBody ResponseEntity<RestOutput> addProdAgreementForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@Parameter(description = "rate Override", required = true) @PathVariable(value = "rateOverride", required = true) String rateOverride,
			@RequestBody(required = true) ProducerAgreementAddInput producerAgreementAddInput) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerAgreementControllerImpl.class)
					.addProdAgreement(producerId, rateOverride, null))
							.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			ResponseEntity<RestOutput> response = addProdAgreementRecord(restParam,
					producerAgreementAddInput, producerId, rateOverride, href, csr);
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
	
	@PatchMapping(value = "producers/{producerId}/rateOverride/{rateOverride}/updateAgreements", produces = {
			MediaTypes.HAL_JSON_VALUE }, consumes = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Update the Producer Agreement")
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
	public @ResponseBody ResponseEntity<RestOutput> updateProdAgreement(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@Parameter(description = "rate Override", required = true) @PathVariable(value = "rateOverride", required = true) String rateOverride,
			@RequestBody ProdAgreementUpdateInput prodAgreementUpdateInput) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerAgreementControllerImpl.class).updateProdAgreement(producerId,rateOverride,null))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			ResponseEntity<RestOutput> response = updateProdAgreementRecord(restParam, prodAgreementUpdateInput,
					producerId,rateOverride,href, producer);
			return response;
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
	
	@PatchMapping(value = "producer/{producerId}/rateOverride/{rateOverride}/updateAgreements", produces = {
			MediaTypes.HAL_JSON_VALUE }, consumes = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Update the Agreement of a CSR")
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
	public @ResponseBody ResponseEntity<RestOutput> updateProdAgreementForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@Parameter(description = "rate Override", required = true) @PathVariable(value = "rateOverride", required = true) String rateOverride,
			@RequestBody ProdAgreementUpdateInput prodAgreementUpdateInput) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerAgreementControllerImpl.class).updateProdAgreement(producerId,rateOverride,null))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			ResponseEntity<RestOutput> response = updateProdAgreementRecord(restParam, prodAgreementUpdateInput,
					producerId,rateOverride,href, csr);
			return response;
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

	private ResponseEntity<RestOutput> updateProdAgreementRecord(RestServiceParam restParam,
			ProdAgreementUpdateInput prodAgreementUpdateInput, String encryptedProducerId,String rateOverride, String href, String role)
			throws RestServiceException, BusinessException, DataAccessException, ParseException {
		ProducerId decryptedProducerKey = new ProducerId(encryptedProducerId);
		String decryptedCompanyCode = decryptedProducerKey.getCompanyCode();
		String decryptedProducerId = DAOUtils.getJustifiedString(decryptedProducerKey.getProducerId(), 10);
		boolean status = producerAgreementService.updateProdAgreement(restParam, prodAgreementUpdateInput,
				decryptedCompanyCode, decryptedProducerId,rateOverride);
		RestOutput response = new RestOutput();
		List<String> messages = new ArrayList<>();
		if (status) {
			messages.add("Transaction Processed successfully");
			response.set_messages(messages);
			if (role == "PRODUCER_ROLE") {
				response.add(linkTo(methodOn(ProducerAgreementControllerImpl.class)
						.updateProdAgreement(encryptedProducerId,rateOverride, null))
								.withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(methodOn(ProducerAgreementControllerImpl.class)
						.addProdAgreement(encryptedProducerId,rateOverride, null))
								.withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(
						methodOn(ProducerAgreementControllerImpl.class).getAllActiveAgreements(encryptedProducerId))
								.withRel(IanaLinkRelations.SELF_VALUE));
			} else if (role.equals("CSR_ROLE")) {
				response.add(linkTo(methodOn(ProducerAgreementControllerImpl.class)
						.updateProdAgreementForCSR(encryptedProducerId,rateOverride, null))
								.withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(methodOn(ProducerAgreementControllerImpl.class)
						.addProdAgreementForCSR(encryptedProducerId,rateOverride, null))
								.withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(
						methodOn(ProducerAgreementControllerImpl.class).getAllActiveAgreementsForCSR(encryptedProducerId))
								.withRel(IanaLinkRelations.SELF_VALUE));
			}
			return new ResponseEntity<>(response, HttpStatus.CREATED);
		} else {
			messages.add("Fail To update Prod Agreement ");
			response.set_messages(messages);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
	}
	
	@PatchMapping(value = "producers/{producerId}/rateOverride/{rateOverride}/deleteRateOverride", produces = {
			MediaTypes.HAL_JSON_VALUE }, consumes = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Delete Rate Override")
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
	public @ResponseBody ResponseEntity<RestOutput> deleteRateOverride(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@Parameter(description = "rate Override", required = true) @PathVariable(value = "rateOverride", required = true) String rateOverride,
			@RequestBody DeleteRateOvverideUpdate deleteRateOvverideUpdate) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerAgreementControllerImpl.class).deleteRateOverride(producerId,rateOverride,null))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			ResponseEntity<RestOutput> response = updateDeleteRateOverride(restParam, deleteRateOvverideUpdate,
					producerId,rateOverride,href, producer);
			return response;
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

	private ResponseEntity<RestOutput> updateDeleteRateOverride(RestServiceParam restParam,
			DeleteRateOvverideUpdate deleteRateOvverideUpdate, String encryptedProducerId,String rateOverride, String href, String role)
			throws RestServiceException, BusinessException, DataAccessException, ParseException {
		ProducerId decryptedProducerKey = new ProducerId(encryptedProducerId);
		String decryptedCompanyCode = decryptedProducerKey.getCompanyCode();
		String decryptedProducerId = DAOUtils.getJustifiedString(decryptedProducerKey.getProducerId(), 10);
		boolean status = producerAgreementService.deleteRateOverride(restParam, deleteRateOvverideUpdate,
				decryptedCompanyCode, decryptedProducerId,rateOverride);
		RestOutput response = new RestOutput();
		List<String> messages = new ArrayList<>();
		if (status) {
			messages.add("Transaction Processed successfully");
			response.set_messages(messages);
			if (role == "PRODUCER_ROLE") {
				response.add(linkTo(methodOn(ProducerAgreementControllerImpl.class)
						.deleteRateOverride(encryptedProducerId,rateOverride, null))
								.withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(methodOn(ProducerAgreementControllerImpl.class)
						.addProdAgreement(encryptedProducerId,rateOverride, null))
								.withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(
						methodOn(ProducerAgreementControllerImpl.class).getAllActiveAgreements(encryptedProducerId))
								.withRel(IanaLinkRelations.SELF_VALUE));
			} else if (role.equals("CSR_ROLE")) {

			}
			return new ResponseEntity<>(response, HttpStatus.CREATED);
		} else {
			messages.add("Fail To update Prod Agreement ");
			response.set_messages(messages);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
	}
	
	@GetMapping(value = "producers/allTerminatedAgreements", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch the All Terminated Agreements of a producer")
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
	public @ResponseBody ResponseEntity<CollectionResponse<ProducerAgreement>> getTerminatedAgreements(
			@Parameter(description = "Producer Id", required = true) @RequestHeader(value = "producerId", required = true) String producerId){
		try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerAgreementControllerImpl.class).getTerminatedAgreements(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			CollectionResponse<ProducerAgreement> response = fetchTerminatedAgreements(restParam, producerId, producer, href);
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

	private CollectionResponse<ProducerAgreement> fetchTerminatedAgreements(RestServiceParam restParam, String producerId,
			String role, String href)
			throws RestServiceException, BusinessException, ClassNotFoundException, IOException, ParseException {


		ProducerId decrypt = new ProducerId(producerId);
		String decryptCompanyCode = decrypt.getCompanyCode();
		String decryptProducerId = DAOUtils.getJustifiedString(decrypt.getProducerId(), 10);
		ProducerAgreementResource ProducerAgreementDetails = producerAgreementService.getTerminatedAgreements(restParam,
				decryptCompanyCode, decryptProducerId);
		List<CollectionItem<ProducerAgreement>> items = new ArrayList<>();
		List<ProducerAgreement> producerAgreementList = ProducerAgreementDetails.getAllTerminatedAgreementList();
		CollectionResponse<ProducerAgreement> response = null;

		if (role.equals("CSR_ROLE")) {
			if (producerAgreementList != null) {
				for (ProducerAgreement prodAltName : producerAgreementList) {
					CollectionItem<ProducerAgreement> item = new CollectionItem<>();
					item.setSummary(prodAltName);
					items.add(item);
				}
			}
		} else if (role.equals("PRODUCER_ROLE")) {
			if (producerAgreementList != null) {
				for (ProducerAgreement prodAltName : producerAgreementList) {
					CollectionItem<ProducerAgreement> item = new CollectionItem<>();
					item.setSummary(prodAltName);
					items.add(item);
				}
			}
		}
		response = buildProdTerminatedAgreementsCollectionWrapper(producerId, role);
		response.set_count(Integer.valueOf(items.size()));

		Links<ProducerAgreement> links = response.get_links();
		links.setItem(items);

		return response;
	}

	public CollectionResponse<ProducerAgreement> buildProdTerminatedAgreementsCollectionWrapper(String producerId, String role) {
		CollectionResponse<ProducerAgreement> response = new CollectionResponse<>();
		if (role.equals("PRODUCER_ROLE")) {
			CollectionResponse.Links<ProducerAgreement> _links = new CollectionResponse.Links<>();
			response.set_links(_links);
			_links.setSelf(simplifyLink(
					linkTo(methodOn(ProducerAgreementControllerImpl.class).getTerminatedAgreements(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE)));
		} else if (role.equals("CSR_ROLE")) {
			CollectionResponse.Links<ProducerAgreement> _links = new CollectionResponse.Links<>();
			response.set_links(_links);
			_links.setSelf(simplifyLink(
					linkTo(methodOn(ProducerAgreementControllerImpl.class).getTerminatedAgreementsForCSR(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE)));
		}
		return response;
	}
	
	@GetMapping(value = "producers/terminatedAgreementsBillingInfo", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch All the Terminated Agreements of Billing Info by producer ID")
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
	public @ResponseBody ResponseEntity<CollectionResponse<ProducerAgreementBillingInfo>> getTerminatedAgreementsBillingInfo(
			@Parameter(description = "Producer Id", required = true) @RequestHeader(value = "producerId", required = true) String producerId){
		try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerAgreementControllerImpl.class).getTerminatedAgreementsBillingInfo(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			CollectionResponse<ProducerAgreementBillingInfo> response = fetchTerminatedAgreementsBillingInfo(restParam, producerId, producer, href);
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

	private CollectionResponse<ProducerAgreementBillingInfo> fetchTerminatedAgreementsBillingInfo(RestServiceParam restParam, String producerId,
			String role, String href)
			throws RestServiceException, BusinessException, ClassNotFoundException, IOException, ParseException {

		ProducerId decrypt = new ProducerId(producerId);
		String decryptCompanyCode = decrypt.getCompanyCode();
		String decryptProducerId = DAOUtils.getJustifiedString(decrypt.getProducerId(), 10);
		ProducerAgreementResource ProducerAgreementDetails = producerAgreementService.getTerminatedAgreementsBillingInfo(restParam,
				decryptCompanyCode, decryptProducerId);
		List<CollectionItem<ProducerAgreementBillingInfo>> items = new ArrayList<>();
		List<ProducerAgreementBillingInfo> producerAgreementList = ProducerAgreementDetails.getTerminatedAgreementBillingInfo();
		CollectionResponse<ProducerAgreementBillingInfo> response = null;

		if (role.equals("CSR_ROLE")) {
			if (producerAgreementList != null) {
				for (ProducerAgreementBillingInfo prodAltName : producerAgreementList) {
					CollectionItem<ProducerAgreementBillingInfo> item = new CollectionItem<>();
					item.setSummary(prodAltName);
					items.add(item);
				}
			}
		} else if (role.equals("PRODUCER_ROLE")) {
			if (producerAgreementList != null) {
				for (ProducerAgreementBillingInfo prodAltName : producerAgreementList) {
					CollectionItem<ProducerAgreementBillingInfo> item = new CollectionItem<>();
					item.setSummary(prodAltName);
					items.add(item);
				}
			}
		}
		response = buildProdAllTermAgreementsBillingCollectionWrapper(producerId, role);
		response.set_count(Integer.valueOf(items.size()));

		Links<ProducerAgreementBillingInfo> links = response.get_links();
		links.setItem(items);

		return response;
	}
	public CollectionResponse<ProducerAgreementBillingInfo> buildProdAllTermAgreementsBillingCollectionWrapper(String producerId, String role) {
		CollectionResponse<ProducerAgreementBillingInfo> response = new CollectionResponse<>();
		if (role.equals("PRODUCER_ROLE")) {
			CollectionResponse.Links<ProducerAgreementBillingInfo> _links = new CollectionResponse.Links<>();
			response.set_links(_links);
			_links.setSelf(simplifyLink(
					linkTo(methodOn(ProducerAgreementControllerImpl.class).getTerminatedAgreementsBillingInfo(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE)));
		} else if (role.equals("CSR_ROLE")) {
			CollectionResponse.Links<ProducerAgreementBillingInfo> _links = new CollectionResponse.Links<>();
			response.set_links(_links);
			_links.setSelf(simplifyLink(
					linkTo(methodOn(ProducerAgreementControllerImpl.class).getTerminatedAgreementsBillingInfoForCSR(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE)));

		}
		return response;
	}	
	
	@GetMapping(value = "producers/terminatedAgreementsFlexCompData", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch All the Terminated Agreements of FlexComp Data by producer ID")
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
	public @ResponseBody ResponseEntity<CollectionResponse<ProducerAgreementFlexCompData>> getTerminatedAgreementsFlexCompData(
			@Parameter(description = "Producer Id", required = true) @RequestHeader(value = "producerId", required = true) String producerId){
		try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerAgreementControllerImpl.class).getTerminatedAgreementsFlexCompData(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			CollectionResponse<ProducerAgreementFlexCompData> response = fetchTerminatedAgreementsFlexCompData(restParam, producerId, producer, href);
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

	private CollectionResponse<ProducerAgreementFlexCompData> fetchTerminatedAgreementsFlexCompData(RestServiceParam restParam, String producerId,
			String role, String href)
			throws RestServiceException, BusinessException, ClassNotFoundException, IOException, ParseException {

		ProducerId decrypt = new ProducerId(producerId);
		String decryptCompanyCode = decrypt.getCompanyCode();
		String decryptProducerId = DAOUtils.getJustifiedString(decrypt.getProducerId(), 10);
		ProducerAgreementResource ProducerAgreementDetails = producerAgreementService.getTerminatedAgreementsFlexCompData(restParam,
				decryptCompanyCode, decryptProducerId);
		List<CollectionItem<ProducerAgreementFlexCompData>> items = new ArrayList<>();
		List<ProducerAgreementFlexCompData> producerAgreementList = ProducerAgreementDetails.getTerminatedAgreementFlexCompData();
		CollectionResponse<ProducerAgreementFlexCompData> response = null;

		if (role.equals("CSR_ROLE")) {
			if (producerAgreementList != null) {
				for (ProducerAgreementFlexCompData prodAltName : producerAgreementList) {
					CollectionItem<ProducerAgreementFlexCompData> item = new CollectionItem<>();
					item.setSummary(prodAltName);
					items.add(item);
				}
			}
		} else if (role.equals("PRODUCER_ROLE")) {
			if (producerAgreementList != null) {
				for (ProducerAgreementFlexCompData prodAltName : producerAgreementList) {
					CollectionItem<ProducerAgreementFlexCompData> item = new CollectionItem<>();
					item.setSummary(prodAltName);
					items.add(item);
				}
			}
		}
		response = buildProdAllTermAgreementsFlexCompCollectionWrapper(producerId, role);
		response.set_count(Integer.valueOf(items.size()));

		Links<ProducerAgreementFlexCompData> links = response.get_links();
		links.setItem(items);

		return response;
	}
	public CollectionResponse<ProducerAgreementFlexCompData> buildProdAllTermAgreementsFlexCompCollectionWrapper(String producerId, String role) {
		CollectionResponse<ProducerAgreementFlexCompData> response = new CollectionResponse<>();
		if (role.equals("PRODUCER_ROLE")) {
			CollectionResponse.Links<ProducerAgreementFlexCompData> _links = new CollectionResponse.Links<>();
			response.set_links(_links);
			_links.setSelf(simplifyLink(
					linkTo(methodOn(ProducerAgreementControllerImpl.class).getTerminatedAgreementsFlexCompData(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE)));
		} else if (role.equals("CSR_ROLE")) {
			CollectionResponse.Links<ProducerAgreementFlexCompData> _links = new CollectionResponse.Links<>();
			response.set_links(_links);
			_links.setSelf(simplifyLink(
					linkTo(methodOn(ProducerAgreementControllerImpl.class).getTerminatedAgreementsFlexCompDataForCSR(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE)));
		}
		return response;
	}
	
	@GetMapping(value = "producer/agreementsFlexCompData", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch All the Active Agreements of FlexComp Data by producer ID for CSR")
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
	public @ResponseBody ResponseEntity<CollectionResponse<ProducerAgreementFlexCompData>> getActiveAgreementsFlexCompDataForCSR(
			@Parameter(description = "Producer Id", required = true) @RequestHeader(value = "producerId", required = true) String producerId){
	
			try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerAgreementControllerImpl.class).getActiveAgreementsFlexCompDataForCSR(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			CollectionResponse<ProducerAgreementFlexCompData> response = fetchActiveAgreementsFlexCompData(restParam, producerId, csr, href);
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

	@GetMapping(value = "producer/agreementsBillingInfo", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch All the Active Agreements of Billing Info by producer ID for CSR")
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
	public @ResponseBody ResponseEntity<CollectionResponse<ProducerAgreementBillingInfo>> getActiveAgreementsBillingInfoForCSR(
			@Parameter(description = "Producer Id", required = true) @RequestHeader(value = "producerId", required = true) String producerId){
		try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerAgreementControllerImpl.class).getActiveAgreementsBillingInfoForCSR(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			CollectionResponse<ProducerAgreementBillingInfo> response = fetchActiveAgreementsBillingInfo(restParam, producerId, csr, href);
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
	
	
	
	@DeleteMapping(value = "producers/{producerId}/agentProfile/{agentProfile}/deleteActiveAgreements", produces = {
			MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Delete Active Agreements of a producer")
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
	public ResponseEntity<RestOutput> deleteActiveAgreement(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@Parameter(description = "Agent Profile", required = true) @PathVariable(value = "agentProfile", required = true) String agentProfile){
		try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerAgreementControllerImpl.class).deleteActiveAgreement(producerId, null))
							.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			ResponseEntity<RestOutput> response = deleteAgreement(restParam, producerId, agentProfile, href, producer);
			return response;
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


	private ResponseEntity<RestOutput> deleteAgreement(RestServiceParam restParam, String producerId,
			String agentProfile, String href, String role)
			throws RestServiceException, BusinessException, ParseException {

		ProducerId decryptedKey = new ProducerId(producerId);
		String decryptedCompanyCode = decryptedKey.getCompanyCode();
		String decryptedProducerId = DAOUtils.getJustifiedString(decryptedKey.getProducerId(), 10);
		boolean status = producerAgreementService.deleteActiveAgreement(restParam, decryptedCompanyCode,
				decryptedProducerId, agentProfile);
		RestOutput response = new RestOutput();
		List<String> messages = new ArrayList<>();
		if (status) {
			messages.add("Agreement Record Deleted Successfully");
			response.set_messages(messages);
			if (role == "PRODUCER_ROLE") {
				response.add(linkTo(methodOn(ProducerAgreementControllerImpl.class).deleteActiveAgreement(producerId,
						agentProfile)).withRel(IanaLinkRelations.SELF_VALUE));
			} else if (role == "CSR_ROLE") {
				response.add(linkTo(methodOn(ProducerAgreementControllerImpl.class).deleteActiveAgreementForCSR(producerId,
						agentProfile)).withRel(IanaLinkRelations.SELF_VALUE));
			}
			return new ResponseEntity<>(response, HttpStatus.OK);
		} else {
			messages.add("Fail To Delete Agreement Record");
			response.set_messages(messages);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
	}
	
	@DeleteMapping(value = "producer/{producerId}/agentProfile/{agentProfile}/deleteActiveAgreements", produces = {
			MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Delete Active Agreements of a CSR")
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
	public ResponseEntity<RestOutput> deleteActiveAgreementForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@Parameter(description = "Agent Profile", required = true) @PathVariable(value = "agentProfile", required = true) String agentProfile
			) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerAgreementControllerImpl.class).deleteActiveAgreement(producerId, null))
							.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			ResponseEntity<RestOutput> response = deleteAgreement(restParam, producerId, agentProfile, href, csr);
			return response;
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
	
	@GetMapping(value = "producer/allTerminatedAgreements", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch the All Terminated Agreements of a CSR")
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
	public @ResponseBody ResponseEntity<CollectionResponse<ProducerAgreement>> getTerminatedAgreementsForCSR(
			@Parameter(description = "Producer Id", required = true) @RequestHeader(value = "producerId", required = true) String producerId){
		try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerAgreementControllerImpl.class).getTerminatedAgreementsForCSR(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			CollectionResponse<ProducerAgreement> response = fetchTerminatedAgreements(restParam, producerId, csr, href);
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
	
	@GetMapping(value = "producer/terminatedAgreementsFlexCompData", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch All the Terminated Agreements of FlexComp Data by producer ID for CSR")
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
	public @ResponseBody ResponseEntity<CollectionResponse<ProducerAgreementFlexCompData>> getTerminatedAgreementsFlexCompDataForCSR(
			@Parameter(description = "Producer Id", required = true) @RequestHeader(value = "producerId", required = true) String producerId){
		try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerAgreementControllerImpl.class).getTerminatedAgreementsFlexCompDataForCSR(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			CollectionResponse<ProducerAgreementFlexCompData> response = fetchTerminatedAgreementsFlexCompData(restParam, producerId, csr, href);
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
	
	@GetMapping(value = "producer/terminatedAgreementsBillingInfo", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch All the Terminated Agreements of Billing Info by producer ID for CSR")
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
	public @ResponseBody ResponseEntity<CollectionResponse<ProducerAgreementBillingInfo>> getTerminatedAgreementsBillingInfoForCSR(
			@Parameter(description = "Producer Id", required = true) @RequestHeader(value = "producerId", required = true) String producerId){
		try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerAgreementControllerImpl.class).getTerminatedAgreementsBillingInfoForCSR(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			CollectionResponse<ProducerAgreementBillingInfo> response = fetchTerminatedAgreementsBillingInfo(restParam, producerId, csr, href);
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
}

