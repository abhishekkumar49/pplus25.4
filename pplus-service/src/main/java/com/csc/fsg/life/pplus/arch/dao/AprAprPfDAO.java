package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.AprAprPfContractAcrAddrModel;
import com.csc.fsg.life.pplus.arch.bo.AprAprpfModel;

/* Modifications: ENH1148, ENH1290 */

public interface AprAprPfDAO {

	public List<AprAprpfModel> selectListFromAprAprpf(AprAprpfModel model) throws DataAccessException;

	public List<AprAprPfContractAcrAddrModel> selectListFromAprByCompanyCodeAndTemplateId(
			AprAprPfContractAcrAddrModel model) throws DataAccessException;
}
