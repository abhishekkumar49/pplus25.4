package com.csc.fsg.life.rest.pplus.hal.schema;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

/* Modifications: ENH1332 */

public class OneOfModel<T>
{
	@JsonProperty("enum")
	private List<T> enumType;

	@JsonProperty("title")
	private String title;

	public OneOfModel(List<T> enumType, String title)
	{
		super();
		this.enumType = enumType;
		this.title = title;
	}

	public List<T> getEnumType()
	{
		return enumType;
	}

	public void setEnumType(List<T> enumType)
	{
		this.enumType = enumType;
	}

	public String getTitle()
	{
		return title;
	}

	public void setTitle(String title)
	{
		this.title = title;
	}
}
