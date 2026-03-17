/*Modifications: T0180*/
package com.csc.fsg.life.bw.arch.bo;

import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;

@XmlRootElement(name = "UserPswd")
public class UserAuthRequestUserPswd implements java.io.Serializable {
	
	protected String cryptType;
	protected String pswd;
    
    /**
     * Gets the cryptType value for this UserAuthRequestUserPswd.
     * 
     * @return cryptType
     */
    public String getCryptType() {
        return cryptType;
    }


    /**
     * Sets the cryptType value for this UserAuthRequestUserPswd.
     * 
     * @param cryptType
     */
    public void setCryptType(String cryptType) {
        this.cryptType = cryptType;
    }


    /**
     * Gets the pswd value for this UserAuthRequestUserPswd.
     * 
     * @return pswd
     */
    public String getPswd() {
        return pswd;
    }


    /**
     * Sets the pswd value for this UserAuthRequestUserPswd.
     * 
     * @param pswd
     */
    public void setPswd(String pswd) {
        this.pswd = pswd;
    }

    @XmlTransient
    private Object __equalsCalc = null;
    public synchronized boolean equals(Object obj) {
        if (!(obj instanceof UserAuthRequestUserPswd)) return false;
        UserAuthRequestUserPswd other = (UserAuthRequestUserPswd) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.cryptType==null && other.getCryptType()==null) || 
             (this.cryptType!=null &&
              this.cryptType.equals(other.getCryptType()))) &&
            ((this.pswd==null && other.getPswd()==null) || 
             (this.pswd!=null &&
              this.pswd.equals(other.getPswd())));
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
        if (getCryptType() != null) {
            _hashCode += getCryptType().hashCode();
        }
        if (getPswd() != null) {
            _hashCode += getPswd().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(UserAuthRequestUserPswd.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>TXLife>UserAuthRequest>UserPswd"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("cryptType");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "cryptType"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("pswd");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "pswd"));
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
