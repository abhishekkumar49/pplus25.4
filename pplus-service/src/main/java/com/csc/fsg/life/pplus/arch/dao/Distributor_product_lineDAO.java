package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.pplus.arch.bo.Distributor_product_lineModel;

/* Modifications: T0199 */

/**
	Data access interface for table DISTRIBUTOR_PRODUCT_LINE.
**/
public interface Distributor_product_lineDAO
{

	/**
	 *	Query DISTRIBUTOR_PRODUCT_LINE for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromDISTRIBUTOR_PRODUCT_LINE(Distributor_product_lineModel model);

	public void insertIntoDISTRIBUTOR_PRODUCT_LINE(Distributor_product_lineModel model);

	public void updateDISTRIBUTOR_PRODUCT_LINE(Distributor_product_lineModel model);

	public void deleteFromDISTRIBUTOR_PRODUCT_LINE(Distributor_product_lineModel model);
}
