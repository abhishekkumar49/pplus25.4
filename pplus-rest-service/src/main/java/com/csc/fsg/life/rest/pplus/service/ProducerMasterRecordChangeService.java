package com.csc.fsg.life.rest.pplus.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.csc.fsg.life.rest.pplus.model.ProducerMasterRecordChangeUpdate;

/* Modifications : ENH 1359 */ 

public interface ProducerMasterRecordChangeService {

	public boolean updateProducerContractRecord(RestServiceParam restParam, ProducerMasterRecordChangeUpdate producerMasterRecordChangeUpdate, 
			String companyCode, String producerId) throws BusinessException;
}
