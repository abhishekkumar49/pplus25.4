package com.csc.fsg.life.rest.pplus.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.csc.fsg.life.rest.param.SearchParam;
import com.csc.fsg.life.rest.pplus.response.PendingPayResponse;

/* Modifications: ENH1332 */ 

public interface PendingPayRestService {

	public PendingPayResponse getPendingPayData(RestServiceParam restParam, String companyCode, String producerId, SearchParam searchParam) throws BusinessException;
	
}
