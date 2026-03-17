package com.csc.fsg.life.rest.pplus.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.csc.fsg.life.rest.pplus.model.ProducerAddressInput;
import com.csc.fsg.life.rest.pplus.response.ProducerAddressResponse;

/* Modifications: ENH1332 */

public interface ProducerAddressRestService {

	public ProducerAddressResponse getProducerAddresses(RestServiceParam restParam, String companyCode,
			String producerId) throws BusinessException;

	public boolean addAddress(RestServiceParam restParam, String companyCode, String producerId, ProducerAddressInput producerAddress)
			throws BusinessException;

	public boolean updateAddress(RestServiceParam restParam,String companyCode, String producerId, ProducerAddressInput producerAddress)
			throws BusinessException;

	public boolean deleteAddress(RestServiceParam restParam, String companyCode, String producerId, Long addressType)
			throws BusinessException;
		
}
