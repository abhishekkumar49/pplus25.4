package com.csc.fsg.life.rest.exception;

import org.springframework.http.HttpStatus;

public class UnauthorizedException
	extends RestServiceException
{
	static private final long serialVersionUID = 1210988492834617355L;
	static private final String DEFAULT_MESSAGE = "User not authorized";
	public UnauthorizedException()
	{
		super(new ErrorDetails(DEFAULT_MESSAGE, HttpStatus.UNAUTHORIZED, HttpStatus.UNAUTHORIZED.getReasonPhrase()));
	}

	public UnauthorizedException(String message)
	{
		super(new ErrorDetails(message, HttpStatus.UNAUTHORIZED));
	}
	public UnauthorizedException(String message, String reason)
	{
		super(new ErrorDetails((message == null) ? DEFAULT_MESSAGE : message,
								HttpStatus.UNAUTHORIZED,
							   (reason == null) ? HttpStatus.UNAUTHORIZED.getReasonPhrase() : reason));
	}
}
