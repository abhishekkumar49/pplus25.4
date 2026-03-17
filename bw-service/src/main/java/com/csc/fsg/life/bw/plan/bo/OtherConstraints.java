/*Modifications: T0180*/
package com.csc.fsg.life.bw.plan.bo;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "OtherConstraints")
public class OtherConstraints  implements java.io.Serializable {
	
    private OtherConstraint otherConstraint;

    /**
     * Gets the otherConstraint value for this Other.
     * 
     * @return otherConstraint
     */
    public OtherConstraint getOtherConstraint() {
        return otherConstraint;
    }

    /**
     * Sets the otherConstraint value for this Other.
     * 
     * @param otherConstraint
     */
    @XmlElement(name = "OtherConstraint")
    public void setOtherConstraint(OtherConstraint otherConstraint) {
        this.otherConstraint = otherConstraint;
    }

	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((otherConstraint == null) ? 0 : otherConstraint.hashCode());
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
		if (!(obj instanceof OtherConstraints))
			return false;
		OtherConstraints other = (OtherConstraints) obj;
		if (otherConstraint == null) {
			if (other.otherConstraint != null)
				return false;
		} else if (!otherConstraint.equals(other.otherConstraint))
			return false;
		return true;
	}

   

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(Other.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>ReturnConstraints>ReturnOther>OtherConstraints"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("otherConstraint");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "OtherConstraint"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeResponse>ReturnConstraints>ReturnOther>OtherConstraints>OtherConstraint"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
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
//
}
