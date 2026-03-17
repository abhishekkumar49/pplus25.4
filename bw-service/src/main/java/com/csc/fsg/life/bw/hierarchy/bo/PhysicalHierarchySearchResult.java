/*Modifications: T0180*/
package com.csc.fsg.life.bw.hierarchy.bo;

import java.util.Arrays;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "ReturnSearch")
public class PhysicalHierarchySearchResult  implements java.io.Serializable {
	
    private PhysicalHierarchyOfficeSearchResult[] officeResultArr;
    private PhysicalHierarchyACRSearchResult[] acrResultArr;
    private PhysicalHierarchySearchHierLevel[] searchHierLevel;
    private PhysicalHierarchyAgentSearchResult[] agentResultArr;
    private String moreIndicator;

	/**
     * Gets the officeResultArr value for this PhysicalHierarchySearchResult.
     * 
     * @return officeResultArr
     */
    public PhysicalHierarchyOfficeSearchResult[] getOfficeResultArr() {
        return officeResultArr;
    }

    /**
     * Sets the officeResultArr value for this PhysicalHierarchySearchResult.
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
     * Gets the acrResultArr value for this PhysicalHierarchySearchResult.
     * 
     * @return acrResultArr
     */
    public PhysicalHierarchyACRSearchResult[] getAcrResultArr() {
        return acrResultArr;
    }

    /**
     * Sets the acrResultArr value for this PhysicalHierarchySearchResult.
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
     * Gets the searchHierLevel value for this PhysicalHierarchySearchResult.
     * 
     * @return searchHierLevel
     */
    public PhysicalHierarchySearchHierLevel[] getSearchHierLevel() {
        return searchHierLevel;
    }

    /**
     * Sets the searchHierLevel value for this PhysicalHierarchySearchResult.
     * 
     * @param searchHierLevel
     */
    @XmlElement(name = "ReturnSearchHierLevel")
    public void setSearchHierLevel(PhysicalHierarchySearchHierLevel[] searchHierLevel) {
        this.searchHierLevel = searchHierLevel;
    }

    public PhysicalHierarchySearchHierLevel getSearchHierLevel(int i) {
        return this.searchHierLevel[i];
    }

    public void setSearchHierLevel(int i, PhysicalHierarchySearchHierLevel _value) {
        this.searchHierLevel[i] = _value;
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
     * Gets the moreIndicator value for this PhysicalHierarchySearchResult.
     * 
     * @return moreIndicator
     */
    public String getMoreIndicator() {
        return moreIndicator;
    }

    /**
     * Sets the moreIndicator value for this PhysicalHierarchySearchResult.
     * 
     * @param moreIndicator
     */
    public void setMoreIndicator(String moreIndicator) {
        this.moreIndicator = moreIndicator;
    }

	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + Arrays.hashCode(acrResultArr);
		result = prime * result + Arrays.hashCode(agentResultArr);
		result = prime * result
				+ ((moreIndicator == null) ? 0 : moreIndicator.hashCode());
		result = prime * result + Arrays.hashCode(officeResultArr);
		result = prime * result + Arrays.hashCode(searchHierLevel);
		return result;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#equals(java.lang.Object)
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (!(obj instanceof PhysicalHierarchySearchResult))
			return false;
		PhysicalHierarchySearchResult other = (PhysicalHierarchySearchResult) obj;
		if (!Arrays.equals(acrResultArr, other.acrResultArr))
			return false;
		if (!Arrays.equals(agentResultArr, other.agentResultArr))
			return false;
		if (moreIndicator == null) {
			if (other.moreIndicator != null)
				return false;
		} else if (!moreIndicator.equals(other.moreIndicator))
			return false;
		if (!Arrays.equals(officeResultArr, other.officeResultArr))
			return false;
		if (!Arrays.equals(searchHierLevel, other.searchHierLevel))
			return false;
		return true;
	}

    
    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(PhysicalHierarchySearchResult.class, true);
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
//        elemField.setFieldName("searchHierLevel");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "ReturnSearchHierLevel"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>ReturnSearch>ReturnSearchHierLevel"));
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
