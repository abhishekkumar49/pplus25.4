/*Modifications: T0180*/
package com.csc.fsg.life.bw.formulabuilder.bo;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "Parameters")
public class CodeListParameters  implements java.io.Serializable, Cloneable {
    private AggregationConstraints aggregationConstraints;
    private String parameterline;// unit selected value
    private String freq;// frequency selected value
    private String day;// day selected value
    private String type;// direction selected value
    private String dur;// period? selected value
    private String fixed_day; // fixed day selected value
    private String prd_1; // ???frequency
    private String prt; // ??direction
    private String mode; // period Type selected value
    private String nb; // adjustment period selected value
    private String duratn_basis;
    private String duratn_start;
    private String duratn_end;
    private String duratn_unit;
    
    /**
     * Gets the aggregationConstraints value for this FormulaVariableVariable_dataCodeListParameters.
     * 
     * @return aggregationConstraints
     */
    public AggregationConstraints getAggregationConstraints() {
        return aggregationConstraints;
    }


    /**
     * Sets the aggregationConstraints value for this FormulaVariableVariable_dataCodeListParameters.
     * 
     * @param aggregationConstraints
     */
    @XmlElement(name = "AggregationConstraints")
    public void setAggregationConstraints(AggregationConstraints aggregationConstraints) {
        this.aggregationConstraints = aggregationConstraints;
    }

    /**
	 * @return the parameterline
	 */
	public String getParameterline() {
		return parameterline;
	}


	/**
	 * @param parameterline the parameterline to set
	 */
	public void setParameterline(String parameterline) {
		this.parameterline = parameterline;
	}

	
	/**
	 * @return the freq
	 */
	public String getFreq() {
		return freq;
	}


	/**
	 * @param freq the freq to set
	 */
	public void setFreq(String freq) {
		this.freq = freq;
	}


	/**
	 * @return the day
	 */
	public String getDay() {
		return day;
	}


	/**
	 * @param day the day to set
	 */
	public void setDay(String day) {
		this.day = day;
	}


	/**
	 * @return the type
	 */
	public String getType() {
		return type;
	}


	/**
	 * @param type the type to set
	 */
	public void setType(String type) {
		this.type = type;
	}


	/**
	 * @return the dur
	 */
	public String getDur() {
		return dur;
	}


	/**
	 * @param dur the dur to set
	 */
	public void setDur(String dur) {
		this.dur = dur;
	}


	/**
	 * @return the fixed_day
	 */
	public String getFixed_day() {
		return fixed_day;
	}


	/**
	 * @param fixed_day the fixed_day to set
	 */
	public void setFixed_day(String fixed_day) {
		this.fixed_day = fixed_day;
	}


	/**
	 * @return the prd_1
	 */
	public String getPrd_1() {
		return prd_1;
	}


	/**
	 * @param prd_1 the prd_1 to set
	 */
	public void setPrd_1(String prd_1) {
		this.prd_1 = prd_1;
	}


	/**
	 * @return the prt
	 */
	public String getPrt() {
		return prt;
	}


	/**
	 * @param prt the prt to set
	 */
	public void setPrt(String prt) {
		this.prt = prt;
	}


	/**
	 * @return the mode
	 */
	public String getMode() {
		return mode;
	}


	/**
	 * @param mode the mode to set
	 */
	public void setMode(String mode) {
		this.mode = mode;
	}


	/**
	 * @return the nb
	 */
	public String getNb() {
		return nb;
	}


	/**
	 * @param nb the nb to set
	 */
	public void setNb(String nb) {
		this.nb = nb;
	}

	/**
	 * @return the duratn_basis
	 */
	public String getDuratn_basis() {
		return duratn_basis;
	}

	/**
	 * @param duratn_basis the duratn_basis to set
	 */
	public void setDuratn_basis(String duratn_basis) {
		this.duratn_basis = duratn_basis;
	}

	/**
	 * @return the duratn_start
	 */
	public String getDuratn_start() {
		return duratn_start;
	}

	/**
	 * @param duratn_start the duratn_start to set
	 */
	public void setDuratn_start(String duratn_start) {
		this.duratn_start = duratn_start;
	}

	/**
	 * @return the duratn_end
	 */
	public String getDuratn_end() {
		return duratn_end;
	}

	/**
	 * @param duratn_end the duratn_end to set
	 */
	public void setDuratn_end(String duratn_end) {
		this.duratn_end = duratn_end;
	}

	/**
	 * @return the duratn_unit
	 */
	public String getDuratn_unit() {
		return duratn_unit;
	}

	/**
	 * @param duratn_unit the duratn_unit to set
	 */
	public void setDuratn_unit(String duratn_unit) {
		this.duratn_unit = duratn_unit;
	}

	private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof CodeListParameters)) return false;
        CodeListParameters other = (CodeListParameters) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.aggregationConstraints==null && other.getAggregationConstraints()==null) || 
             (this.aggregationConstraints!=null &&
              this.aggregationConstraints.equals(other.getAggregationConstraints())));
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
        if (getAggregationConstraints() != null) {
            _hashCode += getAggregationConstraints().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(CodeListParameters.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>formula>variable>variable_data>CodeList>Parameters"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("aggregationConstraints");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "AggregationConstraints"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>formula>variable>variable_data>CodeList>Parameters>AggregationConstraints"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("parameterline");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "parameterline"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("freq");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "freq"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("day");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "day"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("type");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "type"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("dur");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "dur"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("fixed_day");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "fixed_day"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("prd_1");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "prd_1"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("prt");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "prt"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("mode");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "mode"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("nb");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "nb"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);        
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("duratn_basis");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "duratn_basis"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("duratn_start");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "duratn_start"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("duratn_end");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "duratn_end"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("duratn_unit");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "duratn_unit"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);        
//    }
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
//           java.lang.String mechType, 
//           java.lang.Class _javaType,  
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
//           java.lang.String mechType, 
//           java.lang.Class _javaType,  
//           javax.xml.namespace.QName _xmlType) {
//        return 
//          new  org.apache.axis.encoding.ser.BeanDeserializer(
//            _javaType, _xmlType, typeDesc);
//    }
    
    /**
	 * To create the clone of the current object.
	 * 
	 * @return Cloned object.
	 * 
	 * @throws CloneNotSupportedException
	 *             If there is an exception during cloning.
	 */
	public Object clone() throws CloneNotSupportedException {
		CodeListParameters parameters = (CodeListParameters)super.clone();
		if (aggregationConstraints != null)
			parameters.setAggregationConstraints((AggregationConstraints)aggregationConstraints.clone());
		else
			parameters.setAggregationConstraints(null);
				
		return parameters;
	}

}
