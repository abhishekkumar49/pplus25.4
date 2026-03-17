/*Modifications: T0180*/
package com.csc.fsg.life.bw.hierarchy.bo;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "ReturnSearchHierLevel")
public class PhysicalHierarchySearchHierLevel  implements java.io.Serializable {
	
    private String searchHierObj;
    private String searchHierName;
    private String searchHierExpandable;
    private String searchHierType;

    /**
     * Gets the searchHierObj value for this PhysicalHierarchySearchHierLevel.
     * 
     * @return searchHierObj
     */
    public String getSearchHierObj() {
        return searchHierObj;
    }

    /**
     * Sets the searchHierObj value for this PhysicalHierarchySearchHierLevel.
     * 
     * @param searchHierObj
     */
    @XmlElement(name = "returnSearchHierObj")
    public void setSearchHierObj(String searchHierObj) {
        this.searchHierObj = searchHierObj;
    }

    /**
     * Gets the searchHierName value for this PhysicalHierarchySearchHierLevel.
     * 
     * @return searchHierName
     */
    public String getSearchHierName() {
        return searchHierName;
    }

    /**
     * Sets the searchHierName value for this PhysicalHierarchySearchHierLevel.
     * 
     * @param searchHierName
     */
    @XmlElement(name = "returnSearchHierName")
    public void setSearchHierName(String searchHierName) {
        this.searchHierName = searchHierName;
    }

    /**
     * Gets the searchHierExpandable value for this PhysicalHierarchySearchHierLevel.
     * 
     * @return searchHierExpandable
     */
    public String getSearchHierExpandable() {
        return searchHierExpandable;
    }

    /**
     * Sets the searchHierExpandable value for this PhysicalHierarchySearchHierLevel.
     * 
     * @param searchHierExpandable
     */
    @XmlElement(name = "returnSearchHierExpandable")
    public void setSearchHierExpandable(String searchHierExpandable) {
        this.searchHierExpandable = searchHierExpandable;
    }

    /**
     * Gets the searchHierType value for this PhysicalHierarchySearchHierLevel.
     * 
     * @return searchHierType
     */
    public String getSearchHierType() {
        return searchHierType;
    }

    /**
     * Sets the searchHierType value for this PhysicalHierarchySearchHierLevel.
     * 
     * @param searchHierType
     */
    @XmlElement(name = "returnSearchHierType")
    public void setSearchHierType(String searchHierType) {
        this.searchHierType = searchHierType;
    }

    private Object __equalsCalc = null;
    public synchronized boolean equals(Object obj) {
        if (!(obj instanceof PhysicalHierarchySearchHierLevel)) return false;
        PhysicalHierarchySearchHierLevel other = (PhysicalHierarchySearchHierLevel) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.searchHierObj==null && other.getSearchHierObj()==null) || 
             (this.searchHierObj!=null &&
              this.searchHierObj.equals(other.getSearchHierObj()))) &&
            ((this.searchHierName==null && other.getSearchHierName()==null) || 
             (this.searchHierName!=null &&
              this.searchHierName.equals(other.getSearchHierName()))) &&
            ((this.searchHierExpandable==null && other.getSearchHierExpandable()==null) || 
             (this.searchHierExpandable!=null &&
              this.searchHierExpandable.equals(other.getSearchHierExpandable()))) &&
            ((this.searchHierType==null && other.getSearchHierType()==null) || 
             (this.searchHierType!=null &&
              this.searchHierType.equals(other.getSearchHierType())));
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
        if (getSearchHierObj() != null) {
            _hashCode += getSearchHierObj().hashCode();
        }
        if (getSearchHierName() != null) {
            _hashCode += getSearchHierName().hashCode();
        }
        if (getSearchHierExpandable() != null) {
            _hashCode += getSearchHierExpandable().hashCode();
        }
        if (getSearchHierType() != null) {
            _hashCode += getSearchHierType().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(PhysicalHierarchySearchHierLevel.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>ReturnSearchPath>ReturnSearchHierLevel"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("searchHierObj");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnSearchHierObj"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("searchHierName");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnSearchHierName"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("searchHierExpandable");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnSearchHierExpandable"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("searchHierType");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnSearchHierType"));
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
