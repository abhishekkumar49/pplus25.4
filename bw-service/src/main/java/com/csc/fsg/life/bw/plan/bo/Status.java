/*Modifications: T0180*/
package com.csc.fsg.life.bw.plan.bo;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "ReturnStatus")
public class Status  implements java.io.Serializable {
    private String planType;
    private MiscConstraints returnTypeList;
    private MiscStatus returnStatusList;

    /**
     * Gets the planType value for this Status.
     * 
     * @return planType
     */
    public String getPlanType() {
        return planType;
    }


    /**
     * Sets the planType value for this Status.
     * 
     * @param planType
     */
    public void setPlanType(String planType) {
        this.planType = planType;
    }


    /**
     * Gets the returnTypeList value for this Status.
     * 
     * @return returnTypeList
     */
    public MiscConstraints getReturnTypeList() {
        return returnTypeList;
    }


    /**
     * Sets the returnTypeList value for this Status.
     * 
     * @param returnTypeList
     */
    @XmlElement(name = "ReturnTypeList")
    public void setReturnTypeList(MiscConstraints returnTypeList) {
        this.returnTypeList = returnTypeList;
    }


    /**
     * Gets the returnStatusList value for this Status.
     * 
     * @return returnStatusList
     */
    public MiscStatus getReturnStatusList() {
        return returnStatusList;
    }


    /**
     * Sets the returnStatusList value for this Status.
     * 
     * @param returnStatusList
     */
    @XmlElement(name = "ReturnStatusList")
    public void setReturnStatusList(MiscStatus returnStatusList) {
        this.returnStatusList = returnStatusList;
    }


	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((planType == null) ? 0 : planType.hashCode());
		result = prime
				* result
				+ ((returnStatusList == null) ? 0 : returnStatusList.hashCode());
		result = prime * result
				+ ((returnTypeList == null) ? 0 : returnTypeList.hashCode());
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
		if (!(obj instanceof Status))
			return false;
		Status other = (Status) obj;
		if (planType == null) {
			if (other.planType != null)
				return false;
		} else if (!planType.equals(other.planType))
			return false;
		if (returnStatusList == null) {
			if (other.returnStatusList != null)
				return false;
		} else if (!returnStatusList.equals(other.returnStatusList))
			return false;
		if (returnTypeList == null) {
			if (other.returnTypeList != null)
				return false;
		} else if (!returnTypeList.equals(other.returnTypeList))
			return false;
		return true;
	}

    
    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(Status.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>ReturnConstraints>MiscStatus"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("planType");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "planType"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("returnTypeList");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "ReturnTypeList"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeResponse>ReturnConstraints>MiscStatus>ReturnTypeList"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("returnStatusList");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "ReturnStatusList"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeResponse>ReturnConstraints>MiscStatus>ReturnStatusList"));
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
//
}
