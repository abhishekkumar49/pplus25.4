package com.csc.fsg.life.rest.pplus.service;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.csc.fsg.life.rest.pplus.model.ProducerContractAddInput;
import com.csc.fsg.life.rest.pplus.model.ProducerContractDeleteInput;
import com.csc.fsg.life.rest.pplus.model.ProducerContractUpdate;
import com.csc.fsg.life.rest.pplus.response.ContractResponse;

/* Modifications : ENH1359 */

public interface ProducerContractRestService {
	
	public boolean addProducerContract(RestServiceParam restParam, ProducerContractAddInput producerContractInput,
			String companyCode, String producerId) throws BusinessException, DataAccessException;
	

	public boolean deleteContract(RestServiceParam restParam, String decryptedCompanyCode, String decryptedProducerId,
			ProducerContractDeleteInput contractDeleteInput) throws ServiceManagerException, BusinessException;
	
	public ContractResponse getProducerContractData(RestServiceParam restParam, String companyCode, String producerId)
			throws BusinessException;
	
	public boolean updateProducerContractRecord(RestServiceParam restParam,
			ProducerContractUpdate producerContractUpdate, String companyCode, String producerId)
			throws BusinessException;
}
