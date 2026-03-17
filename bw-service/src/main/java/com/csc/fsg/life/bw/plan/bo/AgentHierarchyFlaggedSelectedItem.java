package com.csc.fsg.life.bw.plan.bo;

import jakarta.xml.bind.annotation.XmlRootElement;

/*Modifications: T0180*/

@XmlRootElement(name = "SelectedItem")
public class AgentHierarchyFlaggedSelectedItem  implements java.io.Serializable {
    private String selectedOid;
    private String selectedLabel;

    /**
     * Gets the selectedOid value for this AgentHierarchyFlaggedSelectedItem.
     * 
     * @return selectedOid
     */
    public String getSelectedOid() {
        return selectedOid;
    }

    /**
     * Sets the selectedOid value for this AgentHierarchyFlaggedSelectedItem.
     * 
     * @param selectedOid
     */
    public void setSelectedOid(String selectedOid) {
        this.selectedOid = selectedOid;
    }

    /**
     * Gets the selectedLabel value for this AgentHierarchyFlaggedSelectedItem.
     * 
     * @return selectedLabel
     */
    public String getSelectedLabel() {
        return selectedLabel;
    }

    /**
     * Sets the selectedLabel value for this AgentHierarchyFlaggedSelectedItem.
     * 
     * @param selectedLabel
     */
    public void setSelectedLabel(String selectedLabel) {
        this.selectedLabel = selectedLabel;
    }

	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((selectedLabel == null) ? 0 : selectedLabel.hashCode());
		result = prime * result
				+ ((selectedOid == null) ? 0 : selectedOid.hashCode());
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
		if (!(obj instanceof AgentHierarchyFlaggedSelectedItem))
			return false;
		AgentHierarchyFlaggedSelectedItem other = (AgentHierarchyFlaggedSelectedItem) obj;
		if (selectedLabel == null) {
			if (other.selectedLabel != null)
				return false;
		} else if (!selectedLabel.equals(other.selectedLabel))
			return false;
		if (selectedOid == null) {
			if (other.selectedOid != null)
				return false;
		} else if (!selectedOid.equals(other.selectedOid))
			return false;
		return true;
	}

    

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(AgentHierarchyFlaggedSelectedItem.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>TXLife>TXLifeResponse>ReturnConstraints>ReturnAgentHierarchy>AgentHierFlagged>SelectedItem"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("selectedOid");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "selectedOid"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("selectedLabel");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "selectedLabel"));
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
//
}
