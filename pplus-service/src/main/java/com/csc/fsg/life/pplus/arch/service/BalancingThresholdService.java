package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.CkptthldModel;

/* Modifications: T0202, T0199 */

@ServiceMetaData(functionalId = "rules.maintenance.balancingthresholdService")
public interface BalancingThresholdService extends Service {

	/**
	 * Fetch Balancing Threshold list
	 * 
	 * @param context
	 *            User session-specific run-time information.
	 * 
	 * @param model
	 *            Encapsulated search input data.
	 * 
	 * @return The list of all Balancing Threshold records.
	 * 
	 * @exception DataAccessException
	 */
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<CkptthldModel> getBalancingThresholdList(UserContext context, CkptthldModel model) throws BusinessException, DataAccessException;

	/**
	 * Add new Balancing Threshold row
	 * 
	 * @param context
	 *            User session-specific run-time information.
	 * 
	 * @param model
	 *            Encapsulated input data to be added to CKPTTHLD.
	 * 
	 * @return The newly added Encapsulated data.
	 * 
	 * @exception DataAccessException
	 */
	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public void addBalancingThreshold(UserContext context, CkptthldModel model) throws BusinessException, DataAccessException;

	/**
	 * Update existing Balancing Threshold row
	 * 
	 * @param context
	 *            User session-specific run-time information.
	 * 
	 * @param model
	 *            Encapsulated input data to be updated to CKPTTHLD.
	 * 
	 * @return integer value to indicate whether data is updated successfully or
	 *         not.
	 * 
	 * @exception DataAccessException
	 */
	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public void updateBalancingThreshold(UserContext context, CkptthldModel model) throws BusinessException, DataAccessException;

	/**
	 * Delete existing Balancing Threshold row
	 * 
	 * @param context
	 *            User session-specific run-time information.
	 * 
	 * @param model
	 *            Encapsulated input data to be added from CKPTTHLD.
	 * 
	 * @return integer value to indicate whether data is deleted successfully or
	 *         not.
	 * 
	 * @exception DataAccessException
	 */
	@ServiceMetaData(serviceEventType = ServiceEventType.DELETE)
	public void deleteBalancingThreshold(UserContext context, CkptthldModel model) throws BusinessException, DataAccessException;
}
