package com.csc.fsg.life.pplus.portal.webservice;

import java.text.ParseException;
import java.util.Date;

import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;


public class PendingPayWebService extends WebServiceCaller {

	private String companyCode = "";
	private String histAgentId = "";
	private String historyPolicyNumber = "";
	private String agentType = "";
	private String dateBasedOn="";
	private String holdInd="";
	private Date startDate;
	private Date endDate;
		
	// method of replacing specific input values for this web service
	public Element replaceInputValues(Element inputFile) {
		
		NodeList nodeList = inputFile.getElementsByTagName("CarrierCode");
		Element resElement = (Element) nodeList.item(0);
		resElement.getFirstChild().setNodeValue(companyCode.toUpperCase()); // set company code
		
		nodeList = inputFile.getElementsByTagName("FinancialStatement");
		resElement = (Element) nodeList.item(0);
		resElement.setAttribute("CarrierPartyID", DAOUtils.getJustifiedString(histAgentId.toUpperCase(),10)); // set agent Id
		
		nodeList = inputFile.getElementsByTagName("StatementRefID");
	    resElement = (Element) nodeList.item(0);
		resElement.getFirstChild().setNodeValue(agentType.toUpperCase()); // set agent type
		
		nodeList = inputFile.getElementsByTagName("StartDateBasedOn");
		resElement = (Element) nodeList.item(0);
		resElement.setAttribute("tc", dateBasedOn != null? dateBasedOn.toUpperCase() : ""); // set start date based on
		
		nodeList = inputFile.getElementsByTagName("StatementMode");
	    resElement = (Element) nodeList.item(0);
		resElement.getFirstChild().setNodeValue(holdInd.toUpperCase()); // set hold indicator
		
		nodeList = inputFile.getElementsByTagName("StartDate");
		resElement = (Element) nodeList.item(0);
		if(startDate == null)
			try {
				setStartDate(DateHelper.parseDate9s("19000101", "yyyyMMdd"));
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		resElement.getFirstChild().setNodeValue(DateHelper.toFormattedNumericString( startDate)); // set start date 
		
		nodeList = inputFile.getElementsByTagName("EndDate");
		resElement = (Element) nodeList.item(0);
		if(endDate == null)
			try {
				setEndDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
			} catch (ParseException e) {
				e.printStackTrace();
			}
		resElement.getFirstChild().setNodeValue(DateHelper.toFormattedNumericString( endDate)); // set end date 
		
	
			
		nodeList = inputFile.getElementsByTagName("Description");
	    resElement = (Element) nodeList.item(0);
		resElement.getFirstChild().setNodeValue(historyPolicyNumber.toUpperCase()); // set Policy Num
		
		
		return inputFile;
	}
	

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}
	
	public String getAgentType() {
		return agentType;
	}

	public void setAgentType(String agentType) {
		this.agentType = agentType;
	}
	
	public String getDateBasedOn() {
		return dateBasedOn;
	}

	public void setDateBasedOn(String dateBasedOn) {
		this.dateBasedOn = dateBasedOn;
	}

	public String getPayHoldIndicator() {
		return holdInd;
	}

	public void setPayHoldIndicator(String holdInd) {
		this.holdInd = holdInd;
	}
	
	public String getHistAgentId() {
		return histAgentId;
	}

	public void setHistAgentId(String histAgentId) {
		this.histAgentId = histAgentId;
	}
	
	public String getHistoryPolicyNumber() {
		return histAgentId;
	}

	public void setHistoryPolicyNumber(String historyPolicyNumber) {
		this.historyPolicyNumber = historyPolicyNumber;
	}
	
	public Date getStartDate() {
		return startDate;
	}

	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}

	public Date getEndDate() {
		return endDate;
	}

	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}

}
