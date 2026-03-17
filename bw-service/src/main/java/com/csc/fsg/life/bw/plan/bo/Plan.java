/*Modifications: T0180*/
package com.csc.fsg.life.bw.plan.bo;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;

import com.csc.fsg.life.bw.arch.bo.BWBaseBusinessObject;
import com.csc.fsg.life.bw.arch.bo.UserAuthRequest;


@XmlRootElement(name = "TXLife")
public class Plan extends BWBaseBusinessObject {	
    private UserAuthRequest userAuthRequest;   
    private PlanRequest planRequest;    
    private PlanResponse planResponse;
   
    private String rollback;

    public Plan() {
    	rollback = "no";
    }

    public Plan(
           UserAuthRequest userAuthRequest,
           PlanRequest planRequest,
           PlanResponse planResponse,
           String rollback) {
           this.userAuthRequest = userAuthRequest;
           this.planRequest = planRequest;
           this.planResponse = planResponse;
           this.rollback = rollback;
    }

    /**
     * Gets the userAuthRequest value for this Plan.
     * 
     * @return userAuthRequest
     */
    public UserAuthRequest getUserAuthRequest() {
        return userAuthRequest;
    }

    /**
     * Sets the userAuthRequest value for this Plan.
     * 
     * @param userAuthRequest
     */
    @XmlElement(name = "UserAuthRequest")
    public void setUserAuthRequest(UserAuthRequest userAuthRequest) {
        this.userAuthRequest = userAuthRequest;
    }

    /**
     * Gets the planRequest value for this Plan.
     * 
     * @return planRequest
     */
    public PlanRequest getPlanRequest() {
        return planRequest;
    }

    /**
     * Sets the planRequest value for this Plan.
     * 
     * @param planRequest
     */
    @XmlElement(name = "TXLifeRequest")
    public void setPlanRequest(PlanRequest planRequest) {
        this.planRequest = planRequest;
    }

    /**
     * Gets the PlanResponse value for this Plan.
     * 
     * @return planResponse
     */
    public PlanResponse getPlanResponse() {
        return planResponse;
    }

    /**
     * Sets the planResponse value for this Plan.
     * 
     * @param planResponse
     */
    @XmlElement(name = "TXLifeResponse")
    public void setPlanResponse(PlanResponse planResponse) {
        this.planResponse = planResponse;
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

	@XmlTransient
    private Object __equalsCalc = null;
    public synchronized boolean equals(Object obj) {
        if (!(obj instanceof Plan)) return false;
        Plan other = (Plan) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.userAuthRequest==null && other.getUserAuthRequest()==null) || 
             (this.userAuthRequest!=null &&
              this.userAuthRequest.equals(other.getUserAuthRequest()))) &&
            ((this.planRequest==null && other.getPlanRequest()==null) || 
             (this.planRequest!=null &&
              this.planRequest.equals(other.getPlanRequest()))) &&
            ((this.planResponse==null && other.getPlanResponse()==null) || 
             (this.planResponse!=null &&
              this.planResponse.equals(other.getPlanResponse()))) &&
            ((this.rollback==null && other.getRollback()==null) || 
             (this.rollback!=null &&
              this.rollback.equals(other.getRollback())));
        __equalsCalc = null;
        return _equals;
    }

    @XmlTransient
    private boolean __hashCodeCalc = false;
    public synchronized int hashCode() {
        if (__hashCodeCalc) {
            return 0;
        }
        __hashCodeCalc = true;
        int _hashCode = 1;
        if (getUserAuthRequest() != null) {
            _hashCode += getUserAuthRequest().hashCode();
        }
        if (getPlanRequest() != null) {
            _hashCode += getPlanRequest().hashCode();
        }
        if (getPlanResponse() != null) {
            _hashCode += getPlanResponse().hashCode();
        }
        if (getRollback() != null) {
            _hashCode += getRollback().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(Plan.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">TXLife"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("userAuthRequest");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "UserAuthRequest"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>TXLife>UserAuthRequest"));
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("planRequest");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "TXLifeRequest"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>TXLife>TXLifeRequest"));
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("planResponse");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "TXLifeResponse"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>TXLife>TXLifeResponse"));
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("rollback");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "tXLifeTest"));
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
