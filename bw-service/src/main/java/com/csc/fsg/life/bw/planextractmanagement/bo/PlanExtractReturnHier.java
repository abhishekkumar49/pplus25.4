/*Modifications: T0180*/
package com.csc.fsg.life.bw.planextractmanagement.bo;

import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "ReturnHier")
public class PlanExtractReturnHier  implements java.io.Serializable {
  
	private String returnHierObj;
    private String returnHierName;
    private String returnHierOid;
    private String returnHierEffDate;

    /**
     * Gets the returnHierObj value for this PlanExtractReturnHier.
     * 
     * @return returnHierObj
     */
    public String getReturnHierObj() {
        return returnHierObj;
    }

    /**
     * Sets the returnHierObj value for this PlanExtractReturnHier.
     * 
     * @param returnHierObj
     */
    public void setReturnHierObj(String returnHierObj) {
        this.returnHierObj = returnHierObj;
    }

    /**
     * Gets the returnHierName value for this PlanExtractReturnHier.
     * 
     * @return returnHierName
     */
    public String getReturnHierName() {
        return returnHierName;
    }

    /**
     * Sets the returnHierName value for this PlanExtractReturnHier.
     * 
     * @param returnHierName
     */
    public void setReturnHierName(String returnHierName) {
        this.returnHierName = returnHierName;
    }

    /**
	 * @param returnHierOid the returnHierOid to set
	 */
	public void setReturnHierOid(String returnHierOid) {
		this.returnHierOid = returnHierOid;
	}

	/**
	 * @return the returnHierOid
	 */
	public String getReturnHierOid() {
		return returnHierOid;
	}

	/**
	 * @return the returnHierEffDate
	 */
	public String getReturnHierEffDate() {
		return returnHierEffDate;
	}

	/**
	 * @param returnHierEffDate the returnHierEffDate to set
	 */
	public void setReturnHierEffDate(String returnHierEffDate) {
		this.returnHierEffDate = returnHierEffDate;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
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
		if (!(obj instanceof PlanExtractReturnHier))
			return false;
		PlanExtractReturnHier other = (PlanExtractReturnHier) obj;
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
//        new org.apache.axis.description.TypeDesc(PlanExtractReturnHier.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>PlanHierReturn>ReturnHier"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("returnHierObj");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnHierObj"));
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
//        elemField.setFieldName("returnHierOid");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnHierOid"));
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
