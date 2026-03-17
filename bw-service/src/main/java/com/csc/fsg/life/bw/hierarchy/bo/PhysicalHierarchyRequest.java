/*Modifications: T0180*/
package com.csc.fsg.life.bw.hierarchy.bo;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

import com.csc.fsg.life.bw.arch.bo.LoginRequest;

@XmlRootElement(name = "TXLifeRequest")
public class PhysicalHierarchyRequest extends LoginRequest  implements java.io.Serializable {

    private PhysicalHierarchySourceInfo sourceInfo;

    public PhysicalHierarchyRequest() {
    	// Set Default values
    	transRefGUID = "PhysHier";
    	transType = "100";
    }    

    /**
     * Gets the sourceInfo value for this PhysicalHierarchyRequest.
     * 
     * @return sourceInfo
     */
    public PhysicalHierarchySourceInfo getSourceInfo() {
        return sourceInfo;
    }

    /**
     * Sets the sourceInfo value for this PhysicalHierarchyRequest.
     * 
     * @param sourceInfo
     */
    @XmlElement(name = "SourceInfo")
    public void setSourceInfo(PhysicalHierarchySourceInfo sourceInfo) {
        this.sourceInfo = sourceInfo;
    }

	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result
				+ ((sourceInfo == null) ? 0 : sourceInfo.hashCode());
		return result;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#equals(java.lang.Object)
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!super.equals(obj))
			return false;
		if (!(obj instanceof PhysicalHierarchyRequest))
			return false;
		PhysicalHierarchyRequest other = (PhysicalHierarchyRequest) obj;
		if (sourceInfo == null) {
			if (other.sourceInfo != null)
				return false;
		} else if (!sourceInfo.equals(other.sourceInfo))
			return false;
		return true;
	}

   

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(PhysicalHierarchyRequest.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>TXLife>TXLifeRequest"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("transRefGUID");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "transRefGUID"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("transType");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "transType"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("transSubType");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "transSubType"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfo");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "SourceInfo"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>TXLife>TXLifeRequest>SourceInfo"));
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
