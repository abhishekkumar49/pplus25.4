/*
 * Modifications: Technical Enhancement #T0092 , ENH1034
 */
package com.csc.fsg.life.pplus.sm.service;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.w3c.dom.Document;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.xg.copybook.output.CopybookData;
import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.xg.sm.arch.XgObjectService;
import com.csc.fsg.life.pplus.producer.copyobject.PolicyAddTrxCopyObject;
import com.csc.fsg.life.pplus.producer.copyobject.CoverageAddTrxCopyObject;
import com.csc.fsg.life.pplus.policy.copyobject.PolicyAdvanceCommissionTransactionCopyObject;
import com.csc.fsg.life.pplus.producer.bo.PolicyAddTrx;
import com.csc.fsg.life.pplus.producer.bo.CoverageAddTrx;
import com.csc.fsg.life.pplus.policy.bo.PolicyAdvanceCommissionTransaction;
import com.csc.fsg.life.pplus.arch.service.AgentAdvancesService;

public class AgentAdvancesObjectService extends XgObjectService{

	protected AgentAdvancesService service;
	
	/*
	 * (non-Javadoc)
	 * 
	 * @see com.csc.fsg.life.biz.service.ServiceManagerObjectService#preService(java.lang.Object,
	 *      org.w3c.dom.Document)
	 */
	public Object preService(Object context, Document doc)
			throws BusinessException {

		return super.preService(context, doc);
	}
	
	/*
	 * (non-Javadoc)
	 * 
	 * @see com.csc.fsg.life.biz.service.ServiceManagerObjectService#internalService(com.csc.fsg.life.biz.service.ServiceParam)
	 */
	public Object internalService(ServiceParam param) throws BusinessException {

		param.setRealtimeInd("D");
		List<CoverageAddTrx> coverageAddTrxCopyObjectList = new ArrayList<CoverageAddTrx>();
		List<PolicyAdvanceCommissionTransaction> policyAdvanceCommissionTransactionCopyObjectList = new ArrayList<PolicyAdvanceCommissionTransaction>();
		List<PolicyAddTrx> policyAddTrxCopyObjectList = new ArrayList<PolicyAddTrx>();
		//PolicyAddTrx policyAddTrx = null;
		
		String companyCode = null;
		Iterator<CopybookData>  cdataIterator = getCopybookData().iterator();

		while (cdataIterator.hasNext()) {
		
			CopybookData cdata = cdataIterator.next();
			CopyObject copyObject = getCopyObject(cdata.getName(), param.getUserContext(), cdata.getByteArray());

			if (copyObject instanceof PolicyAddTrxCopyObject) {
				PolicyAddTrxCopyObject policyAddTrxCopyObject = (PolicyAddTrxCopyObject) copyObject;
				policyAddTrxCopyObjectList.add(policyAddTrxCopyObject);
				if (companyCode == null || companyCode.trim().equals(""))
					companyCode = policyAddTrxCopyObject.getCompanyCode();
			} else if (copyObject instanceof CoverageAddTrxCopyObject) {
				CoverageAddTrxCopyObject coverageAddTrxCopyObject = (CoverageAddTrxCopyObject) copyObject;
				coverageAddTrxCopyObjectList.add(coverageAddTrxCopyObject);
				if (companyCode == null || companyCode.trim().equals(""))
					companyCode = coverageAddTrxCopyObject.getCompanyCode();
			} else if (copyObject instanceof PolicyAdvanceCommissionTransactionCopyObject) {
				PolicyAdvanceCommissionTransactionCopyObject policyAdvanceCommissionTransactionCopyObject = (PolicyAdvanceCommissionTransactionCopyObject) copyObject;
				policyAdvanceCommissionTransactionCopyObjectList.add(policyAdvanceCommissionTransactionCopyObject);
				if (companyCode == null || companyCode.trim().equals(""))
					companyCode = policyAdvanceCommissionTransactionCopyObject.getCompanyCode();
			}
		}
		
		//set the company code in user context as we need to send the company code to BE for verification
		param.getUserContext().setCompanyCode(companyCode);
		//service.add(param, policyAddTrx, coverageAddTrxCopyObjectList, policyAdvanceCommissionTransactionCopyObjectList);
		service.add(param, policyAddTrxCopyObjectList, coverageAddTrxCopyObjectList, policyAdvanceCommissionTransactionCopyObjectList);
		return null;
	}
	
	/**
	 * Gets the service.
	 * 
	 * @return the service
	 */
	public AgentAdvancesService getService() {

		return service;
	}

	/**
	 * Sets the service.
	 * 
	 * @param service the new service
	 */
	public void setService(AgentAdvancesService service) {

		this.service = service;
	}
}
