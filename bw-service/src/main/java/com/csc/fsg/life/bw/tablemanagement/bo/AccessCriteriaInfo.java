/*Modifications: T0180*/
package com.csc.fsg.life.bw.tablemanagement.bo;

import jakarta.xml.bind.annotation.XmlRootElement;


@XmlRootElement(name = "Criteria")
public class AccessCriteriaInfo  implements java.io.Serializable {
	
    private String type;
    private String label;
    private String sampling;
    private String integer;
    private String decimal;
    private String from;
    private String to;
    private String unit;
    private String ratio;
    private String length;

    /**
     * Gets the type value for this AccessCriteriaInfo.
     * 
     * @return type
     */
    public String getType() {
        return type;
    }


    /**
     * Sets the type value for this AccessCriteriaInfo.
     * 
     * @param type
     */
    public void setType(String type) {
        this.type = type;
    }


    /**
     * Gets the label value for this AccessCriteriaInfo.
     * 
     * @return label
     */
    public String getLabel() {
        return label;
    }


    /**
     * Sets the label value for this AccessCriteriaInfo.
     * 
     * @param label
     */
    public void setLabel(String label) {
        this.label = label;
    }


    /**
     * Gets the sampling value for this AccessCriteriaInfo.
     * 
     * @return sampling
     */
    public String getSampling() {
        return sampling;
    }


    /**
     * Sets the sampling value for this AccessCriteriaInfo.
     * 
     * @param sampling
     */
    public void setSampling(String sampling) {
        this.sampling = sampling;
    }


    /**
     * Gets the integer value for this AccessCriteriaInfo.
     * 
     * @return integer
     */
    public String getInteger() {
        return integer;
    }


    /**
     * Sets the integer value for this AccessCriteriaInfo.
     * 
     * @param integer
     */
    public void setInteger(String integer) {
        this.integer = integer;
    }


    /**
     * Gets the decimal value for this AccessCriteriaInfo.
     * 
     * @return decimal
     */
    public String getDecimal() {
        return decimal;
    }


    /**
     * Sets the decimal value for this AccessCriteriaInfo.
     * 
     * @param decimal
     */
    public void setDecimal(String decimal) {
        this.decimal = decimal;
    }


    /**
     * Gets the from value for this AccessCriteriaInfo.
     * 
     * @return from
     */
    public String getFrom() {
        return from;
    }


    /**
     * Sets the from value for this AccessCriteriaInfo.
     * 
     * @param from
     */
    public void setFrom(String from) {
        this.from = from;
    }


    /**
     * Gets the to value for this AccessCriteriaInfo.
     * 
     * @return to
     */
    public String getTo() {
        return to;
    }


    /**
     * Sets the to value for this AccessCriteriaInfo.
     * 
     * @param to
     */
    public void setTo(String to) {
        this.to = to;
    }


    /**
     * Gets the unit value for this AccessCriteriaInfo.
     * 
     * @return unit
     */
    public String getUnit() {
        return unit;
    }


    /**
     * Sets the unit value for this AccessCriteriaInfo.
     * 
     * @param unit
     */
    public void setUnit(String unit) {
        this.unit = unit;
    }


    /**
     * Gets the ratio value for this AccessCriteriaInfo.
     * 
     * @return ratio
     */
    public String getRatio() {
        return ratio;
    }


    /**
     * Sets the ratio value for this AccessCriteriaInfo.
     * 
     * @param ratio
     */
    public void setRatio(String ratio) {
        this.ratio = ratio;
    }


    /**
     * Gets the length value for this AccessCriteriaInfo.
     * 
     * @return length
     */
    public String getLength() {
        return length;
    }


    /**
     * Sets the length value for this AccessCriteriaInfo.
     * 
     * @param length
     */
    public void setLength(String length) {
        this.length = length;
    }

    private Object __equalsCalc = null;
    public synchronized boolean equals(Object obj) {
        if (!(obj instanceof AccessCriteriaInfo)) return false;
        AccessCriteriaInfo other = (AccessCriteriaInfo) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.type==null && other.getType()==null) || 
             (this.type!=null &&
              this.type.equals(other.getType()))) &&
            ((this.label==null && other.getLabel()==null) || 
             (this.label!=null &&
              this.label.equals(other.getLabel()))) &&
            ((this.sampling==null && other.getSampling()==null) || 
             (this.sampling!=null &&
              this.sampling.equals(other.getSampling()))) &&
            ((this.integer==null && other.getInteger()==null) || 
             (this.integer!=null &&
              this.integer.equals(other.getInteger()))) &&
            ((this.decimal==null && other.getDecimal()==null) || 
             (this.decimal!=null &&
              this.decimal.equals(other.getDecimal()))) &&
            ((this.from==null && other.getFrom()==null) || 
             (this.from!=null &&
              this.from.equals(other.getFrom()))) &&
            ((this.to==null && other.getTo()==null) || 
             (this.to!=null &&
              this.to.equals(other.getTo()))) &&
            ((this.unit==null && other.getUnit()==null) || 
             (this.unit!=null &&
              this.unit.equals(other.getUnit()))) &&
            ((this.ratio==null && other.getRatio()==null) || 
             (this.ratio!=null &&
              this.ratio.equals(other.getRatio()))) &&
            ((this.length==null && other.getLength()==null) || 
             (this.length!=null &&
              this.length.equals(other.getLength())));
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
        if (getType() != null) {
            _hashCode += getType().hashCode();
        }
        if (getLabel() != null) {
            _hashCode += getLabel().hashCode();
        }
        if (getSampling() != null) {
            _hashCode += getSampling().hashCode();
        }
        if (getInteger() != null) {
            _hashCode += getInteger().hashCode();
        }
        if (getDecimal() != null) {
            _hashCode += getDecimal().hashCode();
        }
        if (getFrom() != null) {
            _hashCode += getFrom().hashCode();
        }
        if (getTo() != null) {
            _hashCode += getTo().hashCode();
        }
        if (getUnit() != null) {
            _hashCode += getUnit().hashCode();
        }
        if (getRatio() != null) {
            _hashCode += getRatio().hashCode();
        }
        if (getLength() != null) {
            _hashCode += getLength().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(AccessCriteriaInfo.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeRequest>SourceInfo>AccessCriteria>Criteria"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("type");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "type"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("label");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "label"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sampling");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sampling"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("integer");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "integer"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("decimal");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "decimal"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("from");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "from"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("to");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "to"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("unit");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "unit"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("ratio");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "ratio"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("length");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "length"));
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
