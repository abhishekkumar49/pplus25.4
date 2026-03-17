package com.csc.fsg.life.pplus.arch.bo;

/*Modifications: ENH1152 */

import java.util.Date;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;


public interface ApproverModel extends UserContextAware {

	
	public void setApproverUserId(String value);
	
	/**
	 *  Returns the current value of the approverUserId property.
	 *  @return The value of the approverUserId property.
	 *  @see #setApproverUserId
	 */
	@MetaData (size=8, scale=0, offset=0, required=false)
	public String getApproverUserId();
	
	/**
     * Set the value of approvalDate.
	 * @param value the new value of approvalDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getApprovalDate
	 */
	public void setApprovalDate(Date value);
	
	/**
     * Get the value of approvalDate.
     * @return the value of approvalDate.
	 * @see #setApprovalDate
     */
   
    public Date getApprovalDate();
}
