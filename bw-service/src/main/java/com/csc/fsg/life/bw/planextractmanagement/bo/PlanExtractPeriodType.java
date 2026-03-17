/*Modifications: T0180*/
package com.csc.fsg.life.bw.planextractmanagement.bo;

import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "PeriodType")
public class PlanExtractPeriodType  implements java.io.Serializable {
    
	private String periodTypeDisplay;
    private String periodTypeCode;

    /**
     * Gets the periodTypeDisplay value for this PlanExtractPeriodType.
     * 
     * @return periodTypeDisplay
     */
    public String getPeriodTypeDisplay() {
        return periodTypeDisplay;
    }

    /**
     * Sets the periodTypeDisplay value for this PlanExtractPeriodType.
     * 
     * @param periodTypeDisplay
     */
    public void setPeriodTypeDisplay(String periodTypeDisplay) {
        this.periodTypeDisplay = periodTypeDisplay;
    }

    /**
     * Gets the periodTypeCode value for this PlanExtractPeriodType.
     * 
     * @return periodTypeCode
     */
    public String getPeriodTypeCode() {
        return periodTypeCode;
    }

    /**
     * Sets the periodTypeCode value for this PlanExtractPeriodType.
     * 
     * @param periodTypeCode
     */
    public void setPeriodTypeCode(String periodTypeCode) {
        this.periodTypeCode = periodTypeCode;
    }

	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((periodTypeCode == null) ? 0 : periodTypeCode.hashCode());
		result = prime
				* result
				+ ((periodTypeDisplay == null) ? 0 : periodTypeDisplay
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
		if (!(obj instanceof PlanExtractPeriodType))
			return false;
		PlanExtractPeriodType other = (PlanExtractPeriodType) obj;
		if (periodTypeCode == null) {
			if (other.periodTypeCode != null)
				return false;
		} else if (!periodTypeCode.equals(other.periodTypeCode))
			return false;
		if (periodTypeDisplay == null) {
			if (other.periodTypeDisplay != null)
				return false;
		} else if (!periodTypeDisplay.equals(other.periodTypeDisplay))
			return false;
		return true;
	}

    

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(PlanExtractPeriodType.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>TXLife>TXLifeResponse>PlanHierReturn>TimingReturn>PeriodtypeData>PeriodType"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("periodTypeDisplay");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "periodTypeDisplay"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("periodTypeCode");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "periodTypeCode"));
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
