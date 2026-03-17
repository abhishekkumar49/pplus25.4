package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.AprAprPfContractAcrAddrModel;

/* Modifications: ENH1290 */

public interface AprAprPfContractDao {
	
	public List<AprAprPfContractAcrAddrModel> selectListFromAprAprPfContract(AprAprPfContractAcrAddrModel model) throws DataAccessException;

	public List<AprAprPfContractAcrAddrModel> selectListFromAprAprPfContractAdd(AprAprPfContractAcrAddrModel model) throws DataAccessException;
}
