package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.DistModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.NpadModel;
import com.csc.fsg.life.pplus.arch.dao.NpadDAO;
import com.csc.fsg.life.pplus.arch.dao.NpadDAOImpl;
import com.csc.fsg.life.pplus.producer.bo.Notepad;

/* Modifications: T0202, ENH1312 */

@Service("producerNotepadService")
public class ProducerNotepadServiceImpl extends MasterProducerService
    implements ProducerNotepadService
{

	@Override
	public Object inquireNotepads(ServiceParam param, InquiryRequest inquiryRequest) 
			throws BusinessException, ServiceManagerException {
		return this.masterInquireNotepads(param, inquiryRequest);
	}

	@Override
	public Object inquireNotepad(ServiceParam param, InquiryRequest inquiryRequest) 
			throws BusinessException, ServiceManagerException {
		return this.masterInquireNotepad(param, inquiryRequest);
	}

	@Override
	public void add(ServiceParam param, Notepad notepad)
			throws BusinessException, ServiceManagerException {
		this.masterAddNotepad(param, notepad);
		
	}

	@Override
	public void update(ServiceParam param, Notepad notepad)
			throws BusinessException, ServiceManagerException {
		this.masterUpdateNotepad(param, notepad);	
	}

	@Override
	public void delete(ServiceParam param, Notepad notepad)
			throws BusinessException, ServiceManagerException {
		this.masterDeleteNotepad(param, notepad);
	}

	@Override
	public List<DistModel> selectDistIDFromDIST(UserContext context,
			DistModel distModel) throws DataAccessException {
		return this.masterSelectDistIDFromDIST(context, distModel);
	}
	
	@Override
	public NpadModel getNotepadRecord(UserContext context, NpadModel model)
			throws BusinessException, DataAccessException {
		NpadDAO notepadDao = new NpadDAOImpl(context);
		return notepadDao.selectAmiRecordByPrimaryKey(model);
	}
}
