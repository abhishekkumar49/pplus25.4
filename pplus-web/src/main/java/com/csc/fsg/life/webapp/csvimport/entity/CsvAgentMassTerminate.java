package com.csc.fsg.life.webapp.csvimport.entity;

import static com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType.AGTMASTERM;

import java.io.IOException;
import java.util.Arrays;
import java.util.Collection;
import java.util.ResourceBundle;

import com.csc.fsg.life.biz.bo.BatchInputItem;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.copyobject.CopyObjectException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.copyobject.MassTerminationRecordAgentIdListCopyObject;
import com.csc.fsg.life.pplus.producer.copyobject.MassTerminationRecordCopyObject;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntity;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType;
import com.csc.fsg.life.webapp.csvimport.engine.ManagedBeanFactory;
import com.csc.fsg.life.webapp.csvimport.engine.ValueTracker;

/* Modifications : ENH1406 */

public class CsvAgentMassTerminate extends CsvEntity {
	private static final long serialVersionUID = -4424862738878773035L;
	private transient MassTerminationRecordCopyObject massTermCpyObject = null;
	private static final Collection<String> exemptProperties = Arrays.asList("companyCode", "agentId",
			"terminationDate", "terminationAction", "terminationReason");
	private static final ResourceBundle messages = ResourceBundle
			.getBundle("com.csc.fsg.life.webapp.pplus.producer.MassProducerTerminationCustom");

	/**
	 * Constructor.
	 * 
	 * @param userContext Encapsulation of user-related information in the current
	 *                    session.
	 * 
	 * @param beanFactory An object, which facilitates access to the
	 *                    framework-provided managed bean functionality.
	 * 
	 * @param headers     An array of strings, whose values reflect column headers,
	 *                    as specified in the first line of the input csv file.<br>
	 *                    Length of this array represents number of columns in the
	 *                    imported file.
	 * 
	 * @param inputLine   A text line holding a series of comma-separated values,
	 *                    which will be used to populate fields of this Entity.
	 * 
	 * @param lineNbr     Line number indicating current position in the input csv
	 *                    file.
	 * 
	 * @exception IOException
	 */
	public CsvAgentMassTerminate(PPlusUserContext userContext, ManagedBeanFactory beanFactory, String[] headers,
			String inputLine, int lineNbr) throws IOException {
		super(headers, inputLine);
		logParseActivity(AGTMASTERM, lineNbr);
		setTrxType(ServiceManagerInput.EVENT_MODE_UPDATE);

		if (isComment())
			return;

		try {
			buildBusinessTransaction(userContext, beanFactory, lineNbr);
		} catch (BusinessObjectException e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create an instance of the business object, which will be submitted to the
	 * Service Manager as a representation of the corresponding line in the input
	 * file.
	 * 
	 * @param userContext Encapsulation of user-related information in the current
	 *                    session.
	 * 
	 * @param beanFactory An object, which provides access to the framework-provided
	 *                    managed bean functionality.
	 * 
	 * @param lineNbr     Line number indicating position of <em>inputLine</em> in
	 *                    the input csv file.
	 */
	private void buildBusinessTransaction(PPlusUserContext userContext, ManagedBeanFactory beanFactory, int lineNbr)
			throws BusinessObjectException {
		massTermCpyObject = (MassTerminationRecordCopyObject) beanFactory.getManagedBean("massTerminationRecord");
		massTermCpyObject.init(userContext);
		buildCustomDefaultValues();
		ValueTracker values = new ValueTracker(fieldValues);

		String companyCode = values.getNextValue();
		setPropertyValue(massTermCpyObject, "companyCode", companyCode, lineNbr, values.getLatest1BasedColumn());
		MassTerminationRecordAgentIdListCopyObject AgentIdListCopyObject = (MassTerminationRecordAgentIdListCopyObject) massTermCpyObject
				.createMassTerminationRecordAgentIdList();
		setPropertyValue(AgentIdListCopyObject, "agentId", values.getNextValue(), lineNbr,
				values.getLatest1BasedColumn());
		setPropertyValue(massTermCpyObject, "terminationDate", values.getNextValue(), lineNbr,
				values.getLatest1BasedColumn());
		setPropertyValue(massTermCpyObject, "terminationAction", values.getNextValue(), lineNbr,
				values.getLatest1BasedColumn());
		setPropertyValue(massTermCpyObject, "terminationReason", values.getNextValue(), lineNbr,
				values.getLatest1BasedColumn());
		massTermCpyObject.getMassTerminationRecordAgentIdList().add(AgentIdListCopyObject);
		checkAllRequiredValues(massTermCpyObject);
		validate(massTermCpyObject,AgentIdListCopyObject);
	}

	private void validate(MassTerminationRecordCopyObject massTermCpyObject,MassTerminationRecordAgentIdListCopyObject AgentIdListCopyObject ) {
		if (massTermCpyObject.getCompanyCode().trim().length()== 0)
			indicateFailure("Please Enter CompanyCode");
		if(AgentIdListCopyObject.getAgentId().trim().length()==0)
			indicateFailure("Please Enter AgentId");
		if(massTermCpyObject.getTerminationDate()==null)
			indicateFailure(messages.getString("No_TermDate"));
		if(massTermCpyObject.getTerminationAction().trim().length()==0)
			indicateFailure(messages.getString("No_TermAction"));
		if(massTermCpyObject.getTerminationReason().trim().length()==0)
			indicateFailure(messages.getString("No_TermReason"));

	}

	/**
	 * Indicate whether copy object in this Entity represents root level of the
	 * corresponding copybook. Only copy object from root-level Entities are
	 * directly submitted to Service Manager. Copy objects from other Entities may
	 * be submitted only when referenced as child objects of root-level copy
	 * objects.
	 * 
	 * @return A flag indicating whether the copy object in this Entity is at root
	 *         level of the copybook.
	 */
	@Override
	public boolean isRootCopybook() {
		return true;
	}

	/**
	 * This method, is used to override the edit for value of a required field. Such
	 * override can be useful if a field is marked as required, but only in a
	 * specific context of other values held by the copy object.<br>
	 * In such cases a custom implementation of the method may be provided in a
	 * subclass, and provide finer granularity of the edit.
	 * 
	 * @param propertyName Name of the property representing the potentially
	 *                     required field.
	 * 
	 * @return A flag indicating whether the property indicated by
	 *         <em>propertyName</em> should be exempted from the regular edit. The
	 *         default value is <em>false</em>.
	 * 
	 */
	@Override
	protected boolean isExemptFromBeingRequired(String propertyName) {
		if (exemptProperties.contains(propertyName))
			return true;

		return super.isExemptFromBeingRequired(propertyName);
	}

	/**
	 * @return Type of <code>CsvEntity</code> associated with this object.
	 */
	public CsvEntityType getEntityType() {
		return AGTMASTERM;
	}

	/**
	 * This method is used to obtain the instance of copy object of applicable type,
	 * populated with data extracted from the csv file line corresponding to this
	 * object.
	 * 
	 * @return The initialized and populated value of the copy object.
	 */
	@Override
	public CopyObject getCopyObject() {
		return massTermCpyObject;
	}

	/**
	 * This method is used to obtain the output of the method
	 * <code>getCopyObject()</code> wrapped in a container object, along with
	 * associated data, such as Event Id.
	 * 
	 * @return The container with copy object and associated data.
	 */
	@Override
	public BatchInputItem getImportInputItem() {
		return new BatchInputItem("E0293", getCopyObject(), getTrxType());
	}
	
	/**
	 * A custom implementation for setting default values, if user is not passing any data 
	 * @throws BusinessObjectException 
	 */
	@Override
	protected void buildCustomDefaultValues() throws BusinessObjectException
	{
		massTermCpyObject.setRevertToInd("S");	
	}

	/**
	 * A custom implementation of the <em>toString</em> method, used primarily for
	 * debugging.
	 */
	@Override
	public String toString() {
		if (massTermCpyObject != null)
			return massTermCpyObject.toString();
		else if (fieldValues != null)
			return toCsv();
		else
			return super.toString();
	}
}
