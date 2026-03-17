package com.csc.fsg.life.pplus.portal.webservice;

import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.portal.webservice.WebServiceCaller;

public class ProducerAddressesWebService extends WebServiceCaller {

	private String companyCode = "";
	private String agentId = "";
		
	// method of replacing specific input values for this web service
	public Element replaceInputValues(Element inputFile) {
		
		NodeList nodeList = inputFile.getElementsByTagName("PartyTypeCode");
		Element resElement = (Element) nodeList.item(0);
		resElement.setAttribute("tc", "01"); //
		
		nodeList = inputFile.getElementsByTagName("CompanyProducerID");
		resElement = (Element) nodeList.item(0);
		resElement.getFirstChild().setNodeValue(DAOUtils.getJustifiedString(agentId.toUpperCase(),10)); // set agent id
		
		
		nodeList = inputFile.getElementsByTagName("CarrierCode");
		resElement = (Element) nodeList.item(0);
		resElement.getFirstChild().setNodeValue(companyCode.toUpperCase()); // set company code
		
		return inputFile;
	}
	

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public String getAgentId() {
		return agentId;
	}

	public void setAgentId(String agentId) {
		this.agentId = agentId;
	}

}

