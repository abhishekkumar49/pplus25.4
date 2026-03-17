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
import com.csc.fsg.life.aa.arch.bo.EatrxModel;
import com.csc.fsg.life.aa.arch.bo.EatrxAgtModel;




/**
 * Basic backing bean for the PolicyAdd event.
 */
@SuppressWarnings("unused")
public class PolicyAddBackingBean 
    extends AaBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "PolicyAdd";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "";
	
	/** List supporting table for object EatrxModel. */
	protected List eatrxModel = new ArrayList();

	/** Presentation only field for property operation. */
	protected String operation;

	
	/** Presentation only field for property selectRow. */
	protected String selectRow;

	
	/** Presentation only field for property isIssueStateChanged. */
	protected boolean isIssueStateChanged;

	
	/** Presentation only field for property cyclNo. */
	protected String cyclNo;

	
	/** Presentation only field for property companyCode. */
	protected String companyCode;

	
	/** Presentation only field for property StatutoryCompanyCode. */
	protected String StatutoryCompanyCode;

	
	/** Presentation only field for property policyNumber. */
	protected String policyNumber;

	
	/** Presentation only field for property trxCode. */
	protected String trxCode;

	
	/** Presentation only field for property adminCompanyCd. */
	protected String adminCompanyCd;

	
	/** Presentation only field for property planCode. */
	protected String planCode;

	
	/** Presentation only field for property issueState. */
	protected String issueState;

	
	/** Presentation only field for property applicationState. */
	protected String applicationState;

	
	/** Presentation only field for property residentState. */
	protected String residentState;

	
	/** Presentation only field for property deliveryState. */
	protected String deliveryState;

	
	/** Presentation only field for property issueCounty. */
	protected String issueCounty;

	
	/** Presentation only field for property effectiveDate. */
	protected Date effectiveDate;

	
	/** Presentation only field for property processDate. */
	protected Date processDate;

	
	/** Presentation only field for property issueDate. */
	protected Date issueDate;

	
	/** Presentation only field for property applicationDate. */
	protected Date applicationDate;

	
	/** Presentation only field for property hoRecivedDate. */
	protected Date hoRecivedDate;

	
	/** Presentation only field for property underAcceptDate. */
	protected Date underAcceptDate;

	
	/** Presentation only field for property productCode1. */
	protected String productCode1;

	
	/** Presentation only field for property coverageQualifier. */
	protected String coverageQualifier;

	
	/** Presentation only field for property issueAge. */
	protected Long issueAge;

	
	/** Presentation only field for property insuredSex. */
	protected String insuredSex;

	
	/** Presentation only field for property insuredLastName. */
	protected String insuredLastName;

	
	/** Presentation only field for property insuredDob. */
	protected Date insuredDob;

	
	/** Presentation only field for property lobCode. */
	protected String lobCode;

	
	/** Presentation only field for property originatorCode. */
	protected String originatorCode;

	
	/** Presentation only field for property servicingOffice. */
	protected String servicingOffice;

	
	/** Presentation only field for property serviceingProdId. */
	protected String serviceingProdId;

	
	/** Presentation only field for property serviceAgentpro. */
	protected String serviceAgentpro;

	
	/** Presentation only field for property trxAmt. */
	protected Double trxAmt;

	
	/** Presentation only field for property faceAmt. */
	protected Double faceAmt;

	
	/** Presentation only field for property modelPrem. */
	protected Double modelPrem;

	
	/** Presentation only field for property aap. */
	protected Double aap;

	
	/** Presentation only field for property systemSourceCode. */
	protected String systemSourceCode;

	
	/** Presentation only field for property participationCode. */
	protected String participationCode;

	
	/** Presentation only field for property qualificationCode. */
	protected String qualificationCode;

	
	/** Presentation only field for property pensionCode. */
	protected String pensionCode;

	
	/** Presentation only field for property policyStatus. */
	protected String policyStatus;

	
	/** Presentation only field for property commoptionCode. */
	protected String commoptionCode;

	
	/** Presentation only field for property premiumClassCode. */
	protected String premiumClassCode;

	
	/** Presentation only field for property billingFreq. */
	protected String billingFreq;

	
	/** Presentation only field for property billOptionCode. */
	protected String billOptionCode;

	
	/** Presentation only field for property groupIndCode. */
	protected String groupIndCode;

	
	/** Presentation only field for property groupProcessInd. */
	protected String groupProcessInd;

	
	/** Presentation only field for property advances. */
	protected boolean advances;

	
	/** Presentation only field for property specialCases. */
	protected boolean specialCases;

	
	/** Presentation only field for property jointPolicy. */
	protected boolean jointPolicy;

	
	/** Presentation only field for property targetPolicy. */
	protected String targetPolicy;

	
	/** Presentation only field for property billingCountNo. */
	protected String billingCountNo;

	
	/** Presentation only field for property adminPolicyNo. */
	protected String adminPolicyNo;

	
	/** Presentation only field for property confirmationIdind. */
	protected boolean confirmationIdind;

	
	/** Presentation only field for property confirmationIdName. */
	protected String confirmationIdName;

	
	/** Presentation only field for property signingAgt. */
	protected String signingAgt;

	
	/** Presentation only field for property planId. */
	protected String planId;

	
	/** Presentation only field for property planName. */
	protected String planName;

	
	/** Presentation only field for property planEffDate. */
	protected Date planEffDate;

	
	/** Presentation only field for property teamId. */
	protected String teamId;

	
	/** Presentation only field for property origProcessDate. */
	protected Date origProcessDate;

	
	/** Presentation only field for property prodRecAgentId1. */
	protected String prodRecAgentId1;

	
	/** Presentation only field for property prodRecAgentProfile1. */
	protected String prodRecAgentProfile1;

	
	/** Presentation only field for property commFirstYear1. */
	protected Double commFirstYear1;

	
	/** Presentation only field for property commSplitRen1. */
	protected Double commSplitRen1;

	
	/** Presentation only field for property prodFirstYear1. */
	protected Double prodFirstYear1;

	
	/** Presentation only field for property prodSplitRen1. */
	protected Double prodSplitRen1;

	
	/** Presentation only field for property prodRecAgentId2. */
	protected String prodRecAgentId2;

	
	/** Presentation only field for property prodRecAgentProfile2. */
	protected String prodRecAgentProfile2;

	
	/** Presentation only field for property commFirstYear2. */
	protected Double commFirstYear2;

	
	/** Presentation only field for property commSplitRen2. */
	protected Double commSplitRen2;

	
	/** Presentation only field for property prodFirstYear2. */
	protected Double prodFirstYear2;

	
	/** Presentation only field for property prodSplitRen2. */
	protected Double prodSplitRen2;

	
	/** Presentation only field for property prodRecAgentId3. */
	protected String prodRecAgentId3;

	
	/** Presentation only field for property prodRecAgentProfile3. */
	protected String prodRecAgentProfile3;

	
	/** Presentation only field for property commFirstYear3. */
	protected Double commFirstYear3;

	
	/** Presentation only field for property commSplitRen3. */
	protected Double commSplitRen3;

	
	/** Presentation only field for property prodFirstYear3. */
	protected Double prodFirstYear3;

	
	/** Presentation only field for property prodSplitRen3. */
	protected Double prodSplitRen3;

	
	/** Presentation only field for property prodRecAgentId4. */
	protected String prodRecAgentId4;

	
	/** Presentation only field for property prodRecAgentProfile4. */
	protected String prodRecAgentProfile4;

	
	/** Presentation only field for property commFirstYear4. */
	protected Double commFirstYear4;

	
	/** Presentation only field for property commSplitRen4. */
	protected Double commSplitRen4;

	
	/** Presentation only field for property prodFirstYear4. */
	protected Double prodFirstYear4;

	
	/** Presentation only field for property prodSplitRen4. */
	protected Double prodSplitRen4;

	
	/** Presentation only field for property prodRecAgentId5. */
	protected String prodRecAgentId5;

	
	/** Presentation only field for property prodRecAgentProfile5. */
	protected String prodRecAgentProfile5;

	
	/** Presentation only field for property commFirstYear5. */
	protected Double commFirstYear5;

	
	/** Presentation only field for property commSplitRen5. */
	protected Double commSplitRen5;

	
	/** Presentation only field for property prodFirstYear5. */
	protected Double prodFirstYear5;

	
	/** Presentation only field for property prodSplitRen5. */
	protected Double prodSplitRen5;

	
	/** Presentation only field for property prodRecAgentId6. */
	protected String prodRecAgentId6;

	
	/** Presentation only field for property prodRecAgentProfile6. */
	protected String prodRecAgentProfile6;

	
	/** Presentation only field for property commFirstYear6. */
	protected Double commFirstYear6;

	
	/** Presentation only field for property commSplitRen6. */
	protected Double commSplitRen6;

	
	/** Presentation only field for property prodFirstYear6. */
	protected Double prodFirstYear6;

	
	/** Presentation only field for property prodSplitRen6. */
	protected Double prodSplitRen6;

	
	/** Presentation only field for property prodRecAgentId7. */
	protected String prodRecAgentId7;

	
	/** Presentation only field for property prodRecAgentProfile7. */
	protected String prodRecAgentProfile7;

	
	/** Presentation only field for property commFirstYear7. */
	protected Double commFirstYear7;

	
	/** Presentation only field for property commSplitRen7. */
	protected Double commSplitRen7;

	
	/** Presentation only field for property prodFirstYear7. */
	protected Double prodFirstYear7;

	
	/** Presentation only field for property prodSplitRen7. */
	protected Double prodSplitRen7;

	
	/** Presentation only field for property prodRecAgentId8. */
	protected String prodRecAgentId8;

	
	/** Presentation only field for property prodRecAgentProfile8. */
	protected String prodRecAgentProfile8;

	
	/** Presentation only field for property commFirstYear8. */
	protected Double commFirstYear8;

	
	/** Presentation only field for property commSplitRen8. */
	protected Double commSplitRen8;

	
	/** Presentation only field for property prodFirstYear8. */
	protected Double prodFirstYear8;

	
	/** Presentation only field for property prodSplitRen8. */
	protected Double prodSplitRen8;

	
	/** Presentation only field for property prodRecAgentId9. */
	protected String prodRecAgentId9;

	
	/** Presentation only field for property prodRecAgentProfile9. */
	protected String prodRecAgentProfile9;

	
	/** Presentation only field for property commFirstYear9. */
	protected Double commFirstYear9;

	
	/** Presentation only field for property commSplitRen9. */
	protected Double commSplitRen9;

	
	/** Presentation only field for property prodFirstYear9. */
	protected Double prodFirstYear9;

	
	/** Presentation only field for property prodSplitRen9. */
	protected Double prodSplitRen9;

	
	/** Presentation only field for property prodRecAgentId10. */
	protected String prodRecAgentId10;

	
	/** Presentation only field for property prodRecAgentProfile10. */
	protected String prodRecAgentProfile10;

	
	/** Presentation only field for property commFirstYear10. */
	protected Double commFirstYear10;

	
	/** Presentation only field for property commSplitRen10. */
	protected Double commSplitRen10;

	
	/** Presentation only field for property prodFirstYear10. */
	protected Double prodFirstYear10;

	
	/** Presentation only field for property prodSplitRen10. */
	protected Double prodSplitRen10;

	
	/** Presentation only field for property prodRecCommSplit1st_Total. */
	protected Double prodRecCommSplit1st_Total;

	
	/** Presentation only field for property prodRecCommSplitRen_Total. */
	protected Double prodRecCommSplitRen_Total;

	
	/** Presentation only field for property prodRecProdSplit1st_Total. */
	protected Double prodRecProdSplit1st_Total;

	
	/** Presentation only field for property prodRecProdSplitRen_Total. */
	protected Double prodRecProdSplitRen_Total;

	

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
		trxCode = SelectHelper.getDefaultValue(getUserContext(), "AAPolAddTrx");
		adminCompanyCd = SelectHelper.getDefaultValue(getUserContext(), "AdminCompCode");
		issueState = SelectHelper.getDefaultValue(getUserContext(), "StateCode ");
		applicationState = SelectHelper.getDefaultValue(getUserContext(), "StateCode");
		residentState = SelectHelper.getDefaultValue(getUserContext(), "StateCode");
		deliveryState = SelectHelper.getDefaultValue(getUserContext(), "StateCode");
		issueCounty = SelectHelper.getDefaultValue(getUserContext(), "IssueCounty");
		productCode1 = SelectHelper.getDefaultValue(getUserContext(), "ProductCode");
		systemSourceCode = SelectHelper.getDefaultValue(getUserContext(), "SystemSourceCode");
		participationCode = SelectHelper.getDefaultValue(getUserContext(), "ParticipationCode");
		qualificationCode = SelectHelper.getDefaultValue(getUserContext(), "QualificationCode");
		pensionCode = SelectHelper.getDefaultValue(getUserContext(), "PensionCode");
		policyStatus = SelectHelper.getDefaultValue(getUserContext(), "PolicyStatus");
		premiumClassCode = SelectHelper.getDefaultValue(getUserContext(), "PREMIUM_CLASS_CODE");
		billingFreq = SelectHelper.getDefaultValue(getUserContext(), "BillingFrequency");
		billOptionCode = SelectHelper.getDefaultValue(getUserContext(), "BillOptionCode");
		groupIndCode = SelectHelper.getDefaultValue(getUserContext(), "GroupIndividualCode");
		groupProcessInd = SelectHelper.getDefaultValue(getUserContext(), "GroupProcessIndicator");
		targetPolicy = SelectHelper.getDefaultValue(getUserContext(), "TargetPolicy");
		setInitialized(true);	
	}


	/**
	 * Returns the list of EatrxModel objects. 
	 * @return the list of EatrxModel objects. 
	 */
	public List getEatrxModel() {
		return eatrxModel;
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
	 * Returns the IsIssueStateChanged presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IsIssueStateChanged presentation only field.
	 * @see #setIsIssueStateChanged
	 */
	public boolean getIsIssueStateChanged()
	{
		return isIssueStateChanged;
	}
		
	/**
	 * Sets the IsIssueStateChanged presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IsIssueStateChanged presentation only field.
	 * @see #getIsIssueStateChanged
	 */
	public void setIsIssueStateChanged(boolean value) {
		isIssueStateChanged = value;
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
	 * Returns the StatutoryCompanyCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the StatutoryCompanyCode presentation only field.
	 * @see #setStatutoryCompanyCode
	 */
	public String getStatutoryCompanyCode()
	{
		return StatutoryCompanyCode;
	}
		
	/**
	 * Sets the StatutoryCompanyCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the StatutoryCompanyCode presentation only field.
	 * @see #getStatutoryCompanyCode
	 */
	public void setStatutoryCompanyCode(String value) {
		StatutoryCompanyCode = value;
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
	 * Returns the AdminCompanyCd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AdminCompanyCd presentation only field.
	 * @see #setAdminCompanyCd
	 */
	public String getAdminCompanyCd()
	{
		return adminCompanyCd;
	}
		
	/**
	 * Sets the AdminCompanyCd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AdminCompanyCd presentation only field.
	 * @see #getAdminCompanyCd
	 */
	public void setAdminCompanyCd(String value) {
		adminCompanyCd = value;
	}

	/**
	 * Returns the PlanCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PlanCode presentation only field.
	 * @see #setPlanCode
	 */
	public String getPlanCode()
	{
		return planCode;
	}
		
	/**
	 * Sets the PlanCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PlanCode presentation only field.
	 * @see #getPlanCode
	 */
	public void setPlanCode(String value) {
		planCode = value;
	}

	/**
	 * Returns the IssueState presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IssueState presentation only field.
	 * @see #setIssueState
	 */
	public String getIssueState()
	{
		return issueState;
	}
		
	/**
	 * Sets the IssueState presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IssueState presentation only field.
	 * @see #getIssueState
	 */
	public void setIssueState(String value) {
		issueState = value;
	}

	/**
	 * Returns the ApplicationState presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ApplicationState presentation only field.
	 * @see #setApplicationState
	 */
	public String getApplicationState()
	{
		return applicationState;
	}
		
	/**
	 * Sets the ApplicationState presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ApplicationState presentation only field.
	 * @see #getApplicationState
	 */
	public void setApplicationState(String value) {
		applicationState = value;
	}

	/**
	 * Returns the ResidentState presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ResidentState presentation only field.
	 * @see #setResidentState
	 */
	public String getResidentState()
	{
		return residentState;
	}
		
	/**
	 * Sets the ResidentState presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ResidentState presentation only field.
	 * @see #getResidentState
	 */
	public void setResidentState(String value) {
		residentState = value;
	}

	/**
	 * Returns the DeliveryState presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DeliveryState presentation only field.
	 * @see #setDeliveryState
	 */
	public String getDeliveryState()
	{
		return deliveryState;
	}
		
	/**
	 * Sets the DeliveryState presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DeliveryState presentation only field.
	 * @see #getDeliveryState
	 */
	public void setDeliveryState(String value) {
		deliveryState = value;
	}

	/**
	 * Returns the IssueCounty presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IssueCounty presentation only field.
	 * @see #setIssueCounty
	 */
	public String getIssueCounty()
	{
		return issueCounty;
	}
		
	/**
	 * Sets the IssueCounty presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IssueCounty presentation only field.
	 * @see #getIssueCounty
	 */
	public void setIssueCounty(String value) {
		issueCounty = value;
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
	 * Returns the IssueDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IssueDate presentation only field.
	 * @see #setIssueDate
	 */
	public Date getIssueDate()
	{
		return issueDate;
	}
		
	/**
	 * Sets the IssueDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IssueDate presentation only field.
	 * @see #getIssueDate
	 */
	public void setIssueDate(Date value) {
		issueDate = value;
	}

	/**
	 * Returns the ApplicationDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ApplicationDate presentation only field.
	 * @see #setApplicationDate
	 */
	public Date getApplicationDate()
	{
		return applicationDate;
	}
		
	/**
	 * Sets the ApplicationDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ApplicationDate presentation only field.
	 * @see #getApplicationDate
	 */
	public void setApplicationDate(Date value) {
		applicationDate = value;
	}

	/**
	 * Returns the HoRecivedDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the HoRecivedDate presentation only field.
	 * @see #setHoRecivedDate
	 */
	public Date getHoRecivedDate()
	{
		return hoRecivedDate;
	}
		
	/**
	 * Sets the HoRecivedDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the HoRecivedDate presentation only field.
	 * @see #getHoRecivedDate
	 */
	public void setHoRecivedDate(Date value) {
		hoRecivedDate = value;
	}

	/**
	 * Returns the UnderAcceptDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the UnderAcceptDate presentation only field.
	 * @see #setUnderAcceptDate
	 */
	public Date getUnderAcceptDate()
	{
		return underAcceptDate;
	}
		
	/**
	 * Sets the UnderAcceptDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the UnderAcceptDate presentation only field.
	 * @see #getUnderAcceptDate
	 */
	public void setUnderAcceptDate(Date value) {
		underAcceptDate = value;
	}

	/**
	 * Returns the ProductCode1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProductCode1 presentation only field.
	 * @see #setProductCode1
	 */
	public String getProductCode1()
	{
		return productCode1;
	}
		
	/**
	 * Sets the ProductCode1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProductCode1 presentation only field.
	 * @see #getProductCode1
	 */
	public void setProductCode1(String value) {
		productCode1 = value;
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
	 * Returns the IssueAge presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IssueAge presentation only field.
	 * @see #setIssueAge
	 */
	public Long getIssueAge()
	{
		return issueAge;
	}
		
	/**
	 * Sets the IssueAge presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IssueAge presentation only field.
	 * @see #getIssueAge
	 */
	public void setIssueAge(Long value) {
		issueAge = value;
	}

	/**
	 * Returns the InsuredSex presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the InsuredSex presentation only field.
	 * @see #setInsuredSex
	 */
	public String getInsuredSex()
	{
		return insuredSex;
	}
		
	/**
	 * Sets the InsuredSex presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the InsuredSex presentation only field.
	 * @see #getInsuredSex
	 */
	public void setInsuredSex(String value) {
		insuredSex = value;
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
	 * Returns the InsuredDob presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the InsuredDob presentation only field.
	 * @see #setInsuredDob
	 */
	public Date getInsuredDob()
	{
		return insuredDob;
	}
		
	/**
	 * Sets the InsuredDob presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the InsuredDob presentation only field.
	 * @see #getInsuredDob
	 */
	public void setInsuredDob(Date value) {
		insuredDob = value;
	}

	/**
	 * Returns the LobCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LobCode presentation only field.
	 * @see #setLobCode
	 */
	public String getLobCode()
	{
		return lobCode;
	}
		
	/**
	 * Sets the LobCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LobCode presentation only field.
	 * @see #getLobCode
	 */
	public void setLobCode(String value) {
		lobCode = value;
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
	 * Returns the ServicingOffice presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ServicingOffice presentation only field.
	 * @see #setServicingOffice
	 */
	public String getServicingOffice()
	{
		return servicingOffice;
	}
		
	/**
	 * Sets the ServicingOffice presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ServicingOffice presentation only field.
	 * @see #getServicingOffice
	 */
	public void setServicingOffice(String value) {
		servicingOffice = value;
	}

	/**
	 * Returns the ServiceingProdId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ServiceingProdId presentation only field.
	 * @see #setServiceingProdId
	 */
	public String getServiceingProdId()
	{
		return serviceingProdId;
	}
		
	/**
	 * Sets the ServiceingProdId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ServiceingProdId presentation only field.
	 * @see #getServiceingProdId
	 */
	public void setServiceingProdId(String value) {
		serviceingProdId = value;
	}

	/**
	 * Returns the ServiceAgentpro presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ServiceAgentpro presentation only field.
	 * @see #setServiceAgentpro
	 */
	public String getServiceAgentpro()
	{
		return serviceAgentpro;
	}
		
	/**
	 * Sets the ServiceAgentpro presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ServiceAgentpro presentation only field.
	 * @see #getServiceAgentpro
	 */
	public void setServiceAgentpro(String value) {
		serviceAgentpro = value;
	}

	/**
	 * Returns the TrxAmt presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TrxAmt presentation only field.
	 * @see #setTrxAmt
	 */
	public Double getTrxAmt()
	{
		return trxAmt;
	}
		
	/**
	 * Sets the TrxAmt presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TrxAmt presentation only field.
	 * @see #getTrxAmt
	 */
	public void setTrxAmt(Double value) {
		trxAmt = value;
	}

	/**
	 * Returns the FaceAmt presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FaceAmt presentation only field.
	 * @see #setFaceAmt
	 */
	public Double getFaceAmt()
	{
		return faceAmt;
	}
		
	/**
	 * Sets the FaceAmt presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FaceAmt presentation only field.
	 * @see #getFaceAmt
	 */
	public void setFaceAmt(Double value) {
		faceAmt = value;
	}

	/**
	 * Returns the ModelPrem presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ModelPrem presentation only field.
	 * @see #setModelPrem
	 */
	public Double getModelPrem()
	{
		return modelPrem;
	}
		
	/**
	 * Sets the ModelPrem presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ModelPrem presentation only field.
	 * @see #getModelPrem
	 */
	public void setModelPrem(Double value) {
		modelPrem = value;
	}

	/**
	 * Returns the Aap presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Aap presentation only field.
	 * @see #setAap
	 */
	public Double getAap()
	{
		return aap;
	}
		
	/**
	 * Sets the Aap presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Aap presentation only field.
	 * @see #getAap
	 */
	public void setAap(Double value) {
		aap = value;
	}

	/**
	 * Returns the SystemSourceCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SystemSourceCode presentation only field.
	 * @see #setSystemSourceCode
	 */
	public String getSystemSourceCode()
	{
		return systemSourceCode;
	}
		
	/**
	 * Sets the SystemSourceCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SystemSourceCode presentation only field.
	 * @see #getSystemSourceCode
	 */
	public void setSystemSourceCode(String value) {
		systemSourceCode = value;
	}

	/**
	 * Returns the ParticipationCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ParticipationCode presentation only field.
	 * @see #setParticipationCode
	 */
	public String getParticipationCode()
	{
		return participationCode;
	}
		
	/**
	 * Sets the ParticipationCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ParticipationCode presentation only field.
	 * @see #getParticipationCode
	 */
	public void setParticipationCode(String value) {
		participationCode = value;
	}

	/**
	 * Returns the QualificationCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the QualificationCode presentation only field.
	 * @see #setQualificationCode
	 */
	public String getQualificationCode()
	{
		return qualificationCode;
	}
		
	/**
	 * Sets the QualificationCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the QualificationCode presentation only field.
	 * @see #getQualificationCode
	 */
	public void setQualificationCode(String value) {
		qualificationCode = value;
	}

	/**
	 * Returns the PensionCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PensionCode presentation only field.
	 * @see #setPensionCode
	 */
	public String getPensionCode()
	{
		return pensionCode;
	}
		
	/**
	 * Sets the PensionCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PensionCode presentation only field.
	 * @see #getPensionCode
	 */
	public void setPensionCode(String value) {
		pensionCode = value;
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
	 * Returns the CommoptionCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommoptionCode presentation only field.
	 * @see #setCommoptionCode
	 */
	public String getCommoptionCode()
	{
		return commoptionCode;
	}
		
	/**
	 * Sets the CommoptionCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommoptionCode presentation only field.
	 * @see #getCommoptionCode
	 */
	public void setCommoptionCode(String value) {
		commoptionCode = value;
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
	 * Returns the BillingFreq presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the BillingFreq presentation only field.
	 * @see #setBillingFreq
	 */
	public String getBillingFreq()
	{
		return billingFreq;
	}
		
	/**
	 * Sets the BillingFreq presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the BillingFreq presentation only field.
	 * @see #getBillingFreq
	 */
	public void setBillingFreq(String value) {
		billingFreq = value;
	}

	/**
	 * Returns the BillOptionCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the BillOptionCode presentation only field.
	 * @see #setBillOptionCode
	 */
	public String getBillOptionCode()
	{
		return billOptionCode;
	}
		
	/**
	 * Sets the BillOptionCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the BillOptionCode presentation only field.
	 * @see #getBillOptionCode
	 */
	public void setBillOptionCode(String value) {
		billOptionCode = value;
	}

	/**
	 * Returns the GroupIndCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the GroupIndCode presentation only field.
	 * @see #setGroupIndCode
	 */
	public String getGroupIndCode()
	{
		return groupIndCode;
	}
		
	/**
	 * Sets the GroupIndCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the GroupIndCode presentation only field.
	 * @see #getGroupIndCode
	 */
	public void setGroupIndCode(String value) {
		groupIndCode = value;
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
	 * Returns the Advances presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Advances presentation only field.
	 * @see #setAdvances
	 */
	public boolean getAdvances()
	{
		return advances;
	}
		
	/**
	 * Sets the Advances presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Advances presentation only field.
	 * @see #getAdvances
	 */
	public void setAdvances(boolean value) {
		advances = value;
	}

	/**
	 * Returns the SpecialCases presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SpecialCases presentation only field.
	 * @see #setSpecialCases
	 */
	public boolean getSpecialCases()
	{
		return specialCases;
	}
		
	/**
	 * Sets the SpecialCases presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SpecialCases presentation only field.
	 * @see #getSpecialCases
	 */
	public void setSpecialCases(boolean value) {
		specialCases = value;
	}

	/**
	 * Returns the JointPolicy presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the JointPolicy presentation only field.
	 * @see #setJointPolicy
	 */
	public boolean getJointPolicy()
	{
		return jointPolicy;
	}
		
	/**
	 * Sets the JointPolicy presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the JointPolicy presentation only field.
	 * @see #getJointPolicy
	 */
	public void setJointPolicy(boolean value) {
		jointPolicy = value;
	}

	/**
	 * Returns the TargetPolicy presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TargetPolicy presentation only field.
	 * @see #setTargetPolicy
	 */
	public String getTargetPolicy()
	{
		return targetPolicy;
	}
		
	/**
	 * Sets the TargetPolicy presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TargetPolicy presentation only field.
	 * @see #getTargetPolicy
	 */
	public void setTargetPolicy(String value) {
		targetPolicy = value;
	}

	/**
	 * Returns the BillingCountNo presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the BillingCountNo presentation only field.
	 * @see #setBillingCountNo
	 */
	public String getBillingCountNo()
	{
		return billingCountNo;
	}
		
	/**
	 * Sets the BillingCountNo presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the BillingCountNo presentation only field.
	 * @see #getBillingCountNo
	 */
	public void setBillingCountNo(String value) {
		billingCountNo = value;
	}

	/**
	 * Returns the AdminPolicyNo presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AdminPolicyNo presentation only field.
	 * @see #setAdminPolicyNo
	 */
	public String getAdminPolicyNo()
	{
		return adminPolicyNo;
	}
		
	/**
	 * Sets the AdminPolicyNo presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AdminPolicyNo presentation only field.
	 * @see #getAdminPolicyNo
	 */
	public void setAdminPolicyNo(String value) {
		adminPolicyNo = value;
	}

	/**
	 * Returns the ConfirmationIdind presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ConfirmationIdind presentation only field.
	 * @see #setConfirmationIdind
	 */
	public boolean getConfirmationIdind()
	{
		return confirmationIdind;
	}
		
	/**
	 * Sets the ConfirmationIdind presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ConfirmationIdind presentation only field.
	 * @see #getConfirmationIdind
	 */
	public void setConfirmationIdind(boolean value) {
		confirmationIdind = value;
	}

	/**
	 * Returns the ConfirmationIdName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ConfirmationIdName presentation only field.
	 * @see #setConfirmationIdName
	 */
	public String getConfirmationIdName()
	{
		return confirmationIdName;
	}
		
	/**
	 * Sets the ConfirmationIdName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ConfirmationIdName presentation only field.
	 * @see #getConfirmationIdName
	 */
	public void setConfirmationIdName(String value) {
		confirmationIdName = value;
	}

	/**
	 * Returns the SigningAgt presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SigningAgt presentation only field.
	 * @see #setSigningAgt
	 */
	public String getSigningAgt()
	{
		return signingAgt;
	}
		
	/**
	 * Sets the SigningAgt presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SigningAgt presentation only field.
	 * @see #getSigningAgt
	 */
	public void setSigningAgt(String value) {
		signingAgt = value;
	}

	/**
	 * Returns the PlanId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PlanId presentation only field.
	 * @see #setPlanId
	 */
	public String getPlanId()
	{
		return planId;
	}
		
	/**
	 * Sets the PlanId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PlanId presentation only field.
	 * @see #getPlanId
	 */
	public void setPlanId(String value) {
		planId = value;
	}

	/**
	 * Returns the PlanName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PlanName presentation only field.
	 * @see #setPlanName
	 */
	public String getPlanName()
	{
		return planName;
	}
		
	/**
	 * Sets the PlanName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PlanName presentation only field.
	 * @see #getPlanName
	 */
	public void setPlanName(String value) {
		planName = value;
	}

	/**
	 * Returns the PlanEffDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PlanEffDate presentation only field.
	 * @see #setPlanEffDate
	 */
	public Date getPlanEffDate()
	{
		return planEffDate;
	}
		
	/**
	 * Sets the PlanEffDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PlanEffDate presentation only field.
	 * @see #getPlanEffDate
	 */
	public void setPlanEffDate(Date value) {
		planEffDate = value;
	}

	/**
	 * Returns the TeamId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TeamId presentation only field.
	 * @see #setTeamId
	 */
	public String getTeamId()
	{
		return teamId;
	}
		
	/**
	 * Sets the TeamId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TeamId presentation only field.
	 * @see #getTeamId
	 */
	public void setTeamId(String value) {
		teamId = value;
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
	 * Returns the ProdRecAgentId1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentId1 presentation only field.
	 * @see #setProdRecAgentId1
	 */
	public String getProdRecAgentId1()
	{
		return prodRecAgentId1;
	}
		
	/**
	 * Sets the ProdRecAgentId1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentId1 presentation only field.
	 * @see #getProdRecAgentId1
	 */
	public void setProdRecAgentId1(String value) {
		prodRecAgentId1 = value;
	}

	/**
	 * Returns the ProdRecAgentProfile1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentProfile1 presentation only field.
	 * @see #setProdRecAgentProfile1
	 */
	public String getProdRecAgentProfile1()
	{
		return prodRecAgentProfile1;
	}
		
	/**
	 * Sets the ProdRecAgentProfile1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentProfile1 presentation only field.
	 * @see #getProdRecAgentProfile1
	 */
	public void setProdRecAgentProfile1(String value) {
		prodRecAgentProfile1 = value;
	}

	/**
	 * Returns the CommFirstYear1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommFirstYear1 presentation only field.
	 * @see #setCommFirstYear1
	 */
	public Double getCommFirstYear1()
	{
		return commFirstYear1;
	}
		
	/**
	 * Sets the CommFirstYear1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommFirstYear1 presentation only field.
	 * @see #getCommFirstYear1
	 */
	public void setCommFirstYear1(Double value) {
		commFirstYear1 = value;
	}

	/**
	 * Returns the CommSplitRen1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommSplitRen1 presentation only field.
	 * @see #setCommSplitRen1
	 */
	public Double getCommSplitRen1()
	{
		return commSplitRen1;
	}
		
	/**
	 * Sets the CommSplitRen1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommSplitRen1 presentation only field.
	 * @see #getCommSplitRen1
	 */
	public void setCommSplitRen1(Double value) {
		commSplitRen1 = value;
	}

	/**
	 * Returns the ProdFirstYear1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdFirstYear1 presentation only field.
	 * @see #setProdFirstYear1
	 */
	public Double getProdFirstYear1()
	{
		return prodFirstYear1;
	}
		
	/**
	 * Sets the ProdFirstYear1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdFirstYear1 presentation only field.
	 * @see #getProdFirstYear1
	 */
	public void setProdFirstYear1(Double value) {
		prodFirstYear1 = value;
	}

	/**
	 * Returns the ProdSplitRen1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdSplitRen1 presentation only field.
	 * @see #setProdSplitRen1
	 */
	public Double getProdSplitRen1()
	{
		return prodSplitRen1;
	}
		
	/**
	 * Sets the ProdSplitRen1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdSplitRen1 presentation only field.
	 * @see #getProdSplitRen1
	 */
	public void setProdSplitRen1(Double value) {
		prodSplitRen1 = value;
	}

	/**
	 * Returns the ProdRecAgentId2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentId2 presentation only field.
	 * @see #setProdRecAgentId2
	 */
	public String getProdRecAgentId2()
	{
		return prodRecAgentId2;
	}
		
	/**
	 * Sets the ProdRecAgentId2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentId2 presentation only field.
	 * @see #getProdRecAgentId2
	 */
	public void setProdRecAgentId2(String value) {
		prodRecAgentId2 = value;
	}

	/**
	 * Returns the ProdRecAgentProfile2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentProfile2 presentation only field.
	 * @see #setProdRecAgentProfile2
	 */
	public String getProdRecAgentProfile2()
	{
		return prodRecAgentProfile2;
	}
		
	/**
	 * Sets the ProdRecAgentProfile2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentProfile2 presentation only field.
	 * @see #getProdRecAgentProfile2
	 */
	public void setProdRecAgentProfile2(String value) {
		prodRecAgentProfile2 = value;
	}

	/**
	 * Returns the CommFirstYear2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommFirstYear2 presentation only field.
	 * @see #setCommFirstYear2
	 */
	public Double getCommFirstYear2()
	{
		return commFirstYear2;
	}
		
	/**
	 * Sets the CommFirstYear2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommFirstYear2 presentation only field.
	 * @see #getCommFirstYear2
	 */
	public void setCommFirstYear2(Double value) {
		commFirstYear2 = value;
	}

	/**
	 * Returns the CommSplitRen2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommSplitRen2 presentation only field.
	 * @see #setCommSplitRen2
	 */
	public Double getCommSplitRen2()
	{
		return commSplitRen2;
	}
		
	/**
	 * Sets the CommSplitRen2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommSplitRen2 presentation only field.
	 * @see #getCommSplitRen2
	 */
	public void setCommSplitRen2(Double value) {
		commSplitRen2 = value;
	}

	/**
	 * Returns the ProdFirstYear2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdFirstYear2 presentation only field.
	 * @see #setProdFirstYear2
	 */
	public Double getProdFirstYear2()
	{
		return prodFirstYear2;
	}
		
	/**
	 * Sets the ProdFirstYear2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdFirstYear2 presentation only field.
	 * @see #getProdFirstYear2
	 */
	public void setProdFirstYear2(Double value) {
		prodFirstYear2 = value;
	}

	/**
	 * Returns the ProdSplitRen2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdSplitRen2 presentation only field.
	 * @see #setProdSplitRen2
	 */
	public Double getProdSplitRen2()
	{
		return prodSplitRen2;
	}
		
	/**
	 * Sets the ProdSplitRen2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdSplitRen2 presentation only field.
	 * @see #getProdSplitRen2
	 */
	public void setProdSplitRen2(Double value) {
		prodSplitRen2 = value;
	}

	/**
	 * Returns the ProdRecAgentId3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentId3 presentation only field.
	 * @see #setProdRecAgentId3
	 */
	public String getProdRecAgentId3()
	{
		return prodRecAgentId3;
	}
		
	/**
	 * Sets the ProdRecAgentId3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentId3 presentation only field.
	 * @see #getProdRecAgentId3
	 */
	public void setProdRecAgentId3(String value) {
		prodRecAgentId3 = value;
	}

	/**
	 * Returns the ProdRecAgentProfile3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentProfile3 presentation only field.
	 * @see #setProdRecAgentProfile3
	 */
	public String getProdRecAgentProfile3()
	{
		return prodRecAgentProfile3;
	}
		
	/**
	 * Sets the ProdRecAgentProfile3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentProfile3 presentation only field.
	 * @see #getProdRecAgentProfile3
	 */
	public void setProdRecAgentProfile3(String value) {
		prodRecAgentProfile3 = value;
	}

	/**
	 * Returns the CommFirstYear3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommFirstYear3 presentation only field.
	 * @see #setCommFirstYear3
	 */
	public Double getCommFirstYear3()
	{
		return commFirstYear3;
	}
		
	/**
	 * Sets the CommFirstYear3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommFirstYear3 presentation only field.
	 * @see #getCommFirstYear3
	 */
	public void setCommFirstYear3(Double value) {
		commFirstYear3 = value;
	}

	/**
	 * Returns the CommSplitRen3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommSplitRen3 presentation only field.
	 * @see #setCommSplitRen3
	 */
	public Double getCommSplitRen3()
	{
		return commSplitRen3;
	}
		
	/**
	 * Sets the CommSplitRen3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommSplitRen3 presentation only field.
	 * @see #getCommSplitRen3
	 */
	public void setCommSplitRen3(Double value) {
		commSplitRen3 = value;
	}

	/**
	 * Returns the ProdFirstYear3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdFirstYear3 presentation only field.
	 * @see #setProdFirstYear3
	 */
	public Double getProdFirstYear3()
	{
		return prodFirstYear3;
	}
		
	/**
	 * Sets the ProdFirstYear3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdFirstYear3 presentation only field.
	 * @see #getProdFirstYear3
	 */
	public void setProdFirstYear3(Double value) {
		prodFirstYear3 = value;
	}

	/**
	 * Returns the ProdSplitRen3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdSplitRen3 presentation only field.
	 * @see #setProdSplitRen3
	 */
	public Double getProdSplitRen3()
	{
		return prodSplitRen3;
	}
		
	/**
	 * Sets the ProdSplitRen3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdSplitRen3 presentation only field.
	 * @see #getProdSplitRen3
	 */
	public void setProdSplitRen3(Double value) {
		prodSplitRen3 = value;
	}

	/**
	 * Returns the ProdRecAgentId4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentId4 presentation only field.
	 * @see #setProdRecAgentId4
	 */
	public String getProdRecAgentId4()
	{
		return prodRecAgentId4;
	}
		
	/**
	 * Sets the ProdRecAgentId4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentId4 presentation only field.
	 * @see #getProdRecAgentId4
	 */
	public void setProdRecAgentId4(String value) {
		prodRecAgentId4 = value;
	}

	/**
	 * Returns the ProdRecAgentProfile4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentProfile4 presentation only field.
	 * @see #setProdRecAgentProfile4
	 */
	public String getProdRecAgentProfile4()
	{
		return prodRecAgentProfile4;
	}
		
	/**
	 * Sets the ProdRecAgentProfile4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentProfile4 presentation only field.
	 * @see #getProdRecAgentProfile4
	 */
	public void setProdRecAgentProfile4(String value) {
		prodRecAgentProfile4 = value;
	}

	/**
	 * Returns the CommFirstYear4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommFirstYear4 presentation only field.
	 * @see #setCommFirstYear4
	 */
	public Double getCommFirstYear4()
	{
		return commFirstYear4;
	}
		
	/**
	 * Sets the CommFirstYear4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommFirstYear4 presentation only field.
	 * @see #getCommFirstYear4
	 */
	public void setCommFirstYear4(Double value) {
		commFirstYear4 = value;
	}

	/**
	 * Returns the CommSplitRen4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommSplitRen4 presentation only field.
	 * @see #setCommSplitRen4
	 */
	public Double getCommSplitRen4()
	{
		return commSplitRen4;
	}
		
	/**
	 * Sets the CommSplitRen4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommSplitRen4 presentation only field.
	 * @see #getCommSplitRen4
	 */
	public void setCommSplitRen4(Double value) {
		commSplitRen4 = value;
	}

	/**
	 * Returns the ProdFirstYear4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdFirstYear4 presentation only field.
	 * @see #setProdFirstYear4
	 */
	public Double getProdFirstYear4()
	{
		return prodFirstYear4;
	}
		
	/**
	 * Sets the ProdFirstYear4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdFirstYear4 presentation only field.
	 * @see #getProdFirstYear4
	 */
	public void setProdFirstYear4(Double value) {
		prodFirstYear4 = value;
	}

	/**
	 * Returns the ProdSplitRen4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdSplitRen4 presentation only field.
	 * @see #setProdSplitRen4
	 */
	public Double getProdSplitRen4()
	{
		return prodSplitRen4;
	}
		
	/**
	 * Sets the ProdSplitRen4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdSplitRen4 presentation only field.
	 * @see #getProdSplitRen4
	 */
	public void setProdSplitRen4(Double value) {
		prodSplitRen4 = value;
	}

	/**
	 * Returns the ProdRecAgentId5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentId5 presentation only field.
	 * @see #setProdRecAgentId5
	 */
	public String getProdRecAgentId5()
	{
		return prodRecAgentId5;
	}
		
	/**
	 * Sets the ProdRecAgentId5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentId5 presentation only field.
	 * @see #getProdRecAgentId5
	 */
	public void setProdRecAgentId5(String value) {
		prodRecAgentId5 = value;
	}

	/**
	 * Returns the ProdRecAgentProfile5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentProfile5 presentation only field.
	 * @see #setProdRecAgentProfile5
	 */
	public String getProdRecAgentProfile5()
	{
		return prodRecAgentProfile5;
	}
		
	/**
	 * Sets the ProdRecAgentProfile5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentProfile5 presentation only field.
	 * @see #getProdRecAgentProfile5
	 */
	public void setProdRecAgentProfile5(String value) {
		prodRecAgentProfile5 = value;
	}

	/**
	 * Returns the CommFirstYear5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommFirstYear5 presentation only field.
	 * @see #setCommFirstYear5
	 */
	public Double getCommFirstYear5()
	{
		return commFirstYear5;
	}
		
	/**
	 * Sets the CommFirstYear5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommFirstYear5 presentation only field.
	 * @see #getCommFirstYear5
	 */
	public void setCommFirstYear5(Double value) {
		commFirstYear5 = value;
	}

	/**
	 * Returns the CommSplitRen5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommSplitRen5 presentation only field.
	 * @see #setCommSplitRen5
	 */
	public Double getCommSplitRen5()
	{
		return commSplitRen5;
	}
		
	/**
	 * Sets the CommSplitRen5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommSplitRen5 presentation only field.
	 * @see #getCommSplitRen5
	 */
	public void setCommSplitRen5(Double value) {
		commSplitRen5 = value;
	}

	/**
	 * Returns the ProdFirstYear5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdFirstYear5 presentation only field.
	 * @see #setProdFirstYear5
	 */
	public Double getProdFirstYear5()
	{
		return prodFirstYear5;
	}
		
	/**
	 * Sets the ProdFirstYear5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdFirstYear5 presentation only field.
	 * @see #getProdFirstYear5
	 */
	public void setProdFirstYear5(Double value) {
		prodFirstYear5 = value;
	}

	/**
	 * Returns the ProdSplitRen5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdSplitRen5 presentation only field.
	 * @see #setProdSplitRen5
	 */
	public Double getProdSplitRen5()
	{
		return prodSplitRen5;
	}
		
	/**
	 * Sets the ProdSplitRen5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdSplitRen5 presentation only field.
	 * @see #getProdSplitRen5
	 */
	public void setProdSplitRen5(Double value) {
		prodSplitRen5 = value;
	}

	/**
	 * Returns the ProdRecAgentId6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentId6 presentation only field.
	 * @see #setProdRecAgentId6
	 */
	public String getProdRecAgentId6()
	{
		return prodRecAgentId6;
	}
		
	/**
	 * Sets the ProdRecAgentId6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentId6 presentation only field.
	 * @see #getProdRecAgentId6
	 */
	public void setProdRecAgentId6(String value) {
		prodRecAgentId6 = value;
	}

	/**
	 * Returns the ProdRecAgentProfile6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentProfile6 presentation only field.
	 * @see #setProdRecAgentProfile6
	 */
	public String getProdRecAgentProfile6()
	{
		return prodRecAgentProfile6;
	}
		
	/**
	 * Sets the ProdRecAgentProfile6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentProfile6 presentation only field.
	 * @see #getProdRecAgentProfile6
	 */
	public void setProdRecAgentProfile6(String value) {
		prodRecAgentProfile6 = value;
	}

	/**
	 * Returns the CommFirstYear6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommFirstYear6 presentation only field.
	 * @see #setCommFirstYear6
	 */
	public Double getCommFirstYear6()
	{
		return commFirstYear6;
	}
		
	/**
	 * Sets the CommFirstYear6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommFirstYear6 presentation only field.
	 * @see #getCommFirstYear6
	 */
	public void setCommFirstYear6(Double value) {
		commFirstYear6 = value;
	}

	/**
	 * Returns the CommSplitRen6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommSplitRen6 presentation only field.
	 * @see #setCommSplitRen6
	 */
	public Double getCommSplitRen6()
	{
		return commSplitRen6;
	}
		
	/**
	 * Sets the CommSplitRen6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommSplitRen6 presentation only field.
	 * @see #getCommSplitRen6
	 */
	public void setCommSplitRen6(Double value) {
		commSplitRen6 = value;
	}

	/**
	 * Returns the ProdFirstYear6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdFirstYear6 presentation only field.
	 * @see #setProdFirstYear6
	 */
	public Double getProdFirstYear6()
	{
		return prodFirstYear6;
	}
		
	/**
	 * Sets the ProdFirstYear6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdFirstYear6 presentation only field.
	 * @see #getProdFirstYear6
	 */
	public void setProdFirstYear6(Double value) {
		prodFirstYear6 = value;
	}

	/**
	 * Returns the ProdSplitRen6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdSplitRen6 presentation only field.
	 * @see #setProdSplitRen6
	 */
	public Double getProdSplitRen6()
	{
		return prodSplitRen6;
	}
		
	/**
	 * Sets the ProdSplitRen6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdSplitRen6 presentation only field.
	 * @see #getProdSplitRen6
	 */
	public void setProdSplitRen6(Double value) {
		prodSplitRen6 = value;
	}

	/**
	 * Returns the ProdRecAgentId7 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentId7 presentation only field.
	 * @see #setProdRecAgentId7
	 */
	public String getProdRecAgentId7()
	{
		return prodRecAgentId7;
	}
		
	/**
	 * Sets the ProdRecAgentId7 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentId7 presentation only field.
	 * @see #getProdRecAgentId7
	 */
	public void setProdRecAgentId7(String value) {
		prodRecAgentId7 = value;
	}

	/**
	 * Returns the ProdRecAgentProfile7 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentProfile7 presentation only field.
	 * @see #setProdRecAgentProfile7
	 */
	public String getProdRecAgentProfile7()
	{
		return prodRecAgentProfile7;
	}
		
	/**
	 * Sets the ProdRecAgentProfile7 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentProfile7 presentation only field.
	 * @see #getProdRecAgentProfile7
	 */
	public void setProdRecAgentProfile7(String value) {
		prodRecAgentProfile7 = value;
	}

	/**
	 * Returns the CommFirstYear7 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommFirstYear7 presentation only field.
	 * @see #setCommFirstYear7
	 */
	public Double getCommFirstYear7()
	{
		return commFirstYear7;
	}
		
	/**
	 * Sets the CommFirstYear7 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommFirstYear7 presentation only field.
	 * @see #getCommFirstYear7
	 */
	public void setCommFirstYear7(Double value) {
		commFirstYear7 = value;
	}

	/**
	 * Returns the CommSplitRen7 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommSplitRen7 presentation only field.
	 * @see #setCommSplitRen7
	 */
	public Double getCommSplitRen7()
	{
		return commSplitRen7;
	}
		
	/**
	 * Sets the CommSplitRen7 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommSplitRen7 presentation only field.
	 * @see #getCommSplitRen7
	 */
	public void setCommSplitRen7(Double value) {
		commSplitRen7 = value;
	}

	/**
	 * Returns the ProdFirstYear7 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdFirstYear7 presentation only field.
	 * @see #setProdFirstYear7
	 */
	public Double getProdFirstYear7()
	{
		return prodFirstYear7;
	}
		
	/**
	 * Sets the ProdFirstYear7 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdFirstYear7 presentation only field.
	 * @see #getProdFirstYear7
	 */
	public void setProdFirstYear7(Double value) {
		prodFirstYear7 = value;
	}

	/**
	 * Returns the ProdSplitRen7 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdSplitRen7 presentation only field.
	 * @see #setProdSplitRen7
	 */
	public Double getProdSplitRen7()
	{
		return prodSplitRen7;
	}
		
	/**
	 * Sets the ProdSplitRen7 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdSplitRen7 presentation only field.
	 * @see #getProdSplitRen7
	 */
	public void setProdSplitRen7(Double value) {
		prodSplitRen7 = value;
	}

	/**
	 * Returns the ProdRecAgentId8 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentId8 presentation only field.
	 * @see #setProdRecAgentId8
	 */
	public String getProdRecAgentId8()
	{
		return prodRecAgentId8;
	}
		
	/**
	 * Sets the ProdRecAgentId8 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentId8 presentation only field.
	 * @see #getProdRecAgentId8
	 */
	public void setProdRecAgentId8(String value) {
		prodRecAgentId8 = value;
	}

	/**
	 * Returns the ProdRecAgentProfile8 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentProfile8 presentation only field.
	 * @see #setProdRecAgentProfile8
	 */
	public String getProdRecAgentProfile8()
	{
		return prodRecAgentProfile8;
	}
		
	/**
	 * Sets the ProdRecAgentProfile8 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentProfile8 presentation only field.
	 * @see #getProdRecAgentProfile8
	 */
	public void setProdRecAgentProfile8(String value) {
		prodRecAgentProfile8 = value;
	}

	/**
	 * Returns the CommFirstYear8 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommFirstYear8 presentation only field.
	 * @see #setCommFirstYear8
	 */
	public Double getCommFirstYear8()
	{
		return commFirstYear8;
	}
		
	/**
	 * Sets the CommFirstYear8 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommFirstYear8 presentation only field.
	 * @see #getCommFirstYear8
	 */
	public void setCommFirstYear8(Double value) {
		commFirstYear8 = value;
	}

	/**
	 * Returns the CommSplitRen8 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommSplitRen8 presentation only field.
	 * @see #setCommSplitRen8
	 */
	public Double getCommSplitRen8()
	{
		return commSplitRen8;
	}
		
	/**
	 * Sets the CommSplitRen8 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommSplitRen8 presentation only field.
	 * @see #getCommSplitRen8
	 */
	public void setCommSplitRen8(Double value) {
		commSplitRen8 = value;
	}

	/**
	 * Returns the ProdFirstYear8 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdFirstYear8 presentation only field.
	 * @see #setProdFirstYear8
	 */
	public Double getProdFirstYear8()
	{
		return prodFirstYear8;
	}
		
	/**
	 * Sets the ProdFirstYear8 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdFirstYear8 presentation only field.
	 * @see #getProdFirstYear8
	 */
	public void setProdFirstYear8(Double value) {
		prodFirstYear8 = value;
	}

	/**
	 * Returns the ProdSplitRen8 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdSplitRen8 presentation only field.
	 * @see #setProdSplitRen8
	 */
	public Double getProdSplitRen8()
	{
		return prodSplitRen8;
	}
		
	/**
	 * Sets the ProdSplitRen8 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdSplitRen8 presentation only field.
	 * @see #getProdSplitRen8
	 */
	public void setProdSplitRen8(Double value) {
		prodSplitRen8 = value;
	}

	/**
	 * Returns the ProdRecAgentId9 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentId9 presentation only field.
	 * @see #setProdRecAgentId9
	 */
	public String getProdRecAgentId9()
	{
		return prodRecAgentId9;
	}
		
	/**
	 * Sets the ProdRecAgentId9 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentId9 presentation only field.
	 * @see #getProdRecAgentId9
	 */
	public void setProdRecAgentId9(String value) {
		prodRecAgentId9 = value;
	}

	/**
	 * Returns the ProdRecAgentProfile9 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentProfile9 presentation only field.
	 * @see #setProdRecAgentProfile9
	 */
	public String getProdRecAgentProfile9()
	{
		return prodRecAgentProfile9;
	}
		
	/**
	 * Sets the ProdRecAgentProfile9 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentProfile9 presentation only field.
	 * @see #getProdRecAgentProfile9
	 */
	public void setProdRecAgentProfile9(String value) {
		prodRecAgentProfile9 = value;
	}

	/**
	 * Returns the CommFirstYear9 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommFirstYear9 presentation only field.
	 * @see #setCommFirstYear9
	 */
	public Double getCommFirstYear9()
	{
		return commFirstYear9;
	}
		
	/**
	 * Sets the CommFirstYear9 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommFirstYear9 presentation only field.
	 * @see #getCommFirstYear9
	 */
	public void setCommFirstYear9(Double value) {
		commFirstYear9 = value;
	}

	/**
	 * Returns the CommSplitRen9 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommSplitRen9 presentation only field.
	 * @see #setCommSplitRen9
	 */
	public Double getCommSplitRen9()
	{
		return commSplitRen9;
	}
		
	/**
	 * Sets the CommSplitRen9 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommSplitRen9 presentation only field.
	 * @see #getCommSplitRen9
	 */
	public void setCommSplitRen9(Double value) {
		commSplitRen9 = value;
	}

	/**
	 * Returns the ProdFirstYear9 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdFirstYear9 presentation only field.
	 * @see #setProdFirstYear9
	 */
	public Double getProdFirstYear9()
	{
		return prodFirstYear9;
	}
		
	/**
	 * Sets the ProdFirstYear9 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdFirstYear9 presentation only field.
	 * @see #getProdFirstYear9
	 */
	public void setProdFirstYear9(Double value) {
		prodFirstYear9 = value;
	}

	/**
	 * Returns the ProdSplitRen9 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdSplitRen9 presentation only field.
	 * @see #setProdSplitRen9
	 */
	public Double getProdSplitRen9()
	{
		return prodSplitRen9;
	}
		
	/**
	 * Sets the ProdSplitRen9 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdSplitRen9 presentation only field.
	 * @see #getProdSplitRen9
	 */
	public void setProdSplitRen9(Double value) {
		prodSplitRen9 = value;
	}

	/**
	 * Returns the ProdRecAgentId10 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentId10 presentation only field.
	 * @see #setProdRecAgentId10
	 */
	public String getProdRecAgentId10()
	{
		return prodRecAgentId10;
	}
		
	/**
	 * Sets the ProdRecAgentId10 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentId10 presentation only field.
	 * @see #getProdRecAgentId10
	 */
	public void setProdRecAgentId10(String value) {
		prodRecAgentId10 = value;
	}

	/**
	 * Returns the ProdRecAgentProfile10 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentProfile10 presentation only field.
	 * @see #setProdRecAgentProfile10
	 */
	public String getProdRecAgentProfile10()
	{
		return prodRecAgentProfile10;
	}
		
	/**
	 * Sets the ProdRecAgentProfile10 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentProfile10 presentation only field.
	 * @see #getProdRecAgentProfile10
	 */
	public void setProdRecAgentProfile10(String value) {
		prodRecAgentProfile10 = value;
	}

	/**
	 * Returns the CommFirstYear10 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommFirstYear10 presentation only field.
	 * @see #setCommFirstYear10
	 */
	public Double getCommFirstYear10()
	{
		return commFirstYear10;
	}
		
	/**
	 * Sets the CommFirstYear10 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommFirstYear10 presentation only field.
	 * @see #getCommFirstYear10
	 */
	public void setCommFirstYear10(Double value) {
		commFirstYear10 = value;
	}

	/**
	 * Returns the CommSplitRen10 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommSplitRen10 presentation only field.
	 * @see #setCommSplitRen10
	 */
	public Double getCommSplitRen10()
	{
		return commSplitRen10;
	}
		
	/**
	 * Sets the CommSplitRen10 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommSplitRen10 presentation only field.
	 * @see #getCommSplitRen10
	 */
	public void setCommSplitRen10(Double value) {
		commSplitRen10 = value;
	}

	/**
	 * Returns the ProdFirstYear10 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdFirstYear10 presentation only field.
	 * @see #setProdFirstYear10
	 */
	public Double getProdFirstYear10()
	{
		return prodFirstYear10;
	}
		
	/**
	 * Sets the ProdFirstYear10 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdFirstYear10 presentation only field.
	 * @see #getProdFirstYear10
	 */
	public void setProdFirstYear10(Double value) {
		prodFirstYear10 = value;
	}

	/**
	 * Returns the ProdSplitRen10 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdSplitRen10 presentation only field.
	 * @see #setProdSplitRen10
	 */
	public Double getProdSplitRen10()
	{
		return prodSplitRen10;
	}
		
	/**
	 * Sets the ProdSplitRen10 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdSplitRen10 presentation only field.
	 * @see #getProdSplitRen10
	 */
	public void setProdSplitRen10(Double value) {
		prodSplitRen10 = value;
	}

	/**
	 * Returns the ProdRecCommSplit1st_Total presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecCommSplit1st_Total presentation only field.
	 * @see #setProdRecCommSplit1st_Total
	 */
	public Double getProdRecCommSplit1st_Total()
	{
		return prodRecCommSplit1st_Total;
	}
		
	/**
	 * Sets the ProdRecCommSplit1st_Total presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecCommSplit1st_Total presentation only field.
	 * @see #getProdRecCommSplit1st_Total
	 */
	public void setProdRecCommSplit1st_Total(Double value) {
		prodRecCommSplit1st_Total = value;
	}

	/**
	 * Returns the ProdRecCommSplitRen_Total presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecCommSplitRen_Total presentation only field.
	 * @see #setProdRecCommSplitRen_Total
	 */
	public Double getProdRecCommSplitRen_Total()
	{
		return prodRecCommSplitRen_Total;
	}
		
	/**
	 * Sets the ProdRecCommSplitRen_Total presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecCommSplitRen_Total presentation only field.
	 * @see #getProdRecCommSplitRen_Total
	 */
	public void setProdRecCommSplitRen_Total(Double value) {
		prodRecCommSplitRen_Total = value;
	}

	/**
	 * Returns the ProdRecProdSplit1st_Total presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecProdSplit1st_Total presentation only field.
	 * @see #setProdRecProdSplit1st_Total
	 */
	public Double getProdRecProdSplit1st_Total()
	{
		return prodRecProdSplit1st_Total;
	}
		
	/**
	 * Sets the ProdRecProdSplit1st_Total presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecProdSplit1st_Total presentation only field.
	 * @see #getProdRecProdSplit1st_Total
	 */
	public void setProdRecProdSplit1st_Total(Double value) {
		prodRecProdSplit1st_Total = value;
	}

	/**
	 * Returns the ProdRecProdSplitRen_Total presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecProdSplitRen_Total presentation only field.
	 * @see #setProdRecProdSplitRen_Total
	 */
	public Double getProdRecProdSplitRen_Total()
	{
		return prodRecProdSplitRen_Total;
	}
		
	/**
	 * Sets the ProdRecProdSplitRen_Total presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecProdSplitRen_Total presentation only field.
	 * @see #getProdRecProdSplitRen_Total
	 */
	public void setProdRecProdSplitRen_Total(Double value) {
		prodRecProdSplitRen_Total = value;
	}



    /**
	 * Returns the JSF UI component for the EatrxModel table.
	 * @return the JSF UI component for the EatrxModel table.
	 */
	public CustomHtmlDataTable getEatrxModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:EatrxModel"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getEatrxModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	/**
	 * Selected rows for eatrxModel table.
	 */
	private String eatrxModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the EatrxModel table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setEatrxModelSelectedRows
	 */
		public String getEatrxModelSelectedRows() {
		return eatrxModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void eatrxModelClearSelectedRows(ActionEvent e) {
		//eatrxModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the EatrxModel table. 
	 * @param value the new selected rows.
	 * @see #getEatrxModelSelectedRows
	 */
	public void setEatrxModelSelectedRows(String value) {
		eatrxModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table eatrxModel.
	 * @return the selected object from table eatrxModel.
	 */
	protected EatrxModel getEatrxModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getEatrxModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (EatrxModel) eatrxModelTableModel.get(Integer.parseInt(rowIndex));
	}

	private int eatrxModelDataScrollerPage = 1;
    
    public int getEatrxModelDataScrollerPage() {
    	return eatrxModelDataScrollerPage;
    }
    
    public void setEatrxModelDataScrollerPage(int page) {
    	this.eatrxModelDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void eatrxModelDataClearSelectedPage() {
    	eatrxModelDataScrollerPage = 1;
    }
    
    /**
     *	Set the EatrxModelDataScroller to the last page.
     */
    public void setEatrxModelDataScrollerToLastPage()
    {
    	getEatrxModelTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportEatrxModelData()
	{
		return "";
	}



	
	/**
	 * Sorter for eatrxModel table.
	 */
	protected SortHelper eatrxModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the EatrxModel table.
	 * @return the SortHelper object for the EatrxModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getEatrxModelSorter() {
		return eatrxModelSorter;
	}
	
    /**
	 * Data model for eatrxModel table.
	 */
	protected List eatrxModelTableModel = null;

    /**
	 * Returns the data model for the eatrxModel table.
	 * @return the data model for the eatrxModel table.
	 */
	public List getEatrxModelTableModel()
	{	
		List valuesBO = getEatrxModel();

		// Build a new list so sorting doesn't affect business object.
		eatrxModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			eatrxModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		eatrxModelSorter.sort(eatrxModelTableModel);

		return eatrxModelTableModel;
	}
	

	/**
	 * Build list of choices for trxCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getTrxCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "AAPolAddTrx");
	}
	/**
	 * Build list of choices for adminCompanyCd.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAdminCompanyCdOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "AdminCompCode");
	}
	/**
	 * Build list of choices for issueState.
	 * @return the list of choices.
	 */
	public List<SelectItem> getIssueStateOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "StateCode ");
	}
	/**
	 * Build list of choices for applicationState.
	 * @return the list of choices.
	 */
	public List<SelectItem> getApplicationStateOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "StateCode");
	}
	/**
	 * Build list of choices for residentState.
	 * @return the list of choices.
	 */
	public List<SelectItem> getResidentStateOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "StateCode");
	}
	/**
	 * Build list of choices for deliveryState.
	 * @return the list of choices.
	 */
	public List<SelectItem> getDeliveryStateOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "StateCode");
	}
	/**
	 * Build list of choices for issueCounty.
	 * @return the list of choices.
	 */
	public List<SelectItem> getIssueCountyOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "IssueCounty");
	}
	/**
	 * Build list of choices for productCode1.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProductCode1Options()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ProductCode");
	}
	/**
	 * Build list of choices for systemSourceCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getSystemSourceCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "SystemSourceCode");
	}
	/**
	 * Build list of choices for participationCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getParticipationCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ParticipationCode");
	}
	/**
	 * Build list of choices for qualificationCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getQualificationCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "QualificationCode");
	}
	/**
	 * Build list of choices for pensionCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPensionCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PensionCode");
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
	 * Build list of choices for premiumClassCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPremiumClassCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PREMIUM_CLASS_CODE");
	}
	/**
	 * Build list of choices for billingFreq.
	 * @return the list of choices.
	 */
	public List<SelectItem> getBillingFreqOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "BillingFrequency");
	}
	/**
	 * Build list of choices for billOptionCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getBillOptionCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "BillOptionCode");
	}
	/**
	 * Build list of choices for groupIndCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getGroupIndCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "GroupIndividualCode");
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
	 * Build list of choices for targetPolicy.
	 * @return the list of choices.
	 */
	public List<SelectItem> getTargetPolicyOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "TargetPolicy");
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