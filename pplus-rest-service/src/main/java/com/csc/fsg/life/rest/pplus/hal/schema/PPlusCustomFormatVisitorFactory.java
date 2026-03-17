package com.csc.fsg.life.rest.pplus.hal.schema;

import com.csc.fsg.life.rest.param.RestServiceParam;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.jsonFormatVisitors.JsonObjectFormatVisitor;
import com.fasterxml.jackson.module.jsonSchema.factories.FormatVisitorFactory;
import com.fasterxml.jackson.module.jsonSchema.factories.ObjectVisitor;
import com.fasterxml.jackson.module.jsonSchema.factories.VisitorContext;
import com.fasterxml.jackson.module.jsonSchema.factories.WrapperFactory;
import com.fasterxml.jackson.module.jsonSchema.types.ObjectSchema;

/* Modifications: ENH1332 */

public class PPlusCustomFormatVisitorFactory
	extends FormatVisitorFactory
{
	private RestServiceParam restParam = null;
	private boolean isAvSupportDisabled = false;

	public PPlusCustomFormatVisitorFactory(RestServiceParam restParam, boolean isAvSupportDisabled)
	{
		super();
		this.restParam = restParam;
		this.isAvSupportDisabled = isAvSupportDisabled;
	}

	@Override
	public JsonObjectFormatVisitor objectFormatVisitor(SerializerProvider provider, ObjectSchema objectSchema)
	{
		return new PPlusCustomFormatVisitor(restParam, isAvSupportDisabled, provider, objectSchema, new WrapperFactory());
	}

	@Override
	protected JsonObjectFormatVisitor objectFormatVisitor(SerializerProvider provider, ObjectSchema objectSchema, VisitorContext visitorContext)
	{
		ObjectVisitor visitor = null;
		visitor = new PPlusCustomFormatVisitor(restParam, isAvSupportDisabled, provider, objectSchema, new WrapperFactory());
		visitor.setVisitorContext(visitorContext);
		return visitor;
	}
}
