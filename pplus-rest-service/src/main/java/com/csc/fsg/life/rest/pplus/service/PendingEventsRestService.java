package com.csc.fsg.life.rest.pplus.service;

import java.text.ParseException;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.rest.exception.RestServiceException;
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.csc.fsg.life.rest.pplus.model.AgreementProfileChangeInput;
import com.csc.fsg.life.rest.pplus.model.OfficeIdChangeInput;
import com.csc.fsg.life.rest.pplus.model.ProducerIdChangeInput;
import com.csc.fsg.life.rest.pplus.model.TaxIdChangeInput;

/* Modifications: ENH1405 */

public interface PendingEventsRestService {

	public boolean addAgreementProChange(RestServiceParam restParam, AgreementProfileChangeInput agreementProfileChangeInput,
			String companyCode, String producerId)
			throws RestServiceException, BusinessException, DataAccessException, ParseException;
	
	public boolean addProducerIdChange(RestServiceParam restParam, ProducerIdChangeInput producerIdChangeInput,
			String companyCode, String producerId)
			throws RestServiceException, BusinessException, DataAccessException, ParseException;
	
	public boolean addTaxIdChange(RestServiceParam restParam, TaxIdChangeInput taxIdChangeInput,
			String companyCode, String producerId)
			throws RestServiceException, BusinessException, DataAccessException, ParseException;
	
	public boolean addOfficeIdChange(RestServiceParam restParam, OfficeIdChangeInput officeIdChangeInput)
			throws RestServiceException, BusinessException, DataAccessException, ParseException;
}
