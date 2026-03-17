package com.csc.fsg.life.bw.formulabuilder.bo;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

/*Modifications: T0180, ENH1281 */

@XmlRootElement(name = "SourceInfo")
public class FormulaBuilderInfo  implements java.io.Serializable {
    private String sourceInfoDate;
    private String sourceInfoOid;
    private String sourceInfoName;
    private String sourceInfoId;
    private String sourceInfoFirst;
    private String sourceInfoLast;
    private String disableSearch;
    private SourceInfoCode sourceInfoCode;
    private String sourceInfoTarget;
    private SourceInfoTypes types;
   // when navigated from create formula of Plan Maintenance page
    private String planOid;
    private Formula formula;
    private String domainType;
    private String domain;
    private String item;
    
	public FormulaBuilderInfo() {
    }

    /**
     * Gets the sourceInfoDate value for this FormulaBuilderInfo.
     * 
     * @return sourceInfoDate
     */
    public String getSourceInfoDate() {
        return sourceInfoDate;
    }

    /**
     * Sets the sourceInfoDate value for this FormulaBuilderInfo.
     * 
     * @param sourceInfoDate
     */
    public void setSourceInfoDate(String sourceInfoDate) {
        this.sourceInfoDate = sourceInfoDate;
    }
 
    /**
     * Gets the sourceInfoOid value for this FormulaBuilderInfo.
     * 
     * @return sourceInfoOid
     */
    public String getSourceInfoOid() {
        return sourceInfoOid;
    }

    /**
     * Sets the sourceInfoOid value for this FormulaBuilderInfo.
     * 
     * @param sourceInfoOid
     */
    public void setSourceInfoOid(String sourceInfoOid) {
        this.sourceInfoOid = sourceInfoOid;
    }

    /**
     * Gets the sourceInfoName value for this FormulaBuilderInfo.
     * 
     * @return sourceInfoName
     */
    public String getSourceInfoName() {
        return sourceInfoName;
    }

    /**
     * Sets the sourceInfoName value for this FormulaBuilderInfo.
     * 
     * @param sourceInfoName
     */
    public void setSourceInfoName(String sourceInfoName) {
        this.sourceInfoName = sourceInfoName;
    }

    /**
     * Gets the sourceInfoId value for this FormulaBuilderInfo.
     * 
     * @return sourceInfoId
     */
    public String getSourceInfoId() {
        return sourceInfoId;
    }

    /**
     * Sets the sourceInfoId value for this FormulaBuilderInfo.
     * 
     * @param sourceInfoId
     */
    public void setSourceInfoId(String sourceInfoId) {
        this.sourceInfoId = sourceInfoId;
    }

    /**
     * Gets the sourceInfoFirst value for this FormulaBuilderInfo.
     * 
     * @return sourceInfoFirst
     */
    public String getSourceInfoFirst() {
        return sourceInfoFirst;
    }

    /**
     * Sets the sourceInfoFirst value for this FormulaBuilderInfo.
     * 
     * @param sourceInfoFirst
     */
    public void setSourceInfoFirst(String sourceInfoFirst) {
        this.sourceInfoFirst = sourceInfoFirst;
    }

    /**
     * Gets the sourceInfoLast value for this FormulaBuilderInfo.
     * 
     * @return sourceInfoLast
     */
    public String getSourceInfoLast() {
        return sourceInfoLast;
    }

    /**
     * Sets the sourceInfoLast value for this FormulaBuilderInfo.
     * 
     * @param sourceInfoLast
     */
    public void setSourceInfoLast(String sourceInfoLast) {
        this.sourceInfoLast = sourceInfoLast;
    }

    /**
	 * @return the disableSearch
	 */
	public String getDisableSearch() {
		return disableSearch;
	}

	 /**
     * Gets the sourceInfoCode value for this FormulaBuilderInfo.
     * 
     * @return sourceInfoCode
     */
    public SourceInfoCode getSourceInfoCode() {
        return sourceInfoCode;
    }

    /**
     * Sets the sourceInfoCode value for this FormulaBuilderInfo.
     * 
     * @param sourceInfoCode
     */
    @XmlElement(name = "SourceInfoCode")
    public void setSourceInfoCode(SourceInfoCode sourceInfoCode) {
        this.sourceInfoCode = sourceInfoCode;
    }
    
	/**
	 * @param enableSearch the enableSearch to set
	 */
	public void setDisableSearch(String disableSearch) {
		this.disableSearch = disableSearch;
	}

	/**
	 * @return the sourceInfoTarget
	 */
	public String getSourceInfoTarget() {
		return sourceInfoTarget;
	}

	/**
	 * @param sourceInfoTarget the sourceInfoTarget to set
	 */
	public void setSourceInfoTarget(String sourceInfoTarget) {
		this.sourceInfoTarget = sourceInfoTarget;
	}
	
	/**
     * Gets the types value for this FormulaBuilderInfo.
     * 
     * @return types
     */
    public SourceInfoTypes getTypes() {
        return types;
    }

    /**
     * Sets the types value for this FormulaBuilderInfo.
     * 
     * @param types
     */
    @XmlElement(name = "Types")
    public void setTypes(SourceInfoTypes types) {
        this.types = types;
    }

	/**
	 * @return the formula
	 */
	public Formula getFormula() {
		return formula;
	}

	/**
	 * @param formula the formula to set
	 */	
	@XmlElement(name = "Formula")
	public void setFormula(Formula formula) {
		this.formula = formula;
	}	

	/**
	 * @return the planOid
	 */
	public String getPlanOid() {
		return planOid;
	}

	/**
	 * @param planOid the planOid to set
	 */
	public void setPlanOid(String planOid) {
		this.planOid = planOid;
	}
	
	
	

	/**
	 * @return the domainType
	 */
	public String getDomainType() {
		return domainType;
	}

	/**
	 * @param domainType the domainType to set
	 */
	public void setDomainType(String domainType) {
		this.domainType = domainType;
	}

	/**
	 * @return the domain
	 */
	public String getDomain() {
		return domain;
	}

	/**
	 * @param domain the domain to set
	 */
	public void setDomain(String domain) {
		this.domain = domain;
	}

	/**
	 * @return the item
	 */
	public String getItem() {
		return item;
	}

	/**
	 * @param item the item to set
	 */
	public void setItem(String item) {
		this.item = item;
	}




	private Object __equalsCalc = null;
    public synchronized boolean equals(Object obj) {
        if (!(obj instanceof FormulaBuilderInfo)) return false;
        FormulaBuilderInfo other = (FormulaBuilderInfo) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.sourceInfoDate==null && other.getSourceInfoDate()==null) || 
             (this.sourceInfoDate!=null &&
              this.sourceInfoDate.equals(other.getSourceInfoDate()))) &&
            ((this.sourceInfoOid==null && other.getSourceInfoOid()==null) || 
             (this.sourceInfoOid!=null &&
              this.sourceInfoOid.equals(other.getSourceInfoOid()))) &&
            ((this.sourceInfoName==null && other.getSourceInfoName()==null) || 
             (this.sourceInfoName!=null &&
              this.sourceInfoName.equals(other.getSourceInfoName()))) &&
            ((this.sourceInfoId==null && other.getSourceInfoId()==null) || 
             (this.sourceInfoId!=null &&
              this.sourceInfoId.equals(other.getSourceInfoId()))) &&
            ((this.sourceInfoFirst==null && other.getSourceInfoFirst()==null) || 
             (this.sourceInfoFirst!=null &&
              this.sourceInfoFirst.equals(other.getSourceInfoFirst()))) &&
            ((this.sourceInfoLast==null && other.getSourceInfoLast()==null) || 
             (this.sourceInfoLast!=null &&
              this.sourceInfoLast.equals(other.getSourceInfoLast())))&&
            ((this.sourceInfoCode==null && other.getSourceInfoCode()==null) || 
             (this.sourceInfoCode!=null &&
              this.sourceInfoCode.equals(other.getSourceInfoCode())))&&
            ((this.sourceInfoTarget==null && other.getSourceInfoTarget()==null) || 
             (this.sourceInfoTarget!=null &&
              this.sourceInfoTarget.equals(other.getSourceInfoTarget())))&&
            ((this.types==null && other.getTypes()==null) || 
             (this.types!=null &&
              this.types.equals(other.getTypes())))&&
            ((this.domainType==null && other.getDomainType()==null) || 
             (this.domainType!=null &&
              this.domainType.equals(other.getDomainType())))&&
              ((this.domain==null && other.getDomain()==null) || 
              (this.domain!=null &&
               this.domain.equals(other.getItem())))&& 
               ((this.item==null && other.getItem()==null) || 
               (this.item!=null &&
                this.item.equals(other.getItem())))&&  
            ((this.formula==null && other.getFormula()==null) || 
             (this.formula!=null &&
              this.formula.equals(other.getFormula())));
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
        if (getSourceInfoDate() != null) {
            _hashCode += getSourceInfoDate().hashCode();
        }
        if (getSourceInfoOid() != null) {
            _hashCode += getSourceInfoOid().hashCode();
        }
        if (getSourceInfoName() != null) {
            _hashCode += getSourceInfoName().hashCode();
        }
        if (getSourceInfoId() != null) {
            _hashCode += getSourceInfoId().hashCode();
        }
        if (getSourceInfoFirst() != null) {
            _hashCode += getSourceInfoFirst().hashCode();
        }
        if (getSourceInfoLast() != null) {
            _hashCode += getSourceInfoLast().hashCode();
        }
        if (getSourceInfoCode() != null) {
            _hashCode += getSourceInfoCode().hashCode();
        }
        if (getSourceInfoTarget() != null) {
            _hashCode += getSourceInfoTarget().hashCode();
        }
        if (getTypes() != null) {
            _hashCode += getTypes().hashCode();
        }
        if (getFormula() != null) {
            
        	_hashCode += getFormula().hashCode();
           
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(FormulaBuilderInfo.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>TXLife>TXLifeRequest>SourceInfo"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoDate");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoDate"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoOid");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoOid"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoName");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoName"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoId");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoId"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoFirst");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoFirst"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoLast");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoLast"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoCode");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "SourceInfoCode"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeRequest>SourceInfo>SourceInfoCode"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoTarget");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoTarget"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("types");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "Types"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeRequest>SourceInfo>Types"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("formula");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "Formula"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", "formula"));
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
