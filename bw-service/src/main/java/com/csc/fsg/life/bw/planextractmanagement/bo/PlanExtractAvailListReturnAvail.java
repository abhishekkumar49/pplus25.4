/*Modifications: T0180*/
package com.csc.fsg.life.bw.planextractmanagement.bo;

import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "ReturnAvail")
public class PlanExtractAvailListReturnAvail  implements java.io.Serializable {

	private String returnAvailOid;
    private String returnAvailName;

    /**
     * Gets the returnAvailOid value for this PlanExtractAvailListReturnAvail.
     * 
     * @return returnAvailOid
     */
    public String getReturnAvailOid() {
        return returnAvailOid;
    }

    /**
     * Sets the returnAvailOid value for this PlanExtractAvailListReturnAvail.
     * 
     * @param returnAvailOid
     */
    public void setReturnAvailOid(String returnAvailOid) {
        this.returnAvailOid = returnAvailOid;
    }

    /**
     * Gets the returnAvailName value for this PlanExtractAvailListReturnAvail.
     * 
     * @return returnAvailName
     */
    public String getReturnAvailName() {
        return returnAvailName;
    }

    /**
     * Sets the returnAvailName value for this PlanExtractAvailListReturnAvail.
     * 
     * @param returnAvailName
     */
    public void setReturnAvailName(String returnAvailName) {
        this.returnAvailName = returnAvailName;
    }

	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((returnAvailName == null) ? 0 : returnAvailName.hashCode());
		result = prime * result
				+ ((returnAvailOid == null) ? 0 : returnAvailOid.hashCode());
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
		if (!(obj instanceof PlanExtractAvailListReturnAvail))
			return false;
		PlanExtractAvailListReturnAvail other = (PlanExtractAvailListReturnAvail) obj;
		if (returnAvailName == null) {
			if (other.returnAvailName != null)
				return false;
		} else if (!returnAvailName.equals(other.returnAvailName))
			return false;
		if (returnAvailOid == null) {
			if (other.returnAvailOid != null)
				return false;
		} else if (!returnAvailOid.equals(other.returnAvailOid))
			return false;
		return true;
	}

    

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(PlanExtractAvailListReturnAvail.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeResponse>PlanHierReturn>PlanAvailList>ReturnAvail"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("returnAvailOid");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnAvailOid"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("returnAvailName");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnAvailName"));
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
