/*Modifications: T0180*/
package com.csc.fsg.life.bw.hierarchy.bo;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "ReturnUnassOffice")
public class PhysicalHierarchyUnassignedOffice  implements java.io.Serializable {
	
    private String officeOid;
    private String officeName;

    /**
     * Gets the officeOid value for this PhysicalHierarchyUnassignedOffice.
     * 
     * @return officeOid
     */
    public String getOfficeOid() {
        return officeOid;
    }

    /**
     * Sets the officeOid value for this PhysicalHierarchyUnassignedOffice.
     * 
     * @param officeOid
     */
    @XmlElement(name = "returnOfficeOid")
    public void setOfficeOid(String officeOid) {
        this.officeOid = officeOid;
    }

    /**
     * Gets the officeName value for this PhysicalHierarchyUnassignedOffice.
     * 
     * @return officeName
     */
    public String getOfficeName() {
        return officeName;
    }

    /**
     * Sets the officeName value for this PhysicalHierarchyUnassignedOffice.
     * 
     * @param officeName
     */
    @XmlElement(name = "returnOfficeName")
    public void setOfficeName(String officeName) {
        this.officeName = officeName;
    }

	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((officeName == null) ? 0 : officeName.hashCode());
		result = prime * result
				+ ((officeOid == null) ? 0 : officeOid.hashCode());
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
		if (!(obj instanceof PhysicalHierarchyUnassignedOffice))
			return false;
		PhysicalHierarchyUnassignedOffice other = (PhysicalHierarchyUnassignedOffice) obj;
		if (officeName == null) {
			if (other.officeName != null)
				return false;
		} else if (!officeName.equals(other.officeName))
			return false;
		if (officeOid == null) {
			if (other.officeOid != null)
				return false;
		} else if (!officeOid.equals(other.officeOid))
			return false;
		return true;
	}
  

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(PhysicalHierarchyUnassignedOffice.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeResponse>PhysHierReturn>ReturnUnassOffices>ReturnUnassOffice"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("officeOid");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnOfficeOid"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("officeName");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnOfficeName"));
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
