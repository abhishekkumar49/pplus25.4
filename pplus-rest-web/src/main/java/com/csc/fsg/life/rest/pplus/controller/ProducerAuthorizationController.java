package com.csc.fsg.life.rest.pplus.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.ResponseBody;

import com.csc.fsg.life.rest.model.CollectionResponse;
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
import com.csc.fsg.life.rest.pplus.response.LicenseResponse;
import io.swagger.v3.oas.annotations.Parameter;

/* Modifications: ENH1323 */

public interface ProducerAuthorizationController {

	public @ResponseBody ResponseEntity<CollectionResponse<Appointment>> getProducerAppointments(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId);
	
	public @ResponseBody ResponseEntity<CollectionResponse<Appointment>> getProducerAppointmentsForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId);

	public ResponseEntity<CollectionResponse<License>> getProducerLicenses(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId);

	public ResponseEntity<CollectionResponse<County>> getProducerCountyData(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId);

	public ResponseEntity<RestOutput> addLicense(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,

			@RequestBody(required = true) LicenseInput licenseInput);
	
	public @ResponseBody ResponseEntity<LicenseResponse> getAllLicenseLoas(String producerId, String stateCode);
		
	public @ResponseBody ResponseEntity<RestOutput> addAppointment(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,

			@RequestBody AppointmentInput appointmentInput);
	
	public @ResponseBody ResponseEntity<RestOutput> addAppointmentForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,

			@RequestBody AppointmentInput appointmentInput);
	
	public @ResponseBody ResponseEntity<AppointmentLoaResponse> getAllAppointmentLoas(String producerId, String stateCode, String apptType);
	
	public @ResponseBody ResponseEntity<AppointmentLoaResponse> getAllAppointmentLoasForCSR(String producerId, String stateCode, String apptType);
	
	public ResponseEntity<RestOutput> deleteAppointment(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,

			@RequestBody AppointmentLoaDeleteInput appointmentLoaDeleteInput);
	
	public ResponseEntity<RestOutput> deleteAppointmentForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,

			@RequestBody AppointmentLoaDeleteInput appointmentLoaDeleteInput);
	
	public @ResponseBody ResponseEntity<RestOutput> deleteLicense(
			@Parameter(description = "Producer Id", required = true) @PathVariable (value="producerId", required = true )String producerId,

			@RequestBody LicenseDeleteInput deleteInput);
	
	public @ResponseBody ResponseEntity<RestOutput> addProducerCounty(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,

			@RequestBody CountyInput countyInput);
	
	public ResponseEntity<RestOutput> deleteCounty(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,

			@RequestBody CountyDeleteInput countyDeleteInput);
	
	public ResponseEntity<CollectionResponse<License>> getProducerLicensesForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId);

	public ResponseEntity<RestOutput> addLicenseForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,
			@RequestBody(required = true) LicenseInput licenseInput);
	
	public ResponseEntity<RestOutput> updateCounty(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,
			@RequestBody(required = true) CountyInput countyInput);
	
	public ResponseEntity<CollectionResponse<Finra>> getProducerFinraData(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId);
	
	public ResponseEntity<CollectionResponse<Finra>> getProducerFinraDataForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId);
	
	public @ResponseBody ResponseEntity<RestOutput> updateProducerLicense(
			@Parameter(description = "Producer Id", required = true) @PathVariable (value="producerId", required = true )String producerId,
			@RequestBody LicenseInput licenseInput);
	
	public @ResponseBody ResponseEntity<RestOutput> deleteLicenseForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,
			@RequestBody LicenseDeleteInput deleteInput);
	
	public @ResponseBody ResponseEntity<RestOutput> updateAppointment(	
			@Parameter(description = "Producer Id", required = true) @PathVariable (value="producerId", required = true )String producerId,
			@RequestBody AppointmentLoaUpdateInput appointmentLoaUpdateInput);
	
	public @ResponseBody ResponseEntity<RestOutput> updateAppointmentForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable (value="producerId", required = true )String producerId,

			@RequestBody AppointmentLoaUpdateInput appointmentLoaUpdateInput);
	
	public ResponseEntity<RestOutput> deleteFinra(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,
			@RequestBody FinraDeleteInput finraDeleteInput);
	
	public @ResponseBody ResponseEntity<RestOutput> deleteFinraForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,
			@RequestBody FinraDeleteInput finraDeleteInput);
	
	public @ResponseBody ResponseEntity<RestOutput> addProducerFinra(
			@Parameter(description = "Producer Id", required = true) @PathVariable (value="producerId", required = true )String producerId,
			@RequestBody FinraInput finraInput);
	
	public ResponseEntity<RestOutput> updateFinra(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,
			@RequestBody(required = true) FinraUpdateInput finraUpdateInput);
	
	public @ResponseBody ResponseEntity<LicenseResponse> getAllLicenseLoasForCSR(String producerId, String stateCode);
	
	public @ResponseBody ResponseEntity<RestOutput> updateLicenseForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable (value="producerId", required = true )String producerId,
			@RequestBody LicenseInput licenseInput);
	
	public @ResponseBody ResponseEntity<RestOutput> addProducerFinraForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable (value="producerId", required = true )String producerId,
			@RequestBody FinraInput finraInput);
	
	public ResponseEntity<RestOutput> updateFinraForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,
			@RequestBody(required = true) FinraUpdateInput finraUpdateInput);
	
	public ResponseEntity<CollectionResponse<County>> getProducerCountyDataForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId);

	public @ResponseBody ResponseEntity<RestOutput> addProducerCountyForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable (value="producerId", required = true )String producerId,
			@RequestBody CountyInput countyInput);
	
	public ResponseEntity<RestOutput> updateCountyForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,
			@RequestBody(required = true) CountyInput countyInput);
	
	public ResponseEntity<RestOutput> deleteCountyForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,
			@RequestBody CountyDeleteInput countyDeleteInput);
	
	public ResponseEntity<CollectionResponse<Conted>> getProducerCETrainingData(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId);

	
	public @ResponseBody ResponseEntity<RestOutput> addProducerCETraining(
			@Parameter(description = "Producer Id", required = true) @PathVariable (value="producerId", required = true )String producerId,
			@RequestBody ContedInput contedInput);
	
	public ResponseEntity<RestOutput> updateCETraining(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,
			@RequestBody(required = true) ContedInput contedInput);
	
	public ResponseEntity<RestOutput> deleteCETraining(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,
			@RequestBody ContedDeleteInput contedDeleteInput);
	
	public ResponseEntity<CollectionResponse<Conted>> getProducerCETrainingDataForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId);
	
	public @ResponseBody ResponseEntity<RestOutput> addProducerCETrainingForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable (value="producerId", required = true )String producerId,
			@RequestBody ContedInput contedInput);
	
	public ResponseEntity<RestOutput> updateProducerCETrainingForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,
			@RequestBody(required = true) ContedInput contedInput);
	
	public ResponseEntity<RestOutput> deleteProducerCETrainingForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,
			@RequestBody ContedDeleteInput contedDeleteInput);
	
}
