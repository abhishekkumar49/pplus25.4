package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.Cycle1099TaxModel;
import com.csc.fsg.life.pplus.arch.bo.CycleABCExtractModel;
import com.csc.fsg.life.pplus.arch.bo.CycleCompExAccComLiabilityModel;
import com.csc.fsg.life.pplus.arch.bo.CycleParmModel;
import com.csc.fsg.life.pplus.arch.bo.CyclePendPayPurgeModel;
import com.csc.fsg.life.pplus.arch.bo.CycleYearRollOverModel;
import com.csc.fsg.life.pplus.arch.bo.CycleZeroCommDeleteModel;

/* Modifications: ENH1301 */

@ServiceMetaData(functionalId = "rules.maintenance.cycleControlsService")
public interface CycleControlsService extends Service {

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<CycleParmModel> getCycleControlsData(UserContext context, CycleParmModel model)
			throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public void addCycleControlsRecord(UserContext context, CycleParmModel cycleParmModel)
			throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public void updateActiveInd(UserContext context, CycleParmModel model)
			throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public void updateCycleControlsRecord(UserContext context, CycleParmModel model)
			throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.DELETE)
	public void deleteCycleControlsRecord(UserContext context, String string)
			throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<CycleYearRollOverModel> getRollOverData(UserContext context, CycleYearRollOverModel model)
			throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public void addRollOverRecords(UserContext context, CycleYearRollOverModel model)
			throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.DELETE)
	public void deleteRollOverRecordByCycleQualifier(UserContext context, String string)
			throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<Cycle1099TaxModel> getTaxReportData(UserContext context, Cycle1099TaxModel model)
			throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public void addTaxReportRecord(UserContext context, Cycle1099TaxModel model)
			throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.DELETE)
	public void deleteTaxReportRecordsByCycleQualifier(UserContext context, String string)
			throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<CycleABCExtractModel> getAbcExtractData(UserContext context, CycleABCExtractModel model)
			throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public void addAbcExtractRecord(UserContext context, CycleABCExtractModel model)
			throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.DELETE)
	public void deleteAbcExtractRecordByCycleQualifier(UserContext context, String string)
			throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<CycleCompExAccComLiabilityModel> getCompExAccComLiabilityData(UserContext context,
			CycleCompExAccComLiabilityModel model) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public void addCompExAccComLiabilityRecord(UserContext context, CycleCompExAccComLiabilityModel model)
			throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.DELETE)
	public void deleteCompExAccComLiabilityRecordByCycleQualifier(UserContext context, String cycleQualifier)
			throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<CyclePendPayPurgeModel> getPendPayPurgeData(UserContext context, CyclePendPayPurgeModel model)
			throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public void addPendPayPurgeRecord(UserContext context, CyclePendPayPurgeModel model)
			throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.DELETE)
	public void deletePendPayPurgeRecordByCycleQualifier(UserContext context, String string)
			throws BusinessException, DataAccessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public void addZeroCommRecord(UserContext context, CycleZeroCommDeleteModel model)
			throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.DELETE)
	public void deleteZeroCommRecordByCycleQualifier(UserContext context, String string)
			throws BusinessException, DataAccessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<CycleZeroCommDeleteModel> getZeroCommData(UserContext context, String string)
			throws BusinessException, DataAccessException;
}
