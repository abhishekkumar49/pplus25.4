/*Modifications: T0180*/
package com.csc.fsg.life.bw.plan.bo;

import jakarta.xml.bind.annotation.XmlRootElement;


@XmlRootElement(name = "OtherConstraint")
public class OtherConstraintSourceInfo  implements java.io.Serializable {
	
    private String otherConstraintsOid;
    private String otherConstraintsAction;
    private String otherConstraintsTable;
    private String otherConstraintsField;
    private String otherConstraintsOper;
    private String otherConstraintsData;
    private String otherConstraintsType;

    /**
     * Gets the otherConstraintsOid value for this OtherConstraintSourceInfo.
     * 
     * @return otherConstraintsOid
     */
    public String getOtherConstraintsOid() {
        return otherConstraintsOid;
    }

    /**
     * Sets the otherConstraintsOid value for this OtherConstraintSourceInfo.
     * 
     * @param otherConstraintsOid
     */
    public void setOtherConstraintsOid(String otherConstraintsOid) {
        this.otherConstraintsOid = otherConstraintsOid;
    }

    /**
     * Gets the otherConstraintsAction value for this OtherConstraintSourceInfo.
     * 
     * @return otherConstraintsAction
     */
    public String getOtherConstraintsAction() {
        return otherConstraintsAction;
    }

    /**
     * Sets the otherConstraintsAction value for this OtherConstraintSourceInfo.
     * 
     * @param otherConstraintsAction
     */
    public void setOtherConstraintsAction(String otherConstraintsAction) {
        this.otherConstraintsAction = otherConstraintsAction;
    }

    /**
     * Gets the otherConstraintsTable value for this OtherConstraintSourceInfo.
     * 
     * @return otherConstraintsTable
     */
    public String getOtherConstraintsTable() {
        return otherConstraintsTable;
    }

    /**
     * Sets the otherConstraintsTable value for this OtherConstraintSourceInfo.
     * 
     * @param otherConstraintsTable
     */
    public void setOtherConstraintsTable(String otherConstraintsTable) {
        this.otherConstraintsTable = otherConstraintsTable;
    }

    /**
     * Gets the otherConstraintsField value for this OtherConstraintSourceInfo.
     * 
     * @return otherConstraintsField
     */
    public String getOtherConstraintsField() {
        return otherConstraintsField;
    }

    /**
     * Sets the otherConstraintsField value for this OtherConstraintSourceInfo.
     * 
     * @param otherConstraintsField
     */
    public void setOtherConstraintsField(String otherConstraintsField) {
        this.otherConstraintsField = otherConstraintsField;
    }

    /**
     * Gets the otherConstraintsOper value for this OtherConstraintSourceInfo.
     * 
     * @return otherConstraintsOper
     */
    public String getOtherConstraintsOper() {
        return otherConstraintsOper;
    }

    /**
     * Sets the otherConstraintsOper value for this OtherConstraintSourceInfo.
     * 
     * @param otherConstraintsOper
     */
    public void setOtherConstraintsOper(String otherConstraintsOper) {
        this.otherConstraintsOper = otherConstraintsOper;
    }

    /**
     * Gets the otherConstraintsData value for this OtherConstraintSourceInfo.
     * 
     * @return otherConstraintsData
     */
    public String getOtherConstraintsData() {
        return otherConstraintsData;
    }

    /**
     * Sets the otherConstraintsData value for this OtherConstraintSourceInfo.
     * 
     * @param otherConstraintsData
     */
    public void setOtherConstraintsData(String otherConstraintsData) {
        this.otherConstraintsData = otherConstraintsData;
    }

    /**
     * Gets the otherConstraintsType value for this OtherConstraintSourceInfo.
     * 
     * @return otherConstraintsType
     */
    public String getOtherConstraintsType() {
        return otherConstraintsType;
    }

    /**
     * Sets the otherConstraintsType value for this OtherConstraintSourceInfo.
     * 
     * @param otherConstraintsType
     */
    public void setOtherConstraintsType(String otherConstraintsType) {
        this.otherConstraintsType = otherConstraintsType;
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
				+ ((otherConstraintsAction == null) ? 0
						: otherConstraintsAction.hashCode());
		result = prime
				* result
				+ ((otherConstraintsData == null) ? 0 : otherConstraintsData
						.hashCode());
		result = prime
				* result
				+ ((otherConstraintsField == null) ? 0 : otherConstraintsField
						.hashCode());
		result = prime
				* result
				+ ((otherConstraintsOid == null) ? 0 : otherConstraintsOid
						.hashCode());
		result = prime
				* result
				+ ((otherConstraintsOper == null) ? 0 : otherConstraintsOper
						.hashCode());
		result = prime
				* result
				+ ((otherConstraintsTable == null) ? 0 : otherConstraintsTable
						.hashCode());
		result = prime
				* result
				+ ((otherConstraintsType == null) ? 0 : otherConstraintsType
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
		if (!(obj instanceof OtherConstraintSourceInfo))
			return false;
		OtherConstraintSourceInfo other = (OtherConstraintSourceInfo) obj;
		if (otherConstraintsAction == null) {
			if (other.otherConstraintsAction != null)
				return false;
		} else if (!otherConstraintsAction.equals(other.otherConstraintsAction))
			return false;
		if (otherConstraintsData == null) {
			if (other.otherConstraintsData != null)
				return false;
		} else if (!otherConstraintsData.equals(other.otherConstraintsData))
			return false;
		if (otherConstraintsField == null) {
			if (other.otherConstraintsField != null)
				return false;
		} else if (!otherConstraintsField.equals(other.otherConstraintsField))
			return false;
		if (otherConstraintsOid == null) {
			if (other.otherConstraintsOid != null)
				return false;
		} else if (!otherConstraintsOid.equals(other.otherConstraintsOid))
			return false;
		if (otherConstraintsOper == null) {
			if (other.otherConstraintsOper != null)
				return false;
		} else if (!otherConstraintsOper.equals(other.otherConstraintsOper))
			return false;
		if (otherConstraintsTable == null) {
			if (other.otherConstraintsTable != null)
				return false;
		} else if (!otherConstraintsTable.equals(other.otherConstraintsTable))
			return false;
		if (otherConstraintsType == null) {
			if (other.otherConstraintsType != null)
				return false;
		} else if (!otherConstraintsType.equals(other.otherConstraintsType))
			return false;
		return true;
	}
   

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(OtherConstraintSourceInfo.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeRequest>SourceInfo>SourceOther>OtherConstraint"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("otherConstraintsOid");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "otherConstraintsOid"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("otherConstraintsAction");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "otherConstraintsAction"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("otherConstraintsTable");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "otherConstraintsTable"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("otherConstraintsField");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "otherConstraintsField"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("otherConstraintsOper");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "otherConstraintsOper"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("otherConstraintsData");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "otherConstraintsData"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("otherConstraintsType");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "otherConstraintsType"));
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
