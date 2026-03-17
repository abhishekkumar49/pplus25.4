package com.csc.fsg.life.rest.pplus.controller;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.hateoas.IanaLinkRelations;
import org.springframework.hateoas.MediaTypes;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.csc.fsg.life.rest.pplus.id.ProducerId;
import com.csc.fsg.life.rest.pplus.model.AgreementProfileChangeInput;
import com.csc.fsg.life.rest.pplus.model.OfficeIdChangeInput;
import com.csc.fsg.life.rest.pplus.model.ProducerIdChangeInput;
import com.csc.fsg.life.rest.pplus.model.ProducerSummaryResource;
import com.csc.fsg.life.rest.pplus.model.RestOutput;
import com.csc.fsg.life.rest.pplus.model.TaxIdChangeInput;
import com.csc.fsg.life.rest.pplus.service.PendingEventsRestService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

/* Modifications: ENH1405 */

@RestController
@RequestMapping(value = "")

@Tag(name = "PendingEvents")
public class PendingEventsControllerImpl extends PPlusBaseController implements PendingEventsController {

	private final String producer = "PRODUCER_ROLE";

	@Autowired
	private PendingEventsRestService pendingEventsRestService = null;

	@PostMapping(value = "producers/{producerId}/AgreementProfileChange", produces = {
			MediaTypes.HAL_JSON_VALUE }, consumes = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Add Agreement Profile of a Producer(CKCC)")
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
	public @ResponseBody ResponseEntity<RestOutput> addAgreementProChange(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody AgreementProfileChangeInput agreementProfileChangeInput) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(PendingEventsControllerImpl.class).addAgreementProChange(producerId, null))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			ResponseEntity<RestOutput> response = addAgreementProfileChange(restParam, agreementProfileChangeInput, producerId,
					href, producer);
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

	private ResponseEntity<RestOutput> addAgreementProfileChange(RestServiceParam restParam,
			AgreementProfileChangeInput agreementProfileChangeInput, String encryptedProducerId, String href, String role)
			throws RestServiceException, BusinessException, DataAccessException, ParseException {
		ProducerId decryptedProducerKey = new ProducerId(encryptedProducerId);
		String decryptedCompanyCode = decryptedProducerKey.getCompanyCode();
		String decryptedProducerId = DAOUtils.getJustifiedString(decryptedProducerKey.getProducerId(), 10);
		boolean status = pendingEventsRestService.addAgreementProChange(restParam, agreementProfileChangeInput,
				decryptedCompanyCode, decryptedProducerId);
		RestOutput response = new RestOutput();
		List<String> messages = new ArrayList<>();
		if (status) {
			messages.add("Transaction Processed successfully");
			response.set_messages(messages);
			if (role == "PRODUCER_ROLE") {
				response.add(
						linkTo(methodOn(PendingEventsControllerImpl.class).addAgreementProChange(encryptedProducerId, null))
								.withRel(IanaLinkRelations.SELF_VALUE));
			} else if (role.equals("CSR_ROLE")) {

			}
			return new ResponseEntity<>(response, HttpStatus.CREATED);
		} else {
			messages.add("Fail To add Pending Events ");
			response.set_messages(messages);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
	}
	
	@PostMapping(value = "producers/{producerId}/ProducerIdChange", produces = {
			MediaTypes.HAL_JSON_VALUE }, consumes = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Add Producer Id of a Producer(CKCB)")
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
	public @ResponseBody ResponseEntity<RestOutput> addProducerIdChange(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody ProducerIdChangeInput producerIdChangeInput) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(PendingEventsControllerImpl.class).addProducerIdChange(producerId, null))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			ResponseEntity<RestOutput> response = submitProducerIDkeyChange(restParam, producerIdChangeInput, producerId,
					href, producer);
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

	private ResponseEntity<RestOutput> submitProducerIDkeyChange(RestServiceParam restParam,
			ProducerIdChangeInput producerIdChangeInput, String encryptedProducerId, String href, String role)
			throws RestServiceException, BusinessException, DataAccessException, ParseException {
		ProducerId decryptedProducerKey = new ProducerId(encryptedProducerId);
		String decryptedCompanyCode = decryptedProducerKey.getCompanyCode();
		String decryptedProducerId = DAOUtils.getJustifiedString(decryptedProducerKey.getProducerId(), 10);
		boolean status = pendingEventsRestService.addProducerIdChange(restParam, producerIdChangeInput,
				decryptedCompanyCode, decryptedProducerId);
		RestOutput response = new RestOutput();
		List<String> messages = new ArrayList<>();
		if (status) {
			messages.add("Transaction Processed successfully");
			response.set_messages(messages);
			if (role == "PRODUCER_ROLE") {
				response.add(
						linkTo(methodOn(PendingEventsControllerImpl.class).addProducerIdChange(encryptedProducerId, null))
								.withRel(IanaLinkRelations.SELF_VALUE));
			} else if (role.equals("CSR_ROLE")) {

			}
			return new ResponseEntity<>(response, HttpStatus.CREATED);
		} else {
			messages.add("Fail To add Pending Events ");
			response.set_messages(messages);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
	}

	@PostMapping(value = "producers/{producerId}/TaxIdChange", produces = {
			MediaTypes.HAL_JSON_VALUE }, consumes = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Add Tax Id of a Producer(CKCD)")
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
	public @ResponseBody ResponseEntity<RestOutput> addTaxIdChange(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody TaxIdChangeInput taxIdChangeInput) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(PendingEventsControllerImpl.class).addTaxIdChange(producerId, null))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			ResponseEntity<RestOutput> response = submitTaxIDkeyChange(restParam, taxIdChangeInput, producerId,
					href, producer);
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

	private ResponseEntity<RestOutput> submitTaxIDkeyChange(RestServiceParam restParam,
			TaxIdChangeInput taxIdChangeInput, String encryptedProducerId, String href, String role)
			throws RestServiceException, BusinessException, DataAccessException, ParseException {
		ProducerId decryptedProducerKey = new ProducerId(encryptedProducerId);
		String decryptedCompanyCode = decryptedProducerKey.getCompanyCode();
		String decryptedProducerId = DAOUtils.getJustifiedString(decryptedProducerKey.getProducerId(), 10);
		boolean status = pendingEventsRestService.addTaxIdChange(restParam, taxIdChangeInput,
				decryptedCompanyCode, decryptedProducerId);
		RestOutput response = new RestOutput();
		List<String> messages = new ArrayList<>();
		if (status) {
			messages.add("Transaction Processed successfully");
			response.set_messages(messages);
			if (role == "PRODUCER_ROLE") {
				response.add(
						linkTo(methodOn(PendingEventsControllerImpl.class).addTaxIdChange(encryptedProducerId, null))
								.withRel(IanaLinkRelations.SELF_VALUE));
			} else if (role.equals("CSR_ROLE")) {

			}
			return new ResponseEntity<>(response, HttpStatus.CREATED);
		} else {
			messages.add("Fail To add Pending Events ");
			response.set_messages(messages);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
	}
	
	@PostMapping(value = "producers/OfficeIdChange", produces = { MediaTypes.HAL_JSON_VALUE }, consumes = {
			MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Add Office Id(CKCA)")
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
	public @ResponseBody ResponseEntity<RestOutput> addOfficeIdChange(
			@RequestBody OfficeIdChangeInput officeIdChangeInput) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(PendingEventsControllerImpl.class).addOfficeIdChange(null))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			ResponseEntity<RestOutput> response = submitOfficeIDkeyChange(restParam, officeIdChangeInput, href,
					producer);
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

	private ResponseEntity<RestOutput> submitOfficeIDkeyChange(RestServiceParam restParam,
			OfficeIdChangeInput officeIdChangeInput, String href, String role)
			throws RestServiceException, BusinessException, DataAccessException, ParseException {
		boolean status = pendingEventsRestService.addOfficeIdChange(restParam, officeIdChangeInput);
		RestOutput response = new RestOutput();
		List<String> messages = new ArrayList<>();
		if (status) {
			messages.add("Transaction Processed successfully");
			response.set_messages(messages);
			if (role == "PRODUCER_ROLE") {
				response.add(linkTo(methodOn(PendingEventsControllerImpl.class).addOfficeIdChange(null))
						.withRel(IanaLinkRelations.SELF_VALUE));
			} else if (role.equals("CSR_ROLE")) {

			}
			return new ResponseEntity<>(response, HttpStatus.CREATED);
		} else {
			messages.add("Fail To add Pending Events ");
			response.set_messages(messages);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
	}

}
