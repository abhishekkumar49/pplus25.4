/*Modifications: T0180*/
package com.csc.fsg.life.bw.formulabuilder.bo;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "Method")
public class ReturnDomainItemsMethod  implements java.io.Serializable {
    private String datatype;
    private String name;
    private ReturnVariable[] variables;
    private String yesno;
    private Parameter[] parameters;
    private ParameterChoice[] parameterChoice;
    private String display;

    /**
     * Gets the datatype value for this ReturnDomainItemsMethod.
     * 
     * @return datatype
     */
    public String getDatatype() {
        return datatype;
    }

    /**
     * Sets the datatype value for this ReturnDomainItemsMethod.
     * 
     * @param datatype
     */
    public void setDatatype(String datatype) {
        this.datatype = datatype;
    }

    /**
     * Gets the name value for this ReturnDomainItemsMethod.
     * 
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name value for this ReturnDomainItemsMethod.
     * 
     * @param name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the variables value for this ReturnDomainItemsMethod.
     * 
     * @return variables
     */
    public ReturnVariable[] getVariables() {
        return variables;
    }

    /**
     * Sets the variables value for this ReturnDomainItemsMethod.
     * 
     * @param variables
     */
    @XmlElementWrapper(name = "Variables")
    @XmlElement(name = "Variable")
    public void setVariables(ReturnVariable[] variables) {
        this.variables = variables;
    }

    /**
     * Gets the yesno value for this ReturnDomainItemsMethod.
     * 
     * @return yesno
     */
    public String getYesno() {
        return yesno;
    }

    /**
     * Sets the yesno value for this ReturnDomainItemsMethod.
     * 
     * @param yesno
     */
    public void setYesno(String yesno) {
        this.yesno = yesno;
    }

    /**
     * Gets the parameters value for this ReturnDomainItemsMethod.
     * 
     * @return parameters
     */
    public Parameter[] getParameters() {
        return parameters;
    }

    /**
     * Sets the parameters value for this ReturnDomainItemsMethod.
     * 
     * @param parameters
     */
    @XmlElementWrapper(name = "Parameters")
    @XmlElement(name = "Parameter")
    public void setParameters(Parameter[] parameters) {
        this.parameters = parameters;
    }

    /**
     * Gets the parameterChoice value for this ReturnDomainItemsMethod.
     * 
     * @return parameterChoice
     */
    public ParameterChoice[] getParameterChoice() {
        return parameterChoice;
    }

    /**
     * Sets the parameterChoice value for this ReturnDomainItemsMethod.
     * 
     * @param parameterChoice
     */
    @XmlElement(name = "ParameterChoice")
    public void setParameterChoice(ParameterChoice[] parameterChoice) {
        this.parameterChoice = parameterChoice;
    }

    /**
     * Gets the display value for this ReturnDomainItemsMethod.
     * 
     * @return display
     */
    public String getDisplay() {
        return display;
    }

    /**
     * Sets the display value for this ReturnDomainItemsMethod.
     * 
     * @param display
     */
    public void setDisplay(String display) {
        this.display = display;
    }

    private Object __equalsCalc = null;
    public synchronized boolean equals(Object obj) {
        if (!(obj instanceof ReturnDomainItemsMethod)) return false;
        ReturnDomainItemsMethod other = (ReturnDomainItemsMethod) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.datatype==null && other.getDatatype()==null) || 
             (this.datatype!=null &&
              this.datatype.equals(other.getDatatype()))) &&
            ((this.name==null && other.getName()==null) || 
             (this.name!=null &&
              this.name.equals(other.getName()))) &&
            ((this.variables==null && other.getVariables()==null) || 
             (this.variables!=null &&
              java.util.Arrays.equals(this.variables, other.getVariables()))) &&
            ((this.yesno==null && other.getYesno()==null) || 
             (this.yesno!=null &&
              this.yesno.equals(other.getYesno()))) &&
            ((this.parameters==null && other.getParameters()==null) || 
             (this.parameters!=null &&
              java.util.Arrays.equals(this.parameters, other.getParameters()))) &&
            ((this.parameterChoice==null && other.getParameterChoice()==null) || 
             (this.parameterChoice!=null &&
              this.parameterChoice.equals(other.getParameterChoice()))) &&
            ((this.display==null && other.getDisplay()==null) || 
             (this.display!=null &&
              this.display.equals(other.getDisplay())));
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
        if (getDatatype() != null) {
            _hashCode += getDatatype().hashCode();
        }
        if (getName() != null) {
            _hashCode += getName().hashCode();
        }
        if (getVariables() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getVariables());
                 i++) {
                Object obj = java.lang.reflect.Array.get(getVariables(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getYesno() != null) {
            _hashCode += getYesno().hashCode();
        }
        if (getParameters() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getParameters());
                 i++) {
                Object obj = java.lang.reflect.Array.get(getParameters(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getParameterChoice() != null) {
            _hashCode += getParameterChoice().hashCode();
        }
        if (getDisplay() != null) {
            _hashCode += getDisplay().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(ReturnDomainItemsMethod.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>TXLife>TXLifeResponse>FormulaReturn>ReturnDomain>Items>Method"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("datatype");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "datatype"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("name");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "name"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("variables");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "Variables"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>>>TXLife>TXLifeResponse>FormulaReturn>ReturnDomain>Items>Method>Variables>Variable"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "Variable"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("yesno");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "yesno"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("parameters");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "Parameters"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>>>TXLife>TXLifeResponse>FormulaReturn>ReturnDomain>Items>Method>Parameters>Parameter"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "Parameter"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("parameterChoice");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "ParameterChoice"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>>TXLife>TXLifeResponse>FormulaReturn>ReturnDomain>Items>Method>ParameterChoice"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("display");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "display"));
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

}
