/*Modifications: T0180*/
package com.csc.fsg.life.bw.plan.bo;

import java.text.SimpleDateFormat;

import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;

import com.csc.fsg.life.common.util.DateHelper;

@XmlRootElement(name = "Override")
public class PlanResultOverride  implements java.io.Serializable {
    private String overrideUser;
    private String overrideDate;
    private String overrideTime;
    private String overrideOrigAmount;
    @XmlTransient
    private SimpleDateFormat decoratedFormat = new SimpleDateFormat("MM/dd/yyyy");

     /**
     * Gets the overrideUser value for this PlanResultOverride.
     * 
     * @return overrideUser
     */
    public String getOverrideUser() {
        return overrideUser;
    }

    /**
     * Sets the overrideUser value for this PlanResultOverride.
     * 
     * @param overrideUser
     */
    public void setOverrideUser(String overrideUser) {
        this.overrideUser = overrideUser;
    }

    /**
     * Gets the overrideDate value for this PlanResultOverride.
     * 
     * @return overrideDate
     */
    public String getOverrideDate() {
    	if(overrideDate!=null)
    		overrideDate=decoratedFormat.format(DateHelper.parseDate(overrideDate));
        return overrideDate;
    }

    /**
     * Sets the overrideDate value for this PlanResultOverride.
     * 
     * @param overrideDate
     */
    public void setOverrideDate(String overrideDate) {
        this.overrideDate = overrideDate;
    }

    /**
     * Gets the overrideTime value for this PlanResultOverride.
     * 
     * @return overrideTime
     */
    public String getOverrideTime() {
        return overrideTime;
    }

    /**
     * Sets the overrideTime value for this PlanResultOverride.
     * 
     * @param overrideTime
     */
    public void setOverrideTime(String overrideTime) {
        this.overrideTime = overrideTime;
    }

    /**
     * Gets the overrideOrigAmount value for this PlanResultOverride.
     * 
     * @return overrideOrigAmount
     */
    public String getOverrideOrigAmount() {
        return overrideOrigAmount;
    }

    /**
     * Sets the overrideOrigAmount value for this PlanResultOverride.
     * 
     * @param overrideOrigAmount
     */
    public void setOverrideOrigAmount(String overrideOrigAmount) {
        this.overrideOrigAmount = overrideOrigAmount;
    }

    private Object __equalsCalc = null;
    public synchronized boolean equals(Object obj) {
        if (!(obj instanceof PlanResultOverride)) return false;
        PlanResultOverride other = (PlanResultOverride) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.overrideUser==null && other.getOverrideUser()==null) || 
             (this.overrideUser!=null &&
              this.overrideUser.equals(other.getOverrideUser()))) &&
            ((this.overrideDate==null && other.getOverrideDate()==null) || 
             (this.overrideDate!=null &&
              this.overrideDate.equals(other.getOverrideDate()))) &&
            ((this.overrideTime==null && other.getOverrideTime()==null) || 
             (this.overrideTime!=null &&
              this.overrideTime.equals(other.getOverrideTime()))) &&
            ((this.overrideOrigAmount==null && other.getOverrideOrigAmount()==null) || 
             (this.overrideOrigAmount!=null &&
              this.overrideOrigAmount.equals(other.getOverrideOrigAmount())));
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
        if (getOverrideUser() != null) {
            _hashCode += getOverrideUser().hashCode();
        }
        if (getOverrideDate() != null) {
            _hashCode += getOverrideDate().hashCode();
        }
        if (getOverrideTime() != null) {
            _hashCode += getOverrideTime().hashCode();
        }
        if (getOverrideOrigAmount() != null) {
            _hashCode += getOverrideOrigAmount().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(PlanResultOverride.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeResponse>PlanResults>PlanResult>Override"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("overrideUser");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "overrideUser"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("overrideDate");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "overrideDate"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("overrideTime");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "overrideTime"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("overrideOrigAmount");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "overrideOrigAmount"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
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
