package com.csc.fsg.life.cleanup.usecase;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.Writer;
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
import org.w3c.dom.Document;
import org.xml.sax.EntityResolver;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

/* Modifications: T0197 */

class UseCaseIOHelper {
	Document parseUseCase(UseCaseInfo useCaseInfo)
			throws IOException, ParserConfigurationException, SAXException {
		File file = new File(useCaseInfo.getUseCaseName());
		Document document = null;

		if (file.exists() && file.isFile()) {
			DocumentBuilder docBuilder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
			docBuilder.setEntityResolver(new EntityResolver() {
				   public InputSource resolveEntity(String publicId, String systemId)
				   {
				      return new InputSource(new ByteArrayInputStream(new byte[0]));
				   }
			});

			document = docBuilder.parse(file);
		}
		
		return document;
	}

	
	void writeUseCase(Document document, Writer writer)
			throws TransformerException, TransformerFactoryConfigurationError {
		document.normalizeDocument();
		Source source = new DOMSource(document);
		Result result = new StreamResult(writer);

		Transformer xformer = TransformerFactory.newInstance().newTransformer();
		xformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "4");
		xformer.setOutputProperty(OutputKeys.INDENT, "yes");
		xformer.setOutputProperty(OutputKeys.STANDALONE, "no");
		xformer.setOutputProperty(OutputKeys.DOCTYPE_SYSTEM, "../../pplus-biz-spec/usecase.dtd");
		xformer.transform(source, result);
	}
}
