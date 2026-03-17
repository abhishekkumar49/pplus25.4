package com.csc.fsg.life.rest.pplus.service;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.csc.fsg.life.rest.pplus.model.ContedDeleteInput;
import com.csc.fsg.life.rest.pplus.model.ContedInput;
import com.csc.fsg.life.rest.pplus.response.ContedResponse;

/* Modifications: ENH1323 */

public interface AuthorizationContedRestService {

	public ContedResponse getProducerContedData(RestServiceParam restParam, String companyCode, String producerId)
			throws BusinessException;
	
	public boolean addProducerCETrainingData(RestServiceParam restParam, ContedInput contedInput,
			String companyCode, String producerId) throws DataAccessException, BusinessException;
	
	public boolean updateProducerCETrainingRecord(RestServiceParam restParam, ContedInput contedInput,
			String companyCode, String producerId) throws BusinessException;
	
	public boolean deleteCETrainingRecord(RestServiceParam restParam, String decryptedCompanyCode,
			String decryptedProducerId, ContedDeleteInput contedDeleteInput)
			throws ServiceManagerException, BusinessException;
}
