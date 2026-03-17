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
import org.springframework.web.bind.annotation.GetMapping;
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
import com.csc.fsg.life.rest.pplus.model.ProducerBalanceAdjustment;
import com.csc.fsg.life.rest.pplus.model.ProducerBalanceAdjustmentInitData;
import com.csc.fsg.life.rest.pplus.model.ProducerBalanceAdjustmentInput;
import com.csc.fsg.life.rest.pplus.model.ProducerPreCalcAdjustment;
import com.csc.fsg.life.rest.pplus.model.ProducerPreCalcAdjustmentInput;
import com.csc.fsg.life.rest.pplus.model.RestOutput;
import com.csc.fsg.life.rest.pplus.response.ProducerBalanceAdjPendingEventResponse;
import com.csc.fsg.life.rest.pplus.response.ProducerBalanceAdjustmentResponse;
import com.csc.fsg.life.rest.pplus.response.ProducerPreCalcAdjustmentPendingEventResponse;
import com.csc.fsg.life.rest.pplus.service.ProducerAdjustmentsRestService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;

/* Modifications : ENH1359 */

@RestController
@RequestMapping(value = "")
@Tag(name="Producer Adjustments")
public class ProducerAdjustmentsControllerImpl extends PPlusBaseController implements ProducerAdjustmentsController {

	@Autowired
	private ProducerAdjustmentsRestService producerAdjustmentsService = null;

	private final String csr = "CSR_ROLE";
	private final String producer = "PRODUCER_ROLE";
	private final String policyadmin = "POLICYADMIN_ROLE";

	@GetMapping(value = "/producers/{producerId}/balance-adjustment-init", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch the producer Balance Adjustment Details")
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
	public @ResponseBody ResponseEntity<CollectionResponse<ProducerBalanceAdjustmentInitData>> getProducerBalanceAdjustmentInitData(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId){

			try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerAdjustmentsControllerImpl.class).getProducerBalanceAdjustmentInitData(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			CollectionResponse<ProducerBalanceAdjustmentInitData> response = fetchProducerBalanceAdjustmentRecords(
					restParam, producerId, href, producer);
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

	private CollectionResponse<ProducerBalanceAdjustmentInitData> fetchProducerBalanceAdjustmentRecords(
			RestServiceParam restParam, String producerId, String href, String role)
			throws BusinessException, ClassNotFoundException, IOException {
		ProducerBalanceAdjustmentResponse producerBalanceAdjResponse = null;
		ProducerId decrypt = new ProducerId(producerId);
		String decryptCompanyCode = decrypt.getCompanyCode();
		String decryptProducerId = DAOUtils.getJustifiedString(decrypt.getProducerId(), 10);
		List<CollectionItem<ProducerBalanceAdjustmentInitData>> items = new ArrayList<>();
		CollectionResponse<ProducerBalanceAdjustmentInitData> response = null;

		if (role.equals("PRODUCER_ROLE")) {
			producerBalanceAdjResponse = producerAdjustmentsService.getProducerBalAdjInitData(restParam,
					decryptCompanyCode, decryptProducerId);
			List<ProducerBalanceAdjustmentInitData> producerBalAdjList = new ArrayList<>();
			ProducerBalanceAdjustmentInitData producerBalanceAdjustment = producerBalanceAdjResponse
					.getProducerBalanceAdjustmentInitData();
			producerBalAdjList.add(producerBalanceAdjustment);
			for (ProducerBalanceAdjustmentInitData producerBalAdjRecord : producerBalAdjList) {
				CollectionItem<ProducerBalanceAdjustmentInitData> item = new CollectionItem<>();
				item.setSummary(producerBalAdjRecord);
				items.add(item);
			}
			response = buildProducerBalanceAdjInfoCollectionWrapper(producerId, role);
			response.set_count(Integer.valueOf(items.size()));
			Links<ProducerBalanceAdjustmentInitData> links = response.get_links();
			links.setItem(items);
		} else if (role.equals("CSR_ROLE")) {
			producerBalanceAdjResponse = producerAdjustmentsService.getProducerBalAdjInitData(restParam,
					decryptCompanyCode, decryptProducerId);
			List<ProducerBalanceAdjustmentInitData> producerBalAdjInitList = new ArrayList<>();
			ProducerBalanceAdjustmentInitData producerBalanceAdjustment = producerBalanceAdjResponse
					.getProducerBalanceAdjustmentInitData();
			producerBalAdjInitList.add(producerBalanceAdjustment);
			for (ProducerBalanceAdjustmentInitData producerBalAdjRecord : producerBalAdjInitList) {
				CollectionItem<ProducerBalanceAdjustmentInitData> item = new CollectionItem<>();
				item.setSummary(producerBalAdjRecord);
				items.add(item);
			}
			response = buildProducerBalanceAdjInfoCollectionWrapper(producerId, role);
			response.set_count(Integer.valueOf(items.size()));
			Links<ProducerBalanceAdjustmentInitData> links = response.get_links();
			links.setItem(items);
		} else if (role.equals("POLICYADMIN_ROLE")) {
			producerBalanceAdjResponse = producerAdjustmentsService.getProducerBalAdjInitData(restParam,
					decryptCompanyCode, decryptProducerId);
			List<ProducerBalanceAdjustmentInitData> producerBalAdjInitList = new ArrayList<>();
			ProducerBalanceAdjustmentInitData producerBalanceAdjustment = producerBalanceAdjResponse
					.getProducerBalanceAdjustmentInitData();
			producerBalAdjInitList.add(producerBalanceAdjustment);
			for (ProducerBalanceAdjustmentInitData producerBalAdjRecord : producerBalAdjInitList) {
				CollectionItem<ProducerBalanceAdjustmentInitData> item = new CollectionItem<>();
				item.setSummary(producerBalAdjRecord);
				items.add(item);
			}
			response = buildProducerBalanceAdjInfoCollectionWrapper(producerId, role);
			response.set_count(Integer.valueOf(items.size()));
			Links<ProducerBalanceAdjustmentInitData> links = response.get_links();
			links.setItem(items);
		}
		return response;
	}

	public CollectionResponse<ProducerBalanceAdjustmentInitData> buildProducerBalanceAdjInfoCollectionWrapper(
			String producerId, String role) {
		CollectionResponse<ProducerBalanceAdjustmentInitData> response = new CollectionResponse<>();
		if (role.equals("PRODUCER_ROLE")) {
			CollectionResponse.Links<ProducerBalanceAdjustmentInitData> _links = new CollectionResponse.Links<>();
			response.set_links(_links);
			_links.setSelf(simplifyLink(linkTo(
					methodOn(ProducerAdjustmentsControllerImpl.class).getProducerBalanceAdjustmentInitData(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE)));
		} else if (role.equals("CSR_ROLE")) {
			CollectionResponse.Links<ProducerBalanceAdjustmentInitData> _links = new CollectionResponse.Links<>();
			response.set_links(_links);
			_links.setSelf(simplifyLink(linkTo(
					methodOn(ProducerAdjustmentsControllerImpl.class).getProducerBalanceAdjustmentInitData(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE)));
		} else if (role.equals("POLICYADMIN_ROLE")) {
			CollectionResponse.Links<ProducerBalanceAdjustmentInitData> _links = new CollectionResponse.Links<>();
			response.set_links(_links);
			_links.setSelf(simplifyLink(linkTo(methodOn(ProducerAdjustmentsControllerImpl.class)
					.getProducerBalanceAdjustmentInitDataForAdmin(producerId)).withRel(IanaLinkRelations.SELF_VALUE)));
		}
		return response;
	}

	@PostMapping(value = "/producers/{producerId}/balance-adjustment", produces = {
			MediaTypes.HAL_JSON_VALUE }, consumes = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Add Producer Balance Adjustment")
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
	public @ResponseBody ResponseEntity<RestOutput> addProducerBalAdj(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,

			@RequestBody ProducerBalanceAdjustmentInput producerBalAdjInput) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerAdjustmentsControllerImpl.class).addProducerBalAdj(producerId, null))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			return addProducerBalAdj(restParam, producerBalAdjInput, producerId, href, producer);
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

	private ResponseEntity<RestOutput> addProducerBalAdj(RestServiceParam restParam,
			ProducerBalanceAdjustmentInput producerBalAdjInput, String encryptedProducerId, String href, String role)
			throws RestServiceException, BusinessException, ParseException {
		ProducerId decryptedProducerKey = new ProducerId(encryptedProducerId);
		String decryptedCompanyCode = decryptedProducerKey.getCompanyCode();
		String decryptedProducerId = DAOUtils.getJustifiedString(decryptedProducerKey.getProducerId(), 10);
		boolean status = producerAdjustmentsService.addProducerBalAdjustmentRecord(restParam, producerBalAdjInput,
				decryptedCompanyCode, decryptedProducerId);
		RestOutput response = new RestOutput();
		List<String> messages = new ArrayList<>();
		if (status) {
			messages.add("Transaction Processed successfully");
			response.set_messages(messages);
			if (role == "CSR_ROLE") {
				response.add(
						linkTo(methodOn(ProducerAdjustmentsControllerImpl.class).addProducerBalAdj(encryptedProducerId,
								producerBalAdjInput)).withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(methodOn(ProducerAdjustmentsControllerImpl.class)
						.getProducerBalanceAdjustmentInitData(encryptedProducerId)).withRel("get"));
			} else if (role == "PRODUCER_ROLE") {
				response.add(
						linkTo(methodOn(ProducerAdjustmentsControllerImpl.class).addProducerBalAdj(encryptedProducerId,
								producerBalAdjInput)).withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(methodOn(ProducerAdjustmentsControllerImpl.class)
						.getProducerBalanceAdjustmentInitData(encryptedProducerId)).withRel("get"));
			} else if (role == "POLICYADMIN_ROLE") {
				response.add(linkTo(methodOn(ProducerAdjustmentsControllerImpl.class)
						.addProducerBalAdjForAdmin(encryptedProducerId, producerBalAdjInput))
								.withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(methodOn(ProducerAdjustmentsControllerImpl.class)
						.getProducerBalanceAdjustmentInitData(encryptedProducerId)).withRel("get"));
			}
			return new ResponseEntity<>(response, HttpStatus.CREATED);
		} else {
			messages.add("Fail To Add Producer Balance Adjustment Record");
			response.set_messages(messages);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
	}

	@GetMapping(value = "/producers/{producerId}/pending-events/balance-adjustment", produces = {
			MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch the Producer Balance Adjustment Details From Pending Events")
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
	
	public @ResponseBody ResponseEntity<CollectionResponse<ProducerBalanceAdjustment>> getProducerBalanceAdjDataFromPendingEvents(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId){

		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerAdjustmentsControllerImpl.class)
					.getProducerBalanceAdjDataFromPendingEvents(producerId)).withRel(IanaLinkRelations.SELF_VALUE)
							.getHref();
			CollectionResponse<ProducerBalanceAdjustment> response = fetchProducerBalanceAdjustmentDataFromPendingEvents(
					restParam, producerId, href, producer);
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

	private CollectionResponse<ProducerBalanceAdjustment> fetchProducerBalanceAdjustmentDataFromPendingEvents(
			RestServiceParam restParam, String producerId, String href, String role)
			throws BusinessException, ClassNotFoundException, IOException {

		ProducerBalanceAdjPendingEventResponse producerBalAdjCAJData = null;
		ProducerId decrypt = new ProducerId(producerId);
		String decryptCompanyCode = decrypt.getCompanyCode();
		String decryptProducerId = DAOUtils.getJustifiedString(decrypt.getProducerId(), 10);
		producerBalAdjCAJData = producerAdjustmentsService.getProducerBalanceAdjDataFromPendingEvents(restParam,
				decryptCompanyCode, decryptProducerId);
		List<CollectionItem<ProducerBalanceAdjustment>> items = new ArrayList<>();
		List<ProducerBalanceAdjustment> producerBalAdjCAJList = new ArrayList<>();
		producerBalAdjCAJList.addAll(producerBalAdjCAJData.getProdBalAdjList());
		CollectionResponse<ProducerBalanceAdjustment> response = null;

		if (role.equals("CSR_ROLE")) {
			if (producerBalAdjCAJList != null) {
				for (ProducerBalanceAdjustment producerBalAdjCAJRec : producerBalAdjCAJList) {
					CollectionItem<ProducerBalanceAdjustment> item = new CollectionItem<>();
					item.setSummary(producerBalAdjCAJRec);
					items.add(item);
				}
			}
			response = buildProducerBalAdjInfoCollectionWrapper(producerId, role);
			response.set_count(Integer.valueOf(items.size()));
			Links<ProducerBalanceAdjustment> links = response.get_links();
			links.setItem(items);
		} else if (role.equals("PRODUCER_ROLE")) {
			if (producerBalAdjCAJList != null) {
				for (ProducerBalanceAdjustment producerBalAdjCAJRec : producerBalAdjCAJList) {
					CollectionItem<ProducerBalanceAdjustment> item = new CollectionItem<>();
					item.setSummary(producerBalAdjCAJRec);
					items.add(item);
				}
			}
			response = buildProducerBalAdjInfoCollectionWrapper(producerId, role);
			response.set_count(Integer.valueOf(items.size()));
			Links<ProducerBalanceAdjustment> links = response.get_links();
			links.setItem(items);
		} else if (role.equals("POLICYADMIN_ROLE")) {
			if (producerBalAdjCAJList != null) {
				for (ProducerBalanceAdjustment producerBalAdjCAJRec : producerBalAdjCAJList) {
					CollectionItem<ProducerBalanceAdjustment> item = new CollectionItem<>();
					item.setSummary(producerBalAdjCAJRec);
					items.add(item);
				}
			}
			response = buildProducerBalAdjInfoCollectionWrapper(producerId, role);
			response.set_count(Integer.valueOf(items.size()));
			Links<ProducerBalanceAdjustment> links = response.get_links();
			links.setItem(items);
		}
		return response;
	}

	public CollectionResponse<ProducerBalanceAdjustment> buildProducerBalAdjInfoCollectionWrapper(String producerId,
			String role) {
		CollectionResponse<ProducerBalanceAdjustment> response = new CollectionResponse<>();
		if (role.equals("PRODUCER_ROLE")) {
			CollectionResponse.Links<ProducerBalanceAdjustment> _links = new CollectionResponse.Links<>();
			response.set_links(_links);
			_links.setSelf(simplifyLink(linkTo(methodOn(ProducerAdjustmentsControllerImpl.class)
					.getProducerBalanceAdjDataFromPendingEvents(producerId)).withRel(IanaLinkRelations.SELF_VALUE)));
		} else if (role.equals("CSR_ROLE")) {
			CollectionResponse.Links<ProducerBalanceAdjustment> _links = new CollectionResponse.Links<>();
			response.set_links(_links);
			_links.setSelf(simplifyLink(linkTo(methodOn(ProducerAdjustmentsControllerImpl.class)
					.getProducerBalanceAdjDataFromPendingEvents(producerId)).withRel(IanaLinkRelations.SELF_VALUE)));
		} else if (role.equals("POLICYADMIN_ROLE")) {
			CollectionResponse.Links<ProducerBalanceAdjustment> _links = new CollectionResponse.Links<>();
			response.set_links(_links);
			_links.setSelf(simplifyLink(linkTo(methodOn(ProducerAdjustmentsControllerImpl.class)
					.getProducerBalanceAdjDataFromPendingEventsForAdmin(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE)));
		}
		return response;
	}

	@PostMapping(value = "/producers/{producerId}/pre-calc-adjustment", produces = {
			MediaTypes.HAL_JSON_VALUE }, consumes = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Add Producer Pre Calc Adjustment")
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
	public @ResponseBody ResponseEntity<RestOutput> addProducerPreCalcAdjustmentRecord(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,

			@RequestBody ProducerPreCalcAdjustmentInput producerPreCalcAdjustmentInput) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerAdjustmentsControllerImpl.class).addProducerBalAdj(producerId, null))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			return addProducerPreCalcAdj(restParam, producerPreCalcAdjustmentInput, producerId, href, producer);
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

	private ResponseEntity<RestOutput> addProducerPreCalcAdj(RestServiceParam restParam,
			ProducerPreCalcAdjustmentInput producerPreCalcAdjustmentInput, String encryptedProducerId, String href,
			String role) throws RestServiceException, BusinessException, ParseException {
		ProducerId decryptedProducerKey = new ProducerId(encryptedProducerId);
		String decryptedCompanyCode = decryptedProducerKey.getCompanyCode();
		String decryptedProducerId = DAOUtils.getJustifiedString(decryptedProducerKey.getProducerId(), 10);
		boolean status = producerAdjustmentsService.addProducerPreCalcAdjustmentRecord(restParam,
				producerPreCalcAdjustmentInput, decryptedCompanyCode, decryptedProducerId);
		RestOutput response = new RestOutput();
		List<String> messages = new ArrayList<>();
		if (status) {
			messages.add("Transaction Processed successfully");
			response.set_messages(messages);
			if (role == "CSR_ROLE") {
				response.add(linkTo(methodOn(ProducerAdjustmentsControllerImpl.class)
						.addProducerPreCalcAdjustmentRecord(encryptedProducerId, producerPreCalcAdjustmentInput))
								.withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(methodOn(ProducerAdjustmentsControllerImpl.class)
						.getProducerPreCalcAdjDataFromPendingEvents(encryptedProducerId)).withRel("get"));
			} else if (role == "PRODUCER_ROLE") {
				response.add(linkTo(methodOn(ProducerAdjustmentsControllerImpl.class)
						.addProducerPreCalcAdjustmentRecord(encryptedProducerId, producerPreCalcAdjustmentInput))
								.withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(methodOn(ProducerAdjustmentsControllerImpl.class)
						.getProducerPreCalcAdjDataFromPendingEvents(encryptedProducerId)).withRel("get"));
			} else if (role == "POLICYADMIN_ROLE") {
				response.add(linkTo(
						methodOn(ProducerAdjustmentsControllerImpl.class).addProducerPreCalcAdjustmentRecordForAdmin(
								encryptedProducerId, producerPreCalcAdjustmentInput))
										.withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(methodOn(ProducerAdjustmentsControllerImpl.class)
						.getProducerPreCalcAdjDataFromPendingEventsForAdmin(encryptedProducerId)).withRel("get"));
			}
			return new ResponseEntity<>(response, HttpStatus.CREATED);
		} else {
			messages.add("Fail To Add Producer Pre Calc Adjustment Record");
			response.set_messages(messages);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
	}

	@PostMapping(value = "admin/producer/{producerId}/balance-adjustment", produces = {
			MediaTypes.HAL_JSON_VALUE }, consumes = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Add Producer Balance Adjustment For Policy Admin")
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
	public @ResponseBody ResponseEntity<RestOutput> addProducerBalAdjForAdmin(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,

			@RequestBody ProducerBalanceAdjustmentInput producerBalAdjInput) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerAdjustmentsControllerImpl.class).addProducerBalAdj(producerId, null))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			return addProducerBalAdj(restParam, producerBalAdjInput, producerId, href, policyadmin);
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

	@GetMapping(value = "admin/producer/{producerId}/balance-adjustment-init", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch the producer Balance Adjustment Details For Policy Admin")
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
	
	public @ResponseBody ResponseEntity<CollectionResponse<ProducerBalanceAdjustmentInitData>> getProducerBalanceAdjustmentInitDataForAdmin(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId){

		try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerAdjustmentsControllerImpl.class).getProducerBalanceAdjustmentInitData(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			CollectionResponse<ProducerBalanceAdjustmentInitData> response = fetchProducerBalanceAdjustmentRecords(
					restParam, producerId, href, policyadmin);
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

	@GetMapping(value = "admin/producer/{producerId}/pending-events/balance-adjustment", produces = {
			MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch the Producer Balance Adjustment Details From Pending Events For Policy Admin")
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
	public @ResponseBody ResponseEntity<CollectionResponse<ProducerBalanceAdjustment>> getProducerBalanceAdjDataFromPendingEventsForAdmin(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId){

			try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerAdjustmentsControllerImpl.class)
					.getProducerBalanceAdjDataFromPendingEvents(producerId)).withRel(IanaLinkRelations.SELF_VALUE)
							.getHref();
			CollectionResponse<ProducerBalanceAdjustment> response = fetchProducerBalanceAdjustmentDataFromPendingEvents(
					restParam, producerId, href, policyadmin);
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

	@GetMapping(value = "/producers/{producerId}/pending-events/pre-Calc-adjustment", produces = {
			MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch the Producer Pre Calculated Adjustment Details From Pending Events")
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
	public @ResponseBody ResponseEntity<CollectionResponse<ProducerPreCalcAdjustment>> getProducerPreCalcAdjDataFromPendingEvents(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId){

		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerAdjustmentsControllerImpl.class)
					.getProducerPreCalcAdjDataFromPendingEvents(producerId)).withRel(IanaLinkRelations.SELF_VALUE)
							.getHref();
			CollectionResponse<ProducerPreCalcAdjustment> response = fetchProducerPreCalcAdjustmentDataFromPendingEvents(
					restParam, producerId, href, producer);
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

	private CollectionResponse<ProducerPreCalcAdjustment> fetchProducerPreCalcAdjustmentDataFromPendingEvents(
			RestServiceParam restParam, String producerId, String href, String role)
			throws BusinessException, ClassNotFoundException, IOException {

		ProducerPreCalcAdjustmentPendingEventResponse producerPreCalcData = null;
		ProducerId decrypt = new ProducerId(producerId);
		String decryptCompanyCode = decrypt.getCompanyCode();
		String decryptProducerId = DAOUtils.getJustifiedString(decrypt.getProducerId(), 10);
		producerPreCalcData = producerAdjustmentsService.getProducerPreCalcAdjDataFromPendingEvents(restParam,
				decryptCompanyCode, decryptProducerId);
		List<CollectionItem<ProducerPreCalcAdjustment>> items = new ArrayList<>();
		List<ProducerPreCalcAdjustment> producerPreCalcList = new ArrayList<>();
		producerPreCalcList.addAll(producerPreCalcData.getProdPreCalcAdjList());
		CollectionResponse<ProducerPreCalcAdjustment> response = null;

		if (role.equals("CSR_ROLE")) {
			if (producerPreCalcList != null) {
				for (ProducerPreCalcAdjustment producerPreCalcRec : producerPreCalcList) {
					CollectionItem<ProducerPreCalcAdjustment> item = new CollectionItem<>();
					item.setSummary(producerPreCalcRec);
					items.add(item);
				}
			}
			response = buildProducerPreCalcAdjInfoCollectionWrapper(producerId, role);
			response.set_count(Integer.valueOf(items.size()));
			Links<ProducerPreCalcAdjustment> links = response.get_links();
			links.setItem(items);
		} else if (role.equals("PRODUCER_ROLE")) {
			if (producerPreCalcList != null) {
				for (ProducerPreCalcAdjustment producerPreCalcRec : producerPreCalcList) {
					CollectionItem<ProducerPreCalcAdjustment> item = new CollectionItem<>();
					item.setSummary(producerPreCalcRec);
					items.add(item);
				}
			}
			response = buildProducerPreCalcAdjInfoCollectionWrapper(producerId, role);
			response.set_count(Integer.valueOf(items.size()));
			Links<ProducerPreCalcAdjustment> links = response.get_links();
			links.setItem(items);
		} else if (role.equals("POLICYADMIN_ROLE")) {
			if (producerPreCalcList != null) {
				for (ProducerPreCalcAdjustment producerPreCalcRec : producerPreCalcList) {
					CollectionItem<ProducerPreCalcAdjustment> item = new CollectionItem<>();
					item.setSummary(producerPreCalcRec);
					items.add(item);
				}
			}
			response = buildProducerPreCalcAdjInfoCollectionWrapper(producerId, role);
			response.set_count(Integer.valueOf(items.size()));
			Links<ProducerPreCalcAdjustment> links = response.get_links();
			links.setItem(items);
		}
		return response;
	}

	public CollectionResponse<ProducerPreCalcAdjustment> buildProducerPreCalcAdjInfoCollectionWrapper(String producerId,
			String role) {
		CollectionResponse<ProducerPreCalcAdjustment> response = new CollectionResponse<>();
		if (role.equals("PRODUCER_ROLE")) {
			CollectionResponse.Links<ProducerPreCalcAdjustment> _links = new CollectionResponse.Links<>();
			response.set_links(_links);
			_links.setSelf(simplifyLink(linkTo(methodOn(ProducerAdjustmentsControllerImpl.class)
					.getProducerPreCalcAdjDataFromPendingEvents(producerId)).withRel(IanaLinkRelations.SELF_VALUE)));
		} else if (role.equals("CSR_ROLE")) {
			CollectionResponse.Links<ProducerPreCalcAdjustment> _links = new CollectionResponse.Links<>();
			response.set_links(_links);
			_links.setSelf(simplifyLink(linkTo(methodOn(ProducerAdjustmentsControllerImpl.class)
					.getProducerPreCalcAdjDataFromPendingEvents(producerId)).withRel(IanaLinkRelations.SELF_VALUE)));
		} else if (role.equals("POLICYADMIN_ROLE")) {
			CollectionResponse.Links<ProducerPreCalcAdjustment> _links = new CollectionResponse.Links<>();
			response.set_links(_links);
			_links.setSelf(simplifyLink(linkTo(methodOn(ProducerAdjustmentsControllerImpl.class)
					.getProducerPreCalcAdjDataFromPendingEventsForAdmin(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE)));
		}
		return response;
	}

	@PostMapping(value = "/admin/{producerId}/pre-calc-adjustment", produces = {
			MediaTypes.HAL_JSON_VALUE }, consumes = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Add Producer Pre Calc Adjustment For Policy Admin")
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
	public @ResponseBody ResponseEntity<RestOutput> addProducerPreCalcAdjustmentRecordForAdmin(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,

			@RequestBody ProducerPreCalcAdjustmentInput producerPreCalcAdjustmentInput) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerAdjustmentsControllerImpl.class)
					.addProducerPreCalcAdjustmentRecordForAdmin(producerId, null)).withRel(IanaLinkRelations.SELF_VALUE)
							.getHref();
			return addProducerPreCalcAdj(restParam, producerPreCalcAdjustmentInput, producerId, href, policyadmin);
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

	@GetMapping(value = "/admin/{producerId}/pending-events/pre-Calc-adjustment", produces = {
			MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch the Producer Pre Calculated Adjustment Details From Pending Events For Policy Admin")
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
	public @ResponseBody ResponseEntity<CollectionResponse<ProducerPreCalcAdjustment>> getProducerPreCalcAdjDataFromPendingEventsForAdmin(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId){

		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerAdjustmentsControllerImpl.class)
					.getProducerPreCalcAdjDataFromPendingEventsForAdmin(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			CollectionResponse<ProducerPreCalcAdjustment> response = fetchProducerPreCalcAdjustmentDataFromPendingEvents(
					restParam, producerId, href, policyadmin);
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
