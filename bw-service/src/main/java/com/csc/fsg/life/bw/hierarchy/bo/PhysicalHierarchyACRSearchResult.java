/*Modifications: T0180*/
package com.csc.fsg.life.bw.hierarchy.bo;

import java.text.ParseException;
import java.util.Date;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;

import com.csc.fsg.life.common.util.DateHelper;

@XmlRootElement(name = "ReturnSearchAcr")
public class PhysicalHierarchyACRSearchResult  implements java.io.Serializable {
	
    private String acrOid;
    private String acrName;
    private String agentID;
    private String profile;
    private String hierLevel;
    private String effectiveDate;
    private String terminationDate;
    private String supAgent;
    private String supProfile;
    private String agencyID;
    private String aprEffDate;
    private String aprTermDate;
    private String aprLastName;
    private String aprFirstName;
    private String taxID;
    private String taxSuffix;
    private String dob;
    private String prefProd;
    
    // New fields added of date type corresponding to the above date fields of type String.
    
    private Date effDate;
    private Date termDate;
    private Date aprEffectiveDate;
    private Date aprTerminationDate;
    
    private boolean selected;

	/**
     * Gets the acrOid value for this PhysicalHierarchyACRSearchResult.
     * 
     * @return acrOid
     */
    public String getAcrOid() {
        return acrOid;
    }

    /**
     * Sets the acrOid value for this PhysicalHierarchyACRSearchResult.
     * 
     * @param acrOid
     */
    @XmlElement(name = "returnAcrOid")
    public void setAcrOid(String acrOid) {
        this.acrOid = acrOid;
    }

    /**
     * Gets the acrName value for this PhysicalHierarchyACRSearchResult.
     * 
     * @return acrName
     */
    public String getAcrName() {
        return acrName;
    }

    /**
     * Sets the acrName value for this PhysicalHierarchyACRSearchResult.
     * 
     * @param acrName
     */
    @XmlElement(name = "returnAcrName")
    public void setAcrName(String acrName) {
        this.acrName = acrName;
    }

    /**
     * Gets the agentID value for this PhysicalHierarchyACRSearchResult.
     * 
     * @return agentID
     */
    public String getAgentID() {
        return agentID;
    }

    /**
     * Sets the agentID value for this PhysicalHierarchyACRSearchResult.
     * 
     * @param agentID
     */
    @XmlElement(name = "returnID")
    public void setAgentID(String agentID) {
        this.agentID = agentID;
    }

    /**
     * Gets the profile value for this PhysicalHierarchyACRSearchResult.
     * 
     * @return profile
     */
    public String getProfile() {
        return profile;
    }

    /**
     * Sets the profile value for this PhysicalHierarchyACRSearchResult.
     * 
     * @param profile
     */
    @XmlElement(name = "returnProfile")
    public void setProfile(String profile) {
        this.profile = profile;
    }

    /**
     * Gets the hierLevel value for this PhysicalHierarchyACRSearchResult.
     * 
     * @return hierLevel
     */
    public String getHierLevel() {
        return hierLevel;
    }

    /**
     * Sets the hierLevel value for this PhysicalHierarchyACRSearchResult.
     * 
     * @param hierLevel
     */
    @XmlElement(name = "returnHierLevel")
    public void setHierLevel(String hierLevel) {
        this.hierLevel = hierLevel;
    }

    /**
     * Gets the effectiveDate value for this PhysicalHierarchyACRSearchResult.
     * 
     * @return effectiveDate
     */
    public String getEffectiveDate() {
        return effectiveDate;
    }

    /**
     * Sets the effectiveDate value for this PhysicalHierarchyACRSearchResult.
     * 
     * @param effectiveDate
     */
    @XmlElement(name = "returnEffective")
    public void setEffectiveDate(String effectiveDate) {
        this.effectiveDate = effectiveDate;
    }

    /**
     * Gets the terminationDate value for this PhysicalHierarchyACRSearchResult.
     * 
     * @return terminationDate
     */
    public String getTerminationDate() {
        return terminationDate;
    }

    /**
     * Sets the terminationDate value for this PhysicalHierarchyACRSearchResult.
     * 
     * @param terminationDate
     */
    @XmlElement(name = "returnTermination")
    public void setTerminationDate(String terminationDate) {
        this.terminationDate = terminationDate;
    }

    /**
     * Gets the supAgent value for this PhysicalHierarchyACRSearchResult.
     * 
     * @return supAgent
     */
    public String getSupAgent() {
        return supAgent;
    }

    /**
     * Sets the supAgent value for this PhysicalHierarchyACRSearchResult.
     * 
     * @param supAgent
     */
    @XmlElement(name = "returnSupAgent")
    public void setSupAgent(String supAgent) {
        this.supAgent = supAgent;
    }

    /**
     * Gets the supProfile value for this PhysicalHierarchyACRSearchResult.
     * 
     * @return supProfile
     */
    public String getSupProfile() {
        return supProfile;
    }

    /**
     * Sets the supProfile value for this PhysicalHierarchyACRSearchResult.
     * 
     * @param supProfile
     */
    @XmlElement(name = "returnSupProfile")
    public void setSupProfile(String supProfile) {
        this.supProfile = supProfile;
    }

    /**
     * Gets the agencyID value for this PhysicalHierarchyACRSearchResult.
     * 
     * @return agencyID
     */
    public String getAgencyID() {
        return agencyID;
    }

    /**
     * Sets the agencyID value for this PhysicalHierarchyACRSearchResult.
     * 
     * @param agencyID
     */
    @XmlElement(name = "returnAgencyID")
    public void setAgencyID(String agencyID) {
        this.agencyID = agencyID;
    }

    /**
     * Gets the aprEffDate value for this PhysicalHierarchyACRSearchResult.
     * 
     * @return aprEffDate
     */
    public String getAprEffDate() {
        return aprEffDate;
    }

    /**
     * Sets the aprEffDate value for this PhysicalHierarchyACRSearchResult.
     * 
     * @param aprEffDate
     */
    @XmlElement(name = "returnAPREffDate")
    public void setAprEffDate(String aprEffDate) {
        this.aprEffDate = aprEffDate;
    }

    /**
     * Gets the aprTermDate value for this PhysicalHierarchyACRSearchResult.
     * 
     * @return aprTermDate
     */
    public String getAprTermDate() {
        return aprTermDate;
    }

    /**
     * Sets the aprTermDate value for this PhysicalHierarchyACRSearchResult.
     * 
     * @param aprTermDate
     */
    @XmlElement(name = "returnAPRTermDate")
    public void setAprTermDate(String aprTermDate) {
        this.aprTermDate = aprTermDate;
    }

    /**
     * Gets the aprLastName value for this PhysicalHierarchyACRSearchResult.
     * 
     * @return aprLastName
     */
    public String getAprLastName() {
        return aprLastName;
    }

    /**
     * Sets the aprLastName value for this PhysicalHierarchyACRSearchResult.
     * 
     * @param aprLastName
     */
    @XmlElement(name = "returnAPRLastName")
    public void setAprLastName(String aprLastName) {
        this.aprLastName = aprLastName;
    }

    /**
     * Gets the aprFirstName value for this PhysicalHierarchyACRSearchResult.
     * 
     * @return aprFirstName
     */
    public String getAprFirstName() {
        return aprFirstName;
    }

    /**
     * Sets the aprFirstName value for this PhysicalHierarchyACRSearchResult.
     * 
     * @param aprFirstName
     */
    @XmlElement(name = "returnAPRFirstName")
    public void setAprFirstName(String aprFirstName) {
        this.aprFirstName = aprFirstName;
    }

    /**
     * Gets the taxID value for this PhysicalHierarchyACRSearchResult.
     * 
     * @return taxID
     */
    public String getTaxID() {
        return taxID;
    }

    /**
     * Sets the taxID value for this PhysicalHierarchyACRSearchResult.
     * 
     * @param taxID
     */
    @XmlElement(name = "returnTaxID")
    public void setTaxID(String taxID) {
        this.taxID = taxID;
    }

    /**
     * Gets the taxSuffix value for this PhysicalHierarchyACRSearchResult.
     * 
     * @return taxSuffix
     */
    public String getTaxSuffix() {
        return taxSuffix;
    }

    /**
     * Sets the taxSuffix value for this PhysicalHierarchyACRSearchResult.
     * 
     * @param taxSuffix
     */
    @XmlElement(name = "returnTaxSuffix")
    public void setTaxSuffix(String taxSuffix) {
        this.taxSuffix = taxSuffix;
    }

    /**
     * Gets the dob value for this PhysicalHierarchyACRSearchResult.
     * 
     * @return dob
     */
    public String getDob() {
        return dob;
    }

    /**
     * Sets the dob value for this PhysicalHierarchyACRSearchResult.
     * 
     * @param dob
     */
    @XmlElement(name = "returnDOB")
    public void setDob(String dob) {
        this.dob = dob;
    }

    /**
     * Gets the prefProd value for this PhysicalHierarchyACRSearchResult.
     * 
     * @return prefProd
     */
    public String getPrefProd() {
        return prefProd;
    }
    
    /**
	 * @return the effDate
	 */
	public Date getEffDate() {
		return DateHelper.parseDate(effectiveDate);
	}

	/**
	 * @param effDate the effDate to set
	 */
	@XmlTransient
	public void setEffDate(Date effDate) {
		this.effDate = effDate;
	}

	/**
	 * @return the termDate
	 */
	public Date getTermDate() {
		
		Date termDate = null;
		if (terminationDate != null && terminationDate.equalsIgnoreCase("99999999")) {
			try {
				termDate = DateHelper.parseDate9s("99999999", "yyyyMMdd");
			} catch (ParseException e) {
				e.printStackTrace();
			}
		} else
			termDate = DateHelper.parseDate(terminationDate);
		return termDate;
	}

	/**
	 * @param termDate the termDate to set
	 */
	@XmlTransient
	public void setTermDate(Date termDate) {
		this.termDate = termDate;
	}

	/**
	 * @return the aprEffectiveDate
	 */
	public Date getAprEffectiveDate() {
		return DateHelper.parseDate(aprEffDate);
	}

	/**
	 * @param aprEffectiveDate the aprEffectiveDate to set
	 */
	@XmlTransient
	public void setAprEffectiveDate(Date aprEffectiveDate) {
		this.aprEffectiveDate = aprEffectiveDate;
	}

	/**
	 * @return the aprTerminationDate
	 */
	public Date getAprTerminationDate() {
		Date termDate = null;
		if (this.aprTermDate != null && this.aprTermDate.equalsIgnoreCase("99999999")) {
			try {
				termDate = DateHelper.parseDate9s("99999999", "yyyyMMdd");
			} catch (ParseException e) {
				e.printStackTrace();
			}
		} else
			termDate = DateHelper.parseDate(terminationDate);
		return termDate;
	}

	/**
	 * @param aprTerminationDate the aprTerminationDate to set
	 */
	@XmlTransient
	public void setAprTerminationDate(Date aprTerminationDate) {
		this.aprTerminationDate = aprTerminationDate;
	}
	
    /**
     * Gets the full agent's name value for this PhysicalHierarchyACRSearchResult.
     * 
     * @return agentName
     */
    public String getAgentName() {
    	if(aprFirstName != null && !aprFirstName.equalsIgnoreCase("")){
    		return aprFirstName+" "+aprLastName;
    	}else
    		return aprLastName;
    }
    
    /**
	 * @return the selected
	 */
	public boolean isSelected() {
		return selected;
	}

	/**
	 * @param selected the selected to set
	 */
	@XmlTransient
	public void setSelected(boolean selected) {
		this.selected = selected;
	}

	/**
     * Sets the prefProd value for this PhysicalHierarchyACRSearchResult.
     * 
     * @param prefProd
     */
	@XmlElement(name = "returnPrefProd")
    public void setPrefProd(String prefProd) {
        this.prefProd = prefProd;
    }

	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((acrName == null) ? 0 : acrName.hashCode());
		result = prime * result + ((acrOid == null) ? 0 : acrOid.hashCode());
		result = prime * result
				+ ((agencyID == null) ? 0 : agencyID.hashCode());
		result = prime * result + ((agentID == null) ? 0 : agentID.hashCode());
		result = prime * result
				+ ((aprEffDate == null) ? 0 : aprEffDate.hashCode());
		result = prime * result
				+ ((aprFirstName == null) ? 0 : aprFirstName.hashCode());
		result = prime * result
				+ ((aprLastName == null) ? 0 : aprLastName.hashCode());
		result = prime * result
				+ ((aprTermDate == null) ? 0 : aprTermDate.hashCode());
		result = prime * result + ((dob == null) ? 0 : dob.hashCode());		
		result = prime * result
				+ ((effectiveDate == null) ? 0 : effectiveDate.hashCode());
		result = prime * result
				+ ((hierLevel == null) ? 0 : hierLevel.hashCode());
		result = prime * result
				+ ((prefProd == null) ? 0 : prefProd.hashCode());
		result = prime * result + ((profile == null) ? 0 : profile.hashCode());
		result = prime * result
				+ ((supAgent == null) ? 0 : supAgent.hashCode());
		result = prime * result
				+ ((supProfile == null) ? 0 : supProfile.hashCode());
		result = prime * result + ((taxID == null) ? 0 : taxID.hashCode());
		result = prime * result
				+ ((taxSuffix == null) ? 0 : taxSuffix.hashCode());		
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
		if (!(obj instanceof PhysicalHierarchyACRSearchResult))
			return false;
		PhysicalHierarchyACRSearchResult other = (PhysicalHierarchyACRSearchResult) obj;
		if (acrName == null) {
			if (other.acrName != null)
				return false;
		} else if (!acrName.equals(other.acrName))
			return false;
		if (acrOid == null) {
			if (other.acrOid != null)
				return false;
		} else if (!acrOid.equals(other.acrOid))
			return false;
		if (agencyID == null) {
			if (other.agencyID != null)
				return false;
		} else if (!agencyID.equals(other.agencyID))
			return false;
		if (agentID == null) {
			if (other.agentID != null)
				return false;
		} else if (!agentID.equals(other.agentID))
			return false;
		if (aprEffDate == null) {
			if (other.aprEffDate != null)
				return false;
		} else if (!aprEffDate.equals(other.aprEffDate))
			return false;
		if (aprFirstName == null) {
			if (other.aprFirstName != null)
				return false;
		} else if (!aprFirstName.equals(other.aprFirstName))
			return false;
		if (aprLastName == null) {
			if (other.aprLastName != null)
				return false;
		} else if (!aprLastName.equals(other.aprLastName))
			return false;
		if (aprTermDate == null) {
			if (other.aprTermDate != null)
				return false;
		} else if (!aprTermDate.equals(other.aprTermDate))
			return false;
		if (dob == null) {
			if (other.dob != null)
				return false;
		} else if (!dob.equals(other.dob))
			return false;		
		if (effectiveDate == null) {
			if (other.effectiveDate != null)
				return false;
		} else if (!effectiveDate.equals(other.effectiveDate))
			return false;
		if (hierLevel == null) {
			if (other.hierLevel != null)
				return false;
		} else if (!hierLevel.equals(other.hierLevel))
			return false;
		if (prefProd == null) {
			if (other.prefProd != null)
				return false;
		} else if (!prefProd.equals(other.prefProd))
			return false;
		if (profile == null) {
			if (other.profile != null)
				return false;
		} else if (!profile.equals(other.profile))
			return false;
		if (supAgent == null) {
			if (other.supAgent != null)
				return false;
		} else if (!supAgent.equals(other.supAgent))
			return false;
		if (supProfile == null) {
			if (other.supProfile != null)
				return false;
		} else if (!supProfile.equals(other.supProfile))
			return false;
		if (taxID == null) {
			if (other.taxID != null)
				return false;
		} else if (!taxID.equals(other.taxID))
			return false;
		if (taxSuffix == null) {
			if (other.taxSuffix != null)
				return false;
		} else if (!taxSuffix.equals(other.taxSuffix))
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
//        new org.apache.axis.description.TypeDesc(PhysicalHierarchyACRSearchResult.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>ReturnSearch>ReturnSearchAcr"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("acrOid");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnAcrOid"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("acrName");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnAcrName"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("agentID");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnID"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("profile");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnProfile"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("hierLevel");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnHierLevel"));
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
//        elemField.setFieldName("terminationDate");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnTermination"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("supAgent");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnSupAgent"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("supProfile");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnSupProfile"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("agencyID");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnAgencyID"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("aprEffDate");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnAPREffDate"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("aprTermDate");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnAPRTermDate"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("aprLastName");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnAPRLastName"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("aprFirstName");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnAPRFirstName"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("taxID");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnTaxID"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("taxSuffix");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnTaxSuffix"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("dob");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnDOB"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("prefProd");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnPrefProd"));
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
