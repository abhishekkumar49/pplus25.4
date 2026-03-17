package com.csc.fsg.life.rest.authn.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.MediaTypes;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.csc.fsg.life.rest.exception.ErrorDetails;
import com.csc.fsg.life.rest.exception.InternalServerErrorException;
import com.csc.fsg.life.rest.exception.RestServiceException;
import com.csc.fsg.life.rest.security.AuthenticationService;
import com.csc.fsg.life.rest.security.AuthnResponse;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
/*import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;*/

/* Modifications: T0243 */

@RestController
@RequestMapping(value = "")
//@Api(tags = { "Authentication" })
@Tag(name = "Authentication")
public class AuthenticationControllerImpl
	implements AuthenticationController
{
	@Autowired
	AuthenticationService authnService = null;

	@PostMapping(value = "login", produces = { MediaTypes.HAL_JSON_VALUE })
//	@ApiOperation(value = "Authenticate a User", response = AuthnResponse.class)
//	@ApiResponses(value = {
//			@ApiResponse(code = 200, response = AuthnResponse.class, message = "Success"),
//			@ApiResponse(code = 400, response = ErrorDetails.class, message = "Bad Request"),
//			@ApiResponse(code = 401, response = ErrorDetails.class, message = "Unauthorized"),
//			@ApiResponse(code = 404, response = ErrorDetails.class, message = "Not Found"),
//			@ApiResponse(code = 500, response = ErrorDetails.class, message = "Internal Server Error") 
//	})
	@Operation(summary = "Authenticate a User")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Success", content = {
			@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = AuthnResponse.class)) }),
			@ApiResponse(responseCode = "400", description = "Bad Request", content = {
					@Content(mediaType = "application/xml", schema = @Schema(implementation = ErrorDetails.class)) }),
			@ApiResponse(responseCode = "401", description = "Unauthorized", content = {
					@Content(mediaType = "application/xml", schema = @Schema(implementation = ErrorDetails.class)) }),
			@ApiResponse(responseCode = "404", description = "Not Found", content = {
					@Content(mediaType = "application/xml", schema = @Schema(implementation = ErrorDetails.class)) }),
			@ApiResponse(responseCode = "500", description = "Internal Server Error", content = {
					@Content(mediaType = "application/xml", schema = @Schema(implementation = ErrorDetails.class)) }) })
	public @ResponseBody ResponseEntity<AuthnResponse> login(
//				@ApiParam(value = "Username", required = true) @RequestHeader(value = "X-DXC-UserName", required = true) String userName,
//				@ApiParam(value = "Password", required = true) @RequestHeader(value = "X-DXC-Password", required = true) String password) 
			@Parameter(description = "Username", required = true) @RequestHeader(value = "X-DXC-UserName", required = true) String userName,
			@Parameter(description = "Password", required = true) @RequestHeader(value = "X-DXC-Password", required = true) String password)
	{
		try {
			AuthnResponse response = authnService.login(userName, password);
			return new ResponseEntity<>(response, HttpStatus.OK);
		}
		catch (RestServiceException e) {
			e.printStackTrace();
			throw e;
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new InternalServerErrorException(e);
		}
	}

	@PostMapping(value = "logout")
//	@ApiOperation(value = "Invalidate Security Token")
//	@ApiResponses(value = {
//			@ApiResponse(code = 200, response = AuthnResponse.class, message = "Success"),
//			@ApiResponse(code = 400, response = ErrorDetails.class, message = "Bad Request"),
//			@ApiResponse(code = 401, response = ErrorDetails.class, message = "Unauthorized"),
//			@ApiResponse(code = 404, response = ErrorDetails.class, message = "Not Found"),
//			@ApiResponse(code = 500, response = ErrorDetails.class, message = "Internal Server Error") 
//	})
	@Operation(summary = "Invalidate Security Token")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Success", content = {
				@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = AuthnResponse.class)) }),
				@ApiResponse(responseCode = "400", description = "Bad Request", content = {
						@Content(mediaType = "application/xml", schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "401", description = "Unauthorized", content = {
						@Content(mediaType = "application/xml", schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "404", description = "Not Found", content = {
						@Content(mediaType = "application/xml", schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "500", description = "Internal Server Error", content = {
						@Content(mediaType = "application/xml", schema = @Schema(implementation = ErrorDetails.class)) }) })
	public @ResponseBody ResponseEntity<Void> logout(
//				@ApiParam(value = "Auth Token", required = true) @RequestHeader(value = "X-DXC-Authn-Token", required = true) String authToken)
			@Parameter(description = "Auth Token", required = true) @RequestHeader(value = "X-DXC-Authn-Token", required = true) String authToken)
	{
		try {
			authnService.logout(authToken);
			return new ResponseEntity<>(HttpStatus.OK);
		}
		catch (RestServiceException e) {
			e.printStackTrace();
			throw e;
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new InternalServerErrorException(e);
		}
	}
}
