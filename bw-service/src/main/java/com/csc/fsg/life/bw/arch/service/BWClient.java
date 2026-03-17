/*Modifications: T0180*/
package com.csc.fsg.life.bw.arch.service;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.logging.Logger;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.Unmarshaller;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import jakarta.xml.soap.MessageFactory;
import jakarta.xml.soap.SOAPException;
import jakarta.xml.soap.SOAPMessage;
import jakarta.xml.ws.Dispatch;
import jakarta.xml.ws.Service;

import org.w3c.dom.Document;

import com.csc.fsg.life.bw.arch.bo.BWBaseBusinessObject;

/**
 * BW Web service client code Implementation
 */
public class BWClient {

	private static final Logger LOG = Logger.getLogger(BWClient.class.getName());
	private String wsdLoc;
	
	public BWClient() {		
	}

	public BWClient(String wsdLoc) {
		this.wsdLoc = wsdLoc;
	}
	
	private Dispatch<SOAPMessage> getDispatch() throws MalformedURLException {
		BWClient_Service bwService = new BWClient_Service(new URL("file:\\"	+ wsdLoc));
		bwService.setHandlerResolver(new SOAPNamespaceHandlerResolver());
		/** Create a Dispatch instance from a service. **/
		Dispatch<SOAPMessage> dispatch = bwService.createDispatch(BWClient_Service.PORT, SOAPMessage.class, Service.Mode.MESSAGE);	
		return dispatch;
	}

	/**
	 * @throws Exception
	 * 
	 */
	public BWBaseBusinessObject process(BWBaseBusinessObject parameters1)
			throws Exception {
		LOG.info("Executing operation process");			
		return unMarshall(process(getMarshalledDocument(parameters1)), parameters1);
	}	
	
	/**
	 * @throws Exception
	 * 
	 */
	public Document marshalAndProcess(BWBaseBusinessObject parameters1)
			throws Exception {
		return process(getMarshalledDocument(parameters1));
	}	
	
	
	/**
	 * @throws SOAPException 
	 * @throws MalformedURLException 
	 * @throws Exception
	 * 
	 */
	public Document process(Document doc) throws SOAPException, MalformedURLException {
		SOAPMessage request = MessageFactory.newInstance().createMessage();	
		request.getSOAPPart().getEnvelope().getBody().addDocument(doc);		
		// Invoke the service.
		SOAPMessage resSource = getDispatch().invoke(request);		
		return resSource.getSOAPPart().getEnvelope().getBody().extractContentAsDocument();		
	}		
	
	/**
	 * Marshal using JAXB to a output stream build DOM document from the output
	 * stream
	 * 
	 * @throws JAXBException
	 * @throws ParserConfigurationException
	 */
	private Document getMarshalledDocument(BWBaseBusinessObject parameters1)
			throws JAXBException, ParserConfigurationException {
		DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
		dbf.setXIncludeAware(true);
		dbf.setNamespaceAware(true);
		dbf.setValidating(false);
		JAXBContext jaxbContext = JAXBContext.newInstance(parameters1.getClass());
		Marshaller jaxbMarshaller = jaxbContext.createMarshaller();
		jaxbMarshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
		Document doc = dbf.newDocumentBuilder().newDocument();
		jaxbMarshaller.marshal(parameters1, doc);
		return doc;
	}		

	/**
	 * 
	 * @param document
	 * @param parameters1 
	 * @return BWBaseBusinessObject
	 * @throws JAXBException
	 */	
	private BWBaseBusinessObject unMarshall(Document document, BWBaseBusinessObject parameters1)
			throws JAXBException {
		JAXBContext jaxbContext = JAXBContext
				.newInstance(new Class[] {BWBaseBusinessObject.class, parameters1.getClass() });
		Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();			
		return  (BWBaseBusinessObject) unmarshaller.unmarshal(document);		
	}
}
