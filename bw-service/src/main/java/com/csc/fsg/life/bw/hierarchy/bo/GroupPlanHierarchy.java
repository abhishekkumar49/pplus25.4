/*Modifications: T0180*/
package com.csc.fsg.life.bw.hierarchy.bo;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

import com.csc.fsg.life.bw.arch.bo.BWBaseBusinessObject;
import com.csc.fsg.life.bw.arch.bo.UserAuthRequest;

@XmlRootElement(name = "TXLife")
public class GroupPlanHierarchy  extends BWBaseBusinessObject implements java.io.Serializable {
	
    private UserAuthRequest userAuthRequest;
    private GroupPlanHierarchyRequest groupPlanHierarchyRequest;
    private GroupPlanHierarchyResponse groupPlanHierarchyResponse;
    private String tXLifeTest;
    
    public GroupPlanHierarchy() {
    	tXLifeTest = "no";
    }

    /**
     * Gets the userAuthRequest value for this GroupPlanHierarchy.
     * 
     * @return userAuthRequest
     */
    public UserAuthRequest getUserAuthRequest() {
        return userAuthRequest;
    }

    /**
     * Sets the userAuthRequest value for this GroupPlanHierarchy.
     * 
     * @param userAuthRequest
     */
    @XmlElement(name = "UserAuthRequest")
    public void setUserAuthRequest(UserAuthRequest userAuthRequest) {
        this.userAuthRequest = userAuthRequest;
    }

    /**
     * Gets the groupPlanHierarchyRequest value for this GroupPlanHierarchy.
     * 
     * @return groupPlanHierarchyRequest
     */
    public GroupPlanHierarchyRequest getGroupPlanHierarchyRequest() {
        return groupPlanHierarchyRequest;
    }

    /**
     * Sets the groupPlanHierarchyRequest value for this GroupPlanHierarchy.
     * 
     * @param groupPlanHierarchyRequest
     */
    @XmlElement(name = "TXLifeRequest")
    public void setGroupPlanHierarchyRequest(GroupPlanHierarchyRequest groupPlanHierarchyRequest) {
        this.groupPlanHierarchyRequest = groupPlanHierarchyRequest;
    }

    /**
     * Gets the groupPlanHierarchyResponse value for this GroupPlanHierarchy.
     * 
     * @return groupPlanHierarchyResponse
     */
    public GroupPlanHierarchyResponse getGroupPlanHierarchyResponse() {
        return groupPlanHierarchyResponse;
    }

    /**
     * Sets the groupPlanHierarchyResponse value for this GroupPlanHierarchy.
     * 
     * @param groupPlanHierarchyResponse
     */
    @XmlElement(name = "TXLifeResponse")
    public void setGroupPlanHierarchyResponse(GroupPlanHierarchyResponse groupPlanHierarchyResponse) {
        this.groupPlanHierarchyResponse = groupPlanHierarchyResponse;
    }

    /**
     * Gets the tXLifeTest value for this GroupPlanHierarchy.
     * 
     * @return tXLifeTest
     */
    public String getTXLifeTest() {
        return tXLifeTest;
    }

    /**
     * Sets the tXLifeTest value for this GroupPlanHierarchy.
     * 
     * @param tXLifeTest
     */
    public void setTXLifeTest(String tXLifeTest) {
        this.tXLifeTest = tXLifeTest;
    }

    private Object __equalsCalc = null;
    public synchronized boolean equals(Object obj) {
        if (!(obj instanceof GroupPlanHierarchy)) return false;
        GroupPlanHierarchy other = (GroupPlanHierarchy) obj;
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
            ((this.groupPlanHierarchyRequest==null && other.getGroupPlanHierarchyRequest()==null) || 
             (this.groupPlanHierarchyRequest!=null &&
              this.groupPlanHierarchyRequest.equals(other.getGroupPlanHierarchyRequest()))) &&
            ((this.groupPlanHierarchyRequest==null && other.getGroupPlanHierarchyResponse()==null) || 
             (this.groupPlanHierarchyRequest!=null &&
              this.groupPlanHierarchyRequest.equals(other.getGroupPlanHierarchyResponse()))) &&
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
        if (getGroupPlanHierarchyRequest() != null) {
            _hashCode += getGroupPlanHierarchyRequest().hashCode();
        }
        if (getGroupPlanHierarchyResponse() != null) {
            _hashCode += getGroupPlanHierarchyResponse().hashCode();
        }
        if (getTXLifeTest() != null) {
            _hashCode += getTXLifeTest().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(GroupPlanHierarchy.class, true);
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
//        elemField.setFieldName("groupPlanHierarchyRequest");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "TXLifeRequest"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>TXLife>TXLifeRequest"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("groupPlanHierarchyResponse");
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
