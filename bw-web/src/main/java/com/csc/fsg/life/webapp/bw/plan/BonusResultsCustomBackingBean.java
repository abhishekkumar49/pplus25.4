package com.csc.fsg.life.webapp.bw.plan;

import java.io.IOException;
import java.io.PrintWriter;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;
import jakarta.servlet.http.HttpServletResponse;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.bw.arch.bo.UserAuthRequest;
import com.csc.fsg.life.bw.context.BWUserContext;
import com.csc.fsg.life.bw.plan.bo.Plan;
import com.csc.fsg.life.bw.plan.bo.PlanInfo;
import com.csc.fsg.life.bw.plan.bo.PlanInfoOverride;
import com.csc.fsg.life.bw.plan.bo.PlanInfoOverrideNote;
import com.csc.fsg.life.bw.plan.bo.PlanRequest;
import com.csc.fsg.life.bw.plan.bo.PlanResponse;
import com.csc.fsg.life.bw.plan.bo.PlanResult;
import com.csc.fsg.life.bw.plan.bo.PlanResultNote;
import com.csc.fsg.life.bw.plan.bo.PlanResults;
import com.csc.fsg.life.bw.plan.bo.TimePeriod;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.common.util.NumberHelper;
import com.csc.fsg.life.webapp.bw.common.BWSessionData;
import com.csc.fsg.life.webapp.util.CustomHtmlDataTable;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications :PPREL14-873, T0180, PPREL14-937, PPLUSDEV-5035, PPLUSDEV-15924 */

public class BonusResultsCustomBackingBean extends BonusResultsBackingBean {

	private static final long serialVersionUID = 1L;
	public static final String ret = "AMOUNTOVERRIDE";
	private static final String FROMPAGE = "FROM_PAGE";
	private static final String PLANPRODUCTIONPAGE = "BONUSRESULTS";
	private static final String TO = " to ";
	
	private boolean processDisabled;
	private boolean displayAllResultsEnabled;
	private boolean submitRendered;
	private boolean notesDisabled;
	private boolean agentSearchEnabled;
	private boolean saveAmountOverideEnabled;
	
	private Date startDate;
	private Date endDate;
	
	private Map<String, PlanInfoOverride> bonusResultsTableOverrideDataTemp;	
	private PlanInfo planInfo;	
	private PlanResult planResult;	
	private TimePeriod timePeriod;	
	private String rowStyles;	
	private int totalResults;	
	DecimalFormat decimalformat = new DecimalFormat("##.##");
		
	/**
	 * Life cycle method used to initialize any beans prior to page load.
	 * @throws BusinessException If there is an exception during initialization.
	 */
	@Override
	public void init() throws BusinessException  {
		// Call framework first.
		if (!isInitialized()) {
			super.init();
			agentSearchEnabled = true;
			displayAllResultsEnabled = true;
			setSubmitRendered(false);
			processDisabled = true;
			invokeInitialWebservice();
			if (FacesUtils.getSessionAttribute(FROMPAGE) != null
					&& ((String) FacesUtils.getSessionAttribute(FROMPAGE)).equals("PLAN_CONSTRUCTION")) {
				setPlanProdMode("N");
			} else {
				setPlanProdMode("Y");
			}
			getNotepadData();
		}
		
	}

	private void invokeInitialWebservice() {
			/* get the PlanInfo from session if not found in request */
			if (getPlanInfo() == null || getPlanInfo().getSourceInfoOid() == null) {
				BWSessionData sessionData = (BWSessionData) getSessionData();
				BWUserContext userContext = (BWUserContext) sessionData
						.getUserContext();
				setPlanInfo(userContext.getPlanInfo());
			}
				PlanInfo info = (PlanInfo) getBean("planInfo");
				info.setSourceInfoDate(getPlanInfo().getSourceInfoDate());
				info.setSourceInfoOid(getPlanInfo().getSourceInfoOid());
				PlanRequest planRequest = (PlanRequest) getBean("planRequest");
				planRequest.setTransSubType("timeperiods");
				planRequest.setSourceInfo(info);
				Plan response = inquire(planRequest);
				if (response!= null) {
					PlanResponse planResponse = response.getPlanResponse();
					planResults = (PlanResults) getBean("planResults");
					if (planResponse.getPlanResults() != null) 
						planResults.setTimePeriod(planResponse.getPlanResults().getTimePeriod());
					try {
						startDate = DateHelper.parseDate0s9s(planResponse.getStartDate(), DateHelper.NUMERIC_FORMAT);
						endDate = DateHelper.parseDate0s9s(planResponse.getEndDate(), DateHelper.NUMERIC_FORMAT);
						effectiveDate = DateHelper.parseDate0s9s(planResponse.getEffectiveDate(), DateHelper.NUMERIC_FORMAT);
						nextDateRange = DateHelper.toFormattedString(startDate)+ TO + DateHelper.toFormattedString(endDate);
					} catch (ParseException e) {
						e.printStackTrace();
					}
					processDisabled = isExecuteProcess()? false: true;
				} 
			}

	/**
	 * Respond to a click on the <em>Process</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String process() {
		PlanInfo sourceInfo = (PlanInfo) getBean("planInfo");
		sourceInfo.setSourceInfoOid(getPlanInfo().getSourceInfoOid());
		PlanRequest planRequest = (PlanRequest) getBean("planRequest");
		planRequest.setTransSubType("execute");
		if (getTimePeriodSelectedObject() != null || !isExecuteProcess()) {
			sourceInfo.setSourceProcessType("reprocess");
			sourceInfo.setSourceInfoDate(getTimePeriodSelectedObject().getProcessDateString());
			sourceInfo.setSourceInfoTimeOid(getTimePeriodSelectedObject().getTimeOid());
		} else {
			sourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString9s(effectiveDate));
			sourceInfo.setSourceProcessType("current_date");
		} 
		planRequest.setSourceInfo(sourceInfo);
		Plan plan = inquire(planRequest);
		if (plan != null && plan.getPlanResponse() != null)
			handleResults(plan.getPlanResponse());
		resetBonusResultsTableOverrideDataTemp();
		return null;
	}
	
	private boolean isExecuteProcess() {
		return (effectiveDate.compareTo(startDate) >= 0) && (effectiveDate.compareTo(endDate)<= 0);
		
	}
	
	/**
	 * Value Change Event for the effective Date changed by user.
	 * @param event
	 */
	public void effectiveDateChanged(ValueChangeEvent event) {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		processDisabled = isExecuteProcess()? false: true;
	}

	/**
	 * Respond to a click on the <em>Cancel</em> button. 
	 * Cancels all the Result changes
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processCancel() {
		TimePeriod record = getTimePeriodSelectedObject();
		if (record != null) {
			setTimePeriod(record);
			PlanInfo sourceInfo = (PlanInfo) getBean("planInfo");
			sourceInfo.setSourceInfoDate(record.getProcessDateString());
			sourceInfo.setSourceInfoOid(getPlanInfo().getSourceInfoOid());
			sourceInfo.setSourceInfoTimeOid(record.getTimeOid());
			PlanRequest planRequest = (PlanRequest) getBean("planRequest");
			planRequest.setTransSubType("results");
			planRequest.setSourceInfo(sourceInfo);
			Plan response = inquire(planRequest);
			if (response != null && response.getPlanResponse() != null)
				handleResults(response.getPlanResponse());
			resetBonusResultsTableOverrideDataTemp();
			setSubmitRendered(false);
		}
		return FacesUtils.getCurrentViewId();
	}

	/**
	 * Retrieve the list of Batch Events for the current user, and use it to
	 * populate the index table.
	 * 
	 */
	private Plan inquire(PlanRequest planRequest) {
		Plan request = (Plan) getBean("plan");
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);
		request.setPlanRequest(planRequest);
		// Invoke Plan Production Web Service
		Plan response = null;
		try {
			response = (Plan) getStub().process(request);
			if (response.getPlanResponse().getError_message() != null){
				log.info("Error "	+ response.getPlanResponse().getError_message());
				FacesUtils.addErrorMessage(response.getPlanResponse().getError_message());
			}
		} catch (Exception e) {
			FacesUtils.addInfoMessage(baseErrorUtil	.getMessage("transaction_error"));
			e.printStackTrace();
		}
		return response;				
	}

	private void handleResults(PlanResponse response) {
		if (response.getPlanResults() != null) {
			planResults.setPlanResult(response.getPlanResults().getPlanResult());
			totalResults = planResults.getPlanResult().size();
			
			for (PlanResult p : planResults.getPlanResult()) {
				if (p.getReturnNote() != null
						&& (p.getReturnNote().getNoteText() != null && !p
								.getReturnNote().getNoteText().equals(""))) {
					p.setNotesRendered(true);
					p.setUrl("/images/message.gif");
				}
			}			
		} else {
			getPlanResults().setPlanResult(null);
			FacesUtils.addErrorMessage("Record Not found");
			}
	}

	/**
	 * Value Change Event for the Time Period Index
	 * row selection.
	 * 
	 * @param event
	 */
	public void timePeriodSelectedRowChanged(ValueChangeEvent event) {
		TimePeriod record = null;
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		record = (TimePeriod) getTimePeriodSelectedObject();
		if (record != null) {
			processDisabled = (getPlanProdMode().equals("Y"))? false : true;
			setTimePeriod(record);
			PlanInfo sourceInfo = (PlanInfo) getBean("planInfo");
			sourceInfo.setSourceInfoDate(record.getProcessDateString());
			sourceInfo.setSourceInfoOid(getPlanInfo().getSourceInfoOid());
			sourceInfo.setSourceInfoTimeOid(record.getTimeOid());
			PlanRequest planRequest = (PlanRequest) getBean("planRequest");
			planRequest.setTransSubType("results");
			planRequest.setSourceInfo(sourceInfo);
			Plan response = inquire(planRequest);
			if (response != null && response.getPlanResponse() != null)
				handleResults(response.getPlanResponse());
			resetBonusResultsTableOverrideDataTemp();
						
			FacesContext.getCurrentInstance().renderResponse();
		} else {
			processDisabled = true;
		}
	}

	/**
	 * ValueChange Event Fired on selection of
	 * row of Plan Results Index
	 * 
	 * @param event
	 */
	public void planResultSelectedRowChanged(ValueChangeEvent event) {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		resetAmountOverrideInfo();
		if (event.getOldValue() != null && !event.getOldValue().equals("")) {
			int ind = getTableRowIndex(event.getOldValue().toString());
			if (ind < getPlanResultTableModel().size())
				getPlanResultTableModel().get(ind).setAmountRendered(true);
		}	
		PlanResult newRecord = getPlanResultSelectedObject();
		
		if (event.getNewValue() != null && !event.getNewValue().equals("")	&& newRecord != null) {
				newRecord.setSelected(true);
				newRecord.setAmountRendered(false);
				if (newRecord.getOverride() != null) {
					setLastChangedBy(newRecord.getOverride().getOverrideUser());
					setLastChangedDate(newRecord.getOverride().getOverrideDate());
					setOriginalAmount(Double.valueOf(newRecord.getOverride().getOverrideOrigAmount()));
					setLastChangedTime(newRecord.getOverride().getOverrideTime());
				} 
		} else {
				if (event.getOldValue() != null && !event.getOldValue().equals("")) {
					int index = getTableRowIndex(event.getOldValue().toString());
					if (event.getNewValue().equals("") && index < getPlanResultTableModel().size()) {
						// if row selection removed , revert the row object
						String key = getPlanResultTableModel().get(index).getResultOid();
						if (bonusResultsTableOverrideDataTemp.containsKey(key)) {
							bonusResultsTableOverrideDataTemp.remove(key);
							getPlanResultTableModel().get(index).setAmount(getPlanResultTableModel().get(index).getOldAmount());
							getPlanResultTableModel().get(index).getReturnNote().setNoteText(
									getPlanResultTableModel().get(index).getReturnNote().getOldNotes());
							
							setSubmitRendered(bonusResultsTableOverrideDataTemp	.isEmpty() ? false : true);
						}
						// disable the amount field of the old row
						getPlanResultTableModel().get(index).setAmountRendered(true);
						getPlanResultTableModel().get(index).setSelected(false);
					}
				}
		}
	}

	/**
	 * Respond to a click on the <em>Display All</em> button.
	 * 
	 */
	public void displayAll() {
		PlanInfo sourceInfo = (PlanInfo) getBean("planInfo");
		sourceInfo.setSourceInfoDate(DateHelper
				.toFormattedNumericString(new Date()));
		sourceInfo.setSourceInfoOid(getPlanInfo().getSourceInfoOid());
		sourceInfo.setSourceInfoTimeOid(getTimePeriod().getTimeOid());

		PlanRequest planRequest = (PlanRequest) getBean("planRequest");
		planRequest.setTransSubType("results");
		planRequest.setSourceInfo(sourceInfo);
		Plan response = inquire(planRequest);
		if (response != null && response.getPlanResponse() != null)
			handleResults(response.getPlanResponse());
		setDisplayAllResultsEnabled(true);
		setPlanResultSelectedRows("");
		refreshPage();
	}
	
	/**
	 * Respond to a click on the <em>Agent Search</em> button.
	 * 
	 */
	public void agentSearch() {
		if (agentFirstName != null && !agentFirstName.equals("")
				&& (agentLastName == null || agentLastName.equals(""))) 
			FacesUtils.addErrorMessage("Please enter Last Name");
		 else {
			PlanInfo plan = (PlanInfo) getBean("planInfo");
			PlanRequest planRequest = (PlanRequest) getBean("planRequest");
			plan.setSourceInfoAgentID(agentID);
			plan.setSourceInfoAgentFirst(agentFirstName);
			plan.setSourceInfoAgentLast(agentLastName);
			plan.setSourceInfoDate(DateHelper.toFormattedNumericString(new Date()));
			plan.setSourceInfoOid(getPlanInfo().getSourceInfoOid());
			if (getTimePeriod() != null && getTimePeriod().getTimeOid() != null)
				plan.setSourceInfoTimeOid(getTimePeriod().getTimeOid());
			planRequest.setSourceInfo(plan);
			planRequest.setTransSubType("agentsearch");
			Plan response = inquire(planRequest);
			if (response != null && response.getPlanResponse()!= null && response.getPlanResponse().getPlanResults() != null) {
				if (response.getPlanResponse().getPlanResults().getPlanResult().size() < totalResults)
					setDisplayAllResultsEnabled(false);
				else
					setDisplayAllResultsEnabled(true);
				planResults.setPlanResult(response.getPlanResponse().getPlanResults().getPlanResult());
				for (PlanResult p : planResults.getPlanResult()) {
					if (p.getReturnNote() != null) {
						p.setNotesRendered(true);
						p.setUrl("/images/message.gif");
					}
				}
			} else {
				FacesUtils.addInfoMessage("No Results found ");
				setDisplayAllResultsEnabled(true);
			}
			fieldChangeInd = false;
			agentID = "";
			agentFirstName = "";
			agentLastName = "";
			notepadData = "";
			setPlanResultSelectedRows("");
			refreshPage();
		}
	}

	/**
	 * Respond to a click on the <em>Export</em> Icon.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String planResultGenerateCSVFile() {
		List<PlanResult> planResultList = getPlanResultTableModel();
		if (planResultList.size() == 0) {
			FacesUtils.addErrorMessage("No Record for Export");
			return "failure";
		} else {
			FacesContext facesContext = FacesContext.getCurrentInstance();
			String encodingType = "UTF-8";

		try {
			HttpServletResponse response = (HttpServletResponse) facesContext.getExternalContext().getResponse();
			response.setContentType("text/csv");
			response.setHeader("Content-disposition", "attachment;filename=data.csv");
			PrintWriter writer = response.getWriter();
			
			writer.append("Process Date");
			writer.append(',');
			writer.append("Business Unit");
			writer.append(',');
			writer.append("Role");
			writer.append(',');
			writer.append("LOB");
			writer.append(',');
			writer.append("RESULT");
			writer.append(',');
			writer.append('\n');
			List<PlanResult> results = planResults.getPlanResult();
			for (int i = 0; i < results.size(); i++) {

				writer.append(results.get(i).getProcessDate().toString());
				writer.append(',');
				writer.append(escapeDelimiter(results.get(i).getAgentDisplay(),	','));
				writer.append(',');
				writer.append(results.get(i).getRole());
				writer.append(',');
				writer.append(results.get(i).getLob());
				writer.append(',');
				if (results.get(i).getAmount() != null	&& !results.get(i).getAmount().equals(""))
					writer.append(String.valueOf(NumberHelper.roundDouble(
							Double.parseDouble(results.get(i).getAmount()), 2)));
				else
					writer.append("");
				writer.append('\n');
			}

			writer.flush();
			writer.close();
			facesContext.responseComplete();
		} catch (IOException e1) {
			e1.printStackTrace();
			return "failure";
		}
		return "success";
		}
	}	
	
	/**
	 * Respond to a click on the <em>Submit</em> button.
	 * Submits all the changes done in the Bonus Results Page
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public void processSubmit() {
		//check if any updates are done in the page before processing
		if (!getBonusResultsTableOverrideDataTemp().isEmpty()) {
			int index = 0;
			PlanInfoOverride[] overrides = new PlanInfoOverride[getBonusResultsTableOverrideDataTemp().size()];
			for (Map.Entry<String, PlanInfoOverride> p : getBonusResultsTableOverrideDataTemp()	.entrySet()) {
				overrides[index++] = p.getValue();
			}
			//Invoke override web service
			PlanInfo plan = (PlanInfo) getBean("planInfo");
			plan.setSourceInfoDate(DateHelper.toFormattedNumericString(new Date()));
			plan.setSourceInfoOverride(overrides);
			PlanRequest planRequest = (PlanRequest) getBean("planRequest");
			planRequest.setSourceInfo(plan);
			planRequest.setTransSubType("override");
			Plan response = inquire(planRequest);
			//update the model with the latest  response
			if (response != null && response.getPlanResponse()!= null && response.getPlanResponse().getPlanResults() != null) {
				List<PlanResult> overridenPlanResults = response.getPlanResponse().getPlanResults().getPlanResult();
				int index1 = 0;
				boolean saved = false;
				for (PlanResult p : planResults.getPlanResult()) {
					for (PlanResult o : overridenPlanResults) {
						if (p.getResultOid().equals(o.getResultOid())) {
							saved = ((p.getAmount().equals(o.getAmount())) ? true : false);
							if (saved)p.setOverride( o.getOverride());
							p.setAmountRendered(true);
							planResults.setPlanResult(index1, p);
							if (p.getReturnNote() != null && o.getReturnNote() != null) {
								if(p.getReturnNote().getNoteOid() == null) {
									p.setReturnNote(o.getReturnNote());
									if (p.getReturnNote().getNoteText() != null && !p.getReturnNote().getNoteText().equals("")){
										p.setNotesRendered(true);
										p.setUrl("/images/message.gif");
									} else {
										p.setNotesRendered(false);
										p.setUrl("");
									}
								saved = true;//added notes
								} else if (p.getReturnNote().getNoteText().equals(o.getReturnNote().getNoteText())){
									saved = true;//updated notes
									if (p.getReturnNote().getNoteText()!=null && !p.getReturnNote().getNoteText().equals("")){
										p.setNotesRendered(true);
										p.setUrl("/images/message.gif");
									} else {
										p.setNotesRendered(false);
										p.setUrl("");
									}
								}
							}

						}
					}
				index1++;
			}			
			if (saved) FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
		}
		if (getPlanResultSelectedObject() != null) 
			setPlanResultSelectedRows("");
		resetBonusResultsTableOverrideDataTemp();
		setSubmitRendered(false);
		refreshPage();
		} else 
			FacesUtils.addInfoMessage("No Updates done");
	}
	
	/**
	 * ValueChange Event Fired on change of 
	 * 
	 * Results in the Plan Results Index
	 * 
	 * @param event
	 */
	public void amountChanged(ValueChangeEvent event) {
		
		if (event.getNewValue() != null	&& !event.getNewValue().toString().trim().equalsIgnoreCase("")) {			
			Double newResult = Double.valueOf(event.getNewValue().toString());			
			Double oldResult = (event.getOldValue()!=null && !event.getOldValue().equals(""))?Double.valueOf(GetTwoDecimal(event.getOldValue())):null;
			
			if (!newResult.equals(oldResult)) {
				UIComponent component = event.getComponent();
				
			if (component instanceof UIInput) {
				UIInput input = (UIInput) component;
				input.updateModel(FacesContext.getCurrentInstance());
			}
			UIComponent comp = component.getParent();
			CustomHtmlDataTable table = (CustomHtmlDataTable) comp.getParent();
			int index = table.getRowIndex();

			PlanResult planResult = getPlanResultTableModel().get(index);
			if (planResult.isSelected()) {
				getPlanResultTableModel().get(index).setAmountRendered(true);
				if (getBonusResultsTableOverrideDataTemp().containsKey(planResult.getResultOid())) {
					getBonusResultsTableOverrideDataTemp().get(
							planResult.getResultOid()).setSourceInfoAmount(event.getNewValue().toString());
				} else {
					PlanInfoOverride planInfoOverride = (PlanInfoOverride) getBean("planInfoOverride");
					planInfoOverride.setSourceInfoAmount(event.getNewValue().toString());
					planInfoOverride.setSourceInfoOverOid(planResult.getResultOid());
					getBonusResultsTableOverrideDataTemp().put(planResult.getResultOid(), planInfoOverride);
				}
				planResult.setOldAmount(event.getOldValue() != null ? event.getOldValue().toString() : null);
				setSubmitRendered(getBonusResultsTableOverrideDataTemp().isEmpty()? false: true);
				setFieldChangeInd(true);
			}
			}
		}
	}	

	/**
	 * Adds/Updates Plan Results Note info
	 * 
	 * Temporary Save Note button click event
	 */
	public void save() {
		if (getPlanResultSelectedObject() != null) {
			PlanInfoOverrideNote noteInfo = (PlanInfoOverrideNote) getBean("planInfoOverrideNote");
			noteInfo.setNoteText(notepadData);
			noteInfo.setNoteUser(((BWUserContext) (((BWSessionData) getSessionData()).getUserContext())).getUserId());
			PlanInfoOverride planOverride;
			if (getPlanResultSelectedObject().getReturnNote() != null
					&& getPlanResultSelectedObject().getReturnNote().getNoteOid() != null
					&& !getPlanResultSelectedObject().getReturnNote().getNoteOid().equalsIgnoreCase("")) {
				// Update Note			
				noteInfo.setNoteAction(PlanInfo.ACTION_UPDATE);
				noteInfo.setNoteOid(getPlanResultSelectedObject().getReturnNote().getNoteOid());
				noteInfo.setNoteDate(getPlanResultSelectedObject().getReturnNote().getNoteDate());
				noteInfo.setOldNotes(getPlanResultSelectedObject().getReturnNote().getNoteText());
				getPlanResultSelectedObject().getReturnNote().setNoteText(notepadData);
				
			} else {
				// Add Note
				noteInfo.setNoteAction(PlanInfo.ACTION_ADD);
				noteInfo.setNoteDate(DateHelper.toFormattedNumericString(new Date()));
				PlanResultNote returnNote = (PlanResultNote) getBean("planResultNote");
				returnNote.setNoteText(notepadData);
				getPlanResultSelectedObject().setReturnNote(returnNote);
				noteInfo.setNoteOid(getPlanResultSelectedObject().getResultOid());
				noteInfo.setOldNotes("");
			}		
			
			//update the HashMap with new information
			if (getBonusResultsTableOverrideDataTemp().containsKey(getPlanResultSelectedObject().getResultOid())) {
				planOverride = getBonusResultsTableOverrideDataTemp().get(getPlanResultSelectedObject().getResultOid());
				getBonusResultsTableOverrideDataTemp().remove(getPlanResultSelectedObject().getResultOid());
			} else {
				planOverride = (PlanInfoOverride) getBean("planInfoOverride");
				planOverride.setSourceInfoOverOid(getPlanResultSelectedObject().getResultOid());
			}
			planOverride.setNote(noteInfo);		
			getBonusResultsTableOverrideDataTemp().put(getPlanResultSelectedObject().getResultOid(), planOverride);
			setSubmitRendered(getBonusResultsTableOverrideDataTemp().isEmpty()? false : true);
			setFieldChangeInd(true);
			refreshPage();
		}
	}
	
	/**
	 * Returns the data model for the bonusResult table.
	 * 
	 * @return the data model for the bonusResult table.
	 */
	public List<PlanResult> getPlanResultTableModel() {
		planResultTableModel = new ArrayList<PlanResult>();
		if (getPlanResults().getPlanResult() != null) {
			List<PlanResult> valuesBO = getPlanResults().getPlanResult();

			// Build a new list so sorting doesn't affect business object.

			for (int i = 0; i < valuesBO.size(); i++) {
				PlanResult res = (PlanResult) valuesBO.get(i);

				planResultTableModel.add(res);
			}

			// Sort list
			planResultSorter.sort(planResultTableModel);
		}

		return planResultTableModel;
	}

	/**
	 * Returns the data model for the timePeriod table.
	 * 
	 * @return the data model for the timePeriod table.
	 */
	public List<TimePeriod> getTimePeriodTableModel() {
		timePeriodTableModel = new ArrayList<TimePeriod>();

		if (getPlanResults().getTimePeriod() != null) {

			List<TimePeriod> valuesBO = getPlanResults().getTimePeriod();

			// Build a new list so sorting doesn't affect business object.

			for (int i = 0; i < valuesBO.size(); i++) {
				timePeriodTableModel.add(valuesBO.get(i));
			}

			// Sort list
			timePeriodSorter.sort(timePeriodTableModel);
		}
		return timePeriodTableModel;
	}

	/**
	 * @return Comma-delimited list of CSS class names to 
	 * be applied to each column.
	 */
	public String getTimePeriodColumnClasses() {
		StringBuilder buf = new StringBuilder();
		buf.append("list-column-center,");
		buf.append("list-column-center");
		return buf.toString();
	}
	
	/**
	 * 
	 */
	public String getPlanResultRowClasses() {
		List<PlanResult> list = getPlanResultTableModel();
		rowStyles = "";
		int count = 2;
		for (PlanResult p : list) {
			if (p.getOverride() != null) {
				rowStyles += "idi_redpea";
			} else if (count % 2 == 0) {
				rowStyles += "rowEven";
			} else if (count % 2 == 1) {
				rowStyles += "rowOdd";
			}
			rowStyles += ",";
			count++;
		}
		if (rowStyles.equals("")) {
			rowStyles = "rowOdd,rowEven";
		} else {
			rowStyles = rowStyles.substring(0, rowStyles.length() - 1);
		}
		return rowStyles;
	}
	
	/**
	 * @return the notepadData
	 */
	public String getNotepadData()	{	
		if (!getPlanResultSelectedRows().equals("") 
				&&  getPlanResultSelectedObject().getReturnNote() != null)
			notepadData = getPlanResultSelectedObject().getReturnNote().getNoteText();
		else
			notepadData = "";
		return notepadData;
	}
	
	private void refreshPage() {
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler().
		handleNavigation(FacesContext.getCurrentInstance(), null, PLANPRODUCTIONPAGE);
		FacesContext.getCurrentInstance().renderResponse();
	}	
	
	private void resetAmountOverrideInfo() {
		setLastChangedBy("");
		setLastChangedDate("");
		setOriginalAmount(null);
		setLastChangedTime("");
	}
	
	private String escapeDelimiter(String strValue, char delimiter) {
		String quote = "\"";
		String escaped_quote = "\"\"";

		if (strValue.contains(quote))
			strValue = strValue.replace(quote, escaped_quote);

		if (strValue.indexOf(delimiter) > -1)
			strValue = quote + strValue + quote;

		return strValue;
	}
	
	private String GetTwoDecimal(Object d) {
	     // round to two decimal places
        return decimalformat.format(Double.valueOf(d.toString())); 
	}
	
	/**
	 * @return the submitRendered
	 */
	public boolean isSubmitRendered() {
		return submitRendered;
	}

	/**
	 * @param submitRendered
	 *            the submitRendered to set
	 */
	public void setSubmitRendered(boolean submitRendered) {
		this.submitRendered = submitRendered;
	}

	/**
	 * @return the notesDisabled
	 */
	public boolean isNotesDisabled() {
		return notesDisabled;
	}

	/**
	 * @param notesDisabled
	 *            the notesDisabled to set
	 */
	public void setNotesDisabled(boolean notesDisabled) {
		this.notesDisabled = notesDisabled;
	}

	/**
	 * @return the planInfo
	 */
	public PlanInfo getPlanInfo() {
		return planInfo;
	}

	/**
	 * @param planInfo
	 *            the planInfo to set
	 */
	public void setPlanInfo(PlanInfo planInfo) {
		this.planInfo = planInfo;
	}

	/**
	 * @return the saveAmountOverideEnabled
	 */
	public boolean isSaveAmountOverideEnabled() {
		return saveAmountOverideEnabled;
	}

	/**
	 * @param saveAmountOverideEnabled
	 *            the saveAmountOverideEnabled to set
	 */
	public void setSaveAmountOverideEnabled(boolean saveAmountOverideEnabled) {
		this.saveAmountOverideEnabled = saveAmountOverideEnabled;
	}

	public void setAgentSearchEnabled(boolean agentSearchEnabled) {
		this.agentSearchEnabled = agentSearchEnabled;
	}

	/**
	 * @return the bonusResult
	 */
	public PlanResult getPlanResult() {
		return planResult;
	}

	/**
	 * @param bonusResult
	 *            the bonusResult to set
	 */
	public void setPlanResult(PlanResult planResult) {
		this.planResult = planResult;
	}

	/**
	 * @return the timePeriod
	 */
	public TimePeriod getTimePeriod() {
		return timePeriod;
	}

	/**
	 * @param timePeriod
	 *            the timePeriod to set
	 */
	public void setTimePeriod(TimePeriod timePeriod) {
		this.timePeriod = timePeriod;
	}

	/**
	 * @return the displayAllResultsEnabled
	 */
	public boolean isDisplayAllResultsEnabled() {
		return displayAllResultsEnabled;
	}

	/**
	 * @param displayAllResultsEnabled
	 *            the displayAllResultsEnabled to set
	 */
	public void setDisplayAllResultsEnabled(boolean displayAllResultsEnabled) {
		this.displayAllResultsEnabled = displayAllResultsEnabled;
	}

	private void resetBonusResultsTableOverrideDataTemp() {
		if (getBonusResultsTableOverrideDataTemp() != null) 
			getBonusResultsTableOverrideDataTemp().clear();
		 else
			setBonusResultsTableOverrideDataTemp(new HashMap<String, PlanInfoOverride>());
	}
	
	/**
	 * @return the bonusResultsTableOverrideDataTemp
	 */
	public Map<String, PlanInfoOverride> getBonusResultsTableOverrideDataTemp() {
		return bonusResultsTableOverrideDataTemp;
	}

	/**
	 * @param bonusResultsTableOverrideDataTemp
	 *            the bonusResultsTableOverrideDataTemp to set
	 */
	public void setBonusResultsTableOverrideDataTemp(
			Map<String, PlanInfoOverride> bonusResultsTableOverrideDataTemp) {
		this.bonusResultsTableOverrideDataTemp = bonusResultsTableOverrideDataTemp;
	}
	
	/**
	 * @param rowStyles
	 *            the rowStyles to set
	 */
	public void setRowStyles(String rowStyles) {
		this.rowStyles = rowStyles;
	}
	
	/**
	 * 
	 */
	public boolean isCancelRendered() {
		return this.isSubmitRendered();
	}
	
	/**
	 * 
	 * @return
	 */
	public boolean isAgentSearchEnabled() {
		return agentSearchEnabled;
	}

	/**
	 * @return the processDisabled
	 */
	public boolean isProcessDisabled() {
		return processDisabled;
	}
}
