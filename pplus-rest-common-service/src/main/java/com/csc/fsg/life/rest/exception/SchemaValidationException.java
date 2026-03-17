package com.csc.fsg.life.rest.exception;

import java.util.List;

import org.springframework.http.HttpStatus;

import com.fasterxml.jackson.databind.JsonNode;

/* Modifications: ENH1332 */

public class SchemaValidationException 
	extends RestServiceException
{
	private static final long serialVersionUID = 5826518397206628261L;

	private static final String INVALID_JSON_SCHEMA_MESSAGE = "Schema Validation Errors"; 
	

	public SchemaValidationException(List<JsonNode> details, HttpStatus status, String reason)
	{
		super(new ErrorDetails(INVALID_JSON_SCHEMA_MESSAGE, details, status, reason));
	}
	
	public SchemaValidationException(String message)
	{
		super(new ErrorDetails(INVALID_JSON_SCHEMA_MESSAGE, HttpStatus.INTERNAL_SERVER_ERROR, message));
	}

}