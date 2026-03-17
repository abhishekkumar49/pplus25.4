/*Modifications: T0180*/
package com.csc.fsg.life.bw.planextractmanagement.bo;

import jakarta.xml.bind.annotation.XmlRootElement;

import com.csc.fsg.life.bw.tablemanagement.bo.TableColumnHeader;

@XmlRootElement(name = "Header")
public class PlanExtractHeader extends TableColumnHeader  implements java.io.Serializable {
   
	private String cellAlignment;
    private String columnHeader;

    /**
     * Gets the cellAlignment value for this PlanExtractHeader.
     * 
     * @return cellAlignment
     */
    public String getCellAlignment() {
        return cellAlignment;
    }

    /**
     * Sets the cellAlignment value for this PlanExtractHeader.
     * 
     * @param cellAlignment
     */
    public void setCellAlignment(String cellAlignment) {
        this.cellAlignment = cellAlignment;
    }

    /**
     * Gets the columnHeader value for this PlanExtractHeader.
     * 
     * @return columnHeader
     */
    public String getColumnHeader() {
        return columnHeader;
    }

    /**
     * Sets the columnHeader value for this PlanExtractHeader.
     * 
     * @param columnHeader
     */
    public void setColumnHeader(String columnHeader) {
        this.columnHeader = columnHeader;
    }

	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result
				+ ((cellAlignment == null) ? 0 : cellAlignment.hashCode());
		result = prime * result
				+ ((columnHeader == null) ? 0 : columnHeader.hashCode());
		return result;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#equals(java.lang.Object)
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!super.equals(obj))
			return false;
		if (!(obj instanceof PlanExtractHeader))
			return false;
		PlanExtractHeader other = (PlanExtractHeader) obj;
		if (cellAlignment == null) {
			if (other.cellAlignment != null)
				return false;
		} else if (!cellAlignment.equals(other.cellAlignment))
			return false;
		if (columnHeader == null) {
			if (other.columnHeader != null)
				return false;
		} else if (!columnHeader.equals(other.columnHeader))
			return false;
		return true;
	}

    

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(PlanExtractHeader.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeResponse>PlanHierReturn>ReturnHeaders>Header"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("cellAlignment");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "cellAlignment"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("columnHeader");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "columnHeader"));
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
