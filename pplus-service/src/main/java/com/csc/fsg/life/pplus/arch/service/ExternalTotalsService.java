package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.CtltotModel;
import com.csc.fsg.life.pplus.arch.bo.Ctltots2Model;

/* Modifications: T0202, T0199 */

@ServiceMetaData(functionalId = "rules.maintenance.externaltotalsService")
public interface ExternalTotalsService extends Service {
	/**
	 * Fetch external control totals list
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
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<CtltotModel> getExternalControlTotalsList(UserContext context, CtltotModel model) throws BusinessException, DataAccessException;

	/**
	 * Add external control totals
	 * 
	 * @param context
	 *            User session-specific run-time information.
	 * 
	 * @param ctltotModel
	 *            Encapsulated input data to be added to CTLTOT.
	 * 
	 * @param ctltots2Model
	 *            Encapsulated input data to be added to CTLTOTS2.
	 * 
	 * @return The list of all external control totals.
	 * 
	 * @exception DataAccessException
	 */
	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public void addExternalControlTotals(UserContext context, CtltotModel ctltotModel, Ctltots2Model ctltots2Model) throws BusinessException, DataAccessException;

	/**
	 * Update external control totals
	 * 
	 * @param context
	 *            User session-specific run-time information.
	 * 
	 * @param ctltotModel
	 *            Encapsulated input data to be updated to CTLTOT.
	 * 
	 * @param ctltots2Model
	 *            Encapsulated input data to be updated to CTLTOTS2.
	 * 
	 * @return integer value to indicate whether data is updated successfully or
	 *         not.
	 * 
	 * @exception DataAccessException
	 */
	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public void updateExternalControlTotals(UserContext context, CtltotModel ctltotModel, Ctltots2Model ctltots2Model) throws BusinessException, DataAccessException;

	/**
	 * Delete external control totals
	 * 
	 * @param context
	 *            User session-specific run-time information.
	 * 
	 * @param ctltotModel
	 *            Encapsulated input data to be deleted from CTLTOT.
	 * 
	 * @param ctltots2Model
	 *            Encapsulated input data to be added from CTLTOTS2.
	 * 
	 * @return integer value to indicate whether data is deleted successfully or
	 *         not.
	 * 
	 * @exception DataAccessException
	 */
	@ServiceMetaData(serviceEventType = ServiceEventType.DELETE)
	public void deleteExternalControlTotals(UserContext context, CtltotModel ctltotModel, Ctltots2Model ctltots2Model) throws BusinessException, DataAccessException;
}
