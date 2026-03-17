/*Modifications: T0180*/
package com.csc.fsg.life.bw.arch.bo;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;

@XmlRootElement(name = "UserAuthRequest")
public class UserAuthRequest {   

	protected String userLoginName;	
	protected String userDomain;
	protected UserAuthRequestUserPswd userPswd;		
   
    public UserAuthRequest() {
    }

    /**
     * Gets the userLoginName value for this UserAuthRequest.
     * 
     * @return userLoginName
     */
    public String getUserLoginName() {
        return userLoginName;
    }


    /**
     * Sets the userLoginName value for this UserAuthRequest.
     * 
     * @param userLoginName
     */
	@XmlElement(required = true)
    public void setUserLoginName(String userLoginName) {
        this.userLoginName = userLoginName;
    }


    /**
     * Gets the userPswd value for this UserAuthRequest.
     * 
     * @return userPswd
     */
    public UserAuthRequestUserPswd getUserPswd() {
        return userPswd;
    }


    /**
     * Sets the userPswd value for this UserAuthRequest.
     * 
     * @param userPswd
     */
    @XmlElement(name = "UserPswd")
    public void setUserPswd(UserAuthRequestUserPswd userPswd) {
        this.userPswd = userPswd;
    }


    /**
     * Gets the userDomain value for this UserAuthRequest.
     * 
     * @return userDomain
     */
    public String getUserDomain() {
        return userDomain;
    }


    /**
     * Sets the userDomain value for this UserAuthRequest.
     * 
     * @param userDomain
     */
    @XmlElement(name = "userDomain")
    public void setUserDomain(String userDomain) {
        this.userDomain = userDomain;
    }

    @XmlTransient
    private Object __equalsCalc = null;
    public synchronized boolean equals(Object obj) {
        if (!(obj instanceof UserAuthRequest)) return false;
        UserAuthRequest other = (UserAuthRequest) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.userLoginName==null && other.getUserLoginName()==null) || 
             (this.userLoginName!=null &&
              this.userLoginName.equals(other.getUserLoginName()))) &&
            ((this.userPswd==null && other.getUserPswd()==null) || 
             (this.userPswd!=null &&
              this.userPswd.equals(other.getUserPswd()))) &&
            ((this.userDomain==null && other.getUserDomain()==null) || 
             (this.userDomain!=null &&
              this.userDomain.equals(other.getUserDomain())));
           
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
        if (getUserLoginName() != null) {
            _hashCode += getUserLoginName().hashCode();
        }
        if (getUserPswd() != null) {
            _hashCode += getUserPswd().hashCode();
        }
        if (getUserDomain() != null) {
            _hashCode += getUserDomain().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(UserAuthRequest.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>TXLife>UserAuthRequest"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("userLoginName");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "userLoginName"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("userPswd");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "UserPswd"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>TXLife>UserAuthRequest>UserPswd"));
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("userDomain");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "userDomain"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("vendorApp");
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
