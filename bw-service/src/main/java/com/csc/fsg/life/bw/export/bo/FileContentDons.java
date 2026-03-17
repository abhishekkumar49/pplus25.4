/*Modifications: T0180*/

package com.csc.fsg.life.bw.export.bo;

import java.lang.reflect.Array;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "Dons")
public class FileContentDons  implements java.io.Serializable {
    private String v30;

    private String prprty;

    private String[] date;

    private FileContentDonsData[] data;

    /**
     * Gets the v30 value for this FileContentDons.
     * 
     * @return v30
     */
    public String getV30() {
        return v30;
    }


    /**
     * Sets the v30 value for this FileContentDons.
     * 
     * @param v30
     */
    @XmlElement
    public void setV30(String v30) {
        this.v30 = v30;
    }


    /**
     * Gets the prprty value for this FileContentDons.
     * 
     * @return prprty
     */
    public String getPrprty() {
        return prprty;
    }


    /**
     * Sets the prprty value for this FileContentDons.
     * 
     * @param prprty
     */
    @XmlElement
    public void setPrprty(String prprty) {
        this.prprty = prprty;
    }


    /**
     * Gets the date value for this FileContentDons.
     * 
     * @return date
     */
    public String[] getDate() {
        return date;
    }


    /**
     * Sets the date value for this FileContentDons.
     * 
     * @param date
     */
    @XmlElement
    public void setDate(String[] date) {
        this.date = date;
    }


    /**
     * Gets the data value for this FileContentDons.
     * 
     * @return data
     */
    public FileContentDonsData[] getData() {
        return data;
    }


    /**
     * Sets the data value for this FileContentDons.
     * 
     * @param data
     */
    @XmlElement(name="Data")
    public void setData(FileContentDonsData[] data) {
        this.data = data;
    }

    public FileContentDonsData getData(int i) {
        return this.data[i];
    }

    public void setData(int i, FileContentDonsData _value) {
        this.data[i] = _value;
    }

    private Object __equalsCalc = null;
    public synchronized boolean equals(Object obj) {
        if (!(obj instanceof FileContentDons)) return false;
        FileContentDons other = (FileContentDons) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.v30==null && other.getV30()==null) || 
             (this.v30!=null &&
              this.v30.equals(other.getV30()))) &&
            ((this.prprty==null && other.getPrprty()==null) || 
             (this.prprty!=null &&
              this.prprty.equals(other.getPrprty()))) &&
            ((this.date==null && other.getDate()==null) || 
             (this.date!=null &&
              this.date.equals(other.getDate()))) &&
            ((this.data==null && other.getData()==null) || 
             (this.data!=null &&
              java.util.Arrays.equals(this.data, other.getData())));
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
        if (getV30() != null) {
            _hashCode += getV30().hashCode();
        }
        if (getPrprty() != null) {
            _hashCode += getPrprty().hashCode();
        }
        if (getDate() != null) {
            _hashCode += getDate().hashCode();
        }
        if (getData() != null) {
            for (int i=0;
                 i<Array.getLength(getData());
                 i++) {
                Object obj = Array.get(getData(), i);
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
//        new org.apache.axis.description.TypeDesc(FileContentDons.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeResponse>FileContent>Dons>Don"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("v30");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "v30"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("prprty");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "prprty"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("date");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "date"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("data");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "Data"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>TXLife>TXLifeResponse>FileContent>Dons>Don>Data"));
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

}
