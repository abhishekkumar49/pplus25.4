package com.csc.fsg.life.bw.plan.bo;

import jakarta.xml.bind.annotation.XmlRootElement;

/*Modifications: T0180*/

@XmlRootElement(name = "Frequency")
public class Frequency  implements java.io.Serializable {
	
    private String frequencyDisplay;
    private String frequencyCode;

    /**
     * Gets the frequencyDisplay value for this Frequency.
     * 
     * @return frequencyDisplay
     */
    public String getFrequencyDisplay() {
        return frequencyDisplay;
    }

    /**
     * Sets the frequencyDisplay value for this Frequency.
     * 
     * @param frequencyDisplay
     */
    public void setFrequencyDisplay(String frequencyDisplay) {
        this.frequencyDisplay = frequencyDisplay;
    }

    /**
     * Gets the frequencyCode value for this Frequency.
     * 
     * @return frequencyCode
     */
    public String getFrequencyCode() {
        return frequencyCode;
    }

    /**
     * Sets the frequencyCode value for this Frequency.
     * 
     * @param frequencyCode
     */
    public void setFrequencyCode(String frequencyCode) {
        this.frequencyCode = frequencyCode;
    }

	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((frequencyCode == null) ? 0 : frequencyCode.hashCode());
		result = prime
				* result
				+ ((frequencyDisplay == null) ? 0 : frequencyDisplay.hashCode());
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
		if (!(obj instanceof Frequency))
			return false;
		Frequency other = (Frequency) obj;
		if (frequencyCode == null) {
			if (other.frequencyCode != null)
				return false;
		} else if (!frequencyCode.equals(other.frequencyCode))
			return false;
		if (frequencyDisplay == null) {
			if (other.frequencyDisplay != null)
				return false;
		} else if (!frequencyDisplay.equals(other.frequencyDisplay))
			return false;
		return true;
	}

   

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(Frequency.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>TXLife>TXLifeResponse>ReturnConstraints>ReturnTiming>FrequencyData>Frequency"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("frequencyDisplay");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "frequencyDisplay"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("frequencyCode");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "frequencyCode"));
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
//
}
