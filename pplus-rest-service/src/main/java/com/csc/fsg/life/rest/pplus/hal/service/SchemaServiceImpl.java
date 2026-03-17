package com.csc.fsg.life.rest.pplus.hal.service;

import java.io.IOException;
import java.lang.reflect.Type;
import java.util.HashSet;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.csc.fsg.life.rest.model.CollectionResponse;
import com.csc.fsg.life.rest.model.JsonSchemaAwareContainer;
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.csc.fsg.life.rest.pplus.service.PPlusBaseServiceImpl;
import com.csc.fsg.life.rest.pplus.hal.schema.PPlusCustomSchemaFactoryWrapper;
import com.csc.fsg.life.rest.pplus.hal.schema.PPlusJsonSchema;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.PropertyAccessor;
import com.fasterxml.jackson.core.Version;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.fasterxml.jackson.module.jsonSchema.JsonSchema;
import com.fasterxml.jackson.module.jsonSchema.factories.SchemaFactoryWrapper;
import com.fasterxml.jackson.module.jsonSchema.types.ArraySchema;
import com.fasterxml.jackson.module.jsonSchema.types.ArraySchema.SingleItems;
import com.fasterxml.jackson.module.jsonSchema.types.ObjectSchema;
import com.fasterxml.jackson.module.jsonSchema.types.ObjectSchema.SchemaAdditionalProperties;

/* Modifications: ENH1332 */

@Service
public class SchemaServiceImpl
	extends PPlusBaseServiceImpl
	implements SchemaService
{

	/**
	 * @see SchemaService#getCollectionResourceSchema(RestServiceParam, Class)
	 */
	public JsonSchema getCollectionResourceSchema(RestServiceParam restParam, Class<? extends JsonSchemaAwareContainer> collectionItemClass)
		throws IOException
	{
		return getCollectionResourceSchema(restParam, collectionItemClass, false);
	}

	/**
	 * @see SchemaService#getCollectionResourceSchema(RestServiceParam, Class,
	 *      boolean)
	 */
	public JsonSchema getCollectionResourceSchema(RestServiceParam restParam, Class<? extends JsonSchemaAwareContainer> collectionItemClass, boolean isAvSupportDisabled)
		throws IOException
	{
		ObjectMapper mapper = getObjectMapper();
		SchemaFactoryWrapper factoryWrapper = new PPlusCustomSchemaFactoryWrapper(restParam);

		mapper.acceptJsonFormatVisitor(mapper.constructType(CollectionResponse.class), factoryWrapper);
		ObjectSchema collectionSchema = (ObjectSchema) factoryWrapper.finalSchema();
		collectionSchema = removeNonCompliantElements(mapper, collectionSchema);

		JsonSchema itemSchema = getDocumentResourceSchema(restParam, collectionItemClass, isAvSupportDisabled);

		// Properties used in the logic below are specific to CollectionResponse
		ObjectSchema linksSchema = processLinks((ObjectSchema) collectionSchema.getProperties().get("_links"));

		ArraySchema linksItemArraySchema = (ArraySchema) linksSchema.getProperties().get("item");

		SingleItems linksItemArraySchemaItems = linksItemArraySchema.getItems().asSingleItems();
		ObjectSchema linkItemSchema = (ObjectSchema) linksItemArraySchemaItems.getSchema();
		linkItemSchema.getProperties().put("summary", itemSchema);

		return collectionSchema;
	}

	public JsonSchema getCollectionResourceSchema(RestServiceParam restParam, Class<? extends JsonSchemaAwareContainer> collectionItemClass, Type collectionClass)
		throws IOException
	{
		return getCollectionResourceSchema(restParam, collectionItemClass, collectionClass, false);
	}
	
	public JsonSchema getCollectionResourceSchema(RestServiceParam restParam, Class<? extends JsonSchemaAwareContainer> collectionItemClass, Type collectionClass, boolean isAvSupportDisabled)
		throws IOException
	{
		ObjectMapper mapper = getObjectMapper();
		SchemaFactoryWrapper factoryWrapper = new PPlusCustomSchemaFactoryWrapper(restParam, isAvSupportDisabled);

		mapper.acceptJsonFormatVisitor(mapper.constructType(collectionClass), factoryWrapper);
		ObjectSchema collectionSchema = (ObjectSchema)processRequiredFields(factoryWrapper.finalSchema());
		collectionSchema = removeNonCompliantElements(mapper, collectionSchema);

		JsonSchema itemSchema = getDocumentResourceSchema(restParam, collectionItemClass, isAvSupportDisabled);

		// Properties used in the logic below are specific to CollectionResponse
		ObjectSchema linksSchema = processLinks((ObjectSchema) collectionSchema.getProperties().get("_links"));

		ArraySchema linksItemArraySchema = (ArraySchema) linksSchema.getProperties().get("item");

		SingleItems linksItemArraySchemaItems = linksItemArraySchema.getItems().asSingleItems();
		ObjectSchema linkItemSchema = (ObjectSchema) linksItemArraySchemaItems.getSchema();
		linkItemSchema.getProperties().put("summary", itemSchema);
		return collectionSchema;
		
	}

	public JsonSchema getDocumentResourceSchema(RestServiceParam restParam, Class<? extends JsonSchemaAwareContainer> resourceClass)
		throws IOException
	{
		JsonSchema documentSchema = getDocumentResourceSchema(restParam, resourceClass, false);
		return documentSchema;
	}

	private JsonSchema getDocumentResourceSchema(RestServiceParam restParam, Class<? extends JsonSchemaAwareContainer> resourceClass, boolean isAvSupportDisabled)
		throws JsonMappingException
	{
		ObjectMapper mapper = getObjectMapper();
		SchemaFactoryWrapper factoryWrapper = new PPlusCustomSchemaFactoryWrapper(restParam, isAvSupportDisabled);

		mapper.acceptJsonFormatVisitor(mapper.constructType(resourceClass), factoryWrapper);
		JsonSchema documentSchema = processRequiredFields(factoryWrapper.finalSchema());

		return removeNonCompliantElements(documentSchema);
	}
	
	private JsonSchema processRequiredFields(JsonSchema schema)
	{
    	ObjectSchema objectSchema = schema.asObjectSchema();
    	if (objectSchema == null)
    		return schema;
    	Map<String, JsonSchema> properties = objectSchema.getProperties();
    	PPlusJsonSchema pplusSchema = new PPlusJsonSchema(schema);
    	Set<String> required = getRequired(properties);
    	pplusSchema.setRequired(required);
    	return pplusSchema;
	}

	private Set<String> getRequired(Map<String, JsonSchema> properties)
	{
		Set<String> required = new HashSet<>();
		for (Entry<String, JsonSchema> property : properties.entrySet()) {
			JsonSchema propSchema = property.getValue();
			if (propSchema.getRequired() != null && propSchema.getRequired().booleanValue()) {
				propSchema.setRequired(null);
				required.add(property.getKey());
			}
		}
	
		return required.size() == 0 ? null : required;
	}
	
	private ObjectMapper getObjectMapper()
	{
		ObjectMapper mapper = new ObjectMapper();

		// Pretty print:
		// mapper.enable(SerializationFeature.INDENT_OUTPUT);

		mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
		mapper.setVisibility(PropertyAccessor.FIELD, Visibility.ANY);
		mapper.disable(SerializationFeature.FAIL_ON_EMPTY_BEANS);

		SimpleModule module = new SimpleModule("JSONModule", new Version(2, 0, 0, null, null, null));
		mapper.registerModule(module);

		return mapper;
	}

	private ObjectSchema removeNonCompliantElements(ObjectMapper mapper, ObjectSchema schema) 
			throws IOException
	{
		((SchemaAdditionalProperties) schema.getProperties().get("_options").asObjectSchema().getProperties().
				get("properties").asObjectSchema().getAdditionalProperties()).getJsonSchema().asObjectSchema().
					getProperties().remove("extendsextends");

		return schema;
	}

	private JsonSchema removeNonCompliantElements(JsonSchema schema) 
	{
		if (schema.asObjectSchema().getProperties().get("itemResponse") != null) {
			((SchemaAdditionalProperties) schema.asObjectSchema().getProperties().get("itemResponse").asObjectSchema().
					getProperties().get("_options").asObjectSchema().getProperties().get("properties").asObjectSchema().
					getAdditionalProperties()).getJsonSchema().asObjectSchema().getProperties().remove("extendsextends");
		} 

		if (schema.asObjectSchema().getProperties().get("_options") != null) 
		{
			((SchemaAdditionalProperties) schema.asObjectSchema().getProperties().get("_options").asObjectSchema().getProperties().get("properties").asObjectSchema().
					getAdditionalProperties()).getJsonSchema().asObjectSchema().getProperties().remove("extendsextends");
		}

		schema.asObjectSchema().rejectAdditionalProperties();
		
		return schema;
	}

	private ObjectSchema processLinks(ObjectSchema linksSchema)
	{
		ObjectSchema link = (ObjectSchema) linksSchema.getProperties().get("self");
		linksSchema.getProperties().put("next", link);
		linksSchema.getProperties().put("prev", link);
		linksSchema.getProperties().put("first", link);
		linksSchema.getProperties().put("last", link);
		linksSchema.getProperties().put("up", link);
		return linksSchema;
	}
}
