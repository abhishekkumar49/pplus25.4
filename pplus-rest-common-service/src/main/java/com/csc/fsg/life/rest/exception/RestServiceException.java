package com.csc.fsg.life.rest.exception;

public class RestServiceException
	extends RuntimeException
{
	static private final long serialVersionUID = -7308136930270654349L;

	private ErrorDetails errorDetails = null;

	/**
	 * Instantiates a new REST Service Exception.
	 *
	 * @param errorDetails
	 *        the error details
	 */
	public RestServiceException(ErrorDetails errorDetails)
	{
		super();
		this.errorDetails = errorDetails;
	}

	/**
	 * Gets the error details.
	 *
	 * @return the error details
	 */
	public ErrorDetails getErrorDetails()
	{
		return errorDetails;
	}
}
