/*Modifications: T0180*/
package com.csc.fsg.life.bw.hierarchy.bo;

import java.text.ParseException;
import java.util.Date;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;

import com.csc.fsg.life.common.util.DateHelper;

@XmlRootElement(name = "ReturnSearchOffice")
public class PhysicalHierarchyOfficeSearchResult  implements java.io.Serializable {
	
    private String officeOid;
    private String officeFullName;
    private String name;
    private String officeID;
    private String effectiveDate;
    private String terminationDate;
    private String taxID;
    private String sourceSystem;
    private String company;
    private String assignment;
    
    private boolean selected;
// New fields added of date type corresponding to the above date fields of type String.
    
    private Date effDate;
    private Date termDate;

	/**
     * Gets the officeOid value for this PhysicalHierarchyOfficeSearchResult.
     * 
     * @return officeOid
     */
    public String getOfficeOid() {
        return officeOid;
    }

    /**
     * Sets the officeOid value for this PhysicalHierarchyOfficeSearchResult.
     * 
     * @param officeOid
     */
    @XmlElement(name = "returnOfficeOid")
    public void setOfficeOid(String officeOid) {
        this.officeOid = officeOid;
    }

    /**
     * Gets the officeFullName value for this PhysicalHierarchyOfficeSearchResult.
     * 
     * @return officeFullName
     */
    public String getOfficeFullName() {
        return officeFullName;
    }

    /**
     * Sets the officeFullName value for this PhysicalHierarchyOfficeSearchResult.
     * 
     * @param officeFullName
     */
    @XmlElement(name = "returnOfficeName")
    public void setOfficeFullName(String officeFullName) {
        this.officeFullName = officeFullName;
    }

    /**
     * Gets the name value for this PhysicalHierarchyOfficeSearchResult.
     * 
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name value for this PhysicalHierarchyOfficeSearchResult.
     * 
     * @param name
     */
    @XmlElement(name = "returnName")
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the officeID value for this PhysicalHierarchyOfficeSearchResult.
     * 
     * @return officeID
     */
    public String getOfficeID() {
        return officeID;
    }

    /**
     * Sets the officeID value for this PhysicalHierarchyOfficeSearchResult.
     * 
     * @param officeID
     */
    @XmlElement(name = "returnID")
    public void setOfficeID(String officeID) {
        this.officeID = officeID;
    }

    /**
     * Gets the effectiveDate value for this PhysicalHierarchyOfficeSearchResult.
     * 
     * @return effectiveDate
     */
    public String getEffectiveDate() {
        return effectiveDate;
    }

    /**
     * Sets the effectiveDate value for this PhysicalHierarchyOfficeSearchResult.
     * 
     * @param effectiveDate
     */
    @XmlElement(name = "returnEffective")
    public void setEffectiveDate(String effectiveDate) {
        this.effectiveDate = effectiveDate;
    }

    /**
     * Gets the terminationDate value for this PhysicalHierarchyOfficeSearchResult.
     * 
     * @return terminationDate
     */
    public String getTerminationDate() {
        return terminationDate;
    }

    /**
     * Sets the terminationDate value for this PhysicalHierarchyOfficeSearchResult.
     * 
     * @param terminationDate
     */
    @XmlElement(name = "returnTermination")
    public void setTerminationDate(String terminationDate) {
        this.terminationDate = terminationDate;
    }

    /**
     * Gets the taxID value for this PhysicalHierarchyOfficeSearchResult.
     * 
     * @return taxID
     */
    public String getTaxID() {
        return taxID;
    }

    /**
     * Sets the taxID value for this PhysicalHierarchyOfficeSearchResult.
     * 
     * @param taxID
     */
    @XmlElement(name = "returnTaxID")
    public void setTaxID(String taxID) {
        this.taxID = taxID;
    }

    /**
     * Gets the sourceSystem value for this PhysicalHierarchyOfficeSearchResult.
     * 
     * @return sourceSystem
     */
    public String getSourceSystem() {
        return sourceSystem;
    }

    /**
     * Sets the sourceSystem value for this PhysicalHierarchyOfficeSearchResult.
     * 
     * @param sourceSystem
     */
    @XmlElement(name = "returnSourceSystem")
    public void setSourceSystem(String sourceSystem) {
        this.sourceSystem = sourceSystem;
    }

    /**
     * Gets the company value for this PhysicalHierarchyOfficeSearchResult.
     * 
     * @return company
     */
    public String getCompany() {
        return company;
    }

    /**
     * Sets the company value for this PhysicalHierarchyOfficeSearchResult.
     * 
     * @param company
     */
    @XmlElement(name = "returnCompany")
    public void setCompany(String company) {
        this.company = company;
    }

    /**
     * Gets the assignment value for this PhysicalHierarchyOfficeSearchResult.
     * 
     * @return assignment
     */
    public String getAssignment() {
        return assignment;
    }
    
    /**
     * Sets the assignment value for this PhysicalHierarchyOfficeSearchResult.
     * 
     * @param assignment
     */
    @XmlElement(name = "returnAssignment")
    public void setAssignment(String assignment) {
        this.assignment = assignment;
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

	@XmlTransient
    private Object __equalsCalc = null;
    public synchronized boolean equals(Object obj) {
        if (!(obj instanceof PhysicalHierarchyOfficeSearchResult)) return false;
        PhysicalHierarchyOfficeSearchResult other = (PhysicalHierarchyOfficeSearchResult) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.officeOid==null && other.getOfficeOid()==null) || 
             (this.officeOid!=null &&
              this.officeOid.equals(other.getOfficeOid()))) &&
            ((this.officeFullName==null && other.getOfficeFullName()==null) || 
             (this.officeFullName!=null &&
              this.officeFullName.equals(other.getOfficeFullName()))) &&
            ((this.name==null && other.getName()==null) || 
             (this.name!=null &&
              this.name.equals(other.getName()))) &&
            ((this.officeID==null && other.getOfficeID()==null) || 
             (this.officeID!=null &&
              this.officeID.equals(other.getOfficeID()))) &&
            ((this.effectiveDate==null && other.getEffectiveDate()==null) || 
             (this.effectiveDate!=null &&
              this.effectiveDate.equals(other.getEffectiveDate()))) &&
            ((this.terminationDate==null && other.getTerminationDate()==null) || 
             (this.terminationDate!=null &&
              this.terminationDate.equals(other.getTerminationDate()))) &&
            ((this.taxID==null && other.getTaxID()==null) || 
             (this.taxID!=null &&
              this.taxID.equals(other.getTaxID()))) &&
            ((this.sourceSystem==null && other.getSourceSystem()==null) || 
             (this.sourceSystem!=null &&
              this.sourceSystem.equals(other.getSourceSystem()))) &&
            ((this.company==null && other.getCompany()==null) || 
             (this.company!=null &&
              this.company.equals(other.getCompany()))) &&
            ((this.assignment==null && other.getAssignment()==null) || 
             (this.assignment!=null &&
              this.assignment.equals(other.getAssignment())));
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
        if (getOfficeOid() != null) {
            _hashCode += getOfficeOid().hashCode();
        }
        if (getOfficeFullName() != null) {
            _hashCode += getOfficeFullName().hashCode();
        }
        if (getName() != null) {
            _hashCode += getName().hashCode();
        }
        if (getOfficeID() != null) {
            _hashCode += getOfficeID().hashCode();
        }
        if (getEffectiveDate() != null) {
            _hashCode += getEffectiveDate().hashCode();
        }
        if (getTerminationDate() != null) {
            _hashCode += getTerminationDate().hashCode();
        }
        if (getTaxID() != null) {
            _hashCode += getTaxID().hashCode();
        }
        if (getSourceSystem() != null) {
            _hashCode += getSourceSystem().hashCode();
        }
        if (getCompany() != null) {
            _hashCode += getCompany().hashCode();
        }
        if (getAssignment() != null) {
            _hashCode += getAssignment().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(PhysicalHierarchyOfficeSearchResult.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>ReturnSearch>ReturnSearchOffice"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("officeOid");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnOfficeOid"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("officeFullName");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnOfficeName"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("name");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnName"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("officeID");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnID"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("effectiveDate");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnEffective"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("terminationDate");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnTermination"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("taxID");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnTaxID"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceSystem");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnSourceSystem"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("company");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnCompany"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("assignment");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnAssignment"));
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
