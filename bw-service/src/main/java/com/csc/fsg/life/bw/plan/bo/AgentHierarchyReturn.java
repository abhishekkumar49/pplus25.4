package com.csc.fsg.life.bw.plan.bo;

import java.lang.reflect.Array;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;

/*Modifications: T0180*/

@XmlRootElement(name = "AgentHierReturn")
public class AgentHierarchyReturn  implements java.io.Serializable {    
    
	private AgentHierarchyExpandedHier[] returnExpandedHier;
    private String moreIndicator;

    /**
     * Gets the returnExpandedHier value for this AgentHierarchyReturn.
     * 
     * @return returnExpandedHier
     */
    public AgentHierarchyExpandedHier[] getReturnExpandedHier() {
        return returnExpandedHier;
    }

    /**
     * Sets the returnExpandedHier value for this AgentHierarchyReturn.
     * 
     * @param returnExpandedHier
     */
    @XmlElement(name = "ReturnExpandedHier")
    public void setReturnExpandedHier(AgentHierarchyExpandedHier[] returnExpandedHier) {
        this.returnExpandedHier = returnExpandedHier;
    }

    public AgentHierarchyExpandedHier getReturnExpandedHier(int i) {
        return this.returnExpandedHier[i];
    }

    public void setReturnExpandedHier(int i, AgentHierarchyExpandedHier _value) {
        this.returnExpandedHier[i] = _value;
    }
    
    /**
     * Gets the moreIndicator value for this AgentHierarchyReturn.
     * 
     * @return moreIndicator
     */
    public String getMoreIndicator() {
        return moreIndicator;
    }

    /**
     * Sets the moreIndicator value for this AgentHierarchyReturn.
     * 
     * @param moreIndicator
     */
    public void setMoreIndicator(String moreIndicator) {
        this.moreIndicator = moreIndicator;
    }

    @XmlTransient
    private Object __equalsCalc = null;
    public synchronized boolean equals(Object obj) {
        if (!(obj instanceof AgentHierarchyReturn)) return false;
        AgentHierarchyReturn other = (AgentHierarchyReturn) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
        ((this.returnExpandedHier==null && other.getReturnExpandedHier()==null) || 
         (this.returnExpandedHier!=null &&
          java.util.Arrays.equals(this.returnExpandedHier, other.getReturnExpandedHier()))) &&
        ((this.moreIndicator==null && other.getMoreIndicator()==null) || 
         (this.moreIndicator!=null &&
          this.moreIndicator.equals(other.getMoreIndicator())));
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
        if (getReturnExpandedHier() != null) {
            for (int i=0;
                 i<Array.getLength(getReturnExpandedHier());
                 i++) {
                Object obj = Array.get(getReturnExpandedHier(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getMoreIndicator() != null) {
            _hashCode += getMoreIndicator().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(AgentHierarchyReturn.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>TXLife>TXLifeResponse>AgentHierReturn"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("returnExpandedHier");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "ReturnExpandedHier"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>AgentHierReturn>ReturnExpandedHier"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("moreIndicator");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "moreIndicator"));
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
//
}
