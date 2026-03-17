/*Modifications: T0180*/
package com.csc.fsg.life.bw.hierarchy.bo;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;

import com.csc.fsg.life.bw.arch.bo.LoginResponse;

@XmlRootElement(name = "TXLifeResponse")
public class GroupPlanHierarchyResponse extends LoginResponse implements java.io.Serializable {
	  
    private String error_message;
    private GroupPlanHierarchyReturn groupPlanHierReturn;
    private GroupPlanHierarchyReturnSearchGroup[] searchResult;
    
    private SearchHierarchyLevel[] returnSearchPath;   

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
     * Gets the groupPlanHierReturn value for this GroupPlanHierarchyResponse.
     * 
     * @return groupPlanHierReturn
     */
    public GroupPlanHierarchyReturn getGroupPlanHierReturn() {
        return groupPlanHierReturn;
    }

    /**
     * Sets the groupPlanHierReturn value for this GroupPlanHierarchyResponse.
     * 
     * @param groupPlanHierReturn
     */
    @XmlElement(name = "GRPHierReturn")
    public void setGroupPlanHierReturn(GroupPlanHierarchyReturn groupPlanHierReturn) {
        this.groupPlanHierReturn = groupPlanHierReturn;
    }
    
    /**
     * Gets the searchResult value for this GroupPlanHierarchyResponse.
     * 
     * @return searchResult
     */
    public GroupPlanHierarchyReturnSearchGroup[] getSearchResult() {
        return searchResult;
    }

    /**
     * Sets the searchResult value for this GroupPlanHierarchyResponse.
     * 
     * @param searchResult
     */
    @XmlElementWrapper(name = "ReturnSearch")
    @XmlElement(name = "ReturnSearchGroup")
    public void setSearchResult(GroupPlanHierarchyReturnSearchGroup[] searchResult) {
        this.searchResult = searchResult;
    }
    
    /**
     * Gets the searchResult value for this GroupPlanHierarchyResponse.
     * 
     * @return searchResult
     *//*
    public GroupPlanHierarchySearchResult getSearchResult() {
        return searchResult;
    }


    *//**
     * Sets the searchResult value for this GroupPlanHierarchyResponse.
     * 
     * @param searchResult
     *//*
    public void setSearchResult(GroupPlanHierarchySearchResult searchResult) {
        this.searchResult = searchResult;
    }*/

    /**
     * Gets the returnSearchPath value for this GroupPlanHierarchyResponse.
     * 
     * @return returnSearchPath
     */
    public SearchHierarchyLevel[] getReturnSearchPath() {
        return returnSearchPath;
    }

    /**
     * Sets the returnSearchPath value for this GroupPlanHierarchyResponse.
     * 
     * @param returnSearchPath
     */
    @XmlElementWrapper(name = "ReturnSearchPath")
    @XmlElement(name = "ReturnSearchHierLevel")
    public void setReturnSearchPath(SearchHierarchyLevel[] returnSearchPath) {
        this.returnSearchPath = returnSearchPath;
    }

    private Object __equalsCalc = null;
    public synchronized boolean equals(Object obj) {
        if (!(obj instanceof GroupPlanHierarchyResponse)) return false;
        GroupPlanHierarchyResponse other = (GroupPlanHierarchyResponse) obj;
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
            ((this.groupPlanHierReturn==null && other.getGroupPlanHierReturn()==null) || 
             (this.groupPlanHierReturn!=null &&
              this.groupPlanHierReturn.equals(other.getGroupPlanHierReturn())))&&
            ((this.searchResult==null && other.getSearchResult()==null) || 
             (this.searchResult!=null &&
              this.searchResult.equals(other.getSearchResult()))) &&
            ((this.returnSearchPath==null && other.getReturnSearchPath()==null) || 
             (this.returnSearchPath!=null &&
              java.util.Arrays.equals(this.returnSearchPath, other.getReturnSearchPath())));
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
        if (getGroupPlanHierReturn() != null) {
            _hashCode += getGroupPlanHierReturn().hashCode();
        }
        if (getError_message() != null) {
            _hashCode += getError_message().hashCode();
        }
       /* if (getSearchResult() != null) {
            _hashCode += getSearchResult().hashCode();
        }*/
        if (getSearchResult() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getSearchResult());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getSearchResult(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getReturnSearchPath() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getReturnSearchPath());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getReturnSearchPath(), i);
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
//        new org.apache.axis.description.TypeDesc(GroupPlanHierarchyResponse.class, true);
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
//        elemField.setFieldName("groupPlanHierReturn");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "GRPHierReturn"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>TXLife>TXLifeResponse>GRPHierReturn"));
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
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>ReturnSearch>ReturnSearchGroup"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "ReturnSearchGroup"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("returnSearchPath");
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
