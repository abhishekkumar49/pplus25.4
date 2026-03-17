package com.csc.fsg.life.rest.pplus.service;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.csc.fsg.life.rest.pplus.model.LicenseDeleteInput;
import com.csc.fsg.life.rest.pplus.model.LicenseInput;
import com.csc.fsg.life.rest.pplus.response.LicenseResponse;

/* Modifications: ENH1323 */

public interface AuthorizationLicenseRestService {

	public LicenseResponse getProducerLicenses(RestServiceParam restParam, String companyCode, String producerId)
			throws DataAccessException, BusinessException;

	public boolean addProducerLicenseAndAllLoas(RestServiceParam restParam, LicenseInput license, String companyCode,
			String producerId) throws DataAccessException, BusinessException;

	public LicenseResponse getAllLicenseLOAs(RestServiceParam restParam, String companyCode, String producerId,
			String stateCode) throws DataAccessException, BusinessException;
	
	public boolean deleteProducerLicenseLoa(RestServiceParam restParam, String companyCode, String producerId,
			LicenseDeleteInput deleteInput) throws DataAccessException, BusinessException;
	
	public boolean updateProducerLicenseAndLoa(RestServiceParam restParam, String companyCode, String producerId,
			LicenseInput license) throws DataAccessException, BusinessException;

}