/*Modifications: T0180*/
package com.csc.fsg.life.bw.tablemanagement.bo;

import java.lang.reflect.Array;

import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;

@XmlRootElement(name = "RowData")
public class TableRow  implements java.io.Serializable {
	
    private String rowOid;
    private String[] cellData;
    
    /** Non-Business Object field for property rowSelected. */
    private boolean rowSelected;
    
	/**
	 * Non-Business Object field for property isDirty which indicates whether
	 * the existing row has been changed or not.
	 */
    private boolean dirty;
    
    /** Non business property added to add the style to columns text label. */
    private String[] invalidTextLabelStyleClass;

	/**
     * Gets the rowOid value for this TableRow.
     * 
     * @return rowOid
     */
    public String getRowOid() {
        return rowOid;
    }


    /**
     * Sets the rowOid value for this TableRow.
     * 
     * @param rowOid
     */
    public void setRowOid(String rowOid) {
        this.rowOid = rowOid;
    }


    /**
     * Gets the cellData value for this TableRow.
     * 
     * @return cellData
     */
    public String[] getCellData() {
        return cellData;
    }


    /**
     * Sets the cellData value for this TableRow.
     * 
     * @param cellData
     */
    public void setCellData(String[] cellData) {
        this.cellData = cellData;
    }

    public String getCellData(int i) {
        return this.cellData[i];
    }

    public void setCellData(int i, String _value) {
        this.cellData[i] = _value;
    }
    
    /**
	 * @return the rowSelected
	 */
	public boolean isRowSelected() {
		return rowSelected;
	}
	
	/**
	 * @param rowSelected the rowSelected to set
	 */
	@XmlTransient
	public void setRowSelected(boolean rowSelected) {
		this.rowSelected = rowSelected;
	}
	
	/**
	 * @return the dirty
	 */
	public boolean isDirty() {
		return dirty;
	}
	
	/**
	 * @param dirty the dirty to set
	 */
	@XmlTransient
	public void setDirty(boolean dirty) {
		this.dirty = dirty;
	}
	
	/**
	 * @return the invalidTextLabelStyleClass
	 */
	@XmlTransient
	public String[] getInvalidTextLabelStyleClass() {
		return invalidTextLabelStyleClass;
	}

	/**
	 * @param invalidTextLabelStyleClass the invalidTextLabelStyleClass to set
	 */
	public void setInvalidTextLabelStyleClass(String[] invalidTextLabelStyleClass) {
		this.invalidTextLabelStyleClass = invalidTextLabelStyleClass;
	}
	
	public String getInvalidTextLabelStyleClass(int i) {
        return this.invalidTextLabelStyleClass[i];
    }

    public void setInvalidTextLabelStyleClass(int i, String _value) {
        this.invalidTextLabelStyleClass[i] = _value;
    }

    private Object __equalsCalc = null;
    public synchronized boolean equals(Object obj) {
        if (!(obj instanceof TableRow)) return false;
        TableRow other = (TableRow) obj;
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
              java.util.Arrays.equals(this.cellData, other.getCellData())));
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
            for (int i=0;
                 i<Array.getLength(getCellData());
                 i++) {
                Object obj = Array.get(getCellData(), i);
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
//        new org.apache.axis.description.TypeDesc(TableRow.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeResponse>TableResults>ReturnTableData>RowData"));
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
