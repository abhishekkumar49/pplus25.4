package com.csc.fsg.life.bw.plan.bo;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;

/*Modifications: T0180*/

@XmlRootElement(name = "ReturnBypassField")
public class BypassField  implements java.io.Serializable {
	
    private String bypassClass;
    private String bypassField;
    private String bypassCalcMode;
    private String bypassCalcOption;
    private String bypassCalcUseMode;
    private String reverseSearch;    
    private BypassAvailableField[] availableFields;   
    private BypassFieldCalculationMode[] calculationModes;

    /**
     * Gets the bypassClass value for this BypassField.
     * 
     * @return bypassClass
     */
    public String getBypassClass() {
        return bypassClass;
    }

    /**
     * Sets the bypassClass value for this BypassField.
     * 
     * @param bypassClass
     */
    public void setBypassClass(String bypassClass) {
        this.bypassClass = bypassClass;
    }

    /**
     * Gets the bypassField value for this BypassField.
     * 
     * @return bypassField
     */
    public String getBypassField() {
        return bypassField;
    }

    /**
     * Sets the bypassField value for this BypassField.
     * 
     * @param bypassField
     */
    public void setBypassField(String bypassField) {
        this.bypassField = bypassField;
    }

    /**
     * Gets the bypassCalcMode value for this BypassField.
     * 
     * @return bypassCalcMode
     */
    public String getBypassCalcMode() {
        return bypassCalcMode;
    }

    /**
     * Sets the bypassCalcMode value for this BypassField.
     * 
     * @param bypassCalcMode
     */
    public void setBypassCalcMode(String bypassCalcMode) {
        this.bypassCalcMode = bypassCalcMode;
    }

    /**
     * Gets the bypassCalcOption value for this BypassField.
     * 
     * @return bypassCalcOption
     */
    public String getBypassCalcOption() {
        return bypassCalcOption;
    }

    /**
     * Sets the bypassCalcOption value for this BypassField.
     * 
     * @param bypassCalcOption
     */
    public void setBypassCalcOption(String bypassCalcOption) {
        this.bypassCalcOption = bypassCalcOption;
    }

    /**
     * Gets the bypassCalcUseMode value for this BypassField.
     * 
     * @return bypassCalcUseMode
     */
    public String getBypassCalcUseMode() {
        return bypassCalcUseMode;
    }

    /**
     * Sets the bypassCalcUseMode value for this BypassField.
     * 
     * @param bypassCalcUseMode
     */
    public void setBypassCalcUseMode(String bypassCalcUseMode) {
        this.bypassCalcUseMode = bypassCalcUseMode;
    }

    /**
     * Gets the reverseSearch value for this BypassField.
     * 
     * @return reverseSearch
     */
    public String getReverseSearch() {
        return reverseSearch;
    }

    /**
     * Sets the reverseSearch value for this BypassField.
     * 
     * @param reverseSearch
     */
    public void setReverseSearch(String reverseSearch) {
        this.reverseSearch = reverseSearch;
    }
    
    /**
     * Gets the availableFields value for this BypassField.
     * 
     * @return availableFields
     */
    public BypassAvailableField[] getAvailableFields() {
        return availableFields;
    }

    /**
     * Sets the availableFields value for this BypassField.
     * 
     * @param availableFields
     */
    @XmlElementWrapper(name = "AvailableFields")
    @XmlElement(name = "AvailableField")
    public void setAvailableFields(BypassAvailableField[] availableFields) {
        this.availableFields = availableFields;
    }

    /**
     * Gets the calculationModes value for this BypassField.
     * 
     * @return calculationModes
     */
    public BypassFieldCalculationMode[] getCalculationModes() {
        return calculationModes;
    }

    /**
     * Sets the calculationModes value for this BypassField.
     * 
     * @param calculationModes
     */
    @XmlElementWrapper(name = "CalculationModes")
    @XmlElement(name = "CalculationMode")
    public void setCalculationModes(BypassFieldCalculationMode[] calculationModes) {
        this.calculationModes = calculationModes;
    }

    @XmlTransient
    private Object __equalsCalc = null;
    public synchronized boolean equals(Object obj) {
        if (!(obj instanceof BypassField)) return false;
        BypassField other = (BypassField) obj;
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
              this.reverseSearch.equals(other.getReverseSearch()))) &&
            ((this.availableFields==null && other.getAvailableFields()==null) || 
             (this.availableFields!=null &&
                  java.util.Arrays.equals(this.availableFields, other.getAvailableFields()))) &&
            ((this.calculationModes==null && other.getCalculationModes()==null) || 
             (this.calculationModes!=null &&
                  java.util.Arrays.equals(this.calculationModes, other.getCalculationModes())));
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
        if (getAvailableFields() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getAvailableFields());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getAvailableFields(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getCalculationModes() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getCalculationModes());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getCalculationModes(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(BypassField.class, true);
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
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("availableFields");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "AvailableFields"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>TXLife>TXLifeResponse>ReturnConstraints>ReturnBypassField>AvailableFields>AvailableField"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "AvailableField"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("calculationModes");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "CalculationModes"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>TXLife>TXLifeResponse>ReturnConstraints>ReturnBypassField>CalculationModes>CalculationMode"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "CalculationMode"));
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
