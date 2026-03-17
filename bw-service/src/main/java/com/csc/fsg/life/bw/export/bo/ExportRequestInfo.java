/*Modifications: T0180*/

package com.csc.fsg.life.bw.export.bo;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;

@XmlRootElement(name = "SourceInfo")
public class ExportRequestInfo  implements java.io.Serializable {
    private String sourceInfoDate;
    private String sourceInfoOid;    
    private String sourceInfoTarget;    
    private SourceInfoExportItems[] sourceInfoExportItems;    
    private SourceInfoUpdateField[] sourceInfoUpdate;    
    private String[] importItems;    
    private FileContent fileContent;
 
    /**
	 * @return the fileContent
	 */
	public FileContent getFileContent() {
		return fileContent;
	}

	/**
	 * @param fileContent the fileContent to set
	 */
	@XmlElement(name = "FileContent")
	public void setFileContent(FileContent fileContent) {
		this.fileContent = fileContent;
	}

	/**
	 * @return the sourceInfoTarget
	 */
	public String getSourceInfoTarget() {
		return sourceInfoTarget;
	}

	/**
	 * @param sourceInfoTarget the sourceInfoTarget to set
	 */
	public void setSourceInfoTarget(String sourceInfoTarget) {
		this.sourceInfoTarget = sourceInfoTarget;
	}

	/**
	 * @return the sourceInfoUpdate
	 */
	public SourceInfoUpdateField[] getSourceInfoUpdate() {
		return sourceInfoUpdate;
	}

	/**
	 * @param sourceInfoUpdate the sourceInfoUpdate to set
	 */
	@XmlElementWrapper(name = "SourceInfoUpdate")
	@XmlElement(name = "Field")
	public void setSourceInfoUpdate(SourceInfoUpdateField[] sourceInfoUpdate) {
		this.sourceInfoUpdate = sourceInfoUpdate;
	}

	/**
     * Gets the sourceInfoDate value for this ExportRequestInfo.
     * 
     * @return sourceInfoDate
     */
    public String getSourceInfoDate() {
        return sourceInfoDate;
    }

    /**
     * Sets the sourceInfoDate value for this ExportRequestInfo.
     * 
     * @param sourceInfoDate
     */
    @XmlElement(name = "sourceInfoDate")
    public void setSourceInfoDate(String sourceInfoDate) {
        this.sourceInfoDate = sourceInfoDate;
    }

    /**
     * Gets the sourceInfoOid value for this ExportRequestInfo.
     * 
     * @return sourceInfoOid
     */
    public String getSourceInfoOid() {
        return sourceInfoOid;
    }

    /**
     * Sets the sourceInfoOid value for this ExportRequestInfo.
     * 
     * @param sourceInfoOid
     */
    public void setSourceInfoOid(String sourceInfoOid) {
        this.sourceInfoOid = sourceInfoOid;
    }

    /**
	 * @return the sourceInfoExportItems
	 */
	public SourceInfoExportItems[] getSourceInfoExportItems() {
		return sourceInfoExportItems;
	}

	/**
	 * @param sourceInfoExportItems the sourceInfoExportItems to set
	 */
	@XmlElementWrapper(name = "SourceInfoExportItems")
	@XmlElement(name = "Class")
	public void setSourceInfoExportItems(
			SourceInfoExportItems[] sourceInfoExportItems) {
		this.sourceInfoExportItems = sourceInfoExportItems;
	}

	/**
	 * @return the importItems
	 */
	public String[] getImportItems() {
		return importItems;
	}

	/**
	 * @param importItems the importItems to set
	 */
	@XmlElementWrapper(name = "ImportItems")
	@XmlElement(name = "item")
	public void setImportItems(String[] importItems) {
		this.importItems = importItems;
	}
	 @XmlTransient
	private Object __equalsCalc = null;
    public synchronized boolean equals(Object obj) {
        if (!(obj instanceof ExportRequestInfo)) return false;
        ExportRequestInfo other = (ExportRequestInfo) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.sourceInfoDate==null && other.getSourceInfoDate()==null) || 
             (this.sourceInfoDate!=null &&
              this.sourceInfoDate.equals(other.getSourceInfoDate()))) &&
            ((this.sourceInfoOid==null && other.getSourceInfoOid()==null) || 
             (this.sourceInfoOid!=null &&
              this.sourceInfoOid.equals(other.getSourceInfoOid()))) &&
            ((this.sourceInfoTarget==null && other.getSourceInfoTarget()==null) || 
             (this.sourceInfoTarget!=null &&
              this.sourceInfoTarget.equals(other.getSourceInfoTarget()))) &&
            ((this.sourceInfoExportItems==null && other.getSourceInfoExportItems()==null) || 
             (this.sourceInfoExportItems!=null &&
              java.util.Arrays.equals(this.sourceInfoExportItems, other.getSourceInfoExportItems()))) &&
            ((this.sourceInfoUpdate==null && other.getSourceInfoUpdate()==null) || 
             (this.sourceInfoUpdate!=null &&
              this.sourceInfoUpdate.equals(other.getSourceInfoUpdate())));
        __equalsCalc = null;
        return _equals;
    }
    @XmlTransient
    private boolean __hashCodeCalc = false;
    public synchronized int hashCode() {
        if (__hashCodeCalc) {
            return 0;
        }
        __hashCodeCalc = true;
        int _hashCode = 1;
        if (getSourceInfoDate() != null) {
            _hashCode += getSourceInfoDate().hashCode();
        }
        if (getSourceInfoOid() != null) {
            _hashCode += getSourceInfoOid().hashCode();
        }
        if (getSourceInfoTarget() != null) {
            _hashCode += getSourceInfoTarget().hashCode();
        }
        if (getSourceInfoExportItems() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getSourceInfoExportItems());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getSourceInfoExportItems(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getSourceInfoUpdate() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getSourceInfoUpdate());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getSourceInfoUpdate(), i);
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
//        new org.apache.axis.description.TypeDesc(ExportRequestInfo.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>TXLife>TXLifeRequest>SourceInfo"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoDate");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoDate"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoOid");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoOid"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoTarget");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoTarget"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoExportItems");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "SourceInfoExportItems"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeRequest>SourceInfo>SourceInfoExportItems>Class"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "Class"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("importItems");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "ImportItems"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setNillable(true);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "item"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoUpdate");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "SourceInfoUpdate"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeRequest>SourceInfo>SourceInfoUpdate>Field"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "Field"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//		elemField.setFieldName("fileContent");
//		elemField.setXmlName(new javax.xml.namespace.QName("", "FileContent"));
//		elemField.setXmlType(new javax.xml.namespace.QName(
//				"http://www.csc.com/graphtalk/",
//				">>>>>TXLife>TXLifeRequest>SourceInfo>FileContent"));
//		elemField.setMinOccurs(0);
//		elemField.setNillable(true);
//		typeDesc.addFieldDesc(elemField);
//		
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
