package com.csc.fsg.life.rest.pplus.hal.validation;
 
import java.io.IOException;
 
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.fge.jackson.JsonLoader;
import com.github.fge.jsonschema.core.exceptions.ProcessingException;
import com.github.fge.jsonschema.core.report.ProcessingReport;
import com.github.fge.jsonschema.main.JsonSchema;
import com.github.fge.jsonschema.main.JsonSchemaFactory;
import com.github.fge.jsonschema.processors.syntax.SyntaxValidator;
 
/* Modifications: ENH1332 */

public class ValidationUtils {
    
    public static final String JSON_V4_SCHEMA_IDENTIFIER = "http://json-schema.org/draft-04/schema#";
    public static final String JSON_SCHEMA_IDENTIFIER_ELEMENT = "$schema";
    
    public static JsonNode getJsonNode(String jsonText)
    	throws IOException
    {
        return JsonLoader.fromString(jsonText);
    } 
    
    public static ProcessingReport isJsonValid(JsonSchema jsonSchemaNode, JsonNode jsonNode) 
   		throws ProcessingException
    {
        return jsonSchemaNode.validate(jsonNode);
    } 

    public static ProcessingReport isJsonValid(JsonNode schemaNode, JsonNode jsonNode) 
   		throws ProcessingException, IOException
    {   
        final JsonSchema jsonSchema = _getSchemaNode(schemaNode);
        return isJsonValid(jsonSchema, jsonNode);
    } 

    public static ProcessingReport isJsonValid(JsonNode jsonSchema)
   		throws ProcessingException
    {
    	final JsonNode schemaIdentifier = jsonSchema.get(JSON_SCHEMA_IDENTIFIER_ELEMENT);
    	if (null == schemaIdentifier){
    		((ObjectNode) jsonSchema).put(JSON_SCHEMA_IDENTIFIER_ELEMENT, JSON_V4_SCHEMA_IDENTIFIER);
    	}

    	final JsonSchemaFactory factory = JsonSchemaFactory.byDefault();
    	SyntaxValidator validator = factory.getSyntaxValidator();
    	ProcessingReport report = validator.validateSchema(jsonSchema);
    	return report;
    }
    
    private static JsonSchema _getSchemaNode(JsonNode jsonNode)
    	throws ProcessingException
    {
        final JsonNode schemaIdentifier = jsonNode.get(JSON_SCHEMA_IDENTIFIER_ELEMENT);
        if (null == schemaIdentifier){
            ((ObjectNode) jsonNode).put(JSON_SCHEMA_IDENTIFIER_ELEMENT, JSON_V4_SCHEMA_IDENTIFIER);
        }
        
        final JsonSchemaFactory factory = JsonSchemaFactory.byDefault();
        return factory.getJsonSchema(jsonNode);
    }

    
    
 
}