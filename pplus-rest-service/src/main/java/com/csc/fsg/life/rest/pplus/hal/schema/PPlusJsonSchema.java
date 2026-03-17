package com.csc.fsg.life.rest.pplus.hal.schema;

import java.util.Set;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.module.jsonSchema.JsonSchema;
import com.fasterxml.jackson.module.jsonSchema.types.ObjectSchema;

/* Modifications: ENH1332 */

public class PPlusJsonSchema 
	extends ObjectSchema
{
	private Set<String> required = null;

	public PPlusJsonSchema(JsonSchema schema)
	{
		ObjectSchema objectSchema = schema.asObjectSchema();
		setDependencies(objectSchema.getDependencies());
		setPatternProperties(objectSchema.getPatternProperties());
		setProperties(objectSchema.getProperties());
	}
	
	@JsonProperty("required")
	public Set<String> getRequiredFields() {
		return required;
	}

	public void setRequired(Set<String> required) {
		this.required = required;
	}
}