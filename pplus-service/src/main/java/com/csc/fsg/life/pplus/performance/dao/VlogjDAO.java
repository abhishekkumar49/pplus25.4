package com.csc.fsg.life.pplus.performance.dao;

import java.util.List;

import com.csc.fsg.life.pplus.performance.bo.VlogjModel;

/* Modifications: T0190 */

/**
 * Data access interface for table VLOGJ.
 */
public interface VlogjDAO
{
	/**
	 * Query VLOGJ by using the primary keys in the given model.
	 * 
	 * @param model
	 *        The object containing primary key values to query on.
	 * @return the row object that matched the query.
	 */
	public VlogjModel selectByPrimaryKey(VlogjModel model);

	/**
	 * Query VLOGJ for one or many records. The query will be dynamically
	 * created based upon the populated attributes in the given model.
	 * 
	 * @param model
	 *        The object containing values to query on.
	 * @return the list of rows that matched the query.
	 */
	public List<VlogjModel> selectListFromVLOGJ(VlogjModel model);

	/**
	 * Query VLOGJ for one or many records. The query will be dynamically
	 * created based upon the populated attributes in the given model.
	 * <p>
	 * Any rows matching the currently-active Activity will be omitted from the
	 * returned list.
	 * 
	 * @param model
	 *        The object containing values to query on.
	 * @return the list of rows that matched the query.
	 */
	public List<VlogjModel> selectInactiveListFromVLOGJ(VlogjModel model);

	/**
	 * Delete one or more rows from VLOGJ, not including rows matching the
	 * currently-active Activity.
	 * 
	 * @param model
	 *        The object containing primary key values to query on.
	 */
	public void deleteInactive(VlogjModel model);

	/**
	 * Insert a list of rows into VLOGJ utilizing the data in the given model
	 * list.
	 */
	public void insertVLOGJ(final List<VlogjModel> modelList);
}
