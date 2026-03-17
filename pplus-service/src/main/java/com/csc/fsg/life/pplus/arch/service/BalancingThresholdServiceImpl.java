package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.CkptthldModel;
import com.csc.fsg.life.pplus.arch.dao.CkptthldDAO;
import com.csc.fsg.life.pplus.arch.dao.CkptthldDAOImpl;

/* Modifications: T0199 */

@Service("balancingThresholdService")
public class BalancingThresholdServiceImpl extends BusinessService
    implements BalancingThresholdService
{
	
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
	@Override
	public List<CkptthldModel> getBalancingThresholdList(UserContext context,
			CkptthldModel model) throws DataAccessException {
		return getCkptthldDao(context).selectListFromCKPTTHLD(model);
	}
	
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
	@Override
	public void addBalancingThreshold(UserContext context,
			CkptthldModel model) throws DataAccessException {
		getCkptthldDao(context).insertCKPTTHLD(model);
	}
	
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
	@Override
	public void updateBalancingThreshold(UserContext context, CkptthldModel model)
			throws DataAccessException {
		getCkptthldDao(context).updateCKPTTHLD(model);
	}
	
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
	@Override
	public void deleteBalancingThreshold(UserContext context, CkptthldModel model)
			throws DataAccessException {
		getCkptthldDao(context).deleteCKPTTHLD(model);
	}
	
	private CkptthldDAO getCkptthldDao(UserContext context) {
		return (new CkptthldDAOImpl(context));
	}
}
