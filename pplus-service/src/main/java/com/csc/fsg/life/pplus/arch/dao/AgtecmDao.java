package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.pplus.arch.bo.AgtecmModel;

/* Modifications: ENH1319 */

public interface AgtecmDao {

	public List<AgtecmModel> selectListFromAgtecm(AgtecmModel model);
}
