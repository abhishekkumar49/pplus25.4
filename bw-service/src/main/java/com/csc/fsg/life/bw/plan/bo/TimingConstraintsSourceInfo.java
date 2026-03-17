/*Modifications: T0180*/
package com.csc.fsg.life.bw.plan.bo;

import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;

@XmlRootElement(name = "SourceTiming")
public class TimingConstraintsSourceInfo implements java.io.Serializable {
	
    private String timingType;
    private String periodType;
    private String frequency;
    private String effectiveDate;
    private String frequencyFactor;

    /**
     * Gets the timingType value for this TimingConstraintsSourceInfo.
     * 
     * @return timingType
     */
    public String getTimingType() {
        return timingType;
    }


    /**
     * Sets the timingType value for this TimingConstraintsSourceInfo.
     * 
     * @param timingType
     */
    public void setTimingType(String timingType) {
        this.timingType = timingType;
    }


    /**
     * Gets the periodType value for this TimingConstraintsSourceInfo.
     * 
     * @return periodType
     */
    public String getPeriodType() {
        return periodType;
    }


    /**
     * Sets the periodType value for this TimingConstraintsSourceInfo.
     * 
     * @param periodType
     */
    public void setPeriodType(String periodType) {
        this.periodType = periodType;
    }


    /**
     * Gets the frequency value for this TimingConstraintsSourceInfo.
     * 
     * @return frequency
     */
    public String getFrequency() {
        return frequency;
    }


    /**
     * Sets the frequency value for this TimingConstraintsSourceInfo.
     * 
     * @param frequency
     */
    public void setFrequency(String frequency) {
        this.frequency = frequency;
    }


    /**
     * Gets the effectiveDate value for this TimingConstraintsSourceInfo.
     * 
     * @return effectiveDate
     */
    public String getEffectiveDate() {
        return effectiveDate;
    }


    /**
     * Sets the effectiveDate value for this TimingConstraintsSourceInfo.
     * 
     * @param effectiveDate
     */
    public void setEffectiveDate(String effectiveDate) {
        this.effectiveDate = effectiveDate;
    }


    /**
     * Gets the frequencyFactor value for this TimingConstraintsSourceInfo.
     * 
     * @return frequencyFactor
     */
    public String getFrequencyFactor() {
        return frequencyFactor;
    }


    /**
     * Sets the frequencyFactor value for this TimingConstraintsSourceInfo.
     * 
     * @param frequencyFactor
     */
    public void setFrequencyFactor(String frequencyFactor) {
        this.frequencyFactor = frequencyFactor;
    }

    @XmlTransient
    private Object __equalsCalc = null;
    public synchronized boolean equals(Object obj) {
        if (!(obj instanceof TimingConstraintsSourceInfo)) return false;
        TimingConstraintsSourceInfo other = (TimingConstraintsSourceInfo) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.timingType==null && other.getTimingType()==null) || 
             (this.timingType!=null &&
              this.timingType.equals(other.getTimingType()))) &&
            ((this.periodType==null && other.getPeriodType()==null) || 
             (this.periodType!=null &&
              this.periodType.equals(other.getPeriodType()))) &&
            ((this.frequency==null && other.getFrequency()==null) || 
             (this.frequency!=null &&
              this.frequency.equals(other.getFrequency()))) &&
            ((this.effectiveDate==null && other.getEffectiveDate()==null) || 
             (this.effectiveDate!=null &&
              this.effectiveDate.equals(other.getEffectiveDate()))) &&
            ((this.frequencyFactor==null && other.getFrequencyFactor()==null) || 
             (this.frequencyFactor!=null &&
              this.frequencyFactor.equals(other.getFrequencyFactor())));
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
        if (getTimingType() != null) {
            _hashCode += getTimingType().hashCode();
        }
        if (getPeriodType() != null) {
            _hashCode += getPeriodType().hashCode();
        }
        if (getFrequency() != null) {
            _hashCode += getFrequency().hashCode();
        }
        if (getEffectiveDate() != null) {
            _hashCode += getEffectiveDate().hashCode();
        }
        if (getFrequencyFactor() != null) {
            _hashCode += getFrequencyFactor().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(TimingConstraintsSourceInfo.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeRequest>SourceInfo>SourceTiming"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("timingType");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "timingType"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("periodType");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "periodType"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("frequency");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "frequency"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("effectiveDate");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "effectiveDate"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("frequencyFactor");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "frequencyFactor"));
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
