package com.csc.fsg.life.security.export;

/* Modifications: ENH1220P */

public class ServiceMethodPermission
{
	private String methodSignature = null;
	private String eventType = null;

	protected ServiceMethodPermission(String methodSignature, String functionalId, String eventType)
	{
		this.methodSignature = methodSignature;
		this.eventType = eventType;
	}

	public String getMethodSignature()
	{
		return methodSignature;
	}

	public String getEventType()
	{
		return eventType;
	}
}
