/*Modifications: T0180*/
package com.csc.fsg.life.bw.planextractmanagement.bo;

import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "ReturnExpandedHier")
public class PlanExtractExpandedHier  implements java.io.Serializable {
	
	private String returnHierObj;
    private String returnHierOid;
    private String returnHierName;
    private String returnHierEffDate;
    private String planHierStatus;
    private String planOid;
    private String error_message;
    private String returnGeneration;
    
    /**
     * Gets the returnHierObj value for this PlanExtractExpandedHier.
     * 
     * @return returnHierObj
     */
    public String getReturnHierObj() {
        return returnHierObj;
    }

    /**
     * Sets the returnHierObj value for this PlanExtractExpandedHier.
     * 
     * @param returnHierObj
     */
    public void setReturnHierObj(String returnHierObj) {
        this.returnHierObj = returnHierObj;
    }

    /**
     * Gets the returnHierOid value for this PlanExtractExpandedHier.
     * 
     * @return returnHierOid
     */
    public String getReturnHierOid() {
        return returnHierOid;
    }

    /**
     * Sets the returnHierOid value for this PlanExtractExpandedHier.
     * 
     * @param returnHierOid
     */
    public void setReturnHierOid(String returnHierOid) {
        this.returnHierOid = returnHierOid;
    }

    /**
     * Gets the returnHierName value for this PlanExtractExpandedHier.
     * 
     * @return returnHierName
     */
    public String getReturnHierName() {
        return returnHierName;
    }

    /**
     * Sets the returnHierName value for this PlanExtractExpandedHier.
     * 
     * @param returnHierName
     */
    public void setReturnHierName(String returnHierName) {
        this.returnHierName = returnHierName;
    }

    /**
     * Gets the returnHierEffDate value for this PlanExtractExpandedHier.
     * 
     * @return returnHierEffDate
     */
    public String getReturnHierEffDate() {
        return returnHierEffDate;
    }

    /**
     * Sets the returnHierEffDate value for this PlanExtractExpandedHier.
     * 
     * @param returnHierEffDate
     */
    public void setReturnHierEffDate(String returnHierEffDate) {
        this.returnHierEffDate = returnHierEffDate;
    }

    /**
     * Gets the planHierStatus value for this PlanExtractExpandedHier.
     * 
     * @return planHierStatus
     */
	public String getPlanHierStatus() {
		return planHierStatus;
	}

	/**
     * Sets the planHierStatus value for this PlanExtractExpandedHier.
     * 
     * @param planHierStatus
     */
	public void setPlanHierStatus(String planHierStatus) {
		this.planHierStatus = planHierStatus;
	}

	/**
     * Gets the planOid value for this PlanExtractExpandedHier.
     * 
     * @return planOid
     */
	public String getPlanOid() {
		return planOid;
	}

	/**
     * Sets the planOid value for this PlanExtractExpandedHier.
     * 
     * @param planOid
     */
	public void setPlanOid(String planOid) {
		this.planOid = planOid;
	}

	/**
     * Gets the error_message value for this PlanExtractExpandedHier.
     * 
     * @return error_message
     */
	public String getError_message() {
		return error_message;
	}

	/**
     * Sets the error_message value for this PlanExtractExpandedHier.
     * 
     * @param error_message
     */
	public void setError_message(String error_message) {
		this.error_message = error_message;
	}

	/**
     * Gets the returnGeneration value for this PlanExtractExpandedHier.
     * 
     * @return returnGeneration
     */
	public String getReturnGeneration() {
		return returnGeneration;
	}

	/**
     * Sets the returnGeneration value for this PlanExtractExpandedHier.
     * 
     * @param returnGeneration
     */
	public void setReturnGeneration(String returnGeneration) {
		this.returnGeneration = returnGeneration;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((error_message == null) ? 0 : error_message.hashCode());
		result = prime * result
				+ ((planHierStatus == null) ? 0 : planHierStatus.hashCode());
		result = prime * result + ((planOid == null) ? 0 : planOid.hashCode());
		result = prime
				* result
				+ ((returnGeneration == null) ? 0 : returnGeneration.hashCode());
		result = prime
				* result
				+ ((returnHierEffDate == null) ? 0 : returnHierEffDate
						.hashCode());
		result = prime * result
				+ ((returnHierName == null) ? 0 : returnHierName.hashCode());
		result = prime * result
				+ ((returnHierObj == null) ? 0 : returnHierObj.hashCode());
		result = prime * result
				+ ((returnHierOid == null) ? 0 : returnHierOid.hashCode());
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
		if (!(obj instanceof PlanExtractExpandedHier))
			return false;
		PlanExtractExpandedHier other = (PlanExtractExpandedHier) obj;
		if (error_message == null) {
			if (other.error_message != null)
				return false;
		} else if (!error_message.equals(other.error_message))
			return false;
		if (planHierStatus == null) {
			if (other.planHierStatus != null)
				return false;
		} else if (!planHierStatus.equals(other.planHierStatus))
			return false;
		if (planOid == null) {
			if (other.planOid != null)
				return false;
		} else if (!planOid.equals(other.planOid))
			return false;
		if (returnGeneration == null) {
			if (other.returnGeneration != null)
				return false;
		} else if (!returnGeneration.equals(other.returnGeneration))
			return false;
		if (returnHierEffDate == null) {
			if (other.returnHierEffDate != null)
				return false;
		} else if (!returnHierEffDate.equals(other.returnHierEffDate))
			return false;
		if (returnHierName == null) {
			if (other.returnHierName != null)
				return false;
		} else if (!returnHierName.equals(other.returnHierName))
			return false;
		if (returnHierObj == null) {
			if (other.returnHierObj != null)
				return false;
		} else if (!returnHierObj.equals(other.returnHierObj))
			return false;
		if (returnHierOid == null) {
			if (other.returnHierOid != null)
				return false;
		} else if (!returnHierOid.equals(other.returnHierOid))
			return false;
		return true;
	}

	
    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(PlanExtractExpandedHier.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>PlanHierReturn>ReturnExpandedHier"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("returnHierObj");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnHierObj"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("returnHierOid");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnHierOid"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("returnHierName");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnHierName"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("returnHierEffDate");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnHierEffDate"));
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
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("planOid");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "planOid"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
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
//        elemField.setFieldName("returnGeneration");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnGeneration"));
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
