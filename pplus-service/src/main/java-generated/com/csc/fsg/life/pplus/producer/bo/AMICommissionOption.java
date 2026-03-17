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
 * Interface for AMICommissionOption object.
 */
public interface AMICommissionOption
	extends UserContextAware  

{
    
    /**
     * Get the value of companyCode.
     * @return the value of companyCode.
	 * @see #setCompanyCode
     */
    @MetaData (size=3, scale=0, offset=0, required=false)
    public String getCompanyCode();
    	
    /**
     * Set the value of companyCode.
	 * @param value the new value of companyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCompanyCode
     */
    public void setCompanyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentId.
     * @return the value of agentId.
	 * @see #setAgentId
     */
    @MetaData (size=10, scale=0, offset=3, required=false)
    public String getAgentId();
    	
    /**
     * Set the value of agentId.
	 * @param value the new value of agentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentId
     */
    public void setAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of planCode.
     * @return the value of planCode.
	 * @see #setPlanCode
     */
    @MetaData (size=6, scale=0, offset=13, required=false)
    public String getPlanCode();
    	
    /**
     * Set the value of planCode.
	 * @param value the new value of planCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPlanCode
     */
    public void setPlanCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of lastChangeOperator.
     * @return the value of lastChangeOperator.
	 * @see #setLastChangeOperator
     */
    @MetaData (size=8, scale=0, offset=19, required=false)
    public String getLastChangeOperator();
    	
    /**
     * Set the value of lastChangeOperator.
	 * @param value the new value of lastChangeOperator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastChangeOperator
     */
    public void setLastChangeOperator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of lastChangeDate.
     * @return the value of lastChangeDate.
	 * @see #setLastChangeDate
     */
    @MetaData (size=8, scale=0, offset=27, required=false)
    public Date getLastChangeDate();
    	
    /**
     * Set the value of lastChangeDate.
	 * @param value the new value of lastChangeDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastChangeDate
     */
    public void setLastChangeDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of commOptionInd1.
     * @return the value of commOptionInd1.
	 * @see #setCommOptionInd1
     */
    @MetaData (size=1, scale=0, offset=35, required=false)
    public String getCommOptionInd1();
    	
    /**
     * Set the value of commOptionInd1.
	 * @param value the new value of commOptionInd1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommOptionInd1
     */
    public void setCommOptionInd1(String value) throws BusinessObjectException;
    
    /**
     * Get the value of commOptionInd2.
     * @return the value of commOptionInd2.
	 * @see #setCommOptionInd2
     */
    @MetaData (size=1, scale=0, offset=36, required=false)
    public String getCommOptionInd2();
    	
    /**
     * Set the value of commOptionInd2.
	 * @param value the new value of commOptionInd2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommOptionInd2
     */
    public void setCommOptionInd2(String value) throws BusinessObjectException;
    
    /**
     * Get the value of commOptionInd3.
     * @return the value of commOptionInd3.
	 * @see #setCommOptionInd3
     */
    @MetaData (size=1, scale=0, offset=37, required=false)
    public String getCommOptionInd3();
    	
    /**
     * Set the value of commOptionInd3.
	 * @param value the new value of commOptionInd3.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommOptionInd3
     */
    public void setCommOptionInd3(String value) throws BusinessObjectException;
    
    /**
     * Get the value of commOptionInd4.
     * @return the value of commOptionInd4.
	 * @see #setCommOptionInd4
     */
    @MetaData (size=1, scale=0, offset=38, required=false)
    public String getCommOptionInd4();
    	
    /**
     * Set the value of commOptionInd4.
	 * @param value the new value of commOptionInd4.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommOptionInd4
     */
    public void setCommOptionInd4(String value) throws BusinessObjectException;
    
    /**
     * Get the value of commOptionInd5.
     * @return the value of commOptionInd5.
	 * @see #setCommOptionInd5
     */
    @MetaData (size=1, scale=0, offset=39, required=false)
    public String getCommOptionInd5();
    	
    /**
     * Set the value of commOptionInd5.
	 * @param value the new value of commOptionInd5.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommOptionInd5
     */
    public void setCommOptionInd5(String value) throws BusinessObjectException;
    
    /**
     * Get the value of commOptionInd6.
     * @return the value of commOptionInd6.
	 * @see #setCommOptionInd6
     */
    @MetaData (size=1, scale=0, offset=40, required=false)
    public String getCommOptionInd6();
    	
    /**
     * Set the value of commOptionInd6.
	 * @param value the new value of commOptionInd6.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommOptionInd6
     */
    public void setCommOptionInd6(String value) throws BusinessObjectException;
    
    /**
     * Get the value of amiCommOptionInd1.
     * @return the value of amiCommOptionInd1.
	 * @see #setAmiCommOptionInd1
     */
    @MetaData (size=1, scale=0, offset=41, required=false)
    public String getAmiCommOptionInd1();
    	
    /**
     * Set the value of amiCommOptionInd1.
	 * @param value the new value of amiCommOptionInd1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAmiCommOptionInd1
     */
    public void setAmiCommOptionInd1(String value) throws BusinessObjectException;
    
    /**
     * Get the value of amiCommOptionInd2.
     * @return the value of amiCommOptionInd2.
	 * @see #setAmiCommOptionInd2
     */
    @MetaData (size=1, scale=0, offset=42, required=false)
    public String getAmiCommOptionInd2();
    	
    /**
     * Set the value of amiCommOptionInd2.
	 * @param value the new value of amiCommOptionInd2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAmiCommOptionInd2
     */
    public void setAmiCommOptionInd2(String value) throws BusinessObjectException;
    
    /**
     * Get the value of amiCommOptionInd3.
     * @return the value of amiCommOptionInd3.
	 * @see #setAmiCommOptionInd3
     */
    @MetaData (size=1, scale=0, offset=43, required=false)
    public String getAmiCommOptionInd3();
    	
    /**
     * Set the value of amiCommOptionInd3.
	 * @param value the new value of amiCommOptionInd3.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAmiCommOptionInd3
     */
    public void setAmiCommOptionInd3(String value) throws BusinessObjectException;
    
    /**
     * Get the value of amiCommOptionInd4.
     * @return the value of amiCommOptionInd4.
	 * @see #setAmiCommOptionInd4
     */
    @MetaData (size=1, scale=0, offset=44, required=false)
    public String getAmiCommOptionInd4();
    	
    /**
     * Set the value of amiCommOptionInd4.
	 * @param value the new value of amiCommOptionInd4.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAmiCommOptionInd4
     */
    public void setAmiCommOptionInd4(String value) throws BusinessObjectException;
    
    /**
     * Get the value of amiCommOptionInd5.
     * @return the value of amiCommOptionInd5.
	 * @see #setAmiCommOptionInd5
     */
    @MetaData (size=1, scale=0, offset=45, required=false)
    public String getAmiCommOptionInd5();
    	
    /**
     * Set the value of amiCommOptionInd5.
	 * @param value the new value of amiCommOptionInd5.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAmiCommOptionInd5
     */
    public void setAmiCommOptionInd5(String value) throws BusinessObjectException;
    
    /**
     * Get the value of amiCommOptionInd6.
     * @return the value of amiCommOptionInd6.
	 * @see #setAmiCommOptionInd6
     */
    @MetaData (size=1, scale=0, offset=46, required=false)
    public String getAmiCommOptionInd6();
    	
    /**
     * Set the value of amiCommOptionInd6.
	 * @param value the new value of amiCommOptionInd6.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAmiCommOptionInd6
     */
    public void setAmiCommOptionInd6(String value) throws BusinessObjectException;
}
