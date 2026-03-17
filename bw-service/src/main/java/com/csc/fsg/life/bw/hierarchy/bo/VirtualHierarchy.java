/*Modifications: T0180*/
package com.csc.fsg.life.bw.hierarchy.bo;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

import com.csc.fsg.life.bw.arch.bo.BWBaseBusinessObject;
import com.csc.fsg.life.bw.arch.bo.UserAuthRequest;

@XmlRootElement(name = "TXLife")
public class VirtualHierarchy  extends BWBaseBusinessObject  {
	
    private UserAuthRequest userAuthRequest;
    private VirtualHierarchyRequest virtualHierarchyRequest;
    private VirtualHierarchyResponse virtualHierarchyResponse;
    private String tXLifeTest;
    
    public VirtualHierarchy() {
    	tXLifeTest = "no";
    }

    /**
     * Gets the userAuthRequest value for this VirtualHierarchy.
     * 
     * @return userAuthRequest
     */
    public UserAuthRequest getUserAuthRequest() {
        return userAuthRequest;
    }

    /**
     * Sets the userAuthRequest value for this VirtualHierarchy.
     * 
     * @param userAuthRequest
     */
    @XmlElement(name = "UserAuthRequest")
    public void setUserAuthRequest(UserAuthRequest userAuthRequest) {
        this.userAuthRequest = userAuthRequest;
    }

    /**
     * Gets the virtualHierarchyRequest value for this VirtualHierarchy.
     * 
     * @return virtualHierarchyRequest
     */
    public VirtualHierarchyRequest getVirtualHierarchyRequest() {
        return virtualHierarchyRequest;
    }

    /**
     * Sets the virtualHierarchyRequest value for this VirtualHierarchy.
     * 
     * @param virtualHierarchyRequest
     */
    @XmlElement(name = "TXLifeRequest")
    public void setVirtualHierarchyRequest(VirtualHierarchyRequest virtualHierarchyRequest) {
        this.virtualHierarchyRequest = virtualHierarchyRequest;
    }

    /**
     * Gets the virtualHierarchyResponse value for this VirtualHierarchy.
     * 
     * @return virtualHierarchyResponse
     */
    public VirtualHierarchyResponse getVirtualHierarchyResponse() {
        return virtualHierarchyResponse;
    }

    /**
     * Sets the virtualHierarchyResponse value for this VirtualHierarchy.
     * 
     * @param virtualHierarchyResponse
     */
    @XmlElement(name = "TXLifeResponse")
    public void setVirtualHierarchyResponse(VirtualHierarchyResponse virtualHierarchyResponse) {
        this.virtualHierarchyResponse = virtualHierarchyResponse;
    }

    /**
     * Gets the tXLifeTest value for this VirtualHierarchy.
     * 
     * @return tXLifeTest
     */
    public String getTXLifeTest() {
        return tXLifeTest;
    }

    /**
     * Sets the tXLifeTest value for this VirtualHierarchy.
     * 
     * @param tXLifeTest
     */
    public void setTXLifeTest(String tXLifeTest) {
        this.tXLifeTest = tXLifeTest;
    }

    private Object __equalsCalc = null;
    public synchronized boolean equals(Object obj) {
        if (!(obj instanceof VirtualHierarchy)) return false;
        VirtualHierarchy other = (VirtualHierarchy) obj;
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
            ((this.virtualHierarchyRequest==null && other.getVirtualHierarchyRequest()==null) || 
             (this.virtualHierarchyRequest!=null &&
              this.virtualHierarchyRequest.equals(other.getVirtualHierarchyRequest()))) &&
            ((this.virtualHierarchyResponse==null && other.getVirtualHierarchyResponse()==null) || 
             (this.virtualHierarchyResponse!=null &&
              this.virtualHierarchyResponse.equals(other.getVirtualHierarchyResponse()))) &&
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
        if (getVirtualHierarchyRequest() != null) {
            _hashCode += getVirtualHierarchyRequest().hashCode();
        }
        if (getVirtualHierarchyResponse() != null) {
            _hashCode += getVirtualHierarchyResponse().hashCode();
        }
        if (getTXLifeTest() != null) {
            _hashCode += getTXLifeTest().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(VirtualHierarchy.class, true);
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
//        elemField.setFieldName("virtualHierarchyRequest");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "TXLifeRequest"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>TXLife>TXLifeRequest"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("virtualHierarchyResponse");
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
