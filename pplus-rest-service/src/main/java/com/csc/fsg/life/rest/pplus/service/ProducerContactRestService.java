package com.csc.fsg.life.rest.pplus.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.csc.fsg.life.rest.pplus.model.ContactInput;
import com.csc.fsg.life.rest.pplus.response.ProducerContactResponse;

/* Modifications: ENH1332 */

public interface ProducerContactRestService {

	public ProducerContactResponse getProducerContacts(RestServiceParam restParam, String companyCode, String producerId)
			throws BusinessException;

	public boolean addProducerContact(RestServiceParam restParam, String companyCode, String producerId,
			ContactInput contacts) throws BusinessException;

	public boolean updateContact(RestServiceParam restParam, String companyCode, String producerId, ContactInput contact)
			throws BusinessException;

	public boolean deleteContact(RestServiceParam restParam, String companyCode, String producerId, String contactType)
			throws BusinessException;

}