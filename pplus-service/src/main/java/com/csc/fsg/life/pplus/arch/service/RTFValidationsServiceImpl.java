package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.RtrxTempModel;
import com.csc.fsg.life.pplus.arch.dao.RtrxTempDAO;
import com.csc.fsg.life.pplus.arch.dao.RtrxTempDAOImpl;

/* Modifications: ENH1273 */

@Service("rtfValidationsService")
public class RTFValidationsServiceImpl extends MasterSearchService implements RTFValidationsService {

	public RTFValidationsServiceImpl() {
	}


	public List<RtrxTempModel> selectListFromRtrxTemp(UserContext context, RtrxTempModel requestModel)
			throws BusinessException, DataAccessException {
		RtrxTempDAO rtrxDao = new RtrxTempDAOImpl(context);
		return rtrxDao.selectListFromRtrxTemp(requestModel);
	}
	
	public void deleteRtrxTemp(UserContext userContext, RtrxTempModel model)
			throws BusinessException, DataAccessException {
		RtrxTempDAO rtrxDao = new RtrxTempDAOImpl(userContext);
		rtrxDao.deleteRtrxTemp(model);
	}
	
}
