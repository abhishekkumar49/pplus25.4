package com.csc.fsg.life.cd.security.export;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Result;
import javax.xml.transform.Source;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.TransformerFactoryConfigurationError;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.w3c.dom.Attr;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

/* Modifications: ENH1220P */

public class BusinessRuleSecurityExporter
{
	static private final String STARTER_XML_LOCATION = "com/csc/fsg/life/cd/security/export/BusinessRuleSecurityDataStarter.xml";

	static private final String ARCH_INPUT_STRUCTURE = "treeStructure/pplusArchTables.xml";
	static private final String[] OTHER_INPUT_STRUCTURES = new String[] {  };

	public static void main(String[] args)
	{
		if (args.length < 1) {
			System.out.println("Output file location must be provided as an argument");
		}
		else {
			String outputLocation = args[0];
			System.out.println("Export of Service security data has started");

			try {
				BusinessRuleSecurityExporter exporter = new BusinessRuleSecurityExporter();
				exporter.export(outputLocation);
				System.out.println("Export has successfully completed; security data has been written to " + outputLocation);
			}
			catch (ClassNotFoundException | IOException | ParserConfigurationException | SAXException | TransformerFactoryConfigurationError | TransformerException e) {
				e.printStackTrace();
			}
		}

		System.exit(0);
	}

	private void export(String outputLocation)
		throws ClassNotFoundException, IOException, ParserConfigurationException, SAXException, TransformerFactoryConfigurationError, TransformerException
	{
		Map<String, String> businessRuleMap = new TreeMap<>();

		buildArchStructureTables(businessRuleMap);
		buildOtherStructureTables(businessRuleMap);

		Document outputDoc = parseXmlFile(STARTER_XML_LOCATION);
		Node outputDocRoot = outputDoc.getElementsByTagName("business-rule-security").item(0);

		Set<String> tableSet = businessRuleMap.keySet();
		Iterator<String> tableSetIterator = tableSet.iterator();
		while (tableSetIterator.hasNext()) {
			String businessRule = tableSetIterator.next();
			String product = businessRuleMap.get(businessRule);
			Element businessRuleElement = outputDoc.createElement("business-rule");
			outputDocRoot.appendChild(businessRuleElement);
			NamedNodeMap attributes = businessRuleElement.getAttributes();

			Attr idAttribute = outputDoc.createAttribute("id");
			idAttribute.setValue(businessRule);
			attributes.setNamedItem(idAttribute);
			
			Attr productAttribute = outputDoc.createAttribute("product");
			productAttribute.setValue(product);
			attributes.setNamedItem(productAttribute);
		}

		String outputFileName = buildOutputFileName(outputLocation);
		FileOutputStream outputStream = new FileOutputStream(outputFileName);
		OutputStreamWriter writer = new OutputStreamWriter(outputStream, "UTF-8");
		writeXmlFile(outputDoc, writer);
	}

	private void buildArchStructureTables(Map<String, String> businessRuleSet)
		throws ParserConfigurationException, SAXException, IOException
	{
		Document archDoc = parseXmlFile(ARCH_INPUT_STRUCTURE);
		NodeList archDocNodeList = archDoc.getElementsByTagName("NODE");
		for (int i = 0, n = archDocNodeList.getLength(); i < n; i++) {
			Element archElement = (Element) archDocNodeList.item(i);
			String type = archElement.getAttribute("TYPE");
			if (!"F".equals(type)) {
				String id = archElement.getAttribute("ID");
				businessRuleSet.put(id, "N");
			}
		}
	}

	private void buildOtherStructureTables(Map<String, String> businessRuleSet)
		throws ParserConfigurationException, SAXException, IOException
	{
		for (String otherStructure : OTHER_INPUT_STRUCTURES) {
			String product = getProduct(otherStructure);
			Document archDoc = parseXmlFile(otherStructure);
			NodeList archDocNodeList = archDoc.getElementsByTagName("NODE");
			for (int i = 0, n = archDocNodeList.getLength(); i < n; i++) {
				Element archElement = (Element) archDocNodeList.item(i);
				String id = archElement.getAttribute("tableId");
				String currentProduct = businessRuleSet.get(id);
				if (currentProduct == null)
					businessRuleSet.put(id, product);
				else if (!currentProduct.equalsIgnoreCase(product)) {
					//make table architecture (N)
					businessRuleSet.remove(id);
					businessRuleSet.put(id, "N");
				}
			}
		}
	}
	
	private String getProduct(String importFileName) 
	{
		String uppercaseImportFileName = importFileName.toUpperCase();
		if (uppercaseImportFileName.contains("ANNUITY")) {
			if (uppercaseImportFileName.contains("PAYOUT"))
				return "5";
			else 
				return "A";
		}
		else if (uppercaseImportFileName.contains("TRAD"))
			return "T";
		else if (uppercaseImportFileName.contains("UL"))
			return "U";
		
		return "N";
	}

	private Document parseXmlFile(String fileLocation)
		throws ParserConfigurationException, SAXException, IOException
	{
		InputStream xmlStream = Thread.currentThread().getContextClassLoader().getResourceAsStream(fileLocation);
		BufferedReader xmlReader = new BufferedReader(new InputStreamReader(xmlStream));
		DocumentBuilder docBuilder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
		Document document = docBuilder.parse(new InputSource(xmlReader));
		return document;
	}

	private String buildOutputFileName(String outputLocation)
	{
		File dir = new File(outputLocation);
		if (!dir.exists())
			dir.mkdirs();

		DateFormat df = new SimpleDateFormat("yyyyMMdd-HHmmss-SSS");
		String timestamp = df.format(new Date());

		StringBuilder buf = new StringBuilder(outputLocation);
		buf.append(File.separator);
		buf.append("BusinessRuleSecurityExtract-");
		buf.append(timestamp);
		buf.append(".xml");
		return buf.toString();
	}

	private void writeXmlFile(Document document, Writer writer)
		throws TransformerException, TransformerFactoryConfigurationError
	{
		Source source = new DOMSource(document);
		Result result = new StreamResult(writer);

		Transformer xformer = TransformerFactory.newInstance().newTransformer();
		xformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "4");
		xformer.setOutputProperty(OutputKeys.INDENT, "yes");
		xformer.transform(source, result);
	}
}
