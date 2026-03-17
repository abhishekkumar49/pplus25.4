/**
 * FormulaTypeVariable.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.csc.fsg.life.bw.export.bo;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "variable")
public class FormulaVariable  implements java.io.Serializable {
  
    private FormulaVariableVariable_data[] variable_data;

    /**
     * Gets the variable_data value for this FormulaTypeVariable.
     * 
     * @return variable_data
     */
    public FormulaVariableVariable_data[] getVariable_data() {
        return variable_data;
    }


    /**
     * Sets the variable_data value for this FormulaTypeVariable.
     * 
     * @param variable_data
     */
    @XmlElement(name = "variable_data")
      public void setVariable_data(FormulaVariableVariable_data[] variable_data) {
        this.variable_data = variable_data;
    }

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(FormulaVariable.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>>>>>TXLife>TXLifeResponse>FileContent>Objs>Formula>data>variable>variable_data>formula>variable"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("variable_data");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "variable_data"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>formula>variable>variable_data"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        elemField.setMaxOccursUnbounded(true);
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
