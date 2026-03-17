package com.csc.fsg.life.webapp.util;

import java.io.IOException;
import java.util.Iterator;

import com.csc.fsg.life.webapp.util.CustomHtmlMessages.FacesMessageWithClientId;

import jakarta.faces.application.FacesMessage;
import jakarta.faces.application.FacesMessage.Severity;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.context.ResponseWriter;

/* Modifications: ENH1244 */

/**
 * Overrides rendering of messages component to add links to the field where
 * appropriate.
 */
public class PPlusCustomHtmlMessagesRenderer
	extends CustomHtmlMessagesRenderer
{
	@Override
	public void encodeEnd(FacesContext context, UIComponent component)
		throws IOException
	{
		CustomHtmlMessages uiMessages = (CustomHtmlMessages) component;
		Iterator<FacesMessageWithClientId> messages = uiMessages.getMessages(context);

		ResponseWriter writer = context.getResponseWriter();

		writer.startElement("table", uiMessages);
		writer.writeAttribute("id", "errorMessages", "id");
		writer.writeAttribute("cellSpacing", "0", "cellSpacing");
		writer.writeAttribute("cellPadding", "0", "cellPadding");
		if (!messages.hasNext())
			writer.writeAttribute("style", "display: none", "style");

		writer.startElement("tbody", null);

		if (!messages.hasNext()) {
			writer.startElement("tr", null);
			writer.startElement("td", null);
			writer.endElement("td");
			writer.endElement("tr");
		}

		while (messages.hasNext()) {
			writer.startElement("tr", null);
			writer.startElement("td", null);

			FacesMessageWithClientId message = messages.next();
			Severity severity = message.getMessage().getSeverity();
			if (severity.getOrdinal() == 0) {
				writer.writeAttribute("class", "globalErrorInfo", "class");
			} else if (severity.getOrdinal() == 1) {
				writer.writeAttribute("class", "globalError", "class");
			} else if (severity.getOrdinal() == 2) {
				char c = message.getMessage().getDetail().charAt(0);
				String warning = String.valueOf(c);
				if (warning.equalsIgnoreCase("W")) {
					writer.writeAttribute("class", "globalWarning", "class");
				} else
					writer.writeAttribute("class", "globalError", "class");
			}

			renderLabelHtml(uiMessages, writer, message);

			writer.endElement("td");
			writer.endElement("tr");
		}

		writer.endElement("tbody");
		writer.endElement("table");
	}

	/**
	 * Render HTML line reflecting a message, possibly one of many, which have
	 * been added to the current Faces Context, and are to be displayed using
	 * the <a:messages> tag.
	 * <p>
	 * The original renderer has been customized by adding logic to create
	 * script-level connection between the message, and the page element the
	 * message is associated with.
	 */
	private void renderLabelHtml(CustomHtmlMessages uiMessages, ResponseWriter writer, FacesMessageWithClientId message)
		throws IOException
	{
		boolean isTooltip = isAttributeValueTrue(uiMessages, "tooltip");
		boolean isShowSummary = uiMessages.isShowSummary();
		boolean isShowDetail = uiMessages.isShowDetail();

		String summary = null;
		String detail = null;

		FacesMessage facesMsg = message.getMessage();
		if (message != null) {
			summary = ((summary = facesMsg.getSummary()) != null) ? summary : "";
			detail = ((detail = facesMsg.getDetail()) != null) ? detail : "";
		}

		writer.startElement("span", null);
		if (renderCustomScript(writer, message.getClientId()))
			writer.writeAttribute("class", "cursorHand", "class");

		String title = (String) uiMessages.getAttributes().get("title");
		if (title != null)
			writer.writeAttribute("title", title, "title");

		if (facesMsg != null) {
			boolean wroteTooltip = false;
			if (isShowSummary && isShowDetail && isTooltip) {
				if (title == null || title.length() == 0)
					writer.writeAttribute("title", summary, "title");

				wroteTooltip = true;
			}

			if (!wroteTooltip && isShowSummary)
				writer.writeText(summary, uiMessages, null);

			if (isShowDetail)
				writer.writeText(detail, uiMessages, null);
		}

		writer.endElement("span");
		facesMsg.rendered();
	}

	private boolean isAttributeValueTrue(UIComponent component, String attributeName)
	{
		Object attributeValue = component.getAttributes().get(attributeName);

		if (attributeValue != null) {
			if (attributeValue instanceof String)
				return "true".equalsIgnoreCase((String) attributeValue);
			else
				return Boolean.TRUE.equals(attributeValue);
		}

		return false;
	}

	/**
	 * If client-side Id, corresponding to the element the message is associated
	 * with, is available, then render custom script to connect the message and
	 * the element.
	 */
	private boolean renderCustomScript(ResponseWriter writer, String messageClientId)
		throws IOException
	{
		if (messageClientId == null) {
			return false;
		}
		else {
			String onclick = "var control = getById('" 
						  + messageClientId 
						  + "'); if (control) { try { control.className += ' errorFocus'; control.focus();} catch (e) {}};";

			writer.writeAttribute("onclick", onclick, "onclick");
			return true;
		}
	}
}