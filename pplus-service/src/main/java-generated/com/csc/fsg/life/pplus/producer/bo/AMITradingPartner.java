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
 * Interface for AMITradingPartner object.
 */
public interface AMITradingPartner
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
     * Get the value of clearinghouseName.
     * @return the value of clearinghouseName.
	 * @see #setClearinghouseName
     */
    @MetaData (size=30, scale=0, offset=13, required=false)
    public String getClearinghouseName();
    	
    /**
     * Set the value of clearinghouseName.
	 * @param value the new value of clearinghouseName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getClearinghouseName
     */
    public void setClearinghouseName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of tradePartnerIdNum.
     * @return the value of tradePartnerIdNum.
	 * @see #setTradePartnerIdNum
     */
    @MetaData (size=20, scale=0, offset=43, required=false)
    public String getTradePartnerIdNum();
    	
    /**
     * Set the value of tradePartnerIdNum.
	 * @param value the new value of tradePartnerIdNum.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTradePartnerIdNum
     */
    public void setTradePartnerIdNum(String value) throws BusinessObjectException;
    
    /**
     * Get the value of startDate.
     * @return the value of startDate.
	 * @see #setStartDate
     */
    @MetaData (size=8, scale=0, offset=63, required=false)
    public Date getStartDate();
    	
    /**
     * Set the value of startDate.
	 * @param value the new value of startDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getStartDate
     */
    public void setStartDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of eendDate.
     * @return the value of eendDate.
	 * @see #setEendDate
     */
    @MetaData (size=8, scale=0, offset=71, required=false)
    public Date getEendDate();
    	
    /**
     * Set the value of eendDate.
	 * @param value the new value of eendDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEendDate
     */
    public void setEendDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of timeStamp.
     * @return the value of timeStamp.
	 * @see #setTimeStamp
     */
    @MetaData (size=26, scale=0, offset=79, required=false)
    public String getTimeStamp();
    	
    /**
     * Set the value of timeStamp.
	 * @param value the new value of timeStamp.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTimeStamp
     */
    public void setTimeStamp(String value) throws BusinessObjectException;
    
    /**
     * Get the value of amiTradingPtnrIdInd.
     * @return the value of amiTradingPtnrIdInd.
	 * @see #setAmiTradingPtnrIdInd
     */
    @MetaData (size=1, scale=0, offset=105, required=false)
    public String getAmiTradingPtnrIdInd();
    	
    /**
     * Set the value of amiTradingPtnrIdInd.
	 * @param value the new value of amiTradingPtnrIdInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAmiTradingPtnrIdInd
     */
    public void setAmiTradingPtnrIdInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of amiTradingPtnrStartInd.
     * @return the value of amiTradingPtnrStartInd.
	 * @see #setAmiTradingPtnrStartInd
     */
    @MetaData (size=1, scale=0, offset=106, required=false)
    public String getAmiTradingPtnrStartInd();
    	
    /**
     * Set the value of amiTradingPtnrStartInd.
	 * @param value the new value of amiTradingPtnrStartInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAmiTradingPtnrStartInd
     */
    public void setAmiTradingPtnrStartInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of amiEndDateInd.
     * @return the value of amiEndDateInd.
	 * @see #setAmiEndDateInd
     */
    @MetaData (size=1, scale=0, offset=107, required=false)
    public String getAmiEndDateInd();
    	
    /**
     * Set the value of amiEndDateInd.
	 * @param value the new value of amiEndDateInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAmiEndDateInd
     */
    public void setAmiEndDateInd(String value) throws BusinessObjectException;
}
