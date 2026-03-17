package com.csc.fsg.life.webapp.csvimport.entity;

import static com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType.GOAL;

import java.io.IOException;
import java.text.ParseException;
import java.util.ResourceBundle;

import com.csc.fsg.life.biz.bo.BatchInputItem;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.copyobject.CopyObjectException;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.pplus.arch.service.ProducerGoalsService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.copyobject.ProducerGoalRecordCopyObject;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntity;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType;
import com.csc.fsg.life.webapp.csvimport.engine.ManagedBeanFactory;
import com.csc.fsg.life.webapp.csvimport.engine.ValueTracker;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications: ENH1312, PPLUS-63 */

public class CsvAgentGoal
	extends CsvEntity
{
	private static final long serialVersionUID = -465706840318954L;

	private transient ProducerGoalRecordCopyObject goal = null;
	private static final ResourceBundle messages = ResourceBundle.getBundle("com.csc.fsg.life.webapp.pplus.producer.ProducerAchievementsCustom");
	
	/**
	 * Gets the ProducerGoalsService business service.
	 * @return The service.
	 */
	public ProducerGoalsService getProducerGoalsService() {
		return (ProducerGoalsService)getService("producerGoalsService");
	}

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
	public CsvAgentGoal(PPlusUserContext userContext, ManagedBeanFactory beanFactory, String[] headers, String inputLine, int lineNbr)
		throws IOException
	{
		super(headers, inputLine);
		logParseActivity(GOAL, lineNbr);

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
		goal = (ProducerGoalRecordCopyObject) beanFactory.getManagedBean("producerGoalRecord");
		goal.init(userContext);
		buildCustomDefaultValues();

		ValueTracker values = new ValueTracker(fieldValues);
		try {
			if (goal.getStatusDate() == null)
				goal.setStatusDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
			if (goal.getAchievementDate() == null)
				goal.setAchievementDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));

			setPropertyValue(goal, "companyCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
			setPropertyValue(goal, "mstrAgentId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
			setPropertyValue(goal, "agentId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
			setPropertyValue(goal, "agentProfile", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
			setPropertyValue(goal, "agencyId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
			setPropertyValue(goal, "goalLevel", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
			setPropertyValue(goal, "goalType", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
			setPropertyValue(goal, "targetDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
			setNonKeyFields(values, lineNbr);
			
			boolean status = validateGoalRecord(goal);
			if (status)
				checkAllRequiredValues(goal);
			
		} catch (ParseException e) {
			FacesUtils.addErrorMessage(e.getMessage());
			e.printStackTrace();
		}
	}
	
	private boolean validateGoalRecord(ProducerGoalRecordCopyObject goalRec) {
		boolean status = true;
		if (goalRec.getGoalLevel().equals("01")) {
			if (!goalRec.getAgentId().trim().equals("")) {
				indicateFailure(messages.getString("agent_id_not_allowed_for_level01"));
				status = false;
			}
			if (!goalRec.getAgentProfile().trim().equals("")) {
				indicateFailure(messages.getString("agent_profile_not_allowed_for_level01"));
				status = false;
			}
			if (!goalRec.getAgencyId().trim().equals("")) {
				indicateFailure(messages.getString("agency_id_not_allowed_for_level01"));
				status = false;
			}
		} else if (goalRec.getGoalLevel().equals("02")) {
			if (!goalRec.getMstrAgentId().trim().equals("")) {
				indicateFailure(messages.getString("master_agent_id_is_not_allowed_for_level02"));
				status = false;
			}
			if (!goalRec.getAgentProfile().trim().equals("")) {
				indicateFailure(messages.getString("agent_profile_not_allowed_for_level02"));
				status = false;
			}
			if (!goalRec.getAgencyId().trim().equals("")) {
				indicateFailure(messages.getString("agency_id_not_allowed_for_level02"));
				status = false;
			}
		} else if (goalRec.getGoalLevel().equals("03")) {
			if (!goalRec.getMstrAgentId().trim().equals("")) {
				indicateFailure(messages.getString("master_agent_id_is_not_allowed_for_level03"));
				status = false;
			}
			if (!goalRec.getAgencyId().trim().equals("")) {
				indicateFailure(messages.getString("agency_id_not_allowed_for_level03"));
				status = false;
			}
		} else if (goalRec.getGoalLevel().equals("04")) {
			if (!goalRec.getMstrAgentId().trim().equals("")) {
				indicateFailure(messages.getString("master_agent_id_is_not_allowed_for_level04"));
				status = false;
			}
			if (!goalRec.getAgentProfile().trim().equals("")) {
				indicateFailure(messages.getString("agent_profile_not_allowed_for_level04"));
				status = false;
			}
			if (!goalRec.getAgentId().trim().equals("")) {
				indicateFailure(messages.getString("agent_id_not_allowed_for_level04"));
				status = false;
			}
		}
		return status;
	}

	private void setNonKeyFields(ValueTracker values, int lineNbr) {
		try {
			String beginDate = null;
			String goalAmount = null;
			beginDate = values.getNextValue();
			if (beginDate.equals("*")) {
				goal.setAmiGoalBeginDateInd("N");
				beginDate = "99991231";
				setPropertyValue(goal, "beginDate", beginDate, lineNbr, values.getLatest1BasedColumn());
			} else {
				goal.setAmiGoalBeginDateInd("Y");
				setPropertyValue(goal, "beginDate", beginDate, lineNbr, values.getLatest1BasedColumn());
			}

			goalAmount = values.getNextValue();
			if (goalAmount.equals("*")) {
				goal.setAmiGoalAmountInd("N");
				goal.setGoalAmount(999999999.99);
			} else {
				goal.setAmiGoalAmountInd("Y");
				setPropertyValue(goal, "goalAmount", goalAmount, lineNbr, values.getLatest1BasedColumn());
			}
		} catch (CopyObjectException e) {
			e.printStackTrace();
		}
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
		return GOAL;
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
		return goal;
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
		return new BatchInputItem("E0305", getCopyObject(), getTrxType());
	}

	/**
	 * A custom implementation of the <em>toString</em> method, used primarily
	 * for debugging.
	 */
	@Override
	public String toString()
	{
		if (goal != null)
			return goal.toString();
		else if (fieldValues != null)
			return toCsv();
		else
			return super.toString();
	}
}
