/*Modifications: T0180*/
package com.csc.fsg.life.bw.arch.bo;

import java.io.Serializable;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;


@XmlRootElement(name = "TXLifeResponse")
public class LoginResponse implements Serializable {
	
    protected String transRefGUID;	
	protected String transType;	
	protected String transSubType;	
	protected String transResult;    

    public LoginResponse() {
    }

    /**
     * Gets the transRefGUID value for this LoginResponse.
     * 
     * @return transRefGUID
     */
    public String getTransRefGUID() {
        return transRefGUID;
    }

    /**
     * Sets the transRefGUID value for this LoginResponse.
     * 
     * @param transRefGUID
     */
    @XmlElement(name = "transRefGUID", nillable = false)
    public void setTransRefGUID(String transRefGUID) {
        this.transRefGUID = transRefGUID;
    }

    /**
     * Gets the transType value for this LoginResponse.
     * 
     * @return transType
     */
    public String getTransType() {
        return transType;
    }

    /**
     * Sets the transType value for this LoginResponse.
     * 
     * @param transType
     */
    @XmlElement(name = "transType", nillable = false)
    public void setTransType(String transType) {
        this.transType = transType;
    }

    /**
     * Gets the transSubType value for this LoginResponse.
     * 
     * @return transSubType
     */
    public String getTransSubType() {
        return transSubType;
    }

    /**
     * Sets the transSubType value for this LoginResponse.
     * 
     * @param transSubType
     */
    @XmlElement(name = "transSubType", nillable = false)
    public void setTransSubType(String transSubType) {
        this.transSubType = transSubType;
    }

    /**
     * Gets the transResult value for this LoginResponse.
     * 
     * @return transResult
     */
    public String getTransResult() {
        return transResult;
    }

    /**
     * Sets the transResult value for this LoginResponse.
     * 
     * @param transResult
     */
    @XmlElement(name = "transResult", nillable = false)
    public void setTransResult(String transResult) {
        this.transResult = transResult;
    }
    @XmlTransient
    private Object __equalsCalc = null;
    public synchronized boolean equals(Object obj) {
        if (!(obj instanceof LoginResponse)) return false;
        LoginResponse other = (LoginResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.transRefGUID==null && other.getTransRefGUID()==null) || 
             (this.transRefGUID!=null &&
              this.transRefGUID.equals(other.getTransRefGUID()))) &&
            ((this.transType==null && other.getTransType()==null) || 
             (this.transType!=null &&
              this.transType.equals(other.getTransType()))) &&
            ((this.transSubType==null && other.getTransSubType()==null) || 
             (this.transSubType!=null &&
              this.transSubType.equals(other.getTransSubType()))) &&
            ((this.transResult==null && other.getTransResult()==null) || 
             (this.transResult!=null &&
              this.transResult.equals(other.getTransResult())));
        __equalsCalc = null;
        return _equals;
    }
    @XmlTransient
    private boolean __hashCodeCalc = false;
    public synchronized int hashCode() {
        if (__hashCodeCalc) {
            return 0;
        }
        __hashCodeCalc = true;
        int _hashCode = 1;
        if (getTransRefGUID() != null) {
            _hashCode += getTransRefGUID().hashCode();
        }
        if (getTransType() != null) {
            _hashCode += getTransType().hashCode();
        }
        if (getTransSubType() != null) {
            _hashCode += getTransSubType().hashCode();
        }
        if (getTransResult() != null) {
            _hashCode += getTransResult().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }
   
}
