/*Modifications: T0180*/
package com.csc.fsg.life.bw.hierarchy.bo;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "ReturnExpandedHier")
public class PhysicalHierarchyExpandedHier  implements java.io.Serializable {
	
    private String physHierStatus;
    private String expandedHierObj;
    private String expandedHierName;
    private String expandedHierExpandable;
    private String expandedHierType;
    private String expandedSource;
    private String assignmentObj;
    private String assignmentName;

    /**
     * Gets the physHierStatus value for this PhysicalHierarchyExpandedHier.
     * 
     * @return physHierStatus
     */
    public String getPhysHierStatus() {
        return physHierStatus;
    }

    /**
     * Sets the physHierStatus value for this PhysicalHierarchyExpandedHier.
     * 
     * @param physHierStatus
     */
    public void setPhysHierStatus(String physHierStatus) {
        this.physHierStatus = physHierStatus;
    }

    /**
     * Gets the expandedHierObj value for this PhysicalHierarchyExpandedHier.
     * 
     * @return expandedHierObj
     */
    public String getExpandedHierObj() {
        return expandedHierObj;
    }

    /**
     * Sets the expandedHierObj value for this PhysicalHierarchyExpandedHier.
     * 
     * @param expandedHierObj
     */
    @XmlElement(name = "returnExpandedHierObj")
    public void setExpandedHierObj(String expandedHierObj) {
        this.expandedHierObj = expandedHierObj;
    }

    /**
     * Gets the expandedHierName value for this PhysicalHierarchyExpandedHier.
     * 
     * @return expandedHierName
     */
    public String getExpandedHierName() {
        return expandedHierName;
    }

    /**
     * Sets the expandedHierName value for this PhysicalHierarchyExpandedHier.
     * 
     * @param expandedHierName
     */
    @XmlElement(name = "returnExpandedHierName")
    public void setExpandedHierName(String expandedHierName) {
        this.expandedHierName = expandedHierName;
    }

    /**
     * Gets the expandedHierExpandable value for this PhysicalHierarchyExpandedHier.
     * 
     * @return expandedHierExpandable
     */
    public String getExpandedHierExpandable() {
        return expandedHierExpandable;
    }

    /**
     * Sets the expandedHierExpandable value for this PhysicalHierarchyExpandedHier.
     * 
     * @param expandedHierExpandable
     */
    @XmlElement(name = "returnExpandedHierExpandable")
    public void setExpandedHierExpandable(String expandedHierExpandable) {
        this.expandedHierExpandable = expandedHierExpandable;
    }
    
    /**
     * Gets the expandedHierType value for this PhysicalHierarchyExpandedHier.
     * 
     * @return expandedHierType
     */
    public String getExpandedHierType() {
        return expandedHierType;
    }

    /**
     * Sets the expandedHierType value for this PhysicalHierarchyExpandedHier.
     * 
     * @param expandedHierType
     */
    @XmlElement(name = "returnExpandedHierType")
    public void setExpandedHierType(String expandedHierType) {
        this.expandedHierType = expandedHierType;
    }

    /**
     * Gets the expandedSource value for this PhysicalHierarchyExpandedHier.
     * 
     * @return expandedSource
     */
    public String getExpandedSource() {
        return expandedSource;
    }

    /**
     * Sets the expandedSource value for this PhysicalHierarchyExpandedHier.
     * 
     * @param expandedSource
     */
    @XmlElement(name = "returnExpandedSource")
    public void setExpandedSource(String expandedSource) {
        this.expandedSource = expandedSource;
    }

    /**
	 * @return the assignmentObj
	 */
	public String getAssignmentObj() {
		return assignmentObj;
	}

	/**
	 * @param assignmentObj the assignmentObj to set
	 */
	@XmlElement(name = "ReturnHierObj")
	public void setAssignmentObj(String assignmentObj) {
		this.assignmentObj = assignmentObj;
	}

	/**
	 * @return the assignmentName
	 */
	public String getAssignmentName() {
		return assignmentName;
	}

	/**
	 * @param assignmentName the assignmentName to set
	 */
	@XmlElement(name = "ReturnHierName")
	public void setAssignmentName(String assignmentName) {
		this.assignmentName = assignmentName;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((assignmentName == null) ? 0 : assignmentName.hashCode());
		result = prime * result
				+ ((assignmentObj == null) ? 0 : assignmentObj.hashCode());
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
				+ ((expandedSource == null) ? 0 : expandedSource.hashCode());
		result = prime * result
				+ ((physHierStatus == null) ? 0 : physHierStatus.hashCode());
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
		if (!(obj instanceof PhysicalHierarchyExpandedHier))
			return false;
		PhysicalHierarchyExpandedHier other = (PhysicalHierarchyExpandedHier) obj;
		if (assignmentName == null) {
			if (other.assignmentName != null)
				return false;
		} else if (!assignmentName.equals(other.assignmentName))
			return false;
		if (assignmentObj == null) {
			if (other.assignmentObj != null)
				return false;
		} else if (!assignmentObj.equals(other.assignmentObj))
			return false;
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
		if (expandedSource == null) {
			if (other.expandedSource != null)
				return false;
		} else if (!expandedSource.equals(other.expandedSource))
			return false;
		if (physHierStatus == null) {
			if (other.physHierStatus != null)
				return false;
		} else if (!physHierStatus.equals(other.physHierStatus))
			return false;
		return true;
	}

	
    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(PhysicalHierarchyExpandedHier.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>PhysHierReturn>ReturnExpandedHier"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("physHierStatus");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "physHierStatus"));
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
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("expandedSource");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnExpandedSource"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("assignmentObj");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "ReturnHierObj"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("assignmentName");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "ReturnHierName"));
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
