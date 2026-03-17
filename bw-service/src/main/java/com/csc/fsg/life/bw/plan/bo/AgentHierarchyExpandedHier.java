package com.csc.fsg.life.bw.plan.bo;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;

/*Modifications: T0180*/

@XmlRootElement(name = "ReturnExpandedHier")
public class AgentHierarchyExpandedHier  implements java.io.Serializable {
	
    private String expandedHierObj;
    private String expandedBusObj;
    private String expandedHierName;
    private String expandedHierExpandable;
    private String expandedHierType;

    /**
     * Gets the expandedHierObj value for this AgentHierarchyExpandedHier.
     * 
     * @return expandedHierObj
     */
    public String getExpandedHierObj() {
        return expandedHierObj;
    }

    /**
     * Sets the expandedHierObj value for this AgentHierarchyExpandedHier.
     * 
     * @param expandedHierObj
     */
    @XmlElement(name = "returnExpandedHierObj")
    public void setExpandedHierObj(String expandedHierObj) {
        this.expandedHierObj = expandedHierObj;
    }
    
    /**
     * Gets the expandedBusObj value for this AgentHierarchyExpandedHier.
     * 
     * @return expandedBusObj
     */
    public String getExpandedBusObj() {
        return expandedBusObj;
    }

    /**
     * Sets the expandedBusObj value for this AgentHierarchyExpandedHier.
     * 
     * @param expandedBusObj
     */
    @XmlElement(name = "returnExpandedBusObj")
    public void setExpandedBusObj(String expandedBusObj) {
        this.expandedBusObj = expandedBusObj;
    }

    /**
     * Gets the expandedHierName value for this AgentHierarchyExpandedHier.
     * 
     * @return expandedHierName
     */
    public String getExpandedHierName() {
        return expandedHierName;
    }

    /**
     * Sets the expandedHierName value for this AgentHierarchyExpandedHier.
     * 
     * @param expandedHierName
     */
    @XmlElement(name = "returnExpandedHierName")
    public void setExpandedHierName(String expandedHierName) {
        this.expandedHierName = expandedHierName;
    }

    /**
     * Gets the expandedHierExpandable value for this AgentHierarchyExpandedHier.
     * 
     * @return expandedHierExpandable
     */
    public String getExpandedHierExpandable() {
        return expandedHierExpandable;
    }

    /**
     * Sets the expandedHierExpandable value for this AgentHierarchyExpandedHier.
     * 
     * @param expandedHierExpandable
     */
    @XmlElement(name = "returnExpandedHierExpandable")
    public void setExpandedHierExpandable(String expandedHierExpandable) {
        this.expandedHierExpandable = expandedHierExpandable;
    }

    /**
     * Gets the expandedHierType value for this AgentHierarchyExpandedHier.
     * 
     * @return expandedHierType
     */
    public String getExpandedHierType() {
        return expandedHierType;
    }

    /**
     * Sets the expandedHierType value for this AgentHierarchyExpandedHier.
     * 
     * @param expandedHierType
     */
    @XmlElement(name = "returnExpandedHierType")
    public void setExpandedHierType(String expandedHierType) {
        this.expandedHierType = expandedHierType;
    }

    @XmlTransient
    private Object __equalsCalc = null;
    public synchronized boolean equals(Object obj) {
        if (!(obj instanceof AgentHierarchyExpandedHier)) return false;
        AgentHierarchyExpandedHier other = (AgentHierarchyExpandedHier) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.expandedHierObj==null && other.getExpandedHierObj()==null) || 
             (this.expandedHierObj!=null &&
              this.expandedHierObj.equals(other.getExpandedHierObj()))) &&
            ((this.expandedHierName==null && other.getExpandedHierName()==null) || 
             (this.expandedHierName!=null &&
              this.expandedHierName.equals(other.getExpandedHierName()))) &&
            ((this.expandedHierExpandable==null && other.getExpandedHierExpandable()==null) || 
             (this.expandedHierExpandable!=null &&
              this.expandedHierExpandable.equals(other.getExpandedHierExpandable()))) &&
            ((this.expandedHierType==null && other.getExpandedHierType()==null) || 
             (this.expandedHierType!=null &&
              this.expandedHierType.equals(other.getExpandedHierType())));
        __equalsCalc = null;
        return _equals;
    }

    @XmlTransient
    private boolean __hashCodeCalc = false;
    public synchronized int hashCode() {
        if (__hashCodeCalc) {
            return 0;
        }
        __hashCodeCalc = true;
        int _hashCode = 1;
        if (getExpandedHierObj() != null) {
            _hashCode += getExpandedHierObj().hashCode();
        }
        if (getExpandedHierName() != null) {
            _hashCode += getExpandedHierName().hashCode();
        }
        if (getExpandedHierExpandable() != null) {
            _hashCode += getExpandedHierExpandable().hashCode();
        }
        if (getExpandedHierType() != null) {
            _hashCode += getExpandedHierType().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(AgentHierarchyExpandedHier.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>AgentHierReturn>ReturnExpandedHier"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("expandedHierObj");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnExpandedHierObj"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("expandedBusObj");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnExpandedBusObj"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("expandedHierName");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnExpandedHierName"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("expandedHierExpandable");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnExpandedHierExpandable"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("expandedHierType");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnExpandedHierType"));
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
