package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.VendorExtract;
import com.csc.fsg.life.pplus.arch.bo.VenextModel;

/* Modifications: ENH1247, T0202 */

@ServiceMetaData(functionalId = "rules.maintenance.vendorextractService")
public interface VendorExtractRuleService extends Service {

	/**
	 * Fetch Vendor Extract Rules list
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
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<VenextModel> getVenextList(UserContext context, VenextModel model) throws BusinessException, DataAccessException;

	/**
	 * Add new Vendor Extract Rule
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
	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public VenextModel addVenextRule(UserContext context, VenextModel model) throws BusinessException, DataAccessException;

	/**
	 * Update existing Vendor Extract Rule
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
	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public int updateVenextRule(UserContext context, VenextModel model) throws BusinessException, DataAccessException;

	/**
	 * Delete existing Vendor Extract Rule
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
	@ServiceMetaData(serviceEventType = ServiceEventType.DELETE)
	public int deleteVenextRule(UserContext context, VenextModel model) throws BusinessException, DataAccessException;

	void add(ServiceParam param, VendorExtract vendorExtract)
			throws BusinessException, ServiceManagerException;

	void update(ServiceParam param, VendorExtract vendorExtract)
			throws BusinessException, ServiceManagerException;

	void delete(ServiceParam param, VendorExtract vendorExtract)
			throws BusinessException, ServiceManagerException;
}
