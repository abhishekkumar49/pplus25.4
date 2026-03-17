package com.csc.fsg.life.bw.planextractmanagement.bo;

import jakarta.xml.bind.annotation.XmlRootElement;

/*Modifications: T0180*/

@XmlRootElement(name = "SourceInfoAdd")
public class SourceInfoAdd  implements java.io.Serializable {
   
	private String sourceInfoOid;
    private String sourceGeneration;

    /**
     * Gets the sourceInfoOid value for this SourceInfoAdd.
     * 
     * @return sourceInfoOid
     */
    public String getSourceInfoOid() {
        return sourceInfoOid;
    }

    /**
     * Sets the sourceInfoOid value for this SourceInfoAdd.
     * 
     * @param sourceInfoOid
     */
    public void setSourceInfoOid(String sourceInfoOid) {
        this.sourceInfoOid = sourceInfoOid;
    }

    /**
     * Gets the sourceGeneration value for this SourceInfoAdd.
     * 
     * @return sourceGeneration
     */
    public String getSourceGeneration() {
        return sourceGeneration;
    }

    /**
     * Sets the sourceGeneration value for this SourceInfoAdd.
     * 
     * @param sourceGeneration
     */
    public void setSourceGeneration(String sourceGeneration) {
        this.sourceGeneration = sourceGeneration;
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
				+ ((sourceGeneration == null) ? 0 : sourceGeneration.hashCode());
		result = prime * result
				+ ((sourceInfoOid == null) ? 0 : sourceInfoOid.hashCode());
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
		if (!(obj instanceof SourceInfoAdd))
			return false;
		SourceInfoAdd other = (SourceInfoAdd) obj;
		if (sourceGeneration == null) {
			if (other.sourceGeneration != null)
				return false;
		} else if (!sourceGeneration.equals(other.sourceGeneration))
			return false;
		if (sourceInfoOid == null) {
			if (other.sourceInfoOid != null)
				return false;
		} else if (!sourceInfoOid.equals(other.sourceInfoOid))
			return false;
		return true;
	}

   

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(SourceInfoAdd.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeRequest>SourceInfo>SourceInfoAdd"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoOid");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoOid"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceGeneration");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceGeneration"));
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
