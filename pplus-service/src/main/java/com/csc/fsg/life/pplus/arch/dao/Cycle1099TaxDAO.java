package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.Cycle1099TaxModel;

/* Modifications: ENH1301 */

public interface Cycle1099TaxDAO {

	public List<Cycle1099TaxModel> selectListFromCycleTax1099(Cycle1099TaxModel model) throws DataAccessException;

	public void insertTax1099Record(Cycle1099TaxModel model) throws DataAccessException;

	public void deleteTaxRecordsByCycleQualifier(String cycleQualifier) throws DataAccessException;

}
