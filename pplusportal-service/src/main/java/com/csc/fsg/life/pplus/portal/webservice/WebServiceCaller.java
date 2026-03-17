package com.csc.fsg.life.pplus.portal.webservice;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.StringWriter;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.xml.namespace.QName;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import jakarta.xml.soap.MessageFactory;
import jakarta.xml.soap.SOAPBody;
import jakarta.xml.soap.SOAPEnvelope;
import jakarta.xml.soap.SOAPFault;
import jakarta.xml.soap.SOAPMessage;
import jakarta.xml.soap.SOAPPart;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Result;
import javax.xml.transform.Source;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerConfigurationException;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import jakarta.xml.ws.BindingProvider;
import jakarta.xml.ws.Dispatch;
import jakarta.xml.ws.Service;
import jakarta.xml.ws.WebServiceException;
import jakarta.xml.ws.handler.MessageContext;
import jakarta.xml.ws.soap.SOAPFaultException;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.xml.sax.SAXException;

import com.csc.fsg.life.pplus.portal.config.WebServiceConfig;
import com.csc.fsg.life.pplus.portal.config.WebServiceProviderConfig;
import com.csc.fsg.life.pplus.portal.webservice.util.WebservicesUtil;
import com.csc.fsg.life.pplus.portal.webservice.util.XMLFilenameFilter;
import com.ibm.wsdl.util.xml.DOM2Writer;


public class WebServiceCaller {

	private static final Log log = LogFactory.getLog(WebServiceCaller.class);
	private String inputFileDir;

	public WebServiceCaller(String inputFile) {

		inputFileDir = inputFile;
	}
	
	public WebServiceCaller()
	{
		
	}
	public Element run(WebServiceProviderConfig wsProvider, WebServiceConfig wsConfig) {
		
		Element resultDocument = null;
		
		Variables variables = new Variables();
		variables.user = wsProvider.getUsername();
		variables.password = wsProvider.getPassword();
		variables.debugLevel = wsProvider.getDebug();
		variables.ep = wsProvider.getEndPoint() + wsConfig.getTransaction();
		variables.timeout = wsProvider.getTimeout();
		variables.system = wsProvider.getSystem();
		log.info("Webservice config: "+variables.toString());
		String testFiles = wsProvider.getInputDir() + wsConfig.getInputFile();
		
		try {
			
		File f = new File(testFiles);
		
		String[] files = null;
		if (f.isDirectory()) {
			inputFileDir = testFiles;
			files = f.list(new XMLFilenameFilter());
		} else {
			testFiles = testFiles.replace('/', '\\');
			int idx = testFiles.lastIndexOf("\\");
			if (idx > 0) {
				inputFileDir = testFiles.substring(0, idx);
				testFiles = testFiles.substring(idx + 1);
			}
			files = new String[1];
			files[0] = testFiles;
		}

		if (files != null) {
			inputFileDir = wsProvider.getInputDir();
			//added new
			for (int i = 0; i < files.length; i++) {
				String filename = files[i];
				
				long startTime = 0;
				long endTime = 0;
				double totalTime = 0;
				
				TimeData timeData = new TimeData();
				resultDocument = processDoc(filename, variables, timeData);

				endTime = System.currentTimeMillis();
				double thisTime = ((endTime - startTime) / 1000.0);
				log.info("Service Time: " + thisTime);
				totalTime += thisTime;
				

				if (wsProvider.getOutputDir() != null) {
					String outfile = wsProvider.getOutputDir() + File.separator
							+ wsConfig.getInputFile();
					writeOutputFile(outfile, resultDocument);
				} else {
					DOM2Writer
							.serializeElementAsDocument(resultDocument,
									new OutputStreamWriter(System.out));
				}
				
			}
		}
	} catch (Throwable ex) {
		log.error("", ex);
	} finally {
		return resultDocument;
	}
	}

	public static void main(String[] args) {

		try {

			// Check the minimum arguements are there.
			if (args.length < 3) {
				log.info("Usage: user pwd file|directory "
								+ "[-debug level] [-map mapname] [-ep endpoint] [-output output_dir] "
								+ "[-mroind mroindoverride] [-mroreg mroregionoverride] [-system system] "
								+ "[-filecodes filecodesovride] [-timeout timeoutSec]");
				System.exit(1);
			}

			// First three arguements are fixed, the rest are optional.
			Variables variables = new Variables();
			variables.user = args[0];
			variables.password = args[1];
			String testFiles = args[2];
			String inputFileDir = null;
			String outputFileDir = null;
			int numberOfTests = 1;

			for (int i = 3; i < (args.length - 1); i++) {
				String nextArg = args[i];

				// Check that there is a value.
				String nextArgValue = args[i + 1];
				if (nextArgValue.startsWith("-")) {
					log.warn("Warning: Arguement '" + nextArg
							+ " with no value ... skipping.");
					continue;
				}
				i++;

				if (nextArg.equalsIgnoreCase("-debug")) {
					try {
						variables.debugLevel = Integer.parseInt(nextArgValue);
					} catch (NumberFormatException nfe) {
						variables.debugLevel = 0;
						log.warn("Warning: Invalid debug level: "
								+ nextArgValue);
					}
				} else if (nextArg.equalsIgnoreCase("-ep")) {
					variables.ep = nextArgValue;
				} else if (nextArg.equalsIgnoreCase("-output")) {
					//outputDir = nextArgValue;
					outputFileDir = nextArgValue;
				} else if (nextArg.equalsIgnoreCase("-map")) {
					variables.map = nextArgValue;
				} else if (nextArg.equalsIgnoreCase("-repeat")) {
					numberOfTests = Integer.parseInt(nextArgValue);
				} else if (nextArg.equalsIgnoreCase("-mroind")) {
					variables.mroindicator = nextArgValue;
				} else if (nextArg.equalsIgnoreCase("-mroreg")) {
					variables.mrocontrolregion = nextArgValue;
				} else if (nextArg.equalsIgnoreCase("-filecodes")) {
					variables.filecodes = nextArgValue;
				} else if (nextArg.equalsIgnoreCase("-system")) {
					variables.system = nextArgValue;
				} else if (nextArg.equalsIgnoreCase("-timeout")) {
					variables.timeout = Integer.parseInt(nextArgValue);
				}
			}

			log.info(variables.toString());

			File f = new File(testFiles);
			//System.out.println("My input file name: " + f.getName()); //DEBUG
			String[] files = null;
			if (f.isDirectory()) {
				inputFileDir = testFiles;
				files = f.list(new XMLFilenameFilter());
			} else {
				testFiles = testFiles.replace('/', '\\');
				int idx = testFiles.lastIndexOf("\\");
				if (idx > 0) {
					inputFileDir = testFiles.substring(0, idx);
					testFiles = testFiles.substring(idx + 1);
				}
				files = new String[1];
				files[0] = testFiles;
			}

			if (files != null) {
				WebServiceCaller tester = new WebServiceCaller(inputFileDir);
				//added new
				for (int i = 0; i < files.length; i++) {
					String filename = files[i];
					log.info("\nProcessing file " + i + ": " + filename);
					log.info("==================================================");

					long startTime = 0;
					long endTime = 0;
					double totalTime = 0;
					Element resultDocument = null;
					for (int runNum = 0; runNum < numberOfTests; runNum++) {
						startTime = System.currentTimeMillis();

						TimeData timeData = new TimeData();
						resultDocument = tester.processDoc(filename, variables,
								timeData);

						endTime = System.currentTimeMillis();
						double thisTime = ((endTime - startTime) / 1000.0);
						log.info("Service Time: " + thisTime);
						totalTime += thisTime;
					}

					log.info("Total:      " + totalTime);
					log.info("Average:    "
							+ roundDouble((totalTime / numberOfTests), 4));

					if (outputFileDir != null) {
						String outfile = outputFileDir + File.separator
								+ filename;
						tester.writeOutputFile(outfile, resultDocument);
					} else {
						DOM2Writer
								.serializeElementAsDocument(resultDocument,
										new OutputStreamWriter(System.out));
					}
				}
			}
		} catch (Throwable ex) {
			log.error("", ex);
		}
	}
	
	static public double roundDouble(double dval, int precision) {

		// Remove precision
		double pVal = Math.pow(10, precision);
		dval = dval * pVal;
		// cast to a long
		long val = (long) dval;
		// Go back to a double
		double roundedVal = val;
		// add precision back in
		roundedVal = roundedVal / pVal;
		return roundedVal;
	}

	public Element processDoc(String filename, Variables variables,
			TimeData data) throws Throwable {
		String serviceName = "LifeWebServiceService";
		String portName = "LifeWebServicePort";

		String endpointUrl = variables.ep;		
//		String portName = endpointUrl.substring(endpointUrl.lastIndexOf('/')+1);		
		String serviceID = endpointUrl.substring(endpointUrl.lastIndexOf('/')+1);
		String WSDLFile = endpointUrl+"?wsdl";
//		String NAME_SPACE = "urn:" + portName + "Service" ;
		String NAME_SPACE = "urn:" + serviceID + "Service" ;
		URL wsdlURL = new URL(WSDLFile);
		QName service = new QName(NAME_SPACE, serviceName);
		QName port = new QName(NAME_SPACE, portName	);
				
		/** Create a service and add at least one port to it. **/ 
		Service xgService = Service.create(wsdlURL,service);
		/** Create a Dispatch instance from a service.**/ 
		Dispatch<DOMSource> dispatch = null;
		try
		{
		dispatch = xgService.createDispatch(port,DOMSource.class, Service.Mode.MESSAGE);
		}
	 catch (WebServiceException e) {
		 portName = endpointUrl.substring(endpointUrl.lastIndexOf('/')+1);
		 port = new QName(NAME_SPACE, portName	);
		 dispatch = xgService.createDispatch(port,DOMSource.class, Service.Mode.MESSAGE);
	}
		
		/** Create SOAPMessage request. **/
		// compose a request message
		MessageFactory mf = MessageFactory.newInstance();

		// Create a message.  This example works with the SOAPPART.
		SOAPMessage request = mf.createMessage();
		SOAPPart part = request.getSOAPPart();

		// Obtain the SOAPEnvelope and header and body elements.
		SOAPEnvelope env = part.getEnvelope();
		SOAPBody body = env.getBody();
		// Add UserName ,PassWord as HTTP Basic Authentication
        Map<String, Object> requestContext = ((BindingProvider) dispatch).getRequestContext();
        requestContext.put(BindingProvider.USERNAME_PROPERTY, variables.user);
        requestContext.put(BindingProvider.PASSWORD_PROPERTY, variables.password);
        Map<String, List<String>> headers = new HashMap<String, List<String>>();
        requestContext.put(MessageContext.HTTP_REQUEST_HEADERS, headers);

        // Add applicable headers.
		String nsPrefix = "xg";
		String nsUrl = "http://vantage";
		if (variables.debugLevel > 0)
			WebservicesUtil.addSoapHeader(request, nsPrefix, nsUrl, "debuglevel", String.valueOf(variables.debugLevel));
		if (variables.map != null)
			WebservicesUtil.addSoapHeader(request, nsPrefix, nsUrl, "map",variables.map);
		if (variables.mroindicator != null)
			WebservicesUtil.addSoapHeader(request, nsPrefix, nsUrl, "mroindicator",variables.mroindicator);
		if (variables.mrocontrolregion != null)
			WebservicesUtil.addSoapHeader(request, nsPrefix, nsUrl, "mrocontrolregion",variables.mrocontrolregion);	
		if (variables.filecodes != null)
			WebservicesUtil.addSoapHeader(request, nsPrefix, nsUrl, "filecodes",variables.filecodes);
		if (variables.system != null)
			WebservicesUtil.addSoapHeader(request, nsPrefix, nsUrl, "system",variables.system);
		//if (variables.destInd != null)
		//	CxfUtil.addSoapHeader(request, nsPrefix, nsUrl, "destind",variables.destInd);

		Document doc = getInputDocument(filename);
		this.replaceInputValues(doc.getDocumentElement());
		// Construct the message payload.
		body.addDocument(doc);
		request.saveChanges();
		/** Log SoapMessage **/
		try {
			request.writeTo(System.out);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		/** Invoke the service endpoint. **/
		// Invoke the service.		
		DOMSource resSource =null;
		long startTime = System.currentTimeMillis();
		try {
			DOMSource reqSource = (DOMSource)WebservicesUtil.toSource(request);
			
			resSource = dispatch.invoke(reqSource);
		}
		catch (SOAPFaultException e) {
		    SOAPFault fault = e.getFault();
		    System.err.println("SOAP Fault occurred:");
		    System.err.println("Fault Code: " + fault.getFaultCode());
		    System.err.println("Fault String: " + fault.getFaultString());
		    System.err.println("Fault Actor: " + fault.getFaultActor());
		    System.err.println("Fault Detail: " + fault.getDetail());
		    e.printStackTrace();
		}
		/** Process the response. **/
		Document resPayloadDoc = WebservicesUtil.getSoapPayloadAsDocument(resSource);
		Element resultDocument = resPayloadDoc.getDocumentElement();
		long endTime = System.currentTimeMillis();
		data.clientWebServiceTime = (endTime - startTime);
		
		log.info("RESULT:");
		//printDocument(resultDocument.getOwnerDocument(), System.out);
		//log.info("Service Time: " +((endTime - startTime) /
		// 1000.0));

		return resultDocument;
	}		
	public Document getInputDocument(String inputFile) throws IOException,
			SAXException, ParserConfigurationException {

		String fname = inputFile;
		if (inputFileDir != null)
			fname = inputFileDir + File.separator + inputFile;
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		factory.setNamespaceAware(true);   
		DocumentBuilder builder = factory.newDocumentBuilder();
		Document doc = builder.parse(new File(fname));
		doc.getDocumentElement().normalize();
		//		if (DEBUG)
		//			printDocument(doc, new BufferedOutputStream(System.out));
		return doc;
	}

	public static final void printDocument(Document document, OutputStream out) {

		try {
			// Use a Transformer for output
			TransformerFactory tFactory = TransformerFactory.newInstance();
			Transformer transformer = tFactory.newTransformer();

			DOMSource source = new DOMSource(document);

			StreamResult result = new StreamResult(out);
			transformer.setOutputProperty("indent", "yes");
			transformer.transform(source, result);

		} catch (Exception e) {
			log.error("", e);
		}
	}
	public void writeOutputFile(String outputFile, Element resultDoc)
			throws IOException {

		String contents = getXmlStream(resultDoc.getOwnerDocument());
		BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile));
		writer.write(contents, 0, contents.length());
		writer.close();
		//FileUtil.safeClose(writer);
	}

	public static String getXmlStream(Document doc) {

		try {
			Source source = new DOMSource(doc);

			// Result result = new StreamResult(new
			// OutputStreamWriter(System.out));
			StringWriter sw = new StringWriter();
			Result result = new StreamResult(sw);

			// Write the DOM document to the file
			TransformerFactory xformerFac = TransformerFactory.newInstance();
			//xformerFac.setAttribute("indent-number", new Integer(4));
			Transformer xformer = xformerFac.newTransformer();
			xformer.setOutputProperty(OutputKeys.INDENT, "yes");
			xformer.setOutputProperty(
					"{http://xml.apache.org/xslt}indent-amount", "4");
			xformer.transform(source, result);
			//            System.out.println(sw.toString());
			return sw.toString();
		} catch (TransformerConfigurationException e) {
		} catch (TransformerException e) {
		}
		return null;
	}
	public static class TimeData {
		public long clientWebServiceTime = 0;
		public long webServiceTime = 0;
		public long serviceTime = 0;
	}

	public static final class Variables {

		public final String vantageNamespace = "http://vantage";
		public final String vantageActor = "LifeWebService";
		public final String serviceName = "LifeWebServiceService";
		public String ep = "http://cscappehc005:9082/lifews/services/Tx103";
		public int debugLevel = 0;
		public String mroindicator = null;
		public String mrocontrolregion = null;
		public String filecodes = null;
		public String system = null;
		public String map = null;
		// Default Timeout 15 mins
		public int timeout = 15 * 60;
		public String user = "db2xusr";
		public String password = "ANCHOR";

		public String toString() {

			StringBuffer sb = new StringBuffer();
			sb.append("End Point: " + ep);
			sb.append("\nDebug Level: " + debugLevel);
			if (map != null)
				sb.append("\nMap: " + map);
			if (mroindicator != null)
				sb.append("\nMro Indicator: " + mroindicator);
			if (mrocontrolregion != null)
				sb.append("\nMro Control Region: " + mrocontrolregion);
			if (filecodes != null)
				sb.append("\nFile Codes: " + filecodes);
			if (system != null)
				sb.append("\nSystem: " + system);

			sb.append("\ntimeout: " + timeout + "s");
			sb.append("\nuser: " + user);
			sb.append("\npassword: " + password);

			return sb.toString();
		}
	}
	
	public Element replaceInputValues(Element inputFile) {
		
		return inputFile;
	}
}