package com.csc.fsg.life.rest.exception;

import org.springframework.http.HttpStatus;

public class UnprocessableEntityException
	extends RestServiceException
{
	static private final long serialVersionUID = -7553814892043855503L;

	public UnprocessableEntityException(String message)
	{
		super(new ErrorDetails(message, HttpStatus.UNPROCESSABLE_ENTITY));
	}
}
