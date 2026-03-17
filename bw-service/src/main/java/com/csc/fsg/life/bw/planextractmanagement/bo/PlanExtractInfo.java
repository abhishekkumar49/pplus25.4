package com.csc.fsg.life.bw.planextractmanagement.bo;

import java.lang.reflect.Array;
import java.util.List;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;

/*Modifications: T0180, ENH1281 */

@XmlRootElement(name = "SourceInfo")
public class PlanExtractInfo  implements java.io.Serializable {
  
	private String sourceInfoDate;
    private String[] sourceInfoOid;
    private String sourceInfoTarget;
    private String sourceInfoID;
    private String sourceInfoName;
    private String periodType;
    private String frequencyType;
    private String frequency;
    private String effectiveDate;
    private String frequencyFactor;
    private String batchInd;
    private String sourceInfoFirst;
    private String sourceInfoLast;
    private List<PlanExtractSourceInfoUpdateList> sourceInfoUpdateList;
    private String groupIdName; 
    private int transactionMode;
    private boolean enablePlanInclusion;
    private boolean diasbleOtherExtractTabs;
    private SourceGeneration[] sourceGeneration;
    private String sourceInfoId;
    private SourceInfoAdd[] sourceInfoAdd;
    public static final int ADD = 1;
    public static final int DELETE = 2;
    private String sourceInfoTermination;

    public PlanExtractInfo() {
    	// Set Default values
    	sourceInfoDate = "20110607";
    }

    /**
     * Gets the sourceInfoDate value for this PlanExtractInfo.
     * 
     * @return sourceInfoDate
     */
    public String getSourceInfoDate() {
    	return sourceInfoDate;
    }


    /**
     * Sets the sourceInfoDate value for this PlanExtractInfo.
     * 
     * @param sourceInfoDate
     */
    public void setSourceInfoDate(String sourceInfoDate) {
        this.sourceInfoDate = sourceInfoDate;
    }


    /**
     * Gets the sourceInfoOid value for this PlanExtractInfo.
     * 
     * @return sourceInfoOid
     */
    public String[] getSourceInfoOid() {
        return sourceInfoOid;
    }


    /**
     * Sets the sourceInfoOid value for this PlanExtractInfo.
     * 
     * @param sourceInfoOid
     */
    public void setSourceInfoOid(String[] sourceInfoOid) {
        this.sourceInfoOid = sourceInfoOid;
    }
   

    public String getSourceInfoOid(int i) {
        return this.sourceInfoOid[i];
    }

    public void setSourceInfoOid(int i, String _value) {
        this.sourceInfoOid[i] = _value;
    }

    /**
     * Gets the sourceInfoTarget value for this PlanExtractInfo.
     * 
     * @return sourceInfoTarget
     */
    public String getSourceInfoTarget() {
        return sourceInfoTarget;
    }


    /**
     * Sets the sourceInfoTarget value for this PlanExtractInfo.
     * 
     * @param sourceInfoTarget
     */
    public void setSourceInfoTarget(String sourceInfoTarget) {
        this.sourceInfoTarget = sourceInfoTarget;
    }


    /**
     * Gets the sourceInfoID value for this PlanExtractInfo.
     * 
     * @return sourceInfoID
     */
    public String getSourceInfoID() {
        return sourceInfoID;
    }


    /**
     * Sets the sourceInfoID value for this PlanExtractInfo.
     * 
     * @param sourceInfoID
     */
    public void setSourceInfoID(String sourceInfoID) {
        this.sourceInfoID = sourceInfoID;
    }


    /**
     * Gets the sourceInfoName value for this PlanExtractInfo.
     * 
     * @return sourceInfoName
     */
    public String getSourceInfoName() {
        return sourceInfoName;
    }


    /**
     * Sets the sourceInfoName value for this PlanExtractInfo.
     * 
     * @param sourceInfoName
     */
    public void setSourceInfoName(String sourceInfoName) {
        this.sourceInfoName = sourceInfoName;
    }


    /**
	 * @return the periodType
	 */
	public String getPeriodType() {
		return periodType;
	}

	/**
	 * @param periodType the periodType to set
	 */
	public void setPeriodType(String periodType) {
		this.periodType = periodType;
	}

	/**
     * Gets the frequencyType value for this PlanExtractInfo.
     * 
     * @return frequencyType
     */
    public String getFrequencyType() {
        return frequencyType;
    }


    /**
     * Sets the frequencyType value for this PlanExtractInfo.
     * 
     * @param frequencyType
     */
    public void setFrequencyType(String frequencyType) {
        this.frequencyType = frequencyType;
    }


    /**
     * Gets the frequency value for this PlanExtractInfo.
     * 
     * @return frequency
     */
    public String getFrequency() {
        return frequency;
    }


    /**
     * Sets the frequency value for this PlanExtractInfo.
     * 
     * @param frequency
     */
    public void setFrequency(String frequency) {
        this.frequency = frequency;
    }


    /**
     * Gets the effectiveDate value for this PlanExtractInfo.
     * 
     * @return effectiveDate
     */
    public String getEffectiveDate() {
        return effectiveDate;
    }


    /**
     * Sets the effectiveDate value for this PlanExtractInfo.
     * 
     * @param effectiveDate
     */
    public void setEffectiveDate(String effectiveDate) {
        this.effectiveDate = effectiveDate;
    }


    /**
     * Gets the frequencyFactor value for this PlanExtractInfo.
     * 
     * @return frequencyFactor
     */
    public String getFrequencyFactor() {
        return frequencyFactor;
    }


    /**
     * Sets the frequencyFactor value for this PlanExtractInfo.
     * 
     * @param frequencyFactor
     */
    public void setFrequencyFactor(String frequencyFactor) {
        this.frequencyFactor = frequencyFactor;
    }


    /**
     * Gets the batchInd value for this PlanExtractInfo.
     * 
     * @return batchInd
     */
    public String getBatchInd() {
        return batchInd;
    }


    /**
     * Sets the batchInd value for this PlanExtractInfo.
     * 
     * @param batchInd
     */
    public void setBatchInd(String batchInd) {
        this.batchInd = batchInd;
    }


    /**
     * Gets the sourceInfoFirst value for this PlanExtractInfo.
     * 
     * @return sourceInfoFirst
     */
    public String getSourceInfoFirst() {
        return sourceInfoFirst;
    }


    /**
     * Sets the sourceInfoFirst value for this PlanExtractInfo.
     * 
     * @param sourceInfoFirst
     */
    public void setSourceInfoFirst(String sourceInfoFirst) {
        this.sourceInfoFirst = sourceInfoFirst;
    }


    /**
     * Gets the sourceInfoLast value for this PlanExtractInfo.
     * 
     * @return sourceInfoLast
     */
    public String getSourceInfoLast() {
        return sourceInfoLast;
    }


    /**
     * Sets the sourceInfoLast value for this PlanExtractInfo.
     * 
     * @param sourceInfoLast
     */
    public void setSourceInfoLast(String sourceInfoLast) {
        this.sourceInfoLast = sourceInfoLast;
    }


    /**
     * Gets the sourceInfoUpdateList value for this PlanExtractInfo.
     * 
     * @return sourceInfoUpdateList
     */
    
    public List<PlanExtractSourceInfoUpdateList> getSourceInfoUpdateList() {
        return sourceInfoUpdateList;
    }


    /**
     * Sets the sourceInfoUpdateList value for this PlanExtractInfo.
     * 
     * @param sourceInfoUpdateList
     */
    @XmlElementWrapper(name = "SourceInfoUpdateList")
	@XmlElement(name = "UpdateItem")
    public void setSourceInfoUpdateList(List<PlanExtractSourceInfoUpdateList> sourceInfoUpdateList) {
        this.sourceInfoUpdateList = sourceInfoUpdateList;
    }

    /**
	 * @param groupIdName the groupIdName to set
	 */
	public void setGroupIdName(String groupIdName) {
		this.groupIdName = groupIdName;
	}

	/**
	 * @return the groupIdName
	 */
	public String getGroupIdName() {
		return groupIdName;
	}

	/**
	 * @return the transactionMode
	 */
	public int getTransactionMode() {
		return transactionMode;
	}

	/**
	 * @param transactionMode the transactionMode to set
	 */
	public void setTransactionMode(int transactionMode) {
		this.transactionMode = transactionMode;
	}

	/**
	 * @return the enablePlanInclusion
	 */
	public boolean isEnablePlanInclusion() {
		return enablePlanInclusion;
	}

	/**
	 * @param enablePlanInclusion the enablePlanInclusion to set
	 */
	@XmlTransient
	public void setEnablePlanInclusion(boolean enablePlanInclusion) {
		this.enablePlanInclusion = enablePlanInclusion;
	}

	/**
	 * @return the diasbleOtherExtractTabs
	 */
	public boolean isDiasbleOtherExtractTabs() {
		return diasbleOtherExtractTabs;
	}

	/**
	 * @param diasbleOtherExtractTabs the diasbleOtherExtractTabs to set
	 */
	@XmlTransient
	public void setDiasbleOtherExtractTabs(boolean diasbleOtherExtractTabs) {
		this.diasbleOtherExtractTabs = diasbleOtherExtractTabs;
	}

	/**
	 * @return the sourceInfoId
	 */
	public String getSourceInfoId() {
		return sourceInfoId;
	}

	/**
	 * @param sourceInfoId the sourceInfoId to set
	 */
	public void setSourceInfoId(String sourceInfoId) {
		this.sourceInfoId = sourceInfoId;
	}

	 /**
     * Gets the sourceInfoAdd value for this PlanExtractInfo.
     * 
     * @return sourceInfoAdd
     */
	@XmlElement(name = "SourceInfoAdd")
    public SourceInfoAdd[] getSourceInfoAdd() {
        return sourceInfoAdd;
    }


    /**
     * Sets the sourceInfoAdd value for this PlanExtractInfo.
     * 
     * @param sourceInfoAdd
     */
    public void setSourceInfoAdd(SourceInfoAdd[] sourceInfoAdd) {
        this.sourceInfoAdd = sourceInfoAdd;
    }

    public SourceInfoAdd getSourceInfoAdd(int i) {
        return this.sourceInfoAdd[i];
    }

    public void setSourceInfoAdd(int i, SourceInfoAdd _value) {
        this.sourceInfoAdd[i] = _value;
    }

    /**
     * Gets the sourceGeneration value for this PlanExtractInfo.
     * 
     * @return sourceGeneration
     */
    public SourceGeneration[] getSourceGeneration() {
        return sourceGeneration;
    }


    /**
     * Sets the sourceGeneration value for this PlanExtractInfo.
     * 
     * @param sourceGeneration
     */
    public void setSourceGeneration(SourceGeneration[] sourceGeneration) {
        this.sourceGeneration = sourceGeneration;
    }

    public SourceGeneration getSourceGeneration(int i) {
        return this.sourceGeneration[i];
    }

    public void setSourceGeneration(int i, SourceGeneration _value) {
        this.sourceGeneration[i] = _value;
    }
	/**
	 * @return the sourceInfoTermination
	 */
	public String getSourceInfoTermination() {
		return sourceInfoTermination;
	}

	/**
	 * @param sourceInfoTermination the sourceInfoTermination to set
	 */
	public void setSourceInfoTermination(String sourceInfoTermination) {
		this.sourceInfoTermination = sourceInfoTermination;
	}
	private Object __equalsCalc = null;
    public synchronized boolean equals(Object obj) {
        if (!(obj instanceof PlanExtractInfo)) return false;
        PlanExtractInfo other = (PlanExtractInfo) obj;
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
               java.util.Arrays.equals(this.sourceInfoOid, other.getSourceInfoOid()))) &&
            ((this.sourceInfoTarget==null && other.getSourceInfoTarget()==null) || 
             (this.sourceInfoTarget!=null &&
              this.sourceInfoTarget.equals(other.getSourceInfoTarget()))) &&
            ((this.sourceInfoID==null && other.getSourceInfoID()==null) || 
             (this.sourceInfoID!=null &&
              this.sourceInfoID.equals(other.getSourceInfoID()))) &&
            ((this.sourceInfoName==null && other.getSourceInfoName()==null) || 
             (this.sourceInfoName!=null &&
              this.sourceInfoName.equals(other.getSourceInfoName()))) &&
            ((this.periodType==null && other.getPeriodType()==null) || 
             (this.periodType!=null &&
              this.periodType.equals(other.getPeriodType()))) &&
            ((this.frequencyType==null && other.getFrequencyType()==null) || 
             (this.frequencyType!=null &&
              this.frequencyType.equals(other.getFrequencyType()))) &&
            ((this.frequency==null && other.getFrequency()==null) || 
             (this.frequency!=null &&
              this.frequency.equals(other.getFrequency()))) &&
            ((this.effectiveDate==null && other.getEffectiveDate()==null) || 
             (this.effectiveDate!=null &&
              this.effectiveDate.equals(other.getEffectiveDate()))) &&
            ((this.frequencyFactor==null && other.getFrequencyFactor()==null) || 
             (this.frequencyFactor!=null &&
              this.frequencyFactor.equals(other.getFrequencyFactor()))) &&
            ((this.batchInd==null && other.getBatchInd()==null) || 
             (this.batchInd!=null &&
              this.batchInd.equals(other.getBatchInd()))) &&
            ((this.sourceInfoFirst==null && other.getSourceInfoFirst()==null) || 
             (this.sourceInfoFirst!=null &&
              this.sourceInfoFirst.equals(other.getSourceInfoFirst()))) &&
            ((this.sourceInfoLast==null && other.getSourceInfoLast()==null) || 
             (this.sourceInfoLast!=null &&
              this.sourceInfoLast.equals(other.getSourceInfoLast()))) &&
            ((this.sourceInfoUpdateList==null && other.getSourceInfoUpdateList()==null) || 
             (this.sourceInfoUpdateList!=null &&
              this.sourceInfoUpdateList.equals(other.getSourceInfoUpdateList()))) &&
            ((this.sourceGeneration==null && other.getSourceGeneration()==null) || 
             (this.sourceGeneration!=null &&
              java.util.Arrays.equals(this.sourceGeneration, other.getSourceGeneration())))&&
            ((this.sourceInfoAdd==null && other.getSourceInfoAdd()==null) || 
             (this.sourceInfoAdd!=null &&
              java.util.Arrays.equals(this.sourceInfoAdd, other.getSourceInfoAdd())));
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
        if (getSourceInfoTarget() != null) {
            _hashCode += getSourceInfoTarget().hashCode();
        }
        if (getSourceInfoID() != null) {
            _hashCode += getSourceInfoID().hashCode();
        }
        if (getSourceInfoName() != null) {
            _hashCode += getSourceInfoName().hashCode();
        }
        if (getPeriodType() != null) {
            _hashCode += getPeriodType().hashCode();
        }
        if (getFrequencyType() != null) {
            _hashCode += getFrequencyType().hashCode();
        }
        if (getFrequency() != null) {
            _hashCode += getFrequency().hashCode();
        }
        if (getEffectiveDate() != null) {
            _hashCode += getEffectiveDate().hashCode();
        }
        if (getFrequencyFactor() != null) {
            _hashCode += getFrequencyFactor().hashCode();
        }
        if (getBatchInd() != null) {
            _hashCode += getBatchInd().hashCode();
        }
        if (getSourceInfoFirst() != null) {
            _hashCode += getSourceInfoFirst().hashCode();
        }
        if (getSourceInfoLast() != null) {
            _hashCode += getSourceInfoLast().hashCode();
        }
        if (getSourceInfoUpdateList() != null) {
            for (int i=0;
                 i<Array.getLength(getSourceInfoUpdateList());
                 i++) {
                Object obj = Array.get(getSourceInfoUpdateList(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getSourceGeneration() != null) {
            for (int i=0;
                 i<Array.getLength(getSourceGeneration());
                 i++) {
                Object obj = Array.get(getSourceGeneration(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getSourceInfoAdd() != null) {
            for (int i=0;
                 i<Array.getLength(getSourceInfoAdd());
                 i++) {
                Object obj = Array.get(getSourceInfoAdd(), i);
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
//        new org.apache.axis.description.TypeDesc(PlanExtractInfo.class, true);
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
//        elemField.setFieldName("sourceInfoTarget");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoTarget"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoID");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoID"));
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
//        elemField.setFieldName("periodType");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "periodType"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("frequencyType");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "frequencyType"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("frequency");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "frequency"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("effectiveDate");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "effectiveDate"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("frequencyFactor");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "frequencyFactor"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("batchInd");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "batchInd"));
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
//        elemField.setFieldName("sourceInfoUpdateList");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "SourceInfoUpdateList"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeRequest>SourceInfo>SourceInfoUpdateList>UpdateItem"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "UpdateItem"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoId");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoId"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceGeneration");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "SourceGeneration"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeRequest>SourceInfo>SourceGeneration"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoAdd");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "SourceInfoAdd"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeRequest>SourceInfo>SourceInfoAdd"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoTermination");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoTermination"));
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
