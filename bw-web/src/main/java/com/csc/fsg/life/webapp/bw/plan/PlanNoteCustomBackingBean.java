package com.csc.fsg.life.webapp.bw.plan;

import java.io.IOException;
import java.text.SimpleDateFormat;

import jakarta.faces.context.ExternalContext;
import jakarta.faces.context.FacesContext;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.WebServiceException;
import com.csc.fsg.life.bw.arch.bo.UserAuthRequest;
import com.csc.fsg.life.bw.context.BWUserContext;
import com.csc.fsg.life.bw.plan.bo.Note;
import com.csc.fsg.life.bw.plan.bo.PlanInfo;
import com.csc.fsg.life.bw.plan.bo.Plan;
import com.csc.fsg.life.bw.plan.bo.PlanRequest;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.webapp.bw.common.BWSessionData;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/*Modifications: T0180, PPLUSDEV-12458*/

public class PlanNoteCustomBackingBean extends PlanNoteBackingBean {

	private FacesErrorUtil errorUtil = null;
	 private SimpleDateFormat decoratedFormat = new SimpleDateFormat("MM/dd/yyyy");
	/**
	 * Default constructor.
	 */
	public PlanNoteCustomBackingBean() {
		errorUtil = new FacesErrorUtil(
				"com.csc.fsg.life.webapp.bw.plan.PlanNoteCustom");
	}

	@Override
	public void init() throws BusinessException {
		// Call framework first.
		if (!isInitialized()) {
			super.init();
		}
		try {
			fetchPlanProdNotesData();
		} catch (WebServiceException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
		}
	}

	/**
	 * Fetch the data for Plan Production Note
	 * 
	 * @throws WebServiceException
	 */
	private void fetchPlanProdNotesData() throws WebServiceException {
		BWSessionData sessionData = (BWSessionData) getSessionData();
		BWUserContext userContext = (BWUserContext) sessionData
				.getUserContext();
		PlanInfo plan = (PlanInfo) getBean("planInfo");
		plan.setNoteDate(userContext.getPlanInfo().getSourceInfoDate());
		plan.setSourceInfoNoteOid(userContext.getPlanInfo().getSourceInfoOid());
		PlanRequest planProductionNoteRequest = (PlanRequest) getBean("planRequest");
		planProductionNoteRequest.setSourceInfo(plan);
		planProductionNoteRequest.setTransSubType("note");
		
		Plan request = (Plan) getBean("plan");
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);
		request.setPlanRequest(planProductionNoteRequest);
		try {
			// Invoke Plan Production Notes Web Service
			Plan response = (Plan) getStub().process(
					request);
			noteEffectiveDate = DateHelper.parseDate(userContext.getPlanInfo().getHistoryDate());
			if(response.getPlanResponse().getPlanResults() != null && response.getPlanResponse().getPlanResults().getReturnNote().getNoteDate().equals(decoratedFormat.format(noteEffectiveDate))){
				note = response.getPlanResponse().getPlanResults().getReturnNote();
			}else
				note = new Note();
		} catch (Exception e) {
			e.printStackTrace();
			throw new WebServiceException(e.getMessage());
		}
	}

	/**
	 * Save Note button click event
	 */
	public String processSave(){
		BWSessionData sessionData = (BWSessionData) getSessionData();
		BWUserContext userContext = (BWUserContext) sessionData
				.getUserContext();
		Plan request = (Plan) getBean("plan");
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);
		
		PlanInfo noteInfo = (PlanInfo) getBean("planInfo");
		if(note.getNoteOid() != null && !note.getNoteOid().equalsIgnoreCase("")){
			// Update Note
			noteInfo.setSourceInfoAction(PlanInfo.ACTION_UPDATE);
			noteInfo.setSourceInfoNoteOid(note.getNoteOid());
		}else{
			// Add Note
			noteInfo.setSourceInfoAction(PlanInfo.ACTION_ADD);
			noteInfo.setSourceInfoNoteOid(userContext.getPlanInfo().getSourceInfoOid());
		}
		
		noteInfo.setNoteUser(userAuthRequest.getUserLoginName());
		noteInfo.setNoteText(note.getNoteText());
		noteInfo.setNoteDate(userContext.getPlanInfo().getSourceInfoDate());
		
		PlanRequest planProdNoteRequest = (PlanRequest) getBean("planRequest");
		planProdNoteRequest.setSourceInfo(noteInfo);
		planProdNoteRequest.setTransSubType("note");

		request.setPlanRequest(planProdNoteRequest);
		try {
			// Invoke Plan Production Save Notes Web Service
			Plan response = (Plan) getStub().process(request);
			if(response.getPlanResponse().getPlanResults() != null){
				String noteStatus = response.getPlanResponse().getPlanResults().getReturnNotestatus();
				if(noteStatus != null  && noteStatus.equalsIgnoreCase("added")){
					note.setNoteOid(response.getPlanResponse().getPlanResults().getReturnNote().getNoteOid());
					FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
				}else if (noteStatus != null  && noteStatus.equalsIgnoreCase("updated")){
					FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
				}
			}
			setFieldChangeInd(false);
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
		}
		
		return null;
	}

	/**
	 * Redirect a Request to the specified Page
	 * 
	 * @param page
	 *            The page to redirect the Request
	 */
	private void redirectRequest(String page) {
		ExternalContext externalContext = FacesContext.getCurrentInstance()
				.getExternalContext();
		String pageURL = externalContext.getRequestContextPath() + page;
		try {
			externalContext.redirect(pageURL);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

}