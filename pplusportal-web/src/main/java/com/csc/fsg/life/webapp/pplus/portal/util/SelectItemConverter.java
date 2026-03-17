package com.csc.fsg.life.webapp.pplus.portal.util;

import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.ConverterException;
import jakarta.faces.model.SelectItem;


/* Modifications: T0180 */

public class SelectItemConverter
	implements Converter
{

	/**
	 * @return A model object corresponding to the selected Transaction Map
	 *         Auto-complete table row, matching the provided selection value of
	 *         <code>newValue</code>.
	 */
	public Object getAsObject(FacesContext context, UIComponent component, String newValue)
		throws ConverterException
	{
		// Make sure we have a value
		if (newValue == null)
			return newValue;

		SelectItem selectedItem =  new SelectItem();
		selectedItem.setValue(newValue);
		return selectedItem;
	}

	/**
	 * @return A String value corresponding to the instance of SelectItem
	 *         Auto-complete table row, provided in <code>selectItemValue</code>.
	 */
	public String getAsString(FacesContext context, UIComponent component, Object selectItemValue)
		throws ConverterException
	{
		// Make sure we have a value
		if (selectItemValue == null)
			return null;
		
		if (selectItemValue instanceof SelectItem)
			return ((SelectItem) selectItemValue).getValue().toString();
			
		return selectItemValue.toString();
		
	}
}