/*Modifications: T0180*/
package com.csc.fsg.life.bw.plan.bo;

import java.text.SimpleDateFormat;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;

import com.csc.fsg.life.common.util.DateHelper;

@XmlRootElement
public class TimePeriod  implements java.io.Serializable {
   
	private String effectiveDateString;
    private String endDateString;
    private String processDateString;
    private String timeOid;
    private String effectiveDate;
    private String endDate;
    private String processDate;
    @XmlTransient
    private SimpleDateFormat decoratedFormat = new SimpleDateFormat("MM/dd/yyyy");


    /**
     * Gets the effectiveDate value for this TimePeriod.
     * 
     * @return effectiveDate
     */
    public String getEffectiveDateString() {
        return effectiveDateString;
    }


    /**
     * Sets the effectiveDate value for this TimePeriod.
     * 
     * @param effectiveDate
     */
    @XmlElement(name = "effectiveDate")
    public void setEffectiveDateString(String effectiveDate) {
        this.effectiveDateString = effectiveDate;
    }


    /**
     * Gets the endDateString value for this TimePeriod.
     * 
     * @return endDateString
     */
    public String getEndDateString() {
    	
        return endDateString;
    }


    /**
     * Sets the endDateString value for this TimePeriod.
     * 
     * @param endDateString
     */
    @XmlElement(name = "endDate")
    public void setEndDateString(String endDateString) {
        this.endDateString = endDateString;
    }


    /**
	 * @return the processDateString
	 */
	public String getProcessDateString() {
		return processDateString;
	}

	/**
	 * @param processDateString the processDateString to set
	 */
	@XmlElement(name = "processDate")
	public void setProcessDateString(String processDateString) {
		this.processDateString = processDateString;
	}

	/**
     * Gets the timeOid value for this TimePeriod.
     * 
     * @return timeOid
     */
    public String getTimeOid() {
        return timeOid;
    }


    /**
     * Sets the timeOid value for this TimePeriod.
     * 
     * @param timeOid
     */
    public void setTimeOid(String timeOid) {
        this.timeOid = timeOid;
    }

    /**
	 * @return the effectiveDate
	 */
	public String getEffectiveDate() {
		if(getEffectiveDateString()!=null)
			setEffectiveDate (decoratedFormat.format(DateHelper.parseDate(getEffectiveDateString())));
		
		return effectiveDate;
	}

	/**
	 * @param effectiveDate the effectiveDate to set
	 */
	@XmlTransient
	public void setEffectiveDate(String effectiveDate) {
		this.effectiveDate = effectiveDate;
	}

	/**
	 * @return the endDate
	 */
	public String getEndDate() {
		if(getEndDateString()!=null)
			endDate= (decoratedFormat.format(DateHelper.parseDate(getEndDateString())));
		
		return endDate;
	}

	/**
	 * @param endDate the endDate to set
	 */
	@XmlTransient
	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}

	/**
	 * @return the processDate
	 */
	@XmlTransient
	public String getProcessDate() {
		if(getProcessDateString()!=null)
			processDate= (decoratedFormat.format(DateHelper.parseDate(getProcessDateString())));
		return processDate;
	}

	/**
	 * @param processDate the processDate to set
	 */
	public void setProcessDate(String processDate) {
		this.processDate = processDate;
	}


	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime
				* result
				+ ((effectiveDateString == null) ? 0 : effectiveDateString
						.hashCode());
		result = prime * result
				+ ((endDateString == null) ? 0 : endDateString.hashCode());
		result = prime
				* result
				+ ((processDateString == null) ? 0 : processDateString
						.hashCode());
		result = prime * result + ((timeOid == null) ? 0 : timeOid.hashCode());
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
		if (!(obj instanceof TimePeriod))
			return false;
		TimePeriod other = (TimePeriod) obj;
		if (effectiveDateString == null) {
			if (other.effectiveDateString != null)
				return false;
		} else if (!effectiveDateString.equals(other.effectiveDateString))
			return false;
		if (endDateString == null) {
			if (other.endDateString != null)
				return false;
		} else if (!endDateString.equals(other.endDateString))
			return false;
		if (processDateString == null) {
			if (other.processDateString != null)
				return false;
		} else if (!processDateString.equals(other.processDateString))
			return false;
		if (timeOid == null) {
			if (other.timeOid != null)
				return false;
		} else if (!timeOid.equals(other.timeOid))
			return false;
		return true;
	}

	

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(TimePeriod.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>PlanResults>TimePeriod"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("effectiveDateString");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "effectiveDate"));
//        elemField.setXmlType(new javax.xml.namespace.QName("", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("endDateString");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "endDate"));
//        elemField.setXmlType(new javax.xml.namespace.QName("", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("processDateString");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "processDate"));
//        elemField.setXmlType(new javax.xml.namespace.QName("", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("timeOid");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "timeOid"));
//        elemField.setXmlType(new javax.xml.namespace.QName("", "string"));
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
//
}
