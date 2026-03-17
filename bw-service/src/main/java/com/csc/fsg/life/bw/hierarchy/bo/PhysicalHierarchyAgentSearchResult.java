/*Modifications: T0180*/
package com.csc.fsg.life.bw.hierarchy.bo;

import java.text.ParseException;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

import com.csc.fsg.life.common.util.DateHelper;

@XmlRootElement(name = "ReturnSearchAgent")
public class PhysicalHierarchyAgentSearchResult  implements java.io.Serializable {
    private String agentOid;
    private String agentName;
    private String agentID;    
    private String effectiveDate;
    private String terminationDate;
    private String agentCompany;

    /**
     * Gets the agentOid value for this PhysicalHierarchyAgentSearchResult.
     * 
     * @return agentOid
     */
    public String getAgentOid() {
        return agentOid;
    }

    /**
     * Sets the agentOid value for this PhysicalHierarchyAgentSearchResult.
     * 
     * @param agentOid
     */
    @XmlElement(name = "returnAgentOid")
    public void setAgentOid(String agentOid) {
        this.agentOid = agentOid;
    }

    /**
     * Gets the agentName value for this PhysicalHierarchyAgentSearchResult.
     * 
     * @return agentName
     */
    public String getAgentName() {
        return agentName;
    }

    /**
     * Sets the agentName value for this PhysicalHierarchyAgentSearchResult.
     * 
     * @param agentName
     */
    @XmlElement(name = "returnAgentName")
    public void setAgentName(String agentName) {
        this.agentName = agentName;
    }

    /**
	 * @return the agentID
	 */
	public String getAgentID() {
		return agentID;
	}

	/**
	 * @param agentID the agentID to set
	 */
	@XmlElement(name = "returnAgentID")
	public void setAgentID(String agentID) {
		this.agentID = agentID;
	}

	/**
	 * @return the terminationDate
	 */
	public String getTerminationDate() {
		if (terminationDate != null && terminationDate.equalsIgnoreCase("99999999")) {
			try {
				terminationDate = DateHelper.toFormattedString(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
			} catch (ParseException e) {
				e.printStackTrace();
			}
		}
		else
		terminationDate = DateHelper.toFormattedString(DateHelper
				.parseDate(terminationDate));
		return terminationDate;
	}

	/**
	 * @param terminationDate the terminationDate to set
	 */
	@XmlElement(name = "returnAgentTerm")
	public void setTerminationDate(String terminationDate) {
		this.terminationDate = terminationDate;
	}

	/**
	 * @return the effectiveDate
	 */
	public String getEffectiveDate() {
		 effectiveDate = DateHelper.toFormattedString(DateHelper
				.parseDate(effectiveDate));
		return effectiveDate;
	}

	/**
	 * @param effectiveDate the effectiveDate to set
	 */
	@XmlElement(name = "returnAgentEff")
	public void setEffectiveDate(String effectiveDate) {
		this.effectiveDate = effectiveDate;
	}

	/**
	 * @return the agentCompany
	 */
	public String getAgentCompany() {
		return agentCompany;
	}

	/**
	 * @param agentCompany the agentCompany to set
	 */
	@XmlElement(name = "returnAgentCompany")
	public void setAgentCompany(String agentCompany) {
		this.agentCompany = agentCompany;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((agentCompany == null) ? 0 : agentCompany.hashCode());
		result = prime * result + ((agentID == null) ? 0 : agentID.hashCode());
		result = prime * result
				+ ((agentName == null) ? 0 : agentName.hashCode());
		result = prime * result
				+ ((agentOid == null) ? 0 : agentOid.hashCode());
		result = prime * result
				+ ((effectiveDate == null) ? 0 : effectiveDate.hashCode());
		result = prime * result
				+ ((terminationDate == null) ? 0 : terminationDate.hashCode());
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
		if (!(obj instanceof PhysicalHierarchyAgentSearchResult))
			return false;
		PhysicalHierarchyAgentSearchResult other = (PhysicalHierarchyAgentSearchResult) obj;
		if (agentCompany == null) {
			if (other.agentCompany != null)
				return false;
		} else if (!agentCompany.equals(other.agentCompany))
			return false;
		if (agentID == null) {
			if (other.agentID != null)
				return false;
		} else if (!agentID.equals(other.agentID))
			return false;
		if (agentName == null) {
			if (other.agentName != null)
				return false;
		} else if (!agentName.equals(other.agentName))
			return false;
		if (agentOid == null) {
			if (other.agentOid != null)
				return false;
		} else if (!agentOid.equals(other.agentOid))
			return false;
		if (effectiveDate == null) {
			if (other.effectiveDate != null)
				return false;
		} else if (!effectiveDate.equals(other.effectiveDate))
			return false;
		if (terminationDate == null) {
			if (other.terminationDate != null)
				return false;
		} else if (!terminationDate.equals(other.terminationDate))
			return false;
		return true;
	}

	
    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(PhysicalHierarchyAgentSearchResult.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>ReturnSearch>ReturnSearchAgent"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("agentOid");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnAgentOid"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("agentName");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnAgentName"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("agentID");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnAgentID"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("effectiveDate");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnAgentEff"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("terminationDate");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnAgentTerm"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("agentCompany");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnAgentCompany"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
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
