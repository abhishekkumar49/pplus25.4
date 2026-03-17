/*Modifications: T0180*/
package com.csc.fsg.life.bw.hierarchy.bo;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "ReturnHier")
public class GroupPlanHierarchyUpdatedSourceHierarchy  implements java.io.Serializable {
	
    private String hierObj;
    private String rowGraphic;
    private String hierName;

    /**
     * Gets the hierObj value for this GroupPlanHierarchyUpdatedSourceHierarchy.
     * 
     * @return hierObj
     */
    public String getHierObj() {
        return hierObj;
    }

    /**
     * Sets the hierObj value for this GroupPlanHierarchyUpdatedSourceHierarchy.
     * 
     * @param hierObj
     */
    @XmlElement(name = "returnHierObj")
    public void setHierObj(String hierObj) {
        this.hierObj = hierObj;
    }

    /**
     * Gets the rowGraphic value for this GroupPlanHierarchyUpdatedSourceHierarchy.
     * 
     * @return rowGraphic
     */
    public String getRowGraphic() {
        return rowGraphic;
    }

    /**
     * Sets the rowGraphic value for this GroupPlanHierarchyUpdatedSourceHierarchy.
     * 
     * @param rowGraphic
     */
    public void setRowGraphic(String rowGraphic) {
        this.rowGraphic = rowGraphic;
    }

    /**
     * Gets the hierName value for this GroupPlanHierarchyUpdatedSourceHierarchy.
     * 
     * @return hierName
     */
    public String getHierName() {
        return hierName;
    }

    /**
     * Sets the hierName value for this GroupPlanHierarchyUpdatedSourceHierarchy.
     * 
     * @param hierName
     */
    @XmlElement(name = "returnHierName")
    public void setHierName(String hierName) {
        this.hierName = hierName;
    }

    private Object __equalsCalc = null;
    public synchronized boolean equals(Object obj) {
        if (!(obj instanceof GroupPlanHierarchyUpdatedSourceHierarchy)) return false;
        GroupPlanHierarchyUpdatedSourceHierarchy other = (GroupPlanHierarchyUpdatedSourceHierarchy) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.hierObj==null && other.getHierObj()==null) || 
             (this.hierObj!=null &&
              this.hierObj.equals(other.getHierObj()))) &&
            ((this.rowGraphic==null && other.getRowGraphic()==null) || 
             (this.rowGraphic!=null &&
              this.rowGraphic.equals(other.getRowGraphic()))) &&
            ((this.hierName==null && other.getHierName()==null) || 
             (this.hierName!=null &&
              this.hierName.equals(other.getHierName())));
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
        if (getHierObj() != null) {
            _hashCode += getHierObj().hashCode();
        }
        if (getRowGraphic() != null) {
            _hashCode += getRowGraphic().hashCode();
        }
        if (getHierName() != null) {
            _hashCode += getHierName().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(GroupPlanHierarchyUpdatedSourceHierarchy.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeResponse>GRPHierReturn>UpdatedSource>ReturnHier"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("hierObj");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnHierObj"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("rowGraphic");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "rowGraphic"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("hierName");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnHierName"));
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
