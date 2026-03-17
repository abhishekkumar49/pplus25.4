/*Modifications: T0180*/
package com.csc.fsg.life.bw.hierarchy.bo;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "ReturnSearchOffice")
public class VirtualHierarchySearchResult  implements java.io.Serializable {
	
	// Agency and ACR Search Data will be same for both Physical and Virtual Hierarchies. So using the same BOs for Office and ACR search
    private PhysicalHierarchyOfficeSearchResult[] officeResultArr;
    private PhysicalHierarchyACRSearchResult[] acrResultArr;
    private PhysicalHierarchyAgentSearchResult[] agentResultArr;
    private String moreIndicator;    

    /**
     * Gets the officeResultArr value for this VirtualHierarchySearchResult.
     * 
     * @return officeResultArr
     */
    public PhysicalHierarchyOfficeSearchResult[] getOfficeResultArr() {
        return officeResultArr;
    }

    /**
     * Sets the officeResultArr value for this VirtualHierarchySearchResult.
     * 
     * @param officeResultArr
     */
    @XmlElement(name = "ReturnSearchOffice")
    public void setOfficeResultArr(PhysicalHierarchyOfficeSearchResult[] officeResultArr) {
        this.officeResultArr = officeResultArr;
    }
    
    public PhysicalHierarchyOfficeSearchResult getOfficeResultArr(int i) {
        return this.officeResultArr[i];
    }

    public void setOfficeResultArr(int i, PhysicalHierarchyOfficeSearchResult _value) {
        this.officeResultArr[i] = _value;
    }

    /**
     * Gets the acrResultArr value for this VirtualHierarchySearchResult.
     * 
     * @return acrResultArr
     */
    public PhysicalHierarchyACRSearchResult[] getAcrResultArr() {
        return acrResultArr;
    }

    /**
     * Sets the acrResultArr value for this VirtualHierarchySearchResult.
     * 
     * @param acrResultArr
     */
    @XmlElement(name = "ReturnSearchAcr")
    public void setAcrResultArr(PhysicalHierarchyACRSearchResult[] acrResultArr) {
        this.acrResultArr = acrResultArr;
    }
    
    public PhysicalHierarchyACRSearchResult getAcrResultArr(int i) {
        return this.acrResultArr[i];
    }

    public void setAcrResultArr(int i, PhysicalHierarchyACRSearchResult _value) {
        this.acrResultArr[i] = _value;
    }
    
    /**
	 * @return the agentResultArr
	 */
	public PhysicalHierarchyAgentSearchResult[] getAgentResultArr() {
		return agentResultArr;
	}

	/**
	 * @param agentResultArr the agentResultArr to set
	 */
	@XmlElement(name = "ReturnSearchAgent")
	public void setAgentResultArr(
			PhysicalHierarchyAgentSearchResult[] agentResultArr) {
		this.agentResultArr = agentResultArr;
	}
	
	public PhysicalHierarchyAgentSearchResult getAgentResultArr(int i) {
        return this.agentResultArr[i];
    }

    public void setAgentResultArr(int i, PhysicalHierarchyAgentSearchResult _value) {
        this.agentResultArr[i] = _value;
    }
    
    /**
     * Gets the moreIndicator value for this VirtualHierarchySearchResult.
     * 
     * @return moreIndicator
     */
    public String getMoreIndicator() {
        return moreIndicator;
    }

    /**
     * Sets the moreIndicator value for this VirtualHierarchySearchResult.
     * 
     * @param moreIndicator
     */
    public void setMoreIndicator(String moreIndicator) {
        this.moreIndicator = moreIndicator;
    }
    
    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof VirtualHierarchySearchResult)) return false;
        VirtualHierarchySearchResult other = (VirtualHierarchySearchResult) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.officeResultArr==null && other.getOfficeResultArr()==null) || 
             (this.officeResultArr!=null &&
              java.util.Arrays.equals(this.officeResultArr, other.getOfficeResultArr()))) &&
            ((this.acrResultArr==null && other.getAcrResultArr()==null) || 
             (this.acrResultArr!=null &&
              java.util.Arrays.equals(this.acrResultArr, other.getAcrResultArr()))) &&
            ((this.moreIndicator==null && other.getMoreIndicator()==null) || 
             (this.moreIndicator!=null &&
              this.moreIndicator.equals(other.getMoreIndicator())));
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
        if (getOfficeResultArr() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getOfficeResultArr());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getOfficeResultArr(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getAcrResultArr() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getAcrResultArr());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getAcrResultArr(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getMoreIndicator() != null) {
            _hashCode += getMoreIndicator().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(VirtualHierarchySearchResult.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>TXLife>TXLifeResponse>ReturnSearch"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("officeResultArr");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "ReturnSearchOffice"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>ReturnSearch>ReturnSearchOffice"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("acrResultArr");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "ReturnSearchAcr"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>ReturnSearch>ReturnSearchAcr"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("agentResultArr");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "ReturnSearchAgent"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>ReturnSearch>ReturnSearchAgent"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("moreIndicator");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "moreIndicator"));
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
