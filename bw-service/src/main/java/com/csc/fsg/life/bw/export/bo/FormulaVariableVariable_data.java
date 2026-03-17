/**
 * FormulaTypeVariableVariable_data.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.csc.fsg.life.bw.export.bo;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

/*Modifications: T0180*/

@XmlRootElement( name = "variable_data")
public class FormulaVariableVariable_data  implements java.io.Serializable {
    private String id;
    private String label;
    private String rights;
    private String description;
    private String flow_type;
    private String type;
    private String dflt_values;
    private String output_format;
    private String ope;
    private String item_type;
    private String eval_meth;
    private String domain_type;
    private String domain;
    private String context;
    private String calc_flag;
    private String added_flag;
    private String code;
    private String meth_name;
    private String output;
    private String[] formulastr;
    private Formula[] formula;
    private FormulaVariableVariable_dataTerm_wrk_ls term_wrk_ls;
    private FormulaVariableVariable_dataCode code2;

    
    /**
     * Gets the id value for this FormulaTypeVariableVariable_data.
     * 
     * @return id
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the id value for this FormulaTypeVariableVariable_data.
     * 
     * @param id
     */
    @XmlElement
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Gets the label value for this FormulaTypeVariableVariable_data.
     * 
     * @return label
     */
    public String getLabel() {
        return label;
    }

    /**
     * Sets the label value for this FormulaTypeVariableVariable_data.
     * 
     * @param label
     */
    @XmlElement
    public void setLabel(String label) {
        this.label = label;
    }

    /**
     * Gets the rights value for this FormulaTypeVariableVariable_data.
     * 
     * @return rights
     */
    public String getRights() {
        return rights;
    }

    /**
     * Sets the rights value for this FormulaTypeVariableVariable_data.
     * 
     * @param rights
     */
    @XmlElement
    public void setRights(String rights) {
        this.rights = rights;
    }

    /**
     * Gets the description value for this FormulaTypeVariableVariable_data.
     * 
     * @return description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the description value for this FormulaTypeVariableVariable_data.
     * 
     * @param description
     */
    @XmlElement
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Gets the flow_type value for this FormulaTypeVariableVariable_data.
     * 
     * @return flow_type
     */
    public String getFlow_type() {
        return flow_type;
    }

    /**
     * Sets the flow_type value for this FormulaTypeVariableVariable_data.
     * 
     * @param flow_type
     */
    @XmlElement
    public void setFlow_type(String flow_type) {
        this.flow_type = flow_type;
    }

    /**
     * Gets the type value for this FormulaTypeVariableVariable_data.
     * 
     * @return type
     */
    public String getType() {
        return type;
    }

    /**
     * Sets the type value for this FormulaTypeVariableVariable_data.
     * 
     * @param type
     */
    @XmlElement
    public void setType(String type) {
        this.type = type;
    }

    /**
     * Gets the dflt_values value for this FormulaTypeVariableVariable_data.
     * 
     * @return dflt_values
     */
    public String getDflt_values() {
        return dflt_values;
    }

    /**
     * Sets the dflt_values value for this FormulaTypeVariableVariable_data.
     * 
     * @param dflt_values
     */
    @XmlElement
    public void setDflt_values(String dflt_values) {
        this.dflt_values = dflt_values;
    }

    /**
     * Gets the output_format value for this FormulaTypeVariableVariable_data.
     * 
     * @return output_format
     */
    public String getOutput_format() {
        return output_format;
    }

    /**
     * Sets the output_format value for this FormulaTypeVariableVariable_data.
     * 
     * @param output_format
     */
    @XmlElement
    public void setOutput_format(String output_format) {
        this.output_format = output_format;
    }

    /**
     * Gets the ope value for this FormulaTypeVariableVariable_data.
     * 
     * @return ope
     */
    public String getOpe() {
        return ope;
    }

    /**
     * Sets the ope value for this FormulaTypeVariableVariable_data.
     * 
     * @param ope
     */
    @XmlElement
    public void setOpe(String ope) {
        this.ope = ope;
    }

    /**
     * Gets the item_type value for this FormulaTypeVariableVariable_data.
     * 
     * @return item_type
     */
    public String getItem_type() {
        return item_type;
    }

    /**
     * Sets the item_type value for this FormulaTypeVariableVariable_data.
     * 
     * @param item_type
     */
    @XmlElement
    public void setItem_type(String item_type) {
        this.item_type = item_type;
    }

    /**
     * Gets the eval_meth value for this FormulaTypeVariableVariable_data.
     * 
     * @return eval_meth
     */
    public String getEval_meth() {
        return eval_meth;
    }

    /**
     * Sets the eval_meth value for this FormulaTypeVariableVariable_data.
     * 
     * @param eval_meth
     */
    @XmlElement
    public void setEval_meth(String eval_meth) {
        this.eval_meth = eval_meth;
    }

    /**
     * Gets the domain_type value for this FormulaTypeVariableVariable_data.
     * 
     * @return domain_type
     */
    public String getDomain_type() {
        return domain_type;
    }

    /**
     * Sets the domain_type value for this FormulaTypeVariableVariable_data.
     * 
     * @param domain_type
     */
    @XmlElement
    public void setDomain_type(String domain_type) {
        this.domain_type = domain_type;
    }

    /**
     * Gets the domain value for this FormulaTypeVariableVariable_data.
     * 
     * @return domain
     */
    public String getDomain() {
        return domain;
    }

    /**
     * Sets the domain value for this FormulaTypeVariableVariable_data.
     * 
     * @param domain
     */
    @XmlElement
    public void setDomain(String domain) {
        this.domain = domain;
    }

    /**
	 * @return the output
	 */
	public String getOutput() {
		return output;
	}

	/**
	 * @param output the output to set
	 */
	 @XmlElement
	public void setOutput(String output) {
		this.output = output;
	}

	/**
     * Gets the context value for this FormulaTypeVariableVariable_data.
     * 
     * @return context
     */
    public String getContext() {
        return context;
    }

    /**
     * Sets the context value for this FormulaTypeVariableVariable_data.
     * 
     * @param context
     */
    @XmlElement
    public void setContext(String context) {
        this.context = context;
    }

    /**
     * Gets the calc_flag value for this FormulaTypeVariableVariable_data.
     * 
     * @return calc_flag
     */
    public String getCalc_flag() {
        return calc_flag;
    }

    /**
     * Sets the calc_flag value for this FormulaTypeVariableVariable_data.
     * 
     * @param calc_flag
     */
    @XmlElement
    public void setCalc_flag(String calc_flag) {
        this.calc_flag = calc_flag;
    }

    /**
     * Gets the added_flag value for this FormulaTypeVariableVariable_data.
     * 
     * @return added_flag
     */
    public String getAdded_flag() {
        return added_flag;
    }

    /**
     * Sets the added_flag value for this FormulaTypeVariableVariable_data.
     * 
     * @param added_flag
     */
    @XmlElement
    public void setAdded_flag(String added_flag) {
        this.added_flag = added_flag;
    }

    /**
	 * @return the meth_name
	 */
	public String getMeth_name() {
		return meth_name;
	}

	/**
	 * @param meth_name the meth_name to set
	 */
	 @XmlElement
	public void setMeth_name(String meth_name) {
		this.meth_name = meth_name;
	}

	/**
     * Gets the formula value for this FormulaTypeVariableVariable_data.
     * 
     * @return formula
     */
    public String[] getFormulastr() {
        return formulastr;
    }

    /**
     * Sets the formula value for this FormulaTypeVariableVariable_data.
     * 
     * @param formula
     */
    public void setFormulastr(String[] formulastr) {
        this.formulastr = formulastr;
    }

    /**
     * Gets the formula2 value for this FormulaTypeVariableVariable_data.
     * 
     * @return formula2
     */
    public Formula[] getFormula() {
        return formula;
    }

    /**
     * Sets the formula2 value for this FormulaTypeVariableVariable_data.
     * 
     * @param formula2
     */
    @XmlElement(name="formula")
    public void setFormula(Formula[] formula) {
        this.formula = formula;
    }

    /**
     * Gets the term_wrk_ls value for this FormulaTypeVariableVariable_data.
     * 
     * @return term_wrk_ls
     */
    public FormulaVariableVariable_dataTerm_wrk_ls getTerm_wrk_ls() {
        return term_wrk_ls;
    }

    /**
     * Sets the term_wrk_ls value for this FormulaTypeVariableVariable_data.
     * 
     * @param term_wrk_ls
     */
    @XmlElement(name="term_wrk_ls")
    public void setTerm_wrk_ls(FormulaVariableVariable_dataTerm_wrk_ls term_wrk_ls) {
        this.term_wrk_ls = term_wrk_ls;
    }

    /**
     * Gets the code value for this FormulaTypeVariableVariable_data.
     * 
     * @return code
     */
    public String getCode() {
        return code;
    }

    /**
     * Sets the code value for this FormulaTypeVariableVariable_data.
     * 
     * @param code
     */
    public void setCode(String code) {
        this.code = code;
    }

    /**
     * Gets the code2 value for this FormulaTypeVariableVariable_data.
     * 
     * @return code2
     */
    public FormulaVariableVariable_dataCode getCode2() {
        return code2;
    }

    /**
     * Sets the code2 value for this FormulaTypeVariableVariable_data.
     * 
     * @param code2
     */
    @XmlElement(name="code")
    public void setCode2(FormulaVariableVariable_dataCode code2) {
        this.code2 = code2;
    }

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(FormulaVariableVariable_data.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>>>>>>TXLife>TXLifeResponse>FileContent>Objs>Formula>data>variable>variable_data>formula>variable>variable_data"));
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
//        elemField.setFieldName("description");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "description"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("flow_type");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "flow_type"));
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
//        elemField.setFieldName("dflt_values");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "dflt_values"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("output_format");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "output_format"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("ope");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "ope"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("item_type");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "item_type"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("eval_meth");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "eval_meth"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("domain_type");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "domain_type"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("domain");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "domain"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("context");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "context"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("calc_flag");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "calc_flag"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("added_flag");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "added_flag"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("formulastr");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "formula"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        elemField.setMaxOccursUnbounded(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("formula");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "formula"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>>>>>>TXLife>TXLifeResponse>FileContent>Objs>Formula>data>variable>variable_data>formula>variable>variable_data>formula"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        elemField.setMaxOccursUnbounded(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("term_wrk_ls");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "term_wrk_ls"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>formula>variable>variable_data>term_wrk_ls"));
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
//        elemField.setFieldName("code2");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "code"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>formula>variable>variable_data>code"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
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
