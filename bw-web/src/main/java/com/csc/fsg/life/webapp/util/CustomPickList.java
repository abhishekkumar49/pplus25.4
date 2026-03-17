package com.csc.fsg.life.webapp.util;

import org.primefaces.component.picklist.PickList;

/* Modifications: T0180 */

public class CustomPickList
	extends PickList
{
	public static final String COLUMN_HEADER_CLASS = "ui-picklist-column-header";
	
	@Override
	public String getRendererType()
	{
		return "com.csc.fsg.life.webapp.PickListRenderer";
	}
}
