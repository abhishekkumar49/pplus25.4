package com.csc.fsg.life.pplus.arch.copyobject;

import java.util.*;
import com.csc.fsg.life.biz.copyobject.*;
import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.biz.service.ServiceValidationException;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.convert.Converter;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.common.util.NumberHelper;
import com.csc.fsg.life.common.util.FixedSizeArrayList;
import com.csc.fsg.life.common.util.ToStringBuilder;

import com.csc.fsg.life.pplus.arch.bo.Vvsova1ReturnErrorEntries;

// logging
import org.apache.commons.logging.Log; 
import org.apache.commons.logging.LogFactory;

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
 * Copyright (c) 1994 - 2008 Computer Sciences Corporation,
 * all rights reserved.
 * 
 * This software may be modified only in accordance with the terms of the
 * applicable license agreement.  Any modifications may result in the 
 * voiding of applicable warranties and support services.
 */
 
/**
 *  Copy Object class that represents copybook CXGDOVA1.
 */
public class Vvsova1ReturnErrorEntriesCopyObject
    extends CopyObject 
    implements Vvsova1ReturnErrorEntries 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default Vvsova1ReturnErrorEntriesCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public Vvsova1ReturnErrorEntriesCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[79];
        setErrCodeLiteral("");
        setErrDashLiteral1("");
        setErrSpace1("");
        setErrMessage("");
        setErrDashLiteral2("");
        setErrSpace2("");
        setErrCompEleGrp("");
        setErrDashLiteral3("");
        setErrSpace3("");
        setErrProdOrGrp("");
        setErrDashLiteral4("");
        setErrSpace4("");
        setErrBeginDate(null);
        setErrDashLiteral5("");
        setErrSpace5("");
        setErrLineNumber("");
    }
    
    /**
	 * Creates this object and initializes all fields and sub-objects 
	 * with default values.   In addition, initializes the user context.
	 * @param userContext the user context.
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public void init(UserContext userContext) 
        throws CopyObjectException
    {
        if (initialized)
        	return;
        	
        setUserContext(userContext);

        initialized = true;
    }

    /**
	 * Create a Vvsova1ReturnErrorEntriesCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public Vvsova1ReturnErrorEntriesCopyObject(UserContext userContext, byte[] copybookData) 
        throws CopyObjectException
    {
        this();
    	init(userContext, copybookData);
    }
    
    /**
	 * Initialization method for this copy object.  This initializes the copy object 
	 * using the data contained in the given byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public void init(UserContext userContext, byte[] copybookData)
    	throws CopyObjectException
    {
        if (copybookData.length > 79)
            throw new CopyObjectException("Invalid length for Vvsova1ReturnErrorEntries copybook, length must be less than 79 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
    }

	/**
	 * Returns the copybook name.
	 * @return the copybook name.
	 */
	public String getCopybookName()
	{
		return "CXGDOVA1";
	}

	/**
	 * Returns a byte array that represents the copybook.  This byte array is
	 * already converted to the appropriate format (ASCII, EBCIDIC, etc.) 
	 * as defined by the converter.
	 * @return a byte array that represents the copybook. 
	 * @throws CopyObjectException If conversion fails.
	 */
    public byte[] toBytes()
        throws CopyObjectException
    {
        return bytes;
    }

    /**
	 * Returns true if this object is populated with data other than default values.
	 * @return true if this object is populated.
	 * @throws CopyObjectException if there is a data access problem.
	 */
    public boolean isVvsova1ReturnErrorEntriesPopulated()
        throws CopyObjectException
    {
        if (getErrCodeLiteral().trim().length() != 0)
            return true;
        if (getErrDashLiteral1().trim().length() != 0)
            return true;
        if (getErrSpace1().trim().length() != 0)
            return true;
        if (getErrMessage().trim().length() != 0)
            return true;
        if (getErrDashLiteral2().trim().length() != 0)
            return true;
        if (getErrSpace2().trim().length() != 0)
            return true;
        if (getErrCompEleGrp().trim().length() != 0)
            return true;
        if (getErrDashLiteral3().trim().length() != 0)
            return true;
        if (getErrSpace3().trim().length() != 0)
            return true;
        if (getErrProdOrGrp().trim().length() != 0)
            return true;
        if (getErrDashLiteral4().trim().length() != 0)
            return true;
        if (getErrSpace4().trim().length() != 0)
            return true;
        if (getErrBeginDate() != null)
            return true;
        if (getErrDashLiteral5().trim().length() != 0)
            return true;
        if (getErrSpace5().trim().length() != 0)
            return true;
        if (getErrLineNumber().trim().length() != 0)
            return true;
        return false;
    }
    
    /**
     * Get the value of errCodeLiteral.
	 * @return the value of errCodeLiteral.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setErrCodeLiteral
     */
    public String getErrCodeLiteral()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(0, 4)).trim();
    }
    	
    /**
     * Set the value of errCodeLiteral.
	 * @param value the new value of errCodeLiteral.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getErrCodeLiteral
     */
    public void setErrCodeLiteral(String value)
        throws CopyObjectException
    {
        validateString("errCodeLiteral", 4, value);
        replaceBytes(0, 4, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of errDashLiteral1.
	 * @return the value of errDashLiteral1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setErrDashLiteral1
     */
    public String getErrDashLiteral1()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(4, 5)).trim();
    }
    	
    /**
     * Set the value of errDashLiteral1.
	 * @param value the new value of errDashLiteral1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getErrDashLiteral1
     */
    public void setErrDashLiteral1(String value)
        throws CopyObjectException
    {
        validateString("errDashLiteral1", 1, value);
        replaceBytes(4, 5, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of errSpace1.
	 * @return the value of errSpace1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setErrSpace1
     */
    public String getErrSpace1()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(5, 6)).trim();
    }
    	
    /**
     * Set the value of errSpace1.
	 * @param value the new value of errSpace1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getErrSpace1
     */
    public void setErrSpace1(String value)
        throws CopyObjectException
    {
        validateString("errSpace1", 1, value);
        replaceBytes(5, 6, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of errMessage.
	 * @return the value of errMessage.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setErrMessage
     */
    public String getErrMessage()
    {
        return convertFromHost(Converter.ALPHANUM, 33, 0, getBytes(6, 39)).trim();
    }
    	
    /**
     * Set the value of errMessage.
	 * @param value the new value of errMessage.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getErrMessage
     */
    public void setErrMessage(String value)
        throws CopyObjectException
    {
        validateString("errMessage", 33, value);
        replaceBytes(6, 39, convertToHost(Converter.ALPHANUM, 33, 0, value));
    }
    
    /**
     * Get the value of errDashLiteral2.
	 * @return the value of errDashLiteral2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setErrDashLiteral2
     */
    public String getErrDashLiteral2()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(39, 40)).trim();
    }
    	
    /**
     * Set the value of errDashLiteral2.
	 * @param value the new value of errDashLiteral2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getErrDashLiteral2
     */
    public void setErrDashLiteral2(String value)
        throws CopyObjectException
    {
        validateString("errDashLiteral2", 1, value);
        replaceBytes(39, 40, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of errSpace2.
	 * @return the value of errSpace2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setErrSpace2
     */
    public String getErrSpace2()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(40, 41)).trim();
    }
    	
    /**
     * Set the value of errSpace2.
	 * @param value the new value of errSpace2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getErrSpace2
     */
    public void setErrSpace2(String value)
        throws CopyObjectException
    {
        validateString("errSpace2", 1, value);
        replaceBytes(40, 41, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of errCompEleGrp.
	 * @return the value of errCompEleGrp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setErrCompEleGrp
     */
    public String getErrCompEleGrp()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(41, 47)).trim();
    }
    	
    /**
     * Set the value of errCompEleGrp.
	 * @param value the new value of errCompEleGrp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getErrCompEleGrp
     */
    public void setErrCompEleGrp(String value)
        throws CopyObjectException
    {
        validateString("errCompEleGrp", 6, value);
        replaceBytes(41, 47, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of errDashLiteral3.
	 * @return the value of errDashLiteral3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setErrDashLiteral3
     */
    public String getErrDashLiteral3()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(47, 48)).trim();
    }
    	
    /**
     * Set the value of errDashLiteral3.
	 * @param value the new value of errDashLiteral3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getErrDashLiteral3
     */
    public void setErrDashLiteral3(String value)
        throws CopyObjectException
    {
        validateString("errDashLiteral3", 1, value);
        replaceBytes(47, 48, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of errSpace3.
	 * @return the value of errSpace3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setErrSpace3
     */
    public String getErrSpace3()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(48, 49)).trim();
    }
    	
    /**
     * Set the value of errSpace3.
	 * @param value the new value of errSpace3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getErrSpace3
     */
    public void setErrSpace3(String value)
        throws CopyObjectException
    {
        validateString("errSpace3", 1, value);
        replaceBytes(48, 49, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of errProdOrGrp.
	 * @return the value of errProdOrGrp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setErrProdOrGrp
     */
    public String getErrProdOrGrp()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(49, 57)).trim();
    }
    	
    /**
     * Set the value of errProdOrGrp.
	 * @param value the new value of errProdOrGrp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getErrProdOrGrp
     */
    public void setErrProdOrGrp(String value)
        throws CopyObjectException
    {
        validateString("errProdOrGrp", 8, value);
        replaceBytes(49, 57, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of errDashLiteral4.
	 * @return the value of errDashLiteral4.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setErrDashLiteral4
     */
    public String getErrDashLiteral4()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(57, 58)).trim();
    }
    	
    /**
     * Set the value of errDashLiteral4.
	 * @param value the new value of errDashLiteral4.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getErrDashLiteral4
     */
    public void setErrDashLiteral4(String value)
        throws CopyObjectException
    {
        validateString("errDashLiteral4", 1, value);
        replaceBytes(57, 58, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of errSpace4.
	 * @return the value of errSpace4.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setErrSpace4
     */
    public String getErrSpace4()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(58, 59)).trim();
    }
    	
    /**
     * Set the value of errSpace4.
	 * @param value the new value of errSpace4.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getErrSpace4
     */
    public void setErrSpace4(String value)
        throws CopyObjectException
    {
        validateString("errSpace4", 1, value);
        replaceBytes(58, 59, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of errBeginDate.
	 * @return the value of errBeginDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setErrBeginDate
     */
    public Date getErrBeginDate()
    {
        Date date = null;
        String date10 = convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(59, 69));
        if (date10.equals("0001/01/01"))
            return date;
            
        try {
            date = DateHelper.parseDate9s(date10, "yyyy/MM/dd");
        } catch(Exception e) {
            log.error(e);
        }
        return date;
    }
    	
    /**
     * Set the value of errBeginDate.
	 * @param value the new value of errBeginDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getErrBeginDate
     */
    public void setErrBeginDate(Date value)
        throws CopyObjectException
    {
        String date10String = "0001/01/01";
        if (value != null) {
            validateDate("errBeginDate", 10, value);
            Calendar cal = Calendar.getInstance();
            cal.setTime(value);
            int year = cal.get(Calendar.YEAR);
            int month = cal.get(Calendar.MONTH) + 1;
            int day = cal.get(Calendar.DAY_OF_MONTH);
            String yearString = String.valueOf(year);
            if (year == 1)
                yearString = "000" + year;
            String monthString = String.valueOf(month);
            if (month < 10)
                monthString = "0" + month;
            String dayString = String.valueOf(day);
            if (day < 10)
                dayString = "0" + day;
            date10String = yearString + "/"
                        + monthString + "/"
                        + dayString;
        }
        replaceBytes(59, 69, convertToHost(Converter.ALPHANUM, 10, 0, date10String));
    }
    
    /**
     * Get the value of errDashLiteral5.
	 * @return the value of errDashLiteral5.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setErrDashLiteral5
     */
    public String getErrDashLiteral5()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(69, 70)).trim();
    }
    	
    /**
     * Set the value of errDashLiteral5.
	 * @param value the new value of errDashLiteral5.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getErrDashLiteral5
     */
    public void setErrDashLiteral5(String value)
        throws CopyObjectException
    {
        validateString("errDashLiteral5", 1, value);
        replaceBytes(69, 70, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of errSpace5.
	 * @return the value of errSpace5.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setErrSpace5
     */
    public String getErrSpace5()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(70, 71)).trim();
    }
    	
    /**
     * Set the value of errSpace5.
	 * @param value the new value of errSpace5.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getErrSpace5
     */
    public void setErrSpace5(String value)
        throws CopyObjectException
    {
        validateString("errSpace5", 1, value);
        replaceBytes(70, 71, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of errLineNumber.
	 * @return the value of errLineNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setErrLineNumber
     */
    public String getErrLineNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(71, 79)).trim();
    }
    	
    /**
     * Set the value of errLineNumber.
	 * @param value the new value of errLineNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getErrLineNumber
     */
    public void setErrLineNumber(String value)
        throws CopyObjectException
    {
        validateString("errLineNumber", 8, value);
        replaceBytes(71, 79, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();


		// If there were any invalid allowable values throw exception.
		if (e.hasMessages())
			throw e;
    }

    /**
	 * Returns a list of detail objects.  Each object in the list represents one field 
	 * in the copybook.
	 * @param prefix A string to prefix field names with.
	 * @return a list of detail objects.
	 */
    public List<HistoryDetailItem> toDetailList(String prefix)
    {
	    List<HistoryDetailItem> detailList = new ArrayList<HistoryDetailItem>();
        addDetail(prefix, "ErrCodeLiteral", detailList);
        addDetail(prefix, "ErrDashLiteral1", detailList);
        addDetail(prefix, "ErrSpace1", detailList);
        addDetail(prefix, "ErrMessage", detailList);
        addDetail(prefix, "ErrDashLiteral2", detailList);
        addDetail(prefix, "ErrSpace2", detailList);
        addDetail(prefix, "ErrCompEleGrp", detailList);
        addDetail(prefix, "ErrDashLiteral3", detailList);
        addDetail(prefix, "ErrSpace3", detailList);
        addDetail(prefix, "ErrProdOrGrp", detailList);
        addDetail(prefix, "ErrDashLiteral4", detailList);
        addDetail(prefix, "ErrSpace4", detailList);
        addDetail(prefix, "ErrBeginDate", detailList);
        addDetail(prefix, "ErrDashLiteral5", detailList);
        addDetail(prefix, "ErrSpace5", detailList);
        addDetail(prefix, "ErrLineNumber", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("ErrCodeLiteral", getErrCodeLiteral());
        builder.append("ErrDashLiteral1", getErrDashLiteral1());
        builder.append("ErrSpace1", getErrSpace1());
        builder.append("ErrMessage", getErrMessage());
        builder.append("ErrDashLiteral2", getErrDashLiteral2());
        builder.append("ErrSpace2", getErrSpace2());
        builder.append("ErrCompEleGrp", getErrCompEleGrp());
        builder.append("ErrDashLiteral3", getErrDashLiteral3());
        builder.append("ErrSpace3", getErrSpace3());
        builder.append("ErrProdOrGrp", getErrProdOrGrp());
        builder.append("ErrDashLiteral4", getErrDashLiteral4());
        builder.append("ErrSpace4", getErrSpace4());
        builder.append("ErrBeginDate", getErrBeginDate());
        builder.append("ErrDashLiteral5", getErrDashLiteral5());
        builder.append("ErrSpace5", getErrSpace5());
        builder.append("ErrLineNumber", getErrLineNumber());
        return builder.toString();
	}
}
