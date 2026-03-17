/*Modifications: T0180*/
package com.csc.fsg.life.bw.hierarchy.bo;

import java.lang.reflect.Array;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "GRPHierReturn")
public class GroupPlanHierarchyReturn  implements java.io.Serializable {
	
    private String idntfr;
    private String label;
    private String startDate;
    private String endDate;
    private String oid;
    private String companyCode;
    private String code;
    private String statutoryCompany;
    private String groupPlanHierStatus;
    private String parent;
    private String parentDisplay;
    private String parentImage;
    private String error_message;
    private String moreIndicator;

    private GroupPlanHierarchyCompanyHier[] companyHierList;
    private GroupPlanHierarchyReturnHierarchy[] returnHierList;
    private GroupPlanHierarchyExpandedHier returnExpandedHier;
    private GroupPlanHierarchyUpdatedSourceHierarchy[] updatedSourceHierList;
    private GroupPlanHierarchyUpdatedTargetHierarchy[] updatedTargetHierList;
    private GroupPlanHierarchyReturnError[] errors;

    /**
     * Gets the idntfr value for this GroupPlanHierarchyReturn.
     * 
     * @return idntfr
     */
    public String getIdntfr() {
        return idntfr;
    }

    /**
     * Sets the idntfr value for this GroupPlanHierarchyReturn.
     * 
     * @param idntfr
     */
    @XmlElement(name = "returnidntfr")
    public void setIdntfr(String idntfr) {
        this.idntfr = idntfr;
    }

    /**
     * Gets the label value for this GroupPlanHierarchyReturn.
     * 
     * @return label
     */
    public String getLabel() {
        return label;
    }

    /**
     * Sets the label value for this GroupPlanHierarchyReturn.
     * 
     * @param label
     */
    @XmlElement(name = "returnlabel")
    public void setLabel(String label) {
        this.label = label;
    }


    /**
     * Gets the startDate value for this GroupPlanHierarchyReturn.
     * 
     * @return startDate
     */
    public String getStartDate() {
        return startDate;
    }


    /**
     * Sets the startDate value for this GroupPlanHierarchyReturn.
     * 
     * @param startDate
     */
    @XmlElement(name = "returnstart_date")
    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }


    /**
     * Gets the endDate value for this GroupPlanHierarchyReturn.
     * 
     * @return endDate
     */
    public String getEndDate() {
        return endDate;
    }

    /**
     * Sets the endDate value for this GroupPlanHierarchyReturn.
     * 
     * @param endDate
     */
    @XmlElement(name = "returnend_date")
    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    /**
     * Gets the oid value for this GroupPlanHierarchyReturn.
     * 
     * @return oid
     */
    public String getOid() {
        return oid;
    }

    /**
     * Sets the oid value for this GroupPlanHierarchyReturn.
     * 
     * @param oid
     */
    @XmlElement(name = "return_oid")
    public void setOid(String oid) {
        this.oid = oid;
    }

    /**
     * Gets the companyCode value for this GroupPlanHierarchyReturn.
     * 
     * @return companyCode
     */
    public String getCompanyCode() {
        return companyCode;
    }

    /**
     * Sets the companyCode value for this GroupPlanHierarchyReturn.
     * 
     * @param companyCode
     */
    @XmlElement(name = "returncmpny_code")
    public void setCompanyCode(String companyCode) {
        this.companyCode = companyCode;
    }

    /**
     * Gets the code value for this GroupPlanHierarchyReturn.
     * 
     * @return code
     */
    public String getCode() {
        return code;
    }

    /**
     * Sets the code value for this GroupPlanHierarchyReturn.
     * 
     * @param code
     */
    @XmlElement(name = "returncode")
    public void setCode(String code) {
        this.code = code;
    }

    /**
     * Gets the statutoryCompany value for this GroupPlanHierarchyReturn.
     * 
     * @return statutoryCompany
     */
    public String getStatutoryCompany() {
        return statutoryCompany;
    }

    /**
     * Sets the statutoryCompany value for this GroupPlanHierarchyReturn.
     * 
     * @param statutoryCompany
     */
    @XmlElement(name = "returnstatutory_company")
    public void setStatutoryCompany(String statutoryCompany) {
        this.statutoryCompany = statutoryCompany;
    }

    /**
     * Gets the groupPlanHierStatus value for this GroupPlanHierarchyReturn.
     * 
     * @return groupPlanHierStatus
     */
    public String getGroupPlanHierStatus() {
        return groupPlanHierStatus;
    }

    /**
     * Sets the groupPlanHierStatus value for this GroupPlanHierarchyReturn.
     * 
     * @param groupPlanHierStatus
     */
    @XmlElement(name = "gRPHierStatus")
    public void setGroupPlanHierStatus(String groupPlanHierStatus) {
        this.groupPlanHierStatus = groupPlanHierStatus;
    }

    /**
     * Gets the parent value for this GroupPlanHierarchyReturn.
     * 
     * @return parent
     */
    public String getParent() {
        return parent;
    }

    /**
     * Sets the parent value for this GroupPlanHierarchyReturn.
     * 
     * @param parent
     */
    public void setParent(String parent) {
        this.parent = parent;
    }

    /**
     * Gets the parentDisplay value for this GroupPlanHierarchyReturn.
     * 
     * @return parentDisplay
     */
    public String getParentDisplay() {
        return parentDisplay;
    }

    /**
     * Sets the parentDisplay value for this GroupPlanHierarchyReturn.
     * 
     * @param parentDisplay
     */
    public void setParentDisplay(String parentDisplay) {
        this.parentDisplay = parentDisplay;
    }

    /**
     * Gets the parentImage value for this GroupPlanHierarchyReturn.
     * 
     * @return parentImage
     */
    public String getParentImage() {
        return parentImage;
    }

    /**
     * Sets the parentImage value for this GroupPlanHierarchyReturn.
     * 
     * @param parentImage
     */
    public void setParentImage(String parentImage) {
        this.parentImage = parentImage;
    }
    
    /**
     * Gets the error_message value for this GroupPlanHierarchyReturn.
     * 
     * @return error_message
     */
    public String getError_message() {
        return error_message;
    }


    /**
     * Sets the error_message value for this GroupPlanHierarchyReturn.
     * 
     * @param error_message
     */
    public void setError_message(String error_message) {
        this.error_message = error_message;
    }
    
    /**
     * Gets the moreIndicator value for this GroupPlanHierarchyReturn.
     * 
     * @return moreIndicator
     */
    public String getMoreIndicator() {
        return moreIndicator;
    }

    /**
     * Sets the moreIndicator value for this GroupPlanHierarchyReturn.
     * 
     * @param moreIndicator
     */
    public void setMoreIndicator(String moreIndicator) {
        this.moreIndicator = moreIndicator;
    }

    /**
     * Gets the companyHierList value for this GroupPlanHierarchyReturn.
     * 
     * @return companyHierList
     */
    public GroupPlanHierarchyCompanyHier[] getCompanyHierList() {
        return companyHierList;
    }


    /**
     * Sets the companyHierList value for this GroupPlanHierarchyReturn.
     * 
     * @param companyHierList
     */
    @XmlElementWrapper(name = "CompanyHierList")
    @XmlElement(name = "CompHier")
    public void setCompanyHierList(GroupPlanHierarchyCompanyHier[] companyHierList) {
        this.companyHierList = companyHierList;
    }

    /**
     * Gets the returnHierList value for this GroupPlanHierarchyReturn.
     * 
     * @return returnHierList
     */
    public GroupPlanHierarchyReturnHierarchy[] getReturnHierList() {
        return returnHierList;
    }

    /**
     * Sets the returnHierList value for this GroupPlanHierarchyReturn.
     * 
     * @param returnHierList
     */
    @XmlElement(name = "ReturnHier")
    public void setReturnHierList(GroupPlanHierarchyReturnHierarchy[] returnHierList) {
        this.returnHierList = returnHierList;
    }

    public GroupPlanHierarchyReturnHierarchy getReturnHierList(int i) {
        return this.returnHierList[i];
    }

    public void setReturnHierList(int i, GroupPlanHierarchyReturnHierarchy _value) {
        this.returnHierList[i] = _value;
    }

    /**
     * Gets the returnExpandedHier value for this GroupPlanHierarchyReturn.
     * 
     * @return returnExpandedHier
     */
    public GroupPlanHierarchyExpandedHier getReturnExpandedHier() {
        return returnExpandedHier;
    }

    /**
     * Sets the returnExpandedHier value for this GroupPlanHierarchyReturn.
     * 
     * @param returnExpandedHier
     */
    @XmlElement(name = "ReturnExpandedHier")
    public void setReturnExpandedHier(GroupPlanHierarchyExpandedHier returnExpandedHier) {
        this.returnExpandedHier = returnExpandedHier;
    }

    /**
     * Gets the updatedSourceHierList value for this GroupPlanHierarchyReturn.
     * 
     * @return updatedSourceHierList
     */
    public GroupPlanHierarchyUpdatedSourceHierarchy[] getUpdatedSourceHierList() {
        return updatedSourceHierList;
    }


    /**
     * Sets the updatedSourceHierList value for this GroupPlanHierarchyReturn.
     * 
     * @param updatedSourceHierList
     */
    @XmlElementWrapper(name = "UpdatedSource")
    @XmlElement(name = "ReturnHier")
    public void setUpdatedSourceHierList(GroupPlanHierarchyUpdatedSourceHierarchy[] updatedSourceHierList) {
        this.updatedSourceHierList = updatedSourceHierList;
    }

    /**
     * Gets the updatedTargetHierList value for this GroupPlanHierarchyReturn.
     * 
     * @return updatedTargetHierList
     */
    public GroupPlanHierarchyUpdatedTargetHierarchy[] getUpdatedTargetHierList() {
        return updatedTargetHierList;
    }

    /**
     * Sets the updatedTargetHierList value for this GroupPlanHierarchyReturn.
     * 
     * @param updatedTargetHierList
     */
    @XmlElementWrapper(name = "UpdatedTargetHier")
    @XmlElement(name = "ReturnHier")
    public void setUpdatedTargetHierList(GroupPlanHierarchyUpdatedTargetHierarchy[] updatedTargetHierList) {
        this.updatedTargetHierList = updatedTargetHierList;
    }
    
    /**
     * Gets the errors value for this GroupPlanHierarchyReturn.
     * 
     * @return errors
     */
    public GroupPlanHierarchyReturnError[] getErrors() {
        return errors;
    }

    /**
     * Sets the errors value for this GroupPlanHierarchyReturn.
     * 
     * @param errors
     */
    @XmlElement(name = "Errors")
    public void setErrors(GroupPlanHierarchyReturnError[] errors) {
        this.errors = errors;
    }

    public GroupPlanHierarchyReturnError getErrors(int i) {
        return this.errors[i];
    }

    public void setErrors(int i, GroupPlanHierarchyReturnError _value) {
        this.errors[i] = _value;
    }

    private Object __equalsCalc = null;
    public synchronized boolean equals(Object obj) {
        if (!(obj instanceof GroupPlanHierarchyReturn)) return false;
        GroupPlanHierarchyReturn other = (GroupPlanHierarchyReturn) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.idntfr==null && other.getIdntfr()==null) || 
             (this.idntfr!=null &&
              this.idntfr.equals(other.getIdntfr()))) &&
            ((this.label==null && other.getLabel()==null) || 
             (this.label!=null &&
              this.label.equals(other.getLabel()))) &&
            ((this.startDate==null && other.getStartDate()==null) || 
             (this.startDate!=null &&
              this.startDate.equals(other.getStartDate()))) &&
            ((this.endDate==null && other.getEndDate()==null) || 
             (this.endDate!=null &&
              this.endDate.equals(other.getEndDate()))) &&
            ((this.oid==null && other.getOid()==null) || 
             (this.oid!=null &&
              this.oid.equals(other.getOid()))) &&
            ((this.companyCode==null && other.getCompanyCode()==null) || 
             (this.companyCode!=null &&
              this.companyCode.equals(other.getCompanyCode()))) &&
            ((this.code==null && other.getCode()==null) || 
             (this.code!=null &&
              this.code.equals(other.getCode()))) &&
            ((this.statutoryCompany==null && other.getStatutoryCompany()==null) || 
             (this.statutoryCompany!=null &&
              this.statutoryCompany.equals(other.getStatutoryCompany()))) &&
            ((this.groupPlanHierStatus==null && other.getGroupPlanHierStatus()==null) || 
             (this.groupPlanHierStatus!=null &&
              this.groupPlanHierStatus.equals(other.getGroupPlanHierStatus()))) &&
            ((this.parent==null && other.getParent()==null) || 
             (this.parent!=null &&
              this.parent.equals(other.getParent()))) &&
            ((this.parentDisplay==null && other.getParentDisplay()==null) || 
             (this.parentDisplay!=null &&
              this.parentDisplay.equals(other.getParentDisplay()))) &&
            ((this.parentImage==null && other.getParentImage()==null) || 
             (this.parentImage!=null &&
              this.parentImage.equals(other.getParentImage()))) &&
            ((this.error_message==null && other.getError_message()==null) || 
             (this.error_message!=null &&
              this.error_message.equals(other.getError_message()))) &&
            ((this.moreIndicator==null && other.getMoreIndicator()==null) || 
             (this.moreIndicator!=null &&
              this.moreIndicator.equals(other.getMoreIndicator()))) &&
            ((this.companyHierList==null && other.getCompanyHierList()==null) || 
             (this.companyHierList!=null &&
              java.util.Arrays.equals(this.companyHierList, other.getCompanyHierList()))) &&
            ((this.returnHierList==null && other.getReturnHierList()==null) || 
             (this.returnHierList!=null &&
              java.util.Arrays.equals(this.returnHierList, other.getReturnHierList()))) &&
            ((this.returnExpandedHier==null && other.getReturnExpandedHier()==null) || 
             (this.returnExpandedHier!=null &&
              this.returnExpandedHier.equals(other.getReturnExpandedHier()))) &&
            ((this.updatedSourceHierList==null && other.getUpdatedSourceHierList()==null) || 
             (this.updatedSourceHierList!=null &&
              java.util.Arrays.equals(this.updatedSourceHierList, other.getUpdatedSourceHierList()))) &&
            ((this.updatedTargetHierList==null && other.getUpdatedTargetHierList()==null) || 
             (this.updatedTargetHierList!=null &&
              java.util.Arrays.equals(this.updatedTargetHierList, other.getUpdatedTargetHierList()))) &&
            ((this.errors==null && other.getErrors()==null) || 
            (this.errors!=null &&
              java.util.Arrays.equals(this.errors, other.getErrors())));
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
        if (getIdntfr() != null) {
            _hashCode += getIdntfr().hashCode();
        }
        if (getLabel() != null) {
            _hashCode += getLabel().hashCode();
        }
        if (getStartDate() != null) {
            _hashCode += getStartDate().hashCode();
        }
        if (getEndDate() != null) {
            _hashCode += getEndDate().hashCode();
        }
        if (getOid() != null) {
            _hashCode += getOid().hashCode();
        }
        if (getCompanyCode() != null) {
            _hashCode += getCompanyCode().hashCode();
        }
        if (getCode() != null) {
            _hashCode += getCode().hashCode();
        }
        if (getStatutoryCompany() != null) {
            _hashCode += getStatutoryCompany().hashCode();
        }
        if (getGroupPlanHierStatus() != null) {
            _hashCode += getGroupPlanHierStatus().hashCode();
        }
        if (getParent() != null) {
            _hashCode += getParent().hashCode();
        }
        if (getParentDisplay() != null) {
            _hashCode += getParentDisplay().hashCode();
        }
        if (getParentImage() != null) {
            _hashCode += getParentImage().hashCode();
        }
        if (getError_message() != null) {
            _hashCode += getError_message().hashCode();
        }
        if (getMoreIndicator() != null) {
            _hashCode += getMoreIndicator().hashCode();
        }
        if (getCompanyHierList() != null) {
            for (int i=0;
                 i<Array.getLength(getCompanyHierList());
                 i++) {
                Object obj = Array.get(getCompanyHierList(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getReturnHierList() != null) {
            for (int i=0;
                 i<Array.getLength(getReturnHierList());
                 i++) {
                Object obj = Array.get(getReturnHierList(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getReturnExpandedHier() != null) {
            _hashCode += getReturnExpandedHier().hashCode();
        }
        if (getUpdatedSourceHierList() != null) {
            for (int i=0;
                 i<Array.getLength(getUpdatedSourceHierList());
                 i++) {
                Object obj = Array.get(getUpdatedSourceHierList(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getUpdatedTargetHierList() != null) {
            for (int i=0;
                 i<Array.getLength(getUpdatedTargetHierList());
                 i++) {
                Object obj = Array.get(getUpdatedTargetHierList(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getErrors() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getErrors());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getErrors(), i);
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
//        new org.apache.axis.description.TypeDesc(GroupPlanHierarchyReturn.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>TXLife>TXLifeResponse>GRPHierReturn"));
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
//        elemField.setFieldName("groupPlanHierStatus");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "gRPHierStatus"));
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
