package com.csc.fsg.life.rest.pplus.hal.schema;

import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.module.jsonSchema.types.BooleanSchema;

/* Modifications: ENH1332 */

public class CustomBooleanSchema 
	extends BooleanSchema
{
	/**
	 * Prevent property description from being overwritten with information from
	 * metadata
	 */
	@Override
	public void enrichWithBeanProperty(BeanProperty beanProperty)
	{
		// Do nothing
	}

}
