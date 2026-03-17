package com.csc.fsg.life.rest.pplus.service;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.csc.fsg.life.rest.pplus.model.FinraDeleteInput;
import com.csc.fsg.life.rest.pplus.model.FinraInput;
import com.csc.fsg.life.rest.pplus.model.FinraUpdateInput;
import com.csc.fsg.life.rest.pplus.response.FinraResponse;

/* Modifications: ENH1323 */

public interface AuthorizationFinraRestService {

	public FinraResponse getProducerFinraData(RestServiceParam restParam, String companyCode, String producerId)
			throws BusinessException;
	
	public boolean deleteFinra(RestServiceParam restParam, String decryptedCompanyCode,
			String decryptedProducerId, FinraDeleteInput finraDeleteInput)
			throws ServiceManagerException, BusinessException;
	
	public boolean addProducerFinraRecord(RestServiceParam restParam, FinraInput finraInput,
			String decryptedCompanyCode, String decryptedProducerId) throws DataAccessException, BusinessException ;
	
	public boolean updateProducerFinraRecord(RestServiceParam restParam, FinraUpdateInput finraUpdateInput,
			String decryptedCompanyCode, String decryptedProducerId) throws BusinessException;
}
