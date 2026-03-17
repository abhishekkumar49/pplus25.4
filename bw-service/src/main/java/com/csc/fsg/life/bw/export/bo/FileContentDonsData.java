/**
 * FileContentDonsData.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.csc.fsg.life.bw.export.bo;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

/*Modifications: T0180*/

@XmlRootElement(name = "Data")
public class FileContentDonsData  implements java.io.Serializable {
	//Compensation Plan properties
    private String eval_credit_error_flag;
    private String term_wrk_ls;
    private String status_dt;
    private String cmmssn_tp_cnstrnt;
    private String plan_purpose;
    private String user_id;
    private String code;
    private String plan_end_dt;
    private String plan_start_dt;
    private String plan_type;
    private String name;
    private String bu_hierarchy;
    private String bu_company;
    private String start_date;
    private String end_date;
    private String l_program;
    private String lob_company;
    private String line_bsnss_cnstrnt;
    private String lob_hierarchy;
    private String frequency;
    private String frequency_type;
    private String period_type;
    private String next_start_date;    
    private String freq_factor;
    private String role_cnstrnt;
   //Multi-criterion Table properties
    private String consistent;   
    private String idntfr;   
    private String label;
    private String integer_crit_1;
    private String val_1;
    private String slctn_key;
    private String l_description;
    private String qlfd_values;
    private String operator;
    private String cnstrnt_fld;
    private String status_cnstrnt;
   

	/**
	 * @return the status_cnstrnt
	 */
	public String getStatus_cnstrnt() {
		return status_cnstrnt;
	}

	/**
	 * @param status_cnstrnt the status_cnstrnt to set
	 */
	@XmlElement
	public void setStatus_cnstrnt(String status_cnstrnt) {
		this.status_cnstrnt = status_cnstrnt;
	}

	/**
	 * @return the role_cnstrnt
	 */
	public String getRole_cnstrnt() {
		return role_cnstrnt;
	}

	/**
	 * @param role_cnstrnt
	 *            the role_cnstrnt to set
	 */
	 @XmlElement
	public void setRole_cnstrnt(String role_cnstrnt) {
		this.role_cnstrnt = role_cnstrnt;
	}


	/**
	 * @return the freq_factor
	 */
	public String getFreq_factor() {
		return freq_factor;
	}


	/**
	 * @param freq_factor the freq_factor to set
	 */
	 @XmlElement
	public void setFreq_factor(String freq_factor) {
		this.freq_factor = freq_factor;
	}


	/**
     * Gets the eval_credit_error_flag value for this FileContentDonsData.
     * 
     * @return eval_credit_error_flag
     */
    public String getEval_credit_error_flag() {
        return eval_credit_error_flag;
    }


    /**
     * Sets the eval_credit_error_flag value for this FileContentDonsData.
     * 
     * @param eval_credit_error_flag
     */
    @XmlElement
    public void setEval_credit_error_flag(String eval_credit_error_flag) {
        this.eval_credit_error_flag = eval_credit_error_flag;
    }


    /**
     * Gets the term_wrk_ls value for this FileContentDonsData.
     * 
     * @return term_wrk_ls
     */
    public String getTerm_wrk_ls() {
        return term_wrk_ls;
    }


    /**
     * Sets the term_wrk_ls value for this FileContentDonsData.
     * 
     * @param term_wrk_ls
     */
    @XmlElement
    public void setTerm_wrk_ls(String term_wrk_ls) {
        this.term_wrk_ls = term_wrk_ls;
    }


    /**
     * Gets the status_dt value for this FileContentDonsData.
     * 
     * @return status_dt
     */
     public String getStatus_dt() {
        return status_dt;
    }


    /**
     * Sets the status_dt value for this FileContentDonsData.
     * 
     * @param status_dt
     */
    @XmlElement
    public void setStatus_dt(String status_dt) {
        this.status_dt = status_dt;
    }


    /**
     * Gets the cmmssn_tp_cnstrnt value for this FileContentDonsData.
     * 
     * @return cmmssn_tp_cnstrnt
     */
     public String getCmmssn_tp_cnstrnt() {
        return cmmssn_tp_cnstrnt;
    }


    /**
     * Sets the cmmssn_tp_cnstrnt value for this FileContentDonsData.
     * 
     * @param cmmssn_tp_cnstrnt
     */
    @XmlElement
    public void setCmmssn_tp_cnstrnt(String cmmssn_tp_cnstrnt) {
        this.cmmssn_tp_cnstrnt = cmmssn_tp_cnstrnt;
    }


    /**
     * Gets the plan_purpose value for this FileContentDonsData.
     * 
     * @return plan_purpose
     */
    public String getPlan_purpose() {
        return plan_purpose;
    }


    /**
     * Sets the plan_purpose value for this FileContentDonsData.
     * 
     * @param plan_purpose
     */
    @XmlElement
    public void setPlan_purpose(String plan_purpose) {
        this.plan_purpose = plan_purpose;
    }


    /**
     * Gets the user_id value for this FileContentDonsData.
     * 
     * @return user_id
     */
    public String getUser_id() {
        return user_id;
    }


    /**
     * Sets the user_id value for this FileContentDonsData.
     * 
     * @param user_id
     */
    @XmlElement
    public void setUser_id(String user_id) {
        this.user_id = user_id;
    }


    /**
     * Gets the code value for this FileContentDonsData.
     * 
     * @return code
     */
    public String getCode() {
        return code;
    }


    /**
     * Sets the code value for this FileContentDonsData.
     * 
     * @param code
     */
    @XmlElement
    public void setCode(String code) {
        this.code = code;
    }


    /**
     * Gets the plan_end_dt value for this FileContentDonsData.
     * 
     * @return plan_end_dt
     */
    public String getPlan_end_dt() {
        return plan_end_dt;
    }


    /**
     * Sets the plan_end_dt value for this FileContentDonsData.
     * 
     * @param plan_end_dt
     */
    @XmlElement
    public void setPlan_end_dt(String plan_end_dt) {
        this.plan_end_dt = plan_end_dt;
    }


    /**
     * Gets the plan_start_dt value for this FileContentDonsData.
     * 
     * @return plan_start_dt
     */
    public String getPlan_start_dt() {
        return plan_start_dt;
    }


    /**
     * Sets the plan_start_dt value for this FileContentDonsData.
     * 
     * @param plan_start_dt
     */
    @XmlElement
    public void setPlan_start_dt(String plan_start_dt) {
        this.plan_start_dt = plan_start_dt;
    }


    /**
     * Gets the plan_type value for this FileContentDonsData.
     * 
     * @return plan_type
     */
    public String getPlan_type() {
        return plan_type;
    }


    /**
     * Sets the plan_type value for this FileContentDonsData.
     * 
     * @param plan_type
     */
    @XmlElement
    public void setPlan_type(String plan_type) {
        this.plan_type = plan_type;
    }


    /**
     * Gets the name value for this FileContentDonsData.
     * 
     * @return name
     */
    public String getName() {
        return name;
    }


    /**
     * Sets the name value for this FileContentDonsData.
     * 
     * @param name
     */
    @XmlElement
    public void setName(String name) {
        this.name = name;
    }


    /**
     * Gets the bu_hierarchy value for this FileContentDonsData.
     * 
     * @return bu_hierarchy
     */
    public String getBu_hierarchy() {
        return bu_hierarchy;
    }


    /**
     * Sets the bu_hierarchy value for this FileContentDonsData.
     * 
     * @param bu_hierarchy
     */
    @XmlElement
    public void setBu_hierarchy(String bu_hierarchy) {
        this.bu_hierarchy = bu_hierarchy;
    }


    /**
     * Gets the bu_company value for this FileContentDonsData.
     * 
     * @return bu_company
     */
    public String getBu_company() {
        return bu_company;
    }


    /**
     * Sets the bu_company value for this FileContentDonsData.
     * 
     * @param bu_company
     */
    @XmlElement
    public void setBu_company(String bu_company) {
        this.bu_company = bu_company;
    }


    /**
     * Gets the start_date value for this FileContentDonsData.
     * 
     * @return start_date
     */
    public String getStart_date() {
        return start_date;
    }


    /**
     * Sets the start_date value for this FileContentDonsData.
     * 
     * @param start_date
     */
    @XmlElement
    public void setStart_date(String start_date) {
        this.start_date = start_date;
    }


    /**
     * Gets the end_date value for this FileContentDonsData.
     * 
     * @return end_date
     */
    public String getEnd_date() {
        return end_date;
    }


    /**
     * Sets the end_date value for this FileContentDonsData.
     * 
     * @param end_date
     */
    @XmlElement
    public void setEnd_date(String end_date) {
        this.end_date = end_date;
    }


    /**
     * Gets the l_program value for this FileContentDonsData.
     * 
     * @return l_program
     */
    public String getL_program() {
        return l_program;
    }


    /**
     * Sets the l_program value for this FileContentDonsData.
     * 
     * @param l_program
     */
    @XmlElement
    public void setL_program(String l_program) {
        this.l_program = l_program;
    }


    /**
     * Gets the lob_company value for this FileContentDonsData.
     * 
     * @return lob_company
     */
    public String getLob_company() {
        return lob_company;
    }


    /**
     * Sets the lob_company value for this FileContentDonsData.
     * 
     * @param lob_company
     */
    @XmlElement
    public void setLob_company(String lob_company) {
        this.lob_company = lob_company;
    }


    /**
     * Gets the line_bsnss_cnstrnt value for this FileContentDonsData.
     * 
     * @return line_bsnss_cnstrnt
     */
    public String getLine_bsnss_cnstrnt() {
        return line_bsnss_cnstrnt;
    }


    /**
     * Sets the line_bsnss_cnstrnt value for this FileContentDonsData.
     * 
     * @param line_bsnss_cnstrnt
     */
    @XmlElement
    public void setLine_bsnss_cnstrnt(String line_bsnss_cnstrnt) {
        this.line_bsnss_cnstrnt = line_bsnss_cnstrnt;
    }


    /**
     * Gets the lob_hierarchy value for this FileContentDonsData.
     * 
     * @return lob_hierarchy
     */
    public String getLob_hierarchy() {
        return lob_hierarchy;
    }


    /**
     * Sets the lob_hierarchy value for this FileContentDonsData.
     * 
     * @param lob_hierarchy
     */
    @XmlElement
    public void setLob_hierarchy(String lob_hierarchy) {
        this.lob_hierarchy = lob_hierarchy;
    }


    /**
     * Gets the frequency value for this FileContentDonsData.
     * 
     * @return frequency
     */
    public String getFrequency() {
        return frequency;
    }


    /**
     * Sets the frequency value for this FileContentDonsData.
     * 
     * @param frequency
     */
    @XmlElement
    public void setFrequency(String frequency) {
        this.frequency = frequency;
    }


    /**
     * Gets the frequency_type value for this FileContentDonsData.
     * 
     * @return frequency_type
     */
    public String getFrequency_type() {
        return frequency_type;
    }


    /**
     * Sets the frequency_type value for this FileContentDonsData.
     * 
     * @param frequency_type
     */
    @XmlElement
    public void setFrequency_type(String frequency_type) {
        this.frequency_type = frequency_type;
    }


    /**
     * Gets the period_type value for this FileContentDonsData.
     * 
     * @return period_type
     */
    public String getPeriod_type() {
        return period_type;
    }


    /**
     * Sets the period_type value for this FileContentDonsData.
     * 
     * @param period_type
     */
    @XmlElement
    public void setPeriod_type(String period_type) {
        this.period_type = period_type;
    }


    /**
     * Gets the next_start_date value for this FileContentDonsData.
     * 
     * @return next_start_date
     */
    public String getNext_start_date() {
        return next_start_date;
    }


    /**
     * Sets the next_start_date value for this FileContentDonsData.
     * 
     * @param next_start_date
     */
    @XmlElement
    public void setNext_start_date(String next_start_date) {
        this.next_start_date = next_start_date;
    }

    /**
	 * @return the consistent
	 */
	public String getConsistent() {
		return consistent;
	}


	/**
	 * @param consistent the consistent to set
	 */
	 @XmlElement
	public void setConsistent(String consistent) {
		this.consistent = consistent;
	}


	/**
	 * @return the idntfr
	 */
	public String getIdntfr() {
		return idntfr;
	}


	/**
	 * @param idntfr the idntfr to set
	 */
	 @XmlElement
	public void setIdntfr(String idntfr) {
		this.idntfr = idntfr;
	}

	/**
	 * @return the label
	 */
	public String getLabel() {
		return label;
	}


	/**
	 * @param label the label to set
	 */
	 @XmlElement
	public void setLabel(String label) {
		this.label = label;
	}

	/**
	 * @return the integer_crit_1
	 */
	public String getInteger_crit_1() {
		return integer_crit_1;
	}


	/**
	 * @param integer_crit_1 the integer_crit_1 to set
	 */
	 @XmlElement
	public void setInteger_crit_1(String integer_crit_1) {
		this.integer_crit_1 = integer_crit_1;
	}


	/**
	 * @return the val_1
	 */
	public String getVal_1() {
		return val_1;
	}


	/**
	 * @param val_1 the val_1 to set
	 */
	 @XmlElement
	public void setVal_1(String val_1) {
		this.val_1 = val_1;
	}


	/**
	 * @return the slctn_key
	 */
	public String getSlctn_key() {
		return slctn_key;
	}


	/**
	 * @param slctn_key the slctn_key to set
	 */
	 @XmlElement
	public void setSlctn_key(String slctn_key) {
		this.slctn_key = slctn_key;
	}


	/**
	 * @return the l_description
	 */
	public String getL_description() {
		return l_description;
	}


	/**
	 * @param l_description the l_description to set
	 */
	 @XmlElement
	public void setL_description(String l_description) {
		this.l_description = l_description;
	}

	/**
	 * @return the operator
	 */
	public String getOperator() {
		return operator;
	}


	/**
	 * @param operator the operator to set
	 */
	 @XmlElement
	public void setOperator(String operator) {
		this.operator = operator;
	}

	/**
	 * @return the cnstrnt_fld
	 */
	public String getCnstrnt_fld() {
		return cnstrnt_fld;
	}


	/**
	 * @param cnstrnt_fld the cnstrnt_fld to set
	 */
	 @XmlElement
	public void setCnstrnt_fld(String cnstrnt_fld) {
		this.cnstrnt_fld = cnstrnt_fld;
	}

	// Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(FileContentDonsData.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>TXLife>TXLifeResponse>FileContent>Dons>Don>Data"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("eval_credit_error_flag");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "eval_credit_error_flag"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("term_wrk_ls");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "term_wrk_ls"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("status_dt");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "status_dt"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("cmmssn_tp_cnstrnt");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "cmmssn_tp_cnstrnt"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("plan_purpose");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "plan_purpose"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("user_id");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "user_id"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("code");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "code"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("plan_end_dt");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "plan_end_dt"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("plan_start_dt");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "plan_start_dt"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("plan_type");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "plan_type"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("name");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "name"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("bu_hierarchy");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "bu_hierarchy"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("bu_company");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "bu_company"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("start_date");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "start_date"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("end_date");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "end_date"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("l_program");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "l_program"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("lob_company");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "lob_company"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("line_bsnss_cnstrnt");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "line_bsnss_cnstrnt"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("lob_hierarchy");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "lob_hierarchy"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("frequency");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "frequency"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("frequency_type");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "frequency_type"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("period_type");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "period_type"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("next_start_date");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "next_start_date"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("freq_factor");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "freq_factor"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("role_cnstrnt");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "role_cnstrnt"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("idntfr");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "idntfr"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("consistent");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "consistent"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("label");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "label"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("integer_crit_1");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "integer_crit_1"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("val_1");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "val_1"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("slctn_key");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "slctn_key"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("l_description");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "l_description"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("qlfd_values");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "qlfd_values"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("operator");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "operator"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("cnstrnt_fld");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "cnstrnt_fld"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("status_cnstrnt");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "status_cnstrnt"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//    }
//
//    /**
//	 * @return the qlfd_values
//	 */
//	public String getQlfd_values() {
//		return qlfd_values;
//	}
//
//
//	/**
//	 * @param qlfd_values the qlfd_values to set
//	 */
//	public void setQlfd_values(String qlfd_values) {
//		this.qlfd_values = qlfd_values;
//	}
//
//
//	/**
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
