/*Modifications: T0180*/
package com.csc.fsg.life.bw.hierarchy.bo;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

import com.csc.fsg.life.bw.arch.bo.BWBaseBusinessObject;
import com.csc.fsg.life.bw.arch.bo.UserAuthRequest;


@XmlRootElement(name = "TXLife")
public class PhysicalHierarchy  extends BWBaseBusinessObject {
	
    private UserAuthRequest userAuthRequest;
    private PhysicalHierarchyRequest physicalHierarchyRequest;
    private PhysicalHierarchyResponse physicalHierarchyResponse;

    private Object tXLifeTest;
    
    public PhysicalHierarchy() {
    	tXLifeTest = "no";
    }

    /**
     * Gets the userAuthRequest value for this PhysicalHierarchy.
     * 
     * @return userAuthRequest
     */
    public UserAuthRequest getUserAuthRequest() {
        return userAuthRequest;
    }

    /**
     * Sets the userAuthRequest value for this PhysicalHierarchy.
     * 
     * @param userAuthRequest
     */
    @XmlElement(name = "UserAuthRequest")
    public void setUserAuthRequest(UserAuthRequest userAuthRequest) {
        this.userAuthRequest = userAuthRequest;
    }

    /**
     * Gets the PhysicalHierarchyRequest value for this PhysicalHierarchy.
     * 
     * @return PhysicalHierarchyRequest
     */
    public PhysicalHierarchyRequest getPhysicalHierarchyRequest() {
        return physicalHierarchyRequest;
    }

    /**
     * Sets the PhysicalHierarchyRequest value for this PhysicalHierarchy.
     * 
     * @param PhysicalHierarchyRequest
     */
    @XmlElement(name = "TXLifeRequest")
    public void setPhysicalHierarchyRequest(PhysicalHierarchyRequest physicalHierarchyRequest) {
        this.physicalHierarchyRequest = physicalHierarchyRequest;
    }

    /**
     * Gets the PhysicalHierarchyResponse value for this PhysicalHierarchy.
     * 
     * @return PhysicalHierarchyResponse
     */
    public PhysicalHierarchyResponse getPhysicalHierarchyResponse() {
        return physicalHierarchyResponse;
    }

    /**
     * Sets the PhysicalHierarchyResponse value for this PhysicalHierarchy.
     * 
     * @param PhysicalHierarchyResponse
     */
    @XmlElement(name = "TXLifeResponse")
    public void setPhysicalHierarchyResponse(PhysicalHierarchyResponse physicalHierarchyResponse) {
        this.physicalHierarchyResponse = physicalHierarchyResponse;
    }

    /**
     * Gets the tXLifeTest value for this PhysicalHierarchy.
     * 
     * @return tXLifeTest
     */
    public Object getTXLifeTest() {
        return tXLifeTest;
    }

    /**
     * Sets the tXLifeTest value for this PhysicalHierarchy.
     * 
     * @param tXLifeTest
     */
    public void setTXLifeTest(Object tXLifeTest) {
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
				+ ((physicalHierarchyRequest == null) ? 0
						: physicalHierarchyRequest.hashCode());
		result = prime
				* result
				+ ((physicalHierarchyResponse == null) ? 0
						: physicalHierarchyResponse.hashCode());
		result = prime * result
				+ ((tXLifeTest == null) ? 0 : tXLifeTest.hashCode());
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
		if (!(obj instanceof PhysicalHierarchy))
			return false;
		PhysicalHierarchy other = (PhysicalHierarchy) obj;
		if (physicalHierarchyRequest == null) {
			if (other.physicalHierarchyRequest != null)
				return false;
		} else if (!physicalHierarchyRequest
				.equals(other.physicalHierarchyRequest))
			return false;
		if (physicalHierarchyResponse == null) {
			if (other.physicalHierarchyResponse != null)
				return false;
		} else if (!physicalHierarchyResponse
				.equals(other.physicalHierarchyResponse))
			return false;
		if (tXLifeTest == null) {
			if (other.tXLifeTest != null)
				return false;
		} else if (!tXLifeTest.equals(other.tXLifeTest))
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
//        new org.apache.axis.description.TypeDesc(PhysicalHierarchy.class, true);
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
//        elemField.setFieldName("physicalHierarchyRequest");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "TXLifeRequest"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>TXLife>TXLifeRequest"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("physicalHierarchyResponse");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "TXLifeResponse"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>TXLife>TXLifeResponse"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("TXLifeTest");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "tXLifeTest"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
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
