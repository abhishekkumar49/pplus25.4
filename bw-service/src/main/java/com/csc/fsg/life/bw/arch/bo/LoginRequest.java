/*Modifications: T0180*/
package com.csc.fsg.life.bw.arch.bo;

import java.io.Serializable;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;

@XmlRootElement(name = "TXLifeRequest")
public class LoginRequest implements Serializable {
	
    protected String transRefGUID;	
	protected String transType;	
	protected String transSubType;    
    
	public LoginRequest() {
    	//Default Values
    	transRefGUID = "Login";
    	transType = "100";
    	transSubType = "";
    }

    /**
     * Gets the transRefGUID value for this LoginRequest.
     * 
     * @return transRefGUID
     */
    public String getTransRefGUID() {
        return transRefGUID;
    }


    /**
     * Sets the transRefGUID value for this LoginRequest.
     * 
     * @param transRefGUID
     */
    public void setTransRefGUID(String transRefGUID) {
        this.transRefGUID = transRefGUID;
    }


    /**
     * Gets the transType value for this LoginRequest.
     * 
     * @return transType
     */
    public String getTransType() {
        return transType;
    }


    /**
     * Sets the transType value for this LoginRequest.
     * 
     * @param transType
     */
    public void setTransType(String transType) {
        this.transType = transType;
    }


    /**
     * Gets the transSubType value for this LoginRequest.
     * 
     * @return transSubType
     */
    public String getTransSubType() {
        return transSubType;
    }


    /**
     * Sets the transSubType value for this LoginRequest.
     * 
     * @param transSubType
     */
    public void setTransSubType(String transSubType) {
        this.transSubType = transSubType;
    }

    @XmlTransient
    private Object __equalsCalc = null;
    public synchronized boolean equals(Object obj) {
        if (!(obj instanceof LoginRequest)) return false;
        LoginRequest other = (LoginRequest) obj;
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
              this.transSubType.equals(other.getTransSubType())));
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
        __hashCodeCalc = false;
        return _hashCode;
    }
    
}
