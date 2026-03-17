/*Modifications: T0180*/
package com.csc.fsg.life.bw.hierarchy.bo;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "ReturnExpandedHier")
public class VirtualHierarchyExpandedHier  implements java.io.Serializable {
	
    private String hierObj;
    private String hierName;
    private String expandedHierObj;
    private String expandedHierName;
    private String expandedHierExpandable;
    private String expandedHierType;

    /**
     * Gets the hierObj value for this VirtualHierarchyExpandedHier.
     * 
     * @return hierObj
     */
    public String getHierObj() {
        return hierObj;
    }

    /**
     * Sets the hierObj value for this VirtualHierarchyExpandedHier.
     * 
     * @param hierObj
     */
    @XmlElement(name = "ReturnHierObj")
    public void setHierObj(String hierObj) {
        this.hierObj = hierObj;
    }

    /**
     * Gets the hierName value for this VirtualHierarchyExpandedHier.
     * 
     * @return hierName
     */
    public String getHierName() {
        return hierName;
    }

    /**
     * Sets the hierName value for this VirtualHierarchyExpandedHier.
     * 
     * @param hierName
     */
    @XmlElement(name = "ReturnHierName")
    public void setHierName(String hierName) {
        this.hierName = hierName;
    }

    /**
     * Gets the expandedHierObj value for this VirtualHierarchyExpandedHier.
     * 
     * @return expandedHierObj
     */
    public String getExpandedHierObj() {
        return expandedHierObj;
    }

    /**
     * Sets the expandedHierObj value for this VirtualHierarchyExpandedHier.
     * 
     * @param expandedHierObj
     */
    @XmlElement(name = "returnExpandedHierObj")
    public void setExpandedHierObj(String expandedHierObj) {
        this.expandedHierObj = expandedHierObj;
    }

    /**
     * Gets the expandedHierName value for this VirtualHierarchyExpandedHier.
     * 
     * @return expandedHierName
     */
    public String getExpandedHierName() {
        return expandedHierName;
    }

    /**
     * Sets the expandedHierName value for this VirtualHierarchyExpandedHier.
     * 
     * @param expandedHierName
     */
    @XmlElement(name = "returnExpandedHierName")
    public void setExpandedHierName(String expandedHierName) {
        this.expandedHierName = expandedHierName;
    }

    /**
     * Gets the expandedHierExpandable value for this VirtualHierarchyExpandedHier.
     * 
     * @return expandedHierExpandable
     */
    public String getExpandedHierExpandable() {
        return expandedHierExpandable;
    }

    /**
     * Sets the expandedHierExpandable value for this VirtualHierarchyExpandedHier.
     * 
     * @param expandedHierExpandable
     */
    @XmlElement(name = "returnExpandedHierExpandable")
    public void setExpandedHierExpandable(String expandedHierExpandable) {
        this.expandedHierExpandable = expandedHierExpandable;
    }

    /**
     * Gets the expandedHierType value for this VirtualHierarchyExpandedHier.
     * 
     * @return expandedHierType
     */
    public String getExpandedHierType() {
        return expandedHierType;
    }

    /**
     * Sets the expandedHierType value for this VirtualHierarchyExpandedHier.
     * 
     * @param expandedHierType
     */
    @XmlElement(name = "returnExpandedHierType")
    public void setExpandedHierType(String expandedHierType) {
        this.expandedHierType = expandedHierType;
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
				+ ((expandedHierExpandable == null) ? 0
						: expandedHierExpandable.hashCode());
		result = prime
				* result
				+ ((expandedHierName == null) ? 0 : expandedHierName.hashCode());
		result = prime * result
				+ ((expandedHierObj == null) ? 0 : expandedHierObj.hashCode());
		result = prime
				* result
				+ ((expandedHierType == null) ? 0 : expandedHierType.hashCode());
		result = prime * result
				+ ((hierName == null) ? 0 : hierName.hashCode());
		result = prime * result + ((hierObj == null) ? 0 : hierObj.hashCode());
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
		if (!(obj instanceof VirtualHierarchyExpandedHier))
			return false;
		VirtualHierarchyExpandedHier other = (VirtualHierarchyExpandedHier) obj;
		if (expandedHierExpandable == null) {
			if (other.expandedHierExpandable != null)
				return false;
		} else if (!expandedHierExpandable.equals(other.expandedHierExpandable))
			return false;
		if (expandedHierName == null) {
			if (other.expandedHierName != null)
				return false;
		} else if (!expandedHierName.equals(other.expandedHierName))
			return false;
		if (expandedHierObj == null) {
			if (other.expandedHierObj != null)
				return false;
		} else if (!expandedHierObj.equals(other.expandedHierObj))
			return false;
		if (expandedHierType == null) {
			if (other.expandedHierType != null)
				return false;
		} else if (!expandedHierType.equals(other.expandedHierType))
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
		return true;
	}

    
    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(VirtualHierarchyExpandedHier.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>VirtHierReturn>ReturnExpandedHier"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("hierObj");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "ReturnHierObj"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("hierName");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "ReturnHierName"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("expandedHierObj");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnExpandedHierObj"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("expandedHierName");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnExpandedHierName"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("expandedHierExpandable");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnExpandedHierExpandable"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("expandedHierType");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnExpandedHierType"));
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
