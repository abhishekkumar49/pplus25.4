package com.csc.fsg.life.pplus.arch.bo;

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
 * Interface for Vvsova1ReturnErrorEntries object.
 */
public interface Vvsova1ReturnErrorEntries
	extends UserContextAware  

{
    
    /**
     * Get the value of errCodeLiteral.
     * @return the value of errCodeLiteral.
	 * @see #setErrCodeLiteral
     */
    @MetaData (size=4, scale=0, offset=0, required=false)
    public String getErrCodeLiteral();
    	
    /**
     * Set the value of errCodeLiteral.
	 * @param value the new value of errCodeLiteral.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getErrCodeLiteral
     */
    public void setErrCodeLiteral(String value) throws BusinessObjectException;
    
    /**
     * Get the value of errDashLiteral1.
     * @return the value of errDashLiteral1.
	 * @see #setErrDashLiteral1
     */
    @MetaData (size=1, scale=0, offset=4, required=false)
    public String getErrDashLiteral1();
    	
    /**
     * Set the value of errDashLiteral1.
	 * @param value the new value of errDashLiteral1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getErrDashLiteral1
     */
    public void setErrDashLiteral1(String value) throws BusinessObjectException;
    
    /**
     * Get the value of errSpace1.
     * @return the value of errSpace1.
	 * @see #setErrSpace1
     */
    @MetaData (size=1, scale=0, offset=5, required=false)
    public String getErrSpace1();
    	
    /**
     * Set the value of errSpace1.
	 * @param value the new value of errSpace1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getErrSpace1
     */
    public void setErrSpace1(String value) throws BusinessObjectException;
    
    /**
     * Get the value of errMessage.
     * @return the value of errMessage.
	 * @see #setErrMessage
     */
    @MetaData (size=33, scale=0, offset=6, required=false)
    public String getErrMessage();
    	
    /**
     * Set the value of errMessage.
	 * @param value the new value of errMessage.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getErrMessage
     */
    public void setErrMessage(String value) throws BusinessObjectException;
    
    /**
     * Get the value of errDashLiteral2.
     * @return the value of errDashLiteral2.
	 * @see #setErrDashLiteral2
     */
    @MetaData (size=1, scale=0, offset=39, required=false)
    public String getErrDashLiteral2();
    	
    /**
     * Set the value of errDashLiteral2.
	 * @param value the new value of errDashLiteral2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getErrDashLiteral2
     */
    public void setErrDashLiteral2(String value) throws BusinessObjectException;
    
    /**
     * Get the value of errSpace2.
     * @return the value of errSpace2.
	 * @see #setErrSpace2
     */
    @MetaData (size=1, scale=0, offset=40, required=false)
    public String getErrSpace2();
    	
    /**
     * Set the value of errSpace2.
	 * @param value the new value of errSpace2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getErrSpace2
     */
    public void setErrSpace2(String value) throws BusinessObjectException;
    
    /**
     * Get the value of errCompEleGrp.
     * @return the value of errCompEleGrp.
	 * @see #setErrCompEleGrp
     */
    @MetaData (size=6, scale=0, offset=41, required=false)
    public String getErrCompEleGrp();
    	
    /**
     * Set the value of errCompEleGrp.
	 * @param value the new value of errCompEleGrp.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getErrCompEleGrp
     */
    public void setErrCompEleGrp(String value) throws BusinessObjectException;
    
    /**
     * Get the value of errDashLiteral3.
     * @return the value of errDashLiteral3.
	 * @see #setErrDashLiteral3
     */
    @MetaData (size=1, scale=0, offset=47, required=false)
    public String getErrDashLiteral3();
    	
    /**
     * Set the value of errDashLiteral3.
	 * @param value the new value of errDashLiteral3.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getErrDashLiteral3
     */
    public void setErrDashLiteral3(String value) throws BusinessObjectException;
    
    /**
     * Get the value of errSpace3.
     * @return the value of errSpace3.
	 * @see #setErrSpace3
     */
    @MetaData (size=1, scale=0, offset=48, required=false)
    public String getErrSpace3();
    	
    /**
     * Set the value of errSpace3.
	 * @param value the new value of errSpace3.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getErrSpace3
     */
    public void setErrSpace3(String value) throws BusinessObjectException;
    
    /**
     * Get the value of errProdOrGrp.
     * @return the value of errProdOrGrp.
	 * @see #setErrProdOrGrp
     */
    @MetaData (size=8, scale=0, offset=49, required=false)
    public String getErrProdOrGrp();
    	
    /**
     * Set the value of errProdOrGrp.
	 * @param value the new value of errProdOrGrp.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getErrProdOrGrp
     */
    public void setErrProdOrGrp(String value) throws BusinessObjectException;
    
    /**
     * Get the value of errDashLiteral4.
     * @return the value of errDashLiteral4.
	 * @see #setErrDashLiteral4
     */
    @MetaData (size=1, scale=0, offset=57, required=false)
    public String getErrDashLiteral4();
    	
    /**
     * Set the value of errDashLiteral4.
	 * @param value the new value of errDashLiteral4.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getErrDashLiteral4
     */
    public void setErrDashLiteral4(String value) throws BusinessObjectException;
    
    /**
     * Get the value of errSpace4.
     * @return the value of errSpace4.
	 * @see #setErrSpace4
     */
    @MetaData (size=1, scale=0, offset=58, required=false)
    public String getErrSpace4();
    	
    /**
     * Set the value of errSpace4.
	 * @param value the new value of errSpace4.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getErrSpace4
     */
    public void setErrSpace4(String value) throws BusinessObjectException;
    
    /**
     * Get the value of errBeginDate.
     * @return the value of errBeginDate.
	 * @see #setErrBeginDate
     */
    @MetaData (size=10, scale=0, offset=59, required=false)
    public Date getErrBeginDate();
    	
    /**
     * Set the value of errBeginDate.
	 * @param value the new value of errBeginDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getErrBeginDate
     */
    public void setErrBeginDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of errDashLiteral5.
     * @return the value of errDashLiteral5.
	 * @see #setErrDashLiteral5
     */
    @MetaData (size=1, scale=0, offset=69, required=false)
    public String getErrDashLiteral5();
    	
    /**
     * Set the value of errDashLiteral5.
	 * @param value the new value of errDashLiteral5.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getErrDashLiteral5
     */
    public void setErrDashLiteral5(String value) throws BusinessObjectException;
    
    /**
     * Get the value of errSpace5.
     * @return the value of errSpace5.
	 * @see #setErrSpace5
     */
    @MetaData (size=1, scale=0, offset=70, required=false)
    public String getErrSpace5();
    	
    /**
     * Set the value of errSpace5.
	 * @param value the new value of errSpace5.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getErrSpace5
     */
    public void setErrSpace5(String value) throws BusinessObjectException;
    
    /**
     * Get the value of errLineNumber.
     * @return the value of errLineNumber.
	 * @see #setErrLineNumber
     */
    @MetaData (size=8, scale=0, offset=71, required=false)
    public String getErrLineNumber();
    	
    /**
     * Set the value of errLineNumber.
	 * @param value the new value of errLineNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getErrLineNumber
     */
    public void setErrLineNumber(String value) throws BusinessObjectException;
}
