package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.Distributor_definitionModel;

/* Modifications: T0202, T0199 */

@ServiceMetaData (functionalId = "rules.maintenance.distributorDefinitionsService")
public interface DistributorDefinitionsService extends Service 
{
	/**
	 * Fetch distribution definition list
	 * 
	 * @param context
	 *            User session-specific run-time information.
	 * 
	 * @param model
	 *            Encapsulated search input data.
	 * 
	 * @return The list of all distribution definition
	 * 
	 * @exception DataAccessException
	 */
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<Distributor_definitionModel> getDistributordefinitionsList(
			UserContext context, Distributor_definitionModel model)
			throws BusinessException, DataAccessException;

	/**
	 * Add distribution definition 
	 * 
	 * @param context
	 *            User session-specific run-time information.
	 * 
	 * @param Distributor_definitionModel
	 *            Encapsulated input data to be added to DISTRIBUTOR_DEFINITION.
	 *            
	 * 
	 * @return The list of all distribution definition.
	 * 
	 * @exception DataAccessException
	 */
	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public void addDistributorDefinition(UserContext context,
			Distributor_definitionModel model) throws BusinessException, DataAccessException;

	/**
	 * Update distribution definition
	 * 
	 * @param context
	 *            User session-specific run-time information.
	 * 
	 * @param Distributor_definitionModel
	 *            Encapsulated input data to be updated to DISTRIBUTOR_DEFINITION.
	 * 
	 * @return integer value to indicate whether data is updated successfully or
	 *         not.
	 * 
	 * @exception DataAccessException
	 */
	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public	void updateDistributorDefinition(UserContext context,
			Distributor_definitionModel model) throws BusinessException, DataAccessException;

	/**
	 * Delete distribution definition
	 * 
	 * @param context
	 *            User session-specific run-time information.
	 * 
	 * @param Distributor_definitionModel
	 *            Encapsulated input data to be deleted from DISTRIBUTOR_DEFINITION.
	 *            
	 * @return integer value to indicate whether data is deleted successfully or
	 *         not.
	 * 
	 * @exception DataAccessException
	 */
	@ServiceMetaData(serviceEventType = ServiceEventType.DELETE)
	public void deleteDistributorDefinition(UserContext context,
			Distributor_definitionModel model) throws BusinessException, DataAccessException;
}
