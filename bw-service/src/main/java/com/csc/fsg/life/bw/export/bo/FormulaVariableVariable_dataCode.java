/*Modifications: T0180*/

package com.csc.fsg.life.bw.export.bo;

import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name="code")
public class FormulaVariableVariable_dataCode  implements java.io.Serializable {
    private String meth_name;
    private String output;
    private String type;
    private FormulaVariableVariable_dataCodeInput input;

    public FormulaVariableVariable_dataCode() {
    }

    public FormulaVariableVariable_dataCode(
           String meth_name,
           String output,
           String type,
           FormulaVariableVariable_dataCodeInput input) {
           this.meth_name = meth_name;
           this.output = output;
           this.type = type;
           this.input = input;
    }

    /**
     * Gets the meth_name value for this FormulaTypeVariableVariable_dataCode.
     * 
     * @return meth_name
     */
    public String getMeth_name() {
        return meth_name;
    }

    /**
     * Sets the meth_name value for this FormulaTypeVariableVariable_dataCode.
     * 
     * @param meth_name
     */
    public void setMeth_name(String meth_name) {
        this.meth_name = meth_name;
    }
    
    /**
     * Gets the output value for this FormulaTypeVariableVariable_dataCode.
     * 
     * @return output
     */
    public String getOutput() {
        return output;
    }

    /**
     * Sets the output value for this FormulaTypeVariableVariable_dataCode.
     * 
     * @param output
     */
    public void setOutput(String output) {
        this.output = output;
    }

    /**
     * Gets the type value for this FormulaTypeVariableVariable_dataCode.
     * 
     * @return type
     */
    public String getType() {
        return type;
    }

    /**
     * Sets the type value for this FormulaTypeVariableVariable_dataCode.
     * 
     * @param type
     */
    public void setType(String type) {
        this.type = type;
    }

    /**
     * Gets the input value for this FormulaTypeVariableVariable_dataCode.
     * 
     * @return input
     */
    public FormulaVariableVariable_dataCodeInput getInput() {
        return input;
    }

    /**
     * Sets the input value for this FormulaTypeVariableVariable_dataCode.
     * 
     * @param input
     */
    public void setInput(FormulaVariableVariable_dataCodeInput input) {
        this.input = input;
    }

    private Object __equalsCalc = null;
    public synchronized boolean equals(Object obj) {
        if (!(obj instanceof FormulaVariableVariable_dataCode)) return false;
        FormulaVariableVariable_dataCode other = (FormulaVariableVariable_dataCode) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.meth_name==null && other.getMeth_name()==null) || 
             (this.meth_name!=null &&
              this.meth_name.equals(other.getMeth_name()))) &&
            ((this.output==null && other.getOutput()==null) || 
             (this.output!=null &&
              this.output.equals(other.getOutput()))) &&
            ((this.type==null && other.getType()==null) || 
             (this.type!=null &&
              this.type.equals(other.getType()))) &&
            ((this.input==null && other.getInput()==null) || 
             (this.input!=null &&
              this.input.equals(other.getInput())));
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
        if (getMeth_name() != null) {
            _hashCode += getMeth_name().hashCode();
        }
        if (getOutput() != null) {
            _hashCode += getOutput().hashCode();
        }
        if (getType() != null) {
            _hashCode += getType().hashCode();
        }
        if (getInput() != null) {
            _hashCode += getInput().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(FormulaVariableVariable_dataCode.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>formula>variable>variable_data>code"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("meth_name");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "meth_name"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("output");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "output"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("type");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "type"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("input");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "input"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>formulaType>variable>variable_data>code>input"));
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
