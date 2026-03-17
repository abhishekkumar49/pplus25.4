/*Modifications: T0180*/
package com.csc.fsg.life.bw.plan.bo;

import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "AvailableField")
public class OtherAvailableField  implements java.io.Serializable {
	
    private String otherConstraintsTable;
    private String otherConstraintsField;
    private String otherConstraintsType;
    private String otherConstraintsClass;
    private String otherConstraintsDisplay;

    /**
     * Gets the otherConstraintsTable value for this OtherAvailableField.
     * 
     * @return otherConstraintsTable
     */
    public String getOtherConstraintsTable() {
        return otherConstraintsTable;
    }

    /**
     * Sets the otherConstraintsTable value for this OtherAvailableField.
     * 
     * @param otherConstraintsTable
     */
    public void setOtherConstraintsTable(String otherConstraintsTable) {
        this.otherConstraintsTable = otherConstraintsTable;
    }

    /**
     * Gets the otherConstraintsField value for this OtherAvailableField.
     * 
     * @return otherConstraintsField
     */
    public String getOtherConstraintsField() {
        return otherConstraintsField;
    }

    /**
     * Sets the otherConstraintsField value for this OtherAvailableField.
     * 
     * @param otherConstraintsField
     */
    public void setOtherConstraintsField(String otherConstraintsField) {
        this.otherConstraintsField = otherConstraintsField;
    }

    /**
     * Gets the otherConstraintsType value for this OtherAvailableField.
     * 
     * @return otherConstraintsType
     */
    public String getOtherConstraintsType() {
        return otherConstraintsType;
    }

    /**
     * Sets the otherConstraintsType value for this OtherAvailableField.
     * 
     * @param otherConstraintsType
     */
    public void setOtherConstraintsType(String otherConstraintsType) {
        this.otherConstraintsType = otherConstraintsType;
    }

    /**
     * Gets the otherConstraintsClass value for this OtherAvailableField.
     * 
     * @return otherConstraintsClass
     */
    public String getOtherConstraintsClass() {
        return otherConstraintsClass;
    }

    /**
     * Sets the otherConstraintsClass value for this OtherAvailableField.
     * 
     * @param otherConstraintsClass
     */
    public void setOtherConstraintsClass(String otherConstraintsClass) {
        this.otherConstraintsClass = otherConstraintsClass;
    }

    /**
     * Gets the otherConstraintsDisplay value for this OtherAvailableField.
     * 
     * @return otherConstraintsDisplay
     */
    public String getOtherConstraintsDisplay() {
        return otherConstraintsDisplay;
    }

    /**
     * Sets the otherConstraintsDisplay value for this OtherAvailableField.
     * 
     * @param otherConstraintsDisplay
     */
    public void setOtherConstraintsDisplay(String otherConstraintsDisplay) {
        this.otherConstraintsDisplay = otherConstraintsDisplay;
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
				+ ((otherConstraintsClass == null) ? 0 : otherConstraintsClass
						.hashCode());
		result = prime
				* result
				+ ((otherConstraintsDisplay == null) ? 0
						: otherConstraintsDisplay.hashCode());
		result = prime
				* result
				+ ((otherConstraintsField == null) ? 0 : otherConstraintsField
						.hashCode());
		result = prime
				* result
				+ ((otherConstraintsTable == null) ? 0 : otherConstraintsTable
						.hashCode());
		result = prime
				* result
				+ ((otherConstraintsType == null) ? 0 : otherConstraintsType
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
		if (!(obj instanceof OtherAvailableField))
			return false;
		OtherAvailableField other = (OtherAvailableField) obj;
		if (otherConstraintsClass == null) {
			if (other.otherConstraintsClass != null)
				return false;
		} else if (!otherConstraintsClass.equals(other.otherConstraintsClass))
			return false;
		if (otherConstraintsDisplay == null) {
			if (other.otherConstraintsDisplay != null)
				return false;
		} else if (!otherConstraintsDisplay
				.equals(other.otherConstraintsDisplay))
			return false;
		if (otherConstraintsField == null) {
			if (other.otherConstraintsField != null)
				return false;
		} else if (!otherConstraintsField.equals(other.otherConstraintsField))
			return false;
		if (otherConstraintsTable == null) {
			if (other.otherConstraintsTable != null)
				return false;
		} else if (!otherConstraintsTable.equals(other.otherConstraintsTable))
			return false;
		if (otherConstraintsType == null) {
			if (other.otherConstraintsType != null)
				return false;
		} else if (!otherConstraintsType.equals(other.otherConstraintsType))
			return false;
		return true;
	}

    

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(OtherAvailableField.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>TXLife>TXLifeResponse>ReturnConstraints>ReturnOther>AvailableFields>AvailableField"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("otherConstraintsTable");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "otherConstraintsTable"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("otherConstraintsField");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "otherConstraintsField"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("otherConstraintsType");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "otherConstraintsType"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("otherConstraintsClass");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "otherConstraintsClass"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("otherConstraintsDisplay");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "otherConstraintsDisplay"));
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
