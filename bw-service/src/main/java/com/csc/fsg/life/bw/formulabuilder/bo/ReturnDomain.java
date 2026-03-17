/*Modifications: T0180*/
package com.csc.fsg.life.bw.formulabuilder.bo;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "ReturnDomain")
public class ReturnDomain  implements java.io.Serializable {
    private String display;
    private String identifier;
    private String _class;
    private ReturnDomainItems items;

    /**
     * Gets the display value for this ReturnDomain.
     * 
     * @return display
     */
    public String getDisplay() {
        return display;
    }

    /**
     * Sets the display value for this ReturnDomain.
     * 
     * @param display
     */
    public void setDisplay(String display) {
        this.display = display;
    }

    /**
     * Gets the identifier value for this ReturnDomain.
     * 
     * @return identifier
     */
    public String getIdentifier() {
        return identifier;
    }

    /**
     * Sets the identifier value for this ReturnDomain.
     * 
     * @param identifier
     */
    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }

    /**
     * Gets the _class value for this ReturnDomain.
     * 
     * @return _class
     */
    public String get_class() {
        return _class;
    }

    /**
     * Sets the _class value for this ReturnDomain.
     * 
     * @param _class
     */
    @XmlElement(name = "class")
    public void set_class(String _class) {
        this._class = _class;
    }

    /**
     * Gets the items value for this ReturnDomain.
     * 
     * @return items
     */
    public ReturnDomainItems getItems() {
        return items;
    }

    /**
     * Sets the items value for this ReturnDomain.
     * 
     * @param items
     */
    @XmlElement(name = "Items")
    public void setItems(ReturnDomainItems items) {
        this.items = items;
    }

    private Object __equalsCalc = null;
    public synchronized boolean equals(Object obj) {
        if (!(obj instanceof ReturnDomain)) return false;
        ReturnDomain other = (ReturnDomain) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.display==null && other.getDisplay()==null) || 
             (this.display!=null &&
              this.display.equals(other.getDisplay()))) &&
            ((this.identifier==null && other.getIdentifier()==null) || 
             (this.identifier!=null &&
              this.identifier.equals(other.getIdentifier()))) &&
            ((this._class==null && other.get_class()==null) || 
             (this._class!=null &&
              this._class.equals(other.get_class()))) &&
            ((this.items==null && other.getItems()==null) || 
             (this.items!=null &&
              this.items.equals(other.getItems())));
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
        if (getDisplay() != null) {
            _hashCode += getDisplay().hashCode();
        }
        if (getIdentifier() != null) {
            _hashCode += getIdentifier().hashCode();
        }
        if (get_class() != null) {
            _hashCode += get_class().hashCode();
        }
        if (getItems() != null) {
            _hashCode += getItems().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(ReturnDomain.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>FormulaReturn>ReturnDomain"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("display");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "display"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("identifier");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "identifier"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("_class");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "class"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("items");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "Items"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeResponse>FormulaReturn>ReturnDomain>Items"));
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
