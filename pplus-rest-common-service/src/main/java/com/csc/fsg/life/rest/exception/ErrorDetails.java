package com.csc.fsg.life.rest.exception;

import java.util.List;

import org.springframework.http.HttpStatus;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/* Modifications: ENH1332 */

@JsonInclude(Include.NON_NULL)
public class ErrorDetails
{
	private HttpStatus status;
	private String message;
	private List<JsonNode> details = null;
	private List<String> errors = null;
	private int code;
	private String reason;


	public ErrorDetails(Exception e, HttpStatus status, String reason)
	{
		this.status = status;
		this.message = e.getMessage();
		this.code = status.value();
		this.reason = reason;
	}

	public ErrorDetails(String message, HttpStatus status)
	{
		this.status = status;
		this.message = message;
		this.code = status.value();
		this.reason = status.getReasonPhrase();
	}

	public ErrorDetails(String message, HttpStatus status, String reason)
	{
		this.status = status;
		this.message = message;
		this.code = status.value();
		this.reason = reason;
	}

	public ErrorDetails(String message, List<JsonNode> details, HttpStatus status, String reason)
	{
		this.status = status;
		this.message = message;
		this.details = details;
		this.code = status.value();
		this.reason = reason;
	}

	public ErrorDetails(String message, HttpStatus status, String reason, List<String> errors)
	{
		this.status = status;
		this.message = message;
		this.errors = errors;
		this.code = status.value();
		this.reason = reason;
	}
	
	@JsonIgnore
	public HttpStatus getStatus()
	{
		return status;
	}

	@JsonProperty("status")
	public int getCode()
	{
		return code;
	}

	public String getReason()
	{
		return reason;
	}

	public String getMessage()
	{
		return message;
	}

	public List<JsonNode> getDetails()
	{
		return details;
	}

	public List<String> getErrors()
	{
		return errors;
	}
	
}
