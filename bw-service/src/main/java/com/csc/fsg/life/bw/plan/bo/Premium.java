/*Modifications: T0180*/
package com.csc.fsg.life.bw.plan.bo;

import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "ReturnBypassField")
public class Premium  implements java.io.Serializable {
   
	private String bypassClass;
    private String bypassField;
    private String bypassCalcMode;
    private String bypassCalcOption;
    private String bypassCalcUseMode;
    private String reverseSearch;

    /**
     * Gets the bypassClass value for this Premium.
     * 
     * @return bypassClass
     */
    public String getBypassClass() {
        return bypassClass;
    }

    /**
     * Sets the bypassClass value for this Premium.
     * 
     * @param bypassClass
     */
    public void setBypassClass(String bypassClass) {
        this.bypassClass = bypassClass;
    }

    /**
     * Gets the bypassField value for this Premium.
     * 
     * @return bypassField
     */
    public String getBypassField() {
        return bypassField;
    }

    /**
     * Sets the bypassField value for this Premium.
     * 
     * @param bypassField
     */
    public void setBypassField(String bypassField) {
        this.bypassField = bypassField;
    }

    /**
     * Gets the bypassCalcMode value for this Premium.
     * 
     * @return bypassCalcMode
     */
    public String getBypassCalcMode() {
        return bypassCalcMode;
    }

    /**
     * Sets the bypassCalcMode value for this Premium.
     * 
     * @param bypassCalcMode
     */
    public void setBypassCalcMode(String bypassCalcMode) {
        this.bypassCalcMode = bypassCalcMode;
    }

    /**
     * Gets the bypassCalcOption value for this Premium.
     * 
     * @return bypassCalcOption
     */
    public String getBypassCalcOption() {
        return bypassCalcOption;
    }

    /**
     * Sets the bypassCalcOption value for this Premium.
     * 
     * @param bypassCalcOption
     */
    public void setBypassCalcOption(String bypassCalcOption) {
        this.bypassCalcOption = bypassCalcOption;
    }

    /**
     * Gets the bypassCalcUseMode value for this Premium.
     * 
     * @return bypassCalcUseMode
     */
    public String getBypassCalcUseMode() {
        return bypassCalcUseMode;
    }

    /**
     * Sets the bypassCalcUseMode value for this Premium.
     * 
     * @param bypassCalcUseMode
     */
    public void setBypassCalcUseMode(String bypassCalcUseMode) {
        this.bypassCalcUseMode = bypassCalcUseMode;
    }

    /**
     * Gets the reverseSearch value for this Premium.
     * 
     * @return reverseSearch
     */
    public String getReverseSearch() {
        return reverseSearch;
    }

    /**
     * Sets the reverseSearch value for this Premium.
     * 
     * @param reverseSearch
     */
    public void setReverseSearch(String reverseSearch) {
        this.reverseSearch = reverseSearch;
    }

	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((bypassCalcMode == null) ? 0 : bypassCalcMode.hashCode());
		result = prime
				* result
				+ ((bypassCalcOption == null) ? 0 : bypassCalcOption.hashCode());
		result = prime
				* result
				+ ((bypassCalcUseMode == null) ? 0 : bypassCalcUseMode
						.hashCode());
		result = prime * result
				+ ((bypassClass == null) ? 0 : bypassClass.hashCode());
		result = prime * result
				+ ((bypassField == null) ? 0 : bypassField.hashCode());
		result = prime * result
				+ ((reverseSearch == null) ? 0 : reverseSearch.hashCode());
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
		if (!(obj instanceof Premium))
			return false;
		Premium other = (Premium) obj;
		if (bypassCalcMode == null) {
			if (other.bypassCalcMode != null)
				return false;
		} else if (!bypassCalcMode.equals(other.bypassCalcMode))
			return false;
		if (bypassCalcOption == null) {
			if (other.bypassCalcOption != null)
				return false;
		} else if (!bypassCalcOption.equals(other.bypassCalcOption))
			return false;
		if (bypassCalcUseMode == null) {
			if (other.bypassCalcUseMode != null)
				return false;
		} else if (!bypassCalcUseMode.equals(other.bypassCalcUseMode))
			return false;
		if (bypassClass == null) {
			if (other.bypassClass != null)
				return false;
		} else if (!bypassClass.equals(other.bypassClass))
			return false;
		if (bypassField == null) {
			if (other.bypassField != null)
				return false;
		} else if (!bypassField.equals(other.bypassField))
			return false;
		if (reverseSearch == null) {
			if (other.reverseSearch != null)
				return false;
		} else if (!reverseSearch.equals(other.reverseSearch))
			return false;
		return true;
	}

  
    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(Premium.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>ReturnConstraints>ReturnBypassField"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("bypassClass");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "bypassClass"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("bypassField");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "bypassField"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("bypassCalcMode");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "bypassCalcMode"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("bypassCalcOption");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "bypassCalcOption"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("bypassCalcUseMode");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "bypassCalcUseMode"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("reverseSearch");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "reverseSearch"));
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
