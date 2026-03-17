/*Modifications: T0180*/
package com.csc.fsg.life.bw.formulabuilder.bo;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;

@XmlRootElement(name = "variable_data")
public class FormulaVariableData implements java.io.Serializable, Cloneable {
    private String id;
    private String label;
    private String rights;
    private String description;
    private String flow_type;
    private String type;
    private String dflt_values;
    private String outputFormatStr;
    private String ope;
    private String item_type;
    private String eval_meth;
    private String domain_type;
    private String domain;
    private String context;
    private String calc_flag = "yes";
	// Identifies whether the variable has been added through add variable or
	// manually added button or through formula coding on clicking the validate formula button.
    private String added_flag;
    private String code;
    private String[] formulastr;
    private Formula formula;
    private DomainList domainList;
	private FormulaVariableVariable_dataTerm_wrk_ls term_wrk_ls;   
    private FormulaVariableVariable_dataCode code2;
    private DefaultValues defaultValues;
    private OutputFormat outputFormat;      
	//Variable Declaration selected values
    private String genericType;
	//table page
    private String assignedFormulaLabel;
    private String table_oid; 
    private String resolved = "N";
	
	/**
	 * @return the table_oid
	 */
	public String getTable_oid() {
		return table_oid;
	}
	
	/**
	 * @param table_oid the table_oid to set
	 */
	public void setTable_oid(String table_oid) {
		this.table_oid = table_oid;
	}
	
	/**
	 * @return the genericType
	 */
	public String getGenericType() {
		return genericType;
	}
	
	/**
	 * @param genericType the genericType to set
	 */
	@XmlTransient
	public void setGenericType(String genericType) {
		this.genericType = genericType;
	}
	
	/**
	 * @return the assignedFormulaLabel
	 */
	public String getAssignedFormulaLabel() {
		return assignedFormulaLabel;
	}
	
	/**
	 * @param assignedFormulaLabel the assignedFormulaLabel to set
	 */
	public void setAssignedFormulaLabel(String assignedFormulaLabel) {
		this.assignedFormulaLabel = assignedFormulaLabel;
	}

	 /**
     * Gets the id value for this FormulaVariableData.
     * 
     * @return id
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the id value for this FormulaVariableData.
     * 
     * @param id
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Gets the label value for this FormulaVariableData.
     * 
     * @return label
     */
    public String getLabel() {
        return label;
    }

    /**
     * Sets the label value for this FormulaVariableData.
     * 
     * @param label
     */
    public void setLabel(String label) {
        this.label = label;
    }

    /**
     * Gets the rights value for this FormulaVariableData.
     * 
     * @return rights
     */
    public String getRights() {
        return rights;
    }

    /**
     * Sets the rights value for this FormulaVariableData.
     * 
     * @param rights
     */
    public void setRights(String rights) {
        this.rights = rights;
    }


    /**
     * Gets the description value for this FormulaVariableData.
     * 
     * @return description
     */
    public String getDescription() {
        return description;
    }


    /**
     * Sets the description value for this FormulaVariableData.
     * 
     * @param description
     */
    public void setDescription(String description) {
        this.description = description;
    }


    /**
     * Gets the flow_type value for this FormulaVariableData.
     * 
     * @return flow_type
     */
    public String getFlow_type() {
        return flow_type;
    }


    /**
     * Sets the flow_type value for this FormulaVariableData.
     * 
     * @param flow_type
     */
    public void setFlow_type(String flow_type) {
        this.flow_type = flow_type;
    }


    /**
     * Gets the type value for this FormulaVariableData.
     * 
     * @return type
     */
    public String getType() {
        return type;
    }


    /**
     * Sets the type value for this FormulaVariableData.
     * 
     * @param type
     */
    public void setType(String type) {
        this.type = type;
    }


    /**
     * Gets the dflt_values value for this FormulaVariableData.
     * 
     * @return dflt_values
     */
    public String getDflt_values() {
        return dflt_values;
    }


    /**
     * Sets the dflt_values value for this FormulaVariableData.
     * 
     * @param dflt_values
     */
    public void setDflt_values(String dflt_values) {
        this.dflt_values = dflt_values;
    }


    /**
     * Gets the output_format value for this FormulaVariableData.
     * 
     * @return output_format
     */
    public String getOutputFormatStr() {
        return outputFormatStr;
    }


    /**
     * Sets the output_format value for this FormulaVariableData.
     * 
     * @param output_format
     */
    public void setOutputFormatStr(String output_format) {
        this.outputFormatStr = output_format;
    }


    /**
     * Gets the ope value for this FormulaVariableData.
     * 
     * @return ope
     */
    public String getOpe() {
        return ope;
    }


    /**
     * Sets the ope value for this FormulaVariableData.
     * 
     * @param ope
     */
    public void setOpe(String ope) {
        this.ope = ope;
    }

    /**
     * Gets the item_type value for this FormulaVariableData.
     * 
     * @return item_type
     */
    public String getItem_type() {
        return item_type;
    }

    /**
     * Sets the item_type value for this FormulaVariableData.
     * 
     * @param item_type
     */
    public void setItem_type(String item_type) {
        this.item_type = item_type;
    }

    /**
     * Gets the eval_meth value for this FormulaVariableData.
     * 
     * @return eval_meth
     */
    public String getEval_meth() {
        return eval_meth;
    }

    /**
     * Sets the eval_meth value for this FormulaVariableData.
     * 
     * @param eval_meth
     */
    public void setEval_meth(String eval_meth) {
        this.eval_meth = eval_meth;
    }

    /**
     * Gets the domain_type value for this FormulaVariableData.
     * 
     * @return domain_type
     */
    public String getDomain_type() {
        return domain_type;
    }

    /**
     * Sets the domain_type value for this FormulaVariableData.
     * 
     * @param domain_type
     */
    public void setDomain_type(String domain_type) {
        this.domain_type = domain_type;
    }

    /**
     * Gets the domain value for this FormulaVariableData.
     * 
     * @return domain
     */
    public String getDomain() {
        return domain;
    }

    /**
     * Sets the domain value for this FormulaVariableData.
     * 
     * @param domain
     */
    public void setDomain(String domain) {
        this.domain = domain;
    }

    /**
     * Gets the context value for this FormulaVariableData.
     * 
     * @return context
     */
    public String getContext() {
        return context;
    }

    /**
     * Sets the context value for this FormulaVariableData.
     * 
     * @param context
     */
    public void setContext(String context) {
        this.context = context;
    }

    /**
     * Gets the calc_flag value for this FormulaVariableData.
     * 
     * @return calc_flag
     */
    public String getCalc_flag() {
        return calc_flag;
    }

    /**
     * Sets the calc_flag value for this FormulaVariableData.
     * 
     * @param calc_flag
     */
    public void setCalc_flag(String calc_flag) {
        this.calc_flag = calc_flag;
    }

    /**
     * Gets the added_flag value for this FormulaVariableData.
     * 
     * @return added_flag
     */
    public String getAdded_flag() {
        return added_flag;
    }

    /**
     * Sets the added_flag value for this FormulaVariableData.
     * 
     * @param added_flag
     */
    public void setAdded_flag(String added_flag) {
        this.added_flag = added_flag;
    }   
  
    /**
     * Gets the formula2 value for this FormulaVariableData.
     * 
     * @return formula2
     */
    public Formula getFormula() {
        return formula;
    }

    /**
	 * @return the domainList
	 */
	public DomainList getDomainList() {
		return domainList;
	}

	/**
	 * @param domainList the domainList to set
	 */
	@XmlElement(name = "DomainList")
	public void setDomainList(DomainList domainList) {
		this.domainList = domainList;
	}

	/**
     * Gets the term_wrk_ls value for this .
     * 
     * @return term_wrk_ls
     */
    public FormulaVariableVariable_dataTerm_wrk_ls getTerm_wrk_ls() {
        return term_wrk_ls;
    }

    /**
     * Sets the term_wrk_ls value for this .
     * 
     * @param term_wrk_ls
     */
    public void setTerm_wrk_ls(FormulaVariableVariable_dataTerm_wrk_ls term_wrk_ls) {
        this.term_wrk_ls = term_wrk_ls;
    }

    /**
     * Gets the code value for this .
     * 
     * @return code
     */
    public String getCode() {
        return code;
    }

    /**
     * Sets the code value for this .
     * 
     * @param code
     */
    public void setCode(String code) {
        this.code = code;
    }

    /**
     * Gets the code2 value for this .
     * 
     * @return code2
     */
    public FormulaVariableVariable_dataCode getCode2() {
        return code2;
    }

    /**
     * Sets the code2 value for this .
     * 
     * @param code2
     */
    @XmlElement(name = "CodeList")
    public void setCode2(FormulaVariableVariable_dataCode code2) {
        this.code2 = code2;
    }

    /**
	 * @return the defaultValues
	 */
	public DefaultValues getDefaultValues() {
		return defaultValues;
	}

	/**
	 * @param defaultValues the defaultValues to set
	 */
	@XmlElement(name = "DefaultValues")
	public void setDefaultValues(DefaultValues defaultValues) {
		this.defaultValues = defaultValues;
	}
	
	 /**
	 * @param formula the formula to set
	 */
	public void setFormula(Formula formula) {
		this.formula = formula;
	}
	
	/**
	 * @return the formulastr
	 */
	public String[] getFormulastr() {
		return formulastr;
	}

	/**
	 * @param formulastr the formulastr to set
	 */
	public void setFormulastr(String[] formulastr) {
		this.formulastr = formulastr;
	}
	
	/**
	 * @return the outputFormat
	 */
	public OutputFormat getOutputFormat() {
		return outputFormat;
	}

	/**
	 * @param outputFormat the outputFormat to set
	 */
	@XmlElement(name = "output_format")
	public void setOutputFormat(OutputFormat outputFormat) {
		this.outputFormat = outputFormat;
	}

	/**
	 * @return the resolved
	 */
	public String getResolved() {
		return resolved;
	}

	/**
	 * @param resolved the resolved to set
	 */
	public void setResolved(String resolved) {
		this.resolved = resolved;
	}

	private Object __equalsCalc = null;
    public synchronized boolean equals(Object obj) {
        if (!(obj instanceof FormulaVariableData)) return false;
        FormulaVariableData other = (FormulaVariableData) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.id==null && other.getId()==null) || 
             (this.id!=null &&
              this.id.equals(other.getId()))) &&
            ((this.label==null && other.getLabel()==null) || 
             (this.label!=null &&
              this.label.equals(other.getLabel()))) &&
            ((this.rights==null && other.getRights()==null) || 
             (this.rights!=null &&
              this.rights.equals(other.getRights()))) &&
            ((this.description==null && other.getDescription()==null) || 
             (this.description!=null &&
              this.description.equals(other.getDescription()))) &&
            ((this.flow_type==null && other.getFlow_type()==null) || 
             (this.flow_type!=null &&
              this.flow_type.equals(other.getFlow_type()))) &&
            ((this.type==null && other.getType()==null) || 
             (this.type!=null &&
              this.type.equals(other.getType()))) &&
            ((this.dflt_values==null && other.getDflt_values()==null) || 
             (this.dflt_values!=null &&
              this.dflt_values.equals(other.getDflt_values()))) &&
            ((this.outputFormatStr==null && other.getOutputFormatStr()==null) || 
             (this.outputFormatStr!=null &&
              this.outputFormatStr.equals(other.getOutputFormatStr()))) &&
            ((this.ope==null && other.getOpe()==null) || 
             (this.ope!=null &&
              this.ope.equals(other.getOpe()))) &&
            ((this.item_type==null && other.getItem_type()==null) || 
             (this.item_type!=null &&
              this.item_type.equals(other.getItem_type()))) &&
            ((this.eval_meth==null && other.getEval_meth()==null) || 
             (this.eval_meth!=null &&
              this.eval_meth.equals(other.getEval_meth()))) &&
            ((this.domain_type==null && other.getDomain_type()==null) || 
             (this.domain_type!=null &&
              this.domain_type.equals(other.getDomain_type()))) &&
            ((this.domain==null && other.getDomain()==null) || 
             (this.domain!=null &&
              this.domain.equals(other.getDomain()))) &&
            ((this.context==null && other.getContext()==null) || 
             (this.context!=null &&
              this.context.equals(other.getContext()))) &&
            ((this.calc_flag==null && other.getCalc_flag()==null) || 
             (this.calc_flag!=null &&
              this.calc_flag.equals(other.getCalc_flag()))) &&
            ((this.added_flag==null && other.getAdded_flag()==null) || 
             (this.added_flag!=null &&
              this.added_flag.equals(other.getAdded_flag()))) &&
            ((this.formula==null && other.getFormula()==null) || 
             (this.formula!=null &&
           this.formula.equals(other.getFormula()))) &&
            ((this.formulastr==null && other.getFormulastr()==null) || 
             (this.formulastr!=null &&
              this.formulastr.equals(other.getFormulastr()))) &&
            ((this.term_wrk_ls==null && other.getTerm_wrk_ls()==null) || 
             (this.term_wrk_ls!=null &&
              this.term_wrk_ls.equals(other.getTerm_wrk_ls()))) &&
            ((this.code==null && other.getCode()==null) || 
             (this.code!=null &&
              this.code.equals(other.getCode()))) &&
            ((this.code2==null && other.getCode2()==null) || 
             (this.code2!=null &&
              this.code2.equals(other.getCode2())));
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
        if (getId() != null) {
            _hashCode += getId().hashCode();
        }
        if (getLabel() != null) {
            _hashCode += getLabel().hashCode();
        }
        if (getRights() != null) {
            _hashCode += getRights().hashCode();
        }
        if (getDescription() != null) {
            _hashCode += getDescription().hashCode();
        }
        if (getFlow_type() != null) {
            _hashCode += getFlow_type().hashCode();
        }
        if (getType() != null) {
            _hashCode += getType().hashCode();
        }
        if (getDflt_values() != null) {
            _hashCode += getDflt_values().hashCode();
        }
        if (getOutputFormatStr() != null) {
            _hashCode += getOutputFormatStr().hashCode();
        }
        if (getOpe() != null) {
            _hashCode += getOpe().hashCode();
        }
        if (getItem_type() != null) {
            _hashCode += getItem_type().hashCode();
        }
        if (getEval_meth() != null) {
            _hashCode += getEval_meth().hashCode();
        }
        if (getDomain_type() != null) {
            _hashCode += getDomain_type().hashCode();
        }
        if (getDomain() != null) {
            _hashCode += getDomain().hashCode();
        }
        if (getContext() != null) {
            _hashCode += getContext().hashCode();
        }
        if (getCalc_flag() != null) {
            _hashCode += getCalc_flag().hashCode();
        }
        if (getAdded_flag() != null) {
            _hashCode += getAdded_flag().hashCode();
        }
        if (getFormula() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getFormula());
                 i++) {
                Object obj = java.lang.reflect.Array.get(getFormula(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getFormulastr() != null) {
        	 _hashCode += getFormulastr().hashCode();
        }
        if (getTerm_wrk_ls() != null) {
            _hashCode += getTerm_wrk_ls().hashCode();
        }
        if (getCode() != null) {
            _hashCode += getCode().hashCode();
        }
        if (getCode2() != null) {
            _hashCode += getCode2().hashCode();
        }
           __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(FormulaVariableData.class, false);
//    
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>formula>variable>variable_data"));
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
//        elemField.setXmlName(new javax.xml.namespace.QName("", "formulastr"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        elemField.setMaxOccursUnbounded(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("formula");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "formula"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", "formula"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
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
//        elemField.setXmlName(new javax.xml.namespace.QName("", "CodeList"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", "CodeList"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);        
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("domainList");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "DomainList"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>formula>variable>variable_data>DomainList"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("defaultValues");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "DefaultValues"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>formula>variable>variable_data>DefaultValues"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("outputFormat");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "output_format"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>formula>variable>variable_data>output_format"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();        
//        elemField.setFieldName("outputFormatStr");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "output_format"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("table_oid");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "table_oid"));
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
	
	/**
	 * To create the clone of the current object.
	 * 
	 * @return Cloned object.
	 * 
	 * @throws CloneNotSupportedException
	 *             If there is an exception during cloning.
	 */
	public Object clone() throws CloneNotSupportedException {
		FormulaVariableData variableData = (FormulaVariableData)super.clone();
		
		if (formula != null)
			variableData.setFormula((Formula)formula.clone());
		else
			variableData.setFormula(null);
		
		if (domainList != null)
			variableData.setDomainList((DomainList)domainList.clone());
		else
			variableData.setDomainList(null);
		
		if (outputFormat != null)
			variableData.setOutputFormat((OutputFormat)outputFormat.clone());
		else
			variableData.setOutputFormat(null);
		
		if (defaultValues != null)
			variableData.setDefaultValues((DefaultValues)defaultValues.clone());
		else
			variableData.setDefaultValues(null);
		
		if (term_wrk_ls != null)
			variableData.setTerm_wrk_ls((FormulaVariableVariable_dataTerm_wrk_ls)term_wrk_ls.clone());		
		
		if (code2 != null)
			variableData.setCode2((FormulaVariableVariable_dataCode) code2.clone());
		else
			variableData.setCode2(null);
		return variableData;
	}
}
