package com.csc.fsg.life.bw.plan.bo;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

/*Modifications: T0180*/

@XmlRootElement(name = "AvailableItem")
public class AgentHierarchyAvailableItem  implements java.io.Serializable {
	
    private String hierOid;
    private String hierLabel;
    private String expandedBusObj;

    /**
     * Gets the hierOid value for this AgentHierarchyAvailableItem.
     * 
     * @return hierOid
     */
    public String getHierOid() {
        return hierOid;
    }

    /**
     * Sets the hierOid value for this AgentHierarchyAvailableItem.
     * 
     * @param hierOid
     */
    public void setHierOid(String hierOid) {
        this.hierOid = hierOid;
    }

    /**
     * Gets the hierLabel value for this AgentHierarchyAvailableItem.
     * 
     * @return hierLabel
     */
    public String getHierLabel() {
        return hierLabel;
    }

    /**
     * Sets the hierLabel value for this AgentHierarchyAvailableItem.
     * 
     * @param hierLabel
     */
    public void setHierLabel(String hierLabel) {
        this.hierLabel = hierLabel;
    }
    
    /**
     * Gets the expandedBusObj value for this AgentHierarchyAvailableItem.
     * 
     * @return expandedBusObj
     */
    public String getExpandedBusObj() {
        return expandedBusObj;
    }

    /**
     * Sets the expandedBusObj value for this AgentHierarchyAvailableItem.
     * 
     * @param expandedBusObj
     */
    @XmlElement(name = "returnExpandedBusObj")
    public void setExpandedBusObj(String expandedBusObj) {
        this.expandedBusObj = expandedBusObj;
    }

	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((expandedBusObj == null) ? 0 : expandedBusObj.hashCode());
		result = prime * result
				+ ((hierLabel == null) ? 0 : hierLabel.hashCode());
		result = prime * result + ((hierOid == null) ? 0 : hierOid.hashCode());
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
		if (!(obj instanceof AgentHierarchyAvailableItem))
			return false;
		AgentHierarchyAvailableItem other = (AgentHierarchyAvailableItem) obj;
		if (expandedBusObj == null) {
			if (other.expandedBusObj != null)
				return false;
		} else if (!expandedBusObj.equals(other.expandedBusObj))
			return false;
		if (hierLabel == null) {
			if (other.hierLabel != null)
				return false;
		} else if (!hierLabel.equals(other.hierLabel))
			return false;
		if (hierOid == null) {
			if (other.hierOid != null)
				return false;
		} else if (!hierOid.equals(other.hierOid))
			return false;
		return true;
	}
    
   

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(AgentHierarchyAvailableItem.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>TXLife>TXLifeResponse>ReturnConstraints>ReturnAgentHierarchy>AgentHierAvailable>AvailableItem"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("hierOid");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "hierOid"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("hierLabel");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "hierLabel"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("expandedBusObj");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnExpandedBusObj"));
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
