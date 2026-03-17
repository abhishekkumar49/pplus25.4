/*Modifications: T0180*/
package com.csc.fsg.life.bw.hierarchy.bo;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;

import com.csc.fsg.life.bw.arch.bo.LoginResponse;

@XmlRootElement(name = "TXLifeResponse")
public class PhysicalHierarchyResponse extends LoginResponse implements java.io.Serializable {
	
    private String error_message;
    private PhysicalHierarchySearchResult searchResult;
    private PhysicalHierarchyReturn physHierReturn;
    private PhysicalHierarchyState[] stateList;
    private PhysicalHierarchySearchHierLevel[] searchHierLevel;

    /**
	 * @return the stateList
	 */
	public PhysicalHierarchyState[] getStateList() {
		return stateList;
	}

	/**
	 * @param stateList the stateList to set
	 */
	@XmlElementWrapper(name = "StateList")
	@XmlElement(name = "State")
	public void setStateList(PhysicalHierarchyState[] stateList) {
		this.stateList = stateList;
	}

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
     * Gets the searchResult value for this PhysicalHierarchyResponse.
     * 
     * @return searchResult
     */
    public PhysicalHierarchySearchResult getSearchResult() {
        return searchResult;
    }

    /**
     * Sets the searchResult value for this PhysicalHierarchyResponse.
     * 
     * @param searchResult
     */
    @XmlElement(name = "ReturnSearch")
    public void setSearchResult(PhysicalHierarchySearchResult searchResult) {
        this.searchResult = searchResult;
    }

    /**
     * Gets the physHierReturn value for this PhysicalHierarchyResponse.
     * 
     * @return physHierReturn
     */
    public PhysicalHierarchyReturn getPhysHierReturn() {
        return physHierReturn;
    }

    /**
     * Sets the physHierReturn value for this PhysicalHierarchyResponse.
     * 
     * @param physHierReturn
     */
    @XmlElement(name = "PhysHierReturn")
    public void setPhysHierReturn(PhysicalHierarchyReturn physHierReturn) {
        this.physHierReturn = physHierReturn;
    }
    
    /**
     * Gets the searchHierLevel value for this PhysicalHierarchyResponse.
     * 
     * @return searchHierLevel
     */
    public PhysicalHierarchySearchHierLevel[] getSearchHierLevel() {
        return searchHierLevel;
    }

    /**
     * Sets the searchHierLevel value for this PhysicalHierarchyResponse.
     * 
     * @param searchHierLevel
     */
    @XmlElementWrapper(name = "ReturnSearchPath")
    @XmlElement(name = "ReturnSearchHierLevel")
    public void setSearchHierLevel(PhysicalHierarchySearchHierLevel[] searchHierLevel) {
        this.searchHierLevel = searchHierLevel;
    }

    private Object __equalsCalc = null;
    public synchronized boolean equals(Object obj) {
        if (!(obj instanceof PhysicalHierarchyResponse)) return false;
        PhysicalHierarchyResponse other = (PhysicalHierarchyResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.transRefGUID==null && other.getTransRefGUID()==null) || 
             (this.transRefGUID!=null &&
              this.transRefGUID.equals(other.getTransRefGUID()))) &&
            ((this.transType==null && other.getTransType()==null) || 
             (this.transType!=null &&
              this.transType.equals(other.getTransType()))) &&
            ((this.transSubType==null && other.getTransSubType()==null) || 
             (this.transSubType!=null &&
              this.transSubType.equals(other.getTransSubType()))) &&
            ((this.error_message==null && other.getError_message()==null) || 
             (this.error_message!=null &&
              this.error_message.equals(other.getError_message()))) &&
            ((this.searchResult==null && other.getSearchResult()==null) || 
             (this.searchResult!=null &&
              this.searchResult.equals(other.getSearchResult()))) &&
            ((this.physHierReturn==null && other.getPhysHierReturn()==null) || 
             (this.physHierReturn!=null &&
              this.physHierReturn.equals(other.getPhysHierReturn())))&&
        ((this.stateList==null && other.getStateList()==null) || 
                (this.stateList!=null &&
                 java.util.Arrays.equals(this.stateList, other.getStateList())));
           
        __equalsCalc = null;
        return _equals;
    }

    private boolean __hashCodeCalc = false;
    public synchronized int hashCode() {
        if (__hashCodeCalc) {
            return 0;
        }
        __hashCodeCalc = true;
        int _hashCode = 1;
        if (getTransRefGUID() != null) {
            _hashCode += getTransRefGUID().hashCode();
        }
        if (getTransType() != null) {
            _hashCode += getTransType().hashCode();
        }
        if (getTransSubType() != null) {
            _hashCode += getTransSubType().hashCode();
        }
        if (getError_message() != null) {
            _hashCode += getError_message().hashCode();
        }
        if (getSearchResult() != null) {
            _hashCode += getSearchResult().hashCode();
        }
        if (getPhysHierReturn() != null) {
            _hashCode += getPhysHierReturn().hashCode();
        }
        if (getStateList() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getStateList());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getStateList(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
       
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(PhysicalHierarchyResponse.class, true);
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
//        elemField.setFieldName("searchResult");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "ReturnSearch"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>TXLife>TXLifeResponse>ReturnSearch"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("physHierReturn");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "PhysHierReturn"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>TXLife>TXLifeResponse>PhysHierReturn"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("stateList");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "StateList"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>StateList>State"));
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "State"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("searchHierLevel");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "ReturnSearchPath"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>ReturnSearchPath>ReturnSearchHierLevel"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "ReturnSearchHierLevel"));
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
