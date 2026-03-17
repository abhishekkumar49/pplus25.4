package com.csc.fsg.life.rest.pplus.service;


import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.csc.fsg.life.rest.pplus.model.PotentialCompensationRecord;
import com.csc.fsg.life.rest.pplus.model.PotentialCompensationResource;

public interface PayOnDemandRestService {

	public PotentialCompensationResource getPotentialCompensationByProducerId(RestServiceParam restParam, String companyCode,
			String producerId) throws BusinessException;
	
	public boolean addPayOnDemand(RestServiceParam restParam, String companyCode, String agentId, PotentialCompensationRecord potentialCompensationRecord)throws BusinessException;
}
