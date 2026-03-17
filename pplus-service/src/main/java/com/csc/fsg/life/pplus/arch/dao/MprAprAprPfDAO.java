package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.MprAprAprpfModel;

/* Modifications: ENH1148 */

public interface MprAprAprPfDAO {

	public List<MprAprAprpfModel> selectListFromMprAprAprpf(MprAprAprpfModel model) throws DataAccessException;

}
