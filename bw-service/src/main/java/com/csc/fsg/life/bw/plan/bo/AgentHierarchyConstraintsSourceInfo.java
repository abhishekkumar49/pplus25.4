package com.csc.fsg.life.bw.plan.bo;

import java.lang.reflect.Array;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;

/*Modifications: T0180*/

@XmlRootElement(name = "SourceAgentHierarchy")
public class AgentHierarchyConstraintsSourceInfo  implements java.io.Serializable {
	
    private String agentHierCompOid;
    private String agentHierSelectedOid;
    private String agentDetailLevel;
    private String agentPayeeLevel;
    private String[] agentHierFlagged;

    /**
     * Gets the agentHierCompOid value for this AgentHierarchyConstraintsSourceInfo.
     * 
     * @return agentHierCompOid
     */
    public String getAgentHierCompOid() {
        return agentHierCompOid;
    }

    /**
     * Sets the agentHierCompOid value for this AgentHierarchyConstraintsSourceInfo.
     * 
     * @param agentHierCompOid
     */
    public void setAgentHierCompOid(String agentHierCompOid) {
        this.agentHierCompOid = agentHierCompOid;
    }

    /**
     * Gets the agentHierSelectedOid value for this AgentHierarchyConstraintsSourceInfo.
     * 
     * @return agentHierSelectedOid
     */
    public String getAgentHierSelectedOid() {
        return agentHierSelectedOid;
    }

    /**
     * Sets the agentHierSelectedOid value for this AgentHierarchyConstraintsSourceInfo.
     * 
     * @param agentHierSelectedOid
     */
    public void setAgentHierSelectedOid(String agentHierSelectedOid) {
        this.agentHierSelectedOid = agentHierSelectedOid;
    }

    /**
     * Gets the agentDetailLevel value for this AgentHierarchyConstraintsSourceInfo.
     * 
     * @return agentDetailLevel
     */
    public String getAgentDetailLevel() {
        return agentDetailLevel;
    }

    /**
     * Sets the agentDetailLevel value for this AgentHierarchyConstraintsSourceInfo.
     * 
     * @param agentDetailLevel
     */
    public void setAgentDetailLevel(String agentDetailLevel) {
        this.agentDetailLevel = agentDetailLevel;
    }

    /**
     * Gets the agentPayeeLevel value for this AgentHierarchyConstraintsSourceInfo.
     * 
     * @return agentPayeeLevel
     */
    public String getAgentPayeeLevel() {
        return agentPayeeLevel;
    }

    /**
     * Sets the agentPayeeLevel value for this AgentHierarchyConstraintsSourceInfo.
     * 
     * @param agentPayeeLevel
     */
    public void setAgentPayeeLevel(String agentPayeeLevel) {
        this.agentPayeeLevel = agentPayeeLevel;
    }

    /**
     * Gets the agentHierFlagged value for this AgentHierarchyConstraintsSourceInfo.
     * 
     * @return agentHierFlagged
     */
    public String[] getAgentHierFlagged() {
        return agentHierFlagged;
    }

    /**
     * Sets the agentHierFlagged value for this AgentHierarchyConstraintsSourceInfo.
     * 
     * @param agentHierFlagged
     */
    @XmlElementWrapper(name = "AgentHierFlagged")
    @XmlElement(name = "selectedOid")
    public void setAgentHierFlagged(String[] agentHierFlagged) {
        this.agentHierFlagged = agentHierFlagged;
    }

    @XmlTransient
    private Object __equalsCalc = null;
    public synchronized boolean equals(Object obj) {
        if (!(obj instanceof AgentHierarchyConstraintsSourceInfo)) return false;
        AgentHierarchyConstraintsSourceInfo other = (AgentHierarchyConstraintsSourceInfo) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.agentHierCompOid==null && other.getAgentHierCompOid()==null) || 
             (this.agentHierCompOid!=null &&
              this.agentHierCompOid.equals(other.getAgentHierCompOid()))) &&
            ((this.agentHierSelectedOid==null && other.getAgentHierSelectedOid()==null) || 
             (this.agentHierSelectedOid!=null &&
              this.agentHierSelectedOid.equals(other.getAgentHierSelectedOid()))) &&
            ((this.agentDetailLevel==null && other.getAgentDetailLevel()==null) || 
             (this.agentDetailLevel!=null &&
              this.agentDetailLevel.equals(other.getAgentDetailLevel()))) &&
            ((this.agentPayeeLevel==null && other.getAgentPayeeLevel()==null) || 
             (this.agentPayeeLevel!=null &&
              this.agentPayeeLevel.equals(other.getAgentPayeeLevel()))) &&
            ((this.agentHierFlagged==null && other.getAgentHierFlagged()==null) || 
             (this.agentHierFlagged!=null &&
              java.util.Arrays.equals(this.agentHierFlagged, other.getAgentHierFlagged())));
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
        if (getAgentHierCompOid() != null) {
            _hashCode += getAgentHierCompOid().hashCode();
        }
        if (getAgentHierSelectedOid() != null) {
            _hashCode += getAgentHierSelectedOid().hashCode();
        }
        if (getAgentDetailLevel() != null) {
            _hashCode += getAgentDetailLevel().hashCode();
        }
        if (getAgentPayeeLevel() != null) {
            _hashCode += getAgentPayeeLevel().hashCode();
        }
        if (getAgentHierFlagged() != null) {
            for (int i=0;
                 i< Array.getLength(getAgentHierFlagged());
                 i++) {
                Object obj = Array.get(getAgentHierFlagged(), i);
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
//        new org.apache.axis.description.TypeDesc(AgentHierarchyConstraintsSourceInfo.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeRequest>SourceInfo>SourceAgentHierarchy"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("agentHierCompOid");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "agentHierCompOid"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("agentHierSelectedOid");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "agentHierSelectedOid"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("agentDetailLevel");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "agentDetailLevel"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("agentPayeeLevel");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "agentPayeeLevel"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("agentHierFlagged");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "AgentHierFlagged"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "selectedOid"));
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
