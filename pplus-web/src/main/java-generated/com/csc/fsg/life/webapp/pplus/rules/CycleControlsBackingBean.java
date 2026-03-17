package com.csc.fsg.life.webapp.pplus.rules;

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
import com.csc.fsg.life.pplus.arch.bo.CycleParmModel;
import com.csc.fsg.life.pplus.arch.bo.Cycle1099TaxModel;
import com.csc.fsg.life.pplus.arch.bo.CycleYearRollOverModel;
import com.csc.fsg.life.pplus.arch.bo.CycleABCExtractModel;
import com.csc.fsg.life.pplus.arch.bo.CycleCompExAccComLiabilityModel;
import com.csc.fsg.life.pplus.arch.bo.CyclePendPayPurgeModel;
import com.csc.fsg.life.pplus.arch.bo.CycleZeroCommDeleteModel;




/**
 * Basic backing bean for the CycleControls event.
 */
@SuppressWarnings("unused")
public class CycleControlsBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "CycleControls";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY";
	
	/** List supporting table for object CycleParmModel. */
	protected List cycleParmModel = new ArrayList();

	/** List supporting table for object CycleControls. */
	protected List cycleControls = new ArrayList();

	/** List supporting table for object CycleYearRollOverModel. */
	protected List cycleYearRollOverModel = new ArrayList();

	/** List supporting table for object CycleABCExtractModel. */
	protected List cycleABCExtractModel = new ArrayList();

	/** List supporting table for object Cycle1099TaxModel. */
	protected List cycle1099TaxModel = new ArrayList();

	/** List supporting table for object CycleCompExAccComLiabilityModel. */
	protected List cycleCompExAccComLiabilityModel = new ArrayList();

	/** List supporting table for object CyclePendPayPurgeModel. */
	protected List cyclePendPayPurgeModel = new ArrayList();

	/** Presentation only field for property operation. */
	protected String operation;

	
	/** Presentation only field for property rolloverOperation. */
	protected String rolloverOperation;

	
	/** Presentation only field for property deleteOperation. */
	protected String deleteOperation;

	
	/** Presentation only field for property tax1099Operation. */
	protected String tax1099Operation;

	
	/** Presentation only field for property abcExtractOperation. */
	protected String abcExtractOperation;

	
	/** Presentation only field for property abcUpdate. */
	protected boolean abcUpdate;

	
	/** Presentation only field for property liabilityOperation. */
	protected String liabilityOperation;

	
	/** Presentation only field for property pendingPayOperation. */
	protected String pendingPayOperation;

	
	/** Presentation only field for property pendingPayUpdate. */
	protected boolean pendingPayUpdate;

	
	/** Presentation only field for property zeroCommOperation. */
	protected String zeroCommOperation;

	
	/** Presentation only field for property activeInd. */
	protected boolean activeInd;

	
	/** Presentation only field for property cycleQualifier. */
	protected String cycleQualifier;

	
	/** Presentation only field for property sourceDB. */
	protected String sourceDB;

	
	/** Presentation only field for property targetDB. */
	protected String targetDB;

	
	/** Presentation only field for property cycleDate. */
	protected Date cycleDate;

	
	/** Presentation only field for property compRuleSource. */
	protected String compRuleSource;

	
	/** Presentation only field for property almostAdminFile. */
	protected String almostAdminFile;

	
	/** Presentation only field for property runPayProcess. */
	protected boolean runPayProcess;

	
	/** Presentation only field for property runRollOverProcess. */
	protected boolean runRollOverProcess;

	
	/** Presentation only field for property runTaxReportingProcess. */
	protected boolean runTaxReportingProcess;

	
	/** Presentation only field for property runAbcProcess. */
	protected boolean runAbcProcess;

	
	/** Presentation only field for property runPendingPayProcess. */
	protected boolean runPendingPayProcess;

	
	/** Presentation only field for property runAccurredLiabilityExpense. */
	protected boolean runAccurredLiabilityExpense;

	
	/** Presentation only field for property runZeroCommDelete. */
	protected boolean runZeroCommDelete;

	
	/** Presentation only field for property originatorCode. */
	protected String originatorCode;

	
	/** Presentation only field for property lastChangeDte. */
	protected Date lastChangeDte;

	
	/** Presentation only field for property companyCode. */
	protected String companyCode;

	
	/** Presentation only field for property runDate. */
	protected Date runDate;

	
	/** Presentation only field for property isRollOverParametersDialogVisible. */
	protected boolean isRollOverParametersDialogVisible;

	
	/** Presentation only field for property isAbcParametersDialogVisible. */
	protected boolean isAbcParametersDialogVisible;

	
	/** Presentation only field for property abcCompanyCode. */
	protected String abcCompanyCode;

	
	/** Presentation only field for property abcProductCode. */
	protected org.primefaces.model.DualListModel abcProductCodeDualList;

	
	/** Presentation only field for property limitFileDateInd. */
	protected boolean limitFileDateInd;

	
	/** Presentation only field for property fileDate. */
	protected Date fileDate;

	
	/** Presentation only field for property valuationBeginDate. */
	protected Date valuationBeginDate;

	
	/** Presentation only field for property valuationEndDate. */
	protected Date valuationEndDate;

	
	/** Presentation only field for property isTaxReportParametersDialogVisible. */
	protected boolean isTaxReportParametersDialogVisible;

	
	/** Presentation only field for property companyCd. */
	protected String companyCd;

	
	/** Presentation only field for property taxReportEndDate. */
	protected Date taxReportEndDate;

	
	/** Presentation only field for property productCodes. */
	protected String productCodes;

	
	/** Presentation only field for property extractReportInd. */
	protected String extractReportInd;

	
	/** Presentation only field for property transactionCode. */
	protected String transactionCode;

	
	/** Presentation only field for property controlDate. */
	protected Date controlDate;

	
	/** Presentation only field for property sycFileCode. */
	protected String sycFileCode;

	
	/** Presentation only field for property extractW2. */
	protected boolean extractW2;

	
	/** Presentation only field for property extractW2G. */
	protected boolean extractW2G;

	
	/** Presentation only field for property extract1024S. */
	protected boolean extract1024S;

	
	/** Presentation only field for property print1099IForm. */
	protected boolean print1099IForm;

	
	/** Presentation only field for property print1099ITape. */
	protected boolean print1099ITape;

	
	/** Presentation only field for property print1099MForm. */
	protected boolean print1099MForm;

	
	/** Presentation only field for property print1099MTape. */
	protected boolean print1099MTape;

	
	/** Presentation only field for property print1099RForm. */
	protected boolean print1099RForm;

	
	/** Presentation only field for property print1099RTape. */
	protected boolean print1099RTape;

	
	/** Presentation only field for property print5498Form. */
	protected boolean print5498Form;

	
	/** Presentation only field for property print5498Tape. */
	protected boolean print5498Tape;

	
	/** Presentation only field for property processFromDate. */
	protected Date processFromDate;

	
	/** Presentation only field for property processToDate. */
	protected Date processToDate;

	
	/** Presentation only field for property taxYear. */
	protected String taxYear;

	
	/** Presentation only field for property combineInd. */
	protected String combineInd;

	
	/** Presentation only field for property payerCntrlNum. */
	protected String payerCntrlNum;

	
	/** Presentation only field for property servBureauInd. */
	protected boolean servBureauInd;

	
	/** Presentation only field for property testCorrectInd. */
	protected String testCorrectInd;

	
	/** Presentation only field for property transactionInd. */
	protected String transactionInd;

	
	/** Presentation only field for property withHoldDateInd. */
	protected String withHoldDateInd;

	
	/** Presentation only field for property transmitterName. */
	protected String transmitterName;

	
	/** Presentation only field for property transmitterId. */
	protected String transmitterId;

	
	/** Presentation only field for property transmitterCode. */
	protected String transmitterCode;

	
	/** Presentation only field for property transmitterAddr. */
	protected String transmitterAddr;

	
	/** Presentation only field for property transmitterCity. */
	protected String transmitterCity;

	
	/** Presentation only field for property transmitterState. */
	protected String transmitterState;

	
	/** Presentation only field for property transmitterZip. */
	protected String transmitterZip;

	
	/** Presentation only field for property filerReturnName. */
	protected String filerReturnName;

	
	/** Presentation only field for property filerReturnAddr. */
	protected String filerReturnAddr;

	
	/** Presentation only field for property filerReturnCity. */
	protected String filerReturnCity;

	
	/** Presentation only field for property filerReturnState. */
	protected String filerReturnState;

	
	/** Presentation only field for property filerReturnZip. */
	protected String filerReturnZip;

	
	/** Presentation only field for property isEcAcLiabilityParametersDialogVisible. */
	protected boolean isEcAcLiabilityParametersDialogVisible;

	
	/** Presentation only field for property companyCD. */
	protected String companyCD;

	
	/** Presentation only field for property processDate. */
	protected Date processDate;

	
	/** Presentation only field for property processReqType. */
	protected String processReqType;

	
	/** Presentation only field for property pendPayCompanyCode. */
	protected String pendPayCompanyCode;

	
	/** Presentation only field for property purgeDate. */
	protected Date purgeDate;

	
	/** Presentation only field for property isPendPayParametersDialogVisible. */
	protected boolean isPendPayParametersDialogVisible;

	
	/** Presentation only field for property isZeroCommDeleteParametersDialogVisible. */
	protected boolean isZeroCommDeleteParametersDialogVisible;

	
	/** Presentation only field for property zeroCommCompanyCodes. */
	protected List<String> zeroCommCompanyCodes;

	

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
		cycleQualifier = SelectHelper.getDefaultValue(getUserContext(), "CYCLEQUALIFIER");
		compRuleSource = SelectHelper.getDefaultValue(getUserContext(), "CompRulesSource");
		companyCode = SelectHelper.getDefaultValue(getUserContext(), "CompanyCode");
		abcCompanyCode = SelectHelper.getDefaultValue(getUserContext(), "CompanyCode");
		companyCd = SelectHelper.getDefaultValue(getUserContext(), "1099_COMPANYCODE");
		productCodes = SelectHelper.getDefaultValue(getUserContext(), "1099_PRODUCT");
		extractReportInd = SelectHelper.getDefaultValue(getUserContext(), "ExtractReportInd");
		taxYear = SelectHelper.getDefaultValue(getUserContext(), "TAX_YEAR");
		combineInd = SelectHelper.getDefaultValue(getUserContext(), "COMBINE_IND");
		testCorrectInd = SelectHelper.getDefaultValue(getUserContext(), "TEST_CORRECTION_IND");
		transactionInd = SelectHelper.getDefaultValue(getUserContext(), "1099_Trans_Ind");
		withHoldDateInd = SelectHelper.getDefaultValue(getUserContext(), "Withholding_Date_Ind");
		transmitterState = SelectHelper.getDefaultValue(getUserContext(), "State_Code");
		filerReturnState = SelectHelper.getDefaultValue(getUserContext(), "State_Code");
		companyCD = SelectHelper.getDefaultValue(getUserContext(), "CompanyCode");
		processReqType = SelectHelper.getDefaultValue(getUserContext(), "CE_AC_REQUESTTYPE");
		pendPayCompanyCode = SelectHelper.getDefaultValue(getUserContext(), "CompanyCode");
		setInitialized(true);	
	}


	/**
	 * Returns the list of CycleParmModel objects. 
	 * @return the list of CycleParmModel objects. 
	 */
	public List getCycleParmModel() {
		return cycleParmModel;
	}

	/**
	 * Returns the list of CycleControls objects. 
	 * @return the list of CycleControls objects. 
	 */
	public List getCycleControls() {
		return cycleControls;
	}

	/**
	 * Returns the list of CycleYearRollOverModel objects. 
	 * @return the list of CycleYearRollOverModel objects. 
	 */
	public List getCycleYearRollOverModel() {
		return cycleYearRollOverModel;
	}

	/**
	 * Returns the list of CycleABCExtractModel objects. 
	 * @return the list of CycleABCExtractModel objects. 
	 */
	public List getCycleABCExtractModel() {
		return cycleABCExtractModel;
	}

	/**
	 * Returns the list of Cycle1099TaxModel objects. 
	 * @return the list of Cycle1099TaxModel objects. 
	 */
	public List getCycle1099TaxModel() {
		return cycle1099TaxModel;
	}

	/**
	 * Returns the list of CycleCompExAccComLiabilityModel objects. 
	 * @return the list of CycleCompExAccComLiabilityModel objects. 
	 */
	public List getCycleCompExAccComLiabilityModel() {
		return cycleCompExAccComLiabilityModel;
	}

	/**
	 * Returns the list of CyclePendPayPurgeModel objects. 
	 * @return the list of CyclePendPayPurgeModel objects. 
	 */
	public List getCyclePendPayPurgeModel() {
		return cyclePendPayPurgeModel;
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
	 * Returns the RolloverOperation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RolloverOperation presentation only field.
	 * @see #setRolloverOperation
	 */
	public String getRolloverOperation()
	{
		return rolloverOperation;
	}
		
	/**
	 * Sets the RolloverOperation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RolloverOperation presentation only field.
	 * @see #getRolloverOperation
	 */
	public void setRolloverOperation(String value) {
		rolloverOperation = value;
	}

	/**
	 * Returns the DeleteOperation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DeleteOperation presentation only field.
	 * @see #setDeleteOperation
	 */
	public String getDeleteOperation()
	{
		return deleteOperation;
	}
		
	/**
	 * Sets the DeleteOperation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DeleteOperation presentation only field.
	 * @see #getDeleteOperation
	 */
	public void setDeleteOperation(String value) {
		deleteOperation = value;
	}

	/**
	 * Returns the Tax1099Operation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Tax1099Operation presentation only field.
	 * @see #setTax1099Operation
	 */
	public String getTax1099Operation()
	{
		return tax1099Operation;
	}
		
	/**
	 * Sets the Tax1099Operation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Tax1099Operation presentation only field.
	 * @see #getTax1099Operation
	 */
	public void setTax1099Operation(String value) {
		tax1099Operation = value;
	}

	/**
	 * Returns the AbcExtractOperation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AbcExtractOperation presentation only field.
	 * @see #setAbcExtractOperation
	 */
	public String getAbcExtractOperation()
	{
		return abcExtractOperation;
	}
		
	/**
	 * Sets the AbcExtractOperation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AbcExtractOperation presentation only field.
	 * @see #getAbcExtractOperation
	 */
	public void setAbcExtractOperation(String value) {
		abcExtractOperation = value;
	}

	/**
	 * Returns the AbcUpdate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AbcUpdate presentation only field.
	 * @see #setAbcUpdate
	 */
	public boolean getAbcUpdate()
	{
		return abcUpdate;
	}
		
	/**
	 * Sets the AbcUpdate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AbcUpdate presentation only field.
	 * @see #getAbcUpdate
	 */
	public void setAbcUpdate(boolean value) {
		abcUpdate = value;
	}

	/**
	 * Returns the LiabilityOperation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LiabilityOperation presentation only field.
	 * @see #setLiabilityOperation
	 */
	public String getLiabilityOperation()
	{
		return liabilityOperation;
	}
		
	/**
	 * Sets the LiabilityOperation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LiabilityOperation presentation only field.
	 * @see #getLiabilityOperation
	 */
	public void setLiabilityOperation(String value) {
		liabilityOperation = value;
	}

	/**
	 * Returns the PendingPayOperation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PendingPayOperation presentation only field.
	 * @see #setPendingPayOperation
	 */
	public String getPendingPayOperation()
	{
		return pendingPayOperation;
	}
		
	/**
	 * Sets the PendingPayOperation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PendingPayOperation presentation only field.
	 * @see #getPendingPayOperation
	 */
	public void setPendingPayOperation(String value) {
		pendingPayOperation = value;
	}

	/**
	 * Returns the PendingPayUpdate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PendingPayUpdate presentation only field.
	 * @see #setPendingPayUpdate
	 */
	public boolean getPendingPayUpdate()
	{
		return pendingPayUpdate;
	}
		
	/**
	 * Sets the PendingPayUpdate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PendingPayUpdate presentation only field.
	 * @see #getPendingPayUpdate
	 */
	public void setPendingPayUpdate(boolean value) {
		pendingPayUpdate = value;
	}

	/**
	 * Returns the ZeroCommOperation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ZeroCommOperation presentation only field.
	 * @see #setZeroCommOperation
	 */
	public String getZeroCommOperation()
	{
		return zeroCommOperation;
	}
		
	/**
	 * Sets the ZeroCommOperation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ZeroCommOperation presentation only field.
	 * @see #getZeroCommOperation
	 */
	public void setZeroCommOperation(String value) {
		zeroCommOperation = value;
	}

	/**
	 * Returns the ActiveInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ActiveInd presentation only field.
	 * @see #setActiveInd
	 */
	public boolean getActiveInd()
	{
		return activeInd;
	}
		
	/**
	 * Sets the ActiveInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ActiveInd presentation only field.
	 * @see #getActiveInd
	 */
	public void setActiveInd(boolean value) {
		activeInd = value;
	}

	/**
	 * Returns the CycleQualifier presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CycleQualifier presentation only field.
	 * @see #setCycleQualifier
	 */
	public String getCycleQualifier()
	{
		return cycleQualifier;
	}
		
	/**
	 * Sets the CycleQualifier presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CycleQualifier presentation only field.
	 * @see #getCycleQualifier
	 */
	public void setCycleQualifier(String value) {
		cycleQualifier = value;
	}

	/**
	 * Returns the SourceDB presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SourceDB presentation only field.
	 * @see #setSourceDB
	 */
	public String getSourceDB()
	{
		return sourceDB;
	}
		
	/**
	 * Sets the SourceDB presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SourceDB presentation only field.
	 * @see #getSourceDB
	 */
	public void setSourceDB(String value) {
		sourceDB = value;
	}

	/**
	 * Returns the TargetDB presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TargetDB presentation only field.
	 * @see #setTargetDB
	 */
	public String getTargetDB()
	{
		return targetDB;
	}
		
	/**
	 * Sets the TargetDB presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TargetDB presentation only field.
	 * @see #getTargetDB
	 */
	public void setTargetDB(String value) {
		targetDB = value;
	}

	/**
	 * Returns the CycleDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CycleDate presentation only field.
	 * @see #setCycleDate
	 */
	public Date getCycleDate()
	{
		return cycleDate;
	}
		
	/**
	 * Sets the CycleDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CycleDate presentation only field.
	 * @see #getCycleDate
	 */
	public void setCycleDate(Date value) {
		cycleDate = value;
	}

	/**
	 * Returns the CompRuleSource presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CompRuleSource presentation only field.
	 * @see #setCompRuleSource
	 */
	public String getCompRuleSource()
	{
		return compRuleSource;
	}
		
	/**
	 * Sets the CompRuleSource presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CompRuleSource presentation only field.
	 * @see #getCompRuleSource
	 */
	public void setCompRuleSource(String value) {
		compRuleSource = value;
	}

	/**
	 * Returns the AlmostAdminFile presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AlmostAdminFile presentation only field.
	 * @see #setAlmostAdminFile
	 */
	public String getAlmostAdminFile()
	{
		return almostAdminFile;
	}
		
	/**
	 * Sets the AlmostAdminFile presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AlmostAdminFile presentation only field.
	 * @see #getAlmostAdminFile
	 */
	public void setAlmostAdminFile(String value) {
		almostAdminFile = value;
	}

	/**
	 * Returns the RunPayProcess presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RunPayProcess presentation only field.
	 * @see #setRunPayProcess
	 */
	public boolean getRunPayProcess()
	{
		return runPayProcess;
	}
		
	/**
	 * Sets the RunPayProcess presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RunPayProcess presentation only field.
	 * @see #getRunPayProcess
	 */
	public void setRunPayProcess(boolean value) {
		runPayProcess = value;
	}

	/**
	 * Returns the RunRollOverProcess presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RunRollOverProcess presentation only field.
	 * @see #setRunRollOverProcess
	 */
	public boolean getRunRollOverProcess()
	{
		return runRollOverProcess;
	}
		
	/**
	 * Sets the RunRollOverProcess presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RunRollOverProcess presentation only field.
	 * @see #getRunRollOverProcess
	 */
	public void setRunRollOverProcess(boolean value) {
		runRollOverProcess = value;
	}

	/**
	 * Returns the RunTaxReportingProcess presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RunTaxReportingProcess presentation only field.
	 * @see #setRunTaxReportingProcess
	 */
	public boolean getRunTaxReportingProcess()
	{
		return runTaxReportingProcess;
	}
		
	/**
	 * Sets the RunTaxReportingProcess presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RunTaxReportingProcess presentation only field.
	 * @see #getRunTaxReportingProcess
	 */
	public void setRunTaxReportingProcess(boolean value) {
		runTaxReportingProcess = value;
	}

	/**
	 * Returns the RunAbcProcess presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RunAbcProcess presentation only field.
	 * @see #setRunAbcProcess
	 */
	public boolean getRunAbcProcess()
	{
		return runAbcProcess;
	}
		
	/**
	 * Sets the RunAbcProcess presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RunAbcProcess presentation only field.
	 * @see #getRunAbcProcess
	 */
	public void setRunAbcProcess(boolean value) {
		runAbcProcess = value;
	}

	/**
	 * Returns the RunPendingPayProcess presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RunPendingPayProcess presentation only field.
	 * @see #setRunPendingPayProcess
	 */
	public boolean getRunPendingPayProcess()
	{
		return runPendingPayProcess;
	}
		
	/**
	 * Sets the RunPendingPayProcess presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RunPendingPayProcess presentation only field.
	 * @see #getRunPendingPayProcess
	 */
	public void setRunPendingPayProcess(boolean value) {
		runPendingPayProcess = value;
	}

	/**
	 * Returns the RunAccurredLiabilityExpense presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RunAccurredLiabilityExpense presentation only field.
	 * @see #setRunAccurredLiabilityExpense
	 */
	public boolean getRunAccurredLiabilityExpense()
	{
		return runAccurredLiabilityExpense;
	}
		
	/**
	 * Sets the RunAccurredLiabilityExpense presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RunAccurredLiabilityExpense presentation only field.
	 * @see #getRunAccurredLiabilityExpense
	 */
	public void setRunAccurredLiabilityExpense(boolean value) {
		runAccurredLiabilityExpense = value;
	}

	/**
	 * Returns the RunZeroCommDelete presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RunZeroCommDelete presentation only field.
	 * @see #setRunZeroCommDelete
	 */
	public boolean getRunZeroCommDelete()
	{
		return runZeroCommDelete;
	}
		
	/**
	 * Sets the RunZeroCommDelete presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RunZeroCommDelete presentation only field.
	 * @see #getRunZeroCommDelete
	 */
	public void setRunZeroCommDelete(boolean value) {
		runZeroCommDelete = value;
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
	 * Returns the LastChangeDte presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LastChangeDte presentation only field.
	 * @see #setLastChangeDte
	 */
	public Date getLastChangeDte()
	{
		return lastChangeDte;
	}
		
	/**
	 * Sets the LastChangeDte presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LastChangeDte presentation only field.
	 * @see #getLastChangeDte
	 */
	public void setLastChangeDte(Date value) {
		lastChangeDte = value;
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
	 * Returns the RunDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RunDate presentation only field.
	 * @see #setRunDate
	 */
	public Date getRunDate()
	{
		return runDate;
	}
		
	/**
	 * Sets the RunDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RunDate presentation only field.
	 * @see #getRunDate
	 */
	public void setRunDate(Date value) {
		runDate = value;
	}

	/**
	 * Returns the IsRollOverParametersDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IsRollOverParametersDialogVisible presentation only field.
	 * @see #setIsRollOverParametersDialogVisible
	 */
	public boolean getIsRollOverParametersDialogVisible()
	{
		return isRollOverParametersDialogVisible;
	}
		
	/**
	 * Sets the IsRollOverParametersDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IsRollOverParametersDialogVisible presentation only field.
	 * @see #getIsRollOverParametersDialogVisible
	 */
	public void setIsRollOverParametersDialogVisible(boolean value) {
		isRollOverParametersDialogVisible = value;
	}

	/**
	 * Returns the IsAbcParametersDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IsAbcParametersDialogVisible presentation only field.
	 * @see #setIsAbcParametersDialogVisible
	 */
	public boolean getIsAbcParametersDialogVisible()
	{
		return isAbcParametersDialogVisible;
	}
		
	/**
	 * Sets the IsAbcParametersDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IsAbcParametersDialogVisible presentation only field.
	 * @see #getIsAbcParametersDialogVisible
	 */
	public void setIsAbcParametersDialogVisible(boolean value) {
		isAbcParametersDialogVisible = value;
	}

	/**
	 * Returns the AbcCompanyCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AbcCompanyCode presentation only field.
	 * @see #setAbcCompanyCode
	 */
	public String getAbcCompanyCode()
	{
		return abcCompanyCode;
	}
		
	/**
	 * Sets the AbcCompanyCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AbcCompanyCode presentation only field.
	 * @see #getAbcCompanyCode
	 */
	public void setAbcCompanyCode(String value) {
		abcCompanyCode = value;
	}

	
	public org.primefaces.model.DualListModel getAbcProductCodeDualList()
	{
		return abcProductCodeDualList;
	}
	
	public void setAbcProductCodeDualList(org.primefaces.model.DualListModel value) {

		abcProductCodeDualList = value;
	}

	/**
	 * Returns the LimitFileDateInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LimitFileDateInd presentation only field.
	 * @see #setLimitFileDateInd
	 */
	public boolean getLimitFileDateInd()
	{
		return limitFileDateInd;
	}
		
	/**
	 * Sets the LimitFileDateInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LimitFileDateInd presentation only field.
	 * @see #getLimitFileDateInd
	 */
	public void setLimitFileDateInd(boolean value) {
		limitFileDateInd = value;
	}

	/**
	 * Returns the FileDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FileDate presentation only field.
	 * @see #setFileDate
	 */
	public Date getFileDate()
	{
		return fileDate;
	}
		
	/**
	 * Sets the FileDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FileDate presentation only field.
	 * @see #getFileDate
	 */
	public void setFileDate(Date value) {
		fileDate = value;
	}

	/**
	 * Returns the ValuationBeginDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ValuationBeginDate presentation only field.
	 * @see #setValuationBeginDate
	 */
	public Date getValuationBeginDate()
	{
		return valuationBeginDate;
	}
		
	/**
	 * Sets the ValuationBeginDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ValuationBeginDate presentation only field.
	 * @see #getValuationBeginDate
	 */
	public void setValuationBeginDate(Date value) {
		valuationBeginDate = value;
	}

	/**
	 * Returns the ValuationEndDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ValuationEndDate presentation only field.
	 * @see #setValuationEndDate
	 */
	public Date getValuationEndDate()
	{
		return valuationEndDate;
	}
		
	/**
	 * Sets the ValuationEndDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ValuationEndDate presentation only field.
	 * @see #getValuationEndDate
	 */
	public void setValuationEndDate(Date value) {
		valuationEndDate = value;
	}

	/**
	 * Returns the IsTaxReportParametersDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IsTaxReportParametersDialogVisible presentation only field.
	 * @see #setIsTaxReportParametersDialogVisible
	 */
	public boolean getIsTaxReportParametersDialogVisible()
	{
		return isTaxReportParametersDialogVisible;
	}
		
	/**
	 * Sets the IsTaxReportParametersDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IsTaxReportParametersDialogVisible presentation only field.
	 * @see #getIsTaxReportParametersDialogVisible
	 */
	public void setIsTaxReportParametersDialogVisible(boolean value) {
		isTaxReportParametersDialogVisible = value;
	}

	/**
	 * Returns the CompanyCd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CompanyCd presentation only field.
	 * @see #setCompanyCd
	 */
	public String getCompanyCd()
	{
		return companyCd;
	}
		
	/**
	 * Sets the CompanyCd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CompanyCd presentation only field.
	 * @see #getCompanyCd
	 */
	public void setCompanyCd(String value) {
		companyCd = value;
	}

	/**
	 * Returns the TaxReportEndDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TaxReportEndDate presentation only field.
	 * @see #setTaxReportEndDate
	 */
	public Date getTaxReportEndDate()
	{
		return taxReportEndDate;
	}
		
	/**
	 * Sets the TaxReportEndDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TaxReportEndDate presentation only field.
	 * @see #getTaxReportEndDate
	 */
	public void setTaxReportEndDate(Date value) {
		taxReportEndDate = value;
	}

	/**
	 * Returns the ProductCodes presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProductCodes presentation only field.
	 * @see #setProductCodes
	 */
	public String getProductCodes()
	{
		return productCodes;
	}
		
	/**
	 * Sets the ProductCodes presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProductCodes presentation only field.
	 * @see #getProductCodes
	 */
	public void setProductCodes(String value) {
		productCodes = value;
	}

	/**
	 * Returns the ExtractReportInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ExtractReportInd presentation only field.
	 * @see #setExtractReportInd
	 */
	public String getExtractReportInd()
	{
		return extractReportInd;
	}
		
	/**
	 * Sets the ExtractReportInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ExtractReportInd presentation only field.
	 * @see #getExtractReportInd
	 */
	public void setExtractReportInd(String value) {
		extractReportInd = value;
	}

	/**
	 * Returns the TransactionCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TransactionCode presentation only field.
	 * @see #setTransactionCode
	 */
	public String getTransactionCode()
	{
		return transactionCode;
	}
		
	/**
	 * Sets the TransactionCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TransactionCode presentation only field.
	 * @see #getTransactionCode
	 */
	public void setTransactionCode(String value) {
		transactionCode = value;
	}

	/**
	 * Returns the ControlDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ControlDate presentation only field.
	 * @see #setControlDate
	 */
	public Date getControlDate()
	{
		return controlDate;
	}
		
	/**
	 * Sets the ControlDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ControlDate presentation only field.
	 * @see #getControlDate
	 */
	public void setControlDate(Date value) {
		controlDate = value;
	}

	/**
	 * Returns the SycFileCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SycFileCode presentation only field.
	 * @see #setSycFileCode
	 */
	public String getSycFileCode()
	{
		return sycFileCode;
	}
		
	/**
	 * Sets the SycFileCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SycFileCode presentation only field.
	 * @see #getSycFileCode
	 */
	public void setSycFileCode(String value) {
		sycFileCode = value;
	}

	/**
	 * Returns the ExtractW2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ExtractW2 presentation only field.
	 * @see #setExtractW2
	 */
	public boolean getExtractW2()
	{
		return extractW2;
	}
		
	/**
	 * Sets the ExtractW2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ExtractW2 presentation only field.
	 * @see #getExtractW2
	 */
	public void setExtractW2(boolean value) {
		extractW2 = value;
	}

	/**
	 * Returns the ExtractW2G presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ExtractW2G presentation only field.
	 * @see #setExtractW2G
	 */
	public boolean getExtractW2G()
	{
		return extractW2G;
	}
		
	/**
	 * Sets the ExtractW2G presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ExtractW2G presentation only field.
	 * @see #getExtractW2G
	 */
	public void setExtractW2G(boolean value) {
		extractW2G = value;
	}

	/**
	 * Returns the Extract1024S presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Extract1024S presentation only field.
	 * @see #setExtract1024S
	 */
	public boolean getExtract1024S()
	{
		return extract1024S;
	}
		
	/**
	 * Sets the Extract1024S presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Extract1024S presentation only field.
	 * @see #getExtract1024S
	 */
	public void setExtract1024S(boolean value) {
		extract1024S = value;
	}

	/**
	 * Returns the Print1099IForm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Print1099IForm presentation only field.
	 * @see #setPrint1099IForm
	 */
	public boolean getPrint1099IForm()
	{
		return print1099IForm;
	}
		
	/**
	 * Sets the Print1099IForm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Print1099IForm presentation only field.
	 * @see #getPrint1099IForm
	 */
	public void setPrint1099IForm(boolean value) {
		print1099IForm = value;
	}

	/**
	 * Returns the Print1099ITape presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Print1099ITape presentation only field.
	 * @see #setPrint1099ITape
	 */
	public boolean getPrint1099ITape()
	{
		return print1099ITape;
	}
		
	/**
	 * Sets the Print1099ITape presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Print1099ITape presentation only field.
	 * @see #getPrint1099ITape
	 */
	public void setPrint1099ITape(boolean value) {
		print1099ITape = value;
	}

	/**
	 * Returns the Print1099MForm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Print1099MForm presentation only field.
	 * @see #setPrint1099MForm
	 */
	public boolean getPrint1099MForm()
	{
		return print1099MForm;
	}
		
	/**
	 * Sets the Print1099MForm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Print1099MForm presentation only field.
	 * @see #getPrint1099MForm
	 */
	public void setPrint1099MForm(boolean value) {
		print1099MForm = value;
	}

	/**
	 * Returns the Print1099MTape presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Print1099MTape presentation only field.
	 * @see #setPrint1099MTape
	 */
	public boolean getPrint1099MTape()
	{
		return print1099MTape;
	}
		
	/**
	 * Sets the Print1099MTape presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Print1099MTape presentation only field.
	 * @see #getPrint1099MTape
	 */
	public void setPrint1099MTape(boolean value) {
		print1099MTape = value;
	}

	/**
	 * Returns the Print1099RForm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Print1099RForm presentation only field.
	 * @see #setPrint1099RForm
	 */
	public boolean getPrint1099RForm()
	{
		return print1099RForm;
	}
		
	/**
	 * Sets the Print1099RForm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Print1099RForm presentation only field.
	 * @see #getPrint1099RForm
	 */
	public void setPrint1099RForm(boolean value) {
		print1099RForm = value;
	}

	/**
	 * Returns the Print1099RTape presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Print1099RTape presentation only field.
	 * @see #setPrint1099RTape
	 */
	public boolean getPrint1099RTape()
	{
		return print1099RTape;
	}
		
	/**
	 * Sets the Print1099RTape presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Print1099RTape presentation only field.
	 * @see #getPrint1099RTape
	 */
	public void setPrint1099RTape(boolean value) {
		print1099RTape = value;
	}

	/**
	 * Returns the Print5498Form presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Print5498Form presentation only field.
	 * @see #setPrint5498Form
	 */
	public boolean getPrint5498Form()
	{
		return print5498Form;
	}
		
	/**
	 * Sets the Print5498Form presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Print5498Form presentation only field.
	 * @see #getPrint5498Form
	 */
	public void setPrint5498Form(boolean value) {
		print5498Form = value;
	}

	/**
	 * Returns the Print5498Tape presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Print5498Tape presentation only field.
	 * @see #setPrint5498Tape
	 */
	public boolean getPrint5498Tape()
	{
		return print5498Tape;
	}
		
	/**
	 * Sets the Print5498Tape presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Print5498Tape presentation only field.
	 * @see #getPrint5498Tape
	 */
	public void setPrint5498Tape(boolean value) {
		print5498Tape = value;
	}

	/**
	 * Returns the ProcessFromDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProcessFromDate presentation only field.
	 * @see #setProcessFromDate
	 */
	public Date getProcessFromDate()
	{
		return processFromDate;
	}
		
	/**
	 * Sets the ProcessFromDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProcessFromDate presentation only field.
	 * @see #getProcessFromDate
	 */
	public void setProcessFromDate(Date value) {
		processFromDate = value;
	}

	/**
	 * Returns the ProcessToDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProcessToDate presentation only field.
	 * @see #setProcessToDate
	 */
	public Date getProcessToDate()
	{
		return processToDate;
	}
		
	/**
	 * Sets the ProcessToDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProcessToDate presentation only field.
	 * @see #getProcessToDate
	 */
	public void setProcessToDate(Date value) {
		processToDate = value;
	}

	/**
	 * Returns the TaxYear presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TaxYear presentation only field.
	 * @see #setTaxYear
	 */
	public String getTaxYear()
	{
		return taxYear;
	}
		
	/**
	 * Sets the TaxYear presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TaxYear presentation only field.
	 * @see #getTaxYear
	 */
	public void setTaxYear(String value) {
		taxYear = value;
	}

	/**
	 * Returns the CombineInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CombineInd presentation only field.
	 * @see #setCombineInd
	 */
	public String getCombineInd()
	{
		return combineInd;
	}
		
	/**
	 * Sets the CombineInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CombineInd presentation only field.
	 * @see #getCombineInd
	 */
	public void setCombineInd(String value) {
		combineInd = value;
	}

	/**
	 * Returns the PayerCntrlNum presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PayerCntrlNum presentation only field.
	 * @see #setPayerCntrlNum
	 */
	public String getPayerCntrlNum()
	{
		return payerCntrlNum;
	}
		
	/**
	 * Sets the PayerCntrlNum presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PayerCntrlNum presentation only field.
	 * @see #getPayerCntrlNum
	 */
	public void setPayerCntrlNum(String value) {
		payerCntrlNum = value;
	}

	/**
	 * Returns the ServBureauInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ServBureauInd presentation only field.
	 * @see #setServBureauInd
	 */
	public boolean getServBureauInd()
	{
		return servBureauInd;
	}
		
	/**
	 * Sets the ServBureauInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ServBureauInd presentation only field.
	 * @see #getServBureauInd
	 */
	public void setServBureauInd(boolean value) {
		servBureauInd = value;
	}

	/**
	 * Returns the TestCorrectInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TestCorrectInd presentation only field.
	 * @see #setTestCorrectInd
	 */
	public String getTestCorrectInd()
	{
		return testCorrectInd;
	}
		
	/**
	 * Sets the TestCorrectInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TestCorrectInd presentation only field.
	 * @see #getTestCorrectInd
	 */
	public void setTestCorrectInd(String value) {
		testCorrectInd = value;
	}

	/**
	 * Returns the TransactionInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TransactionInd presentation only field.
	 * @see #setTransactionInd
	 */
	public String getTransactionInd()
	{
		return transactionInd;
	}
		
	/**
	 * Sets the TransactionInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TransactionInd presentation only field.
	 * @see #getTransactionInd
	 */
	public void setTransactionInd(String value) {
		transactionInd = value;
	}

	/**
	 * Returns the WithHoldDateInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the WithHoldDateInd presentation only field.
	 * @see #setWithHoldDateInd
	 */
	public String getWithHoldDateInd()
	{
		return withHoldDateInd;
	}
		
	/**
	 * Sets the WithHoldDateInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the WithHoldDateInd presentation only field.
	 * @see #getWithHoldDateInd
	 */
	public void setWithHoldDateInd(String value) {
		withHoldDateInd = value;
	}

	/**
	 * Returns the TransmitterName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TransmitterName presentation only field.
	 * @see #setTransmitterName
	 */
	public String getTransmitterName()
	{
		return transmitterName;
	}
		
	/**
	 * Sets the TransmitterName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TransmitterName presentation only field.
	 * @see #getTransmitterName
	 */
	public void setTransmitterName(String value) {
		transmitterName = value;
	}

	/**
	 * Returns the TransmitterId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TransmitterId presentation only field.
	 * @see #setTransmitterId
	 */
	public String getTransmitterId()
	{
		return transmitterId;
	}
		
	/**
	 * Sets the TransmitterId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TransmitterId presentation only field.
	 * @see #getTransmitterId
	 */
	public void setTransmitterId(String value) {
		transmitterId = value;
	}

	/**
	 * Returns the TransmitterCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TransmitterCode presentation only field.
	 * @see #setTransmitterCode
	 */
	public String getTransmitterCode()
	{
		return transmitterCode;
	}
		
	/**
	 * Sets the TransmitterCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TransmitterCode presentation only field.
	 * @see #getTransmitterCode
	 */
	public void setTransmitterCode(String value) {
		transmitterCode = value;
	}

	/**
	 * Returns the TransmitterAddr presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TransmitterAddr presentation only field.
	 * @see #setTransmitterAddr
	 */
	public String getTransmitterAddr()
	{
		return transmitterAddr;
	}
		
	/**
	 * Sets the TransmitterAddr presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TransmitterAddr presentation only field.
	 * @see #getTransmitterAddr
	 */
	public void setTransmitterAddr(String value) {
		transmitterAddr = value;
	}

	/**
	 * Returns the TransmitterCity presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TransmitterCity presentation only field.
	 * @see #setTransmitterCity
	 */
	public String getTransmitterCity()
	{
		return transmitterCity;
	}
		
	/**
	 * Sets the TransmitterCity presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TransmitterCity presentation only field.
	 * @see #getTransmitterCity
	 */
	public void setTransmitterCity(String value) {
		transmitterCity = value;
	}

	/**
	 * Returns the TransmitterState presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TransmitterState presentation only field.
	 * @see #setTransmitterState
	 */
	public String getTransmitterState()
	{
		return transmitterState;
	}
		
	/**
	 * Sets the TransmitterState presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TransmitterState presentation only field.
	 * @see #getTransmitterState
	 */
	public void setTransmitterState(String value) {
		transmitterState = value;
	}

	/**
	 * Returns the TransmitterZip presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TransmitterZip presentation only field.
	 * @see #setTransmitterZip
	 */
	public String getTransmitterZip()
	{
		return transmitterZip;
	}
		
	/**
	 * Sets the TransmitterZip presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TransmitterZip presentation only field.
	 * @see #getTransmitterZip
	 */
	public void setTransmitterZip(String value) {
		transmitterZip = value;
	}

	/**
	 * Returns the FilerReturnName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FilerReturnName presentation only field.
	 * @see #setFilerReturnName
	 */
	public String getFilerReturnName()
	{
		return filerReturnName;
	}
		
	/**
	 * Sets the FilerReturnName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FilerReturnName presentation only field.
	 * @see #getFilerReturnName
	 */
	public void setFilerReturnName(String value) {
		filerReturnName = value;
	}

	/**
	 * Returns the FilerReturnAddr presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FilerReturnAddr presentation only field.
	 * @see #setFilerReturnAddr
	 */
	public String getFilerReturnAddr()
	{
		return filerReturnAddr;
	}
		
	/**
	 * Sets the FilerReturnAddr presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FilerReturnAddr presentation only field.
	 * @see #getFilerReturnAddr
	 */
	public void setFilerReturnAddr(String value) {
		filerReturnAddr = value;
	}

	/**
	 * Returns the FilerReturnCity presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FilerReturnCity presentation only field.
	 * @see #setFilerReturnCity
	 */
	public String getFilerReturnCity()
	{
		return filerReturnCity;
	}
		
	/**
	 * Sets the FilerReturnCity presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FilerReturnCity presentation only field.
	 * @see #getFilerReturnCity
	 */
	public void setFilerReturnCity(String value) {
		filerReturnCity = value;
	}

	/**
	 * Returns the FilerReturnState presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FilerReturnState presentation only field.
	 * @see #setFilerReturnState
	 */
	public String getFilerReturnState()
	{
		return filerReturnState;
	}
		
	/**
	 * Sets the FilerReturnState presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FilerReturnState presentation only field.
	 * @see #getFilerReturnState
	 */
	public void setFilerReturnState(String value) {
		filerReturnState = value;
	}

	/**
	 * Returns the FilerReturnZip presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FilerReturnZip presentation only field.
	 * @see #setFilerReturnZip
	 */
	public String getFilerReturnZip()
	{
		return filerReturnZip;
	}
		
	/**
	 * Sets the FilerReturnZip presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FilerReturnZip presentation only field.
	 * @see #getFilerReturnZip
	 */
	public void setFilerReturnZip(String value) {
		filerReturnZip = value;
	}

	/**
	 * Returns the IsEcAcLiabilityParametersDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IsEcAcLiabilityParametersDialogVisible presentation only field.
	 * @see #setIsEcAcLiabilityParametersDialogVisible
	 */
	public boolean getIsEcAcLiabilityParametersDialogVisible()
	{
		return isEcAcLiabilityParametersDialogVisible;
	}
		
	/**
	 * Sets the IsEcAcLiabilityParametersDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IsEcAcLiabilityParametersDialogVisible presentation only field.
	 * @see #getIsEcAcLiabilityParametersDialogVisible
	 */
	public void setIsEcAcLiabilityParametersDialogVisible(boolean value) {
		isEcAcLiabilityParametersDialogVisible = value;
	}

	/**
	 * Returns the CompanyCD presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CompanyCD presentation only field.
	 * @see #setCompanyCD
	 */
	public String getCompanyCD()
	{
		return companyCD;
	}
		
	/**
	 * Sets the CompanyCD presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CompanyCD presentation only field.
	 * @see #getCompanyCD
	 */
	public void setCompanyCD(String value) {
		companyCD = value;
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
	 * Returns the ProcessReqType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProcessReqType presentation only field.
	 * @see #setProcessReqType
	 */
	public String getProcessReqType()
	{
		return processReqType;
	}
		
	/**
	 * Sets the ProcessReqType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProcessReqType presentation only field.
	 * @see #getProcessReqType
	 */
	public void setProcessReqType(String value) {
		processReqType = value;
	}

	/**
	 * Returns the PendPayCompanyCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PendPayCompanyCode presentation only field.
	 * @see #setPendPayCompanyCode
	 */
	public String getPendPayCompanyCode()
	{
		return pendPayCompanyCode;
	}
		
	/**
	 * Sets the PendPayCompanyCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PendPayCompanyCode presentation only field.
	 * @see #getPendPayCompanyCode
	 */
	public void setPendPayCompanyCode(String value) {
		pendPayCompanyCode = value;
	}

	/**
	 * Returns the PurgeDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PurgeDate presentation only field.
	 * @see #setPurgeDate
	 */
	public Date getPurgeDate()
	{
		return purgeDate;
	}
		
	/**
	 * Sets the PurgeDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PurgeDate presentation only field.
	 * @see #getPurgeDate
	 */
	public void setPurgeDate(Date value) {
		purgeDate = value;
	}

	/**
	 * Returns the IsPendPayParametersDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IsPendPayParametersDialogVisible presentation only field.
	 * @see #setIsPendPayParametersDialogVisible
	 */
	public boolean getIsPendPayParametersDialogVisible()
	{
		return isPendPayParametersDialogVisible;
	}
		
	/**
	 * Sets the IsPendPayParametersDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IsPendPayParametersDialogVisible presentation only field.
	 * @see #getIsPendPayParametersDialogVisible
	 */
	public void setIsPendPayParametersDialogVisible(boolean value) {
		isPendPayParametersDialogVisible = value;
	}

	/**
	 * Returns the IsZeroCommDeleteParametersDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IsZeroCommDeleteParametersDialogVisible presentation only field.
	 * @see #setIsZeroCommDeleteParametersDialogVisible
	 */
	public boolean getIsZeroCommDeleteParametersDialogVisible()
	{
		return isZeroCommDeleteParametersDialogVisible;
	}
		
	/**
	 * Sets the IsZeroCommDeleteParametersDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IsZeroCommDeleteParametersDialogVisible presentation only field.
	 * @see #getIsZeroCommDeleteParametersDialogVisible
	 */
	public void setIsZeroCommDeleteParametersDialogVisible(boolean value) {
		isZeroCommDeleteParametersDialogVisible = value;
	}

	/**
	 * Returns the ZeroCommCompanyCodes presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ZeroCommCompanyCodes presentation only field.
	 * @see #setZeroCommCompanyCodes
	 */
	public List<String> getZeroCommCompanyCodes()
	{
		return zeroCommCompanyCodes;
	}
		
	/**
	 * Sets the ZeroCommCompanyCodes presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ZeroCommCompanyCodes presentation only field.
	 * @see #getZeroCommCompanyCodes
	 */
	public void setZeroCommCompanyCodes(List<String> value) {
		zeroCommCompanyCodes = value;
	}



    /**
	 * Returns the JSF UI component for the CycleParmModel table.
	 * @return the JSF UI component for the CycleParmModel table.
	 */
	public CustomHtmlDataTable getCycleParmModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:CycleParmModel"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getCycleParmModelColumnClasses()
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
		buf.append("list-column-left,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	/**
	 * Selected rows for cycleParmModel table.
	 */
	private String cycleParmModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the CycleParmModel table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setCycleParmModelSelectedRows
	 */
		public String getCycleParmModelSelectedRows() {
		return cycleParmModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void cycleParmModelClearSelectedRows(ActionEvent e) {
		//cycleParmModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the CycleParmModel table. 
	 * @param value the new selected rows.
	 * @see #getCycleParmModelSelectedRows
	 */
	public void setCycleParmModelSelectedRows(String value) {
		cycleParmModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table cycleParmModel.
	 * @return the selected object from table cycleParmModel.
	 */
	protected CycleParmModel getCycleParmModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getCycleParmModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (CycleParmModel) cycleParmModelTableModel.get(Integer.parseInt(rowIndex));
	}

	private int cycleParmModelDataScrollerPage = 1;
    
    public int getCycleParmModelDataScrollerPage() {
    	return cycleParmModelDataScrollerPage;
    }
    
    public void setCycleParmModelDataScrollerPage(int page) {
    	this.cycleParmModelDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void cycleParmModelDataClearSelectedPage() {
    	cycleParmModelDataScrollerPage = 1;
    }
    
    /**
     *	Set the CycleParmModelDataScroller to the last page.
     */
    public void setCycleParmModelDataScrollerToLastPage()
    {
    	getCycleParmModelTableComponent().gotoLastPage();
    }
    




	
	/**
	 * Sorter for cycleParmModel table.
	 */
	protected SortHelper cycleParmModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the CycleParmModel table.
	 * @return the SortHelper object for the CycleParmModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getCycleParmModelSorter() {
		return cycleParmModelSorter;
	}
	
    /**
	 * Data model for cycleParmModel table.
	 */
	protected List cycleParmModelTableModel = null;

    /**
	 * Returns the data model for the cycleParmModel table.
	 * @return the data model for the cycleParmModel table.
	 */
	public List getCycleParmModelTableModel()
	{	
		List valuesBO = getCycleParmModel();

		// Build a new list so sorting doesn't affect business object.
		cycleParmModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			cycleParmModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		cycleParmModelSorter.sort(cycleParmModelTableModel);

		return cycleParmModelTableModel;
	}
	


    /**
	 * Returns the JSF UI component for the CycleYearRollOverModel table.
	 * @return the JSF UI component for the CycleYearRollOverModel table.
	 */
	public CustomHtmlDataTable getCycleYearRollOverModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:CycleYearRollOverModel"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getCycleYearRollOverModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	/**
	 * Selected rows for cycleYearRollOverModel table.
	 */
	private String cycleYearRollOverModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the CycleYearRollOverModel table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setCycleYearRollOverModelSelectedRows
	 */
		public String getCycleYearRollOverModelSelectedRows() {
		return cycleYearRollOverModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void cycleYearRollOverModelClearSelectedRows(ActionEvent e) {
		//cycleYearRollOverModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the CycleYearRollOverModel table. 
	 * @param value the new selected rows.
	 * @see #getCycleYearRollOverModelSelectedRows
	 */
	public void setCycleYearRollOverModelSelectedRows(String value) {
		cycleYearRollOverModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table cycleYearRollOverModel.
	 * @return the selected object from table cycleYearRollOverModel.
	 */
	protected CycleYearRollOverModel getCycleYearRollOverModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getCycleYearRollOverModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (CycleYearRollOverModel) cycleYearRollOverModelTableModel.get(Integer.parseInt(rowIndex));
	}

	private int cycleYearRollOverModelDataScrollerPage = 1;
    
    public int getCycleYearRollOverModelDataScrollerPage() {
    	return cycleYearRollOverModelDataScrollerPage;
    }
    
    public void setCycleYearRollOverModelDataScrollerPage(int page) {
    	this.cycleYearRollOverModelDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void cycleYearRollOverModelDataClearSelectedPage() {
    	cycleYearRollOverModelDataScrollerPage = 1;
    }
    
    /**
     *	Set the CycleYearRollOverModelDataScroller to the last page.
     */
    public void setCycleYearRollOverModelDataScrollerToLastPage()
    {
    	getCycleYearRollOverModelTableComponent().gotoLastPage();
    }
    




	
	/**
	 * Sorter for cycleYearRollOverModel table.
	 */
	protected SortHelper cycleYearRollOverModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the CycleYearRollOverModel table.
	 * @return the SortHelper object for the CycleYearRollOverModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getCycleYearRollOverModelSorter() {
		return cycleYearRollOverModelSorter;
	}
	
    /**
	 * Data model for cycleYearRollOverModel table.
	 */
	protected List cycleYearRollOverModelTableModel = null;

    /**
	 * Returns the data model for the cycleYearRollOverModel table.
	 * @return the data model for the cycleYearRollOverModel table.
	 */
	public List getCycleYearRollOverModelTableModel()
	{	
		List valuesBO = getCycleYearRollOverModel();

		// Build a new list so sorting doesn't affect business object.
		cycleYearRollOverModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			cycleYearRollOverModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		cycleYearRollOverModelSorter.sort(cycleYearRollOverModelTableModel);

		return cycleYearRollOverModelTableModel;
	}
	


    /**
	 * Returns the JSF UI component for the CycleABCExtractModel table.
	 * @return the JSF UI component for the CycleABCExtractModel table.
	 */
	public CustomHtmlDataTable getCycleABCExtractModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:CycleABCExtractModel"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getCycleABCExtractModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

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
	 * Selected rows for cycleABCExtractModel table.
	 */
	private String cycleABCExtractModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the CycleABCExtractModel table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setCycleABCExtractModelSelectedRows
	 */
		public String getCycleABCExtractModelSelectedRows() {
		return cycleABCExtractModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void cycleABCExtractModelClearSelectedRows(ActionEvent e) {
		//cycleABCExtractModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the CycleABCExtractModel table. 
	 * @param value the new selected rows.
	 * @see #getCycleABCExtractModelSelectedRows
	 */
	public void setCycleABCExtractModelSelectedRows(String value) {
		cycleABCExtractModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table cycleABCExtractModel.
	 * @return the selected object from table cycleABCExtractModel.
	 */
	protected CycleABCExtractModel getCycleABCExtractModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getCycleABCExtractModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (CycleABCExtractModel) cycleABCExtractModelTableModel.get(Integer.parseInt(rowIndex));
	}

	private int cycleABCExtractModelDataScrollerPage = 1;
    
    public int getCycleABCExtractModelDataScrollerPage() {
    	return cycleABCExtractModelDataScrollerPage;
    }
    
    public void setCycleABCExtractModelDataScrollerPage(int page) {
    	this.cycleABCExtractModelDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void cycleABCExtractModelDataClearSelectedPage() {
    	cycleABCExtractModelDataScrollerPage = 1;
    }
    
    /**
     *	Set the CycleABCExtractModelDataScroller to the last page.
     */
    public void setCycleABCExtractModelDataScrollerToLastPage()
    {
    	getCycleABCExtractModelTableComponent().gotoLastPage();
    }
    




	
	/**
	 * Sorter for cycleABCExtractModel table.
	 */
	protected SortHelper cycleABCExtractModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the CycleABCExtractModel table.
	 * @return the SortHelper object for the CycleABCExtractModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getCycleABCExtractModelSorter() {
		return cycleABCExtractModelSorter;
	}
	
    /**
	 * Data model for cycleABCExtractModel table.
	 */
	protected List cycleABCExtractModelTableModel = null;

    /**
	 * Returns the data model for the cycleABCExtractModel table.
	 * @return the data model for the cycleABCExtractModel table.
	 */
	public List getCycleABCExtractModelTableModel()
	{	
		List valuesBO = getCycleABCExtractModel();

		// Build a new list so sorting doesn't affect business object.
		cycleABCExtractModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			cycleABCExtractModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		cycleABCExtractModelSorter.sort(cycleABCExtractModelTableModel);

		return cycleABCExtractModelTableModel;
	}
	


    /**
	 * Returns the JSF UI component for the Cycle1099TaxModel table.
	 * @return the JSF UI component for the Cycle1099TaxModel table.
	 */
	public CustomHtmlDataTable getCycle1099TaxModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:Cycle1099TaxModel"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getCycle1099TaxModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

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
	 * Selected rows for cycle1099TaxModel table.
	 */
	private String cycle1099TaxModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the Cycle1099TaxModel table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setCycle1099TaxModelSelectedRows
	 */
		public String getCycle1099TaxModelSelectedRows() {
		return cycle1099TaxModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void cycle1099TaxModelClearSelectedRows(ActionEvent e) {
		//cycle1099TaxModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the Cycle1099TaxModel table. 
	 * @param value the new selected rows.
	 * @see #getCycle1099TaxModelSelectedRows
	 */
	public void setCycle1099TaxModelSelectedRows(String value) {
		cycle1099TaxModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table cycle1099TaxModel.
	 * @return the selected object from table cycle1099TaxModel.
	 */
	protected Cycle1099TaxModel getCycle1099TaxModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getCycle1099TaxModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (Cycle1099TaxModel) cycle1099TaxModelTableModel.get(Integer.parseInt(rowIndex));
	}

	private int cycle1099TaxModelDataScrollerPage = 1;
    
    public int getCycle1099TaxModelDataScrollerPage() {
    	return cycle1099TaxModelDataScrollerPage;
    }
    
    public void setCycle1099TaxModelDataScrollerPage(int page) {
    	this.cycle1099TaxModelDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void cycle1099TaxModelDataClearSelectedPage() {
    	cycle1099TaxModelDataScrollerPage = 1;
    }
    
    /**
     *	Set the Cycle1099TaxModelDataScroller to the last page.
     */
    public void setCycle1099TaxModelDataScrollerToLastPage()
    {
    	getCycle1099TaxModelTableComponent().gotoLastPage();
    }
    




	
	/**
	 * Sorter for cycle1099TaxModel table.
	 */
	protected SortHelper cycle1099TaxModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the Cycle1099TaxModel table.
	 * @return the SortHelper object for the Cycle1099TaxModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getCycle1099TaxModelSorter() {
		return cycle1099TaxModelSorter;
	}
	
    /**
	 * Data model for cycle1099TaxModel table.
	 */
	protected List cycle1099TaxModelTableModel = null;

    /**
	 * Returns the data model for the cycle1099TaxModel table.
	 * @return the data model for the cycle1099TaxModel table.
	 */
	public List getCycle1099TaxModelTableModel()
	{	
		List valuesBO = getCycle1099TaxModel();

		// Build a new list so sorting doesn't affect business object.
		cycle1099TaxModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			cycle1099TaxModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		cycle1099TaxModelSorter.sort(cycle1099TaxModelTableModel);

		return cycle1099TaxModelTableModel;
	}
	


    /**
	 * Returns the JSF UI component for the CycleCompExAccComLiabilityModel table.
	 * @return the JSF UI component for the CycleCompExAccComLiabilityModel table.
	 */
	public CustomHtmlDataTable getCycleCompExAccComLiabilityModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:CycleCompExAccComLiabilityModel"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getCycleCompExAccComLiabilityModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	/**
	 * Selected rows for cycleCompExAccComLiabilityModel table.
	 */
	private String cycleCompExAccComLiabilityModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the CycleCompExAccComLiabilityModel table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setCycleCompExAccComLiabilityModelSelectedRows
	 */
		public String getCycleCompExAccComLiabilityModelSelectedRows() {
		return cycleCompExAccComLiabilityModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void cycleCompExAccComLiabilityModelClearSelectedRows(ActionEvent e) {
		//cycleCompExAccComLiabilityModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the CycleCompExAccComLiabilityModel table. 
	 * @param value the new selected rows.
	 * @see #getCycleCompExAccComLiabilityModelSelectedRows
	 */
	public void setCycleCompExAccComLiabilityModelSelectedRows(String value) {
		cycleCompExAccComLiabilityModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table cycleCompExAccComLiabilityModel.
	 * @return the selected object from table cycleCompExAccComLiabilityModel.
	 */
	protected CycleCompExAccComLiabilityModel getCycleCompExAccComLiabilityModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getCycleCompExAccComLiabilityModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (CycleCompExAccComLiabilityModel) cycleCompExAccComLiabilityModelTableModel.get(Integer.parseInt(rowIndex));
	}

	private int cycleCompExAccComLiabilityModelDataScrollerPage = 1;
    
    public int getCycleCompExAccComLiabilityModelDataScrollerPage() {
    	return cycleCompExAccComLiabilityModelDataScrollerPage;
    }
    
    public void setCycleCompExAccComLiabilityModelDataScrollerPage(int page) {
    	this.cycleCompExAccComLiabilityModelDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void cycleCompExAccComLiabilityModelDataClearSelectedPage() {
    	cycleCompExAccComLiabilityModelDataScrollerPage = 1;
    }
    
    /**
     *	Set the CycleCompExAccComLiabilityModelDataScroller to the last page.
     */
    public void setCycleCompExAccComLiabilityModelDataScrollerToLastPage()
    {
    	getCycleCompExAccComLiabilityModelTableComponent().gotoLastPage();
    }
    




	
	/**
	 * Sorter for cycleCompExAccComLiabilityModel table.
	 */
	protected SortHelper cycleCompExAccComLiabilityModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the CycleCompExAccComLiabilityModel table.
	 * @return the SortHelper object for the CycleCompExAccComLiabilityModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getCycleCompExAccComLiabilityModelSorter() {
		return cycleCompExAccComLiabilityModelSorter;
	}
	
    /**
	 * Data model for cycleCompExAccComLiabilityModel table.
	 */
	protected List cycleCompExAccComLiabilityModelTableModel = null;

    /**
	 * Returns the data model for the cycleCompExAccComLiabilityModel table.
	 * @return the data model for the cycleCompExAccComLiabilityModel table.
	 */
	public List getCycleCompExAccComLiabilityModelTableModel()
	{	
		List valuesBO = getCycleCompExAccComLiabilityModel();

		// Build a new list so sorting doesn't affect business object.
		cycleCompExAccComLiabilityModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			cycleCompExAccComLiabilityModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		cycleCompExAccComLiabilityModelSorter.sort(cycleCompExAccComLiabilityModelTableModel);

		return cycleCompExAccComLiabilityModelTableModel;
	}
	


    /**
	 * Returns the JSF UI component for the CyclePendPayPurgeModel table.
	 * @return the JSF UI component for the CyclePendPayPurgeModel table.
	 */
	public CustomHtmlDataTable getCyclePendPayPurgeModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:CyclePendPayPurgeModel"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getCyclePendPayPurgeModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	/**
	 * Selected rows for cyclePendPayPurgeModel table.
	 */
	private String cyclePendPayPurgeModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the CyclePendPayPurgeModel table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setCyclePendPayPurgeModelSelectedRows
	 */
		public String getCyclePendPayPurgeModelSelectedRows() {
		return cyclePendPayPurgeModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void cyclePendPayPurgeModelClearSelectedRows(ActionEvent e) {
		//cyclePendPayPurgeModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the CyclePendPayPurgeModel table. 
	 * @param value the new selected rows.
	 * @see #getCyclePendPayPurgeModelSelectedRows
	 */
	public void setCyclePendPayPurgeModelSelectedRows(String value) {
		cyclePendPayPurgeModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table cyclePendPayPurgeModel.
	 * @return the selected object from table cyclePendPayPurgeModel.
	 */
	protected CyclePendPayPurgeModel getCyclePendPayPurgeModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getCyclePendPayPurgeModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (CyclePendPayPurgeModel) cyclePendPayPurgeModelTableModel.get(Integer.parseInt(rowIndex));
	}

	private int cyclePendPayPurgeModelDataScrollerPage = 1;
    
    public int getCyclePendPayPurgeModelDataScrollerPage() {
    	return cyclePendPayPurgeModelDataScrollerPage;
    }
    
    public void setCyclePendPayPurgeModelDataScrollerPage(int page) {
    	this.cyclePendPayPurgeModelDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void cyclePendPayPurgeModelDataClearSelectedPage() {
    	cyclePendPayPurgeModelDataScrollerPage = 1;
    }
    
    /**
     *	Set the CyclePendPayPurgeModelDataScroller to the last page.
     */
    public void setCyclePendPayPurgeModelDataScrollerToLastPage()
    {
    	getCyclePendPayPurgeModelTableComponent().gotoLastPage();
    }
    




	
	/**
	 * Sorter for cyclePendPayPurgeModel table.
	 */
	protected SortHelper cyclePendPayPurgeModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the CyclePendPayPurgeModel table.
	 * @return the SortHelper object for the CyclePendPayPurgeModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getCyclePendPayPurgeModelSorter() {
		return cyclePendPayPurgeModelSorter;
	}
	
    /**
	 * Data model for cyclePendPayPurgeModel table.
	 */
	protected List cyclePendPayPurgeModelTableModel = null;

    /**
	 * Returns the data model for the cyclePendPayPurgeModel table.
	 * @return the data model for the cyclePendPayPurgeModel table.
	 */
	public List getCyclePendPayPurgeModelTableModel()
	{	
		List valuesBO = getCyclePendPayPurgeModel();

		// Build a new list so sorting doesn't affect business object.
		cyclePendPayPurgeModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			cyclePendPayPurgeModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		cyclePendPayPurgeModelSorter.sort(cyclePendPayPurgeModelTableModel);

		return cyclePendPayPurgeModelTableModel;
	}
	

	/**
	 * Build list of choices for cycleQualifier.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCycleQualifierOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "CYCLEQUALIFIER");
	}
	/**
	 * Build list of choices for sourceDB.
	 * @return the list of choices.
	 */
	public List<SelectItem> getSourceDBOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	/**
	 * Build list of choices for targetDB.
	 * @return the list of choices.
	 */
	public List<SelectItem> getTargetDBOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	/**
	 * Build list of choices for compRuleSource.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCompRuleSourceOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "CompRulesSource");
	}
	/**
	 * Build list of choices for companyCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCompanyCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "CompanyCode");
	}
	/**
	 * Build list of choices for abcCompanyCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAbcCompanyCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "CompanyCode");
	}
	/**
	 * Build list of choices for companyCd.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCompanyCdOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "1099_COMPANYCODE");
	}
	/**
	 * Build list of choices for productCodes.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProductCodesOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "1099_PRODUCT");
	}
	/**
	 * Build list of choices for extractReportInd.
	 * @return the list of choices.
	 */
	public List<SelectItem> getExtractReportIndOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ExtractReportInd");
	}
	/**
	 * Build list of choices for taxYear.
	 * @return the list of choices.
	 */
	public List<SelectItem> getTaxYearOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "TAX_YEAR");
	}
	/**
	 * Build list of choices for combineInd.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCombineIndOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "COMBINE_IND");
	}
	/**
	 * Build list of choices for testCorrectInd.
	 * @return the list of choices.
	 */
	public List<SelectItem> getTestCorrectIndOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "TEST_CORRECTION_IND");
	}
	/**
	 * Build list of choices for transactionInd.
	 * @return the list of choices.
	 */
	public List<SelectItem> getTransactionIndOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "1099_Trans_Ind");
	}
	/**
	 * Build list of choices for withHoldDateInd.
	 * @return the list of choices.
	 */
	public List<SelectItem> getWithHoldDateIndOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "Withholding_Date_Ind");
	}
	/**
	 * Build list of choices for transmitterState.
	 * @return the list of choices.
	 */
	public List<SelectItem> getTransmitterStateOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "State_Code");
	}
	/**
	 * Build list of choices for filerReturnState.
	 * @return the list of choices.
	 */
	public List<SelectItem> getFilerReturnStateOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "State_Code");
	}
	/**
	 * Build list of choices for companyCD.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCompanyCDOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "CompanyCode");
	}
	/**
	 * Build list of choices for processReqType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProcessReqTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "CE_AC_REQUESTTYPE");
	}
	/**
	 * Build list of choices for pendPayCompanyCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPendPayCompanyCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "CompanyCode");
	}
	/**
	 * Build list of choices for zeroCommCompanyCodes.
	 * @return the list of choices.
	 */
	public List<SelectItem> getZeroCommCompanyCodesOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	protected String componentsToRerender;
	
	/**
	 * @return Comma-delimited list of components to be rerendered on submitting
	 *         the modal dialog.
	 */
	public String getComponentsToRerender() {	
		if(componentsToRerender == null || componentsToRerender.trim().equals(""))
			return ":mainform";
		return componentsToRerender;
	}
	
	/**
	 * Set the Comma-delimited list of components to be rerendered on submitting
	 * the modal dialog.
	 */
	public void setComponentsToRerender(String value) {
		componentsToRerender = value;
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