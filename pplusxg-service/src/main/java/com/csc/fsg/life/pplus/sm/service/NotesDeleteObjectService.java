package com.csc.fsg.life.pplus.sm.service;

import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.service.OfficeNotepadService;
import com.csc.fsg.life.pplus.producer.bo.Notepad;
import com.csc.fsg.life.xg.copybook.output.CopybookData;
import com.csc.fsg.life.xg.sm.arch.XgObjectService;

public class NotesDeleteObjectService extends XgObjectService {
	protected OfficeNotepadService service;
	

	public Object internalService(ServiceParam param) throws BusinessException {

		CopybookData cdata = (CopybookData) getCopybookData().get(0);
		CopyObject copyObject = getCopyObject(cdata.getName(), param.getUserContext(), cdata.getByteArray());
		
		// get the key data to pass as input to the service
		//InquiryRequest commKey =(InquiryRequestCopyObject)copyObject; 
		Notepad notepad= (Notepad)copyObject;
		String AgentId=DAOUtils.getJustifiedString(notepad.getAgentId().toUpperCase(), 10);
		notepad.setAgentId(AgentId);
		notepad.setNoteOrigination("P");
		//set the company code in user context as we need to send the company code to BE for verification
		param.getUserContext().setCompanyCode(notepad.getCompanyCode());
		service.delete(param, notepad);
		
		return new Object();
		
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

