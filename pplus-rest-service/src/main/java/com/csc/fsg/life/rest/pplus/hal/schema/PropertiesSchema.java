package com.csc.fsg.life.rest.pplus.hal.schema;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes;
import com.fasterxml.jackson.module.jsonSchema.types.StringSchema;

public class PropertiesSchema 
	extends StringSchema
{
    @JsonProperty ("description")
    private String propertyDescription;

    public String getPropertyDescription() {
		return propertyDescription;
	}

	public void setPropertyDescription(String propertyDescription) {
		this.propertyDescription = propertyDescription;
	}

	@Override
	public JsonFormatTypes getType() {
        return JsonFormatTypes.STRING;
	}
	
}
