/*Modifications: T0180*/
package com.csc.fsg.life.bw.planextractmanagement.bo;

import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "UpdateItem")
public class PlanExtractSourceInfoUpdateList  implements java.io.Serializable {
   
	private String updateItemType;
    private String updatePlanRelation;
    private String updateGeneration;
    private String updatePlanLink;
    private String updateField;
    private String updateClass;

   /**
     * Gets the updateItemType value for this PlanExtractSourceInfoUpdateList.
     * 
     * @return updateItemType
     */
    public String getUpdateItemType() {
        return updateItemType;
    }

    /**
     * Sets the updateItemType value for this PlanExtractSourceInfoUpdateList.
     * 
     * @param updateItemType
     */
    public void setUpdateItemType(String updateItemType) {
        this.updateItemType = updateItemType;
    }

    /**
     * Gets the updatePlanRelation value for this PlanExtractSourceInfoUpdateList.
     * 
     * @return updatePlanRelation
     */
    public String getUpdatePlanRelation() {
        return updatePlanRelation;
    }

    /**
     * Sets the updatePlanRelation value for this PlanExtractSourceInfoUpdateList.
     * 
     * @param updatePlanRelation
     */
    public void setUpdatePlanRelation(String updatePlanRelation) {
        this.updatePlanRelation = updatePlanRelation;
    }

    /**
     * Gets the updateGeneration value for this PlanExtractSourceInfoUpdateList.
     * 
     * @return updateGeneration
     */
    public String getUpdateGeneration() {
        return updateGeneration;
    }

    /**
     * Sets the updateGeneration value for this PlanExtractSourceInfoUpdateList.
     * 
     * @param updateGeneration
     */
    public void setUpdateGeneration(String updateGeneration) {
        this.updateGeneration = updateGeneration;
    }

    /**
     * Gets the updatePlanLink value for this PlanExtractSourceInfoUpdateList.
     * 
     * @return updatePlanLink
     */
    public String getUpdatePlanLink() {
        return updatePlanLink;
    }

    /**
     * Sets the updatePlanLink value for this PlanExtractSourceInfoUpdateList.
     * 
     * @param updatePlanLink
     */
    public void setUpdatePlanLink(String updatePlanLink) {
        this.updatePlanLink = updatePlanLink;
    }

    /**
     * Gets the updateField value for this PlanExtractSourceInfoUpdateList.
     * 
     * @return updateField
     */
    public String getUpdateField() {
        return updateField;
    }

    /**
     * Sets the updateField value for this PlanExtractSourceInfoUpdateList.
     * 
     * @param updateField
     */
    public void setUpdateField(String updateField) {
        this.updateField = updateField;
    }

    /**
     * Gets the updateClass value for this PlanExtractSourceInfoUpdateList.
     * 
     * @return updateClass
     */
    public String getUpdateClass() {
        return updateClass;
    }

    /**
     * Sets the updateClass value for this PlanExtractSourceInfoUpdateList.
     * 
     * @param updateClass
     */
    public void setUpdateClass(String updateClass) {
        this.updateClass = updateClass;
    }

	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((updateClass == null) ? 0 : updateClass.hashCode());
		result = prime * result
				+ ((updateField == null) ? 0 : updateField.hashCode());
		result = prime
				* result
				+ ((updateGeneration == null) ? 0 : updateGeneration.hashCode());
		result = prime * result
				+ ((updateItemType == null) ? 0 : updateItemType.hashCode());
		result = prime * result
				+ ((updatePlanLink == null) ? 0 : updatePlanLink.hashCode());
		result = prime
				* result
				+ ((updatePlanRelation == null) ? 0 : updatePlanRelation
						.hashCode());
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
		if (!(obj instanceof PlanExtractSourceInfoUpdateList))
			return false;
		PlanExtractSourceInfoUpdateList other = (PlanExtractSourceInfoUpdateList) obj;
		if (updateClass == null) {
			if (other.updateClass != null)
				return false;
		} else if (!updateClass.equals(other.updateClass))
			return false;
		if (updateField == null) {
			if (other.updateField != null)
				return false;
		} else if (!updateField.equals(other.updateField))
			return false;
		if (updateGeneration == null) {
			if (other.updateGeneration != null)
				return false;
		} else if (!updateGeneration.equals(other.updateGeneration))
			return false;
		if (updateItemType == null) {
			if (other.updateItemType != null)
				return false;
		} else if (!updateItemType.equals(other.updateItemType))
			return false;
		if (updatePlanLink == null) {
			if (other.updatePlanLink != null)
				return false;
		} else if (!updatePlanLink.equals(other.updatePlanLink))
			return false;
		if (updatePlanRelation == null) {
			if (other.updatePlanRelation != null)
				return false;
		} else if (!updatePlanRelation.equals(other.updatePlanRelation))
			return false;
		return true;
	}

    

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(PlanExtractSourceInfoUpdateList.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeRequest>SourceInfo>SourceInfoUpdateList>UpdateItem"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("updateItemType");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "updateItemType"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("updatePlanRelation");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "updatePlanRelation"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("updateGeneration");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "updateGeneration"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("updatePlanLink");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "updatePlanLink"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("updateField");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "updateField"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("updateClass");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "updateClass"));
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
