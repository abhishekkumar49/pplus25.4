/*Modifications: T0180*/
package com.csc.fsg.life.bw.formulabuilder.bo;

import java.util.Arrays;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

import com.csc.fsg.life.bw.arch.bo.LoginResponse;

@XmlRootElement(name = "TXLifeResponse")
public class FormulaBuilderResponse extends LoginResponse implements java.io.Serializable {
    private FormulaReturn formulaReturn;
    private String error_message;
    private String status;
    private ReturnDomain[] returnDomain;
    private ErrorList[] errorList;   

    /**
     * Gets the formulaReturn value for this FormulaBuilderResponse.
     * 
     * @return formulaReturn
     */
    public com.csc.fsg.life.bw.formulabuilder.bo.FormulaReturn getFormulaReturn() {
        return formulaReturn;
    }

    /**
     * Sets the formulaReturn value for this FormulaBuilderResponse.
     * 
     * @param formulaReturn
     */
    @XmlElement(name = "FormulaReturn")
    public void setFormulaReturn(com.csc.fsg.life.bw.formulabuilder.bo.FormulaReturn formulaReturn) {
        this.formulaReturn = formulaReturn;
    }

    /**
	 * @return the error_message
	 */
	public String getError_message() {
		return error_message;
	}

	/**
	 * @param error_message the error_message to set
	 */
	public void setError_message(String error_message) {
		this.error_message = error_message;
	}

	 /**
     * Gets the returnDomain value for this FormulaBuilderResponseFormulaReturn.
     * 
     * @return returnDomain
     */
    public ReturnDomain[] getReturnDomain() {
        return returnDomain;
    }

    /**
     * Sets the returnDomain value for this FormulaBuilderResponse.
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
    
	/**
	 * @return the errorList
	 */
	public ErrorList[] getErrorList() {
		return errorList;
	}

	/**
	 * @param errorList the errorList to set
	 */
	@XmlElement(name = "ErrorList")
	public void setErrorList(ErrorList[] errorList) {
		this.errorList = errorList;
	}

	/**
	 * @return the status
	 */
	public String getStatus() {
		return status;
	}

	/**
	 * @param status the status to set
	 */
	public void setStatus(String status) {
		this.status = status;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result + Arrays.hashCode(errorList);
		result = prime * result
				+ ((error_message == null) ? 0 : error_message.hashCode());
		result = prime * result
				+ ((formulaReturn == null) ? 0 : formulaReturn.hashCode());
		result = prime * result + Arrays.hashCode(returnDomain);
		result = prime * result + ((status == null) ? 0 : status.hashCode());
		return result;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#equals(java.lang.Object)
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!super.equals(obj))
			return false;
		if (!(obj instanceof FormulaBuilderResponse))
			return false;
		FormulaBuilderResponse other = (FormulaBuilderResponse) obj;
		if (!Arrays.equals(errorList, other.errorList))
			return false;
		if (error_message == null) {
			if (other.error_message != null)
				return false;
		} else if (!error_message.equals(other.error_message))
			return false;
		if (formulaReturn == null) {
			if (other.formulaReturn != null)
				return false;
		} else if (!formulaReturn.equals(other.formulaReturn))
			return false;
		if (!Arrays.equals(returnDomain, other.returnDomain))
			return false;
		if (status == null) {
			if (other.status != null)
				return false;
		} else if (!status.equals(other.status))
			return false;
		return true;
	}
	
    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(FormulaBuilderResponse.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>TXLife>TXLifeResponse"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("transRefGUID");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "transRefGUID"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("transType");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "transType"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("transSubType");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "transSubType"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("formulaReturn");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "FormulaReturn"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>TXLife>TXLifeResponse>FormulaReturn"));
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
//        elemField.setFieldName("status");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "status"));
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
//        elemField.setFieldName("errorList");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "ErrorList"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>FormulaReturn>ErrorList"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//     }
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
