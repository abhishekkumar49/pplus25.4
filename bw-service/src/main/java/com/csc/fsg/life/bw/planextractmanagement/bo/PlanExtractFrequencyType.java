/*Modifications: T0180*/
package com.csc.fsg.life.bw.planextractmanagement.bo;

import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "FrequencyType")
public class PlanExtractFrequencyType  implements java.io.Serializable {
  
	private String frequencyTypeDisplay;
    private String frequencyTypeCode;

    /**
     * Gets the frequencyTypeDisplay value for this PlanExtractFrequencyType.
     * 
     * @return frequencyTypeDisplay
     */
    public String getFrequencyTypeDisplay() {
        return frequencyTypeDisplay;
    }

    /**
     * Sets the frequencyTypeDisplay value for this PlanExtractFrequencyType.
     * 
     * @param frequencyTypeDisplay
     */
    public void setFrequencyTypeDisplay(String frequencyTypeDisplay) {
        this.frequencyTypeDisplay = frequencyTypeDisplay;
    }

    /**
     * Gets the frequencyTypeCode value for this PlanExtractFrequencyType.
     * 
     * @return frequencyTypeCode
     */
    public String getFrequencyTypeCode() {
        return frequencyTypeCode;
    }

    /**
     * Sets the frequencyTypeCode value for this PlanExtractFrequencyType.
     * 
     * @param frequencyTypeCode
     */
    public void setFrequencyTypeCode(String frequencyTypeCode) {
        this.frequencyTypeCode = frequencyTypeCode;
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
				+ ((frequencyTypeCode == null) ? 0 : frequencyTypeCode
						.hashCode());
		result = prime
				* result
				+ ((frequencyTypeDisplay == null) ? 0 : frequencyTypeDisplay
						.hashCode());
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
		if (!(obj instanceof PlanExtractFrequencyType))
			return false;
		PlanExtractFrequencyType other = (PlanExtractFrequencyType) obj;
		if (frequencyTypeCode == null) {
			if (other.frequencyTypeCode != null)
				return false;
		} else if (!frequencyTypeCode.equals(other.frequencyTypeCode))
			return false;
		if (frequencyTypeDisplay == null) {
			if (other.frequencyTypeDisplay != null)
				return false;
		} else if (!frequencyTypeDisplay.equals(other.frequencyTypeDisplay))
			return false;
		return true;
	}

   

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(PlanExtractFrequencyType.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>TXLife>TXLifeResponse>PlanHierReturn>TimingReturn>FrequencyTypeData>FrequencyType"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("frequencyTypeDisplay");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "frequencyTypeDisplay"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("frequencyTypeCode");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "frequencyTypeCode"));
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
