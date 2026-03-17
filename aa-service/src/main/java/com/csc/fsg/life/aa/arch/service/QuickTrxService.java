package com.csc.fsg.life.aa.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.aa.arch.bo.AatrxModel;
import com.csc.fsg.life.aa.arch.bo.EatrxModel;
import com.csc.fsg.life.aa.arch.bo.NatrxModel;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.context.UserContext;

public interface QuickTrxService extends Service{
	
	public List<NatrxModel> getNatrxData(UserContext context, NatrxModel model) throws DataAccessException;

	public List<EatrxModel> getEatrxData(UserContext context, EatrxModel model) throws DataAccessException;

	public void addPaymentData(UserContext context, List<NatrxModel> rowList) throws DataAccessException ;
	
	public List<AatrxModel> getAatrxData(UserContext context, AatrxModel model) throws DataAccessException;
	
	public void addAdvanceData(UserContext context, List<AatrxModel> rowList) throws DataAccessException ;
}
