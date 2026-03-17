package com.csc.fsg.life.webservices.client;

import com.csc.fsg.life.webservices.handlers.SoapErrHandler;
import com.csc.fsg.life.webservices.util.WebservicesUtil;
import com.csc.fsg.life.webservices.util.XMLFilenameFilter;
import com.ibm.wsdl.util.xml.DOM2Writer;
import java.io.*;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.*;
import javax.xml.namespace.QName;
import javax.xml.parsers.*;
import jakarta.xml.soap.*;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import jakarta.xml.ws.*;
import jakarta.xml.ws.handler.MessageContext;

import org.apache.cxf.endpoint.Client;
import org.apache.cxf.jaxws.DispatchImpl;
import org.apache.cxf.transport.http.HTTPConduit;
import org.apache.cxf.transports.http.configuration.HTTPClientPolicy;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.xml.sax.SAXException;

/* Modifications: ENH1247 */

public class WSClient {
	
	private static final String HTTP = "http";
	private static final int TIME_OUT = 300000;
	private static final String MAP = "Map";
	private static final String URN = "urn:";
	private static final String SERVICE = "Service";
	private static final String MAP_NAMESPACE = "urn:TxMapService";
	private static final String MAP_LOCATOR = "MapLocator";
	private static final String MAP_LOCATOR_NAMESPACE = "urn:MapLocatorService";
	private static final String XG_FAULT_DIR = "XG_FAULT_DIR";
	private static final String WEB_SERVICE_NAME = "LifeWebServiceService";
	private static final String WEB_SERVICE_PORT = "LifeWebServicePort";
	
	private String NAME_SPACE;
	protected WSClientVariables wsVariables;

	public WSClient() {
	}

	public void processExtract() throws Exception {
		List filesToProcessed = getInputFiles();
		int counter = 0;
		for (Iterator iterator = filesToProcessed.iterator(); iterator.hasNext();) {
			String fileName = (String) iterator.next();
			System.out.println("\nProcessing file " + counter + ": " + fileName);
			long startTime = 0L;
			long endTime = 0L;
			double totalTime = 0.0D;
			Element resultDocument = null;
			startTime = System.currentTimeMillis();
			resultDocument = callExtractWebService(fileName);
			endTime = System.currentTimeMillis();
			double thisTime = (double) (endTime - startTime) / 1000D;
			System.out.println("Service Time: " + thisTime);
			if (resultDocument != null) {
				System.out.println("\nGenerating Response File for : " + fileName);
				writeResponseFile(fileName, resultDocument);
			}
			counter++;
		}

	}

	public void processUpdate() throws Exception {
		List filesToProcessed = getInputFiles();
		int counter = 0;
		for (Iterator iterator = filesToProcessed.iterator(); iterator.hasNext();) {
			String fileName = (String) iterator.next();
			processUpdate(fileName);
			counter++;
		}
	}

	public void processUpdate(String fileName) throws Exception {
		System.out.println("\nProcessing file : " + fileName);
		long startTime = 0L;
		long endTime = 0L;
		double totalTime = 0.0D;
		Element resultDocument = null;
		startTime = System.currentTimeMillis();
		resultDocument = callUpdateWebService(fileName, null);
		endTime = System.currentTimeMillis();
		double thisTime = (double) (endTime - startTime) / 1000D;
		System.out.println("Service Time: " + thisTime);
		System.out.println("\nGenerating Response File for : " + fileName);
		writeResponseFile(fileName, resultDocument);
	}

	public Element callExtractWebService(String fileName) throws Exception {
		String endpointUrl = wsVariables.getHostEP() + wsVariables.getExtractWS();
		String serviceName = WEB_SERVICE_NAME;
		String portName = WEB_SERVICE_PORT;
		return callWebService(endpointUrl, serviceName, portName, fileName, null);
	}

	public Element callAckUpdateWebService(String fileName, DOMSource source) throws Exception {
		String endpointUrl = wsVariables.getHostEP() + wsVariables.getAckUpdateWS();
		String serviceName = WEB_SERVICE_NAME;
		String portName = WEB_SERVICE_PORT;
		return callWebService(endpointUrl, serviceName, portName, fileName, source);
	}

	public Element callUpdateWebService(String fileName, DOMSource source) throws Exception {
		String endpointUrl = wsVariables.getHostEP() + wsVariables.getUpdateWS();
		String serviceName = WEB_SERVICE_NAME;
		String portName = WEB_SERVICE_PORT;
		return callWebService(endpointUrl, serviceName, portName, fileName, source);
	}

	public Element callWebService(String endpointUrl, String serviceName, String portName, String fileName, DOMSource source) throws TransformerConfigurationException, IOException, SAXException, ParserConfigurationException, SOAPException {
		
		String WSDLFile = endpointUrl + "?wsdl";
		URL wsdlURL = null;
		try {
			wsdlURL = new URL(WSDLFile);
		} catch (MalformedURLException e1) {
			e1.printStackTrace();
		}
		constructNameSpaceForService(endpointUrl);
		
		QName service = new QName(NAME_SPACE, serviceName);
		QName port = new QName(NAME_SPACE, portName);
		
		/** Create a service and add at least one port to it. **/ 
		Service xgService = Service.create(wsdlURL, service);
		Dispatch dispatch = null;
		
		/** Create a Dispatch instance from a service.**/ 
		try {
			dispatch = xgService.createDispatch(port, DOMSource.class, jakarta.xml.ws.Service.Mode.MESSAGE);
		} catch (WebServiceException e) {
			portName = endpointUrl.substring(endpointUrl.lastIndexOf('/') + 1);
			port = new QName(NAME_SPACE, portName);
			dispatch = xgService.createDispatch(port, DOMSource.class, jakarta.xml.ws.Service.Mode.MESSAGE);
		}
		if (fileName != null)
			return processWebService(dispatch, fileName, null);
		if (source != null)
			return processWebService(dispatch, null, source);
		else
			return null;
	}
	
	/**
	 * Construct name space for service.
	 *
	 * @param endpointUrl the endpoint url
	 */
	private void constructNameSpaceForService(String endpointUrl) {
		String serviceID = endpointUrl.substring(endpointUrl.lastIndexOf('/') + 1);
		if (serviceID.equalsIgnoreCase(MAP)) {
			this.NAME_SPACE = MAP_NAMESPACE;
		} else if (serviceID.equalsIgnoreCase(MAP_LOCATOR)) {
			this.NAME_SPACE = MAP_LOCATOR_NAMESPACE;
		} else {
			this.NAME_SPACE = URN + serviceID + SERVICE;
		}

	}

	public Element processWebService(Dispatch dispatch, String fileName, DOMSource src) throws TransformerConfigurationException, IOException, SAXException, ParserConfigurationException, SOAPException {
		Element resultDocument;
		DispatchImpl proxy;
		resultDocument = null;
		proxy = null;
		MessageFactory mf;

			/** Create SOAPMessage request. **/
			// compose a request message
			mf = MessageFactory.newInstance();
			
			// Create a message.  This example works with the SOAPPART.
			SOAPMessage request = mf.createMessage();
			SOAPPart part = request.getSOAPPart();
			
			// Obtain the SOAPEnvelope and header and body elements.
			SOAPEnvelope env = part.getEnvelope();
			SOAPBody body = env.getBody();
			
			//Add any jax-ws handlers
			SoapErrHandler handler = null;
			if (fileName != null && !fileName.trim().equals(""))
				handler = new SoapErrHandler(fileName);
			else
				handler = new SoapErrHandler(src.toString());
			List chain = new ArrayList();
			chain.add(handler);
			dispatch.getBinding().setHandlerChain(chain);
			
			// Add UserName ,PassWord as HTTP Basic Authentication
			Map requestContext = dispatch.getRequestContext();
			requestContext.put(BindingProvider.USERNAME_PROPERTY, wsVariables.getUserId());
		    requestContext.put(BindingProvider.PASSWORD_PROPERTY, wsVariables.getPassword());
		        
			Map headers = new HashMap();
			requestContext.put(MessageContext.HTTP_REQUEST_HEADERS, headers);
			
			// cxf specific to resolve default 60 sec time-out
			proxy = (DispatchImpl) dispatch;
			Client client=proxy.getClient();
			HTTPConduit http = (HTTPConduit) client.getConduit();
			HTTPClientPolicy httpClientPolicy = new HTTPClientPolicy();
			httpClientPolicy.setConnectionTimeout(TIME_OUT);
			httpClientPolicy.setAllowChunking(false);
			httpClientPolicy.setReceiveTimeout(TIME_OUT);
			http.setClient(httpClientPolicy);
			
			// Added to store soap-faults to file
	        String outputDir = wsVariables.getOutputDir();
	        String lastChar =outputDir.substring(outputDir.length() - 1); 
	        if(lastChar.equalsIgnoreCase("/") || lastChar.equalsIgnoreCase("\\") 
	        		|| lastChar.equalsIgnoreCase(System.getProperty("file.separator"))){
	        	outputDir=  outputDir.substring(0, outputDir.length() - 1);
	        }
	        requestContext.put(XG_FAULT_DIR, outputDir);

	        if (fileName != null && !fileName.trim().equals("")) {
				Document payloadDoc = getInputDocument(fileName);
				Element requestDoc = payloadDoc.getDocumentElement();
				// Construct the message payload.
				body.addDocument(payloadDoc);
				request.saveChanges();
				src = (DOMSource) WebservicesUtil.toSource(request);
			}
	        /** Invoke the service endpoint. **/
			DOMSource resSource = (DOMSource) dispatch.invoke(src);
			
			/** Process the response. **/
			Document resPayloadDoc = WebservicesUtil.getSoapPayloadAsDocument(resSource);
			resultDocument = resPayloadDoc.getDocumentElement();
		

		return resultDocument;
	}
	
	/**
	 * Convert xml file to Document.
	 *
	 * @param inputFile the input file
	 * @return the output Document
	 * @throws IOException Signals that an I/O exception has occurred.
	 * @throws SAXException the sAX exception
	 * @throws ParserConfigurationException the parser configuration exception
	 * @throws TransformerConfigurationException the transformer configuration exception
	 */
	public Document getInputDocument(String inputFile) throws IOException,	SAXException, ParserConfigurationException,	TransformerConfigurationException {

		String fname = inputFile;
		if (wsVariables.getInputDir() != null)
			fname = wsVariables.getInputDirPath() + File.separator + inputFile;
		
		DocumentBuilderFactory docBuilderFactory = DocumentBuilderFactory.newInstance();   
		docBuilderFactory.setNamespaceAware(true);   
		DocumentBuilder docBuilder = docBuilderFactory.newDocumentBuilder();   
		Document doc =docBuilder.parse(new File(fname));
		doc.getDocumentElement().normalize();
		return doc;
	}

	public Document getOutputDocument(String inputFile) throws IOException,
			SAXException, ParserConfigurationException {
		String fname = inputFile;
		if (wsVariables.getOutputDir() != null)
			fname = wsVariables.getOutputDir() + File.separator + inputFile;
		
		DocumentBuilderFactory docBuilderFactory = DocumentBuilderFactory.newInstance();
		docBuilderFactory.setNamespaceAware(true);
		DocumentBuilder docBuilder = docBuilderFactory.newDocumentBuilder();
		Document doc = docBuilder.parse(new File(fname));
		doc.getDocumentElement().normalize();
		return doc;
	}
	
	/**
	 * This is client specific so if you want to generate any specific file name
	 * override it in your extended class to provided specific implementation
	 * 
	 * @return
	 */
	public String getOutputFileName() {
		return null;
	}

	public List getInputFiles() {
		File f = new File(wsVariables.getInputDir());
		String testFiles = wsVariables.getInputDir();
		List fileList = new ArrayList();
		if (f.isDirectory()) {
			wsVariables.setInputDirPath(testFiles);
			fileList = Arrays.asList(f.list(new XMLFilenameFilter()));
		} else {
			testFiles = testFiles.replace('/', '\\');
			int idx = testFiles.lastIndexOf("\\");
			if (idx > 0) {
				wsVariables.setInputDirPath(testFiles.substring(0, idx));
				testFiles = testFiles.substring(idx + 1);
			}
			fileList.add(testFiles);
		}
		return fileList;
	}

	protected void setInputDirPath() {
		File f = new File(wsVariables.getInputDir());
		String testFiles = wsVariables.getInputDir();
		if (f.isDirectory()) {
			wsVariables.setInputDirPath(testFiles);
		} else {
			testFiles = testFiles.replace('/', '\\');
			int idx = testFiles.lastIndexOf("\\");
			if (idx > 0) {
				wsVariables.setInputDirPath(testFiles.substring(0, idx));
				testFiles = testFiles.substring(idx + 1);
			}
		}
	}

	public void writeResponseFile(String inputfileName, Element resultDocument)
			throws IOException {
		String outputFileName = getOutputFileName();
		System.out.println("\nWriting Response in output file name=====================" + outputFileName);
		if (outputFileName == null) {
			System.out.println("\nNo output file name defined so using input file name " + inputfileName + " as output file name =====================");
			outputFileName = inputfileName;
		}
		if (wsVariables.getOutputDir() != null) {
			String outfile = wsVariables.getOutputDir() + File.separator + outputFileName;
			File file = new File(outfile);
			if (!file.exists())
				file.createNewFile();
			System.out.println("\nResponse file name is : " + outputFileName);
			System.out.println("\nGenerating response file");
			writeOutputFile(outfile, resultDocument);
			System.out.println("\nSuccessfully Generated response file");
		} else {
			DOM2Writer.serializeElementAsDocument(resultDocument, new OutputStreamWriter(System.out));
		}
	}

	private void writeOutputFile(String outputFile, Element resultDoc)
			throws IOException {
		String contents = getXmlStream(resultDoc.getOwnerDocument());
		BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile));
		writer.write(contents, 0, contents.length());
		WebservicesUtil.safeClose(writer);
	}
	
	/**
	 * 
	 * @param doc
	 * @return
	 */
	public static String getXmlStream(Document doc) {
		try {
			javax.xml.transform.Source source = new DOMSource(doc);
			StringWriter sw = new StringWriter();
			javax.xml.transform.Result result = new StreamResult(sw);
			TransformerFactory xformerFac = TransformerFactory.newInstance();
			Transformer xformer = xformerFac.newTransformer();
			xformer.setOutputProperty("indent", "yes");
			xformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "4");
			xformer.transform(source, result);
			return sw.toString();
		} catch (TransformerConfigurationException transformerconfigurationexception) {
		} catch (TransformerException transformerexception) {
		}
		return null;
	}

	public void formatOutputResponseFile() {
	}

	public void printSOAPMessage(SOAPMessage responseMessage)
			throws SOAPException, TransformerException {
		TransformerFactory transformerFactory = TransformerFactory.newInstance();
		Transformer transformer = transformerFactory.newTransformer();
		transformer.setOutputProperty("indent", "yes");
		transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "2");
		javax.xml.transform.Source sourceContent = responseMessage.getSOAPPart().getContent();
		StreamResult result = new StreamResult(System.out);
		transformer.transform(sourceContent, result);
	}
	
	public static boolean ping(String url, int timeout) {

		HttpURLConnection connection = null;
		int responseCode = 0;
		try {
			URI uri = new URI(url);
			String scheme = uri.getScheme();
			String serverUrl = getServerUrl(url);
			if (serverUrl == null) {
				return false;
			}
			if (scheme.trim().equalsIgnoreCase(HTTP)) {
				connection = (HttpURLConnection) new URL(serverUrl).openConnection();
			}
			connection.setConnectTimeout(timeout);
			connection.setReadTimeout(timeout);
			connection.setRequestMethod("HEAD");
			responseCode = connection.getResponseCode();
			return (200 <= responseCode && responseCode <= 399);
		} catch (IOException exception) {
			return false;
		} catch (URISyntaxException e) {
			return false;
		} finally {
			connection.disconnect();
		}
	}

	protected static String getServerUrl(String endPointUrl) {
		int indexOfTrx = endPointUrl.lastIndexOf("/");
		String servicesUrl = endPointUrl.substring(0, indexOfTrx);
		int indexOfServices = servicesUrl.lastIndexOf("/");
		String serverUrl = servicesUrl.substring(0, indexOfServices);
		return serverUrl;
	}

}
