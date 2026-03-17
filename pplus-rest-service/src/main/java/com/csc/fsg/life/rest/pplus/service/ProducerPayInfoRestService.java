package com.csc.fsg.life.rest.pplus.service;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.csc.fsg.life.rest.pplus.model.PaymentInformationDelEftAllocation;
import com.csc.fsg.life.rest.pplus.model.ProducerPayInformationUpdate;
import com.csc.fsg.life.rest.pplus.response.ProducerPayInfoResponse;

/* Modifications : ENH1359,ENH1371*/

public interface ProducerPayInfoRestService {

	public ProducerPayInfoResponse getProducerPayInfo(RestServiceParam restParam, String companyCode, String producerId)
			throws DataAccessException, BusinessException;
	
	public boolean updateProducerPayInfoRecord(RestServiceParam restParam,
			ProducerPayInformationUpdate producerPayInformation, String companyCode, String producerId)
			throws BusinessException, DataAccessException;
	
	public boolean updateProducerPayInfoDelEFT(RestServiceParam restParam,
			PaymentInformationDelEftAllocation prodPayInfoDelEftAllocation, String companyCode, String producerId)
			throws BusinessException, DataAccessException;

}
