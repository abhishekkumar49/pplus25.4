package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AddrMprAprpfModel;
import com.csc.fsg.life.pplus.arch.bo.AgtccModel;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.AprpfModel;
import com.csc.fsg.life.pplus.arch.bo.PcrxrefModel;

/* Modifications: T0202 */

@ServiceMetaData (functionalId="producer.maintenance.producerQuickTabService")
public interface ProducerQuickTabService extends Service
{
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<AprModel> selectListFromAPR(UserContext userContext,
	 AprModel aprModel)throws BusinessException, DataAccessException;
	 
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<PcrxrefModel> selectListFromPcrxref(PcrxrefModel model, UserContext context)
	 throws BusinessException, DataAccessException;
	 
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<AprpfModel> selectListFromPcrxref(AprpfModel model, UserContext context)
	 throws BusinessException, DataAccessException;
	 
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public AddrMprAprpfModel selectFromAddrMprAprpf(AddrMprAprpfModel model, UserContext context)
	 throws BusinessException, DataAccessException;
	 
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<AgtccModel> selectListFromAGTCC(AgtccModel model, UserContext context)
	 throws BusinessException, DataAccessException;
	
}
