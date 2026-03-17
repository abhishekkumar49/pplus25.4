/*Modifications: T0180*/
package com.csc.fsg.life.bw.formulabuilder.bo;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "output_format")
public class OutputFormat  implements java.io.Serializable, Cloneable {
    private String separator;
    private String numberOfColumns;

    /**
     * Gets the separator value for this OutputFormat.
     * 
     * @return separator
     */
    public String getSeparator() {
        return separator;
    }
    
    /**
     * Sets the separator value for this OutputFormat.
     * 
     * @param separator
     */
    public void setSeparator(String separator) {
        this.separator = separator;
    }
    
    /**
     * Gets the numberOfColumns value for this OutputFormat.
     * 
     * @return numberOfColumns
     */
    public String getNumberOfColumns() {
        return numberOfColumns;
    }
    
    /**
     * Sets the numberOfColumns value for this OutputFormat.
     * 
     * @param numberOfColumns
     */
    @XmlElement(name = "nb_col")
    public void setNumberOfColumns(String numberOfColumns) {
        this.numberOfColumns = numberOfColumns;
    }

    private Object __equalsCalc = null;
    public synchronized boolean equals(Object obj) {
        if (!(obj instanceof OutputFormat)) return false;
        OutputFormat other = (OutputFormat) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.separator==null && other.getSeparator()==null) || 
             (this.separator!=null &&
              this.separator.equals(other.getSeparator())));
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
        if (getSeparator() != null) {
            _hashCode += getSeparator().hashCode();
        }
        if (getNumberOfColumns() != null) {
            _hashCode += getNumberOfColumns().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(OutputFormat.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>formula>variable>variable_data>output_format"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("separator");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "separator"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("numberOfColumns");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "nb_col"));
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
    
    /**
	 * To create the clone of the current object.
	 * 
	 * @return Cloned object.
	 * 
	 * @throws CloneNotSupportedException
	 *             If there is an exception during cloning.
	 */
	public Object clone() throws CloneNotSupportedException {
		OutputFormat outputFormat = (OutputFormat)super.clone();
		return outputFormat;
	}

}
