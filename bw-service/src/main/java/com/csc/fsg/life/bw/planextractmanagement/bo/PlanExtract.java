/*Modifications: T0180*/
package com.csc.fsg.life.bw.planextractmanagement.bo;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import com.csc.fsg.life.bw.arch.bo.BWBaseBusinessObject;
import com.csc.fsg.life.bw.arch.bo.UserAuthRequest;

@XmlRootElement(name = "TXLife")
public class PlanExtract extends BWBaseBusinessObject implements java.io.Serializable {

	private UserAuthRequest userAuthRequest;
    private PlanExtractRequest planExtractRequest;
    private PlanExtractResponse planExtractResponse;
    private String tXLifeTest;

    public PlanExtract() {
    	tXLifeTest = "no";
    }

    /**
     * Gets the userAuthRequest value for this PlanExtract.
     * 
     * @return userAuthRequest
     */
    public UserAuthRequest getUserAuthRequest() {
        return userAuthRequest;
    }

    /**
     * Sets the userAuthRequest value for this PlanExtract.
     * 
     * @param userAuthRequest
     */
    @XmlElement(name = "UserAuthRequest")
    public void setUserAuthRequest(UserAuthRequest userAuthRequest) {
        this.userAuthRequest = userAuthRequest;
    }

    /**
     * Gets the PlanExtractRequest value for this PlanExtract.
     * 
     * @return PlanExtractRequest
     */
    public PlanExtractRequest getPlanExtractRequest() {
        return planExtractRequest;
    }

    /**
     * Sets the PlanExtractRequest value for this PlanExtract.
     * 
     * @param PlanExtractRequest
     */
    @XmlElement(name = "TXLifeRequest")
    public void setPlanExtractRequest(PlanExtractRequest PlanExtractRequest) {
        this.planExtractRequest = PlanExtractRequest;
    }

    /**
     * Gets the PlanExtractResponse value for this PlanExtract.
     * 
     * @return PlanExtractResponse
     */
    public PlanExtractResponse getPlanExtractResponse() {
        return planExtractResponse;
    }

    /**
     * Sets the planExtractResponse value for this PlanExtract.
     * 
     * @param planExtractResponse
     */
    @XmlElement(name = "TXLifeResponse")
    public void setPlanExtractResponse(PlanExtractResponse planExtractResponse) {
        this.planExtractResponse = planExtractResponse;
    }

    /**
     * Gets the tXLifeTest value for this PlanExtract.
     * 
     * @return tXLifeTest
     */
    public String getTXLifeTest() {
        return tXLifeTest;
    }

    /**
     * Sets the tXLifeTest value for this PlanExtract.
     * 
     * @param tXLifeTest
     */
    public void setTXLifeTest(String tXLifeTest) {
        this.tXLifeTest = tXLifeTest;
    }

    private Object __equalsCalc = null;
    public synchronized boolean equals(Object obj) {
        if (!(obj instanceof PlanExtract)) return false;
        PlanExtract other = (PlanExtract) obj;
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
            ((this.planExtractRequest==null && other.getPlanExtractRequest()==null) || 
             (this.planExtractRequest!=null &&
              this.planExtractRequest.equals(other.getPlanExtractRequest()))) &&
            ((this.planExtractResponse==null && other.getPlanExtractResponse()==null) || 
             (this.planExtractResponse!=null &&
              this.planExtractResponse.equals(other.getPlanExtractResponse()))) &&
            ((this.tXLifeTest==null && other.getTXLifeTest()==null) || 
             (this.tXLifeTest!=null &&
              this.tXLifeTest.equals(other.getTXLifeTest())));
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
        if (getUserAuthRequest() != null) {
            _hashCode += getUserAuthRequest().hashCode();
        }
        if (getPlanExtractRequest() != null) {
            _hashCode += getPlanExtractRequest().hashCode();
        }
        if (getPlanExtractResponse() != null) {
            _hashCode += getPlanExtractResponse().hashCode();
        }
        if (getTXLifeTest() != null) {
            _hashCode += getTXLifeTest().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(PlanExtract.class, true);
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
//        elemField.setFieldName("planExtractRequest");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "TXLifeRequest"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>TXLife>TXLifeRequest"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("planExtractResponse");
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
