/*Modifications: T0180*/
package com.csc.fsg.life.bw.planextractmanagement.bo;

import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "TimingType")
public class PlanExtractTimingType implements java.io.Serializable {
	
	private String timingTypeDisplay;
    private String timingTypeCode;

    /**
     * Gets the timingTypeDisplay value for this TimingType.
     * 
     * @return timingTypeDisplay
     */
    public String getTimingTypeDisplay() {
        return timingTypeDisplay;
    }

    /**
     * Sets the timingTypeDisplay value for this TimingType.
     * 
     * @param timingTypeDisplay
     */
    public void setTimingTypeDisplay(String timingTypeDisplay) {
        this.timingTypeDisplay = timingTypeDisplay;
    }

    /**
     * Gets the timingTypeCode value for this TimingType.
     * 
     * @return timingTypeCode
     */
    public String getTimingTypeCode() {
        return timingTypeCode;
    }

    /**
     * Sets the timingTypeCode value for this TimingType.
     * 
     * @param timingTypeCode
     */
    public void setTimingTypeCode(String timingTypeCode) {
        this.timingTypeCode = timingTypeCode;
    }

	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((timingTypeCode == null) ? 0 : timingTypeCode.hashCode());
		result = prime
				* result
				+ ((timingTypeDisplay == null) ? 0 : timingTypeDisplay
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
		if (!(obj instanceof PlanExtractTimingType))
			return false;
		PlanExtractTimingType other = (PlanExtractTimingType) obj;
		if (timingTypeCode == null) {
			if (other.timingTypeCode != null)
				return false;
		} else if (!timingTypeCode.equals(other.timingTypeCode))
			return false;
		if (timingTypeDisplay == null) {
			if (other.timingTypeDisplay != null)
				return false;
		} else if (!timingTypeDisplay.equals(other.timingTypeDisplay))
			return false;
		return true;
	}

   

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(PlanExtractTimingType.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>TXLife>TXLifeResponse>PlanHierReturn>TimingReturn>TimingtypeData>TimingType"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("timingTypeDisplay");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "timingTypeDisplay"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("timingTypeCode");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "timingTypeCode"));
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
