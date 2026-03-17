package com.csc.fsg.life.rest.exception;

import org.springframework.http.HttpStatus;

public class NotFoundException
	extends RestServiceException
{
	static private final long serialVersionUID = 7080275951520271522L;

	public NotFoundException(String message)
	{
		super(new ErrorDetails(message, HttpStatus.NOT_FOUND));
	}
}
