package com.csc.fsg.life.rest.pplus.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.csc.fsg.life.rest.pplus.model.PolicyAddInput;
import com.csc.fsg.life.rest.pplus.model.PolicySubmitInput;
import com.csc.fsg.life.rest.pplus.response.PolicyCoverageSequenceResponse;
import com.csc.fsg.life.rest.pplus.response.PolicyServicingProducerResponse;
import com.csc.fsg.life.rest.pplus.response.PolicySummaryResponse;

/* Modifications: ENH1359,ENH1371,ENH1385 */

public interface PolicyRestService {

	public PolicySummaryResponse getPolicySummary(RestServiceParam restParam, String companyCode, String policyNum)
			throws BusinessException;
	
	public String addPolicy(RestServiceParam restParam, PolicyAddInput policy) throws BusinessException;
	
	public PolicyCoverageSequenceResponse getPolicyCoverageSequence(RestServiceParam restParam, String companyCode,
			String policyNum) throws BusinessException;
	
	public String submitPolicy(RestServiceParam restParam, PolicySubmitInput policy) throws BusinessException;

	public PolicyServicingProducerResponse getPolicyServicingProducer(RestServiceParam restParam, String companyCode, String policyNum, String defaultServProd)
			throws BusinessException;
	
	public PolicyServicingProducerResponse getServicingProducerHierarchy(RestServiceParam restParam, String companyCode, String policyNum, String defaultServProd, String displayHierarchy, String printHierarchy)
			throws BusinessException;
}
