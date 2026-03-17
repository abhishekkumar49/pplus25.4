package com.csc.fsg.life.rest.pplus.hal.schema;

import org.springframework.util.StringUtils;

import com.fasterxml.jackson.module.jsonSchema.JsonSchema;
import com.fasterxml.jackson.module.jsonSchema.types.ArraySchema;

/* Modifications: ENH1332 */

public class CustomArraySchema 
	extends ArraySchema
{
	public CustomArraySchema(JsonSchema propertySchema) {
		super();
		setItems(((ArraySchema) propertySchema).getItems());
	}
	
	@Override
	public void setDescription(String description)
	{
		if (StringUtils.hasText(description))
			super.setDescription(description);
	}

}
