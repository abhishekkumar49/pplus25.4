package com.csc.fsg.life.webapp.pplus.policy;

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
import com.csc.fsg.life.pplus.policy.bo.ProducerGroupRecordsProducerGroups;
import com.csc.fsg.life.pplus.policy.bo.ProducerGroupRecordsProducerGroupsProducerRecord;
import com.csc.fsg.life.pplus.policy.bo.PolicyHierarchyRecords;
import com.csc.fsg.life.pplus.policy.bo.PolicyHierarchyRecordsPolicyHierarchy;
import com.csc.fsg.life.pplus.policy.bo.PolicyHierarchyRecord;
import com.csc.fsg.life.pplus.arch.bo.ValidationIndex;
import com.csc.fsg.life.pplus.arch.bo.FlexCompSchemaData;




/**
 * Basic backing bean for the PolicyProducer event.
 */
@SuppressWarnings("unused")
public class PolicyProducerBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "PolicyProducer";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** ProducerGroupRecordsProducerGroups Business Object. */
	protected ProducerGroupRecordsProducerGroups producerGroupRecordsProducerGroups;
	
	/** PolicyHierarchyRecords Business Object. */
	protected PolicyHierarchyRecords policyHierarchyRecords;
	
	/** PolicyHierarchyRecord Business Object. */
	protected PolicyHierarchyRecord policyHierarchyRecord;
	
	/** List supporting table for object FlexCompSchemaData. */
	protected List flexCompSchemaData = new ArrayList();

	/** List supporting table for object ValidationIndex. */
	protected List validationIndex = new ArrayList();

	/** Presentation only field for property searchRadio. */
	protected String searchRadio;

	
	/** Presentation only field for property general_Gp. */
	protected String general_Gp;

	
	/** Presentation only field for property general_Role. */
	protected String general_Role;

	
	/** Presentation only field for property general_Producer. */
	protected String general_Producer;

	
	/** Presentation only field for property general_Profile. */
	protected String general_Profile;

	
	/** Presentation only field for property modalOperation. */
	protected String modalOperation;

	
	/** Presentation only field for property agentName. */
	protected String agentName;

	
	/** Presentation only field for property firstYearCommissions_Regular. */
	protected Double firstYearCommissions_Regular;

	
	/** Presentation only field for property firstYearCommission_SubTotal1. */
	protected Double firstYearCommission_SubTotal1;

	
	/** Presentation only field for property firstYearCommission_SubTotal2. */
	protected Double firstYearCommission_SubTotal2;

	
	/** Presentation only field for property renewalCommissions_Regular. */
	protected Double renewalCommissions_Regular;

	
	/** Presentation only field for property renewalCommission_SubTotal1. */
	protected Double renewalCommission_SubTotal1;

	
	/** Presentation only field for property renewalCommission_SubTotal2. */
	protected Double renewalCommission_SubTotal2;

	
	/** Presentation only field for property commissionsServiceFee_Regular. */
	protected Double commissionsServiceFee_Regular;

	
	/** Presentation only field for property commissionsServiceFee_DumpInCommissions. */
	protected Double commissionsServiceFee_DumpInCommissions;

	
	/** Presentation only field for property commissionsServiceFee_SubTotal1. */
	protected Double commissionsServiceFee_SubTotal1;

	
	/** Presentation only field for property commissionsServiceFee_Category1. */
	protected Double commissionsServiceFee_Category1;

	
	/** Presentation only field for property commissionsServiceFee_Category2. */
	protected Double commissionsServiceFee_Category2;

	
	/** Presentation only field for property commissionsServiceFee_Category3. */
	protected Double commissionsServiceFee_Category3;

	
	/** Presentation only field for property commissionsServiceFee_SubTotal2. */
	protected Double commissionsServiceFee_SubTotal2;

	
	/** Presentation only field for property surrenderedExpAllowances. */
	protected Double surrenderedExpAllowances;

	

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
		
		producerGroupRecordsProducerGroups = (ProducerGroupRecordsProducerGroups)initObject(producerGroupRecordsProducerGroups, ProducerGroupRecordsProducerGroups.class);
		policyHierarchyRecords = (PolicyHierarchyRecords)initObject(policyHierarchyRecords, PolicyHierarchyRecords.class);
		policyHierarchyRecord = (PolicyHierarchyRecord)initObject(policyHierarchyRecord, PolicyHierarchyRecord.class);

		
		// Presentation only default values
		searchRadio = SelectHelper.getDefaultValue(getUserContext(), "ProducerGroupSearchOption");
		general_Role = SelectHelper.getDefaultValue(getUserContext(), "RoleCode");
		setInitialized(true);	
	}


	/**
	 * Returns the ProducerGroupRecordsProducerGroups business object.
	 * @return the ProducerGroupRecordsProducerGroups business object.
	 * @see #setProducerGroupRecordsProducerGroups
	 */
	public ProducerGroupRecordsProducerGroups getProducerGroupRecordsProducerGroups() {
		return producerGroupRecordsProducerGroups;
	}
	
	/**
	 * Sets the ProducerGroupRecordsProducerGroups business object.
	 * @param producerGroupRecordsProducerGroups the new value for the ProducerGroupRecordsProducerGroups business object.
	 * @see #getProducerGroupRecordsProducerGroups
	 */
	public void setProducerGroupRecordsProducerGroups(ProducerGroupRecordsProducerGroups producerGroupRecordsProducerGroups) {
		this.producerGroupRecordsProducerGroups = producerGroupRecordsProducerGroups;
	}

	/**
	 * Returns the PolicyHierarchyRecords business object.
	 * @return the PolicyHierarchyRecords business object.
	 * @see #setPolicyHierarchyRecords
	 */
	public PolicyHierarchyRecords getPolicyHierarchyRecords() {
		return policyHierarchyRecords;
	}
	
	/**
	 * Sets the PolicyHierarchyRecords business object.
	 * @param policyHierarchyRecords the new value for the PolicyHierarchyRecords business object.
	 * @see #getPolicyHierarchyRecords
	 */
	public void setPolicyHierarchyRecords(PolicyHierarchyRecords policyHierarchyRecords) {
		this.policyHierarchyRecords = policyHierarchyRecords;
	}

	/**
	 * Returns the PolicyHierarchyRecord business object.
	 * @return the PolicyHierarchyRecord business object.
	 * @see #setPolicyHierarchyRecord
	 */
	public PolicyHierarchyRecord getPolicyHierarchyRecord() {
		return policyHierarchyRecord;
	}
	
	/**
	 * Sets the PolicyHierarchyRecord business object.
	 * @param policyHierarchyRecord the new value for the PolicyHierarchyRecord business object.
	 * @see #getPolicyHierarchyRecord
	 */
	public void setPolicyHierarchyRecord(PolicyHierarchyRecord policyHierarchyRecord) {
		this.policyHierarchyRecord = policyHierarchyRecord;
	}

	/**
	 * Returns the list of FlexCompSchemaData objects. 
	 * @return the list of FlexCompSchemaData objects. 
	 */
	public List getFlexCompSchemaData() {
		return flexCompSchemaData;
	}

	/**
	 * Returns the list of ValidationIndex objects. 
	 * @return the list of ValidationIndex objects. 
	 */
	public List getValidationIndex() {
		return validationIndex;
	}

	/**
	 * Returns the SearchRadio presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SearchRadio presentation only field.
	 * @see #setSearchRadio
	 */
	public String getSearchRadio()
	{
		return searchRadio;
	}
		
	/**
	 * Sets the SearchRadio presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SearchRadio presentation only field.
	 * @see #getSearchRadio
	 */
	public void setSearchRadio(String value) {
		searchRadio = value;
	}

	/**
	 * Returns the General_Gp presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the General_Gp presentation only field.
	 * @see #setGeneral_Gp
	 */
	public String getGeneral_Gp()
	{
		return general_Gp;
	}
		
	/**
	 * Sets the General_Gp presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the General_Gp presentation only field.
	 * @see #getGeneral_Gp
	 */
	public void setGeneral_Gp(String value) {
		general_Gp = value;
	}

	/**
	 * Returns the General_Role presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the General_Role presentation only field.
	 * @see #setGeneral_Role
	 */
	public String getGeneral_Role()
	{
		return general_Role;
	}
		
	/**
	 * Sets the General_Role presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the General_Role presentation only field.
	 * @see #getGeneral_Role
	 */
	public void setGeneral_Role(String value) {
		general_Role = value;
	}

	/**
	 * Returns the General_Producer presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the General_Producer presentation only field.
	 * @see #setGeneral_Producer
	 */
	public String getGeneral_Producer()
	{
		return general_Producer;
	}
		
	/**
	 * Sets the General_Producer presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the General_Producer presentation only field.
	 * @see #getGeneral_Producer
	 */
	public void setGeneral_Producer(String value) {
		general_Producer = value;
	}

	/**
	 * Returns the General_Profile presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the General_Profile presentation only field.
	 * @see #setGeneral_Profile
	 */
	public String getGeneral_Profile()
	{
		return general_Profile;
	}
		
	/**
	 * Sets the General_Profile presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the General_Profile presentation only field.
	 * @see #getGeneral_Profile
	 */
	public void setGeneral_Profile(String value) {
		general_Profile = value;
	}

	/**
	 * Returns the ModalOperation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ModalOperation presentation only field.
	 * @see #setModalOperation
	 */
	public String getModalOperation()
	{
		return modalOperation;
	}
		
	/**
	 * Sets the ModalOperation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ModalOperation presentation only field.
	 * @see #getModalOperation
	 */
	public void setModalOperation(String value) {
		modalOperation = value;
	}

	/**
	 * Returns the AgentName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AgentName presentation only field.
	 * @see #setAgentName
	 */
	public String getAgentName()
	{
		return agentName;
	}
		
	/**
	 * Sets the AgentName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AgentName presentation only field.
	 * @see #getAgentName
	 */
	public void setAgentName(String value) {
		agentName = value;
	}

	/**
	 * Returns the FirstYearCommissions_Regular presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FirstYearCommissions_Regular presentation only field.
	 * @see #setFirstYearCommissions_Regular
	 */
	public Double getFirstYearCommissions_Regular()
	{
		return firstYearCommissions_Regular;
	}
		
	/**
	 * Sets the FirstYearCommissions_Regular presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FirstYearCommissions_Regular presentation only field.
	 * @see #getFirstYearCommissions_Regular
	 */
	public void setFirstYearCommissions_Regular(Double value) {
		firstYearCommissions_Regular = value;
	}

	/**
	 * Returns the FirstYearCommission_SubTotal1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FirstYearCommission_SubTotal1 presentation only field.
	 * @see #setFirstYearCommission_SubTotal1
	 */
	public Double getFirstYearCommission_SubTotal1()
	{
		return firstYearCommission_SubTotal1;
	}
		
	/**
	 * Sets the FirstYearCommission_SubTotal1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FirstYearCommission_SubTotal1 presentation only field.
	 * @see #getFirstYearCommission_SubTotal1
	 */
	public void setFirstYearCommission_SubTotal1(Double value) {
		firstYearCommission_SubTotal1 = value;
	}

	/**
	 * Returns the FirstYearCommission_SubTotal2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FirstYearCommission_SubTotal2 presentation only field.
	 * @see #setFirstYearCommission_SubTotal2
	 */
	public Double getFirstYearCommission_SubTotal2()
	{
		return firstYearCommission_SubTotal2;
	}
		
	/**
	 * Sets the FirstYearCommission_SubTotal2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FirstYearCommission_SubTotal2 presentation only field.
	 * @see #getFirstYearCommission_SubTotal2
	 */
	public void setFirstYearCommission_SubTotal2(Double value) {
		firstYearCommission_SubTotal2 = value;
	}

	/**
	 * Returns the RenewalCommissions_Regular presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RenewalCommissions_Regular presentation only field.
	 * @see #setRenewalCommissions_Regular
	 */
	public Double getRenewalCommissions_Regular()
	{
		return renewalCommissions_Regular;
	}
		
	/**
	 * Sets the RenewalCommissions_Regular presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RenewalCommissions_Regular presentation only field.
	 * @see #getRenewalCommissions_Regular
	 */
	public void setRenewalCommissions_Regular(Double value) {
		renewalCommissions_Regular = value;
	}

	/**
	 * Returns the RenewalCommission_SubTotal1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RenewalCommission_SubTotal1 presentation only field.
	 * @see #setRenewalCommission_SubTotal1
	 */
	public Double getRenewalCommission_SubTotal1()
	{
		return renewalCommission_SubTotal1;
	}
		
	/**
	 * Sets the RenewalCommission_SubTotal1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RenewalCommission_SubTotal1 presentation only field.
	 * @see #getRenewalCommission_SubTotal1
	 */
	public void setRenewalCommission_SubTotal1(Double value) {
		renewalCommission_SubTotal1 = value;
	}

	/**
	 * Returns the RenewalCommission_SubTotal2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RenewalCommission_SubTotal2 presentation only field.
	 * @see #setRenewalCommission_SubTotal2
	 */
	public Double getRenewalCommission_SubTotal2()
	{
		return renewalCommission_SubTotal2;
	}
		
	/**
	 * Sets the RenewalCommission_SubTotal2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RenewalCommission_SubTotal2 presentation only field.
	 * @see #getRenewalCommission_SubTotal2
	 */
	public void setRenewalCommission_SubTotal2(Double value) {
		renewalCommission_SubTotal2 = value;
	}

	/**
	 * Returns the CommissionsServiceFee_Regular presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommissionsServiceFee_Regular presentation only field.
	 * @see #setCommissionsServiceFee_Regular
	 */
	public Double getCommissionsServiceFee_Regular()
	{
		return commissionsServiceFee_Regular;
	}
		
	/**
	 * Sets the CommissionsServiceFee_Regular presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommissionsServiceFee_Regular presentation only field.
	 * @see #getCommissionsServiceFee_Regular
	 */
	public void setCommissionsServiceFee_Regular(Double value) {
		commissionsServiceFee_Regular = value;
	}

	/**
	 * Returns the CommissionsServiceFee_DumpInCommissions presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommissionsServiceFee_DumpInCommissions presentation only field.
	 * @see #setCommissionsServiceFee_DumpInCommissions
	 */
	public Double getCommissionsServiceFee_DumpInCommissions()
	{
		return commissionsServiceFee_DumpInCommissions;
	}
		
	/**
	 * Sets the CommissionsServiceFee_DumpInCommissions presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommissionsServiceFee_DumpInCommissions presentation only field.
	 * @see #getCommissionsServiceFee_DumpInCommissions
	 */
	public void setCommissionsServiceFee_DumpInCommissions(Double value) {
		commissionsServiceFee_DumpInCommissions = value;
	}

	/**
	 * Returns the CommissionsServiceFee_SubTotal1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommissionsServiceFee_SubTotal1 presentation only field.
	 * @see #setCommissionsServiceFee_SubTotal1
	 */
	public Double getCommissionsServiceFee_SubTotal1()
	{
		return commissionsServiceFee_SubTotal1;
	}
		
	/**
	 * Sets the CommissionsServiceFee_SubTotal1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommissionsServiceFee_SubTotal1 presentation only field.
	 * @see #getCommissionsServiceFee_SubTotal1
	 */
	public void setCommissionsServiceFee_SubTotal1(Double value) {
		commissionsServiceFee_SubTotal1 = value;
	}

	/**
	 * Returns the CommissionsServiceFee_Category1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommissionsServiceFee_Category1 presentation only field.
	 * @see #setCommissionsServiceFee_Category1
	 */
	public Double getCommissionsServiceFee_Category1()
	{
		return commissionsServiceFee_Category1;
	}
		
	/**
	 * Sets the CommissionsServiceFee_Category1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommissionsServiceFee_Category1 presentation only field.
	 * @see #getCommissionsServiceFee_Category1
	 */
	public void setCommissionsServiceFee_Category1(Double value) {
		commissionsServiceFee_Category1 = value;
	}

	/**
	 * Returns the CommissionsServiceFee_Category2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommissionsServiceFee_Category2 presentation only field.
	 * @see #setCommissionsServiceFee_Category2
	 */
	public Double getCommissionsServiceFee_Category2()
	{
		return commissionsServiceFee_Category2;
	}
		
	/**
	 * Sets the CommissionsServiceFee_Category2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommissionsServiceFee_Category2 presentation only field.
	 * @see #getCommissionsServiceFee_Category2
	 */
	public void setCommissionsServiceFee_Category2(Double value) {
		commissionsServiceFee_Category2 = value;
	}

	/**
	 * Returns the CommissionsServiceFee_Category3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommissionsServiceFee_Category3 presentation only field.
	 * @see #setCommissionsServiceFee_Category3
	 */
	public Double getCommissionsServiceFee_Category3()
	{
		return commissionsServiceFee_Category3;
	}
		
	/**
	 * Sets the CommissionsServiceFee_Category3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommissionsServiceFee_Category3 presentation only field.
	 * @see #getCommissionsServiceFee_Category3
	 */
	public void setCommissionsServiceFee_Category3(Double value) {
		commissionsServiceFee_Category3 = value;
	}

	/**
	 * Returns the CommissionsServiceFee_SubTotal2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommissionsServiceFee_SubTotal2 presentation only field.
	 * @see #setCommissionsServiceFee_SubTotal2
	 */
	public Double getCommissionsServiceFee_SubTotal2()
	{
		return commissionsServiceFee_SubTotal2;
	}
		
	/**
	 * Sets the CommissionsServiceFee_SubTotal2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommissionsServiceFee_SubTotal2 presentation only field.
	 * @see #getCommissionsServiceFee_SubTotal2
	 */
	public void setCommissionsServiceFee_SubTotal2(Double value) {
		commissionsServiceFee_SubTotal2 = value;
	}

	/**
	 * Returns the SurrenderedExpAllowances presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SurrenderedExpAllowances presentation only field.
	 * @see #setSurrenderedExpAllowances
	 */
	public Double getSurrenderedExpAllowances()
	{
		return surrenderedExpAllowances;
	}
		
	/**
	 * Sets the SurrenderedExpAllowances presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SurrenderedExpAllowances presentation only field.
	 * @see #getSurrenderedExpAllowances
	 */
	public void setSurrenderedExpAllowances(Double value) {
		surrenderedExpAllowances = value;
	}



    /**
	 * Returns the JSF UI component for the ProducerGroupRecordsProducerGroupsProducerRecord table.
	 * @return the JSF UI component for the ProducerGroupRecordsProducerGroupsProducerRecord table.
	 */
	public CustomHtmlDataTable getProducerGroupRecordsProducerGroupsProducerRecordTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:ProducerGroupRecordsProducerGroupsProducerRecord"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getProducerGroupRecordsProducerGroupsProducerRecordColumnClasses()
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

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	/**
	 * Selected rows for producerGroupRecordsProducerGroupsProducerRecord table.
	 */
	private String producerGroupRecordsProducerGroupsProducerRecordSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the ProducerGroupRecordsProducerGroupsProducerRecord table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setProducerGroupRecordsProducerGroupsProducerRecordSelectedRows
	 */
		public String getProducerGroupRecordsProducerGroupsProducerRecordSelectedRows() {
		return producerGroupRecordsProducerGroupsProducerRecordSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void producerGroupRecordsProducerGroupsProducerRecordClearSelectedRows(ActionEvent e) {
		//producerGroupRecordsProducerGroupsProducerRecordSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the ProducerGroupRecordsProducerGroupsProducerRecord table. 
	 * @param value the new selected rows.
	 * @see #getProducerGroupRecordsProducerGroupsProducerRecordSelectedRows
	 */
	public void setProducerGroupRecordsProducerGroupsProducerRecordSelectedRows(String value) {
		producerGroupRecordsProducerGroupsProducerRecordSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table producerGroupRecordsProducerGroupsProducerRecord.
	 * @return the selected object from table producerGroupRecordsProducerGroupsProducerRecord.
	 */
	protected ProducerGroupRecordsProducerGroupsProducerRecord getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getProducerGroupRecordsProducerGroupsProducerRecordSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (ProducerGroupRecordsProducerGroupsProducerRecord) producerGroupRecordsProducerGroupsProducerRecordTableModel.get(Integer.parseInt(rowIndex));
	}

	private int producerGroupRecordsProducerGroupsProducerRecordDataScrollerPage = 1;
    
    public int getProducerGroupRecordsProducerGroupsProducerRecordDataScrollerPage() {
    	return producerGroupRecordsProducerGroupsProducerRecordDataScrollerPage;
    }
    
    public void setProducerGroupRecordsProducerGroupsProducerRecordDataScrollerPage(int page) {
    	this.producerGroupRecordsProducerGroupsProducerRecordDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void producerGroupRecordsProducerGroupsProducerRecordDataClearSelectedPage() {
    	producerGroupRecordsProducerGroupsProducerRecordDataScrollerPage = 1;
    }
    
    /**
     *	Set the ProducerGroupRecordsProducerGroupsProducerRecordDataScroller to the last page.
     */
    public void setProducerGroupRecordsProducerGroupsProducerRecordDataScrollerToLastPage()
    {
    	getProducerGroupRecordsProducerGroupsProducerRecordTableComponent().gotoLastPage();
    }
    




	
	/**
	 * Sorter for producerGroupRecordsProducerGroupsProducerRecord table.
	 */
	protected SortHelper producerGroupRecordsProducerGroupsProducerRecordSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the ProducerGroupRecordsProducerGroupsProducerRecord table.
	 * @return the SortHelper object for the ProducerGroupRecordsProducerGroupsProducerRecord table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getProducerGroupRecordsProducerGroupsProducerRecordSorter() {
		return producerGroupRecordsProducerGroupsProducerRecordSorter;
	}
	
    /**
	 * Data model for producerGroupRecordsProducerGroupsProducerRecord table.
	 */
	protected List producerGroupRecordsProducerGroupsProducerRecordTableModel = null;

    /**
	 * Returns the data model for the producerGroupRecordsProducerGroupsProducerRecord table.
	 * @return the data model for the producerGroupRecordsProducerGroupsProducerRecord table.
	 */
	public List getProducerGroupRecordsProducerGroupsProducerRecordTableModel()
	{	
		List valuesBO = getProducerGroupRecordsProducerGroups().getProducerGroupRecordsProducerGroupsProducerRecord();

		// Build a new list so sorting doesn't affect business object.
		producerGroupRecordsProducerGroupsProducerRecordTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			producerGroupRecordsProducerGroupsProducerRecordTableModel.add(valuesBO.get(i));
		}

		// Sort list
		producerGroupRecordsProducerGroupsProducerRecordSorter.sort(producerGroupRecordsProducerGroupsProducerRecordTableModel);

		return producerGroupRecordsProducerGroupsProducerRecordTableModel;
	}
	


    /**
	 * Returns the JSF UI component for the PolicyHierarchyRecordsPolicyHierarchy table.
	 * @return the JSF UI component for the PolicyHierarchyRecordsPolicyHierarchy table.
	 */
	public CustomHtmlDataTable getPolicyHierarchyRecordsPolicyHierarchyTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:PolicyHierarchyRecordsPolicyHierarchy"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getPolicyHierarchyRecordsPolicyHierarchyColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	/**
	 * Selected rows for policyHierarchyRecordsPolicyHierarchy table.
	 */
	private String policyHierarchyRecordsPolicyHierarchySelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the PolicyHierarchyRecordsPolicyHierarchy table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setPolicyHierarchyRecordsPolicyHierarchySelectedRows
	 */
		public String getPolicyHierarchyRecordsPolicyHierarchySelectedRows() {
		return policyHierarchyRecordsPolicyHierarchySelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void policyHierarchyRecordsPolicyHierarchyClearSelectedRows(ActionEvent e) {
		//policyHierarchyRecordsPolicyHierarchySelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the PolicyHierarchyRecordsPolicyHierarchy table. 
	 * @param value the new selected rows.
	 * @see #getPolicyHierarchyRecordsPolicyHierarchySelectedRows
	 */
	public void setPolicyHierarchyRecordsPolicyHierarchySelectedRows(String value) {
		policyHierarchyRecordsPolicyHierarchySelectedRows = value;
	}
	
	/**
	 * Get the selected object from table policyHierarchyRecordsPolicyHierarchy.
	 * @return the selected object from table policyHierarchyRecordsPolicyHierarchy.
	 */
	protected PolicyHierarchyRecordsPolicyHierarchy getPolicyHierarchyRecordsPolicyHierarchySelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getPolicyHierarchyRecordsPolicyHierarchySelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (PolicyHierarchyRecordsPolicyHierarchy) policyHierarchyRecordsPolicyHierarchyTableModel.get(Integer.parseInt(rowIndex));
	}

	private int policyHierarchyRecordsPolicyHierarchyDataScrollerPage = 1;
    
    public int getPolicyHierarchyRecordsPolicyHierarchyDataScrollerPage() {
    	return policyHierarchyRecordsPolicyHierarchyDataScrollerPage;
    }
    
    public void setPolicyHierarchyRecordsPolicyHierarchyDataScrollerPage(int page) {
    	this.policyHierarchyRecordsPolicyHierarchyDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void policyHierarchyRecordsPolicyHierarchyDataClearSelectedPage() {
    	policyHierarchyRecordsPolicyHierarchyDataScrollerPage = 1;
    }
    
    /**
     *	Set the PolicyHierarchyRecordsPolicyHierarchyDataScroller to the last page.
     */
    public void setPolicyHierarchyRecordsPolicyHierarchyDataScrollerToLastPage()
    {
    	getPolicyHierarchyRecordsPolicyHierarchyTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportPolicyHierarchyRecordsPolicyHierarchyData()
	{
		return "";
	}



	
	/**
	 * Sorter for policyHierarchyRecordsPolicyHierarchy table.
	 */
	protected SortHelper policyHierarchyRecordsPolicyHierarchySorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the PolicyHierarchyRecordsPolicyHierarchy table.
	 * @return the SortHelper object for the PolicyHierarchyRecordsPolicyHierarchy table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getPolicyHierarchyRecordsPolicyHierarchySorter() {
		return policyHierarchyRecordsPolicyHierarchySorter;
	}
	
    /**
	 * Data model for policyHierarchyRecordsPolicyHierarchy table.
	 */
	protected List policyHierarchyRecordsPolicyHierarchyTableModel = null;

    /**
	 * Returns the data model for the policyHierarchyRecordsPolicyHierarchy table.
	 * @return the data model for the policyHierarchyRecordsPolicyHierarchy table.
	 */
	public List getPolicyHierarchyRecordsPolicyHierarchyTableModel()
	{	
		List valuesBO = getPolicyHierarchyRecords().getPolicyHierarchyRecordsPolicyHierarchy();

		// Build a new list so sorting doesn't affect business object.
		policyHierarchyRecordsPolicyHierarchyTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			policyHierarchyRecordsPolicyHierarchyTableModel.add(valuesBO.get(i));
		}

		// Sort list
		policyHierarchyRecordsPolicyHierarchySorter.sort(policyHierarchyRecordsPolicyHierarchyTableModel);

		return policyHierarchyRecordsPolicyHierarchyTableModel;
	}
	

	
	/** Stores the dynamic columns. */
	protected List columns = new ArrayList();
	
    /**
	 * @return the dynamic columns for the FlexCompSchemaData table.
	 */
	public List getColumns() {
		return columns;
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getFlexCompSchemaDataColumnClasses()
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
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportFlexCompSchemaDataData()
	{
		return "";
	}



	
	/**
	 * Sorter for flexCompSchemaData table.
	 */
	protected SortHelper flexCompSchemaDataSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the FlexCompSchemaData table.
	 * @return the SortHelper object for the FlexCompSchemaData table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getFlexCompSchemaDataSorter() {
		return flexCompSchemaDataSorter;
	}
	
    /**
	 * Data model for flexCompSchemaData table.
	 */
	protected List flexCompSchemaDataTableModel = null;

    /**
	 * Returns the data model for the flexCompSchemaData table.
	 * @return the data model for the flexCompSchemaData table.
	 */
	public List getFlexCompSchemaDataTableModel()
	{	
		List valuesBO = getFlexCompSchemaData();

		// Build a new list so sorting doesn't affect business object.
		flexCompSchemaDataTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			flexCompSchemaDataTableModel.add(valuesBO.get(i));
		}

		// Sort list
		flexCompSchemaDataSorter.sort(flexCompSchemaDataTableModel);

		return flexCompSchemaDataTableModel;
	}
	


    /**
	 * Returns the JSF UI component for the ValidationIndex table.
	 * @return the JSF UI component for the ValidationIndex table.
	 */
	public CustomHtmlDataTable getValidationIndexTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:ValidationIndex"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getValidationIndexColumnClasses()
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

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	/**
	 * Selected rows for validationIndex table.
	 */
	private String validationIndexSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the ValidationIndex table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setValidationIndexSelectedRows
	 */
		public String getValidationIndexSelectedRows() {
		return validationIndexSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void validationIndexClearSelectedRows(ActionEvent e) {
		//validationIndexSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the ValidationIndex table. 
	 * @param value the new selected rows.
	 * @see #getValidationIndexSelectedRows
	 */
	public void setValidationIndexSelectedRows(String value) {
		validationIndexSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table validationIndex.
	 * @return the selected object from table validationIndex.
	 */
	protected ValidationIndex getValidationIndexSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getValidationIndexSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (ValidationIndex) validationIndexTableModel.get(Integer.parseInt(rowIndex));
	}

	private int validationIndexDataScrollerPage = 1;
    
    public int getValidationIndexDataScrollerPage() {
    	return validationIndexDataScrollerPage;
    }
    
    public void setValidationIndexDataScrollerPage(int page) {
    	this.validationIndexDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void validationIndexDataClearSelectedPage() {
    	validationIndexDataScrollerPage = 1;
    }
    
    /**
     *	Set the ValidationIndexDataScroller to the last page.
     */
    public void setValidationIndexDataScrollerToLastPage()
    {
    	getValidationIndexTableComponent().gotoLastPage();
    }
    




	
	/**
	 * Sorter for validationIndex table.
	 */
	protected SortHelper validationIndexSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the ValidationIndex table.
	 * @return the SortHelper object for the ValidationIndex table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getValidationIndexSorter() {
		return validationIndexSorter;
	}
	
    /**
	 * Data model for validationIndex table.
	 */
	protected List validationIndexTableModel = null;

    /**
	 * Returns the data model for the validationIndex table.
	 * @return the data model for the validationIndex table.
	 */
	public List getValidationIndexTableModel()
	{	
		List valuesBO = getValidationIndex();

		// Build a new list so sorting doesn't affect business object.
		validationIndexTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			validationIndexTableModel.add(valuesBO.get(i));
		}

		// Sort list
		validationIndexSorter.sort(validationIndexTableModel);

		return validationIndexTableModel;
	}
	

	/**
	 * Build list of choices for searchRadio.
	 * @return the list of choices.
	 */
	public List<SelectItem> getSearchRadioOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ProducerGroupSearchOption");
	}
	/**
	 * Build list of choices for general_Gp.
	 * @return the list of choices.
	 */
	public List<SelectItem> getGeneral_GpOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	/**
	 * Build list of choices for general_Role.
	 * @return the list of choices.
	 */
	public List<SelectItem> getGeneral_RoleOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "RoleCode");
	}
	/**
	 * Build list of choices for general_Producer.
	 * @return the list of choices.
	 */
	public List<SelectItem> getGeneral_ProducerOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	/**
	 * Build list of choices for policyHierarchyRecordOverrideIndicator.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPolicyHierarchyRecordOverrideIndicatorOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getPolicyHierarchyRecord(), "overrideIndicator", getPolicyHierarchyRecord().getOverrideIndicator());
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