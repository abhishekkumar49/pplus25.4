package com.csc.fsg.life.rest.pplus.controller;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import java.io.IOException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.apache.shiro.dao.DataAccessException;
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
import com.csc.fsg.life.biz.service.ServiceManagerException;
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
import com.csc.fsg.life.rest.pplus.id.ProducerId;
import com.csc.fsg.life.rest.pplus.model.Appointment;
import com.csc.fsg.life.rest.pplus.model.AppointmentInput;
import com.csc.fsg.life.rest.pplus.model.AppointmentLoaDeleteInput;
import com.csc.fsg.life.rest.pplus.model.AppointmentLoaUpdateInput;
import com.csc.fsg.life.rest.pplus.model.Conted;
import com.csc.fsg.life.rest.pplus.model.ContedDeleteInput;
import com.csc.fsg.life.rest.pplus.model.ContedInput;
import com.csc.fsg.life.rest.pplus.model.County;
import com.csc.fsg.life.rest.pplus.model.CountyDeleteInput;
import com.csc.fsg.life.rest.pplus.model.CountyInput;
import com.csc.fsg.life.rest.pplus.model.Finra;
import com.csc.fsg.life.rest.pplus.model.FinraDeleteInput;
import com.csc.fsg.life.rest.pplus.model.FinraInput;
import com.csc.fsg.life.rest.pplus.model.FinraUpdateInput;
import com.csc.fsg.life.rest.pplus.model.License;
import com.csc.fsg.life.rest.pplus.model.LicenseDeleteInput;
import com.csc.fsg.life.rest.pplus.model.LicenseInput;
import com.csc.fsg.life.rest.pplus.model.RestOutput;
import com.csc.fsg.life.rest.pplus.response.AppointmentLoaResponse;
import com.csc.fsg.life.rest.pplus.response.AppointmentResponse;
import com.csc.fsg.life.rest.pplus.response.ContedResponse;
import com.csc.fsg.life.rest.pplus.response.CountyResponse;
import com.csc.fsg.life.rest.pplus.response.FinraResponse;
import com.csc.fsg.life.rest.pplus.response.LicenseResponse;
import com.csc.fsg.life.rest.pplus.service.AuthorizationAppointmentRestService;
import com.csc.fsg.life.rest.pplus.service.AuthorizationContedRestService;
import com.csc.fsg.life.rest.pplus.service.AuthorizationCountyRestService;
import com.csc.fsg.life.rest.pplus.service.AuthorizationFinraRestService;
import com.csc.fsg.life.rest.pplus.service.AuthorizationLicenseRestService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;

/* Modifications: ENH1323 */

@RestController
@RequestMapping(value = "")
@Tag(name = "ProducerAuthorization")
public class ProducerAuthorizationControllerImpl extends PPlusBaseController
		implements ProducerAuthorizationController {

	@Autowired
	private AuthorizationLicenseRestService producerLicenseRestService = null;

	@Autowired
	private AuthorizationAppointmentRestService authorizationApptRestService = null;
	
	@Autowired
	private AuthorizationCountyRestService authorizationCountyRestService = null;
	
	@Autowired
	private AuthorizationFinraRestService authorizationFinraRestService = null;
	
	@Autowired
	private AuthorizationContedRestService authorizationContedRestService = null;

	private final String csr = "CSR_ROLE";
	private final String producer = "PRODUCER_ROLE";

	@GetMapping(value = "/producers/{producerId}/licenses", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch the license details of a Producer")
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
	public @ResponseBody ResponseEntity<CollectionResponse<License>> getProducerLicenses(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId){

		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerAuthorizationControllerImpl.class).getProducerLicenses(producerId))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			CollectionResponse<License> response = fetchLicenses(restParam, producerId, producer, href);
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

	private CollectionResponse<License> fetchLicenses(RestServiceParam restParam, String producerId, String role,
			String href)
			throws RestServiceException, BusinessException, ClassNotFoundException, IOException, ParseException {
		ProducerId decrypt = new ProducerId(producerId);
		String decryptCompanyCode = decrypt.getCompanyCode();
		String decryptProducerId = DAOUtils.getJustifiedString(decrypt.getProducerId(), 10);
		LicenseResponse licenseData = producerLicenseRestService.getProducerLicenses(restParam,
				decryptCompanyCode, decryptProducerId);
		List<CollectionItem<License>> items = new ArrayList<>();
		List<License> licenses = licenseData.getLicenseList();
		CollectionResponse<License> response = null;
		
		if (role.equals("CSR_ROLE")) {
			if (licenses != null) {
				for (License license : licenses) {
					CollectionItem<License> item = new CollectionItem<>();
					item.setSummary(license);
					items.add(item);
				}
			}
			response = buildLicenseInfoCollectionWrapper(producerId, role);
			response.set_count(Integer.valueOf(items.size()));
			Links<License> links = response.get_links();
			links.setItem(items);
		} else if (role.equals("PRODUCER_ROLE")) {
			if (licenses != null) {
				for (License license : licenses) {
					CollectionItem<License> item = new CollectionItem<>();
					item.setSummary(license);
					items.add(item);
				}
			}
			response = buildLicenseInfoCollectionWrapper(producerId, role);
			response.set_count(Integer.valueOf(items.size()));
			Links<License> links = response.get_links();
			links.setItem(items);
		}
		return response;
	}

	public CollectionResponse<License> buildLicenseInfoCollectionWrapper(String producerId, String role) {
		CollectionResponse<License> response = new CollectionResponse<>();
		if (role.equals("PRODUCER_ROLE")) {
			CollectionResponse.Links<License> _links = new CollectionResponse.Links<>();
			response.set_links(_links);
			_links.setSelf(simplifyLink(
					linkTo(methodOn(ProducerAuthorizationControllerImpl.class).getProducerLicenses(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE)));
		} else if (role.equals("CSR_ROLE")) {
			CollectionResponse.Links<License> _links = new CollectionResponse.Links<>();
			response.set_links(_links);
			_links.setSelf(simplifyLink(
					linkTo(methodOn(ProducerAuthorizationControllerImpl.class).getProducerLicenses(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE)));
		}
		return response;
	}

	@GetMapping(value = "/producers/{producerId}/appointments", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch the appointment details of a Producer")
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
	public @ResponseBody ResponseEntity<CollectionResponse<Appointment>> getProducerAppointments(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId){

		try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerAuthorizationControllerImpl.class).getProducerAppointments(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			CollectionResponse<Appointment> response = fetchAppointments(restParam, producerId, href, producer);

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

	@GetMapping(value = "/producer/{producerId}/appointments", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch the appointment details of a Producer For CSR")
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
	public @ResponseBody ResponseEntity<CollectionResponse<Appointment>> getProducerAppointmentsForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId){

		try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerAuthorizationControllerImpl.class).getProducerAppointmentsForCSR(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			CollectionResponse<Appointment> response = fetchAppointments(restParam, producerId, href, csr);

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

	private CollectionResponse<Appointment> fetchAppointments(RestServiceParam restParam, String producerId,
			String href, String role) throws BusinessException, ClassNotFoundException, IOException {
		AppointmentResponse appointmentResponse;
		ProducerId decrypt = new ProducerId(producerId);
		String decryptCompanyCode = decrypt.getCompanyCode();
		String decryptProducerId = DAOUtils.getJustifiedString(decrypt.getProducerId(), 10);

		List<CollectionItem<Appointment>> items = new ArrayList<>();

		CollectionResponse<Appointment> response = null;

		if (role.equals("PRODUCER_ROLE")) {
			appointmentResponse = authorizationApptRestService.getProducerAppointments(restParam, decryptCompanyCode,
					decryptProducerId);
			List<Appointment> appoinments = appointmentResponse.getAppointments();
			for (Appointment appoinment : appoinments) {
				CollectionItem<Appointment> item = new CollectionItem<>();
				appoinment.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class).deleteAppointment(producerId, null)).withRel("delete"));
				appoinment.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class).updateAppointment(producerId, null))
						.withRel("update"));
				item.setSummary(appoinment);
				items.add(item);
			}
			response = buildAppointmentCollectionWrapper(producerId, role);
			response.set_count(Integer.valueOf(items.size()));
			Links<Appointment> links = response.get_links();
			links.setItem(items);
			
			  OptionsFactory optionsFactory = new OptionsFactory(restParam,
			  href, Arrays.asList(RequestMethod.GET.name(),
			  RequestMethod.POST.name()), Arrays.asList(null, null),
			  Arrays.asList(Appointment.class, Appointment.class),
			  Arrays.asList(OptionsParams.APPOINTMENT_LOA_INQUIRY,
			  OptionsParams.NOTE_ADD));
			  response.set_options(optionsFactory.getOptions());
			 
		} else if (role.equals("CSR_ROLE")) {
			appointmentResponse = authorizationApptRestService.getProducerAppointments(restParam, decryptCompanyCode,
					decryptProducerId);
			List<Appointment> appoinments = appointmentResponse.getAppointments();
			for (Appointment appoinment : appoinments) {
				CollectionItem<Appointment> item = new CollectionItem<>();
				appoinment.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class).deleteAppointmentForCSR(producerId, null)).withRel("delete"));
				appoinment.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class).updateAppointmentForCSR(producerId, null))
						.withRel("update"));
				item.setSummary(appoinment);
				items.add(item);
			}
			response = buildAppointmentCollectionWrapper(producerId, role);
			response.set_count(Integer.valueOf(items.size()));
			Links<Appointment> links = response.get_links();
			links.setItem(items);
			
			 OptionsFactory optionsFactory = new OptionsFactory(restParam,
			 href, Arrays.asList(RequestMethod.GET.name(),
			 RequestMethod.POST.name()), Arrays.asList(null, null),
			 Arrays.asList(Appointment.class, Appointment.class),
			 Arrays.asList(OptionsParams.APPOINTMENT_LOA_INQUIRY,
			 OptionsParams.NOTE_ADD));
			 response.set_options(optionsFactory.getOptions());
		}
		return response;
	}

	public CollectionResponse<Appointment> buildAppointmentCollectionWrapper(String producerId, String role) {

		CollectionResponse<Appointment> response = new CollectionResponse<>();
		if (role.equals("PRODUCER_ROLE")) {
			CollectionResponse.Links<Appointment> _links = new CollectionResponse.Links<>();
			response.set_links(_links);
			_links.setSelf(simplifyLink(linkTo(methodOn(ProducerAuthorizationControllerImpl.class).getProducerAppointments(producerId))
					.withRel(IanaLinkRelations.SELF_VALUE)));
			_links.setUp(simplifyLink(
					linkTo(methodOn(ProducerAuthorizationControllerImpl.class).addAppointment(producerId, null)).withRel("add")));
		} else if (role.equals("CSR_ROLE")) {
			CollectionResponse.Links<Appointment> _links = new CollectionResponse.Links<>();
			response.set_links(_links);
			_links.setSelf(simplifyLink(linkTo(methodOn(ProducerAuthorizationControllerImpl.class).getProducerAppointmentsForCSR(producerId))
					.withRel(IanaLinkRelations.SELF_VALUE)));
			_links.setUp(simplifyLink(
					linkTo(methodOn(ProducerAuthorizationControllerImpl.class).addAppointment(producerId, null)).withRel("add")));
		}

		return response;
	}
	
	@GetMapping(value = "/producers/{producerId}/county", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch the county details of a Producer")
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
	public @ResponseBody ResponseEntity<CollectionResponse<County>> getProducerCountyData(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId){

		try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerAuthorizationControllerImpl.class).getProducerCountyData(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			CollectionResponse<County> response = fetchCountyData(restParam, producerId, href, producer);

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
	
	private CollectionResponse<County> fetchCountyData(RestServiceParam restParam, String producerId,
			String href, String role) throws BusinessException {
		CountyResponse countyResponse;
		ProducerId decryptedId = new ProducerId(producerId);
		String decryptedCompanyCode = decryptedId.getCompanyCode();
		String decryptedProducerId = DAOUtils.getJustifiedString(decryptedId.getProducerId(), 10);

		List<CollectionItem<County>> items = new ArrayList<>();

		CollectionResponse<County> response = null;

		if (role.equals("PRODUCER_ROLE")) {
			countyResponse = authorizationCountyRestService.getProducerCountyData(restParam, decryptedCompanyCode,
					decryptedProducerId);
			List<County> county = countyResponse.getCountyList();
			for (County countyRecord : county) {
				CollectionItem<County> item = new CollectionItem<>();
				item.setSummary(countyRecord);
				items.add(item);
			}
			response = buildCountyCollectionWrapper(producerId, role);
			response.set_count(Integer.valueOf(items.size()));
			Links<County> links = response.get_links();
			links.setItem(items);
		} else if (role.equals("CSR_ROLE")) {
			countyResponse = authorizationCountyRestService.getProducerCountyData(restParam, decryptedCompanyCode,
					decryptedProducerId);
			List<County> county = countyResponse.getCountyList();
			for (County countyRecord : county) {
				CollectionItem<County> item = new CollectionItem<>();
				item.setSummary(countyRecord);
				items.add(item);
			}
			response = buildCountyCollectionWrapper(producerId, role);
			response.set_count(Integer.valueOf(items.size()));
			Links<County> links = response.get_links();
			links.setItem(items);
		}
		return response;
	}
	
	public CollectionResponse<County> buildCountyCollectionWrapper(String producerId, String role) {

		CollectionResponse<County> response = new CollectionResponse<>();
		if (role.equals("PRODUCER_ROLE")) {
			CollectionResponse.Links<County> _links = new CollectionResponse.Links<>();
			response.set_links(_links);
			_links.setSelf(simplifyLink(
					linkTo(methodOn(ProducerAuthorizationControllerImpl.class).getProducerCountyData(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE)));
		} else if (role.equals("CSR_ROLE")) {
			CollectionResponse.Links<County> _links = new CollectionResponse.Links<>();
			response.set_links(_links);
			_links.setSelf(simplifyLink(
					linkTo(methodOn(ProducerAuthorizationControllerImpl.class).getProducerCountyDataForCSR(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE)));
		}

		return response;
	}
	
	@PostMapping(value = "/producers/{producerId}/license", produces = { MediaTypes.HAL_JSON_VALUE }, consumes = {
			MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Add Producer License")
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
	public @ResponseBody ResponseEntity<RestOutput> addLicense(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@Parameter(description = "License", required = true) @RequestBody LicenseInput licenseInput){
		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerAuthorizationControllerImpl.class).addLicense(producerId, null))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			ResponseEntity<RestOutput> response = addProducerLicenseAllLoas(restParam, producerId, licenseInput, href, producer);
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
					errorMessage = "License Already exist";

				throw new InternalServerErrorException(errorMessage);
			} else
				throw new InternalServerErrorException(e);
		}
	}
	
	private ResponseEntity<RestOutput> addProducerLicenseAllLoas(RestServiceParam restParam, String producerId,
			LicenseInput license, String href, String role)
			throws RestServiceException, BusinessException {
		ProducerId decryptedProducerKey = new ProducerId(producerId);
		String decryptedCompanyCode = decryptedProducerKey.getCompanyCode();
		String decryptedProducerId = DAOUtils.getJustifiedString(decryptedProducerKey.getProducerId(), 10);
		boolean status = producerLicenseRestService.addProducerLicenseAndAllLoas(restParam, license, decryptedCompanyCode,
					decryptedProducerId);
		RestOutput response = new RestOutput();
		List<String> messages = new ArrayList<>();
		if (status) {
			messages.add("Transaction Processed successfully");
			response.set_messages(messages);
			if (role == "CSR_ROLE") {
				response.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class)
						.addLicense(producerId, null)).withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class).getProducerLicenses(producerId))
						.withRel("get"));
			} else if (role == "PRODUCER_ROLE") {
				response.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class)
						.addLicense(producerId, null)).withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class).getProducerLicenses(producerId))
						.withRel("get"));
			}
			return new ResponseEntity<>(response, HttpStatus.CREATED);
		} else {
			messages.add("Fail To Add Producer License");
			response.set_messages(messages);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
	}
	
	@GetMapping(value = "/producers/{producerId}/licenseLoas", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch All LOA Details")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Success", content = {
				@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = LicenseResponse.class)) }),
				@ApiResponse(responseCode = "400", description = "Bad Request", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "401", description = "Unauthorized", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "404", description = "Not Found", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "500", description = "Internal Server Error", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }) })
	public @ResponseBody ResponseEntity<LicenseResponse> getAllLicenseLoas(
			@Parameter(description = "Producer Id", required = true) @RequestHeader(value = "producerId", required = true) String producerId,
			@Parameter(description = "State Code", required = true) @RequestHeader(value = "StateCode", required = true) String stateCode){
		
		try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerAuthorizationControllerImpl.class).getAllLicenseLoas(producerId ,""))
							.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			LicenseResponse response = fetchLoas(restParam, producerId, producer, href, stateCode);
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
	
	private LicenseResponse fetchLoas(RestServiceParam restParam, String producerId, String role,String href,String stateCode)
			throws RestServiceException, BusinessException, DataAccessException {
		ProducerId decryptedProducerKey = new ProducerId(producerId);
		String decryptedCompanyCode = decryptedProducerKey.getCompanyCode();
		String decryptedProducerId = DAOUtils.getJustifiedString(decryptedProducerKey.getProducerId(), 10);
		LicenseResponse licenseData = producerLicenseRestService.getAllLicenseLOAs(restParam, decryptedCompanyCode,
				decryptedProducerId, stateCode);
		List<String> message = new ArrayList<>();
		message.add(" 'self' : " + href );
		licenseData.setMessages(message);
		return licenseData;
	}
	
	@PostMapping(value = "/producers/{producerId}/appointment", produces = { MediaTypes.HAL_JSON_VALUE }, consumes = {
			MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Add the appointment details of a Producer")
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
	public @ResponseBody ResponseEntity<RestOutput> addAppointment(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody AppointmentInput appointmentInput) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerAuthorizationControllerImpl.class).addAppointment(producerId, null))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			return addAppointmentByRole(restParam, appointmentInput, producerId, href, producer);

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
	
	@PostMapping(value = "/producer/{producerId}/appointment", produces = { MediaTypes.HAL_JSON_VALUE }, consumes = {
			MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Add the appointment details of a Producer For CSR")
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
	public @ResponseBody ResponseEntity<RestOutput> addAppointmentForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody AppointmentInput appointmentInput) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerAuthorizationControllerImpl.class).addAppointment(producerId, null))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			return addAppointmentByRole(restParam, appointmentInput, producerId, href, csr);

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
	
	private ResponseEntity<RestOutput> addAppointmentByRole(RestServiceParam restParam,
			AppointmentInput appointmentInput, String encryptedProducerId, String href, String role)
			throws RestServiceException, BusinessException, ParseException {
		ProducerId decryptedProducerKey = new ProducerId(encryptedProducerId);
		String decryptedCompanyCode = decryptedProducerKey.getCompanyCode();
		String decryptedProducerId = DAOUtils.getJustifiedString(decryptedProducerKey.getProducerId(), 10);
		boolean status = authorizationApptRestService.addProducerAppointment(restParam, appointmentInput,
				decryptedCompanyCode, decryptedProducerId);
		RestOutput response = new RestOutput();
		List<String> messages = new ArrayList<>();
		if (status) {
			messages.add("Transaction Processed successfully");
			response.set_messages(messages);
			if (role == "CSR_ROLE") {
				response.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class)
						.addAppointmentForCSR(encryptedProducerId, appointmentInput)).withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class)
						.getProducerAppointmentsForCSR(encryptedProducerId)).withRel("get"));
			} else if (role == "PRODUCER_ROLE") {
				response.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class)
						.addAppointment(encryptedProducerId, appointmentInput)).withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class)
						.getProducerAppointments(encryptedProducerId)).withRel("get"));
			}
			return new ResponseEntity<>(response, HttpStatus.CREATED);
		} else {
			messages.add("Fail To Add Producer Appointment");
			response.set_messages(messages);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
	}

	@GetMapping(value = "/producers/{producerId}/appointmentLoas", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch All Appointment LOA Details")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Success", content = {
				@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = AppointmentLoaResponse.class)) }),
				@ApiResponse(responseCode = "400", description = "Bad Request", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "401", description = "Unauthorized", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "404", description = "Not Found", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "500", description = "Internal Server Error", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }) })
	public @ResponseBody ResponseEntity<AppointmentLoaResponse> getAllAppointmentLoas(
			@Parameter(description = "Producer Id", required = true) @RequestHeader(value = "producerId", required = true) String producerId,
			@Parameter(description = "State Code", required = true) @RequestHeader(value = "stateCode", required = true) String stateCode,
			@Parameter(description = "Appointment Type", required = true) @RequestHeader(value = "apptType", required = true) String apptType){
		
		try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerAuthorizationControllerImpl.class).getAllAppointmentLoas(producerId ,"",""))
							.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			AppointmentLoaResponse response = fetchAppointmentLoas(restParam, producerId, apptType, href, stateCode);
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

	@GetMapping(value = "/producer/{producerId}/appointmentLoas", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch All Appointment LOA Details For CSR")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Success", content = {
				@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = AppointmentLoaResponse.class)) }),
				@ApiResponse(responseCode = "400", description = "Bad Request", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "401", description = "Unauthorized", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "404", description = "Not Found", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "500", description = "Internal Server Error", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }) })
	public @ResponseBody ResponseEntity<AppointmentLoaResponse> getAllAppointmentLoasForCSR(
			@Parameter(description = "Producer Id", required = true) @RequestHeader(value = "producerId", required = true) String producerId,
			@Parameter(description = "State Code", required = true) @RequestHeader(value = "StateCode", required = true) String stateCode,
			@Parameter(description = "Appointment Type", required = true) @RequestHeader(value = "apptType", required = true) String apptType){
		
		try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerAuthorizationControllerImpl.class).getAllAppointmentLoasForCSR(producerId ,"",""))
							.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			AppointmentLoaResponse response = fetchAppointmentLoas(restParam, producerId, apptType, href, stateCode);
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
	
	private AppointmentLoaResponse fetchAppointmentLoas(RestServiceParam restParam, String producerId, String apptType,
			String href, String stateCode) throws DataAccessException, BusinessException {
		ProducerId decryptedProducerKey = new ProducerId(producerId);
		String decryptedCompanyCode = decryptedProducerKey.getCompanyCode();
		String decryptedProducerId = DAOUtils.getJustifiedString(decryptedProducerKey.getProducerId(), 10); 
		AppointmentLoaResponse apptLoaData =  authorizationApptRestService.getProducerAppointmentLoa(restParam, decryptedCompanyCode, decryptedProducerId, apptType, stateCode);
		List<String> message = new ArrayList<>();
		message.add(" 'self' : " + href );
		apptLoaData.setMessages(message);
		return apptLoaData;
	}
	
	@DeleteMapping(value = "/producers/{producerId}/appointment", produces = { MediaTypes.HAL_JSON_VALUE }, consumes = {
			MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Delete Producer Appointment")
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
	public ResponseEntity<RestOutput> deleteAppointment(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,
			@RequestBody AppointmentLoaDeleteInput appointmentLoaDeleteInput) {
		try {
			RestServiceParam restParam = init();

			return deleteAppointmentByRole(restParam, producerId, appointmentLoaDeleteInput, producer);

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
	
	@DeleteMapping(value = "/producer/{producerId}/appointment", produces = { MediaTypes.HAL_JSON_VALUE }, consumes = {
			MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Delete Producer Appointment For CSR")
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
	public ResponseEntity<RestOutput> deleteAppointmentForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,
			@RequestBody AppointmentLoaDeleteInput appointmentLoaDeleteInput) {
		try {
			RestServiceParam restParam = init();
			return deleteAppointmentByRole(restParam, producerId, appointmentLoaDeleteInput, csr);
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
	
	private ResponseEntity<RestOutput> deleteAppointmentByRole(RestServiceParam restParam, String producerId,
			AppointmentLoaDeleteInput appointmentLoaDeleteInput, String role)
			throws ServiceManagerException, BusinessException {

		ProducerId decryptedKey = new ProducerId(producerId);
		String decryptedCompanyCode = decryptedKey.getCompanyCode();
		String decryptedProducerId = DAOUtils.getJustifiedString(decryptedKey.getProducerId(), 10);
		String action = null;
		
		if (appointmentLoaDeleteInput.getAction().equals("")) {
			throw new RestServiceException(
					new ErrorDetails("Missing Value in the Field Action ", HttpStatus.BAD_REQUEST));
		} else {
			action = appointmentLoaDeleteInput.getAction();
		}	
		
		boolean status = authorizationApptRestService.deleteAppointment(restParam, decryptedCompanyCode,
				decryptedProducerId, action, appointmentLoaDeleteInput);

		RestOutput response = new RestOutput();
		List<String> messages = new ArrayList<>();

		if (status) {
			messages.add("Producer Appointment LOA deleted successfully");
			response.set_messages(messages);
			if (role == "PRODUCER_ROLE") {
				response.add(
						linkTo(methodOn(ProducerAuthorizationControllerImpl.class).deleteAppointment(producerId, null))
								.withRel(IanaLinkRelations.SELF_VALUE));
				response.add(
						linkTo(methodOn(ProducerAuthorizationControllerImpl.class).addAppointment(producerId, null))
								.withRel("add"));
				response.add(linkTo(
						methodOn(ProducerAuthorizationControllerImpl.class).getAllAppointmentLoas(producerId, "", ""))
								.withRel("get"));

			} else if (role == "CSR_ROLE") {
				response.add(
						linkTo(methodOn(ProducerAuthorizationControllerImpl.class).deleteAppointmentForCSR(producerId, null))
								.withRel(IanaLinkRelations.SELF_VALUE));
				response.add(
						linkTo(methodOn(ProducerAuthorizationControllerImpl.class).addAppointmentForCSR(producerId, null))
								.withRel("add"));
				response.add(linkTo(
						methodOn(ProducerAuthorizationControllerImpl.class).getAllAppointmentLoasForCSR(producerId, "", ""))
								.withRel("get"));
				
			}

			return new ResponseEntity<>(response, HttpStatus.OK);
		} else {
			messages.add("Fail To Delete Producer Appointment LOA");
			response.set_messages(messages);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}

	}
	
	@DeleteMapping(value = "/producers/{producerId}/license", produces = { MediaTypes.HAL_JSON_VALUE }, consumes = {
			MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Delete Producer License")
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
	public ResponseEntity<RestOutput> deleteLicense(String producerId, LicenseDeleteInput deleteInput) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerAuthorizationControllerImpl.class).deleteLicense(producerId, null))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			ResponseEntity<RestOutput> response = deleteProducerLicense(restParam, producerId, deleteInput, href,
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

	private ResponseEntity<RestOutput> deleteProducerLicense(RestServiceParam restParam, String producerId,
			LicenseDeleteInput deleteInput, String href, String role) throws RestServiceException, BusinessException {
		ProducerId decryptedProducerKey = new ProducerId(producerId);
		String decryptedCompanyCode = decryptedProducerKey.getCompanyCode();
		String decryptedProducerId = DAOUtils.getJustifiedString(decryptedProducerKey.getProducerId(), 10);
		boolean status = producerLicenseRestService.deleteProducerLicenseLoa(restParam, decryptedCompanyCode,
				decryptedProducerId, deleteInput);
		RestOutput response = new RestOutput();
		List<String> messages = new ArrayList<>();
		if (status) {
			messages.add("Transaction Processed successfully");
			response.set_messages(messages);
			if (role == "CSR_ROLE") {
				response.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class).addLicense(producerId, null))
						.withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class).getProducerLicenses(producerId))
						.withRel("get"));
			} else if (role == "PRODUCER_ROLE") {
				response.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class).addLicense(producerId, null))
						.withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class).getProducerLicenses(producerId))
						.withRel("get"));
			}
			return new ResponseEntity<>(response, HttpStatus.CREATED);
		} else {
			messages.add("Fail To Delete Producer License");
			response.set_messages(messages);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
	}
	
	@PostMapping(value = "/producers/{producerId}/county", produces = { MediaTypes.HAL_JSON_VALUE }, consumes = {
			MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Add the county details of a Producer")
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
	public @ResponseBody ResponseEntity<RestOutput> addProducerCounty(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody CountyInput countyInput) {
		
		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerAuthorizationControllerImpl.class).addProducerCounty(producerId, null))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			return addProducerCountyData(restParam, countyInput, producerId, href, producer);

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
	
	private ResponseEntity<RestOutput> addProducerCountyData(RestServiceParam restParam,
			CountyInput countyInput, String encryptedProducerId, String href, String role)
			throws RestServiceException, BusinessException, ParseException {
		ProducerId decryptedProducerKey = new ProducerId(encryptedProducerId);
		String decryptedCompanyCode = decryptedProducerKey.getCompanyCode();
		String decryptedProducerId = DAOUtils.getJustifiedString(decryptedProducerKey.getProducerId(), 10);
		boolean status = authorizationCountyRestService.addProducerCountyRecord(restParam, countyInput,
				decryptedCompanyCode, decryptedProducerId);
		RestOutput response = new RestOutput();
		List<String> messages = new ArrayList<>();
		if (status) {
			messages.add("Transaction Processed successfully");
			response.set_messages(messages);
			if (role == "CSR_ROLE") {
				response.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class)
						.addProducerCountyForCSR(encryptedProducerId, countyInput)).withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class)
						.getProducerCountyDataForCSR(encryptedProducerId)).withRel("get"));
			} else if (role == "PRODUCER_ROLE") {
				response.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class)
						.addProducerCounty(encryptedProducerId, countyInput)).withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class)
						.getProducerCountyData(encryptedProducerId)).withRel("get"));
			}
			return new ResponseEntity<>(response, HttpStatus.CREATED);
		} else {
			messages.add("Fail To Add Producer County");
			response.set_messages(messages);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
	}
	
	@DeleteMapping(value = "/producers/{producerId}/county", produces = { MediaTypes.HAL_JSON_VALUE }, consumes = {
			MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Delete Producer County")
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
	public ResponseEntity<RestOutput> deleteCounty(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,
			@RequestBody CountyDeleteInput countyDeleteInput) {
		try {
			RestServiceParam restParam = init();
			return deleteCountyRecord(restParam, producerId, countyDeleteInput, producer);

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

	private ResponseEntity<RestOutput> deleteCountyRecord(RestServiceParam restParam, String producerId,
			CountyDeleteInput countyDeleteInput, String role) throws ServiceManagerException, BusinessException, ParseException {

		ProducerId decryptedKey = new ProducerId(producerId);
		String decryptedCompanyCode = decryptedKey.getCompanyCode();
		String decryptedProducerId = DAOUtils.getJustifiedString(decryptedKey.getProducerId(), 10);
		boolean status = authorizationCountyRestService.deleteCounty(restParam, decryptedCompanyCode,
				decryptedProducerId, countyDeleteInput);

		RestOutput response = new RestOutput();
		List<String> messages = new ArrayList<>();

		if (status) {
			messages.add("Transaction Processed successfully");
			response.set_messages(messages);
			if (role == "PRODUCER_ROLE") {
				response.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class).deleteCounty(producerId, null))
						.withRel(IanaLinkRelations.SELF_VALUE));
				response.add(
						linkTo(methodOn(ProducerAuthorizationControllerImpl.class).addProducerCounty(producerId, null))
								.withRel("add"));
				response.add(
						linkTo(methodOn(ProducerAuthorizationControllerImpl.class).getProducerCountyData(producerId))
								.withRel("get"));

			} else if (role == "CSR_ROLE") {
				response.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class).deleteCountyForCSR(producerId, null))
						.withRel(IanaLinkRelations.SELF_VALUE));
				response.add(
						linkTo(methodOn(ProducerAuthorizationControllerImpl.class).addProducerCountyForCSR(producerId, null))
								.withRel("add"));
				response.add(
						linkTo(methodOn(ProducerAuthorizationControllerImpl.class).getProducerCountyDataForCSR(producerId))
								.withRel("get"));
			}

			return new ResponseEntity<>(response, HttpStatus.OK);
		} else {
			messages.add("Fail To Delete Producer County");
			response.set_messages(messages);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
	}
	
	@GetMapping(value = "/producer/{producerId}/licenses", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch the license details of a Producer for CSR")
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
	public @ResponseBody ResponseEntity<CollectionResponse<License>> getProducerLicensesForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId){

		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerAuthorizationControllerImpl.class).getProducerLicenses(producerId))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			CollectionResponse<License> response = fetchLicenses(restParam, producerId, csr, href);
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
	
	@PostMapping(value = "/producer/{producerId}/license", produces = { MediaTypes.HAL_JSON_VALUE }, consumes = {
			MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Add Producer License for CSR")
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
	public @ResponseBody ResponseEntity<RestOutput> addLicenseForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,
			@Parameter(description = "License", required = true) @RequestBody(required = true) LicenseInput licenseInput){
		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerAuthorizationControllerImpl.class).addLicense(producerId, null))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			ResponseEntity<RestOutput> response = addProducerLicenseAllLoas(restParam, producerId, licenseInput, href, csr);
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
					errorMessage = "License Already exist";
				
				else if (arrStr[0].trim().equals("CA86"))
					errorMessage = "License Does not exist to Add Loa";

				throw new InternalServerErrorException(errorMessage);
			} else
				throw new InternalServerErrorException(e);
		}
	}
	
	@PatchMapping(value = "/producers/{producerId}/county", produces = { MediaTypes.HAL_JSON_VALUE },consumes = {MediaTypes.HAL_JSON_VALUE})
	@Operation(summary = "Update the county details of a Producer")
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
	public @ResponseBody ResponseEntity<RestOutput> updateCounty(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody CountyInput countyInput) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerAuthorizationControllerImpl.class).updateCounty(producerId, null))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			return updateProducerCounty(restParam, countyInput, producerId, href, producer);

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
	
	private ResponseEntity<RestOutput> updateProducerCounty(RestServiceParam restParam, CountyInput countyInput,
			String encryptedProducerId, String href, String role)
			throws RestServiceException, BusinessException, ParseException {
		ProducerId decryptedProducerKey = new ProducerId(encryptedProducerId);
		String decryptedCompanyCode = decryptedProducerKey.getCompanyCode();
		String decryptedProducerId = DAOUtils.getJustifiedString(decryptedProducerKey.getProducerId(), 10);
		boolean status = authorizationCountyRestService.updateProducerCountyRecord(restParam, countyInput,
				decryptedCompanyCode, decryptedProducerId);
		RestOutput response = new RestOutput();
		List<String> messages = new ArrayList<>();
		if (status) {
			messages.add("Producer County Updated successfully");
			response.set_messages(messages);
			if (role == "CSR_ROLE") {
				response.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class)
						.updateCountyForCSR(encryptedProducerId, countyInput)).withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class)
						.addProducerCountyForCSR(encryptedProducerId, countyInput)).withRel("add"));
				response.add(linkTo(
						methodOn(ProducerAuthorizationControllerImpl.class).getProducerCountyDataForCSR(encryptedProducerId))
								.withRel("get"));
				response.add(linkTo(
						methodOn(ProducerAuthorizationControllerImpl.class).deleteCountyForCSR(encryptedProducerId , null))
								.withRel("delete"));
			} else if (role == "PRODUCER_ROLE") {
				response.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class)
						.updateCounty(encryptedProducerId, countyInput)).withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class)
						.addProducerCounty(encryptedProducerId, countyInput)).withRel("add"));
				response.add(linkTo(
						methodOn(ProducerAuthorizationControllerImpl.class).getProducerCountyData(encryptedProducerId))
								.withRel("get"));
				response.add(linkTo(
						methodOn(ProducerAuthorizationControllerImpl.class).deleteCounty(encryptedProducerId , null))
								.withRel("delete"));
			}
			return new ResponseEntity<>(response, HttpStatus.CREATED);
		} else {
			messages.add("Fail To Update Producer County");
			response.set_messages(messages);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
	}
	
	@GetMapping(value = "/producers/{producerId}/finra", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch the finra details of a Producer")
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
	public @ResponseBody ResponseEntity<CollectionResponse<Finra>> getProducerFinraData(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId){

		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerAuthorizationControllerImpl.class).getProducerFinraData(producerId))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			CollectionResponse<Finra> response = fetchFinraData(restParam, producerId, href, producer);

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
	
	@GetMapping(value = "/producer/{producerId}/finra", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch the Finra Details of a Producer For CSR")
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
	public @ResponseBody ResponseEntity<CollectionResponse<Finra>> getProducerFinraDataForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId){

		try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerAuthorizationControllerImpl.class).getProducerFinraDataForCSR(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			CollectionResponse<Finra> response = fetchFinraData(restParam, producerId, href, csr);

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

	private CollectionResponse<Finra> fetchFinraData(RestServiceParam restParam, String producerId, String href,
			String role) throws BusinessException {
		FinraResponse finraResponse;
		ProducerId decryptedId = new ProducerId(producerId);
		String decryptedCompanyCode = decryptedId.getCompanyCode();
		String decryptedProducerId = DAOUtils.getJustifiedString(decryptedId.getProducerId(), 10);

		List<CollectionItem<Finra>> items = new ArrayList<>();
		CollectionResponse<Finra> response = null;

		if (role.equals("PRODUCER_ROLE")) {
			finraResponse = authorizationFinraRestService.getProducerFinraData(restParam, decryptedCompanyCode,
					decryptedProducerId);
			List<Finra> finraList = finraResponse.getFinraList();
			for (Finra finraRecord : finraList) {
				CollectionItem<Finra> item = new CollectionItem<>();
				finraRecord.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class).deleteFinra(producerId, null)).withRel("delete"));
				finraRecord.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class).updateFinra(producerId, null))
						.withRel("update"));
				item.setSummary(finraRecord);
				items.add(item);
			}
			response = buildFinraCollectionWrapper(producerId, role);
			response.set_count(Integer.valueOf(items.size()));
			Links<Finra> links = response.get_links();
			links.setItem(items);
		
		} else if (role.equals("CSR_ROLE")) {
			finraResponse = authorizationFinraRestService.getProducerFinraData(restParam, decryptedCompanyCode,
					decryptedProducerId);
			List<Finra> finraList = finraResponse.getFinraList();
			for (Finra finraRecord : finraList) {
				CollectionItem<Finra> item = new CollectionItem<>();
				finraRecord.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class).deleteFinraForCSR(producerId, null)).withRel("delete"));
				finraRecord.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class).updateFinraForCSR(producerId, null))
						.withRel("update"));
				item.setSummary(finraRecord);
				items.add(item);
			}
			response = buildFinraCollectionWrapper(producerId, role);
			response.set_count(Integer.valueOf(items.size()));
			Links<Finra> links = response.get_links();
			links.setItem(items);
		}
		return response;
	}

	public CollectionResponse<Finra> buildFinraCollectionWrapper(String producerId, String role) {

		CollectionResponse<Finra> response = new CollectionResponse<>();
		if (role.equals("PRODUCER_ROLE")) {
			CollectionResponse.Links<Finra> _links = new CollectionResponse.Links<>();
			response.set_links(_links);
			_links.setSelf(simplifyLink(
					linkTo(methodOn(ProducerAuthorizationControllerImpl.class).getProducerFinraData(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE)));
		} else if (role.equals("CSR_ROLE")) {
			CollectionResponse.Links<Finra> _links = new CollectionResponse.Links<>();
			response.set_links(_links);
			_links.setSelf(simplifyLink(
					linkTo(methodOn(ProducerAuthorizationControllerImpl.class).getProducerFinraDataForCSR(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE)));
		}

		return response;
	}
	
	@PatchMapping(value = "/producers/{producerId}/license", produces = { MediaTypes.HAL_JSON_VALUE }, consumes = {
			MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Update Producer License")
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
	public @ResponseBody ResponseEntity<RestOutput> updateProducerLicense(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,
			@Parameter(description = "License", required = true) @RequestBody(required = true) LicenseInput licenseInput){
		
			try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerAuthorizationControllerImpl.class).updateProducerLicense(producerId, null))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			ResponseEntity<RestOutput> response = updateLicense(restParam, producerId, licenseInput, href, producer);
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
					errorMessage = "License Already exist";
				
				throw new InternalServerErrorException(errorMessage);
			} else
				throw new InternalServerErrorException(e);
		}
	}
	
	private ResponseEntity<RestOutput> updateLicense(RestServiceParam restParam, String producerId,
			LicenseInput license, String href, String role)
			throws RestServiceException, BusinessException {
		ProducerId decryptedProducerKey = new ProducerId(producerId);
		String decryptedCompanyCode = decryptedProducerKey.getCompanyCode();
		String decryptedProducerId = DAOUtils.getJustifiedString(decryptedProducerKey.getProducerId(), 10);
		boolean status = producerLicenseRestService.updateProducerLicenseAndLoa(restParam, decryptedCompanyCode, decryptedProducerId,
					license);
		RestOutput response = new RestOutput();
		List<String> messages = new ArrayList<>();
		if (status) {
			messages.add("Transaction Processed successfully");
			response.set_messages(messages);
			if (role == "CSR_ROLE") {
				response.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class)
						.addLicense(producerId, null)).withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class).getProducerLicenses(producerId))
						.withRel("get"));
			} else if (role == "PRODUCER_ROLE") {
				response.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class)
						.addLicense(producerId, null)).withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class).getProducerLicenses(producerId))
						.withRel("get"));
			}
			return new ResponseEntity<>(response, HttpStatus.CREATED);
		} else {
			messages.add("Fail To Update Producer License");
			response.set_messages(messages);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
	}
	
	@DeleteMapping(value = "/producer/{producerId}/license", produces = { MediaTypes.HAL_JSON_VALUE }, consumes = {
			MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Delete Producer License for CSR")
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
	public ResponseEntity<RestOutput> deleteLicenseForCSR(String producerId, LicenseDeleteInput deleteInput) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerAuthorizationControllerImpl.class).deleteLicenseForCSR(producerId, null))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			ResponseEntity<RestOutput> response = deleteProducerLicense(restParam, producerId, deleteInput, href,
					csr);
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
	
	@PatchMapping(value = "/producers/{producerId}/appointment", produces = { MediaTypes.HAL_JSON_VALUE }, consumes = {
			MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Update the Appointment LOA details of a Producer")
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
	public @ResponseBody ResponseEntity<RestOutput> updateAppointment(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,

			@RequestBody AppointmentLoaUpdateInput appointmentLoaUpdateInput) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerAuthorizationControllerImpl.class).updateAppointment(producerId, null))
							.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			return updatAppointmentLoaByRole(restParam, appointmentLoaUpdateInput, producerId, href, csr);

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

	@PatchMapping(value = "/producer/{producerId}/appointment", produces = { MediaTypes.HAL_JSON_VALUE }, consumes = {
			MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Update the Appointment LOA details of a Producer For CSR")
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
	public @ResponseBody ResponseEntity<RestOutput> updateAppointmentForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,

			@RequestBody AppointmentLoaUpdateInput appointmentLoaUpdateInput) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerAuthorizationControllerImpl.class).updateAppointment(producerId, null))
							.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			return updatAppointmentLoaByRole(restParam, appointmentLoaUpdateInput, producerId, href, producer);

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

	private ResponseEntity<RestOutput> updatAppointmentLoaByRole(RestServiceParam restParam,
			AppointmentLoaUpdateInput appointmentLoaUpdateInput, String producerId, String href, String role)
			throws DataAccessException, BusinessException {
		ProducerId decryptedProducerKey = new ProducerId(producerId);
		String decryptedCompanyCode = decryptedProducerKey.getCompanyCode();
		String decryptedProducerId = DAOUtils.getJustifiedString(decryptedProducerKey.getProducerId(), 10);
		boolean status = authorizationApptRestService.updateProducerAppointmentLoa(restParam, decryptedCompanyCode,
				decryptedProducerId, appointmentLoaUpdateInput);
		RestOutput response = new RestOutput();
		List<String> messages = new ArrayList<>();
		if (status) {
			messages.add("Producer Appointment LOA Updated successfully");
			response.set_messages(messages);
			if (role == "PRODUCER_ROLE") {
				response.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class).updateAppointment(
						new ProducerId(decryptedCompanyCode, decryptedProducerId).getEncryptedId(), null))
								.withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class).addAppointment(
						new ProducerId(decryptedCompanyCode, decryptedProducerId).getEncryptedId(), null))
								.withRel("add"));
				response.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class).getProducerAppointments(
						new ProducerId(decryptedCompanyCode, decryptedProducerId).getEncryptedId())).withRel("get"));
			} else if (role == "CSR_ROLE") {

				response.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class).updateAppointmentForCSR(
						new ProducerId(decryptedCompanyCode, decryptedProducerId).getEncryptedId(), null))
								.withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class).addAppointmentForCSR(
						new ProducerId(decryptedCompanyCode, decryptedProducerId).getEncryptedId(), null))
								.withRel("add"));
				response.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class).getProducerAppointmentsForCSR(
						new ProducerId(decryptedCompanyCode, decryptedProducerId).getEncryptedId())).withRel("get"));
			
			}
			OptionsFactory optionsFactory;
			try {
				optionsFactory = new OptionsFactory(restParam, href, RequestMethod.POST.name(),
						Arrays.asList(null, null), Appointment.class, OptionsParams.APPOINTMENT_LOA_INQUIRY);

				response.set_options(optionsFactory.getOptions());
			} catch (ClassNotFoundException e) {
				throw new InternalServerErrorException(e);
			} catch (IOException e) {
				throw new InternalServerErrorException(e);
			}
			return new ResponseEntity<>(response, HttpStatus.OK);
		} else {
			messages.add("Fail To Update Producer Appointment LOA");
			response.set_messages(messages);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
	}
	
	@DeleteMapping(value = "/producers/{producerId}/finra", produces = { MediaTypes.HAL_JSON_VALUE }, consumes = {
			MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Delete Producer Finra")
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
	public ResponseEntity<RestOutput> deleteFinra(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,

			@RequestBody FinraDeleteInput finraDeleteInput) {
		try {
			RestServiceParam restParam = init();
			return deleteFinraRecord(restParam, producerId, finraDeleteInput, producer);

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
	
	@DeleteMapping(value = "/producer/{producerId}/finra", produces = { MediaTypes.HAL_JSON_VALUE }, consumes = {
			MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Delete Producer Finra for CSR")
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
	public ResponseEntity<RestOutput> deleteFinraForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,

			@RequestBody FinraDeleteInput finraDeleteInput) {
		
		try {
			RestServiceParam restParam = init();
			return deleteFinraRecord(restParam, producerId, finraDeleteInput, csr);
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
	
	private ResponseEntity<RestOutput> deleteFinraRecord(RestServiceParam restParam, String producerId,
			FinraDeleteInput finraDeleteInput, String role)
			throws ServiceManagerException, BusinessException, ParseException {

		ProducerId decryptedKey = new ProducerId(producerId);
		String decryptedCompanyCode = decryptedKey.getCompanyCode();
		String decryptedProducerId = DAOUtils.getJustifiedString(decryptedKey.getProducerId(), 10);
		boolean status = authorizationFinraRestService.deleteFinra(restParam, decryptedCompanyCode, decryptedProducerId,
				finraDeleteInput);

		RestOutput response = new RestOutput();
		List<String> messages = new ArrayList<>();

		if (status) {
			messages.add("Transaction Processed successfully");
			response.set_messages(messages);
			if (role == "PRODUCER_ROLE") {
				response.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class).deleteFinra(producerId, null))
						.withRel(IanaLinkRelations.SELF_VALUE));
				response.add(
						linkTo(methodOn(ProducerAuthorizationControllerImpl.class).addProducerFinra(producerId, null))
								.withRel("add"));
				response.add(
						linkTo(methodOn(ProducerAuthorizationControllerImpl.class).getProducerFinraData(producerId))
								.withRel("get"));
				response.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class).updateFinra(producerId, null))
						.withRel("update"));

			} else if (role == "CSR_ROLE") {
				response.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class).deleteFinraForCSR(producerId, null))
						.withRel(IanaLinkRelations.SELF_VALUE));
				response.add(
						linkTo(methodOn(ProducerAuthorizationControllerImpl.class).addProducerFinraForCSR(producerId, null))
								.withRel("add"));
				response.add(
						linkTo(methodOn(ProducerAuthorizationControllerImpl.class).getProducerFinraDataForCSR(producerId))
								.withRel("get"));
				response.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class).updateFinraForCSR(producerId, null))
						.withRel("update"));
			}

			return new ResponseEntity<>(response, HttpStatus.OK);
		} else {
			messages.add("Fail To Delete Producer Finra");
			response.set_messages(messages);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
	}
	
	@PostMapping(value = "/producers/{producerId}/finra", produces = { MediaTypes.HAL_JSON_VALUE }, consumes = {
			MediaTypes.HAL_JSON_VALUE })
@Operation(summary = "Add the finra details of a Producer")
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
	public @ResponseBody ResponseEntity<RestOutput> addProducerFinra(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,
			@RequestBody FinraInput finraInput) {
		
		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerAuthorizationControllerImpl.class).addProducerCounty(producerId, null))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			return addProducerFinraData(restParam, finraInput, producerId, href, producer);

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

	@PostMapping(value = "/producer/{producerId}/finra", produces = { MediaTypes.HAL_JSON_VALUE }, consumes = {
			MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Add the finra details of a Producer for CSR")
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
	public @ResponseBody ResponseEntity<RestOutput> addProducerFinraForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody FinraInput finraInput) {
		
		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerAuthorizationControllerImpl.class).addProducerCounty(producerId, null))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			return addProducerFinraData(restParam, finraInput, producerId, href, csr);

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
	
	private ResponseEntity<RestOutput> addProducerFinraData(RestServiceParam restParam,
			FinraInput finraInput, String encryptedProducerId, String href, String role)
			throws RestServiceException, BusinessException, ParseException {
		ProducerId decryptedProducerKey = new ProducerId(encryptedProducerId);
		String decryptedCompanyCode = decryptedProducerKey.getCompanyCode();
		String decryptedProducerId = DAOUtils.getJustifiedString(decryptedProducerKey.getProducerId(), 10);
		boolean status = authorizationFinraRestService.addProducerFinraRecord(restParam, finraInput,
				decryptedCompanyCode, decryptedProducerId);
		RestOutput response = new RestOutput();
		List<String> messages = new ArrayList<>();
		if (status) {
			messages.add("Transaction Processed successfully");
			response.set_messages(messages);
			if (role == "CSR_ROLE") {
				response.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class)
						.addProducerFinraForCSR(encryptedProducerId, finraInput)).withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class)
						.getProducerFinraDataForCSR(encryptedProducerId)).withRel("get"));
			} else if (role == "PRODUCER_ROLE") {
				response.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class)
						.addProducerFinra(encryptedProducerId, finraInput)).withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class)
						.getProducerFinraData(encryptedProducerId)).withRel("get"));
			}
			return new ResponseEntity<>(response, HttpStatus.CREATED);
		} else {
			messages.add("Fail To Add Producer Finra");
			response.set_messages(messages);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
	}
	
	@PatchMapping(value = "/producers/{producerId}/finra", produces = { MediaTypes.HAL_JSON_VALUE },consumes = {MediaTypes.HAL_JSON_VALUE})
	@Operation(summary = "Update the finra details of a Producer")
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
	public @ResponseBody ResponseEntity<RestOutput> updateFinra(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody FinraUpdateInput finraUpdateInput) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerAuthorizationControllerImpl.class).updateCounty(producerId, null))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			return updateProducerFinra(restParam, finraUpdateInput, producerId, href, producer);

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
	
	@PatchMapping(value = "/producer/{producerId}/finra", produces = { MediaTypes.HAL_JSON_VALUE },consumes = {MediaTypes.HAL_JSON_VALUE})
	@Operation(summary = "Update the finra details of a Producer for CSR")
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
	public @ResponseBody ResponseEntity<RestOutput> updateFinraForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody FinraUpdateInput finraUpdateInput) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerAuthorizationControllerImpl.class).updateCounty(producerId, null))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			return updateProducerFinra(restParam, finraUpdateInput, producerId, href, csr);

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
	
	private ResponseEntity<RestOutput> updateProducerFinra(RestServiceParam restParam, FinraUpdateInput finraUpdateInput,
			String encryptedProducerId, String href, String role)
			throws RestServiceException, BusinessException, ParseException {
		ProducerId decryptedProducerKey = new ProducerId(encryptedProducerId);
		String decryptedCompanyCode = decryptedProducerKey.getCompanyCode();
		String decryptedProducerId = DAOUtils.getJustifiedString(decryptedProducerKey.getProducerId(), 10);
		boolean status = authorizationFinraRestService.updateProducerFinraRecord(restParam, finraUpdateInput,
				decryptedCompanyCode, decryptedProducerId);
		RestOutput response = new RestOutput();
		List<String> messages = new ArrayList<>();
		if (status) {
			messages.add("Producer Finra Updated Successfully");
			response.set_messages(messages);
			if (role == "CSR_ROLE") {
				response.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class)
						.updateFinraForCSR(encryptedProducerId, finraUpdateInput)).withRel(IanaLinkRelations.SELF_VALUE));
				/*response.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class)
						.addProducerFinra(encryptedProducerId, finraInput)).withRel(IanaLinkRelations.SELF_VALUE));*/
				response.add(linkTo(
						methodOn(ProducerAuthorizationControllerImpl.class).getProducerFinraDataForCSR(encryptedProducerId))
								.withRel("get"));
			} else if (role == "PRODUCER_ROLE") {
				response.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class)
						.updateFinra(encryptedProducerId, finraUpdateInput)).withRel(IanaLinkRelations.SELF_VALUE));
				/*response.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class)
						.addProducerFinra(encryptedProducerId, finraUpdateInput)).withRel(IanaLinkRelations.SELF_VALUE));*/
				response.add(linkTo(
						methodOn(ProducerAuthorizationControllerImpl.class).getProducerFinraData(encryptedProducerId))
								.withRel("get"));
			}
			return new ResponseEntity<>(response, HttpStatus.CREATED);
		} else {
			messages.add("Fail To Update Producer Finra");
			response.set_messages(messages);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
	}
	
	@GetMapping(value = "/producer/{producerId}/licenseLoas", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch All LOA Details For CSR")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Success", content = {
				@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = LicenseResponse.class)) }),
				@ApiResponse(responseCode = "400", description = "Bad Request", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "401", description = "Unauthorized", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "404", description = "Not Found", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "500", description = "Internal Server Error", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }) })
	public @ResponseBody ResponseEntity<LicenseResponse> getAllLicenseLoasForCSR(
			@Parameter(description = "Producer Id", required = true) @RequestHeader(value = "producerId", required = true) String producerId,
			@Parameter(description = "State Code", required = true) @RequestHeader(value = "stateCode", required = true) String stateCode){
		
		try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerAuthorizationControllerImpl.class).getAllLicenseLoasForCSR(producerId ,""))
							.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			LicenseResponse response = fetchLoas(restParam, producerId, csr, href, stateCode);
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
	
	@PatchMapping(value = "/producer/{producerId}/license", produces = { MediaTypes.HAL_JSON_VALUE }, consumes = {
			MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Update Producer License For CSR")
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
	public @ResponseBody ResponseEntity<RestOutput> updateLicenseForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@Parameter(description = "License", required = true) @RequestBody(required = true) LicenseInput licenseInput){
		
		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerAuthorizationControllerImpl.class).updateLicenseForCSR(producerId, null))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			ResponseEntity<RestOutput> response = updateLicense(restParam, producerId, licenseInput, href, csr);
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
					errorMessage = "License Already exist";
				
				throw new InternalServerErrorException(errorMessage);
			} else
				throw new InternalServerErrorException(e);
		}
	}
	
	@GetMapping(value = "/producer/{producerId}/county", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch the county details of a Producer for CSR")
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
	public @ResponseBody ResponseEntity<CollectionResponse<County>> getProducerCountyDataForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId){

		try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerAuthorizationControllerImpl.class).getProducerCountyDataForCSR(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			CollectionResponse<County> response = fetchCountyData(restParam, producerId, href, csr);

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
	
	@PostMapping(value = "/producer/{producerId}/county", produces = { MediaTypes.HAL_JSON_VALUE }, consumes = {
			MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Add the county details of a Producer for CSR")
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
	public @ResponseBody ResponseEntity<RestOutput> addProducerCountyForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody CountyInput countyInput) {
		
		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerAuthorizationControllerImpl.class).addProducerCountyForCSR(producerId, null))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			return addProducerCountyData(restParam, countyInput, producerId, href, csr);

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
	
	@PatchMapping(value = "/producer/{producerId}/county", produces = { MediaTypes.HAL_JSON_VALUE },consumes = {MediaTypes.HAL_JSON_VALUE})
	@Operation(summary = "Update the county details of a Producer for CSR")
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
	public @ResponseBody ResponseEntity<RestOutput> updateCountyForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody CountyInput countyInput) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerAuthorizationControllerImpl.class).updateCountyForCSR(producerId, null))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			return updateProducerCounty(restParam, countyInput, producerId, href, csr);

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
	
	@DeleteMapping(value = "/producer/{producerId}/county", produces = { MediaTypes.HAL_JSON_VALUE }, consumes = {
			MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Delete Producer County for CSR")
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
	public ResponseEntity<RestOutput> deleteCountyForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,
			@RequestBody CountyDeleteInput countyDeleteInput) {
		try {
			RestServiceParam restParam = init();
			return deleteCountyRecord(restParam, producerId, countyDeleteInput, csr);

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
	
	@GetMapping(value = "/producers/{producerId}/ceTraining", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch the CE/Training details of a Producer")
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
	public @ResponseBody ResponseEntity<CollectionResponse<Conted>> getProducerCETrainingData(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId){

		try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerAuthorizationControllerImpl.class).getProducerCETrainingData(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			CollectionResponse<Conted> response = fetchContedData(restParam, producerId, href, producer);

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
	
	private CollectionResponse<Conted> fetchContedData(RestServiceParam restParam, String producerId,
			String href, String role) throws BusinessException {
		ContedResponse contedResponse;
		ProducerId decryptedId = new ProducerId(producerId);
		String decryptedCompanyCode = decryptedId.getCompanyCode();
		String decryptedProducerId = DAOUtils.getJustifiedString(decryptedId.getProducerId(), 10);

		List<CollectionItem<Conted>> items = new ArrayList<>();

		CollectionResponse<Conted> response = null;

		if (role.equals("PRODUCER_ROLE")) {
			contedResponse = authorizationContedRestService.getProducerContedData(restParam, decryptedCompanyCode,
					decryptedProducerId);
			List<Conted> conted = contedResponse.getContedList();
			for (Conted contedRecord : conted) {
				CollectionItem<Conted> item = new CollectionItem<>();
				item.setSummary(contedRecord);
				items.add(item);
			}
			response = buildContedCollectionWrapper(producerId, role);
			response.set_count(Integer.valueOf(items.size()));
			Links<Conted> links = response.get_links();
			links.setItem(items);
		} else if (role.equals("CSR_ROLE")) {
			contedResponse = authorizationContedRestService.getProducerContedData(restParam, decryptedCompanyCode,
					decryptedProducerId);
			List<Conted> conted = contedResponse.getContedList();
			for (Conted contedRecord : conted) {
				CollectionItem<Conted> item = new CollectionItem<>();
				item.setSummary(contedRecord);
				items.add(item);
			}
			response = buildContedCollectionWrapper(producerId, role);
			response.set_count(Integer.valueOf(items.size()));
			Links<Conted> links = response.get_links();
			links.setItem(items);
		}
		return response;
	}
	
	public CollectionResponse<Conted> buildContedCollectionWrapper(String producerId, String role) {

		CollectionResponse<Conted> response = new CollectionResponse<>();
		if (role.equals("PRODUCER_ROLE")) {
			CollectionResponse.Links<Conted> _links = new CollectionResponse.Links<>();
			response.set_links(_links);
			_links.setSelf(simplifyLink(
					linkTo(methodOn(ProducerAuthorizationControllerImpl.class).getProducerCETrainingData(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE)));
		} else if (role.equals("CSR_ROLE")) {
			CollectionResponse.Links<Conted> _links = new CollectionResponse.Links<>();
			response.set_links(_links);
			_links.setSelf(simplifyLink(
					linkTo(methodOn(ProducerAuthorizationControllerImpl.class).getProducerCETrainingDataForCSR(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE)));
		}

		return response;
	}
	
	@PostMapping(value = "/producers/{producerId}/ceTraining", produces = { MediaTypes.HAL_JSON_VALUE }, consumes = {
			MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Add the CE/Training details of a Producer")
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
	public @ResponseBody ResponseEntity<RestOutput> addProducerCETraining(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody ContedInput contedInput) {
		
		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerAuthorizationControllerImpl.class).addProducerCETraining(producerId, null))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			return addProducerCETrainingData(restParam, contedInput, producerId, href, producer);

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
	
	private ResponseEntity<RestOutput> addProducerCETrainingData(RestServiceParam restParam,
			ContedInput contedInput, String encryptedProducerId, String href, String role)
			throws RestServiceException, BusinessException, ParseException {
		ProducerId decryptedProducerKey = new ProducerId(encryptedProducerId);
		String decryptedCompanyCode = decryptedProducerKey.getCompanyCode();
		String decryptedProducerId = DAOUtils.getJustifiedString(decryptedProducerKey.getProducerId(), 10);
		boolean status = authorizationContedRestService.addProducerCETrainingData(restParam, contedInput,
				decryptedCompanyCode, decryptedProducerId);
		RestOutput response = new RestOutput();
		List<String> messages = new ArrayList<>();
		if (status) {
			messages.add("Transaction Processed successfully");
			response.set_messages(messages);
			if (role == "CSR_ROLE") {
				response.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class)
						.addProducerCETrainingForCSR(encryptedProducerId, contedInput)).withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class)
						.getProducerCETrainingDataForCSR(encryptedProducerId)).withRel("get"));
			} else if (role == "PRODUCER_ROLE") {
				response.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class)
						.addProducerCETraining(encryptedProducerId, contedInput)).withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class)
						.getProducerCETrainingData(encryptedProducerId)).withRel("get"));
			}
			return new ResponseEntity<>(response, HttpStatus.CREATED);
		} else {
			messages.add("Fail To Add Producer CE/Training");
			response.set_messages(messages);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
	}
	
	@PatchMapping(value = "/producers/{producerId}/ceTraining", produces = { MediaTypes.HAL_JSON_VALUE },consumes = {MediaTypes.HAL_JSON_VALUE})
	@Operation(summary = "Update the CE/Training details of a Producer")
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
	public @ResponseBody ResponseEntity<RestOutput> updateCETraining(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody ContedInput contedInput) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerAuthorizationControllerImpl.class).updateCETraining(producerId, new ContedInput()))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			return updateProducerCETraining(restParam, contedInput, producerId, href, producer);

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
	
	private ResponseEntity<RestOutput> updateProducerCETraining(RestServiceParam restParam, ContedInput contedInput,
			String encryptedProducerId, String href, String role)
			throws RestServiceException, BusinessException, ParseException {
		ProducerId decryptedProducerKey = new ProducerId(encryptedProducerId);
		String decryptedCompanyCode = decryptedProducerKey.getCompanyCode();
		String decryptedProducerId = DAOUtils.getJustifiedString(decryptedProducerKey.getProducerId(), 10);
		boolean status = authorizationContedRestService.updateProducerCETrainingRecord(restParam, contedInput,
				decryptedCompanyCode, decryptedProducerId);
		RestOutput response = new RestOutput();
		List<String> messages = new ArrayList<>();
		if (status) {
			messages.add("Producer CE/Training Updated successfully");
			response.set_messages(messages);
			if (role == "CSR_ROLE") {
				response.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class)
						.updateProducerCETrainingForCSR(encryptedProducerId, contedInput)).withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class)
						.addProducerCETrainingForCSR(encryptedProducerId, contedInput)).withRel("add"));
				response.add(linkTo(
						methodOn(ProducerAuthorizationControllerImpl.class).getProducerCETrainingDataForCSR(encryptedProducerId))
								.withRel("get"));
				response.add(linkTo(
						methodOn(ProducerAuthorizationControllerImpl.class).deleteProducerCETrainingForCSR(encryptedProducerId , new ContedDeleteInput()))
								.withRel("delete"));
			} else if (role == "PRODUCER_ROLE") {
				response.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class)
						.updateCETraining(encryptedProducerId, contedInput)).withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class)
						.addProducerCETraining(encryptedProducerId, contedInput)).withRel("add"));
				response.add(linkTo(
						methodOn(ProducerAuthorizationControllerImpl.class).getProducerCETrainingData(encryptedProducerId))
								.withRel("get"));
				response.add(linkTo(
						methodOn(ProducerAuthorizationControllerImpl.class).deleteCETraining(encryptedProducerId , null))
								.withRel("delete"));
			}
			return new ResponseEntity<>(response, HttpStatus.CREATED);
		} else {
			messages.add("Fail To Update Producer CE/Training");
			response.set_messages(messages);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
	}
	
	@DeleteMapping(value = "/producers/{producerId}/ceTraining", produces = { MediaTypes.HAL_JSON_VALUE }, consumes = {
			MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Delete Producer CE/Training")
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
	public ResponseEntity<RestOutput> deleteCETraining(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,
			@RequestBody ContedDeleteInput contedDeleteInput) {
		try {
			RestServiceParam restParam = init();
			return deleteCETrainingRecord(restParam, producerId, contedDeleteInput, producer);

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
	
	private ResponseEntity<RestOutput> deleteCETrainingRecord(RestServiceParam restParam, String producerId,
			ContedDeleteInput contedDeleteInput, String role) throws ServiceManagerException, BusinessException, ParseException {

		ProducerId decryptedKey = new ProducerId(producerId);
		String decryptedCompanyCode = decryptedKey.getCompanyCode();
		String decryptedProducerId = DAOUtils.getJustifiedString(decryptedKey.getProducerId(), 10);
		boolean status = authorizationContedRestService.deleteCETrainingRecord(restParam, decryptedCompanyCode,
				decryptedProducerId, contedDeleteInput);

		RestOutput response = new RestOutput();
		List<String> messages = new ArrayList<>();

		if (status) {
			messages.add("Transaction Processed successfully");
			response.set_messages(messages);
			if (role == "PRODUCER_ROLE") {
				response.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class).deleteCETraining(producerId, new ContedDeleteInput()))
						.withRel(IanaLinkRelations.SELF_VALUE));
				response.add(
						linkTo(methodOn(ProducerAuthorizationControllerImpl.class).addProducerCETraining(producerId, new ContedInput()))
								.withRel("add"));
				response.add(
						linkTo(methodOn(ProducerAuthorizationControllerImpl.class).updateCETraining(producerId, new ContedInput()))
								.withRel("update"));
				response.add(
						linkTo(methodOn(ProducerAuthorizationControllerImpl.class).getProducerCETrainingData(producerId))
								.withRel("get"));

			} else if (role == "CSR_ROLE") {
				response.add(linkTo(methodOn(ProducerAuthorizationControllerImpl.class).deleteProducerCETrainingForCSR(producerId, new ContedDeleteInput()))
						.withRel(IanaLinkRelations.SELF_VALUE));
				response.add(
						linkTo(methodOn(ProducerAuthorizationControllerImpl.class).addProducerCETrainingForCSR(producerId, new ContedInput()))
								.withRel("add"));
				response.add(
						linkTo(methodOn(ProducerAuthorizationControllerImpl.class).getProducerCETrainingDataForCSR(producerId))
								.withRel("get"));
			}

			return new ResponseEntity<>(response, HttpStatus.OK);
		} else {
			messages.add("Fail To Delete Producer CE/Training");
			response.set_messages(messages);
		
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
	}
	
	@GetMapping(value = "/producer/{producerId}/ceTraining", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch the CE/Training details of a Producer for CSR")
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
	public @ResponseBody ResponseEntity<CollectionResponse<Conted>> getProducerCETrainingDataForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId){

		try {
			RestServiceParam restParam = init();
			String href = linkTo(
					methodOn(ProducerAuthorizationControllerImpl.class).getProducerCETrainingDataForCSR(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			CollectionResponse<Conted> response = fetchContedData(restParam, producerId, href, csr);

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
	
	@PostMapping(value = "/producer/{producerId}/ceTraining", produces = { MediaTypes.HAL_JSON_VALUE }, consumes = {
			MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Add the CE/Training details of a Producer for CSR")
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
	public @ResponseBody ResponseEntity<RestOutput> addProducerCETrainingForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody ContedInput contedInput) {
		
		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerAuthorizationControllerImpl.class).addProducerCETrainingForCSR(producerId, new ContedInput()))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			return addProducerCETrainingData(restParam, contedInput, producerId, href, csr);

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
	
	@PatchMapping(value = "/producer/{producerId}/ceTraining", produces = { MediaTypes.HAL_JSON_VALUE },consumes = {MediaTypes.HAL_JSON_VALUE})
	@Operation(summary = "Update the CE/Training details of a Producer for CSR")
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
	public @ResponseBody ResponseEntity<RestOutput> updateProducerCETrainingForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody ContedInput contedInput) {
		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerAuthorizationControllerImpl.class).updateProducerCETrainingForCSR(producerId, null))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			return updateProducerCETraining(restParam, contedInput, producerId, href, csr);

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
	
	@DeleteMapping(value = "/producer/{producerId}/ceTraining", produces = { MediaTypes.HAL_JSON_VALUE }, consumes = {
			MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Delete Producer CE Training for CSR")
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
	public ResponseEntity<RestOutput> deleteProducerCETrainingForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,
			@RequestBody ContedDeleteInput contedDeleteInput) {
		try {
			RestServiceParam restParam = init();
			return deleteCETrainingRecord(restParam, producerId, contedDeleteInput, csr);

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
