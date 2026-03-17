/**
 * FileContentIdentsIdentData.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.csc.fsg.life.bw.export.bo;

import java.lang.reflect.Array;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

/*Modifications: T0180*/

@XmlRootElement(name = "Data")
public class FileContentIdentsIdentData  implements java.io.Serializable {
    private String _class;
    private FileContentIdentsIdentDataParams[] params;

    /**
     * Gets the _class value for this FileContentIdentsIdentData.
     * 
     * @return _class
     */
    public String get_class() {
        return _class;
    }

    /**
     * Sets the _class value for this FileContentIdentsIdentData.
     * 
     * @param _class
     */
    @XmlElement(name = "class")
    public void set_class(String _class) {
        this._class = _class;
    }

    /**
     * Gets the params value for this FileContentIdentsIdentData.
     * 
     * @return params
     */
    public FileContentIdentsIdentDataParams[] getParams() {
        return params;
    }

    /**
     * Sets the params value for this FileContentIdentsIdentData.
     * 
     * @param params
     */
    @XmlElement(name = "Params")
    public void setParams(FileContentIdentsIdentDataParams[] params) {
        this.params = params;
    }

    public FileContentIdentsIdentDataParams getParams(int i) {
        return this.params[i];
    }

    public void setParams(int i, FileContentIdentsIdentDataParams _value) {
        this.params[i] = _value;
    }

    private Object __equalsCalc = null;
    public synchronized boolean equals(Object obj) {
        if (!(obj instanceof FileContentIdentsIdentData)) return false;
        FileContentIdentsIdentData other = (FileContentIdentsIdentData) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this._class==null && other.get_class()==null) || 
             (this._class!=null &&
              this._class.equals(other.get_class()))) &&
            ((this.params==null && other.getParams()==null) || 
             (this.params!=null &&
              java.util.Arrays.equals(this.params, other.getParams())));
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
        if (get_class() != null) {
            _hashCode += get_class().hashCode();
        }
        if (getParams() != null) {
            for (int i=0;
                 i<Array.getLength(getParams());
                 i++) {
                Object obj = Array.get(getParams(), i);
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
//        new org.apache.axis.description.TypeDesc(FileContentIdentsIdentData.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>TXLife>TXLifeResponse>FileContent>Idents>Ident>Data"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("_class");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "class"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("params");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "Params"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>>TXLife>TXLifeResponse>FileContent>Idents>Ident>Data>Params"));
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
