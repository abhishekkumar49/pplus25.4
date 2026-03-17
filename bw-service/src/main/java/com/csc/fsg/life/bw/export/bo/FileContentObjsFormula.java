/**
 * FileContentObjsFormula.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.csc.fsg.life.bw.export.bo;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

/*Modifications: T0180*/

@XmlRootElement(name = "Formula")
public class FileContentObjsFormula  implements java.io.Serializable {
	
	private String[] datastr;
    private FileContentObjsFormulaData[] fileContentObjsFormulaData;

    /**
	 * @return the dataStr
	 */
    public String[] getDatastr() {
		return datastr;
	}

	/**
	 * @param datas the datas to set
	 */
    @XmlElement(name="datastr")
	public void setDatastr(String[] datastr) {
		this.datastr = datastr;
	}

    /**
     * Gets the data value for this FileContentObjsFormula.
     * 
     * @return data
     */
	
    public FileContentObjsFormulaData[] getFileContentObjsFormulaData() {
        return fileContentObjsFormulaData;
    }


    /**
     * Sets the data value for this FileContentObjsFormula.
     * 
     * @param data
     */
    @XmlElement(name = "data")
    public void setFileContentObjsFormulaData(FileContentObjsFormulaData[] fileContentObjsFormulaData) {
        this.fileContentObjsFormulaData = fileContentObjsFormulaData;
    }

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(FileContentObjsFormula.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeResponse>FileContent>Objs>Formula"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        
//        elemField.setFieldName("datastr");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "datastr"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setNillable(true);
//        elemField.setMaxOccursUnbounded(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("fileContentObjsFormulaData");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "data"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>TXLife>TXLifeResponse>FileContent>Objs>Formula>data"));
//        elemField.setMinOccurs(0);
//        elemField.setMaxOccursUnbounded(true);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        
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
//           java.lang.String mechType, 
//           java.lang.Class _javaType,  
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
//           java.lang.String mechType, 
//           java.lang.Class _javaType,  
//           javax.xml.namespace.QName _xmlType) {
//        return 
//          new  org.apache.axis.encoding.ser.BeanDeserializer(
//            _javaType, _xmlType, typeDesc);
//    }

}
