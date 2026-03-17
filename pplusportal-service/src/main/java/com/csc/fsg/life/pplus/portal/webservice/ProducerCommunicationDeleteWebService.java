package com.csc.fsg.life.pplus.portal.webservice;

import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import com.csc.fsg.life.dao.dataaccessor.DAOUtils;

public class ProducerCommunicationDeleteWebService extends WebServiceCaller {

	
		
	// method of replacing specific input values for this web service

	private String dialNumber;
	private String addrLine;
	private String producerId;
	private String companyCode;
	private String phoneTypeCode;
	private String emailTypeCode;
	

	// method of replacing specific input values for this web service
	public Element replaceInputValues(Element inputFile) {


	/*NodeList nodeList = inputFile.getElementsByTagName("PartyTypeCode");
	Element resElement = (Element) nodeList.item(0);
	resElement.setAttribute("tc", "01"); //
*/
	NodeList nodeList = inputFile.getElementsByTagName("DialNumber");
	Element resElement = (Element) nodeList.item(0);
	resElement.getFirstChild().setNodeValue(dialNumber.toString()); //

	nodeList = inputFile.getElementsByTagName("AddrLine");
	resElement = (Element) nodeList.item(0);
	resElement.getFirstChild().setNodeValue(addrLine.toString()); //

	nodeList = inputFile.getElementsByTagName("CompanyProducerID");
	resElement = (Element) nodeList.item(0);
	resElement.getFirstChild().setNodeValue(DAOUtils.getJustifiedString(producerId.toUpperCase(),10));  //

	nodeList = inputFile.getElementsByTagName("CarrierCode");
	resElement = (Element) nodeList.item(0);
	resElement.getFirstChild().setNodeValue(companyCode.toString().toUpperCase()); //
	
	nodeList = inputFile.getElementsByTagName("PhoneTypeCode");
	resElement = (Element) nodeList.item(0);
	resElement.setAttribute("tc", phoneTypeCode.toString()); //
	
	nodeList = inputFile.getElementsByTagName("EMailType");
	resElement = (Element) nodeList.item(0);
	resElement.setAttribute("tc", emailTypeCode.toString());
	
	return inputFile;
	
	}


	public String getDialNumber() {
	return dialNumber;
	}

	public void setDialNumber(String value) {
	this.dialNumber = value;
	}
	
	public String getAddrLine() {
	return addrLine;
	}

	public void setAddrLine(String value) {
	this.addrLine = value;
	}
	
	public String getProducerId() {
	return producerId;
	}

	public void setProducerId(String value) {
	this.producerId = value;
	}
	
	public String getCompanyCode() {
	return companyCode;
	}

	public void setCompanyCode(String value) {
	this.companyCode = value;
	}

	public String getEmailTypeCode() {
		return emailTypeCode;
		}

		public void setEmailTypeCode(String value) {
		this.emailTypeCode = value;
		}
		
		public String getPhoneTypeCode() {
			return phoneTypeCode;
			}

			public void setPhoneTypeCode(String value) {
			this.phoneTypeCode = value;
			}


	

}

