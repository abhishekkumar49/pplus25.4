package com.csc.fsg.life.webapp.csvimport.entity;

/* Modifications: PPLUS-2794, PPLUS-2793, ENH1312 */

import static com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType.COMOPT;

import java.io.IOException;
import java.text.ParseException;
import java.util.Date;

import com.csc.fsg.life.biz.bo.BatchInputItem;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.copyobject.CopyObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.service.ProducerTemplateAddInitService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalAgentPlan;
import com.csc.fsg.life.pplus.producer.copyobject.AMICommissionOptionCopyObject;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntity;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType;
import com.csc.fsg.life.webapp.csvimport.engine.ManagedBeanFactory;
import com.csc.fsg.life.webapp.csvimport.engine.ValueTracker;

public class CsvAgentCommissionOptions
	extends CsvEntity
{
	private static final long serialVersionUID = 7349404823712485913L;

	private transient AMICommissionOptionCopyObject commissionOptions = null;
	
	private AgentPersonal agentPersonal = null;
	
	private  boolean isExisting = false;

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
	public CsvAgentCommissionOptions(PPlusUserContext userContext, ManagedBeanFactory beanFactory, String[] headers, String inputLine, int lineNbr)
		throws IOException
	{
		super(headers, inputLine);
		logParseActivity(COMOPT, lineNbr);

		if (isComment())
			return;

		try
		{
			buildBusinessTransaction(userContext, beanFactory, lineNbr);
		}
		catch (BusinessException e)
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
	 *        An object, which facilitates access to the framework-provided
	 *        managed bean functionality.
	 * 
	 * @param lineNbr
	 *        Line number indicating position of <em>inputLine</em> in the input
	 *        csv file.
	 */
	private void buildBusinessTransaction(PPlusUserContext userContext, ManagedBeanFactory beanFactory, int lineNbr)
			throws BusinessException {
		commissionOptions = (AMICommissionOptionCopyObject) beanFactory.getManagedBean("amiCommissionOption");
		commissionOptions.setLastChangeOperator(userContext.getUserId8());
		commissionOptions.setLastChangeDate(new Date());
		buildCustomDefaultValues();

		ValueTracker values = new ValueTracker(fieldValues);

		setPropertyValue(commissionOptions, "companyCode", values.getNextValue(), lineNbr,values.getLatest1BasedColumn());
		setPropertyValue(commissionOptions, "agentId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionOptions, "planCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		try {
			getAgentPersonalInfo(commissionOptions.getCompanyCode(), commissionOptions.getAgentId());
		} catch (ServiceManagerException e) {
			e.printStackTrace();
		} catch (BusinessException e) {
			indicateFailure(e.getMessage());
			return;
		}
		
		try {
			for (int i = 0; i < agentPersonal.getAgentPersonalAgentPlan().size(); i++) {
				AgentPersonalAgentPlan record = agentPersonal.getAgentPersonalAgentPlan().get(i);
				if (record.getPlanCode().equalsIgnoreCase(commissionOptions.getPlanCode())) {
					setNonKeyFields(values, lineNbr);
				}
			}
		} catch (ParseException pe) {
			pe.printStackTrace();
		}

		if (!isExisting) {
			setPropertyValue(commissionOptions, "commOptionInd1", values.getNextValue(), lineNbr,
					values.getLatest1BasedColumn());
			setPropertyValue(commissionOptions, "commOptionInd2", values.getNextValue(), lineNbr,
					values.getLatest1BasedColumn());
			setPropertyValue(commissionOptions, "commOptionInd3", values.getNextValue(), lineNbr,
					values.getLatest1BasedColumn());
			setPropertyValue(commissionOptions, "commOptionInd4", values.getNextValue(), lineNbr,
					values.getLatest1BasedColumn());
			setPropertyValue(commissionOptions, "commOptionInd5", values.getNextValue(), lineNbr,
					values.getLatest1BasedColumn());
			setPropertyValue(commissionOptions, "commOptionInd6", values.getNextValue(), lineNbr,
					values.getLatest1BasedColumn());
		}

		checkAllRequiredValues(commissionOptions);
		validate();
	}

	private void validate() {
		if(!commissionOptions.getCompanyCode().isEmpty())
			checkAllowableValue("CompanyCode", "companyCode", commissionOptions.getCompanyCode());
		
		if (!commissionOptions.getPlanCode().isEmpty())
			checkAllowableValue("PlanCode", "productCode", commissionOptions.getPlanCode());
	}

	public AgentPersonal getAgentPersonalInfo(String companyCode, String agentId)
			throws ServiceManagerException, BusinessException {

		InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
		inquiryRequest.init(getUserContext());

		if (companyCode != null && agentId != null) {
			inquiryRequest.setCompanyCode(companyCode);
			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(agentId.trim(), 10));
			agentPersonal = (AgentPersonal) ((ProducerTemplateAddInitService) getService(
					"producerTemplateAddInitService")).inquireAgent(buildServiceParam(), inquiryRequest);
		} else {
			agentPersonal = (AgentPersonal) getBean("agentPersonal");
			agentPersonal.init(getUserContext());
		}
		// Set the producer information in the user context.
		((PPlusUserContext) getUserContext()).setCurrentAgentPersonal(agentPersonal);
		
		return agentPersonal;
	}
	
	@SuppressWarnings("unused")
	private void setNonKeyFields(ValueTracker values, int lineNbr) throws CopyObjectException, ParseException {
		isExisting = true;
		String commOption1 = null;
		String commOption2 = null;
		String commOption3 = null;
		String commOption4 = null;
		String commOption5 = null;
		String commOption6 = null;

		commOption1 = values.getNextValue();
		if (agentPersonal != null && commOption1.equals("*")) {
			commissionOptions.setAmiCommOptionInd1("N");
			commissionOptions
					.setCommOptionInd1(agentPersonal.getAgentPersonalAgentPlan().get(0).getCommissionOptInd1());
		} else {
			commissionOptions.setAmiCommOptionInd1("Y");
			setPropertyValue(commissionOptions, "commOptionInd1", commOption1, lineNbr, values.getLatest1BasedColumn());
		}

		commOption2 = values.getNextValue();
		if (agentPersonal != null && commOption2.equals("*")) {
			commissionOptions.setAmiCommOptionInd2("N");
			commissionOptions
					.setCommOptionInd2(agentPersonal.getAgentPersonalAgentPlan().get(0).getCommissionOptInd2());
		} else {
			commissionOptions.setAmiCommOptionInd2("Y");
			setPropertyValue(commissionOptions, "commOptionInd2", commOption2, lineNbr, values.getLatest1BasedColumn());
		}

		commOption3 = values.getNextValue();
		if (agentPersonal != null && commOption3.equals("*")) {
			commissionOptions.setAmiCommOptionInd3("N");
			commissionOptions
					.setCommOptionInd3(agentPersonal.getAgentPersonalAgentPlan().get(0).getCommissionOptInd3());
		} else {
			commissionOptions.setAmiCommOptionInd3("Y");
			setPropertyValue(commissionOptions, "commOptionInd3", commOption3, lineNbr, values.getLatest1BasedColumn());
		}

		commOption4 = values.getNextValue();
		if (agentPersonal != null && commOption4.equals("*")) {
			commissionOptions.setAmiCommOptionInd4("N");
			commissionOptions
					.setCommOptionInd4(agentPersonal.getAgentPersonalAgentPlan().get(0).getCommissionOptInd4());
		} else {
			commissionOptions.setAmiCommOptionInd4("Y");
			setPropertyValue(commissionOptions, "commOptionInd4", commOption4, lineNbr, values.getLatest1BasedColumn());
		}

		commOption5 = values.getNextValue();
		if (agentPersonal != null && commOption5.equals("*")) {
			commissionOptions.setAmiCommOptionInd5("N");
			commissionOptions
					.setCommOptionInd5(agentPersonal.getAgentPersonalAgentPlan().get(0).getCommissionOptInd5());
		} else {
			commissionOptions.setAmiCommOptionInd5("Y");
			setPropertyValue(commissionOptions, "commOptionInd5", commOption5, lineNbr, values.getLatest1BasedColumn());
		}

		commOption6 = values.getNextValue();
		if (agentPersonal != null && commOption6.equals("*")) {
			commissionOptions.setAmiCommOptionInd6("N");
			commissionOptions
					.setCommOptionInd6(agentPersonal.getAgentPersonalAgentPlan().get(0).getCommissionOptInd6());
		} else {
			commissionOptions.setAmiCommOptionInd6("Y");
			setPropertyValue(commissionOptions, "commOptionInd6", commOption6, lineNbr, values.getLatest1BasedColumn());
		}
	}
	
	/**
	 * @return Type of <code>CsvEntity</code> associated with this object.
	 */
	@Override
	public CsvEntityType getEntityType()
	{
		return COMOPT;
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
		return commissionOptions;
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
	 * This method is used to obtain the output of the method
	 * <code>getCopyObject()</code> wrapped in a container object, along with
	 * associated data, such as Event Id.
	 * 
	 * @return The container with copy object and associated data.
	 */
	@Override
	public BatchInputItem getImportInputItem()
	{
		return new BatchInputItem("E0311", getCopyObject(), getTrxType());
	}
	
	/**
	 * A custom implementation of the <em>toString</em> method, used primarily
	 * for debugging.
	 */
	@Override
	public String toString()
	{
		if (commissionOptions != null)
			return commissionOptions.toString();
		else if (fieldValues != null)
			return toCsv();
		else
			return super.toString();
	}
}
