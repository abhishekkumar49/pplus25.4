package com.csc.fsg.life.rest.pplus.hal.schema;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes;

/* Modifications: ENH1332 */

public class OneOfSchema<T>
	extends PropertiesSchema
{
	@JsonProperty("oneOf")
	List<OneOfModel<T>> oneOfModelList = new ArrayList<OneOfModel<T>>();

	private JsonFormatTypes type;
	
	OneOfSchema(JsonFormatTypes type)
	{
		this.type = type;
	}
	
	public List<OneOfModel<T>> getOneOfModelList()
	{
		return oneOfModelList;
	}

	public void setOneOfModelList(List<OneOfModel<T>> oneOfModelList)
	{
		this.oneOfModelList = oneOfModelList;
	}

	@Override
	public JsonFormatTypes getType()
	{
		return type;
	}
}
