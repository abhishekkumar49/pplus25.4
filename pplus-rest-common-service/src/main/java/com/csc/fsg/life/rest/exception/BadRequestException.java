package com.csc.fsg.life.rest.exception;

import org.springframework.http.HttpStatus;

public class BadRequestException
	extends RestServiceException
{
	static private final long serialVersionUID = -8700043171379722165L;

	public BadRequestException(String message)
	{
		super(new ErrorDetails(message, HttpStatus.BAD_REQUEST));
	}
}
