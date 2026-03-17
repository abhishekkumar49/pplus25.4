package com.csc.fsg.life.rest.pplus.service;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.csc.fsg.life.rest.pplus.model.ProducerAltNamesDeleteInput;
import com.csc.fsg.life.rest.pplus.model.ProducerAltNamesInput;
import com.csc.fsg.life.rest.pplus.response.ProdAltNamesResponse;

/* Modifications : ENH1359 */

public interface ProducerAltNameRestService {

	public ProdAltNamesResponse getProducerAltNames(RestServiceParam restParam, String companyCode, String producerId)
			throws DataAccessException, BusinessException;
	
	public boolean addProducerAltName(RestServiceParam restParam, ProducerAltNamesInput producerAltNamesInput,
			String companyCode, String producerId) throws BusinessException, DataAccessException;
	
	public boolean updateProducerAltName(RestServiceParam restParam, ProducerAltNamesInput producerAltNamesInput,
			String companyCode, String producerId) throws BusinessException, DataAccessException;
	
	public boolean deleteProducerAltNames(RestServiceParam restParam, String decryptedCompanyCode,
			String decryptedProducerId, ProducerAltNamesDeleteInput producerAltNamesDeleteInput)
			throws ServiceManagerException, BusinessException;
}
