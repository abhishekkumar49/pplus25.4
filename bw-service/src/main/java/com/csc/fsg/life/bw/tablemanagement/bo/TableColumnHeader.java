/*Modifications: T0180*/
package com.csc.fsg.life.bw.tablemanagement.bo;

import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;

@XmlRootElement(name = "HeaderInfo")
public class TableColumnHeader  implements java.io.Serializable {
	
    private String columnHeader;
    private String columnType;
    
    /** Non business property added to enable or disable the column. */
    private boolean columnDisabled;
    
	/**
     * Gets the columnHeader value for this TableColumnHeader.
     * 
     * @return columnHeader
     */
    public String getColumnHeader() {
        return columnHeader;
    }


    /**
     * Sets the columnHeader value for this TableColumnHeader.
     * 
     * @param columnHeader
     */
    public void setColumnHeader(String columnHeader) {
        this.columnHeader = columnHeader;
    }


    /**
     * Gets the columnType value for this TableColumnHeader.
     * 
     * @return columnType
     */
    public String getColumnType() {
        return columnType;
    }

    /**
     * Sets the columnType value for this TableColumnHeader.
     * 
     * @param columnType
     */
    public void setColumnType(String columnType) {
        this.columnType = columnType;
    }
    
    /**
	 * @return the columnDisabled
	 */
	public boolean isColumnDisabled() {
		if(columnHeader != null  && columnHeader.contains("From"))
			return true;
		else
			return false;
//		/return columnDisabled;
	}

	/**
	 * @param columnEnable the columnEnable to set
	 */
	@XmlTransient
	public void setColumnDisabled(boolean columnDisabled) {
		this.columnDisabled = columnDisabled;
	}
	
    private Object __equalsCalc = null;
    public synchronized boolean equals(Object obj) {
        if (!(obj instanceof TableColumnHeader)) return false;
        TableColumnHeader other = (TableColumnHeader) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.columnHeader==null && other.getColumnHeader()==null) || 
             (this.columnHeader!=null &&
              this.columnHeader.equals(other.getColumnHeader()))) &&
            ((this.columnType==null && other.getColumnType()==null) || 
             (this.columnType!=null &&
              this.columnType.equals(other.getColumnType())));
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
        if (getColumnHeader() != null) {
            _hashCode += getColumnHeader().hashCode();
        }
        if (getColumnType() != null) {
            _hashCode += getColumnType().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(TableColumnHeader.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeResponse>TableResults>ReturnTableColumns>HeaderInfo"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("columnHeader");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "columnHeader"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("columnType");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "columnType"));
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
