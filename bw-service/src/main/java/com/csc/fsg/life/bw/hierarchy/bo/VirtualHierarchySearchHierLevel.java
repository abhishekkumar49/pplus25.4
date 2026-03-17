/*Modifications: T0180*/
package com.csc.fsg.life.bw.hierarchy.bo;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "ReturnSearchHierLevel")
public class VirtualHierarchySearchHierLevel  implements java.io.Serializable {
	
    private String searchHierObj;
    private String searchHierName;
    private String searchHierExpandable;
    private String searchHierType;

    /**
     * Gets the searchHierObj value for this VirtualHierarchySearchHierLevel.
     * 
     * @return searchHierObj
     */
    public String getSearchHierObj() {
        return searchHierObj;
    }

    /**
     * Sets the searchHierObj value for this VirtualHierarchySearchHierLevel.
     * 
     * @param searchHierObj
     */
    @XmlElement(name = "returnSearchHierObj")
    public void setSearchHierObj(String searchHierObj) {
        this.searchHierObj = searchHierObj;
    }

    /**
     * Gets the searchHierName value for this VirtualHierarchySearchHierLevel.
     * 
     * @return searchHierName
     */
    public String getSearchHierName() {
        return searchHierName;
    }

    /**
     * Sets the searchHierName value for this VirtualHierarchySearchHierLevel.
     * 
     * @param searchHierName
     */
    @XmlElement(name = "returnSearchHierName")
    public void setSearchHierName(String searchHierName) {
        this.searchHierName = searchHierName;
    }

    /**
     * Gets the searchHierExpandable value for this VirtualHierarchySearchHierLevel.
     * 
     * @return searchHierExpandable
     */
    public String getSearchHierExpandable() {
        return searchHierExpandable;
    }

    /**
     * Sets the searchHierExpandable value for this VirtualHierarchySearchHierLevel.
     * 
     * @param searchHierExpandable
     */
    @XmlElement(name = "returnSearchHierExpandable")
    public void setSearchHierExpandable(String searchHierExpandable) {
        this.searchHierExpandable = searchHierExpandable;
    }

    /**
     * Gets the searchHierType value for this VirtualHierarchySearchHierLevel.
     * 
     * @return searchHierType
     */
    public String getSearchHierType() {
        return searchHierType;
    }

    /**
     * Sets the searchHierType value for this VirtualHierarchySearchHierLevel.
     * 
     * @param searchHierType
     */
    @XmlElement(name = "returnSearchHierType")
    public void setSearchHierType(String searchHierType) {
        this.searchHierType = searchHierType;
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
				+ ((searchHierExpandable == null) ? 0 : searchHierExpandable
						.hashCode());
		result = prime * result
				+ ((searchHierName == null) ? 0 : searchHierName.hashCode());
		result = prime * result
				+ ((searchHierObj == null) ? 0 : searchHierObj.hashCode());
		result = prime * result
				+ ((searchHierType == null) ? 0 : searchHierType.hashCode());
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
		if (!(obj instanceof VirtualHierarchySearchHierLevel))
			return false;
		VirtualHierarchySearchHierLevel other = (VirtualHierarchySearchHierLevel) obj;
		if (searchHierExpandable == null) {
			if (other.searchHierExpandable != null)
				return false;
		} else if (!searchHierExpandable.equals(other.searchHierExpandable))
			return false;
		if (searchHierName == null) {
			if (other.searchHierName != null)
				return false;
		} else if (!searchHierName.equals(other.searchHierName))
			return false;
		if (searchHierObj == null) {
			if (other.searchHierObj != null)
				return false;
		} else if (!searchHierObj.equals(other.searchHierObj))
			return false;
		if (searchHierType == null) {
			if (other.searchHierType != null)
				return false;
		} else if (!searchHierType.equals(other.searchHierType))
			return false;
		return true;
	}
   
    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(VirtualHierarchySearchHierLevel.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>ReturnSearchPath>ReturnSearchHierLevel"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("searchHierObj");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnSearchHierObj"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("searchHierName");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnSearchHierName"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("searchHierExpandable");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnSearchHierExpandable"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("searchHierType");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnSearchHierType"));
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
