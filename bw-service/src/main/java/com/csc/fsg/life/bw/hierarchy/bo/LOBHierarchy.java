/*Modifications: T0180*/
package com.csc.fsg.life.bw.hierarchy.bo;

import java.io.Serializable;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

import com.csc.fsg.life.bw.arch.bo.BWBaseBusinessObject;
import com.csc.fsg.life.bw.arch.bo.UserAuthRequest;

@XmlRootElement(name = "TXLife")
public class LOBHierarchy  extends BWBaseBusinessObject implements Serializable{
	
    private UserAuthRequest userAuthRequest;
    private LOBHierarchyRequest lobHierarchyRequest;
    private LOBHierarchyResponse lobHierarchyResponse;
    private String tXLifeTest;
    
    public LOBHierarchy() {
    	tXLifeTest = "no";
    }

    /**
     * Gets the userAuthRequest value for this LOBHierarchy.
     * 
     * @return userAuthRequest
     */
    public UserAuthRequest getUserAuthRequest() {
        return userAuthRequest;
    }

    /**
     * Sets the userAuthRequest value for this LOBHierarchy.
     * 
     * @param userAuthRequest
     */
    @XmlElement(name = "UserAuthRequest")
    public void setUserAuthRequest(UserAuthRequest userAuthRequest) {
        this.userAuthRequest = userAuthRequest;
    }

    /**
     * Gets the lobHierarchyRequest value for this LOBHierarchy.
     * 
     * @return lobHierarchyRequest
     */
    public LOBHierarchyRequest getLobHierarchyRequest() {
        return lobHierarchyRequest;
    }

    /**
     * Sets the lobHierarchyRequest value for this LOBHierarchy.
     * 
     * @param lobHierarchyRequest
     */
    @XmlElement(name = "TXLifeRequest")
    public void setLobHierarchyRequest(LOBHierarchyRequest lobHierarchyRequest) {
        this.lobHierarchyRequest = lobHierarchyRequest;
    }

    /**
     * Gets the lobHierarchyResponse value for this LOBHierarchy.
     * 
     * @return lobHierarchyResponse
     */
    public LOBHierarchyResponse getLobHierarchyResponse() {
        return lobHierarchyResponse;
    }

    /**
     * Sets the lobHierarchyResponse value for this LOBHierarchy.
     * 
     * @param lobHierarchyResponse
     */
    @XmlElement(name = "TXLifeResponse")
    public void setLobHierarchyResponse(LOBHierarchyResponse lobHierarchyResponse) {
        this.lobHierarchyResponse = lobHierarchyResponse;
    }

    /**
     * Gets the tXLifeTest value for this LOBHierarchy.
     * 
     * @return tXLifeTest
     */
    public String getTXLifeTest() {
        return tXLifeTest;
    }

    /**
     * Sets the tXLifeTest value for this LOBHierarchy.
     * 
     * @param tXLifeTest
     */
    @XmlElement(name = "tXLifeTest")
    public void setTXLifeTest(String tXLifeTest) {
        this.tXLifeTest = tXLifeTest;
    }

	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime
				* result
				+ ((lobHierarchyRequest == null) ? 0 : lobHierarchyRequest
						.hashCode());
		result = prime
				* result
				+ ((lobHierarchyResponse == null) ? 0 : lobHierarchyResponse
						.hashCode());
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
		if (!(obj instanceof LOBHierarchy))
			return false;
		LOBHierarchy other = (LOBHierarchy) obj;
		if (lobHierarchyRequest == null) {
			if (other.lobHierarchyRequest != null)
				return false;
		} else if (!lobHierarchyRequest.equals(other.lobHierarchyRequest))
			return false;
		if (lobHierarchyResponse == null) {
			if (other.lobHierarchyResponse != null)
				return false;
		} else if (!lobHierarchyResponse.equals(other.lobHierarchyResponse))
			return false;
		if (userAuthRequest == null) {
			if (other.userAuthRequest != null)
				return false;
		} else if (!userAuthRequest.equals(other.userAuthRequest))
			return false;
		return true;
	}

   
    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(LOBHierarchy.class, true);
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
//        elemField.setFieldName("lobHierarchyRequest");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "TXLifeRequest"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>TXLife>TXLifeRequest"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("lobHierarchyResponse");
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
