/*Modifications: T0180*/
package com.csc.fsg.life.bw.planextractmanagement.bo;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Date;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "TimingReturn")
public class PlanExtractTiming  implements java.io.Serializable {
    
	private String periodTypeValue;
    private PlanExtractPeriodType[] periodtypeData;
    private PlanExtractFrequencyType[] frequencyTypeData;
    private String frequencyTypeValue;
    private PlanExtractFrequencyData[] frequencyData;
    private String frequencyValue;
    private String effectiveDate;
    private String frequencyFactor;
    private String nextEffDate;
    private String batchInd;
    private String timingStatus;
    private Date startDate;
    private String timingTypeValue;
    private PlanExtractTimingType[] timingtypeData;

    /**
     * Gets the periodTypeValue value for this PlanExtractTiming.
     * 
     * @return periodTypeValue
     */
    public String getPeriodTypeValue() {
        return periodTypeValue;
    }

    /**
     * Sets the periodTypeValue value for this PlanExtractTiming.
     * 
     * @param periodTypeValue
     */
    public void setPeriodTypeValue(String periodTypeValue) {
        this.periodTypeValue = periodTypeValue;
    }

    /**
     * Gets the periodtypeData value for this PlanExtractTiming.
     * 
     * @return periodtypeData
     */
    public PlanExtractPeriodType[] getPeriodtypeData() {
        return periodtypeData;
    }

    /**
     * Sets the periodtypeData value for this PlanExtractTiming.
     * 
     * @param periodtypeData
     */
    @XmlElementWrapper(name = "PeriodTypeData")
    @XmlElement(name = "PeriodType")
    public void setPeriodtypeData(PlanExtractPeriodType[] periodtypeData) {
        this.periodtypeData = periodtypeData;
    }

    /**
     * Gets the frequencyTypeData value for this PlanExtractTiming.
     * 
     * @return frequencyTypeData
     */
    public PlanExtractFrequencyType[] getFrequencyTypeData() {
        return frequencyTypeData;
    }

    /**
     * Sets the frequencyTypeData value for this PlanExtractTiming.
     * 
     * @param frequencyTypeData
     */
    public void setFrequencyTypeData(PlanExtractFrequencyType[] frequencyTypeData) {
        this.frequencyTypeData = frequencyTypeData;
    }

    /**
     * Gets the frequencyTypeValue value for this PlanExtractTiming.
     * 
     * @return frequencyTypeValue
     */
    public String getFrequencyTypeValue() {
        return frequencyTypeValue;
    }

    /**
     * Sets the frequencyTypeValue value for this PlanExtractTiming.
     * 
     * @param frequencyTypeValue
     */
    public void setFrequencyTypeValue(String frequencyTypeValue) {
        this.frequencyTypeValue = frequencyTypeValue;
    }

    /**
     * Gets the frequencyData value for this PlanExtractTiming.
     * 
     * @return frequencyData
     */
    public PlanExtractFrequencyData[] getFrequencyData() {
        return frequencyData;
    }

    /**
     * Sets the frequencyData value for this PlanExtractTiming.
     * 
     * @param frequencyData
     */
    @XmlElementWrapper(name = "FrequencyData")
    @XmlElement(name = "Frequency")
    public void setFrequencyData(PlanExtractFrequencyData[] frequencyData) {
        this.frequencyData = frequencyData;
    }

    /**
     * Gets the frequencyValue value for this PlanExtractTiming.
     * 
     * @return frequencyValue
     */
    public String getFrequencyValue() {
        return frequencyValue;
    }

    /**
     * Sets the frequencyValue value for this PlanExtractTiming.
     * 
     * @param frequencyValue
     */
    public void setFrequencyValue(String frequencyValue) {
        this.frequencyValue = frequencyValue;
    }

    /**
     * Gets the effectiveDate value for this PlanExtractTiming.
     * 
     * @return effectiveDate
     */
    public String getEffectiveDate() {
        return effectiveDate;
    }

    /**
     * Sets the effectiveDate value for this PlanExtractTiming.
     * 
     * @param effectiveDate
     */
    public void setEffectiveDate(String effectiveDate) {
        this.effectiveDate = effectiveDate;
    }

    /**
     * Gets the frequencyFactor value for this PlanExtractTiming.
     * 
     * @return frequencyFactor
     */
    public String getFrequencyFactor() {
        return frequencyFactor;
    }

    /**
     * Sets the frequencyFactor value for this PlanExtractTiming.
     * 
     * @param frequencyFactor
     */
    public void setFrequencyFactor(String frequencyFactor) {
        this.frequencyFactor = frequencyFactor;
    }

    /**
     * Gets the nextEffDate value for this PlanExtractTiming.
     * 
     * @return nextEffDate
     */
    public String getNextEffDate() {
        return nextEffDate;
    }

    /**
     * Sets the nextEffDate value for this PlanExtractTiming.
     * 
     * @param nextEffDate
     */
    public void setNextEffDate(String nextEffDate) {
        this.nextEffDate = nextEffDate;
    }

    /**
     * Gets the batchInd value for this PlanExtractTiming.
     * 
     * @return batchInd
     */
    public String getBatchInd() {
        return batchInd;
    }

    /**
     * Sets the batchInd value for this PlanExtractTiming.
     * 
     * @param batchInd
     */
    public void setBatchInd(String batchInd) {
        this.batchInd = batchInd;
    }

    /**
     * Gets the timingStatus value for this PlanExtractTiming.
     * 
     * @return timingStatus
     */
    public String getTimingStatus() {
        return timingStatus;
    }

    /**
     * Sets the timingStatus value for this PlanExtractTiming.
     * 
     * @param timingStatus
     */
    public void setTimingStatus(String timingStatus) {
        this.timingStatus = timingStatus;
    }

    /**
     * Gets the startDate value for this PlanExtractTiming.
     * 
     * @return startDate
     */
	public Date getStartDate() {
		return startDate;
	}

	/**
     * Sets the startDate value for this PlanExtractTiming.
     * 
     * @param startDate
     */
	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}

	/**
     * Gets the timingTypeValue value for this PlanExtractTiming.
     * 
     * @return timingTypeValue
     */
	public String getTimingTypeValue() {
		return timingTypeValue;
	}

	/**
     * Sets the timingTypeValue value for this PlanExtractTiming.
     * 
     * @param timingTypeValue
     */
	public void setTimingTypeValue(String timingTypeValue) {
		this.timingTypeValue = timingTypeValue;
	}

	/**
     * Gets the timingtypeData value for this PlanExtractTiming.
     * 
     * @return timingtypeData
     */

	public PlanExtractTimingType[] getTimingtypeData() {
		return timingtypeData;
	}

	/**
     * Sets the timingtypeData value for this PlanExtractTiming.
     * 
     * @param timingtypeData
     */
	@XmlElementWrapper(name = "TimingtypeData")
	@XmlElement(name = "TimingType")
	public void setTimingtypeData(PlanExtractTimingType[] timingtypeData) {
		this.timingtypeData = timingtypeData;
	}

	private Object __equalsCalc = null;
    public synchronized boolean equals(Object obj) {
        if (!(obj instanceof PlanExtractTiming)) return false;
        PlanExtractTiming other = (PlanExtractTiming) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.periodTypeValue==null && other.getPeriodTypeValue()==null) || 
             (this.periodTypeValue!=null &&
              this.periodTypeValue.equals(other.getPeriodTypeValue()))) &&
            ((this.periodtypeData==null && other.getPeriodtypeData()==null) || 
             (this.periodtypeData!=null &&
              Arrays.equals(this.periodtypeData, other.getPeriodtypeData()))) &&
            ((this.frequencyTypeData==null && other.getFrequencyTypeData()==null) || 
             (this.frequencyTypeData!=null &&
              Arrays.equals(this.frequencyTypeData, other.getFrequencyTypeData()))) &&
            ((this.frequencyTypeValue==null && other.getFrequencyTypeValue()==null) || 
             (this.frequencyTypeValue!=null &&
              this.frequencyTypeValue.equals(other.getFrequencyTypeValue()))) &&
            ((this.frequencyData==null && other.getFrequencyData()==null) || 
             (this.frequencyData!=null &&
              Arrays.equals(this.frequencyData, other.getFrequencyData()))) &&
            ((this.frequencyValue==null && other.getFrequencyValue()==null) || 
             (this.frequencyValue!=null &&
              this.frequencyValue.equals(other.getFrequencyValue()))) &&
            ((this.effectiveDate==null && other.getEffectiveDate()==null) || 
             (this.effectiveDate!=null &&
              this.effectiveDate.equals(other.getEffectiveDate()))) &&
            ((this.frequencyFactor==null && other.getFrequencyFactor()==null) || 
             (this.frequencyFactor!=null &&
              this.frequencyFactor.equals(other.getFrequencyFactor()))) &&
            ((this.nextEffDate==null && other.getNextEffDate()==null) || 
             (this.nextEffDate!=null &&
              this.nextEffDate.equals(other.getNextEffDate()))) &&
            ((this.batchInd==null && other.getBatchInd()==null) || 
             (this.batchInd!=null &&
              this.batchInd.equals(other.getBatchInd()))) &&
            ((this.timingStatus==null && other.getTimingStatus()==null) || 
             (this.timingStatus!=null &&
              this.timingStatus.equals(other.getTimingStatus()))) &&
            ((this.timingtypeData==null && other.getTimingtypeData()==null) || 
             (this.timingtypeData!=null &&
              Arrays.equals(this.timingtypeData, other.getTimingtypeData())));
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
        if (getPeriodTypeValue() != null) {
            _hashCode += getPeriodTypeValue().hashCode();
        }
        if (getPeriodtypeData() != null) {
            for (int i=0;
                 i<Array.getLength(getPeriodtypeData());
                 i++) {
                Object obj = Array.get(getPeriodtypeData(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getFrequencyTypeData() != null) {
            for (int i=0;
                 i<Array.getLength(getFrequencyTypeData());
                 i++) {
                Object obj = Array.get(getFrequencyTypeData(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getFrequencyTypeValue() != null) {
            _hashCode += getFrequencyTypeValue().hashCode();
        }
        if (getFrequencyData() != null) {
            for (int i=0;
                 i<Array.getLength(getFrequencyData());
                 i++) {
                Object obj = Array.get(getFrequencyData(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getFrequencyValue() != null) {
            _hashCode += getFrequencyValue().hashCode();
        }
        if (getEffectiveDate() != null) {
            _hashCode += getEffectiveDate().hashCode();
        }
        if (getFrequencyFactor() != null) {
            _hashCode += getFrequencyFactor().hashCode();
        }
        if (getNextEffDate() != null) {
            _hashCode += getNextEffDate().hashCode();
        }
        if (getBatchInd() != null) {
            _hashCode += getBatchInd().hashCode();
        }
        if (getTimingStatus() != null) {
            _hashCode += getTimingStatus().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(PlanExtractTiming.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>PlanHierReturn>TimingReturn"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("periodTypeValue");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "periodTypeValue"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("periodtypeData");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "PeriodTypeData"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>TXLife>TXLifeResponse>PlanHierReturn>TimingReturn>PeriodTypeData>PeriodType"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "PeriodType"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("frequencyTypeData");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "FrequencyTypeData"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>TXLife>TXLifeResponse>PlanHierReturn>TimingReturn>FrequencyTypeData>FrequencyType"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "FrequencyType"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("frequencyTypeValue");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "frequencyTypeValue"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("frequencyData");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "FrequencyData"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>TXLife>TXLifeResponse>PlanHierReturn>TimingReturn>FrequencyData>Frequency"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "Frequency"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("frequencyValue");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "frequencyValue"));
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
//        elemField.setFieldName("nextEffDate");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "nextEffDate"));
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
//        elemField.setFieldName("timingStatus");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "timingStatus"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("timingTypeValue");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "timingTypeValue"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("timingtypeData");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "TimingtypeData"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>TXLife>TXLifeResponse>PlanHierReturn>TimingReturn>TimingtypeData>TimingType"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "TimingType"));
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
