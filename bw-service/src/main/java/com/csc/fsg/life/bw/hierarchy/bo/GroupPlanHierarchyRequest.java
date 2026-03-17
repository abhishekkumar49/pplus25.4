/*Modifications: T0180*/
package com.csc.fsg.life.bw.hierarchy.bo;

import jakarta.xml.bind.annotation.XmlElement;
/*Modifications: T0180*/
import jakarta.xml.bind.annotation.XmlRootElement;

import com.csc.fsg.life.bw.arch.bo.LoginRequest;

@XmlRootElement(name = "TXLifeRequest")
public class GroupPlanHierarchyRequest extends LoginRequest implements java.io.Serializable {
	
    private GroupPlanHierarchySourceInfo sourceInfo;

    public GroupPlanHierarchyRequest() {
    	// Set Default values
    	transRefGUID = "GRPHier";
    	transType = "100";
    }
   
    /**
     * Gets the sourceInfo value for this GroupPlanHierarchyRequest.
     * 
     * @return sourceInfo
     */
    public GroupPlanHierarchySourceInfo getSourceInfo() {
        return sourceInfo;
    }

    /**
     * Sets the sourceInfo value for this GroupPlanHierarchyRequest.
     * 
     * @param sourceInfo
     */
    @XmlElement(name = "SourceInfo")
    public void setSourceInfo(GroupPlanHierarchySourceInfo sourceInfo) {
        this.sourceInfo = sourceInfo;
    }

    private Object __equalsCalc = null;
    public synchronized boolean equals(Object obj) {
        if (!(obj instanceof GroupPlanHierarchyRequest)) return false;
        GroupPlanHierarchyRequest other = (GroupPlanHierarchyRequest) obj;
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
            ((this.sourceInfo==null && other.getSourceInfo()==null) || 
             (this.sourceInfo!=null &&
              this.sourceInfo.equals(other.getSourceInfo())));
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
        if (getSourceInfo() != null) {
            _hashCode += getSourceInfo().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(GroupPlanHierarchyRequest.class, true);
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
