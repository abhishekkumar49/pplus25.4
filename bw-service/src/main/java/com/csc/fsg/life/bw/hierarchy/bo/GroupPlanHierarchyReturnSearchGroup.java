/*Modifications: T0180*/
package com.csc.fsg.life.bw.hierarchy.bo;

import java.text.ParseException;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

import com.csc.fsg.life.common.util.DateHelper;

@XmlRootElement(name = "ReturnSearchGroup")
public class GroupPlanHierarchyReturnSearchGroup  implements java.io.Serializable {
	
    private String groupOid;
    private String id;
    private String groupName;
    private String effectiveDate;
    private String termination;
    private String underWritingAccDate;
    private String initialPremiumDate;
    private String sourceSystem;
    private String company;
    
	/**
     * Gets the groupOid value for this GroupPlanHierarchyReturnSearchGroup.
     * 
     * @return groupOid
     */
    public String getGroupOid() {
        return groupOid;
    }

    /**
     * Sets the groupOid value for this GroupPlanHierarchyReturnSearchGroup.
     * 
     * @param groupOid
     */
    @XmlElement(name = "returnGroupOid")
    public void setGroupOid(String groupOid) {
        this.groupOid = groupOid;
    }

    /**
     * Gets the id value for this GroupPlanHierarchyReturnSearchGroup.
     * 
     * @return id
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the id value for this GroupPlanHierarchyReturnSearchGroup.
     * 
     * @param id
     */
    @XmlElement(name = "returnID")
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Gets the groupName value for this GroupPlanHierarchyReturnSearchGroup.
     * 
     * @return groupName
     */
    public String getGroupName() {
        return groupName;
    }

    /**
     * Sets the groupName value for this GroupPlanHierarchyReturnSearchGroup.
     * 
     * @param groupName
     */
    @XmlElement(name = "returnGroupName")
    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    /**
     * Gets the effectiveDate value for this GroupPlanHierarchyReturnSearchGroup.
     * 
     * @return effectiveDate
     */
    public String getEffectiveDate() {
    	if(effectiveDate == null || effectiveDate.equals("") || effectiveDate.contains("?"))
    		return effectiveDate;
    	else if(effectiveDate.equals("00000000"))
    		return "00/00/0000";
    	else {
    		try {
				return DateHelper.toFormattedString(DateHelper
						.parseDate0s9s(effectiveDate, "yyyyMMdd"));
			} catch (ParseException e) {
				e.printStackTrace();
			}
    	}
        return effectiveDate;
    }

    /**
     * Sets the effectiveDate value for this GroupPlanHierarchyReturnSearchGroup.
     * 
     * @param effectiveDate
     */
    @XmlElement(name = "returnEffective")
    public void setEffectiveDate(String effectiveDate) {
        this.effectiveDate = effectiveDate;
    }

    /**
     * Gets the termination value for this GroupPlanHierarchyReturnSearchGroup.
     * 
     * @return termination
     */
    public String getTermination() {
        return termination;
    }

    /**
     * Sets the termination value for this GroupPlanHierarchyReturnSearchGroup.
     * 
     * @param termination
     */
    @XmlElement(name = "returnTermination")
    public void setTermination(String termination) {
        this.termination = termination;
    }
    
    /**
     * Gets the underWritingAccDate value for this GroupPlanHierarchyReturnSearchGroup.
     * 
     * @return underWritingAccDate
     */
    public String getUnderWritingAccDate() {
    	if(underWritingAccDate == null || underWritingAccDate.equals("") || underWritingAccDate.contains("?"))
    		return underWritingAccDate;
    	else if(underWritingAccDate.equals("00000000"))
    		return "00/00/0000";
    	else {
    		try {
				return DateHelper.toFormattedString(DateHelper
						.parseDate0s9s(underWritingAccDate, "yyyyMMdd"));
			} catch (ParseException e) {
				e.printStackTrace();
			}
    	}
    	
        return underWritingAccDate;
    }

    /**
     * Sets the underwritingDate value for this GroupPlanHierarchyReturnSearchGroup.
     * 
     * @param underwritingDate
     */
    @XmlElement(name = "returnUnderwritingDate")
    public void setUnderWritingAccDate(String underWritingAccDate) {
        this.underWritingAccDate = underWritingAccDate;
    }

    /**
     * Gets the initialPremiumDate value for this GroupPlanHierarchyReturnSearchGroup.
     * 
     * @return initialPremiumDate
     */
    public String getInitialPremiumDate() {
    	if(initialPremiumDate == null || initialPremiumDate.equals("") || initialPremiumDate.contains("?"))
    		return initialPremiumDate;
    	else if(initialPremiumDate.equals("00000000"))
    		return "00/00/0000";
    	else {
    		try {
				return DateHelper.toFormattedString(DateHelper
						.parseDate0s9s(initialPremiumDate, "yyyyMMdd"));
			} catch (ParseException e) {
				e.printStackTrace();
			}
    	}
    	
        return initialPremiumDate;
    }

    /**
     * Sets the initialPremiumDate value for this GroupPlanHierarchyReturnSearchGroup.
     * 
     * @param initialPremiumDate
     */
    @XmlElement(name = "returnPlnFstPrmDespt")
    public void setInitialPremiumDate(String initialPremiumDate) {
        this.initialPremiumDate = initialPremiumDate;
    }

    /**
     * Gets the sourceSystem value for this GroupPlanHierarchyReturnSearchGroup.
     * 
     * @return sourceSystem
     */
    public String getSourceSystem() {
        return sourceSystem;
    }

    /**
     * Sets the sourceSystem value for this GroupPlanHierarchyReturnSearchGroup.
     * 
     * @param sourceSystem
     */
    @XmlElement(name = "returnSourceSystem")
    public void setSourceSystem(String sourceSystem) {
        this.sourceSystem = sourceSystem;
    }

    /**
     * Gets the company value for this GroupPlanHierarchyReturnSearchGroup.
     * 
     * @return company
     */
    public String getCompany() {
        return company;
    }
    
    /**
     * Sets the company value for this GroupPlanHierarchyReturnSearchGroup.
     * 
     * @param company
     */
    @XmlElement(name = "returnCompany")
    public void setCompany(String company) {
        this.company = company;
    }

	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((company == null) ? 0 : company.hashCode());
		result = prime * result
				+ ((effectiveDate == null) ? 0 : effectiveDate.hashCode());
		result = prime * result
				+ ((groupName == null) ? 0 : groupName.hashCode());
		result = prime * result
				+ ((groupOid == null) ? 0 : groupOid.hashCode());
		result = prime * result + ((id == null) ? 0 : id.hashCode());
		result = prime
				* result
				+ ((initialPremiumDate == null) ? 0 : initialPremiumDate
						.hashCode());
		result = prime * result
				+ ((sourceSystem == null) ? 0 : sourceSystem.hashCode());
		result = prime * result
				+ ((termination == null) ? 0 : termination.hashCode());
		result = prime
				* result
				+ ((underWritingAccDate == null) ? 0 : underWritingAccDate
						.hashCode());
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
		if (!(obj instanceof GroupPlanHierarchyReturnSearchGroup))
			return false;
		GroupPlanHierarchyReturnSearchGroup other = (GroupPlanHierarchyReturnSearchGroup) obj;
		if (company == null) {
			if (other.company != null)
				return false;
		} else if (!company.equals(other.company))
			return false;
		if (effectiveDate == null) {
			if (other.effectiveDate != null)
				return false;
		} else if (!effectiveDate.equals(other.effectiveDate))
			return false;
		if (groupName == null) {
			if (other.groupName != null)
				return false;
		} else if (!groupName.equals(other.groupName))
			return false;
		if (groupOid == null) {
			if (other.groupOid != null)
				return false;
		} else if (!groupOid.equals(other.groupOid))
			return false;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		if (initialPremiumDate == null) {
			if (other.initialPremiumDate != null)
				return false;
		} else if (!initialPremiumDate.equals(other.initialPremiumDate))
			return false;
		if (sourceSystem == null) {
			if (other.sourceSystem != null)
				return false;
		} else if (!sourceSystem.equals(other.sourceSystem))
			return false;
		if (termination == null) {
			if (other.termination != null)
				return false;
		} else if (!termination.equals(other.termination))
			return false;
		if (underWritingAccDate == null) {
			if (other.underWritingAccDate != null)
				return false;
		} else if (!underWritingAccDate.equals(other.underWritingAccDate))
			return false;
		return true;
	}

   
    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(GroupPlanHierarchyReturnSearchGroup.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>ReturnSearch>ReturnSearchGroup"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("groupOid");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnGroupOid"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("id");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnID"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("groupName");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnGroupName"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("effectiveDate");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnEffective"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("termination");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnTermination"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("underWritingAccDate");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnUnderwritingDate"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("initialPremiumDate");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnPlnFstPrmDespt"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceSystem");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnSourceSystem"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("company");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnCompany"));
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
