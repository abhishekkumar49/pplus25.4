package com.csc.fsg.life.webapp.csvimport.entity;

import static com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType.ACR;

import java.io.IOException;
import java.lang.reflect.Method;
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
import com.csc.fsg.life.pplus.arch.bo.AprpfModel;
import com.csc.fsg.life.pplus.arch.bo.TobtoModel;
import com.csc.fsg.life.pplus.arch.service.AgreementInquiryMaintenanceService;
import com.csc.fsg.life.pplus.arch.service.ProducerPayInformationService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.AgentCommissionPlanTableOverrideData;
import com.csc.fsg.life.pplus.policy.copyobject.AgentCommissionAgentCommissionDataCopyObject;
import com.csc.fsg.life.pplus.policy.copyobject.AgentCommissionCopyObject;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntity;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType;
import com.csc.fsg.life.webapp.csvimport.engine.CsvParentEntity;
import com.csc.fsg.life.webapp.csvimport.engine.ManagedBeanFactory;
import com.csc.fsg.life.webapp.csvimport.engine.ValueTracker;
import com.csc.fsg.life.webapp.csvimport.entitykey.CsvAgentCommissionKey;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications: ENH1259, ENH1312, ENH1331, ENH1322 */

public class CsvAgentCommission
	extends CsvParentEntity
{
	private static final long serialVersionUID = 8454536320453465475L;

	private transient AgentCommissionCopyObject commission = null;
	
	private static final ResourceBundle messages = ResourceBundle.getBundle("com.csc.fsg.life.webapp.pplus.producer.AgreementInquiryMaintenanceCustom");

	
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
	public CsvAgentCommission(PPlusUserContext userContext, ManagedBeanFactory beanFactory, String[] headers, String inputLine, int lineNbr)
		throws IOException
	{
		super(headers, inputLine);
		logParseActivity(ACR, lineNbr);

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
	protected void buildBusinessTransaction(PPlusUserContext userContext, ManagedBeanFactory beanFactory, int lineNbr)
		throws BusinessObjectException
	{
		commission = (AgentCommissionCopyObject) beanFactory.getManagedBean("agentCommission");
		commission.init(userContext);
		commission.setLastChangeOperator(userContext.getUserId8());
		commission.setLastChangeDate(new Date());
		buildCustomDefaultValues();

		ValueTracker values = new ValueTracker(fieldValues);

		setPropertyValue(commission, "companyCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commission, "agentId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commission, "agentProfile", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());

		AgentCommissionAgentCommissionDataCopyObject commissionData = (AgentCommissionAgentCommissionDataCopyObject) commission.getAgentCommissionAgentCommissionData();
		commissionData.setCompanyCode(commission.getCompanyCode());
		commissionData.setAgentId(commission.getAgentId());
		commissionData.setAgentProfile(commission.getAgentProfile());

		setPropertyValue(commissionData, "effectiveDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "hierarchyLevel", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "contractTypeCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "advancePlanCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "distTableId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());

		setPropertyValue(commission, "superiorAgentId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commission, "superiorAgentProfile", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());

		setPropertyValue(commissionData, "referralFeeInd", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "expenseAllowanceInd", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "serviceFeeInd", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "netCommissionInd", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "netCommEligibilityDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "translNumber", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "regionNumber", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "waccIndicator", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "serviceDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "dartEffectiveDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "dartTerminDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "userArea1", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "userArea2", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "houseAccount", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "ficaInd", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "positionTypeInd", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "brokerDealerNum", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "bdBranchNum", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "otherBdCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "osjInd", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "skipCalculationsInd", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commission, "replaceInd", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		
		String terminationDate = values.getNextValue();
		if(terminationDate != null && !terminationDate.trim().equalsIgnoreCase(""))
			setPropertyValue(commissionData, "terminationDate", terminationDate, lineNbr, values.getLatest1BasedColumn());
		
		setPropertyValue(commissionData, "terminationReason", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "agentTermStatus", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commission, "newTerminationDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "reversionCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "revertLevel", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "revertAgentId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "revertAgentPro", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "roleType", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commission, "payAtAcrLevel", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		if (!commission.getPayAtAcrLevel().isEmpty()) {
			if (commission.getPayAtAcrLevel().equalsIgnoreCase("Y")) {
				commission.setPayAtAcrLevelInd("Y");
			} else {
				commission.setPayAtAcrLevelInd("N");
			}
		} else {
			commission.setPayAtAcrLevelInd("N");
		}
		setPropertyValue(commission, "paymentMethod", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		if (!commission.getPaymentMethod().isEmpty()) {
			commission.setPaymentMethodInd("Y");
		} else
			commission.setPaymentMethodInd("N");
		
		checkAllRequiredValues(commissionData);
		checkAllRequiredValues(commission);
		validate(commissionData);
		setBillingPermission();
		buildBusinessKey();
	}

	protected void validate(AgentCommissionAgentCommissionDataCopyObject commissionData) {
		if (commissionData.getNetCommissionInd().equalsIgnoreCase("Y")) {
			if (commissionData.getNetCommEligibilityDate() == null) {
				indicateFailure(messages.getString("C479"));
			}
		}

		if (commissionData.getDartEffectiveDate() == null) {
			if (commissionData.getDartTerminDate() != null) {
				indicateFailure(messages.getString("acc_term_dte_entered"));
			}
		}

		if (commissionData.getNetCommissionInd().equalsIgnoreCase("Y")) {
			if (commissionData.getNetCommEligibilityDate() != null && commissionData.getEffectiveDate() != null) {
				if (commissionData.getNetCommEligibilityDate().before(commissionData.getEffectiveDate())) {
					indicateFailure(messages.getString("net_comm_dte_lt_eff_dte"));
				}
			}
		}
		
		if (!commission.getPayAtAcrLevel().isEmpty())
			checkAllowableValue("PaymentAtACRLevel?IND", "payAtAcrLevel", commission.getPayAtAcrLevel());

		if (!commission.getPaymentMethod().isEmpty())
			checkAllowableValue("ACRPaymentMethod", "paymentMethod", commission.getPaymentMethod());

		if (commission.getPayAtAcrLevel().equalsIgnoreCase("N") || commission.getPayAtAcrLevel().isEmpty()) {
			if (!commission.getPaymentMethod().isEmpty()) {
				indicateFailure(messages.getString("pay_method_to_be_blank"));
			}
		} else if (commission.getPayAtAcrLevel().equalsIgnoreCase("Y")) {
			if (commission.getPaymentMethod().isEmpty()) {
				indicateFailure(messages.getString("pay_method_cant_be_blank"));
			}
		}
		
		if (commission.getPayAtAcrLevel().equalsIgnoreCase("Y") && commission.getPaymentMethod().trim().equalsIgnoreCase("D")) {
			AprpfModel model = (AprpfModel) getBean("aprpfModel");
			model.setCompanyCode(commission.getCompanyCode());
			model.setAgentId(DAOUtils.getJustifiedString(commission.getAgentId().trim().toUpperCase(), 10));
			List<AprpfModel> aprpf = null;
			try {
				aprpf = getAgreementInquiryMaintenanceService().inquirePaymentMethodFromAPRPF(model, getUserContext());

				if (aprpf.size() > 0) {
					for (int i = 0; i < aprpf.size(); i++) {
						if (aprpf.get(i).getPaymentMethod().equalsIgnoreCase("D")) {
							indicateFailure(messages.getString("payment_method_dtcc"));
							break;
						}
					}
				}
			} catch (BusinessException e) {
				indicateFailure(e.getMessage());
			}
			
			
			AgtecmModel agtecmModel = (AgtecmModel) getBean("agtecmModel");
			agtecmModel.setAgentId(DAOUtils.getJustifiedString(commission.getAgentId().trim().toUpperCase(), 10));
			agtecmModel.setCompanyCode(commission.getCompanyCode());
			//agtecmModel.setClearingHouseName("NSCC");
			
			try {
				List<AgtecmModel> tpIdList = ((ProducerPayInformationService) getService(
						"producerPayInformationService")).checkAgtecm(getUserContext(), agtecmModel);
				if (tpIdList.size() == 0) {
					indicateFailure(messages.getString("valid_trading_part"));
				} else {
					boolean tpExist = false;
					for (int i = 0; i < tpIdList.size(); i++) {
						
						if (!tpIdList.get(i).getClearingHouseName().equalsIgnoreCase("NSCC")) {
							if (tpIdList.size() == 1) {
								tpExist = true;
								break;
							} else {
								tpExist = true;
							}
						} else if (tpIdList.get(i).getClearingHouseName().equalsIgnoreCase("NSCC")) {
							
							if (!tpIdList.get(i).getStartDate().before(new Date())) {
								tpExist = true;
								break;
							}
							if (!tpIdList.get(i).getEndDate().after(new Date())) {
								tpExist = true;
								break;
							}
						}

					}
					if (tpExist)
						indicateFailure(messages.getString("valid_trading_part"));

				}
			} catch (BusinessException e) {
				indicateFailure(e.getMessage());
			}
		}
	}
	
	private void setBillingPermission() throws BusinessObjectException {
		if (isValidRIAContract(commission)) {
			if (commission.getSuperiorAgentId() != null && commission.getSuperiorAgentId().equals("**********"))
				commission.getAgentCommissionAgentCommissionData().setBillingPermission("Y");
			else
				commission.getAgentCommissionAgentCommissionData().setBillingPermission("N");
			
			commission.setAdvUpdBillingCount(0l);
		}
	}
	
	protected boolean isValidRIAContract(AgentCommissionCopyObject commission) {
		boolean valid = false;
		TobtoModel tobto = (TobtoModel) getBean("tobtoModel");
		try {
			tobto.init(getUserContext());
		} catch (BusinessObjectException e) {
			e.printStackTrace();
		}
		tobto.setContractType(commission.getAgentCommissionAgentCommissionData().getContractTypeCode());
		tobto.setEffectiveDate(commission.getAgentCommissionAgentCommissionData().getEffectiveDate());
		tobto.setCompanyCode(getUserContext().getCompanyCode());
		tobto.setCompArrangemnt("02");
		List<TobtoModel> results = null;
		try {
			results = getAgreementInquiryMaintenanceService().inquireTOBTO(tobto, getUserContext());
		} catch (DataAccessException e) {
			e.printStackTrace();
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
		}
		if (results != null && !results.isEmpty()) 
			valid = true;
		return valid;
	}
	
	/**
	 * Build default values, which are not maintained through AVM.
	 */
	@Override
	protected void buildCustomDefaultValues()
		throws BusinessObjectException
	{
		super.buildCustomDefaultValues();
		commission.getAgentCommissionAgentCommissionData().setTemplateInd("N");
	}

	/**
	 * Build parent entity key corresponding to this entity.
	 */
	protected void buildBusinessKey()
	{
		String companyCode = commission.getCompanyCode();
		String agentId = commission.getAgentId();
		String profile = commission.getAgentProfile();
		Date termDate = commission.getAgentCommissionAgentCommissionData().getTerminationDate();

		CsvAgentCommissionKey key = new CsvAgentCommissionKey(companyCode, agentId, profile, termDate);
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
				case ACROVR:
				{
					List<AgentCommissionPlanTableOverrideData> overrideData = commission.getAgentCommissionPlanTableOverrideData();
					overrideData.add((AgentCommissionPlanTableOverrideData) child.getCopyObject());

					Method childAccessorMethod = commission.getClass().getMethod("getAgentCommissionPlanTableOverrideData", (Class<?>[]) null);
					return new CopyObjectExternalGroupPointer(childAccessorMethod, overrideData.size() - 1);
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
		return ACR;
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
		return commission;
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
		return AgentCommissionCopyObject.class;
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
		return new BatchInputItem("E0302", getCopyObject(),getTrxType());
	}

	/**
	 * A custom implementation of the <em>toString</em> method, used primarily
	 * for debugging.
	 */
	@Override
	public String toString()
	{
		if (commission != null)
			return commission.toString();
		else if (fieldValues != null)
			return toCsv();
		else
			return super.toString();
	}
	
	public AgreementInquiryMaintenanceService getAgreementInquiryMaintenanceService() {
		return (AgreementInquiryMaintenanceService) getService("agreementInquiryMaintenanceService");
	}
}
