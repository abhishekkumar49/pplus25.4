package com.csc.fsg.life.webservices.client;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* Modifications: ENH1249 */

public class REGEDWSClient extends WSClient {
	
	private static final String OUTPUT_FILE_PREFIX 		= "CTXFILTRAN_";
	private static final String OUTPUT_FILE_EXTN 		= ".xml";

	private static final String APPT_EXTRACT_WS 		= "AppointmentExtract";
	private static final String APPT_ACCEPT_REJECT_WS 	= "AppointmentUpdate";
	private static final String APPT_PASS_FAIL_WS 		= "AppointmentPassFailUpdate";

	@Override
	public String getOutputFileName() {
		
		if (wsVariables.getExtractWS() != null && wsVariables.getExtractWS().equals(APPT_EXTRACT_WS)) {
			StringBuilder fileName = new StringBuilder();
			SimpleDateFormat sdfDate = new SimpleDateFormat("MMddyyyyHHmmss");
			Date now = new Date();
			String fileNameSuffix = sdfDate.format(now);
			fileName.append(OUTPUT_FILE_PREFIX).append(fileNameSuffix).append(OUTPUT_FILE_EXTN);
			return fileName.toString();
		} else
			return null;
		
	}

	public static void main(String[] args) {
		
		REGEDWSClient client = new REGEDWSClient();
		
		try {
			client.wsVariables = new WSClientVariables(args);
			client.setInputDirPath();
			if (!ping(client.wsVariables.getHostEP(), 5000)){
				String serverUrl =  getServerUrl(client.wsVariables.getHostEP());
				throw new Exception("Connection Refused...Check the Server URL ("+serverUrl+")");
			}
			
			// Call Appointment Extract Web Service
			if (client.wsVariables.getExtractWS() != null && client.wsVariables.getExtractWS().equals(APPT_EXTRACT_WS)) {
				System.out.println("Calling Extract Generation Web service ======================== " + client.wsVariables.getHostEP() + client.wsVariables.getExtractWS());
				client.processExtract();
				System.out.println("Succesfully generate Extract in the file ======================== " + client.getOutputFileName());
				System.out.println("Successfully completed the RegEd Extract web service calls==================");
			} 
			// Call Appointment Accept/Reject Web Service	
			else if (client.wsVariables.getUpdateWS() != null && client.wsVariables.getUpdateWS().equals(APPT_ACCEPT_REJECT_WS)) {
				System.out.println("Calling Accept/Reject Web service ======================== " + client.wsVariables.getHostEP() + client.wsVariables.getUpdateWS());
				client.processUpdate();
				System.out.println("Successfully completed the RegEd web service update call==================");
			}
			// Call Appointment Pass/Fail Web Service
			else if (client.wsVariables.getUpdateWS() != null && client.wsVariables.getUpdateWS().equals(APPT_PASS_FAIL_WS)) {
				System.out.println("Formatting Input request file======================================");
				client.preProcessInputFileFormat();
				System.out.println("Successfully formatted Input request file======================================");

				System.out.println("Calling Pass/Fail Update Web service ======================== " + client.wsVariables.getHostEP() + client.wsVariables.getUpdateWS());
				client.processUpdate();
				System.out.println("Successfully completed the RegEd Pass/Fail web service call==================");
			} else {
				System.out.println("No Appointment Web Service to process");
			}
			
		} catch (Exception e) {
			System.out.println("Error Occurred while processing: " + e.getMessage());
		}

	}
	
	/**
	 * This method will format the input file in desired format and will replace
	 * the first occurrence of <STATUS_DESCRITION/> with last occurrence of
	 * <STATUS_DESCRITION/> . Right now we get the input XML request file as
	 * <FILES> <FILE_PROCESSED> <ORDERS> <PRODUCER/> <CLINETORDERNUM/>
	 * <CT_ORDER_NUM/> <STATUS_DESCRITION/> <STATUS_CODE/> <STATUS_DESCRITION/>
	 * </ORDERS> </FILE_PROCESSED> </FILES> After format file input XML request
	 * format will be <FILES> <FILE_PROCESSED> <ORDERS> <PRODUCER/>
	 * <CLINETORDERNUM/> <CT_ORDER_NUM/> <STATUS_DESCRITION/> <STATUS_CODE/>
	 * </ORDERS> </FILE_PROCESSED> </FILES>
	 */
	private void preProcessInputFileFormat() throws Exception {

		DocumentBuilderFactory docFactory = DocumentBuilderFactory.newInstance();
		DocumentBuilder docBuilder = docFactory.newDocumentBuilder();
		Document doc = docBuilder.parse(wsVariables.getInputDir());

		// Get node list
		List<String> nodeList = new ArrayList<String>();
		removeDuplicateElement(doc.getDocumentElement(), nodeList);

		// Print the new formatted document out
		DOMSource domSource = new DOMSource(doc);
		StreamResult result = new StreamResult(new File(wsVariables.getInputDir()));
		TransformerFactory tf = TransformerFactory.newInstance();
		Transformer transformer = tf.newTransformer();
		transformer.transform(domSource, result);

	}

	/**
	 * @param node
	 * @param nodeList
	 */
	private void removeDuplicateElement(Node node, List<String> nodeList) {

		if (node.getChildNodes().getLength() == 1
				|| node.getChildNodes().getLength() == 0) {

			if (nodeList.contains(node.getNodeName())) {

				String textContent = node.getTextContent();
				String nodeName = node.getNodeName();

				NodeList list = node.getParentNode().getChildNodes();

				for (int i = 0; i < list.getLength(); i++) {
					if (list.item(i).getNodeName().equals(nodeName))
						list.item(i).setTextContent(textContent);
				}
				node.getParentNode().removeChild(node);

			} else {
				nodeList.add(node.getNodeName());
			}
		} else {
			nodeList.clear();
		}

		NodeList childNodeList = node.getChildNodes();
		for (int i = 0; i < childNodeList.getLength(); i++) {
			Node currentNode = childNodeList.item(i);
			if (currentNode.getNodeType() == Node.ELEMENT_NODE) {
				removeDuplicateElement(currentNode, nodeList);
			}
		}
	}

}
