package com.csc.fsg.life.webapp.pplus.producer;

import static com.csc.fsg.life.webapp.pplus.hierarchy.HierarchyEntireReportBackingBean.REPORT_EFF_DATE;
import static com.csc.fsg.life.webapp.pplus.hierarchy.HierarchyEntireReportBackingBean.REPORT_SELECTED_ACRS;
import static com.csc.fsg.life.webapp.pplus.hierarchy.HierarchyManagementBackingBean.INITIAL_SOURCE_PROFILE;

import java.io.IOException;
import java.io.OutputStream;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;
import java.util.TreeMap;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.component.html.HtmlInputHidden;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;
import jakarta.faces.model.SelectItem;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.support.MutableSortDefinition;
import org.springframework.beans.support.PropertyComparator;
import org.springframework.dao.DataAccessException;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.BusinessMessage;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.common.util.NumberHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AcrHindexModel;
import com.csc.fsg.life.pplus.arch.bo.AcrModel;
import com.csc.fsg.life.pplus.arch.bo.Acrs1Model;
import com.csc.fsg.life.pplus.arch.bo.AdvisorBillingAbility;
import com.csc.fsg.life.pplus.arch.bo.AgtecmModel;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.AprpfModel;
import com.csc.fsg.life.pplus.arch.bo.DistModel;
import com.csc.fsg.life.pplus.arch.bo.FlexCompSchemaData;
import com.csc.fsg.life.pplus.arch.bo.Flexible_compensation_percentModel;
import com.csc.fsg.life.pplus.arch.bo.Flexible_compensation_schemaModel;
import com.csc.fsg.life.pplus.arch.bo.HmDownlineSearchModel;
import com.csc.fsg.life.pplus.arch.bo.IdChange;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.OnlineMaintenanceHistoryModel;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.bo.ProductGroupingSchemaData;
import com.csc.fsg.life.pplus.arch.bo.RiaBillingGroupModel;
import com.csc.fsg.life.pplus.arch.bo.RiaBillingGroupPolicyModel;
import com.csc.fsg.life.pplus.arch.bo.SchemaCellData;
import com.csc.fsg.life.pplus.arch.bo.SchemaColumnData;
import com.csc.fsg.life.pplus.arch.bo.Tob2oModel;
import com.csc.fsg.life.pplus.arch.bo.Tob3oModel;
import com.csc.fsg.life.pplus.arch.bo.Tob4oModel;
import com.csc.fsg.life.pplus.arch.bo.Tob5oModel;
import com.csc.fsg.life.pplus.arch.bo.TobaoModel;
import com.csc.fsg.life.pplus.arch.bo.TobcoModel;
import com.csc.fsg.life.pplus.arch.bo.TobeoModel;
import com.csc.fsg.life.pplus.arch.bo.TobtoModel;
import com.csc.fsg.life.pplus.arch.bo.TobvrModel;
import com.csc.fsg.life.pplus.arch.bo.TobwoModel;
import com.csc.fsg.life.pplus.arch.bo.TobxoModel;
import com.csc.fsg.life.pplus.arch.bo.Toc2oModel;
import com.csc.fsg.life.pplus.arch.service.HierarchyManagementService;
import com.csc.fsg.life.pplus.arch.service.ProducerPayInformationService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.AgentCommission;
import com.csc.fsg.life.pplus.policy.bo.AgentCommissionAdvUpdBillingData;
import com.csc.fsg.life.pplus.policy.bo.AgentCommissionFlexCompData;
import com.csc.fsg.life.pplus.policy.bo.AgentCommissionPlanTableOverrideData;
import com.csc.fsg.life.pplus.policy.bo.AgentCommissions;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.pplus.producer.bo.CommissionHierarchyIndex;
import com.csc.fsg.life.pplus.producer.bo.CommissionHierarchyIndexCommHierIndex;
import com.csc.fsg.life.pplus.producer.bo.ContractInq;
import com.csc.fsg.life.pplus.producer.bo.ContractInqPplusContract;
import com.csc.fsg.life.pplus.producer.bo.HierValidation;
import com.csc.fsg.life.webapp.util.CustomHtmlDataTable;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SecureHtmlInputText;
import com.csc.fsg.life.webapp.util.SecureHtmlSelectOneMenu;
import com.csc.fsg.life.webapp.util.SecureHtmlSelectOneRadio;
import com.csc.fsg.life.webapp.util.SelectHelper;

/* Modifications :ENH1146 , PPREL14-871, PPREL14-925, PP1402-68, PPLUS-582, ENH1146B, ENH1261, T0202, T0199, 
 * ENH1267, ENH1152, PPLUS-2507, PPLUSDEV-381, PPLUSDEV-6794, PPLUSDEV-8004, ENH1319, ENH1331, ENH1322, T0241, PPLUSDEV-13085 */

public class AgreementInquiryMaintenanceCustomBackingBean extends AgreementInquiryMaintenanceBackingBean {

	private FacesErrorUtil errorUtil = null;
	private ContractInq contractInq;
	private Date oldTermDate;
	private String agentId;
	private String supAgentId;
	private String supAgentProfile;
	private Date terminationDate;
	private ProducerAgreementQTCustomBackingBean producerAgreementQTBackingBean;
	private AgentCommissionPlanTableOverrideData agentCommissionPlanTableOverrideDataLocal;
	private List<SelectItem> rulesLookupPlanCodeOptions = null;
	private boolean isAdvancePlanFound = true;
	private boolean ob4RulesTableMessageFound;
	private boolean doesSuperiorAgentExist = true;
	private List<SelectItem> schemaGroupOptions = new ArrayList<SelectItem>();
	private List<TobwoModel> tobwoModels;

	public static final String TEMP_SCHEMA_GROUP = "0";
	public static final String ADD_UPDATE = "ADDUPDATE";
	public static final String ADD_SCHEMA = "ADDSCHEMA";
	public static final String UPDATE_SCHEMA = "UPDATESCHEMA";
	public static final String REMOVE_OPERATION = "REMOVE";
	public static final String REFRESH_OPERATION = "REFRESH";
	public static final String ATTACH_FLEX_COMP_SCHEMA_DATA = "ATTACH_FLEX_COMP_SCHEMA_DATA";
	public static final String COLUMN_TYPE_DOUBLE = "Double";
	public static final String REQUEST_PARAM_KEY_PARTIAL_EVENT = "jakarta.faces.partial.event";
	private static final AcrHindexModel a2 = null;

	private Map<String, String> polNumStatusMap = new HashMap<String, String>();
	private boolean policyAssociated = false;

	/*
	 * private String riaBillingGroupPolicyDialogState; public String
	 * getRiaBillingGroupPolicyDialogState() { return
	 * riaBillingGroupPolicyDialogState; }
	 * 
	 * public void setRiaBillingGroupPolicyDialogState(String
	 * riaBillingGroupPolicyDialogState) { this.riaBillingGroupPolicyDialogState =
	 * riaBillingGroupPolicyDialogState; }
	 */

	public static final String OPEN = "O";
	public static final String SEARCH = "S";
	public static final String UPDATED = "U";

	/**
	 * Constructor
	 */
	public AgreementInquiryMaintenanceCustomBackingBean() {
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.producer.AgreementInquiryMaintenanceCustom");
	}

	public AgentCommissionPlanTableOverrideData getAgentCommissionPlanTableOverrideDataLocal() {
		return agentCommissionPlanTableOverrideDataLocal;
	}

	public void setAgentCommissionPlanTableOverrideDataLocal(
			AgentCommissionPlanTableOverrideData agentCommissionPlanTableOverrideDataLocal) {
		this.agentCommissionPlanTableOverrideDataLocal = agentCommissionPlanTableOverrideDataLocal;
	}

	public ProducerAgreementQTCustomBackingBean getProducerAgreementQTBackingBean() {
		return producerAgreementQTBackingBean;
	}

	public void setProducerAgreementQTBackingBean(ProducerAgreementQTCustomBackingBean qt) {
		producerAgreementQTBackingBean = qt;
	}

	/**
	 * Lifecycle method used to initialize any beans prior to page load.
	 * 
	 * @throws BusinessException If there is an exception during initialization.
	 */
	public void init() throws BusinessException {
		// Call framework first.

		if (isInitialized()) {

			if (currentPage != null && currentPage.equals("RiaBillingGroup")) {
				if (getRiaBillingGroupModelSelectedObject() != null) {
					poulateBillingGroupDetailFields();
					List<RiaBillingGroupPolicyModel> policyList = getPolicyListByGroupNum(getRiaBillingGroupModelSelectedObject().getGroupNum());
					if(policyList.size()>0)
						policyExistInGroup = "Y";
					else
						policyExistInGroup = "";
				}

				if (getBillingPageOperation() == null || getBillingPageOperation().trim().length() == 0)
					populateACRBillingGroupsIndex();
			}
			return;
		}
		super.init();

		PPlusUserContext context = (PPlusUserContext) getUserContext();
		Producer producer = context.getCurrentProducer();
		agentId = producer.getProducerId();

		// Display CompRule Look up page.
		if (FacesUtils.getSessionAttribute("CompRuleLookUpPageState") != null) {
			retrieveIndicatedBusinessRules();
			isRulesLookupPageVisible = true;
			FacesUtils.removeSessionAttribute("CompRuleLookUpPageState");
			return;
		}

		setChangeType("Profile Change");

		if (operation == null)
			setOperation("INQUIRY");

		if (getOperation().equalsIgnoreCase("INQUIRY")) {
			FacesUtils.removeSessionAttribute(ATTACH_FLEX_COMP_SCHEMA_DATA);
			fetchAgreements();

			// Begin *** highlights the row selected from the Agreement quick tab
			Map quickTabValues = (HashMap) FacesUtils.getSessionAttribute("quickTabValues");
			if (quickTabValues != null && quickTabValues.get("Agreement_QuickTab_Selected_Row") != null) {
				String rowIndex = parseSelectedTableRowIds(
						(String) quickTabValues.get("Agreement_QuickTab_Selected_Row"));
				if (quickTabValues.containsKey("showActiveAgreements")
						&& (Boolean) quickTabValues.get("showActiveAgreements")) {
					List<AcrHindexModel> activeAgreements = new ArrayList<AcrHindexModel>();
					for (Iterator<AcrHindexModel> iterator = getAcrHindexModel().iterator(); iterator.hasNext();) {
						AcrHindexModel obj = iterator.next();
						try {
							if (obj.getTerminationDte() == null || obj.getTerminationDte()
									.compareTo(DateHelper.parseDate9s("99999999", "yyyyMMdd")) == 0) {
								activeAgreements.add(obj);
							}
						} catch (ParseException e) {
							e.printStackTrace();
						}
					}
					fetchAgentCommission((AcrHindexModel) (activeAgreements.get(Integer.parseInt(rowIndex))));
				} else {
					fetchAgentCommission((AcrHindexModel) (getAcrHindexModel().get(Integer.parseInt(rowIndex))));
					this.setDisplayAgreement("ALL");
				}
				// fetchNotepad(notepadMain.getNotepadMainNotepadArea().get(new
				// Integer(rowIndex.substring(0,1)).intValue()));
				setAcrHindexModelSelectedRows("AcrHindexModel_" + rowIndex);
				setOperation("UPDATE");
				quickTabValues.remove("Agreement_QuickTab_Selected_Row");
				setDetailFields();
			}
		}
	}

	/*
	 * public List<SchemaColumnData> getColumns() { return columns; }
	 */

	public String fetchAgreements() throws BusinessObjectException {
		// delegate to business service for fetch processing
		try {
			AcrHindexModel acrHindexMod = (AcrHindexModel) getBean("acrHindexModel");
			acrHindexMod.init(getUserContext());
			acrHindexMod.setAgentId(agentId);
			acrHindexMod.setCompanyCode(getUserContext().getCompanyCode());
			acrHindexMod.setRecordType("CX");

			try {
				acrHindexModel = getAgreementInquiryMaintenanceService().inquireACRHINDEX(acrHindexMod,
						getUserContext());
			} catch (DataAccessException e) {
				if (e.getCause() instanceof SQLException) {
					String sqlState = ((SQLException) e.getCause()).getSQLState();
					FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
				} else {
					e.printStackTrace();
					FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
				}
			}

		} catch (BusinessException e) {
			e.printStackTrace();
			String errorCode = ((BusinessMessage) (e.getMessages().get(0))).getCode();
			if (errorCode == null || !errorCode.equalsIgnoreCase("C050"))
				FacesUtils.addErrorMessages(e);
			return "failure";
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage("Error ocurred while processing: " + e.getMessage());
			return "failure";
		} finally {
			if (agentCommission == null) {
				agentCommission = (AgentCommission) getBean("agentCommission");
				agentCommission.init(getUserContext());
			}
			try {
				ServiceParam param = buildServiceParam();
				InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
				inquiryRequest.init(getUserContext());
				inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
				inquiryRequest.setAgentId(agentId);
				contractInq = (ContractInq) getAgreementInquiryMaintenanceService().inquireContracts(param,
						inquiryRequest);
			} catch (ServiceManagerException e) {
				e.printStackTrace();
			} catch (BusinessException e) {
				e.printStackTrace();
				FacesUtils.addErrorMessages(e);
			} finally {
				if (contractInq == null) {
					contractInq = (ContractInq) getBean("contractInq");
					contractInq.init(getUserContext());
					setOperation("NoContracts");
					FacesUtils.addErrorMessage(errorUtil.getMessage("no_cotracts_agreemnt"));
				}
			}
		}

		return "success";
	}

	/**
	 * Respond to a click on the <em>Submit</em> button.
	 * 
	 * Invoke the business service to perform the add or update transaction.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processSubmit() throws BusinessObjectException {

		if (validate().equalsIgnoreCase("success")) {
			agentCommission.setLastChangeDate(new Date(System.currentTimeMillis()));
			agentCommission.setLastChangeOperator(getUserContext().getUserId());
			agentCommission.getAgentCommissionAgentCommissionData()
					.setLastChangeDate(new Date(System.currentTimeMillis()));
			agentCommission.getAgentCommissionAgentCommissionData().setLastChangeOperator(getUserContext().getUserId());
			agentCommission.getAgentCommissionAgentCommissionData().setTemplateInd("N");
			agentCommission.getAgentCommissionAgentCommissionData().setAgentId(agentId);
			agentCommission.getAgentCommissionAgentCommissionData().setCompanyCode(getUserContext().getCompanyCode());
			// Begin - Rel 8.2 SPR# 24 07/16/2008 - Vaibhav Bhardwaj
			agentCommission.setSuperiorAgentId(DAOUtils.getJustifiedString(agentCommission.getSuperiorAgentId(), 10));
			// End - Rel 8.2 SPR# 24 07/16/2008 - Vaibhav Bhardwaj

			if (FacesUtils.getSessionAttribute(ATTACH_FLEX_COMP_SCHEMA_DATA) != null)
				try {
					saveFlexCompData((List) FacesUtils.getSessionAttribute(ATTACH_FLEX_COMP_SCHEMA_DATA));
				} catch (BusinessException e) {
					e.printStackTrace();
					FacesUtils.addErrorMessages(e);
				}

			boolean validRIAContract = isValidRIAContract();

			if (getAcrHindexModelSelectedObject() != null) { // update
				processDetail();
				updateAdvisorBillingPermissionDataBeforeSubmit();
				if (validRIAContract) {
					if (getAgentCommission().getSuperiorAgentId() != null
							&& getAgentCommission().getSuperiorAgentId().equals("**********")) {
						if (!agentCommission.getAgentCommissionAgentCommissionData().getBillingPermission()
								.equalsIgnoreCase("Y")) {
							agentCommission.getAgentCommissionAgentCommissionData().setBillingPermission("Y");
						}
					}
				}
				if (update())
					FacesUtils.resetManagedBean("AgreementInquiryMaintenanceBackingBean");
			} else { // add

				agentCommission.setAgentId(agentId);
				agentCommission.setCompanyCode(getUserContext().getCompanyCode());
				processDetail();

				if (validRIAContract) {
					if (getAgentCommission().getSuperiorAgentId() != null
							&& getAgentCommission().getSuperiorAgentId().equals("**********")) {
						agentCommission.getAgentCommissionAgentCommissionData().setBillingPermission("Y");
					} else {
						agentCommission.getAgentCommissionAgentCommissionData().setBillingPermission("N");
					}
					agentCommission.setAdvUpdBillingCount(0l);
				}

				if (add())
					FacesUtils.resetManagedBean("AgreementInquiryMaintenanceBackingBean");
			}

		}
		return "AGREEMENTS";
	}

	private void updateAdvisorBillingPermissionDataBeforeSubmit() throws BusinessObjectException {
		agentCommission.getAgentCommissionAdvUpdBillingData().clear();
		if (advisorBillingAbilityTableModel != null && advisorBillingAbilityTableModel.size() > 0) {
			for (int i = 0; i < advisorBillingAbilityTableModel.size(); i++) {
				AdvisorBillingAbility billingAbility = (AdvisorBillingAbility) advisorBillingAbilityTableModel.get(i);
				AgentCommissionAdvUpdBillingData billingData = agentCommission.createAgentCommissionAdvUpdBillingData();

				if (!billingAbility.isDisabledBillingAbility()) {
					billingData.setAdvAgentId(DAOUtils.getJustifiedString(billingAbility.getAgentId(), 10));
					billingData.setAdvAgentProfile(billingAbility.getAgentProfile());
					billingData.setAdvHierLevel(Long.valueOf(billingAbility.getHierarchyLevel()).longValue());
					billingData.setAdvEffectiveDte(billingAbility.getEffectiveDte());
					billingData.setAdvSuperiorAgentId(
							DAOUtils.getJustifiedString(billingAbility.getSuperiorAgentId(), 10));
					billingData.setAdvSuperiorAgentProfile(billingAbility.getSuperiorAgtPro());
					billingData.setAdvUpdateBilling(billingAbility.getBillingPermission());
					agentCommission.getAgentCommissionAdvUpdBillingData().add(billingData);
				}
			}
		}
		agentCommission.setAdvUpdBillingCount(
				Long.valueOf(agentCommission.getAgentCommissionAdvUpdBillingData().size()).longValue());
	}

	/**
	 * Validates form input data
	 * 
	 * @return String indicating if the validation is a success or not
	 */
	private String validate() throws BusinessObjectException {

		// Validation for Agent Profile field
		if (getAgentCommission().getAgentProfile() == null
				|| getAgentCommission().getAgentProfile().trim().length() == 0) {
			FacesUtils.addErrorMessage("agentCommissionAgentProfile", errorUtil.getMessage("no_prof"));

		}
		// Validation to Prepend 0's for Agent Profile Length less than 3
		else if (getAgentCommission().getAgentProfile().trim().length() > 0
				&& getAgentCommission().getAgentProfile().trim().length() < 3) {
			if (getAgentCommission().getAgentProfile().trim().length() == 1)
				getAgentCommission().setAgentProfile("00" + getAgentCommission().getAgentProfile().trim());
			else
				getAgentCommission().setAgentProfile("0" + getAgentCommission().getAgentProfile().trim());
		}

		if (getAgentCommission().getAgentCommissionAgentCommissionData().getEffectiveDate() == null) {
			FacesUtils.addErrorMessage("agentCommissionAgentCommissionAgentCommissionDataEffectiveDate",
					errorUtil.getMessage("invalid_eff_dte"));

		}

		// Validation for Agent Hierarchy Level
		// *** Begin *** abansal21 *** 2/15/2010 *** changed the upper limit to 98
		if ((getAgentCommission().getAgentCommissionAgentCommissionData().getHierarchyLevel() < 1)
				|| (getAgentCommission().getAgentCommissionAgentCommissionData().getHierarchyLevel() > 98)) {
			FacesUtils.addErrorMessage("agentCommissionAgentCommissionAgentCommissionDataHierarchyLevel",
					errorUtil.getMessage("invalid_lvl"));

		}
		// *** End *** abansal21 *** 2/15/2010 *** changed the upper limit to 98

		// Validation for Agent superior ID
		if (getAgentCommission().getSuperiorAgentId() == null
				|| getAgentCommission().getSuperiorAgentId().trim().length() == 0) {
			FacesUtils.addErrorMessage("agentCommissionSuperiorAgentId", errorUtil.getMessage("no_sup_prod_id"));

		}

		// Validation for Agent superior ID
		if (getAgentCommission().getSuperiorAgentProfile() == null
				|| getAgentCommission().getSuperiorAgentProfile().trim().length() == 0) {
			FacesUtils.addErrorMessage("agentCommissionSuperiorAgentProfile", errorUtil.getMessage("no_prof"));

		}

		// Validation to Prepend 0's for Superior Agent Profile Length less than 3
		if (getAgentCommission().getSuperiorAgentProfile().trim().length() > 0
				&& getAgentCommission().getSuperiorAgentProfile().trim().length() < 3) {
			if (getAgentCommission().getSuperiorAgentProfile().trim().length() == 1)
				getAgentCommission().setSuperiorAgentProfile("00" + getAgentCommission().getSuperiorAgentProfile());
			else
				getAgentCommission().setSuperiorAgentProfile("0" + getAgentCommission().getSuperiorAgentProfile());
		}

		// Validation for Net commission eligibility Date field
		if (getNetCommissionInd()) {
			if (getAgentCommission().getAgentCommissionAgentCommissionData().getNetCommEligibilityDate() == null) {
				FacesUtils.addErrorMessage("agentCommissionAgentCommissionAgentCommissionDataNetCommEligibilityDate",
						errorUtil.getMessage("C479"));

			}
		}

		if (getNetCommissionInd()) {
			if (getAgentCommission().getAgentCommissionAgentCommissionData().getNetCommEligibilityDate() != null
					&& getAgentCommission().getAgentCommissionAgentCommissionData().getEffectiveDate() != null) {
				if (getAgentCommission().getAgentCommissionAgentCommissionData().getNetCommEligibilityDate()
						.before(getAgentCommission().getAgentCommissionAgentCommissionData().getEffectiveDate())) {
					FacesUtils.addErrorMessage(
							"agentCommissionAgentCommissionAgentCommissionDataNetCommEligibilityDate",
							errorUtil.getMessage("net_comm_dte_lt_eff_dte"));

				}
			}
		}

		// Validation for termination Date
		// begin ** SPR 79 ** VA ** 7/23/2008 ** Rel 8.02
		// if(getAgentCommission().getAgentCommissionAgentCommissionData().getTerminationDate()!=null){
		// begin ** SPR 113 ** VA ** 7/29/2008 ** Rel 8.02
		// if(getAgentCommission().getAgentCommissionAgentCommissionData().getTerminationDate()!=null
		// && !getOperation().equalsIgnoreCase("ADD")){
		if (getAgentCommission().getAgentCommissionAgentCommissionData().getTerminationDate() != null
				&& !getOperation().equalsIgnoreCase("ADD") && getReplacementInd()
				&& getAgentCommission().getAgentCommissionAgentCommissionData().getEffectiveDate() != null) {
			// end ** SPR 113 ** VA ** 7/29/2008 ** Rel 8.02
			// end ** SPR 79 ** VA ** 7/23/2008 ** Rel 8.02
			if (getAgentCommission().getAgentCommissionAgentCommissionData().getTerminationDate()
					.compareTo(getAgentCommission().getAgentCommissionAgentCommissionData().getEffectiveDate()) <= 0) {
				FacesUtils.addErrorMessage("agentCommissionAgentCommissionAgentCommissionDataTerminationDate",
						errorUtil.getMessage("term_dte_lt_eff_dte"));

			}

			// Validation for termination reason
			if (getAgentCommission().getAgentCommissionAgentCommissionData().getTerminationReason() != null) {
				validUpdateRecord();

			}
			if (getAgentCommission().getAgentCommissionAgentCommissionData().getTerminationReason().trim()
					.length() == 0) {
				FacesUtils.addErrorMessage("agentCommissionAgentCommissionAgentCommissionDataTerminationReason",
						errorUtil.getMessage("no_term_reason"));

			}

			if (getAgentCommission().getAgentCommissionAgentCommissionData().getTerminationReason()
					.equalsIgnoreCase("M1")
					|| getAgentCommission().getAgentCommissionAgentCommissionData().getTerminationReason()
							.equalsIgnoreCase("M1")
					|| getAgentCommission().getAgentCommissionAgentCommissionData().getTerminationReason()
							.equalsIgnoreCase("ST")) {
				FacesUtils.addErrorMessage("agentCommissionAgentCommissionAgentCommissionDataTerminationReason",
						errorUtil.getMessage("sys_gen_reason_entered"));

			}

			// Begin ** SPR 25 ** VA ** Rel 8.02 ** 7/22/2008
			if (getAgentCommission().getAgentCommissionAgentCommissionData().getReversionCode().equals("")) {
				FacesUtils.addErrorMessage("agentCommissionAgentCommissionAgentCommissionDataReversionCode",
						errorUtil.getMessage("no_rev_cde"));
				// return "failure";
			}
			// End ** SPR 25 ** VA ** Rel 8.02 ** 7/22/2008
		} else {

			if (!getAgentCommission().getAgentCommissionAgentCommissionData().getTerminationReason()
					.equalsIgnoreCase("")) {
				FacesUtils.addErrorMessage("agentCommissionAgentCommissionAgentCommissionDataTerminationReason",
						errorUtil.getMessage("no_term_dte"));

			}
		}

		// Checking Access Effective Date must be lesser than Access Termination Date
		if (getAgentCommission().getAgentCommissionAgentCommissionData().getDartEffectiveDate() == null) {
			if (getAgentCommission().getAgentCommissionAgentCommissionData().getDartTerminDate() != null) {
				FacesUtils.addErrorMessage("agentCommissionAgentCommissionAgentCommissionDataDartTerminDate",
						errorUtil.getMessage("acc_term_dte_entered"));

			}
		} else {
			if (getAgentCommission().getAgentCommissionAgentCommissionData().getDartTerminDate() != null
					&& getAgentCommission().getAgentCommissionAgentCommissionData().getDartEffectiveDate() != null) {
				if (getAgentCommission().getAgentCommissionAgentCommissionData().getDartTerminDate()
						.before(getAgentCommission().getAgentCommissionAgentCommissionData().getDartEffectiveDate())) {
					FacesUtils.addErrorMessage("agentCommissionAgentCommissionAgentCommissionDataDartTerminDate",
							errorUtil.getMessage("acc_tern_dte_lt_acc_eff_dte"));

				}
			}
		}

		if (getNoSuperiorAgent()) {
			if (getAgentCommission().getAgentCommissionAgentCommissionData().getReversionCode().equalsIgnoreCase("N")
					|| getAgentCommission().getAgentCommissionAgentCommissionData().getReversionCode()
							.equalsIgnoreCase("L")) {
				FacesUtils.addErrorMessage("noSuperiorAgent", errorUtil.getMessage("rev_sel_without_sup_prod"));

			}
		} else {
			ServiceParam param = buildServiceParam();
			InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());

			inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(agentCommission.getSuperiorAgentId(), 10));
			inquiryRequest.setAgentProfile(agentCommission.getSuperiorAgentProfile());
			inquiryRequest
					.setPplusDateKey(getAgentCommission().getAgentCommissionAgentCommissionData().getEffectiveDate());

			AgentCommissions activeAcr = null;
			try {
				activeAcr = (AgentCommissions) (getAgreementInquiryMaintenanceService().findActiveAcr(param,
						inquiryRequest));
			} catch (ServiceManagerException e) {
				e.printStackTrace();
			} catch (BusinessException e) {
				e.printStackTrace();
				FacesUtils.addErrorMessages(e);
			}
			if (activeAcr != null) {
				if (activeAcr.getAgentCommissionsAcrArea().get(0).getHierarchyLevel().intValue() <= getAgentCommission()
						.getAgentCommissionAgentCommissionData().getHierarchyLevel().intValue())
					FacesUtils.addErrorMessage("agentCommissionAgentCommissionAgentCommissionDataHierarchyLevel",
							errorUtil.getMessage("C416"));
			}
		}

		// Validation for Revert Level
		// Begin *** abansal21 *** increased the upperlimit from 20 to 98
		if (getAgentCommission().getAgentCommissionAgentCommissionData().getReversionCode().equalsIgnoreCase("L")) {
			if (getAgentCommission().getAgentCommissionAgentCommissionData().getRevertLevel() <= 0
					|| getAgentCommission().getAgentCommissionAgentCommissionData().getRevertLevel() > 98) {
				FacesUtils.addErrorMessage("agentCommissionAgentCommissionAgentCommissionDataRevertLevel",
						errorUtil.getMessage("invalid_level"));

			}
		}
		// End *** abansal21 *** increased the upperlimit from 20 to 98

		// Validation for Duplicate Agent Profile
		if (getOperation().equalsIgnoreCase("ADD") && (getAgentCommission().getAgentProfile() != null
				|| !getAgentCommission().getAgentProfile().trim().equalsIgnoreCase(""))) {
			if (!acrHindexModel.isEmpty()) {
				for (Iterator<AcrHindexModel> iterator = acrHindexModel.iterator(); iterator.hasNext();) {
					AcrHindexModel acrHindex = (AcrHindexModel) iterator.next();
					if (getAgentCommission().getAgentProfile().equalsIgnoreCase(acrHindex.getAgentProfile())) {
						FacesUtils.addErrorMessage("agentCommissionAgentProfile",
								errorUtil.getMessage("duplicate_prof"));

					}
				}
			}
		}

		getAgentCommission().setAgentProfile(getAgentCommission().getAgentProfile().toUpperCase());

		if (getAgentCommission().getAgentCommissionAgentCommissionData().getServiceDate() == null) {
			getAgentCommission().getAgentCommissionAgentCommissionData()
					.setServiceDate(getAgentCommission().getAgentCommissionAgentCommissionData().getEffectiveDate());
		}
		if (getOperation().equals("ADD")
				&& getAgentCommission().getAgentCommissionAgentCommissionData().getReversionCode() == null) {
			getAgentCommission().getAgentCommissionAgentCommissionData().setReversionCode(" ");
		}
		if (getAgentCommission().getAgentCommissionAgentCommissionData().getRevertAgentId() == null) {
			getAgentCommission().getAgentCommissionAgentCommissionData().setRevertAgentId(" ");
		}
		if (getAgentCommission().getAgentCommissionAgentCommissionData().getRevertAgentPro() == null) {
			getAgentCommission().getAgentCommissionAgentCommissionData().setRevertAgentPro(" ");
		}
		if (getAgentCommission().getAgentCommissionAgentCommissionData().getOtherBdCode() == null) {
			getAgentCommission().getAgentCommissionAgentCommissionData().setOtherBdCode(" ");
		}
		if (getAgentCommission().getAgentCommissionAgentCommissionData().getOsjInd() == null) {
			getAgentCommission().getAgentCommissionAgentCommissionData().setOsjInd(" ");
		}
		if (getAgentCommission().getAgentCommissionAgentCommissionData().getBdBranchNum() == null) {
			getAgentCommission().getAgentCommissionAgentCommissionData().setBdBranchNum(" ");
		}
		if (getAgentCommission().getAgentCommissionAgentCommissionData().getBrokerDealerNum() == null) {
			getAgentCommission().getAgentCommissionAgentCommissionData().setBrokerDealerNum(" ");
		}
		if (getAgentCommission().getAgentCommissionAgentCommissionData().getTemplateId() == null) {
			getAgentCommission().getAgentCommissionAgentCommissionData().setTemplateId(" ");
		}
		if (getAgentCommission().getAgentCommissionAgentCommissionData().getRevertLevel() == null) {
			getAgentCommission().getAgentCommissionAgentCommissionData().setRevertLevel(new Long(0));
		}
		if (getAgentCommission().getAgentCommissionAgentCommissionData().getNetCommEligibilityDate() == null) {
			getAgentCommission().getAgentCommissionAgentCommissionData().setNetCommEligibilityDate(
					getAgentCommission().getAgentCommissionAgentCommissionData().getEffectiveDate());
		}
		if (getAgentCommission().getAgentCommissionAgentCommissionData().getTerminationDate() == null) {
			try {
				getAgentCommission().getAgentCommissionAgentCommissionData()
						.setTerminationDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
			} catch (ParseException e) {

			}
		}

		if (getPayAtAcrLevel() == true && agentCommission.getPaymentMethod().trim().equals("")) {
			FacesUtils.addErrorMessage("agentCommissionPayment", errorUtil.getMessage("no_pay_method"));
		}

		if (getPayAtAcrLevel() == true && agentCommission.getPaymentMethod().trim().equalsIgnoreCase("D")) {
			AprpfModel model = (AprpfModel) getBean("aprpfModel");
			model.setCompanyCode(getUserContext().getCompanyCode());
			model.setAgentId(DAOUtils.getJustifiedString(agentId, 10));
			List<AprpfModel> aprpf;
			try {
				aprpf = getAgreementInquiryMaintenanceService().inquirePaymentMethodFromAPRPF(model, getUserContext());

				if (aprpf.size() > 0) {
					for (int i = 0; i < aprpf.size(); i++) {
						if (aprpf.get(i).getPaymentMethod().equalsIgnoreCase("D")) {
							FacesUtils.addErrorMessage("agentCommissionPayment",
									errorUtil.getMessage("payment_method_dtcc"));
							break;
						}
					}
				}
			} catch (DataAccessException e) {
				if (e.getCause() instanceof SQLException) {
					String sqlState = ((SQLException) e.getCause()).getSQLState();
					FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
				} else {
					e.printStackTrace();
					FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
				}
			} catch (BusinessException e) {
				FacesUtils.addErrorMessages(e);
			}

			AgtecmModel agtecmModel = (AgtecmModel) getBean("agtecmModel");
			agtecmModel.setAgentId(DAOUtils.getJustifiedString(agentId, 10));
			agtecmModel.setCompanyCode(getUserContext().getCompanyCode());
			// agtecmModel.setClearingHouseName("NSCC");

			try {
				List<AgtecmModel> tpIdList = ((ProducerPayInformationService) getService(
						"producerPayInformationService")).checkAgtecm(getUserContext(), agtecmModel);
				if (tpIdList.size() == 0) {
					FacesUtils.addErrorMessage(errorUtil.getMessage("valid_trading_part"));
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
						FacesUtils.addErrorMessage(errorUtil.getMessage("valid_trading_part"));

				}
			} catch (DataAccessException e) {
				if (e.getCause() instanceof SQLException) {
					String sqlState = ((SQLException) e.getCause()).getSQLState();
					FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
				} else {
					e.printStackTrace();
					FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
				}
			} catch (BusinessException e) {
				FacesUtils.addErrorMessage(e.getMessage());
			}
		}
		if (FacesUtils.hasErrorMessages())
			return "failure";

		return "success";
	}

	public boolean validUpdateRecord() {
		if (getAgentCommission().getAgentCommissionAgentCommissionData().getTerminationReason().equalsIgnoreCase("M1")
				|| getAgentCommission().getAgentCommissionAgentCommissionData().getTerminationReason()
						.equalsIgnoreCase("M2")
				|| getAgentCommission().getAgentCommissionAgentCommissionData().getTerminationReason()
						.equalsIgnoreCase("ST")) {
			if (getOperation().equalsIgnoreCase("UPDATE")) {
				FacesUtils.addErrorMessage("agentCommissionAgentCommissionAgentCommissionDataTerminationReason",
						errorUtil.getMessage("chng_valid_for_last_record"));
				return false;
			} else {
				FacesUtils.addErrorMessage("agentCommissionAgentCommissionAgentCommissionDataTerminationReason",
						errorUtil.getMessage("del_valid_for_last_record"));
				return false;
			}
		}
		return true;
	}

	/**
	 * Respond to a click on the <em>Delete</em> button.
	 * 
	 * Invoke the business service to perform the delete transaction.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processDelete() {

		if (delete().equalsIgnoreCase("success"))
			FacesUtils.resetManagedBean("AgreementInquiryMaintenanceBackingBean");
		return "AGREEMENTS";
	}

	/**
	 * Build list of choices for contractTypeCode.
	 * 
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentCommissionAgentCommissionAgentCommissionDataContractTypeCodeOptions() {
		List<SelectItem> selectedList = SelectHelper.setUpSelectItem(getUserContext(), "ContractTypeCode");
		List<SelectItem> contractList = new ArrayList<SelectItem>();

		if (contractInq != null) {
			List<ContractInqPplusContract> contracts = contractInq.getContractInqPplusContract();
			for (int i = 0; i < contractInq.getContractInqPplusContract().size(); i++) {
				ContractInqPplusContract contract = contracts.get(i);
				String contractTypeCode = contract.getContractType();
				for (int j = 0; j < selectedList.size(); j++) {
					SelectItem item = selectedList.get(j);
					if (contractTypeCode.equalsIgnoreCase((String) item.getValue())) {
						contractList.add(item);
						break;
					}
				}
			}
			selectedList = new ArrayList<SelectItem>();
			SelectItem spaces = new SelectItem();
			spaces.setLabel(" ");
			spaces.setValue(" ");
			selectedList.add(spaces);
			selectedList.addAll(contractList);
		}
		return selectedList;
	}

	/**
	 * Value Change Event for the Row clicked by user.
	 */
	public void acrHindexModelSelectedRowChanged(ValueChangeEvent event)
			throws ServiceManagerException, BusinessException {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}

		setOperation("UPDATE");
		if (getAcrHindexModelSelectedObject() != null) {
			fetchAgentCommission(getAcrHindexModelSelectedObject());
		}
		if (event.getNewValue() != null && event.getNewValue().equals("")) {
			setAcrHindexModelSelectedRows(String.valueOf(event.getOldValue()));
		}
		setDetailFields();
		setReplacementInd(false);
		resetCompRulesSearchCriteria();
		advisorBillingAbility.clear();
		totalRecordCountAvailableForSelection = 0l;
		selectedRecordCount = 0l;
		setSelectAll(false);

		if (FacesUtils.getSessionAttribute(ATTACH_FLEX_COMP_SCHEMA_DATA) != null)
			FacesUtils.removeSessionAttribute(ATTACH_FLEX_COMP_SCHEMA_DATA);

		/*
		 * FacesContext .getCurrentInstance() .getApplication() .getNavigationHandler()
		 * .handleNavigation(FacesContext.getCurrentInstance(), null, null);
		 * 
		 * FacesContext.getCurrentInstance().renderResponse();
		 */
	}

	/**
	 * Invoked when Print Entire Hierarchy button is pressed.
	 */
	public void processPrintEntireHierarchy() {

		setPrintEntireHierarchyBtnMode("SHOW_POPUP");
		List<AcrHindexModel> selectedACR = new ArrayList<AcrHindexModel>();

		if (getAcrHindexModelSelectedObject() != null) {
			getAcrHindexModelSelectedObject().setCompanyCode(getUserContext().getCompanyCode());
			selectedACR.add(getAcrHindexModelSelectedObject());
		}

		// Put report input parameters in user context, for the report generator
		// to access.
		PPlusUserContext userContext = (PPlusUserContext) getUserContext();

		// Build report input parameters.
		HashMap<String, Object> parameterMap = new HashMap<String, Object>();
		parameterMap.put(REPORT_SELECTED_ACRS, selectedACR);
		parameterMap.put(REPORT_EFF_DATE, new Date()); // Set current date

		userContext.setUserData(parameterMap);

	}

	/**
	 * Reset input fields in the Business Rules Lookup Search Criteria modal dialog.
	 */
	private void resetCompRulesSearchCriteria() {
		rulesLookupEffDate = new Date();
		rulesLookupProductCode = null;
		rulesLookupPlanCode = null;
		rulesLookupIssueState = null;
		rulesLookupCommOption = null;
		rulesLookupRole = null;
	}

	private String fetchAgentCommission(AcrHindexModel acrHindexModelSelectedObject) {
		try {
			ServiceParam param = buildServiceParam();

			if (acrHindexModelSelectedObject.getSuperiorAgentId().equalsIgnoreCase("**********"))
				setSupAgtInd("noSupAgt");
			else
				setSupAgtInd("SupAgt");

			InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
			inquiryRequest.setAgentId(agentId);
			inquiryRequest.setAgentProfile(acrHindexModelSelectedObject.getAgentProfile());
			inquiryRequest.setPplusTermDate(acrHindexModelSelectedObject.getTerminationDte());

			agentCommission = (AgentCommission) getAgreementInquiryMaintenanceService().inquireAgentCommission(param,
					inquiryRequest);

			setOperation("UPDATE");
			if (acrHindexModelSelectedObject.getHierarchyLevel().intValue() == 1
					|| ((acrHindexModelSelectedObject.getEffectiveDte() != null
							&& acrHindexModelSelectedObject.getEffectiveDte().after(new Date()))
							|| (acrHindexModelSelectedObject.getTerminationDte() != null
									&& acrHindexModelSelectedObject.getTerminationDte().before(new Date())))) {

				setPrintEntireHierarchyBtnMode("DISABLE");
			} else {
				setPrintEntireHierarchyBtnMode("ENABLE");
			}

			if (acrHindexModelSelectedObject.getSuperiorAgentId() != null
					&& acrHindexModelSelectedObject.getSuperiorAgentId().startsWith("*")) {
				setDisplayHierarchyBtnMode("DISABLE");
			} else {
				setDisplayHierarchyBtnMode("ENABLE");
			}

			if (!agentCommission.getAgentCommissionAgentCommissionData().getAddressPointerInd().equalsIgnoreCase("Y")) {
				agentCommission.getAgentCommissionAgentCommissionData().setAddressPointerInd("N");
			}
			if (agentCommission.getAgentCommissionAgentCommissionData().getDartTerminDate()
					.compareTo(DateHelper.parseDate9s("99999999", "yyyyMMdd")) == 0)
				agentCommission.getAgentCommissionAgentCommissionData().setDartTerminDate(null);
			oldTermDate = agentCommission.getAgentCommissionAgentCommissionData().getTerminationDate();

			if (oldTermDate == null) {
				oldTermDate = DateHelper.parseDate9s("99999999", "yyyyMMdd");
			}
			if (agentCommission.getAgentCommissionAgentCommissionData().getTemplateId() != null
					&& !agentCommission.getAgentCommissionAgentCommissionData().getTemplateId().trim().equals("")) {
				AprModel request = (AprModel) getBean("aprModel");
				request.setCompanyCode(getUserContext().getCompanyCode());
				request.setAgentId(DAOUtils.getJustifiedString(
						agentCommission.getAgentCommissionAgentCommissionData().getTemplateId().trim(), 10));
				AprModel apr = getAgreementInquiryMaintenanceService().inquireTemplateNameFromAPR(request,
						getUserContext());
			}
		} catch (BusinessException e) {
			String errorCode = ((BusinessMessage) (e.getMessages().get(0))).getCode();
			if (errorCode == null || !errorCode.equalsIgnoreCase("C050"))
				FacesUtils.addErrorMessages(e);
			return "failure";
		} catch (Exception e) {
			FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			return "failure";
		}
		return "success";

	}

	public void filterAgreements(ValueChangeEvent event) throws BusinessObjectException {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}

		agentCommission = (AgentCommission) getBean("agentCommission");
		agentCommission.init(getUserContext());
		setAcrHindexModelSelectedRows("");

		FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null, "AGREEMENTS");
		FacesContext.getCurrentInstance().renderResponse();
	}

	/**
	 * Set the values of the Row clicked by user in the detail fields.
	 * 
	 * @throws BusinessObjectException
	 */
	public void setDetailFields() throws BusinessObjectException {
		if (agentCommission != null) {
			setHierarcyDate(agentCommission.getAgentCommissionAgentCommissionData().getEffectiveDate());
			if (agentCommission.getSuperiorAgentProfile().equalsIgnoreCase("***"))
				setNoSuperiorAgent(true);
			else
				setNoSuperiorAgent(false);
			if (agentCommission.getAgentCommissionAgentCommissionData().getReferralFeeInd().equalsIgnoreCase("Y"))
				setReferralFeeInd(true);
			else
				setReferralFeeInd(false);
			if (agentCommission.getAgentCommissionAgentCommissionData().getExpenseAllowanceInd().equalsIgnoreCase("Y"))
				setExpenseAllowanceInd(true);
			else
				setExpenseAllowanceInd(false);
			if (agentCommission.getAgentCommissionAgentCommissionData().getServiceFeeInd().equalsIgnoreCase("Y"))
				setServiceFeeInd(true);
			else
				setServiceFeeInd(false);
			if (agentCommission.getAgentCommissionAgentCommissionData().getNetCommissionInd().equalsIgnoreCase("Y"))
				setNetCommissionInd(true);
			else
				setNetCommissionInd(false);
			if (agentCommission.getAgentCommissionAgentCommissionData().getHouseAccount().equalsIgnoreCase("Y"))
				setHouseAccount(true);
			else
				setHouseAccount(false);
			if (agentCommission.getAgentCommissionAgentCommissionData().getFicaInd().equalsIgnoreCase("Y"))
				setFicaInd(true);
			else
				setFicaInd(false);
			if (agentCommission.getAgentCommissionAgentCommissionData().getSkipCalculationsInd().equalsIgnoreCase("Y"))
				setSkipCalculationsInd(true);
			else
				setSkipCalculationsInd(false);

			if (agentCommission.getPayAtAcrLevel().equalsIgnoreCase("Y"))
				setPayAtAcrLevel(true);
			else
				setPayAtAcrLevel(false);
		}
	}

	/**
	 * Process the detail fields.
	 * 
	 * @throws BusinessObjectException
	 */
	public void processDetail() throws BusinessObjectException {
		if (getReferralFeeInd())
			agentCommission.getAgentCommissionAgentCommissionData().setReferralFeeInd("Y");
		else
			agentCommission.getAgentCommissionAgentCommissionData().setReferralFeeInd("N");
		if (getSkipCalculationsInd())
			agentCommission.getAgentCommissionAgentCommissionData().setSkipCalculationsInd("Y");
		else
			agentCommission.getAgentCommissionAgentCommissionData().setSkipCalculationsInd("N");
		if (getExpenseAllowanceInd())
			agentCommission.getAgentCommissionAgentCommissionData().setExpenseAllowanceInd("Y");
		else
			agentCommission.getAgentCommissionAgentCommissionData().setExpenseAllowanceInd("N");
		if (getServiceFeeInd())
			agentCommission.getAgentCommissionAgentCommissionData().setServiceFeeInd("Y");
		else
			agentCommission.getAgentCommissionAgentCommissionData().setServiceFeeInd("N");
		if (getNetCommissionInd())
			agentCommission.getAgentCommissionAgentCommissionData().setNetCommissionInd("Y");
		else
			agentCommission.getAgentCommissionAgentCommissionData().setNetCommissionInd("N");
		if (getFicaInd()) {
			agentCommission.getAgentCommissionAgentCommissionData().setFicaInd("Y");
		} else {
			agentCommission.getAgentCommissionAgentCommissionData().setFicaInd("N");
		}
		if (getHouseAccount()) {
			agentCommission.getAgentCommissionAgentCommissionData().setHouseAccount("Y");
		} else {
			agentCommission.getAgentCommissionAgentCommissionData().setHouseAccount("N");
		}
		if (operation.equalsIgnoreCase("UPDATE")) {
			if (getReplacementInd()) {
				agentCommission.setReplaceInd("Y");
			} else
				agentCommission.setReplaceInd("N");
			if (agentCommission.getAgentCommissionAgentCommissionData().getTerminationDate() == null)
				try {
					agentCommission.setNewTerminationDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
				} catch (ParseException e) {
					e.printStackTrace();
				}
			else
				agentCommission.setNewTerminationDate(
						agentCommission.getAgentCommissionAgentCommissionData().getTerminationDate());
			if (oldTermDate != null)
				agentCommission.getAgentCommissionAgentCommissionData().setTerminationDate(oldTermDate);
		}
		if (!agentCommission.getAgentCommissionAgentCommissionData().getReversionCode().equalsIgnoreCase("L"))
			agentCommission.getAgentCommissionAgentCommissionData().setRevertLevel(new Long(0));

		if (getPayAtAcrLevel()) {
			agentCommission.setPayAtAcrLevel("Y");
		} else {
			agentCommission.setPayAtAcrLevel("N");
			agentCommission.setPaymentMethod("");
		}
	}

	public String processAdd() throws BusinessObjectException {
		setOperation("ADD");
		setAcrHindexModelSelectedRows("");
		agentCommission = (AgentCommission) getBean("agentCommission");
		agentCommission.init(getUserContext());
		setNoSuperiorAgent(false);
		setReferralFeeInd(false);
		setExpenseAllowanceInd(false);
		setFicaInd(false);
		setServiceFeeInd(false);
		setNetCommissionInd(false);
		setHouseAccount(false);
		setReplacementInd(false);
		setSkipCalculationsInd(false);
		setPayAtAcrLevel(false);
		advisorBillingAbility.clear();
		totalRecordCountAvailableForSelection = 0l;
		selectedRecordCount = 0l;
		setSelectAll(false);
		if (FacesUtils.getSessionAttribute(ATTACH_FLEX_COMP_SCHEMA_DATA) != null)
			FacesUtils.removeSessionAttribute(ATTACH_FLEX_COMP_SCHEMA_DATA);
		return "AGREEMENTS";
	}

	/**
	 * Build list of choices for distTableId.
	 * 
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentCommissionAgentCommissionAgentCommissionDataDistTableIdOptions() {
		DistModel dist = (DistModel) getBean("distModel");
		dist.setCompanyCode(getUserContext().getCompanyCode());
		dist.setAgentId(agentId);
		List<DistModel> distList = new ArrayList<DistModel>();
		try {
			distList = getAgreementInquiryMaintenanceService().selectDistIDFromDIST(getUserContext(), dist);
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				e.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
		}

		TreeMap<String, String> distTable = new TreeMap<String, String>();
		distTable.put(" ", " ");
		if (!distList.isEmpty()) {
			for (int i = 0; i < distList.size(); i++) {
				dist = distList.get(i);
				String distId = dist.getDistTableId();
				distTable.put(distId, distId);
			}
		}
		return SelectHelper.setUpSelectItem(distTable);
	}

	/**
	 * Invoke the business service to perform the add.
	 * 
	 * @return The JSF navigation ID to forward to. Returns 'failure' on error, and
	 *         'success' on success.
	 */
	public boolean add() {

		// delegate to business service for add processing
		try {
			ServiceParam param = buildServiceParam();
			getAgreementInquiryMaintenanceService().add(param, agentCommission);
			// transaction processed successfully
			Map quickTabValues = (HashMap) FacesUtils.getSessionAttribute("quickTabValues");
			if (quickTabValues != null && quickTabValues.containsKey("agreementDetail_SelectedRow_Pos"))
				quickTabValues.remove("agreementDetail_SelectedRow_Pos");
			setSuccessful(true);
			setFieldChangeInd(false);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
			return true;
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			saveMessages();
			return false;
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
			saveMessages();
			return false;
		}
	}

	/**
	 * Invoke the business service to perform the update.
	 * 
	 * @return The JSF navigation ID to forward to. Returns 'failure' on error, and
	 *         'success' on success.
	 */
	public boolean update() {

		// delegate to business service for update processing
		try {
			ServiceParam param = buildServiceParam();

			/*
			 * if(!getNoSuperiorAgent()){ if (advisorBillingAbility.size() > 0) { for (int i
			 * = 0; i < advisorBillingAbility.size(); i++) { AdvisorBillingAbility a =
			 * (AdvisorBillingAbility) advisorBillingAbility.get(i);
			 * AgentCommissionAdvUpdBillingData agentCommissionBillingUpdate =
			 * agentCommission .getAgentCommissionAdvUpdBillingData().get(0); if
			 * (a.isBillingAbility()) agentCommissionBillingUpdate.setAdvUpdateBilling("Y");
			 * else agentCommissionBillingUpdate.setAdvUpdateBilling("N");
			 * 
			 * agentCommissionBillingUpdate.setAdvHierLevel(a.getHierarchyLevel().longValue(
			 * )); agentCommissionBillingUpdate.setAdvEffectiveDte(a.getEffectiveDte());
			 * agentCommissionBillingUpdate.setAdvAgentId(a.getAgentId());
			 * agentCommissionBillingUpdate.setAdvAgentProfile(a.getAgentProfile());
			 * agentCommissionBillingUpdate.setAdvSuperiorAgentId(a.getSuperiorAgentId());
			 * agentCommissionBillingUpdate.setAdvSuperiorAgentProfile(a.getSuperiorAgtPro()
			 * ); } } } else if (getNoSuperiorAgent()) {
			 * agentCommission.setAdvisorBillingSwitch("Y"); }
			 */
			getAgreementInquiryMaintenanceService().update(param, agentCommission);
			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
			return true;
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			saveMessages();
			return false;
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
			saveMessages();
			return false;
		}
	}

	/**
	 * Invoke the business service to perform the delete.
	 * 
	 * @return The JSF navigation ID to forward to. Returns 'failure' on error, and
	 *         'success' on success.
	 */
	public String delete() {

		// delegate to business service for delete processing
		try {
			ServiceParam param = buildServiceParam();
			getAgreementInquiryMaintenanceService().delete(param, agentCommission);
			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			saveMessages();
			return "failure";
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
			saveMessages();
			return "failure";
		}

		return "success";
	}

	/**
	 * Returns the data model for the acrHindexModel table.
	 * 
	 * @return the data model for the acrHindexModel table.
	 */
	public List<AcrHindexModel> getAcrHindexModelTableModel() {
		List<AcrHindexModel> valuesBO = getAcrHindexModel();

		// Build a new list so sorting doesn't affect business object.
		acrHindexModelTableModel = new ArrayList<AcrHindexModel>();
		for (int i = 0; i < valuesBO.size(); i++) {
			AcrHindexModel acrHindModel = valuesBO.get(i);
			if (acrHindModel.getTerminationDte() == null)
				try {
					acrHindModel.setTerminationDte(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
				} catch (ParseException e1) {
					e1.printStackTrace();
				}
			if (getDisplayAgreement().equalsIgnoreCase("DAA")) { // Active
				try {
					if (acrHindModel.getTerminationDte() == null
							|| acrHindModel.getTerminationDte().equals(DateHelper.parseDate9s("99999999", "yyyyMMdd")))
						acrHindexModelTableModel.add(acrHindModel);
				} catch (ParseException e) {
					e.printStackTrace();
				}
			} else if (getDisplayAgreement().equalsIgnoreCase("DTA")) { // Terminated
				try {
					if (acrHindModel.getTerminationDte() != null
							&& !acrHindModel.getTerminationDte().equals(DateHelper.parseDate9s("99999999", "yyyyMMdd")))
						acrHindexModelTableModel.add(acrHindModel);
				} catch (ParseException e) {
					e.printStackTrace();
				}
			} else if (getDisplayAgreement().equalsIgnoreCase("ALL")) { // All
				acrHindexModelTableModel.add(acrHindModel);
			}
		}
		// Sort list
		acrHindexModelSorter.sort(acrHindexModelTableModel);
		return acrHindexModelTableModel;
	}

	/**
	 * Respond to a click on the <em>Display Hierarchy</em> button by navigating to
	 * the Hierarchy Management page, and passing current Producer Id and Profile
	 * selection.
	 * 
	 * @return A String literal used for JSF navigation.
	 */
	public String displayHierarchy() {
		if (getAcrHindexModelSelectedObject() == null) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_row_sel"));
			return "failure";
		}
		setHierarchyIndexDisplayMode("Y");
		try {
			fetchHierarchyInfo();
		} catch (ServiceManagerException e) {
			setHierarchyIndexDisplayMode("");
			FacesUtils.addErrorMessage(e.getMessage());
		} catch (BusinessException e) {
			setHierarchyIndexDisplayMode("");
			FacesUtils.addErrorMessages(e);
		}
		return "success";
	}

	/*
	 * public void getSuperiorID(HindexModel m){ superiorList.clear(); ServiceParam
	 * param = buildServiceParam(); HindexModel hindexModel = (HindexModel)
	 * getBean("hindexModel");
	 * hindexModel.setAgentId(DAOUtils.getJustifiedString(m.getAgentId(),10));
	 * hindexModel.setAgentProfile(m.getAgentProfile());
	 * hindexModel.setRecordType("CX");
	 * hindexModel.setCompanyCode(getUserContext().getCompanyCode()); try {
	 * superiorList=
	 * getAgreementInquiryMaintenanceService().selectListFromHindex(hindexModel,
	 * getUserContext()); superiorIdList.addAll(superiorList);
	 * if(superiorList.size() > 0){ for(int i=0;i<superiorList.size();i++){
	 * if(!superiorList.get(i).getSuperiorAgentId().equals("**********")){
	 * HindexModel j = superiorList.get(i); findAcr(j); }
	 * 
	 * } }
	 * 
	 * 
	 * 
	 * } catch (DataAccessException | BusinessException e) { // TODO Auto-generated
	 * catch block e.printStackTrace(); } }
	 */

	/*
	 * public void findAcr(HindexModel j){ AcrModel acrRecord = (AcrModel)
	 * getBean("acrModel");
	 * acrRecord.setAgentId(DAOUtils.getJustifiedString(j.getSuperiorAgentId(),
	 * 10)); acrRecord.setAgentProfile(j.getSuperiorAgtPro());
	 * acrRecord.setCompanyCode(getUserContext().getCompanyCode()); try {
	 * acrRecord.setTerminationDte(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
	 * } catch (ParseException e) { // TODO Auto-generated catch block
	 * e.printStackTrace(); } try { AcrModel desiredRec =
	 * getAgreementInquiryMaintenanceService().selectByPrimaryKeyFromACR(acrRecord,
	 * getUserContext()); HindexModel h = (HindexModel) getBean("hindexModel");
	 * if(desiredRec != null){ h.setAgentId(desiredRec.getAgentId());
	 * h.setAgentProfile(desiredRec.getAgentProfile()); getSuperiorID(h); } } catch
	 * (DataAccessException e) { // TODO Auto-generated catch block
	 * e.printStackTrace(); } catch (BusinessException e) { // TODO Auto-generated
	 * catch block e.printStackTrace(); } }
	 */

	/**
	 * Respond to a click on the <em>Display Hierarchy</em> button by navigating to
	 * the Hierarchy Management page, and passing current Producer Id and Profile
	 * selection.
	 * 
	 * @return A String literal used for JSF navigation.
	 */
	public String displayHierarchyManagement() {
		AcrHindexModel row = getAcrHindexModelSelectedObject();

		Map<String, String> parameters = new HashMap<String, String>();
		parameters.put(INITIAL_SOURCE_PROFILE, row.getAgentProfile());
		bindParametersMap(parameters);

		return "HIERARCHY_MANAGEMENT";
	}

	/**
	 * Reset the page to its initial state
	 */
	public String processCancel() {
		FacesUtils.resetManagedBean("AgreementInquiryMaintenanceBackingBean");
		return "AGREEMENTS";
	}

	/**
	 * Respond to click on the OK button in the modal dialog.
	 * 
	 * @return String String constant used for JSF navigation.
	 * @throws BusinessObjectException
	 */
	public String submitModalDialog() throws BusinessObjectException {
		if (isRulesLookupInputDialogVisible) {
			if (isBusinessRulesLookupDataValid()) {
				cachePageState();
				return "COMPENSATION_BUSINESS_RULE_LOOKUP_FROM_AGREEMENT";
			} else
				return null;
		}

		if (getHierarchyIndexDisplayMode().equalsIgnoreCase("Y")) {
			setHierarchyIndexDisplayMode("");
			// Add only those components which needs to be rerendered on submitting the ID
			// Change Modal Dialog.
			setComponentsToRerender(":mainform:hiddenPanelGroup");
			return "success";
		}

		if (getAdvisorBillingAbilityDialogVisible()) {
			setComponentsToRerender(":mainform");
			advisorBillingAbilityDialogVisible = false;
			return "success";
		}

		if (getRiaBillingGroupPolicyDialogVisible()) {
			setRiaBillingGroupPolicyDialogVisible(false);
			policyAssociated = true;
			policyExistInGroup = "";
			buildPolNumStatusMap();
			updateRiaBillingGroupPolicyList();
			polNumStatusMap.clear();

			return "success";
		}

		if (getIdChangeDisplay()) {

			if (idChange.getNewAgentProfile() == null || idChange.getNewAgentProfile().trim().equals(""))
				FacesUtils.addErrorMessage("idChangeNewAgentProfile", errorUtil.getMessage("missing_prof"));
			else if (idChange.getOldAgentProfile().trim().equalsIgnoreCase(idChange.getNewAgentProfile()))
				FacesUtils.addErrorMessage("idChangeNewAgentProfile", errorUtil.getMessage("same_old_new_prof"));

			if (FacesUtils.hasErrorMessages())
				return "failure";
			else {
				if (idChange.getNewAgentProfile().trim().length() != 3) {
					if (idChange.getNewAgentProfile().trim().length() == 1)
						idChange.setNewAgentProfile("00" + idChange.getNewAgentProfile());
					else if (idChange.getNewAgentProfile().trim().length() == 2)
						idChange.setNewAgentProfile("0" + idChange.getNewAgentProfile());
				}
				idChange.setActionInd("A");
				idChange.setEffectiveDate(new Date(System.currentTimeMillis()));
				ServiceParam param = buildServiceParam();
				try {
					getAgreementInquiryMaintenanceService().addIdChange(param, idChange);
					FacesUtils.addInfoMessage(baseErrorUtil.getMessage("add_pending"));
					setIdChangeDisplay(false);
					// Add only those components which needs to be rerendered on submitting the ID
					// Change Modal Dialog.
					setComponentsToRerender(":mainform:hiddenPanelGroup");
				} catch (ServiceManagerException e) {
					FacesUtils.addInfoMessage("Error occured: " + e);
					e.printStackTrace();
				} catch (BusinessException e) {
					FacesUtils.addErrorMessages(e);
					e.printStackTrace();
				}
			}
			return "success";
		} else if (getFlexCompSchemaDisplayMode()) {
			FacesUtils.setSessionAttribute(ATTACH_FLEX_COMP_SCHEMA_DATA, productGroupingSchemaData);
			setFlexCompSchemaDisplayMode(false);
			setFlexCompSchemaDataRowCount("");
			return "success";
		} else if (validateOverrides()) {
			if (getRateOverrideDisplayMode().equalsIgnoreCase("A")) {
				setAgentCommissionPlanTableOverrideDataSelectedRows("");
				List<AgentCommissionPlanTableOverrideData> rateOverRideList = getAgentCommission()
						.getAgentCommissionPlanTableOverrideData();
				try {
					agentCommissionPlanTableOverrideDataLocal = (AgentCommissionPlanTableOverrideData) getBean(
							"agentCommissionPlanTableOverrideData");
					agentCommissionPlanTableOverrideDataLocal.init(getUserContext());
					agentCommissionPlanTableOverrideDataLocal.setCoveragePlanCode(getCoveragePlanCode());
					agentCommissionPlanTableOverrideDataLocal.setProductCode(getProductCode());
					if (getCommissionRateOverride() != null) {
						agentCommissionPlanTableOverrideDataLocal.setOverrideIndicator("R");
					}
					if (getTableEntryOverride() != null && !getTableEntryOverride().trim().equals("")) {
						agentCommissionPlanTableOverrideDataLocal.setOverrideIndicator("T");
					}
					agentCommissionPlanTableOverrideDataLocal.setCommissionRateOverride(getCommissionRateOverride());
					agentCommissionPlanTableOverrideDataLocal.setTableEntryOverride(getTableEntryOverride());
					rateOverRideList.add(agentCommissionPlanTableOverrideDataLocal);
				} catch (ArrayIndexOutOfBoundsException e) {
					setRateOverrideDisplayMode("");
					baseErrorUtil.addBundleMessage("table_overflow");
					return "failure";
				} catch (BusinessException e) {
					setRateOverrideDisplayMode("");
					baseErrorUtil.addBundleMessage("table_overflow");
					return "failure";
				}
			}

			if (getRateOverrideDisplayMode().equals("U")) {
				try {
					agentCommissionPlanTableOverrideDataLocal = getAgentCommissionPlanTableOverrideDataSelectedObject();
					agentCommissionPlanTableOverrideDataLocal.setCoveragePlanCode(getCoveragePlanCode());
					agentCommissionPlanTableOverrideDataLocal.setProductCode(getProductCode());
					agentCommissionPlanTableOverrideDataLocal.setCommissionRateOverride(getCommissionRateOverride());
					agentCommissionPlanTableOverrideDataLocal.setTableEntryOverride(getTableEntryOverride());
					if (getCommissionRateOverride() != null) {
						agentCommissionPlanTableOverrideDataLocal.setOverrideIndicator("R");
					}
					if (getTableEntryOverride() != null && !getTableEntryOverride().trim().equals("")) {
						agentCommissionPlanTableOverrideDataLocal.setOverrideIndicator("T");
					}
				} catch (BusinessException e) {
					setRateOverrideDisplayMode("");
					baseErrorUtil.addBundleMessage("table_overflow");
					return "failure";
				}
			}
			setRateOverrideDisplayMode("");
			setFieldChangeInd(true);
			// Add only those components which needs to be rerendered on
			// submitting the Rate Override Modal Dialog.
			setComponentsToRerender(
					":mainform:AgentCommissionPlanTableOverrideData,:mainform:hiddenPanelGroup,:mainform:fieldChangeInd");
			return "success";
		} else {
			return "failure";
		}
	}

	/**
	 * Respond to user clicking on the Cancel button in a modal dialog.
	 * 
	 * @return String String constant used for JSF navigation.
	 * @throws BusinessObjectException
	 */
	public String cancelModalDialog() {
		if (isRulesLookupInputDialogVisible) {
			isRulesLookupInputDialogVisible = false;
			return null;
		}
		if (getFlexCompSchemaDisplayMode()) {
			setFlexOperation("");
			setFlexCompSchemaDataRowCount("");
			setFlexCompSchemaDisplayMode(false);
		}

		if (getAdvisorBillingAbilityDialogVisible()) {
			advisorBillingAbilityDialogVisible = false;
		}

		setAdvisorBillingAbilityDialogVisible(false);

		if (getRiaBillingGroupPolicyDialogVisible()) {
			setRiaBillingGroupPolicyDialogVisible(false);
			polNumStatusMap.clear();
		}

		setIdChangeDisplay(false);
		setHierarchyIndexDisplayMode("");
		setHierarcyDate(null);
		setRateOverrideDisplayMode("");
		return "success";

	}

	/**
	 * Cache the Page's State to be restored on navigating to CompRule Look Up Page.
	 */
	private void cachePageState() {
		Map<String, Object> cachePageState = new HashMap<String, Object>();
		cachePageState.put("rulesLookupEffDate", rulesLookupEffDate);
		cachePageState.put("rulesLookupProductCode", rulesLookupProductCode);
		cachePageState.put("rulesLookupPlanCode", rulesLookupPlanCode);
		cachePageState.put("rulesLookupIssueState", rulesLookupIssueState);
		cachePageState.put("rulesLookupCommOption", rulesLookupCommOption);
		cachePageState.put("rulesLookupRole", rulesLookupRole);
		cachePageState.put("acrHindexModelList", acrHindexModel);
		cachePageState.put("acrHindexModel", getAcrHindexModelSelectedObject());
		cachePageState.put("selectedRowIndex", getAcrHindexModelSelectedRows());
		FacesUtils.setSessionAttribute("CompRuleLookUpPageState", cachePageState);
	}

	public String linkToIdChange() throws BusinessObjectException {
		idChange = (IdChange) getBean("idChange");
		idChange.init(getUserContext());
		idChange.setCompanyCode(getUserContext().getCompanyCode());
		idChange.setOldAgentId(agentCommission.getAgentId());
		idChange.setTrxCode("Ckcc");
		idChange.setAgentId(agentCommission.getAgentId());
		idChange.setNewAgentId(agentCommission.getAgentId());
		idChange.setOldAgentProfile(agentCommission.getAgentProfile());
		setIdChangeDisplay(true);
		return "success";
	}

	/**
	 * Return a flag indicating whether the ID Change group should be rendered.
	 * 
	 * @return boolean
	 */
	public boolean isIdChangeRendered() {
		if (getIdChangeDisplay())
			return true;
		else
			return false;
	}

	/**
	 * Create a new instance of copy object used to encapsulate Rate Override
	 * information.
	 * 
	 * @return String String constant used for JSF navigation.
	 */
	public String addRateOverride() {
		try {
			setRateOverrideDisplayMode("A");
			setAgentCommissionPlanTableOverrideDataSelectedRows("");
			clearDetailFields();
			getAgentCommission().createAgentCommissionPlanTableOverrideData();
		} catch (BusinessException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			return "failure";
		} catch (ArrayIndexOutOfBoundsException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("table_overflow"));
			return "failure";
		}
		return "success";
	}

	/**
	 * Create a new instance of copy object used to encapsulate Rate Override
	 * information.
	 * 
	 * @return String String constant used for JSF navigation.
	 * @throws BusinessObjectException
	 */
	public String updateRateOverride() throws BusinessObjectException {
		setRateOverrideDisplayMode("U");
		agentCommissionPlanTableOverrideDataLocal = getAgentCommissionPlanTableOverrideDataSelectedObject();
		mapDetailWithSelectedIndexRow();
		return "success";
	}

	/**
	 * Create a new instance of copy object used to encapsulate Rate Override
	 * information.
	 * 
	 * @return String String constant used for JSF navigation.
	 */
	public String deleteRateOverride() {

		try {
			setRateOverrideDisplayMode("");
			getAgentCommission().removeAgentCommissionPlanTableOverrideData(
					getAgentCommissionPlanTableOverrideDataSelectedObject());
		} catch (BusinessException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			return "failure";
		} catch (ArrayIndexOutOfBoundsException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("table_underflow"));
			return "failure";
		}

		setAgentCommissionPlanTableOverrideDataSelectedRows("");
		setFieldChangeInd(true);
		return "success";
	}

	void clearDetailFields() {
		setCoveragePlanCode("");
		setCommissionRateOverride(0.0);
		setProductCode("");
		setTableEntryOverride("");
	}

	void mapDetailWithSelectedIndexRow() {
		setCoveragePlanCode(agentCommissionPlanTableOverrideDataLocal.getCoveragePlanCode());
		setCommissionRateOverride(agentCommissionPlanTableOverrideDataLocal.getCommissionRateOverride());
		setProductCode(agentCommissionPlanTableOverrideDataLocal.getProductCode());
		setTableEntryOverride(agentCommissionPlanTableOverrideDataLocal.getTableEntryOverride());
	}

	/**
	 * Return a flag indicating whether the Co-Owner Detail group should be
	 * rendered.
	 * 
	 * @return boolean
	 */
	public boolean isRateOverRideDetailModalDialogRendered() {
		return getAgentCommission().getAgentCommissionPlanTableOverrideData() != null;
	}

	/**
	 * Validates form input data
	 * 
	 * @return String indicating if the validation is a success or not
	 */
	private boolean validateOverrides() {

		boolean isCorrectFlag = true;
		if (getProductCode() == null || getProductCode().trim().equals("")) {
			isCorrectFlag = false;
			FacesUtils.addErrorMessage("productCode", errorUtil.getMessage("no_product_cde"));
		}
		if (getCoveragePlanCode() == null || getCoveragePlanCode().trim().equals("")) {
			isCorrectFlag = false;
			FacesUtils.addErrorMessage("coveragePlanCode", errorUtil.getMessage("no_plan_cde"));
		}
		if ((getCommissionRateOverride() == null || getCommissionRateOverride().equals(0.0))
				&& (getTableEntryOverride() == null || getTableEntryOverride().trim().equals(""))) {
			isCorrectFlag = false;
			FacesUtils.addErrorMessage("commissionRateOverride", errorUtil.getMessage("no_comm_rte_or_tbl_entry"));
		} else if (getCommissionRateOverride() != null && !getCommissionRateOverride().equals(0.0)
				&& getTableEntryOverride() != null && !getTableEntryOverride().trim().equals("")) {
			isCorrectFlag = false;
			FacesUtils.addErrorMessage("commissionRateOverride", errorUtil.getMessage("both_comm_rte_and_tbl_entry"));
		}

		if (getCommissionRateOverride() != null
				&& (getCommissionRateOverride() < 0.00 || getCommissionRateOverride() > 200.00)) {
			isCorrectFlag = false;
			FacesUtils.addErrorMessage("commissionRateOverride", errorUtil.getMessage("invalid_comm_rte"));
		}

		if (getTableEntryOverride() != null && !getTableEntryOverride().trim().equals("")
				&& (getTableEntryOverride().length() < 3)) {
			isCorrectFlag = false;
			FacesUtils.addErrorMessage("tableEntryOverride()", errorUtil.getMessage("invalid_table_rte"));
		}

		for (Iterator<AgentCommissionPlanTableOverrideData> iterator = agentCommission
				.getAgentCommissionPlanTableOverrideData().iterator(); iterator.hasNext();) {
			AgentCommissionPlanTableOverrideData existingList = iterator.next();
			if (!(getRateOverrideDisplayMode().equalsIgnoreCase("U")
					&& existingList.equals(getAgentCommissionPlanTableOverrideDataSelectedObject()))) {
				if (existingList.getCoveragePlanCode().equalsIgnoreCase(getCoveragePlanCode())
						&& existingList.getProductCode().equalsIgnoreCase(getProductCode())) {
					isCorrectFlag = false;
					FacesUtils.addErrorMessage("coveragePlanCode",
							errorUtil.getMessage("plan_cde_product_cde_comb_exists"));
				}
			}
		}
		return isCorrectFlag;
	}

	/**
	 * @return A flag indicating whether <em>Comp Rules</em> button should be
	 *         rendered in disabled state.
	 */
	public boolean isCompensationRulesLookupDisabled() {
		if (operation == null || !operation.equalsIgnoreCase("UPDATE"))
			return true;

		return getAcrHindexModelSelectedObject() == null;
	}

	/**
	 * Respond to a click on the <em>Comp Rules</em> button.
	 * 
	 * @return A String literal used for JSF navigation.
	 */
	public String lookupCompensationBusinessRules() {
		isRulesLookupInputDialogVisible = true;
		return null;
	}

	/**
	 * @return A flag indicating whether the data entered in the Business Rules
	 *         Lookup input dialog is valid.
	 */
	private boolean isBusinessRulesLookupDataValid() {
		boolean isValid = true;

		if (!StringUtils.hasText(rulesLookupIssueState)) {
			isValid = false;
			String message = errorUtil.getMessage("enter_required_value");
			FacesUtils.addErrorMessage("rulesLookupIssueState", message);
		}

		return isValid;
	}

	/**
	 * An override of the generated method is necessary to support preservation of
	 * the panel bar panel selection.
	 */
	@Override
	@SuppressWarnings("unchecked")
	public List<Tob3oModel> getOb3RulesTableModel() {
		// setSelectedPanel(FacesUtils.getRequestParameter("selectedPanel"));
		return super.getOb3RulesTableModel();
	}

	/**
	 * Restore the agreement page state on navigating to the comp rule lookup page.
	 * 
	 * @param selectedRow
	 * @param selectedRowIndex
	 */
	private void restorePageState(AcrHindexModel selectedRow, String selectedRowIndex) {
		fetchAgentCommission(selectedRow);
		setAcrHindexModelSelectedRows(selectedRowIndex);
		try {
			setDetailFields();
		} catch (BusinessObjectException e) {
			e.printStackTrace();
		}
		setReplacementInd(false);
		resetCompRulesSearchCriteria();
	}

	/**
	 * Retrieve business rules matching the input criteria entered in the Rules
	 * Lookup Input modal dialog.
	 */
	private void retrieveIndicatedBusinessRules() {
		// By default show OB4, and do not display
		// the related advisory message.
		isAdvancePlanFound = true;

		Map<String, Object> pageState = (HashMap<String, Object>) FacesUtils
				.getSessionAttribute("CompRuleLookUpPageState");
		rulesLookupEffDate = (Date) pageState.get("rulesLookupEffDate");
		rulesLookupProductCode = (String) pageState.get("rulesLookupProductCode");
		rulesLookupPlanCode = (String) pageState.get("rulesLookupPlanCode");
		rulesLookupIssueState = (String) pageState.get("rulesLookupIssueState");
		rulesLookupCommOption = (String) pageState.get("rulesLookupCommOption");
		rulesLookupRole = (String) pageState.get("rulesLookupRole");
		acrHindexModel = (List) pageState.get("acrHindexModelList");
		AcrHindexModel selectedRow = (AcrHindexModel) pageState.get("acrHindexModel");

		AcrHindexModel pointInTimeAgreement = getPointInTimeAgreement(selectedRow);
		if (pointInTimeAgreement == null)
			clearBusinessRulesContentsDisplay();
		else
			buildBusinessRulesContentsDisplay(pointInTimeAgreement);

		buildRulesMessages(pointInTimeAgreement);
		restorePageState(selectedRow, (String) pageState.get("selectedRowIndex"));
	}

	/**
	 * Empty contents of all tables used to render Business Rules Lookup page.
	 */
	private void clearBusinessRulesContentsDisplay() {
		ob2Rules = new ArrayList<Tob2oModel>();
		ob3Rules = new ArrayList<Tob3oModel>();
		ob4Rules = new ArrayList<Tob4oModel>();
		ob5Rules = new ArrayList<Tob5oModel>();
		obaRules = new ArrayList<TobaoModel>();
		obcRules = new ArrayList<TobcoModel>();
		obeRules = new ArrayList<TobeoModel>();
		obvRules = new ArrayList<TobvrModel>();
		obxRules = new ArrayList<TobxoModel>();
		oc2Rules = new ArrayList<Toc2oModel>();
		rateOverrides = new ArrayList<Acrs1Model>();
	}

	/**
	 * Build contents of all tables used to render Business Rules Lookup page.
	 */
	private void buildBusinessRulesContentsDisplay(AcrHindexModel pointInTimeAgreement) {
		ServiceParam param = buildServiceParam();

		ob2Rules = lookupOb2Rules(pointInTimeAgreement, param);
		ob4Rules = lookupOb4Rules(pointInTimeAgreement, param);
		ob5Rules = lookupOb5Rules(pointInTimeAgreement, param);
		obaRules = lookupObaRules(pointInTimeAgreement, param);
		obcRules = lookupObcRules(pointInTimeAgreement, param);
		obeRules = lookupObeRules(pointInTimeAgreement, param);
		obvRules = lookupObvRules(pointInTimeAgreement, param);
		obxRules = lookupObxRules(pointInTimeAgreement, param);
		oc2Rules = lookupOc2Rules(pointInTimeAgreement, param);
		rateOverrides = lookupRateOverrides(pointInTimeAgreement, param);

		Collection<String> ob3Subsets = buildOb3Subsets();
		ob3Rules = lookupOb3Rules(pointInTimeAgreement, param, ob3Subsets);
	}

	/**
	 * For Business Rule Lookup page purposes, the agreement selected in the index
	 * table is not necessarily valid source of key data. That's because the user
	 * has capability to display business rules for an arbitrary effective date,
	 * even one that corresponds to time before the agreement selected in the index
	 * has become active, or after it was terminated.
	 * 
	 * @return An agreement matching company code, producer, and profile in the
	 *         selected agreement, but whose termination date reflects the effective
	 *         date used for Business Rules Lookup.
	 */
	private AcrHindexModel getPointInTimeAgreement(AcrHindexModel selectedRow) {
		// Determine the selected agreement's profile.
		String selectedProfile = selectedRow.getAgentProfile();

		// Build a list of agreements with the matching
		// producer id and profile.
		List<AcrHindexModel> matchingAgreements = new ArrayList<AcrHindexModel>();

		for (int i = 0; i < acrHindexModel.size(); i++) {
			AcrHindexModel acrArea = (AcrHindexModel) acrHindexModel.get(i);
			if (acrArea.getAgentProfile().equals(selectedProfile)
					&& !acrArea.getEffectiveDte().after(rulesLookupEffDate))
				matchingAgreements.add(acrArea);
		}

		// Sort the list of matching agreements by descending termination date.
		PropertyComparator.sort(matchingAgreements, new MutableSortDefinition("terminationDte", true, true));

		// Return first agreement, whose termination date
		// is greater than the specified effective date.
		for (int i = 0, n = matchingAgreements.size(); i < n; i++) {
			AcrHindexModel matchingAgreement = matchingAgreements.get(i);
			if (matchingAgreement.getTerminationDte().after(rulesLookupEffDate))
				return matchingAgreement;
		}

		return null;
	}

	/**
	 * @return Value of <em>Commission Option</em> translated to value taking a
	 *         possible blank selection into consideration.
	 */
	private String getCommissionOptionSelection() {
		if (StringUtils.hasText(rulesLookupCommOption))
			return rulesLookupCommOption;
		else
			return "****";
	}

	/**
	 * @return Value of <em>Role</em> translated to value taking a possible blank
	 *         selection into consideration.
	 */
	private String getRoleSelection() {
		if (StringUtils.hasText(rulesLookupRole))
			return rulesLookupRole;
		else
			return "**";
	}

	/**
	 * @return A list of business rules in the table TOB2O, matching user input in
	 *         Rules Lookup Input modal dialog.
	 */
	private List<Tob2oModel> lookupOb2Rules(AcrHindexModel acr, ServiceParam param) {
		Tob2oModel input = (Tob2oModel) getBean("tob2oModel");
		List<Tob2oModel> results = null;

		input.setCompanyCode(acr.getCompanyCode());

		if (rulesLookupProductCode.length() > 0)
			input.setVariationCode1(rulesLookupProductCode.substring(0, 1));
		if (rulesLookupProductCode.length() > 1)
			input.setVariationCode2(rulesLookupProductCode.substring(1));

		input.setBaseCovPlanCd(rulesLookupPlanCode);
		input.setContractType(acr.getContractTypeCode());
		input.setLevelIndicator(new Integer(acr.getHierarchyLevel().intValue()));
		input.setCommOption(getCommissionOptionSelection());
		input.setAgentRoleCode(getRoleSelection());
		input.setIssueState(rulesLookupIssueState);
		input.setEffectiveDate(rulesLookupEffDate);
		input.setUserArea("");

		try {
			results = getAgreementInquiryMaintenanceService().lookupOb2Rules(param, input);
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}

		if (results == null)
			return new ArrayList<Tob2oModel>();
		else
			return results;
	}

	/**
	 * @return A list of business rules in the table TOB3O, matching user input in
	 *         Rules Lookup Input modal dialog.
	 */
	private List<Tob3oModel> lookupOb3Rules(AcrHindexModel acr, ServiceParam param, Collection<String> ob3Subsets) {
		Tob3oModel input = (Tob3oModel) getBean("tob3oModel");
		List<Tob3oModel> results = null;

		input.setCompanyCode(acr.getCompanyCode());
		input.setEffectiveDate(rulesLookupEffDate);
		input.getTableSubsetList().addAll(ob3Subsets);

		try {
			results = getAgreementInquiryMaintenanceService().lookupOb3Rules(param, input);
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}
		if (results == null)
			return new ArrayList<Tob3oModel>();
		else
			return results;
	}

	/**
	 * @return A list of business rules in the table TOB4O, matching user input in
	 *         Rules Lookup Input modal dialog.
	 */
	private List<Tob4oModel> lookupOb4Rules(AcrHindexModel acr, ServiceParam param) {
		Tob4oModel input = (Tob4oModel) getBean("tob4oModel");
		List<Tob4oModel> results = null;
		if (acr != null && StringUtils.hasText(acr.getAdvancePlanCode())) {
			input.setCompanyCode(acr.getCompanyCode());

			if (rulesLookupProductCode.length() > 0)
				input.setVariationCode1(rulesLookupProductCode.substring(0, 1));
			if (rulesLookupProductCode.length() > 1)
				input.setVariationCode2(rulesLookupProductCode.substring(1));

			input.setAdvPlanCode(acr.getAdvancePlanCode());
			input.setEffectiveDate(rulesLookupEffDate);
			input.setCovPlanCode(rulesLookupPlanCode);
			input.setLevelCode(new Integer(acr.getHierarchyLevel().intValue()));
			input.setAgentRoleCode(getRoleSelection());
			input.setUserArea("");

			try {
				results = getAgreementInquiryMaintenanceService().lookupOb4Rules(param, input);
			} catch (BusinessException e) {
				FacesUtils.addErrorMessages(e);
				e.printStackTrace();
			}
		}
		if (results == null)
			return new ArrayList<Tob4oModel>();
		else
			return results;
	}

	/**
	 * @return A list of business rules in the table TOB5O, matching user input in
	 *         Rules Lookup Input modal dialog.
	 */
	private List<Tob5oModel> lookupOb5Rules(AcrHindexModel acr, ServiceParam param) {
		Tob5oModel input = (Tob5oModel) getBean("tob5oModel");
		List<Tob5oModel> results = null;

		input.setCompanyCode(acr.getCompanyCode());

		if (rulesLookupProductCode.length() > 0)
			input.setVariationCode1(rulesLookupProductCode.substring(0, 1));
		if (rulesLookupProductCode.length() > 1)
			input.setVariationCode2(rulesLookupProductCode.substring(1));

		input.setBaseCovPlanCd(rulesLookupPlanCode);
		input.setContractType(acr.getContractTypeCode());
		input.setLevelIndicator(new Integer(acr.getHierarchyLevel().intValue()));
		input.setEffectiveDate(rulesLookupEffDate);
		input.setUserArea("");

		try {
			results = getAgreementInquiryMaintenanceService().lookupOb5Rules(param, input);
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}

		if (results == null)
			return new ArrayList<Tob5oModel>();
		else
			return results;
	}

	/**
	 * @return A list of business rules in the table TOBAO, matching user input in
	 *         Rules Lookup Input modal dialog.
	 */
	private List<TobaoModel> lookupObaRules(AcrHindexModel acr, ServiceParam param) {
		TobaoModel input = (TobaoModel) getBean("tobaoModel");
		List<TobaoModel> results = null;

		input.setCompanyCode(acr.getCompanyCode());

		if (rulesLookupProductCode.length() > 0)
			input.setVariationCode1(rulesLookupProductCode.substring(0, 1));
		if (rulesLookupProductCode.length() > 1)
			input.setVariationCode2(rulesLookupProductCode.substring(1));

		input.setBasePlanCode(rulesLookupPlanCode);
		input.setEffectiveDate(rulesLookupEffDate);
		input.setUserArea("");

		try {
			results = getAgreementInquiryMaintenanceService().lookupObaRules(param, input);
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}

		if (results == null)
			return new ArrayList<TobaoModel>();
		else
			return results;
	}

	/**
	 * @return A list of business rules in the table TOBCO, matching user input in
	 *         Rules Lookup Input modal dialog.
	 */
	private List<TobcoModel> lookupObcRules(AcrHindexModel acr, ServiceParam param) {
		TobcoModel input = (TobcoModel) getBean("tobcoModel");
		List<TobcoModel> results = null;

		input.setCompanyCode(acr.getCompanyCode());

		if (rulesLookupProductCode.length() > 0)
			input.setVariationCode1(rulesLookupProductCode.substring(0, 1));
		if (rulesLookupProductCode.length() > 1)
			input.setVariationCode2(rulesLookupProductCode.substring(1));

		input.setBaseCovPlanCd(rulesLookupPlanCode);
		input.setContractType(acr.getContractTypeCode());
		input.setLevelIndicator(new Integer(acr.getHierarchyLevel().intValue()));
		input.setCommOption(getCommissionOptionSelection());
		input.setAgentRoleCode(getRoleSelection());
		input.setIssueState(rulesLookupIssueState);
		input.setEffectiveDate(rulesLookupEffDate);
		input.setUserArea("");

		try {
			results = getAgreementInquiryMaintenanceService().lookupObcRules(param, input);
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}

		if (results == null)
			return new ArrayList<TobcoModel>();
		else
			return results;
	}

	/**
	 * @return A list of business rules in the table TOBEO, matching user input in
	 *         Rules Lookup Input modal dialog.
	 */
	private List<TobeoModel> lookupObeRules(AcrHindexModel acr, ServiceParam param) {
		TobeoModel input = (TobeoModel) getBean("tobeoModel");
		List<TobeoModel> results = null;

		input.setCompanyCode(acr.getCompanyCode());

		if (rulesLookupProductCode.length() > 0)
			input.setVariationCode1(rulesLookupProductCode.substring(0, 1));
		if (rulesLookupProductCode.length() > 1)
			input.setVariationCode2(rulesLookupProductCode.substring(1));

		input.setCovPlanCode(rulesLookupPlanCode);
		input.setEffectiveDate(rulesLookupEffDate);
		input.setCommOption(getCommissionOptionSelection());
		input.setUserArea("");

		try {
			results = getAgreementInquiryMaintenanceService().lookupObeRules(param, input);
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}

		if (results == null)
			return new ArrayList<TobeoModel>();
		else
			return results;
	}

	/**
	 * @return A list of business rules in the table TOBVR, matching user input in
	 *         Rules Lookup Input modal dialog.
	 */
	private List<TobvrModel> lookupObvRules(AcrHindexModel acr, ServiceParam param) {
		TobvrModel input = (TobvrModel) getBean("tobvrModel");
		List<TobvrModel> results = null;

		input.setCompanyCode(acr.getCompanyCode());

		if (rulesLookupProductCode.length() > 0)
			input.setVariationCode1(rulesLookupProductCode.substring(0, 1));
		if (rulesLookupProductCode.length() > 1)
			input.setVariationCode2(rulesLookupProductCode.substring(1));

		input.setPlanCode(rulesLookupPlanCode);
		input.setContractType(acr.getContractTypeCode());

		DecimalFormat formatter = new DecimalFormat("00");
		input.setLevel(formatter.format(acr.getHierarchyLevel().intValue()));

		input.setRole(getRoleSelection());
		input.setEffectiveDate(rulesLookupEffDate);
		input.setUserArea("");

		try {
			results = getAgreementInquiryMaintenanceService().lookupObvRules(param, input);
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}

		if (results == null)
			return new ArrayList<TobvrModel>();
		else
			return results;
	}

	/**
	 * @return A list of business rules in the table TOBXO, matching user input in
	 *         Rules Lookup Input modal dialog.
	 */
	private List<TobxoModel> lookupObxRules(AcrHindexModel acr, ServiceParam param) {
		TobxoModel input = (TobxoModel) getBean("tobxoModel");
		List<TobxoModel> results = null;
		if (acr != null && StringUtils.hasText(acr.getAdvancePlanCode())) {
			input.setCompanyCode(acr.getCompanyCode());

			if (rulesLookupProductCode.length() > 0)
				input.setVariationCode1(rulesLookupProductCode.substring(0, 1));
			if (rulesLookupProductCode.length() > 1)
				input.setVariationCode2(rulesLookupProductCode.substring(1));

			input.setAdvancePlanCode(acr.getAdvancePlanCode());
			input.setEffectiveDate(rulesLookupEffDate);
			input.setCovPlanCode(rulesLookupPlanCode);
			input.setUserArea("");

			try {
				results = getAgreementInquiryMaintenanceService().lookupObxRules(param, input);
			} catch (BusinessException e) {
				FacesUtils.addErrorMessages(e);
				e.printStackTrace();
			}
		}
		if (results == null)
			return new ArrayList<TobxoModel>();
		else
			return results;
	}

	private List<Toc2oModel> lookupOc2Rules(AcrHindexModel acr, ServiceParam param) {
		Toc2oModel input = (Toc2oModel) getBean("toc2oModel");
		List<Toc2oModel> results = null;

		input.setCompanyCode(acr.getCompanyCode());

		if (rulesLookupProductCode.length() > 0)
			input.setVariationCode1(rulesLookupProductCode.substring(0, 1));
		if (rulesLookupProductCode.length() > 1)
			input.setVariationCode2(rulesLookupProductCode.substring(1));

		input.setPlanCode(rulesLookupPlanCode);

		input.setOriginatingTrx("ABC");
		input.setEffectiveDate(rulesLookupEffDate);
		input.setUserArea("");

		try {
			results = getAgreementInquiryMaintenanceService().lookupOc2Rules(param, input);
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}

		if (results == null)
			return new ArrayList<Toc2oModel>();
		else
			return results;
	}

	/**
	 * Use the available contents of tables OB2, OBC, and ACRS1 to construct a
	 * collection of applicable table subsets, which will be used to access table
	 * OB3.
	 */
	@SuppressWarnings("unchecked")
	private Collection<String> buildOb3Subsets() {
		Set<String> ob3Subsets = new HashSet<String>();

		for (Tob2oModel ob2Rule : (List<Tob2oModel>) ob2Rules) {
			ob3Subsets.add(ob2Rule.getCommRateTbl1());
			ob3Subsets.add(ob2Rule.getCommRateTbl2());
			ob3Subsets.add(ob2Rule.getCommRateTbl3());
			ob3Subsets.add(ob2Rule.getExpAllowTbl());
		}

		for (TobcoModel obcRule : (List<TobcoModel>) obcRules) {
			ob3Subsets.add(obcRule.getCommRateTbl1());
			ob3Subsets.add(obcRule.getCommRateTbl2());
			ob3Subsets.add(obcRule.getCommRateTbl3());
		}

		for (Acrs1Model rateOverride : (List<Acrs1Model>) rateOverrides)
			ob3Subsets.add(rateOverride.getTblEntOride());

		ob3Subsets.remove("");
		return ob3Subsets;
	}

	/**
	 * @return A list of Table Overrides from ACRS1, matching the currently selected
	 *         agreement and effective Date.
	 */
	private List<Acrs1Model> lookupRateOverrides(AcrHindexModel acr, ServiceParam param) {
		Acrs1Model input = (Acrs1Model) getBean("acrs1Model");
		List<Acrs1Model> results = null;

		input.setCompanyCode(acr.getCompanyCode());
		input.setAgentId(acr.getAgentId());
		input.setAgentProfile(acr.getAgentProfile());

		Date termDate = acr.getTerminationDte();
		input.setTerminationDte(termDate);

		input.setCoveragePlanCode(rulesLookupPlanCode);
		input.setProductCode(rulesLookupProductCode);
		try {
			results = getAgreementInquiryMaintenanceService().lookupCommissionRateOverrides(param, input);
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}
		if (results == null)
			return new ArrayList<Acrs1Model>();
		else
			return results;
	}

	/**
	 * Build customized messages for the applicable rules table display.
	 */
	private void buildRulesMessages(AcrHindexModel acr) {
		ob2RulesMessage = null;

		@SuppressWarnings("unchecked")
		List<Tob2oModel> ob2BusinessRules = (List<Tob2oModel>) ob2Rules;
		for (Tob2oModel ob2Rule : ob2BusinessRules) {
			if (!ob2Rule.getCommCalcRule().equals("A")) {
				ob2RulesMessage = errorUtil.getMessage("residual_rates_found");
				break;
			}
		}

		ob3RulesMessage = null;
		if (rateOverrides != null) {
			@SuppressWarnings("unchecked")
			List<Acrs1Model> overrides = (List<Acrs1Model>) rateOverrides;
			for (Acrs1Model override : overrides) {
				String overrideProduct = override.getProductCode().trim();
				String overridePlan = override.getCoveragePlanCode().trim();

				if (rulesLookupProductCode.trim().equalsIgnoreCase(overrideProduct)
						&& rulesLookupPlanCode.trim().equalsIgnoreCase(overridePlan)) {
					ob3RulesMessage = errorUtil.getMessage("overrides_exist");
					break;
				}
			}
		}

		ob4RulesMessage = null;
		if (acr != null && !StringUtils.hasText(acr.getAdvancePlanCode())) {
			// isAdvancePlanFound = false;
			// ob4RulesMessage =
			// errorUtil.getMessage("no_business_rules_found");
			ob4Rules = new ArrayList<Tob4oModel>();
		}
	}

	/**
	 * @return A flag indicating whether Advance Plan information is found in the
	 *         currently selected agreement.
	 */
	public boolean isAdvancePlanFound() {
		return isAdvancePlanFound;
	}

	/**
	 * @return A flag indicating whether there is a message associated with table
	 *         TOB2O.
	 */
	public boolean isOb2RulesTableMessageFound() {
		return StringUtils.hasText(ob2RulesMessage);
	}

	/**
	 * @return A flag indicating whether there is a message associated with table
	 *         TOB3O.
	 */
	public boolean isOb3RulesTableMessageFound() {
		return StringUtils.hasText(ob3RulesMessage);
	}

	/**
	 * @return A flag indicating whether there is a message associated with table
	 *         TOB4O.
	 */
	public boolean isOb4RulesTableMessageFound() {
		ob4RulesTableMessageFound = StringUtils.hasText(ob4RulesMessage);
		return ob4RulesTableMessageFound;
	}

	/**
	 * Make sure that the <em>Submit</em> button is enabled only when applicable.
	 * Keep it disabled when <em>Compensation Rules Lookup</em> page is displayed.
	 * 
	 * @return A flag indicating whether the <em>Submit</em> button should be
	 *         enabled.
	 */
	@Override
	public boolean isSubmitRendered() {
		if (isRulesLookupPageVisible)
			return false;
		else
			return super.isSubmitRendered();
	}

	/**
	 * Make sure that the <em>Delete</em> button is enabled only when applicable.
	 * Keep it disabled when <em>Compensation Rules Lookup</em> page is displayed.
	 * 
	 * @return A flag indicating whether the <em>Delete</em> button should be
	 *         enabled.
	 */
	@Override
	public boolean isDeleteRendered() {
		if (isRulesLookupPageVisible)
			return false;
		else
			return super.isDeleteRendered();
	}

	/**
	 * Use the navigation mechanism to change display from Business Rules Lookup
	 * page back to the Agreements Inquiry.
	 * 
	 * @return A String literal used for JSF navigation.
	 */
	public String returnFromBusinessRuleLookup() {
		isRulesLookupPageVisible = false;
		return "AGREEMENTS";
	}

	public String validateUpline() {
		String errMsg;
		if (getAcrHindexModelSelectedObject() == null) {
			FacesUtils.addErrorMessage("no_row_sel");
			return "failure";
		} else {
			ServiceParam param = buildServiceParam();
			InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
			HierValidation hierValidation = (HierValidation) getBean("hierValidation");
			try {
				inquiryRequest.init(getUserContext());
				inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
				inquiryRequest
						.setAgentId(DAOUtils.getJustifiedString(getAcrHindexModelSelectedObject().getAgentId(), 10));
				inquiryRequest.setAgentProfile(getAcrHindexModelSelectedObject().getAgentProfile());
				inquiryRequest.setEffectiveDate(getAcrHindexModelSelectedObject().getEffectiveDte());
				hierValidation = (HierValidation) getAgreementInquiryMaintenanceService().uplineValidation(param,
						inquiryRequest);

				if (hierValidation.getHierValidationChErrorMsgArea().size() > 0) {
					for (int i = 0; i < hierValidation.getHierValidationChErrorMsgArea().size(); i++) {
						if (hierValidation.getHierValidationChErrorMsgArea().get(i).getChErrorMsgTxt()
								.contains("WJ06")) {
							String countyCode = hierValidation.getHierValidationChErrorMsgArea().get(i)
									.getChErrorMsgTxt().substring(
											hierValidation.getHierValidationChErrorMsgArea().get(i).getChErrorMsgTxt()
													.length() - 2,
											hierValidation.getHierValidationChErrorMsgArea().get(i).getChErrorMsgTxt()
													.length());
							errMsg = hierValidation.getHierValidationChErrorMsgArea().get(i).getChErrorMsgTxt()
									.substring(0, hierValidation.getHierValidationChErrorMsgArea().get(i)
											.getChErrorMsgTxt().length() - 2);
							Map<String, String> coreAndDisplayDomain = getAllowableValues("IssueCounty");
							Iterator iter = coreAndDisplayDomain.entrySet().iterator();
							while (iter.hasNext()) {
								Map.Entry<String, String> me = (Map.Entry) iter.next();
								if (me.getKey().toString().equalsIgnoreCase(countyCode)) {
									// setChangeType(me.getKey().toString());
									errMsg = errMsg.concat(me.getValue().toString());
								}
							}
							FacesUtils.addErrorMessage(errMsg);
						} else
							FacesUtils.addErrorMessage(
									hierValidation.getHierValidationChErrorMsgArea().get(i).getChErrorMsgTxt());
					}
				} else
					FacesUtils.addInfoMessage("Validation Successful");
//				PPLUSDEV-17211
//					FacesUtils.addErrorMessage("Validation Successful");

				// Instead of navigating to the different page return to the same page,
				// to show the validation message, on clicking the "Validate Upline" button.
				// setOperation("VALIDATE");
				// return "validation";
				return "success";

			} catch (BusinessObjectException e) {
				e.printStackTrace();
			} catch (ServiceManagerException e) {
				e.printStackTrace();
				FacesUtils.addErrorMessages(e);
			} catch (BusinessException e) {
				FacesUtils.addErrorMessages(e);
			}
		}
		return "success";
	}

	public String processEvent() {
		setOperation("UPDATE");
		return "AGREEMENTS";
	}

	/**
	 * 
	 * @return
	 * @throws BusinessObjectException
	 */
	public void hierachySearch() throws BusinessObjectException {
		try {
			if (validateHierachySearch()) {
				fetchHierarchyInfo();
			}
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(e.getMessage());
			saveMessages();

		}
		FacesContext.getCurrentInstance().renderResponse();
	}

	/**
	 * Method to fetch the Hierarchy of selected agent
	 * 
	 * @throws BusinessException
	 * @throws ServiceManagerException
	 */
	private void fetchHierarchyInfo() throws ServiceManagerException, BusinessException {
		if (getAcrHindexModelSelectedObject() == null) {
			FacesUtils.addErrorMessage("no_row_sel");
		} else {
			InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			commissionHierarchyIndex = (CommissionHierarchyIndex) getBean("commissionHierarchyIndex");
			commissionHierarchyIndex.init(getUserContext());

			ServiceParam param = buildServiceParam();
			inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
			inquiryRequest.setAgentId(getAcrHindexModelSelectedObject().getAgentId());
			inquiryRequest.setAgentProfile(getAcrHindexModelSelectedObject().getAgentProfile());
			inquiryRequest.setPplusDateKey(getAcrHindexModelSelectedObject().getTerminationDte());
			inquiryRequest.setPplusTermDate(getAcrHindexModelSelectedObject().getTerminationDte());

			if (getHierarcyDate() == null) {
				setHierarcyDate(getAgentCommission().getAgentCommissionAgentCommissionData().getEffectiveDate());
			}
			inquiryRequest.setStartDate(getHierarcyDate());
			inquiryRequest.setEffectiveDate(getHierarcyDate());
			FacesContext context = FacesContext.getCurrentInstance();
			UIComponent modalDialogForm = null;

			modalDialogForm = context.getViewRoot().findComponent("hierarchyIndexModalDialogModalDialogForm");
			if (modalDialogForm != null)
				modalDialogForm.getChildren().clear();
			commissionHierarchyIndex = (CommissionHierarchyIndex) getAgreementInquiryMaintenanceService()
					.inquireHierarchyIndex(param, inquiryRequest);
		}
	}

	/**
	 * Method to validate the Hierarchy Search Parameters
	 * 
	 * @return flag to indicate that parameters are valid or not
	 */
	private boolean validateHierachySearch() {
		boolean isCorrectFlag = true;
		if (getHierarcyDate() == null) {
			isCorrectFlag = false;
			FacesUtils.addErrorMessage("status", errorUtil.getMessage("noHierarcyDate_error"));
		}
		return isCorrectFlag;
	}

	@Override
	public CustomHtmlDataTable getCommissionHierarchyIndexCommHierIndexTableComponent() {
		return FacesUtils
				.getViewHtmlTableComponent("hierarchyIndexModalDialogForm:CommissionHierarchyIndexCommHierIndex");
	}

	/**
	 * Returns the data model for the commissionHierarchyIndexCommHierIndex table.
	 * 
	 * @return the data model for the commissionHierarchyIndexCommHierIndex table.
	 */
	public List getCommissionHierarchyIndexCommHierIndexTableModel() {
		// Build a new list so sorting doesn't affect business object.
		commissionHierarchyIndexCommHierIndexTableModel = new ArrayList();
		if (getCommissionHierarchyIndex() != null) {
			List valuesBO = getCommissionHierarchyIndex().getCommissionHierarchyIndexCommHierIndex();
			if (valuesBO != null)
				for (int i = 0; i < valuesBO.size(); i++) {
					commissionHierarchyIndexCommHierIndexTableModel.add(valuesBO.get(i));
				}
		}
		// Sort list
		commissionHierarchyIndexCommHierIndexSorter.sort(commissionHierarchyIndexCommHierIndexTableModel);
		return commissionHierarchyIndexCommHierIndexTableModel;
	}

	/**
	 * Respond to a click on the <em>FlexComp Data</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String displayFlexCompData() {
		if (isValidContract()) {
			try {
				setFlexOperation(ADD_UPDATE);
				flexCompSchemaData.clear();
				resetFlexCompData();
				initializeFlexCompSchemaModalDialog();
				setFlexCompSchemaDisplayMode(true);
				setAttachFlexCompSchemaData(null);
				// Add only those components which needs to be updated on submitting the
				// FlexComp Modal Dialog.
				setComponentsToRerender(":mainform:hiddenPanelGroup");
			} catch (BusinessException e) {
				setFlexCompSchemaDisplayMode(false);
				e.printStackTrace();
				FacesUtils.addErrorMessages(e);
			} catch (ParseException e) {
				setFlexCompSchemaDisplayMode(false);
				e.printStackTrace();
			}
		} else
			FacesUtils.addErrorMessage(errorUtil.getMessage("not_eligible_contract"));

		return "success";
	}

	/**
	 * The Compensation Arrangement Eligibility (TOBTO) business rule will be
	 * accessed by Company Code and Effective date to determine if the contract
	 * selected is eligible for FlexComp.
	 * 
	 * @return boolean
	 * @throws BusinessObjectException
	 */
	private boolean isValidContract() {
		boolean valid = false;
		TobtoModel tobto = (TobtoModel) getBean("tobtoModel");
		try {
			tobto.init(getUserContext());
		} catch (BusinessObjectException e) {
			e.printStackTrace();
		}
		tobto.setContractType(getAgentCommission().getAgentCommissionAgentCommissionData().getContractTypeCode());
		tobto.setEffectiveDate(getAgentCommission().getAgentCommissionAgentCommissionData().getEffectiveDate());
		tobto.setCompanyCode(getUserContext().getCompanyCode());
		tobto.setCompArrangemnt("01");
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
	 * The Compensation Arrangement Eligibility (TOBTO) business rule will be
	 * accessed by Company Code and Effective date to determine if the contract
	 * selected is eligible for RIA.
	 * 
	 * @return boolean
	 * @throws BusinessObjectException
	 */
	private boolean isValidRIAContract() {
		boolean valid = false;
		TobtoModel tobto = (TobtoModel) getBean("tobtoModel");
		try {
			tobto.init(getUserContext());
		} catch (BusinessObjectException e) {
			e.printStackTrace();
		}
		tobto.setContractType(getAgentCommission().getAgentCommissionAgentCommissionData().getContractTypeCode());
		tobto.setEffectiveDate(getAgentCommission().getAgentCommissionAgentCommissionData().getEffectiveDate());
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

	private Set<String> buildContractSet() {
		Set<String> riaContracts = new HashSet<String>();
		TobtoModel tobto = (TobtoModel) getBean("tobtoModel");
		try {
			tobto.init(getUserContext());
		} catch (BusinessObjectException e) {
			e.printStackTrace();
		}
		// tobto.setEffectiveDate(getAgentCommission().getAgentCommissionAgentCommissionData().getEffectiveDate());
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
		if (results != null && !results.isEmpty()) {
			for (TobtoModel tobtoModel : results) {
				String compCodeContractType = tobtoModel.getCompanyCode().trim() + tobtoModel.getContractType().trim();
				riaContracts.add(compCodeContractType);
			}
		}

		return riaContracts;
	}

	private void initializeFlexCompSchemaModalDialog() throws BusinessException, ParseException {
		setProductGroupingSchemaDataSelectedRows("");
		terminationDate = getAgentCommission().getAgentCommissionAgentCommissionData().getTerminationDate();
		if (terminationDate == null)
			terminationDate = DateHelper.parseDate9s("99999999", "yyyyMMdd");

		boolean superiorChanged = false;

		if ((supAgentId != null && !supAgentId.equalsIgnoreCase(getAgentCommission().getSuperiorAgentId()))
				|| (supAgentProfile != null
						&& !supAgentProfile.equalsIgnoreCase(getAgentCommission().getSuperiorAgentProfile())))
			superiorChanged = true;

		supAgentId = getAgentCommission().getSuperiorAgentId();
		supAgentProfile = getAgentCommission().getSuperiorAgentProfile();
		// Check if superior agent id exists.
		if (supAgentId != null && supAgentId.equals("**********"))
			doesSuperiorAgentExist = false;
		if (supAgentId != null && supAgentId.trim().length() == 0)
			doesSuperiorAgentExist = false;

		AcrModel supAcr = null;
		if (doesSuperiorAgentExist) {
			List<AcrModel> acrList = fetchACRByProfile();
			supAcr = findApplicableProfile(acrList,
					getAgentCommission().getAgentCommissionAgentCommissionData().getEffectiveDate());
			if (supAcr == null) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("C050"));
				return;
			}
			// If superior agent/profile corresponds to level 1, do not proceed;
			// empty table will be displayed
			int superiorLevel = supAcr.getHierarchyLevel().intValue();
			if (superiorLevel == 1)
				return;
		}
		List<CommissionHierarchyIndexCommHierIndex> hierarchyLevelList = null;
		if (!doesSuperiorAgentExist)
			hierarchyLevelList = new ArrayList<CommissionHierarchyIndexCommHierIndex>();
		else {
			if (supAcr != null) {
				hierarchyLevelList = fetchHierarchyLevels(
						getAgentCommission().getAgentCommissionAgentCommissionData().getEffectiveDate(),
						supAcr.getTerminationDte());
				if (hierarchyLevelList.size() <= 0) {
					FacesUtils.addErrorMessage(errorUtil.getMessage("C348"));
					return;
				}
			}
		}
		sortHierarchyList(hierarchyLevelList);

		productGroupingSchemaData = new ArrayList<ProductGroupingSchemaData>();
		if (FacesUtils.getSessionAttribute(ATTACH_FLEX_COMP_SCHEMA_DATA) != null && !superiorChanged) {
			try {
				List productGroupings = (List) FacesUtils.getSessionAttribute(ATTACH_FLEX_COMP_SCHEMA_DATA);
				for (int i = 0; i < productGroupings.size(); i++)
					productGroupingSchemaData.add(((ProductGroupingSchemaData) productGroupings.get(i)).clone());
			} catch (CloneNotSupportedException e) {
				e.printStackTrace();
			}
		}
		initializeFlexCompSchemaData(hierarchyLevelList);
	}

	private AcrModel findApplicableProfile(List<AcrModel> acrList, Date effDate) {
		AcrModel acrDO = null;
		for (Iterator<AcrModel> i = acrList.iterator(); i.hasNext();) {
			acrDO = i.next();
			Date acrEffectiveDate = null;
			Date acrTerminationDate = null;
			try {
				acrEffectiveDate = DateHelper.parseDate9s(DateHelper.toFormattedString(acrDO.getEffectiveDte()),
						"yyyyMMdd");
				acrTerminationDate = DateHelper.parseDate9s(DateHelper.toFormattedString(acrDO.getTerminationDte()),
						"yyyyMMdd");
			} catch (ParseException e) {
				e.printStackTrace();
			}
			if (effDate != null && acrEffectiveDate != null && acrTerminationDate != null) {
				if (effDate.getTime() >= acrEffectiveDate.getTime() && effDate.getTime() < acrTerminationDate.getTime())
					return acrDO;
			}
		}

		return null;
	}

	private List<CommissionHierarchyIndexCommHierIndex> fetchHierarchyLevels(Date effectiveDate, Date terminationDate) {
		try {
			InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			CommissionHierarchyIndex commissionHierarchyIndex = (CommissionHierarchyIndex) getBean(
					"commissionHierarchyIndex");
			commissionHierarchyIndex.init(getUserContext());
			ServiceParam param = buildServiceParam();
			inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(getAgentCommission().getSuperiorAgentId(), 10));
			inquiryRequest.setAgentProfile(getAgentCommission().getSuperiorAgentProfile());
			inquiryRequest.setEffectiveDate(effectiveDate);
			inquiryRequest.setPplusTermDate(terminationDate);
			inquiryRequest.setPplusDateKey(terminationDate);
			inquiryRequest.setStartDate(effectiveDate);
			commissionHierarchyIndex = (CommissionHierarchyIndex) getAgreementInquiryMaintenanceService()
					.inquireHierarchyIndex(param, inquiryRequest);

			if (commissionHierarchyIndex != null)
				return commissionHierarchyIndex.getCommissionHierarchyIndexCommHierIndex();

		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			saveMessages();
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
			saveMessages();
		}
		return new ArrayList<CommissionHierarchyIndexCommHierIndex>();
	}

	private List<CommissionHierarchyIndexCommHierIndex> fetchHierarchyLevelsForUpdate(List<AcrModel> acrList1,
			Date effectiveDate, Date terminationDate) {
		try {
			for (int i = 0; i < acrList1.size(); i++) {
				InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
				inquiryRequest.init(getUserContext());
				CommissionHierarchyIndex commissionHierarchyIndex = (CommissionHierarchyIndex) getBean(
						"commissionHierarchyIndex");
				commissionHierarchyIndex.init(getUserContext());
				ServiceParam param = buildServiceParam();
				inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
				inquiryRequest.setAgentId(DAOUtils.getJustifiedString(acrList1.get(i).getAgentId(), 10));
				inquiryRequest.setAgentProfile(acrList1.get(i).getAgentProfile());
				inquiryRequest.setEffectiveDate(effectiveDate);
				inquiryRequest.setPplusTermDate(terminationDate);
				inquiryRequest.setPplusDateKey(terminationDate);
				inquiryRequest.setStartDate(effectiveDate);

				commissionHierarchyIndex = (CommissionHierarchyIndex) getAgreementInquiryMaintenanceService()
						.inquireHierarchyIndex(param, inquiryRequest);

				if (commissionHierarchyIndex != null)
					return commissionHierarchyIndex.getCommissionHierarchyIndexCommHierIndex();
			}
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			saveMessages();
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
			saveMessages();
		}
		return new ArrayList<CommissionHierarchyIndexCommHierIndex>();
	}

	/**
	 * Fetch the ACR based on Superior Agent ID and Profile.
	 * 
	 * @return
	 * @throws BusinessException
	 * @throws DataAccessException
	 */
	private List<AcrModel> fetchACRByProfile() throws DataAccessException, BusinessException {
		AcrModel acrModel = (AcrModel) getBean("acrModel");
		acrModel.setAgentId(
				DAOUtils.getJustifiedString(getAgentCommission().getSuperiorAgentId().trim().toUpperCase(), 10));
		acrModel.setAgentProfile(getAgentCommission().getSuperiorAgentProfile());
		acrModel.setCompanyCode(getUserContext().getCompanyCode());
		return getAgreementInquiryMaintenanceService().selectListFromACR(acrModel, getUserContext());
	}

	/**
	 * Sort the hierarchy list based on the hierarchy level.
	 * 
	 * @param hierarchyList
	 */
	private void sortHierarchyList(List<CommissionHierarchyIndexCommHierIndex> hierarchyList) {
		Comparator<CommissionHierarchyIndexCommHierIndex> comp = new Comparator<CommissionHierarchyIndexCommHierIndex>() {
			public int compare(CommissionHierarchyIndexCommHierIndex o1, CommissionHierarchyIndexCommHierIndex o2) {
				Long l1 = o1.getHierarchyLevel();
				Long l2 = o2.getHierarchyLevel();

				if (l1 == null && l2 == null)
					return 0;
				if (l1 == null)
					return -1;
				if (l2 == null)
					return 1;

				return (l1.compareTo(l2));
			}
		};
		Collections.sort(hierarchyList, comp);
	}

	private void initializeFlexCompSchemaData(List<CommissionHierarchyIndexCommHierIndex> hierarchyLevelList) {

		String[] hierarchyLevels = new String[hierarchyLevelList.size() + 1];
		String[] hierarchyLevelsNames = new String[hierarchyLevelList.size() + 1];

		hierarchyLevels[0] = "01";
		for (int i = 1; i < hierarchyLevels.length; i++) {
			String hierarchyLevelString = (hierarchyLevelList.get(i - 1)).getHierarchyLevel().toString();
			hierarchyLevels[i] = NumberHelper.zeroFill(hierarchyLevelString, 2);
		}
		setFlexCompSchemaDataRowCount(String.valueOf(hierarchyLevels.length));
		String name = fetchAgentName(fetchAgent(agentId));
		name = name.length() > 15 ? name.substring(0, 15) : name;
		hierarchyLevelsNames[0] = name;

		for (int i = 1; i < hierarchyLevels.length; i++) {
			String hierarchyLevelNameString = (hierarchyLevelList.get(i - 1)).getProducerName();
			if (hierarchyLevelNameString.length() > 15)
				hierarchyLevelNameString = hierarchyLevelNameString.substring(0, 15);
			hierarchyLevelsNames[i] = hierarchyLevelNameString;
		}

		for (int i = 0; i < hierarchyLevels.length; i++) {
			FlexCompSchemaData schemaData = (FlexCompSchemaData) getBean("flexCompSchemaData");
			schemaData.setLevel(hierarchyLevels[i]);
			schemaData.setProducerName(hierarchyLevelsNames[i]);

			if (i == 0 && Integer.parseInt(hierarchyLevels[i]) == 1)
				schemaData.setAcrTermDate(terminationDate);

			if (i > 0) {
				CommissionHierarchyIndexCommHierIndex chIdx = hierarchyLevelList.get(i - 1);
				schemaData.setAcrTermDate(chIdx.getTerminationDate());
			}
			flexCompSchemaData.add(schemaData);
		}

		if (flexCompSchemaData.size() > 0
				&& ((FlexCompSchemaData) flexCompSchemaData.get(0)).getLevel().equalsIgnoreCase("01"))
			Collections.reverse(flexCompSchemaData);

		if (FacesUtils.getSessionAttribute(ATTACH_FLEX_COMP_SCHEMA_DATA) == null
				&& agentCommission.getAgentCommissionFlexCompData() != null
				&& agentCommission.getAgentCommissionFlexCompData().size() > 0) {

			Map<String, ProductGroupingSchemaData> flexCompMap = new HashMap<String, ProductGroupingSchemaData>();
			for (int i = 0; i < agentCommission.getAgentCommissionFlexCompData().size(); i++) {
				AgentCommissionFlexCompData flexCompData = agentCommission.getAgentCommissionFlexCompData().get(i);
				ProductGroupingSchemaData prodGroupingSchemaData = null;
				if (flexCompMap.get(flexCompData.getProductGrouping()) != null) {
					prodGroupingSchemaData = flexCompMap.get(flexCompData.getProductGrouping());
				} else {
					prodGroupingSchemaData = (ProductGroupingSchemaData) getBean("productGroupingSchemaData");
					prodGroupingSchemaData.setProductGrouping(flexCompData.getProductGrouping());
					prodGroupingSchemaData.setSchemaGroup(TEMP_SCHEMA_GROUP);
					prodGroupingSchemaData.getSchemaGroupColumnsMap().put(TEMP_SCHEMA_GROUP,
							new ArrayList<SchemaColumnData>());
					prodGroupingSchemaData.setExistingProductGrouping(true);
					flexCompMap.put(flexCompData.getProductGrouping(), prodGroupingSchemaData);
					productGroupingSchemaData.add(prodGroupingSchemaData);
				}
				// Build the Schema Column.
				SchemaColumnData schemaColumn = (SchemaColumnData) getBean("schemaColumnData");
				schemaColumn.setSchemaType(flexCompData.getFlexCompSchemaType());
				schemaColumn.setSchemaId(flexCompData.getFlexCompSchemaId());
				schemaColumn.setColumnHeader(getSchemaTypeDisplayValue(flexCompData.getFlexCompSchemaType()));
				schemaColumn.setDataType(COLUMN_TYPE_DOUBLE);
				schemaColumn.setLength(9);
				schemaColumn.setPrecision(4);
				prodGroupingSchemaData.getSchemaGroupColumnsMap().get(TEMP_SCHEMA_GROUP).add(schemaColumn);
			}
		}

		Iterator<ProductGroupingSchemaData> prodGroupingSchemaDataIter = productGroupingSchemaData.iterator();
		// If the hierarchy levels are less than the levels in the schema data which
		// does not exist
		// in the database, remove that product grouping schema data.
		while (prodGroupingSchemaDataIter.hasNext()) {
			ProductGroupingSchemaData prodGroupingSchemaData = prodGroupingSchemaDataIter.next();
			if (!prodGroupingSchemaData.isExistingProductGrouping()) {
				ArrayList<SchemaColumnData> schemaColumns = prodGroupingSchemaData.getSchemaGroupColumnsMap()
						.get(prodGroupingSchemaData.getSchemaGroup());
				if (schemaColumns != null && schemaColumns.size() > 0) {
					if (StringUtils.hasText(schemaColumns.get(0).getSchemaName())) {
						if (schemaColumns.get(0).getSchemaName().split("-").length > flexCompSchemaData.size())
							prodGroupingSchemaDataIter.remove();
					}
				}
			}
		}
		updateProductGroupingSchemaDataTableModel();

	}

	private String fetchAgentName(AgentPersonal agentPersonal) {
		try {
			if (agentPersonal != null) {
				if (agentPersonal.getSexCode().equalsIgnoreCase("E"))
					return (agentPersonal.getCorporateName());
				else
					return (agentPersonal.getLastName() + " " + agentPersonal.getFirstName());
			}
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				e.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "";
	}

	private AgentPersonal fetchAgent(String agentId) {
		AgentPersonal agentPersonal = null;
		if (((PPlusUserContext) getUserContext()).hasCurrentAgentPersonal(agentId)) {
			agentPersonal = ((PPlusUserContext) getUserContext()).getCurrentAgentPersonal();
		} else {
			try {
				InquiryRequest inquiryRequest;
				inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
				inquiryRequest.init(getUserContext());

				inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
				inquiryRequest.setAgentId(DAOUtils.getJustifiedString(agentId, 10));
				agentPersonal = (AgentPersonal) getAgreementInquiryMaintenanceService()
						.inquireAgent(buildServiceParam(), inquiryRequest);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return agentPersonal;
	}

	/**
	 * Build list of choices for schemaGroup.
	 * 
	 * @return the list of choices.
	 */
	public List<SelectItem> getSchemaGroupOptions() {
		return schemaGroupOptions;
	}

	/**
	 * Build list of choices for schemaGroup.
	 * 
	 * @return the list of choices.
	 */
	public List<SelectItem> getSchemaGroupOptionsFromAVM() {
		return SelectHelper.setUpSelectItem(getUserContext(), "SCHEMA_GROUP");
	}

	/**
	 * Returns the data model for the ProductGroupingSchemaData table.
	 * 
	 * @return the data model for the ProductGroupingSchemaData table.
	 */
	@Override
	public List getProductGroupingSchemaDataTableModel() {
		// Sort list
		if (productGroupingSchemaDataTableModel != null && productGroupingSchemaDataTableModel.size() > 0)
			productGroupingSchemaDataSorter.sort(productGroupingSchemaDataTableModel);
		return productGroupingSchemaDataTableModel;
	}

	/**
	 * @return the data model for the flexCompSchemaData table.
	 */
	@Override
	public List<FlexCompSchemaData> getFlexCompSchemaDataTableModel() {

		return flexCompSchemaDataTableModel;
	}

	/**
	 * Get the schema groups associated with the selected product grouping from
	 * TOBWO on selecting the product grouping.
	 * 
	 * @param event
	 */
	public void onProductGroupingChange(ValueChangeEvent event) {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		String eventInvoked = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap()
				.get(REQUEST_PARAM_KEY_PARTIAL_EVENT);
		if (eventInvoked != null && eventInvoked.equals("change")) {
			if (event.getNewValue() != null && !((String) event.getNewValue()).trim().equals("")) {
				if (productGroupingSchemaExists()) {
					setAvailableProductGroups("");
					FacesUtils.addErrorMessage(errorUtil.getMessage("product_grouping_schema_exists"));
				} else {
					try {
						populateSchemaGroups((String) event.getNewValue());
					} catch (DataAccessException e) {
						e.printStackTrace();
					} catch (BusinessException e) {
						FacesUtils.addErrorMessages(e);
					}
					setSchemaGroup("");
					setFlexOperation(ADD_SCHEMA);
				}
			}
			flexCompSchemaDataTableModel = null;
			columns.clear();
		}
	}

	private boolean productGroupingSchemaExists() {
		boolean prodGroupingSchemaDataExist = false;
		if (productGroupingSchemaDataTableModel != null) {
			for (int i = 0; i < productGroupingSchemaDataTableModel.size(); i++) {
				ProductGroupingSchemaData prodGroupingSchemaData = (ProductGroupingSchemaData) productGroupingSchemaDataTableModel
						.get(i);
				if (prodGroupingSchemaData.getProductGrouping() != null
						&& prodGroupingSchemaData.getProductGrouping().equalsIgnoreCase(getAvailableProductGroups())) {
					prodGroupingSchemaDataExist = true;
					break;
				}
			}
		}
		return prodGroupingSchemaDataExist;
	}

	public void populateSchemaGroups(String productGrouping) throws DataAccessException, BusinessException {
		TobwoModel tobwoModel = (TobwoModel) getBean("tobwoModel");
		tobwoModel.setProductGrouping(productGrouping);
		tobwoModel.setCompanyCode(getUserContext().getCompanyCode());
		tobwoModels = getAgreementInquiryMaintenanceService().inquireTOBWO(tobwoModel, getUserContext());
		schemaGroupOptions.clear();
		List<SelectItem> schemaGroupAVMOptions = getSchemaGroupOptionsFromAVM();
		for (TobwoModel model : tobwoModels)
			for (SelectItem item : schemaGroupAVMOptions)
				if (item.getValue().equals(model.getSchemaGroup().toString())) {
					schemaGroupOptions.add(item);
					break;
				}
		Set<SelectItem> schemaGroups = new HashSet<SelectItem>();
		schemaGroups.addAll(schemaGroupOptions);
		schemaGroupOptions.clear();
		schemaGroupOptions.add(new SelectItem("", ""));
		schemaGroupOptions.addAll(schemaGroups);
		Collections.sort(schemaGroupOptions, new Comparator<SelectItem>() {
			@Override
			public int compare(SelectItem obj1, SelectItem obj2) {
				return obj1.getLabel().compareTo(obj2.getLabel());
			}
		});
	}

	/**
	 * Get the schema groups associated with the selected product grouping from
	 * TOBWO.
	 * 
	 * @param event
	 */
	public void onSchemaGroupChange(ValueChangeEvent event) {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		String eventInvoked = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap()
				.get(REQUEST_PARAM_KEY_PARTIAL_EVENT);
		if (eventInvoked != null && eventInvoked.equalsIgnoreCase("change")) {
			if (event.getNewValue() != null && !((String) event.getNewValue()).isEmpty())
				buildFlexCompSchemaData();
			else {
				flexCompSchemaDataTableModel = null;
				columns.clear();
			}
		}
	}

	public void buildFlexCompSchemaData() {
		ProductGroupingSchemaData prodGroupingData = null;
		boolean prodGroupDataExist = false;
		for (int i = 0; i < productGroupingSchemaData.size(); i++) {
			ProductGroupingSchemaData prodGroupingSchemaData = (ProductGroupingSchemaData) productGroupingSchemaData
					.get(i);
			if (prodGroupingSchemaData.getProductGrouping() != null
					&& prodGroupingSchemaData.getProductGrouping().equalsIgnoreCase(getAvailableProductGroups())) {
				prodGroupingData = prodGroupingSchemaData;
				prodGroupDataExist = true;
				break;
			}
		}
		if (!prodGroupDataExist) {
			prodGroupingData = (ProductGroupingSchemaData) getBean("productGroupingSchemaData");
			prodGroupingData.setProductGrouping(getAvailableProductGroups());
			productGroupingSchemaData.add(prodGroupingData);
		}

		prodGroupingData.setSchemaGroup(getSchemaGroup());
		if (prodGroupingData.getSchemaGroupColumnsMap().get(schemaGroup) == null)
			buildSchemaColumns(prodGroupingData);

		populateFlexCompSchemaTable(prodGroupingData.getSchemaGroupColumnsMap().get(schemaGroup));
	}

	private void buildSchemaColumns(ProductGroupingSchemaData prodGroupingData) {

		ArrayList<SchemaColumnData> schemaColumns = new ArrayList<SchemaColumnData>();
		for (TobwoModel tobwoModel : tobwoModels) {
			if (tobwoModel.getSchemaGroup().toString().equals(schemaGroup)) {
				SchemaColumnData schemaColumn = (SchemaColumnData) getBean("schemaColumnData");
				schemaColumn.setSchemaType(tobwoModel.getFlexCompSchemaType());
				schemaColumn.setColumnHeader(getSchemaTypeDisplayValue(tobwoModel.getFlexCompSchemaType()));
				schemaColumn.setDataType(COLUMN_TYPE_DOUBLE);
				schemaColumn.setLength(9);
				schemaColumn.setPrecision(4);
				schemaColumns.add(schemaColumn);
			}
		}
		prodGroupingData.getSchemaGroupColumnsMap().put(schemaGroup, schemaColumns);
	}

	private String getSchemaTypeDisplayValue(String schemaTypeCoreValue) {
		Map<String, String> schemaTypeMap = getAllowableValues("SCHEMA_TYPE");
		return schemaTypeMap.get(schemaTypeCoreValue);
	}

	public void productGroupingSchemaDataSelectedRowChanged(ValueChangeEvent event) {

		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		String eventInvoked = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap()
				.get(REQUEST_PARAM_KEY_PARTIAL_EVENT);
		if (eventInvoked != null && eventInvoked.equals("change")) {
			if (event.getNewValue() != null && event.getNewValue().toString().trim().length() == 0) {
				setFlexOperation("");
				setAvailableProductGroups("");
				return;
			}
			setFlexOperation(UPDATE_SCHEMA);

			ProductGroupingSchemaData prodGroupingSchemaData = null;
			if (getProductGroupingSchemaDataSelectedObject() == null) {
				String rowIndex = parseSelectedTableRowIds(getProductGroupingSchemaDataSelectedRows());
				if (productGroupingSchemaData.size() > 0)
					prodGroupingSchemaData = (ProductGroupingSchemaData) productGroupingSchemaData
							.get(new Integer(rowIndex).intValue());
			} else
				prodGroupingSchemaData = getProductGroupingSchemaDataSelectedObject();

			try {
				if (prodGroupingSchemaData.getSchemaGroup() != null
						&& prodGroupingSchemaData.getSchemaGroup().equals(TEMP_SCHEMA_GROUP)) {
					prodGroupingSchemaData.setSchemaGroup(getSchemaGroup(prodGroupingSchemaData));
					ArrayList<SchemaColumnData> schemaColumnsData = prodGroupingSchemaData.getSchemaGroupColumnsMap()
							.get(TEMP_SCHEMA_GROUP);
					prodGroupingSchemaData.getSchemaGroupColumnsMap().put(prodGroupingSchemaData.getSchemaGroup(),
							schemaColumnsData);
					prodGroupingSchemaData.getSchemaGroupColumnsMap().remove(TEMP_SCHEMA_GROUP);
				}

				setAvailableProductGroups(prodGroupingSchemaData.getProductGrouping());
				populateSchemaGroups(getAvailableProductGroups());
				setSchemaGroup(prodGroupingSchemaData.getSchemaGroup());
				populateFlexCompSchemaTable(prodGroupingSchemaData.getSchemaGroupColumnsMap().get(schemaGroup));
			} catch (BusinessException e) {
				e.printStackTrace();
				FacesUtils.addErrorMessages(e);
			}
		}
	}

	/**
	 * Get the Schema Group from TOBWO.
	 * 
	 * @param prodGroupingSchemaData
	 * @return Schema Group
	 * @throws BusinessException
	 * @throws DataAccessException
	 */
	private String getSchemaGroup(ProductGroupingSchemaData prodGroupingSchemaData)
			throws DataAccessException, BusinessException {
		TobwoModel tobwoModel = (TobwoModel) getBean("tobwoModel");
		tobwoModel.setProductGrouping(prodGroupingSchemaData.getProductGrouping());
		tobwoModel.setCompanyCode(getUserContext().getCompanyCode());
		List<String> schemaTypes = new ArrayList<String>();
		Set<String> schemaTypeSet = new HashSet<String>();

		for (SchemaColumnData column : prodGroupingSchemaData.getSchemaGroupColumnsMap().get(TEMP_SCHEMA_GROUP)) {
			if (StringUtils.hasText(column.getSchemaType())) {
				schemaTypes.add(column.getSchemaType());
				schemaTypeSet.add(column.getSchemaType());
			}
		}
		tobwoModel.setSchemaTypes(schemaTypes);
		List<TobwoModel> schemaGroups = getAgreementInquiryMaintenanceService().getSchemaGroupsFromTOBWO(tobwoModel,
				getUserContext());

		if (schemaGroups != null && schemaGroups.size() > 0) {
			if (schemaGroups.size() == 1) {
				return String.valueOf(schemaGroups.get(0).getSchemaGroup());
			} else {
				for (int i = 0; i < schemaGroups.size(); i++) {
					boolean schemaTypeExist = true;
					tobwoModel.setSchemaGroup(schemaGroups.get(i).getSchemaGroup());
					List<TobwoModel> modelList = getAgreementInquiryMaintenanceService().inquireTOBWO(tobwoModel,
							getUserContext());
					if (modelList.size() == schemaTypes.size()) {
						for (TobwoModel model : modelList) {
							if (!schemaTypeSet.contains(model.getFlexCompSchemaType())) {
								schemaTypeExist = false;
								break;
							}
						}
						if (schemaTypeExist)
							return String.valueOf(schemaGroups.get(i).getSchemaGroup());
					}
				}
			}
		}
		return null;
	}

	@SuppressWarnings("unchecked")
	private void populateFlexCompSchemaTable(ArrayList<SchemaColumnData> schemaColumns) {

		columns = (List<SchemaColumnData>) schemaColumns.clone();
		// build Flex comp schema data table columns dynamically
		flexCompSchemaDataTableModel = new ArrayList<FlexCompSchemaData>();

		boolean isSchemaDataValid = true;
		for (SchemaColumnData columnData : schemaColumns) {
			// If Schema Id exists but Schema Name does not exist, get the Schema Name from
			// the database.
			if ((columnData.getSchemaId() != null && columnData.getSchemaId() != 0)
					&& !StringUtils.hasText(columnData.getSchemaName())) {
				Flexible_compensation_schemaModel model = (Flexible_compensation_schemaModel) getBean(
						"flexible_compensation_schemaModel");
				model.setSchemaId(columnData.getSchemaId().intValue());
				try {
					model = getAgreementInquiryMaintenanceService().getSchemaNameBySchemaId(model, buildServiceParam());
				} catch (DataAccessException e) {
					if (e.getCause() instanceof SQLException) {
						String sqlState = ((SQLException) e.getCause()).getSQLState();
						FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
					} else {
						e.printStackTrace();
						FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
					}
					return;
				} catch (BusinessException e) {
					FacesUtils.addErrorMessages(e);
					return;
				}
				if (StringUtils.hasText(model.getSchemaName()))
					columnData.setSchemaName(model.getSchemaName());
			}
			if (StringUtils.hasText(columnData.getSchemaName())) {
				if (columnData.getSchemaName().split("-").length > flexCompSchemaData.size()) {
					isSchemaDataValid = false;
					break;
				}
			}
		}

		if (!isSchemaDataValid) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("schema_levels_exceed_hierarchy_levels"));
		} else {
			for (int i = 0; i < flexCompSchemaData.size(); i++) {
				FlexCompSchemaData schemaData = (FlexCompSchemaData) flexCompSchemaData.get(i);
				ArrayList<SchemaCellData> schemaCells = new ArrayList<SchemaCellData>();
				for (int columnCount = 0; columnCount < schemaColumns.size(); columnCount++) {
					SchemaCellData schemaCell = (SchemaCellData) getBean("schemaCellData");
					if (Integer.parseInt(schemaData.getLevel()) == 1) {
						schemaCell.setCellValue("100.0000");
						schemaCell.setDisabled(true);
					} else {
						schemaCell.setCellValue("0.0000");
						schemaCell.setDisabled(false);
						schemaCell.setOnBlurJSFunction(
								"cellValueChanged(this," + "'" + schemaColumns.get(columnCount).getColumnHeader() + "'"
										+ "," + schemaColumns.get(columnCount).getLength() + ","
										+ schemaColumns.get(columnCount).getPrecision() + ");");
					}
					if (StringUtils.hasText(schemaColumns.get(columnCount).getSchemaName())) {
						String schemaValues[] = schemaColumns.get(columnCount).getSchemaName().split("-");
						if (i >= flexCompSchemaData.size() - schemaValues.length)
							schemaCell.setCellValue(schemaValues[(schemaValues.length - 1)
									- (i - (flexCompSchemaData.size() - schemaValues.length))]);
					}
					schemaCells.add(schemaCell);
				}
				schemaData.setCells(schemaCells);
				flexCompSchemaDataTableModel.add(schemaData);
			}
		} // End else if
	}

	/**
	 * Respond to a click on the <em>Add Schema</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String addSchema() {
		setFlexOperation("ADD");
		resetFlexCompData();
		return null;
	}

	/**
	 * Respond to a click on the <em>Refresh</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String refreshSchemaData() {
		setFlexOperation(REFRESH_OPERATION);
		for (int i = 0; i < productGroupingSchemaData.size(); i++) {
			ProductGroupingSchemaData prodGroupingSchemaData = (ProductGroupingSchemaData) productGroupingSchemaData
					.get(i);
			if (prodGroupingSchemaData.getProductGrouping() != null
					&& prodGroupingSchemaData.getProductGrouping().equalsIgnoreCase(getAvailableProductGroups())) {
				buildSchemaNames(prodGroupingSchemaData);
				break;
			}
		}
		updateProductGroupingSchemaDataTableModel();
		setAttachFlexCompSchemaData("Y");
		resetFlexCompData();
		return null;
	}

	private void buildSchemaNames(ProductGroupingSchemaData prodGroupingData) {
		Map<Integer, StringBuffer> schemaNameMap = new HashMap<Integer, StringBuffer>();

		if (flexCompSchemaDataTableModel != null && flexCompSchemaDataTableModel.size() != 0) {
			for (int i = flexCompSchemaDataTableModel.size() - 1; i >= 0; i--) {
				ArrayList<SchemaCellData> schemaCells = ((FlexCompSchemaData) flexCompSchemaDataTableModel.get(i))
						.getCells();
				for (int j = 0; j < schemaCells.size(); j++) {
					StringBuffer schemaName = null;
					if (schemaNameMap.get(j) != null) {
						schemaName = schemaNameMap.get(j);
						schemaName.append("-");
					} else {
						schemaName = new StringBuffer();
						schemaNameMap.put(j, schemaName);
					}
					schemaName.append(schemaCells.get(j).getCellValue());

					if (i == 0) {
						double hierLevelOneValue = 100.0000;
						String schemaValues[] = schemaName.toString().split("-");
						for (int k = 1; k < schemaValues.length; k++) {
							if (StringUtils.hasText(schemaValues[k]))
								hierLevelOneValue = hierLevelOneValue - Double.valueOf(schemaValues[k]);
						}
						schemaName.replace(0, schemaName.indexOf("-"),
								convertDoubleToFormattedString(Double.valueOf(hierLevelOneValue)));
					}
				} // End Inner For Loop
			} // End Outer For Loop

			// Get the Schema Names and associate them to the product grouping data.
			for (int i = 0; i < prodGroupingData.getSchemaGroupColumnsMap().get(schemaGroup).size(); i++) {
				if (schemaNameMap.get(i) != null)
					prodGroupingData.getSchemaGroupColumnsMap().get(schemaGroup).get(i)
							.setSchemaName(schemaNameMap.get(i).toString());
			}
		}
	}

	/**
	 * 
	 * @param doubleValue
	 * @return
	 */
	private String convertDoubleToFormattedString(Double doubleValue) {
		if (doubleValue == null)
			return convertDoubleToFormattedString(new Double(0d));

		return new DecimalFormat("#0.0000").format(doubleValue);
	}

	/**
	 * Respond to a click on the <em>Reset</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String resetSchemaData() {
		for (int i = 0; i < flexCompSchemaDataTableModel.size(); i++) {
			ArrayList<SchemaCellData> schemaCells = ((FlexCompSchemaData) flexCompSchemaDataTableModel.get(i))
					.getCells();
			for (int j = 0; j < schemaCells.size(); j++) {
				// Set the cell to default value.
				if (Integer.parseInt(((FlexCompSchemaData) flexCompSchemaDataTableModel.get(i)).getLevel()) == 1)
					schemaCells.get(j).setCellValue("100.0000");
				else
					schemaCells.get(j).setCellValue("0.0000");

				if (StringUtils.hasText(((SchemaColumnData) columns.get(j)).getSchemaName())) {
					// Set the cell to the actual schema value.
					String schemaValues[] = ((SchemaColumnData) columns.get(j)).getSchemaName().split("-");
					if (i >= flexCompSchemaDataTableModel.size() - schemaValues.length)
						schemaCells.get(j).setCellValue(schemaValues[(schemaValues.length - 1)
								- (i - (flexCompSchemaDataTableModel.size() - schemaValues.length))]);
				}
			}
		}
		return null;
	}

	/**
	 * Respond to a click on the <em>Remove</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String removeSchema() {
		setFlexOperation(REMOVE_OPERATION);
		removeProductGroupingSchemaData();
		updateProductGroupingSchemaDataTableModel();
		/*
		 * if (productGroupingSchemaData.size() == 0) setAttachFlexCompSchemaData("N");
		 * else
		 */
		setAttachFlexCompSchemaData("Y");
		resetFlexCompData();
		return null;
	}

	/**
	 * Reset FlexComp Schema Page elements.
	 */
	private void resetFlexCompData() {
		setProductGroupingSchemaDataSelectedRows("");
		setAvailableProductGroups("");
		setSchemaGroup("");
		flexCompSchemaDataTableModel = null;
		columns.clear();
		schemaGroupOptions.clear();
	}

	private void removeProductGroupingSchemaData() {
		if (productGroupingSchemaData.size() > 0) {
			Iterator<ProductGroupingSchemaData> prodGroupingSchemaIterator = ((List<ProductGroupingSchemaData>) productGroupingSchemaData)
					.iterator();
			while (prodGroupingSchemaIterator.hasNext()) {
				ProductGroupingSchemaData prodGroupingSchemaData = prodGroupingSchemaIterator.next();
				if (prodGroupingSchemaData.getProductGrouping().equals(availableProductGroups)) {
					prodGroupingSchemaIterator.remove();
					break;
				}
			}
		}
	}

	private void updateProductGroupingSchemaDataTableModel() {
		if (productGroupingSchemaData.size() > 0) {
			productGroupingSchemaDataTableModel = new ArrayList();
			for (int i = 0; i < productGroupingSchemaData.size(); i++)
				productGroupingSchemaDataTableModel.add(productGroupingSchemaData.get(i));
		} else
			productGroupingSchemaDataTableModel = null;
	}

	private void saveFlexCompData(List productGroupings) throws BusinessException {
		AgentCommissionFlexCompData agentCommissionFlexCompData = null;

		if (productGroupings != null && productGroupings.size() > 0) {
			// Clear Existing FlexComp Schema data first.
			agentCommission.getAgentCommissionFlexCompData().clear();
			for (int i = 0; i < productGroupings.size(); i++) {
				ProductGroupingSchemaData prodGroupingSchemaData = (ProductGroupingSchemaData) productGroupings.get(i);
				ArrayList<SchemaColumnData> tableColumns = prodGroupingSchemaData.getSchemaGroupColumnsMap()
						.get(prodGroupingSchemaData.getSchemaGroup());
				if (tableColumns != null) {
					for (SchemaColumnData tableColumnData : tableColumns) {
						if (StringUtils.hasText(tableColumnData.getSchemaType())) {
							Integer schemaId = 0;
							if (StringUtils.hasText(tableColumnData.getSchemaName()))
								schemaId = createFlexibleCompensationSchema(tableColumnData.getSchemaName());
							else
								schemaId = tableColumnData.getSchemaId().intValue();

							agentCommissionFlexCompData = (AgentCommissionFlexCompData) getBean(
									"agentCommissionFlexCompData");
							agentCommissionFlexCompData.setProductGrouping(prodGroupingSchemaData.getProductGrouping());
							agentCommissionFlexCompData.setFlexCompSchemaType(tableColumnData.getSchemaType());
							agentCommissionFlexCompData.setFlexCompSchemaId(schemaId.longValue());
							agentCommission.getAgentCommissionFlexCompData().add(agentCommissionFlexCompData);
						}
					} // End Inner For Loop
				}
			} // End Outer For Loop
		} else if (agentCommission.getAgentCommissionFlexCompData() != null
				&& agentCommission.getAgentCommissionFlexCompData().size() > 0) {
			// Clear Existing FlexComp Schema data.
			agentCommission.getAgentCommissionFlexCompData().clear();
		}
	}

	private Integer createFlexibleCompensationSchema(String schemaName) throws DataAccessException, BusinessException {
		Flexible_compensation_schemaModel schemaModel = (Flexible_compensation_schemaModel) getBean(
				"flexible_compensation_schemaModel");
		schemaModel.setSchemaId(getSchemaIdBySchemaName(schemaName));

		if (!schemaModel.getSchemaId().toString().equals("0"))
			return schemaModel.getSchemaId();

		for (int i = 0; i < 5; i++) {
			schemaModel = (Flexible_compensation_schemaModel) getBean("flexible_compensation_schemaModel");
			schemaModel.setSchemaId(new Integer(getMaxSchemaId(schemaName) + 1));
			schemaModel.setSchemaName(schemaName);
			schemaModel.setNumberOfPercents(schemaName.split("-").length);
			schemaModel.setLastChgOperator(getUserContext().getUserId().toUpperCase());
			schemaModel.setLastChgDate(new java.sql.Date(System.currentTimeMillis()));
			schemaModel.setTimeStamp(new Timestamp(System.currentTimeMillis()));
			getAgreementInquiryMaintenanceService().insertFlexible_compensation_schemas(schemaModel,
					buildServiceParam());

			if (i == 4) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("flexible_compensation_schema_insert_error"));
				return 0;
			} else {
				i++;
			}
			if (schemaModel.getSchemaId().intValue() > 0)
				i = 5;
		}
		createFlexibleCompensationPercent(schemaModel);
		return schemaModel.getSchemaId();
	}

	/**
	 * 
	 * @param schemaName
	 * @return Schema Id
	 * @throws BusinessException
	 * @throws DataAccessException
	 */
	private Integer getSchemaIdBySchemaName(String schemaName) throws DataAccessException, BusinessException {
		Flexible_compensation_schemaModel schemaModel = (Flexible_compensation_schemaModel) getBean(
				"flexible_compensation_schemaModel");
		schemaModel.setSchemaName(schemaName);
		List<Flexible_compensation_schemaModel> schemaModelList = getAgreementInquiryMaintenanceService()
				.inquireSchemaNames(schemaModel, buildServiceParam());
		if (schemaModelList.size() > 0)
			schemaModel = schemaModelList.get(0);
		else
			return new Integer(0);

		return schemaModel.getSchemaId();
	}

	private int getMaxSchemaId(String schemaName) throws DataAccessException, BusinessException {
		Flexible_compensation_schemaModel schemaModel = (Flexible_compensation_schemaModel) getBean(
				"flexible_compensation_schemaModel");
		List<Flexible_compensation_schemaModel> schemaList = getAgreementInquiryMaintenanceService()
				.inquireMaxSchemaId(schemaModel, buildServiceParam());
		if (schemaList != null && schemaList.size() > 0)
			schemaModel = schemaList.get(0);
		else
			return 0;

		if (schemaModel != null && schemaModel.getSchemaId() != null)
			return schemaModel.getSchemaId().intValue();
		else
			return 0;
	}

	private void createFlexibleCompensationPercent(Flexible_compensation_schemaModel schemaModel)
			throws DataAccessException, BusinessException {
		StringTokenizer schemaNames = new StringTokenizer(schemaModel.getSchemaName(), "-");
		int i = 1;
		while (schemaNames.hasMoreTokens()) {
			Flexible_compensation_percentModel percentModel = (Flexible_compensation_percentModel) getBean(
					"flexible_compensation_percentModel");
			percentModel.setSchemaId(schemaModel.getSchemaId());
			percentModel.setHierarchyPercent(Double.valueOf(schemaNames.nextToken()));
			percentModel.setHierarchyPosition(Integer.valueOf(i));
			percentModel.setSequenceNumber(Integer.valueOf(i));
			getAgreementInquiryMaintenanceService().insertLevelPercentage(percentModel, buildServiceParam());
			i++;
		}
	}

	@Override
	public String generateExcelFileToExportAcrHindexModelData() {
		Workbook workbook = new XSSFWorkbook();
		Sheet sheet = workbook.createSheet("Producer Agreement");
		addColumnsInExcelSheet(sheet, 0);
		addRowsInExcelSheet(sheet, 1);
		try {
			OutputStream os = getOutputStreamToExportFile("application/ms-excel", "Producer Agreement Data.xlsx");
			workbook.write(os);
			os.flush();
			os.close();
			FacesContext.getCurrentInstance().responseComplete();
		} catch (IOException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "success";
	}

	/**
	 * Add columns in the excel sheet.
	 * 
	 * @param sheet
	 * @param rowNum row number in which columns need to be added.
	 */
	private void addColumnsInExcelSheet(Sheet sheet, int rowNum) {
		List<String> columnNames = new ArrayList<String>();
		columnNames.add("Profile");
		columnNames.add("Level");
		columnNames.add("Contract");
		columnNames.add("Effective Date");
		columnNames.add("Superior Producer ID");
		columnNames.add("Profile");
		columnNames.add("Termination Date");
		columnNames.add("Agreements Used For");
		columnNames.add("Advance Plan Code");

		Cell cell = null;
		Row row = sheet.createRow(rowNum++);
		for (int i = 0; i < columnNames.size(); i++) {
			cell = row.createCell(i);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(columnNames.get(i));
		}
	}

	/**
	 * Add rows in the excel sheet.
	 * 
	 * @param sheet
	 * @param rowNum Starting index of row from which all rows need to be added.
	 */
	private void addRowsInExcelSheet(Sheet sheet, int rowNum) {

		@SuppressWarnings("unchecked")
		List<AcrHindexModel> agreementList = getAcrHindexModelTableModel();
		Row row = null;
		Cell cell = null;
		for (int i = 0; i < agreementList.size(); i++) {
			int colNum = 0;
			row = sheet.createRow(rowNum++);
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((AcrHindexModel) agreementList.get(i)).getAgentProfile());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((AcrHindexModel) agreementList.get(i)).getHierarchyLevel());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(SelectHelper.getDisplayValue(getUserContext(), "ContractTypeCode",
					agreementList.get(i).getContractTypeCode()));

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(DateHelper.toFormattedString(agreementList.get(i).getEffectiveDte()));

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((AcrHindexModel) agreementList.get(i)).getSuperiorAgentId());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((AcrHindexModel) agreementList.get(i)).getSuperiorAgtPro());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(DateHelper.toFormattedString(agreementList.get(i).getTerminationDte()));

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((AcrHindexModel) agreementList.get(i)).getUserArea1());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(SelectHelper
					.getDisplayValue(getUserContext(), "advancePlanCode", agreementList.get(i).getAdvancePlanCode())
					.toUpperCase());
		}
	}

	public String displayAdvisorBillingAbilityModalDialog() {

		if (isValidRIAContract()) {
			setAdvisorBillingAbilityDialogVisible(true);
			if (totalRecordCountAvailableForSelection == null)
				totalRecordCountAvailableForSelection = 0l;

			if (selectedRecordCount == null)
				selectedRecordCount = 0l;

			try {
				if (advisorBillingAbility.size() == 0)
					buildAdvisorBillingAbilityRecords();

			} catch (DataAccessException e) {
				e.printStackTrace();
			} catch (BusinessException e) {
				e.printStackTrace();
			}
		} else
			FacesUtils.addErrorMessage(errorUtil.getMessage("not_eligible_contract_for_ria"));

		return "success";
	}

	private void buildAdvisorBillingAbilityRecords() throws DataAccessException, BusinessException {

		if (getAgentCommission().getSuperiorAgentId() != null
				&& !getAgentCommission().getSuperiorAgentId().equals("**********")) {
			List<CommissionHierarchyIndexCommHierIndex> hierarchyLevelList = getUplineHierarchyOfSuperiorProducer();

			if (hierarchyLevelList != null && hierarchyLevelList.size() > 0) {
				for (CommissionHierarchyIndexCommHierIndex commHierIndex : hierarchyLevelList) {
					AdvisorBillingAbility advBillingAbility = (AdvisorBillingAbility) getBean("advisorBillingAbility");
					advBillingAbility.setAgentId(commHierIndex.getAgentId());
					advBillingAbility.setAgentProfile(commHierIndex.getAgentProfile());
					advBillingAbility.setHierarchyLevel(commHierIndex.getHierarchyLevel().intValue());
					advBillingAbility.setEffectiveDte(commHierIndex.getEffectiveDate());
					advBillingAbility.setSuperiorAgentId(commHierIndex.getSuperiorAgentId());
					advBillingAbility.setSuperiorAgtPro(commHierIndex.getSuperiorAgentProfile());
					advBillingAbility.setContractTypeCode(commHierIndex.getContractTypeCode());
					advBillingAbility.setBillingPermission(commHierIndex.getBillingPermission());
					advisorBillingAbility.add(advBillingAbility);
				}
			}
		}

		if (getOperation().equalsIgnoreCase("UPDATE")) {
			addSelectedACRInBillingAbilityList();
			// Set<String> riaContracts = buildContractSet();
			List<HmDownlineSearchModel> downlineHieararchyRecords = getSelectedProducerDownlineHieararchy();
			if (downlineHieararchyRecords != null && downlineHieararchyRecords.size() > 0) {
				int selectedRecords = 0;
				for (HmDownlineSearchModel downlineModel : downlineHieararchyRecords) {
					AdvisorBillingAbility advBillingAbility = (AdvisorBillingAbility) getBean("advisorBillingAbility");
					advBillingAbility.setAgentId(downlineModel.getAgentId());
					advBillingAbility.setAgentProfile(downlineModel.getAgentProfile());
					advBillingAbility.setHierarchyLevel(downlineModel.getHierarchyLevel().intValue());
					advBillingAbility.setEffectiveDte(downlineModel.getEffectiveDate());
					advBillingAbility.setSuperiorAgentId(downlineModel.getSuperiorAgentId());
					advBillingAbility.setSuperiorAgtPro(downlineModel.getSuperiorAgtPro());
					advBillingAbility.setContractTypeCode(downlineModel.getContractTypeCode());
					advBillingAbility.setBillingPermission(downlineModel.getBillingPermission());

					/*
					 * if (riaContracts.contains( downlineModel.getCompanyCode().trim() +
					 * downlineModel.getContractTypeCode().trim())) {
					 * advBillingAbility.setDisabledBillingAbility(false);
					 * totalRecordCountAvailableForSelection = totalRecordCountAvailableForSelection
					 * + 1; } else { advBillingAbility.setDisabledBillingAbility(false);
					 * totalRecordCountAvailableForSelection = totalRecordCountAvailableForSelection
					 * + 1; }
					 */

					if (getAgentCommission().getAgentCommissionAgentCommissionData().getBillingPermission() != null
							&& getAgentCommission().getAgentCommissionAgentCommissionData().getBillingPermission()
									.equalsIgnoreCase("Y")) {
						advBillingAbility.setDisabledBillingAbility(false);
						totalRecordCountAvailableForSelection = totalRecordCountAvailableForSelection + 1;

						if (advBillingAbility.isBillingAbility())
							selectedRecords = selectedRecords + 1;
					} else {
						advBillingAbility.setDisabledBillingAbility(true);
					}
					advisorBillingAbility.add(advBillingAbility);
				}

				if (totalRecordCountAvailableForSelection != 0
						&& selectedRecords == totalRecordCountAvailableForSelection)
					setSelectAll(true);
				else
					setSelectAll(false);
			}
		}

		totalRecordCount = Long.valueOf(advisorBillingAbility.size());
	}

	private void addSelectedACRInBillingAbilityList() {
		AdvisorBillingAbility advBillingAbility = (AdvisorBillingAbility) getBean("advisorBillingAbility");
		advBillingAbility.setAgentId(getAcrHindexModelSelectedObject().getAgentId());
		advBillingAbility.setAgentProfile(getAcrHindexModelSelectedObject().getAgentProfile());
		advBillingAbility.setHierarchyLevel(Long
				.valueOf(getAgentCommission().getAgentCommissionAgentCommissionData().getHierarchyLevel()).intValue());
		advBillingAbility
				.setEffectiveDte(getAgentCommission().getAgentCommissionAgentCommissionData().getEffectiveDate());
		advBillingAbility.setSuperiorAgentId(getAgentCommission().getSuperiorAgentId());
		advBillingAbility.setSuperiorAgtPro(getAgentCommission().getSuperiorAgentProfile());
		advBillingAbility.setContractTypeCode(
				getAgentCommission().getAgentCommissionAgentCommissionData().getContractTypeCode());
		advBillingAbility.setDisabledBillingAbility(true);
		advBillingAbility.setBillingPermission(
				getAgentCommission().getAgentCommissionAgentCommissionData().getBillingPermission());

		advisorBillingAbility.add(advBillingAbility);
	}

	private List<CommissionHierarchyIndexCommHierIndex> getUplineHierarchyOfSuperiorProducer()
			throws DataAccessException, BusinessException {
		AcrModel supAcr = null;
		List<AcrModel> acrList = fetchACRByProfile();
		supAcr = findApplicableProfile(acrList,
				getAgentCommission().getAgentCommissionAgentCommissionData().getEffectiveDate());
		if (supAcr == null) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("C050"));
			return null;
		}
		// If superior agent/profile corresponds to level 1, do not proceed;
		// empty table will be displayed
		int superiorLevel = supAcr.getHierarchyLevel().intValue();
		if (superiorLevel == 1) {
			FacesUtils.addErrorMessage("agentCommissionAgentProfile", errorUtil.getMessage("no_prof"));
			return null;
		}

		List<CommissionHierarchyIndexCommHierIndex> hierarchyLevelList = null;

		if (supAcr != null) {
			hierarchyLevelList = fetchHierarchyLevels(
					getAgentCommission().getAgentCommissionAgentCommissionData().getEffectiveDate(),
					supAcr.getTerminationDte());
			if (hierarchyLevelList.size() <= 0) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("C348"));
				return null;
			}
		}
		sortHierarchyList(hierarchyLevelList);
		Collections.reverse(hierarchyLevelList);
		return hierarchyLevelList;
	}

	private List<HmDownlineSearchModel> getSelectedProducerDownlineHieararchy() {
		List<HmDownlineSearchModel> downlineRecords = null;
		HmDownlineSearchModel model = (HmDownlineSearchModel) getBean("hmDownlineSearchModel");

		model.setCompanyCode(getUserContext().getCompanyCode());
		model.setSuperiorAgentId(getAcrHindexModelSelectedObject().getAgentId());
		model.setSuperiorAgtPro(getAcrHindexModelSelectedObject().getAgentProfile());
		model.setEffectiveDate(new Date());
		model.setTerminationDate(new Date());
		model.setHindexEffectiveDate(new Date());
		try {
			ServiceParam param = buildServiceParam();
			downlineRecords = ((HierarchyManagementService) getService("hierarchyManagementService"))
					.searchHierarchyDownline(param, model);
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}
		return downlineRecords;
	}

	@Override
	public CustomHtmlDataTable getAdvisorBillingAbilityTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("advisorBillingAbilityModalDialogForm:AdvisorBillingAbility");
	}

	public String displayRiaBillingGroupPage() {
		boolean validContract = isValidRIAContract();

		if (validContract && agentCommission.getAgentCommissionAgentCommissionData().getBillingPermission()
				.equalsIgnoreCase("Y")) {
			setCurrentPage("RiaBillingGroup");
			return "riaBillingGrp";
		} else if (!validContract)
			FacesUtils.addErrorMessage(errorUtil.getMessage("not_eligible_contract_for_ria"));
		else if (!agentCommission.getAgentCommissionAgentCommissionData().getBillingPermission().equalsIgnoreCase("Y"))
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_billing_permission"));

		return "success";
	}

	private void populateACRBillingGroupsIndex() {
		RiaBillingGroupModel billingGroupModel = (RiaBillingGroupModel) getBean("riaBillingGroupModel");
		billingGroupModel.setCompanyCode(getUserContext().getCompanyCode());
		billingGroupModel.setAgentId(agentId);
		billingGroupModel.setAgentProfile(getAgentCommission().getAgentProfile());
		try {
			riaBillingGroupModel = getAgreementInquiryMaintenanceService().getACRBillingGroups(billingGroupModel,
					getUserContext());
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				e.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
		}
	}

	public String backToAgreementsPage() {
		setCurrentPage("");
		setRiaBillingGroupModelSelectedRows("");
		setBillingPageOperation("");
		setGroupName("");
		setBillingFrequency("");

		return "agreements";
	}

	public String processAddBillingGroup() throws BusinessObjectException {
		setBillingPageOperation("ADD");
		resetBillingGroupPage();
		return "";
	}

	private void resetBillingGroupPage() {
		riaBillingGroupPolicyModel.clear();
		riaBillingGroupPolicyModelTableModel = null;
		setRiaBillingGroupModelSelectedRows("");
		setGroupName("");
		setBillingFrequency("");
		policyAssociated = false;
		policyExistInGroup = "";
	}

	/**
	 * Value Change Event for the Row clicked by user.
	 */
	public void riaBillingGroupModelSelectedRowChanged(ValueChangeEvent event)
			throws ServiceManagerException, BusinessException {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		// riaBillingGroupPolicyDialogState = null;
		policyAssociated = false;
		policyExistInGroup = "";
		setBillingPageOperation("");
		if (getRiaBillingGroupModelSelectedObject() != null) {
			poulateBillingGroupDetailFields();
		}
		if (event.getNewValue() != null && event.getNewValue().equals("")) {
			setRiaBillingGroupModelSelectedRows(String.valueOf(event.getOldValue()));
		}
	}

	private void poulateBillingGroupDetailFields() {
		if (billingPageOperation == null || !billingPageOperation.equals("UPDATE")) {
			setBillingPageOperation("UPDATE");
			riaBillingGroupPolicyModel.clear();
			riaBillingGroupPolicyModelTableModel = null;
			if (getRiaBillingGroupModelSelectedObject() != null) {
				RiaBillingGroupModel model = getRiaBillingGroupModelSelectedObject();
				setGroupName(model.getGroupName());
				setBillingFrequency(model.getRiaBillingFrequency());
				SecureHtmlInputText component = (SecureHtmlInputText) FacesUtils.getViewComponent("mainform:groupName");
				if (component != null) {
					component.setValue(model.getGroupName());
					component.updateModel(FacesContext.getCurrentInstance());
				}
				SecureHtmlSelectOneMenu selectOneMenuComponent = (SecureHtmlSelectOneMenu) FacesUtils
						.getViewComponent("mainform:billingFrequency");
				if (selectOneMenuComponent != null) {
					selectOneMenuComponent.setValue(model.getRiaBillingFrequency());
					selectOneMenuComponent.updateModel(FacesContext.getCurrentInstance());
				}
			}
		}
	}

	/**
	 * Respond to a click on the <em>Associate Policy</em> button by navigating to
	 * the Hierarchy Management page, and passing current Producer Id and Profile
	 * selection.
	 * 
	 * @return A String literal used for JSF navigation.
	 */
	public String displayRiaBillingGroupPolicyDialog() {
		if (getGroupName() == null || getGroupName().trim().length() == 0) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("enter_grp_name"));
			return "failure";
		}

		setRiaBillingGroupPolicyDialogVisible(true);
		setCurrentGroupName(getGroupName().toUpperCase());
		if (getBillingFrequency() != null && getBillingFrequency().length() > 0)
			setCurrentBillingFrequency(
					SelectHelper.getDisplayValue(getUserContext(), "RIABillingFrequency", getBillingFrequency()));

		selectedPolicyRecordCount = 0l;
		getRiaBillingGroupPolicyModelTableComponent().setFirst(0);
		if (riaBillingGroupPolicyModel == null || riaBillingGroupPolicyModel.size() == 0)
			populateRiaBillingGroupPolicyIndexList();

		totalPolicyRecordCount = Long.valueOf(riaBillingGroupPolicyModel.size());
		buildRiaBillingGroupPolicyModelTableModelList(true);

		SecureHtmlSelectOneRadio component = (SecureHtmlSelectOneRadio) FacesUtils
				.getViewComponent("riaBillingGroupPolicyModalDialogForm:searchType");
		if (component != null)
			component.setValue("A");

		return "success";
	}

	private void populateRiaBillingGroupPolicyIndexList() {
		RiaBillingGroupModel billingGroupModel = (RiaBillingGroupModel) getBean("riaBillingGroupModel");
		billingGroupModel.setCompanyCode(getUserContext().getCompanyCode());
		billingGroupModel.setAgentId(agentId);
		billingGroupModel.setAgentProfile(getAgentCommission().getAgentProfile());
		try {
			riaBillingGroupPolicyModel = getAgreementInquiryMaintenanceService().getACRPolicies(billingGroupModel,
					getUserContext());
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				e.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
		}
	}

	/**
	 * Returns the JSF UI component for the RiaBillingGroupPolicyModel table.
	 * 
	 * @return the JSF UI component for the RiaBillingGroupPolicyModel table.
	 */
	@Override

	public CustomHtmlDataTable getRiaBillingGroupPolicyModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("riaBillingGroupPolicyModalDialogForm:RiaBillingGroupPolicyModel");
	}

	/**
	 * Inquires by radio button search all options
	 * 
	 * @return
	 * @throws BusinessObjectException
	 */
	public void searchOptionChanged(ValueChangeEvent event) {
		UIComponent component = event.getComponent();

		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}

		if (event.getNewValue().equals("A")) {
			// buildPolNumStatusMap();
			// riaBillingGroupPolicyModelTableModel.clear();
			// selectedPolicyRecordCount = 0l;
			// totalPolicyRecordCount = Long.valueOf(riaBillingGroupPolicyModel.size());
			policyNumber = "";
			buildRiaBillingGroupPolicyModelTableModelList(false);
		} else {
			buildPolNumStatusMap();
			// riaBillingGroupPolicyModelTableModel.clear();
			showSelectedPolicy();
		}
	}

	/**
	 * Returns the data model for the riaBillingGroupPolicyModel table.
	 * 
	 * @return the data model for the riaBillingGroupPolicyModel table.
	 */
	@Override
	public List getRiaBillingGroupPolicyModelTableModel() {

		if (riaBillingGroupPolicyModelTableModel != null) {
			selectedPolicyRecordCount = 0l;
			for (int i = 0; i < riaBillingGroupPolicyModelTableModel.size(); i++) {
				RiaBillingGroupPolicyModel model = (RiaBillingGroupPolicyModel) riaBillingGroupPolicyModelTableModel
						.get(i);
				if (polNumStatusMap.containsKey(model.getPolicyNumber().trim())) {
					// riaBillingGroupPolicyModelTableModel.add(addSelectedPolicyData(model));
					model.setPolicyInSelectedGroup(true);
					selectedPolicyRecordCount = selectedPolicyRecordCount + 1;
				} else {
					model.setPolicyInSelectedGroup(false);
				}
			}
			totalPolicyRecordCount = Long.valueOf(riaBillingGroupPolicyModelTableModel.size());
		} else {
			totalPolicyRecordCount = 0l;
			selectedPolicyRecordCount = 0l;
		}

		return riaBillingGroupPolicyModelTableModel;
	}

	private void buildRiaBillingGroupPolicyModelTableModelList(boolean build_on_display) {

		List valuesBO = getRiaBillingGroupPolicyModel();

		// Build a new list so sorting doesn't affect business object.
		riaBillingGroupPolicyModelTableModel = new ArrayList<RiaBillingGroupPolicyModel>();
		selectedPolicyRecordCount = 0l;
		for (int i = 0; i < valuesBO.size(); i++) {
			RiaBillingGroupPolicyModel model = (RiaBillingGroupPolicyModel) valuesBO.get(i);
			riaBillingGroupPolicyModelTableModel.add(buildNewRiaBillingGroupPolicyModel(model, build_on_display));
		}
		// Sort list
		riaBillingGroupPolicyModelSorter.sort(riaBillingGroupPolicyModelTableModel);
	}

	private RiaBillingGroupPolicyModel buildNewRiaBillingGroupPolicyModel(RiaBillingGroupPolicyModel model,
			boolean build_on_display) {

		RiaBillingGroupPolicyModel newModel = (RiaBillingGroupPolicyModel) getBean("riaBillingGroupPolicyModel");
		if (build_on_display) {
			if (policyAssociated) {
				newModel.setPolicyInSelectedGroup(model.isPolicyInSelectedGroup());
				if (model.isPolicyInSelectedGroup()) {
					selectedPolicyRecordCount = selectedPolicyRecordCount + 1;
					polNumStatusMap.put(model.getPolicyNumber().trim(), model.getPolicyStatus());
				} else {
					if (polNumStatusMap.containsKey(model.getPolicyNumber().trim()))
						polNumStatusMap.remove(model.getPolicyNumber().trim());
				}
			} else {
				if (polNumStatusMap == null)
					polNumStatusMap = new HashMap<String, String>();

				if (getRiaBillingGroupModelSelectedObject() != null
						&& model.getGroupNum() == getRiaBillingGroupModelSelectedObject().getGroupNum()) {
					selectedPolicyRecordCount = selectedPolicyRecordCount + 1;
					model.setPolicyInSelectedGroup(true);
					newModel.setPolicyInSelectedGroup(true);
					polNumStatusMap.put(model.getPolicyNumber().trim(), model.getPolicyStatus());
				} else {
					model.setPolicyInSelectedGroup(false);
					newModel.setPolicyInSelectedGroup(false);
					if (polNumStatusMap.containsKey(model.getPolicyNumber().trim()))
						polNumStatusMap.remove(model.getPolicyNumber().trim());
				}
			}
		} else {
			if (polNumStatusMap.containsKey(model.getPolicyNumber().trim())) {
				selectedPolicyRecordCount = selectedPolicyRecordCount + 1;
				newModel.setPolicyInSelectedGroup(true);
			} else
				newModel.setPolicyInSelectedGroup(false);
		}

		newModel.setGroupNum(model.getGroupNum());
		newModel.setPolicyNumber(model.getPolicyNumber());
		newModel.setPolicyStatus(model.getPolicyStatus());
		newModel.setGroupName(model.getGroupName());
		newModel.setRiaBillingFrequency(model.getRiaBillingFrequency());

		return newModel;
	}

	private void showSelectedPolicy() {
		Iterator<RiaBillingGroupPolicyModel> iter = riaBillingGroupPolicyModelTableModel.iterator();
		while (iter.hasNext()) {
			RiaBillingGroupPolicyModel model = iter.next();
			if (!model.isPolicyInSelectedGroup()) {
				polNumStatusMap.remove(model.getPolicyNumber().trim());
				iter.remove();
			} else {
				polNumStatusMap.put(model.getPolicyNumber().trim(), model.getPolicyStatus());
			}
		}
	}

	public String searchPolicy() {

		getRiaBillingGroupPolicyModelTableComponent().setFirst(0);
		buildPolNumStatusMap();
		riaBillingGroupPolicyModelTableModel.clear();
		RiaBillingGroupPolicyModel searchedPolicyModel = null;
		selectedPolicyRecordCount = 0l;
		for (int i = 0; i < getRiaBillingGroupPolicyModel().size(); i++) {
			RiaBillingGroupPolicyModel model = (RiaBillingGroupPolicyModel) getRiaBillingGroupPolicyModel().get(i);
			boolean addInList = true;
			if (policyNumber != null && policyNumber.trim().length() > 0) {
				if (model.getPolicyNumber().trim().equals(policyNumber.trim().toUpperCase())) {
					addInList = false;
					searchedPolicyModel = model;
				}
			}

			if (addInList && polNumStatusMap.containsKey(model.getPolicyNumber().trim())) {
				riaBillingGroupPolicyModelTableModel.add(addSelectedPolicyData(model));
				selectedPolicyRecordCount = selectedPolicyRecordCount + 1;
			}

		} // End For loop
		if (policyNumber == null || policyNumber.trim().length() == 0) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("enter_pol_num"));
			return "";
		}
		if (searchedPolicyModel != null)
			riaBillingGroupPolicyModelTableModel.add(0, buildNewRiaBillingGroupPolicyModel(searchedPolicyModel, false));
		else
			FacesUtils.addErrorMessage(errorUtil.getMessage("pol_num_not_exist", policyNumber.trim().toUpperCase()));

		totalPolicyRecordCount = Long.valueOf(riaBillingGroupPolicyModelTableModel.size());

		return "";
	}

	private RiaBillingGroupPolicyModel addSelectedPolicyData(RiaBillingGroupPolicyModel model) {
		RiaBillingGroupPolicyModel newModel = (RiaBillingGroupPolicyModel) getBean("riaBillingGroupPolicyModel");
		newModel.setPolicyInSelectedGroup(true);
		newModel.setGroupNum(model.getGroupNum());
		newModel.setPolicyNumber(model.getPolicyNumber());
		newModel.setPolicyStatus(model.getPolicyStatus());
		newModel.setGroupName(model.getGroupName());
		newModel.setRiaBillingFrequency(model.getRiaBillingFrequency());
		return newModel;
	}

	private void unSelectAllPolicy() {
		for (int i = 0; i < riaBillingGroupPolicyModelTableModel.size(); i++) {
			RiaBillingGroupPolicyModel model = (RiaBillingGroupPolicyModel) riaBillingGroupPolicyModelTableModel.get(i);
			model.setPolicyInSelectedGroup(false);
		}
	}

	private void buildPolNumStatusMap() {
		polNumStatusMap.clear();
		for (int i = 0; i < riaBillingGroupPolicyModelTableModel.size(); i++) {
			RiaBillingGroupPolicyModel model = (RiaBillingGroupPolicyModel) riaBillingGroupPolicyModelTableModel.get(i);
			if (model.isPolicyInSelectedGroup())
				polNumStatusMap.put(model.getPolicyNumber().trim(), model.getPolicyStatus());
			else
				polNumStatusMap.remove(model.getPolicyNumber().trim());
		}
	}

	private void updateRiaBillingGroupPolicyList() {
		for (int i = 0; i < getRiaBillingGroupPolicyModel().size(); i++) {
			RiaBillingGroupPolicyModel model = (RiaBillingGroupPolicyModel) getRiaBillingGroupPolicyModel().get(i);
			if (polNumStatusMap.containsKey(model.getPolicyNumber().trim())) {
				// selectedPolicyRecordCount = selectedPolicyRecordCount + 1;
				model.setPolicyInSelectedGroup(true);
				policyExistInGroup = "Y";
			} else
				model.setPolicyInSelectedGroup(false);
		}
	}

	private void selectAllPolicies(boolean selectAll) {
		for (int i = 0; i < riaBillingGroupPolicyModelTableModel.size(); i++) {
			RiaBillingGroupPolicyModel model = (RiaBillingGroupPolicyModel) riaBillingGroupPolicyModelTableModel.get(i);
			if (selectAll) {
				model.setPolicyInSelectedGroup(true);
				if (!polNumStatusMap.containsKey(model.getPolicyNumber().trim()))
					polNumStatusMap.put(model.getPolicyNumber().trim(), model.getPolicyStatus());
			} else {
				model.setPolicyInSelectedGroup(false);
				if (polNumStatusMap.containsKey(model.getPolicyNumber().trim()))
					polNumStatusMap.remove(model.getPolicyNumber().trim());
			}

		}
		totalPolicyRecordCount = Long.valueOf(riaBillingGroupPolicyModelTableModel.size());
		if (selectAll)
			selectedPolicyRecordCount = totalPolicyRecordCount;
		else
			selectedPolicyRecordCount = 0l;
	}

	public String processSubmitBillingGroup() throws BusinessException {

		if (selectAllInd != null && (selectAllInd.equals("Y") || selectAllInd.equals("N"))) {
			selectAllPolicies(selectAllInd.equals("Y") ? true : false);
			return "";
		}

		// Submit function is called to save the state of selected checkbox
		if (selectedPolicyIndex != null && selectedPolicyIndex.trim().length() > 0) {
			int selectedPolicyRowIndex = Integer.valueOf(selectedPolicyIndex.trim());
			Integer currentPageIndex = getRiaBillingGroupPolicyModelTableComponent().getPage() - 1;
			selectedPolicyRowIndex = currentPageIndex + selectedPolicyRowIndex;

			RiaBillingGroupPolicyModel model = (RiaBillingGroupPolicyModel) riaBillingGroupPolicyModelTableModel
					.get(selectedPolicyRowIndex);

			if (policyChecked.equals("Y")) {
				model.setPolicyInSelectedGroup(true);
				polNumStatusMap.put(model.getPolicyNumber().trim(), " ");
			} else {
				model.setPolicyInSelectedGroup(false);
				polNumStatusMap.remove(model.getPolicyNumber().trim());
			}

			return "";
		}

		if (!validateBillingGroupData()) {
			return "";
		}
		if (billingPageOperation != null && billingPageOperation.equals("ADD")) {
			Integer newGroupNum = addRiaBillingGroup();
			if (policyAssociated)
				processSubmitAssociatedPolicy(newGroupNum);

		} else if (billingPageOperation != null && billingPageOperation.equals("UPDATE")) {
			if (getRiaBillingGroupModelSelectedObject() != null) {
				RiaBillingGroupModel model = getRiaBillingGroupModelSelectedObject();
				updateRiaBillingGroup(model.getGroupNum());
				if (policyAssociated)
					processSubmitAssociatedPolicy(model.getGroupNum());
				else {
					if (!getRiaBillingGroupModelSelectedObject().getRiaBillingFrequency()
							.equalsIgnoreCase(billingFrequency)) {
						List<OnlineMaintenanceHistoryModel> policyList = buildOnlineHistoryByFrequencyNumber(
								model.getGroupNum());
						if (policyList.size() > 0) {
							getAgreementInquiryMaintenanceService().addOnlineMaintenanceHistoryRecords(getUserContext(),
									policyList);
						}
					}
				}
			}

		}
		billingPageOperation = "";
		resetBillingGroupPage();
		FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
		return "";
	}

	private void populateAddRiaBillingGroupPolicyModel(RiaBillingGroupPolicyModel model,
			RiaBillingGroupPolicyModel addModel) {
		addModel.setPolicyNumber(model.getPolicyNumber());
		addModel.setPolicyStatus(model.getPolicyStatus());
	}

	private Integer addRiaBillingGroup() throws BusinessException {
		try {
			RiaBillingGroupModel billingGroupModel = (RiaBillingGroupModel) getBean("riaBillingGroupModel");
			billingGroupModel.setCompanyCode(getUserContext().getCompanyCode());
			Integer groupNum = getAgreementInquiryMaintenanceService()
					.getMaxGroupNumFromRiaBillingGroupByCompanyCode(getUserContext(), billingGroupModel).intValue();
			billingGroupModel.setGroupNum(groupNum + 1);
			billingGroupModel.setAgentId(agentId);
			billingGroupModel.setAgentProfile(getAgentCommission().getAgentProfile());
			billingGroupModel.setGroupName(groupName);
			billingGroupModel.setRiaBillingFrequency(billingFrequency);

			getAgreementInquiryMaintenanceService().addRiaBillingGroupRecord(getUserContext(), billingGroupModel);
			return groupNum + 1;
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				e.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
		}
		return -1;
	}

	private void updateRiaBillingGroup(Integer groupNum) throws BusinessException {
		try {
			RiaBillingGroupModel billingGroupModel = (RiaBillingGroupModel) getBean("riaBillingGroupModel");
			billingGroupModel.setCompanyCode(getUserContext().getCompanyCode());
			billingGroupModel.setGroupNum(groupNum);
			billingGroupModel.setGroupName(groupName);
			billingGroupModel.setRiaBillingFrequency(billingFrequency);

			getAgreementInquiryMaintenanceService().updateRiaBillingGroupRecordByCompCodeGroupNum(getUserContext(),
					billingGroupModel);
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				e.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
		}
	}

	private void deleteRiaBillingGroup(Integer groupNum) throws BusinessException {
		try {
			RiaBillingGroupModel billingGroupModel = (RiaBillingGroupModel) getBean("riaBillingGroupModel");
			billingGroupModel.setCompanyCode(getUserContext().getCompanyCode());
			billingGroupModel.setGroupNum(groupNum);
			getAgreementInquiryMaintenanceService().deleteRiaBillingGroupRecordByCompCodeGroupNum(getUserContext(),
					billingGroupModel);
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				e.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
		}
	}

	private void deleteSelectedGroupPolicyData(Integer groupNum) throws BusinessException {
		try {
			RiaBillingGroupPolicyModel billingGroupPolicyModel = (RiaBillingGroupPolicyModel) getBean(
					"riaBillingGroupPolicyModel");
			billingGroupPolicyModel.setCompanyCode(getUserContext().getCompanyCode());
			billingGroupPolicyModel.setGroupNum(groupNum);
			getAgreementInquiryMaintenanceService()
					.deleteRiaBillingGroupPolicyRecordsByCompCodeGroupNum(getUserContext(), billingGroupPolicyModel);
			// deleteSelectedGroupPolicyDataFromHistory(deletePolicyList);
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				e.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
		}
	}

	private boolean validateBillingGroupData() throws BusinessObjectException {

		// Check for duplicate billing frequency
		boolean duplicateBillFreq = false;
		if (riaBillingGroupModel != null && riaBillingGroupModel.size() > 0) {
			for (int i = 0; i < riaBillingGroupModel.size(); i++) {

				if (billingPageOperation != null && billingPageOperation.equals("UPDATE")
						&& i == Integer.parseInt(parseSelectedTableRowIds(getRiaBillingGroupModelSelectedRows())))
					continue;

				RiaBillingGroupModel model = (RiaBillingGroupModel) riaBillingGroupModel.get(i);
				if (model.getRiaBillingFrequency().equals(billingFrequency)) {
					duplicateBillFreq = true;
					break;
				}
			}
		}
		if (duplicateBillFreq)
			FacesUtils.addErrorMessage(errorUtil.getMessage("duplicate_bill_freq"));

		if (FacesUtils.hasErrorMessages())
			return false;

		return true;
	}
	
	private List<OnlineMaintenanceHistoryModel> buildOnlineHistoryByFrequencyNumber(Integer groupNum) 
			throws DataAccessException, BusinessException {
		List<RiaBillingGroupPolicyModel> existPolicyRecord = new ArrayList<RiaBillingGroupPolicyModel>();
		RiaBillingGroupPolicyModel policyModel = (RiaBillingGroupPolicyModel) getBean("riaBillingGroupPolicyModel");
		policyModel.setCompanyCode(getUserContext().getCompanyCode());
		policyModel.setGroupNum(groupNum);
		existPolicyRecord = getAgreementInquiryMaintenanceService().getPoliciesListFromRiaBillingPolicy(policyModel,
				getUserContext());
		List<OnlineMaintenanceHistoryModel> onlineHistoryList = new ArrayList<OnlineMaintenanceHistoryModel>();
		if (existPolicyRecord.size() > 0) {
			for (RiaBillingGroupPolicyModel existPolicy : existPolicyRecord) {
				OnlineMaintenanceHistoryModel onlineHistory = (OnlineMaintenanceHistoryModel) getBean(
						"onlineMaintenanceHistoryModel");
				onlineHistory.setFieldLabel(billingFrequency);
				onlineHistory.setNewData(billingFrequency);
				onlineHistory.setOldData(getRiaBillingGroupModelSelectedObject().getRiaBillingFrequency());
				onlineHistory.setHistRecType("RBCHG");
				onlineHistory.setPolicyNumber(DAOUtils.getJustifiedString(existPolicy.getPolicyNumber().trim(), 15));
				onlineHistory.setCompanyCode(getUserContext().getCompanyCode());
				onlineHistory.setAgentId(agentId);
				onlineHistory.setAgentProfile(getAgentCommission().getAgentProfile());
				onlineHistory.setHierarchyLevel(
						Long.valueOf(getAgentCommission().getAgentCommissionAgentCommissionData().getHierarchyLevel())
								.toString());
				onlineHistory.setStatCompanyCode("");
				onlineHistory.setOriginatorCode(getUserContext().getUserId().toUpperCase());
				onlineHistory.setProcessedDte(new Date(System.currentTimeMillis()));
				onlineHistory.setTimeStamp(new Timestamp(System.currentTimeMillis()));
				// }

				onlineHistoryList.add(onlineHistory);
			}
		}
		return onlineHistoryList;
	}

	private void processSubmitAssociatedPolicy(Integer groupNum) throws DataAccessException, BusinessException {

		List<RiaBillingGroupPolicyModel> existPolicyRecord = new ArrayList<RiaBillingGroupPolicyModel>();
		List<String> allPolicies = new ArrayList<String>();
		List<RiaBillingGroupPolicyModel> policiesList = new ArrayList<RiaBillingGroupPolicyModel>();
		policiesList = getAgreementInquiryMaintenanceService().getPoliciesList(getUserContext());
		for (RiaBillingGroupPolicyModel policy : policiesList) {
			allPolicies.add(DAOUtils.getJustifiedString(policy.getPolicyNumber().trim(), 15));
		}
		if (billingPageOperation != null && billingPageOperation.equals("UPDATE")) {
			RiaBillingGroupPolicyModel policyModel = (RiaBillingGroupPolicyModel) getBean("riaBillingGroupPolicyModel");
			policyModel.setCompanyCode(getUserContext().getCompanyCode());
			policyModel.setGroupNum(groupNum);
			existPolicyRecord = getAgreementInquiryMaintenanceService().getPoliciesListFromRiaBillingPolicy(policyModel,
					getUserContext());
			deleteSelectedGroupPolicyData(groupNum);
		}

		List<RiaBillingGroupPolicyModel> addPolicyList = new ArrayList<RiaBillingGroupPolicyModel>();
		List<OnlineMaintenanceHistoryModel> addOnlineHistoryList = new ArrayList<OnlineMaintenanceHistoryModel>();
		List<OnlineMaintenanceHistoryModel> modifiedPolicyList = new ArrayList<OnlineMaintenanceHistoryModel>();
		// Delete Policies associated with any other group as a policy could be
		// associated with only one Group at a time.
		List<RiaBillingGroupPolicyModel> deletePolicyList = new ArrayList<RiaBillingGroupPolicyModel>();

		for (int i = 0; i < getRiaBillingGroupPolicyModel().size(); i++) {
			RiaBillingGroupPolicyModel addBillingGroupPolicyModel = (RiaBillingGroupPolicyModel) getBean(
					"riaBillingGroupPolicyModel");
			RiaBillingGroupPolicyModel deleteBillingGroupPolicyModel = (RiaBillingGroupPolicyModel) getBean(
					"riaBillingGroupPolicyModel");
			RiaBillingGroupPolicyModel model = (RiaBillingGroupPolicyModel) getRiaBillingGroupPolicyModel().get(i);

			if (model.isPolicyInSelectedGroup()) {
				addBillingGroupPolicyModel.setCompanyCode(getUserContext().getCompanyCode());
				addBillingGroupPolicyModel.setGroupNum(groupNum);
				populateAddRiaBillingGroupPolicyModel(model, addBillingGroupPolicyModel);
				addPolicyList.add(addBillingGroupPolicyModel);

				if (model.getGroupNum() != null && model.getGroupNum() > 0 && groupNum != model.getGroupNum()) {
					deleteBillingGroupPolicyModel.setCompanyCode(getUserContext().getCompanyCode());
					deleteBillingGroupPolicyModel.setGroupNum(model.getGroupNum());
					deleteBillingGroupPolicyModel.setPolicyNumber(model.getPolicyNumber());
					deletePolicyList.add(deleteBillingGroupPolicyModel);
				}
			}
		}

		// Delete those Policies, if any, which are associated with any other groups
		// belongs to the selected Agent Id and Profile.
		if (deletePolicyList.size() > 0) {
			getAgreementInquiryMaintenanceService()
					.deleteRiaBillingGroupPolicyRecordsByCompCodeGroupNumPolicyNum(getUserContext(), deletePolicyList);
		}

		// Add Policy Records
		if (addPolicyList.size() > 0) {
			getAgreementInquiryMaintenanceService().addRiaBillingGroupPolicyRecords(getUserContext(), addPolicyList);
		}

		// Add Online History Records
		addOnlineHistoryList = addOnlineMaintenanceHistoryRecord(addPolicyList, existPolicyRecord);
		if (billingPageOperation != null && billingPageOperation.equals("UPDATE")) {
			for (int i = 0; addOnlineHistoryList.size() > i; i++) {
				for (int j = 0; existPolicyRecord.size() > j; j++) {
					if (addOnlineHistoryList.get(i).getPolicyNumber().trim()
							.equalsIgnoreCase(existPolicyRecord.get(j).getPolicyNumber().trim())
							&& (addOnlineHistoryList.get(i).getFieldLabel().equalsIgnoreCase(
									getRiaBillingGroupModelSelectedObject().getRiaBillingFrequency()))) {
						addOnlineHistoryList.remove(i);
					}
				}
			}
			for (OnlineMaintenanceHistoryModel list : addOnlineHistoryList) {
				if (allPolicies.contains(DAOUtils.getJustifiedString(list.getPolicyNumber().trim(), 15)))
					list.setHistRecType("RBCHG");

				modifiedPolicyList.add(list);
			}
			modifiedPolicyList.addAll(updateHistoryRecords(addPolicyList, existPolicyRecord));
			if (modifiedPolicyList.size() > 0) {
				getAgreementInquiryMaintenanceService().addOnlineMaintenanceHistoryRecords(getUserContext(),
						modifiedPolicyList);
			}
		} else {
			for (OnlineMaintenanceHistoryModel list : addOnlineHistoryList) {
				if (allPolicies.contains(DAOUtils.getJustifiedString(list.getPolicyNumber().trim(), 15)))
					list.setHistRecType("RBCHG");

				modifiedPolicyList.add(list);
			}
			if (modifiedPolicyList.size() > 0) {
				getAgreementInquiryMaintenanceService().addOnlineMaintenanceHistoryRecords(getUserContext(),
						modifiedPolicyList);
			}
		}
	}

	public String processDeleteBillingGroup() throws BusinessException {
		if (getRiaBillingGroupModelSelectedObject() != null) {
			RiaBillingGroupModel model = getRiaBillingGroupModelSelectedObject();
			//deleteSelectedGroupPolicyDataFromHistory(model);
			deleteSelectedGroupPoliciesFromHistory(model);
			deleteSelectedGroupPolicyData(model.getGroupNum());
			deleteRiaBillingGroup(model.getGroupNum());
			billingPageOperation = "";
			resetBillingGroupPage();
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
		}

		return "";
	}

	public String processCancelBillingGroup() {
		billingPageOperation = "";
		resetBillingGroupPage();

		SecureHtmlInputText component = (SecureHtmlInputText) FacesUtils.getViewComponent("mainform:groupName");
		if (component != null) {
			component.setValue("");
			component.updateModel(FacesContext.getCurrentInstance());
		}
		SecureHtmlSelectOneMenu selectOneMenuComponent = (SecureHtmlSelectOneMenu) FacesUtils
				.getViewComponent("mainform:billingFrequency");
		if (selectOneMenuComponent != null) {
			selectOneMenuComponent.setValue("");
			selectOneMenuComponent.updateModel(FacesContext.getCurrentInstance());
		}
		HtmlInputHidden hiddenComponent = (HtmlInputHidden) FacesUtils
				.getViewComponent("mainform:billingPageOperation");
		if (hiddenComponent != null) {
			hiddenComponent.setValue("");
			hiddenComponent.updateModel(FacesContext.getCurrentInstance());
		}
		SecureHtmlInputText textComponent = (SecureHtmlInputText) FacesUtils
				.getViewComponent("mainform:RiaBillingGroupModel_SelectedRows");
		if (textComponent != null) {
			textComponent.setValue("");
			textComponent.updateModel(FacesContext.getCurrentInstance());
		}

		return "riaBillingGrp";
	}

	private List<OnlineMaintenanceHistoryModel> addOnlineMaintenanceHistoryRecord(
			List<RiaBillingGroupPolicyModel> riaPolicyList, List<RiaBillingGroupPolicyModel> existPolicyRecord)
			throws BusinessException {

		List<OnlineMaintenanceHistoryModel> onlineHistoryRecords = new ArrayList<OnlineMaintenanceHistoryModel>();
		List<String> policyNumbers = new ArrayList<String>();
		for (int i = 0; existPolicyRecord.size() > i; i++) {
			policyNumbers.add(DAOUtils.getJustifiedString(existPolicyRecord.get(i).getPolicyNumber().trim(), 15));
		}
		try {
			RiaBillingGroupModel billingGroupModel = (RiaBillingGroupModel) getBean("riaBillingGroupModel");
			billingGroupModel.setCompanyCode(getUserContext().getCompanyCode());
			if (riaPolicyList.size() != 0) {
				for (RiaBillingGroupPolicyModel policyRecord : riaPolicyList) {
					OnlineMaintenanceHistoryModel onlineHistory = (OnlineMaintenanceHistoryModel) getBean(
							"onlineMaintenanceHistoryModel");
					if (billingPageOperation != null && billingPageOperation.equals("UPDATE")) {
						RiaBillingGroupModel model = getRiaBillingGroupModelSelectedObject();
						onlineHistory.setFieldLabel(billingFrequency);
						onlineHistory.setNewData(billingFrequency);
						onlineHistory.setOldData(model.getRiaBillingFrequency());
						onlineHistory.setHistRecType("RBADD");
						onlineHistory.setPolicyNumber(
								DAOUtils.getJustifiedString(policyRecord.getPolicyNumber().trim(), 15));
						for (int i = 0; existPolicyRecord.size() > i; i++) {
							if (policyRecord.getPolicyNumber().trim()
									.equalsIgnoreCase(existPolicyRecord.get(i).getPolicyNumber().trim())
									&& (!model.getRiaBillingFrequency().equalsIgnoreCase(billingFrequency))) {
								onlineHistory.setHistRecType("RBCHG");
								onlineHistory.setPolicyNumber(DAOUtils
										.getJustifiedString(existPolicyRecord.get(i).getPolicyNumber().trim(), 15));
							} else if (riaPolicyList.isEmpty()
									&& (!model.getRiaBillingFrequency().equalsIgnoreCase(billingFrequency))) {
								onlineHistory.setHistRecType("RBCHG");
								onlineHistory.setPolicyNumber(DAOUtils
										.getJustifiedString(existPolicyRecord.get(i).getPolicyNumber().trim(), 15));

							}
						}

					} else {
						onlineHistory.setFieldLabel(billingFrequency);
						onlineHistory.setNewData(billingFrequency);
						onlineHistory.setOldData("");
						onlineHistory.setHistRecType("RBADD");
						onlineHistory.setPolicyNumber(
								DAOUtils.getJustifiedString(policyRecord.getPolicyNumber().trim(), 15));
					}
					onlineHistory.setCompanyCode(policyRecord.getCompanyCode());
					onlineHistory.setAgentId(agentId);
					onlineHistory.setAgentProfile(getAgentCommission().getAgentProfile());
					onlineHistory.setHierarchyLevel(Long
							.valueOf(getAgentCommission().getAgentCommissionAgentCommissionData().getHierarchyLevel())
							.toString());
					onlineHistory.setStatCompanyCode("");
					onlineHistory.setOriginatorCode(getUserContext().getUserId().toUpperCase());
					onlineHistory.setProcessedDte(new Date(System.currentTimeMillis()));
					onlineHistory.setTimeStamp(new Timestamp(System.currentTimeMillis()));

					onlineHistoryRecords.add(onlineHistory);
				}
			}
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				e.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
		}
		return onlineHistoryRecords;
	}
	
	private List<OnlineMaintenanceHistoryModel> updateHistoryRecords(List<RiaBillingGroupPolicyModel> newPolicyList, 
			List<RiaBillingGroupPolicyModel> existingPolicyList) {
		List<String> policyNumbers = new ArrayList<String>();
		for (int i = 0; newPolicyList.size() > i; i++) {
			policyNumbers.add(newPolicyList.get(i).getPolicyNumber());
		}
		List<OnlineMaintenanceHistoryModel> onlineHistoryList = new ArrayList<OnlineMaintenanceHistoryModel>();
		for (RiaBillingGroupPolicyModel existPolicy : existingPolicyList) {
			if (policyNumbers.size() > 0) {
				if (!policyNumbers.contains(DAOUtils.getJustifiedString(existPolicy.getPolicyNumber().trim(), 15))) {
					OnlineMaintenanceHistoryModel onlineHistory = (OnlineMaintenanceHistoryModel) getBean(
							"onlineMaintenanceHistoryModel");

					onlineHistory.setFieldLabel(billingFrequency);
					onlineHistory.setNewData(billingFrequency);
					onlineHistory.setOldData(getRiaBillingGroupModelSelectedObject().getRiaBillingFrequency());

					onlineHistory.setHistRecType("RBDEL");
					onlineHistory
							.setPolicyNumber(DAOUtils.getJustifiedString(existPolicy.getPolicyNumber().trim(), 15));

					onlineHistory.setCompanyCode(getUserContext().getCompanyCode());
					onlineHistory.setAgentId(agentId);
					onlineHistory.setAgentProfile(getAgentCommission().getAgentProfile());
					onlineHistory.setHierarchyLevel(Long
							.valueOf(getAgentCommission().getAgentCommissionAgentCommissionData().getHierarchyLevel())
							.toString());
					onlineHistory.setStatCompanyCode("");
					onlineHistory.setOriginatorCode(getUserContext().getUserId().toUpperCase());
					onlineHistory.setProcessedDte(new Date(System.currentTimeMillis()));
					onlineHistory.setTimeStamp(new Timestamp(System.currentTimeMillis()));

					onlineHistoryList.add(onlineHistory);

				}
			} else {
				OnlineMaintenanceHistoryModel onlineHistory = (OnlineMaintenanceHistoryModel) getBean(
						"onlineMaintenanceHistoryModel");

				onlineHistory.setFieldLabel(billingFrequency);
				onlineHistory.setNewData(billingFrequency);
				onlineHistory.setOldData(getRiaBillingGroupModelSelectedObject().getRiaBillingFrequency());

				onlineHistory.setHistRecType("RBDEL");
				onlineHistory.setPolicyNumber(DAOUtils.getJustifiedString(existPolicy.getPolicyNumber().trim(), 15));

				onlineHistory.setCompanyCode(getUserContext().getCompanyCode());
				onlineHistory.setAgentId(agentId);
				onlineHistory.setAgentProfile(getAgentCommission().getAgentProfile());
				onlineHistory.setHierarchyLevel(
						Long.valueOf(getAgentCommission().getAgentCommissionAgentCommissionData().getHierarchyLevel())
								.toString());
				onlineHistory.setStatCompanyCode("");
				onlineHistory.setOriginatorCode(getUserContext().getUserId().toUpperCase());
				onlineHistory.setProcessedDte(new Date(System.currentTimeMillis()));
				onlineHistory.setTimeStamp(new Timestamp(System.currentTimeMillis()));

				onlineHistoryList.add(onlineHistory);

			}
		}
		return onlineHistoryList;

	}

	private void deleteSelectedGroupPoliciesFromHistory(RiaBillingGroupModel model) 
			throws BusinessException {
		List<RiaBillingGroupPolicyModel> existPolicyRecord = new ArrayList<RiaBillingGroupPolicyModel>();
		List<OnlineMaintenanceHistoryModel> historyRecordList = new ArrayList<OnlineMaintenanceHistoryModel>();
		RiaBillingGroupPolicyModel policyModel = (RiaBillingGroupPolicyModel) getBean("riaBillingGroupPolicyModel");
		policyModel.setCompanyCode(getUserContext().getCompanyCode());
		policyModel.setGroupNum(model.getGroupNum());
		existPolicyRecord = getAgreementInquiryMaintenanceService().getPoliciesListFromRiaBillingPolicy(policyModel,
				getUserContext());
		try {
			for (RiaBillingGroupPolicyModel policyRecord : existPolicyRecord) {
				OnlineMaintenanceHistoryModel onlineMaintenanceHistoryModel = (OnlineMaintenanceHistoryModel) getBean(
						"onlineMaintenanceHistoryModel");
				onlineMaintenanceHistoryModel.setCompanyCode(getUserContext().getCompanyCode());
				onlineMaintenanceHistoryModel
						.setPolicyNumber(DAOUtils.getJustifiedString(policyRecord.getPolicyNumber().trim(), 15));
				onlineMaintenanceHistoryModel.setFieldLabel(billingFrequency);
				onlineMaintenanceHistoryModel.setNewData(billingFrequency);
				onlineMaintenanceHistoryModel.setOldData(model.getRiaBillingFrequency());
				onlineMaintenanceHistoryModel.setHistRecType("RBDEL");
				onlineMaintenanceHistoryModel.setAgentId(agentId);
				onlineMaintenanceHistoryModel.setAgentProfile(getAgentCommission().getAgentProfile());
				onlineMaintenanceHistoryModel.setHierarchyLevel(
						Long.valueOf(getAgentCommission().getAgentCommissionAgentCommissionData().getHierarchyLevel())
								.toString());
				onlineMaintenanceHistoryModel.setStatCompanyCode("");
				onlineMaintenanceHistoryModel.setOriginatorCode(getUserContext().getUserId().toUpperCase());
				onlineMaintenanceHistoryModel.setProcessedDte(new Date(System.currentTimeMillis()));
				onlineMaintenanceHistoryModel.setTimeStamp(new Timestamp(System.currentTimeMillis()));
				historyRecordList.add(onlineMaintenanceHistoryModel);
			}
			getAgreementInquiryMaintenanceService().addOnlineMaintenanceHistoryRecords(getUserContext(),
					historyRecordList);
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				e.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
		}
	}
	
	private List<RiaBillingGroupPolicyModel> getPolicyListByGroupNum(Integer groupNum) 
			throws DataAccessException, BusinessException{
		RiaBillingGroupPolicyModel policyModelData = (RiaBillingGroupPolicyModel) getBean("riaBillingGroupPolicyModel");
		policyModelData.setCompanyCode(getUserContext().getCompanyCode());
		policyModelData.setGroupNum(groupNum);
		List<RiaBillingGroupPolicyModel> existPolicyRecord = getAgreementInquiryMaintenanceService().getPoliciesListFromRiaBillingPolicy(policyModelData,
				getUserContext());
		return existPolicyRecord;
	}
}
