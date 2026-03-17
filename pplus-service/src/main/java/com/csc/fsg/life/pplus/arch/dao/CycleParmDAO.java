package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;
import org.springframework.dao.DataAccessException;
import com.csc.fsg.life.pplus.arch.bo.CycleParmModel;

/* Modifications: ENH1301 */

public interface CycleParmDAO {
	
	public List <CycleParmModel> selectListFromCycleParm(CycleParmModel model)
			throws DataAccessException;
	
	public void insert(CycleParmModel model);
	
	public void updateActiveInd(CycleParmModel model) throws DataAccessException;
	
	public void update(CycleParmModel model) throws DataAccessException;
	
	public void delete(String cycleQualifier) throws DataAccessException;
}
