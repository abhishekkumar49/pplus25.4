package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.pplus.arch.bo.TobgoModel;

/**
	Data access interface for table TOBGO.
**/
public interface TobgoDAO
{


	public List<TobgoModel> selectWildcardFromTOBGO(TobgoModel model);
}
