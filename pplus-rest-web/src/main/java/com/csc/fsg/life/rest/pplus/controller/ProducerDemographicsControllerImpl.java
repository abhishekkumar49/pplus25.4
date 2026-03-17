package com.csc.fsg.life.rest.pplus.controller;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import java.io.IOException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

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
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.rest.exception.ErrorDetails;
import com.csc.fsg.life.rest.exception.InternalServerErrorException;
import com.csc.fsg.life.rest.exception.RestServiceException;
import com.csc.fsg.life.rest.model.CollectionItem;
import com.csc.fsg.life.rest.model.CollectionResponse;
import com.csc.fsg.life.rest.model.CollectionResponse.Links;
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.csc.fsg.life.rest.pplus.id.ProducerId;
import com.csc.fsg.life.rest.pplus.model.PaymentInformationDelEftAllocation;
import com.csc.fsg.life.rest.pplus.model.ProducerAltNames;
import com.csc.fsg.life.rest.pplus.model.ProducerAltNamesDeleteInput;
import com.csc.fsg.life.rest.pplus.model.ProducerAltNamesInput;
import com.csc.fsg.life.rest.pplus.model.ProducerMasterRecordChange;
import com.csc.fsg.life.rest.pplus.model.ProducerMasterRecordChangeUpdate;
import com.csc.fsg.life.rest.pplus.model.ProducerPayInformation;
import com.csc.fsg.life.rest.pplus.model.ProducerPayInformationUpdate;
import com.csc.fsg.life.rest.pplus.model.RestOutput;
import com.csc.fsg.life.rest.pplus.response.MasterRecordChangeResponse;
import com.csc.fsg.life.rest.pplus.response.ProdAltNamesResponse;
import com.csc.fsg.life.rest.pplus.response.ProducerPayInfoResponse;
import com.csc.fsg.life.rest.pplus.service.ProducerAltNameRestService;
import com.csc.fsg.life.rest.pplus.service.ProducerMasterRecordChangeService;
import com.csc.fsg.life.rest.pplus.service.ProducerPayInfoRestService;
import com.csc.fsg.life.rest.pplus.service.ProducerRestService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;

/* Modifications : ENH1359, ENH1371 */

@RestController
@RequestMapping(value = "")
@Tag(name = "Producer Demographics")
public class ProducerDemographicsControllerImpl extends PPlusBaseController implements ProducerDemographicsController {

	@Autowired
	private ProducerAltNameRestService producerAltNameRestService = null;

	@Autowired
	private ProducerPayInfoRestService producerPayInfoRestService = null;

	@Autowired
	private ProducerRestService producerMasterRecordChangeRestService;

	@Autowired
	private ProducerMasterRecordChangeService producerUpdateMasterRecordChangeService;

	private final String producer = "PRODUCER_ROLE";
	private final String csr = "CSR_ROLE";

	@GetMapping(value = "/producers/{producerId}/producer-alternate-name", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch the producer alternate name of a Producer")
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

	public @ResponseBody ResponseEntity<CollectionResponse<ProducerAltNames>> getProducerAlternateNames(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId){

		try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerDemographicsControllerImpl.class).getProducerAlternateNames(producerId))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			CollectionResponse<ProducerAltNames> response = fetchProdAltNames(restParam, producerId, producer, href);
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

	private CollectionResponse<ProducerAltNames> fetchProdAltNames(RestServiceParam restParam, String producerId,
			String role, String href)
			throws RestServiceException, BusinessException, ClassNotFoundException, IOException, ParseException {
		ProducerId decrypt = new ProducerId(producerId);
		String decryptCompanyCode = decrypt.getCompanyCode();
		String decryptProducerId = DAOUtils.getJustifiedString(decrypt.getProducerId(), 10);
		ProdAltNamesResponse prodAltNameData = producerAltNameRestService.getProducerAltNames(restParam,
				decryptCompanyCode, decryptProducerId);
		List<CollectionItem<ProducerAltNames>> items = new ArrayList<>();
		List<ProducerAltNames> prodAltNameList = prodAltNameData.getProdAltNameList();
		CollectionResponse<ProducerAltNames> response = null;

		if (role.equals("CSR_ROLE")) {
			if (prodAltNameList != null) {
				items = prodAltNameList.stream().map(prodAltName -> {
					CollectionItem<ProducerAltNames> item = new CollectionItem<>();
					item.setSummary(prodAltName);
					return item;
				}).collect(Collectors.toList());
			}

		} else if (role.equals("PRODUCER_ROLE")) {
			if (prodAltNameList != null) {
				for (ProducerAltNames prodAltName : prodAltNameList) {
					CollectionItem<ProducerAltNames> item = new CollectionItem<>();
					item.setSummary(prodAltName);
					items.add(item);
				}
			}
		}
		response = buildProdAltNameInfoCollectionWrapper(producerId, role);
		response.set_count(Integer.valueOf(items.size()));
		Links<ProducerAltNames> links = response.get_links();
		links.setItem(items);

		return response;
	}

	public CollectionResponse<ProducerAltNames> buildProdAltNameInfoCollectionWrapper(String producerId, String role) {
		CollectionResponse<ProducerAltNames> response = new CollectionResponse<>();
		if (role.equals("PRODUCER_ROLE")) {
			CollectionResponse.Links<ProducerAltNames> _links = new CollectionResponse.Links<>();
			response.set_links(_links);
			_links.setSelf(simplifyLink(
					linkTo(methodOn(ProducerDemographicsControllerImpl.class).getProducerAlternateNames(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE)));
		} else if (role.equals("CSR_ROLE")) {
			CollectionResponse.Links<ProducerAltNames> _links = new CollectionResponse.Links<>();
			response.set_links(_links);
			_links.setSelf(simplifyLink(linkTo(
					methodOn(ProducerDemographicsControllerImpl.class).getProducerAlternateNamesForCSR(producerId))
					.withRel(IanaLinkRelations.SELF_VALUE)));
		}
		return response;
	}

	@PostMapping(value = "/producers/{producerId}/producer-Alternate-name", produces = {
			MediaTypes.HAL_JSON_VALUE }, consumes = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Add Producer Alternate Name")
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
	public @ResponseBody ResponseEntity<RestOutput> addProducerAlternateNames(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody(required = true) ProducerAltNamesInput producerAltNamesInput) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerDemographicsControllerImpl.class).addProducerAlternateNames(producerId, null))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			ResponseEntity<RestOutput> response = addProducerAltNameRecord(restParam, producerAltNamesInput, producerId,
					href, producer);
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

	private ResponseEntity<RestOutput> addProducerAltNameRecord(RestServiceParam restParam,
			ProducerAltNamesInput producerAltNamesInput, String encryptedProducerId, String href, String role)
			throws RestServiceException, BusinessException {
		ProducerId decryptedProducerKey = new ProducerId(encryptedProducerId);
		String decryptedCompanyCode = decryptedProducerKey.getCompanyCode();
		String decryptedProducerId = DAOUtils.getJustifiedString(decryptedProducerKey.getProducerId(), 10);
		boolean status = producerAltNameRestService.addProducerAltName(restParam, producerAltNamesInput,
				decryptedCompanyCode, decryptedProducerId);
		RestOutput response = new RestOutput();
		List<String> messages = new ArrayList<>();
		if (status) {
			messages.add("Transaction Processed successfully");
			response.set_messages(messages);
			if (role == "PRODUCER_ROLE") {
				response.add(linkTo(methodOn(ProducerDemographicsControllerImpl.class)
						.addProducerAlternateNames(encryptedProducerId, null)).withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(methodOn(ProducerDemographicsControllerImpl.class)
						.getProducerAlternateNames(encryptedProducerId)).withRel(IanaLinkRelations.SELF_VALUE));
			} else if (role.equals("CSR_ROLE")) {
				response.add(linkTo(methodOn(ProducerDemographicsControllerImpl.class)
						.addProducerAlternateNamesForCSR(encryptedProducerId, null))
						.withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(methodOn(ProducerDemographicsControllerImpl.class)
						.getProducerAlternateNamesForCSR(encryptedProducerId)).withRel(IanaLinkRelations.SELF_VALUE));
			}
			return new ResponseEntity<>(response, HttpStatus.CREATED);
		} else {
			messages.add("Fail To Add Prod Alt Name ");
			response.set_messages(messages);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
	}

	@PatchMapping(value = "/producers/{producerId}/producer-Alternate-name", produces = {
			MediaTypes.HAL_JSON_VALUE }, consumes = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Update the Producer Alternate Name of a Producer")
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
	public @ResponseBody ResponseEntity<RestOutput> updateProducerAlternateNames(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody ProducerAltNamesInput producerAltNamesInput) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerDemographicsControllerImpl.class).updateProducerAlternateNames(producerId, null))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			return updateProducerAlternateName(restParam, producerAltNamesInput, producerId, href, producer);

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

	private ResponseEntity<RestOutput> updateProducerAlternateName(RestServiceParam restParam,
			ProducerAltNamesInput producerAltNamesInput, String encryptedProducerId, String href, String role)
			throws RestServiceException, BusinessException {
		ProducerId decryptedProducerKey = new ProducerId(encryptedProducerId);
		String decryptedCompanyCode = decryptedProducerKey.getCompanyCode();
		String decryptedProducerId = DAOUtils.getJustifiedString(decryptedProducerKey.getProducerId(), 10);
		boolean status = producerAltNameRestService.updateProducerAltName(restParam, producerAltNamesInput,
				decryptedCompanyCode, decryptedProducerId);
		RestOutput response = new RestOutput();
		List<String> messages = new ArrayList<>();
		if (status) {
			messages.add("Transaction Processed successfully");
			response.set_messages(messages);
			if (role == "PRODUCER_ROLE") {
				response.add(linkTo(methodOn(ProducerDemographicsControllerImpl.class)
						.addProducerAlternateNames(encryptedProducerId, null)).withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(methodOn(ProducerDemographicsControllerImpl.class)
						.getProducerAlternateNames(encryptedProducerId)).withRel(IanaLinkRelations.SELF_VALUE));
			} else if (role.equals("CSR_ROLE")) {
				response.add(linkTo(methodOn(ProducerDemographicsControllerImpl.class)
						.addProducerAlternateNamesForCSR(encryptedProducerId, null))
						.withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(methodOn(ProducerDemographicsControllerImpl.class)
						.getProducerAlternateNamesForCSR(encryptedProducerId)).withRel(IanaLinkRelations.SELF_VALUE));

			}
			return new ResponseEntity<>(response, HttpStatus.CREATED);
		} else {
			messages.add("Fail To Add Prod Alt Name ");
			response.set_messages(messages);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
	}

	@DeleteMapping(value = "/producers/{producerId}/producer-Alternate-name", produces = {
			MediaTypes.HAL_JSON_VALUE }, consumes = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Delete Producer Alternate Name")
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
	public ResponseEntity<RestOutput> deleteProducerAlternateNames(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,
			@RequestBody ProducerAltNamesDeleteInput producerAltNamesDeleteInput) {
		try {
			RestServiceParam restParam = init();
			return deleteProdAltName(restParam, producerId, producerAltNamesDeleteInput, producer);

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

	private ResponseEntity<RestOutput> deleteProdAltName(RestServiceParam restParam, String producerId,
			ProducerAltNamesDeleteInput producerAltNamesDeleteInput, String role)
			throws RestServiceException, BusinessException {
		ProducerId decryptedProducerKey = new ProducerId(producerId);
		String decryptedCompanyCode = decryptedProducerKey.getCompanyCode();
		String decryptedProducerId = DAOUtils.getJustifiedString(decryptedProducerKey.getProducerId(), 10);
		RestOutput response = new RestOutput();
		List<String> messages = new ArrayList<>();
		boolean status = producerAltNameRestService.deleteProducerAltNames(restParam, decryptedCompanyCode,
				decryptedProducerId, producerAltNamesDeleteInput);

		if (status) {
			messages.add("Producer Alternate Name Deleted successfully");
			response.set_messages(messages);
			if (role == "CSR_ROLE") {
				response.add(linkTo(methodOn(ProducerDemographicsControllerImpl.class)
						.deleteProducerAlternateNamesForCSR(producerId, null)).withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(
						methodOn(ProducerDemographicsControllerImpl.class).addProducerAlternateNames(producerId, null))
						.withRel("add"));
			}
			if (role == "PRODUCER_ROLE") {
				response.add(linkTo(methodOn(ProducerDemographicsControllerImpl.class)
						.deleteProducerAlternateNames(producerId, null)).withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(
						methodOn(ProducerDemographicsControllerImpl.class).addProducerAlternateNames(producerId, null))
						.withRel("add"));
			}
			return new ResponseEntity<>(response, HttpStatus.OK);
		} else {
			messages.add("Fail To Delete Producer Alt Name");
			response.set_messages(messages);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
	}

	@GetMapping(value = "/producers/{producerId}/producer-pay-information", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch the Producer Pay Information")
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
	public @ResponseBody ResponseEntity<CollectionResponse<ProducerPayInformation>> getProducerPayInformation(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId) {

		try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerDemographicsControllerImpl.class).getProducerPayInformation(producerId))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			CollectionResponse<ProducerPayInformation> response = fetchProdPayInfo(restParam, producerId, producer,
					href);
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

	private CollectionResponse<ProducerPayInformation> fetchProdPayInfo(RestServiceParam restParam, String producerId,
			String role, String href)
			throws RestServiceException, BusinessException, ClassNotFoundException, IOException, ParseException {
		ProducerId decrypt = new ProducerId(producerId);
		String decryptCompanyCode = decrypt.getCompanyCode();
		String decryptProducerId = DAOUtils.getJustifiedString(decrypt.getProducerId(), 10);
		ProducerPayInfoResponse prodPayInfoData = producerPayInfoRestService.getProducerPayInfo(restParam,
				decryptCompanyCode, decryptProducerId);
		List<CollectionItem<ProducerPayInformation>> items = new ArrayList<>();
		List<ProducerPayInformation> prodPayInfoList = prodPayInfoData.getProducerPayInformationList();
		CollectionResponse<ProducerPayInformation> response = null;

		if (role.equals("CSR_ROLE")) {
			if (prodPayInfoList != null) {
				for (ProducerPayInformation prodPayInfo : prodPayInfoList) {
					CollectionItem<ProducerPayInformation> item = new CollectionItem<>();
					item.setSummary(prodPayInfo);
					items.add(item);
				}
			}
			response = buildProdPayInfoInfoCollectionWrapper(producerId, role);
			response.set_count(Integer.valueOf(items.size()));
			Links<ProducerPayInformation> links = response.get_links();
			links.setItem(items);

		} else if (role.equals("PRODUCER_ROLE")) {
			if (prodPayInfoList != null) {
				for (ProducerPayInformation prodPayInfo : prodPayInfoList) {
					CollectionItem<ProducerPayInformation> item = new CollectionItem<>();
					item.setSummary(prodPayInfo);
					items.add(item);
				}
			}
			response = buildProdPayInfoInfoCollectionWrapper(producerId, role);
			response.set_count(Integer.valueOf(items.size()));
			Links<ProducerPayInformation> links = response.get_links();
			links.setItem(items);
		}
		return response;
	}

	public CollectionResponse<ProducerPayInformation> buildProdPayInfoInfoCollectionWrapper(String producerId,
			String role) {
		CollectionResponse<ProducerPayInformation> response = new CollectionResponse<>();
		if (role.equals("PRODUCER_ROLE")) {
			CollectionResponse.Links<ProducerPayInformation> _links = new CollectionResponse.Links<>();
			response.set_links(_links);
			_links.setSelf(simplifyLink(
					linkTo(methodOn(ProducerDemographicsControllerImpl.class).getProducerPayInformation(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE)));
		} else if (role.equals("CSR_ROLE")) {
			CollectionResponse.Links<ProducerPayInformation> _links = new CollectionResponse.Links<>();
			response.set_links(_links);
			_links.setSelf(simplifyLink(linkTo(methodOn(ProducerDemographicsControllerImpl.class)
					.getProducerPayInformationWithEFTForCSR(producerId)).withRel(IanaLinkRelations.SELF_VALUE)));
		}
		return response;
	}

	@PatchMapping(value = "/producers/{producerId}/producer-Pay-information", produces = {
			MediaTypes.HAL_JSON_VALUE }, consumes = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Update the Producer Pay Information")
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
	public @ResponseBody ResponseEntity<RestOutput> updateProducerPayInformation(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody ProducerPayInformationUpdate producerPayInformation) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerDemographicsControllerImpl.class).updateProducerPayInformation(producerId, null))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			return updateProducerPayInfo(restParam, producerPayInformation, producerId, href, producer);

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

	private ResponseEntity<RestOutput> updateProducerPayInfo(RestServiceParam restParam,
			ProducerPayInformationUpdate producerPayInformation, String encryptedProducerId, String href, String role)
			throws RestServiceException, BusinessException {
		ProducerId decryptedProducerKey = new ProducerId(encryptedProducerId);
		String decryptedCompanyCode = decryptedProducerKey.getCompanyCode();
		String decryptedProducerId = DAOUtils.getJustifiedString(decryptedProducerKey.getProducerId(), 10);
		boolean status = producerPayInfoRestService.updateProducerPayInfoRecord(restParam, producerPayInformation,
				decryptedCompanyCode, decryptedProducerId);
		RestOutput response = new RestOutput();
		List<String> messages = new ArrayList<>();
		if (status) {
			messages.add("Transaction Processed successfully");
			response.set_messages(messages);
			if (role == "PRODUCER_ROLE") {
				response.add(linkTo(methodOn(ProducerDemographicsControllerImpl.class)
						.getProducerPayInformation(encryptedProducerId)).withRel(IanaLinkRelations.SELF_VALUE));
			} else if (role.equals("CSR_ROLE")) {
				response.add(linkTo(methodOn(ProducerDemographicsControllerImpl.class)
						.getProducerPayInformationWithEFTForCSR(encryptedProducerId))
						.withRel(IanaLinkRelations.SELF_VALUE));
			}
			return new ResponseEntity<>(response, HttpStatus.CREATED);
		} else {
			messages.add("Fail To Update Pay Info");
			response.set_messages(messages);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
	}

	@GetMapping(value = "/producers/{producerId}/producerMasterRecordChange", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch the Master Record Change Details")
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
	public @ResponseBody ResponseEntity<CollectionResponse<ProducerMasterRecordChange>> getMasterRecordChangeData(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId) {

		try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerDemographicsControllerImpl.class).getMasterRecordChangeData(producerId))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			CollectionResponse<ProducerMasterRecordChange> response = fetchProdMasterRecordChange(restParam, producerId,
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

	private CollectionResponse<ProducerMasterRecordChange> fetchProdMasterRecordChange(RestServiceParam restParam,
			String producerId, String role, String href)
			throws RestServiceException, BusinessException, ClassNotFoundException, IOException, ParseException {
		ProducerId decrypt = new ProducerId(producerId);
		String decryptCompanyCode = decrypt.getCompanyCode();
		String decryptProducerId = DAOUtils.getJustifiedString(decrypt.getProducerId(), 10);
		MasterRecordChangeResponse masterChangeResponse = producerMasterRecordChangeRestService
				.getMasterRecordChangeData(restParam, decryptCompanyCode, decryptProducerId);
		List<CollectionItem<ProducerMasterRecordChange>> items = new ArrayList<>();
		ProducerMasterRecordChange producerMasterRecordChangeData = masterChangeResponse.getMasterRecordChangeList();
		CollectionResponse<ProducerMasterRecordChange> response = null;

		if (role.equals("CSR_ROLE")) {

		} else if (role.equals("PRODUCER_ROLE")) {
			if (producerMasterRecordChangeData != null) {
				CollectionItem<ProducerMasterRecordChange> item = new CollectionItem<>();
				item.setSummary(producerMasterRecordChangeData);
				items.add(item);
			}
			response = buildProdMasterRecordChangeData(producerId, role);
			response.set_count(Integer.valueOf(items.size()));
			Links<ProducerMasterRecordChange> links = response.get_links();
			links.setItem(items);
		}
		return response;
	}

	public CollectionResponse<ProducerMasterRecordChange> buildProdMasterRecordChangeData(String producerId,
			String role) {
		CollectionResponse<ProducerMasterRecordChange> response = new CollectionResponse<>();
		if (role.equals("PRODUCER_ROLE")) {
			CollectionResponse.Links<ProducerMasterRecordChange> _links = new CollectionResponse.Links<>();
			response.set_links(_links);
			_links.setSelf(simplifyLink(
					linkTo(methodOn(ProducerDemographicsControllerImpl.class).getMasterRecordChangeData(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE)));
		} else if (role.equals("CSR_ROLE")) {

		}
		return response;
	}

	@PatchMapping(value = "/producers/{producerId}/producerMasterRecordChange", produces = {
			MediaTypes.HAL_JSON_VALUE }, consumes = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Update Producer Master Record Change Details")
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
	public @ResponseBody ResponseEntity<RestOutput> updateMasterRecordChange(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody ProducerMasterRecordChangeUpdate producerMasterRecordChangeUpdate) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerDemographicsControllerImpl.class).updateMasterRecordChange(producerId, null))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			return updateMasterRecordChange(restParam, producerMasterRecordChangeUpdate, producerId, href, producer);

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

	private ResponseEntity<RestOutput> updateMasterRecordChange(RestServiceParam restParam,
			ProducerMasterRecordChangeUpdate producerMasterRecordChangeUpdate, String encryptedProducerId, String href,
			String role) throws RestServiceException, BusinessException, ParseException {
		ProducerId decryptedProducerKey = new ProducerId(encryptedProducerId);
		String decryptedCompanyCode = decryptedProducerKey.getCompanyCode();
		String decryptedProducerId = DAOUtils.getJustifiedString(decryptedProducerKey.getProducerId(), 10);
		boolean status = producerUpdateMasterRecordChangeService.updateProducerContractRecord(restParam,
				producerMasterRecordChangeUpdate, decryptedCompanyCode, decryptedProducerId);
		RestOutput response = new RestOutput();
		List<String> messages = new ArrayList<>();
		if (status) {
			messages.add("Transaction Processed successfully");
			response.set_messages(messages);
			if (role == "CSR_ROLE") {
				response.add(linkTo(methodOn(ProducerDemographicsControllerImpl.class)
						.updateMasterRecordChangeForCSR(encryptedProducerId, producerMasterRecordChangeUpdate))
						.withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(methodOn(ProducerDemographicsControllerImpl.class)
						.getMasterRecordChangeData(encryptedProducerId)).withRel("get"));
			} else if (role == "PRODUCER_ROLE") {
				response.add(linkTo(methodOn(ProducerDemographicsControllerImpl.class)
						.updateMasterRecordChange(encryptedProducerId, producerMasterRecordChangeUpdate))
						.withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(methodOn(ProducerDemographicsControllerImpl.class)
						.getMasterRecordChangeData(encryptedProducerId)).withRel("get"));
			}
			return new ResponseEntity<>(response, HttpStatus.CREATED);
		} else {
			messages.add("Fail To Update Master Record Change Details");
			response.set_messages(messages);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
	}

	@GetMapping(value = "/producer/{producerId}/producer-alternate-name", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch the producer alternate name  for CSR")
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
	public @ResponseBody ResponseEntity<CollectionResponse<ProducerAltNames>> getProducerAlternateNamesForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId) {

		try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerDemographicsControllerImpl.class).getProducerAlternateNamesForCSR(producerId))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			CollectionResponse<ProducerAltNames> response = fetchProdAltNames(restParam, producerId, csr, href);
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

	@DeleteMapping(value = "/producer/{producerId}/producer-Alternate-name", produces = {
			MediaTypes.HAL_JSON_VALUE }, consumes = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Delete Producer Alternate Name For CSR")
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
	public ResponseEntity<RestOutput> deleteProducerAlternateNamesForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,
			@RequestBody ProducerAltNamesDeleteInput producerAltNamesDeleteInput) {
		try {
			RestServiceParam restParam = init();
			return deleteProdAltName(restParam, producerId, producerAltNamesDeleteInput, csr);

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

	@PostMapping(value = "/producer/{producerId}/producer-Alternate-name", produces = {
			MediaTypes.HAL_JSON_VALUE }, consumes = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Add Producer Alternate Name For CSR")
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
	public @ResponseBody ResponseEntity<RestOutput> addProducerAlternateNamesForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody(required = true) ProducerAltNamesInput producerAltNamesInput) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerDemographicsControllerImpl.class)
					.addProducerAlternateNamesForCSR(producerId, null)).withRel(IanaLinkRelations.SELF_VALUE).getHref();
			ResponseEntity<RestOutput> response = addProducerAltNameRecord(restParam, producerAltNamesInput, producerId,
					href, csr);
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

	@PatchMapping(value = "/producer/{producerId}/producer-Alternate-name", produces = {
			MediaTypes.HAL_JSON_VALUE }, consumes = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Update the Producer Alternate Name for CSR")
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
	public @ResponseBody ResponseEntity<RestOutput> updateProducerAlternateNamesForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody ProducerAltNamesInput producerAltNamesInput) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerDemographicsControllerImpl.class)
					.updateProducerAlternateNamesForCSR(producerId, null)).withRel(IanaLinkRelations.SELF_VALUE)
					.getHref();
			return updateProducerAlternateName(restParam, producerAltNamesInput, producerId, href, csr);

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

	@PatchMapping(value = "/producer/{producerId}/producerMasterRecordChange", produces = {
			MediaTypes.HAL_JSON_VALUE }, consumes = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Update Producer Master Record Change Details For CSR")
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
	public @ResponseBody ResponseEntity<RestOutput> updateMasterRecordChangeForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody ProducerMasterRecordChangeUpdate producerMasterRecordChangeUpdate) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerDemographicsControllerImpl.class).updateMasterRecordChangeForCSR(producerId, null))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			return updateMasterRecordChange(restParam, producerMasterRecordChangeUpdate, producerId, href, csr);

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

	@GetMapping(value = "/producer/{producerId}/producer-pay-information", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch the Producer Pay Information With EFT Allocation For CSR")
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
	public @ResponseBody ResponseEntity<CollectionResponse<ProducerPayInformation>> getProducerPayInformationWithEFTForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerDemographicsControllerImpl.class)
					.getProducerPayInformationWithEFTForCSR(producerId)).withRel(IanaLinkRelations.SELF_VALUE)
					.getHref();
			CollectionResponse<ProducerPayInformation> response = fetchProdPayInfo(restParam, producerId, csr, href);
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

	@PatchMapping(value = "/producer/{producerId}/producer-Pay-information", produces = {
			MediaTypes.HAL_JSON_VALUE }, consumes = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Update the Producer Pay Information For CSR")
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
	public @ResponseBody ResponseEntity<RestOutput> updateProducerPayInformationForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody ProducerPayInformationUpdate producerPayInformation) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerDemographicsControllerImpl.class)
					.updateProducerPayInformationForCSR(producerId, null)).withRel(IanaLinkRelations.SELF_VALUE)
					.getHref();
			return updateProducerPayInfo(restParam, producerPayInformation, producerId, href, csr);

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

	@PatchMapping(value = "/producers/{producerId}/producer-Pay-information-Del-EFT", produces = {
			MediaTypes.HAL_JSON_VALUE }, consumes = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Update the Producer Pay Information Del EFT Allocation Data")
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
	public @ResponseBody ResponseEntity<RestOutput> updateProdPayInfoDelEFTAllocation(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody PaymentInformationDelEftAllocation prodPayInfoDelEftAllocation) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerDemographicsControllerImpl.class)
					.updateProdPayInfoDelEFTAllocation(producerId, null)).withRel(IanaLinkRelations.SELF_VALUE)
					.getHref();
			return updateProducerPayInfo(restParam, prodPayInfoDelEftAllocation, producerId, href, producer);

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

	private ResponseEntity<RestOutput> updateProducerPayInfo(RestServiceParam restParam,
			PaymentInformationDelEftAllocation prodPayInfoDelEftAllocation, String encryptedProducerId, String href,
			String role) throws RestServiceException, BusinessException {
		ProducerId decryptedProducerKey = new ProducerId(encryptedProducerId);
		String decryptedCompanyCode = decryptedProducerKey.getCompanyCode();
		String decryptedProducerId = DAOUtils.getJustifiedString(decryptedProducerKey.getProducerId(), 10);
		boolean status = producerPayInfoRestService.updateProducerPayInfoDelEFT(restParam, prodPayInfoDelEftAllocation,
				decryptedCompanyCode, decryptedProducerId);
		RestOutput response = new RestOutput();
		List<String> messages = new ArrayList<>();
		if (status) {
			messages.add("Transaction Processed successfully");
			response.set_messages(messages);
			if (role == "PRODUCER_ROLE") {
				response.add(linkTo(methodOn(ProducerDemographicsControllerImpl.class)
						.getProducerPayInformation(encryptedProducerId)).withRel(IanaLinkRelations.SELF_VALUE));
			} else if (role.equals("CSR_ROLE")) {
				response.add(linkTo(methodOn(ProducerDemographicsControllerImpl.class)
						.getProducerPayInformationWithEFTForCSR(encryptedProducerId))
						.withRel(IanaLinkRelations.SELF_VALUE));
			}
			return new ResponseEntity<>(response, HttpStatus.CREATED);
		} else {
			messages.add("Fail To Update Pay Info");
			response.set_messages(messages);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
	}

}
