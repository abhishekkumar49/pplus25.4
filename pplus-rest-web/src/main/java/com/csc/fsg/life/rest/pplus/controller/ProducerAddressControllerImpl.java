package com.csc.fsg.life.rest.pplus.controller;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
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
import org.springframework.web.bind.annotation.RequestMethod;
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
import com.csc.fsg.life.rest.options.OptionsConstants.OptionsParams;
import com.csc.fsg.life.rest.options.OptionsFactory;
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.csc.fsg.life.rest.pplus.id.AddressId;
import com.csc.fsg.life.rest.pplus.id.ProducerId;
import com.csc.fsg.life.rest.pplus.model.Address;
import com.csc.fsg.life.rest.pplus.model.ProducerAddressInput;
import com.csc.fsg.life.rest.pplus.model.RestOutput;
import com.csc.fsg.life.rest.pplus.response.ProducerAddressResponse;
import com.csc.fsg.life.rest.pplus.service.ProducerAddressRestService;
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
@Tag(name = "Producer Address")
public class ProducerAddressControllerImpl extends PPlusBaseController implements ProducerAddressController {

	@Autowired
	private ProducerAddressRestService producerAddressService = null;
	
	private final String csr = "CSR_ROLE";
	private final String producer = "PRODUCER_ROLE";

	@GetMapping(value = "/producer/{producerId}/addresses", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch the address details by Producer Id for CSR")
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
	public @ResponseBody ResponseEntity<CollectionResponse<Address>> getProducerAddressesForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId){

		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerAddressControllerImpl.class).getProducerAddresses(producerId))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			CollectionResponse<Address> response = fetchAddress(restParam, producerId, csr, href);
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
	
	@GetMapping(value = "/producers/{producerId}/addresses", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch the address details by Producer Id")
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
	public @ResponseBody ResponseEntity<CollectionResponse<Address>> getProducerAddresses(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId){

		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerAddressControllerImpl.class).getProducerAddresses(producerId))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			CollectionResponse<Address> response = fetchAddress(restParam, producerId, producer, href);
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
	
	public CollectionResponse<Address> buildContactInfoCollectionWrapper(String producerId, String role) {
		CollectionResponse<Address> response = new CollectionResponse<>();
		if (role == "PRODUCER_ROLE") {
			CollectionResponse.Links<Address> _links = new CollectionResponse.Links<>();
			response.set_links(_links);
			_links.setSelf(
					simplifyLink(linkTo(methodOn(ProducerAddressControllerImpl.class).getProducerAddresses(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE)));
			_links.setUp(simplifyLink(
					linkTo(methodOn(ProducerAddressControllerImpl.class).addProducerAddress(producerId, null))
							.withRel("add")));
		} else if (role == "CSR_ROLE") {
			CollectionResponse.Links<Address> _links = new CollectionResponse.Links<>();
			response.set_links(_links);
			_links.setSelf(simplifyLink(
					linkTo(methodOn(ProducerAddressControllerImpl.class).getProducerAddressesForCSR(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE)));
			_links.setUp(simplifyLink(
					linkTo(methodOn(ProducerAddressControllerImpl.class).addProducerAddressForCSR(producerId, null))
							.withRel("add")));
		}
		return response;
	}

	@PostMapping(value = "/producer/{producerId}/address", produces = { MediaTypes.HAL_JSON_VALUE }, consumes = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Add the producer address details for CSR")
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
	public @ResponseBody ResponseEntity<RestOutput> addProducerAddressForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,

			@RequestBody ProducerAddressInput producerAddress) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerAddressControllerImpl.class).addProducerAddressForCSR(producerId, null))
							.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			return addAddress(restParam, producerId, producerAddress, href, csr);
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
	
	
	@PostMapping(value = "/producers/{producerId}/address", produces = { MediaTypes.HAL_JSON_VALUE }, consumes = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Add the producer address details")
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
	public @ResponseBody ResponseEntity<RestOutput> addProducerAddress(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,

			@RequestBody ProducerAddressInput producerAddress) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerAddressControllerImpl.class).addProducerAddress(producerId, null))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			return addAddress(restParam, producerId, producerAddress, href, producer);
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

	@PatchMapping(value = "/producer/{producerId}/address", produces = { MediaTypes.HAL_JSON_VALUE }, consumes = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Update the producer address details for CSR")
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
	public @ResponseBody ResponseEntity<RestOutput> updateProducerAddressForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,

			@RequestBody ProducerAddressInput producerAddress) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerAddressControllerImpl.class).updateProducerAddressForCSR(producerId, null))
							.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			return updateAddress(restParam, producerId, producerAddress, href, csr);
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
	
	@PatchMapping(value = "/producers/{producerId}/address", produces = { MediaTypes.HAL_JSON_VALUE }, consumes = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Update the producer address details")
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
	public @ResponseBody ResponseEntity<RestOutput> updateProducerAddress(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,

			@RequestBody ProducerAddressInput producerAddress) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerAddressControllerImpl.class).updateProducerAddress(producerId, null))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			return updateAddress(restParam, producerId, producerAddress, href, producer);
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
	
	@DeleteMapping(value = "/producer/{producerId}/address/{addressId}", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Delete the producer address details for CSR")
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
	public @ResponseBody ResponseEntity<RestOutput> deleteProducerAddressForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,
			@Parameter(description = "Address Id", required = true) @PathVariable String addressId){
		try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerAddressControllerImpl.class).deleteProducerAddressForCSR(producerId, null))
							.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			return deleteAddress(restParam, producerId, addressId, href, csr);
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
	
	@DeleteMapping(value = "/producers/{producerId}/address/{addressId}", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Delete the producer address details")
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
	public @ResponseBody ResponseEntity<RestOutput> deleteProducerAddress(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@Parameter(description = "Address Id", required = true) @PathVariable String addressId){
		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerAddressControllerImpl.class).deleteProducerAddress(producerId, null))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			return  deleteAddress(restParam, producerId, addressId, href, producer);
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
	
	private CollectionResponse<Address> fetchAddress(RestServiceParam restParam, String producerId,
			String role, String href)
			throws RestServiceException, BusinessException, ClassNotFoundException, IOException {
		ProducerId decrypt = new ProducerId(producerId);
		String decryptCompanyCode = decrypt.getCompanyCode();
		String decryptProducerId = DAOUtils.getJustifiedString(decrypt.getProducerId(), 10);
		ProducerAddressResponse producerAddresses = producerAddressService.getProducerAddresses(restParam,
				decryptCompanyCode, decryptProducerId);
		List<CollectionItem<Address>> items = new ArrayList<>();
		List<Address> addresses = producerAddresses.getAddressList();
		CollectionResponse<Address> response = null;
		if ((role == "CSR_ROLE")) {
			if (addresses != null) {
				for (Address address : addresses) {
					CollectionItem<Address> item = new CollectionItem<>();
					AddressId encrypt = new AddressId(address.getAddressType().toString());
					address.add(linkTo(methodOn(ProducerAddressControllerImpl.class).deleteProducerAddress(producerId,
							encrypt.getEncryptedId())).withRel("delete"));
					address.add(linkTo(
							methodOn(ProducerAddressControllerImpl.class).updateProducerAddress(producerId, null))
									.withRel("update"));
					item.setSummary(address);
					items.add(item);
				}
			}
			response = buildContactInfoCollectionWrapper(producerId, role);
			response.set_count(Integer.valueOf(items.size()));
			Links<Address> links = response.get_links();
			links.setItem(items);
			OptionsFactory optionsFactory = new OptionsFactory(restParam, href,
					Arrays.asList(RequestMethod.GET.name(), RequestMethod.POST.name()), Arrays.asList(null, null),
					Arrays.asList(Address.class, Address.class),
					Arrays.asList(OptionsParams.ADDRESS_INQUIRY, OptionsParams.ADDRESS_ADD));
			response.set_options(optionsFactory.getOptions());
			HttpHeaders headers = new HttpHeaders();
		} else if (role == "PRODUCER_ROLE") {
			if (addresses != null) {
				for (Address address : addresses) {
					CollectionItem<Address> item = new CollectionItem<>();
					AddressId encrypt = new AddressId(address.getAddressType().toString());
					address.add(linkTo(methodOn(ProducerAddressControllerImpl.class).deleteProducerAddress(producerId,
							encrypt.getEncryptedId())).withRel("delete"));
					address.add(linkTo(
							methodOn(ProducerAddressControllerImpl.class).updateProducerAddress(producerId, null))
									.withRel("update"));
					item.setSummary(address);
					items.add(item);
				}
			}
			response = buildContactInfoCollectionWrapper(producerId, role);
			response.set_count(Integer.valueOf(items.size()));
			Links<Address> links = response.get_links();
			links.setItem(items);
			OptionsFactory optionsFactory = new OptionsFactory(restParam, href,
					Arrays.asList(RequestMethod.GET.name(), RequestMethod.POST.name()), Arrays.asList(null, null),
					Arrays.asList(Address.class, Address.class),
					Arrays.asList(OptionsParams.ADDRESS_INQUIRY, OptionsParams.ADDRESS_ADD));
			response.set_options(optionsFactory.getOptions());
			HttpHeaders headers = new HttpHeaders();
		}
		return response;
	}
	
	private ResponseEntity<RestOutput> addAddress(RestServiceParam restParam, String producerId,
			ProducerAddressInput addressInput, String href, String role)
			throws RestServiceException, BusinessException {
		ProducerId decryptedProducerKey = new ProducerId(producerId);
		String decryptedCompanyCode = decryptedProducerKey.getCompanyCode();
		String decryptedProducerId = DAOUtils.getJustifiedString(decryptedProducerKey.getProducerId(), 10);
		boolean status = producerAddressService.addAddress(restParam, decryptedCompanyCode, decryptedProducerId,
				addressInput);
		RestOutput response = new RestOutput();
		List<String> messages = new ArrayList<>();
		if (status) {
			messages.add("Producer Address Added successfully");
			response.set_messages(messages);
			if (role == "CSR_ROLE") {
				response.add(
						linkTo(methodOn(ProducerAddressControllerImpl.class).addProducerAddressForCSR(producerId, null))
								.withRel(IanaLinkRelations.SELF_VALUE));
				response.add(
						linkTo(methodOn(ProducerAddressControllerImpl.class).getProducerAddressesForCSR(producerId))
								.withRel("get"));
			} else if (role == "PRODUCER_ROLE") {
				response.add(linkTo(methodOn(ProducerAddressControllerImpl.class).addProducerAddress(producerId, null))
						.withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(methodOn(ProducerAddressControllerImpl.class).getProducerAddresses(producerId))
						.withRel("get"));
			}
			return new ResponseEntity<>(response, HttpStatus.CREATED);
		} else {
			messages.add("Fail To Add Producer Address");
			response.set_messages(messages);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
	}

	private ResponseEntity<RestOutput> updateAddress(RestServiceParam restParam, String producerId,
			ProducerAddressInput addressInput, String href, String role)
			throws RestServiceException, BusinessException {
		ProducerId decryptedProducerKey = new ProducerId(producerId);
		String decryptedCompanyCode = decryptedProducerKey.getCompanyCode();
		String decryptedProducerId = DAOUtils.getJustifiedString(decryptedProducerKey.getProducerId(), 10);
		boolean status = producerAddressService.updateAddress(restParam, decryptedCompanyCode, decryptedProducerId,
				addressInput);
		RestOutput response = new RestOutput();
		List<String> messages = new ArrayList<>();
		if (status) {
			messages.add("Producer Address Updated successfully");
			response.set_messages(messages);
			if (role == "CSR_ROLE") {
				response.add(linkTo(
						methodOn(ProducerAddressControllerImpl.class).updateProducerAddressForCSR(producerId, null))
								.withRel(IanaLinkRelations.SELF_VALUE));
				response.add(
						linkTo(methodOn(ProducerAddressControllerImpl.class).addProducerAddressForCSR(producerId, null))
								.withRel("add"));
				response.add(
						linkTo(methodOn(ProducerAddressControllerImpl.class).getProducerAddressesForCSR(producerId))
								.withRel("get"));
			} else if (role == "PRODUCER_ROLE") {
				response.add(
						linkTo(methodOn(ProducerAddressControllerImpl.class).updateProducerAddress(producerId, null))
								.withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(methodOn(ProducerAddressControllerImpl.class).addProducerAddress(producerId, null))
						.withRel("add"));
				response.add(linkTo(methodOn(ProducerAddressControllerImpl.class).getProducerAddresses(producerId))
						.withRel("get"));
			}
			return new ResponseEntity<>(response, HttpStatus.CREATED);
		} else {
			messages.add("Fail To Update Producer Address");
			response.set_messages(messages);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
	}

	private ResponseEntity<RestOutput> deleteAddress(RestServiceParam restParam, String producerId, String addressId,
			String href, String role) throws RestServiceException, BusinessException {
		ProducerId decryptedProducerKey = new ProducerId(producerId);
		String decryptedCompanyCode = decryptedProducerKey.getCompanyCode();
		String decryptedProducerId = DAOUtils.getJustifiedString(decryptedProducerKey.getProducerId(), 10);
		String decryptedAddressType = new AddressId().decryption(addressId);
		RestOutput response = new RestOutput();
		List<String> messages = new ArrayList<>();
		if (Long.valueOf(decryptedAddressType) == Long.valueOf("1")) {
			messages.add("can not delete primary address");
			response.set_messages(messages);
			return new ResponseEntity<>(response, HttpStatus.OK);
		} else {
			boolean counter = producerAddressService.deleteAddress(restParam, decryptedCompanyCode, decryptedProducerId,
					Long.valueOf(decryptedAddressType));
			if (counter) {
				messages.add("Producer Address deleted successfully");
				response.set_messages(messages);
				if (role == "CSR_ROLE") {
					response.add(linkTo(methodOn(ProducerAddressControllerImpl.class)
							.deleteProducerAddressForCSR(producerId, addressId)).withRel(IanaLinkRelations.SELF_VALUE));
					response.add(linkTo(
							methodOn(ProducerAddressControllerImpl.class).addProducerAddressForCSR(producerId, null))
									.withRel("add"));
					response.add(
							linkTo(methodOn(ProducerAddressControllerImpl.class).getProducerAddressesForCSR(producerId))
									.withRel("get"));
					response.add(linkTo(
							methodOn(ProducerAddressControllerImpl.class).updateProducerAddressForCSR(producerId, null))
									.withRel("update"));
				}
				if (role == "PRODUCER_ROLE") {
					response.add(linkTo(
							methodOn(ProducerAddressControllerImpl.class).deleteProducerAddress(producerId, addressId))
									.withRel(IanaLinkRelations.SELF_VALUE));
					response.add(
							linkTo(methodOn(ProducerAddressControllerImpl.class).addProducerAddress(producerId, null))
									.withRel("add"));
					response.add(linkTo(methodOn(ProducerAddressControllerImpl.class).getProducerAddresses(producerId))
							.withRel("get"));
					response.add(linkTo(
							methodOn(ProducerAddressControllerImpl.class).updateProducerAddress(producerId, null))
									.withRel("update"));
				}
				return new ResponseEntity<>(response, HttpStatus.OK);
			} else {
				messages.add("Fail To Delete Producer Address");
				response.set_messages(messages);
				return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
			}
		}
	}
}
