/*Modifications: T0180*/
package com.csc.fsg.life.bw.formulabuilder.bo;

import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class SourceInfoCode  implements java.io.Serializable {
    private String[] codeline;

    /**
     * Gets the codeline value for this SourceInfoCode.
     * 
     * @return codeline
     */
    public String[] getCodeline() {
        return codeline;
    }

    /**
     * Sets the codeline value for this SourceInfoCode.
     * 
     * @param codeline
     */
    public void setCodeline(String[] codeline) {
        this.codeline = codeline;
    }

    private Object __equalsCalc = null;
    public synchronized boolean equals(Object obj) {
        if (!(obj instanceof SourceInfoCode)) return false;
        SourceInfoCode other = (SourceInfoCode) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
        ((this.codeline==null && other.getCodeline()==null) || 
                (this.codeline!=null &&
                 java.util.Arrays.equals(this.codeline, other.getCodeline())));
//            ((this.codeline==null && other.getCodeline()==null) || 
//             (this.codeline!=null &&
//              this.codeline.equals(other.getCodeline())));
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
        if (getCodeline() != null) {
            _hashCode += getCodeline().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(SourceInfoCode.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeRequest>SourceInfo>SourceInfoCode"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("codeline");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "codeline"));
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
