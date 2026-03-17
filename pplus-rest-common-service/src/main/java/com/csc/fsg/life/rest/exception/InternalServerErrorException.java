package com.csc.fsg.life.rest.exception;

import org.springframework.http.HttpStatus;

/* Modifications: ENH1332 */

public class InternalServerErrorException
	extends RestServiceException
{
	static private final long serialVersionUID = 7065634828295628077L;

	public InternalServerErrorException(String message)
	{
		super(new ErrorDetails(message, HttpStatus.INTERNAL_SERVER_ERROR));
	}

	public InternalServerErrorException(Exception e)
	{
		super(new ErrorDetails(e, HttpStatus.INTERNAL_SERVER_ERROR, HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase()));
	}
}
