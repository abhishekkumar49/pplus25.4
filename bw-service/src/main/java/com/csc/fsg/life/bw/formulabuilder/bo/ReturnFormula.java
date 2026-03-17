/*Modifications: T0180*/
package com.csc.fsg.life.bw.formulabuilder.bo;

import java.util.Arrays;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "ReturnFormula")
public class ReturnFormula  implements java.io.Serializable {
    private String returnFormulaOid;
    private String returnFormulaId;
    private String returnFormulaLabel;
    private ReturnPlans[] returnPlans;
    private String returnPlanId;
    
    /**
     * Gets the returnFormulaOid value for this ReturnFormula.
     * 
     * @return returnFormulaOid
     */
    public String getReturnFormulaOid() {
        return returnFormulaOid;
    }

    /**
     * Sets the returnFormulaOid value for this ReturnFormula.
     * 
     * @param returnFormulaOid
     */
    public void setReturnFormulaOid(String returnFormulaOid) {
        this.returnFormulaOid = returnFormulaOid;
    }

    /**
     * Gets the returnFormulaId value for this ReturnFormula.
     * 
     * @return returnFormulaId
     */
    public String getReturnFormulaId() {
        return returnFormulaId;
    }

    /**
     * Sets the returnFormulaId value for this ReturnFormula.
     * 
     * @param returnFormulaId
     */
    public void setReturnFormulaId(String returnFormulaId) {
        this.returnFormulaId = returnFormulaId;
    }

    /**
     * Gets the returnFormulaLabel value for this ReturnFormula.
     * 
     * @return returnFormulaLabel
     */
    public String getReturnFormulaLabel() {
        return returnFormulaLabel;
    }

    /**
     * Sets the returnFormulaLabel value for this ReturnFormula.
     * 
     * @param returnFormulaLabel
     */
    public void setReturnFormulaLabel(String returnFormulaLabel) {
        this.returnFormulaLabel = returnFormulaLabel;
    }
    
	/**
	 * @return the returnPlans
	 */
	public ReturnPlans[] getReturnPlans() {
		return returnPlans;
	}

	/**
	 * @param returnPlans the returnPlans to set
	 */
	@XmlElementWrapper(name = "ReturnPlans")
	@XmlElement(name = "ReturnPlanAssoc")
	public void setReturnPlans(ReturnPlans[] returnPlans) {
		this.returnPlans = returnPlans;
	}

	/**
	 * @return the returnPlanId
	 */
	public String getReturnPlanId() {
		return returnPlanId;
	}

	/**
	 * @param returnPlanId the returnPlanId to set
	 */
	public void setReturnPlanId(String returnPlanId) {
		this.returnPlanId = returnPlanId;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((returnFormulaId == null) ? 0 : returnFormulaId.hashCode());
		result = prime
				* result
				+ ((returnFormulaLabel == null) ? 0 : returnFormulaLabel
						.hashCode());
		result = prime
				* result
				+ ((returnFormulaOid == null) ? 0 : returnFormulaOid.hashCode());
		result = prime * result
				+ ((returnPlanId == null) ? 0 : returnPlanId.hashCode());
		result = prime * result + Arrays.hashCode(returnPlans);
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
		if (!(obj instanceof ReturnFormula))
			return false;
		ReturnFormula other = (ReturnFormula) obj;
		if (returnFormulaId == null) {
			if (other.returnFormulaId != null)
				return false;
		} else if (!returnFormulaId.equals(other.returnFormulaId))
			return false;
		if (returnFormulaLabel == null) {
			if (other.returnFormulaLabel != null)
				return false;
		} else if (!returnFormulaLabel.equals(other.returnFormulaLabel))
			return false;
		if (returnFormulaOid == null) {
			if (other.returnFormulaOid != null)
				return false;
		} else if (!returnFormulaOid.equals(other.returnFormulaOid))
			return false;
		if (returnPlanId == null) {
			if (other.returnPlanId != null)
				return false;
		} else if (!returnPlanId.equals(other.returnPlanId))
			return false;
		if (!Arrays.equals(returnPlans, other.returnPlans))
			return false;
		return true;
	}

	

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(ReturnFormula.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeResponse>FormulaReturn>FormulaList>ReturnFormula"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("returnFormulaOid");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnFormulaOid"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("returnFormulaId");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnFormulaId"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("returnFormulaLabel");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnFormulaLabel"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("returnPlanId");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnPlanId"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("returnPlans");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "ReturnPlans"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>>TXLife>TXLifeResponse>FormulaReturn>FormulaList>ReturnFormula>ReturnPlans>ReturnPlanAssoc"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "ReturnPlanAssoc"));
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
