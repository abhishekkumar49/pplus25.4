package com.csc.fsg.life.pplus.arch.dao;

/* Modifications: ENH0784 */

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.ProdfacompfaModel;

public interface Dists1ProdfacompfaDAO {
	public List <ProdfacompfaModel> selectListFromDistProdfaCompfa(ProdfacompfaModel prodfaCompfa) throws DataAccessException;
	
	public List <ProdfacompfaModel> selectListFromProdfacompfaForDistribution(ProdfacompfaModel prodfaCompfa) throws DataAccessException;
	
}