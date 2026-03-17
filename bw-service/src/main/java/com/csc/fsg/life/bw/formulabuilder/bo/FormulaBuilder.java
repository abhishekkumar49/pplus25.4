/*Modifications: T0180*/
package com.csc.fsg.life.bw.formulabuilder.bo;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

import com.csc.fsg.life.bw.arch.bo.BWBaseBusinessObject;
import com.csc.fsg.life.bw.arch.bo.UserAuthRequest;

@XmlRootElement(name = "TXLife")
@XmlType(propOrder = {"userAuthRequest", "formulaRequest", "formulaResponse", "rollback"})
public class FormulaBuilder extends BWBaseBusinessObject {
    private UserAuthRequest userAuthRequest;
    private FormulaBuilderRequest formulaRequest;
    private FormulaBuilderResponse formulaResponse;
    private String rollback;     

    public FormulaBuilder() {
    	rollback = "no";
    }
    
    /**
     * Gets the userAuthRequest value for this FormulaBuilder.
     * 
     * @return userAuthRequest
     */
    public UserAuthRequest getUserAuthRequest() {
        return userAuthRequest;
    }

    /**
     * Sets the userAuthRequest value for this FormulaBuilder.
     * 
     * @param userAuthRequest
     */
    @XmlElement(name = "UserAuthRequest")
    public void setUserAuthRequest(UserAuthRequest userAuthRequest) {
        this.userAuthRequest = userAuthRequest;
    }

    /**
     * Gets the FormulaBuilderRequest value for this FormulaBuilder.
     * 
     * @return FormulaBuilderRequest
     */
    public FormulaBuilderRequest getFormulaRequest() {
        return formulaRequest;
    }

    /**
     * Sets the FormulaBuilderRequest value for this FormulaBuilder.
     * 
     * @param FormulaBuilderRequest
     */
    @XmlElement(name = "TXLifeRequest")
    public void setFormulaRequest(FormulaBuilderRequest formulaRequest) {
        this.formulaRequest = formulaRequest;
    }

    /**
     * Gets the FormulaBuilderResponse value for this FormulaBuilder.
     * 
     * @return FormulaBuilderResponse
     */
    public FormulaBuilderResponse getFormulaResponse() {
        return formulaResponse;
    }

    /**
     * Sets the FormulaBuilderResponse value for this FormulaBuilder.
     * 
     * @param FormulaBuilderResponse
     */
    @XmlElement(name = "TXLifeResponse")
    public void setFormulaResponse(FormulaBuilderResponse formulaResponse) {
        this.formulaResponse = formulaResponse;
    }    

	/**
	 * @return the rollback
	 */
	public String getRollback() {
		return rollback;
	}

	/**
	 * @param rollback the rollback to set
	 */
	@XmlElement(name = "tXLifeTest")
	public void setRollback(String rollback) {
		this.rollback = rollback;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((formulaRequest == null) ? 0 : formulaRequest.hashCode());
		result = prime * result
				+ ((formulaResponse == null) ? 0 : formulaResponse.hashCode());
		result = prime * result
				+ ((rollback == null) ? 0 : rollback.hashCode());
		result = prime * result
				+ ((userAuthRequest == null) ? 0 : userAuthRequest.hashCode());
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
		if (!(obj instanceof FormulaBuilder))
			return false;
		FormulaBuilder other = (FormulaBuilder) obj;
		if (formulaRequest == null) {
			if (other.formulaRequest != null)
				return false;
		} else if (!formulaRequest.equals(other.formulaRequest))
			return false;
		if (formulaResponse == null) {
			if (other.formulaResponse != null)
				return false;
		} else if (!formulaResponse.equals(other.formulaResponse))
			return false;
		if (rollback == null) {
			if (other.rollback != null)
				return false;
		} else if (!rollback.equals(other.rollback))
			return false;
		if (userAuthRequest == null) {
			if (other.userAuthRequest != null)
				return false;
		} else if (!userAuthRequest.equals(other.userAuthRequest))
			return false;
		return true;
	}
    
//    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(FormulaBuilder.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">TXLife"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("userAuthRequest");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "UserAuthRequest"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>TXLife>UserAuthRequest"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("formulaRequest");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "TXLifeRequest"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>TXLife>TXLifeRequest"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("formulaResponse");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "TXLifeResponse"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>TXLife>TXLifeResponse"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("TXLifeTest");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "tXLifeTest"));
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
