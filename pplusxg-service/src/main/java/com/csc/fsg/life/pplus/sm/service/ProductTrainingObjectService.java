/**
 * 
 */
package com.csc.fsg.life.pplus.sm.service;

import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.service.ProductTrainingValidationService;
import com.csc.fsg.life.pplus.producer.bo.ProductTrainingValidation;
import com.csc.fsg.life.pplus.producer.copyobject.ProductTrainingValidationCopyObject;
import com.csc.fsg.life.xg.copybook.output.CopybookData;
import com.csc.fsg.life.xg.sm.arch.XgObjectService;

/**
 * @author aprasad23
 *
 */
public class ProductTrainingObjectService extends XgObjectService {

	private ProductTrainingValidationService service;

	@Override
	public Object internalService(ServiceParam serviceParam)
			throws BusinessException {
		CopybookData cdata = (CopybookData) getCopybookData().get(0);
		CopyObject copyObject = getCopyObject(cdata.getName(), serviceParam.getUserContext(), cdata.getByteArray());
		
		ProductTrainingValidation prodTrngValidation =(ProductTrainingValidationCopyObject)copyObject;
		serviceParam.getUserContext().setCompanyCode(prodTrngValidation.getErrorCompanyCode());
		serviceParam.getUserContext().setUserId(prodTrngValidation.getProductTrainingValidationDtccTransactionRecords().get(0).getLastChangeOperator());
		Object returnObject = service.add(serviceParam, prodTrngValidation);		
		return returnObject ;
	}

	/**
	 * @return the service
	 */
	public ProductTrainingValidationService getService() {
		return service;
	}

	/**
	 * @param service the service to set
	 */
	public void setService(ProductTrainingValidationService service) {
		this.service = service;
	}

}
