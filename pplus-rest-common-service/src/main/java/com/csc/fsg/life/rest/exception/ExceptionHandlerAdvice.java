package com.csc.fsg.life.rest.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ExceptionHandlerAdvice
{
	@ExceptionHandler(RestServiceException.class)
	public ResponseEntity<ErrorDetails> handleException(RestServiceException e)
	{
		ErrorDetails details = e.getErrorDetails();
		return ResponseEntity.status(details.getStatus()).body(details);
	}
}
