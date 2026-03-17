package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.AprAprPfContractAcrAddrModel;

/* Modifications: ENH1290 */

public interface AprAprPfContractAcrAddrDAO {

	
	List<AprAprPfContractAcrAddrModel> selectListFromAprAprPfAcrAddrContract(AprAprPfContractAcrAddrModel model)
			throws DataAccessException;

	List<AprAprPfContractAcrAddrModel> selectListFromAprAprPfAcrAddrContractAddSearch(
			AprAprPfContractAcrAddrModel model) throws DataAccessException;

}
