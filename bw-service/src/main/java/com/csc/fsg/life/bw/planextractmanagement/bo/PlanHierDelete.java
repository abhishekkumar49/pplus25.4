/*Modifications: T0180*/
package com.csc.fsg.life.bw.planextractmanagement.bo;

import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class PlanHierDelete  implements java.io.Serializable {
   
	private String planHierStatus;
    private String planHierOid;

    /**
     * Gets the planHierStatus value for this PlanHierDelete.
     * 
     * @return planHierStatus
     */
    public String getPlanHierStatus() {
        return planHierStatus;
    }

    /**
     * Sets the planHierStatus value for this PlanHierDelete.
     * 
     * @param planHierStatus
     */
    public void setPlanHierStatus(String planHierStatus) {
        this.planHierStatus = planHierStatus;
    }

    /**
     * Gets the planHierOid value for this PlanHierDelete.
     * 
     * @return planHierOid
     */
    public String getPlanHierOid() {
        return planHierOid;
    }

    /**
     * Sets the planHierOid value for this PlanHierDelete.
     * 
     * @param planHierOid
     */
    public void setPlanHierOid(String planHierOid) {
        this.planHierOid = planHierOid;
    }

	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((planHierOid == null) ? 0 : planHierOid.hashCode());
		result = prime * result
				+ ((planHierStatus == null) ? 0 : planHierStatus.hashCode());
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
		if (!(obj instanceof PlanHierDelete))
			return false;
		PlanHierDelete other = (PlanHierDelete) obj;
		if (planHierOid == null) {
			if (other.planHierOid != null)
				return false;
		} else if (!planHierOid.equals(other.planHierOid))
			return false;
		if (planHierStatus == null) {
			if (other.planHierStatus != null)
				return false;
		} else if (!planHierStatus.equals(other.planHierStatus))
			return false;
		return true;
	}

  
    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(PlanHierDelete.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>PlanHierReturn>PlanHierDelete"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("planHierStatus");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "planHierStatus"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("planHierOid");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "planHierOid"));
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
