package com.csc.fsg.life.pplus.sm.service;

import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.BusinessMessage;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.copyobject.InquiryRequestCopyObject;
import com.csc.fsg.life.pplus.arch.service.OfficeNotepadService;
import com.csc.fsg.life.pplus.producer.bo.NotepadMain;
import com.csc.fsg.life.xg.copybook.output.CopybookData;
import com.csc.fsg.life.xg.sm.arch.XgObjectService;

/* Modifications: ENH1220P */

public class NotesInquireObjectService extends XgObjectService {
	protected OfficeNotepadService service;

	public Object internalService(ServiceParam param) throws BusinessException{

		CopybookData cdata = (CopybookData) getCopybookData().get(0);
		CopyObject copyObject = getCopyObject(cdata.getName(), param.getUserContext(), cdata.getByteArray());
		
		// get the key data to pass as input to the service
		InquiryRequest inquiryRequest =(InquiryRequestCopyObject)copyObject; 
	
		NotepadMain records = null;
		try {
			records = (NotepadMain) service.inquireNotepads(param, inquiryRequest);
		} catch (BusinessException e) {
			String errorCode = ((BusinessMessage)(e.getMessages().get(0))).getCode();
	 		if(errorCode != null && !errorCode.equalsIgnoreCase("S888"))
	 			throw e;
		}
		
		return records;
	}

	/**
	 * Gets the service.
	 * 
	 * @return the service
	 */
	public OfficeNotepadService getService() {

		return service;
	}

	/**
	 * Sets the service.
	 * 
	 * @param service the new service
	 */
	public void setService(OfficeNotepadService service) {

		this.service = service;
	}
}

