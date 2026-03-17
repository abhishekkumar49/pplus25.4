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
import com.csc.fsg.life.rest.pplus.id.ContactId;
import com.csc.fsg.life.rest.pplus.id.ProducerId;
import com.csc.fsg.life.rest.pplus.model.Contact;
import com.csc.fsg.life.rest.pplus.model.ContactInput;
import com.csc.fsg.life.rest.pplus.model.RestOutput;
import com.csc.fsg.life.rest.pplus.response.ProducerContactResponse;
import com.csc.fsg.life.rest.pplus.service.ProducerContactRestService;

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
@Tag(name = "ProducerContact")
public class ProducerContactControllerImpl extends PPlusBaseController implements ProducerContactController {

	@Autowired
	private ProducerContactRestService contactService = null;

	private final String csr = "CSR_ROLE";
	private final String producer = "PRODUCER_ROLE";

	@GetMapping(value = "/producer/{producerId}/contacts", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch the contact details of a Producer for CSR")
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
	public @ResponseBody ResponseEntity<CollectionResponse<Contact>> getProducerContactsForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId){

		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerContactControllerImpl.class).getProducerContactsForCSR(producerId))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			CollectionResponse<Contact> response = fetchProducerContacts(restParam, producerId, csr, href);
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

	public CollectionResponse<Contact> buildContactInfoCollectionWrapper(String producerId, String role) {
		CollectionResponse<Contact> response = new CollectionResponse<>();
		if (role == "PRODUCER_ROLE") {
			CollectionResponse.Links<Contact> _links = new CollectionResponse.Links<>();
			response.set_links(_links);
			_links.setSelf(
					simplifyLink(linkTo(methodOn(ProducerContactControllerImpl.class).getProducerContacts(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE)));
			_links.setUp(simplifyLink(
					linkTo(methodOn(ProducerContactControllerImpl.class).addProducerContact(producerId, null))
							.withRel("add")));
		} else if (role == "CSR_ROLE") {
			CollectionResponse.Links<Contact> _links = new CollectionResponse.Links<>();
			response.set_links(_links);
			_links.setSelf(simplifyLink(
					linkTo(methodOn(ProducerContactControllerImpl.class).getProducerContactsForCSR(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE)));
			_links.setUp(simplifyLink(
					linkTo(methodOn(ProducerContactControllerImpl.class).addProducerContactForCSR(producerId, null))
							.withRel("add")));
		}
		return response;
	}

	@GetMapping(value = "/producers/{producerId}/contacts", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch the contact details of a Producer")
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
	public @ResponseBody ResponseEntity<CollectionResponse<Contact>> getProducerContacts(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId){

		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerContactControllerImpl.class).getProducerContacts(producerId))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			CollectionResponse<Contact> response = fetchProducerContacts(restParam, producerId, producer, href);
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

	@PostMapping(value = "/producer/{producerId}/contact", produces = { MediaTypes.HAL_JSON_VALUE }, consumes = {
			MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Add Producer contacts for CSR")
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
	public @ResponseBody ResponseEntity<RestOutput> addProducerContactForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,
			@Parameter(description = "Contact", required = true) @RequestBody(required = true) ContactInput contact){
		try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerContactControllerImpl.class).addProducerContactForCSR(producerId, null))
							.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			ResponseEntity<RestOutput> response = addProducerContact(restParam, producerId, contact, href, csr);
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

	@PostMapping(value = "/producers/{producerId}/contact", produces = { MediaTypes.HAL_JSON_VALUE }, consumes = {
			MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Add Producer contacts")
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
	public @ResponseBody ResponseEntity<RestOutput> addProducerContact(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,
			@Parameter(description = "Contact", required = true) @RequestBody(required = true) ContactInput contact){
		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerContactControllerImpl.class).addProducerContact(producerId, null))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			ResponseEntity<RestOutput> response = addProducerContact(restParam, producerId, contact, href, producer);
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

	@PatchMapping(value = "/producer/{producerId}/contact", produces = { MediaTypes.HAL_JSON_VALUE }, consumes = {
			MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Update Producer contact Information for CSR")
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
	public @ResponseBody ResponseEntity<RestOutput> updateContactForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,
			@Parameter(description = "Contact", required = true) @RequestBody(required = true) ContactInput contact){
		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerContactControllerImpl.class).updateContactForCSR(producerId, null))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			ResponseEntity<RestOutput> response = updateContact(restParam, producerId, contact, href, csr);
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

	@PatchMapping(value = "/producers/{producerId}/contact", produces = { MediaTypes.HAL_JSON_VALUE }, consumes = {
			MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Update Producer contact Information")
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
	public @ResponseBody ResponseEntity<RestOutput> updateProducerContact(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,
			@Parameter(description = "Contact", required = true) @RequestBody(required = true) ContactInput contact){
		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerContactControllerImpl.class).updateProducerContact(producerId, null))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			ResponseEntity<RestOutput> response = updateContact(restParam, producerId, contact, href, producer);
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

	@DeleteMapping(value = "/producer/{producerId}/contact/{contactId}", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Delete Producer contact for CSR")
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
	public @ResponseBody ResponseEntity<RestOutput> deleteContactForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,
			@Parameter(description = "Contact Id", required = true) @PathVariable(required = true) String contactId){
		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerContactControllerImpl.class).deleteContactForCSR(producerId, null))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			ResponseEntity<RestOutput> response = deleteContact(restParam, producerId, contactId, href, csr);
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

	@DeleteMapping(value = "/producers/{producerId}/contact/{contactId}", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Delete Producer contact")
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
	public @ResponseBody ResponseEntity<RestOutput> deleteProducerContact(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,
			@Parameter(description = "Contact Id", required = true) @PathVariable(required = true) String contactId){
		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerContactControllerImpl.class).deleteProducerContact(producerId, null))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			ResponseEntity<RestOutput> response = deleteContact(restParam, producerId, contactId, href, producer);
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

	public CollectionResponse<Contact> fetchProducerContacts(RestServiceParam restParam, String producerId,
			String role, String href)
			throws RestServiceException, BusinessException, ClassNotFoundException, IOException {
		ProducerId decrypt = new ProducerId(producerId);
		String companyCode1 = decrypt.getCompanyCode();
		String producerId2 = DAOUtils.getJustifiedString(decrypt.getProducerId(), 10);
		ProducerContactResponse producerContactResp = contactService.getProducerContacts(restParam, companyCode1,
				producerId2);
		List<CollectionItem<Contact>> items = new ArrayList<>();
		List<Contact> contacts = producerContactResp.getContacts();
		CollectionResponse<Contact> response = null;
		if ((role == "CSR_ROLE")) {

			if (contacts != null) {
				for (Contact contact : contacts) {
					CollectionItem<Contact> item = new CollectionItem<>();
					ContactId encrypt = new ContactId(contact.getContactType());
					contact.add(linkTo(methodOn(ProducerContactControllerImpl.class).deleteContactForCSR(producerId,
							encrypt.getEncryptedId())).withRel("delete"));
					contact.add(
							linkTo(methodOn(ProducerContactControllerImpl.class).updateContactForCSR(producerId, null))
									.withRel("update"));
					item.setSummary(contact);
					items.add(item);
				}
			}
			response = buildContactInfoCollectionWrapper(producerId, role);
			response.set_count(Integer.valueOf(items.size()));
			Links<Contact> links = response.get_links();
			links.setItem(items);
			OptionsFactory optionsFactory = new OptionsFactory(restParam, href,
					Arrays.asList(RequestMethod.GET.name(), RequestMethod.POST.name()), Arrays.asList(null, null),
					Arrays.asList(Contact.class, Contact.class),
					Arrays.asList(OptionsParams.CONTACT_INQUIRY, OptionsParams.CONTACT_ADD));
			response.set_options(optionsFactory.getOptions());
			HttpHeaders headers = new HttpHeaders();
		} else if (role == "PRODUCER_ROLE") {
			if (contacts != null) {
				for (Contact contact : contacts) {
					CollectionItem<Contact> item = new CollectionItem<>();
					ContactId encrypt = new ContactId(contact.getContactType());
					contact.add(linkTo(methodOn(ProducerContactControllerImpl.class).deleteProducerContact(producerId,
							encrypt.getEncryptedId())).withRel("delete"));
					contact.add(linkTo(
							methodOn(ProducerContactControllerImpl.class).updateProducerContact(producerId, null))
									.withRel("update"));
					item.setSummary(contact);
					items.add(item);
				}
			}
			response = buildContactInfoCollectionWrapper(producerId, role);
			response.set_count(Integer.valueOf(items.size()));
			Links<Contact> links = response.get_links();
			links.setItem(items);
			OptionsFactory optionsFactory = new OptionsFactory(restParam, href,
					Arrays.asList(RequestMethod.GET.name(), RequestMethod.POST.name()), Arrays.asList(null, null),
					Arrays.asList(Contact.class, Contact.class),
					Arrays.asList(OptionsParams.CONTACT_INQUIRY, OptionsParams.CONTACT_ADD));
			response.set_options(optionsFactory.getOptions());
			HttpHeaders headers = new HttpHeaders();
		}
		return response;
	}

	private ResponseEntity<RestOutput> addProducerContact(RestServiceParam restParam, String producerId,
			ContactInput contact, String href, String role) throws RestServiceException, BusinessException {
		ProducerId decryptedProducerKey = new ProducerId(producerId);
		String decryptedCompanyCode = decryptedProducerKey.getCompanyCode();
		String decryptedProducerId = DAOUtils.getJustifiedString(decryptedProducerKey.getProducerId(), 10);
		boolean status = contactService.addProducerContact(restParam, decryptedCompanyCode, decryptedProducerId,
				contact);
		RestOutput response = new RestOutput();
		List<String> messages = new ArrayList<>();
		if (status) {
			messages.add("Producer Contact Added successfully");
			response.set_messages(messages);
			if (role == "CSR_ROLE") {
				response.add(
						linkTo(methodOn(ProducerContactControllerImpl.class).addProducerContactForCSR(producerId, null))
								.withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(methodOn(ProducerContactControllerImpl.class).getProducerContactsForCSR(producerId))
						.withRel("get"));
			} else if (role == "PRODUCER_ROLE") {
				response.add(linkTo(methodOn(ProducerContactControllerImpl.class).addProducerContact(producerId, null))
						.withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(methodOn(ProducerContactControllerImpl.class).getProducerContacts(producerId))
						.withRel("get"));
			}
			return new ResponseEntity<>(response, HttpStatus.CREATED);
		} else {
			messages.add("Fail To Add Producer Contact");
			response.set_messages(messages);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
	}

	private ResponseEntity<RestOutput> updateContact(RestServiceParam restParam, String producerId,
			ContactInput contact, String href, String role) throws RestServiceException, BusinessException {
		ProducerId decryptedProducerKey = new ProducerId(producerId);
		String decryptedCompanyCode = decryptedProducerKey.getCompanyCode();
		String decryptedProducerId = DAOUtils.getJustifiedString(decryptedProducerKey.getProducerId(), 10);
		boolean status = contactService.updateContact(restParam, decryptedCompanyCode, decryptedProducerId, contact);
		RestOutput response = new RestOutput();
		List<String> messages = new ArrayList<>();
		if (status) {
			messages.add("Producer Contact Updated successfully");
			response.set_messages(messages);
			if (role == "CSR_ROLE") {
				response.add(linkTo(methodOn(ProducerContactControllerImpl.class).updateContactForCSR(producerId, null))
						.withRel(IanaLinkRelations.SELF_VALUE));
				response.add(
						linkTo(methodOn(ProducerContactControllerImpl.class).addProducerContactForCSR(producerId, null))
								.withRel("add"));
				response.add(linkTo(methodOn(ProducerContactControllerImpl.class).getProducerContactsForCSR(producerId))
						.withRel("get"));
			} else if (role == "PRODUCER_ROLE") {
				response.add(
						linkTo(methodOn(ProducerContactControllerImpl.class).updateProducerContact(producerId, null))
								.withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(methodOn(ProducerContactControllerImpl.class).addProducerContact(producerId, null))
						.withRel("add"));
				response.add(linkTo(methodOn(ProducerContactControllerImpl.class).getProducerContacts(producerId))
						.withRel("get"));
			}
			return new ResponseEntity<>(response, HttpStatus.CREATED);
		} else {
			messages.add("Fail To Update Producer Contact");
			response.set_messages(messages);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
	}

	private ResponseEntity<RestOutput> deleteContact(RestServiceParam restParam, String producerId, String contactId,
			String href, String role) throws RestServiceException, BusinessException {
		ProducerId decryptedProducerKey = new ProducerId(producerId);
		String decryptedCompanyCode = decryptedProducerKey.getCompanyCode();
		String decryptedProducerId = DAOUtils.getJustifiedString(decryptedProducerKey.getProducerId(), 10);
		String decryptedContactType = new ContactId().decryption(contactId);
		boolean status = contactService.deleteContact(restParam, decryptedCompanyCode, decryptedProducerId,
				decryptedContactType);
		RestOutput response = new RestOutput();
		List<String> messages = new ArrayList<>();
		if (status) {
			messages.add("Producer Contact Deleted successfully");
			response.set_messages(messages);
			if (role == "CSR_ROLE") {
				response.add(
						linkTo(methodOn(ProducerContactControllerImpl.class).deleteContactForCSR(producerId, contactId))
								.withRel(IanaLinkRelations.SELF_VALUE));
				response.add(
						linkTo(methodOn(ProducerContactControllerImpl.class).addProducerContactForCSR(producerId, null))
								.withRel("add"));
				response.add(linkTo(methodOn(ProducerContactControllerImpl.class).getProducerContactsForCSR(producerId))
						.withRel("get"));
				response.add(linkTo(methodOn(ProducerContactControllerImpl.class).updateContactForCSR(producerId, null))
						.withRel("update"));
			} else if (role == "PRODUCER_ROLE") {
				response.add(linkTo(
						methodOn(ProducerContactControllerImpl.class).deleteProducerContact(producerId, contactId))
								.withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(methodOn(ProducerContactControllerImpl.class).addProducerContact(producerId, null))
						.withRel("add"));
				response.add(linkTo(methodOn(ProducerContactControllerImpl.class).getProducerContacts(producerId))
						.withRel("get"));
				response.add(
						linkTo(methodOn(ProducerContactControllerImpl.class).updateProducerContact(producerId, null))
								.withRel("update"));
			}
			return new ResponseEntity<>(response, HttpStatus.CREATED);
		} else {
			messages.add("Fail To Delete Producer Contact");
			response.set_messages(messages);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
	}
}
