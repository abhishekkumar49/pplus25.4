package com.csc.fsg.life.webapp.csvimport.entity;

import static com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType.APR;

import java.io.IOException;
import java.lang.reflect.Method;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.Date;
import java.util.List;
import java.util.ResourceBundle;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.bo.BatchInputItem;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.copyobject.CopyObjectExternalGroupPointer;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AgtecmModel;
import com.csc.fsg.life.pplus.arch.service.ProducerAddService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalAchievementArea;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalAgentPlan;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalAllocationArea;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalBrokerDealerData;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalClientCentricData;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalPayInformation;
import com.csc.fsg.life.pplus.producer.copyobject.AgentPersonalAllocationAreaCopyObject;
import com.csc.fsg.life.pplus.producer.copyobject.AgentPersonalCopyObject;
import com.csc.fsg.life.pplus.producer.copyobject.AgentPersonalPayInformationCopyObject;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntity;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType;
import com.csc.fsg.life.webapp.csvimport.engine.CsvParentEntity;
import com.csc.fsg.life.webapp.csvimport.engine.ManagedBeanFactory;
import com.csc.fsg.life.webapp.csvimport.engine.ValueTracker;
import com.csc.fsg.life.webapp.csvimport.entitykey.CsvAgentPersonalKey;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications: PPLUS-226, ENH1243, PPLUS-1108, PPLUS-2112, PPLUS-2797,  PPLUS-3264, ENH1275, PPLUS-4067, PPLUS-4077, PPLUSDEV-384, PPLUSDEV-2623, ENH1148 , ENH1319,
 * 				  ENH1312, PPLUSDEV-18875, PPLUSDEV-16873 */

public class CsvAgentPersonal
	extends CsvParentEntity
{
	private static final long serialVersionUID = 1748362490342788458L;

	private transient AgentPersonalCopyObject personal = null;
	private static final ResourceBundle messages = ResourceBundle.getBundle("com.csc.fsg.life.webapp.pplus.producer.ProducerAddCustom");
	private static final ResourceBundle messages1 = ResourceBundle.getBundle("com.csc.fsg.life.webapp.pplus.producer.ProducerInqChgDelCustom");
	private static final ResourceBundle sqlErrorUtil = ResourceBundle.getBundle("com.csc.fsg.life.webapp.pplus.common.SQLErrorMessages");
	boolean isEftPayment;
	boolean isEftInd;
	boolean isAccountEntered;
	boolean isRoutingEntered;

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
	public CsvAgentPersonal(PPlusUserContext userContext, ManagedBeanFactory beanFactory, String[] headers, String inputLine, int lineNbr)
		throws IOException
	{
		super(headers, inputLine);
		logParseActivity(APR, lineNbr);

		if (isComment())
			return;

		try
		{
			buildBusinessTransaction(userContext, beanFactory, lineNbr);
		}
		catch (BusinessException e)
		{
			e.printStackTrace();
		} catch (ParseException e) {
			// TODO Auto-generated catch block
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
	 * @throws ParseException 
	 */
	protected void buildBusinessTransaction(PPlusUserContext userContext, ManagedBeanFactory beanFactory, int lineNbr)
		throws BusinessException, ParseException
	{
		personal = (AgentPersonalCopyObject) beanFactory.getManagedBean("agentPersonal");
		personal.init(userContext);
		personal.setLastChangeOperator(userContext.getUserId8());
		personal.setLastChangeDate(new Date());
		buildCustomDefaultValues();

		ValueTracker values = new ValueTracker(fieldValues);

		setPropertyValue(personal, "companyCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "agentId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "agentStatus", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "taxNumber", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "taxSuffix", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "effectiveDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());

		String sexCode = values.getNextValue();

		setPropertyValue(personal, "sexCode", sexCode, lineNbr, values.getLatest1BasedColumn());
		
		String payNameCode = values.getNextValue();
		
		setPropertyValue(personal, "mprPayNameCode", payNameCode, lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "agentType", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "nationalProdNo", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "overCtrNumber", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "crdNumber", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "namePrefix", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "firstName", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "middleName", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "lastName", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "nameSuffix", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		
		String corporateName = values.getNextValue();
		
		setPropertyValue(personal, "corporateName", corporateName, lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "agencyNumber", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "regionCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "birthDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "addressLine1", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "addressLine2", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "addressLine3", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "addressLine4", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "cityCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "stateCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "zipPrefix", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "zipSuffix", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "countryCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());

		AgentPersonalPayInformationCopyObject payInfo = (AgentPersonalPayInformationCopyObject) personal.createAgentPersonalPayInformation();
		personal.getAgentPersonalPayInformation().add(payInfo);
		setPropertyValue(payInfo, "frequencyCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(payInfo, "paymentMethod", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(payInfo, "statementMethod", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		
		AgentPersonalAllocationAreaCopyObject defaultPayInformation = (AgentPersonalAllocationAreaCopyObject) personal.createAgentPersonalAllocationArea();
		if (payInfo.getPaymentMethod() != null && payInfo.getPaymentMethod().equalsIgnoreCase("E")) {
			personal.getAgentPersonalAllocationArea().add(defaultPayInformation);
			defaultPayInformation.setEftPriorityNumber(10L);
			defaultPayInformation.setAllocationType("D");
			defaultPayInformation.setAllocationAmount(0.00);
		}
		setPropertyValue(defaultPayInformation, "transRouteNum", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(defaultPayInformation, "accountNum", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "maximumAdvanceBalance", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "advanceInterestRateCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "netCommissionInd", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "netCommEligibilityDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "protectedCommissionLimit", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "minCheckOverride", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "holdCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "employeeInd", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "eoPolicyNumber", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "eoEffectiveDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "eoEndDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "userArea1", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "userArea2", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		
		setPropertyValue(personal, "inactiveBeginDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "inactiveEndDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "inactiveReasonCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		
		String terminationDate = values.getNextValue();
		if(terminationDate != null && !terminationDate.trim().equalsIgnoreCase("") && personal.getAgentStatus().equalsIgnoreCase("T"))
			setPropertyValue(personal, "terminationDate", terminationDate, lineNbr, values.getLatest1BasedColumn());
		
		setPropertyValue(personal, "terminationReasonCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(defaultPayInformation, "eftAccountType", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "mprNickName", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "mprSpouseName", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "mprPodEligibility", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "podExclusion", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(defaultPayInformation, "eftStatus", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		
		setPropertyValue(personal, "debtMgmtGroupNum", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "debtMgmtGroupInd", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		

		if (sexCode.equalsIgnoreCase("E")) {
			personal.setPayNameCode("C");
			personal.setCorporateName(corporateName);
			personal.setNameSuffix("");
			personal.setNamePrefix("");
		//	personal.setLastName("");
			personal.setFirstName("");
			personal.setMiddleName("");
		}else {
			personal.setPayNameCode("I");
			//personal.setCorporateName("");
			}
		personal.setPayAddrCode("1");
		
		if (personal.getMinCheckOverride() > 0)
			personal.setMinCheckOverrideInd("Y");
		else
			personal.setMinCheckOverrideInd("N");

		checkAllRequiredValues(payInfo);
		checkAllRequiredValues(personal);
		validateCorpnameAndLastName();
		validate();
		validateEFT(defaultPayInformation, payInfo);
		tradingParterValidation(personal, payInfo);
		buildBusinessKey();
	}
	
	private void validateCorpnameAndLastName() {
		
		if(personal.getPayNameCode() != null && 
				personal.getPayNameCode().equalsIgnoreCase("C") &&
				(personal.getLastName() == null || personal.getLastName().isEmpty()) &&
				(personal.getCorporateName() == null || personal.getCorporateName().isEmpty())
				) {
			indicateFailure(messages.getString("corp_name_missing"));
		}else if(personal.getPayNameCode() != null && 
				personal.getPayNameCode().equalsIgnoreCase("C") &&
				(personal.getLastName() != null || !personal.getLastName().isEmpty()) &&
				(personal.getCorporateName() == null || personal.getCorporateName().isEmpty())
				) {
			indicateFailure(messages.getString("corp_name_missing"));
		}else if( (personal.getPayNameCode().equalsIgnoreCase("C") || personal.getPayNameCode().equalsIgnoreCase("I") )
			&& ((personal.getLastName() != null && !personal.getLastName().isEmpty()) && 
			(personal.getCorporateName() != null && !personal.getCorporateName().isEmpty()) )
				){
						
			indicateFailure(messages.getString("pay_name_code_mismatch"));
					}
	}

	protected void validateEFT(AgentPersonalAllocationAreaCopyObject defaultPayInformation,
			AgentPersonalPayInformationCopyObject payInfo) {
		if (payInfo != null && defaultPayInformation != null && defaultPayInformation.getEftAccountType() != null) {
			if (!payInfo.getPaymentMethod().equalsIgnoreCase("E") && !(defaultPayInformation.getEftStatus() == null
					|| defaultPayInformation.getEftStatus().trim().length() == 0)) {
				indicateFailure(messages.getString("payment_method_check_eft_status_should_be_blank"));
			}
		}
	}

	protected void tradingParterValidation(AgentPersonalCopyObject personal,
			AgentPersonalPayInformationCopyObject payInfo) {
		if (payInfo.getPaymentMethod().equalsIgnoreCase("D")) {
			AgtecmModel agtecmModel = (AgtecmModel) getBean("agtecmModel");
			buildAgtecmInput(agtecmModel);
			try {
				List<AgtecmModel> modelList = ((ProducerAddService) getService("producerAddService"))
						.checkAgtecm(getUserContext(), agtecmModel);
				if (modelList.size() == 0) {
					indicateFailure(messages.getString("valid_trading_part"));
				} else {
					if (!modelList.get(0).getStartDate().before(new Date()))
						indicateFailure(messages.getString("valid_trading_part_date"));
					
					if (!modelList.get(0).getEndDate().after(new Date()))
						indicateFailure(messages.getString("valid_trading_part_date"));
				}
			} catch (DataAccessException e) {
				if (e.getCause() instanceof SQLException) {
					String sqlState = ((SQLException) e.getCause()).getSQLState();
					FacesUtils.addErrorMessage(sqlErrorUtil.getString(sqlState));
					e.printStackTrace();
				} else {
					e.printStackTrace();
				}
			} catch (BusinessException e) {
				e.printStackTrace();
			}
		}
	}

	protected void buildAgtecmInput(AgtecmModel agtecmModel) {
		agtecmModel.setAgentId(DAOUtils.getJustifiedString(personal.getAgentId().trim(), 10));
		agtecmModel.setCompanyCode(personal.getCompanyCode());
		agtecmModel.setClearingHouseName("NSCC");
		agtecmModel.setCurrentdate(new Date());
	}
	
	protected void validate() {
		
		isEftPayment = false;
		for (int i = 0; i < personal.getAgentPersonalPayInformation().size(); i++) {
			AgentPersonalPayInformation payInfo = personal.getAgentPersonalPayInformation().get(i);
			if (payInfo.getPaymentMethod() != null)
				if (payInfo.getPaymentMethod().equalsIgnoreCase("E")) {
					isEftPayment = true;
					break;
				}
		}

		if (isEftPayment) {
			AgentPersonalAllocationArea agentPersonalAllocationArea = personal.getAgentPersonalAllocationArea().get(0);
			isEftInd = false;
			isAccountEntered = false;
			isRoutingEntered = false;
			
			if (agentPersonalAllocationArea.getEftAccountType() != null && agentPersonalAllocationArea.getEftAccountType().trim().length() > 0)
				isEftInd = true;
			
			if (agentPersonalAllocationArea.getAccountNum() != null && agentPersonalAllocationArea.getAccountNum().trim().length() > 0)
				isAccountEntered = true;
			
			if (agentPersonalAllocationArea.getTransRouteNum() != null && agentPersonalAllocationArea.getTransRouteNum().trim().length() > 0) {
				if (agentPersonalAllocationArea.getTransRouteNum().length() != 9)
					indicateFailure(messages.getString("invalid_routing_numbers"));
				else if (!agentPersonalAllocationArea.getTransRouteNum().matches("[0-9]+"))
					indicateFailure(messages.getString("invalid_routing_num"));
				else
					isRoutingEntered = true;
			}
			
			if (!(isEftInd))
				indicateFailure(messages.getString("no_eftInd"));
			if (!(isAccountEntered && isRoutingEntered)) {
				indicateFailure(messages.getString("C112"));
			}
			
			if (agentPersonalAllocationArea.getEftStatus() == null || agentPersonalAllocationArea.getEftStatus().trim().length() == 0)
				indicateMissingRequiredValue("eftStatus");
			
		}
		
		if (personal.getMprPodEligibility() == null || personal.getMprPodEligibility().trim().length() == 0
				|| !(personal.getMprPodEligibility().equals("Y") || personal.getMprPodEligibility().equals("N"))) {
			indicateFailure(messages.getString("invalid_pod_eligibility"));
		}
		
		if(personal.getDebtMgmtGroupInd() != null)
			checkAllowableValue("ExcludeDebtMgmtGroup", "Exclude from Debt Management Group ", personal.getDebtMgmtGroupInd());

		else if (!personal.getDebtMgmtGroupNum().toString().matches("[0-9]+"))
			indicateFailure(messages.getString("invalid_debt_num"));
		
		if(personal.getNetCommissionInd()== null || personal.getNetCommissionInd().trim().length() == 0)
		{
			checkAllowableValue("NetCommissionInd", "netCommissionInd", personal.getNetCommissionInd());
		}
		
		if (personal.getInactiveEndDate() != null
				&& personal.getInactiveEndDate().before(personal.getInactiveBeginDate())) {
			indicateFailure(messages1.getString("end_dte_lt_beg_dte"));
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
		personal.setTemplateInd("N");
	}

	/**
	 * Build parent entity key corresponding to this entity.
	 */
	protected void buildBusinessKey()
	{
		CsvAgentPersonalKey key = new CsvAgentPersonalKey(personal.getCompanyCode(), personal.getAgentId());
		parentEntityKey = key;
	}

	/**
	 * Add the entity <em>child</em> to list of child entities of type
	 * <em>type</em> of this Parent Entity.
	 * 
	 * @param type
	 *        Type of <code>child</code>, i.e. the entity to be associated with
	 *        this instance of CsvEntity as a child.
	 * 
	 * @param child
	 *        The entity to be associated with this instance of CsvEntity as a
	 *        child.
	 * 
	 * @return An instance of the pointer object, which can be used to identify
	 *         both type, and occurrence number of the external copy object
	 *         representing the new child entity.
	 * 
	 * @exception BusinessObjectException
	 */
	@Override
	public CopyObjectExternalGroupPointer addChildEntity(CsvEntityType type, CsvEntity child)
		throws BusinessObjectException
	{
		try
		{
			switch (type)
			{
				case COMOPT:
				{
					List<AgentPersonalAgentPlan> agentPlanList = personal.getAgentPersonalAgentPlan();
					agentPlanList.add((AgentPersonalAgentPlan) child.getCopyObject());

					Method childAccessorMethod = personal.getClass().getMethod("getAgentPersonalAgentPlan", (Class<?>[]) null);
					return new CopyObjectExternalGroupPointer(childAccessorMethod, agentPlanList.size() - 1);
				}

				case COMNUM:
				{
					List<AgentPersonalClientCentricData> clientCentricDataList = personal.getAgentPersonalClientCentricData();
					clientCentricDataList.add((AgentPersonalClientCentricData) child.getCopyObject());

					Method childAccessorMethod = personal.getClass().getMethod("getAgentPersonalClientCentricData", (Class<?>[]) null);
					return new CopyObjectExternalGroupPointer(childAccessorMethod, clientCentricDataList.size() - 1);
				}

				case TPID:
				{
					List<AgentPersonalBrokerDealerData> brokerDealerList = personal.getAgentPersonalBrokerDealerData();
					brokerDealerList.add((AgentPersonalBrokerDealerData) child.getCopyObject());

					Method childAccessorMethod = personal.getClass().getMethod("getAgentPersonalBrokerDealerData", (Class<?>[]) null);
					return new CopyObjectExternalGroupPointer(childAccessorMethod, brokerDealerList.size() - 1);
				}

				case ACH:
				{
					List<AgentPersonalAchievementArea> achievementList = personal.getAgentPersonalAchievementArea();
					achievementList.add((AgentPersonalAchievementArea) child.getCopyObject());

					Method childAccessorMethod = personal.getClass().getMethod("getAgentPersonalAchievementArea", (Class<?>[]) null);
					return new CopyObjectExternalGroupPointer(childAccessorMethod, achievementList.size() - 1);
				}

				default:
				{
					return null;
				}
			}
		}
		catch (NoSuchMethodException e)
		{
			throw new BusinessObjectException(e);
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
		return APR;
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
		return personal;
	}

	/**
	 * This method is used to obtain the instance of class of the copy object,
	 * which is populated with data extracted from the csv file line
	 * corresponding to this object.
	 * 
	 * @return Class of the copy object.
	 */
	@Override
	public Class<? extends CopyObject> getCopyObjectClass()
	{
		return AgentPersonalCopyObject.class;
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
		return new BatchInputItem("E0301", getCopyObject(), getTrxType());
	}

	/**
	 * A custom implementation of the <em>toString</em> method, used primarily
	 * for debugging.
	 */
	@Override
	public String toString()
	{
		if (personal != null)
			return personal.toString();
		else if (fieldValues != null)
			return toCsv();
		else
			return super.toString();
	}
}
