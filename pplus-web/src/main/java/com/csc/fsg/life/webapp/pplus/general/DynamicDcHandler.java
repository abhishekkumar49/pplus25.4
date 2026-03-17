package com.csc.fsg.life.webapp.pplus.general;

import java.io.Serializable;
import java.util.List;

import com.csc.fsg.life.biz.exception.BusinessException;
//import com.csc.fsg.life.webapp.pplus.history.TrxHistoryDetailSupplier;
//import com.csc.fsg.life.pplus.arch.bo.ContractHistoryIndexReturnedHistoryData;
//import com.csc.fsg.life.pplus.arch.bo.DataCollectIndexLineData;

/* Modifications: ENHT0085, WMA-844, T0158 */

/**
 * Interface used to implement dynamic navigation for data collect and revolving
 * error detail.
 */
public interface DynamicDcHandler
	extends Serializable
{
	/**
	 * @return List of transaction codes indicating types of transaction handled
	 *         by the implementor of this interface.
	 */
	public List<String> getHandledTrxCodes();

	/**
	 * This method returns a string used by the JSF framework to navigate to the
	 * page used for detailing of the event in the object <code>bo</code>.
	 * 
	 * @param bo
	 *        The inflated business object returned from the data collect or
	 *        revolving error detail event.
	 * 
	 * @param associatedPolicy
	 *        true if policy exists
	 */
	public String handle(Object bo, boolean associatedPolicy);

	/**
	 * This method returns a string used by the JSF framework to navigate to the
	 * page used for detailing of the event represented by the index row object
	 * <code>indexRow</code>.
	 * 
	 * @param indexRow
	 *        Index row object containing data used to facilitate display of the
	 *        row, as well as key data required to retrieve the actual event
	 *        transaction object.<br>
	 *        <code>indexRow</code> is an occurrence of index row in the
	 *        copybook used to support Data Collect/Revolving Error page.
	 * @param detailSupplier
	 *        A convenience class used to retrieve detail transaction, if
	 *        contents of <code>indexRow</code> should contain insufficient
	 *        information to determine value of returned navigation rule.
	 * @param associatedPolicy
	 *        true if policy exists
	 */
//	public String handle(DataCollectIndexLineData indexRow, DataCollectDetailSupplier detailSupplier, boolean associatedPolicy)
//		throws BusinessException;

	/**
	 * This method returns a string used by the JSF framework to navigate to the
	 * page used for detailing of the event represented by the index row object
	 * <code>indexRow</code>.
	 * 
	 * @param indexRow
	 *        Index row object containing data used to facilitate display of the
	 *        row, as well as key data required to retrieve the actual event
	 *        transaction object.<br>
	 *        <code>indexRow</code> is an occurrence of index row in the
	 *        copybook used to support Transaction History page.
	 * @param detailSupplier
	 *        A convenience class used to retrieve detail transaction, if
	 *        contents of <code>indexRow</code> should contain insufficient
	 *        information to determine value of returned navigation rule.
	 * @param associatedPolicy
	 *        true if policy exists
	 */
//	public String handle(ContractHistoryIndexReturnedHistoryData indexRow, TrxHistoryDetailSupplier detailSupplier, boolean associatedPolicy)
//		throws BusinessException;
}
