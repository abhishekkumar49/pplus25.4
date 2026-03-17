package com.csc.fsg.life.pplus.portal.webservice;

import org.w3c.dom.Element;
import org.w3c.dom.NodeList;


public class ProducerListWebService extends WebServiceCaller {


	private String companyCode = "";
	private String taxId = "";
		
	// method of replacing specific input values for this web service
	public Element replaceInputValues(Element inputFile) {
		
		NodeList nodeList = inputFile.getElementsByTagName("CarrierCode");
		Element resElement = (Element) nodeList.item(0);
		resElement.getFirstChild().setNodeValue(companyCode.toUpperCase()); // set company code

		nodeList = inputFile.getElementsByTagName("GovtID");
		resElement = (Element) nodeList.item(0);
		resElement.getFirstChild().setNodeValue(taxId.toUpperCase()); // set tax Id
		
		
		return inputFile;
	}
	

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public String getTaxId() {
		return taxId;
	}

	public void setTaxId(String taxId) {
		this.taxId = taxId;
	}



}