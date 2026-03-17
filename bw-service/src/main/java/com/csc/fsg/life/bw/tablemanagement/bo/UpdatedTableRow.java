/*Modifications: T0180*/
package com.csc.fsg.life.bw.tablemanagement.bo;

import java.lang.reflect.Array;

import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "RowData")
public class UpdatedTableRow  implements java.io.Serializable {
	
    private String rowOid;
    private String cellData;
    private String[] rowStatus;

    /**
     * Gets the rowOid value for this UpdatedTableRow.
     * 
     * @return rowOid
     */
    public String getRowOid() {
        return rowOid;
    }


    /**
     * Sets the rowOid value for this UpdatedTableRow.
     * 
     * @param rowOid
     */
    public void setRowOid(String rowOid) {
        this.rowOid = rowOid;
    }


    /**
     * Gets the cellData value for this UpdatedTableRow.
     * 
     * @return cellData
     */
    public String getCellData() {
        return cellData;
    }


    /**
     * Sets the cellData value for this UpdatedTableRow.
     * 
     * @param cellData
     */
    public void setCellData(String cellData) {
        this.cellData = cellData;
    }


    /**
     * Gets the rowStatus value for this UpdatedTableRow.
     * 
     * @return rowStatus
     */
    public String[] getRowStatus() {
        return rowStatus;
    }


    /**
     * Sets the rowStatus value for this UpdatedTableRow.
     * 
     * @param rowStatus
     */
    public void setRowStatus(String[] rowStatus) {
        this.rowStatus = rowStatus;
    }

    public String getRowStatus(int i) {
        return this.rowStatus[i];
    }

    public void setRowStatus(int i, String _value) {
        this.rowStatus[i] = _value;
    }

    private Object __equalsCalc = null;
    public synchronized boolean equals(Object obj) {
        if (!(obj instanceof UpdatedTableRow)) return false;
        UpdatedTableRow other = (UpdatedTableRow) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.rowOid==null && other.getRowOid()==null) || 
             (this.rowOid!=null &&
              this.rowOid.equals(other.getRowOid()))) &&
            ((this.cellData==null && other.getCellData()==null) || 
             (this.cellData!=null &&
              this.cellData.equals(other.getCellData()))) &&
            ((this.rowStatus==null && other.getRowStatus()==null) || 
             (this.rowStatus!=null &&
              java.util.Arrays.equals(this.rowStatus, other.getRowStatus())));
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
        if (getRowOid() != null) {
            _hashCode += getRowOid().hashCode();
        }
        if (getCellData() != null) {
            _hashCode += getCellData().hashCode();
        }
        if (getRowStatus() != null) {
            for (int i=0;
                 i<Array.getLength(getRowStatus());
                 i++) {
                Object obj = Array.get(getRowStatus(), i);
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
//        new org.apache.axis.description.TypeDesc(UpdatedTableRow.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeResponse>TableResults>UpdatedTableRows>RowData"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("rowOid");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "rowOid"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("cellData");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "cellData"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("rowStatus");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "rowStatus"));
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
