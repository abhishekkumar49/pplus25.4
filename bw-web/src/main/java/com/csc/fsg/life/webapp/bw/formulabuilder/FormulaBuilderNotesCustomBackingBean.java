package com.csc.fsg.life.webapp.bw.formulabuilder;

import java.util.Date;

import jakarta.faces.context.FacesContext;
import jakarta.faces.event.PhaseId;
import jakarta.faces.event.ValueChangeEvent;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.bw.formulabuilder.bo.FormulaNote;
import com.csc.fsg.life.bw.formulabuilder.bo.FormulaNotes;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.webapp.bw.common.BWSessionData;
import com.csc.fsg.life.webapp.bw.common.FormulaBuilderSessionData;
import com.csc.fsg.life.webapp.bw.common.FormulaState;
import com.csc.fsg.life.webapp.util.FacesUtils;

/*Modifications: T0180*/

public class FormulaBuilderNotesCustomBackingBean extends
		FormulaBuilderNotesBackingBean {
	
	private static final String OPERATION_ADD = "new";
	private static final String OPERATION_UPDATE = "update";
	private static final String OPERATION_DELETE = "DELETE";	
	private boolean notesExist;
	/** List supporting table for object FormulaNotes. */
	private FormulaNote note;	
	
	/**
	 * @return the notesExist
	 */
	public boolean isNotesExist() {
		return notesExist;
	}	

	/**
	 * Life cycle method used to initialize any beans prior to page load.
	 * 
	 * @throws BusinessException
	 *             If there is an exception during initialization.
	 * @throws CloneNotSupportedException 
	 */
	@Override
	public void init() throws BusinessException {
		// Call framework first.
		if (!isInitialized()) {
			super.init();
			FormulaBuilderSessionData formulaSessData = ((BWSessionData) getSessionData()).getFormulaSessionData();
			// Get the View's state from the cache.
			if (formulaSessData.getFormulaState(formulaSessData.getCurrentFormulaId()) != null) {
				FormulaState formulaState =  formulaSessData.getFormulaState(formulaSessData.getCurrentFormulaId());
				// Set the copy of the cached Formula, so that the cached Formula
				// won't be changed unless the Save button is clicked.
				if (formulaState.getFormula() != null
						&& formulaState.getFormula().getFormulaNotes() != null
						&& formulaState.getFormula().getFormulaNotes().getFormulaNote() != null) {

					try {
						note = (FormulaNote) formulaState.getFormula()
								.getFormulaNotes().getFormulaNote().clone();
						formulaNote.clear();
						if (note != null) {			
							formulaNote.add(note);
							notesExist = true;
						}
					} catch (CloneNotSupportedException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}

				}
			}
		}
	}
	
	/**
	 * Value Change Event for the Row clicked by user.
	 * @param event
	 */
	public void formulaNoteSelectedRowChanged(ValueChangeEvent event) {
		PhaseId phaseId = event.getPhaseId();
		if (phaseId.equals(PhaseId.ANY_PHASE)) {
			event.setPhaseId(PhaseId.UPDATE_MODEL_VALUES);
			event.queue();
			return;
		}
		if (getFormulaNoteSelectedObject() != null) {
			StringBuffer details = new StringBuffer();
			if (note.getTextList() != null)
				for (String line : note.getTextList()) 
					details.append(line);
			setDetail(details.toString());
			
			setOperation(OPERATION_UPDATE);
			setFieldChangeInd(false);
		} else {
			setDetail("");
			setOperation("");
			setFieldChangeInd(false);
		}
	}
	
	/**
	 * Respond to a click on the <em>Add Note</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */	
	public void processAdd() {
		setFormulaNoteSelectedRows("");
		setDetail("");
		setOperation(OPERATION_ADD);
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler().
			handleNavigation(FacesContext.getCurrentInstance(), null, null);
	}
	
	/**
	 * Respond to a click on the <em>Delete Note</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */	
	public void processDelete() {
		formulaNote = null;
		formulaNote.clear();
		setDetail("");
		setOperation(OPERATION_DELETE);
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler().
			handleNavigation(FacesContext.getCurrentInstance(), null, null);
	}
	
	/**
	 * Respond to a click on the <em>Cancel</em> button. Cancels all the Result
	 * changes
	 * 
	 * @return String literal used for JSF navigation.
	 */	
	public String processCancel() {
		FormulaBuilderSessionData formulaSessData = ((BWSessionData) getSessionData()).getFormulaSessionData();
		// Get the View's state from the cache.
		if (formulaSessData.getFormulaState(formulaSessData.getCurrentFormulaId()) != null) {
			FormulaState formulaState =  formulaSessData.getFormulaState(formulaSessData.getCurrentFormulaId());
			if (formulaState.getFormula() != null && formulaState.getFormula().getFormulaNotes() != null) {
				note = formulaState.getFormula().getFormulaNotes().getFormulaNote();
				formulaNote.clear();
				if (note != null) {						
					formulaNote.add(note);
					notesExist = true;
				}
			}
		}
		BWSessionData sessionData = (BWSessionData)getSessionData();
		sessionData.getFormulaSessionData().setEventTriggered(FormulaBuilderSessionData.NO_EVENT);
		FacesUtils.resetManagedBean("FormulaBuilderNotesBackingBean");
		return "FORMULA_NOTES";
	}
	
	/**
	 * Respond to a click on the <em>Add Note</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */	
	public void processSave() {
		if (getOperation().equals(OPERATION_UPDATE)) {
			((FormulaNote) formulaNote.get(0)).setTextList(new String[]{detail.toUpperCase()});
			((FormulaNote) formulaNote.get(0)).setAuthor(getUserContext().getUserId());
			notesExist = true;
			setFormulaNoteSelectedRows("");
		} else if (getOperation().equals(OPERATION_ADD)) {
			formulaNote.clear();
			note = (FormulaNote) getBean("formulaNote");
			note.setTextList(new String[]{detail.toUpperCase()});
			note.setAuthor(getUserContext().getUserId());		
			formulaNote.add(note);		
			notesExist = true;
		}
		FormulaBuilderSessionData formulaSessData = ((BWSessionData) getSessionData()).getFormulaSessionData();
		if (formulaSessData.getFormulaState(formulaSessData.getCurrentFormulaId()) != null) {
				FormulaState formulaState =  formulaSessData.getFormulaState(formulaSessData.getCurrentFormulaId());
				formulaState.getFormulaReturn().setChangeIndicator(true);
				if (formulaSessData.getPlanInfo() != null)
					((FormulaNote) formulaNote.get(0)).setText_dt(formulaSessData.getPlanInfo().getHistoryDate());
				else
					((FormulaNote) formulaNote.get(0)).setText_dt(DateHelper.toFormattedNumericString(new Date()));
				if (formulaState.getFormula().getFormulaNotes() == null) {
					formulaState.getFormula().setFormulaNotes((FormulaNotes) getBean("formulaNotes"));
				}
				formulaState.getFormula().getFormulaNotes().setFormulaNote((FormulaNote) formulaNote.get(0));
				formulaSessData.cacheFormulaState(formulaSessData.getCurrentFormulaId(), formulaState);
		}
		setDetail("");
		setOperation("");
		setFieldChangeInd(false);
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler().
		handleNavigation(FacesContext.getCurrentInstance(), null, null);
	}
}
