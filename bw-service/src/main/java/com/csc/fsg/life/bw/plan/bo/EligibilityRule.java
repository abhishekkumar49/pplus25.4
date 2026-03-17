package com.csc.fsg.life.bw.plan.bo;

import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;

/*Modifications: T0180*/

@XmlRootElement(name = "EligibilityRule")
public class EligibilityRule  implements java.io.Serializable {
    private String otherConstraint;
    private String otherFormula;

    /**
     * Gets the otherConstraint value for this EligibilityRule.
     * 
     * @return otherConstraint
     */
    public String getOtherConstraint() {
        return otherConstraint;
    }

    /**
     * Sets the otherConstraint value for this EligibilityRule.
     * 
     * @param otherConstraint
     */
    public void setOtherConstraint(String otherConstraint) {
        this.otherConstraint = otherConstraint;
    }

    /**
     * Gets the otherFormula value for this EligibilityRule.
     * 
     * @return otherFormula
     */
    public String getOtherFormula() {
        return otherFormula;
    }

    /**
     * Sets the otherFormula value for this EligibilityRule.
     * 
     * @param otherFormula
     */
    public void setOtherFormula(String otherFormula) {
        this.otherFormula = otherFormula;
    }
    @XmlTransient
    private Object __equalsCalc = null;
    public synchronized boolean equals(Object obj) {
        if (!(obj instanceof EligibilityRule)) return false;
        EligibilityRule other = (EligibilityRule) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.otherConstraint==null && other.getOtherConstraint()==null) || 
             (this.otherConstraint!=null &&
              this.otherConstraint.equals(other.getOtherConstraint()))) &&
            ((this.otherFormula==null && other.getOtherFormula()==null) || 
             (this.otherFormula!=null &&
              this.otherFormula.equals(other.getOtherFormula())));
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
        if (getOtherConstraint() != null) {
            _hashCode += getOtherConstraint().hashCode();
        }
        if (getOtherFormula() != null) {
            _hashCode += getOtherFormula().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(EligibilityRule.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeResponse>ReturnConstraints>ReturnEligibilityRule>EligibilityRule"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("otherConstraint");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "otherConstraint"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("otherFormula");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "otherFormula"));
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
