package com.csc.fsg.life.pplus.arch.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AddrMprAprpfModel;
import com.csc.fsg.life.pplus.arch.bo.AgtccModel;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.AprpfModel;
import com.csc.fsg.life.pplus.arch.bo.PcrxrefModel;
import com.csc.fsg.life.pplus.arch.dao.AddrMprAprpfDAO;
import com.csc.fsg.life.pplus.arch.dao.AddrMprAprpfDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.AprDAO;
import com.csc.fsg.life.pplus.arch.dao.AprDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.PcrxrefDAO;
import com.csc.fsg.life.pplus.arch.dao.PcrxrefDAOImpl;

/* Modifications: T0202 */

@Service("producerQuickTabService")
public class ProducerQuickTabServiceImpl extends MasterProducerService
    implements ProducerQuickTabService
{
    
	public List<AprModel> selectListFromAPR(UserContext userContext,
			AprModel aprModel) throws DataAccessException {
		return masterGetListFromAPR(aprModel, userContext);
	}
    
    public List<PcrxrefModel> selectListFromPcrxref(PcrxrefModel model, UserContext context)
	throws DataAccessException
	{
		List<PcrxrefModel> result = null;

			PcrxrefDAO pcrxrefDao = new PcrxrefDAOImpl(context);
			result = pcrxrefDao.selectListFromPcrxref(model);
		
		if (result == null)
			result = new ArrayList<PcrxrefModel>();

		return result;
	}
    
    public List<AprpfModel> selectListFromPcrxref(AprpfModel model, UserContext context)
	throws DataAccessException
	{
		List<AprpfModel> result = null;
		result = masterSelectListFromPcrxref(model, context);
		
		if (result == null)
			result = new ArrayList<AprpfModel>();

		return result;
	}
    
    public AddrMprAprpfModel selectFromAddrMprAprpf(AddrMprAprpfModel model, UserContext context)
	throws DataAccessException
	{
		AddrMprAprpfDAO addrMprAprpfDao = new AddrMprAprpfDAOImpl(context);
		model = addrMprAprpfDao.selectFromAddrMprAprpf(model);

		return model;
	}
    
    public List<AgtccModel> selectListFromAGTCC(AgtccModel model, UserContext context)
	throws DataAccessException
	{
		List<AgtccModel> result = null;

		result = masterSelectListFromAGTCC(context, model);;
		
		if (result == null)
			result = new ArrayList<AgtccModel>();

		return result;
	}
    
    private AprDAO getAprDAO(UserContext userContext) {
		return (new AprDAOImpl(userContext));
	}
}
