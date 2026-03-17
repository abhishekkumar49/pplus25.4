package com.csc.fsg.life.webapp.pplus.portal.util;

import jakarta.faces.component.*;
import jakarta.faces.context.*;
import jakarta.faces.convert.*;

import com.csc.fsg.life.webapp.util.DisplayConverter;

/**
 * @see DisplayConverter
 */
public class PPlusDisplayConverter
	extends DisplayConverter
{
	/**
	 * Extend the base method by forcing all output to uppercase.
	 * 
	 * @see DisplayConverter#getAsString(FacesContext, UIComponent, Object)
	 */
	@Override
	public String getAsString(FacesContext context, UIComponent component, Object value)
		throws ConverterException
	{
		String displayValue = super.getAsString(context, component, value);

		if (displayValue == null)
			return null;
		else
			return displayValue.toUpperCase();
	}
}
