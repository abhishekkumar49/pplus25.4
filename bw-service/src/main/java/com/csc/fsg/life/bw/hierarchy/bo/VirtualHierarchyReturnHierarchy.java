/*Modifications: T0180*/
package com.csc.fsg.life.bw.hierarchy.bo;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "ReturnHier")
public class VirtualHierarchyReturnHierarchy  implements java.io.Serializable {
	
    private String hierOid;
    private String hierName;

    /**
     * Gets the hierOid value for this VirtualHierarchyReturnHierarchy.
     * 
     * @return hierOid
     */
    public String getHierOid() {
        return hierOid;
    }

    /**
     * Sets the hierOid value for this VirtualHierarchyReturnHierarchy.
     * 
     * @param hierOid
     */
    @XmlElement(name = "returnHierOid")
    public void setHierOid(String hierOid) {
        this.hierOid = hierOid;
    }

    /**
     * Gets the hierName value for this VirtualHierarchyReturnHierarchy.
     * 
     * @return hierName
     */
    public String getHierName() {
        return hierName;
    }

    /**
     * Sets the hierName value for this VirtualHierarchyReturnHierarchy.
     * 
     * @param hierName
     */
    @XmlElement(name = "returnHierName")
    public void setHierName(String hierName) {
        this.hierName = hierName;
    }

	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((hierName == null) ? 0 : hierName.hashCode());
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
		if (!(obj instanceof VirtualHierarchyReturnHierarchy))
			return false;
		VirtualHierarchyReturnHierarchy other = (VirtualHierarchyReturnHierarchy) obj;
		if (hierName == null) {
			if (other.hierName != null)
				return false;
		} else if (!hierName.equals(other.hierName))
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
//        new org.apache.axis.description.TypeDesc(VirtualHierarchyReturnHierarchy.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>VirtHierReturn>ReturnHier"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("hierOid");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnHierOid"));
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
