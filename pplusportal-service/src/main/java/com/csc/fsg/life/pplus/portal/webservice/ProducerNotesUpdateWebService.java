package com.csc.fsg.life.pplus.portal.webservice;

import java.util.Date;

import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;

public class ProducerNotesUpdateWebService extends WebServiceCaller {

	// method of replacing specific input values for this web service

	
	private String companyCode;
	private String producerId;
	private String noteType;
	private String noteSeverity;
	private Date beginDate;
	private Date endDate;
	private String notes;
	private String resolution;
	private String timeStamp;
	

	// method of replacing specific input values for this web service
	public Element replaceInputValues(Element inputFile) {

	NodeList nodeList = inputFile.getElementsByTagName("CarrierCode");
	Element resElement = (Element) nodeList.item(0);
	resElement.getFirstChild().setNodeValue(companyCode); //

	nodeList = inputFile.getElementsByTagName("CompanyProducerID");
	resElement = (Element) nodeList.item(0);
	resElement.getFirstChild().setNodeValue(producerId); //

	nodeList = inputFile.getElementsByTagName("ActivityTypeDescription");
	resElement = (Element) nodeList.item(0);
	resElement.setAttribute("tc", noteType.toString()); //

	nodeList = inputFile.getElementsByTagName("Priority");
	resElement = (Element) nodeList.item(0);
	resElement.setAttribute("tc", noteSeverity.toString()); //
	
	nodeList = inputFile.getElementsByTagName("DueDate");
	resElement = (Element) nodeList.item(0);
	resElement.getFirstChild().setNodeValue((DateHelper.getYear(beginDate)+"-"+DateHelper.getMonth(beginDate)+"-"+DateHelper.getDay(beginDate).toString()));  //

	nodeList = inputFile.getElementsByTagName("DoneDate");
	resElement = (Element) nodeList.item(0);
	if(getEndDate()==null)
	{
		resElement.getFirstChild().setNodeValue("9999-99-99");
	}
	else
	resElement.getFirstChild().setNodeValue((DateHelper.getYear(endDate)+"-"+DateHelper.getMonth(endDate)+"-"+DateHelper.getDay(endDate)).toString()); //
	
	nodeList = inputFile.getElementsByTagName("ActivityDetails");
	resElement = (Element) nodeList.item(0);
	resElement.getFirstChild().setNodeValue(resolution);
	
	nodeList = inputFile.getElementsByTagName("Description");
	resElement = (Element) nodeList.item(0);
	resElement.getFirstChild().setNodeValue(notes);
	
	nodeList = inputFile.getElementsByTagName("TransExeTime");
	resElement = (Element) nodeList.item(0);
	resElement.getFirstChild().setNodeValue(timeStamp.toString()); //
	
	return inputFile;
	
	}
	
	public String getCompanyCode() {
		return companyCode;
	}
	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}
	public String getProducerId() {
		return producerId;
	}

	public void setProducerId(String producerId) {
		this.producerId = producerId;
	}


	public String getNoteType() {
		return noteType;
	}


	public void setNoteType(String noteType) {
		this.noteType = noteType;
	}
	
	public String getNoteSeverity() {
		return noteSeverity;
	}

	public void setNoteSeverity(String noteSeverity) {
		this.noteSeverity = noteSeverity;
	}

	public Date getBeginDate() {
		return beginDate;
	}
	public void setBeginDate(Date date) {
		this.beginDate = date;
	}

	public Date getEndDate() {
		return endDate;
	}
	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}

	public String getNotes() {
		return notes;
	}
	public void setNotes(String notes) {
		this.notes = notes;
	}

	public String getResolution() {
		return resolution;
	}
	public void setResolution(String resolution) {
		this.resolution = resolution;
	}
	
	public String getTimeStamp() {
		return timeStamp;
	}


	public void setTimeStamp(String timeStamp) {
		this.timeStamp = timeStamp;
	}

}

