/*Modifications: T0180*/
package com.csc.fsg.life.bw.planextractmanagement.bo;

import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class ReturnGeneration  implements java.io.Serializable {
   
	private String returnOid;
    private String returnStatus;

    /**
     * Gets the returnOid value for this ReturnGeneration.
     * 
     * @return returnOid
     */
    public String getReturnOid() {
        return returnOid;
    }

    /**
     * Sets the returnOid value for this ReturnGeneration.
     * 
     * @param returnOid
     */
    public void setReturnOid(String returnOid) {
        this.returnOid = returnOid;
    }

    /**
     * Gets the returnStatus value for this ReturnGeneration.
     * 
     * @return returnStatus
     */
    public String getReturnStatus() {
        return returnStatus;
    }

    /**
     * Sets the returnStatus value for this ReturnGeneration.
     * 
     * @param returnStatus
     */
    public void setReturnStatus(String returnStatus) {
        this.returnStatus = returnStatus;
    }

	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((returnOid == null) ? 0 : returnOid.hashCode());
		result = prime * result
				+ ((returnStatus == null) ? 0 : returnStatus.hashCode());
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
		if (!(obj instanceof ReturnGeneration))
			return false;
		ReturnGeneration other = (ReturnGeneration) obj;
		if (returnOid == null) {
			if (other.returnOid != null)
				return false;
		} else if (!returnOid.equals(other.returnOid))
			return false;
		if (returnStatus == null) {
			if (other.returnStatus != null)
				return false;
		} else if (!returnStatus.equals(other.returnStatus))
			return false;
		return true;
	}

    

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(ReturnGeneration.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>PlanHierReturn>ReturnGeneration"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("returnOid");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnOid"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("returnStatus");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnStatus"));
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
