package com.csc.fsg.life.pplus.producer.copyobject;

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

import com.csc.fsg.life.pplus.producer.bo.MassTerminationRecord;
import com.csc.fsg.life.pplus.producer.bo.MassTerminationRecordAgentIdList;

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
 *  Copy Object class that represents copybook CXGDOMT1.
 */
public class MassTerminationRecordCopyObject
    extends CopyObject 
    implements MassTerminationRecord 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
  
    /** List to support MassTerminationRecordAgentIdList occurs. */
    private List<MassTerminationRecordAgentIdList> massTerminationRecordAgentIdList;

    /**
	 * Default MassTerminationRecordCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public MassTerminationRecordCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[692];
        setCompanyCode("");
        setMasterAgentId("");
        massTerminationRecordAgentIdList = new FixedSizeArrayList<MassTerminationRecordAgentIdList>(50);
        MassTerminationRecordAgentIdListCopyObject massTerminationRecordAgentIdListCopyObject = new MassTerminationRecordAgentIdListCopyObject();
        for (int i=0; i<50; i++) {
            int start = 13 + (i * 13);
            int end = start + 13;
            replaceBytes(start, end, massTerminationRecordAgentIdListCopyObject.toBytes());
        }
        setTerminationAction("");
        try {
        	setTerminationDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
        } catch(Exception e) { 
            throw new CopyObjectException(e.getMessage()); 
        }
        setTerminationReason("");
        setTerminateDownlineSw("");
        setRecoupSw("");
        setRevertToInd("");
        setRevertToAgentId("");
        setRevertToAgentProfile("");
        setReversionOverrideSw("");
        setMassTermInd("");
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
        //bypass occurs group massTerminationRecordAgentIdList
        setTerminationAction(getDefaultString("terminationAction", MassTerminationRecord.class));
        setTerminationReason(getDefaultString("terminationReason", MassTerminationRecord.class));
        setRevertToInd(getDefaultString("revertToInd", MassTerminationRecord.class));

        initialized = true;
    }

    /**
	 * Create a MassTerminationRecordCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public MassTerminationRecordCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 692)
            throw new CopyObjectException("Invalid length for MassTerminationRecord copybook, length must be less than 692 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
        massTerminationRecordAgentIdList = new FixedSizeArrayList<MassTerminationRecordAgentIdList>(50);
        for (int i=0; i<50; i++) {
            int start = 13 + (i * 13);
            int end = start + 13;
            MassTerminationRecordAgentIdListCopyObject massTerminationRecordAgentIdListCopyObject = new MassTerminationRecordAgentIdListCopyObject(userContext, getBytes(start, end));
            if (massTerminationRecordAgentIdListCopyObject.isMassTerminationRecordAgentIdListPopulated())
                massTerminationRecordAgentIdList.add(massTerminationRecordAgentIdListCopyObject);
            else
                break;
        }
    }

	/**
	 * Returns the copybook name.
	 * @return the copybook name.
	 */
	public String getCopybookName()
	{
		return "CXGDOMT1";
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
        for (int i=0; i<massTerminationRecordAgentIdList.size(); i++) {
            int start = 13 + (i * 13);
            int end = start + 13;
            replaceBytes(start, end, ((MassTerminationRecordAgentIdListCopyObject)massTerminationRecordAgentIdList.get(i)).toBytes());
        }
        
        MassTerminationRecordAgentIdListCopyObject massTerminationRecordAgentIdListCopyObject = new MassTerminationRecordAgentIdListCopyObject();
        for (int i=massTerminationRecordAgentIdList.size(); i<50; i++) {
            int start = 13 + (i * 13);
            int end = start + 13;
            replaceBytes(start, end, massTerminationRecordAgentIdListCopyObject.toBytes());
        }
        return bytes;
    }
    
    /**
     * Get the value of companyCode.
	 * @return the value of companyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCompanyCode
     */
    public String getCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(0, 3)).trim();
    }
    	
    /**
     * Set the value of companyCode.
	 * @param value the new value of companyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCompanyCode
     */
    public void setCompanyCode(String value)
        throws CopyObjectException
    {
        validateString("companyCode", 3, value);
        replaceBytes(0, 3, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of masterAgentId.
	 * @return the value of masterAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMasterAgentId
     */
    public String getMasterAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(3, 13)).trim();
    }
    	
    /**
     * Set the value of masterAgentId.
	 * @param value the new value of masterAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMasterAgentId
     */
    public void setMasterAgentId(String value)
        throws CopyObjectException
    {
        validateString("masterAgentId", 10, value);
        replaceBytes(3, 13, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get List supporting massTerminationRecordAgentIdList occurs.
	 * @return the list supporting massTerminationRecordAgentIdList occurs.
	 */
    public List<MassTerminationRecordAgentIdList> getMassTerminationRecordAgentIdList() {
        return massTerminationRecordAgentIdList;
    }
    
    /**
     * Create an new instance of MassTerminationRecordAgentIdListCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public MassTerminationRecordAgentIdList createMassTerminationRecordAgentIdList() 
        throws CopyObjectException
    {
        MassTerminationRecordAgentIdListCopyObject obj = new MassTerminationRecordAgentIdListCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of MassTerminationRecordAgentIdListCopyObject from List supporting massTerminationRecordAgentIdList occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeMassTerminationRecordAgentIdList(MassTerminationRecordAgentIdList value) {
        return massTerminationRecordAgentIdList.remove(value);
    }
    
    /**
     * Get the value of terminationAction.
	 * @return the value of terminationAction.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTerminationAction
     */
    public String getTerminationAction()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(663, 664)).trim();
    }
    	
    /**
     * Set the value of terminationAction.
	 * @param value the new value of terminationAction.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTerminationAction
     */
    public void setTerminationAction(String value)
        throws CopyObjectException
    {
        validateString("terminationAction", 1, value);
        replaceBytes(663, 664, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of terminationDate.
	 * @return the value of terminationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTerminationDate
     */
    public Date getTerminationDate()
    {
        return getDate(664, 672);
    }
    	
    /**
     * Set the value of terminationDate.
	 * @param value the new value of terminationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTerminationDate
     */
    public void setTerminationDate(Date value)
        throws CopyObjectException
    {
        setDate("terminationDate", 664, 672, value);
    }
    
    /**
     * Get the value of terminationReason.
	 * @return the value of terminationReason.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTerminationReason
     */
    public String getTerminationReason()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(672, 674)).trim();
    }
    	
    /**
     * Set the value of terminationReason.
	 * @param value the new value of terminationReason.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTerminationReason
     */
    public void setTerminationReason(String value)
        throws CopyObjectException
    {
        validateString("terminationReason", 2, value);
        replaceBytes(672, 674, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of terminateDownlineSw.
	 * @return the value of terminateDownlineSw.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTerminateDownlineSw
     */
    public String getTerminateDownlineSw()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(674, 675)).trim();
    }
    	
    /**
     * Set the value of terminateDownlineSw.
	 * @param value the new value of terminateDownlineSw.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTerminateDownlineSw
     */
    public void setTerminateDownlineSw(String value)
        throws CopyObjectException
    {
        validateString("terminateDownlineSw", 1, value);
        replaceBytes(674, 675, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of recoupSw.
	 * @return the value of recoupSw.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRecoupSw
     */
    public String getRecoupSw()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(675, 676)).trim();
    }
    	
    /**
     * Set the value of recoupSw.
	 * @param value the new value of recoupSw.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRecoupSw
     */
    public void setRecoupSw(String value)
        throws CopyObjectException
    {
        validateString("recoupSw", 1, value);
        replaceBytes(675, 676, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of revertToInd.
	 * @return the value of revertToInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRevertToInd
     */
    public String getRevertToInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(676, 677)).trim();
    }
    	
    /**
     * Set the value of revertToInd.
	 * @param value the new value of revertToInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRevertToInd
     */
    public void setRevertToInd(String value)
        throws CopyObjectException
    {
        validateString("revertToInd", 1, value);
        replaceBytes(676, 677, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of revertToAgentId.
	 * @return the value of revertToAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRevertToAgentId
     */
    public String getRevertToAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(677, 687)).trim();
    }
    	
    /**
     * Set the value of revertToAgentId.
	 * @param value the new value of revertToAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRevertToAgentId
     */
    public void setRevertToAgentId(String value)
        throws CopyObjectException
    {
        validateString("revertToAgentId", 10, value);
        replaceBytes(677, 687, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of revertToAgentProfile.
	 * @return the value of revertToAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRevertToAgentProfile
     */
    public String getRevertToAgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(687, 690)).trim();
    }
    	
    /**
     * Set the value of revertToAgentProfile.
	 * @param value the new value of revertToAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRevertToAgentProfile
     */
    public void setRevertToAgentProfile(String value)
        throws CopyObjectException
    {
        validateString("revertToAgentProfile", 3, value);
        replaceBytes(687, 690, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of reversionOverrideSw.
	 * @return the value of reversionOverrideSw.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReversionOverrideSw
     */
    public String getReversionOverrideSw()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(690, 691)).trim();
    }
    	
    /**
     * Set the value of reversionOverrideSw.
	 * @param value the new value of reversionOverrideSw.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getReversionOverrideSw
     */
    public void setReversionOverrideSw(String value)
        throws CopyObjectException
    {
        validateString("reversionOverrideSw", 1, value);
        replaceBytes(690, 691, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of massTermInd.
	 * @return the value of massTermInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMassTermInd
     */
    public String getMassTermInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(691, 692)).trim();
    }
    	
    /**
     * Set the value of massTermInd.
	 * @param value the new value of massTermInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMassTermInd
     */
    public void setMassTermInd(String value)
        throws CopyObjectException
    {
        validateString("massTermInd", 1, value);
        replaceBytes(691, 692, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

        validate(getMassTerminationRecordAgentIdList(), e);
		validateField("terminationAction", getTerminationAction(), e);
		validateField("terminationReason", getTerminationReason(), e);
		validateField("revertToInd", getRevertToInd(), e);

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
        addDetail(prefix, "CompanyCode", detailList);
        addDetail(prefix, "MasterAgentId", detailList);
		detailList.addAll(HistoryDetailItem.buildList(prefix + "MassTerminationRecordAgentIdList", getMassTerminationRecordAgentIdList()));
        addDetail(prefix, "TerminationAction", detailList);
        addDetail(prefix, "TerminationDate", detailList);
        addDetail(prefix, "TerminationReason", detailList);
        addDetail(prefix, "TerminateDownlineSw", detailList);
        addDetail(prefix, "RecoupSw", detailList);
        addDetail(prefix, "RevertToInd", detailList);
        addDetail(prefix, "RevertToAgentId", detailList);
        addDetail(prefix, "RevertToAgentProfile", detailList);
        addDetail(prefix, "ReversionOverrideSw", detailList);
        addDetail(prefix, "MassTermInd", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("CompanyCode", getCompanyCode());
        builder.append("MasterAgentId", getMasterAgentId());
        builder.append("MassTerminationRecordAgentIdList", getMassTerminationRecordAgentIdList());
        builder.append("TerminationAction", getTerminationAction());
        builder.append("TerminationDate", getTerminationDate());
        builder.append("TerminationReason", getTerminationReason());
        builder.append("TerminateDownlineSw", getTerminateDownlineSw());
        builder.append("RecoupSw", getRecoupSw());
        builder.append("RevertToInd", getRevertToInd());
        builder.append("RevertToAgentId", getRevertToAgentId());
        builder.append("RevertToAgentProfile", getRevertToAgentProfile());
        builder.append("ReversionOverrideSw", getReversionOverrideSw());
        builder.append("MassTermInd", getMassTermInd());
        return builder.toString();
	}
}
