package com.csc.fsg.life.rest.pplus.controller;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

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
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.rest.exception.ErrorDetails;
import com.csc.fsg.life.rest.exception.InternalServerErrorException;
import com.csc.fsg.life.rest.exception.RestServiceException;
import com.csc.fsg.life.rest.model.CollectionItem;
import com.csc.fsg.life.rest.model.CollectionResponse;
import com.csc.fsg.life.rest.model.CollectionResponse.Links;
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.csc.fsg.life.rest.pplus.id.ProducerId;
import com.csc.fsg.life.rest.pplus.model.ProducerContract;
import com.csc.fsg.life.rest.pplus.model.ProducerContractAddInput;
import com.csc.fsg.life.rest.pplus.model.ProducerContractDeleteInput;
import com.csc.fsg.life.rest.pplus.model.ProducerContractUpdate;
import com.csc.fsg.life.rest.pplus.model.RestOutput;
import com.csc.fsg.life.rest.pplus.response.ContractResponse;
import com.csc.fsg.life.rest.pplus.service.ProducerContractRestService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

/* Modifications : ENH1359 */

@RestController
@RequestMapping(value = "")
@Tag(name = "Producer Contract")

public class ProducerContractControllerImpl  extends PPlusBaseController implements ProducerContractController {
	
	@Autowired
	private ProducerContractRestService contractsService = null;
	private final String csr = "CSR_ROLE";
	private final String producer = "PRODUCER_ROLE";

	@PostMapping(value = "/producers/{producerId}/producer-contract", produces = {
			MediaTypes.HAL_JSON_VALUE }, consumes = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Add Producer Contract")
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
	public @ResponseBody ResponseEntity<RestOutput> addProducerContract(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody(required = true) ProducerContractAddInput producerContractInput) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerContractControllerImpl.class).addProducerContract(producerId, null))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			ResponseEntity<RestOutput> response = addProducerContractRecord(restParam, producerContractInput,
					producerId, href, producer);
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

	private ResponseEntity<RestOutput> addProducerContractRecord(RestServiceParam restParam,
			ProducerContractAddInput producerContractInput, String encryptedProducerId, String href, String role)
			throws RestServiceException, BusinessException {
		ProducerId decryptedProducerKey = new ProducerId(encryptedProducerId);
		String decryptedCompanyCode = decryptedProducerKey.getCompanyCode();
		String decryptedProducerId = DAOUtils.getJustifiedString(decryptedProducerKey.getProducerId(), 10);
		boolean status = contractsService.addProducerContract(restParam, producerContractInput, decryptedCompanyCode,
				decryptedProducerId);
		RestOutput response = new RestOutput();
		List<String> messages = new ArrayList<>();
		if (status) {
			messages.add("Transaction Processed successfully");
			response.set_messages(messages);
			if (role == "PRODUCER_ROLE") {
				response.add(linkTo(
						methodOn(ProducerContractControllerImpl.class).addProducerContract(encryptedProducerId, null))
								.withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(methodOn(ProducerContractControllerImpl.class)
						.deleteProducerContract(encryptedProducerId, null)).withRel(IanaLinkRelations.SELF_VALUE));
			} else if (role.equals("CSR_ROLE")) {
				response.add(linkTo(methodOn(ProducerContractControllerImpl.class)
						.addProducerContractForCSR(encryptedProducerId, null)).withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(methodOn(ProducerContractControllerImpl.class)
						.deleteProducerContract(encryptedProducerId, null)).withRel(IanaLinkRelations.SELF_VALUE));
			}
			return new ResponseEntity<>(response, HttpStatus.CREATED);
		} else {
			messages.add("Fail To Add Contract ");
			response.set_messages(messages);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
	}
	
	@DeleteMapping(value = "/producers/{producerId}/producer-contract", produces = { MediaTypes.HAL_JSON_VALUE }, consumes = {
			MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Delete Producer Contract")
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
	public ResponseEntity<RestOutput> deleteProducerContract(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,
			@RequestBody ProducerContractDeleteInput contractDeleteInput) {
		try {
			RestServiceParam restParam = init();
			return deleteContract(restParam, producerId, contractDeleteInput, producer);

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

	private ResponseEntity<RestOutput> deleteContract(RestServiceParam restParam, String producerId,
			ProducerContractDeleteInput contractDeleteInput, String role)
			throws RestServiceException, BusinessException {
		ProducerId decryptedProducerKey = new ProducerId(producerId);
		String decryptedCompanyCode = decryptedProducerKey.getCompanyCode();
		String decryptedProducerId = DAOUtils.getJustifiedString(decryptedProducerKey.getProducerId(), 10);
		RestOutput response = new RestOutput();
		List<String> messages = new ArrayList<>();
		boolean status = contractsService.deleteContract(restParam, decryptedCompanyCode, decryptedProducerId,
				contractDeleteInput);

		if (status) {
			messages.add("Producer Contract Deleted successfully");
			response.set_messages(messages);
			if (role == "CSR_ROLE") {
				response.add(
						linkTo(methodOn(ProducerContractControllerImpl.class).deleteProducerContractForCSR(producerId, null))
								.withRel(IanaLinkRelations.SELF_VALUE));
				response.add(
						linkTo(methodOn(ProducerContractControllerImpl.class).addProducerContractForCSR(producerId, null))
								.withRel("add"));
			}
			if (role == "PRODUCER_ROLE") {
				response.add(
						linkTo(methodOn(ProducerContractControllerImpl.class).deleteProducerContract(producerId, null))
								.withRel(IanaLinkRelations.SELF_VALUE));
				response.add(
						linkTo(methodOn(ProducerContractControllerImpl.class).addProducerContract(producerId, null))
								.withRel("add"));
			}
			return new ResponseEntity<>(response, HttpStatus.OK);
		} else {
			messages.add("Fail To Delete Producer Contract");
			response.set_messages(messages);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
	}
	
	@GetMapping(value = "/producers/{producerId}/producer-contract", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch the Contract details of a Producer")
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
	public @ResponseBody ResponseEntity<CollectionResponse<ProducerContract>> getProducerContractData(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId){
		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerContractControllerImpl.class).getProducerContractData(producerId))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			CollectionResponse<ProducerContract> response = fetchContractData(restParam, producerId, href, producer);

			HttpHeaders headers = new HttpHeaders();
			return ResponseEntity.ok().headers(headers).body(response);

		} catch (RestServiceException e) {
			e.printStackTrace();
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			String errorMessage = buildErrorMessage(e);
			if (errorMessage != null) {
				String[] arrStr = errorMessage.split(" ");
				if (arrStr[0].trim().equals("S888") || arrStr[0].trim().equals("S088"))
					errorMessage = "Agent ID does not exist";

				throw new InternalServerErrorException(errorMessage);
			} else
				throw new InternalServerErrorException(e);
		}
	}

	private CollectionResponse<ProducerContract> fetchContractData(RestServiceParam restParam, String producerId,
			String href, String role) throws BusinessException {
		ContractResponse contractResponse;
		ProducerId decryptedId = new ProducerId(producerId);
		String decryptedCompanyCode = decryptedId.getCompanyCode();
		String decryptedProducerId = DAOUtils.getJustifiedString(decryptedId.getProducerId(), 10);

		List<CollectionItem<ProducerContract>> items = new ArrayList<>();
		CollectionResponse<ProducerContract> response = null;

		if (role.equals("PRODUCER_ROLE")) {
			contractResponse = contractsService.getProducerContractData(restParam, decryptedCompanyCode,
					decryptedProducerId);
			List<ProducerContract> contractList = contractResponse.getContractList();
			for (ProducerContract contractRecord : contractList) {
				CollectionItem<ProducerContract> item = new CollectionItem<>();
				item.setSummary(contractRecord);
				items.add(item);
			}
			response = buildContractInfoCollectionWrapper(producerId, role);
			response.set_count(Integer.valueOf(items.size()));
			Links<ProducerContract> links = response.get_links();
			links.setItem(items);
		} else if (role.equals("CSR_ROLE")) {
			contractResponse = contractsService.getProducerContractData(restParam, decryptedCompanyCode,
					decryptedProducerId);
			List<ProducerContract> contractList = contractResponse.getContractList();
			for (ProducerContract contractRecord : contractList) {
				CollectionItem<ProducerContract> item = new CollectionItem<>();
				item.setSummary(contractRecord);
				items.add(item);
			}
			response = buildContractInfoCollectionWrapper(producerId, role);
			response.set_count(Integer.valueOf(items.size()));
			Links<ProducerContract> links = response.get_links();
			links.setItem(items);
		}
		return response;
	}

	public CollectionResponse<ProducerContract> buildContractInfoCollectionWrapper(String producerId, String role) {
		CollectionResponse<ProducerContract> response = new CollectionResponse<>();
		if (role.equals("PRODUCER_ROLE")) {
			CollectionResponse.Links<ProducerContract> _links = new CollectionResponse.Links<>();
			response.set_links(_links);
			_links.setSelf(simplifyLink(
					linkTo(methodOn(ProducerContractControllerImpl.class).getProducerContractData(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE)));
		} else if (role.equals("CSR_ROLE")) {
			CollectionResponse.Links<ProducerContract> _links = new CollectionResponse.Links<>();
			response.set_links(_links);
			_links.setSelf(simplifyLink(
					linkTo(methodOn(ProducerContractControllerImpl.class).getProducerContractDataForCSR(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE)));
		}
		return response;
	}
	
	@PatchMapping(value = "/producers/{producerId}/producer-contract", produces = {
			MediaTypes.HAL_JSON_VALUE }, consumes = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Update the Contract details of a Producer")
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
	public @ResponseBody ResponseEntity<RestOutput> updateProducerContract(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody ProducerContractUpdate producerContractUpdate) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerContractControllerImpl.class).updateProducerContract(producerId, null))
							.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			return updateProducerContract(restParam, producerContractUpdate, producerId, href, producer);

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

	private ResponseEntity<RestOutput> updateProducerContract(RestServiceParam restParam,
			ProducerContractUpdate producerContractUpdate, String encryptedProducerId, String href, String role)
			throws RestServiceException, BusinessException, ParseException {
		ProducerId decryptedProducerKey = new ProducerId(encryptedProducerId);
		String decryptedCompanyCode = decryptedProducerKey.getCompanyCode();
		String decryptedProducerId = DAOUtils.getJustifiedString(decryptedProducerKey.getProducerId(), 10);
		boolean status = contractsService.updateProducerContractRecord(restParam, producerContractUpdate,
				decryptedCompanyCode, decryptedProducerId);
		RestOutput response = new RestOutput();
		List<String> messages = new ArrayList<>();
		if (status) {
			messages.add("Producer Contract Updated successfully");
			response.set_messages(messages);
			if (role == "CSR_ROLE") {
				response.add(linkTo(methodOn(ProducerContractControllerImpl.class)
						.updateProducerContractForCSR(encryptedProducerId, producerContractUpdate))
								.withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(
						methodOn(ProducerContractControllerImpl.class).getProducerContractDataForCSR(encryptedProducerId))
								.withRel("get"));
			} else if (role == "PRODUCER_ROLE") {
				response.add(linkTo(methodOn(ProducerContractControllerImpl.class)
						.updateProducerContract(encryptedProducerId, producerContractUpdate))
								.withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(
						methodOn(ProducerContractControllerImpl.class).getProducerContractData(encryptedProducerId))
								.withRel("get"));
			}
			return new ResponseEntity<>(response, HttpStatus.CREATED);
		} else {
			messages.add("Fail To Update Producer Contract");
			response.set_messages(messages);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
	}
	
	@PostMapping(value = "/producer/{producerId}/producer-contract", produces = {
			MediaTypes.HAL_JSON_VALUE }, consumes = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Add Producer Contract For CSR")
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
	public @ResponseBody ResponseEntity<RestOutput> addProducerContractForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody(required = true) ProducerContractAddInput producerContractInput) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerContractControllerImpl.class).addProducerContractForCSR(producerId, null))
							.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			ResponseEntity<RestOutput> response = addProducerContractRecord(restParam, producerContractInput,
					producerId, href, csr);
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
	
	@GetMapping(value = "/producer/{producerId}/producer-contract", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch the Contract details of a Producer For CSR")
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
	public @ResponseBody ResponseEntity<CollectionResponse<ProducerContract>> getProducerContractDataForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId){

		try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerContractControllerImpl.class).getProducerContractDataForCSR(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			CollectionResponse<ProducerContract> response = fetchContractData(restParam, producerId, href, csr);

			HttpHeaders headers = new HttpHeaders();
			return ResponseEntity.ok().headers(headers).body(response);

		} catch (RestServiceException e) {
			e.printStackTrace();
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			String errorMessage = buildErrorMessage(e);
			if (errorMessage != null) {
				String[] arrStr = errorMessage.split(" ");
				if (arrStr[0].trim().equals("S888") || arrStr[0].trim().equals("S088"))
					errorMessage = "Agent ID does not exist";

				throw new InternalServerErrorException(errorMessage);
			} else
				throw new InternalServerErrorException(e);
		}
	}
	
	@PatchMapping(value = "/producer/{producerId}/producer-contract", produces = {
			MediaTypes.HAL_JSON_VALUE }, consumes = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Update the Contract details of a Producer For CSR")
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
	public @ResponseBody ResponseEntity<RestOutput> updateProducerContractForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody ProducerContractUpdate producerContractUpdate) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerContractControllerImpl.class).updateProducerContractForCSR(producerId, null))
							.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			return updateProducerContract(restParam, producerContractUpdate, producerId, href, csr);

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
	
	@DeleteMapping(value = "/producer/{producerId}/producer-contract", produces = {
			MediaTypes.HAL_JSON_VALUE }, consumes = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Delete Producer Contract For CSR")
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
	public ResponseEntity<RestOutput> deleteProducerContractForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,
			@RequestBody ProducerContractDeleteInput contractDeleteInput) {
		try {
			RestServiceParam restParam = init();
			return deleteContract(restParam, producerId, contractDeleteInput, csr);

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
