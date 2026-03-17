/*Modifications: T0180*/
package com.csc.fsg.life.bw.tablemanagement.bo;

import java.lang.reflect.Array;

import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "SourceDataRow")
public class TableDataRowInfo  implements java.io.Serializable {
	
    private String sourceRowAction;
    private String sourceRowOid;
    private String[] sourceRowData;

    /**
     * Gets the sourceRowAction value for this TableDataRowInfo.
     * 
     * @return sourceRowAction
     */
    public String getSourceRowAction() {
        return sourceRowAction;
    }


    /**
     * Sets the sourceRowAction value for this TableDataRowInfo.
     * 
     * @param sourceRowAction
     */
    public void setSourceRowAction(String sourceRowAction) {
        this.sourceRowAction = sourceRowAction;
    }


    /**
     * Gets the sourceRowOid value for this TableDataRowInfo.
     * 
     * @return sourceRowOid
     */
    public String getSourceRowOid() {
        return sourceRowOid;
    }


    /**
     * Sets the sourceRowOid value for this TableDataRowInfo.
     * 
     * @param sourceRowOid
     */
    public void setSourceRowOid(String sourceRowOid) {
        this.sourceRowOid = sourceRowOid;
    }


    /**
     * Gets the sourceRowData value for this TableDataRowInfo.
     * 
     * @return sourceRowData
     */
    public String[] getSourceRowData() {
        return sourceRowData;
    }


    /**
     * Sets the sourceRowData value for this TableDataRowInfo.
     * 
     * @param sourceRowData
     */
    public void setSourceRowData(String[] sourceRowData) {
        this.sourceRowData = sourceRowData;
    }

    public String getSourceRowData(int i) {
        return this.sourceRowData[i];
    }

    public void setSourceRowData(int i, String _value) {
        this.sourceRowData[i] = _value;
    }

    private Object __equalsCalc = null;
    public synchronized boolean equals(Object obj) {
        if (!(obj instanceof TableDataRowInfo)) return false;
        TableDataRowInfo other = (TableDataRowInfo) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.sourceRowAction==null && other.getSourceRowAction()==null) || 
             (this.sourceRowAction!=null &&
              this.sourceRowAction.equals(other.getSourceRowAction()))) &&
            ((this.sourceRowOid==null && other.getSourceRowOid()==null) || 
             (this.sourceRowOid!=null &&
              this.sourceRowOid.equals(other.getSourceRowOid()))) &&
            ((this.sourceRowData==null && other.getSourceRowData()==null) || 
             (this.sourceRowData!=null &&
              java.util.Arrays.equals(this.sourceRowData, other.getSourceRowData())));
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
        if (getSourceRowAction() != null) {
            _hashCode += getSourceRowAction().hashCode();
        }
        if (getSourceRowOid() != null) {
            _hashCode += getSourceRowOid().hashCode();
        }
        if (getSourceRowData() != null) {
            for (int i=0;
                 i<Array.getLength(getSourceRowData());
                 i++) {
                Object obj = Array.get(getSourceRowData(), i);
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
//        new org.apache.axis.description.TypeDesc(TableDataRowInfo.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeRequest>SourceInfo>SourceDataRow"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceRowAction");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceRowAction"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceRowOid");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceRowOid"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceRowData");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceRowData"));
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
