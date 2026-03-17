package com.csc.fsg.life.rest.pplus.hal.validation;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

import com.csc.fsg.life.rest.exception.SchemaValidationException;
import com.csc.fsg.life.rest.model.CollectionResponse;
import com.csc.fsg.life.rest.options.OptionsResponse;
import com.csc.fsg.life.rest.serialization.LocalDateSerializer;
import com.csc.fsg.life.rest.pplus.model.ChangeObject;
import com.csc.fsg.life.rest.pplus.model.PPlusBaseModel;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.core.Version;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.fasterxml.jackson.module.jsonSchema.JsonSchema;
import com.github.fge.jsonschema.core.exceptions.ProcessingException;
import com.github.fge.jsonschema.core.report.ProcessingMessage;
import com.github.fge.jsonschema.core.report.ProcessingReport;

/* Modifications: ENH1332 */

@Component
public class JsonTools 
{
	private static final int INVALID_REQUEST = 0; 
	private static final int INVALID_RESPONSE = 1; 
	private static final int INVALID_JSON_SCHEMA = 2; 
	private static final int EMPTY_JSON_SCHEMA = 3;

	private static final String INVALID_JSON_SCHEMA_REASON = "Invalid JSON schema"; 
	private static final String BAD_RESPONSE_REASON = "Bad Response"; 
	private static final String EMPTY_JSON_SCHEMA_REASON = "No Json Schema";
	
    private static final String JSON_SCHEMA_IDENTIFIER = "schema";
    private static final String JSON_SCHEMA_LINKS_IDENTIFIER = "links";
    private static final String JSON_SCHEMA_OPTIONS_IDENTIFIER = "_options";
	private static final String NON_COMPLIANT_URI = "<com:csc:fsg:life:rest:wma:arch:model:WmaBaseModel>";

	
	public static void validateResponse(CollectionResponse<?> response)
	{
		try {
			ObjectMapper mapper = getObjectMapper();
			validate(mapper.readTree(mapper.writeValueAsString(response).replaceAll(NON_COMPLIANT_URI, "")));
		} catch (SchemaValidationException e) {
			e.printStackTrace();
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new SchemaValidationException(e.getMessage());
		}
	}
	
	public static void validateResponse(CollectionResponse<?> response, JsonSchema schema)
	{
		try {
			ObjectMapper mapper = getObjectMapper();
			if (schema != null)
				validateResponse(mapper.readTree(mapper.writeValueAsString(schema).replaceAll(NON_COMPLIANT_URI, "")), 
						mapper.readTree(mapper.writeValueAsString(response).replaceAll(NON_COMPLIANT_URI, "")));
			else
				validate(mapper.readTree(mapper.writeValueAsString(response).replaceAll(NON_COMPLIANT_URI, "")));
		} catch (SchemaValidationException e) {
			e.printStackTrace();
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new SchemaValidationException(e.getMessage());
		}
	}

	public static void validateResponse(PPlusBaseModel response)
	{
		try {
			ObjectMapper mapper = getObjectMapper();
			validate(mapper.readTree(mapper.writeValueAsString(response).replaceAll(NON_COMPLIANT_URI, "")));
		} catch (SchemaValidationException e) {
			e.printStackTrace();
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new SchemaValidationException(e.getMessage());
		}
	}

	public static void validateResponse(PPlusBaseModel response, JsonSchema schema)
	{
		try {
			ObjectMapper mapper = getObjectMapper();
			if (schema != null)
				validateResponse(mapper.readTree(mapper.writeValueAsString(schema)), mapper.readTree(mapper.writeValueAsString(response).replaceAll(NON_COMPLIANT_URI, "")));
			else
				validate(mapper.readTree(mapper.writeValueAsString(response).replaceAll(NON_COMPLIANT_URI, "")));
		} catch (SchemaValidationException e) {
			e.printStackTrace();
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new SchemaValidationException(e.getMessage());
		}
	}

	public static void validateRequest(JsonSchema schema, ChangeObject request)
	{
		try {
			ObjectMapper mapper = getObjectMapper();
			validateRequest(mapper.readTree(mapper.writeValueAsString(schema)), mapper.readTree(mapper.writeValueAsString(request).replaceAll(NON_COMPLIANT_URI, "")));
		} catch (SchemaValidationException e) {
			e.printStackTrace();
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new SchemaValidationException(e.getMessage());
		}
	}
	
	public static void validateResponse(OptionsResponse response)
	{
		try {
			ObjectMapper mapper = getObjectMapper();
			validateOptionsSchema(mapper.readTree(mapper.writeValueAsString(response).replaceAll(NON_COMPLIANT_URI, "")));
		} catch (SchemaValidationException e) {
			e.printStackTrace();
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new SchemaValidationException(e.getMessage());
		}
	}
	
	public static void validateResponse(JsonSchema response)
	{
		try {
			ObjectMapper mapper = getObjectMapper();
			validateSchema(mapper.readTree(mapper.writeValueAsString(response).replaceAll(NON_COMPLIANT_URI, "")));
		} catch (SchemaValidationException e) {
			e.printStackTrace();
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new SchemaValidationException(e.getMessage());
		}
	}

	private static void validate(JsonNode dataNode)
			throws ProcessingException, IOException
	{
		JsonNode optionsNode = dataNode.findValue(JSON_SCHEMA_OPTIONS_IDENTIFIER);
		JsonNode linksNodes = optionsNode.get(JSON_SCHEMA_LINKS_IDENTIFIER);
		JsonNode linkNode = linksNodes.get(0);
		JsonNode schemaNode = linkNode.findValue(JSON_SCHEMA_IDENTIFIER);
		if (schemaNode == null)
			throw  new SchemaValidationException(EMPTY_JSON_SCHEMA_REASON);

    	processReport(ValidationUtils.isJsonValid(schemaNode), INVALID_JSON_SCHEMA);

    	for (int i = 0; i < linksNodes.size(); i++) {
			JsonNode link = linksNodes.get(i);
			JsonNode schNode = link.findValue(JSON_SCHEMA_IDENTIFIER);
			if (schNode != null)
				((ObjectNode)linksNodes.get(i)).remove(JSON_SCHEMA_IDENTIFIER);

		}
    	processReport(ValidationUtils.isJsonValid(schemaNode, dataNode), INVALID_RESPONSE);
	}

	private static void validateRequest(JsonNode schema, JsonNode request)
			throws ProcessingException, IOException
	{
    	processReport(ValidationUtils.isJsonValid(schema, request), INVALID_REQUEST);
	}

	private static void validateResponse(JsonNode schema, JsonNode response)
			throws ProcessingException, IOException
	{
    	processReport(ValidationUtils.isJsonValid(schema, response), INVALID_RESPONSE);
	}
	
	private static void validateOptionsSchema(JsonNode dataNode) 
			throws ProcessingException, IOException
	{
		JsonNode optionsNode = dataNode.findValue(JSON_SCHEMA_OPTIONS_IDENTIFIER);
		JsonNode linksNodes = optionsNode.get(JSON_SCHEMA_LINKS_IDENTIFIER);
		for (JsonNode linksNode : linksNodes) {
			JsonNode schemaNode = linksNode.findValue(JSON_SCHEMA_IDENTIFIER);
			if (schemaNode == null)
				throw  new SchemaValidationException(EMPTY_JSON_SCHEMA_REASON);
	    	processReport(ValidationUtils.isJsonValid(schemaNode), INVALID_JSON_SCHEMA);
		}
	}

	private static void validateSchema(JsonNode schemaNode) 
			throws ProcessingException, IOException
	{
		if (schemaNode == null)
			throw  new SchemaValidationException(EMPTY_JSON_SCHEMA_REASON);
			
    	processReport(ValidationUtils.isJsonValid(schemaNode), INVALID_JSON_SCHEMA);
	}

	private static ObjectMapper getObjectMapper()
	{
		ObjectMapper mapper = new ObjectMapper();
		mapper.setSerializationInclusion(Include.NON_NULL);

		SimpleModule module = new SimpleModule("JSONModule", new Version(2, 0, 0, null, null, null));
		module.addSerializer(LocalDate.class, new LocalDateSerializer());
		mapper.registerModule(module);
		return mapper;
	}
	
	private static void processReport(ProcessingReport report, int category) 
	{
        if (!report.isSuccess()) {
        	List<JsonNode> errors = new ArrayList<JsonNode>();
            for (ProcessingMessage processingMessage : report) {
            	errors.add(processingMessage.asJson());
            }
    		if (category == INVALID_REQUEST)
    			throw new SchemaValidationException(errors, HttpStatus.BAD_REQUEST, HttpStatus.BAD_REQUEST.getReasonPhrase());
    		else if (category == INVALID_RESPONSE)
    			throw new SchemaValidationException(errors, HttpStatus.INTERNAL_SERVER_ERROR, BAD_RESPONSE_REASON);
    		else if (category == INVALID_JSON_SCHEMA)
    			throw new SchemaValidationException(errors, HttpStatus.INTERNAL_SERVER_ERROR, INVALID_JSON_SCHEMA_REASON);
    		else if (category == EMPTY_JSON_SCHEMA)
    			throw new SchemaValidationException(errors, HttpStatus.INTERNAL_SERVER_ERROR, EMPTY_JSON_SCHEMA_REASON);

    		throw new SchemaValidationException(errors, HttpStatus.INTERNAL_SERVER_ERROR, HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase());
        }
	}
	
}
