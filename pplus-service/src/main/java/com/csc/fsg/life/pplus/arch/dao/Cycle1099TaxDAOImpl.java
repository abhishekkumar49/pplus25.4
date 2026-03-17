package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.Cycle1099TaxModel;

/* Modifications: ENH1301 */

public class Cycle1099TaxDAOImpl extends BaseSqlSessionSupport implements Cycle1099TaxDAO {

	public Cycle1099TaxDAOImpl(UserContext context) {
		super(context);
	}

	@Override
	public List<Cycle1099TaxModel> selectListFromCycleTax1099(Cycle1099TaxModel model) throws DataAccessException {
		return getSqlSession().selectList("selectListFromCycle1099Tax", model);
	}

	@Override
	public void insertTax1099Record(Cycle1099TaxModel model) throws DataAccessException {
		getSqlSession().insert("insertTaxRecord", model);
	}

	@Override
	public void deleteTaxRecordsByCycleQualifier(String cycleQualifier) throws DataAccessException {
		getSqlSession().delete("deleteTaxRecordsByCycleQualifier", cycleQualifier);
	}

}
