package com.csc.fsg.life.rest.service;

public interface RestService
{
	static public final String DEFAULTS_FIRST_ITEM = "1";
	static public final String DEFAULTS_MAX_ITEMS = "20";
	static public final int DEFAULT_FIRST_ITEM = Integer.parseInt(DEFAULTS_FIRST_ITEM);
	static public final int DEFAULT_MAX_ITEMS = Integer.parseInt(DEFAULTS_MAX_ITEMS);

	public enum JsonSchemaType {
		SCHEMA, PROPERTIES;
	}
}
