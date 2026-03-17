package com.csc.fsg.life.rest.pplus.service;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.csc.fsg.life.rest.pplus.model.CountyDeleteInput;
import com.csc.fsg.life.rest.pplus.model.CountyInput;
import com.csc.fsg.life.rest.pplus.response.CountyResponse;

/* Modifications: ENH1323 */

public interface AuthorizationCountyRestService {

	public CountyResponse getProducerCountyData(RestServiceParam restParam, String companyCode, String producerId)
			throws BusinessException;
	
	public boolean addProducerCountyRecord(RestServiceParam restParam, CountyInput countyInput,
			String decryptedCompanyCode, String decryptedProducerId) throws DataAccessException, BusinessException ;
	
	public boolean deleteCounty(RestServiceParam restParam, String decryptedCompanyCode,
			String decryptedProducerId, CountyDeleteInput countyDeleteInput)
			throws ServiceManagerException, BusinessException;
	
	public boolean updateProducerCountyRecord(RestServiceParam restParam, CountyInput countyInput,
			String decryptedCompanyCode, String decryptedProducerId) throws BusinessException;
}
