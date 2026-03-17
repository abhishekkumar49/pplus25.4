/*Modifications: T0180*/
package com.csc.fsg.life.bw.arch.service;

import java.util.ArrayList;
import java.util.List;

import jakarta.xml.ws.handler.Handler;
import jakarta.xml.ws.handler.HandlerResolver;
import jakarta.xml.ws.handler.PortInfo;

public class SOAPNamespaceHandlerResolver implements HandlerResolver {
   
	@SuppressWarnings("rawtypes")
	@Override
	public List<Handler> getHandlerChain(PortInfo portInfo) {
		 List<Handler> handlerChain = new ArrayList<Handler>();
	        Handler handler = new SOAPNamespacePrefixHandler();
	        String bindingID = portInfo.getBindingID();
	        if (bindingID.equals("http://schemas.xmlsoap.org/wsdl/soap/http")) {
	            handlerChain.add(handler);
	        } else if (bindingID.equals("http://java.sun.com/xml/ns/jaxws/2003/05/soap/bindings/HTTP/")) {
	            handlerChain.add(handler);
	        }
	        return handlerChain;
	}
}
