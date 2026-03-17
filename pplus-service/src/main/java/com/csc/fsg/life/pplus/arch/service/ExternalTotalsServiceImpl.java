package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.CtltotModel;
import com.csc.fsg.life.pplus.arch.bo.Ctltots2Model;
import com.csc.fsg.life.pplus.arch.dao.CtltotCtltots2DAO;
import com.csc.fsg.life.pplus.arch.dao.CtltotCtltots2DAOImpl;
import com.csc.fsg.life.pplus.arch.dao.CtltotDAO;
import com.csc.fsg.life.pplus.arch.dao.CtltotDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.Ctltots2DAO;
import com.csc.fsg.life.pplus.arch.dao.Ctltots2DAOImpl;

/* Modifications: T0199 */

@Service("externalTotalsService")
public class ExternalTotalsServiceImpl extends BusinessService
    implements ExternalTotalsService
{
	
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
	@Override
	public List<CtltotModel> getExternalControlTotalsList(UserContext context,
			CtltotModel model) throws DataAccessException {
		
		return getCtltotCtltots2DAO(context).selectListFromCtltotCtltots2(model);
	}
	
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
	@Override
	public void addExternalControlTotals(UserContext context,
			CtltotModel ctltotModel, Ctltots2Model ctltots2Model)
			throws DataAccessException {

		getCtltotDao(context).insertCTLTOT(ctltotModel);
		getCtltots2Dao(context).insertCTLTOTS2(ctltots2Model);
	}
	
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
	@Override
	public void updateExternalControlTotals(UserContext context,
			CtltotModel ctltotModel, Ctltots2Model ctltots2Model)
			throws DataAccessException {
		
		getCtltotDao(context).updateCTLTOT(ctltotModel);
		getCtltots2Dao(context).updateCTLTOTS2(ctltots2Model);
	}
	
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
	@Override
	public void deleteExternalControlTotals(UserContext context,
			CtltotModel ctltotModel, Ctltots2Model ctltots2Model)
			throws DataAccessException {
		
		getCtltotDao(context).deleteCTLTOT(ctltotModel);
		getCtltots2Dao(context).deleteCTLTOTS2(ctltots2Model);
	}
	
	private CtltotDAO getCtltotDao(UserContext context) {
		return (new CtltotDAOImpl(context));
	}

	private Ctltots2DAO getCtltots2Dao(UserContext context) {
		return (new Ctltots2DAOImpl(context));
	}
	
	private CtltotCtltots2DAO getCtltotCtltots2DAO(UserContext context) {
		return (new CtltotCtltots2DAOImpl(context));
	}
}
