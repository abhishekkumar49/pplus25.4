package com.csc.fsg.life.rest.pplus.hal.service;

import java.io.IOException;
import java.lang.reflect.Type;

import com.csc.fsg.life.rest.model.JsonSchemaAwareContainer;
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.fasterxml.jackson.module.jsonSchema.JsonSchema;

/* Modifications: ENH1332 */

public interface SchemaService
{
	/**
	 * @param restParam
	 *        Encapsulated run-time information
	 * @param collectionItemClass
	 *        Type of each collection element
	 * @return JSON Schema corresponding to a collection of the type indicated
	 *         in {@code collectionItemClass}
	 * @throws IOException
	 */
	public JsonSchema getCollectionResourceSchema(RestServiceParam restParam, Class<? extends JsonSchemaAwareContainer> collectionItemClass)
		throws IOException;

	/**
	 * @param restParam
	 *        Encapsulated run-time information
	 * @param collectionItemClass
	 *        Type of each collection element
	 * @param isAvSupportDisabled
	 *        A flag indicating whether to disable the enumeration of allowable
	 *        values, where applicable. If {@code true}, then allowable values
	 *        will be suppressed. Otherwise normal processing will be assumed.
	 * @return JSON Schema corresponding to a collection of the type indicated
	 *         in {@code collectionItemClass}
	 * @throws IOException
	 */
	public JsonSchema getCollectionResourceSchema(RestServiceParam restParam, Class<? extends JsonSchemaAwareContainer> collectionItemClass, boolean isAvSupportDisabled)
		throws IOException;

	public JsonSchema getDocumentResourceSchema(RestServiceParam restParam, Class<? extends JsonSchemaAwareContainer> resourceClass)
		throws IOException;
	
	public JsonSchema getCollectionResourceSchema(RestServiceParam restParam, Class<? extends JsonSchemaAwareContainer> collectionItemClass, Type collectionClass)
		throws IOException;

	public JsonSchema getCollectionResourceSchema(RestServiceParam restParam, Class<? extends JsonSchemaAwareContainer> collectionItemClass, Type collectionClass, boolean isAvSupportDisabled)
		throws IOException;


}
