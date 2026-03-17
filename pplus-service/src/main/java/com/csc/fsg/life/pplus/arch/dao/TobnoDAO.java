package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.pplus.arch.bo.TobnoModel;

/**
	Data access interface for table TOBNO.
**/
public interface TobnoDAO
{
	public List<TobnoModel> selectWildcardFromTOBNO(TobnoModel model);
}
