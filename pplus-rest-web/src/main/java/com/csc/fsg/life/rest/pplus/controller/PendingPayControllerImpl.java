package com.csc.fsg.life.rest.pplus.controller;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.IanaLinkRelations;
import org.springframework.hateoas.MediaTypes;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.csc.fsg.life.rest.exception.ErrorDetails;
import com.csc.fsg.life.rest.exception.InternalServerErrorException;
import com.csc.fsg.life.rest.exception.RestServiceException;
import com.csc.fsg.life.rest.model.CollectionItem;
import com.csc.fsg.life.rest.model.CollectionResponse;
import com.csc.fsg.life.rest.model.CollectionResponse.Links;
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.csc.fsg.life.rest.param.SearchParam;
import com.csc.fsg.life.rest.pplus.id.ProducerId;
import com.csc.fsg.life.rest.pplus.model.Payment;
import com.csc.fsg.life.rest.pplus.response.PendingPayResponse;
import com.csc.fsg.life.rest.pplus.service.PendingPayRestService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

/* Modifications: ENH1332 */ 

@RestController
@RequestMapping(value = "")
@Tag(name = "PendingPay")
public class PendingPayControllerImpl extends PPlusBaseController implements PendingPayController {

	@Autowired
	private PendingPayRestService pendingPayService = null;
	
	@GetMapping(value = "/producers/{producerId}/payments", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch the pending payment of a Producer")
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
	
	public @ResponseBody ResponseEntity<CollectionResponse<Payment>> getPendingPayData (
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@Parameter(description = "Producer Type", required = false) @RequestParam(value = "producerType", required = false) String producerType,
			@Parameter(description = "Pay Hold Indicator", required = true) @RequestParam(value = "payHoldIndicator", required = true) String payHoldIndicator,
			@Parameter(description = "Date Based On", required = false) @RequestParam(value = "dateBasedOn", required = false) String dateBasedOn,
			@Parameter(description = "Start Date", required = false) @RequestParam(value = "startDate", required = false) String startDate,
			@Parameter(description = "End Date", required = false) @RequestParam(value = "endDate", required = false) String endDate,
			@Parameter(description = "Policy Number", required = false) @RequestParam(value = "policyNumber", required = false) String policyNumber)
	{
	try {
			RestServiceParam restParam = init();
			SearchParam searchParam = buildPendingPaySearchParam(producerType, policyNumber, payHoldIndicator,
					dateBasedOn, startDate, endDate);
			
			ProducerId decryptedCompCodeProdId = new ProducerId(producerId);
			PendingPayResponse pendingPayRes = pendingPayService.getPendingPayData(restParam, decryptedCompCodeProdId.getCompanyCode(),
					decryptedCompCodeProdId.getProducerId(), searchParam);
			List<CollectionItem<Payment>> items = new ArrayList<>();
			List<Payment> pamentRecords = pendingPayRes.getPayments();
			if (pendingPayRes != null) {
				for (Payment paymentRecord : pamentRecords) {
					CollectionItem<Payment> item = new CollectionItem<>();
					item.setSummary(paymentRecord);
					items.add(item);
				}
			}
			CollectionResponse<Payment> response = buildPaymentInfoCollectionWrapper(producerId);
			response.set_count(Integer.valueOf(items.size()));
			Links<Payment> links = response.get_links();
			links.setItem(items);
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
	
	private CollectionResponse<Payment> buildPaymentInfoCollectionWrapper(String producerId) {
		CollectionResponse<Payment> response = new CollectionResponse<>();
		CollectionResponse.Links<Payment> _links = new CollectionResponse.Links<>();
		response.set_links(_links);
		_links.setSelf(simplifyLink(
				linkTo(methodOn(PendingPayControllerImpl.class).getPendingPayData(producerId, "", "", "", "", "", ""))
						.withRel(IanaLinkRelations.SELF_VALUE)));
		return response;
	}

	private SearchParam buildPendingPaySearchParam(String producerType, String policyNumber, String payHoldIndicator,
			String dateBasedOn, String startDate, String endDate) {
		SearchParam param = new SearchParam();
		param.setProducerType(producerType);
		param.setPolicyNumber(policyNumber);
		param.setPayHoldIndicator(payHoldIndicator);
		param.setDateBasedOn(dateBasedOn);
		param.setStartDate(startDate);
		param.setEndDate(endDate);
		
		return param;
	}
	
}
