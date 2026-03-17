package com.csc.fsg.life.webapp.util;

import java.io.IOException;
import java.util.List;

import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.context.ResponseWriter;

import org.primefaces.component.column.Column;
import org.primefaces.component.picklist.PickList;
import org.primefaces.component.picklist.PickListRenderer;

/* Modifications: T0180, T0247 */

public class CustomPickListRenderer
	extends PickListRenderer
{
	@SuppressWarnings("unchecked")
	@Override
	protected void encodeOptions(FacesContext context, PickList pickList,
			List model, boolean isSource) throws IOException {

		boolean colHeaderExist = false;
		for (UIComponent kid : pickList.getChildren()) {
			if (kid instanceof Column && kid.isRendered()) {
				Column column = (Column) kid;
				if (column.getHeaderText() != null && !column.getHeaderText().trim().equals("")) {
					colHeaderExist = true;
					break;
				}
			}
		}

		if (colHeaderExist) {
			ResponseWriter writer = context.getResponseWriter();
			writer.startElement("li", null);
			writer.writeAttribute("class", null, null);
			writer.startElement("table", null);
			writer.startElement("tbody", null);
			writer.startElement("tr", null);
			for (UIComponent kid : pickList.getChildren()) {
				if (kid instanceof Column && kid.isRendered()) {
					Column column = (Column) kid;
					writer.startElement("td", null);
					if (column.getStyle() != null)
						writer.writeAttribute("style", column.getStyle(), null);
					writer.writeAttribute("class", CustomPickList.COLUMN_HEADER_CLASS, null);
					writer.writeAttribute("span", null, null);
					writer.write(column.getHeaderText());
					writer.endElement("span");
					writer.endElement("td");
				}
			}
			writer.endElement("tr");
			writer.endElement("tbody");
			writer.endElement("table");
			writer.endElement("li");
		}

		super.encodeOptions(context, pickList, model, isSource);

	}
}
