package com.csc.fsg.life.rest.serialization;

import java.io.IOException;
import java.sql.Timestamp;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;

/* Modifications: ENH1332 */

/**
 * This class is used to serialize java.sql.Timestamp.
 */
public class TimestampSerializer
	extends StdSerializer<Timestamp>
{
	static private final long serialVersionUID = -8651066687435589382L;

	public TimestampSerializer()
	{
		this(null);
	}

	public TimestampSerializer(Class<Timestamp> cls)
	{
		super(cls);
	}

	@Override
	public void serialize(Timestamp value, JsonGenerator gen, SerializerProvider provider)
		throws IOException, JsonProcessingException
	{
		gen.writeString(value.toLocalDateTime().toString());
	}
}
