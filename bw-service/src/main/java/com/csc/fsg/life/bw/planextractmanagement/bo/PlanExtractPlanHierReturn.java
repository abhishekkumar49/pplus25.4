/*Modifications: T0180*/
package com.csc.fsg.life.bw.planextractmanagement.bo;

import java.util.Arrays;
import java.util.List;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "PlanHierReturn")
public class PlanExtractPlanHierReturn implements java.io.Serializable {

	private PlanExtractExpandedHier[] returnExpandedHier;
	private String planHierStatus;
	private PlanExtractOutputList[] returnOutputList;
	private PlanExtractAvailableListReturnItem[] returnAvailableList;
	private PlanExtractReturnHier[] returnHier;
	private PlanExtractAvailListReturnAvail[] planAvailListArray;
	private PlanExtractTiming timingReturn;
	private String upanHierStatus;
	private PlanExtractHeader[] returnHeaders;
	private List<ReturnDataRow> returnData;
	private List<PlanExtractReturnHierList> planExtractReturnHierList;
	private PlanHierDelete[] planHierDelete;
	private String groupInfoName;
	private String returnGeneration;
	private ReturnGeneration[] returnGeneration2;
	private String groupEndDate;

	/**
	 * Gets the returnExpandedHier value for this PlanExtractPlanHierReturn.
	 * 
	 * @return returnExpandedHier
	 */
	public PlanExtractExpandedHier[] getReturnExpandedHier() {
		return returnExpandedHier;
	}

	/**
	 * Sets the returnExpandedHier value for this PlanExtractPlanHierReturn.
	 * 
	 * @param returnExpandedHier
	 */
	@XmlElement(name = "ReturnExpandedHier")
	public void setReturnExpandedHier(
			PlanExtractExpandedHier[] returnExpandedHier) {
		this.returnExpandedHier = returnExpandedHier;
	}

	/**
	 * Gets the returnExpandedHier value for this PlanExtractPlanHierReturn.
	 * 
	 * @return returnExpandedHier
	 */
	public PlanExtractExpandedHier getReturnExpandedHier(int i) {
		return this.returnExpandedHier[i];
	}

	/**
	 * Sets the returnExpandedHier value for this PlanExtractPlanHierReturn.
	 * 
	 * @param returnExpandedHier
	 */
	public void setReturnExpandedHier(int i, PlanExtractExpandedHier _value) {
		this.returnExpandedHier[i] = _value;
	}

	/**
	 * Gets the planHierStatus value for this PlanExtractPlanHierReturn.
	 * 
	 * @return planHierStatus
	 */
	public String getPlanHierStatus() {
		return planHierStatus;
	}

	/**
	 * Sets the planHierStatus value for this PlanExtractPlanHierReturn.
	 * 
	 * @param planHierStatus
	 */
	public void setPlanHierStatus(String planHierStatus) {
		this.planHierStatus = planHierStatus;
	}

	/**
	 * Gets the returnOutputList value for this PlanExtractPlanHierReturn.
	 * 
	 * @return returnOutputList
	 */
	public PlanExtractOutputList[] getReturnOutputList() {
		return returnOutputList;
	}

	/**
	 * Sets the returnOutputList value for this PlanExtractPlanHierReturn.
	 * 
	 * @param returnOutputList
	 */	
	@XmlElementWrapper(name = "ReturnOutputList")
	@XmlElement(name = "ReturnItem")
	public void setReturnOutputList(PlanExtractOutputList[] returnOutputList) {
		this.returnOutputList = returnOutputList;
	}

	/**
	 * Gets the returnAvailableList value for this PlanExtractPlanHierReturn.
	 * 
	 * @return returnAvailableList
	 */
	public PlanExtractAvailableListReturnItem[] getReturnAvailableList() {
		return returnAvailableList;
	}

	/**
	 * Sets the returnAvailableList value for this PlanExtractPlanHierReturn.
	 * 
	 * @param returnAvailableList
	 */
	@XmlElementWrapper(name = "ReturnAvailableList")
	@XmlElement(name = "ReturnItem")
	public void setReturnAvailableList(
			PlanExtractAvailableListReturnItem[] returnAvailableList) {
		this.returnAvailableList = returnAvailableList;
	}

	public PlanExtractReturnHierList getPlanExtractReturnHierList(int i) {
		return this.planExtractReturnHierList.get(i);
	}

	/**
	 * Sets the planHierArray value for this PlanExtractPlanHierReturn.
	 * 
	 * @param planHierArray
	 */
	public void setPlanExtractReturnHierList(int i,
			PlanExtractReturnHierList _value) {
		this.planExtractReturnHierList.set(i, _value);
	}

	/**
	 * Gets the returnHier value for this PlanExtractPlanHierReturn.
	 * 
	 * @return returnHier
	 */
	public PlanExtractReturnHier[] getReturnHier() {
		return returnHier;
	}

	/**
	 * Sets the returnHier value for this PlanExtractPlanHierReturn.
	 * 
	 * @param returnHier
	 */
	@XmlElement(name = "ReturnHier")
	public void setReturnHier(PlanExtractReturnHier[] returnHier) {
		this.returnHier = returnHier;
	}

	/**
	 * Gets the returnHier value for this PlanExtractPlanHierReturn.
	 * 
	 * @return returnHier
	 */
	public PlanExtractReturnHier getReturnHier(int i) {
		return this.returnHier[i];
	}

	/**
	 * Sets the returnHier value for this PlanExtractPlanHierReturn.
	 * 
	 * @param returnHier
	 */
	public void setReturnHier(int i, PlanExtractReturnHier _value) {
		this.returnHier[i] = _value;
	}

	/**
	 * Gets the planAvailListArray value for this PlanExtractPlanHierReturn.
	 * 
	 * @return planAvailListArray
	 */	
	public PlanExtractAvailListReturnAvail[] getPlanAvailListArray() {
		return planAvailListArray;
	}

	/**
	 * Sets the planAvailListArray value for this PlanExtractPlanHierReturn.
	 * 
	 * @param planAvailListArray
	 */
	@XmlElementWrapper(name = "PlanAvailList")
	@XmlElement(name = "ReturnAvail")
	public void setPlanAvailListArray(
			PlanExtractAvailListReturnAvail[] planAvailListArray) {
		this.planAvailListArray = planAvailListArray;
	}

	/**
	 * Gets the planAvailListArray value for this PlanExtractPlanHierReturn.
	 * 
	 * @return planAvailListArray
	 */
	public PlanExtractAvailListReturnAvail getPlanAvailListArray(int i) {
		return this.planAvailListArray[i];
	}

	/**
	 * Sets the planAvailListArray value for this PlanExtractPlanHierReturn.
	 * 
	 * @param planAvailListArray
	 */
	public void setPlanAvailListArray(int i,
			PlanExtractAvailListReturnAvail _value) {
		this.planAvailListArray[i] = _value;
	}

	/**
	 * Gets the timingReturn value for this PlanExtractPlanHierReturn.
	 * 
	 * @return timingReturn
	 */
	public PlanExtractTiming getTimingReturn() {
		return timingReturn;
	}

	/**
	 * Sets the timingReturn value for this PlanExtractPlanHierReturn.
	 * 
	 * @param timingReturn
	 */
	@XmlElement(name = "TimingReturn")
	public void setTimingReturn(PlanExtractTiming timingReturn) {
		this.timingReturn = timingReturn;
	}

	/**
	 * Gets the upanHierStatus value for this PlanExtractPlanHierReturn.
	 * 
	 * @return upanHierStatus
	 */
	public String getUpanHierStatus() {
		return upanHierStatus;
	}

	/**
	 * Sets the upanHierStatus value for this PlanExtractPlanHierReturn.
	 * 
	 * @param upanHierStatus
	 */
	public void setUpanHierStatus(String upanHierStatus) {
		this.upanHierStatus = upanHierStatus;
	}

	/**
	 * Gets the returnHeaders value for this PlanExtractPlanHierReturn.
	 * 
	 * @return returnHeaders
	 */
	public PlanExtractHeader[] getReturnHeaders() {
		return returnHeaders;
	}

	/**
	 * Sets the returnHeaders value for this PlanExtractPlanHierReturn.
	 * 
	 * @param returnHeaders
	 */
	@XmlElementWrapper(name = "ReturnHeaders")
	@XmlElement(name = "Header")
	public void setReturnHeaders(PlanExtractHeader[] returnHeaders) {
		this.returnHeaders = returnHeaders;
	}

	/**
	 * Gets the returnData value for this PlanExtractPlanHierReturn.
	 * 
	 * @return returnData
	 */
	public List<ReturnDataRow> getReturnData() {
		return returnData;
	}

	/**
	 * Sets the returnData value for this PlanExtractPlanHierReturn.
	 * 
	 * @param returnData
	 */
	@XmlElementWrapper(name = "ReturnData")
	@XmlElement(name = "ReturnDataRow")
	public void setReturnData(List<ReturnDataRow> returnData) {
		this.returnData = returnData;
	}

	/**
	 * @return the PlanExtractReturnHierList
	 */
	public List<PlanExtractReturnHierList> getPlanExtractReturnHierList() {
		return planExtractReturnHierList;
	}

	/**
	 * @param planHierList
	 *            the planHierList to set
	 */
	@XmlElementWrapper(name = "PlanHierList")
	@XmlElement(name = "ReturnHier")
	public void setPlanExtractReturnHierList(
			List<PlanExtractReturnHierList> planHierList) {
		this.planExtractReturnHierList = planHierList;
	}

	/**
	 * Gets the planHierDelete value for this PlanExtractPlanHierReturn.
	 * 
	 * @return planHierDelete
	 */
	public PlanHierDelete[] getPlanHierDelete() {
		return planHierDelete;
	}

	/**
	 * Sets the planHierDelete value for this PlanExtractPlanHierReturn.
	 * 
	 * @param planHierDelete
	 */
	@XmlElement(name = "PlanHierDelete")
	public void setPlanHierDelete(PlanHierDelete[] planHierDelete) {
		this.planHierDelete = planHierDelete;
	}

	/**
	 * Gets the planHierDelete value for this PlanExtractPlanHierReturn.
	 * 
	 * @return planHierDelete
	 */
	public PlanHierDelete getPlanHierDelete(int i) {
		return this.planHierDelete[i];
	}

	/**
	 * Sets the planHierDelete value for this PlanExtractPlanHierReturn.
	 * 
	 * @param planHierDelete
	 */
	public void setPlanHierDelete(int i, PlanHierDelete _value) {
		this.planHierDelete[i] = _value;
	}

	/**
	 * Gets the groupInfoName value for this PlanExtractPlanHierReturn.
	 * 
	 * @return groupInfoName
	 */
	public String getGroupInfoName() {
		return groupInfoName;
	}

	/**
	 * Sets the groupInfoName value for this PlanExtractPlanHierReturn.
	 * 
	 * @param groupInfoName
	 */
	public void setGroupInfoName(String groupInfoName) {
		this.groupInfoName = groupInfoName;
	}

	/**
	 * Gets the returnGeneration value for this PlanExtractPlanHierReturn.
	 * 
	 * @return returnGeneration
	 */
	public String getReturnGeneration() {
		return returnGeneration;
	}

	/**
	 * Sets the returnGeneration value for this PlanExtractPlanHierReturn.
	 * 
	 * @param returnGeneration
	 */
	public void setReturnGeneration(String returnGeneration) {
		this.returnGeneration = returnGeneration;
	}

	/**
	 * Gets the returnGeneration2 value for this PlanExtractPlanHierReturn.
	 * 
	 * @return returnGeneration2
	 */
	public ReturnGeneration[] getReturnGeneration2() {
		return returnGeneration2;
	}

	/**
	 * Sets the returnGeneration2 value for this PlanExtractPlanHierReturn.
	 * 
	 * @param returnGeneration2
	 */
	@XmlElement(name = "ReturnGeneration")
	public void setReturnGeneration2(ReturnGeneration[] returnGeneration2) {
		this.returnGeneration2 = returnGeneration2;
	}

	/**
	 * Gets the returnGeneration2 value for this PlanExtractPlanHierReturn.
	 * 
	 * @return returnGeneration2
	 */
	public ReturnGeneration getReturnGeneration2(int i) {
		return this.returnGeneration2[i];
	}

	/**
	 * Sets the returnGeneration2 value for this PlanExtractPlanHierReturn.
	 * 
	 * @param returnGeneration2
	 */
	public void setReturnGeneration2(int i, ReturnGeneration _value) {
		this.returnGeneration2[i] = _value;
	}

	/**
	 * Gets the groupEndDate value for this PlanExtractPlanHierReturn.
	 * 
	 * @return groupEndDate
	 */
	public String getGroupEndDate() {
		return groupEndDate;
	}

	/**
	 * Sets the groupEndDate value for this PlanExtractPlanHierReturn.
	 * 
	 * @param groupEndDate
	 */
	public void setGroupEndDate(String groupEndDate) {
		this.groupEndDate = groupEndDate;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((groupEndDate == null) ? 0 : groupEndDate.hashCode());
		result = prime * result
				+ ((groupInfoName == null) ? 0 : groupInfoName.hashCode());
		result = prime * result + Arrays.hashCode(planAvailListArray);
		result = prime
				* result
				+ ((planExtractReturnHierList == null) ? 0
						: planExtractReturnHierList.hashCode());
		result = prime * result + Arrays.hashCode(planHierDelete);
		result = prime * result
				+ ((planHierStatus == null) ? 0 : planHierStatus.hashCode());
		result = prime * result + Arrays.hashCode(returnAvailableList);
		result = prime * result
				+ ((returnData == null) ? 0 : returnData.hashCode());
		result = prime * result + Arrays.hashCode(returnExpandedHier);
		result = prime
				* result
				+ ((returnGeneration == null) ? 0 : returnGeneration.hashCode());
		result = prime * result + Arrays.hashCode(returnGeneration2);
		result = prime * result + Arrays.hashCode(returnHeaders);
		result = prime * result + Arrays.hashCode(returnHier);
		result = prime * result + Arrays.hashCode(returnOutputList);
		result = prime * result
				+ ((timingReturn == null) ? 0 : timingReturn.hashCode());
		result = prime * result
				+ ((upanHierStatus == null) ? 0 : upanHierStatus.hashCode());
		return result;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#equals(java.lang.Object)
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (!(obj instanceof PlanExtractPlanHierReturn))
			return false;
		PlanExtractPlanHierReturn other = (PlanExtractPlanHierReturn) obj;
		if (groupEndDate == null) {
			if (other.groupEndDate != null)
				return false;
		} else if (!groupEndDate.equals(other.groupEndDate))
			return false;
		if (groupInfoName == null) {
			if (other.groupInfoName != null)
				return false;
		} else if (!groupInfoName.equals(other.groupInfoName))
			return false;
		if (!Arrays.equals(planAvailListArray, other.planAvailListArray))
			return false;
		if (planExtractReturnHierList == null) {
			if (other.planExtractReturnHierList != null)
				return false;
		} else if (!planExtractReturnHierList
				.equals(other.planExtractReturnHierList))
			return false;
		if (!Arrays.equals(planHierDelete, other.planHierDelete))
			return false;
		if (planHierStatus == null) {
			if (other.planHierStatus != null)
				return false;
		} else if (!planHierStatus.equals(other.planHierStatus))
			return false;
		if (!Arrays.equals(returnAvailableList, other.returnAvailableList))
			return false;
		if (returnData == null) {
			if (other.returnData != null)
				return false;
		} else if (!returnData.equals(other.returnData))
			return false;
		if (!Arrays.equals(returnExpandedHier, other.returnExpandedHier))
			return false;
		if (returnGeneration == null) {
			if (other.returnGeneration != null)
				return false;
		} else if (!returnGeneration.equals(other.returnGeneration))
			return false;
		if (!Arrays.equals(returnGeneration2, other.returnGeneration2))
			return false;
		if (!Arrays.equals(returnHeaders, other.returnHeaders))
			return false;
		if (!Arrays.equals(returnHier, other.returnHier))
			return false;
		if (!Arrays.equals(returnOutputList, other.returnOutputList))
			return false;
		if (timingReturn == null) {
			if (other.timingReturn != null)
				return false;
		} else if (!timingReturn.equals(other.timingReturn))
			return false;
		if (upanHierStatus == null) {
			if (other.upanHierStatus != null)
				return false;
		} else if (!upanHierStatus.equals(other.upanHierStatus))
			return false;
		return true;
	}

	
	
	// Type metadata
	// private static org.apache.axis.description.TypeDesc typeDesc =
	// new org.apache.axis.description.TypeDesc(PlanExtractPlanHierReturn.class,
	// true);
	//
	// static {
	// typeDesc.setXmlType(new
	// javax.xml.namespace.QName("http://www.csc.com/graphtalk/",
	// ">>>TXLife>TXLifeResponse>PlanHierReturn"));
	// org.apache.axis.description.ElementDesc elemField = new
	// org.apache.axis.description.ElementDesc();
	// elemField.setFieldName("returnExpandedHier");
	// elemField.setXmlName(new javax.xml.namespace.QName("",
	// "ReturnExpandedHier"));
	// elemField.setXmlType(new
	// javax.xml.namespace.QName("http://www.csc.com/graphtalk/",
	// ">>>>TXLife>TXLifeResponse>PlanHierReturn>ReturnExpandedHier"));
	// elemField.setMinOccurs(0);
	// elemField.setNillable(false);
	// typeDesc.addFieldDesc(elemField);
	// elemField = new org.apache.axis.description.ElementDesc();
	// elemField.setFieldName("planHierStatus");
	// elemField.setXmlName(new javax.xml.namespace.QName("",
	// "planHierStatus"));
	// elemField.setXmlType(new
	// javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
	// elemField.setMinOccurs(0);
	// elemField.setNillable(false);
	// typeDesc.addFieldDesc(elemField);
	// elemField = new org.apache.axis.description.ElementDesc();
	// elemField.setFieldName("returnOutputList");
	// elemField.setXmlName(new javax.xml.namespace.QName("",
	// "ReturnOutputList"));
	// elemField.setXmlType(new
	// javax.xml.namespace.QName("http://www.csc.com/graphtalk/",
	// ">>>>>TXLife>TXLifeResponse>PlanHierReturn>ReturnOutputList>ReturnItem"));
	// elemField.setMinOccurs(0);
	// elemField.setNillable(false);
	// elemField.setItemQName(new javax.xml.namespace.QName("", "ReturnItem"));
	// typeDesc.addFieldDesc(elemField);
	// elemField = new org.apache.axis.description.ElementDesc();
	// elemField.setFieldName("returnAvailableList");
	// elemField.setXmlName(new javax.xml.namespace.QName("",
	// "ReturnAvailableList"));
	// elemField.setXmlType(new
	// javax.xml.namespace.QName("http://www.csc.com/graphtalk/",
	// ">>>>>TXLife>TXLifeResponse>PlanHierReturn>ReturnAvailableList>ReturnItem"));
	// elemField.setMinOccurs(0);
	// elemField.setNillable(false);
	// elemField.setItemQName(new javax.xml.namespace.QName("", "ReturnItem"));
	// typeDesc.addFieldDesc(elemField);
	// elemField = new org.apache.axis.description.ElementDesc();
	// elemField.setFieldName("planHierArray");
	// elemField.setXmlName(new javax.xml.namespace.QName("", "PlanHierList"));
	// elemField.setXmlType(new
	// javax.xml.namespace.QName("http://www.csc.com/graphtalk/",
	// ">>>>>TXLife>TXLifeResponse>PlanHierReturn>PlanHierList>ReturnHier"));
	// elemField.setMinOccurs(0);
	// elemField.setNillable(false);
	// elemField.setItemQName(new javax.xml.namespace.QName("", "ReturnHier"));
	// typeDesc.addFieldDesc(elemField);
	// elemField = new org.apache.axis.description.ElementDesc();
	// elemField.setFieldName("returnHier");
	// elemField.setXmlName(new javax.xml.namespace.QName("", "ReturnHier"));
	// elemField.setXmlType(new
	// javax.xml.namespace.QName("http://www.csc.com/graphtalk/",
	// ">>>>TXLife>TXLifeResponse>PlanHierReturn>ReturnHier"));
	// elemField.setMinOccurs(0);
	// elemField.setNillable(false);
	// typeDesc.addFieldDesc(elemField);
	// elemField = new org.apache.axis.description.ElementDesc();
	// elemField.setFieldName("planAvailListArray");
	// elemField.setXmlName(new javax.xml.namespace.QName("", "PlanAvailList"));
	// elemField.setXmlType(new
	// javax.xml.namespace.QName("http://www.csc.com/graphtalk/",
	// ">>>>>TXLife>TXLifeResponse>PlanHierReturn>PlanAvailList>ReturnAvail"));
	// elemField.setMinOccurs(0);
	// elemField.setNillable(false);
	// elemField.setItemQName(new javax.xml.namespace.QName("", "ReturnAvail"));
	// typeDesc.addFieldDesc(elemField);
	// elemField = new org.apache.axis.description.ElementDesc();
	// elemField.setFieldName("timingReturn");
	// elemField.setXmlName(new javax.xml.namespace.QName("", "TimingReturn"));
	// elemField.setXmlType(new
	// javax.xml.namespace.QName("http://www.csc.com/graphtalk/",
	// ">>>>TXLife>TXLifeResponse>PlanHierReturn>TimingReturn"));
	// elemField.setMinOccurs(0);
	// elemField.setNillable(false);
	// typeDesc.addFieldDesc(elemField);
	// elemField = new org.apache.axis.description.ElementDesc();
	// elemField.setFieldName("upanHierStatus");
	// elemField.setXmlName(new javax.xml.namespace.QName("",
	// "upanHierStatus"));
	// elemField.setXmlType(new
	// javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
	// elemField.setMinOccurs(0);
	// elemField.setNillable(false);
	// typeDesc.addFieldDesc(elemField);
	// elemField = new org.apache.axis.description.ElementDesc();
	// elemField.setFieldName("returnHeaders");
	// elemField.setXmlName(new javax.xml.namespace.QName("", "ReturnHeaders"));
	// elemField.setXmlType(new
	// javax.xml.namespace.QName("http://www.csc.com/graphtalk/",
	// ">>>>>TXLife>TXLifeResponse>PlanHierReturn>ReturnHeaders>Header"));
	// elemField.setMinOccurs(0);
	// elemField.setNillable(false);
	// elemField.setItemQName(new javax.xml.namespace.QName("", "Header"));
	// typeDesc.addFieldDesc(elemField);
	// elemField = new org.apache.axis.description.ElementDesc();
	// elemField.setFieldName("returnData");
	// elemField.setXmlName(new javax.xml.namespace.QName("", "ReturnData"));
	// elemField.setXmlType(new
	// javax.xml.namespace.QName("http://www.csc.com/graphtalk/",
	// ">>>>>TXLife>TXLifeResponse>PlanHierReturn>ReturnData>ReturnDataRow"));
	// elemField.setMinOccurs(0);
	// elemField.setNillable(false);
	// elemField.setItemQName(new javax.xml.namespace.QName("",
	// "ReturnDataRow"));
	// typeDesc.addFieldDesc(elemField);
	// elemField = new org.apache.axis.description.ElementDesc();
	// elemField.setFieldName("planHierDelete");
	// elemField.setXmlName(new javax.xml.namespace.QName("",
	// "PlanHierDelete"));
	// elemField.setXmlType(new
	// javax.xml.namespace.QName("http://www.csc.com/graphtalk/",
	// ">>>>TXLife>TXLifeResponse>PlanHierReturn>PlanHierDelete"));
	// elemField.setMinOccurs(0);
	// elemField.setNillable(false);
	// typeDesc.addFieldDesc(elemField);
	// elemField = new org.apache.axis.description.ElementDesc();
	// elemField.setFieldName("groupInfoName");
	// elemField.setXmlName(new javax.xml.namespace.QName("", "groupInfoName"));
	// elemField.setXmlType(new
	// javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
	// elemField.setMinOccurs(0);
	// elemField.setNillable(false);
	// typeDesc.addFieldDesc(elemField);
	// elemField = new org.apache.axis.description.ElementDesc();
	// elemField.setFieldName("returnGeneration");
	// elemField.setXmlName(new javax.xml.namespace.QName("",
	// "returnGeneration"));
	// elemField.setXmlType(new
	// javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
	// elemField.setMinOccurs(0);
	// elemField.setNillable(false);
	// typeDesc.addFieldDesc(elemField);
	// elemField = new org.apache.axis.description.ElementDesc();
	// elemField.setFieldName("returnGeneration2");
	// elemField.setXmlName(new javax.xml.namespace.QName("",
	// "ReturnGeneration"));
	// elemField.setXmlType(new
	// javax.xml.namespace.QName("http://www.csc.com/graphtalk/",
	// ">>>>TXLife>TXLifeResponse>PlanHierReturn>ReturnGeneration"));
	// elemField.setMinOccurs(0);
	// elemField.setNillable(false);
	// typeDesc.addFieldDesc(elemField);
	// elemField = new org.apache.axis.description.ElementDesc();
	// elemField.setFieldName("groupEndDate");
	// elemField.setXmlName(new javax.xml.namespace.QName("", "groupEndDate"));
	// elemField.setXmlType(new
	// javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
	// elemField.setMinOccurs(0);
	// elemField.setNillable(false);
	// typeDesc.addFieldDesc(elemField);
	// }
	// /**
	// * Return type metadata object
	// */
	// public static org.apache.axis.description.TypeDesc getTypeDesc() {
	// return typeDesc;
	// }
	//
	// /**
	// * Get Custom Serializer
	// */
	// public static org.apache.axis.encoding.Serializer getSerializer(
	// String mechType,
	// Class _javaType,
	// javax.xml.namespace.QName _xmlType) {
	// return
	// new org.apache.axis.encoding.ser.BeanSerializer(
	// _javaType, _xmlType, typeDesc);
	// }
	//
	// /**
	// * Get Custom Deserializer
	// */
	// public static org.apache.axis.encoding.Deserializer getDeserializer(
	// String mechType,
	// Class _javaType,
	// javax.xml.namespace.QName _xmlType) {
	// return
	// new org.apache.axis.encoding.ser.BeanDeserializer(
	// _javaType, _xmlType, typeDesc);
	// }

}
