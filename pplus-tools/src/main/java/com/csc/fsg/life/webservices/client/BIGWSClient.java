package com.csc.fsg.life.webservices.client;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import jakarta.xml.soap.SOAPConnection;
import jakarta.xml.soap.SOAPConnectionFactory;
import jakarta.xml.soap.SOAPException;
import jakarta.xml.soap.SOAPMessage;
import javax.xml.transform.TransformerException;
import javax.xml.transform.dom.DOMSource;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import com.csc.fsg.life.webservices.util.WebservicesUtil;

/* Modifications: ENH1247 */
/**
 * This class is created for BIG background check XMLG Calls
 * 
 */
public class BIGWSClient extends WSClient {

	/** The Constant NAME_SPACE. */
	public static final String CLIENT_NAME_SPACE = "";
	public static final String SOAP_NAME_SPACE = "http://schemas.xmlsoap.org/soap/envelope/";
	public static final String OUTPUT_FILE = "AgentBGCheckExtract.xml";
	public static final String XSD_NAME_SPACE = "http://www.w3.org/2001/XMLSchema";
	public static final String XSI_NAME_SPACE = "http://www.w3.org/2001/XMLSchema-instance";
	public static final String SOAP_REQUEST_ACK_FILE = "";
	
	/** The Constant ACTOR. */
	public static final String CLIENT_ACTOR = "Submit";
	public static final String SOAP_NS = "soapenv";
	public static final String CLIENT_NS = "ns";
	public static final String REQUEST_INFO_TAG = "REQUEST_INFO";
	public static final String SUBJECT_INFO_TAG = "SUBJECT_INFO";
	
	/** Proxy Parameters*/
	private static final String PROXY_SERVER = "";
	private static final String PROXY_PORT = "";
	private static final String PROXY_SET = "true";

	public BIGWSClient() {
	}

	public static void main(String args[]) {
		BIGWSClient client = new BIGWSClient();
		try {
			System.out.println("Initializing the BG Check web service calls=============================");
			
			// Step 1- Set parameters for web service client from the command line arguments
			client.wsVariables = new WSClientVariables(args);
			client.setInputDirPath();
			if (!ping(client.wsVariables.getHostEP(), 5000)){
				String serverUrl =  getServerUrl(client.wsVariables.getHostEP());
				throw new Exception("Connection Refused...Check the Server URL ("+serverUrl+")");
			}
			
			// Step 2- Generate BG Check Extract
			System.out.println("Calling XML Gateway Extract Generation Web service ======================== "
										+ client.wsVariables.getHostEP() + client.wsVariables.getExtractWS());
			client.processExtract();
			System.out.println("Extract Generated succesfully in the file " + OUTPUT_FILE + "======================== ");
						
			// Step 3- Format individual records and call client WS and retrieve
			// the responses for each call and save in the list			
			System.out.println("Processing Client Web Service Call " + client.wsVariables.getClientEP());
			
			if (!(client.wsVariables.getClientEP() == null || client.wsVariables.getClientEP().trim().equals(""))) {
				List<SOAPMessage> responses = client.processClientWebServiceCall(OUTPUT_FILE);
				if (responses != null && responses.size() > 0) {
					System.out.println("Client Web Service Call processed succesfully and results retrieved=====================");
					
					// Step 4- process acknowledgments received from client WS call and
					// call XMLG BG check update
					System.out.println("Processing XML Gateway Update BG Check Web service for client acknowledgememts ========================" + client.wsVariables.getHostEP()
							+ client.wsVariables.getUpdateWS());
					client.processXMLGBGCheckAckUpdateService(responses);
					System.out.println("Successfully completed Update WS call and records updated in database.");
					System.out.println("Successfully completed the BG Check web service calls==================");
				} else {
					System.out.println("No responses to process by XMLG Update BG Check Web service===============");
				}
			} else
				System.out.println("ClientEP cannot be null or blank===============");
			
		} catch (Exception e) {
			System.out.println("Error Occurred while processing. Error is: " + e.getMessage());
		}
	}

	public String getOutputFileName() {
		return OUTPUT_FILE;
	}
	
	/**
	 * This method will read the extract file and make individual client WS
	 * calls for each REQUEST_INFO and SUBJECT_INFO node and will store the
	 * response messages in a list for BG check acknowledge update processing
	 * 
	 * @param inputFileName
	 * @throws SOAPException
	 * @throws ParserConfigurationException
	 * @throws SAXException
	 * @throws IOException
	 * @throws TransformerException
	 * @throws Exception
	 */
	public List<SOAPMessage> processClientWebServiceCall(String inputFileName)
			throws ParserConfigurationException, IOException, SAXException,
			SOAPException, TransformerException {

		List<SOAPMessage> responseMessageList = new ArrayList<SOAPMessage>();
		DocumentBuilderFactory docFactory = DocumentBuilderFactory.newInstance();
		DocumentBuilder docBuilder;
		docBuilder = docFactory.newDocumentBuilder();
		DOMSource source = null;

		// root elements
		Document document = getOutputDocument(inputFileName);
		document.getDocumentElement().normalize();

		NodeList requestInfoNodeList = document.getElementsByTagName(REQUEST_INFO_TAG);
		NodeList subjectInfoNodeList = document.getElementsByTagName(SUBJECT_INFO_TAG);
		SOAPMessage requestMessage = null;
		int counter = 1;
		System.out.println("Total Requests to be processed by clients web service are " + requestInfoNodeList.getLength());
		// Process each loop in try block so that for any request error occurs
		// we can loop with next request while handling the error for current
		// request
		for (int temp = 0; temp < requestInfoNodeList.getLength(); temp++) {
			// create new DOM source element for request and subject info node
			Document clientWSRequestDoc = docBuilder.newDocument();

			Element soapEnvelopeElement = clientWSRequestDoc.createElement(SOAP_NS + ":Envelope");
			soapEnvelopeElement.setAttribute("xmlns:soapenv", SOAP_NAME_SPACE);
			soapEnvelopeElement.setAttribute("xmlns:ns", CLIENT_NAME_SPACE);
			clientWSRequestDoc.appendChild(soapEnvelopeElement);

			Element soapHeaderElement = clientWSRequestDoc.createElement(SOAP_NS + ":Header");
			soapEnvelopeElement.appendChild(soapHeaderElement);
			Element soapBodyElement = clientWSRequestDoc.createElement(SOAP_NS + ":Body");
			soapEnvelopeElement.appendChild(soapBodyElement);

			Element submit = clientWSRequestDoc.createElement("ns:Submit");
			soapBodyElement.appendChild(submit);
			Element request = clientWSRequestDoc.createElement("ns:Request");
			request.setAttribute("FormatVersion", "Test 1.0");
			submit.appendChild(request);

			Node requestNode = clientWSRequestDoc.importNode(requestInfoNodeList.item(temp), true);
			Node subjectNode = clientWSRequestDoc.importNode(subjectInfoNodeList.item(temp), true);
			request.appendChild(requestNode);
			request.appendChild(subjectNode);
			source = new DOMSource(clientWSRequestDoc);
			counter = counter + temp;
			System.out.println(" Processing request  " + counter + " out of " + requestInfoNodeList.getLength());
			// Convert DOM to SOAPMessage Object before calling Client WS
			requestMessage = WebservicesUtil.getSoapMessageFromSource(source);

			// for logging only, this will print request message on console
			// comment it later
			System.out.println(" Request Message is =======================");
			printSOAPMessage(requestMessage);

			// Call Client WS and get the response message
			SOAPMessage responseMessage = callClientWebService(requestMessage);

			// for logging only, this will print response message on console
			// comment it later
			System.out.println(" Response Message is =======================");
			printSOAPMessage(responseMessage);

			// Add response messages to list for further processing
			responseMessageList.add(responseMessage);
			System.out.println(" Successfully processed request  " + counter + " out of " + requestInfoNodeList.getLength());
		}

		return responseMessageList;
	}

	/**
	 * This method will call the Clients Web service and will return the
	 * response SOAP message for further processing
	 * 
	 * @param message
	 * @return the Soap message as a response
	 * @throws UnsupportedOperationException
	 * @throws SOAPException
	 */
	public SOAPMessage callClientWebService(SOAPMessage message)
			throws UnsupportedOperationException, SOAPException {

		// Create SOAP Connection
		SOAPConnectionFactory soapConnectionFactory = SOAPConnectionFactory.newInstance();
		SOAPConnection soapConnection = soapConnectionFactory.createConnection();
		String url = wsVariables.getClientEP();
		//Setting up HTTPS Proxy Server
		System.getProperties().setProperty("https.proxySet", PROXY_SET);
		System.getProperties().setProperty("https.proxyHost",PROXY_SERVER);//proxy server
		System.getProperties().setProperty("https.proxyPort", PROXY_PORT);//proxy port
		//Setting up HTTP Proxy Server
		System.getProperties().setProperty("http.proxySet", PROXY_SET);
		System.getProperties().setProperty("http.proxyHost",PROXY_SERVER);//proxy server
		System.getProperties().setProperty("http.proxyPort", PROXY_PORT);//proxy port
		/*System.getProperties().setProperty("https.proxyUser", "userid");
		System.getProperties().setProperty("https.proxyPassword","password");*/
		System.out.println("Calling Client Web service.");
		SOAPMessage soapResponse = soapConnection.call(message, url);
		System.out.println("Client Web service call processed successfully.");
		// Process the SOAP Response
		// processSOAPResponse(soapResponse);
		soapConnection.close();
		return soapResponse;

	}
	
	/**
	 * This method will take the list of responses from Client WS call and will
	 * call XMLG BG Check update WS to update the responses in P+ Database for
	 * each records
	 * 
	 * @param responses
	 * @throws Exception
	 */
	public void processXMLGBGCheckAckUpdateService(List<SOAPMessage> responses) throws Exception {
		int total = responses.size();
		int processCounter = 0;
		System.out.println(" Total acknowledgement requests to be processed by XMLG BG Check Ack Update web service are "		+ total);
		for (SOAPMessage response : responses) {
			processCounter++;
			System.out.println(" Processing acknowledgement response "	+ processCounter + " out of " + total);
			DOMSource request = (DOMSource) WebservicesUtil.toSource(response);
			processBGCheckAckUpdate(request);			
			System.out.println(" Successfully processed acknowledgement response "	+ processCounter + " out of " + total);
		}
	}

	/**
	 * 
	 * @param src
	 * @throws Exception
	 */
	public void processBGCheckAckUpdate(DOMSource src) throws Exception {
		System.out.println(" Processing Update for Source ");
		long startTime = 0L;
		long endTime = 0L;
		double totalTime = 0.0D;
		Element resultDocument = null;
		startTime = System.currentTimeMillis();
		resultDocument = callAckUpdateWebService(null, src);
		endTime = System.currentTimeMillis();
		double thisTime = (double) (endTime - startTime) / 1000D;
		System.out.println("Service Time: " + thisTime);
		// uncomment these lines if we need to create a response file for BG
		// Check Ack Update
		// Generate Response File
		// System.out.println(" Generating Response File :");
		// writeResponseFile(null, resultDocument);
	}

}
