package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.ContedMprModel;

/* Modifications: ENH1246 */

public interface ContedMprDAO {

	public List<ContedMprModel> selectListFromContedAprMpr(ContedMprModel model)
			throws DataAccessException;

}
