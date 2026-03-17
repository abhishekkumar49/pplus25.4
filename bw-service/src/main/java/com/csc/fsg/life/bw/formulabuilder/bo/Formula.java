/*Modifications: T0180*/
package com.csc.fsg.life.bw.formulabuilder.bo;

import java.util.Arrays;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "formula")
public class Formula implements java.io.Serializable, Cloneable{
	private Formula[] formulaData;
    private String id;
    private String label;
    private String rights;
    private FormulaRightsList formulaRightsList;
    private String code;
    private String[] codeList;
    private String template;
    private FormulaVariable variable;  
    private FormulaNotes formulaNotes;
    private String formulainterface;	

	/**
	 * @return the formulaRightsList
	 */
	public FormulaRightsList getFormulaRightsList() {
		return formulaRightsList;
	}

	/**
	 * @param formulaRightsList the formulaRightsList to set
	 */
	@XmlElement(name = "RightsList")
	public void setFormulaRightsList(FormulaRightsList formulaRightsList) {
		this.formulaRightsList = formulaRightsList;
	}

	/**
     * Gets the id value for this Formula.
     * 
     * @return id
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the id value for this Formula.
     * 
     * @param id
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Gets the label value for this Formula.
     * 
     * @return label
     */
    public String getLabel() {
        return label;
    }

    /**
     * Sets the label value for this Formula.
     * 
     * @param label
     */
    public void setLabel(String label) {
        this.label = label;
    }

    /**
     * Gets the rights value for this Formula.
     * 
     * @return rights
     */
    public String getRights() {
        return rights;
    }

    /**
     * Sets the rights value for this Formula.
     * 
     * @param rights
     */
    public void setRights(String rights) {
        this.rights = rights;
    }

    /**
     * Gets the code value for this Formula.
     * 
     * @return code
     */
    public String getCode() {
        return code;
    }

    /**
     * Sets the code value for this Formula.
     * 
     * @param code
     */
    public void setCode(String code) {
        this.code = code;
    }

    /**
     * Gets the codeList value for this Formula.
     * 
     * @return codeList
     */
    public String[] getCodeList() {
        return codeList;
    }

    /**
     * Sets the codeList value for this Formula.
     * 
     * @param codeList
     */
    @XmlElementWrapper(name = "CodeList")
    @XmlElement(name = "codeline")
    public void setCodeList(String[] codeList) {
        this.codeList = codeList;
    }

    /**
     * Gets the template value for this Formula.
     * 
     * @return template
     */
    public String getTemplate() {
        return template;
    }

    /**
     * Sets the template value for this Formula.
     * 
     * @param template
     */
    public void setTemplate(String template) {
        this.template = template;
    }

    /**
     * Gets the variable value for this Formula.
     * 
     * @return variable
     */
    public FormulaVariable getVariable() {
        return variable;
    }

    /**
     * Sets the variable value for this Formula.
     * 
     * @param variable
     */
    public void setVariable(FormulaVariable variable) {
        this.variable = variable;
    }
    
   /**
	 * @return the formulaData
	 */
	public Formula[] getFormulaData() {
		return formulaData;
	}

	/**
	 * @param formulaData the formulaData to set
	 */
	@XmlElement(name = "formula_data")
	public void setFormulaData(Formula[] formulaData) {
		this.formulaData = formulaData;
	}	
	
	/**
	 * @return the formulaNotes
	 */
	public FormulaNotes getFormulaNotes() {
		return formulaNotes;
	}

	/**
	 * @param formulaNotes the formulaNotes to set
	 */
	@XmlElement(name = "Notes")
	public void setFormulaNotes(FormulaNotes formulaNotes) {
		this.formulaNotes = formulaNotes;
	}

	/**
	 * @return the formulainterface
	 */
	public String getFormulainterface() {
		return formulainterface;
	}

	/**
	 * @param formulainterface the formulainterface to set
	 */
	public void setFormulainterface(String formulainterface) {
		this.formulainterface = formulainterface;
	}
    
    /* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((code == null) ? 0 : code.hashCode());
		result = prime * result + Arrays.hashCode(codeList);
		result = prime * result + Arrays.hashCode(formulaData);
		result = prime * result + formulaNotes.hashCode();
		result = prime
				* result
				+ ((formulaRightsList == null) ? 0 : formulaRightsList
						.hashCode());
		result = prime
				* result
				+ ((formulainterface == null) ? 0 : formulainterface.hashCode());
		result = prime * result + ((id == null) ? 0 : id.hashCode());
		result = prime * result + ((label == null) ? 0 : label.hashCode());
		result = prime * result + ((rights == null) ? 0 : rights.hashCode());
		result = prime * result
				+ ((template == null) ? 0 : template.hashCode());
		result = prime * result
				+ ((variable == null) ? 0 : variable.hashCode());
		return result;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#equals(java.lang.Object)
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (!(obj instanceof Formula))
			return false;
		Formula other = (Formula) obj;
		if (code == null) {
			if (other.code != null)
				return false;
		} else if (!code.equals(other.code))
			return false;
		if (!Arrays.equals(codeList, other.codeList))
			return false;
		if (!Arrays.equals(formulaData, other.formulaData))
			return false;
		if (!formulaNotes.equals(other.formulaNotes))
			return false;
		if (formulaRightsList == null) {
			if (other.formulaRightsList != null)
				return false;
		} else if (!formulaRightsList.equals(other.formulaRightsList))
			return false;
		if (formulainterface == null) {
			if (other.formulainterface != null)
				return false;
		} else if (!formulainterface.equals(other.formulainterface))
			return false;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		if (label == null) {
			if (other.label != null)
				return false;
		} else if (!label.equals(other.label))
			return false;
		if (rights == null) {
			if (other.rights != null)
				return false;
		} else if (!rights.equals(other.rights))
			return false;
		if (template == null) {
			if (other.template != null)
				return false;
		} else if (!template.equals(other.template))
			return false;
		if (variable == null) {
			if (other.variable != null)
				return false;
		} else if (!variable.equals(other.variable))
			return false;
		return true;
	}

	/**
   	 * To create the clone of the current object.
   	 * 
   	 * @return Cloned object.
   	 * 
   	 * @throws CloneNotSupportedException
   	 *             If there is an exception during cloning.
   	 */
       public Object clone() throws CloneNotSupportedException {
       	Formula newFormula = (Formula)super.clone();
   		if (codeList != null)
   			newFormula.setCodeList(codeList.clone());
   		else
   			newFormula.setCodeList(null);
   		if (formulaData != null) {
   			newFormula.setFormulaData(formulaData.clone());
   			for (int i = 0; i < formulaData.length; i++) {
   				newFormula.getFormulaData()[i] = (Formula)(formulaData[i].clone());
   			}
   		} else {
   			newFormula.setFormulaData(null);
   		}   		
   		if (formulaNotes != null) {
   			newFormula.setFormulaNotes((FormulaNotes) formulaNotes.clone());
   		} else {
   			newFormula.setFormulaNotes(null);
   		}
   		if (variable != null)
   			newFormula.setVariable((FormulaVariable)variable.clone());
   		else
   			newFormula.setVariable(null);
   		return newFormula;
   	}
     // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(Formula.class, true);
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", "formula"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("id");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "id"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("formulaData");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "formula_data"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", "formula"));
//        elemField.setMinOccurs(0);
//        elemField.setMaxOccursUnbounded(true);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);  
//        
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("label");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "label"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("formulaRightsList");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "RightsList"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">formula>RightsList"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);  
//        
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("rights");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "rights"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//      
//         elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("codeList");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "CodeList"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "codeline"));
//        typeDesc.addFieldDesc(elemField);
//
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("template");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "template"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("variable");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "variable"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">formula>variable"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("formulainterface");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "formulainterface"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);        
//        
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("formulaNotes");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "Notes"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">formula>Notes>Note"));
//        elemField.setMinOccurs(0);
//        elemField.setMaxOccursUnbounded(true);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("formulainterface");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "formulainterface"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//      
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
