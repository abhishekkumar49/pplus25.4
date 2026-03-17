package com.csc.fsg.life.webservices.util;

import java.io.Closeable;
import java.io.IOException;

import javax.xml.namespace.QName;
import jakarta.xml.soap.MessageFactory;
import jakarta.xml.soap.SOAPBody;
import jakarta.xml.soap.SOAPException;
import jakarta.xml.soap.SOAPHeader;
import jakarta.xml.soap.SOAPHeaderElement;
import jakarta.xml.soap.SOAPMessage;
import jakarta.xml.soap.SOAPPart;
import javax.xml.transform.Source;
import javax.xml.transform.dom.DOMSource;

import org.w3c.dom.Document;

/* Modifications: ENH1247 */

public class WebservicesUtil {
	
	/**
	 * Adds the soap header.
	 * 
	 * @param soapMsg
	 *            the SOAPMessage
	 * @param nsPrefix
	 *            the namespace prefix
	 * @param nsUrl
	 *            the namespace url
	 * @param headerName
	 *            the SOAP header name
	 * @param headerVal
	 *            the SOAP header value(string)
	 * @return SOAPMessage
	 */
	public static SOAPMessage addSoapHeader(SOAPMessage soapMsg , String nsPrefix, String nsUrl ,
			String headerName ,String headerVal){
		SOAPHeader header = null;
		SOAPHeaderElement headerElement = null;
		try {
			QName headerQName = new QName(nsUrl, headerName, nsPrefix);
			header = soapMsg.getSOAPHeader();
			headerElement = header.addHeaderElement(headerQName);
			headerElement.addTextNode(headerVal);
			soapMsg.saveChanges();
		} catch (SOAPException e) {
			e.printStackTrace();
		}
		return soapMsg;
		
	}
	
	/**
	 * Transform SOAPMessage To Source.
	 * 
	 * @param soapMsg
	 *            the SOAPMessage
	 * @return the source
	 */
	public static Source toSource(SOAPMessage soapMsg){
		Source source = null;
		SOAPPart soapPart = soapMsg.getSOAPPart();
	    try {
			 source = soapPart.getContent();
		} catch (SOAPException e) {
			e.printStackTrace();
		}
		return source;
	}
	
	/**
	 * Gets the soap payload as Document from DOMSource.
	 * 
	 * @param request
	 *            the request
	 * @return the soap payload as document
	 */
	public static Document getSoapPayloadAsDocument(DOMSource request){
		Document document = null;
		SOAPMessage soapMessage =null;
		SOAPBody soapBody = null;;
		try {
			soapMessage =getSoapMessageFromSource(request);
			if(soapMessage!=null){
				soapBody = soapMessage.getSOAPBody();
				if(soapBody!=null){
					document = soapBody.extractContentAsDocument();
				}
			}
		} catch (SOAPException e) {
			e.printStackTrace();
		}
		return document;
	}
	
	/**
	 * Get the SOAPMessage from DOMSource.
	 * 
	 * @param request
	 *            the request
	 * @return the soap message from source
	 */
	public static SOAPMessage getSoapMessageFromSource(DOMSource request) {
		MessageFactory factory = null;
		SOAPMessage soapReq = null;
		try {
			factory = MessageFactory.newInstance();
			soapReq = factory.createMessage();
			soapReq.getSOAPPart().setContent(request);

		} catch (SOAPException e) {
			e.printStackTrace();
		}
		return soapReq;
	}

	/**
	 * Closes I/O stream Safely.
	 * 
	 * @param ioStream
	 *            the io stream
	 * 
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 */
	public static void safeClose(Closeable ioStream) throws IOException{
		if (ioStream != null){
			ioStream.close();
		}
	}

}
