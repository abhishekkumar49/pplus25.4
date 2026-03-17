/*Modifications: T0180*/
package com.csc.fsg.life.bw.hierarchy.bo;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "ReturnHier")
public class GroupPlanHierarchyReturnHierarchy  implements java.io.Serializable {
	
    private String hierObj;
    private String hierName;
    private String rowGraphic;
    private String hierImage;
    private String hierExpand;
    private String effectiveDateStr;
    private String hierType;

    /**
     * Gets the hierObj value for this GroupPlanHierarchyReturnHierarchy.
     * 
     * @return hierObj
     */
    public String getHierObj() {
        return hierObj;
    }

    /**
     * Sets the hierObj value for this GroupPlanHierarchyReturnHierarchy.
     * 
     * @param hierObj
     */
    @XmlElement(name = "returnHierObj")
    public void setHierObj(String hierObj) {
        this.hierObj = hierObj;
    }

    /**
     * Gets the hierName value for this GroupPlanHierarchyReturnHierarchy.
     * 
     * @return hierName
     */
    public String getHierName() {
        return hierName;
    }

    /**
     * Sets the hierName value for this GroupPlanHierarchyReturnHierarchy.
     * 
     * @param hierName
     */
    @XmlElement(name = "returnHierName")
    public void setHierName(String hierName) {
        this.hierName = hierName;
    }

    /**
     * Gets the rowGraphic value for this GroupPlanHierarchyReturnHierarchy.
     * 
     * @return rowGraphic
     */
    public String getRowGraphic() {
        return rowGraphic;
    }

    /**
     * Sets the rowGraphic value for this GroupPlanHierarchyReturnHierarchy.
     * 
     * @param rowGraphic
     */
    public void setRowGraphic(String rowGraphic) {
        this.rowGraphic = rowGraphic;
    }

    /**
     * Gets the hierImage value for this GroupPlanHierarchyReturnHierarchy.
     * 
     * @return hierImage
     */
    public String getHierImage() {
        return hierImage;
    }

    /**
     * Sets the hierImage value for this GroupPlanHierarchyReturnHierarchy.
     * 
     * @param hierImage
     */
    @XmlElement(name = "returnHierImage")
    public void setHierImage(String hierImage) {
        this.hierImage = hierImage;
    }

    /**
     * Gets the hierExpand value for this GroupPlanHierarchyReturnHierarchy.
     * 
     * @return hierExpand
     */
    public String getHierExpand() {
        return hierExpand;
    }

    /**
     * Sets the hierExpand value for this GroupPlanHierarchyReturnHierarchy.
     * 
     * @param hierExpand
     */
    @XmlElement(name = "returnHierExpand")
    public void setHierExpand(String hierExpand) {
        this.hierExpand = hierExpand;
    }
    /**
     * Gets the effectiveDateStr value for this GroupPlanHierarchyReturnHierarchy.
     * 
     * @return effectiveDateStr
     */
    public String getEffectiveDateStr() {
        return effectiveDateStr;
    }

    /**
     * Sets the effectiveDateStr value for this GroupPlanHierarchyReturnHierarchy.
     * 
     * @param effectiveDateStr
     */
    @XmlElement(name = "returnEffective")
    public void setEffectiveDateStr(String effectiveDateStr) {
        this.effectiveDateStr = effectiveDateStr;
    }

    /**
     * Gets the hierType value for this GroupPlanHierarchyReturnHierarchy.
     * 
     * @return hierType
     */
    public String getHierType() {
        return hierType;
    }

    /**
     * Sets the hierType value for this GroupPlanHierarchyReturnHierarchy.
     * 
     * @param hierType
     */
    @XmlElement(name = "returnHierType")
    public void setHierType(String hierType) {
        this.hierType = hierType;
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
				+ ((effectiveDateStr == null) ? 0 : effectiveDateStr.hashCode());
		result = prime * result
				+ ((hierExpand == null) ? 0 : hierExpand.hashCode());
		result = prime * result
				+ ((hierImage == null) ? 0 : hierImage.hashCode());
		result = prime * result
				+ ((hierName == null) ? 0 : hierName.hashCode());
		result = prime * result + ((hierObj == null) ? 0 : hierObj.hashCode());
		result = prime * result
				+ ((hierType == null) ? 0 : hierType.hashCode());
		result = prime * result
				+ ((rowGraphic == null) ? 0 : rowGraphic.hashCode());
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
		if (!(obj instanceof GroupPlanHierarchyReturnHierarchy))
			return false;
		GroupPlanHierarchyReturnHierarchy other = (GroupPlanHierarchyReturnHierarchy) obj;
		if (effectiveDateStr == null) {
			if (other.effectiveDateStr != null)
				return false;
		} else if (!effectiveDateStr.equals(other.effectiveDateStr))
			return false;
		if (hierExpand == null) {
			if (other.hierExpand != null)
				return false;
		} else if (!hierExpand.equals(other.hierExpand))
			return false;
		if (hierImage == null) {
			if (other.hierImage != null)
				return false;
		} else if (!hierImage.equals(other.hierImage))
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
		if (hierType == null) {
			if (other.hierType != null)
				return false;
		} else if (!hierType.equals(other.hierType))
			return false;
		if (rowGraphic == null) {
			if (other.rowGraphic != null)
				return false;
		} else if (!rowGraphic.equals(other.rowGraphic))
			return false;
		return true;
	}

   

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(GroupPlanHierarchyReturnHierarchy.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>GRPHierReturn>ReturnHier"));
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
//        elemField.setFieldName("rowGraphic");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "rowGraphic"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("hierImage");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnHierImage"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("hierExpand");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnHierExpand"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("effectiveDateStr");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnEffective"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("hierType");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnHierType"));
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
