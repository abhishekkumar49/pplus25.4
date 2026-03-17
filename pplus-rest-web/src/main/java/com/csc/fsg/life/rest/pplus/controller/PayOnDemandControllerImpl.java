package com.csc.fsg.life.rest.pplus.controller;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.IanaLinkRelations;
import org.springframework.hateoas.MediaTypes;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.rest.exception.ErrorDetails;
import com.csc.fsg.life.rest.exception.InternalServerErrorException;
import com.csc.fsg.life.rest.exception.RestServiceException;
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.csc.fsg.life.rest.pplus.id.ProducerId;
import com.csc.fsg.life.rest.pplus.model.PotentialCompensationRecord;
import com.csc.fsg.life.rest.pplus.model.PotentialCompensationResource;
import com.csc.fsg.life.rest.pplus.model.RestOutput;
import com.csc.fsg.life.rest.pplus.service.PayOnDemandRestService;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

/* Modifications: ENH1332 */

@RestController
@RequestMapping(value = "")
@Tag(name = "PayOnDemand")
public class PayOnDemandControllerImpl extends PPlusBaseController implements PayOnDemandController {

	@Autowired
	private PayOnDemandRestService payOnDemandRestService;
	
	@GetMapping(value = "/producers/{producerId}/pod", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch the producer summary")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Success", content = {
			@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = PotentialCompensationResource.class)) }),
			@ApiResponse(responseCode = "400", description = "Bad Request", content = {
					@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
			@ApiResponse(responseCode = "401", description = "Unauthorized", content = {
					@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
			@ApiResponse(responseCode = "404", description = "Not Found", content = {
					@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
			@ApiResponse(responseCode = "500", description = "Internal Server Error", content = {
					@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }) })
	public @ResponseBody ResponseEntity<PotentialCompensationResource> getPotentialCompensationByProducerId(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId){
		try {
			ProducerId prodId=new ProducerId(producerId);
			RestServiceParam restParam = init();
			PotentialCompensationResource res = payOnDemandRestService.getPotentialCompensationByProducerId(restParam, prodId.getCompanyCode(), prodId.getProducerId());
			res.add(
					linkTo(methodOn(PayOnDemandControllerImpl.class).getPotentialCompensationByProducerId(producerId))
					.withRel(IanaLinkRelations.SELF_VALUE));
			res.add(
					linkTo(methodOn(PayOnDemandControllerImpl.class).addPotentialCompensation(producerId,null))
					.withRel("add"));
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


	
	@PutMapping(value = "/producers/{producerId}/pod", produces = { MediaTypes.HAL_JSON_VALUE } ,
			 consumes={MediaTypes.HAL_JSON_VALUE})
	@Operation(summary = "Add the producer POD")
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
	public @ResponseBody ResponseEntity<RestOutput> addPotentialCompensation(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody PotentialCompensationRecord potentialCompensationRecord) {
		try {
			RestServiceParam restParam = init();
			RestOutput response = new RestOutput();
			ProducerId decryptedProducerKey = new ProducerId(producerId);
			String decryptedCompanyCode = decryptedProducerKey.getCompanyCode();
			String decryptedProducerId = DAOUtils.getJustifiedString(decryptedProducerKey.getProducerId(), 10);
			boolean status = payOnDemandRestService.addPayOnDemand(restParam, decryptedCompanyCode, decryptedProducerId, potentialCompensationRecord);
			List<String> messages = new ArrayList<>();
			if (status) {
				messages.add("Producer POD Added successfully");
				response.set_messages(messages);
				response.add(
						linkTo(methodOn(PayOnDemandControllerImpl.class).addPotentialCompensation(producerId, null))
								.withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(
						methodOn(PayOnDemandControllerImpl.class).getPotentialCompensationByProducerId(producerId))
								.withRel("add"));
				return new ResponseEntity<>(response, HttpStatus.OK);
			} else {
				messages.add("Failed to add producer POD");
				response.set_messages(messages);
				return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
			}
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
