package com.csc.fsg.life.bw.plan.bo;

import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;

/*Modifications: T0180*/

@XmlRootElement(name = "SourceBypassField")
public class BypassFieldConstraintsSourceInfo  implements java.io.Serializable {
	
    private String bypassClass;
    private String bypassField;
    private String bypassCalcMode;
    private String bypassCalcOption;
    private String bypassCalcUseMode;
    private String reverseSearch;

    /**
     * Gets the bypassClass value for this BypassFieldConstraintsSourceInfo.
     * 
     * @return bypassClass
     */
    public String getBypassClass() {
        return bypassClass;
    }

    /**
     * Sets the bypassClass value for this BypassFieldConstraintsSourceInfo.
     * 
     * @param bypassClass
     */
    public void setBypassClass(String bypassClass) {
        this.bypassClass = bypassClass;
    }

    /**
     * Gets the bypassField value for this BypassFieldConstraintsSourceInfo.
     * 
     * @return bypassField
     */
    public String getBypassField() {
        return bypassField;
    }

    /**
     * Sets the bypassField value for this BypassFieldConstraintsSourceInfo.
     * 
     * @param bypassField
     */
    public void setBypassField(String bypassField) {
        this.bypassField = bypassField;
    }

    /**
     * Gets the bypassCalcMode value for this BypassFieldConstraintsSourceInfo.
     * 
     * @return bypassCalcMode
     */
    public String getBypassCalcMode() {
        return bypassCalcMode;
    }

    /**
     * Sets the bypassCalcMode value for this BypassFieldConstraintsSourceInfo.
     * 
     * @param bypassCalcMode
     */
    public void setBypassCalcMode(String bypassCalcMode) {
        this.bypassCalcMode = bypassCalcMode;
    }

    /**
     * Gets the bypassCalcOption value for this BypassFieldConstraintsSourceInfo.
     * 
     * @return bypassCalcOption
     */
    public String getBypassCalcOption() {
        return bypassCalcOption;
    }

    /**
     * Sets the bypassCalcOption value for this BypassFieldConstraintsSourceInfo.
     * 
     * @param bypassCalcOption
     */
    public void setBypassCalcOption(String bypassCalcOption) {
        this.bypassCalcOption = bypassCalcOption;
    }

    /**
     * Gets the bypassCalcUseMode value for this BypassFieldConstraintsSourceInfo.
     * 
     * @return bypassCalcUseMode
     */
    public String getBypassCalcUseMode() {
        return bypassCalcUseMode;
    }

    /**
     * Sets the bypassCalcUseMode value for this BypassFieldConstraintsSourceInfo.
     * 
     * @param bypassCalcUseMode
     */
    public void setBypassCalcUseMode(String bypassCalcUseMode) {
        this.bypassCalcUseMode = bypassCalcUseMode;
    }

    /**
     * Gets the reverseSearch value for this BypassFieldConstraintsSourceInfo.
     * 
     * @return reverseSearch
     */
    public String getReverseSearch() {
        return reverseSearch;
    }

    /**
     * Sets the reverseSearch value for this BypassFieldConstraintsSourceInfo.
     * 
     * @param reverseSearch
     */
    public void setReverseSearch(String reverseSearch) {
        this.reverseSearch = reverseSearch;
    }
    
    @XmlTransient
    private Object __equalsCalc = null;
    public synchronized boolean equals(Object obj) {
        if (!(obj instanceof BypassFieldConstraintsSourceInfo)) return false;
        BypassFieldConstraintsSourceInfo other = (BypassFieldConstraintsSourceInfo) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.bypassClass==null && other.getBypassClass()==null) || 
             (this.bypassClass!=null &&
              this.bypassClass.equals(other.getBypassClass()))) &&
            ((this.bypassField==null && other.getBypassField()==null) || 
             (this.bypassField!=null &&
              this.bypassField.equals(other.getBypassField()))) &&
            ((this.bypassCalcMode==null && other.getBypassCalcMode()==null) || 
             (this.bypassCalcMode!=null &&
              this.bypassCalcMode.equals(other.getBypassCalcMode()))) &&
            ((this.bypassCalcOption==null && other.getBypassCalcOption()==null) || 
             (this.bypassCalcOption!=null &&
              this.bypassCalcOption.equals(other.getBypassCalcOption()))) &&
            ((this.bypassCalcUseMode==null && other.getBypassCalcUseMode()==null) || 
             (this.bypassCalcUseMode!=null &&
              this.bypassCalcUseMode.equals(other.getBypassCalcUseMode()))) &&
            ((this.reverseSearch==null && other.getReverseSearch()==null) || 
             (this.reverseSearch!=null &&
              this.reverseSearch.equals(other.getReverseSearch())));
        __equalsCalc = null;
        return _equals;
    }

    @XmlTransient
    private boolean __hashCodeCalc = false;
    public synchronized int hashCode() {
        if (__hashCodeCalc) {
            return 0;
        }
        __hashCodeCalc = true;
        int _hashCode = 1;
        if (getBypassClass() != null) {
            _hashCode += getBypassClass().hashCode();
        }
        if (getBypassField() != null) {
            _hashCode += getBypassField().hashCode();
        }
        if (getBypassCalcMode() != null) {
            _hashCode += getBypassCalcMode().hashCode();
        }
        if (getBypassCalcOption() != null) {
            _hashCode += getBypassCalcOption().hashCode();
        }
        if (getBypassCalcUseMode() != null) {
            _hashCode += getBypassCalcUseMode().hashCode();
        }
        if (getReverseSearch() != null) {
            _hashCode += getReverseSearch().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(BypassFieldConstraintsSourceInfo.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeRequest>SourceInfo>SourceBypassField"));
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
