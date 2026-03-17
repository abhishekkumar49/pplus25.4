/*Modifications: T0180*/
package com.csc.fsg.life.bw.plan.bo;

import java.util.List;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "SourceLOBHierarchy")
public class LOBHierarchyConstraintsSourceInfo  implements java.io.Serializable {
	
    private String lOBHierCompOid;
    private String lOBHierSelectedOid;
    private String lOBDetailLevel;
    private List<String> lobHierFlagged;   

    /**
     * Gets the lOBHierCompOid value for this LOBHierarchyConstraintsSourceInfo.
     * 
     * @return lOBHierCompOid
     */
    public String getLOBHierCompOid() {
        return lOBHierCompOid;
    }

    /**
     * Sets the lOBHierCompOid value for this LOBHierarchyConstraintsSourceInfo.
     * 
     * @param lOBHierCompOid
     */
    @XmlElement(name = "LOBHierCompOid")
    public void setLOBHierCompOid(String lOBHierCompOid) {
        this.lOBHierCompOid = lOBHierCompOid;
    }

    /**
     * Gets the lOBHierSelectedOid value for this LOBHierarchyConstraintsSourceInfo.
     * 
     * @return lOBHierSelectedOid
     */
    public String getLOBHierSelectedOid() {
        return lOBHierSelectedOid;
    }

    /**
     * Sets the lOBHierSelectedOid value for this LOBHierarchyConstraintsSourceInfo.
     * 
     * @param lOBHierSelectedOid
     */
    @XmlElement(name = "LOBHierSelectedOid")
    public void setLOBHierSelectedOid(String lOBHierSelectedOid) {
        this.lOBHierSelectedOid = lOBHierSelectedOid;
    }

    /**
     * Gets the lOBHierFlagged value for this LOBHierarchyConstraintsSourceInfo.
     * 
     * @return lOBHierFlagged
     */
    public List<String> getLobHierFlagged() {
        return lobHierFlagged;
    }

    /**
     * Sets the lOBHierFlagged value for this LOBHierarchyConstraintsSourceInfo.
     * 
     * @param lOBHierFlagged
     */
    @XmlElementWrapper(name = "LOBHierFlagged")
    @XmlElement(name = "selectedOid")
    public void setLobHierFlagged(List<String> lOBHierFlagged) {
        this.lobHierFlagged = lOBHierFlagged;
    }

    /**
     * Gets the lOBDetailLevel value for this LOBHierarchyConstraintsSourceInfo.
     * 
     * @return lOBDetailLevel
     */
    public String getLOBDetailLevel() {
        return lOBDetailLevel;
    }

    /**
     * Sets the lOBDetailLevel value for this LOBHierarchyConstraintsSourceInfo.
     * 
     * @param lOBDetailLevel
     */
    @XmlElement(name = "LOBDetailLevel")
    public void setLOBDetailLevel(String lOBDetailLevel) {
        this.lOBDetailLevel = lOBDetailLevel;
    }

	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((lOBDetailLevel == null) ? 0 : lOBDetailLevel.hashCode());
		result = prime * result
				+ ((lOBHierCompOid == null) ? 0 : lOBHierCompOid.hashCode());
		result = prime
				* result
				+ ((lOBHierSelectedOid == null) ? 0 : lOBHierSelectedOid
						.hashCode());
		result = prime * result
				+ ((lobHierFlagged == null) ? 0 : lobHierFlagged.hashCode());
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
		if (!(obj instanceof LOBHierarchyConstraintsSourceInfo))
			return false;
		LOBHierarchyConstraintsSourceInfo other = (LOBHierarchyConstraintsSourceInfo) obj;
		if (lOBDetailLevel == null) {
			if (other.lOBDetailLevel != null)
				return false;
		} else if (!lOBDetailLevel.equals(other.lOBDetailLevel))
			return false;
		if (lOBHierCompOid == null) {
			if (other.lOBHierCompOid != null)
				return false;
		} else if (!lOBHierCompOid.equals(other.lOBHierCompOid))
			return false;
		if (lOBHierSelectedOid == null) {
			if (other.lOBHierSelectedOid != null)
				return false;
		} else if (!lOBHierSelectedOid.equals(other.lOBHierSelectedOid))
			return false;
		if (lobHierFlagged == null) {
			if (other.lobHierFlagged != null)
				return false;
		} else if (!lobHierFlagged.equals(other.lobHierFlagged))
			return false;
		return true;
	}

   
    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(LOBHierarchyConstraintsSourceInfo.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeRequest>SourceInfo>SourceLOBHierarchy"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("lOBHierCompOid");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "LOBHierCompOid"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("lOBHierSelectedOid");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "LOBHierSelectedOid"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("lOBDetailLevel");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "LOBDetailLevel"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("lobHierFlagged");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "LOBHierFlagged"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "selectedOid"));
//        typeDesc.addFieldDesc(elemField);
//        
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
//
}
