/*Modifications: T0180*/
package com.csc.fsg.life.bw.plan.bo;

import java.lang.reflect.Array;

import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;

@XmlRootElement(name = "SourceStatus")
public class StatusConstraintsSourceInfo  implements java.io.Serializable {
	
    private String[] planType;
    private String[] typeSelected;
    private String[] statusSelected;

    /**
     * Gets the planType value for this ConstraintsStatusSourceInfo.
     * 
     * @return planType
     */
    public String[] getPlanType() {
        return planType;
    }

    /**
     * Sets the planType value for this ConstraintsStatusSourceInfo.
     * 
     * @param planType
     */
    public void setPlanType(String[] planType) {
        this.planType = planType;
    }

    public String getPlanType(int i) {
        return this.planType[i];
    }

    public void setPlanType(int i, String _value) {
        this.planType[i] = _value;
    }


    /**
     * Gets the typeSelected value for this ConstraintsStatusSourceInfo.
     * 
     * @return typeSelected
     */
    public String[] getTypeSelected() {
        return typeSelected;
    }


    /**
     * Sets the typeSelected value for this ConstraintsStatusSourceInfo.
     * 
     * @param typeSelected
     */
    public void setTypeSelected(String[] typeSelected) {
        this.typeSelected = typeSelected;
    }

    public String getTypeSelected(int i) {
        return this.typeSelected[i];
    }

    public void setTypeSelected(int i, String _value) {
        this.typeSelected[i] = _value;
    }


    /**
     * Gets the statusSelected value for this ConstraintsStatusSourceInfo.
     * 
     * @return statusSelected
     */
    public String[] getStatusSelected() {
        return statusSelected;
    }


    /**
     * Sets the statusSelected value for this ConstraintsStatusSourceInfo.
     * 
     * @param statusSelected
     */
    public void setStatusSelected(String[] statusSelected) {
        this.statusSelected = statusSelected;
    }

    public String getStatusSelected(int i) {
        return this.statusSelected[i];
    }

    public void setStatusSelected(int i, String _value) {
        this.statusSelected[i] = _value;
    }

    @XmlTransient
    private Object __equalsCalc = null;
    public synchronized boolean equals(Object obj) {
        if (!(obj instanceof StatusConstraintsSourceInfo)) return false;
        StatusConstraintsSourceInfo other = (StatusConstraintsSourceInfo) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.planType==null && other.getPlanType()==null) || 
             (this.planType!=null &&
              java.util.Arrays.equals(this.planType, other.getPlanType()))) &&
            ((this.typeSelected==null && other.getTypeSelected()==null) || 
             (this.typeSelected!=null &&
              java.util.Arrays.equals(this.typeSelected, other.getTypeSelected()))) &&
            ((this.statusSelected==null && other.getStatusSelected()==null) || 
             (this.statusSelected!=null &&
              java.util.Arrays.equals(this.statusSelected, other.getStatusSelected())));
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
        if (getPlanType() != null) {
            for (int i=0;
                 i<Array.getLength(getPlanType());
                 i++) {
                Object obj = Array.get(getPlanType(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getTypeSelected() != null) {
            for (int i=0;
                 i<Array.getLength(getTypeSelected());
                 i++) {
                Object obj = Array.get(getTypeSelected(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getStatusSelected() != null) {
            for (int i=0;
                 i<Array.getLength(getStatusSelected());
                 i++) {
                Object obj = Array.get(getStatusSelected(), i);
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
//        new org.apache.axis.description.TypeDesc(StatusConstraintsSourceInfo.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeRequest>SourceInfo>SourceStatus"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("planType");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "planType"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("typeSelected");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "typeSelected"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("statusSelected");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "statusSelected"));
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
