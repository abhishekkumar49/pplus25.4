package com.csc.fsg.life.pplus.arch.dao;

/* Modifications: ENH1273 */

import java.util.List;

import com.csc.fsg.life.pplus.arch.bo.Rtrxs2TobroModel;

public interface Rtrxs2TobroDAO {

	public List<Rtrxs2TobroModel> selectListFromRtrxs2Tobro(Rtrxs2TobroModel model);
}
