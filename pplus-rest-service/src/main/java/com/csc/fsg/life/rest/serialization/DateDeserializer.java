package com.csc.fsg.life.rest.serialization;

import java.io.IOException;
import java.util.Date;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.ObjectCodec;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.deser.std.StdDeserializer;

/* Modifications: ENH1332 */

public class DateDeserializer
	extends StdDeserializer<Date>
{
	static private final long serialVersionUID = 4307273411196245477L;

	public DateDeserializer()
	{
		this(null);
	}

	public DateDeserializer(Class<Date> clz)
	{
		super(clz);
	}

	@Override
	public Date deserialize(JsonParser p, DeserializationContext ctxt)
		throws IOException, JsonProcessingException
	{
		ObjectCodec oc = p.getCodec();
		JsonNode node = oc.readTree(p);
		String serializedValue = node.textValue();

		java.sql.Date sqlDate = java.sql.Date.valueOf(serializedValue);
		return new Date(sqlDate.getTime());
	}
}
