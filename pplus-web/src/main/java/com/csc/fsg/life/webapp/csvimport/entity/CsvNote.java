package com.csc.fsg.life.webapp.csvimport.entity;

import static com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType.NOTE;

import java.io.IOException;
import java.text.ParseException;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;

import com.csc.fsg.life.biz.bo.BatchInputItem;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.copyobject.CopyObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.NpadModel;
import com.csc.fsg.life.pplus.arch.service.ProducerNotepadService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.Notepad;
import com.csc.fsg.life.pplus.producer.copyobject.NotepadCopyObject;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntity;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType;
import com.csc.fsg.life.webapp.csvimport.engine.ManagedBeanFactory;
import com.csc.fsg.life.webapp.csvimport.engine.ValueTracker;

/* Modifications: ENH1312, PPLUSDEV-10837  */

public class CsvNote
	extends CsvEntity
{

	/**
	 * 
	 */
	private static final long serialVersionUID = -7134035791934500686L;
	private transient NotepadCopyObject note = null;
	private static final Collection<String> exemptProperties = Arrays.asList("policyNumber", "agencyNumber", "agentId", "beginDate", "endDate");
	//TODO: verify that beginDate and endDate are not truly required

	/**
	 * Constructor.
	 * 
	 * @param userContext
	 *        Encapsulation of user-related information in the current session.
	 * 
	 * @param beanFactory
	 *        An object, which facilitates access to the framework-provided
	 *        managed bean functionality.
	 * 
	 * @param headers
	 *        An array of strings, whose values reflect column headers, as
	 *        specified in the first line of the input csv file.<br>
	 *        Length of this array represents number of columns in the imported
	 *        file.
	 * 
	 * @param inputLine
	 *        A text line holding a series of comma-separated values, which will
	 *        be used to populate fields of this Entity.
	 * 
	 * @param lineNbr
	 *        Line number indicating current position in the input csv file.
	 * 
	 * @exception IOException
	 */
	public CsvNote(PPlusUserContext userContext, ManagedBeanFactory beanFactory, String[] headers, String inputLine, int lineNbr)
		throws IOException
	{
		super(headers, inputLine);
		logParseActivity(NOTE, lineNbr);
		setTrxType(ServiceManagerInput.EVENT_MODE_ADD);

		if (isComment())
			return;

		try
		{
			buildBusinessTransaction(userContext, beanFactory, lineNbr);
		}
		catch (BusinessObjectException e)
		{
			e.printStackTrace();
		}
	}
	
	/**
	 * Gets the NotepadService business service.
	 * @return The service.
	 */
	public ProducerNotepadService getNotepadService() {
		return (ProducerNotepadService) getService("producerNotepadService");
	}

	/**
	 * Create an instance of the business object, which will be submitted to the
	 * Service Manager as a representation of the corresponding line in the
	 * input file.
	 * 
	 * @param userContext
	 *        Encapsulation of user-related information in the current session.
	 * 
	 * @param beanFactory
	 *        An object, which provides access to the framework-provided managed
	 *        bean functionality.
	 * 
	 * @param lineNbr
	 *        Line number indicating position of <em>inputLine</em> in the input
	 *        csv file.
	 */
	private void buildBusinessTransaction(PPlusUserContext userContext, ManagedBeanFactory beanFactory, int lineNbr)
		throws BusinessObjectException
	{
		note = (NotepadCopyObject) beanFactory.getManagedBean("notepad");
		note.init(userContext);
		note.setChangedOperid(userContext.getUserId8());
		note.setChangedDate(new Date());
		buildCustomDefaultValues();

		ValueTracker values = new ValueTracker(fieldValues);

		setPropertyValue(note, "companyCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(note, "policyNumber", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(note, "agencyNumber", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(note, "agentId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(note, "distTableId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(note, "noteType", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		try {
			NpadModel currentData = fetchCurrentRecord(note);
			if (currentData != null) {
				setNonKeyFields(values, lineNbr, currentData);
			} else {
				setPropertyValue(note, "beginDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
				setPropertyValue(note, "noteResolution", values.getNextValue(), lineNbr,
						values.getLatest1BasedColumn());
				String endDate = values.getNextValue();

				if (endDate == null || endDate.trim().equals("")) {
					try {
						note.setEndDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
					} catch (ParseException e) {
						e.printStackTrace();
					}
				} else {
					setPropertyValue(note, "endDate", endDate, lineNbr, values.getLatest1BasedColumn());
				}
				
				values.getNextValue();
				setPropertyValue(note, "noteOrigination", "I", lineNbr, values.getLatest1BasedColumn());
				setPropertyValue(note, "noteSeverity", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
				setPropertyValue(note, "textArea", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
			}
		} catch (BusinessException e) {
			indicateFailure(e.getMessage());
			return;
		}
		validate(note);
		checkAllRequiredValues(note);
	}
	
	private NpadModel fetchCurrentRecord(Notepad note) throws BusinessException {
		NpadModel model = (NpadModel) getBean("npadModel");
			model.setCompanyCd(note.getCompanyCode());
			model.setPolicyNumber(DAOUtils.getJustifiedString(note.getPolicyNumber(), 15));
			model.setAgentId(DAOUtils.getJustifiedString(note.getAgentId(), 10));
			model.setAgencyNum(DAOUtils.getJustifiedString(note.getAgencyNumber(), 6));
			model.setNoteType(note.getNoteType());
		return (NpadModel) getNotepadService().getNotepadRecord(getUserContext(), model);
	}
	
	
	private void setNonKeyFields(ValueTracker values, int lineNbr, NpadModel fetchedData) {
		try {
			String beginDate = null;
			String noteResolution=null;
			String endDate = null;
			String noteSeverity = null;
			String textArea = null;

			beginDate = values.getNextValue();
			if (beginDate.equals("*")) {
				note.setAmiBeginDateInd("N");
				beginDate = "99991231";
				setPropertyValue(note, "beginDate", beginDate, lineNbr, values.getLatest1BasedColumn());
			} else {
				note.setAmiBeginDateInd("Y");
				setPropertyValue(note, "beginDate", beginDate, lineNbr, values.getLatest1BasedColumn());
			}
			noteResolution = values.getNextValue();
			if (noteResolution.equals("*")) {
				if (note != null) {
					setPropertyValue(note, "noteResolution", fetchedData.getNoteResolution(), lineNbr, values.getLatest1BasedColumn());
				} else
					setPropertyValue(note, "noteResolution", "", lineNbr, values.getLatest1BasedColumn());
			} else {
				setPropertyValue(note, "noteResolution", noteResolution, lineNbr, values.getLatest1BasedColumn());
			}

			endDate = values.getNextValue();
			if (endDate.equals("*")) {
				note.setAmiEndDateInd("N");
				endDate = "99991231";
				setPropertyValue(note, "endDate", endDate, lineNbr, values.getLatest1BasedColumn());
			} else {
				note.setAmiEndDateInd("Y");
				setPropertyValue(note, "endDate", endDate, lineNbr, values.getLatest1BasedColumn());
			}
			setPropertyValue(note, "noteOrigination", "I", lineNbr, values.getLatest1BasedColumn());
			values.getNextValue();
			noteSeverity = values.getNextValue();
			if (noteSeverity.equals("*")) {
				note.setAmiNoteSeverityInd("N");
				if (note != null) {
					setPropertyValue(note, "noteSeverity", fetchedData.getNoteSeverity(), lineNbr,
							values.getLatest1BasedColumn());
				} else
					setPropertyValue(note, "noteSeverity", "", lineNbr, values.getLatest1BasedColumn());
			} else {
				note.setAmiNoteSeverityInd("Y");
				setPropertyValue(note, "noteSeverity", noteSeverity, lineNbr, values.getLatest1BasedColumn());
			}

			textArea = values.getNextValue();
			if (textArea.equals("*")) {
				note.setAmiNotepadDataInd("N");
				if (note != null) {
					setPropertyValue(note, "textArea", fetchedData.getNotepadData(), lineNbr,
							values.getLatest1BasedColumn());
				} else
					setPropertyValue(note, "textArea", "", lineNbr, values.getLatest1BasedColumn());
			} else {
				note.setAmiNotepadDataInd("Y");
				setPropertyValue(note, "textArea", textArea, lineNbr, values.getLatest1BasedColumn());
			}
		} catch (CopyObjectException e) {
			e.printStackTrace();
		}
	}

	private void validate(NotepadCopyObject note) {
		if (note.getNoteSeverity().trim().equals("")) {
			indicateMissingRequiredValue("noteSeverity");
		} else {
			checkAllowableValue("Noteseverity", "noteSeverity", note.getNoteSeverity());
		}
		if (note.getNoteType().trim().equals("")) {
			indicateMissingRequiredValue("noteType");
		} else {
			checkAllowableValue("Notetype", "noteType", note.getNoteType());
		}
	}
	
	/**
	 * Build default values, which are not maintained through AVM.
	 */
	@Override
	protected void buildCustomDefaultValues()
		throws BusinessObjectException
	{
		super.buildCustomDefaultValues();
	}

	/**
	 * This method, is used to override the edit for value of a required field.
	 * Such override can be useful if a field is marked as required, but only in
	 * a specific context of other values held by the copy object.<br>
	 * In such cases a custom implementation of the method may be provided in a
	 * subclass, and provide finer granularity of the edit.
	 * 
	 * @param propertyName
	 *        Name of the property representing the potentially required field.
	 * 
	 * @return A flag indicating whether the property indicated by
	 *         <em>propertyName</em> should be exempted from the regular edit.
	 *         The default value is <em>false</em>.
	 * 
	 */
	@Override
	protected boolean isExemptFromBeingRequired(String propertyName)
	{
		return super.isExemptFromBeingRequired(propertyName);
	}

	/**
	 * Indicate whether copy object in this Entity represents root level of the
	 * corresponding copybook. Only copy object from root-level Entities are
	 * directly submitted to Service Manager. Copy objects from other Entities
	 * may be submitted only when referenced as child objects of root-level copy
	 * objects.
	 * 
	 * @return A flag indicating whether the copy object in this Entity is at
	 *         root level of the copybook.
	 */
	@Override
	public boolean isRootCopybook()
	{
		return true;
	}

	/**
	 * @return Type of <code>CsvEntity</code> associated with this object.
	 */
	@Override
	public CsvEntityType getEntityType()
	{
		return NOTE;
	}

	/**
	 * This method is used to obtain the instance of copy object of applicable
	 * type, populated with data extracted from the csv file line corresponding
	 * to this object.
	 * 
	 * @return The initialized and populated value of the copy object.
	 */
	@Override
	public CopyObject getCopyObject()
	{
		return note;
	}

	/**
	 * This method is used to obtain the output of the method
	 * <code>getCopyObject()</code> wrapped in a container object, along with
	 * associated data, such as Event Id.
	 * 
	 * @return The container with copy object and associated data.
	 */
	@Override
	public BatchInputItem getImportInputItem()
	{
		return new BatchInputItem("E0310", getCopyObject(), getTrxType());
	}

	/**
	 * A custom implementation of the <em>toString</em> method, used primarily
	 * for debugging.
	 */
	@Override
	public String toString()
	{
		if (note != null)
			return note.toString();
		else if (fieldValues != null)
			return toCsv();
		else
			return super.toString();
	}
}
