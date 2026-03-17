/*Modifications: T0180*/
package com.csc.fsg.life.bw.hierarchy.bo;

import java.util.Arrays;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "ReturnUnassOffices")
public class PhysHierReturnReturnUnassOffices  implements java.io.Serializable {
    private PhysicalHierarchyUnassignedOffice[] returnUnassOffice;
    private String moreIndicator;   
   
    /**
	 * @return the returnUnassOffice
	 */
	public PhysicalHierarchyUnassignedOffice[] getReturnUnassOffice() {
		return returnUnassOffice;
	}

	/**
	 * @param returnUnassOffice the returnUnassOffice to set
	 */
	@XmlElement(name = "ReturnUnassOffice")
	public void setReturnUnassOffice(PhysicalHierarchyUnassignedOffice[] returnUnassOffice) {
		this.returnUnassOffice = returnUnassOffice;
	}
	
	public PhysicalHierarchyUnassignedOffice getReturnUnassOffice(int i) {
        return this.returnUnassOffice[i];
    }

    public void setReturnUnassOffice(int i, PhysicalHierarchyUnassignedOffice _value) {
        this.returnUnassOffice[i] = _value;
    }

	/**
     * Gets the moreIndicator value for this PhysHierReturnReturnUnassOffices.
     * 
     * @return moreIndicator
     */
    public String getMoreIndicator() {
        return moreIndicator;
    }

    /**
     * Sets the moreIndicator value for this PhysHierReturnReturnUnassOffices.
     * 
     * @param moreIndicator
     */
    public void setMoreIndicator(String moreIndicator) {
        this.moreIndicator = moreIndicator;
    }

	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((moreIndicator == null) ? 0 : moreIndicator.hashCode());
		result = prime * result + Arrays.hashCode(returnUnassOffice);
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
		if (!(obj instanceof PhysHierReturnReturnUnassOffices))
			return false;
		PhysHierReturnReturnUnassOffices other = (PhysHierReturnReturnUnassOffices) obj;
		if (moreIndicator == null) {
			if (other.moreIndicator != null)
				return false;
		} else if (!moreIndicator.equals(other.moreIndicator))
			return false;
		if (!Arrays.equals(returnUnassOffice, other.returnUnassOffice))
			return false;
		return true;
	}

 

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(PhysHierReturnReturnUnassOffices.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>PhysHierReturn>ReturnUnassOffices"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("returnUnassOffice");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "ReturnUnassOffice"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeResponse>PhysHierReturn>ReturnUnassOffices>ReturnUnassOffice"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("moreIndicator");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "moreIndicator"));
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
