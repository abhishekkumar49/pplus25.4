/*Modifications: T0180*/
package com.csc.fsg.life.bw.export.bo;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "FileContent")
public class FileContent  implements java.io.Serializable {
    
	private static final long serialVersionUID = -4163730575089015128L;
	private FileContentIdents idents;
    private FileContentDons[] dons;
    private FileContentObjs objs;
    private FileContentExportItemsClass[] exportedItems;
    private String exportedTarget;
	    
    /**
	 * @return the exportedItems
	 */
	public FileContentExportItemsClass[] getExportedItems() {
		return exportedItems;
	}

	/**
	 * @param exportedItems the exportedItems to set
	 */
	@XmlElementWrapper(name="ExportedItems")
	@XmlElement(name = "Class")
	public void setExportedItems(FileContentExportItemsClass[] exportedItems) {
		this.exportedItems = exportedItems;
	}

	/**
	 * @return the exportedTarget
	 */
	public String getExportedTarget() {
		return exportedTarget;
	}

	
	/**
	 * @param exportedTarget the exportedTarget to set
	 */
	public void setExportedTarget(String exportedTarget) {
		this.exportedTarget = exportedTarget;
	}

	/**
     * Gets the idents value for this FileContent.
     * 
     * @return idents
     */
    public FileContentIdents getIdents() {
        return idents;
    }

    /**
     * Sets the idents value for this FileContent.
     * 
     * @param idents
     */
     @XmlElement(name = "Idents")
    public void setIdents(FileContentIdents idents) {
        this.idents = idents;
    }

    /**
     * Gets the dons value for this FileContent.
     * 
     * @return dons
     */
    public FileContentDons[] getDons() {
        return dons;
    }

    /**
     * Sets the dons value for this FileContent.
     * 
     * @param dons
     */
    @XmlElementWrapper(name = "Dons")
    @XmlElement(name="Don")
    public void setDons(FileContentDons[] dons) {
        this.dons = dons;
    }

    /**
     * Gets the objs value for this FileContent.
     * 
     * @return objs
     */
    public FileContentObjs getObjs() {
        return objs;
    }

    /**
     * Sets the objs value for this FileContent.
     * 
     * @param objs
     */
    @XmlElement(name = "Objs")
    public void setObjs(FileContentObjs objs) {
        this.objs = objs;
    }
   
    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(FileContent.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>TXLife>TXLifeResponse>FileContent"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("idents");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "Idents"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>FileContent>Idents"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("dons");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "Dons"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeResponse>FileContent>Dons>Don"));
//        elemField.setNillable(true);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "Don"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("objs");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "Objs"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>FileContent>Objs"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("environment");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "exportedTarget"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("exportedItems");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "ExportedItems"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeResponse>FileContent>ExportedItems>Class"));
//        elemField.setNillable(true);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "Class"));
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
