/**
 * FileContentObjsFormulaData.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.csc.fsg.life.bw.export.bo;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

/*Modifications: T0180*/

@XmlRootElement(name = "data")
public class FileContentObjsFormulaData   implements java.io.Serializable {
	private String id;
    private String label;
    private String rights;
    private String code;
    private String template;
    private FormulaVariable formulaVariable;
    
	/**
     * Gets the id value for this FileContentObjsFormulaData.
     * 
     * @return id
     */
    public String getId() {
        return id;
    }


    /**
     * Sets the id value for this FileContentObjsFormulaData.
     * 
     * @param id
     */
    @XmlElement
    public void setId(String id) {
        this.id = id;
    }


    /**
     * Gets the label value for this FileContentObjsFormulaData.
     * 
     * @return label
     */
    public String getLabel() {
        return label;
    }


    /**
     * Sets the label value for this FileContentObjsFormulaData.
     * 
     * @param label
     */
    @XmlElement
    public void setLabel(String label) {
        this.label = label;
    }


    /**
     * Gets the rights value for this FileContentObjsFormulaData.
     * 
     * @return rights
     */
    public String getRights() {
        return rights;
    }


    /**
     * Sets the rights value for this FileContentObjsFormulaData.
     * 
     * @param rights
     */
    @XmlElement
    public void setRights(String rights) {
        this.rights = rights;
    }


    /**
     * Gets the code value for this FileContentObjsFormulaData.
     * 
     * @return code
     */
    public String getCode() {
        return code;
    }


    /**
     * Sets the code value for this FileContentObjsFormulaData.
     * 
     * @param code
     */
    @XmlElement
    public void setCode(String code) {
        this.code = code;
    }


    /**
     * Gets the template value for this FileContentObjsFormulaData.
     * 
     * @return template
     */
    public String getTemplate() {
        return template;
    }


    /**
     * Sets the template value for this FileContentObjsFormulaData.
     * 
     * @param template
     */
    @XmlElement
    public void setTemplate(String template) {
        this.template = template;
    }


    /**
	 * @return the formulaVariable
	 */
	public FormulaVariable getFormulaVariable() {
		return formulaVariable;
	}


	/**
	 * @param formulaVariable the formulaVariable to set
	 */
	 @XmlElement(name = "variable")
	public void setFormulaVariable(FormulaVariable formulaVariable) {
		this.formulaVariable = formulaVariable;
	}


	// Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(FileContentObjsFormulaData.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>TXLife>TXLifeResponse>FileContent>Objs>Formula>data"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("id");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "id"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("label");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "label"));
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
//        elemField.setFieldName("template");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "template"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("formulaVariable");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "variable"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>>TXLife>TXLifeResponse>FileContent>Objs>Formula>data>variable"));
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
