package com.csc.fsg.life.rest.pplus.hal.schema;

import com.csc.fsg.life.rest.param.RestServiceParam;
import com.fasterxml.jackson.module.jsonSchema.factories.SchemaFactoryWrapper;

/* Modifications: ENH1332 */

public class PPlusCustomSchemaFactoryWrapper
	extends SchemaFactoryWrapper
{
	
	public PPlusCustomSchemaFactoryWrapper(RestServiceParam restParam)
	{
		this(restParam, false);
	}

	public PPlusCustomSchemaFactoryWrapper(RestServiceParam restParam, boolean isAvSupportDisabled)
	{
		visitorFactory = new PPlusCustomFormatVisitorFactory(restParam, isAvSupportDisabled);
	}
}
