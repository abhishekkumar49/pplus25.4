/*Modifications: T0180*/
package com.csc.fsg.life.bw.formulabuilder.bo;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "CodeList")
public class FormulaVariableVariable_dataCode  implements java.io.Serializable, Cloneable {
    private String meth_name;
	private String id;
    private String output;
    private String type;
    private String tableID;
    private String critnum;
    private String[] codeline;
    private FormulaVariableVariable_dataCodeInput input;
    private CodeListParameters parameters;
    private CodeListCrit[] criteria;
    private String tableType;

    /**
     * Gets the meth_name value for this FormulaVariableVariable_dataCode.
     * 
     * @return meth_name
     */
    public String getMeth_name() {
        return meth_name;
    }

    /**
     * Sets the meth_name value for this FormulaVariableVariable_dataCode.
     * 
     * @param meth_name
     */
    public void setMeth_name(String meth_name) {
        this.meth_name = meth_name;
    }
    
    /**
     * Gets the id value for this FormulaVariableVariable_dataCode.
     * 
     * @return id
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the id value for this FormulaVariableVariable_dataCode.
     * 
     * @param id
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Gets the output value for this FormulaVariableVariable_dataCode.
     * 
     * @return output
     */
    public String getOutput() {
        return output;
    }

    /**
     * Sets the output value for this FormulaVariableVariable_dataCode.
     * 
     * @param output
     */
    public void setOutput(String output) {
        this.output = output;
    } 

    /**
     * Gets the type value for this FormulaVariableVariable_dataCode.
     * 
     * @return type
     */
    public String getType() {
        return type;
    }

    /**
     * Sets the type value for this FormulaVariableVariable_dataCode.
     * 
     * @param type
     */
    public void setType(String type) {
        this.type = type;
    }
    
    /**
	 * @return the tableID
	 */
	public String getTableID() {
		return tableID;
	}

	/**
	 * @param tableID the tableID to set
	 */
	public void setTableID(String tableID) {
		this.tableID = tableID;
	}

	/**
	 * @return the critnum
	 */
	public String getCritnum() {
		return critnum;
	}

	/**
	 * @param critnum the critnum to set
	 */
	public void setCritnum(String critnum) {
		this.critnum = critnum;
	}

	/**
     * Gets the input value for this FormulaVariableVariable_dataCode.
     * 
     * @return input
     */
    public FormulaVariableVariable_dataCodeInput getInput() {
        return input;
    }

    /**
     * Sets the input value for this FormulaVariableVariable_dataCode.
     * 
     * @param input
     */
    public void setInput(FormulaVariableVariable_dataCodeInput input) {
        this.input = input;
    }

    /**
	 * @return the codeline
	 */
	public String[] getCodeline() {
		return codeline;
	}

	/**
	 * @param codeline the codeline to set
	 */
	public void setCodeline(String[] codeline) {
		this.codeline = codeline;
	}	

	/**
	 * @return the parameters
	 */
	public CodeListParameters getParameters() {
		return parameters;
	}

	/**
	 * @param parameters the parameters to set
	 */
	@XmlElement(name = "Parameters")
	public void setParameters(CodeListParameters parameters) {
		this.parameters = parameters;
	}

	/**
	 * @return the criteria
	 */
	public CodeListCrit[] getCriteria() {
		return criteria;
	}

	/**
	 * @param criteria the criteria to set
	 */
	@XmlElementWrapper(name = "Criteria")
	@XmlElement(name = "Crit")
	public void setCriteria(CodeListCrit[] criteria) {
		this.criteria = criteria;
	}
	
	private void setCriteria(int i, CodeListCrit codeListCrit) {
		this.criteria[i] = codeListCrit;
		
	}

	/**
	 * @return the tableType
	 */
	public String getTableType() {
		return tableType;
	}

	/**
	 * @param tableType the tableType to set
	 */
	public void setTableType(String tableType) {
		this.tableType = tableType;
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
            ((this.id==null && other.getId()==null) || 
             (this.id!=null &&
              this.id.equals(other.getId()))) &&
            ((this.output==null && other.getOutput()==null) || 
             (this.output!=null &&
              this.output.equals(other.getOutput()))) &&
            ((this.type==null && other.getType()==null) || 
             (this.type!=null &&
              this.type.equals(other.getType()))) &&
           ((this.tableType==null && other.getTableType()==null) || 
            (this.tableType!=null &&
             this.tableType.equals(other.getTableType()))) &&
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
        if (getId() != null) {
            _hashCode += getId().hashCode();
        }
        if (getMeth_name() != null) {
            _hashCode += getMeth_name().hashCode();
        }
        if (getOutput() != null) {
            _hashCode += getOutput().hashCode();
        }
        if (getType() != null) {
            _hashCode += getType().hashCode();
        }
        if (getTableType() != null) {
            _hashCode += getTableType().hashCode();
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
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", "CodeList"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("meth_name");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "meth_name"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("id");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "id"));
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
//        elemField.setFieldName("critnum");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "critnum"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("criteria");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "Criteria"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">CodeList>Criteria>Crit"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "Crit"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("tableID");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "tableID"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("input");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "input"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">CodeList>input"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("codeline");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "codeline"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setMaxOccursUnbounded(true);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("parameters");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "Parameters"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">CodeList>Parameters"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("tableType");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "tableType"));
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
		FormulaVariableVariable_dataCode code = (FormulaVariableVariable_dataCode)super.clone();
		if (input != null)
			code.setInput((FormulaVariableVariable_dataCodeInput)input.clone());
		else
			code.setInput(null);
		
		if (parameters != null)
			code.setParameters((CodeListParameters)parameters.clone());
		else
			code.setParameters(null);
		
		if (criteria != null) {
			code.setCriteria(criteria.clone());
			for (int i = 0; i < criteria.length; i++) {
				if (criteria[i] != null)
					code.setCriteria(i, (CodeListCrit)(criteria[i].clone()));
			}
		} else
			code.setCriteria(null);
		
		return code;
	}

}
