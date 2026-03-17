package com.csc.fsg.life.rest.serialization;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;

/* Modifications: ENH1332 */

/**
 * This class is used to serialize java.util.Date.
 */
public class DateSerializer
	extends StdSerializer<Date>
{
	static private final long serialVersionUID = 361644532887509627L;

	private Object lock = new Object();
	private final SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");

	public DateSerializer()
	{
		this(null);
	}

	public DateSerializer(Class<Date> cls)
	{
		super(cls);
	}

	@Override
	public void serialize(Date value, JsonGenerator gen, SerializerProvider provider)
		throws IOException, JsonProcessingException
	{
		String formattedDate = null;

		// Access to formatter is synchronized, because SimpleDateFormat is not thread-safe
		synchronized (lock) {
			formattedDate = formatter.format(value);
		}

		gen.writeString(formattedDate);
	}
}
