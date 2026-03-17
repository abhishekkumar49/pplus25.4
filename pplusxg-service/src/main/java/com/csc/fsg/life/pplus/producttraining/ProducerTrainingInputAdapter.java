/*
 * Modifications: Technical Enhancement 
 * T0126 , T0128, T0258 -CXF Upgrade,SOAP Faults
 */
package com.csc.fsg.life.pplus.producttraining;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.rmi.RemoteException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.xml.namespace.QName;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.dom.DOMSource;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

import com.csc.fsg.life.pplus.producttraining.model.ProducerTrainingRecord;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.serverutils.FileUtil;
import com.csc.fsg.life.xg.treemodels.schema.DOMTreeModel;
import com.csc.fsg.life.xg.ws.AcordElements;
import com.csc.fsg.life.xg.ws.CxfUtil;
import com.csc.fsg.life.xg.ws.test.WSClientVariables;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.soap.MessageFactory;
import jakarta.xml.soap.SOAPBody;
import jakarta.xml.soap.SOAPEnvelope;
import jakarta.xml.soap.SOAPException;
import jakarta.xml.soap.SOAPMessage;
import jakarta.xml.soap.SOAPPart;
import jakarta.xml.ws.BindingProvider;
import jakarta.xml.ws.Dispatch;
import jakarta.xml.ws.Service;
import jakarta.xml.ws.WebServiceException;
import jakarta.xml.ws.handler.MessageContext;

/**
 * @author aprasad23
 * 
 */
public class ProducerTrainingInputAdapter {

	private static final Log log = LogFactory.getLog(LogConstants.SERVER_LOG);
	
	private FeedParser feedParser;
	private static File incomingFlatFile;
	private static File processedFlatFile;
	private  File processedRequestFile;
	private  File processedResponseFile;
	private ProductTrainingConfigBean configBean;
	final String NO_RESULTS = "No results returned from service";
	private String fileName;
	
	/**
	 * Monitors the Incoming Directory for the presence of 
	 * flat files to be processed
	 */
	public  void monitorProductTrainingDir() {
		ProductTrainingConfigBean.createDirs(configBean.getIncomingWorkDir());
		File[] files = new File(configBean.getIncomingWorkDir()).listFiles();
		for (File file : files) {
			incomingFlatFile = file;
			processIncomingFile();	
		}
	}
		
	private  void processIncomingFile() {
		try {
			log.info("Found Incoming File... " + incomingFlatFile.getName());
			initializeFileParameters();
			if (incomingFlatFile.isFile()&& incomingFlatFile.getPath().endsWith(".txt")) {
				parseFile();
				log.info("Processing Complete...");				
			}
		} catch (Exception e) {
			log.error(e);
		}
	}
	
	private void initializeFileParameters() {
		processedFlatFile = null;
		processedRequestFile = null;
		processedResponseFile = null;
		fileName = "";
	}
	
	private void parseFile() throws Exception {
		log.info("Processing Incoming File... " + incomingFlatFile.getName());
		feedParser = new FeedParser(new FileInputStream(incomingFlatFile));
		List<ProducerTrainingRecord> records = feedParser.getTrainingRecords();
		moveToProcessedDir();
		int totalRecords = records.size(), index = 0;
		for (ProducerTrainingRecord producerTrainingRecord : records) {
			try {
				index++;
				processedRequestFile = null;
				processedResponseFile = null;
				fileName = FileUtil.getName(processedFlatFile.getName())+ "_"+index + ".xml";
				Document doc = getMarshalledDocument(producerTrainingRecord);
				String message = index+ "/" + totalRecords + " records";
				log.info("Invoking Product Training XMLG Service for  " + message);
				Object results = invokeProductTrainingRuntime(doc);
				handleResults(doc, results);
			} catch (Exception e) {
				e.printStackTrace();
			}

		}
	}
	
	private void handleResults(Document doc, Object response) throws Exception {
		boolean success = false;
		// To Check results received
		if (response == null) {
			createRequestResponse(doc, null, false);
			log.info(NO_RESULTS);
		} else {
			Element resultDocument = (Element) response;
			Node node = resultDocument.getElementsByTagName(AcordElements.RESULT_CODE).item(0);
			success = Integer.parseInt(node.getAttributes().item(0).getNodeValue()) == 1;
			createRequestResponse(doc, resultDocument.getOwnerDocument(), success);
		}
		log.info("Successful Response Indicator :"  + success);
	}

	/**
	 * Marshal using JAXB to a output stream
	 * build DOM document from the output stream
	 * @throws JAXBException 
	 * @throws ParserConfigurationException 
	 */
	private Document getMarshalledDocument(ProducerTrainingRecord producerTrainingRecord) throws JAXBException, ParserConfigurationException {
		JAXBContext jaxbContext;
		DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
		dbf.setNamespaceAware(true);
		jaxbContext = JAXBContext.newInstance(new Class[] { ProducerTrainingRecord.class });
		Marshaller jaxbMarshaller = jaxbContext.createMarshaller();
		jaxbMarshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
		Document doc = dbf.newDocumentBuilder().newDocument();
		jaxbMarshaller.marshal(producerTrainingRecord, doc);
		return doc;
	}
	
	/**
	 * Creates axis call and sends request to XMLG runtime
	 * invokes ProductTraining web service
	 * @param inputDoc
	 * @return
	 * @throws RemoteException
	 * @throws ServiceException
	 * @throws MalformedURLException 
	 * @throws SOAPException 
	 */
	private Object invokeProductTrainingRuntime(Document inputDoc) throws RemoteException, WebServiceException, MalformedURLException, SOAPException {	
		
		String endpointUrl =configBean.getLocation().trim();
		String serviceName = "LifeWebServiceService";
		String portName = "LifeWebServicePort";
		String WSDLFile = endpointUrl+"?wsdl";
		URL wsdlURL = new URL(WSDLFile);
		String namepace = "urn:ProductTrainingService";
		
		QName service = new QName(namepace,	 serviceName);
		QName port = new QName(namepace, portName	);
				
		/** Create a service and add at least one port to it. **/ 
		Service xgService = Service.create(wsdlURL,service);
		/** Create a Dispatch instance from a service.**/ 
		Dispatch<DOMSource> dispatch = xgService.createDispatch(port, DOMSource.class, Service.Mode.MESSAGE);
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
        requestContext.put(BindingProvider.USERNAME_PROPERTY, configBean.getUsername());
        requestContext.put(BindingProvider.PASSWORD_PROPERTY, configBean.getPassword());
        Map<String, List<String>> headers = new HashMap<String, List<String>>();
        requestContext.put(MessageContext.HTTP_REQUEST_HEADERS, headers);
     // Add applicable headers.
		String nsPrefix = "xg";
		String nsUrl = WSClientVariables.NAME_SPACE;
		if (configBean.getDebugLevel() > 0)
			CxfUtil.addSoapHeader(request, nsPrefix, nsUrl, "debuglevel", String.valueOf(configBean.getDebugLevel().intValue()));
		if (configBean.getMroindicator() != null)
			CxfUtil.addSoapHeader(request, nsPrefix, nsUrl, "mroindicator",configBean.getMroindicator());
		if (configBean.getMrocontrolregion() != null)
			CxfUtil.addSoapHeader(request, nsPrefix, nsUrl, "mrocontrolregion",configBean.getMrocontrolregion());	
		if (configBean.getFilecodes() != null)
			CxfUtil.addSoapHeader(request, nsPrefix, nsUrl, "filecodes",configBean.getFilecodes());
		if (configBean.getSystem() != null)
			CxfUtil.addSoapHeader(request, nsPrefix, nsUrl, "system",configBean.getSystem());
		
		// Construct the message payload.
		body.addDocument(inputDoc);
		request.saveChanges();
		/** Log SoapMessage **/
		try {
			request.writeTo(System.out);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		/** Invoke the service endpoint. **/
		
		DOMSource reqSource = (DOMSource) CxfUtil.toSource(request);
		DOMSource resSource = dispatch.invoke(reqSource);
		/** Process the response. **/
		Document resPayloadDoc =CxfUtil.getSoapPayloadAsDocument(resSource);
		Element resultDocument = resPayloadDoc.getDocumentElement();
		
		return resultDocument;
	
	}
	
	private void createRequestResponse(Document reqDoc, Document respDoc, boolean success) throws Exception {
		log.info("Checking existance of old Request/Response files with same name "+fileName);
		String successRequest = configBean.getSuccessRequestsDir()	+ fileName;
		String failedRequest = configBean.getFailedRequestsDir()+ fileName;
		String successResponse = configBean.getSuccessResponsesDir()+ fileName;
		String failedResponse = configBean.getFailedResponsesDir()+ fileName;
		checkFileExistenceAndDelete(new File(successRequest));
		checkFileExistenceAndDelete(new File(failedRequest));
		checkFileExistenceAndDelete(new File(successResponse));
		checkFileExistenceAndDelete(new File(failedResponse));
		
		log.info("Creating Request/Response xmls:");
		String reqFile = success ? successRequest : failedRequest;
		String respFile = success ? successResponse : failedResponse;
		processedRequestFile = new File(reqFile);
		processedResponseFile = new File(respFile);
		writeOutputFile(reqDoc, respDoc);
	}

	
	
	/**
	 * Writes requests and responses.
	 * @param respDoc 
	 * @param fileName
	 * @param requestDoc
	 * @param responseDoc
	 * @param success
	 * @throws Exception
	 */
	private void writeOutputFile(Document reqDoc, Document respDoc)
			throws Exception {
		BufferedOutputStream bOut = null;
		try {
			ProductTrainingConfigBean.createDirs(processedRequestFile.getParent());
			bOut = new BufferedOutputStream(new FileOutputStream(processedRequestFile));
			DOMTreeModel.printDocument(reqDoc, bOut);
			log.info("Request created successfully");
			bOut.flush();
			if(respDoc != null){
				ProductTrainingConfigBean.createDirs(processedResponseFile.getParent());
				bOut = new BufferedOutputStream(new FileOutputStream(processedResponseFile));
				DOMTreeModel.printDocument(respDoc, bOut);
				log.info("Response created successfully");
				bOut.flush();
			}else{
				FileUtil.writeFile(processedResponseFile, NO_RESULTS, false);
			}
		}catch(Exception e){
			log.error(e);
			throw e;
		}finally {
			try {
				FileUtil.safeClose(bOut);
			} catch (IOException e) {
				throw e;
			}
		}
	}	
	
	private void moveToProcessedDir() {
		log.info(" Moving " + incomingFlatFile.getName()+ " to Processed Directory");
		ProductTrainingConfigBean.createDirs(configBean.getProcessedWorkDir());
		processedFlatFile = new File(configBean.getProcessedWorkDir()+ incomingFlatFile.getName());
		checkFileExistenceAndDelete(processedFlatFile);
		if(incomingFlatFile.renameTo(processedFlatFile)){
			log.info(" Moved to Processed Directory");
		}else{
			log.info("Unable to move file to Processed Directory");
		}
	}
	
	private void checkFileExistenceAndDelete(File fileToBeDeleted) {
		if(fileToBeDeleted.exists()){
			log.info("File already present. Deleting File "+ fileToBeDeleted.getAbsolutePath());
			if(fileToBeDeleted.delete())
				log.info("File already present. Deleted File");
			else{
				log.info("Unable to Delete File");
			}
		}
	}	
			
	/**
	 * @return the configBean
	 */
	public ProductTrainingConfigBean getConfigBean() {
		return configBean;
	}

	/**
	 * @param configBean the configBean to set
	 */
	public void setConfigBean(ProductTrainingConfigBean configBean) {
		this.configBean = configBean;
	}
	
}
