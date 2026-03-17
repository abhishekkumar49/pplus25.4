/*Modifications: T0180*/
package com.csc.fsg.life.bw.plan.bo;

import java.util.List;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "ReturnTypeList")
public class MiscConstraints  implements java.io.Serializable {
   
	private List<String> returnCodeList;
    private List<String> returnDisplayList;
    private List<String> returnSelected;

    /**
     * Gets the returnCodeList value for this MiscConstraints.
     * 
     * @return returnCodeList
     */
    public List<String> getReturnCodeList() {
        return returnCodeList;
    }

    /**
     * Sets the returnCodeList value for this MiscConstraints.
     * 
     * @param returnCodeList
     */
    @XmlElementWrapper(name = "ReturnCodeList")
    @XmlElement(name = "returnCode")
    public void setReturnCodeList(List<String> returnCodeList) {
        this.returnCodeList = returnCodeList;
    }

    /**
     * Gets the returnDisplayList value for this MiscConstraints.
     * 
     * @return returnDisplayList
     */
    public List<String> getReturnDisplayList() {
        return returnDisplayList;
    }

    /**
     * Sets the returnDisplayList value for this MiscConstraints.
     * 
     * @param returnDisplayList
     */
    @XmlElementWrapper(name = "ReturnDisplayList")
    @XmlElement(name = "returnDisplay")
    public void setReturnDisplayList(List<String> returnDisplayList) {
        this.returnDisplayList = returnDisplayList;
    }

    /**
     * Gets the returnSelected value for this MiscConstraints.
     * 
     * @return returnSelected
     */
    public List<String> getReturnSelected() {
        return returnSelected;
    }

    /**
     * Sets the returnSelected value for this MiscConstraints.
     * 
     * @param returnSelected
     */
    @XmlElementWrapper(name = "ReturnSelected")
    @XmlElement(name = "returnSelected")
    public void setReturnSelected(List<String> returnSelected) {
        this.returnSelected = returnSelected;
    }

	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((returnCodeList == null) ? 0 : returnCodeList.hashCode());
		result = prime
				* result
				+ ((returnDisplayList == null) ? 0 : returnDisplayList
						.hashCode());
		result = prime * result
				+ ((returnSelected == null) ? 0 : returnSelected.hashCode());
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
		if (!(obj instanceof MiscConstraints))
			return false;
		MiscConstraints other = (MiscConstraints) obj;
		if (returnCodeList == null) {
			if (other.returnCodeList != null)
				return false;
		} else if (!returnCodeList.equals(other.returnCodeList))
			return false;
		if (returnDisplayList == null) {
			if (other.returnDisplayList != null)
				return false;
		} else if (!returnDisplayList.equals(other.returnDisplayList))
			return false;
		if (returnSelected == null) {
			if (other.returnSelected != null)
				return false;
		} else if (!returnSelected.equals(other.returnSelected))
			return false;
		return true;
	}

   

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(MiscConstraints.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeResponse>ReturnConstraints>MiscStatus>ReturnTypeList"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("returnCodeList");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "ReturnCodeList"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "returnCode"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("returnDisplayList");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "ReturnDisplayList"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "returnDisplay"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("returnSelected");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "ReturnSelected"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "returnSelected"));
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
