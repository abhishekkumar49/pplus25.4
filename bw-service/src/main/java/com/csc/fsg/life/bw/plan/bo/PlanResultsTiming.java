/*Modifications: T0180*/
package com.csc.fsg.life.bw.plan.bo;

import java.util.Date;
import java.util.List;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;

@XmlRootElement(name = "ReturnTiming")
public class PlanResultsTiming  implements java.io.Serializable {
	
    private String timingTypeValue;
    private List<PlanResultsTimingType> timingtypeData;
    private List<PlanResultsPeriodType> periodTypeData;
    private String periodTypeValue;
    private List<PlanResultsFrequency> frequencyData;
    private String frequencyValue;
    private String effectiveDate;
    private String terminationDate;
    private String frequencyFactor;
    private Date planStartDate;

    /**
     * Gets the timingTypeValue value for this PlanResultsTiming.
     * 
     * @return timingTypeValue
     */
    public String getTimingTypeValue() {
        return timingTypeValue;
    }

    /**
     * Sets the timingTypeValue value for this PlanResultsTiming.
     * 
     * @param timingTypeValue
     */
    public void setTimingTypeValue(String timingTypeValue) {
        this.timingTypeValue = timingTypeValue;
    }

    /**
     * Gets the timingtypeData value for this PlanResultsTiming.
     * 
     * @return timingtypeData
     */
    public List<PlanResultsTimingType> getTimingtypeData() {
        return timingtypeData;
    }

    /**
     * Sets the timingtypeData value for this PlanResultsTiming.
     * 
     * @param timingtypeData
     */
    @XmlElementWrapper(name = "TimingtypeData")
    @XmlElement(name = "TimingType")
    public void setTimingtypeData(List<PlanResultsTimingType> timingtypeData) {
        this.timingtypeData = timingtypeData;
    }

    /**
     * Gets the periodTypeData value for this PlanResultsTiming.
     * 
     * @return periodTypeData
     */
    public List<PlanResultsPeriodType> getPeriodTypeData() {
        return periodTypeData;
    }

    /**
     * Sets the periodTypeData value for this PlanResultsTiming.
     * 
     * @param periodTypeData
     */
    @XmlElementWrapper(name = "PeriodTypeData")
    @XmlElement(name = "PeriodType")
    public void setPeriodTypeData(List<PlanResultsPeriodType> periodTypeData) {
        this.periodTypeData = periodTypeData;
    }

    /**
     * Gets the periodTypeValue value for this PlanResultsTiming.
     * 
     * @return periodTypeValue
     */
    public String getPeriodTypeValue() {
        return periodTypeValue;
    }

    /**
     * Sets the periodTypeValue value for this PlanResultsTiming.
     * 
     * @param periodTypeValue
     */
    public void setPeriodTypeValue(String periodTypeValue) {
        this.periodTypeValue = periodTypeValue;
    }

    /**
     * Gets the frequencyData value for this PlanResultsTiming.
     * 
     * @return frequencyData
     */
    public List<PlanResultsFrequency> getFrequencyData() {
        return frequencyData;
    }

    /**
     * Sets the frequencyData value for this PlanResultsTiming.
     * 
     * @param frequencyData
     */
    @XmlElementWrapper(name = "FrequencyData")
    @XmlElement(name = "Frequency")
    public void setFrequencyData(List<PlanResultsFrequency> frequencyData) {
        this.frequencyData = frequencyData;
    }

    /**
     * Gets the frequencyValue value for this PlanResultsTiming.
     * 
     * @return frequencyValue
     */
    public String getFrequencyValue() {
        return frequencyValue;
    }

    /**
     * Sets the frequencyValue value for this PlanResultsTiming.
     * 
     * @param frequencyValue
     */
    public void setFrequencyValue(String frequencyValue) {
        this.frequencyValue = frequencyValue;
    }

    /**
     * Gets the effectiveDate value for this PlanResultsTiming.
     * 
     * @return effectiveDate
     */
    public String getEffectiveDate() {
        return effectiveDate;
    }

    /**
     * Sets the effectiveDate value for this PlanResultsTiming.
     * 
     * @param effectiveDate
     */
    public void setEffectiveDate(String effectiveDate) {
        this.effectiveDate = effectiveDate;
    }

    /**
     * Gets the terminationDate value for this PlanResultsTiming.
     * 
     * @return terminationDate
     */
    public String getTerminationDate() {
        return terminationDate;
    }

    /**
     * Sets the terminationDate value for this PlanResultsTiming.
     * 
     * @param terminationDate
     */
    public void setTerminationDate(String terminationDate) {
        this.terminationDate = terminationDate;
    }

    /**
     * Gets the frequencyFactor value for this PlanResultsTiming.
     * 
     * @return frequencyFactor
     */
    public String getFrequencyFactor() {
        return frequencyFactor;
    }

    /**
     * Sets the frequencyFactor value for this PlanResultsTiming.
     * 
     * @param frequencyFactor
     */
    public void setFrequencyFactor(String frequencyFactor) {
        this.frequencyFactor = frequencyFactor;
    }

    /**
     * Gets the planStartDate value for this PlanResultsTiming.
     * 
     * @return planStartDate
     */
    public Date getPlanStartDate() {
		return planStartDate;
	}

    /**
     * Sets the planStartDate value for this PlanResultsTiming.
     * 
     * @param planStartDate
     */
    @XmlTransient
	public void setPlanStartDate(Date planStartDate) {
		this.planStartDate = planStartDate;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((effectiveDate == null) ? 0 : effectiveDate.hashCode());
		result = prime * result
				+ ((frequencyData == null) ? 0 : frequencyData.hashCode());
		result = prime * result
				+ ((frequencyFactor == null) ? 0 : frequencyFactor.hashCode());
		result = prime * result
				+ ((frequencyValue == null) ? 0 : frequencyValue.hashCode());
		result = prime * result
				+ ((periodTypeData == null) ? 0 : periodTypeData.hashCode());
		result = prime * result
				+ ((periodTypeValue == null) ? 0 : periodTypeValue.hashCode());
		result = prime * result
				+ ((terminationDate == null) ? 0 : terminationDate.hashCode());
		result = prime * result
				+ ((timingTypeValue == null) ? 0 : timingTypeValue.hashCode());
		result = prime * result
				+ ((timingtypeData == null) ? 0 : timingtypeData.hashCode());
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
		if (!(obj instanceof PlanResultsTiming))
			return false;
		PlanResultsTiming other = (PlanResultsTiming) obj;
		if (effectiveDate == null) {
			if (other.effectiveDate != null)
				return false;
		} else if (!effectiveDate.equals(other.effectiveDate))
			return false;
		if (frequencyData == null) {
			if (other.frequencyData != null)
				return false;
		} else if (!frequencyData.equals(other.frequencyData))
			return false;
		if (frequencyFactor == null) {
			if (other.frequencyFactor != null)
				return false;
		} else if (!frequencyFactor.equals(other.frequencyFactor))
			return false;
		if (frequencyValue == null) {
			if (other.frequencyValue != null)
				return false;
		} else if (!frequencyValue.equals(other.frequencyValue))
			return false;
		if (periodTypeData == null) {
			if (other.periodTypeData != null)
				return false;
		} else if (!periodTypeData.equals(other.periodTypeData))
			return false;
		if (periodTypeValue == null) {
			if (other.periodTypeValue != null)
				return false;
		} else if (!periodTypeValue.equals(other.periodTypeValue))
			return false;
		if (terminationDate == null) {
			if (other.terminationDate != null)
				return false;
		} else if (!terminationDate.equals(other.terminationDate))
			return false;
		if (timingTypeValue == null) {
			if (other.timingTypeValue != null)
				return false;
		} else if (!timingTypeValue.equals(other.timingTypeValue))
			return false;
		if (timingtypeData == null) {
			if (other.timingtypeData != null)
				return false;
		} else if (!timingtypeData.equals(other.timingtypeData))
			return false;
		return true;
	}	

  

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(PlanResultsTiming.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>PlanResults>ReturnTiming"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("timingTypeValue");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "timingTypeValue"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("timingtypeData");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "TimingtypeData"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>TXLife>TXLifeResponse>PlanResults>ReturnTiming>TimingtypeData>TimingType"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "TimingType"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("periodTypeData");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "PeriodTypeData"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>TXLife>TXLifeResponse>PlanResults>ReturnTiming>PeriodTypeData>PeriodType"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "PeriodType"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("periodTypeValue");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "periodTypeValue"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("frequencyData");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "FrequencyData"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>TXLife>TXLifeResponse>PlanResults>ReturnTiming>FrequencyData>Frequency"));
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
//        elemField.setFieldName("terminationDate");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "terminationDate"));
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
//
}
