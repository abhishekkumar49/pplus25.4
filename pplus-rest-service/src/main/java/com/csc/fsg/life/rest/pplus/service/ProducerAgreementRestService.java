package com.csc.fsg.life.rest.pplus.service;

import java.text.ParseException;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.rest.exception.RestServiceException;
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.csc.fsg.life.rest.pplus.model.AgreementResource;
import com.csc.fsg.life.rest.pplus.model.DeleteRateOvverideUpdate;
import com.csc.fsg.life.rest.pplus.model.ProdAgreementUpdateInput;
import com.csc.fsg.life.rest.pplus.model.ProducerAgreementAddInput;
import com.csc.fsg.life.rest.pplus.model.ProducerAgreementResource;


/* Modifications: ENH1299, ENH1371,ENH1405 */

public interface ProducerAgreementRestService {

	public AgreementResource getActiveAgreements(RestServiceParam restParam, String companyCode, String producerId,
			String policyNumber, String effectiveDate, String signedDate) throws BusinessException;
	
	public ProducerAgreementResource getAllActiveAgreements(RestServiceParam restParam, String companyCode, String producerId)
			throws DataAccessException, BusinessException, ParseException;
	
	public ProducerAgreementResource getActiveAgreementsBillingInfo(RestServiceParam restParam, String companyCode, String producerId)
			throws DataAccessException, BusinessException, ParseException;
	
	public boolean addProdAgreement(RestServiceParam restParam, ProducerAgreementAddInput producerAgreementAddInput,
			String companyCode, String producerId, String rateOverride) throws RestServiceException, BusinessException;
	
	public ProducerAgreementResource getActiveAgreementsFlexCompData(RestServiceParam restParam, String companyCode, String producerId)
			throws DataAccessException, BusinessException, ParseException;

	public boolean updateProdAgreement(RestServiceParam restParam, ProdAgreementUpdateInput prodAgreementUpdateInput,
			String companyCode, String producerId, String rateOverride) throws RestServiceException, BusinessException, DataAccessException, ParseException;
	
	public boolean deleteRateOverride(RestServiceParam restParam, DeleteRateOvverideUpdate deleteRateOvverideUpdate,
			String companyCode, String producerId, String rateOverride) throws RestServiceException, BusinessException, DataAccessException, ParseException;
		
	public ProducerAgreementResource getTerminatedAgreements(RestServiceParam restParam, String companyCode, String producerId)
			throws DataAccessException, BusinessException, ParseException;
	
	public ProducerAgreementResource getTerminatedAgreementsBillingInfo(RestServiceParam restParam, String companyCode, String producerId)
			throws DataAccessException, BusinessException, ParseException;
	
	public ProducerAgreementResource getTerminatedAgreementsFlexCompData(RestServiceParam restParam, String companyCode, String producerId)
			throws DataAccessException, BusinessException, ParseException;
	
	public boolean deleteActiveAgreement(RestServiceParam restParam, String companyCode, String producerId, String agentProfile)
			throws RestServiceException, BusinessException, DataAccessException, ParseException ;
	
	}
