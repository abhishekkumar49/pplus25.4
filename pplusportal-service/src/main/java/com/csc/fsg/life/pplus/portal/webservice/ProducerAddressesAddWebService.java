package com.csc.fsg.life.pplus.portal.webservice;

import java.sql.Date;
import java.sql.Timestamp;

import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import com.csc.fsg.life.dao.dataaccessor.DAOUtils;

public class ProducerAddressesAddWebService  extends WebServiceCaller {

	private String companyCode;
	private String addressId;
	private Long recordType;
	private Long addressType;
	private String addressLine1;
	private String addressLine2;
	private String addressLine3;
	private String addressLine4;
	private String city;
	private String state;
	private String zipPostalCode;
	private String countryCode;
	private String physicalRefer; 
	private Date effectiveDate;
	private String lastChgOperator;
	private Date lastChgDate;
	private String referCompCode;
	private String referAddressId;
	private Long referRecordType;
	private Long referAddressType;
	private String timeStamp;

	// method of replacing specific input values for this web service
	public Element replaceInputValues(Element inputFile) {
		
		
		NodeList nodeList = inputFile.getElementsByTagName("PartyTypeCode");
		Element resElement = (Element) nodeList.item(0);
		resElement.setAttribute("tc", "01"); //
		
		nodeList = inputFile.getElementsByTagName("AddressTypeCode");
		resElement = (Element) nodeList.item(0);
		if(addressType.toString().length()==1)
			resElement.setAttribute("tc", "0"+addressType.toString()); //
		else 
			resElement.setAttribute("tc", addressType.toString()); //
		
		nodeList = inputFile.getElementsByTagName("AddressStateTC");
		resElement = (Element) nodeList.item(0);
		resElement.setAttribute("tc", state); //
		
		nodeList = inputFile.getElementsByTagName("AddressCountryTC");
		resElement = (Element) nodeList.item(0);
		resElement.setAttribute("tc", countryCode); //
		
		nodeList = inputFile.getElementsByTagName("AddressFormatTC");
		resElement = (Element) nodeList.item(0);
		resElement.setAttribute("tc", physicalRefer); //

		nodeList = inputFile.getElementsByTagName("CompanyProducerID");
		resElement = (Element) nodeList.item(0);
		resElement.getFirstChild().setNodeValue(DAOUtils.getJustifiedString(addressId.toUpperCase(),10)); // set agent id
		
		nodeList = inputFile.getElementsByTagName("CarrierCode");
		resElement = (Element) nodeList.item(0);
		resElement.getFirstChild().setNodeValue(companyCode.toUpperCase()); // set company code
		
		nodeList = inputFile.getElementsByTagName("Line1");
		resElement = (Element) nodeList.item(0);
		resElement.getFirstChild().setNodeValue(addressLine1.toUpperCase()); //

		nodeList = inputFile.getElementsByTagName("Line2");
		resElement = (Element) nodeList.item(0);
		resElement.getFirstChild().setNodeValue(addressLine2.toUpperCase()); //
		
		nodeList = inputFile.getElementsByTagName("Line3");
		resElement = (Element) nodeList.item(0);
		resElement.getFirstChild().setNodeValue(addressLine3.toUpperCase()); //
		
		nodeList = inputFile.getElementsByTagName("Line4");
		resElement = (Element) nodeList.item(0);
		resElement.getFirstChild().setNodeValue(addressLine4.toUpperCase()); //
		
		nodeList = inputFile.getElementsByTagName("City");
		resElement = (Element) nodeList.item(0);
		resElement.getFirstChild().setNodeValue(city.toUpperCase()); //
		
		nodeList = inputFile.getElementsByTagName("Zip");
		resElement = (Element) nodeList.item(0);
		resElement.getFirstChild().setNodeValue(zipPostalCode.toUpperCase()); //
		
		nodeList = inputFile.getElementsByTagName("TransEffDate");
		resElement = (Element) nodeList.item(0);
		resElement.getFirstChild().setNodeValue(effectiveDate.toString()); //
		
		nodeList = inputFile.getElementsByTagName("TransExeDate");
		resElement = (Element) nodeList.item(0);
		resElement.getFirstChild().setNodeValue(lastChgDate.toString()); //
		
		nodeList = inputFile.getElementsByTagName("TransExeTime");
		resElement = (Element) nodeList.item(0);
		resElement.getFirstChild().setNodeValue(timeStamp.toString()); //
		return inputFile;
	}
	

	public Long getRecordType() {
		return recordType;
	}


	public void setRecordType(Long recordType) {
		this.recordType = recordType;
	}


	public Long getAddressType() {
		return addressType;
	}


	public void setAddressType(Long addressType) {
		this.addressType = addressType;
	}


	public String getAddressLine1() {
		return addressLine1;
	}


	public void setAddressLine1(String addressLine1) {
		this.addressLine1 = addressLine1;
	}


	public String getAddressLine2() {
		return addressLine2;
	}


	public void setAddressLine2(String addressLine2) {
		this.addressLine2 = addressLine2;
	}


	public String getAddressLine3() {
		return addressLine3;
	}


	public void setAddressLine3(String addressLine3) {
		this.addressLine3 = addressLine3;
	}


	public String getAddressLine4() {
		return addressLine4;
	}


	public void setAddressLine4(String addressLine4) {
		this.addressLine4 = addressLine4;
	}

	
	public String getCity() {
		return city;
	}


	public void setCity(String city) {
		this.city = city;
	}


	public String getState() {
		return state;
	}


	public void setState(String state) {
		this.state = state;
	}


	public String getZipPostalCode() {
		return zipPostalCode;
	}


	public void setZipPostalCode(String zipPostalCode) {
		this.zipPostalCode = zipPostalCode;
	}


	public String getCountryCode() {
		return countryCode;
	}


	public void setCountryCode(String countryCode) {
		this.countryCode = countryCode;
	}


	public String getPhysicalRefer() {
		return physicalRefer;
	}


	public void setPhysicalRefer(String physicalRefer) {
		this.physicalRefer = physicalRefer;
	}


	public Date getEffectiveDate() {
		return effectiveDate;
	}


	public void setEffectiveDate(Date effectiveDate) {
		this.effectiveDate = effectiveDate;
	}


	public String getLastChgOperator() {
		return lastChgOperator;
	}


	public void setLastChgOperator(String lastChgOperator) {
		this.lastChgOperator = lastChgOperator;
	}


	public Date getLastChgDate() {
		return lastChgDate;
	}


	public void setLastChgDate(Date lastChgDate) {
		this.lastChgDate = lastChgDate;
	}


	public String getReferCompCode() {
		return referCompCode;
	}


	public void setReferCompCode(String referCompCode) {
		this.referCompCode = referCompCode;
	}


	public String getReferAddressId() {
		return referAddressId;
	}


	public void setReferAddressId(String referAddressId) {
		this.referAddressId = referAddressId;
	}


	public Long getReferRecordType() {
		return referRecordType;
	}


	public void setReferRecordType(Long referRecordType) {
		this.referRecordType = referRecordType;
	}


	public Long getReferAddressType() {
		return referAddressType;
	}


	public void setReferAddressType(Long referAddressType) {
		this.referAddressType = referAddressType;
	}


	public String getTimeStamp() {
		return timeStamp;
	}


	public void setTimeStamp(String timeStamp) {
		this.timeStamp = timeStamp;
	}


	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public String getAddressId() {
		return addressId;
	}

	public void setAddressId(String addressId) {
		this.addressId = addressId;
	}

}

