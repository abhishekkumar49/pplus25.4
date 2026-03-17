/*Modifications: T0180*/
package com.csc.fsg.life.bw.formulabuilder.bo;

import java.io.Serializable;

import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "ReturnPlanAssoc")
public class ReturnPlans implements Serializable {
	private String assocPlanName;
	private String assocPlanOid;
	private String assocPlanId;
	private String assocPlan;
	private String assocPlanLevel;	
	
	/**
	 * @return the assocPlan
	 */
	public String getAssocPlan() {
		return assocPlan;
	}
	
	/**
	 * @param assocPlan the assocPlan to set
	 */
	public void setAssocPlan(String assocPlan) {
		this.assocPlan = assocPlan;
	}
	
	/**
	 * @return the assocPlanName
	 */
	public String getAssocPlanName() {
		return assocPlanName;
	}
	
	/**
	 * @param assocPlanName the assocPlanName to set
	 */
	public void setAssocPlanName(String assocPlanName) {
		this.assocPlanName = assocPlanName;
	}
	
	/**
	 * @return the assocPlanOid
	 */
	public String getAssocPlanOid() {
		return assocPlanOid;
	}
	
	/**
	 * @param assocPlanOid the assocPlanOid to set
	 */
	public void setAssocPlanOid(String assocPlanOid) {
		this.assocPlanOid = assocPlanOid;
	}
	
	/**
	 * @return the assocPlanId
	 */
	public String getAssocPlanId() {
		return assocPlanId;
	}
	
	/**
	 * @param assocPlanId the assocPlanId to set
	 */
	public void setAssocPlanId(String assocPlanId) {
		this.assocPlanId = assocPlanId;
	}
	
	/**
	 * @return the assocPlanLevel
	 */
	public String getAssocPlanLevel() {
		return assocPlanLevel;
	}
	
	/**
	 * @param assocPlanLevel the assocPlanLevel to set
	 */
	public void setAssocPlanLevel(String assocPlanLevel) {
		this.assocPlanLevel = assocPlanLevel;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((assocPlan == null) ? 0 : assocPlan.hashCode());
		result = prime * result
				+ ((assocPlanId == null) ? 0 : assocPlanId.hashCode());
		result = prime * result
				+ ((assocPlanLevel == null) ? 0 : assocPlanLevel.hashCode());
		result = prime * result
				+ ((assocPlanName == null) ? 0 : assocPlanName.hashCode());
		result = prime * result
				+ ((assocPlanOid == null) ? 0 : assocPlanOid.hashCode());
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
		if (!(obj instanceof ReturnPlans))
			return false;
		ReturnPlans other = (ReturnPlans) obj;
		if (assocPlan == null) {
			if (other.assocPlan != null)
				return false;
		} else if (!assocPlan.equals(other.assocPlan))
			return false;
		if (assocPlanId == null) {
			if (other.assocPlanId != null)
				return false;
		} else if (!assocPlanId.equals(other.assocPlanId))
			return false;
		if (assocPlanLevel == null) {
			if (other.assocPlanLevel != null)
				return false;
		} else if (!assocPlanLevel.equals(other.assocPlanLevel))
			return false;
		if (assocPlanName == null) {
			if (other.assocPlanName != null)
				return false;
		} else if (!assocPlanName.equals(other.assocPlanName))
			return false;
		if (assocPlanOid == null) {
			if (other.assocPlanOid != null)
				return false;
		} else if (!assocPlanOid.equals(other.assocPlanOid))
			return false;
		return true;
	}

	
	// Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(ReturnPlans.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>>TXLife>TXLifeResponse>FormulaReturn>FormulaList>ReturnFormula>ReturnPlans>ReturnPlanAssoc"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("assocPlanName");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "assocPlanName"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("assocPlanOid");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "assocPlanOid"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("assocPlanId");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "assocPlanId"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("assocPlan");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "assocPlan"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("assocPlanLevel");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "assocPlanLevel"));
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
