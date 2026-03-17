package com.csc.fsg.life.security.export;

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
import java.util.List;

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
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

/* Modifications: ENH1220P */

/**
 * The following switches must be set in order to provide the required amount of
 * space:<br>
 * -Xmx1024m -XX:MaxPermSize=512m
 * <p>
 * All service projects within PPLUS must be compiled, and the folders listed
 * below must be included in classpath, in order to provide compiled classes,
 * from which security information can be obtained through Java reflection. The
 * folders must contain compiled service interfaces annotated with metadata,
 * which includes security attributes.
 * <ul>
 * <li>/pplus-service/target</li>
 * </ul>
 */
public class ServiceSecurityExporter
{
	static private final String STARTER_XML_LOCATION = "com/csc/fsg/life/security/export/ServiceSecurityDataStarter.xml";

	public static void main(String[] args)
	{
		if (args.length < 1) {
			System.out.println("Output file location must be provided as an argument");
		}
		else {
			String outputLocation = args[0];
			System.out.println("Export of Service security data has started");

			try {
				ServiceSecurityExporter exporter = new ServiceSecurityExporter();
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
		ServicePermissionsAnalyzer serviceAnalyzer = new ServicePermissionsAnalyzer();
		List<ServicePermissionsData> permissionsDataList = serviceAnalyzer.buildServicePermissionData();

		Document document = getStarterDocument();
		buildDocument(document, permissionsDataList);

		String outputFileName = buildOutputFileName(outputLocation);
		FileOutputStream outputStream = new FileOutputStream(outputFileName);
		OutputStreamWriter writer = new OutputStreamWriter(outputStream, "UTF-8");
		writeXmlFile(document, writer);
	}

	private Document getStarterDocument()
		throws ParserConfigurationException, SAXException, IOException
	{
		InputStream starterXmlStream = Thread.currentThread().getContextClassLoader().getResourceAsStream(STARTER_XML_LOCATION);
		BufferedReader starterXmlReader = new BufferedReader(new InputStreamReader(starterXmlStream));
		DocumentBuilder docBuilder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
		Document document = docBuilder.parse(new InputSource(starterXmlReader));
		return document;
	}

	private void buildDocument(Document document, List<ServicePermissionsData> permissionsDataList)
	{
		Node root = document.getElementsByTagName("service-security").item(0);

		for (ServicePermissionsData permissionsData : permissionsDataList) {
			Node serviceElement = document.createElement("service");
			root.appendChild(serviceElement);
			NamedNodeMap serviceAttributes = serviceElement.getAttributes();

			Attr serviceClass = document.createAttribute("class");
			serviceClass.setValue(permissionsData.getServiceClassName());
			serviceAttributes.setNamedItem(serviceClass);

			Attr functionalId = document.createAttribute("functionalId");
			functionalId.setValue(permissionsData.getFunctionalId());
			serviceAttributes.setNamedItem(functionalId);

			for (ServiceMethodPermission methodPermission : permissionsData.getMethodPermissions()) {
				Node methodElement = document.createElement("method");
				serviceElement.appendChild(methodElement);
				NamedNodeMap methodAttributes = methodElement.getAttributes();

				Attr signature = document.createAttribute("signature");
				signature.setValue(methodPermission.getMethodSignature());
				methodAttributes.setNamedItem(signature);

				Attr eventType = document.createAttribute("eventType");
				eventType.setValue(methodPermission.getEventType());
				methodAttributes.setNamedItem(eventType);
			}
		}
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
		buf.append("ServiceSecurityExtract-");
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
