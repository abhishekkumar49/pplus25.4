package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.StateTaxExemptionsModel;

/* Modifications: ENH1280, ENH1312 */

public interface StateTaxExemptionsDAO {

	public List<StateTaxExemptionsModel> getStateTaxExemptionsData(StateTaxExemptionsModel model) throws DataAccessException;
	
	public StateTaxExemptionsModel getStateTaxExemptionRecord(StateTaxExemptionsModel model) throws DataAccessException;
	
	}
