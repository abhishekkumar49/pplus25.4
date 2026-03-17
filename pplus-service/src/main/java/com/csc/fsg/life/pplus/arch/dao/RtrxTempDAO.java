package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

/* Modifications: ENH1273*/

import com.csc.fsg.life.pplus.arch.bo.RtrxTempModel;

public interface RtrxTempDAO {

	public List<RtrxTempModel> selectListFromRtrxTemp(RtrxTempModel model) throws DataAccessException;
	
	public int deleteRtrxTemp(RtrxTempModel model) throws DataAccessException ;
	}
