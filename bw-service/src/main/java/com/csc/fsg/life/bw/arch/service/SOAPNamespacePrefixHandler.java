/*Modifications: T0180*/
package com.csc.fsg.life.bw.arch.service;

import java.io.IOException;
import java.util.Set;
import java.util.logging.Logger;

import javax.xml.namespace.QName;
import jakarta.xml.soap.SOAPEnvelope;
import jakarta.xml.soap.SOAPException;
import jakarta.xml.soap.SOAPMessage;
import jakarta.xml.ws.handler.MessageContext;
import jakarta.xml.ws.handler.soap.SOAPHandler;
import jakarta.xml.ws.handler.soap.SOAPMessageContext;

public class SOAPNamespacePrefixHandler implements
		SOAPHandler<SOAPMessageContext> {
	private final static String SOAP_PREFIX = "soapenv";
	private static final Logger LOG = Logger.getLogger(SOAPNamespacePrefixHandler.class.getName());

	/**
	 * resets the Soap Name space prefix
	 * as expected by the Back end
	 */
	@Override
	public boolean handleMessage(final SOAPMessageContext context) {
		// only update the namespace prefix for outbound messages (requests)
		final Boolean isSoapRequest = (Boolean) context
				.get(MessageContext.MESSAGE_OUTBOUND_PROPERTY);

		try {
			// get the soap message and envelope
			SOAPMessage soapMsg = context.getMessage();
			SOAPEnvelope env = soapMsg.getSOAPPart().getEnvelope();			
			//soapMsg.getSOAPHeader().setPrefix(SOAP_PREFIX);
			soapMsg.getSOAPHeader().detachNode();
			if (isSoapRequest) {
				// set the prefix
				env.setPrefix(SOAP_PREFIX);					
				env.removeNamespaceDeclaration("SOAP-ENV");
				env.removeNamespaceDeclaration("soap");
				soapMsg.getSOAPBody().setPrefix(SOAP_PREFIX);	
				LOG.info("Request sent to webservice : ");
			} else {
				LOG.info("Response: ");
			}
			// **** apply the changes to the message
			soapMsg.saveChanges();
			/** Log SoapMessage **/
			try {
				
				soapMsg.writeTo(System.out);
			} catch (IOException e) {
				e.printStackTrace();
			}
		} catch (SOAPException e) {
			e.printStackTrace();
		}

		return true;
	}

	@Override
	public void close(MessageContext arg0) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public boolean handleFault(SOAPMessageContext arg0) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public Set<QName> getHeaders() {
		// TODO Auto-generated method stub
		return null;
	}	
}