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
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalClientCentricData;
import com.csc.fsg.life.pplus.producer.bo.MasterRecordChange;
import com.csc.fsg.life.pplus.producer.bo.AddressMain;
import com.csc.fsg.life.pplus.producer.bo.AddressMainAgentAddress;
import com.csc.fsg.life.pplus.producer.bo.AddressDetail;
import com.csc.fsg.life.pplus.arch.bo.AcrHindexModel;
import com.csc.fsg.life.pplus.producer.bo.ProducerAlternateNames;
import com.csc.fsg.life.pplus.producer.bo.ProducerAlternateNamesNameRecords;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalAllocationArea;



// business services
import com.csc.fsg.life.pplus.arch.service.ProducerDemographicsService;

/**
 * Basic backing bean for the ProducerDemographics event.
 */
@SuppressWarnings("unused")
public class ProducerDemographicsBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "ProducerDemographics";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** ProducerAlternateNames Business Object. */
	protected ProducerAlternateNames producerAlternateNames;
	
	/** ProducerAlternateNamesNameRecords Business Object. */
	protected ProducerAlternateNamesNameRecords producerAlternateNamesNameRecords;
	
	/** AgentPersonal Business Object. */
	protected AgentPersonal agentPersonal;
	
	/** AgentPersonalClientCentricData Business Object. */
	protected AgentPersonalClientCentricData agentPersonalClientCentricData;
	
	/** MasterRecordChange Business Object. */
	protected MasterRecordChange masterRecordChange;
	
	/** AddressMain Business Object. */
	protected AddressMain addressMain;
	
	/** List supporting table for object AcrHindexModel. */
	protected List acrHindexModel = new ArrayList();

	/** Presentation only field for property operationMasterRecCh. */
	protected String operationMasterRecCh;

	
	/** Presentation only field for property operationCommNum. */
	protected String operationCommNum;

	
	/** Presentation only field for property operationAddress. */
	protected String operationAddress;

	
	/** Presentation only field for property addressDelete. */
	protected String addressDelete;

	
	/** Presentation only field for property commNumDelete. */
	protected String commNumDelete;

	
	/** Presentation only field for property taxNumber. */
	protected String taxNumber;

	
	/** Presentation only field for property operationProdAltNames. */
	protected String operationProdAltNames;

	
	/** Presentation only field for property prodAltNameDelete. */
	protected String prodAltNameDelete;

	
	/** Presentation only field for property operationPayInformation. */
	protected String operationPayInformation;

	
	/** Presentation only field for property hiddenAmountPercentRadio. */
	protected String hiddenAmountPercentRadio;

	
	/** Presentation only field for property indvCordInd. */
	protected String indvCordInd;

	
	/** Presentation only field for property aprNameType. */
	protected String aprNameType;

	
	/** Presentation only field for property mprPodEligibility. */
	protected boolean mprPodEligibility;

	
	/** Presentation only field for property addressType. */
	protected String addressType;

	
	/** Presentation only field for property physicalRefer. */
	protected String physicalRefer;

	
	/** Presentation only field for property producerProfile. */
	protected String producerProfile;

	
	/** Presentation only field for property referRecordType. */
	protected String referRecordType;

	
	/** Presentation only field for property replaceAgreementInd. */
	protected boolean replaceAgreementInd;

	
	/** Presentation only field for property effectiveDate. */
	protected Date effectiveDate;

	
	/** Presentation only field for property referAddressId. */
	protected String referAddressId;

	
	/** Presentation only field for property referAddressType. */
	protected String referAddressType;

	
	/** Presentation only field for property invalidAddressInd. */
	protected boolean invalidAddressInd;

	
	/** Presentation only field for property compName. */
	protected String compName;

	
	/** Presentation only field for property addressLine1. */
	protected String addressLine1;

	
	/** Presentation only field for property addressLine2. */
	protected String addressLine2;

	
	/** Presentation only field for property addressLine3. */
	protected String addressLine3;

	
	/** Presentation only field for property addressLine4. */
	protected String addressLine4;

	
	/** Presentation only field for property cityCode. */
	protected String cityCode;

	
	/** Presentation only field for property stateCode. */
	protected String stateCode;

	
	/** Presentation only field for property countryCode. */
	protected String countryCode;

	
	/** Presentation only field for property doNotMail. */
	protected boolean doNotMail;

	
	/** Presentation only field for property zipPrefix. */
	protected String zipPrefix;

	
	/** Presentation only field for property zipSuffix. */
	protected String zipSuffix;

	
	/** Presentation only field for property displayAgreement. */
	protected String displayAgreement;

	
	/** Presentation only field for property agreementIndexDialogVisible. */
	protected boolean agreementIndexDialogVisible;

	
	/** Presentation only field for property paymentMethod. */
	protected String paymentMethod;

	
	/** Presentation only field for property eftIndOrg. */
	protected String eftIndOrg;

	
	/** Presentation only field for property statementMethod. */
	protected String statementMethod;

	
	/** Presentation only field for property frequencyCode. */
	protected String frequencyCode;

	
	/** Presentation only field for property accountNumberOrg. */
	protected String accountNumberOrg;

	
	/** Presentation only field for property transitRoutingNumber. */
	protected String transitRoutingNumber;

	
	/** Presentation only field for property eftstatus. */
	protected String eftstatus;

	
	/** Presentation only field for property lastPaymentDate. */
	protected Date lastPaymentDate;

	
	/** Presentation only field for property nextPayDate. */
	protected Date nextPayDate;

	
	/** Presentation only field for property isPaymentMethodEFT. */
	protected boolean isPaymentMethodEFT;

	
	/** Presentation only field for property isShowConfirmationBoxTrue. */
	protected boolean isShowConfirmationBoxTrue;

	
	/** Presentation only field for property isAdditionalEFTAllocationDialogVisible. */
	protected boolean isAdditionalEFTAllocationDialogVisible;

	
	/** Presentation only field for property isEFTRecordAddedUpdated. */
	protected boolean isEFTRecordAddedUpdated;

	
	/** Presentation only field for property isPaymentMethodCheck. */
	protected boolean isPaymentMethodCheck;

	
	/** Presentation only field for property eftOperation. */
	protected String eftOperation;

	
	/** Presentation only field for property priorityNumber. */
	protected String priorityNumber;

	
	/** Presentation only field for property paymentAccount. */
	protected String paymentAccount;

	
	/** Presentation only field for property amountPercentRadio. */
	protected String amountPercentRadio;

	
	/** Presentation only field for property allocationAmount. */
	protected Double allocationAmount;

	
	/** Presentation only field for property transRouteNumber. */
	protected String transRouteNumber;

	
	/** Presentation only field for property accountNumber. */
	protected String accountNumber;

	
	/** Presentation only field for property status. */
	protected String status;

	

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
		
		producerAlternateNames = (ProducerAlternateNames)initObject(producerAlternateNames, ProducerAlternateNames.class);
		producerAlternateNamesNameRecords = (ProducerAlternateNamesNameRecords)initObject(producerAlternateNamesNameRecords, ProducerAlternateNamesNameRecords.class);
		agentPersonal = (AgentPersonal)initObject(agentPersonal, AgentPersonal.class);
		agentPersonalClientCentricData = (AgentPersonalClientCentricData)initObject(agentPersonalClientCentricData, AgentPersonalClientCentricData.class);
		masterRecordChange = (MasterRecordChange)initObject(masterRecordChange, MasterRecordChange.class);
		addressMain = (AddressMain)initObject(addressMain, AddressMain.class);

		
		// Presentation only default values
		indvCordInd = SelectHelper.getDefaultValue(getUserContext(), "IndvCorpInd");
		aprNameType = SelectHelper.getDefaultValue(getUserContext(), "ProdNameType");
		addressType = SelectHelper.getDefaultValue(getUserContext(), "AddressType");
		physicalRefer = SelectHelper.getDefaultValue(getUserContext(), "PhysicalReferential");
		referRecordType = SelectHelper.getDefaultValue(getUserContext(), "AddressRecordType");
		referAddressType = SelectHelper.getDefaultValue(getUserContext(), "AddressType");
		stateCode = SelectHelper.getDefaultValue(getUserContext(), "StateCode");
		countryCode = SelectHelper.getDefaultValue(getUserContext(), "CountryCode");
		displayAgreement = SelectHelper.getDefaultValue(getUserContext(), "DisplayAgreement");
		paymentMethod = SelectHelper.getDefaultValue(getUserContext(), "PaymentMethod");
		eftIndOrg = SelectHelper.getDefaultValue(getUserContext(), "EftInd");
		statementMethod = SelectHelper.getDefaultValue(getUserContext(), "StatementMethod");
		frequencyCode = SelectHelper.getDefaultValue(getUserContext(), "FrequencyCode");
		eftstatus = SelectHelper.getDefaultValue(getUserContext(), "EFT_STATUS");
		paymentAccount = SelectHelper.getDefaultValue(getUserContext(), "EFT_ACCOUNT_TYPE");
		amountPercentRadio = SelectHelper.getDefaultValue(getUserContext(), "PayeeDefinitionCode");
		status = SelectHelper.getDefaultValue(getUserContext(), "EFT_STATUS");
		setInitialized(true);	
	}

	/**
	 * Gets the ProducerDemographicsService business service.
	 * @return The service.
	 */
	public ProducerDemographicsService getProducerDemographicsService() {
		return (ProducerDemographicsService)getService("producerDemographicsService");
	}

	/**
	 * Returns the ProducerAlternateNames business object.
	 * @return the ProducerAlternateNames business object.
	 * @see #setProducerAlternateNames
	 */
	public ProducerAlternateNames getProducerAlternateNames() {
		return producerAlternateNames;
	}
	
	/**
	 * Sets the ProducerAlternateNames business object.
	 * @param producerAlternateNames the new value for the ProducerAlternateNames business object.
	 * @see #getProducerAlternateNames
	 */
	public void setProducerAlternateNames(ProducerAlternateNames producerAlternateNames) {
		this.producerAlternateNames = producerAlternateNames;
	}

	/**
	 * Returns the ProducerAlternateNamesNameRecords business object.
	 * @return the ProducerAlternateNamesNameRecords business object.
	 * @see #setProducerAlternateNamesNameRecords
	 */
	public ProducerAlternateNamesNameRecords getProducerAlternateNamesNameRecords() {
		return producerAlternateNamesNameRecords;
	}
	
	/**
	 * Sets the ProducerAlternateNamesNameRecords business object.
	 * @param producerAlternateNamesNameRecords the new value for the ProducerAlternateNamesNameRecords business object.
	 * @see #getProducerAlternateNamesNameRecords
	 */
	public void setProducerAlternateNamesNameRecords(ProducerAlternateNamesNameRecords producerAlternateNamesNameRecords) {
		this.producerAlternateNamesNameRecords = producerAlternateNamesNameRecords;
	}

	/**
	 * Returns the AgentPersonal business object.
	 * @return the AgentPersonal business object.
	 * @see #setAgentPersonal
	 */
	public AgentPersonal getAgentPersonal() {
		return agentPersonal;
	}
	
	/**
	 * Sets the AgentPersonal business object.
	 * @param agentPersonal the new value for the AgentPersonal business object.
	 * @see #getAgentPersonal
	 */
	public void setAgentPersonal(AgentPersonal agentPersonal) {
		this.agentPersonal = agentPersonal;
	}

	/**
	 * Returns the AgentPersonalClientCentricData business object.
	 * @return the AgentPersonalClientCentricData business object.
	 * @see #setAgentPersonalClientCentricData
	 */
	public AgentPersonalClientCentricData getAgentPersonalClientCentricData() {
		return agentPersonalClientCentricData;
	}
	
	/**
	 * Sets the AgentPersonalClientCentricData business object.
	 * @param agentPersonalClientCentricData the new value for the AgentPersonalClientCentricData business object.
	 * @see #getAgentPersonalClientCentricData
	 */
	public void setAgentPersonalClientCentricData(AgentPersonalClientCentricData agentPersonalClientCentricData) {
		this.agentPersonalClientCentricData = agentPersonalClientCentricData;
	}

	/**
	 * Returns the MasterRecordChange business object.
	 * @return the MasterRecordChange business object.
	 * @see #setMasterRecordChange
	 */
	public MasterRecordChange getMasterRecordChange() {
		return masterRecordChange;
	}
	
	/**
	 * Sets the MasterRecordChange business object.
	 * @param masterRecordChange the new value for the MasterRecordChange business object.
	 * @see #getMasterRecordChange
	 */
	public void setMasterRecordChange(MasterRecordChange masterRecordChange) {
		this.masterRecordChange = masterRecordChange;
	}

	/**
	 * Returns the AddressMain business object.
	 * @return the AddressMain business object.
	 * @see #setAddressMain
	 */
	public AddressMain getAddressMain() {
		return addressMain;
	}
	
	/**
	 * Sets the AddressMain business object.
	 * @param addressMain the new value for the AddressMain business object.
	 * @see #getAddressMain
	 */
	public void setAddressMain(AddressMain addressMain) {
		this.addressMain = addressMain;
	}

	/**
	 * Returns the list of AcrHindexModel objects. 
	 * @return the list of AcrHindexModel objects. 
	 */
	public List getAcrHindexModel() {
		return acrHindexModel;
	}

	/**
	 * Returns the OperationMasterRecCh presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OperationMasterRecCh presentation only field.
	 * @see #setOperationMasterRecCh
	 */
	public String getOperationMasterRecCh()
	{
		return operationMasterRecCh;
	}
		
	/**
	 * Sets the OperationMasterRecCh presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OperationMasterRecCh presentation only field.
	 * @see #getOperationMasterRecCh
	 */
	public void setOperationMasterRecCh(String value) {
		operationMasterRecCh = value;
	}

	/**
	 * Returns the OperationCommNum presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OperationCommNum presentation only field.
	 * @see #setOperationCommNum
	 */
	public String getOperationCommNum()
	{
		return operationCommNum;
	}
		
	/**
	 * Sets the OperationCommNum presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OperationCommNum presentation only field.
	 * @see #getOperationCommNum
	 */
	public void setOperationCommNum(String value) {
		operationCommNum = value;
	}

	/**
	 * Returns the OperationAddress presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OperationAddress presentation only field.
	 * @see #setOperationAddress
	 */
	public String getOperationAddress()
	{
		return operationAddress;
	}
		
	/**
	 * Sets the OperationAddress presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OperationAddress presentation only field.
	 * @see #getOperationAddress
	 */
	public void setOperationAddress(String value) {
		operationAddress = value;
	}

	/**
	 * Returns the AddressDelete presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AddressDelete presentation only field.
	 * @see #setAddressDelete
	 */
	public String getAddressDelete()
	{
		return addressDelete;
	}
		
	/**
	 * Sets the AddressDelete presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AddressDelete presentation only field.
	 * @see #getAddressDelete
	 */
	public void setAddressDelete(String value) {
		addressDelete = value;
	}

	/**
	 * Returns the CommNumDelete presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommNumDelete presentation only field.
	 * @see #setCommNumDelete
	 */
	public String getCommNumDelete()
	{
		return commNumDelete;
	}
		
	/**
	 * Sets the CommNumDelete presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommNumDelete presentation only field.
	 * @see #getCommNumDelete
	 */
	public void setCommNumDelete(String value) {
		commNumDelete = value;
	}

	/**
	 * Returns the TaxNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TaxNumber presentation only field.
	 * @see #setTaxNumber
	 */
	public String getTaxNumber()
	{
		return taxNumber;
	}
		
	/**
	 * Sets the TaxNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TaxNumber presentation only field.
	 * @see #getTaxNumber
	 */
	public void setTaxNumber(String value) {
		taxNumber = value;
	}

	/**
	 * Returns the OperationProdAltNames presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OperationProdAltNames presentation only field.
	 * @see #setOperationProdAltNames
	 */
	public String getOperationProdAltNames()
	{
		return operationProdAltNames;
	}
		
	/**
	 * Sets the OperationProdAltNames presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OperationProdAltNames presentation only field.
	 * @see #getOperationProdAltNames
	 */
	public void setOperationProdAltNames(String value) {
		operationProdAltNames = value;
	}

	/**
	 * Returns the ProdAltNameDelete presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdAltNameDelete presentation only field.
	 * @see #setProdAltNameDelete
	 */
	public String getProdAltNameDelete()
	{
		return prodAltNameDelete;
	}
		
	/**
	 * Sets the ProdAltNameDelete presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdAltNameDelete presentation only field.
	 * @see #getProdAltNameDelete
	 */
	public void setProdAltNameDelete(String value) {
		prodAltNameDelete = value;
	}

	/**
	 * Returns the OperationPayInformation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OperationPayInformation presentation only field.
	 * @see #setOperationPayInformation
	 */
	public String getOperationPayInformation()
	{
		return operationPayInformation;
	}
		
	/**
	 * Sets the OperationPayInformation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OperationPayInformation presentation only field.
	 * @see #getOperationPayInformation
	 */
	public void setOperationPayInformation(String value) {
		operationPayInformation = value;
	}

	/**
	 * Returns the HiddenAmountPercentRadio presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the HiddenAmountPercentRadio presentation only field.
	 * @see #setHiddenAmountPercentRadio
	 */
	public String getHiddenAmountPercentRadio()
	{
		return hiddenAmountPercentRadio;
	}
		
	/**
	 * Sets the HiddenAmountPercentRadio presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the HiddenAmountPercentRadio presentation only field.
	 * @see #getHiddenAmountPercentRadio
	 */
	public void setHiddenAmountPercentRadio(String value) {
		hiddenAmountPercentRadio = value;
	}

	/**
	 * Returns the IndvCordInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IndvCordInd presentation only field.
	 * @see #setIndvCordInd
	 */
	public String getIndvCordInd()
	{
		return indvCordInd;
	}
		
	/**
	 * Sets the IndvCordInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IndvCordInd presentation only field.
	 * @see #getIndvCordInd
	 */
	public void setIndvCordInd(String value) {
		indvCordInd = value;
	}

	/**
	 * Returns the AprNameType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AprNameType presentation only field.
	 * @see #setAprNameType
	 */
	public String getAprNameType()
	{
		return aprNameType;
	}
		
	/**
	 * Sets the AprNameType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AprNameType presentation only field.
	 * @see #getAprNameType
	 */
	public void setAprNameType(String value) {
		aprNameType = value;
	}

	/**
	 * Returns the MprPodEligibility presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the MprPodEligibility presentation only field.
	 * @see #setMprPodEligibility
	 */
	public boolean getMprPodEligibility()
	{
		return mprPodEligibility;
	}
		
	/**
	 * Sets the MprPodEligibility presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the MprPodEligibility presentation only field.
	 * @see #getMprPodEligibility
	 */
	public void setMprPodEligibility(boolean value) {
		mprPodEligibility = value;
	}

	/**
	 * Returns the AddressType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AddressType presentation only field.
	 * @see #setAddressType
	 */
	public String getAddressType()
	{
		return addressType;
	}
		
	/**
	 * Sets the AddressType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AddressType presentation only field.
	 * @see #getAddressType
	 */
	public void setAddressType(String value) {
		addressType = value;
	}

	/**
	 * Returns the PhysicalRefer presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PhysicalRefer presentation only field.
	 * @see #setPhysicalRefer
	 */
	public String getPhysicalRefer()
	{
		return physicalRefer;
	}
		
	/**
	 * Sets the PhysicalRefer presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PhysicalRefer presentation only field.
	 * @see #getPhysicalRefer
	 */
	public void setPhysicalRefer(String value) {
		physicalRefer = value;
	}

	/**
	 * Returns the ProducerProfile presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProducerProfile presentation only field.
	 * @see #setProducerProfile
	 */
	public String getProducerProfile()
	{
		return producerProfile;
	}
		
	/**
	 * Sets the ProducerProfile presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProducerProfile presentation only field.
	 * @see #getProducerProfile
	 */
	public void setProducerProfile(String value) {
		producerProfile = value;
	}

	/**
	 * Returns the ReferRecordType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReferRecordType presentation only field.
	 * @see #setReferRecordType
	 */
	public String getReferRecordType()
	{
		return referRecordType;
	}
		
	/**
	 * Sets the ReferRecordType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReferRecordType presentation only field.
	 * @see #getReferRecordType
	 */
	public void setReferRecordType(String value) {
		referRecordType = value;
	}

	/**
	 * Returns the ReplaceAgreementInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReplaceAgreementInd presentation only field.
	 * @see #setReplaceAgreementInd
	 */
	public boolean getReplaceAgreementInd()
	{
		return replaceAgreementInd;
	}
		
	/**
	 * Sets the ReplaceAgreementInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReplaceAgreementInd presentation only field.
	 * @see #getReplaceAgreementInd
	 */
	public void setReplaceAgreementInd(boolean value) {
		replaceAgreementInd = value;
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
	 * Returns the ReferAddressId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReferAddressId presentation only field.
	 * @see #setReferAddressId
	 */
	public String getReferAddressId()
	{
		return referAddressId;
	}
		
	/**
	 * Sets the ReferAddressId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReferAddressId presentation only field.
	 * @see #getReferAddressId
	 */
	public void setReferAddressId(String value) {
		referAddressId = value;
	}

	/**
	 * Returns the ReferAddressType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReferAddressType presentation only field.
	 * @see #setReferAddressType
	 */
	public String getReferAddressType()
	{
		return referAddressType;
	}
		
	/**
	 * Sets the ReferAddressType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReferAddressType presentation only field.
	 * @see #getReferAddressType
	 */
	public void setReferAddressType(String value) {
		referAddressType = value;
	}

	/**
	 * Returns the InvalidAddressInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the InvalidAddressInd presentation only field.
	 * @see #setInvalidAddressInd
	 */
	public boolean getInvalidAddressInd()
	{
		return invalidAddressInd;
	}
		
	/**
	 * Sets the InvalidAddressInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the InvalidAddressInd presentation only field.
	 * @see #getInvalidAddressInd
	 */
	public void setInvalidAddressInd(boolean value) {
		invalidAddressInd = value;
	}

	/**
	 * Returns the CompName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CompName presentation only field.
	 * @see #setCompName
	 */
	public String getCompName()
	{
		return compName;
	}
		
	/**
	 * Sets the CompName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CompName presentation only field.
	 * @see #getCompName
	 */
	public void setCompName(String value) {
		compName = value;
	}

	/**
	 * Returns the AddressLine1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AddressLine1 presentation only field.
	 * @see #setAddressLine1
	 */
	public String getAddressLine1()
	{
		return addressLine1;
	}
		
	/**
	 * Sets the AddressLine1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AddressLine1 presentation only field.
	 * @see #getAddressLine1
	 */
	public void setAddressLine1(String value) {
		addressLine1 = value;
	}

	/**
	 * Returns the AddressLine2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AddressLine2 presentation only field.
	 * @see #setAddressLine2
	 */
	public String getAddressLine2()
	{
		return addressLine2;
	}
		
	/**
	 * Sets the AddressLine2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AddressLine2 presentation only field.
	 * @see #getAddressLine2
	 */
	public void setAddressLine2(String value) {
		addressLine2 = value;
	}

	/**
	 * Returns the AddressLine3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AddressLine3 presentation only field.
	 * @see #setAddressLine3
	 */
	public String getAddressLine3()
	{
		return addressLine3;
	}
		
	/**
	 * Sets the AddressLine3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AddressLine3 presentation only field.
	 * @see #getAddressLine3
	 */
	public void setAddressLine3(String value) {
		addressLine3 = value;
	}

	/**
	 * Returns the AddressLine4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AddressLine4 presentation only field.
	 * @see #setAddressLine4
	 */
	public String getAddressLine4()
	{
		return addressLine4;
	}
		
	/**
	 * Sets the AddressLine4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AddressLine4 presentation only field.
	 * @see #getAddressLine4
	 */
	public void setAddressLine4(String value) {
		addressLine4 = value;
	}

	/**
	 * Returns the CityCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CityCode presentation only field.
	 * @see #setCityCode
	 */
	public String getCityCode()
	{
		return cityCode;
	}
		
	/**
	 * Sets the CityCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CityCode presentation only field.
	 * @see #getCityCode
	 */
	public void setCityCode(String value) {
		cityCode = value;
	}

	/**
	 * Returns the StateCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the StateCode presentation only field.
	 * @see #setStateCode
	 */
	public String getStateCode()
	{
		return stateCode;
	}
		
	/**
	 * Sets the StateCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the StateCode presentation only field.
	 * @see #getStateCode
	 */
	public void setStateCode(String value) {
		stateCode = value;
	}

	/**
	 * Returns the CountryCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CountryCode presentation only field.
	 * @see #setCountryCode
	 */
	public String getCountryCode()
	{
		return countryCode;
	}
		
	/**
	 * Sets the CountryCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CountryCode presentation only field.
	 * @see #getCountryCode
	 */
	public void setCountryCode(String value) {
		countryCode = value;
	}

	/**
	 * Returns the DoNotMail presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DoNotMail presentation only field.
	 * @see #setDoNotMail
	 */
	public boolean getDoNotMail()
	{
		return doNotMail;
	}
		
	/**
	 * Sets the DoNotMail presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DoNotMail presentation only field.
	 * @see #getDoNotMail
	 */
	public void setDoNotMail(boolean value) {
		doNotMail = value;
	}

	/**
	 * Returns the ZipPrefix presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ZipPrefix presentation only field.
	 * @see #setZipPrefix
	 */
	public String getZipPrefix()
	{
		return zipPrefix;
	}
		
	/**
	 * Sets the ZipPrefix presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ZipPrefix presentation only field.
	 * @see #getZipPrefix
	 */
	public void setZipPrefix(String value) {
		zipPrefix = value;
	}

	/**
	 * Returns the ZipSuffix presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ZipSuffix presentation only field.
	 * @see #setZipSuffix
	 */
	public String getZipSuffix()
	{
		return zipSuffix;
	}
		
	/**
	 * Sets the ZipSuffix presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ZipSuffix presentation only field.
	 * @see #getZipSuffix
	 */
	public void setZipSuffix(String value) {
		zipSuffix = value;
	}

	/**
	 * Returns the DisplayAgreement presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DisplayAgreement presentation only field.
	 * @see #setDisplayAgreement
	 */
	public String getDisplayAgreement()
	{
		return displayAgreement;
	}
		
	/**
	 * Sets the DisplayAgreement presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DisplayAgreement presentation only field.
	 * @see #getDisplayAgreement
	 */
	public void setDisplayAgreement(String value) {
		displayAgreement = value;
	}

	/**
	 * Returns the AgreementIndexDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AgreementIndexDialogVisible presentation only field.
	 * @see #setAgreementIndexDialogVisible
	 */
	public boolean getAgreementIndexDialogVisible()
	{
		return agreementIndexDialogVisible;
	}
		
	/**
	 * Sets the AgreementIndexDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AgreementIndexDialogVisible presentation only field.
	 * @see #getAgreementIndexDialogVisible
	 */
	public void setAgreementIndexDialogVisible(boolean value) {
		agreementIndexDialogVisible = value;
	}

	/**
	 * Returns the PaymentMethod presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PaymentMethod presentation only field.
	 * @see #setPaymentMethod
	 */
	public String getPaymentMethod()
	{
		return paymentMethod;
	}
		
	/**
	 * Sets the PaymentMethod presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PaymentMethod presentation only field.
	 * @see #getPaymentMethod
	 */
	public void setPaymentMethod(String value) {
		paymentMethod = value;
	}

	/**
	 * Returns the EftIndOrg presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EftIndOrg presentation only field.
	 * @see #setEftIndOrg
	 */
	public String getEftIndOrg()
	{
		return eftIndOrg;
	}
		
	/**
	 * Sets the EftIndOrg presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EftIndOrg presentation only field.
	 * @see #getEftIndOrg
	 */
	public void setEftIndOrg(String value) {
		eftIndOrg = value;
	}

	/**
	 * Returns the StatementMethod presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the StatementMethod presentation only field.
	 * @see #setStatementMethod
	 */
	public String getStatementMethod()
	{
		return statementMethod;
	}
		
	/**
	 * Sets the StatementMethod presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the StatementMethod presentation only field.
	 * @see #getStatementMethod
	 */
	public void setStatementMethod(String value) {
		statementMethod = value;
	}

	/**
	 * Returns the FrequencyCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FrequencyCode presentation only field.
	 * @see #setFrequencyCode
	 */
	public String getFrequencyCode()
	{
		return frequencyCode;
	}
		
	/**
	 * Sets the FrequencyCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FrequencyCode presentation only field.
	 * @see #getFrequencyCode
	 */
	public void setFrequencyCode(String value) {
		frequencyCode = value;
	}

	/**
	 * Returns the AccountNumberOrg presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AccountNumberOrg presentation only field.
	 * @see #setAccountNumberOrg
	 */
	public String getAccountNumberOrg()
	{
		return accountNumberOrg;
	}
		
	/**
	 * Sets the AccountNumberOrg presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AccountNumberOrg presentation only field.
	 * @see #getAccountNumberOrg
	 */
	public void setAccountNumberOrg(String value) {
		accountNumberOrg = value;
	}

	/**
	 * Returns the TransitRoutingNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TransitRoutingNumber presentation only field.
	 * @see #setTransitRoutingNumber
	 */
	public String getTransitRoutingNumber()
	{
		return transitRoutingNumber;
	}
		
	/**
	 * Sets the TransitRoutingNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TransitRoutingNumber presentation only field.
	 * @see #getTransitRoutingNumber
	 */
	public void setTransitRoutingNumber(String value) {
		transitRoutingNumber = value;
	}

	/**
	 * Returns the Eftstatus presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Eftstatus presentation only field.
	 * @see #setEftstatus
	 */
	public String getEftstatus()
	{
		return eftstatus;
	}
		
	/**
	 * Sets the Eftstatus presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Eftstatus presentation only field.
	 * @see #getEftstatus
	 */
	public void setEftstatus(String value) {
		eftstatus = value;
	}

	/**
	 * Returns the LastPaymentDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LastPaymentDate presentation only field.
	 * @see #setLastPaymentDate
	 */
	public Date getLastPaymentDate()
	{
		return lastPaymentDate;
	}
		
	/**
	 * Sets the LastPaymentDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LastPaymentDate presentation only field.
	 * @see #getLastPaymentDate
	 */
	public void setLastPaymentDate(Date value) {
		lastPaymentDate = value;
	}

	/**
	 * Returns the NextPayDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NextPayDate presentation only field.
	 * @see #setNextPayDate
	 */
	public Date getNextPayDate()
	{
		return nextPayDate;
	}
		
	/**
	 * Sets the NextPayDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NextPayDate presentation only field.
	 * @see #getNextPayDate
	 */
	public void setNextPayDate(Date value) {
		nextPayDate = value;
	}

	/**
	 * Returns the IsPaymentMethodEFT presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IsPaymentMethodEFT presentation only field.
	 * @see #setIsPaymentMethodEFT
	 */
	public boolean getIsPaymentMethodEFT()
	{
		return isPaymentMethodEFT;
	}
		
	/**
	 * Sets the IsPaymentMethodEFT presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IsPaymentMethodEFT presentation only field.
	 * @see #getIsPaymentMethodEFT
	 */
	public void setIsPaymentMethodEFT(boolean value) {
		isPaymentMethodEFT = value;
	}

	/**
	 * Returns the IsShowConfirmationBoxTrue presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IsShowConfirmationBoxTrue presentation only field.
	 * @see #setIsShowConfirmationBoxTrue
	 */
	public boolean getIsShowConfirmationBoxTrue()
	{
		return isShowConfirmationBoxTrue;
	}
		
	/**
	 * Sets the IsShowConfirmationBoxTrue presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IsShowConfirmationBoxTrue presentation only field.
	 * @see #getIsShowConfirmationBoxTrue
	 */
	public void setIsShowConfirmationBoxTrue(boolean value) {
		isShowConfirmationBoxTrue = value;
	}

	/**
	 * Returns the IsAdditionalEFTAllocationDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IsAdditionalEFTAllocationDialogVisible presentation only field.
	 * @see #setIsAdditionalEFTAllocationDialogVisible
	 */
	public boolean getIsAdditionalEFTAllocationDialogVisible()
	{
		return isAdditionalEFTAllocationDialogVisible;
	}
		
	/**
	 * Sets the IsAdditionalEFTAllocationDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IsAdditionalEFTAllocationDialogVisible presentation only field.
	 * @see #getIsAdditionalEFTAllocationDialogVisible
	 */
	public void setIsAdditionalEFTAllocationDialogVisible(boolean value) {
		isAdditionalEFTAllocationDialogVisible = value;
	}

	/**
	 * Returns the IsEFTRecordAddedUpdated presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IsEFTRecordAddedUpdated presentation only field.
	 * @see #setIsEFTRecordAddedUpdated
	 */
	public boolean getIsEFTRecordAddedUpdated()
	{
		return isEFTRecordAddedUpdated;
	}
		
	/**
	 * Sets the IsEFTRecordAddedUpdated presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IsEFTRecordAddedUpdated presentation only field.
	 * @see #getIsEFTRecordAddedUpdated
	 */
	public void setIsEFTRecordAddedUpdated(boolean value) {
		isEFTRecordAddedUpdated = value;
	}

	/**
	 * Returns the IsPaymentMethodCheck presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IsPaymentMethodCheck presentation only field.
	 * @see #setIsPaymentMethodCheck
	 */
	public boolean getIsPaymentMethodCheck()
	{
		return isPaymentMethodCheck;
	}
		
	/**
	 * Sets the IsPaymentMethodCheck presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IsPaymentMethodCheck presentation only field.
	 * @see #getIsPaymentMethodCheck
	 */
	public void setIsPaymentMethodCheck(boolean value) {
		isPaymentMethodCheck = value;
	}

	/**
	 * Returns the EftOperation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EftOperation presentation only field.
	 * @see #setEftOperation
	 */
	public String getEftOperation()
	{
		return eftOperation;
	}
		
	/**
	 * Sets the EftOperation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EftOperation presentation only field.
	 * @see #getEftOperation
	 */
	public void setEftOperation(String value) {
		eftOperation = value;
	}

	/**
	 * Returns the PriorityNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PriorityNumber presentation only field.
	 * @see #setPriorityNumber
	 */
	public String getPriorityNumber()
	{
		return priorityNumber;
	}
		
	/**
	 * Sets the PriorityNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PriorityNumber presentation only field.
	 * @see #getPriorityNumber
	 */
	public void setPriorityNumber(String value) {
		priorityNumber = value;
	}

	/**
	 * Returns the PaymentAccount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PaymentAccount presentation only field.
	 * @see #setPaymentAccount
	 */
	public String getPaymentAccount()
	{
		return paymentAccount;
	}
		
	/**
	 * Sets the PaymentAccount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PaymentAccount presentation only field.
	 * @see #getPaymentAccount
	 */
	public void setPaymentAccount(String value) {
		paymentAccount = value;
	}

	/**
	 * Returns the AmountPercentRadio presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AmountPercentRadio presentation only field.
	 * @see #setAmountPercentRadio
	 */
	public String getAmountPercentRadio()
	{
		return amountPercentRadio;
	}
		
	/**
	 * Sets the AmountPercentRadio presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AmountPercentRadio presentation only field.
	 * @see #getAmountPercentRadio
	 */
	public void setAmountPercentRadio(String value) {
		amountPercentRadio = value;
	}

	/**
	 * Returns the AllocationAmount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AllocationAmount presentation only field.
	 * @see #setAllocationAmount
	 */
	public Double getAllocationAmount()
	{
		return allocationAmount;
	}
		
	/**
	 * Sets the AllocationAmount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AllocationAmount presentation only field.
	 * @see #getAllocationAmount
	 */
	public void setAllocationAmount(Double value) {
		allocationAmount = value;
	}

	/**
	 * Returns the TransRouteNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TransRouteNumber presentation only field.
	 * @see #setTransRouteNumber
	 */
	public String getTransRouteNumber()
	{
		return transRouteNumber;
	}
		
	/**
	 * Sets the TransRouteNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TransRouteNumber presentation only field.
	 * @see #getTransRouteNumber
	 */
	public void setTransRouteNumber(String value) {
		transRouteNumber = value;
	}

	/**
	 * Returns the AccountNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AccountNumber presentation only field.
	 * @see #setAccountNumber
	 */
	public String getAccountNumber()
	{
		return accountNumber;
	}
		
	/**
	 * Sets the AccountNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AccountNumber presentation only field.
	 * @see #getAccountNumber
	 */
	public void setAccountNumber(String value) {
		accountNumber = value;
	}

	/**
	 * Returns the Status presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Status presentation only field.
	 * @see #setStatus
	 */
	public String getStatus()
	{
		return status;
	}
		
	/**
	 * Sets the Status presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Status presentation only field.
	 * @see #getStatus
	 */
	public void setStatus(String value) {
		status = value;
	}



    /**
	 * Returns the JSF UI component for the ProducerAlternateNamesNameRecords table.
	 * @return the JSF UI component for the ProducerAlternateNamesNameRecords table.
	 */
	public CustomHtmlDataTable getProducerAlternateNamesNameRecordsTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:ProducerAlternateNamesNameRecords"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getProducerAlternateNamesNameRecordsColumnClasses()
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
	 * Selected rows for producerAlternateNamesNameRecords table.
	 */
	private String producerAlternateNamesNameRecordsSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the ProducerAlternateNamesNameRecords table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setProducerAlternateNamesNameRecordsSelectedRows
	 */
		public String getProducerAlternateNamesNameRecordsSelectedRows() {
		return producerAlternateNamesNameRecordsSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void producerAlternateNamesNameRecordsClearSelectedRows(ActionEvent e) {
		//producerAlternateNamesNameRecordsSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the ProducerAlternateNamesNameRecords table. 
	 * @param value the new selected rows.
	 * @see #getProducerAlternateNamesNameRecordsSelectedRows
	 */
	public void setProducerAlternateNamesNameRecordsSelectedRows(String value) {
		producerAlternateNamesNameRecordsSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table producerAlternateNamesNameRecords.
	 * @return the selected object from table producerAlternateNamesNameRecords.
	 */
	protected ProducerAlternateNamesNameRecords getProducerAlternateNamesNameRecordsSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getProducerAlternateNamesNameRecordsSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (ProducerAlternateNamesNameRecords) producerAlternateNamesNameRecordsTableModel.get(Integer.parseInt(rowIndex));
	}

	private int producerAlternateNamesNameRecordsDataScrollerPage = 1;
    
    public int getProducerAlternateNamesNameRecordsDataScrollerPage() {
    	return producerAlternateNamesNameRecordsDataScrollerPage;
    }
    
    public void setProducerAlternateNamesNameRecordsDataScrollerPage(int page) {
    	this.producerAlternateNamesNameRecordsDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void producerAlternateNamesNameRecordsDataClearSelectedPage() {
    	producerAlternateNamesNameRecordsDataScrollerPage = 1;
    }
    
    /**
     *	Set the ProducerAlternateNamesNameRecordsDataScroller to the last page.
     */
    public void setProducerAlternateNamesNameRecordsDataScrollerToLastPage()
    {
    	getProducerAlternateNamesNameRecordsTableComponent().gotoLastPage();
    }
    




	
	/**
	 * Sorter for producerAlternateNamesNameRecords table.
	 */
	protected SortHelper producerAlternateNamesNameRecordsSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the ProducerAlternateNamesNameRecords table.
	 * @return the SortHelper object for the ProducerAlternateNamesNameRecords table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getProducerAlternateNamesNameRecordsSorter() {
		return producerAlternateNamesNameRecordsSorter;
	}
	
    /**
	 * Data model for producerAlternateNamesNameRecords table.
	 */
	protected List producerAlternateNamesNameRecordsTableModel = null;

    /**
	 * Returns the data model for the producerAlternateNamesNameRecords table.
	 * @return the data model for the producerAlternateNamesNameRecords table.
	 */
	public List getProducerAlternateNamesNameRecordsTableModel()
	{	
		List valuesBO = getProducerAlternateNames().getProducerAlternateNamesNameRecords();

		// Build a new list so sorting doesn't affect business object.
		producerAlternateNamesNameRecordsTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			producerAlternateNamesNameRecordsTableModel.add(valuesBO.get(i));
		}

		// Sort list
		producerAlternateNamesNameRecordsSorter.sort(producerAlternateNamesNameRecordsTableModel);

		return producerAlternateNamesNameRecordsTableModel;
	}
	


    /**
	 * Returns the JSF UI component for the AgentPersonalClientCentricData table.
	 * @return the JSF UI component for the AgentPersonalClientCentricData table.
	 */
	public CustomHtmlDataTable getAgentPersonalClientCentricDataTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:AgentPersonalClientCentricData"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getAgentPersonalClientCentricDataColumnClasses()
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
	 * Selected rows for agentPersonalClientCentricData table.
	 */
	private String agentPersonalClientCentricDataSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the AgentPersonalClientCentricData table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setAgentPersonalClientCentricDataSelectedRows
	 */
		public String getAgentPersonalClientCentricDataSelectedRows() {
		return agentPersonalClientCentricDataSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void agentPersonalClientCentricDataClearSelectedRows(ActionEvent e) {
		//agentPersonalClientCentricDataSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the AgentPersonalClientCentricData table. 
	 * @param value the new selected rows.
	 * @see #getAgentPersonalClientCentricDataSelectedRows
	 */
	public void setAgentPersonalClientCentricDataSelectedRows(String value) {
		agentPersonalClientCentricDataSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table agentPersonalClientCentricData.
	 * @return the selected object from table agentPersonalClientCentricData.
	 */
	protected AgentPersonalClientCentricData getAgentPersonalClientCentricDataSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getAgentPersonalClientCentricDataSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (AgentPersonalClientCentricData) agentPersonalClientCentricDataTableModel.get(Integer.parseInt(rowIndex));
	}

	private int agentPersonalClientCentricDataDataScrollerPage = 1;
    
    public int getAgentPersonalClientCentricDataDataScrollerPage() {
    	return agentPersonalClientCentricDataDataScrollerPage;
    }
    
    public void setAgentPersonalClientCentricDataDataScrollerPage(int page) {
    	this.agentPersonalClientCentricDataDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void agentPersonalClientCentricDataDataClearSelectedPage() {
    	agentPersonalClientCentricDataDataScrollerPage = 1;
    }
    
    /**
     *	Set the AgentPersonalClientCentricDataDataScroller to the last page.
     */
    public void setAgentPersonalClientCentricDataDataScrollerToLastPage()
    {
    	getAgentPersonalClientCentricDataTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportAgentPersonalClientCentricDataData()
	{
		return "";
	}



	
	/**
	 * Sorter for agentPersonalClientCentricData table.
	 */
	protected SortHelper agentPersonalClientCentricDataSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AgentPersonalClientCentricData table.
	 * @return the SortHelper object for the AgentPersonalClientCentricData table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAgentPersonalClientCentricDataSorter() {
		return agentPersonalClientCentricDataSorter;
	}
	
    /**
	 * Data model for agentPersonalClientCentricData table.
	 */
	protected List agentPersonalClientCentricDataTableModel = null;

    /**
	 * Returns the data model for the agentPersonalClientCentricData table.
	 * @return the data model for the agentPersonalClientCentricData table.
	 */
	public List getAgentPersonalClientCentricDataTableModel()
	{	
		List valuesBO = getAgentPersonal().getAgentPersonalClientCentricData();

		// Build a new list so sorting doesn't affect business object.
		agentPersonalClientCentricDataTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			agentPersonalClientCentricDataTableModel.add(valuesBO.get(i));
		}

		// Sort list
		agentPersonalClientCentricDataSorter.sort(agentPersonalClientCentricDataTableModel);

		return agentPersonalClientCentricDataTableModel;
	}
	


    /**
	 * Returns the JSF UI component for the AddressMainAgentAddress table.
	 * @return the JSF UI component for the AddressMainAgentAddress table.
	 */
	public CustomHtmlDataTable getAddressMainAgentAddressTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:AddressMainAgentAddress"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getAddressMainAgentAddressColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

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
	 * Selected rows for addressMainAgentAddress table.
	 */
	private String addressMainAgentAddressSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the AddressMainAgentAddress table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setAddressMainAgentAddressSelectedRows
	 */
		public String getAddressMainAgentAddressSelectedRows() {
		return addressMainAgentAddressSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void addressMainAgentAddressClearSelectedRows(ActionEvent e) {
		//addressMainAgentAddressSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the AddressMainAgentAddress table. 
	 * @param value the new selected rows.
	 * @see #getAddressMainAgentAddressSelectedRows
	 */
	public void setAddressMainAgentAddressSelectedRows(String value) {
		addressMainAgentAddressSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table addressMainAgentAddress.
	 * @return the selected object from table addressMainAgentAddress.
	 */
	protected AddressMainAgentAddress getAddressMainAgentAddressSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getAddressMainAgentAddressSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (AddressMainAgentAddress) addressMainAgentAddressTableModel.get(Integer.parseInt(rowIndex));
	}

	private int addressMainAgentAddressDataScrollerPage = 1;
    
    public int getAddressMainAgentAddressDataScrollerPage() {
    	return addressMainAgentAddressDataScrollerPage;
    }
    
    public void setAddressMainAgentAddressDataScrollerPage(int page) {
    	this.addressMainAgentAddressDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void addressMainAgentAddressDataClearSelectedPage() {
    	addressMainAgentAddressDataScrollerPage = 1;
    }
    
    /**
     *	Set the AddressMainAgentAddressDataScroller to the last page.
     */
    public void setAddressMainAgentAddressDataScrollerToLastPage()
    {
    	getAddressMainAgentAddressTableComponent().gotoLastPage();
    }
    




	
	/**
	 * Sorter for addressMainAgentAddress table.
	 */
	protected SortHelper addressMainAgentAddressSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AddressMainAgentAddress table.
	 * @return the SortHelper object for the AddressMainAgentAddress table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAddressMainAgentAddressSorter() {
		return addressMainAgentAddressSorter;
	}
	
    /**
	 * Data model for addressMainAgentAddress table.
	 */
	protected List addressMainAgentAddressTableModel = null;

    /**
	 * Returns the data model for the addressMainAgentAddress table.
	 * @return the data model for the addressMainAgentAddress table.
	 */
	public List getAddressMainAgentAddressTableModel()
	{	
		List valuesBO = getAddressMain().getAddressMainAgentAddress();

		// Build a new list so sorting doesn't affect business object.
		addressMainAgentAddressTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			addressMainAgentAddressTableModel.add(valuesBO.get(i));
		}

		// Sort list
		addressMainAgentAddressSorter.sort(addressMainAgentAddressTableModel);

		return addressMainAgentAddressTableModel;
	}
	


    /**
	 * Returns the JSF UI component for the AcrHindexModel table.
	 * @return the JSF UI component for the AcrHindexModel table.
	 */
	public CustomHtmlDataTable getAcrHindexModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:AcrHindexModel"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getAcrHindexModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-right,");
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
	 * Selected rows for acrHindexModel table.
	 */
	private String acrHindexModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the AcrHindexModel table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setAcrHindexModelSelectedRows
	 */
		public String getAcrHindexModelSelectedRows() {
		return acrHindexModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void acrHindexModelClearSelectedRows(ActionEvent e) {
		//acrHindexModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the AcrHindexModel table. 
	 * @param value the new selected rows.
	 * @see #getAcrHindexModelSelectedRows
	 */
	public void setAcrHindexModelSelectedRows(String value) {
		acrHindexModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table acrHindexModel.
	 * @return the selected object from table acrHindexModel.
	 */
	protected AcrHindexModel getAcrHindexModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getAcrHindexModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (AcrHindexModel) acrHindexModelTableModel.get(Integer.parseInt(rowIndex));
	}

	private int acrHindexModelDataScrollerPage = 1;
    
    public int getAcrHindexModelDataScrollerPage() {
    	return acrHindexModelDataScrollerPage;
    }
    
    public void setAcrHindexModelDataScrollerPage(int page) {
    	this.acrHindexModelDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void acrHindexModelDataClearSelectedPage() {
    	acrHindexModelDataScrollerPage = 1;
    }
    
    /**
     *	Set the AcrHindexModelDataScroller to the last page.
     */
    public void setAcrHindexModelDataScrollerToLastPage()
    {
    	getAcrHindexModelTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportAcrHindexModelData()
	{
		return "";
	}



	
	/**
	 * Sorter for acrHindexModel table.
	 */
	protected SortHelper acrHindexModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AcrHindexModel table.
	 * @return the SortHelper object for the AcrHindexModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAcrHindexModelSorter() {
		return acrHindexModelSorter;
	}
	
    /**
	 * Data model for acrHindexModel table.
	 */
	protected List acrHindexModelTableModel = null;

    /**
	 * Returns the data model for the acrHindexModel table.
	 * @return the data model for the acrHindexModel table.
	 */
	public List getAcrHindexModelTableModel()
	{	
		List valuesBO = getAcrHindexModel();

		// Build a new list so sorting doesn't affect business object.
		acrHindexModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			acrHindexModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		acrHindexModelSorter.sort(acrHindexModelTableModel);

		return acrHindexModelTableModel;
	}
	


    /**
	 * Returns the JSF UI component for the AgentPersonalAllocationArea table.
	 * @return the JSF UI component for the AgentPersonalAllocationArea table.
	 */
	public CustomHtmlDataTable getAgentPersonalAllocationAreaTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:AgentPersonalAllocationArea"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getAgentPersonalAllocationAreaColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-right,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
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
	 * Selected rows for agentPersonalAllocationArea table.
	 */
	private String agentPersonalAllocationAreaSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the AgentPersonalAllocationArea table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setAgentPersonalAllocationAreaSelectedRows
	 */
		public String getAgentPersonalAllocationAreaSelectedRows() {
		return agentPersonalAllocationAreaSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void agentPersonalAllocationAreaClearSelectedRows(ActionEvent e) {
		//agentPersonalAllocationAreaSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the AgentPersonalAllocationArea table. 
	 * @param value the new selected rows.
	 * @see #getAgentPersonalAllocationAreaSelectedRows
	 */
	public void setAgentPersonalAllocationAreaSelectedRows(String value) {
		agentPersonalAllocationAreaSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table agentPersonalAllocationArea.
	 * @return the selected object from table agentPersonalAllocationArea.
	 */
	protected AgentPersonalAllocationArea getAgentPersonalAllocationAreaSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getAgentPersonalAllocationAreaSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (AgentPersonalAllocationArea) agentPersonalAllocationAreaTableModel.get(Integer.parseInt(rowIndex));
	}

	private int agentPersonalAllocationAreaDataScrollerPage = 1;
    
    public int getAgentPersonalAllocationAreaDataScrollerPage() {
    	return agentPersonalAllocationAreaDataScrollerPage;
    }
    
    public void setAgentPersonalAllocationAreaDataScrollerPage(int page) {
    	this.agentPersonalAllocationAreaDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void agentPersonalAllocationAreaDataClearSelectedPage() {
    	agentPersonalAllocationAreaDataScrollerPage = 1;
    }
    
    /**
     *	Set the AgentPersonalAllocationAreaDataScroller to the last page.
     */
    public void setAgentPersonalAllocationAreaDataScrollerToLastPage()
    {
    	getAgentPersonalAllocationAreaTableComponent().gotoLastPage();
    }
    




	
	/**
	 * Sorter for agentPersonalAllocationArea table.
	 */
	protected SortHelper agentPersonalAllocationAreaSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AgentPersonalAllocationArea table.
	 * @return the SortHelper object for the AgentPersonalAllocationArea table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAgentPersonalAllocationAreaSorter() {
		return agentPersonalAllocationAreaSorter;
	}
	
    /**
	 * Data model for agentPersonalAllocationArea table.
	 */
	protected List agentPersonalAllocationAreaTableModel = null;

    /**
	 * Returns the data model for the agentPersonalAllocationArea table.
	 * @return the data model for the agentPersonalAllocationArea table.
	 */
	public List getAgentPersonalAllocationAreaTableModel()
	{	
		List valuesBO = getAgentPersonal().getAgentPersonalAllocationArea();

		// Build a new list so sorting doesn't affect business object.
		agentPersonalAllocationAreaTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			agentPersonalAllocationAreaTableModel.add(valuesBO.get(i));
		}

		// Sort list
		agentPersonalAllocationAreaSorter.sort(agentPersonalAllocationAreaTableModel);

		return agentPersonalAllocationAreaTableModel;
	}
	

	/**
	 * Build list of choices for indvCordInd.
	 * @return the list of choices.
	 */
	public List<SelectItem> getIndvCordIndOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "IndvCorpInd");
	}
	/**
	 * Build list of choices for producerAlternateNamesNameRecordsAprNameType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProducerAlternateNamesNameRecordsAprNameTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ProdNameType");
	}
	/**
	 * Build list of choices for agentPersonalClientCentricDataCommunicationType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPersonalClientCentricDataCommunicationTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentPersonalClientCentricData(), "communicationType", getAgentPersonalClientCentricData().getCommunicationType());
	}
	/**
	 * Build list of choices for masterRecordChangeSexCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getMasterRecordChangeSexCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getMasterRecordChange(), "sexCode", getMasterRecordChange().getSexCode());
	}
	/**
	 * Build list of choices for masterRecordChangePayNameCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getMasterRecordChangePayNameCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getMasterRecordChange(), "payNameCode", getMasterRecordChange().getPayNameCode());
	}
	/**
	 * Build list of choices for addressType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAddressTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "AddressType");
	}
	/**
	 * Build list of choices for physicalRefer.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPhysicalReferOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PhysicalReferential");
	}
	/**
	 * Build list of choices for referRecordType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getReferRecordTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "AddressRecordType");
	}
	/**
	 * Build list of choices for referAddressType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getReferAddressTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "AddressType");
	}
	/**
	 * Build list of choices for stateCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getStateCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "StateCode");
	}
	/**
	 * Build list of choices for countryCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCountryCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "CountryCode");
	}
	/**
	 * Build list of choices for displayAgreement.
	 * @return the list of choices.
	 */
	public List<SelectItem> getDisplayAgreementOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "DisplayAgreement");
	}
	/**
	 * Build list of choices for paymentMethod.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPaymentMethodOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PaymentMethod");
	}
	/**
	 * Build list of choices for eftIndOrg.
	 * @return the list of choices.
	 */
	public List<SelectItem> getEftIndOrgOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "EftInd");
	}
	/**
	 * Build list of choices for statementMethod.
	 * @return the list of choices.
	 */
	public List<SelectItem> getStatementMethodOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "StatementMethod");
	}
	/**
	 * Build list of choices for frequencyCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getFrequencyCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "FrequencyCode");
	}
	/**
	 * Build list of choices for eftstatus.
	 * @return the list of choices.
	 */
	public List<SelectItem> getEftstatusOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "EFT_STATUS");
	}
	/**
	 * Build list of choices for paymentAccount.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPaymentAccountOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "EFT_ACCOUNT_TYPE");
	}
	/**
	 * Build list of choices for amountPercentRadio.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAmountPercentRadioOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PayeeDefinitionCode");
	}
	/**
	 * Build list of choices for status.
	 * @return the list of choices.
	 */
	public List<SelectItem> getStatusOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "EFT_STATUS");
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