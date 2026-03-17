/**
 * 
 */
package com.csc.fsg.life.pplus.arch.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.producer.bo.ProductTrainingValidation;

/* Modifications: T0202 */

/**
 * This interface must be implemented by a service used for
 * product training validation  
 * <p>
 * This service has been developed for XML Gateway.
 */
@ServiceMetaData (functionalId = "producer.add.producttrainingvalidationXMLGService")
public interface ProductTrainingValidationService  extends Service{

	// Add
	@ServiceMetaData (serviceEventType = ServiceEventType.ADD)
    public  Object add(ServiceParam param, ProductTrainingValidation prodTrngValidation)
    	throws BusinessException, ServiceManagerException;

}
