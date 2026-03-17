/*Modifications: T0180*/
package com.csc.fsg.life.bw.hierarchy.bo;

import java.util.Arrays;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "LOBHierReturn")
public class LOBHierarchyReturn  implements java.io.Serializable {
	
    private String idntfr;
    private String label;
    private String startDate;
    private String endDate;
    private String oid;
    private String companyCode;
    private String code;
    private String statutoryCompany;
    private String lobHierStatus;
    private String parent;
    private String parentDisplay;
    private String parentImage;
    private String error_message;
    private String moreIndicator;

    private LOBHierarchyCompanyHier[] companyHierList;
    private LOBHierarchyReturnHierarchy[] returnHierList;
    private LOBHierarchyExpandedHier returnExpandedHier;
    private LOBHierarchyUpdatedSourceHierarchy[] updatedSourceHierList;
    private LOBHierarchyUpdatedTargetHierarchy[] updatedTargetHierList;
    private LOBHierarchyReturnError[] errors;

    /**
     * Gets the idntfr value for this LOBHierarchyReturn.
     * 
     * @return idntfr
     */
    public String getIdntfr() {
        return idntfr;
    }

    /**
     * Sets the idntfr value for this LOBHierarchyReturn.
     * 
     * @param idntfr
     */
    @XmlElement(name = "returnidntfr")
    public void setIdntfr(String idntfr) {
        this.idntfr = idntfr;
    }

    /**
     * Gets the label value for this LOBHierarchyReturn.
     * 
     * @return label
     */
    public String getLabel() {
        return label;
    }

    /**
     * Sets the label value for this LOBHierarchyReturn.
     * 
     * @param label
     */
    @XmlElement(name = "returnlabel")
    public void setLabel(String label) {
        this.label = label;
    }


    /**
     * Gets the startDate value for this LOBHierarchyReturn.
     * 
     * @return startDate
     */
    public String getStartDate() {
        return startDate;
    }


    /**
     * Sets the startDate value for this LOBHierarchyReturn.
     * 
     * @param startDate
     */
    @XmlElement(name = "returnstart_date")
    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }


    /**
     * Gets the endDate value for this LOBHierarchyReturn.
     * 
     * @return endDate
     */
    public String getEndDate() {
        return endDate;
    }

    /**
     * Sets the endDate value for this LOBHierarchyReturn.
     * 
     * @param endDate
     */
    @XmlElement(name = "returnend_date")
    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    /**
     * Gets the oid value for this LOBHierarchyReturn.
     * 
     * @return oid
     */
    public String getOid() {
        return oid;
    }

    /**
     * Sets the oid value for this LOBHierarchyReturn.
     * 
     * @param oid
     */
    @XmlElement(name = "return_oid")
    public void setOid(String oid) {
        this.oid = oid;
    }

    /**
     * Gets the companyCode value for this LOBHierarchyReturn.
     * 
     * @return companyCode
     */
    public String getCompanyCode() {
        return companyCode;
    }

    /**
     * Sets the companyCode value for this LOBHierarchyReturn.
     * 
     * @param companyCode
     */
    @XmlElement(name = "returncmpny_code")
    public void setCompanyCode(String companyCode) {
        this.companyCode = companyCode;
    }

    /**
     * Gets the code value for this LOBHierarchyReturn.
     * 
     * @return code
     */
    public String getCode() {
        return code;
    }

    /**
     * Sets the code value for this LOBHierarchyReturn.
     * 
     * @param code
     */
    @XmlElement(name = "returncode")
    public void setCode(String code) {
        this.code = code;
    }

    /**
     * Gets the statutoryCompany value for this LOBHierarchyReturn.
     * 
     * @return statutoryCompany
     */
    public String getStatutoryCompany() {
        return statutoryCompany;
    }

    /**
     * Sets the statutoryCompany value for this LOBHierarchyReturn.
     * 
     * @param statutoryCompany
     */
    @XmlElement(name = "returnstatutory_company")    
    public void setStatutoryCompany(String statutoryCompany) {
        this.statutoryCompany = statutoryCompany;
    }

    /**
     * Gets the lobHierStatus value for this LOBHierarchyReturn.
     * 
     * @return lobHierStatus
     */
    public String getLobHierStatus() {
        return lobHierStatus;
    }

    /**
     * Sets the lobHierStatus value for this LOBHierarchyReturn.
     * 
     * @param lobHierStatus
     */
    @XmlElement(name = "lOBHierStatus")
    public void setLobHierStatus(String lobHierStatus) {
        this.lobHierStatus = lobHierStatus;
    }

    /**
     * Gets the parent value for this LOBHierarchyReturn.
     * 
     * @return parent
     */
    public String getParent() {
        return parent;
    }

    /**
     * Sets the parent value for this LOBHierarchyReturn.
     * 
     * @param parent
     */
    public void setParent(String parent) {
        this.parent = parent;
    }

    /**
     * Gets the parentDisplay value for this LOBHierarchyReturn.
     * 
     * @return parentDisplay
     */
    public String getParentDisplay() {
        return parentDisplay;
    }

    /**
     * Sets the parentDisplay value for this LOBHierarchyReturn.
     * 
     * @param parentDisplay
     */
    public void setParentDisplay(String parentDisplay) {
        this.parentDisplay = parentDisplay;
    }

    /**
     * Gets the parentImage value for this LOBHierarchyReturn.
     * 
     * @return parentImage
     */
    public String getParentImage() {
        return parentImage;
    }

    /**
     * Sets the parentImage value for this LOBHierarchyReturn.
     * 
     * @param parentImage
     */
    public void setParentImage(String parentImage) {
        this.parentImage = parentImage;
    }
    
    /**
     * Gets the error_message value for this LOBHierarchyReturn.
     * 
     * @return error_message
     */
    public String getError_message() {
        return error_message;
    }


    /**
     * Sets the error_message value for this LOBHierarchyReturn.
     * 
     * @param error_message
     */
    public void setError_message(String error_message) {
        this.error_message = error_message;
    }
    
    /**
     * Gets the moreIndicator value for this LOBHierarchyReturn.
     * 
     * @return moreIndicator
     */
    public String getMoreIndicator() {
        return moreIndicator;
    }

    /**
     * Sets the moreIndicator value for this LOBHierarchyReturn.
     * 
     * @param moreIndicator
     */
    public void setMoreIndicator(String moreIndicator) {
        this.moreIndicator = moreIndicator;
    }

    /**
     * Gets the companyHierList value for this LOBHierarchyReturn.
     * 
     * @return companyHierList
     */
    public LOBHierarchyCompanyHier[] getCompanyHierList() {
        return companyHierList;
    }


    /**
     * Sets the companyHierList value for this LOBHierarchyReturn.
     * 
     * @param companyHierList
     */
    @XmlElementWrapper(name = "CompanyHierList")
    @XmlElement(name = "CompHier")
    public void setCompanyHierList(LOBHierarchyCompanyHier[] companyHierList) {
        this.companyHierList = companyHierList;
    }

    /**
     * Gets the returnHierList value for this LOBHierarchyReturn.
     * 
     * @return returnHierList
     */
    public LOBHierarchyReturnHierarchy[] getReturnHierList() {
        return returnHierList;
    }

    /**
     * Sets the returnHierList value for this LOBHierarchyReturn.
     * 
     * @param returnHierList
     */
    @XmlElement(name = "ReturnHier")
    public void setReturnHierList(LOBHierarchyReturnHierarchy[] returnHierList) {
        this.returnHierList = returnHierList;
    }

    public LOBHierarchyReturnHierarchy getReturnHierList(int i) {
        return this.returnHierList[i];
    }

    public void setReturnHierList(int i, LOBHierarchyReturnHierarchy _value) {
        this.returnHierList[i] = _value;
    }

    /**
     * Gets the returnExpandedHier value for this LOBHierarchyReturn.
     * 
     * @return returnExpandedHier
     */
    public LOBHierarchyExpandedHier getReturnExpandedHier() {
        return returnExpandedHier;
    }

    /**
     * Sets the returnExpandedHier value for this LOBHierarchyReturn.
     * 
     * @param returnExpandedHier
     */
    @XmlElement(name = "ReturnExpandedHier")
    public void setReturnExpandedHier(LOBHierarchyExpandedHier returnExpandedHier) {
        this.returnExpandedHier = returnExpandedHier;
    }

    /**
     * Gets the updatedSourceHierList value for this LOBHierarchyReturn.
     * 
     * @return updatedSourceHierList
     */
    public LOBHierarchyUpdatedSourceHierarchy[] getUpdatedSourceHierList() {
        return updatedSourceHierList;
    }


    /**
     * Sets the updatedSourceHierList value for this LOBHierarchyReturn.
     * 
     * @param updatedSourceHierList
     */
    @XmlElementWrapper(name = "UpdatedSource")
    @XmlElement(name = "ReturnHier")
    public void setUpdatedSourceHierList(LOBHierarchyUpdatedSourceHierarchy[] updatedSourceHierList) {
        this.updatedSourceHierList = updatedSourceHierList;
    }

    /**
     * Gets the updatedTargetHierList value for this LOBHierarchyReturn.
     * 
     * @return updatedTargetHierList
     */
    public LOBHierarchyUpdatedTargetHierarchy[] getUpdatedTargetHierList() {
        return updatedTargetHierList;
    }

    /**
     * Sets the updatedTargetHierList value for this LOBHierarchyReturn.
     * 
     * @param updatedTargetHierList
     */
    @XmlElementWrapper(name = "UpdatedTargetHier")
    @XmlElement(name = "ReturnHier")
    public void setUpdatedTargetHierList(LOBHierarchyUpdatedTargetHierarchy[] updatedTargetHierList) {
        this.updatedTargetHierList = updatedTargetHierList;
    }
    
    /**
     * Gets the errors value for this TXLifeTXLifeResponseLOBHierReturn.
     * 
     * @return errors
     */
    public LOBHierarchyReturnError[] getErrors() {
        return errors;
    }

    /**
     * Sets the errors value for this TXLifeTXLifeResponseLOBHierReturn.
     * 
     * @param errors
     */
    @XmlElement(name = "Errors")
    public void setErrors(LOBHierarchyReturnError[] errors) {
        this.errors = errors;
    }

    public LOBHierarchyReturnError getErrors(int i) {
        return this.errors[i];
    }

    public void setErrors(int i, LOBHierarchyReturnError _value) {
        this.errors[i] = _value;
    }

	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((code == null) ? 0 : code.hashCode());
		result = prime * result
				+ ((companyCode == null) ? 0 : companyCode.hashCode());
		result = prime * result + Arrays.hashCode(companyHierList);
		result = prime * result + ((endDate == null) ? 0 : endDate.hashCode());
		result = prime * result
				+ ((error_message == null) ? 0 : error_message.hashCode());
		result = prime * result + Arrays.hashCode(errors);
		result = prime * result + ((idntfr == null) ? 0 : idntfr.hashCode());
		result = prime * result + ((label == null) ? 0 : label.hashCode());
		result = prime * result
				+ ((lobHierStatus == null) ? 0 : lobHierStatus.hashCode());
		result = prime * result
				+ ((moreIndicator == null) ? 0 : moreIndicator.hashCode());
		result = prime * result + ((oid == null) ? 0 : oid.hashCode());
		result = prime * result + ((parent == null) ? 0 : parent.hashCode());
		result = prime * result
				+ ((parentDisplay == null) ? 0 : parentDisplay.hashCode());
		result = prime * result
				+ ((parentImage == null) ? 0 : parentImage.hashCode());
		result = prime
				* result
				+ ((returnExpandedHier == null) ? 0 : returnExpandedHier
						.hashCode());
		result = prime * result + Arrays.hashCode(returnHierList);
		result = prime * result
				+ ((startDate == null) ? 0 : startDate.hashCode());
		result = prime
				* result
				+ ((statutoryCompany == null) ? 0 : statutoryCompany.hashCode());
		result = prime * result + Arrays.hashCode(updatedSourceHierList);
		result = prime * result + Arrays.hashCode(updatedTargetHierList);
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
		if (!(obj instanceof LOBHierarchyReturn))
			return false;
		LOBHierarchyReturn other = (LOBHierarchyReturn) obj;
		if (code == null) {
			if (other.code != null)
				return false;
		} else if (!code.equals(other.code))
			return false;
		if (companyCode == null) {
			if (other.companyCode != null)
				return false;
		} else if (!companyCode.equals(other.companyCode))
			return false;
		if (!Arrays.equals(companyHierList, other.companyHierList))
			return false;
		if (endDate == null) {
			if (other.endDate != null)
				return false;
		} else if (!endDate.equals(other.endDate))
			return false;
		if (error_message == null) {
			if (other.error_message != null)
				return false;
		} else if (!error_message.equals(other.error_message))
			return false;
		if (!Arrays.equals(errors, other.errors))
			return false;
		if (idntfr == null) {
			if (other.idntfr != null)
				return false;
		} else if (!idntfr.equals(other.idntfr))
			return false;
		if (label == null) {
			if (other.label != null)
				return false;
		} else if (!label.equals(other.label))
			return false;
		if (lobHierStatus == null) {
			if (other.lobHierStatus != null)
				return false;
		} else if (!lobHierStatus.equals(other.lobHierStatus))
			return false;
		if (moreIndicator == null) {
			if (other.moreIndicator != null)
				return false;
		} else if (!moreIndicator.equals(other.moreIndicator))
			return false;
		if (oid == null) {
			if (other.oid != null)
				return false;
		} else if (!oid.equals(other.oid))
			return false;
		if (parent == null) {
			if (other.parent != null)
				return false;
		} else if (!parent.equals(other.parent))
			return false;
		if (parentDisplay == null) {
			if (other.parentDisplay != null)
				return false;
		} else if (!parentDisplay.equals(other.parentDisplay))
			return false;
		if (parentImage == null) {
			if (other.parentImage != null)
				return false;
		} else if (!parentImage.equals(other.parentImage))
			return false;
		if (returnExpandedHier == null) {
			if (other.returnExpandedHier != null)
				return false;
		} else if (!returnExpandedHier.equals(other.returnExpandedHier))
			return false;
		if (!Arrays.equals(returnHierList, other.returnHierList))
			return false;
		if (startDate == null) {
			if (other.startDate != null)
				return false;
		} else if (!startDate.equals(other.startDate))
			return false;
		if (statutoryCompany == null) {
			if (other.statutoryCompany != null)
				return false;
		} else if (!statutoryCompany.equals(other.statutoryCompany))
			return false;
		if (!Arrays.equals(updatedSourceHierList, other.updatedSourceHierList))
			return false;
		if (!Arrays.equals(updatedTargetHierList, other.updatedTargetHierList))
			return false;
		return true;
	}

    

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(LOBHierarchyReturn.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>TXLife>TXLifeResponse>LOBHierReturn"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("idntfr");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnidntfr"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("label");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnlabel"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("startDate");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnstart_date"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("endDate");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnend_date"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("oid");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "return_oid"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("companyCode");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returncmpny_code"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("code");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returncode"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("statutoryCompany");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnstatutory_company"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("lobHierStatus");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "lOBHierStatus"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("parent");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "parent"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("parentDisplay");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "parentDisplay"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("parentImage");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "parentImage"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("error_message");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "error_message"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("moreIndicator");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "moreIndicator"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("companyHierList");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "CompanyHierList"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeResponse>LOBHierReturn>CompanyHierList>CompHier"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "CompHier"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("returnHierList");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "ReturnHier"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>LOBHierReturn>ReturnHier"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("returnExpandedHier");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "ReturnExpandedHier"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>LOBHierReturn>ReturnExpandedHier"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("updatedSourceHierList");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "UpdatedSource"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeResponse>LOBHierReturn>UpdatedSource>ReturnHier"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "ReturnHier"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("updatedTargetHierList");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "UpdatedTargetHier"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeResponse>LOBHierReturn>UpdatedTargetHier>ReturnHier"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "ReturnHier"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("errors");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "Errors"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>LOBHierReturn>Errors"));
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
