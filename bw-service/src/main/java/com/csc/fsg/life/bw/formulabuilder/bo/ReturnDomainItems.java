/*Modifications: T0180*/
package com.csc.fsg.life.bw.formulabuilder.bo;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "Items")
public class ReturnDomainItems  implements java.io.Serializable {
    private ReturnDomainItemsField[] field;
    private ReturnDomainItemsMethod[] method;
    
    /**
     * Gets the field value for this ReturnDomainItems.
     * 
     * @return field
     */
    public ReturnDomainItemsField[] getField() {
        return field;
    }

    /**
     * Sets the field value for this ReturnDomainItems.
     * 
     * @param field
     */
    @XmlElement(name = "Field")
    public void setField(ReturnDomainItemsField[] field) {
        this.field = field;
    }

    public ReturnDomainItemsField getField(int i) {
        return this.field[i];
    }

    public void setField(int i, ReturnDomainItemsField _value) {
        this.field[i] = _value;
    }

    /**
     * Gets the method value for this ReturnDomainItems.
     * 
     * @return method
     */
    public ReturnDomainItemsMethod[] getMethod() {
        return method;
    }

    /**
     * Sets the method value for this ReturnDomainItems.
     * 
     * @param method
     */
    @XmlElement(name = "Method")
    public void setMethod(ReturnDomainItemsMethod[] method) {
        this.method = method;
    }

    public ReturnDomainItemsMethod getMethod(int i) {
        return this.method[i];
    }

    public void setMethod(int i, ReturnDomainItemsMethod _value) {
        this.method[i] = _value;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof ReturnDomainItems)) return false;
        ReturnDomainItems other = (ReturnDomainItems) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.field==null && other.getField()==null) || 
             (this.field!=null &&
              java.util.Arrays.equals(this.field, other.getField()))) &&
            ((this.method==null && other.getMethod()==null) || 
             (this.method!=null &&
              java.util.Arrays.equals(this.method, other.getMethod())));
        __equalsCalc = null;
        return _equals;
    }

    private boolean __hashCodeCalc = false;
    public synchronized int hashCode() {
        if (__hashCodeCalc) {
            return 0;
        }
        __hashCodeCalc = true;
        int _hashCode = 1;
        if (getField() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getField());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getField(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getMethod() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getMethod());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getMethod(), i);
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
//        new org.apache.axis.description.TypeDesc(ReturnDomainItems.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeResponse>FormulaReturn>ReturnDomain>Items"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("field");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "Field"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>TXLife>TXLifeResponse>FormulaReturn>ReturnDomain>Items>Field"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("method");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "Method"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>TXLife>TXLifeResponse>FormulaReturn>ReturnDomain>Items>Method"));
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
//           java.lang.String mechType, 
//           java.lang.Class _javaType,  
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
//           java.lang.String mechType, 
//           java.lang.Class _javaType,  
//           javax.xml.namespace.QName _xmlType) {
//        return 
//          new  org.apache.axis.encoding.ser.BeanDeserializer(
//            _javaType, _xmlType, typeDesc);
//    }

}
