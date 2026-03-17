package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessServiceException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AgthistModel;
import com.csc.fsg.life.pplus.arch.bo.InfohistModel;
import com.csc.fsg.life.pplus.arch.dao.AgthistDAO;
import com.csc.fsg.life.pplus.arch.dao.AgthistDAOImpl;

/* Modifications: T0202 */

@Service("producerHistoryDetailService")
public class ProducerHistoryDetailServiceImpl extends MasterProducerService
		implements ProducerHistoryDetailService {
	private static final long serialVersionUID = 7683874873259651209L;

	/**
	 * Fetch producer history detail information.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated search input data.
	 * 
	 * @return The required history detail information.
	 * 
	 * @exception BusinessException
	 */
	public AgthistModel retrieveDetail(ServiceParam param, AgthistModel model)
		throws BusinessException
	{
		
		AgthistDAO agthistDAO = new AgthistDAOImpl(param.getUserContext());
		AgthistModel result = null;

		try
		{
			result = agthistDAO.selectByPrimaryKey(model);
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		return result;
	}
	
	@Override
	public List<InfohistModel> getInfohistRecords(InfohistModel infohistModel,
			UserContext context) throws BusinessException {
		return this.masterGetInfohistRecords(infohistModel, context);
	}
}
