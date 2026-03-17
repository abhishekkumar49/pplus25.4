package com.csc.fsg.life.webapp.aa.trx;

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
import com.csc.fsg.life.webapp.aa.common.*;

// business objects
import com.csc.fsg.life.aa.arch.bo.NatrxModel;
import com.csc.fsg.life.aa.arch.bo.NatrxAgtModel;




/**
 * Basic backing bean for the Payment event.
 */
@SuppressWarnings("unused")
public class PaymentBackingBean 
    extends AaBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "Payment";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "";
	
	/** List supporting table for object NatrxModel. */
	protected List natrxModel = new ArrayList();

	/** Presentation only field for property operation. */
	protected String operation;

	
	/** Presentation only field for property selectRow. */
	protected String selectRow;

	
	/** Presentation only field for property cyclNo. */
	protected String cyclNo;

	
	/** Presentation only field for property companyCode. */
	protected String companyCode;

	
	/** Presentation only field for property policyNumber. */
	protected String policyNumber;

	
	/** Presentation only field for property trxCode. */
	protected String trxCode;

	
	/** Presentation only field for property reversalCode. */
	protected boolean reversalCode;

	
	/** Presentation only field for property initialPayInd. */
	protected boolean initialPayInd;

	
	/** Presentation only field for property trxAmount. */
	protected Double trxAmount;

	
	/** Presentation only field for property basisAmount. */
	protected Double basisAmount;

	
	/** Presentation only field for property contraPremiumInd. */
	protected boolean contraPremiumInd;

	
	/** Presentation only field for property commissionInd. */
	protected boolean commissionInd;

	
	/** Presentation only field for property effectiveDate. */
	protected Date effectiveDate;

	
	/** Presentation only field for property processDate. */
	protected Date processDate;

	
	/** Presentation only field for property paidtoDate. */
	protected Date paidtoDate;

	
	/** Presentation only field for property priorPaidtoDate. */
	protected Date priorPaidtoDate;

	
	/** Presentation only field for property productCode. */
	protected String productCode;

	
	/** Presentation only field for property coverageQualifier. */
	protected String coverageQualifier;

	
	/** Presentation only field for property insuredLastName. */
	protected String insuredLastName;

	
	/** Presentation only field for property policyStatus. */
	protected String policyStatus;

	
	/** Presentation only field for property originatorCode. */
	protected String originatorCode;

	
	/** Presentation only field for property systemSorceCode. */
	protected String systemSorceCode;

	
	/** Presentation only field for property premiumCategory. */
	protected String premiumCategory;

	
	/** Presentation only field for property ten35Indicator. */
	protected String ten35Indicator;

	
	/** Presentation only field for property durationAdj. */
	protected Long durationAdj;

	
	/** Presentation only field for property durationOver. */
	protected Long durationOver;

	
	/** Presentation only field for property percentOverInd. */
	protected boolean percentOverInd;

	
	/** Presentation only field for property percentOverride. */
	protected Double percentOverride;

	
	/** Presentation only field for property fundNumber. */
	protected String fundNumber;

	
	/** Presentation only field for property confirmationIdInd. */
	protected boolean confirmationIdInd;

	
	/** Presentation only field for property confirmationId. */
	protected String confirmationId;

	
	/** Presentation only field for property premiumClassCode. */
	protected String premiumClassCode;

	
	/** Presentation only field for property groupProcessInd. */
	protected String groupProcessInd;

	
	/** Presentation only field for property origProcessDate. */
	protected Date origProcessDate;

	
	/** Presentation only field for property commRteVarCodeA. */
	protected String commRteVarCodeA;

	
	/** Presentation only field for property commRteVarCodeB. */
	protected String commRteVarCodeB;

	
	/** Presentation only field for property commRteVarCodeC. */
	protected String commRteVarCodeC;

	
	/** Presentation only field for property retAgentID1. */
	protected String retAgentID1;

	
	/** Presentation only field for property retAgentPro1. */
	protected String retAgentPro1;

	
	/** Presentation only field for property retAgentRole1. */
	protected String retAgentRole1;

	
	/** Presentation only field for property retAmount1. */
	protected Double retAmount1;

	
	/** Presentation only field for property retJournalInd1. */
	protected String retJournalInd1;

	
	/** Presentation only field for property retAgentID2. */
	protected String retAgentID2;

	
	/** Presentation only field for property retAgentPro2. */
	protected String retAgentPro2;

	
	/** Presentation only field for property retAgentRole2. */
	protected String retAgentRole2;

	
	/** Presentation only field for property retAmount2. */
	protected Double retAmount2;

	
	/** Presentation only field for property retJournalInd2. */
	protected String retJournalInd2;

	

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
		

		
		// Presentation only default values
		trxCode = SelectHelper.getDefaultValue(getUserContext(), "AAPayTrx");
		productCode = SelectHelper.getDefaultValue(getUserContext(), "ProductCode");
		policyStatus = SelectHelper.getDefaultValue(getUserContext(), "PolicyStatus");
		systemSorceCode = SelectHelper.getDefaultValue(getUserContext(), "SystemSourceCode");
		premiumCategory = SelectHelper.getDefaultValue(getUserContext(), "PremiumCategory");
		ten35Indicator = SelectHelper.getDefaultValue(getUserContext(), "Indicator1035");
		premiumClassCode = SelectHelper.getDefaultValue(getUserContext(), "PREMIUM_CLASS_CODE");
		groupProcessInd = SelectHelper.getDefaultValue(getUserContext(), "GroupProcessIndicator");
		setInitialized(true);	
	}


	/**
	 * Returns the list of NatrxModel objects. 
	 * @return the list of NatrxModel objects. 
	 */
	public List getNatrxModel() {
		return natrxModel;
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
	 * Returns the SelectRow presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SelectRow presentation only field.
	 * @see #setSelectRow
	 */
	public String getSelectRow()
	{
		return selectRow;
	}
		
	/**
	 * Sets the SelectRow presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SelectRow presentation only field.
	 * @see #getSelectRow
	 */
	public void setSelectRow(String value) {
		selectRow = value;
	}

	/**
	 * Returns the CyclNo presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CyclNo presentation only field.
	 * @see #setCyclNo
	 */
	public String getCyclNo()
	{
		return cyclNo;
	}
		
	/**
	 * Sets the CyclNo presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CyclNo presentation only field.
	 * @see #getCyclNo
	 */
	public void setCyclNo(String value) {
		cyclNo = value;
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
	 * Returns the PolicyNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PolicyNumber presentation only field.
	 * @see #setPolicyNumber
	 */
	public String getPolicyNumber()
	{
		return policyNumber;
	}
		
	/**
	 * Sets the PolicyNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PolicyNumber presentation only field.
	 * @see #getPolicyNumber
	 */
	public void setPolicyNumber(String value) {
		policyNumber = value;
	}

	/**
	 * Returns the TrxCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TrxCode presentation only field.
	 * @see #setTrxCode
	 */
	public String getTrxCode()
	{
		return trxCode;
	}
		
	/**
	 * Sets the TrxCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TrxCode presentation only field.
	 * @see #getTrxCode
	 */
	public void setTrxCode(String value) {
		trxCode = value;
	}

	/**
	 * Returns the ReversalCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReversalCode presentation only field.
	 * @see #setReversalCode
	 */
	public boolean getReversalCode()
	{
		return reversalCode;
	}
		
	/**
	 * Sets the ReversalCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReversalCode presentation only field.
	 * @see #getReversalCode
	 */
	public void setReversalCode(boolean value) {
		reversalCode = value;
	}

	/**
	 * Returns the InitialPayInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the InitialPayInd presentation only field.
	 * @see #setInitialPayInd
	 */
	public boolean getInitialPayInd()
	{
		return initialPayInd;
	}
		
	/**
	 * Sets the InitialPayInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the InitialPayInd presentation only field.
	 * @see #getInitialPayInd
	 */
	public void setInitialPayInd(boolean value) {
		initialPayInd = value;
	}

	/**
	 * Returns the TrxAmount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TrxAmount presentation only field.
	 * @see #setTrxAmount
	 */
	public Double getTrxAmount()
	{
		return trxAmount;
	}
		
	/**
	 * Sets the TrxAmount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TrxAmount presentation only field.
	 * @see #getTrxAmount
	 */
	public void setTrxAmount(Double value) {
		trxAmount = value;
	}

	/**
	 * Returns the BasisAmount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the BasisAmount presentation only field.
	 * @see #setBasisAmount
	 */
	public Double getBasisAmount()
	{
		return basisAmount;
	}
		
	/**
	 * Sets the BasisAmount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the BasisAmount presentation only field.
	 * @see #getBasisAmount
	 */
	public void setBasisAmount(Double value) {
		basisAmount = value;
	}

	/**
	 * Returns the ContraPremiumInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ContraPremiumInd presentation only field.
	 * @see #setContraPremiumInd
	 */
	public boolean getContraPremiumInd()
	{
		return contraPremiumInd;
	}
		
	/**
	 * Sets the ContraPremiumInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ContraPremiumInd presentation only field.
	 * @see #getContraPremiumInd
	 */
	public void setContraPremiumInd(boolean value) {
		contraPremiumInd = value;
	}

	/**
	 * Returns the CommissionInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommissionInd presentation only field.
	 * @see #setCommissionInd
	 */
	public boolean getCommissionInd()
	{
		return commissionInd;
	}
		
	/**
	 * Sets the CommissionInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommissionInd presentation only field.
	 * @see #getCommissionInd
	 */
	public void setCommissionInd(boolean value) {
		commissionInd = value;
	}

	/**
	 * Returns the EffectiveDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EffectiveDate presentation only field.
	 * @see #setEffectiveDate
	 */
	public Date getEffectiveDate()
	{
		return effectiveDate;
	}
		
	/**
	 * Sets the EffectiveDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EffectiveDate presentation only field.
	 * @see #getEffectiveDate
	 */
	public void setEffectiveDate(Date value) {
		effectiveDate = value;
	}

	/**
	 * Returns the ProcessDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProcessDate presentation only field.
	 * @see #setProcessDate
	 */
	public Date getProcessDate()
	{
		return processDate;
	}
		
	/**
	 * Sets the ProcessDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProcessDate presentation only field.
	 * @see #getProcessDate
	 */
	public void setProcessDate(Date value) {
		processDate = value;
	}

	/**
	 * Returns the PaidtoDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PaidtoDate presentation only field.
	 * @see #setPaidtoDate
	 */
	public Date getPaidtoDate()
	{
		return paidtoDate;
	}
		
	/**
	 * Sets the PaidtoDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PaidtoDate presentation only field.
	 * @see #getPaidtoDate
	 */
	public void setPaidtoDate(Date value) {
		paidtoDate = value;
	}

	/**
	 * Returns the PriorPaidtoDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PriorPaidtoDate presentation only field.
	 * @see #setPriorPaidtoDate
	 */
	public Date getPriorPaidtoDate()
	{
		return priorPaidtoDate;
	}
		
	/**
	 * Sets the PriorPaidtoDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PriorPaidtoDate presentation only field.
	 * @see #getPriorPaidtoDate
	 */
	public void setPriorPaidtoDate(Date value) {
		priorPaidtoDate = value;
	}

	/**
	 * Returns the ProductCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProductCode presentation only field.
	 * @see #setProductCode
	 */
	public String getProductCode()
	{
		return productCode;
	}
		
	/**
	 * Sets the ProductCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProductCode presentation only field.
	 * @see #getProductCode
	 */
	public void setProductCode(String value) {
		productCode = value;
	}

	/**
	 * Returns the CoverageQualifier presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CoverageQualifier presentation only field.
	 * @see #setCoverageQualifier
	 */
	public String getCoverageQualifier()
	{
		return coverageQualifier;
	}
		
	/**
	 * Sets the CoverageQualifier presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CoverageQualifier presentation only field.
	 * @see #getCoverageQualifier
	 */
	public void setCoverageQualifier(String value) {
		coverageQualifier = value;
	}

	/**
	 * Returns the InsuredLastName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the InsuredLastName presentation only field.
	 * @see #setInsuredLastName
	 */
	public String getInsuredLastName()
	{
		return insuredLastName;
	}
		
	/**
	 * Sets the InsuredLastName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the InsuredLastName presentation only field.
	 * @see #getInsuredLastName
	 */
	public void setInsuredLastName(String value) {
		insuredLastName = value;
	}

	/**
	 * Returns the PolicyStatus presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PolicyStatus presentation only field.
	 * @see #setPolicyStatus
	 */
	public String getPolicyStatus()
	{
		return policyStatus;
	}
		
	/**
	 * Sets the PolicyStatus presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PolicyStatus presentation only field.
	 * @see #getPolicyStatus
	 */
	public void setPolicyStatus(String value) {
		policyStatus = value;
	}

	/**
	 * Returns the OriginatorCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OriginatorCode presentation only field.
	 * @see #setOriginatorCode
	 */
	public String getOriginatorCode()
	{
		return originatorCode;
	}
		
	/**
	 * Sets the OriginatorCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OriginatorCode presentation only field.
	 * @see #getOriginatorCode
	 */
	public void setOriginatorCode(String value) {
		originatorCode = value;
	}

	/**
	 * Returns the SystemSorceCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SystemSorceCode presentation only field.
	 * @see #setSystemSorceCode
	 */
	public String getSystemSorceCode()
	{
		return systemSorceCode;
	}
		
	/**
	 * Sets the SystemSorceCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SystemSorceCode presentation only field.
	 * @see #getSystemSorceCode
	 */
	public void setSystemSorceCode(String value) {
		systemSorceCode = value;
	}

	/**
	 * Returns the PremiumCategory presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PremiumCategory presentation only field.
	 * @see #setPremiumCategory
	 */
	public String getPremiumCategory()
	{
		return premiumCategory;
	}
		
	/**
	 * Sets the PremiumCategory presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PremiumCategory presentation only field.
	 * @see #getPremiumCategory
	 */
	public void setPremiumCategory(String value) {
		premiumCategory = value;
	}

	/**
	 * Returns the Ten35Indicator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Ten35Indicator presentation only field.
	 * @see #setTen35Indicator
	 */
	public String getTen35Indicator()
	{
		return ten35Indicator;
	}
		
	/**
	 * Sets the Ten35Indicator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Ten35Indicator presentation only field.
	 * @see #getTen35Indicator
	 */
	public void setTen35Indicator(String value) {
		ten35Indicator = value;
	}

	/**
	 * Returns the DurationAdj presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DurationAdj presentation only field.
	 * @see #setDurationAdj
	 */
	public Long getDurationAdj()
	{
		return durationAdj;
	}
		
	/**
	 * Sets the DurationAdj presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DurationAdj presentation only field.
	 * @see #getDurationAdj
	 */
	public void setDurationAdj(Long value) {
		durationAdj = value;
	}

	/**
	 * Returns the DurationOver presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DurationOver presentation only field.
	 * @see #setDurationOver
	 */
	public Long getDurationOver()
	{
		return durationOver;
	}
		
	/**
	 * Sets the DurationOver presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DurationOver presentation only field.
	 * @see #getDurationOver
	 */
	public void setDurationOver(Long value) {
		durationOver = value;
	}

	/**
	 * Returns the PercentOverInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PercentOverInd presentation only field.
	 * @see #setPercentOverInd
	 */
	public boolean getPercentOverInd()
	{
		return percentOverInd;
	}
		
	/**
	 * Sets the PercentOverInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PercentOverInd presentation only field.
	 * @see #getPercentOverInd
	 */
	public void setPercentOverInd(boolean value) {
		percentOverInd = value;
	}

	/**
	 * Returns the PercentOverride presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PercentOverride presentation only field.
	 * @see #setPercentOverride
	 */
	public Double getPercentOverride()
	{
		return percentOverride;
	}
		
	/**
	 * Sets the PercentOverride presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PercentOverride presentation only field.
	 * @see #getPercentOverride
	 */
	public void setPercentOverride(Double value) {
		percentOverride = value;
	}

	/**
	 * Returns the FundNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FundNumber presentation only field.
	 * @see #setFundNumber
	 */
	public String getFundNumber()
	{
		return fundNumber;
	}
		
	/**
	 * Sets the FundNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FundNumber presentation only field.
	 * @see #getFundNumber
	 */
	public void setFundNumber(String value) {
		fundNumber = value;
	}

	/**
	 * Returns the ConfirmationIdInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ConfirmationIdInd presentation only field.
	 * @see #setConfirmationIdInd
	 */
	public boolean getConfirmationIdInd()
	{
		return confirmationIdInd;
	}
		
	/**
	 * Sets the ConfirmationIdInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ConfirmationIdInd presentation only field.
	 * @see #getConfirmationIdInd
	 */
	public void setConfirmationIdInd(boolean value) {
		confirmationIdInd = value;
	}

	/**
	 * Returns the ConfirmationId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ConfirmationId presentation only field.
	 * @see #setConfirmationId
	 */
	public String getConfirmationId()
	{
		return confirmationId;
	}
		
	/**
	 * Sets the ConfirmationId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ConfirmationId presentation only field.
	 * @see #getConfirmationId
	 */
	public void setConfirmationId(String value) {
		confirmationId = value;
	}

	/**
	 * Returns the PremiumClassCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PremiumClassCode presentation only field.
	 * @see #setPremiumClassCode
	 */
	public String getPremiumClassCode()
	{
		return premiumClassCode;
	}
		
	/**
	 * Sets the PremiumClassCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PremiumClassCode presentation only field.
	 * @see #getPremiumClassCode
	 */
	public void setPremiumClassCode(String value) {
		premiumClassCode = value;
	}

	/**
	 * Returns the GroupProcessInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the GroupProcessInd presentation only field.
	 * @see #setGroupProcessInd
	 */
	public String getGroupProcessInd()
	{
		return groupProcessInd;
	}
		
	/**
	 * Sets the GroupProcessInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the GroupProcessInd presentation only field.
	 * @see #getGroupProcessInd
	 */
	public void setGroupProcessInd(String value) {
		groupProcessInd = value;
	}

	/**
	 * Returns the OrigProcessDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OrigProcessDate presentation only field.
	 * @see #setOrigProcessDate
	 */
	public Date getOrigProcessDate()
	{
		return origProcessDate;
	}
		
	/**
	 * Sets the OrigProcessDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OrigProcessDate presentation only field.
	 * @see #getOrigProcessDate
	 */
	public void setOrigProcessDate(Date value) {
		origProcessDate = value;
	}

	/**
	 * Returns the CommRteVarCodeA presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommRteVarCodeA presentation only field.
	 * @see #setCommRteVarCodeA
	 */
	public String getCommRteVarCodeA()
	{
		return commRteVarCodeA;
	}
		
	/**
	 * Sets the CommRteVarCodeA presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommRteVarCodeA presentation only field.
	 * @see #getCommRteVarCodeA
	 */
	public void setCommRteVarCodeA(String value) {
		commRteVarCodeA = value;
	}

	/**
	 * Returns the CommRteVarCodeB presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommRteVarCodeB presentation only field.
	 * @see #setCommRteVarCodeB
	 */
	public String getCommRteVarCodeB()
	{
		return commRteVarCodeB;
	}
		
	/**
	 * Sets the CommRteVarCodeB presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommRteVarCodeB presentation only field.
	 * @see #getCommRteVarCodeB
	 */
	public void setCommRteVarCodeB(String value) {
		commRteVarCodeB = value;
	}

	/**
	 * Returns the CommRteVarCodeC presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommRteVarCodeC presentation only field.
	 * @see #setCommRteVarCodeC
	 */
	public String getCommRteVarCodeC()
	{
		return commRteVarCodeC;
	}
		
	/**
	 * Sets the CommRteVarCodeC presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommRteVarCodeC presentation only field.
	 * @see #getCommRteVarCodeC
	 */
	public void setCommRteVarCodeC(String value) {
		commRteVarCodeC = value;
	}

	/**
	 * Returns the RetAgentID1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RetAgentID1 presentation only field.
	 * @see #setRetAgentID1
	 */
	public String getRetAgentID1()
	{
		return retAgentID1;
	}
		
	/**
	 * Sets the RetAgentID1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RetAgentID1 presentation only field.
	 * @see #getRetAgentID1
	 */
	public void setRetAgentID1(String value) {
		retAgentID1 = value;
	}

	/**
	 * Returns the RetAgentPro1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RetAgentPro1 presentation only field.
	 * @see #setRetAgentPro1
	 */
	public String getRetAgentPro1()
	{
		return retAgentPro1;
	}
		
	/**
	 * Sets the RetAgentPro1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RetAgentPro1 presentation only field.
	 * @see #getRetAgentPro1
	 */
	public void setRetAgentPro1(String value) {
		retAgentPro1 = value;
	}

	/**
	 * Returns the RetAgentRole1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RetAgentRole1 presentation only field.
	 * @see #setRetAgentRole1
	 */
	public String getRetAgentRole1()
	{
		return retAgentRole1;
	}
		
	/**
	 * Sets the RetAgentRole1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RetAgentRole1 presentation only field.
	 * @see #getRetAgentRole1
	 */
	public void setRetAgentRole1(String value) {
		retAgentRole1 = value;
	}

	/**
	 * Returns the RetAmount1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RetAmount1 presentation only field.
	 * @see #setRetAmount1
	 */
	public Double getRetAmount1()
	{
		return retAmount1;
	}
		
	/**
	 * Sets the RetAmount1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RetAmount1 presentation only field.
	 * @see #getRetAmount1
	 */
	public void setRetAmount1(Double value) {
		retAmount1 = value;
	}

	/**
	 * Returns the RetJournalInd1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RetJournalInd1 presentation only field.
	 * @see #setRetJournalInd1
	 */
	public String getRetJournalInd1()
	{
		return retJournalInd1;
	}
		
	/**
	 * Sets the RetJournalInd1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RetJournalInd1 presentation only field.
	 * @see #getRetJournalInd1
	 */
	public void setRetJournalInd1(String value) {
		retJournalInd1 = value;
	}

	/**
	 * Returns the RetAgentID2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RetAgentID2 presentation only field.
	 * @see #setRetAgentID2
	 */
	public String getRetAgentID2()
	{
		return retAgentID2;
	}
		
	/**
	 * Sets the RetAgentID2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RetAgentID2 presentation only field.
	 * @see #getRetAgentID2
	 */
	public void setRetAgentID2(String value) {
		retAgentID2 = value;
	}

	/**
	 * Returns the RetAgentPro2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RetAgentPro2 presentation only field.
	 * @see #setRetAgentPro2
	 */
	public String getRetAgentPro2()
	{
		return retAgentPro2;
	}
		
	/**
	 * Sets the RetAgentPro2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RetAgentPro2 presentation only field.
	 * @see #getRetAgentPro2
	 */
	public void setRetAgentPro2(String value) {
		retAgentPro2 = value;
	}

	/**
	 * Returns the RetAgentRole2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RetAgentRole2 presentation only field.
	 * @see #setRetAgentRole2
	 */
	public String getRetAgentRole2()
	{
		return retAgentRole2;
	}
		
	/**
	 * Sets the RetAgentRole2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RetAgentRole2 presentation only field.
	 * @see #getRetAgentRole2
	 */
	public void setRetAgentRole2(String value) {
		retAgentRole2 = value;
	}

	/**
	 * Returns the RetAmount2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RetAmount2 presentation only field.
	 * @see #setRetAmount2
	 */
	public Double getRetAmount2()
	{
		return retAmount2;
	}
		
	/**
	 * Sets the RetAmount2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RetAmount2 presentation only field.
	 * @see #getRetAmount2
	 */
	public void setRetAmount2(Double value) {
		retAmount2 = value;
	}

	/**
	 * Returns the RetJournalInd2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RetJournalInd2 presentation only field.
	 * @see #setRetJournalInd2
	 */
	public String getRetJournalInd2()
	{
		return retJournalInd2;
	}
		
	/**
	 * Sets the RetJournalInd2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RetJournalInd2 presentation only field.
	 * @see #getRetJournalInd2
	 */
	public void setRetJournalInd2(String value) {
		retJournalInd2 = value;
	}



    /**
	 * Returns the JSF UI component for the NatrxModel table.
	 * @return the JSF UI component for the NatrxModel table.
	 */
	public CustomHtmlDataTable getNatrxModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:NatrxModel"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getNatrxModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	/**
	 * Selected rows for natrxModel table.
	 */
	private String natrxModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the NatrxModel table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setNatrxModelSelectedRows
	 */
		public String getNatrxModelSelectedRows() {
		return natrxModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void natrxModelClearSelectedRows(ActionEvent e) {
		//natrxModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the NatrxModel table. 
	 * @param value the new selected rows.
	 * @see #getNatrxModelSelectedRows
	 */
	public void setNatrxModelSelectedRows(String value) {
		natrxModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table natrxModel.
	 * @return the selected object from table natrxModel.
	 */
	protected NatrxModel getNatrxModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getNatrxModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (NatrxModel) natrxModelTableModel.get(Integer.parseInt(rowIndex));
	}

	private int natrxModelDataScrollerPage = 1;
    
    public int getNatrxModelDataScrollerPage() {
    	return natrxModelDataScrollerPage;
    }
    
    public void setNatrxModelDataScrollerPage(int page) {
    	this.natrxModelDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void natrxModelDataClearSelectedPage() {
    	natrxModelDataScrollerPage = 1;
    }
    
    /**
     *	Set the NatrxModelDataScroller to the last page.
     */
    public void setNatrxModelDataScrollerToLastPage()
    {
    	getNatrxModelTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportNatrxModelData()
	{
		return "";
	}



	
	/**
	 * Sorter for natrxModel table.
	 */
	protected SortHelper natrxModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the NatrxModel table.
	 * @return the SortHelper object for the NatrxModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getNatrxModelSorter() {
		return natrxModelSorter;
	}
	
    /**
	 * Data model for natrxModel table.
	 */
	protected List natrxModelTableModel = null;

    /**
	 * Returns the data model for the natrxModel table.
	 * @return the data model for the natrxModel table.
	 */
	public List getNatrxModelTableModel()
	{	
		List valuesBO = getNatrxModel();

		// Build a new list so sorting doesn't affect business object.
		natrxModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			natrxModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		natrxModelSorter.sort(natrxModelTableModel);

		return natrxModelTableModel;
	}
	

	/**
	 * Build list of choices for trxCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getTrxCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "AAPayTrx");
	}
	/**
	 * Build list of choices for productCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProductCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ProductCode");
	}
	/**
	 * Build list of choices for policyStatus.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPolicyStatusOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PolicyStatus");
	}
	/**
	 * Build list of choices for systemSorceCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getSystemSorceCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "SystemSourceCode");
	}
	/**
	 * Build list of choices for premiumCategory.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPremiumCategoryOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PremiumCategory");
	}
	/**
	 * Build list of choices for ten35Indicator.
	 * @return the list of choices.
	 */
	public List<SelectItem> getTen35IndicatorOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "Indicator1035");
	}
	/**
	 * Build list of choices for premiumClassCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPremiumClassCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PREMIUM_CLASS_CODE");
	}
	/**
	 * Build list of choices for groupProcessInd.
	 * @return the list of choices.
	 */
	public List<SelectItem> getGroupProcessIndOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "GroupProcessIndicator");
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