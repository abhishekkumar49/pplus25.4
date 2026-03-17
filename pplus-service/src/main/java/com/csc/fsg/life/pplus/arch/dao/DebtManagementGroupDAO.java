package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.MprAprAprpfModel;
import com.csc.fsg.life.pplus.arch.bo.DebtManagementGroupModel;

/* Modifications: ENH1148 */

public interface DebtManagementGroupDAO {

	public List<DebtManagementGroupModel> selectListFromDebtManagementGroup(DebtManagementGroupModel model) throws DataAccessException;
	
	public DebtManagementGroupModel selectDebtManagementGroupNameFromDebtManagementGroup(DebtManagementGroupModel model) throws DataAccessException;
	
	public List<DebtManagementGroupModel> selectDebtMgmtGrpListFromAprAndDebtMgmtGroupByMasterAgentId(MprAprAprpfModel model) throws DataAccessException;
	
	}
