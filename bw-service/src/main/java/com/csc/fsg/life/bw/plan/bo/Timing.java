/*Modifications: T0180*/
package com.csc.fsg.life.bw.plan.bo;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;

import com.csc.fsg.life.common.util.DateHelper;

@XmlRootElement(name = "ReturnTiming")
public class Timing  implements java.io.Serializable {
	
	private String timingTypeValue;
    private List<TimingType> timingtypeData;
	private String periodTypeValue;
    private List<PeriodType> periodtypeData;
    private List<FrequencyType> frequencyTypeData;
    private String frequencyTypeValue;
    private List<Frequency> frequencyData;
    private String frequencyValue;
    private String effectiveDate;
    private String terminationDate;
    private String frequencyFactor;
    private Date startDate;
    @XmlTransient
    private SimpleDateFormat decoratedFormat = new SimpleDateFormat("MM/dd/yyyy");

	/**
     * Gets the timingTypeValue value for this Timing.
     * 
     * @return timingTypeValue
     */
    public String getTimingTypeValue() {
        return timingTypeValue;
    }


    /**
     * Sets the timingTypeValue value for this Timing.
     * 
     * @param timingTypeValue
     */
    public void setTimingTypeValue(String timingTypeValue) {
        this.timingTypeValue = timingTypeValue;
    }


    /**
     * Gets the timingtypeData value for this Timing.
     * 
     * @return timingtypeData
     */
    public List<TimingType> getTimingtypeData() {
        return timingtypeData;
    }


    /**
     * Sets the timingtypeData value for this Timing.
     * 
     * @param timingtypeData
     */
    @XmlElementWrapper(name = "TimingtypeData")
    @XmlElement(name = "TimingType")
    public void setTimingtypeData(List<TimingType> timingtypeData) {
        this.timingtypeData = timingtypeData;
    }
    
    /**
     * Gets the periodTypeValue value for this Timing.
     * 
     * @return periodTypeValue
     */
    public String getPeriodTypeValue() {
        return periodTypeValue;
    }


    /**
     * Sets the periodTypeValue value for this Timing.
     * 
     * @param periodTypeValue
     */
    public void setPeriodTypeValue(String periodTypeValue) {
        this.periodTypeValue = periodTypeValue;
    }


    /**
     * Gets the periodtypeData value for this Timing.
     * 
     * @return periodtypeData
     */
    public List<PeriodType> getPeriodtypeData() {
        return periodtypeData;
    }


    /**
     * Sets the periodtypeData value for this Timing.
     * 
     * @param periodtypeData
     */
    @XmlElementWrapper(name = "PeriodTypeData")
    @XmlElement(name = "PeriodType")
    public void setPeriodtypeData(List<PeriodType> periodtypeData) {
        this.periodtypeData = periodtypeData;
    }


    /**
     * Gets the frequencyTypeData value for this Timing.
     * 
     * @return frequencyTypeData
     */
    public List<FrequencyType> getFrequencyTypeData() {
        return frequencyTypeData;
    }


    /**
     * Sets the frequencyTypeData value for this Timing.
     * 
     * @param frequencyTypeData
     */
    @XmlElementWrapper(name = "FrequencyTypeData")
    @XmlElement(name = "FrequencyType")
    public void setFrequencyTypeData(List<FrequencyType> frequencyTypeData) {
        this.frequencyTypeData = frequencyTypeData;
    }


    /**
     * Gets the frequencyTypeValue value for this Timing.
     * 
     * @return frequencyTypeValue
     */
    public String getFrequencyTypeValue() {
        return frequencyTypeValue;
    }


    /**
     * Sets the frequencyTypeValue value for this Timing.
     * 
     * @param frequencyTypeValue
     */
    public void setFrequencyTypeValue(String frequencyTypeValue) {
        this.frequencyTypeValue = frequencyTypeValue;
    }


    /**
     * Gets the frequencyData value for this Timing.
     * 
     * @return frequencyData
     */
    public List<Frequency> getFrequencyData() {
        return frequencyData;
    }


    /**
     * Sets the frequencyData value for this Timing.
     * 
     * @param frequencyData
     */
    @XmlElementWrapper(name = "FrequencyData")
    @XmlElement(name = "Frequency")
    public void setFrequencyData(List<Frequency> frequencyData) {
        this.frequencyData = frequencyData;
    }


    /**
     * Gets the frequencyValue value for this Timing.
     * 
     * @return frequencyValue
     */
    public String getFrequencyValue() {
        return frequencyValue;
    }


    /**
     * Sets the frequencyValue value for this Timing.
     * 
     * @param frequencyValue
     */
    public void setFrequencyValue(String frequencyValue) {
        this.frequencyValue = frequencyValue;
    }


    /**
     * Gets the effectiveDate value for this Timing.
     * 
     * @return effectiveDate
     */
    public String getEffectiveDate() {
    	if(effectiveDate!=null)
    		effectiveDate=decoratedFormat.format(DateHelper.parseDate(effectiveDate));
        return effectiveDate;
    }


    /**
     * Sets the effectiveDate value for this Timing.
     * 
     * @param effectiveDate
     */
    public void setEffectiveDate(String effectiveDate) {
        this.effectiveDate = effectiveDate;
    }


    /**
     * Gets the terminationDate value for this Timing.
     * 
     * @return terminationDate
     */
    public String getTerminationDate() {
    	if(terminationDate!=null)
    		terminationDate=decoratedFormat.format(DateHelper.parseDate(terminationDate));
        
        return terminationDate;
    }


    /**
     * Sets the terminationDate value for this Timing.
     * 
     * @param terminationDate
     */
    public void setTerminationDate(String terminationDate) {
        this.terminationDate = terminationDate;
    }


    /**
     * Gets the frequencyFactor value for this Timing.
     * 
     * @return frequencyFactor
     */
    public String getFrequencyFactor() {
        return frequencyFactor;
    }


    /**
     * Sets the frequencyFactor value for this Timing.
     * 
     * @param frequencyFactor
     */
    public void setFrequencyFactor(String frequencyFactor) {
        this.frequencyFactor = frequencyFactor;
    }
    
    /**
	 * @return the startDate
	 */
	public Date getStartDate() {
		return startDate;
	}


	/**
	 * @param startDate the startDate to set
	 */
	@XmlTransient
	public void setStartDate(Date startDate) {
		this.startDate = startDate;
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
		result = prime
				* result
				+ ((frequencyTypeData == null) ? 0 : frequencyTypeData
						.hashCode());
		result = prime
				* result
				+ ((frequencyTypeValue == null) ? 0 : frequencyTypeValue
						.hashCode());
		result = prime * result
				+ ((frequencyValue == null) ? 0 : frequencyValue.hashCode());
		result = prime * result
				+ ((periodTypeValue == null) ? 0 : periodTypeValue.hashCode());
		result = prime * result
				+ ((periodtypeData == null) ? 0 : periodtypeData.hashCode());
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
		if (!(obj instanceof Timing))
			return false;
		Timing other = (Timing) obj;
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
		if (frequencyTypeData == null) {
			if (other.frequencyTypeData != null)
				return false;
		} else if (!frequencyTypeData.equals(other.frequencyTypeData))
			return false;
		if (frequencyTypeValue == null) {
			if (other.frequencyTypeValue != null)
				return false;
		} else if (!frequencyTypeValue.equals(other.frequencyTypeValue))
			return false;
		if (frequencyValue == null) {
			if (other.frequencyValue != null)
				return false;
		} else if (!frequencyValue.equals(other.frequencyValue))
			return false;
		if (periodTypeValue == null) {
			if (other.periodTypeValue != null)
				return false;
		} else if (!periodTypeValue.equals(other.periodTypeValue))
			return false;
		if (periodtypeData == null) {
			if (other.periodtypeData != null)
				return false;
		} else if (!periodtypeData.equals(other.periodtypeData))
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
//        new org.apache.axis.description.TypeDesc(Timing.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>ReturnConstraints>ReturnTiming"));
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
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>TXLife>TXLifeResponse>ReturnConstraints>ReturnTiming>TimingtypeData>TimingType"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "TimingType"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("periodTypeValue");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "periodTypeValue"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("periodtypeData");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "PeriodTypeData"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>TXLife>TXLifeResponse>ReturnConstraints>ReturnTiming>PeriodTypeData>PeriodType"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "PeriodType"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("frequencyTypeData");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "FrequencyTypeData"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>TXLife>TXLifeResponse>ReturnConstraints>ReturnTiming>FrequencyTypeData>FrequencyType"));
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
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>TXLife>TXLifeResponse>ReturnConstraints>ReturnTiming>FrequencyData>Frequency"));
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
