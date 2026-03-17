/*Modifications: T0180*/

package com.csc.fsg.life.bw.export.bo;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "Return")
public class ExportResponseReturn  implements java.io.Serializable {
	private ExportEnvironments[] environmentList;
	private ExportClasses[] classList;	 
    private ExportFields[] fields;        
    private ExportItemsClass[] exportItems;
   
   /**
	 * @param environmentList the environmentList to set
	 */
    @XmlElementWrapper(name = "EnvironmentList")
    @XmlElement(name = "Environment")
	public void setEnvironmentList(ExportEnvironments[] environmentList) {
		this.environmentList = environmentList;
	}

	/**
	 * @return the environmentList
	 */
	public ExportEnvironments[] getEnvironmentList() {
		return environmentList;
	}

	/**
	 * @param classList the classList to set
	 */
	@XmlElementWrapper(name = "ClassList")
	@XmlElement(name = "Class")
	public void setClassList(ExportClasses[] classList) {
		this.classList = classList;
	}

	/**
	 * @return the classList
	 */
	public ExportClasses[] getClassList() {
		return classList;
	}

	/**
     * Gets the fields value for this ExportResponseReturn.
     * 
     * @return fields
     */
    public ExportFields[] getFields() {
        return fields;
    }

    /**
     * Sets the fields value for this ExportResponseReturn.
     * 
     * @param fields
     */
    @XmlElementWrapper(name = "Fields")
    @XmlElement(name = "Field")
    public void setFields(ExportFields[] fields) {
        this.fields = fields;
    }

    /**
     * Gets the exportItems value for this ExportResponseReturn.
     * 
     * @return exportItems
     */
    public ExportItemsClass[] getExportItems() {
        return exportItems;
    }

    /**
     * Sets the exportItems value for this ExportResponseReturn.
     * 
     * @param exportItems
     */
    @XmlElementWrapper(name = "ExportItems")
    @XmlElement(name = "Class")
    public void setExportItems(ExportItemsClass[] exportItems) {
        this.exportItems = exportItems;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof ExportResponseReturn)) return false;
        ExportResponseReturn other = (ExportResponseReturn) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
        ((this.environmentList==null && other.getEnvironmentList()==null) || 
                (this.environmentList!=null &&
                 java.util.Arrays.equals(this.environmentList, other.getEnvironmentList()))) &&
               ((this.classList==null && other.getClassList()==null) || 
                (this.classList!=null &&
                 java.util.Arrays.equals(this.classList, other.getClassList()))) &&
                 ((this.fields==null && other.getFields()==null) || 
                         (this.fields!=null &&
                          java.util.Arrays.equals(this.fields, other.getFields()))) &&
                        ((this.exportItems==null && other.getExportItems()==null) || 
                         (this.exportItems!=null &&
                          java.util.Arrays.equals(this.exportItems, other.getExportItems())));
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
        if (getEnvironmentList() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getEnvironmentList());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getEnvironmentList(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getClassList() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getClassList());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getClassList(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getFields() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getFields());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getFields(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getExportItems() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getExportItems());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getExportItems(), i);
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
//        new org.apache.axis.description.TypeDesc(ExportResponseReturn.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>TXLife>TXLifeResponse>Return"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("environmentList");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "EnvironmentList"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeResponse>Return>EnvironmentList>Environment"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "Environment"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("classList");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "ClassList"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeResponse>Return>ClassList>Class"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "Class"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("fields");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "Fields"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeResponse>Return>Fields>Field"));
//        elemField.setNillable(true);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "Field"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("exportItems");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "ExportItems"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeResponse>Return>ExportItems>Class"));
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
