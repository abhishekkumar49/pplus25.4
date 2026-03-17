package com.csc.fsg.life.webapp.pplus.producer;

import java.util.*;
import java.text.DecimalFormat;
import jakarta.faces.component.*;
import jakarta.faces.component.html.*;
import jakarta.faces.event.*;
import jakarta.faces.event.ActionEvent;
import jakarta.faces.model.*;

// logging
import org.apache.commons.logging.Log; 
import org.apache.commons.logging.LogFactory;

// security
import com.csc.fsg.life.security.authorization.permissions.*;
import com.csc.fsg.life.security.authorization.resourceidentity.*;
import com.csc.fsg.life.webapp.security.authorization.AuthorizationLevel;

// utilities
import com.csc.fsg.life.webapp.util.SelectHelper;
import com.csc.fsg.life.webapp.util.SortHelper;
import com.csc.fsg.life.webapp.util.LifeInitBean;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.CustomHtmlDataTable;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.avm.AllowableValuesHelper;
import com.csc.fsg.life.webapp.pplus.common.*;

// business objects
import com.csc.fsg.life.pplus.arch.bo.Earnings;
import com.csc.fsg.life.pplus.producer.bo.EarningsIndex;
import com.csc.fsg.life.pplus.producer.bo.StateEarnings;
import com.csc.fsg.life.pplus.producer.bo.StateEarningsAgentStateEarnIndexArea;
import com.csc.fsg.life.pplus.producer.bo.MiscellaneousEarnings;
import com.csc.fsg.life.pplus.producer.bo.EarningsIndexEarns;
import com.csc.fsg.life.pplus.producer.bo.MiscellaneousEarningsAccumEarnOcc;
import com.csc.fsg.life.pplus.producer.bo.DtccEarningsIndex;
import com.csc.fsg.life.pplus.producer.bo.DtccEarningsIndexEarns;



// business services
import com.csc.fsg.life.pplus.arch.service.ProducerEarningsService;

/**
 * Basic backing bean for the ProducerEarnings event.
 */
@SuppressWarnings("unused")
public class ProducerEarningsBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "ProducerEarnings";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY";
	
	/** EarningsIndex Business Object. */
	protected EarningsIndex earningsIndex;
	
	/** StateEarnings Business Object. */
	protected StateEarnings stateEarnings;
	
	/** MiscellaneousEarningsAccumEarnOcc Business Object. */
	protected MiscellaneousEarningsAccumEarnOcc miscellaneousEarningsAccumEarnOcc;
	
	/** DtccEarningsIndex Business Object. */
	protected DtccEarningsIndex dtccEarningsIndex;
	
	/** List supporting table for object Earnings. */
	protected List earnings = new ArrayList();

	/** Presentation only field for property operation. */
	protected String operation;

	
	/** Presentation only field for property agentId. */
	protected String agentId;

	
	/** Presentation only field for property companyCode. */
	protected String companyCode;

	
	/** Presentation only field for property earningPeriod. */
	protected String earningPeriod;

	
	/** Presentation only field for property earningIndexPeriodInd. */
	protected String earningIndexPeriodInd;

	
	/** Presentation only field for property earningsEndDate. */
	protected Date earningsEndDate;

	
	/** Presentation only field for property earningsIndexEndDate. */
	protected Date earningsIndexEndDate;

	
	/** Presentation only field for property businessCodeInd. */
	protected String businessCodeInd;

	
	/** Presentation only field for property businessCode. */
	protected String businessCode;

	
	/** Presentation only field for property earningIndexBusinessCodeInd. */
	protected String earningIndexBusinessCodeInd;

	
	/** Presentation only field for property earningIndexBusinessCode. */
	protected String earningIndexBusinessCode;

	
	/** Presentation only field for property writingFirstYearTotal. */
	protected Double writingFirstYearTotal;

	
	/** Presentation only field for property writingRenewalsTotal. */
	protected Double writingRenewalsTotal;

	
	/** Presentation only field for property overWritingFirstYearTotal. */
	protected Double overWritingFirstYearTotal;

	
	/** Presentation only field for property overWritingRenewalsTotal. */
	protected Double overWritingRenewalsTotal;

	
	/** Presentation only field for property totalEarnings. */
	protected Double totalEarnings;

	
	/** Presentation only field for property segmentProdId. */
	protected String segmentProdId;

	
	/** Presentation only field for property prodPeriodEndDate. */
	protected Date prodPeriodEndDate;

	
	/** Presentation only field for property segmentId. */
	protected String segmentId;

	
	/** Presentation only field for property miscPeriodEndDate. */
	protected Date miscPeriodEndDate;

	
	/** Presentation only field for property nonCommissionEarnings. */
	protected Double nonCommissionEarnings;

	
	/** Presentation only field for property salaryEarnings. */
	protected Double salaryEarnings;

	
	/** Presentation only field for property expenseReimbursements. */
	protected Double expenseReimbursements;

	
	/** Presentation only field for property secondary1InterestCharges. */
	protected Double secondary1InterestCharges;

	
	/** Presentation only field for property secondary2InterestCharges. */
	protected Double secondary2InterestCharges;

	
	/** Presentation only field for property interestEarnings. */
	protected Double interestEarnings;

	
	/** Presentation only field for property unrecognizedInterest. */
	protected Double unrecognizedInterest;

	
	/** Presentation only field for property miscNonTaxableEarnings. */
	protected Double miscNonTaxableEarnings;

	
	/** Presentation only field for property taxablePayeePaidEarnings. */
	protected Double taxablePayeePaidEarnings;

	
	/** Presentation only field for property nontaxablePayeePaidEarnings. */
	protected Double nontaxablePayeePaidEarnings;

	
	/** Presentation only field for property totalMiscDeductions. */
	protected Double totalMiscDeductions;

	
	/** Presentation only field for property profileSegmentId. */
	protected String profileSegmentId;

	
	/** Presentation only field for property profilePeriodEndDate. */
	protected Date profilePeriodEndDate;

	
	/** Presentation only field for property profile. */
	protected String profile;

	

	/**
	 * Lifecycle method used to initialize any beans prior to page load.
	 * @throws BusinessException If there is an exception during initialization.
	 */
	@Override
	public void init() throws BusinessException
	{
		if (isInitialized())
			return;

		super.init();
		submitAuthority = checkAuthority();
		
		earningsIndex = (EarningsIndex)initObject(earningsIndex, EarningsIndex.class);
		stateEarnings = (StateEarnings)initObject(stateEarnings, StateEarnings.class);
		miscellaneousEarningsAccumEarnOcc = (MiscellaneousEarningsAccumEarnOcc)initObject(miscellaneousEarningsAccumEarnOcc, MiscellaneousEarningsAccumEarnOcc.class);
		dtccEarningsIndex = (DtccEarningsIndex)initObject(dtccEarningsIndex, DtccEarningsIndex.class);

		
		// Presentation only default values
		earningPeriod = SelectHelper.getDefaultValue(getUserContext(), "Earning_Period");
		earningIndexPeriodInd = SelectHelper.getDefaultValue(getUserContext(), "Earning_Period");
		businessCodeInd = SelectHelper.getDefaultValue(getUserContext(), "EarningsBusinessCode");
		businessCode = SelectHelper.getDefaultValue(getUserContext(), "BusinessCode");
		earningIndexBusinessCodeInd = SelectHelper.getDefaultValue(getUserContext(), "EarningsBusinessCode");
		earningIndexBusinessCode = SelectHelper.getDefaultValue(getUserContext(), "BusinessCode");
		segmentProdId = SelectHelper.getDefaultValue(getUserContext(), "AccumulatorSegmentId");
		segmentId = SelectHelper.getDefaultValue(getUserContext(), "AccumulatorSegmentId");
		profileSegmentId = SelectHelper.getDefaultValue(getUserContext(), "AccumulatorSegmentId");
		setInitialized(true);	
	}

	/**
	 * Gets the ProducerEarningsService business service.
	 * @return The service.
	 */
	public ProducerEarningsService getProducerEarningsService() {
		return (ProducerEarningsService)getService("producerEarningsService");
	}

	/**
	 * Returns the EarningsIndex business object.
	 * @return the EarningsIndex business object.
	 * @see #setEarningsIndex
	 */
	public EarningsIndex getEarningsIndex() {
		return earningsIndex;
	}
	
	/**
	 * Sets the EarningsIndex business object.
	 * @param earningsIndex the new value for the EarningsIndex business object.
	 * @see #getEarningsIndex
	 */
	public void setEarningsIndex(EarningsIndex earningsIndex) {
		this.earningsIndex = earningsIndex;
	}

	/**
	 * Returns the StateEarnings business object.
	 * @return the StateEarnings business object.
	 * @see #setStateEarnings
	 */
	public StateEarnings getStateEarnings() {
		return stateEarnings;
	}
	
	/**
	 * Sets the StateEarnings business object.
	 * @param stateEarnings the new value for the StateEarnings business object.
	 * @see #getStateEarnings
	 */
	public void setStateEarnings(StateEarnings stateEarnings) {
		this.stateEarnings = stateEarnings;
	}

	/**
	 * Returns the MiscellaneousEarningsAccumEarnOcc business object.
	 * @return the MiscellaneousEarningsAccumEarnOcc business object.
	 * @see #setMiscellaneousEarningsAccumEarnOcc
	 */
	public MiscellaneousEarningsAccumEarnOcc getMiscellaneousEarningsAccumEarnOcc() {
		return miscellaneousEarningsAccumEarnOcc;
	}
	
	/**
	 * Sets the MiscellaneousEarningsAccumEarnOcc business object.
	 * @param miscellaneousEarningsAccumEarnOcc the new value for the MiscellaneousEarningsAccumEarnOcc business object.
	 * @see #getMiscellaneousEarningsAccumEarnOcc
	 */
	public void setMiscellaneousEarningsAccumEarnOcc(MiscellaneousEarningsAccumEarnOcc miscellaneousEarningsAccumEarnOcc) {
		this.miscellaneousEarningsAccumEarnOcc = miscellaneousEarningsAccumEarnOcc;
	}

	/**
	 * Returns the DtccEarningsIndex business object.
	 * @return the DtccEarningsIndex business object.
	 * @see #setDtccEarningsIndex
	 */
	public DtccEarningsIndex getDtccEarningsIndex() {
		return dtccEarningsIndex;
	}
	
	/**
	 * Sets the DtccEarningsIndex business object.
	 * @param dtccEarningsIndex the new value for the DtccEarningsIndex business object.
	 * @see #getDtccEarningsIndex
	 */
	public void setDtccEarningsIndex(DtccEarningsIndex dtccEarningsIndex) {
		this.dtccEarningsIndex = dtccEarningsIndex;
	}

	/**
	 * Returns the list of Earnings objects. 
	 * @return the list of Earnings objects. 
	 */
	public List getEarnings() {
		return earnings;
	}

	/**
	 * Returns the Operation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Operation presentation only field.
	 * @see #setOperation
	 */
	public String getOperation()
	{
		return operation;
	}
		
	/**
	 * Sets the Operation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Operation presentation only field.
	 * @see #getOperation
	 */
	public void setOperation(String value) {
		operation = value;
	}

	/**
	 * Returns the AgentId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AgentId presentation only field.
	 * @see #setAgentId
	 */
	public String getAgentId()
	{
		return agentId;
	}
		
	/**
	 * Sets the AgentId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AgentId presentation only field.
	 * @see #getAgentId
	 */
	public void setAgentId(String value) {
		agentId = value;
	}

	/**
	 * Returns the CompanyCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CompanyCode presentation only field.
	 * @see #setCompanyCode
	 */
	public String getCompanyCode()
	{
		return companyCode;
	}
		
	/**
	 * Sets the CompanyCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CompanyCode presentation only field.
	 * @see #getCompanyCode
	 */
	public void setCompanyCode(String value) {
		companyCode = value;
	}

	/**
	 * Returns the EarningPeriod presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EarningPeriod presentation only field.
	 * @see #setEarningPeriod
	 */
	public String getEarningPeriod()
	{
		return earningPeriod;
	}
		
	/**
	 * Sets the EarningPeriod presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EarningPeriod presentation only field.
	 * @see #getEarningPeriod
	 */
	public void setEarningPeriod(String value) {
		earningPeriod = value;
	}

	/**
	 * Returns the EarningIndexPeriodInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EarningIndexPeriodInd presentation only field.
	 * @see #setEarningIndexPeriodInd
	 */
	public String getEarningIndexPeriodInd()
	{
		return earningIndexPeriodInd;
	}
		
	/**
	 * Sets the EarningIndexPeriodInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EarningIndexPeriodInd presentation only field.
	 * @see #getEarningIndexPeriodInd
	 */
	public void setEarningIndexPeriodInd(String value) {
		earningIndexPeriodInd = value;
	}

	/**
	 * Returns the EarningsEndDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EarningsEndDate presentation only field.
	 * @see #setEarningsEndDate
	 */
	public Date getEarningsEndDate()
	{
		return earningsEndDate;
	}
		
	/**
	 * Sets the EarningsEndDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EarningsEndDate presentation only field.
	 * @see #getEarningsEndDate
	 */
	public void setEarningsEndDate(Date value) {
		earningsEndDate = value;
	}

	/**
	 * Returns the EarningsIndexEndDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EarningsIndexEndDate presentation only field.
	 * @see #setEarningsIndexEndDate
	 */
	public Date getEarningsIndexEndDate()
	{
		return earningsIndexEndDate;
	}
		
	/**
	 * Sets the EarningsIndexEndDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EarningsIndexEndDate presentation only field.
	 * @see #getEarningsIndexEndDate
	 */
	public void setEarningsIndexEndDate(Date value) {
		earningsIndexEndDate = value;
	}

	/**
	 * Returns the BusinessCodeInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the BusinessCodeInd presentation only field.
	 * @see #setBusinessCodeInd
	 */
	public String getBusinessCodeInd()
	{
		return businessCodeInd;
	}
		
	/**
	 * Sets the BusinessCodeInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the BusinessCodeInd presentation only field.
	 * @see #getBusinessCodeInd
	 */
	public void setBusinessCodeInd(String value) {
		businessCodeInd = value;
	}

	/**
	 * Returns the BusinessCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the BusinessCode presentation only field.
	 * @see #setBusinessCode
	 */
	public String getBusinessCode()
	{
		return businessCode;
	}
		
	/**
	 * Sets the BusinessCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the BusinessCode presentation only field.
	 * @see #getBusinessCode
	 */
	public void setBusinessCode(String value) {
		businessCode = value;
	}

	/**
	 * Returns the EarningIndexBusinessCodeInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EarningIndexBusinessCodeInd presentation only field.
	 * @see #setEarningIndexBusinessCodeInd
	 */
	public String getEarningIndexBusinessCodeInd()
	{
		return earningIndexBusinessCodeInd;
	}
		
	/**
	 * Sets the EarningIndexBusinessCodeInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EarningIndexBusinessCodeInd presentation only field.
	 * @see #getEarningIndexBusinessCodeInd
	 */
	public void setEarningIndexBusinessCodeInd(String value) {
		earningIndexBusinessCodeInd = value;
	}

	/**
	 * Returns the EarningIndexBusinessCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EarningIndexBusinessCode presentation only field.
	 * @see #setEarningIndexBusinessCode
	 */
	public String getEarningIndexBusinessCode()
	{
		return earningIndexBusinessCode;
	}
		
	/**
	 * Sets the EarningIndexBusinessCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EarningIndexBusinessCode presentation only field.
	 * @see #getEarningIndexBusinessCode
	 */
	public void setEarningIndexBusinessCode(String value) {
		earningIndexBusinessCode = value;
	}

	/**
	 * Returns the WritingFirstYearTotal presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the WritingFirstYearTotal presentation only field.
	 * @see #setWritingFirstYearTotal
	 */
	public Double getWritingFirstYearTotal()
	{
		return writingFirstYearTotal;
	}
		
	/**
	 * Sets the WritingFirstYearTotal presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the WritingFirstYearTotal presentation only field.
	 * @see #getWritingFirstYearTotal
	 */
	public void setWritingFirstYearTotal(Double value) {
		writingFirstYearTotal = value;
	}

	/**
	 * Returns the WritingRenewalsTotal presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the WritingRenewalsTotal presentation only field.
	 * @see #setWritingRenewalsTotal
	 */
	public Double getWritingRenewalsTotal()
	{
		return writingRenewalsTotal;
	}
		
	/**
	 * Sets the WritingRenewalsTotal presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the WritingRenewalsTotal presentation only field.
	 * @see #getWritingRenewalsTotal
	 */
	public void setWritingRenewalsTotal(Double value) {
		writingRenewalsTotal = value;
	}

	/**
	 * Returns the OverWritingFirstYearTotal presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OverWritingFirstYearTotal presentation only field.
	 * @see #setOverWritingFirstYearTotal
	 */
	public Double getOverWritingFirstYearTotal()
	{
		return overWritingFirstYearTotal;
	}
		
	/**
	 * Sets the OverWritingFirstYearTotal presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OverWritingFirstYearTotal presentation only field.
	 * @see #getOverWritingFirstYearTotal
	 */
	public void setOverWritingFirstYearTotal(Double value) {
		overWritingFirstYearTotal = value;
	}

	/**
	 * Returns the OverWritingRenewalsTotal presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OverWritingRenewalsTotal presentation only field.
	 * @see #setOverWritingRenewalsTotal
	 */
	public Double getOverWritingRenewalsTotal()
	{
		return overWritingRenewalsTotal;
	}
		
	/**
	 * Sets the OverWritingRenewalsTotal presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OverWritingRenewalsTotal presentation only field.
	 * @see #getOverWritingRenewalsTotal
	 */
	public void setOverWritingRenewalsTotal(Double value) {
		overWritingRenewalsTotal = value;
	}

	/**
	 * Returns the TotalEarnings presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TotalEarnings presentation only field.
	 * @see #setTotalEarnings
	 */
	public Double getTotalEarnings()
	{
		return totalEarnings;
	}
		
	/**
	 * Sets the TotalEarnings presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TotalEarnings presentation only field.
	 * @see #getTotalEarnings
	 */
	public void setTotalEarnings(Double value) {
		totalEarnings = value;
	}

	/**
	 * Returns the SegmentProdId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SegmentProdId presentation only field.
	 * @see #setSegmentProdId
	 */
	public String getSegmentProdId()
	{
		return segmentProdId;
	}
		
	/**
	 * Sets the SegmentProdId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SegmentProdId presentation only field.
	 * @see #getSegmentProdId
	 */
	public void setSegmentProdId(String value) {
		segmentProdId = value;
	}

	/**
	 * Returns the ProdPeriodEndDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdPeriodEndDate presentation only field.
	 * @see #setProdPeriodEndDate
	 */
	public Date getProdPeriodEndDate()
	{
		return prodPeriodEndDate;
	}
		
	/**
	 * Sets the ProdPeriodEndDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdPeriodEndDate presentation only field.
	 * @see #getProdPeriodEndDate
	 */
	public void setProdPeriodEndDate(Date value) {
		prodPeriodEndDate = value;
	}

	/**
	 * Returns the SegmentId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SegmentId presentation only field.
	 * @see #setSegmentId
	 */
	public String getSegmentId()
	{
		return segmentId;
	}
		
	/**
	 * Sets the SegmentId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SegmentId presentation only field.
	 * @see #getSegmentId
	 */
	public void setSegmentId(String value) {
		segmentId = value;
	}

	/**
	 * Returns the MiscPeriodEndDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the MiscPeriodEndDate presentation only field.
	 * @see #setMiscPeriodEndDate
	 */
	public Date getMiscPeriodEndDate()
	{
		return miscPeriodEndDate;
	}
		
	/**
	 * Sets the MiscPeriodEndDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the MiscPeriodEndDate presentation only field.
	 * @see #getMiscPeriodEndDate
	 */
	public void setMiscPeriodEndDate(Date value) {
		miscPeriodEndDate = value;
	}

	/**
	 * Returns the NonCommissionEarnings presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NonCommissionEarnings presentation only field.
	 * @see #setNonCommissionEarnings
	 */
	public Double getNonCommissionEarnings()
	{
		return nonCommissionEarnings;
	}
		
	/**
	 * Sets the NonCommissionEarnings presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NonCommissionEarnings presentation only field.
	 * @see #getNonCommissionEarnings
	 */
	public void setNonCommissionEarnings(Double value) {
		nonCommissionEarnings = value;
	}

	/**
	 * Returns the SalaryEarnings presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SalaryEarnings presentation only field.
	 * @see #setSalaryEarnings
	 */
	public Double getSalaryEarnings()
	{
		return salaryEarnings;
	}
		
	/**
	 * Sets the SalaryEarnings presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SalaryEarnings presentation only field.
	 * @see #getSalaryEarnings
	 */
	public void setSalaryEarnings(Double value) {
		salaryEarnings = value;
	}

	/**
	 * Returns the ExpenseReimbursements presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ExpenseReimbursements presentation only field.
	 * @see #setExpenseReimbursements
	 */
	public Double getExpenseReimbursements()
	{
		return expenseReimbursements;
	}
		
	/**
	 * Sets the ExpenseReimbursements presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ExpenseReimbursements presentation only field.
	 * @see #getExpenseReimbursements
	 */
	public void setExpenseReimbursements(Double value) {
		expenseReimbursements = value;
	}

	/**
	 * Returns the Secondary1InterestCharges presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Secondary1InterestCharges presentation only field.
	 * @see #setSecondary1InterestCharges
	 */
	public Double getSecondary1InterestCharges()
	{
		return secondary1InterestCharges;
	}
		
	/**
	 * Sets the Secondary1InterestCharges presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Secondary1InterestCharges presentation only field.
	 * @see #getSecondary1InterestCharges
	 */
	public void setSecondary1InterestCharges(Double value) {
		secondary1InterestCharges = value;
	}

	/**
	 * Returns the Secondary2InterestCharges presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Secondary2InterestCharges presentation only field.
	 * @see #setSecondary2InterestCharges
	 */
	public Double getSecondary2InterestCharges()
	{
		return secondary2InterestCharges;
	}
		
	/**
	 * Sets the Secondary2InterestCharges presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Secondary2InterestCharges presentation only field.
	 * @see #getSecondary2InterestCharges
	 */
	public void setSecondary2InterestCharges(Double value) {
		secondary2InterestCharges = value;
	}

	/**
	 * Returns the InterestEarnings presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the InterestEarnings presentation only field.
	 * @see #setInterestEarnings
	 */
	public Double getInterestEarnings()
	{
		return interestEarnings;
	}
		
	/**
	 * Sets the InterestEarnings presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the InterestEarnings presentation only field.
	 * @see #getInterestEarnings
	 */
	public void setInterestEarnings(Double value) {
		interestEarnings = value;
	}

	/**
	 * Returns the UnrecognizedInterest presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the UnrecognizedInterest presentation only field.
	 * @see #setUnrecognizedInterest
	 */
	public Double getUnrecognizedInterest()
	{
		return unrecognizedInterest;
	}
		
	/**
	 * Sets the UnrecognizedInterest presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the UnrecognizedInterest presentation only field.
	 * @see #getUnrecognizedInterest
	 */
	public void setUnrecognizedInterest(Double value) {
		unrecognizedInterest = value;
	}

	/**
	 * Returns the MiscNonTaxableEarnings presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the MiscNonTaxableEarnings presentation only field.
	 * @see #setMiscNonTaxableEarnings
	 */
	public Double getMiscNonTaxableEarnings()
	{
		return miscNonTaxableEarnings;
	}
		
	/**
	 * Sets the MiscNonTaxableEarnings presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the MiscNonTaxableEarnings presentation only field.
	 * @see #getMiscNonTaxableEarnings
	 */
	public void setMiscNonTaxableEarnings(Double value) {
		miscNonTaxableEarnings = value;
	}

	/**
	 * Returns the TaxablePayeePaidEarnings presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TaxablePayeePaidEarnings presentation only field.
	 * @see #setTaxablePayeePaidEarnings
	 */
	public Double getTaxablePayeePaidEarnings()
	{
		return taxablePayeePaidEarnings;
	}
		
	/**
	 * Sets the TaxablePayeePaidEarnings presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TaxablePayeePaidEarnings presentation only field.
	 * @see #getTaxablePayeePaidEarnings
	 */
	public void setTaxablePayeePaidEarnings(Double value) {
		taxablePayeePaidEarnings = value;
	}

	/**
	 * Returns the NontaxablePayeePaidEarnings presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NontaxablePayeePaidEarnings presentation only field.
	 * @see #setNontaxablePayeePaidEarnings
	 */
	public Double getNontaxablePayeePaidEarnings()
	{
		return nontaxablePayeePaidEarnings;
	}
		
	/**
	 * Sets the NontaxablePayeePaidEarnings presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NontaxablePayeePaidEarnings presentation only field.
	 * @see #getNontaxablePayeePaidEarnings
	 */
	public void setNontaxablePayeePaidEarnings(Double value) {
		nontaxablePayeePaidEarnings = value;
	}

	/**
	 * Returns the TotalMiscDeductions presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TotalMiscDeductions presentation only field.
	 * @see #setTotalMiscDeductions
	 */
	public Double getTotalMiscDeductions()
	{
		return totalMiscDeductions;
	}
		
	/**
	 * Sets the TotalMiscDeductions presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TotalMiscDeductions presentation only field.
	 * @see #getTotalMiscDeductions
	 */
	public void setTotalMiscDeductions(Double value) {
		totalMiscDeductions = value;
	}

	/**
	 * Returns the ProfileSegmentId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProfileSegmentId presentation only field.
	 * @see #setProfileSegmentId
	 */
	public String getProfileSegmentId()
	{
		return profileSegmentId;
	}
		
	/**
	 * Sets the ProfileSegmentId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProfileSegmentId presentation only field.
	 * @see #getProfileSegmentId
	 */
	public void setProfileSegmentId(String value) {
		profileSegmentId = value;
	}

	/**
	 * Returns the ProfilePeriodEndDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProfilePeriodEndDate presentation only field.
	 * @see #setProfilePeriodEndDate
	 */
	public Date getProfilePeriodEndDate()
	{
		return profilePeriodEndDate;
	}
		
	/**
	 * Sets the ProfilePeriodEndDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProfilePeriodEndDate presentation only field.
	 * @see #getProfilePeriodEndDate
	 */
	public void setProfilePeriodEndDate(Date value) {
		profilePeriodEndDate = value;
	}

	/**
	 * Returns the Profile presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Profile presentation only field.
	 * @see #setProfile
	 */
	public String getProfile()
	{
		return profile;
	}
		
	/**
	 * Sets the Profile presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Profile presentation only field.
	 * @see #getProfile
	 */
	public void setProfile(String value) {
		profile = value;
	}



    /**
	 * Returns the JSF UI component for the StateEarningsAgentStateEarnIndexArea table.
	 * @return the JSF UI component for the StateEarningsAgentStateEarnIndexArea table.
	 */
	public CustomHtmlDataTable getStateEarningsAgentStateEarnIndexAreaTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:StateEarningsAgentStateEarnIndexArea"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getStateEarningsAgentStateEarnIndexAreaColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-right,");
		buf.append("list-column-right,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	private int stateEarningsAgentStateEarnIndexAreaDataScrollerPage = 1;
    
    public int getStateEarningsAgentStateEarnIndexAreaDataScrollerPage() {
    	return stateEarningsAgentStateEarnIndexAreaDataScrollerPage;
    }
    
    public void setStateEarningsAgentStateEarnIndexAreaDataScrollerPage(int page) {
    	this.stateEarningsAgentStateEarnIndexAreaDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void stateEarningsAgentStateEarnIndexAreaDataClearSelectedPage() {
    	stateEarningsAgentStateEarnIndexAreaDataScrollerPage = 1;
    }
    
    /**
     *	Set the StateEarningsAgentStateEarnIndexAreaDataScroller to the last page.
     */
    public void setStateEarningsAgentStateEarnIndexAreaDataScrollerToLastPage()
    {
    	getStateEarningsAgentStateEarnIndexAreaTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportStateEarningsAgentStateEarnIndexAreaData()
	{
		return "";
	}



	
	/**
	 * Sorter for stateEarningsAgentStateEarnIndexArea table.
	 */
	protected SortHelper stateEarningsAgentStateEarnIndexAreaSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the StateEarningsAgentStateEarnIndexArea table.
	 * @return the SortHelper object for the StateEarningsAgentStateEarnIndexArea table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getStateEarningsAgentStateEarnIndexAreaSorter() {
		return stateEarningsAgentStateEarnIndexAreaSorter;
	}
	
    /**
	 * Data model for stateEarningsAgentStateEarnIndexArea table.
	 */
	protected List stateEarningsAgentStateEarnIndexAreaTableModel = null;

    /**
	 * Returns the data model for the stateEarningsAgentStateEarnIndexArea table.
	 * @return the data model for the stateEarningsAgentStateEarnIndexArea table.
	 */
	public List getStateEarningsAgentStateEarnIndexAreaTableModel()
	{	
		List valuesBO = getStateEarnings().getStateEarningsAgentStateEarnIndexArea();

		// Build a new list so sorting doesn't affect business object.
		stateEarningsAgentStateEarnIndexAreaTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			stateEarningsAgentStateEarnIndexAreaTableModel.add(valuesBO.get(i));
		}

		// Sort list
		stateEarningsAgentStateEarnIndexAreaSorter.sort(stateEarningsAgentStateEarnIndexAreaTableModel);

		return stateEarningsAgentStateEarnIndexAreaTableModel;
	}
	


    /**
	 * Returns the JSF UI component for the Earnings table.
	 * @return the JSF UI component for the Earnings table.
	 */
	public CustomHtmlDataTable getEarningsTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:Earnings"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getEarningsColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-right,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	private int earningsDataScrollerPage = 1;
    
    public int getEarningsDataScrollerPage() {
    	return earningsDataScrollerPage;
    }
    
    public void setEarningsDataScrollerPage(int page) {
    	this.earningsDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void earningsDataClearSelectedPage() {
    	earningsDataScrollerPage = 1;
    }
    
    /**
     *	Set the EarningsDataScroller to the last page.
     */
    public void setEarningsDataScrollerToLastPage()
    {
    	getEarningsTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportEarningsData()
	{
		return "";
	}



	
	/**
	 * Sorter for earnings table.
	 */
	protected SortHelper earningsSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the Earnings table.
	 * @return the SortHelper object for the Earnings table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getEarningsSorter() {
		return earningsSorter;
	}
	
    /**
	 * Data model for earnings table.
	 */
	protected List earningsTableModel = null;

    /**
	 * Returns the data model for the earnings table.
	 * @return the data model for the earnings table.
	 */
	public List getEarningsTableModel()
	{	
		List valuesBO = getEarnings();

		// Build a new list so sorting doesn't affect business object.
		earningsTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			earningsTableModel.add(valuesBO.get(i));
		}

		// Sort list
		earningsSorter.sort(earningsTableModel);

		return earningsTableModel;
	}
	


    /**
	 * Returns the JSF UI component for the EarningsIndexEarns table.
	 * @return the JSF UI component for the EarningsIndexEarns table.
	 */
	public CustomHtmlDataTable getEarningsIndexEarnsTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:EarningsIndexEarns"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getEarningsIndexEarnsColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-right,");
		buf.append("list-column-right,");
		buf.append("list-column-right,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	private int earningsIndexEarnsDataScrollerPage = 1;
    
    public int getEarningsIndexEarnsDataScrollerPage() {
    	return earningsIndexEarnsDataScrollerPage;
    }
    
    public void setEarningsIndexEarnsDataScrollerPage(int page) {
    	this.earningsIndexEarnsDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void earningsIndexEarnsDataClearSelectedPage() {
    	earningsIndexEarnsDataScrollerPage = 1;
    }
    
    /**
     *	Set the EarningsIndexEarnsDataScroller to the last page.
     */
    public void setEarningsIndexEarnsDataScrollerToLastPage()
    {
    	getEarningsIndexEarnsTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportEarningsIndexEarnsData()
	{
		return "";
	}



	
	/**
	 * Sorter for earningsIndexEarns table.
	 */
	protected SortHelper earningsIndexEarnsSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the EarningsIndexEarns table.
	 * @return the SortHelper object for the EarningsIndexEarns table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getEarningsIndexEarnsSorter() {
		return earningsIndexEarnsSorter;
	}
	
    /**
	 * Data model for earningsIndexEarns table.
	 */
	protected List earningsIndexEarnsTableModel = null;

    /**
	 * Returns the data model for the earningsIndexEarns table.
	 * @return the data model for the earningsIndexEarns table.
	 */
	public List getEarningsIndexEarnsTableModel()
	{	
		List valuesBO = getEarningsIndex().getEarningsIndexEarns();

		// Build a new list so sorting doesn't affect business object.
		earningsIndexEarnsTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			earningsIndexEarnsTableModel.add(valuesBO.get(i));
		}

		// Sort list
		earningsIndexEarnsSorter.sort(earningsIndexEarnsTableModel);

		return earningsIndexEarnsTableModel;
	}
	


    /**
	 * Returns the JSF UI component for the DtccEarningsIndexEarns table.
	 * @return the JSF UI component for the DtccEarningsIndexEarns table.
	 */
	public CustomHtmlDataTable getDtccEarningsIndexEarnsTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:DtccEarningsIndexEarns"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getDtccEarningsIndexEarnsColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-right,");
		buf.append("list-column-right,");
		buf.append("list-column-right,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	private int dtccEarningsIndexEarnsDataScrollerPage = 1;
    
    public int getDtccEarningsIndexEarnsDataScrollerPage() {
    	return dtccEarningsIndexEarnsDataScrollerPage;
    }
    
    public void setDtccEarningsIndexEarnsDataScrollerPage(int page) {
    	this.dtccEarningsIndexEarnsDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void dtccEarningsIndexEarnsDataClearSelectedPage() {
    	dtccEarningsIndexEarnsDataScrollerPage = 1;
    }
    
    /**
     *	Set the DtccEarningsIndexEarnsDataScroller to the last page.
     */
    public void setDtccEarningsIndexEarnsDataScrollerToLastPage()
    {
    	getDtccEarningsIndexEarnsTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportDtccEarningsIndexEarnsData()
	{
		return "";
	}



	
	/**
	 * Sorter for dtccEarningsIndexEarns table.
	 */
	protected SortHelper dtccEarningsIndexEarnsSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the DtccEarningsIndexEarns table.
	 * @return the SortHelper object for the DtccEarningsIndexEarns table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getDtccEarningsIndexEarnsSorter() {
		return dtccEarningsIndexEarnsSorter;
	}
	
    /**
	 * Data model for dtccEarningsIndexEarns table.
	 */
	protected List dtccEarningsIndexEarnsTableModel = null;

    /**
	 * Returns the data model for the dtccEarningsIndexEarns table.
	 * @return the data model for the dtccEarningsIndexEarns table.
	 */
	public List getDtccEarningsIndexEarnsTableModel()
	{	
		List valuesBO = getDtccEarningsIndex().getDtccEarningsIndexEarns();

		// Build a new list so sorting doesn't affect business object.
		dtccEarningsIndexEarnsTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			dtccEarningsIndexEarnsTableModel.add(valuesBO.get(i));
		}

		// Sort list
		dtccEarningsIndexEarnsSorter.sort(dtccEarningsIndexEarnsTableModel);

		return dtccEarningsIndexEarnsTableModel;
	}
	

	/**
	 * Build list of choices for earningPeriod.
	 * @return the list of choices.
	 */
	public List<SelectItem> getEarningPeriodOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "Earning_Period");
	}
	/**
	 * Build list of choices for earningIndexPeriodInd.
	 * @return the list of choices.
	 */
	public List<SelectItem> getEarningIndexPeriodIndOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "Earning_Period");
	}
	/**
	 * Build list of choices for businessCodeInd.
	 * @return the list of choices.
	 */
	public List<SelectItem> getBusinessCodeIndOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "EarningsBusinessCode");
	}
	/**
	 * Build list of choices for businessCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getBusinessCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "BusinessCode");
	}
	/**
	 * Build list of choices for earningIndexBusinessCodeInd.
	 * @return the list of choices.
	 */
	public List<SelectItem> getEarningIndexBusinessCodeIndOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "EarningsBusinessCode");
	}
	/**
	 * Build list of choices for earningIndexBusinessCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getEarningIndexBusinessCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "BusinessCode");
	}
	/**
	 * Build list of choices for segmentProdId.
	 * @return the list of choices.
	 */
	public List<SelectItem> getSegmentProdIdOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "AccumulatorSegmentId");
	}
	/**
	 * Build list of choices for segmentId.
	 * @return the list of choices.
	 */
	public List<SelectItem> getSegmentIdOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "AccumulatorSegmentId");
	}
	/**
	 * Build list of choices for profileSegmentId.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProfileSegmentIdOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "AccumulatorSegmentId");
	}
	/**
	 * Build list of choices for profile.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProfileOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
    // Utility to retrieve the index of the selected Accordion Panel Tab.
    protected String selectedPanelIndex = "0";
    
    /**
	 * @return the selectedPanelIndex
	 */
	public String getSelectedPanelIndex() {
		return selectedPanelIndex;
	}

	/**
	 * @param selectedPanelIndex the selectedPanelIndex to set
	 */
	public void setSelectedPanelIndex(String selectedPanelIndex) {
		this.selectedPanelIndex = selectedPanelIndex;
	}
	

	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the submit button is rendered.
	 * @return true unless the page has been successfully submitted.
	 */
	public boolean isSubmitRendered() {	return !isSuccessful(); }

	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the delete button is rendered.
	 * @return true unless the page has been successfully submitted.
	 */
	public boolean isDeleteRendered() {	return !isSuccessful(); }
	
    

    /**
	 * Returns Use Case ID used for security for this use case.
	 * @return Use Case ID used for security for this use case.
	 */
	@Override
	public String getUseCaseId() {
		return USE_CASE_ID;
	}

    /**
	 * Returns the business event type for this event.
	 * @return the business event type for this event.
	 */
	@Override
	public String getBusinessEventType() {
		return BUSINESS_EVENT_TYPE;
	}
	
}