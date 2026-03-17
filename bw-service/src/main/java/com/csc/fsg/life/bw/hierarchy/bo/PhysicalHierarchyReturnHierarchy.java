/*Modifications: T0180*/
package com.csc.fsg.life.bw.hierarchy.bo;

import java.util.Arrays;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "ReturnHier")
public class PhysicalHierarchyReturnHierarchy  implements java.io.Serializable {
	
    private String hierObj;
    private String hierName;
    private PhysicalHierarchyReturnHierExpandedHier[] expandedHier;
    private String moreIndicator;

    /**
     * Gets the hierObj value for this PhysicalHierarchyReturnHierarchy.
     * 
     * @return hierObj
     */
    public String getHierObj() {
        return hierObj;
    }

    /**
     * Sets the hierObj value for this PhysicalHierarchyReturnHierarchy.
     * 
     * @param hierObj
     */
    @XmlElement(name = "returnHierObj")
    public void setHierObj(String hierObj) {
        this.hierObj = hierObj;
    }

    /**
     * Gets the hierName value for this PhysicalHierarchyReturnHierarchy.
     * 
     * @return hierName
     */
    public String getHierName() {
        return hierName;
    }

    /**
     * Sets the hierName value for this PhysicalHierarchyReturnHierarchy.
     * 
     * @param hierName
     */
    @XmlElement(name = "returnHierName")
    public void setHierName(String hierName) {
        this.hierName = hierName;
    }

    /**
     * Gets the expandedHier value for this PhysicalHierarchyReturnHierarchy.
     * 
     * @return expandedHier
     */
    public PhysicalHierarchyReturnHierExpandedHier[] getExpandedHier() {
        return expandedHier;
    }
    
    /**
     * Sets the expandedHier value for this PhysicalHierarchyReturnHierarchy.
     * 
     * @param expandedHier
     */
    @XmlElement(name = "ReturnExpandedHier")
    public void setExpandedHier(PhysicalHierarchyReturnHierExpandedHier[] expandedHier) {
        this.expandedHier = expandedHier;
    }
    
    public PhysicalHierarchyReturnHierExpandedHier getExpandedHier(int i) {
        return this.expandedHier[i];
    }

    public void setExpandedHier(int i, PhysicalHierarchyReturnHierExpandedHier _value) {
        this.expandedHier[i] = _value;
    }
    
    /**
     * Gets the moreIndicator value for this PhysicalHierarchySearchResult.
     * 
     * @return moreIndicator
     */
    public String getMoreIndicator() {
        return moreIndicator;
    }

    /**
     * Sets the moreIndicator value for this PhysicalHierarchySearchResult.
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
		result = prime * result + Arrays.hashCode(expandedHier);
		result = prime * result
				+ ((hierName == null) ? 0 : hierName.hashCode());
		result = prime * result + ((hierObj == null) ? 0 : hierObj.hashCode());
		result = prime * result
				+ ((moreIndicator == null) ? 0 : moreIndicator.hashCode());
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
		if (!(obj instanceof PhysicalHierarchyReturnHierarchy))
			return false;
		PhysicalHierarchyReturnHierarchy other = (PhysicalHierarchyReturnHierarchy) obj;
		if (!Arrays.equals(expandedHier, other.expandedHier))
			return false;
		if (hierName == null) {
			if (other.hierName != null)
				return false;
		} else if (!hierName.equals(other.hierName))
			return false;
		if (hierObj == null) {
			if (other.hierObj != null)
				return false;
		} else if (!hierObj.equals(other.hierObj))
			return false;
		if (moreIndicator == null) {
			if (other.moreIndicator != null)
				return false;
		} else if (!moreIndicator.equals(other.moreIndicator))
			return false;
		return true;
	}

   
    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(PhysicalHierarchyReturnHierarchy.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>PhysHierReturn>ReturnHier"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("hierObj");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnHierObj"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("hierName");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnHierName"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("expandedHier");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "ReturnExpandedHier"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeResponse>PhysHierReturn>ReturnHier>ReturnExpandedHier"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("moreIndicator");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "moreIndicator"));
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
