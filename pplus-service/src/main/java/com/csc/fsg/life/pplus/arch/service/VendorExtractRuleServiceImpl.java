package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.VendorExtract;
import com.csc.fsg.life.pplus.arch.bo.VenextModel;
import com.csc.fsg.life.pplus.arch.dao.VenextDAO;
import com.csc.fsg.life.pplus.arch.dao.VenextDAOImpl;
/* Modifications: ENH1247 */

@Service("vendorExtractRuleService")
public class VendorExtractRuleServiceImpl extends BusinessService
    implements VendorExtractRuleService
{
	
	public VendorExtractRuleServiceImpl(){
		eventId = "E0282";
	}
	/**
	 * Fetch Vendor Extract Rule list
	 * 
	 * @param context
	 *            User session-specific run-time information.
	 * 
	 * @param model
	 *            Encapsulated search input data.
	 * 
	 * @return The list of all Vendor Extract Rule records.
	 * 
	 * @exception DataAccessException
	 */
	@SuppressWarnings("unchecked")
	@Override
	public List<VenextModel> getVenextList(UserContext context,
			VenextModel model) throws DataAccessException {
		return getVenextDao(context).selectListFromVENEXT(model);
	}



	/**
	 * Add new Vendor Extract Rule row
	 * 
	 * @param context
	 *            User session-specific run-time information.
	 * 
	 * @param model
	 *            Encapsulated input data to be added to VENEXT.
	 * 
	 * @return The newly added Encapsulated data.
	 * 
	 * @exception DataAccessException
	 */
	@Override
	public VenextModel addVenextRule(UserContext context,
			VenextModel model) throws DataAccessException {
//		return getVenextDao(context).insertVENEXT(model);
		return null;
	}
	
	/**
	 * Update existing Vendor Extract Rule row
	 * 
	 * @param context
	 *            User session-specific run-time information.
	 * 
	 * @param model
	 *            Encapsulated input data to be updated to VENEXT.
	 * 
	 * @return integer value to indicate whether data is updated successfully or
	 *         not.
	 * 
	 * @exception DataAccessException
	 */
	@Override
	public int updateVenextRule(UserContext context, VenextModel model)
			throws DataAccessException {
//		return getVenextDao(context).updateVENEXT(model);
		return 0;
	}
	
	/**
	 * Delete existing Vendor Extract Rule row
	 * 
	 * @param context
	 *            User session-specific run-time information.
	 * 
	 * @param model
	 *            Encapsulated input data to be added from VENEXT.
	 * 
	 * @return integer value to indicate whether data is deleted successfully or
	 *         not.
	 * 
	 * @exception DataAccessException
	 */
	@Override
	public int deleteVenextRule(UserContext context, VenextModel model)
			throws DataAccessException {
//		return getVenextDao(context).deleteVENEXT(model);
		return 0;
	}
	
    // Add
	@Override
    public void add(ServiceParam param, VendorExtract vendorExtract)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("VendorExtractRuleService.add");
        smi.addInputObject(vendorExtract);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Update
	@Override
   public void update(ServiceParam param, VendorExtract vendorExtract)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("VendorExtractRuleService.update");
        smi.addInputObject(vendorExtract);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Delete
	@Override
   public void delete(ServiceParam param, VendorExtract vendorExtract)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_DELETE);
		smi.setEventName("VendorExtractRuleService.delete");
        smi.addInputObject(vendorExtract);
		
		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    

	private VenextDAO getVenextDao(UserContext context) {
		return (new VenextDAOImpl(context));
	}
}
