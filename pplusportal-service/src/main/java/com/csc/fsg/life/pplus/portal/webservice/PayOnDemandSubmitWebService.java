package com.csc.fsg.life.pplus.portal.webservice;

import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import com.csc.fsg.life.dao.dataaccessor.DAOUtils;

/* Modifications: ENH1243 */

public class PayOnDemandSubmitWebService extends WebServiceCaller {

	private String producerId;
	private String companyCode;
	private String timeStamp;
	private Double netPodAvail;

	// method of replacing specific input values for this web service
	public Element replaceInputValues(Element inputFile) {

		NodeList nodeList = inputFile.getElementsByTagName("CommissionStatement");
		Element resElement = (Element) nodeList.item(0);
		resElement.setAttribute("AgentPartyID", DAOUtils.getJustifiedString(producerId.toUpperCase(),10)); // set agent Id

		nodeList = inputFile.getElementsByTagName("CarrierCode");
		resElement = (Element) nodeList.item(0);
		resElement.getFirstChild().setNodeValue(companyCode.toString().toUpperCase()); //
		
		nodeList = inputFile.getElementsByTagName("CreationTime");
		resElement = (Element) nodeList.item(0);
		resElement.getFirstChild().setNodeValue(timeStamp); //
		
		nodeList = inputFile.getElementsByTagName("RemittanceAmt");
		resElement = (Element) nodeList.item(0);
		resElement.getFirstChild().setNodeValue(netPodAvail.toString()); //
		
		return inputFile;
	}

	/**
	 * @return the producerId
	 */
	public String getProducerId() {
		return producerId;
	}

	/**
	 * @param producerId the producerId to set
	 */
	public void setProducerId(String producerId) {
		this.producerId = producerId;
	}

	/**
	 * @return the companyCode
	 */
	public String getCompanyCode() {
		return companyCode;
	}

	/**
	 * @param companyCode the companyCode to set
	 */
	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	/**
	 * @return the timeStamp
	 */
	public String getTimeStamp() {
		return timeStamp;
	}

	/**
	 * @param timeStamp the timeStamp to set
	 */
	public void setTimeStamp(String timeStamp) {
		this.timeStamp = timeStamp;
	}

	/**
	 * @return the netPodAvail
	 */
	public Double getNetPodAvail() {
		return netPodAvail;
	}

	/**
	 * @param netPodAvail the netPodAvail to set
	 */
	public void setNetPodAvail(Double netPodAvail) {
		this.netPodAvail = netPodAvail;
	}
}
