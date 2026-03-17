/**
 * FileContentObjs.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.csc.fsg.life.bw.export.bo;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

/*Modifications: T0180*/

@XmlRootElement(name = "Objs")
public class FileContentObjs  implements java.io.Serializable {
    private String[] obj;
    private FileContentObjsFormula formula;
    private FileContentObjsClass[] _class;
    private FileContentObjsProperty[] property;

    /**
     * Gets the obj value for this FileContentObjs.
     * 
     * @return obj
     */
    public String[] getObj() {
        return obj;
    }

    /**
     * Sets the obj value for this FileContentObjs.
     * 
     * @param obj
     */
    @XmlElement(name = "Obj")
    public void setObj(String[] obj) {
        this.obj = obj;
    }

    /**
     * Gets the formula value for this FileContentObjs.
     * 
     * @return formula
     */
    public FileContentObjsFormula getFormula() {
        return formula;
    }

    /**
     * Sets the formula value for this FileContentObjs.
     * 
     * @param formula
     */
    @XmlElement(name = "Formula")
    public void setFormula(FileContentObjsFormula formula) {
        this.formula = formula;
    }

    /**
     * Gets the _class value for this FileContentObjs.
     * 
     * @return _class
     */
    public FileContentObjsClass[] get_class() {
        return _class;
    }

    /**
     * Sets the _class value for this FileContentObjs.
     * 
     * @param _class
     */
    @XmlElement(name = "Class")
    public void set_class(FileContentObjsClass[] _class) {
        this._class = _class;
    }

    /**
     * Gets the property value for this FileContentObjs.
     * 
     * @return property
     */
    public FileContentObjsProperty[] getProperty() {
        return property;
    }

    /**
     * Sets the property value for this FileContentObjs.
     * 
     * @param property
     */
    @XmlElement(name="Property")
    public void setProperty(FileContentObjsProperty[] property) {
        this.property = property;
    }  

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(FileContentObjs.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>FileContent>Objs"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("obj");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "Obj"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setMaxOccursUnbounded(true);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("formula");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "Formula"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeResponse>FileContent>Objs>Formula"));
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("_class");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "Class"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeResponse>FileContent>Objs>Class"));
//        elemField.setMinOccurs(0);
//        elemField.setMaxOccursUnbounded(true);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("property");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "Property"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeResponse>FileContent>Objs>Property"));
//        elemField.setMinOccurs(0);
//        elemField.setMaxOccursUnbounded(true);
//        elemField.setNillable(true);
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
