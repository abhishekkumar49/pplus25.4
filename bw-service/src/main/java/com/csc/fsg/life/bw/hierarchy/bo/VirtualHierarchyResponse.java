/*Modifications: T0180*/
package com.csc.fsg.life.bw.hierarchy.bo;

import java.util.Arrays;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;

import com.csc.fsg.life.bw.arch.bo.LoginResponse;

@XmlRootElement(name = "TXLifeResponse")
public class VirtualHierarchyResponse extends LoginResponse implements java.io.Serializable {
	
    private String error_message;
    private VirtualHierarchySearchHierLevel[] searchHierLevel;
    private VirtualHierarchySearchResult searchResult;
    private VirtualHierarchyReturn virtHierReturn;  
    
    /**
	 * @return the error_message
	 */
	public String getError_message() {
		return error_message;
	}

	/**
	 * @param error_message the error_message to set
	 */
	public void setError_message(String error_message) {
		this.error_message = error_message;
	}
    
    /**
     * Gets the searchHierLevel value for this VirtualHierarchyResponse.
     * 
     * @return searchHierLevel
     */
    public VirtualHierarchySearchHierLevel[] getSearchHierLevel() {
        return searchHierLevel;
    }

    /**
     * Sets the searchHierLevel value for this VirtualHierarchyResponse.
     * 
     * @param searchHierLevel
     */
    @XmlElementWrapper(name = "ReturnSearchPath")
    @XmlElement(name = "ReturnSearchHierLevel")
    public void setSearchHierLevel(VirtualHierarchySearchHierLevel[] searchHierLevel) {
        this.searchHierLevel = searchHierLevel;
    }

    /**
     * Gets the searchResult value for this VirtualHierarchyResponse.
     * 
     * @return searchResult
     */
    public VirtualHierarchySearchResult getSearchResult() {
        return searchResult;
    }

    /**
     * Sets the searchResult value for this VirtualHierarchyResponse.
     * 
     * @param searchResult
     */
    @XmlElement(name = "ReturnSearch")
    public void setSearchResult(VirtualHierarchySearchResult searchResult) {
        this.searchResult = searchResult;
    }

    /**
     * Gets the virtHierReturn value for this VirtualHierarchyResponse.
     * 
     * @return virtHierReturn
     */
    public VirtualHierarchyReturn getVirtHierReturn() {
        return virtHierReturn;
    }

    /**
     * Sets the virtHierReturn value for this VirtualHierarchyResponse.
     * 
     * @param virtHierReturn
     */
    @XmlElement(name = "VirtHierReturn")
    public void setVirtHierReturn(VirtualHierarchyReturn virtHierReturn) {
        this.virtHierReturn = virtHierReturn;
    }

	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result
				+ ((error_message == null) ? 0 : error_message.hashCode());
		result = prime * result + Arrays.hashCode(searchHierLevel);
		result = prime * result
				+ ((searchResult == null) ? 0 : searchResult.hashCode());
		result = prime * result
				+ ((virtHierReturn == null) ? 0 : virtHierReturn.hashCode());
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
		if (!(obj instanceof VirtualHierarchyResponse))
			return false;
		VirtualHierarchyResponse other = (VirtualHierarchyResponse) obj;
		if (error_message == null) {
			if (other.error_message != null)
				return false;
		} else if (!error_message.equals(other.error_message))
			return false;
		if (!Arrays.equals(searchHierLevel, other.searchHierLevel))
			return false;
		if (searchResult == null) {
			if (other.searchResult != null)
				return false;
		} else if (!searchResult.equals(other.searchResult))
			return false;
		if (virtHierReturn == null) {
			if (other.virtHierReturn != null)
				return false;
		} else if (!virtHierReturn.equals(other.virtHierReturn))
			return false;
		return true;
	}

    
    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(VirtualHierarchyResponse.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>TXLife>TXLifeResponse"));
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
//        elemField.setFieldName("error_message");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "error_message"));
//        elemField.setXmlType(new javax.xml.namespace.QName("", "string"));
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("searchHierLevel");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "ReturnSearchPath"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>ReturnSearchPath>ReturnSearchHierLevel"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "ReturnSearchHierLevel"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("searchResult");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "ReturnSearch"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>TXLife>TXLifeResponse>ReturnSearch"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("virtHierReturn");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "VirtHierReturn"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>TXLife>TXLifeResponse>VirtHierReturn"));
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
