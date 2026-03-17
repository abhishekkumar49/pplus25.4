package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.Distributor_definitionModel;
import com.csc.fsg.life.pplus.arch.dao.Distributor_definitionDAO;
import com.csc.fsg.life.pplus.arch.dao.Distributor_definitionDAOImpl;

/* Modifications: T0199 */

@Service("distributorDefinitionsService")
public class DistributorDefinitionsServiceImpl extends BusinessService
    implements DistributorDefinitionsService
{
    
	/**
	 * Fetch Distributor Definition list
	 * 
	 * @param context
	 *            User session-specific run-time information.
	 * 
	 * @param model
	 *            Encapsulated search input data.
	 * 
	 * @return The list of all external control totals.
	 * 
	 * @exception DataAccessException
	 */
	@Override
	public List<Distributor_definitionModel> getDistributordefinitionsList(UserContext context,
			Distributor_definitionModel model) throws DataAccessException {
		
		return getDistributor_definitionDao(context).selectListFromDISTRIBUTOR_DEFINITION(model);
	}
    
	/**
	 * Add Distributor Definition
	 * 
	 * @param context
	 *            User session-specific run-time information.
	 * 
	 * @param model
	 *            Encapsulated input data to be added to DISTRIBUTOR_DEFINITION.
	 *            
	 * @return 
	 * 
	 * @exception DataAccessException
	 */
	@Override
	public void addDistributorDefinition(UserContext context, Distributor_definitionModel model)
			throws DataAccessException {

		getDistributor_definitionDao(context).insertDISTRIBUTOR_DEFINITION(model);
	}
	
	/**
	 * Update Distributor Definition
	 * 
	 * @param context
	 *            User session-specific run-time information.
	 * 
	 * @param model
	 *            Encapsulated input data to be updated to DISTRIBUTOR_DEFINITION.
	 *            
	 * @return integer value to indicate whether data is updated successfully or
	 *         not.
	 * 
	 * @exception DataAccessException
	 */
	@Override
	public void updateDistributorDefinition(UserContext context, Distributor_definitionModel model)
			throws DataAccessException {
		getDistributor_definitionDao(context).updateDISTRIBUTOR_DEFINITION(model);
				
	}
	
	/**
	 * Delete Distributor Definition record
	 * 
	 * @param context
	 *            User session-specific run-time information.
	 * 
	 * @param model
	 *            Encapsulated input data to be deleted from DISTRIBUTOR_DEFINITION.
	 *            
	 * 
	 * @return integer value to indicate whether data is deleted successfully or
	 *         not.
	 * 
	 * @exception DataAccessException
	 */
	@Override
	public void deleteDistributorDefinition(UserContext context, Distributor_definitionModel model)
			throws DataAccessException {
		getDistributor_definitionDao(context).deleteDISTRIBUTOR_DEFINITION(model);
	}
	
	private Distributor_definitionDAO getDistributor_definitionDao(UserContext context) {
		return (new Distributor_definitionDAOImpl(context));
	}

	
}
