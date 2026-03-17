package com.csc.fsg.life.cleanup.usecase;

import java.util.HashSet;
import java.util.Set;

import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathExpressionException;
import javax.xml.xpath.XPathFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* Modifications: T0197 */

public class UseCase {
	Document removeTag(Document document, String tag, UseCaseInfo useCaseInfo) 
			throws NullPointerException {
		if (document == null)
			throw new NullPointerException();
		
		NodeList nodes = document.getElementsByTagName(tag);
		Set<Element> targetElements = new HashSet<Element>();
		
		useCaseInfo.setProcessed(true);
		useCaseInfo.setTagProcessedCount(nodes.getLength());
		
		for (int i = 0; i < nodes.getLength(); i++) {
			Element e = (Element) nodes.item(i);
			targetElements.add(e);
		}

		for (Element e : targetElements) {
			Node prev = e.getPreviousSibling();
			if (prev != null && 
			    prev.getNodeType() == Node.TEXT_NODE &&
			    prev.getNodeValue().trim().length() == 0) {
			    e.getParentNode().removeChild(prev);
			}
			e.getParentNode().removeChild(e);
		}
		
		return document;
	}
	
	Document removeNewLineFromUseCase(Document document)
			throws XPathExpressionException, NullPointerException {
		if (document == null)
			throw new NullPointerException();
		
		XPath xp = XPathFactory.newInstance().newXPath();
		NodeList nodes = (NodeList) xp.evaluate(
				"//text()[normalize-space(.)='']", document,
				XPathConstants.NODESET);

		for (int i = 0; i < nodes.getLength(); ++i) {
			Node node = nodes.item(i);
			node.getParentNode().removeChild(node);
		}
		
		return document;
	}
}
