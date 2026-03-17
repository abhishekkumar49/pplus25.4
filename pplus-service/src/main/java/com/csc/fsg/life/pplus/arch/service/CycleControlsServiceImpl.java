package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.Cycle1099TaxModel;
import com.csc.fsg.life.pplus.arch.bo.CycleABCExtractModel;
import com.csc.fsg.life.pplus.arch.bo.CycleCompExAccComLiabilityModel;
import com.csc.fsg.life.pplus.arch.bo.CycleParmModel;
import com.csc.fsg.life.pplus.arch.bo.CyclePendPayPurgeModel;
import com.csc.fsg.life.pplus.arch.bo.CycleYearRollOverModel;
import com.csc.fsg.life.pplus.arch.bo.CycleZeroCommDeleteModel;
import com.csc.fsg.life.pplus.arch.dao.Cycle1099TaxDAO;
import com.csc.fsg.life.pplus.arch.dao.Cycle1099TaxDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.CycleABCExtractDAO;
import com.csc.fsg.life.pplus.arch.dao.CycleABCExtractDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.CycleCompExAccComLiabilityDAO;
import com.csc.fsg.life.pplus.arch.dao.CycleCompExAccComLiabilityDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.CycleParmDAO;
import com.csc.fsg.life.pplus.arch.dao.CycleParmDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.CyclePendPayPurgeDAO;
import com.csc.fsg.life.pplus.arch.dao.CyclePendPayPurgeDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.CycleYearRolloverDAO;
import com.csc.fsg.life.pplus.arch.dao.CycleYearRolloverDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.CycleZeroCommDeleteDAO;
import com.csc.fsg.life.pplus.arch.dao.CycleZeroCommDeleteDAOImpl;

/* Modifications: ENH1301 */

@Service("cycleControlsService")
public class CycleControlsServiceImpl extends BusinessService implements CycleControlsService {

	@Override
	public List<CycleParmModel> getCycleControlsData(UserContext context, CycleParmModel model)
			throws DataAccessException {

		CycleParmDAO cycleParmDao = new CycleParmDAOImpl(context);
		return cycleParmDao.selectListFromCycleParm(model);
	}

	@Override
	public void addCycleControlsRecord(UserContext context, CycleParmModel cycleParmModel) throws DataAccessException {
		CycleParmDAO cycleParmDao = new CycleParmDAOImpl(context);
		cycleParmDao.insert(cycleParmModel);
	}

	@Override
	public void updateActiveInd(UserContext context, CycleParmModel model) throws DataAccessException {
		CycleParmDAO cycleParmDao = new CycleParmDAOImpl(context);
		cycleParmDao.updateActiveInd(model);
	}

	@Override
	public void updateCycleControlsRecord(UserContext context, CycleParmModel model) throws DataAccessException {
		CycleParmDAO cycleParmDao = new CycleParmDAOImpl(context);
		cycleParmDao.update(model);
	}

	@Override
	public void deleteCycleControlsRecord(UserContext context, String cycleQualifier) throws DataAccessException {
		CycleParmDAO cycleParmDao = new CycleParmDAOImpl(context);
		cycleParmDao.delete(cycleQualifier);
	}

	@Override
	public List<CycleYearRollOverModel> getRollOverData(UserContext context, CycleYearRollOverModel model)
			throws DataAccessException {

		CycleYearRolloverDAO cycleYearDao = new CycleYearRolloverDAOImpl(context);
		return cycleYearDao.selectListFromCycleRollOver(model);
	}

	@Override
	public void addRollOverRecords(UserContext context, CycleYearRollOverModel model) throws DataAccessException {
		CycleYearRolloverDAO cycleYearDao = new CycleYearRolloverDAOImpl(context);
		cycleYearDao.insertRollOverRecords(model);
	}

	@Override
	public void deleteRollOverRecordByCycleQualifier(UserContext context, String cycleQualifier)
			throws DataAccessException {
		CycleYearRolloverDAO cycleYearDao = new CycleYearRolloverDAOImpl(context);
		cycleYearDao.deleteRollOverRecordByCycleQualifier(cycleQualifier);
	}

	@Override
	public List<Cycle1099TaxModel> getTaxReportData(UserContext context, Cycle1099TaxModel model)
			throws DataAccessException {

		Cycle1099TaxDAO cycleTaxDao = new Cycle1099TaxDAOImpl(context);
		return cycleTaxDao.selectListFromCycleTax1099(model);
	}

	@Override
	public void addTaxReportRecord(UserContext context, Cycle1099TaxModel model) throws DataAccessException {
		Cycle1099TaxDAO cycleTaxDao = new Cycle1099TaxDAOImpl(context);
		cycleTaxDao.insertTax1099Record(model);
	}

	@Override
	public void deleteTaxReportRecordsByCycleQualifier(UserContext context, String cycleQualifier)
			throws DataAccessException {
		Cycle1099TaxDAO cycleTaxDao = new Cycle1099TaxDAOImpl(context);
		cycleTaxDao.deleteTaxRecordsByCycleQualifier(cycleQualifier);
	}

	@Override
	public List<CycleABCExtractModel> getAbcExtractData(UserContext context, CycleABCExtractModel model)
			throws DataAccessException {

		CycleABCExtractDAO cycleAbcDao = new CycleABCExtractDAOImpl(context);
		return cycleAbcDao.selectListFromCycleABCExtract(model);
	}

	@Override
	public void addAbcExtractRecord(UserContext context, CycleABCExtractModel model) throws DataAccessException {
		CycleABCExtractDAO cycleAbcDao = new CycleABCExtractDAOImpl(context);
		cycleAbcDao.insertAbcExtractRecord(model);
	}

	@Override
	public void deleteAbcExtractRecordByCycleQualifier(UserContext context, String cycleQualifier)
			throws DataAccessException {
		CycleABCExtractDAO cycleAbcDao = new CycleABCExtractDAOImpl(context);
		cycleAbcDao.deleteAbcRecordByCycleQualifier(cycleQualifier);
	}

	@Override
	public List<CycleCompExAccComLiabilityModel> getCompExAccComLiabilityData(UserContext context,
			CycleCompExAccComLiabilityModel model) throws BusinessException, DataAccessException {
		CycleCompExAccComLiabilityDAO cycleLiabilityDao = new CycleCompExAccComLiabilityDAOImpl(context);
		return cycleLiabilityDao.selectListFromCycleCompExAccLiability(model);
	}

	@Override
	public void addCompExAccComLiabilityRecord(UserContext context, CycleCompExAccComLiabilityModel model)
			throws BusinessException, DataAccessException {
		CycleCompExAccComLiabilityDAO cycleLiabilityDao = new CycleCompExAccComLiabilityDAOImpl(context);
		cycleLiabilityDao.insertCompExAccLiabilityRecord(model);
	}

	@Override
	public void deleteCompExAccComLiabilityRecordByCycleQualifier(UserContext context, String cycleQualifier)
			throws BusinessException, DataAccessException {
		CycleCompExAccComLiabilityDAO cycleLiabilityDao = new CycleCompExAccComLiabilityDAOImpl(context);
		cycleLiabilityDao.deleteCompExAccLiabilityRecordByCycleQualifier(cycleQualifier);
	}

	@Override
	public List<CyclePendPayPurgeModel> getPendPayPurgeData(UserContext context, CyclePendPayPurgeModel model)
			throws DataAccessException {

		CyclePendPayPurgeDAO cyclePendPayPurgeDao = new CyclePendPayPurgeDAOImpl(context);
		return cyclePendPayPurgeDao.selectListFromCyclePendPayPurge(model);
	}

	@Override
	public void addPendPayPurgeRecord(UserContext context, CyclePendPayPurgeModel model) throws DataAccessException {
		CyclePendPayPurgeDAO cyclePendPayPurgeDao = new CyclePendPayPurgeDAOImpl(context);
		cyclePendPayPurgeDao.insertPendPayPurgeRecord(model);
	}

	@Override
	public void deletePendPayPurgeRecordByCycleQualifier(UserContext context, String cycleQualifier)
			throws DataAccessException {
		CyclePendPayPurgeDAO cyclePendPayPurgeDao = new CyclePendPayPurgeDAOImpl(context);
		cyclePendPayPurgeDao.deletePendPayPurgeRecordByCycleQualifier(cycleQualifier);
	}

	@Override
	public void addZeroCommRecord(UserContext context, CycleZeroCommDeleteModel model)
			throws BusinessException, DataAccessException {
		CycleZeroCommDeleteDAO cycleDelete=new CycleZeroCommDeleteDAOImpl(context) ;
		cycleDelete.insertZeroCommRecord(model);
			
	}

	@Override
	public void deleteZeroCommRecordByCycleQualifier(UserContext context, String string)
			throws BusinessException, DataAccessException {
		CycleZeroCommDeleteDAO cycleDelete=new CycleZeroCommDeleteDAOImpl(context) ;
		cycleDelete.deleteZeroCommRecordByCycleQualifier(string);
					
	}

	@Override
	public List<CycleZeroCommDeleteModel> getZeroCommData(UserContext context, String model)
			throws BusinessException, DataAccessException {
		CycleZeroCommDeleteDAO cycleDelete=new CycleZeroCommDeleteDAOImpl(context) ;
		return cycleDelete.selectZeroCommRecord(model);
	}
}
