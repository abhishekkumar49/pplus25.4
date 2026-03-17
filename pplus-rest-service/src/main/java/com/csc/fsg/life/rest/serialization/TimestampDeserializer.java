package com.csc.fsg.life.rest.serialization;

import java.io.IOException;
import java.sql.Timestamp;
import java.time.LocalDateTime;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.ObjectCodec;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.deser.std.StdDeserializer;

/* Modifications: ENH1332 */

public class TimestampDeserializer
	extends StdDeserializer<Timestamp>
{
	static private final long serialVersionUID = 4307273411196245477L;

	public TimestampDeserializer()
	{
		this(null);
	}

	public TimestampDeserializer(Class<Timestamp> clz)
	{
		super(clz);
	}

	@Override
	public Timestamp deserialize(JsonParser p, DeserializationContext ctxt)
		throws IOException, JsonProcessingException
	{
		ObjectCodec oc = p.getCodec();
		JsonNode node = oc.readTree(p);
		String serializedValue = node.textValue();

		LocalDateTime localDateTime = LocalDateTime.parse(serializedValue);
		return Timestamp.valueOf(localDateTime);
	}
}
