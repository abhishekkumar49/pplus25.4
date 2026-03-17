package com.csc.fsg.life.rest.serialization;

import java.sql.Timestamp;
import java.time.LocalDate;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.core.Version;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationFeature;
/* Modifications: ENH1332 */

public class CustomObjectMapper
	extends ObjectMapper
{
	static private final long serialVersionUID = -4512243051257311710L;

	public CustomObjectMapper()
	{
		setSerializationInclusion(Include.NON_NULL);
		configure(MapperFeature.SORT_PROPERTIES_ALPHABETICALLY, false);
		configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false);
//		configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

		SimpleModule module = new SimpleModule("JSONModule", new Version(2, 0, 0, null, null, null));
		module.addSerializer(Date.class, new DateSerializer());
		module.addSerializer(Timestamp.class, new TimestampSerializer());
		module.addSerializer(LocalDate.class, new LocalDateSerializer());

		/*module.addDeserializer(Date.class, new DateDeserializer());
		module.addDeserializer(Timestamp.class, new TimestampDeserializer());
		module.addDeserializer(LocalDate.class, new LocalDateDeserializer());*/
		// Customize deserialization
				configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, true);
				enable(JsonParser.Feature.STRICT_DUPLICATE_DETECTION);
				enable(JsonParser.Feature.ALLOW_COMMENTS);

				module.addDeserializer(Date.class, new DateDeserializer());
				module.addDeserializer(Timestamp.class, new TimestampDeserializer());
				module.addDeserializer(LocalDate.class, new LocalDateDeserializer());

				// Register configured module
		registerModule(module);
	}
}
