package com.csc.fsg.life.pplus.sm.service;

import java.sql.Date;

import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.service.ProducerDemographicsService;
import com.csc.fsg.life.pplus.producer.bo.AddressDetail;
import com.csc.fsg.life.pplus.producer.copyobject.AddressDetailCopyObject;
import com.csc.fsg.life.xg.copybook.output.CopybookData;
import com.csc.fsg.life.xg.sm.arch.XgObjectService;

/* Modifications: ENH1290 */

public class ProducerAddressesUpdateObjectService extends XgObjectService{

	protected ProducerDemographicsService service;
		
		public Object internalService(ServiceParam param) throws BusinessException {
			
			CopybookData cdata = (CopybookData) getCopybookData().get(0);
			CopyObject copyObject = getCopyObject(cdata.getName(), param.getUserContext(), cdata.getByteArray());
			
			AddressDetail addressDetail =(AddressDetailCopyObject)copyObject;
			addressDetail.setEffectiveDate(new Date(System.currentTimeMillis()));
			//set the company code in user context as we need to send the company code to BE for verification
			param.getUserContext().setCompanyCode(addressDetail.getCompanyCode().toUpperCase());
			service.update(param, addressDetail);
				
			Object obj = new Object();
			return obj ;
		}

		/**
		 * Gets the service.
		 * 
		 * @return the service
		 */
		public ProducerDemographicsService getService() {

			return service;
		}

		/**
		 * Sets the service.
		 * 
		 * @param service the new service
		 */
		public void setService(ProducerDemographicsService service) {

			this.service = service;
		}
	}
