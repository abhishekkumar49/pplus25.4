package com.csc.fsg.life.pplus.producer.bo;

import java.util.*;

import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.biz.meta.*;
import com.csc.fsg.life.biz.meta.MaskingMetadata.MaskOptionType;
import com.csc.fsg.life.context.UserContextAware;

/* $#(c)
 * This software contains trade secrets and confidential information,
 * which are proprietary to Computer Sciences Corporation. The use,
 * reproduction, distribution, or disclosure of this software, in whole
 * or in part, without the express written permission of Computer
 * Sciences Corporation is prohibited. This software is also an
 * unpublished work protected under the copyright laws of the United
 * States of America and other countries. If this software becomes
 * published, the following notice shall apply:
 * 
 * Copyright (c) 1994 - 2014 Computer Sciences Corporation,
 * all rights reserved.
 * 
 * This software may be modified only in accordance with the terms of the
 * applicable license agreement.  Any modifications may result in the 
 * voiding of applicable warranties and support services.
 */
 
/**
 * Interface for MassCredentialsRecord object.
 */
public interface MassCredentialsRecord
	extends UserContextAware  

{
    
    /**
     * Get the value of taxNumber.
     * @return the value of taxNumber.
	 * @see #setTaxNumber
     */
    @MetaData (size=15, scale=0, offset=0, required=false)
    public String getTaxNumber();
    	
    /**
     * Set the value of taxNumber.
	 * @param value the new value of taxNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTaxNumber
     */
    public void setTaxNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of oldCompanyCode.
     * @return the value of oldCompanyCode.
	 * @see #setOldCompanyCode
     */
    @MetaData (size=3, scale=0, offset=15, required=false)
    public String getOldCompanyCode();
    	
    /**
     * Set the value of oldCompanyCode.
	 * @param value the new value of oldCompanyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOldCompanyCode
     */
    public void setOldCompanyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of oldAgentId.
     * @return the value of oldAgentId.
	 * @see #setOldAgentId
     */
    @MetaData (size=10, scale=0, offset=18, required=false)
    public String getOldAgentId();
    	
    /**
     * Set the value of oldAgentId.
	 * @param value the new value of oldAgentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOldAgentId
     */
    public void setOldAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of newCompanyCode.
     * @return the value of newCompanyCode.
	 * @see #setNewCompanyCode
     */
    @MetaData (size=3, scale=0, offset=28, required=false)
    public String getNewCompanyCode();
    	
    /**
     * Set the value of newCompanyCode.
	 * @param value the new value of newCompanyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNewCompanyCode
     */
    public void setNewCompanyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of newAgentId.
     * @return the value of newAgentId.
	 * @see #setNewAgentId
     */
    @MetaData (size=10, scale=0, offset=31, required=false)
    public String getNewAgentId();
    	
    /**
     * Set the value of newAgentId.
	 * @param value the new value of newAgentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNewAgentId
     */
    public void setNewAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of effDate.
     * @return the value of effDate.
	 * @see #setEffDate
     */
    @MetaData (size=8, scale=0, offset=41, required=false)
    public Date getEffDate();
    	
    /**
     * Set the value of effDate.
	 * @param value the new value of effDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEffDate
     */
    public void setEffDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of agencyNum.
     * @return the value of agencyNum.
	 * @see #setAgencyNum
     */
    @MetaData (size=6, scale=0, offset=49, required=false)
    public String getAgencyNum();
    	
    /**
     * Set the value of agencyNum.
	 * @param value the new value of agencyNum.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgencyNum
     */
    public void setAgencyNum(String value) throws BusinessObjectException;
    
    /**
     * Get the value of regionCode.
     * @return the value of regionCode.
	 * @see #setRegionCode
     */
    @MetaData (size=2, scale=0, offset=55, required=false)
    public String getRegionCode();
    	
    /**
     * Set the value of regionCode.
	 * @param value the new value of regionCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRegionCode
     */
    public void setRegionCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of addressLine1.
     * @return the value of addressLine1.
	 * @see #setAddressLine1
     */
    @MetaData (size=35, scale=0, offset=57, required=false)
    public String getAddressLine1();
    	
    /**
     * Set the value of addressLine1.
	 * @param value the new value of addressLine1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAddressLine1
     */
    public void setAddressLine1(String value) throws BusinessObjectException;
    
    /**
     * Get the value of addressLine2.
     * @return the value of addressLine2.
	 * @see #setAddressLine2
     */
    @MetaData (size=35, scale=0, offset=92, required=false)
    public String getAddressLine2();
    	
    /**
     * Set the value of addressLine2.
	 * @param value the new value of addressLine2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAddressLine2
     */
    public void setAddressLine2(String value) throws BusinessObjectException;
    
    /**
     * Get the value of addressLine3.
     * @return the value of addressLine3.
	 * @see #setAddressLine3
     */
    @MetaData (size=35, scale=0, offset=127, required=false)
    public String getAddressLine3();
    	
    /**
     * Set the value of addressLine3.
	 * @param value the new value of addressLine3.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAddressLine3
     */
    public void setAddressLine3(String value) throws BusinessObjectException;
    
    /**
     * Get the value of addressLine4.
     * @return the value of addressLine4.
	 * @see #setAddressLine4
     */
    @MetaData (size=35, scale=0, offset=162, required=false)
    public String getAddressLine4();
    	
    /**
     * Set the value of addressLine4.
	 * @param value the new value of addressLine4.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAddressLine4
     */
    public void setAddressLine4(String value) throws BusinessObjectException;
    
    /**
     * Get the value of addressLine5.
     * @return the value of addressLine5.
	 * @see #setAddressLine5
     */
    @MetaData (size=35, scale=0, offset=197, required=false)
    public String getAddressLine5();
    	
    /**
     * Set the value of addressLine5.
	 * @param value the new value of addressLine5.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAddressLine5
     */
    public void setAddressLine5(String value) throws BusinessObjectException;
    
    /**
     * Get the value of cityCode.
     * @return the value of cityCode.
	 * @see #setCityCode
     */
    @MetaData (size=30, scale=0, offset=197, required=false)
    public String getCityCode();
    	
    /**
     * Set the value of cityCode.
	 * @param value the new value of cityCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCityCode
     */
    public void setCityCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of stateCode.
     * @return the value of stateCode.
	 * @see #setStateCode
     */
    @MetaData (size=3, scale=0, offset=227, required=false)
    public String getStateCode();
    	
    /**
     * Set the value of stateCode.
	 * @param value the new value of stateCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getStateCode
     */
    public void setStateCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of zipPostalCode.
     * @return the value of zipPostalCode.
	 * @see #setZipPostalCode
     */
    @MetaData (size=15, scale=0, offset=232, required=false)
    public String getZipPostalCode();
    	
    /**
     * Set the value of zipPostalCode.
	 * @param value the new value of zipPostalCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getZipPostalCode
     */
    public void setZipPostalCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of zipPrefix.
     * @return the value of zipPrefix.
	 * @see #setZipPrefix
     */
    @MetaData (size=5, scale=0, offset=232, required=false)
    public String getZipPrefix();
    	
    /**
     * Set the value of zipPrefix.
	 * @param value the new value of zipPrefix.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getZipPrefix
     */
    public void setZipPrefix(String value) throws BusinessObjectException;
    
    /**
     * Get the value of zipSuffix.
     * @return the value of zipSuffix.
	 * @see #setZipSuffix
     */
    @MetaData (size=4, scale=0, offset=237, required=false)
    public String getZipSuffix();
    	
    /**
     * Set the value of zipSuffix.
	 * @param value the new value of zipSuffix.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getZipSuffix
     */
    public void setZipSuffix(String value) throws BusinessObjectException;
    
    /**
     * Get the value of countryCode.
     * @return the value of countryCode.
	 * @see #setCountryCode
     */
    @MetaData (size=2, scale=0, offset=247, required=false)
    public String getCountryCode();
    	
    /**
     * Set the value of countryCode.
	 * @param value the new value of countryCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCountryCode
     */
    public void setCountryCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of terminateOldAg.
     * @return the value of terminateOldAg.
	 * @see #setTerminateOldAg
     */
    @MetaData (size=1, scale=0, offset=249, required=false)
    public String getTerminateOldAg();
    	
    /**
     * Set the value of terminateOldAg.
	 * @param value the new value of terminateOldAg.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTerminateOldAg
     */
    public void setTerminateOldAg(String value) throws BusinessObjectException;
    
    /**
     * Get the value of revertTo.
     * @return the value of revertTo.
	 * @see #setRevertTo
     */
    @MetaData (size=2, scale=0, offset=250, required=false)
    public String getRevertTo();
    	
    /**
     * Set the value of revertTo.
	 * @param value the new value of revertTo.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRevertTo
     */
    public void setRevertTo(String value) throws BusinessObjectException;
    
    /**
     * Get the value of revAgentId.
     * @return the value of revAgentId.
	 * @see #setRevAgentId
     */
    @MetaData (size=10, scale=0, offset=252, required=false)
    public String getRevAgentId();
    	
    /**
     * Set the value of revAgentId.
	 * @param value the new value of revAgentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRevAgentId
     */
    public void setRevAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of revAgentProf.
     * @return the value of revAgentProf.
	 * @see #setRevAgentProf
     */
    @MetaData (size=3, scale=0, offset=262, required=false)
    public String getRevAgentProf();
    	
    /**
     * Set the value of revAgentProf.
	 * @param value the new value of revAgentProf.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRevAgentProf
     */
    public void setRevAgentProf(String value) throws BusinessObjectException;
}
