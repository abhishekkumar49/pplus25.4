/**
 * FormulaTypeVariableVariable_dataTerm_wrk_ls.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.csc.fsg.life.bw.export.bo;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

/*Modifications: T0180*/

@XmlRootElement(name="term_wrk_ls")
public class FormulaVariableVariable_dataTerm_wrk_ls  implements java.io.Serializable {
    private String dflt_values;
    private String rights;
    private String code;
    private String input_d;
    private String output_d;

    public FormulaVariableVariable_dataTerm_wrk_ls() {
    }

    public FormulaVariableVariable_dataTerm_wrk_ls(
           String dflt_values,
           String rights,
           String code,
           String input_d,
           String output_d) {
           this.dflt_values = dflt_values;
           this.rights = rights;
           this.code = code;
           this.input_d = input_d;
           this.output_d = output_d;
    }


    /**
     * Gets the dflt_values value for this FormulaTypeVariableVariable_dataTerm_wrk_ls.
     * 
     * @return dflt_values
     */
    public String getDflt_values() {
        return dflt_values;
    }


    /**
     * Sets the dflt_values value for this FormulaTypeVariableVariable_dataTerm_wrk_ls.
     * 
     * @param dflt_values
     */
    @XmlElement
    public void setDflt_values(String dflt_values) {
        this.dflt_values = dflt_values;
    }


    /**
     * Gets the rights value for this FormulaTypeVariableVariable_dataTerm_wrk_ls.
     * 
     * @return rights
     */
    public String getRights() {
        return rights;
    }


    /**
     * Sets the rights value for this FormulaTypeVariableVariable_dataTerm_wrk_ls.
     * 
     * @param rights
     */
    @XmlElement
    public void setRights(String rights) {
        this.rights = rights;
    }


    /**
     * Gets the code value for this FormulaTypeVariableVariable_dataTerm_wrk_ls.
     * 
     * @return code
     */
    public String getCode() {
        return code;
    }


    /**
     * Sets the code value for this FormulaTypeVariableVariable_dataTerm_wrk_ls.
     * 
     * @param code
     */
    @XmlElement
    public void setCode(String code) {
        this.code = code;
    }


    /**
     * Gets the input_d value for this FormulaTypeVariableVariable_dataTerm_wrk_ls.
     * 
     * @return input_d
     */
    public String getInput_d() {
        return input_d;
    }


    /**
     * Sets the input_d value for this FormulaTypeVariableVariable_dataTerm_wrk_ls.
     * 
     * @param input_d
     */
    @XmlElement
    public void setInput_d(String input_d) {
        this.input_d = input_d;
    }


    /**
     * Gets the output_d value for this FormulaTypeVariableVariable_dataTerm_wrk_ls.
     * 
     * @return output_d
     */
    public String getOutput_d() {
        return output_d;
    }


    /**
     * Sets the output_d value for this FormulaTypeVariableVariable_dataTerm_wrk_ls.
     * 
     * @param output_d
     */
    @XmlElement
    public void setOutput_d(String output_d) {
        this.output_d = output_d;
    }

    private Object __equalsCalc = null;
    public synchronized boolean equals(Object obj) {
        if (!(obj instanceof FormulaVariableVariable_dataTerm_wrk_ls)) return false;
        FormulaVariableVariable_dataTerm_wrk_ls other = (FormulaVariableVariable_dataTerm_wrk_ls) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.dflt_values==null && other.getDflt_values()==null) || 
             (this.dflt_values!=null &&
              this.dflt_values.equals(other.getDflt_values()))) &&
            ((this.rights==null && other.getRights()==null) || 
             (this.rights!=null &&
              this.rights.equals(other.getRights()))) &&
            ((this.code==null && other.getCode()==null) || 
             (this.code!=null &&
              this.code.equals(other.getCode()))) &&
            ((this.input_d==null && other.getInput_d()==null) || 
             (this.input_d!=null &&
              this.input_d.equals(other.getInput_d()))) &&
            ((this.output_d==null && other.getOutput_d()==null) || 
             (this.output_d!=null &&
              this.output_d.equals(other.getOutput_d())));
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
        if (getDflt_values() != null) {
            _hashCode += getDflt_values().hashCode();
        }
        if (getRights() != null) {
            _hashCode += getRights().hashCode();
        }
        if (getCode() != null) {
            _hashCode += getCode().hashCode();
        }
        if (getInput_d() != null) {
            _hashCode += getInput_d().hashCode();
        }
        if (getOutput_d() != null) {
            _hashCode += getOutput_d().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(FormulaVariableVariable_dataTerm_wrk_ls.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>formula>variable>variable_data>term_wrk_ls"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("dflt_values");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "dflt_values"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("rights");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "rights"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("code");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "code"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("input_d");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "input_d"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("output_d");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "output_d"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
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
