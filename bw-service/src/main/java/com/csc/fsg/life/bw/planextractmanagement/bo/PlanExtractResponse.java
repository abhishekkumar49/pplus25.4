/*Modifications: T0180, PPREL14-220*/

package com.csc.fsg.life.bw.planextractmanagement.bo;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

import com.csc.fsg.life.bw.arch.bo.LoginResponse;

@XmlRootElement(name = "TXLifeResponse")
public class PlanExtractResponse extends LoginResponse implements java.io.Serializable {  
	
    private PlanExtractPlanHierReturn planHierReturn;
    private String error_message;
    private String planHierStatus;
    private String moreIndicator;

    /**
     * Gets the planHierReturn value for this PlanExtractResponse.
     * 
     * @return planHierReturn
     */
    public PlanExtractPlanHierReturn getPlanHierReturn() {
        return planHierReturn;
    }

    /**
     * Sets the planHierReturn value for this PlanExtractResponse.
     * 
     * @param planHierReturn
     */
    @XmlElement(name = "PlanHierReturn")
    public void setPlanHierReturn(PlanExtractPlanHierReturn planHierReturn) {
        this.planHierReturn = planHierReturn;
    }

	/**
	 * @return the error_message
	 */
	public String getError_message() {
		return error_message;
	}

	/**
	 * @param error_message the error_message to set
	 */
	public void setError_message(String error_message) {
		this.error_message = error_message;
	}

	/**
	 * @return the planHierStatus
	 */
	public String getPlanHierStatus() {
		return planHierStatus;
	}

	/**
	 * @param planHierStatus the planHierStatus to set
	 */
	public void setPlanHierStatus(String planHierStatus) {
		this.planHierStatus = planHierStatus;
	}
	
	/**
     * Gets the moreIndicator value for this TableData.
     * 
     * @return moreIndicator
     */
    public String getMoreIndicator() {
        return moreIndicator;
    }

    /**
     * Sets the moreIndicator value for this TableData.
     * 
     * @param moreIndicator
     */
    public void setMoreIndicator(String moreIndicator) {
        this.moreIndicator = moreIndicator;
    }

	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result
				+ ((error_message == null) ? 0 : error_message.hashCode());
		result = prime * result
				+ ((planHierReturn == null) ? 0 : planHierReturn.hashCode());
		result = prime * result
				+ ((planHierStatus == null) ? 0 : planHierStatus.hashCode());
		result = prime * result
				+ ((moreIndicator == null) ? 0 : moreIndicator.hashCode());
		return result;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#equals(java.lang.Object)
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!super.equals(obj))
			return false;
		if (!(obj instanceof PlanExtractResponse))
			return false;
		PlanExtractResponse other = (PlanExtractResponse) obj;
		if (error_message == null) {
			if (other.error_message != null)
				return false;
		} else if (!error_message.equals(other.error_message))
			return false;
		if (planHierReturn == null) {
			if (other.planHierReturn != null)
				return false;
		} else if (!planHierReturn.equals(other.planHierReturn))
			return false;
		if (planHierStatus == null) {
			if (other.planHierStatus != null)
				return false;
		} else if (!planHierStatus.equals(other.planHierStatus))
			return false;
		if (moreIndicator == null) {
			if (other.moreIndicator != null)
				return false;
		} else if (!moreIndicator.equals(other.moreIndicator))
			return false;
		return true;
	}
	

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(PlanExtractResponse.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>TXLife>TXLifeResponse"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("transRefGUID");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "transRefGUID"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("transType");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "transType"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("transSubType");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "transSubType"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("planHierReturn");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "PlanHierReturn"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>TXLife>TXLifeResponse>PlanHierReturn"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("error_message");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "error_message"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("planHierStatus");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "planHierStatus"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//    }
//
//    /**
//     * Return type metadata object
//     */
//    public static org.apache.axis.description.TypeDesc getTypeDesc() {
//        return typeDesc;
//    }
//
//    /**
//     * Get Custom Serializer
//     */
//    public static org.apache.axis.encoding.Serializer getSerializer(
//           String mechType, 
//           Class _javaType,  
//           javax.xml.namespace.QName _xmlType) {
//        return 
//          new  org.apache.axis.encoding.ser.BeanSerializer(
//            _javaType, _xmlType, typeDesc);
//    }
//
//    /**
//     * Get Custom Deserializer
//     */
//    public static org.apache.axis.encoding.Deserializer getDeserializer(
//           String mechType, 
//           Class _javaType,  
//           javax.xml.namespace.QName _xmlType) {
//        return 
//          new  org.apache.axis.encoding.ser.BeanDeserializer(
//            _javaType, _xmlType, typeDesc);
//    }

}
