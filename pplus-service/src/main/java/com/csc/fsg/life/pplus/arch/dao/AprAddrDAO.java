package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.pplus.arch.bo.AprAprPfContractAcrAddrModel;

/*Modifications: ENH1290*/

public interface AprAddrDAO
	{
		/**
		 * Query APR and ADDR for 1 or many records. The query
		 * will be dynamically created based upon the populated attributes in the
		 * given model.
		 * 
		 * @param model
		 *            The object containing values to query on.
		 * @return the list of rows that matched the query.
		 */
public List<AprAprPfContractAcrAddrModel> selectListFromAprAddrByCompanyCodeAndTemplateId(AprAprPfContractAcrAddrModel model);
}
