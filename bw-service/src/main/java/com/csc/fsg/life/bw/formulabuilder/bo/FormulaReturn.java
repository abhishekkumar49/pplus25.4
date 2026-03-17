/*Modifications: T0180*/
package com.csc.fsg.life.bw.formulabuilder.bo;

import java.util.List;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;

@XmlRootElement(name = "FormulaReturn")
public class FormulaReturn  implements java.io.Serializable {
	private ReturnVariable[] returnVariable;
    private Formula formula;   
    private List<Type> type;
    private FormulaList formulaList;
    private String error_message;
    private String error_string;
    private ReturnDomain[] returnDomain;    
    private List<FlowType> flowtype;
    private GenericType[] genericTypes;
    private Context[] contexts;
    private Operator[] operators;
    private Visibility[] visibilityType;
    private AccessType[] accessType;
    private EvalType[] evalTypes;
    
    private boolean changeIndicator;      

    /**
     * Gets the returnVariable value for this FormulaReturn.
     * 
     * @return returnVariable
     */
    public ReturnVariable[] getReturnVariable() {
        return returnVariable;
    }

    /**
     * Sets the returnVariable value for this FormulaReturn.
     * 
     * @param returnVariable
     */
    @XmlElement(name = "ReturnVariable")
    public void setReturnVariable(ReturnVariable[] returnVariable) {
        this.returnVariable = returnVariable;
    }

    public ReturnVariable getReturnVariable(int i) {
        return this.returnVariable[i];
    }

    public void setReturnVariable(int i, ReturnVariable _value) {
        this.returnVariable[i] = _value;
    } 
  
    public Type getType(int i) {
        return this.type.get(i);
    }

    public void setType(int i, Type _value) {
        this.type.set(i, _value);
    }
    
    /**
	 * @return the type
	 */
	public List<Type> getType() {		
		return type;
	}

	/**
	 * @param type the type to set
	 */
	@XmlElementWrapper(name = "Types")
	@XmlElement(name = "Type")
	public void setType(List<Type> type) {
		this.type = type;
	}

	/**
     * Gets the formulaList value for this FormulaReturn.
     * 
     * @return formulaList
     */
    public FormulaList getFormulaList() {
        return formulaList;
    }
   
    /**
     * Sets the formulaList value for this FormulaReturn.
     * 
     * @param formulaList
     */
    @XmlElement(name = "FormulaList")
    public void setFormulaList(FormulaList formulaList) {
        this.formulaList = formulaList;
    }
   
    /**
	 * @return the formula
	 */
	public Formula getFormula() {
		return formula;
	}

	/**
	 * @param formula the formula to set
	 */	
	@XmlElement(name = "Formula")
	public void setFormula(Formula formula) {
		this.formula = formula;
	}
	
	 /**
     * Gets the returnVariable2 value for this FormulaReturn.
     * 
     * @return returnVariable
     */
    public ReturnVariable[] getReturnVariable2() {
        return returnVariable;
    }

    /**
     * Gets the error_message value for this FormulaReturn.
     * 
     * @return error_message
     */
    public java.lang.String getError_message() {
        return error_message;
    }

    /**
     * Sets the error_message value for this FormulaReturn.
     * 
     * @param error_message
     */
    public void setError_message(java.lang.String error_message) {
        this.error_message = error_message;
    }

    /**
     * Gets the error_string value for this FormulaReturn.
     * 
     * @return error_string
     */
    public String getError_string() {
        return error_string;
    }

    /**
     * Sets the error_string value for this FormulaReturn.
     * 
     * @param error_string
     */
    public void setError_string(java.lang.String error_string) {
        this.error_string = error_string;
    }
    
    /**
     * Gets the returnDomain value for this FormulaReturn.
     * 
     * @return returnDomain
     */
    public ReturnDomain[] getReturnDomain() {
        return returnDomain;
    }

    /**
     * Sets the returnDomain value for this FormulaReturn.
     * 
     * @param returnDomain
     */
    @XmlElement(name = "ReturnDomain")
    public void setReturnDomain(ReturnDomain[] returnDomain) {
        this.returnDomain = returnDomain;
    }

    public ReturnDomain getReturnDomain(int i) {
        return this.returnDomain[i];
    }

    public void setReturnDomain(int i, ReturnDomain _value) {
        this.returnDomain[i] = _value;
    }
    
    public FlowType getFlowtypeArray(int i) {
        return this.flowtype.get(i);
    }

    public void setFlowtypeArray(int i, FlowType _value) {
        this.flowtype.set(i, _value);
    }

    /**
	 * @return the flowtype
	 */
	public List<FlowType> getFlowtype() {		
		return flowtype;
	}

	/**
	 * @param flowtype the flowtype to set
	 */
	@XmlElementWrapper(name = "Flowtypes")
	@XmlElement(name = "Type")
	public void setFlowtype(List<FlowType> flowtype) {
		this.flowtype = flowtype;
	}

	/**
     * Gets the genericTypes value for this FormulaReturn.
     * 
     * @return genericTypes
     */
    public GenericType[] getGenericTypes() {
        return genericTypes;
    }

    /**
     * Sets the genericTypes value for this FormulaReturn.
     * 
     * @param genericTypes
     */
    @XmlElementWrapper(name = "GenericTypes")
    @XmlElement(name = "Type")
    public void setGenericTypes(GenericType[] genericTypes) {
        this.genericTypes = genericTypes;
    }

    /**
     * Gets the contexts value for this FormulaReturn.
     * 
     * @return contexts
     */
    public Context[] getContexts() {
        return contexts;
    }

    /**
     * Sets the contexts value for this FormulaReturn.
     * 
     * @param contexts
     */
    @XmlElementWrapper(name = "Contexts")
    @XmlElement(name = "Context")
    public void setContexts(Context[] contexts) {
        this.contexts = contexts;
    }

    /**
     * Gets the operators value for this FormulaReturn.
     * 
     * @return operators
     */
    public Operator[] getOperators() {
        return operators;
    }

    /**
     * Sets the operators value for this FormulaReturn.
     * 
     * @param operators
     */
    @XmlElementWrapper(name = "Operators")
    @XmlElement(name = "Operator")
    public void setOperators(Operator[] operators) {
        this.operators = operators;
    }

    /**
     * Gets the visibilityType value for this FormulaReturn.
     * 
     * @return visibilityType
     */
    public Visibility[] getVisibilityType() {
        return visibilityType;
    }

    /**
     * Sets the visibilityType value for this FormulaReturn.
     * 
     * @param visibilityType
     */
    @XmlElementWrapper(name = "VisibilityType")
    @XmlElement(name = "Type")
    public void setVisibilityType(Visibility[] visibilityType) {
        this.visibilityType = visibilityType;
    }

    /**
     * Gets the accessType value for this FormulaReturn.
     * 
     * @return accessType
     */
    public com.csc.fsg.life.bw.formulabuilder.bo.AccessType[] getAccessType() {
        return accessType;
    }

    /**
     * Sets the accessType value for this FormulaReturn.
     * 
     * @param accessType
     */
    @XmlElementWrapper(name = "AccessType")
    @XmlElement(name = "Type")
    public void setAccessType(com.csc.fsg.life.bw.formulabuilder.bo.AccessType[] accessType) {
        this.accessType = accessType;
    }
    
	/**
	 * @return the evalTypes
	 */
	public EvalType[] getEvalTypes() {
		return evalTypes;
	}

	/**
	 * @param evalTypes the evalTypes to set
	 */
	@XmlElementWrapper(name = "EvalTypes")
	@XmlElement(name = "EvalType")
	public void setEvalTypes(EvalType[] evalTypes) {
		this.evalTypes = evalTypes;
	}

	/**
	 * @return the changeIndicator
	 */
	public boolean isChangeIndicator() {
		return changeIndicator;
	}

	/**
	 * @param changeIndicator the changeIndicator to set
	 */
	@XmlTransient
	public void setChangeIndicator(boolean changeIndicator) {
		this.changeIndicator = changeIndicator;
	}	
	
    
    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(FormulaReturn.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>TXLife>TXLifeResponse>FormulaReturn"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("returnVariable");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "ReturnVariable"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>FormulaReturn>ReturnVariable"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("formula");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "Formula"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>FormulaReturn>Formula"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("type");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "Types"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeResponse>FormulaReturn>Types>Type"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "Type"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("formulaList");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "FormulaList"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeResponse>FormulaReturn>FormulaList"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("error_message");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "error_message"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("error_string");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "error_string"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("returnDomain");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "ReturnDomain"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>FormulaReturn>ReturnDomain"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("flowtype");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "Flowtypes"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeResponse>FormulaReturn>Flowtypes>Type"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "Type"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("genericTypes");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "GenericTypes"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeResponse>FormulaReturn>GenericTypes>Type"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "Type"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("contexts");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "Contexts"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeResponse>FormulaReturn>Contexts>Context"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "Context"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("operators");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "Operators"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeResponse>FormulaReturn>Operators>Operator"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "Operator"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("visibilityType");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "VisibilityType"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeResponse>FormulaReturn>VisibilityType>Type"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "Type"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("accessType");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "AccessType"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeResponse>FormulaReturn>AccessType>Type"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "Type"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("evalTypes");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "EvalTypes"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeResponse>FormulaReturn>EvalTypes>EvalType"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "EvalType"));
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
