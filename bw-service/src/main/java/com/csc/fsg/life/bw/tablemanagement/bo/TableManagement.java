/*Modifications: T0180*/
package com.csc.fsg.life.bw.tablemanagement.bo;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

import com.csc.fsg.life.bw.arch.bo.BWBaseBusinessObject;
import com.csc.fsg.life.bw.arch.bo.UserAuthRequest;


@XmlRootElement(name = "TXLife")
public class TableManagement extends BWBaseBusinessObject implements java.io.Serializable  {
	
    private UserAuthRequest userAuthRequest;
    private TableRequest tableRequest;
    private TableResponse tableResponse;

    private java.lang.String tXLifeTest;

    public TableManagement() {
    	tXLifeTest = "no";
    }

    /**
     * Gets the userAuthRequest value for this TableManagement.
     * 
     * @return userAuthRequest
     */
    public UserAuthRequest getUserAuthRequest() {
        return userAuthRequest;
    }


    /**
     * Sets the userAuthRequest value for this TableManagement.
     * 
     * @param userAuthRequest
     */
    @XmlElement(name = "UserAuthRequest")
    public void setUserAuthRequest(UserAuthRequest userAuthRequest) {
        this.userAuthRequest = userAuthRequest;
    }


    /**
     * Gets the tableRequest value for this TableManagement.
     * 
     * @return tableRequest
     */
    public TableRequest getTableRequest() {
        return tableRequest;
    }


    /**
     * Sets the tableRequest value for this TableManagement.
     * 
     * @param tableRequest
     */
    @XmlElement(name = "TXLifeRequest")
    public void setTableRequest(TableRequest tableRequest) {
        this.tableRequest = tableRequest;
    }


    /**
     * Gets the tableResponse value for this TableManagement.
     * 
     * @return tableResponse
     */
    public TableResponse getTableResponse() {
        return tableResponse;
    }


    /**
     * Sets the tableResponse value for this TableManagement.
     * 
     * @param tableResponse
     */
    @XmlElement(name = "TXLifeResponse")
    public void setTableResponse(TableResponse tableResponse) {
        this.tableResponse = tableResponse;
    }


    /**
     * Gets the tXLifeTest value for this TableManagement.
     * 
     * @return tXLifeTest
     */
    public java.lang.String getTXLifeTest() {
        return tXLifeTest;
    }


    /**
     * Sets the tXLifeTest value for this TableManagement.
     * 
     * @param tXLifeTest
     */
    public void setTXLifeTest(java.lang.String tXLifeTest) {
        this.tXLifeTest = tXLifeTest;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof TableManagement)) return false;
        TableManagement other = (TableManagement) obj;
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
            ((this.tableRequest==null && other.getTableRequest()==null) || 
             (this.tableRequest!=null &&
              this.tableRequest.equals(other.getTableRequest()))) &&
            ((this.tableResponse==null && other.getTableResponse()==null) || 
             (this.tableResponse!=null &&
              this.tableResponse.equals(other.getTableResponse()))) &&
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
        if (getTableRequest() != null) {
            _hashCode += getTableRequest().hashCode();
        }
        if (getTableResponse() != null) {
            _hashCode += getTableResponse().hashCode();
        }
        if (getTXLifeTest() != null) {
            _hashCode += getTXLifeTest().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(TableManagement.class, true);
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
//        elemField.setFieldName("tableRequest");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "TXLifeRequest"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>TXLife>TXLifeRequest"));
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("tableResponse");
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
//           java.lang.String mechType, 
//           java.lang.Class _javaType,  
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
//           java.lang.String mechType, 
//           java.lang.Class _javaType,  
//           javax.xml.namespace.QName _xmlType) {
//        return 
//          new  org.apache.axis.encoding.ser.BeanDeserializer(
//            _javaType, _xmlType, typeDesc);
//    }

}
