package com.csc.fsg.life.rest.pplus.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.csc.fsg.life.rest.pplus.model.ProducerBalanceAdjustmentInput;
import com.csc.fsg.life.rest.pplus.model.ProducerPreCalcAdjustmentInput;
import com.csc.fsg.life.rest.pplus.response.ProducerBalanceAdjPendingEventResponse;
import com.csc.fsg.life.rest.pplus.response.ProducerBalanceAdjustmentResponse;
import com.csc.fsg.life.rest.pplus.response.ProducerPreCalcAdjustmentPendingEventResponse;

/* Modifications : ENH1359 */

public interface ProducerAdjustmentsRestService {

	public ProducerBalanceAdjustmentResponse getProducerBalAdjInitData(RestServiceParam restParam, String companyCode,
			String producerId) throws BusinessException;

	public boolean addProducerBalAdjustmentRecord(RestServiceParam restParam,
			ProducerBalanceAdjustmentInput producerBalAdjInput, String companyCode, String producerId)
			throws BusinessException;

	public ProducerBalanceAdjPendingEventResponse getProducerBalanceAdjDataFromPendingEvents(RestServiceParam restParam,
			String companyCode, String producerId) throws BusinessException;

	public boolean addProducerPreCalcAdjustmentRecord(RestServiceParam restParam,
			ProducerPreCalcAdjustmentInput producerPreCalcAdjustmentInput, String companyCode, String producerId)
			throws BusinessException;

	public ProducerPreCalcAdjustmentPendingEventResponse getProducerPreCalcAdjDataFromPendingEvents(
			RestServiceParam restParam, String companyCode, String producerId) throws BusinessException;

}
