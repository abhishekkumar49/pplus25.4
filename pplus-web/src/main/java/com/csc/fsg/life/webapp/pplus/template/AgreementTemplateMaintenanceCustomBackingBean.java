package com.csc.fsg.life.webapp.pplus.template;

import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.util.ArrayList;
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

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.PhaseId;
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
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.common.util.NumberHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AcrModel;
import com.csc.fsg.life.pplus.arch.bo.AddrModel;
import com.csc.fsg.life.pplus.arch.bo.AprAprPfContractAcrAddrModel;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.CascadingErrorRecord;
import com.csc.fsg.life.pplus.arch.bo.FlexCompSchemaData;
import com.csc.fsg.life.pplus.arch.bo.Flexible_compensation_percentModel;
import com.csc.fsg.life.pplus.arch.bo.Flexible_compensation_schemaModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.ProductGroupingSchemaData;
import com.csc.fsg.life.pplus.arch.bo.SchemaCellData;
import com.csc.fsg.life.pplus.arch.bo.SchemaColumnData;
import com.csc.fsg.life.pplus.arch.bo.TobtoModel;
import com.csc.fsg.life.pplus.arch.bo.TobwoModel;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.AgentCommissionTemplate;
import com.csc.fsg.life.pplus.producer.bo.AgentCommissionTemplateFlexCompData;
import com.csc.fsg.life.pplus.producer.bo.AgentCommissionTemplatePlanTableOverrideData;
import com.csc.fsg.life.pplus.producer.bo.AgentCommissionTemplateUpdate;
import com.csc.fsg.life.pplus.producer.bo.AgentCommissionTemplateUpdateAgentData;
import com.csc.fsg.life.pplus.producer.bo.AgentCommissionTemplateUpdateFlexCompData;
import com.csc.fsg.life.pplus.producer.bo.AgentCommissionTemplateUpdatePlanTableOverrideData;
import com.csc.fsg.life.pplus.producer.bo.AgentCommissionTemplates;
import com.csc.fsg.life.pplus.producer.bo.AgentCommissionTemplatesAcrData;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplate;
import com.csc.fsg.life.pplus.producer.bo.CommissionHierarchyIndex;
import com.csc.fsg.life.pplus.producer.bo.CommissionHierarchyIndexCommHierIndex;
import com.csc.fsg.life.pplus.producer.copyobject.AgentCommissionTemplateCopyObject;
import com.csc.fsg.life.pplus.producer.copyobject.AgentCommissionTemplateUpdateCopyObject;
import com.csc.fsg.life.pplus.template.bo.ContractsTemplate;
import com.csc.fsg.life.pplus.template.bo.ContractsTemplateContracts;
import com.csc.fsg.life.pplus.template.bo.TemplateErrorRecords;
import com.csc.fsg.life.pplus.template.bo.TemplateErrorRecordsErrorDataArea;
import com.csc.fsg.life.webapp.util.CustomHtmlDataTable;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;

/* Modifications :PP1402-58, PP1402-68, ENH1146B, T0202, T0199 ,ENH1290, PPLUSDEV-7078, PPLSDEV-7129, PPLUSDEV-7144, 
 * 				  PPLUSDEV-7195, PPLUSDEV-7614, PPLUSDEV-7724, PPLUSDEV-8004, PPLUSDEV-7639, T0241 */

public class AgreementTemplateMaintenanceCustomBackingBean extends AgreementTemplateMaintenanceBackingBean {

	private String agentId;
	ContractsTemplate contractInq;
	Date oldTermDate;
	AgentCommissionTemplatePlanTableOverrideData agentCommissionTemplatePlanTableOverrideDataLocal;

	private FacesErrorUtil errorUtil = null;
	private List<AddrModel> addrData;
	public static final String ADD_UPDATE = "ADDUPDATE";
	public static final String ADD_SCHEMA = "ADDSCHEMA";
	public static final String UPDATE_SCHEMA = "UPDATESCHEMA";
	public static final String REMOVE_OPERATION = "REMOVE";
	public static final String REFRESH_OPERATION = "REFRESH";
	public static final String ATTACH_FLEX_COMP_SCHEMA_DATA = "ATTACH_FLEX_COMP_SCHEMA_DATA";
	public static final String REQUEST_PARAM_KEY_PARTIAL_EVENT = "jakarta.faces.partial.event";
	public static final String TEMP_SCHEMA_GROUP = "0";
	public static final String COLUMN_TYPE_DOUBLE = "Double";
	private List<TobwoModel> tobwoModels;
	private List<SelectItem> schemaGroupOptions = new ArrayList<SelectItem>();
	private Date terminationDate;
	private String supAgentId;
	private String supAgentProfile;
	private boolean doesSuperiorAgentExist;
	private String templateName;
	private AgentCommissionTemplate agentCommissionTemplateOld;

	private static final String CONTINUE_SUBMIT = "CS";
	private static final String DISPLAY_FILTER_PAGE = "FP";
	private static final String SHOW_PARENT_PAGE = "SPP";
	private String methodIdentifier = null;
	private String companyCode;
	private AgentCommissionTemplateUpdate agentCommissionTemplateUpdateObj;
	private TemplateErrorRecords templateErrorRecords;
	Long totalNoOfRecords;
	boolean isCascadeFlexCompDataAllowed = false;
	public String agentTemplateIndexContractType;
	/**
	 * Default constructor.
	 */
	public AgreementTemplateMaintenanceCustomBackingBean() {
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.template.AgreementTemplateMaintenanceCustom");
	}

	public void init() throws BusinessException {
		super.init();
		AgentTemplate p = ((PPlusUserContext) getUserContext()).getCurrentAgentTemplate();
		agentId = p.getAgentId();
		templateName = p.getCorporateName();
		companyCode = p.getCompanyCode();
		if (operation == null)
			setOperation("INQUIRY");

		if (getOperation().equalsIgnoreCase("INQUIRY")) {
			FacesUtils.removeSessionAttribute(ATTACH_FLEX_COMP_SCHEMA_DATA);
			fetchAgentCommissionTemplates();
		}

	}

	public String fetchAgentCommissionTemplates() throws BusinessObjectException {
		// delegate to business service for fetch processing
		try {
			ServiceParam param = buildServiceParam();

			InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());

			inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(agentId, 10));

			if (agentCommissionTemplates == null) {
				agentCommissionTemplates = (AgentCommissionTemplates) getAgreementTemplateMaintenanceService().inquire(param, inquiryRequest);
				contractInq = (ContractsTemplate) getAgreementTemplateMaintenanceService().inquireContracts(param, inquiryRequest);
			}

		} catch (BusinessException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			return "failure";
		} catch (Exception e) {
			e.printStackTrace();

			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addErrorMessage(message);
			return "failure";
		} finally {
			if (agentCommissionTemplates == null) {
				agentCommissionTemplates = (AgentCommissionTemplates) getBean("agentCommissionTemplates");
				agentCommissionTemplates.init(getUserContext());
				contractInq = (ContractsTemplate) getBean("contractInq");
				contractInq.init(getUserContext());
			}
			if (agentCommissionTemplate == null) {
				agentCommissionTemplate = (AgentCommissionTemplate) getBean("agentCommissionTemplate");
				agentCommissionTemplate.init(getUserContext());
			}
		}
		return "success";
	}

	/**
	 * Value Change Event for the Row clicked by user.
	 */
	public void agentCommissionTemplatesAcrDataSelectedRowChanged(ValueChangeEvent event)
			throws ServiceManagerException, BusinessException {
		if (event.getNewValue() != null && !event.getNewValue().toString().equals("")) {
			UIComponent component = event.getComponent();
			if (component instanceof UIInput) {
				UIInput input = (UIInput) component;
				input.updateModel(FacesContext.getCurrentInstance());
			}

			setOperation("UPDATE");
			setFlexCompDataChanged("N");
			if (getAgentCommissionTemplatesAcrDataSelectedObject() != null) {

				fetchAgentCommissionTemplate(getAgentCommissionTemplatesAcrDataSelectedObject());
				agentTemplateIndexContractType = getAgentCommissionTemplatesAcrDataSelectedObject().getContractTypeCode();
				cacheAgentTemplateData();
			}
			/*if (event.getNewValue() == "") {
				setAgentCommissionTemplatesAcrDataSelectedRows(String.valueOf(event.getOldValue()));
			}*/
			setDetailFields(getAgentCommissionTemplatesAcrDataSelectedObject());
			if (FacesUtils.getSessionAttribute(ATTACH_FLEX_COMP_SCHEMA_DATA) != null)
				FacesUtils.removeSessionAttribute(ATTACH_FLEX_COMP_SCHEMA_DATA);

			FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
					.handleNavigation(FacesContext.getCurrentInstance(), null, "AgreementTemplateMaintenance");

			FacesContext.getCurrentInstance().renderResponse();
		}
	}

	private String fetchAgentCommissionTemplate(
			AgentCommissionTemplatesAcrData agentCommissionTemplatesAcrDataSelectedObject) {
		try {
			ServiceParam param = buildServiceParam();

			InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
			inquiryRequest.setAgentId(agentId);
			inquiryRequest.setAgentProfile(agentCommissionTemplatesAcrDataSelectedObject.getAgentProfile());
			inquiryRequest.setPplusTermDate(agentCommissionTemplatesAcrDataSelectedObject.getTerminationDate());
			// inquiryRequest.setPayeeTaxId(agentCommissionsAcrArea.getpayeeTaxId);

			agentCommissionTemplate = (AgentCommissionTemplate) getAgreementTemplateMaintenanceService()
					.inquireAgentCommissionTemplate(param, inquiryRequest);

			if (agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getSkipCalculationsInd().equalsIgnoreCase("Y"))
				setSkipCalculationsInd(true);
			else if (agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getSkipCalculationsInd().equalsIgnoreCase("N"))
				setSkipCalculationsInd(false);

			setOperation("UPDATE");
			oldTermDate = agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getTerminationDate();
			if (oldTermDate == null) {
				oldTermDate = DateHelper.parseDate9s("99999999", "yyyyMMdd");
			}

		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			return "failure";
		} catch (Exception e) {
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
			return "failure";
		}
		return "success";
	}

	/**
	 * Set the values of the Row clicked by user in the detail fields.
	 * 
	 * @throws BusinessObjectException
	 */
	public void setDetailFields(AgentCommissionTemplatesAcrData agentCommissionTemplatesAcrData)
			throws BusinessObjectException {
		if (agentCommissionTemplatesAcrData != null) {
			if (agentCommissionTemplatesAcrData.getTemplateSupPro().equalsIgnoreCase("***"))
				setTemplateInd(true);
			else
				setTemplateInd(false);
			if (agentCommissionTemplatesAcrData.getReferralFeeInd().equalsIgnoreCase("Y"))
				setReferralFeeInd(true);
			else
				setReferralFeeInd(false);
			if (agentCommissionTemplatesAcrData.getExpenseAllowanceInd().equalsIgnoreCase("Y"))
				setExpenseAllowanceInd(true);
			else
				setExpenseAllowanceInd(false);
			if (agentCommissionTemplatesAcrData.getServiceFeeInd().equalsIgnoreCase("Y"))
				setServiceFeeInd(true);
			else
				setServiceFeeInd(false);
			if (agentCommissionTemplatesAcrData.getNetCommissionInd().equalsIgnoreCase("Y"))
				setNetCommissionInd(true);
			else
				setNetCommissionInd(false);
		}
	}

	private void cacheAgentTemplateData() throws BusinessException {

		agentCommissionTemplateOld = new AgentCommissionTemplateCopyObject();

		agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData()
				.setAgentId(agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getAgentId());
		agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().setAddressPointerInd(
				agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getAddressPointerInd());
		agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().setAdvancePlanCode(
				agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getAdvancePlanCode());
		agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().setAgentProfile(
				agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getAgentProfile());
		agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().setAgentTermStatus(
				agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getAgentTermStatus());
		agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().setBdBranchNum(
				agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getBdBranchNum());
		agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().setBrokerDealerNum(
				agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getBrokerDealerNum());
		agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().setCompanyCode(
				agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getCompanyCode());
		agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().setContractTypeCode(
				agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getContractTypeCode());
		agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().setDartEffectiveDate(
				agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getDartEffectiveDate());
		agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().setDartTerminDate(
				agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getDartTerminDate());
		agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().setDistTableId(
				agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getDistTableId());
		agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().setEffectiveDate(
				agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getEffectiveDate());
		agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().setExpenseAllowanceInd(
				agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getExpenseAllowanceInd());
		agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData()
				.setFicaInd(agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getFicaInd());
		agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().setHierarchyLevel(
				agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getHierarchyLevel());
		agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().setHouseAccount(
				agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getHouseAccount());
		agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().setInitialCreateTimestamp(
				agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getInitialCreateTimestamp());
		agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().setLastChangeDate(
				agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getLastChangeDate());
		agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().setLastChangeOperator(
				agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getLastChangeOperator());
		agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().setNetCommEligibilityDate(
				agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getNetCommEligibilityDate());
		agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().setNetCommissionInd(
				agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getNetCommissionInd());
		agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData()
				.setOsjInd(agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getOsjInd());
		agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().setOtherBdCode(
				agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getOtherBdCode());
		agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().setPositionTypeInd(
				agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getPositionTypeInd());
		agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().setPositionTypeIndNum(
				agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getPositionTypeIndNum());
		agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().setReferralFeeInd(
				agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getReferralFeeInd());
		agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().setRegionNumber(
				agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getRegionNumber());
		agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().setReversionCode(
				agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getReversionCode());
		agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().setRevertAgentId(
				agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getRevertAgentId());
		agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().setRevertAgentPro(
				agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getRevertAgentPro());
		agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().setRevertLevel(
				agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getRevertLevel());
		agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData()
				.setRoleType(agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getRoleType());
		agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().setServiceDate(
				agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getServiceDate());
		agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().setServiceFeeInd(
				agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getServiceFeeInd());
		agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().setSkipCalculationsInd(
				agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getSkipCalculationsInd());
		agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData()
				.setTemplateId(agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getTemplateId());
		agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().setTemplateInd(
				agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getTemplateInd());
		agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().setTemplateSupId(
				agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getTemplateSupId());
		agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().setTemplateSupPro(
				agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getTemplateSupPro());
		agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().setTerminationDate(
				agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getTerminationDate());
		agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().setTerminationReason(
				agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getTerminationReason());
		agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().setTerminationReason(
				agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getTerminationReason());
		agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData()
				.setTimeStamp(agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getTimeStamp());
		agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().setTranslNumber(
				agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getTranslNumber());
		agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData()
				.setUserArea1(agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getUserArea1());
		agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData()
				.setUserArea2(agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getUserArea2());
		agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().setWaccIndicator(
				agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getWaccIndicator());
	}

	public String processSubmit() throws BusinessObjectException {
		boolean isRevAgtTemplateEditValid = true;
		boolean isRevAgtEditValid = true;
		boolean isSupAgtEffDateEditValid = true;
		try {
			isSupAgtEffDateEditValid = isSupAgtEffDateEditValid();

			if (!isSupAgtEffDateEditValid) {
				FacesUtils.addErrorMessage("supagtefftemplate", errorUtil.getMessage("C921"));
				return "failure";
			}
			isRevAgtTemplateEditValid = isRevAgtTemplateEditValid();

			if (!isRevAgtTemplateEditValid) {
				FacesUtils.addErrorMessage("revertagentcannotbetemplate", errorUtil.getMessage("C919"));
				return "failure";
			}
			isRevAgtEditValid = isRevAgtEditValid();

			if (!isRevAgtEditValid) {
				FacesUtils.addErrorMessage("revertagentnotexist", errorUtil.getMessage("C920"));
				return "failure";
			}
			if (currentPage != null && currentPage.equalsIgnoreCase("ProducerFilter")) {
				try {
					buildSelectedAgreementList();
					agentCommissionTemplateUpdateObj.setCascadeInd("S");
					return updateAgreementTemplateData(buildServiceParam());
				} catch (BusinessObjectException e) {
					e.printStackTrace();
					FacesUtils.addErrorMessages(e);
					saveMessages();
					return "failure";
				}
			} else if (operation != null && operation.equalsIgnoreCase(CONTINUE_SUBMIT)) {
				operation = null;
				return updateAgreementTemplateData(buildServiceParam());
			} else if (operation != null && operation.equals(DISPLAY_FILTER_PAGE)) {
				operation = null;
				currentPage = "ProducerFilter";
				return "AgreementProducerFilter";
			} else if (operation != null && operation.equals(SHOW_PARENT_PAGE)) {
				operation = null;
				setFieldChangeInd(false);
				FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
				FacesUtils.resetManagedBean("AgreementTemplateMaintenanceBackingBean");
				return "AgreementTemplateMaintenance";
			}

			if (agentCommissionTemplateUpdateObj == null) {
				agentCommissionTemplateUpdateObj = (AgentCommissionTemplateUpdateCopyObject) getBean("agentCommissionTemplateUpdate");
				agentCommissionTemplateUpdateObj.init(getUserContext());
			}
			if (validate().equalsIgnoreCase("success")) {
				buildUpdateObjectBeforeSubmit();
				agentCommissionTemplateUpdateObj.setLastChangeDate(new Date(System.currentTimeMillis()));
				agentCommissionTemplateUpdateObj.setLastChangeOperator(getUserContext().getUserId());
				agentCommissionTemplateUpdateObj.getAgentCommissionTemplateUpdateAgentCommissionData()
						.setLastChangeDate(new Date(System.currentTimeMillis()));
				agentCommissionTemplateUpdateObj.getAgentCommissionTemplateUpdateAgentCommissionData()
						.setLastChangeOperator(getUserContext().getUserId());
				agentCommissionTemplateUpdateObj.getAgentCommissionTemplateUpdateAgentCommissionData()
						.setTemplateInd("Y");
				agentCommissionTemplateUpdateObj.getAgentCommissionTemplateUpdateAgentCommissionData()
						.setAgentId(DAOUtils.getJustifiedString(agentId.trim(), 10).toUpperCase());
				agentCommissionTemplateUpdateObj.getAgentCommissionTemplateUpdateAgentCommissionData()
						.setCompanyCode(getUserContext().getCompanyCode());
				agentCommissionTemplateUpdateObj.getAgentCommissionTemplateUpdateAgentCommissionData().setAgentProfile(
						getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getAgentProfile());
				// Begin - Rel 8.2 SPR# 157 08/04/2008 - VA
				agentCommissionTemplateUpdateObj.getAgentCommissionTemplateUpdateAgentCommissionData()
						.setTemplateSupId(DAOUtils.getJustifiedString(getAgentCommissionTemplate()
								.getAgentCommissionTemplateAgentCommissionData().getTemplateSupId(), 10));
				// End - Rel 8.2 SPR# 157 08/04/2008 - VA
				agentCommissionTemplateUpdateObj.setAgentId(DAOUtils.getJustifiedString(agentId.trim(), 10).toUpperCase());
				agentCommissionTemplateUpdateObj.setCompanyCode(getUserContext().getCompanyCode());
				agentCommissionTemplateUpdateObj.setAgentProfile(
						getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getAgentProfile());
				agentCommissionTemplateUpdateObj.setLastChangeDate(new Date(System.currentTimeMillis()));
				agentCommissionTemplateUpdateObj.setLastChangeOperator(getUserContext().getUserId());
				agentCommissionTemplateUpdateObj.setSuperiorAgentId(
						agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getTemplateSupId());
				agentCommissionTemplateUpdateObj.setSuperiorAgentProfile(
						agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getTemplateSupPro());
				FacesUtils.setSessionAttribute(ATTACH_FLEX_COMP_SCHEMA_DATA, productGroupingSchemaData);
				if (FacesUtils.getSessionAttribute(ATTACH_FLEX_COMP_SCHEMA_DATA) != null){
					try {
						saveFlexCompData((List) FacesUtils.getSessionAttribute(ATTACH_FLEX_COMP_SCHEMA_DATA));
						if (getOperation().equalsIgnoreCase("UPDATE")) {
							if (!agentCommissionTemplateUpdateObj.getAgentCommissionTemplateUpdateFlexCompData()
									.isEmpty()) {
								if (agentCommissionTemplateUpdateObj.getAgentCommissionTemplateUpdateFlexCompData()
										.size() > 0 && isCascadeFlexCompDataAllowed == true)
									agentCommissionTemplateUpdateObj.setFlexCompInd("Y");

								else if (!agentCommissionTemplateOld.getAgentCommissionTemplateFlexCompData().isEmpty()
										&& !agentCommissionTemplateUpdateObj
												.getAgentCommissionTemplateUpdateFlexCompData().isEmpty()
										&& isCascadeFlexCompDataAllowed == false
										&& agentCommissionTemplateUpdateObj
												.getAgentCommissionTemplateUpdateAgentCommissionData()
												.getContractTypeCode().contains("FLX"))
									agentCommissionTemplateUpdateObj.setFlexCompInd("N");

								else if (agentCommissionTemplateOld.getAgentCommissionTemplateFlexCompData().isEmpty()
										&& !agentCommissionTemplateUpdateObj
												.getAgentCommissionTemplateUpdateFlexCompData().isEmpty()
										&& isCascadeFlexCompDataAllowed == false
										&& (!agentTemplateIndexContractType
												.equalsIgnoreCase(agentCommissionTemplateUpdateObj
														.getAgentCommissionTemplateUpdateAgentCommissionData()
														.getContractTypeCode())))
									agentCommissionTemplateUpdateObj.setFlexCompInd("Y");
								else
									agentCommissionTemplateUpdateObj.setFlexCompInd("N");

							} else if (agentCommissionTemplateUpdateObj.getAgentCommissionTemplateUpdateFlexCompData()
									.isEmpty()) {
								if (!agentCommissionTemplateOld.getAgentCommissionTemplateFlexCompData().isEmpty()
										&& agentCommissionTemplateUpdateObj
												.getAgentCommissionTemplateUpdateFlexCompData().isEmpty())
									agentCommissionTemplateUpdateObj.setFlexCompInd("Y");
								else
									agentCommissionTemplateUpdateObj.setFlexCompInd("N");

							}
						}

						else if (getOperation().equalsIgnoreCase("ADD")) {
							if ( agentCommissionTemplateOld.getAgentCommissionTemplateFlexCompData().isEmpty() && !agentCommissionTemplateUpdateObj
									.getAgentCommissionTemplateUpdateFlexCompData().isEmpty()) {
								agentCommissionTemplateUpdateObj.setFlexCompInd("Y");
							} else
								agentCommissionTemplateUpdateObj.setFlexCompInd("N");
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
				}

				if (getAgentCommissionTemplatesAcrDataSelectedObject() != null) { // update
					methodIdentifier = "UPDATE";
					processDetailForUpdateAgreement();
					if (isCascadingAllowed() || isCascadeFlexCompDataAllowed == true) {
						this.isCascadingDialogVisible = true;
						setCascadingEffDate(null);
						setCascadingAction(SelectHelper.getDefaultValue(getUserContext(), "Cascadechanges"));
						setCascadingChangeType(SelectHelper.getDefaultValue(getUserContext(), "cascaderadiobutton"));
						setProductGroupingSchemaDataSelectedRows("");
						isCascadeFlexCompDataAllowed = false;
						return "";
					} else {
						updateAgreementTemplateData(buildServiceParam());
						FacesUtils.resetManagedBean("AgreementTemplateMaintenanceBackingBean");
					}
				} else { // add
					agentCommissionTemplateUpdateObj.getAgentCommissionTemplateUpdateAgentCommissionData().setAgentId(agentId);
					agentCommissionTemplateUpdateObj.getAgentCommissionTemplateUpdateAgentCommissionData().setCompanyCode(getUserContext().getCompanyCode());
					processDetailForAddAgreement();
					methodIdentifier = "ADD";
					this.isCascadingDialogVisible = true;
					cascadingChangeType = "";
					setProductGroupingSchemaDataSelectedRows("");
					return "";
				}
			}
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
				return "failure";
			} else {
				e.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
				return "failure";
			}
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			return "failure";
		}
		return "AgreementTemplateMaintenance";
	}

	private void buildSelectedAgreementList() throws BusinessObjectException {
		agentCommissionTemplateUpdateObj.getAgentCommissionTemplateUpdateAgentData().clear();
		for (int i = 0; i < aprAprPfContractAcrAddrModel.size(); i++) {
			AprAprPfContractAcrAddrModel model = (AprAprPfContractAcrAddrModel) aprAprPfContractAcrAddrModel.get(i);
			if (model.isProducerSelected()) {
				AgentCommissionTemplateUpdateAgentData selectedAgent = agentCommissionTemplateUpdateObj.createAgentCommissionTemplateUpdateAgentData();
				selectedAgent.setSelcAgentId(DAOUtils.getJustifiedString(model.getProducerId().trim(), 10).toUpperCase());
				agentCommissionTemplateUpdateObj.getAgentCommissionTemplateUpdateAgentData().add(selectedAgent);
			}
		}
	}

	private AgentCommissionTemplateUpdate buildUpdateObjectBeforeSubmit() throws BusinessObjectException {

		List<Method> getterMethods = null;
		try {
			getterMethods = getSourceClassGetterMethods(agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData());
		} catch (Exception e) {
			e.printStackTrace();
		}

		if (getterMethods != null && getterMethods.size() > 0) {
			for (Method method : getterMethods) {
				try {
					String propertyName = method.getName().replace("get", "");
					Class retType = method.getReturnType();
					Object valueReturned = method.invoke(agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData(), null);
					Method setterMethod = getDestinationObjectSetterMethod(propertyName,
							agentCommissionTemplateUpdateObj.getAgentCommissionTemplateUpdateAgentCommissionData(), retType);
					setterMethod.invoke(agentCommissionTemplateUpdateObj.getAgentCommissionTemplateUpdateAgentCommissionData(), valueReturned);
				} catch (Exception ex) {
					// ByPass any exception
				}
			}
		}
		if (agentCommissionTemplate.getAgentCommissionTemplatePlanTableOverrideData().size() > 0) {
			for (int i = 0; i < agentCommissionTemplate.getAgentCommissionTemplatePlanTableOverrideData().size(); i++) {
				AgentCommissionTemplateUpdatePlanTableOverrideData agentCommissionTemplateUpdatePlanTableOverrideData = agentCommissionTemplateUpdateObj
						.createAgentCommissionTemplateUpdatePlanTableOverrideData();
				agentCommissionTemplateUpdatePlanTableOverrideData.setCoveragePlanCode(agentCommissionTemplate
						.getAgentCommissionTemplatePlanTableOverrideData().get(i).getCoveragePlanCode());
				agentCommissionTemplateUpdatePlanTableOverrideData.setProductCode(agentCommissionTemplate
						.getAgentCommissionTemplatePlanTableOverrideData().get(i).getProductCode());
				agentCommissionTemplateUpdatePlanTableOverrideData.setCommissionRateOverride(agentCommissionTemplate
						.getAgentCommissionTemplatePlanTableOverrideData().get(i).getCommissionRateOverride());
				agentCommissionTemplateUpdatePlanTableOverrideData.setTableEntryOverride(agentCommissionTemplate
						.getAgentCommissionTemplatePlanTableOverrideData().get(i).getTableEntryOverride());
				if (agentCommissionTemplateUpdatePlanTableOverrideData.getCommissionRateOverride() > 0.0){
					agentCommissionTemplateUpdatePlanTableOverrideData.setOverrideIndicator("R");
				}
				if(!agentCommissionTemplateUpdatePlanTableOverrideData.getTableEntryOverride().equalsIgnoreCase("")){
					agentCommissionTemplateUpdatePlanTableOverrideData.setOverrideIndicator("T");
				}
				agentCommissionTemplateUpdateObj.getAgentCommissionTemplateUpdatePlanTableOverrideData()
						.add(agentCommissionTemplateUpdatePlanTableOverrideData);
				
				}
			}
		

		agentCommissionTemplateUpdateObj.setCascadeInd("D");
		return agentCommissionTemplateUpdateObj;
	}

	private List<Method> getSourceClassGetterMethods(Object sourceObject)
			throws NoSuchMethodException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
		Method[] allMethods = sourceObject.getClass().getMethods();
		List<Method> getterMethods = new ArrayList<Method>();
		for (Method m : allMethods) {
			if (m.getName().startsWith("get")) {
				getterMethods.add(m);
			}
		}
		return getterMethods;
	}

	private Method getDestinationObjectSetterMethod(String propertyName, Object destObject, Class parameterType)
			throws NoSuchMethodException {
		// Build setter method name
		StringBuffer buf = new StringBuffer("set");
		buf.append(Character.toUpperCase(propertyName.charAt(0)));
		buf.append(propertyName.substring(1));
		String setterMethodName = buf.toString();

		// Get a reference to the setter method
		return destObject.getClass().getMethod(setterMethodName, parameterType);
	}

	private boolean isSupAgtEffDateEditValid() throws DataAccessException, BusinessException {
		if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getTemplateSupId() != null
				&& getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getTemplateSupId().length() > 0
				&& getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getTemplateSupPro() != null
				&& getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getTemplateSupPro().trim().length() > 0
				&& getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getEffectiveDate() != null) {
			AcrModel acrModel = (AcrModel) getBean("acrModel");
			acrModel.setAgentId(DAOUtils.getJustifiedString(getAgentCommissionTemplate()
					.getAgentCommissionTemplateAgentCommissionData().getTemplateSupId().trim().toUpperCase(), 10));
			acrModel.setAgentProfile(getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getTemplateSupPro().trim());
			acrModel.setCompanyCode(getUserContext().getCompanyCode());
			List<AcrModel> model = getAgreementTemplateMaintenanceService().selectEffDateFromACR(acrModel, getUserContext());
			if (model != null && model.size() != 0) {
				for (AcrModel tempAcrModel : model) {
					if (tempAcrModel.getEffectiveDte() != null) {
						if ((tempAcrModel.getEffectiveDte()
								.equals(getAgentCommissionTemplate()
										.getAgentCommissionTemplateAgentCommissionData().getEffectiveDate()))
								|| (tempAcrModel.getEffectiveDte().before(getAgentCommissionTemplate()
										.getAgentCommissionTemplateAgentCommissionData().getEffectiveDate()))) {
							break;	
						}
						
						if (tempAcrModel.getEffectiveDte().after(getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getEffectiveDate())) {
							return false;
						}
					}
				}
			}
		}
		return true;
	}

	private boolean isRevAgtEditValid() throws DataAccessException, BusinessException {
		if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getRevertAgentId() != null
				&& getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getRevertAgentId().length() > 0
				&& getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getRevertAgentPro() != null
				&& getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getRevertAgentPro().trim().length() > 0) {
			AcrModel acrModel = (AcrModel) getBean("acrModel");
			acrModel.setAgentId(DAOUtils.getJustifiedString(getAgentCommissionTemplate()
					.getAgentCommissionTemplateAgentCommissionData().getRevertAgentId().trim().toUpperCase(), 10));
			acrModel.setAgentProfile(getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getRevertAgentPro().trim());
			acrModel.setCompanyCode(getUserContext().getCompanyCode());
			List<AcrModel> model = getAgreementTemplateMaintenanceService().selectAgentProfileAndAgentIdFromACR(acrModel, getUserContext());
			if (model == null || model.size() == 0) {
				return false;
			}
		}
		return true;
	}

	private boolean isRevAgtTemplateEditValid() throws DataAccessException, BusinessException {
		if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getRevertAgentId() != null
				&& getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getRevertAgentId().length() > 0
				&& getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getRevertAgentPro() != null
				&& getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getRevertAgentPro().trim().length() > 0) {
			AcrModel acrModel = (AcrModel) getBean("acrModel");
			acrModel.setAgentId(DAOUtils.getJustifiedString(getAgentCommissionTemplate()
					.getAgentCommissionTemplateAgentCommissionData().getRevertAgentId().trim().toUpperCase(), 10));
			acrModel.setAgentProfile(getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getRevertAgentPro().trim());
			acrModel.setCompanyCode(getUserContext().getCompanyCode());
			List<AcrModel> model = getAgreementTemplateMaintenanceService().selectAgentProfileAndIdFromACR(acrModel, getUserContext());
			if (model != null && model.size() != 0) {
				return false;
			}
		}
		return true;
	}

	private String validate() throws BusinessObjectException {
		getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData()
				.setAgentId(DAOUtils.getJustifiedString(getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getAgentId(), 10));
		// Validation for Agent Profile field
		if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getAgentProfile() == null
				|| getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getAgentProfile().trim().length() == 0) {
			FacesUtils.addErrorMessage("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataAgentProfile",
					errorUtil.getMessage("no_prof"));
		}
		// Validation to Prepend 0's for Agent Profile Length less than 3
		else if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getAgentProfile().trim().length() > 0
				&& getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getAgentProfile().trim().length() < 3) {
			if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getAgentProfile().trim().length() == 1)
				getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData()
						.setAgentProfile("00" + getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getAgentProfile().trim());
			else
				getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData()
						.setAgentProfile("0" + getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getAgentProfile().trim());
		}

		// Begin ** SPR 156 ** 8/4/2008 ** Rel 8.02
		// Validation for Contract Type
		if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getContractTypeCode().trim().length() == 0) {
			FacesUtils.addErrorMessage("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataContractTypeCode",
					errorUtil.getMessage("no_contract"));
		}
		// End ** SPR 156 ** 8/4/2008 ** Rel 8.02

		// Begin ** SPR 158 ** 8/4/2008 ** Rel 8.02
		// Validation for Service Date
		if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getServiceDate() == null) {
			FacesUtils.addErrorMessage("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataServiceDate",
					errorUtil.getMessage("invalid_ser_dte"));
		}
		// End ** SPR 158 ** 8/4/2008 ** Rel 8.02

		if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getEffectiveDate() == null) {
			FacesUtils.addErrorMessage("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataEffectiveDate",
					errorUtil.getMessage("invalid_eff_dte"));
		}

		// Validation for Agent Hierarchy Level
		// *** Begin ***abansal21 *** 2/15/2010 *** changed the upper limit to 98
		if ((getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getHierarchyLevel() < 1)
				|| (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getHierarchyLevel() > 98)) {
			FacesUtils.addErrorMessage("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataHierarchyLevel",
					errorUtil.getMessage("invalid_lvl"));
		}
		// *** End ***abansal21 *** 2/15/2010 *** changed the upper limit to 98

		// Validation for Agent superior ID
		if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getTemplateSupId() == null
				|| getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getTemplateSupId().trim().length() == 0) {
			FacesUtils.addErrorMessage("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataTemplateSupId",
					errorUtil.getMessage("no_sup_prod_id"));
		}

		// Validation for Agent superior ID
		if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getTemplateSupPro() == null
				|| getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getTemplateSupPro().trim().length() == 0) {
			FacesUtils.addErrorMessage("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataTemplateSupPro",
					errorUtil.getMessage("no_prof"));
		}

		// Validation to Prepend 0's for Superior Agent Profile Length less than 3
		if (getAgentCommissionTemplate().getSuperiorAgentProfile().trim().length() > 0
				&& getAgentCommissionTemplate().getSuperiorAgentProfile().trim().length() < 3) {
			if (getAgentCommissionTemplate().getSuperiorAgentProfile().trim().length() == 1)
				getAgentCommissionTemplate().setSuperiorAgentProfile("00" + getAgentCommissionTemplate().getSuperiorAgentProfile());
			else
				getAgentCommissionTemplate().setSuperiorAgentProfile("0" + getAgentCommissionTemplate().getSuperiorAgentProfile());
		}

		// Validation for Net commission eligibility Date field
		if (getNetCommissionInd()) {
			if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getNetCommEligibilityDate() == null) {
				FacesUtils.addErrorMessage("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataNetCommEligibilityDate",
						errorUtil.getMessage("C479"));
			}
		}

		if (getNetCommissionInd()) {
			if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getNetCommEligibilityDate() != null
					&& getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getEffectiveDate() != null) {
				if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData()
						.getNetCommEligibilityDate().before(getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getEffectiveDate())) {
					FacesUtils.addErrorMessage("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataNetCommEligibilityDate",
							errorUtil.getMessage("net_comm_elig_dte_lt_eff_dte"));
				}
			}
		}

		// Validation for termination Date
		if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getTerminationDate() != null
				&& getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getEffectiveDate() != null) {
			if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getTerminationDate()
					.compareTo(getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getEffectiveDate()) <= 0) {
				FacesUtils.addErrorMessage("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataEffectiveDate",
						errorUtil.getMessage("term_dte_lt_eff_dte"));
			}

			// Validation for termination reason
			if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getTerminationReason() != null) {
				if (!validUpdateRecord())
					return "failure";
			} else if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getTerminationReason().trim().length() == 0) {
				FacesUtils.addErrorMessage("Please Enter a Termination Reason");
			}

			if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getTerminationReason().equalsIgnoreCase("M1")
					|| getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getTerminationReason().equalsIgnoreCase("M1")
					|| getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getTerminationReason().equalsIgnoreCase("ST")) {
				FacesUtils.addErrorMessage("You cannot enter a system generated reason");
			}
		} else {

			if (!getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getTerminationReason().equals("")) {
				FacesUtils.addErrorMessage("Please enter the Termination Date");
			}
		}

		// Checking Access Effective Date must be lesser than Access Termination
		// Date
		if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getDartEffectiveDate() == null) {
			if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getDartTerminDate() != null) {
				FacesUtils.addErrorMessage("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataDartEffectiveDate",
						errorUtil.getMessage("no_term_dte"));
			}
		} else {
			if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getDartTerminDate() != null
					&& getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getDartEffectiveDate() != null) {
				if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getDartTerminDate()
						.before(getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getDartEffectiveDate())) {
					FacesUtils.addErrorMessage("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataDartEffectiveDate",
							errorUtil.getMessage("acc_term_dte_lt_acc_eff_dteAccess"));
				}
			}
		}

		if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getEffectiveDate() != null) {
			try {
				if (getEffectiveDate().equalsIgnoreCase("failure"))
					FacesUtils.addErrorMessage(errorUtil.getMessage("temp_eff_dt_less_thn_apr"));
			} catch (DataAccessException | BusinessException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

		}

		if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getContractTypeCode() != null) {
			boolean contractTypeExists = false;
			boolean hierarchyLevelExists = false;
			String contractType = getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getContractTypeCode();
			if (contractType.contains("FLX"))
				contractTypeExists = true;
			int hierarchyLevel = getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getHierarchyLevel().intValue();
			if (hierarchyLevel == 1)
				hierarchyLevelExists = true;
			if (contractTypeExists == true && hierarchyLevelExists == true) {
				if (!getTemplateInd()) {
					try {
						initializeFlexCompSchemaModalDialog();
					} catch (BusinessException e) {
						e.printStackTrace();
						FacesUtils.addErrorMessages(e);
					} catch (ParseException e) {
						e.printStackTrace();
					}
					if (productGroupingSchemaData == null || productGroupingSchemaData.size() == 0) {
						FacesUtils.addErrorMessage(errorUtil.getMessage("no_flex_comp_data"));
					}
				}
			}
		}

		if (getTemplateInd()) {
			if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getReversionCode().equalsIgnoreCase("N")
					|| getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getReversionCode().equalsIgnoreCase("L")) {
				FacesUtils.addErrorMessage("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataReversionCode",
						errorUtil.getMessage("no_rev_sel"));
			}
		} else {
			if (!FacesUtils.hasErrorMessages()) {
				try {
					List<AcrModel> activeAcr = fetchACRByProfile();
					if (activeAcr == null || activeAcr.size() == 0) {
						FacesUtils.addErrorMessage("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataTemplateSupPro",
								errorUtil.getMessage("invalid_superior_data"));
						return "failure";
					}
					if (activeAcr != null && activeAcr.size() != 0) {
						if (activeAcr.get(0).getHierarchyLevel() <= agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getHierarchyLevel())
							FacesUtils.addErrorMessage("agentCommissionAgentCommissionAgentCommissionDataHierarchyLevel",
									errorUtil.getMessage("C416"));
					}
				} catch (BusinessException e) {
					e.printStackTrace();
					FacesUtils.addErrorMessages(e);
					return "failure";
				}
			}

		}

		// Validation for Revert Level
		// Begin *** abansal21 *** increased the upperlimit from 20 to 98
		if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getReversionCode().equalsIgnoreCase("L")) {
			if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getRevertLevel() <= 0
					|| getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getRevertLevel() > 98) {
				FacesUtils.addErrorMessage("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataRevertLevel",
						errorUtil.getMessage("invalid_lvl_value"));
			}
		}
		// End *** abansal21 *** increased the upperlimit from 20 to 98

		// Validation for Duplicate Agent Profile

		if (getOperation().equalsIgnoreCase("ADD") && (getAgentCommissionTemplate()
				.getAgentCommissionTemplateAgentCommissionData().getAgentProfile() != null
				|| !getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getAgentProfile().trim().equals(""))) {
			if (agentCommissionTemplates.getAgentCommissionTemplatesAcrData().size() > 0) {
				for (int i = agentCommissionTemplates.getAgentCommissionTemplatesAcrData().size() - 1; i >= 0; i--) {
					AgentCommissionTemplatesAcrData agentCommissionTemplatesAcrData = agentCommissionTemplates
							.createAgentCommissionTemplatesAcrData();
					agentCommissionTemplatesAcrData = (AgentCommissionTemplatesAcrData) agentCommissionTemplates
							.getAgentCommissionTemplatesAcrData().get(i);
					if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getAgentProfile()
							.equalsIgnoreCase(agentCommissionTemplatesAcrData.getAgentProfile())) {
						FacesUtils.addErrorMessage("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataAgentProfile",
								errorUtil.getMessage("duplicate_prof"));
					}
				}
				// setOperation(null);
			}

		}

		getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData()
				.setAgentProfile(getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData()
						.getAgentProfile().toUpperCase());

		if (getOperation().equals("ADD") && getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getReversionCode() == null) {
			getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().setReversionCode(" ");
		}
		if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getRevertAgentId() == null) {
			getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().setRevertAgentId(" ");
		}
		if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getRevertAgentPro() == null) {
			getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().setRevertAgentPro(" ");
		}
		if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getOtherBdCode() == null) {
			getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().setOtherBdCode(" ");
		}
		if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getOsjInd() == null) {
			getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().setOsjInd(" ");
		}
		if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getBdBranchNum() == null) {
			getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().setBdBranchNum(" ");
		}
		if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getBrokerDealerNum() == null) {
			getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().setBrokerDealerNum(" ");
		}
		if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getTemplateId() == null) {
			getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().setTemplateId(" ");
		}
		if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getRevertLevel() == null) {
			getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().setRevertLevel(new Long(0));
		}
		if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData()
				.getNetCommEligibilityDate() == null) {
			getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().setNetCommEligibilityDate(
					getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getEffectiveDate());
		}
		if (FacesUtils.hasErrorMessages())
			return "failure";

		return "success";
	}
	
	public void processDetailForUpdateAgreement() throws BusinessObjectException {
		if (getSkipCalculationsInd()) {
			agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().setSkipCalculationsInd("Y");
			agentCommissionTemplateUpdateObj.getAgentCommissionTemplateUpdateAgentCommissionData()
			.setSkipCalculationsInd("Y");
		} else {
			agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().setSkipCalculationsInd("N");
			agentCommissionTemplateUpdateObj.getAgentCommissionTemplateUpdateAgentCommissionData()
			.setSkipCalculationsInd("N");
		}

		if (getReferralFeeInd()) {
			agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().setReferralFeeInd("Y");
			agentCommissionTemplateUpdateObj.getAgentCommissionTemplateUpdateAgentCommissionData().setReferralFeeInd("Y");
		} else {
			agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().setReferralFeeInd("N");
			agentCommissionTemplateUpdateObj.getAgentCommissionTemplateUpdateAgentCommissionData().setReferralFeeInd("N");
		}
		if (getExpenseAllowanceInd()) {
			agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().setExpenseAllowanceInd("Y");
			agentCommissionTemplateUpdateObj.getAgentCommissionTemplateUpdateAgentCommissionData().setExpenseAllowanceInd("Y");
		} else {
			agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().setExpenseAllowanceInd("N");
			agentCommissionTemplateUpdateObj.getAgentCommissionTemplateUpdateAgentCommissionData().setExpenseAllowanceInd("N");
		}
		if (getServiceFeeInd()) {
			agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().setServiceFeeInd("Y");
			agentCommissionTemplateUpdateObj.getAgentCommissionTemplateUpdateAgentCommissionData().setServiceFeeInd("Y");
		} else {
			agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().setServiceFeeInd("N");
			agentCommissionTemplateUpdateObj.getAgentCommissionTemplateUpdateAgentCommissionData().setServiceFeeInd("N");
		}
		if (getNetCommissionInd()) {
			agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().setNetCommissionInd("Y");
			agentCommissionTemplateUpdateObj.getAgentCommissionTemplateUpdateAgentCommissionData().setNetCommissionInd("Y");
		} else {
			agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().setNetCommissionInd("N");
			agentCommissionTemplateUpdateObj.getAgentCommissionTemplateUpdateAgentCommissionData().setNetCommissionInd("N");
		}
		
		if(agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().getPositionTypeInd().equalsIgnoreCase("00")){
			agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().setPositionTypeInd("");
		}
	}

	public void processDetailForAddAgreement() throws BusinessObjectException {

		if (getSkipCalculationsInd()) {
			agentCommissionTemplateUpdateObj.setSkipCalcCascInd("Y");
			agentCommissionTemplateUpdateObj.getAgentCommissionTemplateUpdateAgentCommissionData().setSkipCalculationsInd("Y");
			agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().setSkipCalculationsInd("Y");
		} else {
			agentCommissionTemplateUpdateObj.setSkipCalcCascInd("N");
			agentCommissionTemplateUpdateObj.getAgentCommissionTemplateUpdateAgentCommissionData().setSkipCalculationsInd("N");
			agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().setSkipCalculationsInd("N");
		}

		if (getReferralFeeInd()) {

			agentCommissionTemplateUpdateObj.setReferralFeeCascInd("Y");
			agentCommissionTemplateUpdateObj.getAgentCommissionTemplateUpdateAgentCommissionData().setReferralFeeInd("Y");
			agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().setReferralFeeInd("Y");
		} else {
			agentCommissionTemplateUpdateObj.setReferralFeeCascInd("N");
			agentCommissionTemplateUpdateObj.getAgentCommissionTemplateUpdateAgentCommissionData().setReferralFeeInd("N");
			agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().setReferralFeeInd("N");
		}
		if (getExpenseAllowanceInd()) {
			agentCommissionTemplateUpdateObj.setExpenseAllowCascInd("Y");
			agentCommissionTemplateUpdateObj.getAgentCommissionTemplateUpdateAgentCommissionData().setExpenseAllowanceInd("Y");
			agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().setExpenseAllowanceInd("Y");
		} else {
			agentCommissionTemplateUpdateObj.setExpenseAllowCascInd("N");
			agentCommissionTemplateUpdateObj.getAgentCommissionTemplateUpdateAgentCommissionData().setExpenseAllowanceInd("N");
			agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().setExpenseAllowanceInd("N");
		}
		if (getServiceFeeInd()) {
			agentCommissionTemplateUpdateObj.setServiceFeeCascInd("Y");
			agentCommissionTemplateUpdateObj.getAgentCommissionTemplateUpdateAgentCommissionData().setServiceFeeInd("Y");
			agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().setServiceFeeInd("Y");
		} else {
			agentCommissionTemplateUpdateObj.setServiceFeeCascInd("N");
			agentCommissionTemplateUpdateObj.getAgentCommissionTemplateUpdateAgentCommissionData().setServiceFeeInd("N");
			agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().setServiceFeeInd("N");
		}
		if (getNetCommissionInd()) {
			agentCommissionTemplateUpdateObj.setNetCommissionCascInd("Y");
			agentCommissionTemplateUpdateObj.getAgentCommissionTemplateUpdateAgentCommissionData().setNetCommissionInd("Y");
			agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().setNetCommissionInd("Y");
		} else {
			agentCommissionTemplateUpdateObj.setNetCommissionCascInd("N");
			agentCommissionTemplateUpdateObj.getAgentCommissionTemplateUpdateAgentCommissionData().setNetCommissionInd("N");
			agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().setNetCommissionInd("N");
		}
		if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getAdvancePlanCode() != null
				&& !getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getAdvancePlanCode().equalsIgnoreCase(""))
			agentCommissionTemplateUpdateObj.setAdvancePlanCodeInd("Y");
		else
			agentCommissionTemplateUpdateObj.setAdvancePlanCodeInd("N");

		if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getContractTypeCode() != null
				&& !getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getContractTypeCode().equalsIgnoreCase(""))
			agentCommissionTemplateUpdateObj.setContractTypeCodeInd("Y");
		else
			agentCommissionTemplateUpdateObj.setContractTypeCodeInd("N");
		if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getTemplateSupId() != null
				&& !getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getTemplateSupId().equalsIgnoreCase(""))
			agentCommissionTemplateUpdateObj.setTemplateSupIdInd("Y");
		else
			agentCommissionTemplateUpdateObj.setTemplateSupIdInd("N");
		if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getTemplateSupPro() != null
				&& !getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getTemplateSupPro().equalsIgnoreCase(""))
			agentCommissionTemplateUpdateObj.setTemplateSupProInd("Y");
		else
			agentCommissionTemplateUpdateObj.setTemplateSupProInd("N");
		if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getNetCommEligibilityDate() != null
				&& !getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getNetCommEligibilityDate().equals(""))
			agentCommissionTemplateUpdateObj.setNetCommEligDteInd("Y");
		else
			agentCommissionTemplateUpdateObj.setNetCommEligDteInd("N");

		if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getWaccIndicator() != null
				&& !getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getWaccIndicator().equalsIgnoreCase(""))
			agentCommissionTemplateUpdateObj.setWaccInd("Y");
		else
			agentCommissionTemplateUpdateObj.setWaccInd("N");

		if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getServiceDate() != null)
			agentCommissionTemplateUpdateObj.setServiceDateInd("Y");
		else
			agentCommissionTemplateUpdateObj.setServiceDateInd("N");

		if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getDartEffectiveDate() != null)
			agentCommissionTemplateUpdateObj.setDartEffectiveDteInd("Y");
		else
			agentCommissionTemplateUpdateObj.setDartEffectiveDteInd("N");

		if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getReversionCode() != null
				&& !getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getReversionCode().equalsIgnoreCase(""))
			agentCommissionTemplateUpdateObj.setReversionCodeInd("Y");
		else
			agentCommissionTemplateUpdateObj.setReversionCodeInd("N");

		if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getRevertLevel() != null
				&& getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getRevertLevel() != 0)
			agentCommissionTemplateUpdateObj.setRevertLevelInd("Y");
		else
			agentCommissionTemplateUpdateObj.setRevertLevelInd("N");

		if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getRevertAgentId() != null
				&& !getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getRevertAgentId().equalsIgnoreCase(""))
			agentCommissionTemplateUpdateObj.setRevertAgentIdInd("Y");
		else
			agentCommissionTemplateUpdateObj.setRevertAgentIdInd("N");

		if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getRevertAgentPro() != null
				&& !getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getRevertAgentPro().equalsIgnoreCase(""))
			agentCommissionTemplateUpdateObj.setRevertAgentProInd("Y");
		else
			agentCommissionTemplateUpdateObj.setRevertAgentProInd("N");

		if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getPositionTypeInd() != null
				&& !getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getPositionTypeInd().equalsIgnoreCase(""))
			agentCommissionTemplateUpdateObj.setPositionTypeCascInd("Y");
		else
			agentCommissionTemplateUpdateObj.setPositionTypeCascInd("N");

		if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getUserArea1() != null
				&& !getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getUserArea1().equalsIgnoreCase(""))
			agentCommissionTemplateUpdateObj.setUserArea1Ind("Y");
		else
			agentCommissionTemplateUpdateObj.setUserArea1Ind("N");

		if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getUserArea2() != null
				&& !getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getUserArea2().equalsIgnoreCase(""))
			agentCommissionTemplateUpdateObj.setUserArea2Ind("Y");
		else
			agentCommissionTemplateUpdateObj.setUserArea2Ind("N");

		if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getDartTerminDate() != null)
			agentCommissionTemplateUpdateObj.setDartTerminDteInd("Y");
		else
			agentCommissionTemplateUpdateObj.setDartTerminDteInd("N");
	}

	public boolean add() {

		// delegate to business service for add processing
		try {
			ServiceParam param = buildServiceParam();

			agentCommissionTemplateUpdateObj.getAgentCommissionTemplateUpdateAgentCommissionData()
					.setTemplateSupId(DAOUtils.getJustifiedString(agentCommissionTemplateUpdateObj
							.getAgentCommissionTemplateUpdateAgentCommissionData().getTemplateSupId().trim(), 10).toUpperCase());

			if (agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getPositionTypeInd().equalsIgnoreCase("")) {
				agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().setPositionTypeInd("");
				agentCommissionTemplateUpdateObj.getAgentCommissionTemplateUpdateAgentCommissionData().setPositionTypeInd("");
			}
			
			if (getCascadingAction().equalsIgnoreCase("DONOT")) {
				getAgreementTemplateMaintenanceService().addTemplate(param, agentCommissionTemplateUpdateObj);
				// transaction processed successfully
				setFieldChangeInd(false);
				FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
				FacesUtils.resetManagedBean("AgreementTemplateMaintenanceBackingBean");
			} else if (getCascadingAction().equalsIgnoreCase("VIEW")
					|| getCascadingAction().equalsIgnoreCase("WITHOUTVIEW")) {
				templateErrorRecords = (TemplateErrorRecords) getAgreementTemplateMaintenanceService().addTemplate(param, agentCommissionTemplateUpdateObj);
			}

			if (templateErrorRecords != null) {
				this.isCascadingUpdateReportDialogVisible = true;
				cascadingErrorRecord.clear();
				setCurrentPage("");
				totalNoOfRecords = templateErrorRecords.getTotalCount() - templateErrorRecords.getTotalErrCount();
				setSuccessfulRecords(totalNoOfRecords);
				setSuccessfulRecordMessage(getSuccessfulRecords() + " " + "record(s) updated successfully");
				setTotalErrCount(templateErrorRecords.getTotalErrCount());
				setErrorRecordMessage(getTotalErrCount() + " " + "record(s) in error");
				if (getTotalErrCount() >= 01 && templateErrorRecords.getTemplateErrorRecordsErrorDataArea() != null) {
					for (int i = 0; i < templateErrorRecords.getTemplateErrorRecordsErrorDataArea().size(); i++) {
						CascadingErrorRecord errorRecord = (CascadingErrorRecord) getBean("cascadingErrorRecord");
						TemplateErrorRecordsErrorDataArea templateDataRecord = templateErrorRecords.getTemplateErrorRecordsErrorDataArea().get(i);
						errorRecord.setErrorMessage(templateDataRecord.getCompanyCode() + "-" + " "
								+ templateDataRecord.getAgentId() + " " + templateDataRecord.getErrorCode() + " "
								+ templateDataRecord.getErrorDescription());
						cascadingErrorRecord.add(errorRecord);
					}
				}
			}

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
	 * @return The JSF navigation ID to forward to. Returns 'failure' on error,
	 *         and 'success' on success.
	 */
	public boolean update() {

		// delegate to business service for update processing
		try {
			ServiceParam param = buildServiceParam();

			agentCommissionTemplateUpdateObj.getAgentCommissionTemplateUpdateAgentCommissionData()
					.setTemplateSupId(DAOUtils.getJustifiedString(agentCommissionTemplateUpdateObj
							.getAgentCommissionTemplateUpdateAgentCommissionData().getTemplateSupId().trim(), 10).toUpperCase());
	
			if(agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getPositionTypeInd().equalsIgnoreCase("")){
				agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().setPositionTypeInd("");
				agentCommissionTemplateUpdateObj.getAgentCommissionTemplateUpdateAgentCommissionData().setPositionTypeInd("");
			}
			
			if (getCascadingAction().equalsIgnoreCase("DONOT")) {
				getAgreementTemplateMaintenanceService().updateTemplate(param, agentCommissionTemplateUpdateObj);
				// transaction processed successfully
				setFieldChangeInd(false);
				FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
				FacesUtils.resetManagedBean("AgreementTemplateMaintenanceBackingBean");
			} else if (getCascadingAction().equalsIgnoreCase("VIEW")
					|| getCascadingAction().equalsIgnoreCase("WITHOUTVIEW")) {
				templateErrorRecords = (TemplateErrorRecords) getAgreementTemplateMaintenanceService().updateTemplate(param, agentCommissionTemplateUpdateObj);
		
			}

			if (templateErrorRecords != null) {
				this.isCascadingUpdateReportDialogVisible = true;
				cascadingErrorRecord.clear();
				// setCurrentPage("");
				totalNoOfRecords = templateErrorRecords.getTotalCount() - templateErrorRecords.getTotalErrCount();
				setSuccessfulRecords(totalNoOfRecords);
				setSuccessfulRecordMessage(getSuccessfulRecords() + " " + "record(s) updated successfully");
				setTotalErrCount(templateErrorRecords.getTotalErrCount());
				setErrorRecordMessage(getTotalErrCount() + " " + "record(s) in error");
				if (getTotalErrCount() >= 01 && templateErrorRecords.getTemplateErrorRecordsErrorDataArea() != null) {
					for (int i = 0; i < templateErrorRecords.getTemplateErrorRecordsErrorDataArea().size(); i++) {
						CascadingErrorRecord errorRecord = (CascadingErrorRecord) getBean("cascadingErrorRecord");
						TemplateErrorRecordsErrorDataArea templateDataRecord = templateErrorRecords.getTemplateErrorRecordsErrorDataArea().get(i);
						errorRecord.setErrorMessage(templateDataRecord.getCompanyCode() + "-" + " "
								+ templateDataRecord.getAgentId() + " " + templateDataRecord.getContractType() + " "
								+ templateDataRecord.getErrorCode() + " " + templateDataRecord.getErrorDescription());
						cascadingErrorRecord.add(errorRecord);
					}
				}
			}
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
	 * @return The JSF navigation ID to forward to. Returns 'failure' on error,
	 *         and 'success' on success.
	 */
	public boolean delete() {

		// delegate to business service for delete processing
		try {
			ServiceParam param = buildServiceParam();

			if (getSkipCalculationsInd() == true)
				agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().setSkipCalculationsInd("Y");
			else if (getSkipCalculationsInd() == false)
				agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().setSkipCalculationsInd("N");

			getAgreementTemplateMaintenanceService().delete(param, agentCommissionTemplate);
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

	public boolean validUpdateRecord() {
		if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getTerminationReason().equalsIgnoreCase("M1")
				|| getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getTerminationReason().equalsIgnoreCase("M2")
				|| getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getTerminationReason().equalsIgnoreCase("ST")) {
			if (getOperation().equalsIgnoreCase("UPDATE")) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("chnges_for_last_prof"));
				return false;
			} else {
				FacesUtils.addErrorMessage(errorUtil.getMessage("del_for_last_prof"));
				return false;
			}
		}
		return true;
	}

	public String processAdd() throws BusinessObjectException {
		setOperation("ADD");
		setAgentCommissionTemplatesAcrDataSelectedRows("");
		agentCommissionTemplate = (AgentCommissionTemplate) getBean("agentCommissionTemplate");
		agentCommissionTemplate.init(getUserContext());
		setTemplateInd(false);
		setReferralFeeInd(false);
		setExpenseAllowanceInd(false);
		setServiceFeeInd(false);
		setNetCommissionInd(false);
		agentCommissionTemplateOld = (AgentCommissionTemplateCopyObject) getBean("agentCommissionTemplate");
		agentCommissionTemplateOld.init(getUserContext());
		
		if (FacesUtils.getSessionAttribute(ATTACH_FLEX_COMP_SCHEMA_DATA) != null)
			FacesUtils.removeSessionAttribute(ATTACH_FLEX_COMP_SCHEMA_DATA);
		return "AgreementTemplateMaintenance";
	}

	public List<SelectItem> getAgentCommissionTemplateAgentCommissionTemplateAgentCommissionDataContractTypeCodeOptions() {
		List<SelectItem> selectedList = SelectHelper.setUpSelectItem(getUserContext(), "ContractTypeCode");
		List<SelectItem> temp = new ArrayList<SelectItem>();
		if (contractInq != null) {
			List<ContractsTemplateContracts> contracts = contractInq.getContractsTemplateContracts();
			for (int i = 0; i < contractInq.getContractsTemplateContracts().size(); i++) {
				ContractsTemplateContracts contract = contracts.get(i);
				String contractTypeCode = contract.getContractType();
				for (int j = 0; j < selectedList.size(); j++) {
					SelectItem item = selectedList.get(j);
					if (contractTypeCode.equalsIgnoreCase((String) item.getValue())) {
						temp.add(item);
						break;
					}
				}
			}
			selectedList = new ArrayList<SelectItem>();
			SelectItem spaces = new SelectItem();
			spaces.setLabel(" ");
			spaces.setValue(" ");
			selectedList.add(spaces);
			selectedList.addAll(temp);
		}
		return selectedList;
	}

	public String processDelete() {
		if (delete())
			FacesUtils.resetManagedBean("AgreementTemplateMaintenanceBackingBean");
		return "AgreementTemplateMaintenance";
	}

	/**
	 * Reset the page to its initial state
	 */
	public String processCancel() {
		FacesUtils.resetManagedBean("AgreementTemplateMaintenanceBackingBean");
		return "AgreementTemplateMaintenance";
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
			setAgentCommissionTemplatePlanTableOverrideDataSelectedRows("");
			clearDetailFields();
			getAgentCommissionTemplate().createAgentCommissionTemplatePlanTableOverrideData();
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
		agentCommissionTemplatePlanTableOverrideDataLocal = getAgentCommissionTemplatePlanTableOverrideDataSelectedObject();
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
			getAgentCommissionTemplate().removeAgentCommissionTemplatePlanTableOverrideData(getAgentCommissionTemplatePlanTableOverrideDataSelectedObject());
		} catch (BusinessException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			return "failure";
		} catch (ArrayIndexOutOfBoundsException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("table_underflow"));
			return "failure";
		}

		setAgentCommissionTemplatePlanTableOverrideDataSelectedRows("");
		setFieldChangeInd(true);
		return "success";
	}

	private void clearDetailFields() {
		setCoveragePlanCode("");
		setCommissionRateOverride(0.0);
		setProductCode("");
		setTableEntryOverride("");
	}

	private void mapDetailWithSelectedIndexRow() {
		setCoveragePlanCode(agentCommissionTemplatePlanTableOverrideDataLocal.getCoveragePlanCode());
		setCommissionRateOverride(agentCommissionTemplatePlanTableOverrideDataLocal.getCommissionRateOverride());
		setProductCode(agentCommissionTemplatePlanTableOverrideDataLocal.getProductCode());
		setTableEntryOverride(agentCommissionTemplatePlanTableOverrideDataLocal.getTableEntryOverride());
	}

	/**
	 * Return a flag indicating whether the Co-Owner Detail group should be
	 * rendered.
	 * 
	 * @return boolean
	 */
	public boolean isRateOverRideDetailModalDialogRendered() {
		return getAgentCommissionTemplate().getAgentCommissionTemplatePlanTableOverrideData() != null;
	}

	private boolean validateOverrides() {

		boolean isCorrectFlag = true;
		if (getProductCode() == null || getProductCode().trim().equals("")) {
			isCorrectFlag = false;
			FacesUtils.addErrorMessage("productCode", errorUtil.getMessage("no_product_cde"));
		}
		if (getCoveragePlanCode() == null || getCoveragePlanCode().trim().equals("")) {
			isCorrectFlag = false;
			FacesUtils.addErrorMessage("coveragePlanCode", errorUtil.getMessage("no_cov_plan_cde"));
		}
		if ((getCommissionRateOverride() == null || getCommissionRateOverride() == 0.00)
				&& (getTableEntryOverride() == null || getTableEntryOverride().trim().equals(""))) {
			isCorrectFlag = false;
			FacesUtils.addErrorMessage("commissionRateOverride", errorUtil.getMessage("no_rate_entry"));
		} else if (getCommissionRateOverride() != null && getCommissionRateOverride() != 0.00
				&& getTableEntryOverride() != null && !getTableEntryOverride().trim().equals("")) {
			isCorrectFlag = false;
			FacesUtils.addErrorMessage("commissionRateOverride", errorUtil.getMessage("both_rate_entries"));
		}

		if (getCommissionRateOverride() != null && (getCommissionRateOverride() < 0.00 || getCommissionRateOverride() > 200.00)) {
			isCorrectFlag = false;
			FacesUtils.addErrorMessage("commissionRateOverride", errorUtil.getMessage("invalid_comm_rate"));
		}

		for (Iterator<AgentCommissionTemplatePlanTableOverrideData> iterator = agentCommissionTemplate
				.getAgentCommissionTemplatePlanTableOverrideData().iterator(); iterator.hasNext();) {
			AgentCommissionTemplatePlanTableOverrideData existingList = iterator.next();
			if (!(getRateOverrideDisplayMode().equalsIgnoreCase("U")
					&& existingList.equals(getAgentCommissionTemplatePlanTableOverrideDataSelectedObject()))) {
				if (existingList.getCoveragePlanCode().equalsIgnoreCase(getCoveragePlanCode())
						&& existingList.getProductCode().equalsIgnoreCase(getProductCode())) {
					isCorrectFlag = false;
					FacesUtils.addErrorMessage("coveragePlanCode", errorUtil.getMessage("combination_exists"));
				}
			}
		}
		return isCorrectFlag;
	}

	/**
	 * Respond to click on the OK button in the modal dialog.
	 * 
	 * @return String String constant used for JSF navigation.
	 * @throws BusinessObjectException
	 */
	public String submitModalDialog() throws BusinessObjectException {

		if (getFlexCompSchemaDisplayMode()) {
			FacesUtils.setSessionAttribute(ATTACH_FLEX_COMP_SCHEMA_DATA, productGroupingSchemaData);
			setFlexCompSchemaDisplayMode(false);
			setFlexCompSchemaDataRowCount("");
			setFlexCompDataChanged("Y");
			return "success";
		} else if (isCascadingDialogVisible) {
			if (validateOnCascadingDialogSubmit()) {
				isCascadingDialogVisible = false;
				// Add only those components which needs to be rerendered on
				// submitting the Cascading Modal Dialog.
				setComponentsToRerender(":mainform:hiddenPanelGroup");
				if (cascadingAction != null && cascadingAction.equalsIgnoreCase("View")) {
					agentCommissionTemplateUpdateObj.setCascadeInd("S");
					if (getCascadingChangeType().equalsIgnoreCase("R")) {
						agentCommissionTemplateUpdateObj.setReplaceInd("Y");
					} else {
						agentCommissionTemplateUpdateObj.setReplaceInd("N");
						agentCommissionTemplateUpdateObj.setPitEffectiveDt(getCascadingEffDate());
					}
					setOperation(DISPLAY_FILTER_PAGE);
					setProducerType("");
					setPaymentMode("");
					return "";
				} else {
					setOperation(CONTINUE_SUBMIT);
					if (cascadingAction != null && cascadingAction.equalsIgnoreCase("DONOT"))
						agentCommissionTemplateUpdateObj.setCascadeInd("D");
					else if (cascadingAction != null && cascadingAction.equalsIgnoreCase("WITHOUTVIEW")) {
						agentCommissionTemplateUpdateObj.setCascadeInd("A");
						if (getCascadingChangeType().equalsIgnoreCase("R")) {
							agentCommissionTemplateUpdateObj.setReplaceInd("Y");
						} else {
							agentCommissionTemplateUpdateObj.setReplaceInd("N");
							agentCommissionTemplateUpdateObj.setPitEffectiveDt(getCascadingEffDate());
						}
					}
				}
			}
			return "success";
		} else if (isCascadingUpdateReportDialogVisible) {
			isCascadingUpdateReportDialogVisible = false;
			setOperation(SHOW_PARENT_PAGE);
			return "success";
		} else if (validateOverrides()) {
			if (getRateOverrideDisplayMode().equalsIgnoreCase("A")) {
				setAgentCommissionTemplatePlanTableOverrideDataSelectedRows("");
				List<AgentCommissionTemplatePlanTableOverrideData> rateOverRideList = getAgentCommissionTemplate()
						.getAgentCommissionTemplatePlanTableOverrideData();
				try {
					agentCommissionTemplatePlanTableOverrideDataLocal = (AgentCommissionTemplatePlanTableOverrideData) getBean(
							"agentCommissionTemplatePlanTableOverrideData");
					agentCommissionTemplatePlanTableOverrideDataLocal.init(getUserContext());
					agentCommissionTemplatePlanTableOverrideDataLocal.setCoveragePlanCode(getCoveragePlanCode());
					agentCommissionTemplatePlanTableOverrideDataLocal.setProductCode(getProductCode());
					if (getCommissionRateOverride() != null) {
						agentCommissionTemplatePlanTableOverrideDataLocal.setOverrideIndicator("R");
					}
					if (getTableEntryOverride() != null && !getTableEntryOverride().trim().equals("")) {
						agentCommissionTemplatePlanTableOverrideDataLocal.setOverrideIndicator("T");
					}
					agentCommissionTemplatePlanTableOverrideDataLocal.setCommissionRateOverride(getCommissionRateOverride());
					agentCommissionTemplatePlanTableOverrideDataLocal.setTableEntryOverride(getTableEntryOverride());
					rateOverRideList.add(agentCommissionTemplatePlanTableOverrideDataLocal);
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
					agentCommissionTemplatePlanTableOverrideDataLocal = getAgentCommissionTemplatePlanTableOverrideDataSelectedObject();
					agentCommissionTemplatePlanTableOverrideDataLocal.setCoveragePlanCode(getCoveragePlanCode());
					agentCommissionTemplatePlanTableOverrideDataLocal.setProductCode(getProductCode());
					agentCommissionTemplatePlanTableOverrideDataLocal.setCommissionRateOverride(getCommissionRateOverride());
					agentCommissionTemplatePlanTableOverrideDataLocal.setTableEntryOverride(getTableEntryOverride());
					if (getCommissionRateOverride() != null) {
						agentCommissionTemplatePlanTableOverrideDataLocal.setOverrideIndicator("R");
					}
					if (getTableEntryOverride() != null && !getTableEntryOverride().trim().equals("")) {
						agentCommissionTemplatePlanTableOverrideDataLocal.setOverrideIndicator("T");
					}
				} catch (BusinessException e) {
					setRateOverrideDisplayMode("");
					baseErrorUtil.addBundleMessage("table_overflow");
					return "failure";
				}
			}
			setRateOverrideDisplayMode("");
			setFieldChangeInd(true);
			return "success";
		} else {
			return "failure";
		}
	}

	private boolean validateOnCascadingDialogSubmit() {
		if (operation.equalsIgnoreCase("UPDATE")) {
			// System.out.println(cascadingChangeType);
			if (cascadingAction != null
					&& (cascadingAction.equalsIgnoreCase("VIEW") || cascadingAction.equalsIgnoreCase("WITHOUTVIEW"))) { // &&
				if (cascadingChangeType.equalsIgnoreCase("P")) {
					if (cascadingEffDate == null) {
						FacesUtils.addErrorMessage("CascadingDetails", errorUtil.getMessage("no_cascade_eff_dte"));
					}
				}

			} // --->
		}
		if (FacesUtils.hasErrorMessages())
			return false;

		return true;
	}

	/**
	 * Respond to user clicking on the Cancel button in a modal dialog.
	 * 
	 * @return String String constant used for JSF navigation.
	 * @throws BusinessObjectException
	 */
	/*
	 * public String cancelModalDialog() { setRateOverrideDisplayMode("");
	 * FacesContext context = FacesContext.getCurrentInstance(); UIComponent
	 * modalDialogForm = null;
	 * 
	 * modalDialogForm = context.getViewRoot().findComponent(
	 * "rateOverRideDetailModalDialogModalDialogForm"); if (modalDialogForm !=
	 * null) modalDialogForm.getChildren().clear();
	 * 
	 * return "success";
	 * 
	 * }
	 */

	public String cancelModalDialog() {
		/*
		 * if (isRulesLookupInputDialogVisible) {
		 * isRulesLookupInputDialogVisible = false; return null; }
		 */
		if (getFlexCompSchemaDisplayMode()) {
			setFlexOperation("");
			setFlexCompSchemaDataRowCount("");
			setFlexCompSchemaDisplayMode(false);
		} else if (isCascadingDialogVisible) {
			isCascadingDialogVisible = false;
			methodIdentifier = null;
		} else if (isCascadingUpdateReportDialogVisible) {
			isCascadingUpdateReportDialogVisible = false;
			if (cascadingAction != null && cascadingAction.equalsIgnoreCase("View")) {
				setCurrentPage("ProducerFilter");
			}
		}
		/*
		 * setIdChangeDisplay(false); setHierarchyIndexDisplayMode("");
		 * setHierarcyDate(null);
		 */
		setRateOverrideDisplayMode("");
		return "success";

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
				if(getOperation().equalsIgnoreCase("ADD")){
					agentCommissionTemplateOld = (AgentCommissionTemplateCopyObject) getBean("agentCommissionTemplate");
					agentCommissionTemplateOld.init(getUserContext());
				}
				cacheFlexCompData();
				
				setFlexCompSchemaDisplayMode(true);
				setAttachFlexCompSchemaData(null);
				setProductGroupingSchemaDataSelectedRows("");
				// Add only those components which needs to be updated on
				// submitting the
				// FlexComp Modal Dialog.
				setComponentsToRerender(":mainform:hiddenPanelGroup");
				FacesContext.getCurrentInstance().renderResponse();
			} catch (BusinessObjectException e) {
				setFlexCompSchemaDisplayMode(false);
				e.printStackTrace();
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
		tobto.setContractType(getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getContractTypeCode());
		tobto.setEffectiveDate(getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getEffectiveDate());
		tobto.setCompanyCode(getUserContext().getCompanyCode());
		tobto.setCompArrangemnt("01");
		List<TobtoModel> results = null;
		try {
			results = getAgreementTemplateMaintenanceService().inquireTOBTO(tobto, getUserContext());
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				e.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
		} catch (BusinessException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
		}
		if (results != null && !results.isEmpty())
			valid = true;
		return valid;
	}

	private void initializeFlexCompSchemaModalDialog() throws BusinessException, ParseException {
		setProductGroupingSchemaDataSelectedRows("");
		doesSuperiorAgentExist = true;
		terminationDate = getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getTerminationDate();
		if (terminationDate == null)
			terminationDate = DateHelper.parseDate9s("99999999", "yyyyMMdd");

		if (templateInd) {
			getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().setTemplateSupId("**********");
			getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().setTemplateSupPro("***");
		}

		boolean superiorChanged = false;

		if ((supAgentId != null && !supAgentId.equalsIgnoreCase(
				getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getTemplateSupId()))
				|| (supAgentProfile != null && !supAgentProfile.equalsIgnoreCase(getAgentCommissionTemplate()
						.getAgentCommissionTemplateAgentCommissionData().getTemplateSupPro())))
			superiorChanged = true;

		supAgentId = getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getTemplateSupId();
		supAgentProfile = getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getTemplateSupPro();
		// Check if superior agent id exists.
		if (supAgentId != null && supAgentId.equals("**********"))
			doesSuperiorAgentExist = false;
		if (supAgentId != null && supAgentId.trim().length() == 0)
			doesSuperiorAgentExist = false;

		AcrModel supAcr = null;
		if (doesSuperiorAgentExist) {
			List<AcrModel> acrList = fetchACRByProfile();
			supAcr = findApplicableProfile(acrList, getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getEffectiveDate());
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
						getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getEffectiveDate(),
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
		String eventInvoked = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get(REQUEST_PARAM_KEY_PARTIAL_EVENT);
		if (eventInvoked != null && eventInvoked.equals("change")) {
			if (event.getNewValue() != null && !((String) event.getNewValue()).trim().equals("")) {
				if (productGroupingSchemaExists()) {
					setAvailableProductGroups("");
					FacesUtils.addErrorMessage(errorUtil.getMessage("product_grouping_schema_exists"));
				} else {
					try {
						populateSchemaGroups((String) event.getNewValue());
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
					setSchemaGroup("");
					setFlexOperation(ADD_SCHEMA);
				}
			}
			flexCompSchemaDataTableModel = null;
			columns.clear();
		}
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
		String eventInvoked = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get(REQUEST_PARAM_KEY_PARTIAL_EVENT);
		if (eventInvoked != null && eventInvoked.equalsIgnoreCase("change")) {
			if (event.getNewValue() != null && !((String) event.getNewValue()).isEmpty())
				buildFlexCompSchemaData();
			else {
				flexCompSchemaDataTableModel = null;
				columns.clear();
			}
		}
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
	 * Fetch the ACR based on Superior Agent ID and Profile.
	 * 
	 * @return
	 * @throws BusinessException
	 * @throws DataAccessException
	 */
	private List<AcrModel> fetchACRByProfile() throws DataAccessException, BusinessException {
		AcrModel acrModel = (AcrModel) getBean("acrModel");
		acrModel.setAgentId(DAOUtils.getJustifiedString(getAgentCommissionTemplate()
				.getAgentCommissionTemplateAgentCommissionData().getTemplateSupId().trim().toUpperCase(), 10));
		acrModel.setAgentProfile(getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getTemplateSupPro());
		acrModel.setCompanyCode(getUserContext().getCompanyCode());
		return getAgreementTemplateMaintenanceService().selectListFromACR(acrModel, getUserContext());
	}

	private AcrModel findApplicableProfile(List<AcrModel> acrList, Date effDate) {
		AcrModel acrDO = null;
		for (Iterator<AcrModel> i = acrList.iterator(); i.hasNext();) {
			acrDO = i.next();
			Date acrEffectiveDate = null;
			Date acrTerminationDate = null;
			try {
				acrEffectiveDate = DateHelper.parseDate9s(DateHelper.toFormattedString(acrDO.getEffectiveDte()), "yyyyMMdd");
				acrTerminationDate = DateHelper.parseDate9s(DateHelper.toFormattedString(acrDO.getTerminationDte()), "yyyyMMdd");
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
			CommissionHierarchyIndex commissionHierarchyIndex = (CommissionHierarchyIndex) getBean("commissionHierarchyIndex");
			commissionHierarchyIndex.init(getUserContext());
			ServiceParam param = buildServiceParam();
			inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(
					getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getTemplateSupId(), 10));
			inquiryRequest.setAgentProfile(getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getTemplateSupPro());
			inquiryRequest.setEffectiveDate(effectiveDate);
			inquiryRequest.setPplusTermDate(terminationDate);
			inquiryRequest.setPplusDateKey(terminationDate);
			inquiryRequest.setStartDate(effectiveDate);
			commissionHierarchyIndex = (CommissionHierarchyIndex) getAgreementTemplateMaintenanceService().inquireHierarchyIndex(param, inquiryRequest);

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

	private void initializeFlexCompSchemaData(List<CommissionHierarchyIndexCommHierIndex> hierarchyLevelList) throws DataAccessException, BusinessException {
		String[] hierarchyLevels = new String[hierarchyLevelList.size() + 1];
		String[] hierarchyLevelsNames = new String[hierarchyLevelList.size() + 1];

		hierarchyLevels[0] = "01";
		for (int i = 1; i < hierarchyLevels.length; i++) {
			String hierarchyLevelString = (hierarchyLevelList.get(i - 1)).getHierarchyLevel().toString();
			hierarchyLevels[i] = NumberHelper.zeroFill(hierarchyLevelString, 2);
		}
		setFlexCompSchemaDataRowCount(String.valueOf(hierarchyLevels.length));
		// String name = fetchAgentName(fetchAgent(agentId));
		String name = templateName;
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

		if (flexCompSchemaData.size() > 0 && ((FlexCompSchemaData) flexCompSchemaData.get(0)).getLevel().equalsIgnoreCase("01"))
			Collections.reverse(flexCompSchemaData);

		if (FacesUtils.getSessionAttribute(ATTACH_FLEX_COMP_SCHEMA_DATA) == null
				&& agentCommissionTemplate.getAgentCommissionTemplateFlexCompData() != null
				&& agentCommissionTemplate.getAgentCommissionTemplateFlexCompData().size() > 0) {

			Map<String, ProductGroupingSchemaData> flexCompMap = new HashMap<String, ProductGroupingSchemaData>();
			for (int i = 0; i < agentCommissionTemplate.getAgentCommissionTemplateFlexCompData().size(); i++) {
				AgentCommissionTemplateFlexCompData flexCompData = agentCommissionTemplate.getAgentCommissionTemplateFlexCompData().get(i);
				ProductGroupingSchemaData prodGroupingSchemaData = null;
				if (flexCompMap.get(flexCompData.getProductGrouping()) != null) {
					prodGroupingSchemaData = flexCompMap.get(flexCompData.getProductGrouping());
				} else {
					prodGroupingSchemaData = (ProductGroupingSchemaData) getBean("productGroupingSchemaData");
					prodGroupingSchemaData.setProductGrouping(flexCompData.getProductGrouping());
					prodGroupingSchemaData.setSchemaGroup(TEMP_SCHEMA_GROUP);
					prodGroupingSchemaData.getSchemaGroupColumnsMap().put(TEMP_SCHEMA_GROUP, new ArrayList<SchemaColumnData>());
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
		// If the hierarchy levels are less than the levels in the schema data
		// which does not exist
		// in the database, remove that product grouping schema data.
		while (prodGroupingSchemaDataIter.hasNext()) {
			ProductGroupingSchemaData prodGroupingSchemaData = prodGroupingSchemaDataIter.next();
			if (!prodGroupingSchemaData.isExistingProductGrouping()) {
				ArrayList<SchemaColumnData> schemaColumns = prodGroupingSchemaData.getSchemaGroupColumnsMap().get(prodGroupingSchemaData.getSchemaGroup());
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

	private boolean productGroupingSchemaExists() {
		boolean prodGroupingSchemaDataExist = false;
		if (productGroupingSchemaDataTableModel != null) {
			for (int i = 0; i < productGroupingSchemaDataTableModel.size(); i++) {
				ProductGroupingSchemaData prodGroupingSchemaData = (ProductGroupingSchemaData) productGroupingSchemaDataTableModel.get(i);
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
		tobwoModels = getAgreementTemplateMaintenanceService().inquireTOBWO(tobwoModel, getUserContext());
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
	}

	public void buildFlexCompSchemaData() {
		ProductGroupingSchemaData prodGroupingData = null;
		boolean prodGroupDataExist = false;
		for (int i = 0; i < productGroupingSchemaData.size(); i++) {
			ProductGroupingSchemaData prodGroupingSchemaData = (ProductGroupingSchemaData) productGroupingSchemaData.get(i);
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
				agentPersonal = (AgentPersonal) getAgreementTemplateMaintenanceService().inquireAgent(buildServiceParam(), inquiryRequest);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return agentPersonal;
	}

	private void updateProductGroupingSchemaDataTableModel() {
		if (productGroupingSchemaData.size() > 0) {
			productGroupingSchemaDataTableModel = new ArrayList();
			for (int i = 0; i < productGroupingSchemaData.size(); i++)
				productGroupingSchemaDataTableModel.add(productGroupingSchemaData.get(i));
		} else
			productGroupingSchemaDataTableModel = null;
	}

	public void cacheFlexCompData() throws DataAccessException, BusinessException {
		if (productGroupingSchemaData != null && productGroupingSchemaData.size() > 0) {
			AgentCommissionTemplateFlexCompData agentCommissionTemplateOld1 = null;
			agentCommissionTemplateOld.getAgentCommissionTemplateFlexCompData().clear();
			for (int i = 0; i < productGroupingSchemaData.size(); i++) {
				ProductGroupingSchemaData prodGroupingSchemaData = (ProductGroupingSchemaData) productGroupingSchemaData
						.get(i);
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
							// agentCommissionTemplateOld1 = new
							// AgentCommissionTemplateCopyObject();
							agentCommissionTemplateOld1 = (AgentCommissionTemplateFlexCompData) getBean(
									"agentCommissiontemplateFlexCompData");
							agentCommissionTemplateOld1.setProductGrouping(prodGroupingSchemaData.getProductGrouping());
							agentCommissionTemplateOld1.setFlexCompSchemaType(tableColumnData.getSchemaType());
							agentCommissionTemplateOld1.setFlexCompSchemaId(schemaId.longValue());
							agentCommissionTemplateOld.getAgentCommissionTemplateFlexCompData()
									.add(agentCommissionTemplateOld1);

						}
					}
				}
			}
		} else if (agentCommissionTemplateOld == null || agentCommissionTemplateOld.getAgentCommissionTemplateFlexCompData() != null
				&& agentCommissionTemplateOld.getAgentCommissionTemplateFlexCompData().size() > 0) {
			agentCommissionTemplateOld.getAgentCommissionTemplateFlexCompData().clear();
		}
	}

	private void saveFlexCompData(List productGroupings) throws DataAccessException, BusinessException {
		AgentCommissionTemplateUpdateFlexCompData agentCommissionFlexCompDataUpdate = null;
		if (productGroupings != null && productGroupings.size() > 0) {
			// Clear Existing FlexComp Schema data first.
			agentCommissionTemplateUpdateObj.getAgentCommissionTemplateUpdateFlexCompData().clear();
			for (int i = 0; i < productGroupings.size(); i++) {
				ProductGroupingSchemaData prodGroupingSchemaData = (ProductGroupingSchemaData) productGroupings.get(i);
				ArrayList<SchemaColumnData> tableColumns = prodGroupingSchemaData.getSchemaGroupColumnsMap().get(prodGroupingSchemaData.getSchemaGroup());
				if (tableColumns != null) {
					for (SchemaColumnData tableColumnData : tableColumns) {
						if (StringUtils.hasText(tableColumnData.getSchemaType())) {
							Integer schemaId = 0;
							if (StringUtils.hasText(tableColumnData.getSchemaName()))
								schemaId = createFlexibleCompensationSchema(tableColumnData.getSchemaName());
							else
								schemaId = tableColumnData.getSchemaId().intValue();

							agentCommissionFlexCompDataUpdate = (AgentCommissionTemplateUpdateFlexCompData) getBean("agentCommissiontemplateUpdateFlexCompData");
							agentCommissionFlexCompDataUpdate.setProductGrouping(prodGroupingSchemaData.getProductGrouping());
							agentCommissionFlexCompDataUpdate.setFlexCompSchemaType(tableColumnData.getSchemaType());
							agentCommissionFlexCompDataUpdate.setFlexCompSchemaId(schemaId.longValue());
							agentCommissionTemplateUpdateObj.getAgentCommissionTemplateUpdateFlexCompData().add(agentCommissionFlexCompDataUpdate);
						}
					} // End Inner For Loop
				}
			} // End Outer For LoopagentCommissionTemplateUpdateObj.getAgentCommission
			if (getOperation().equalsIgnoreCase("UPDATE")) {

				if (!agentCommissionTemplateOld.getAgentCommissionTemplateFlexCompData().isEmpty()
						&& !agentCommissionTemplateUpdateObj.getAgentCommissionTemplateUpdateFlexCompData().isEmpty()) {
					for (int i = 0; i < agentCommissionTemplateOld.getAgentCommissionTemplateFlexCompData()
							.size(); i++) {
						for (int j = 0; j < agentCommissionTemplateUpdateObj
								.getAgentCommissionTemplateUpdateFlexCompData().size(); j++) {
							AgentCommissionTemplateFlexCompData agentCommissionTemplateFlexCompData = agentCommissionTemplateOld
									.getAgentCommissionTemplateFlexCompData().get(i);
							AgentCommissionTemplateUpdateFlexCompData agentCommissionTemplateUpdateFlexCompData = agentCommissionTemplateUpdateObj
									.getAgentCommissionTemplateUpdateFlexCompData().get(j);
							if (!agentCommissionTemplateFlexCompData.getProductGrouping()
									.equalsIgnoreCase(agentCommissionTemplateUpdateFlexCompData.getProductGrouping())
									|| (!agentCommissionTemplateFlexCompData.getFlexCompSchemaId()
											.equals(agentCommissionTemplateUpdateFlexCompData.getFlexCompSchemaId()))
									|| (!agentCommissionTemplateFlexCompData.getFlexCompSchemaType().equalsIgnoreCase(
											agentCommissionTemplateUpdateFlexCompData.getFlexCompSchemaType()))) {
								isCascadeFlexCompDataAllowed = true;
							}
						}
					}
				}
			}
		} else if (agentCommissionTemplateUpdateObj.getAgentCommissionTemplateUpdateFlexCompData() != null
				&& agentCommissionTemplateUpdateObj.getAgentCommissionTemplateUpdateFlexCompData().size() > 0) {
			// Clear Existing FlexComp Schema data.
			agentCommissionTemplateUpdateObj.getAgentCommissionTemplateUpdateFlexCompData().clear();
		}
	}

	private Integer createFlexibleCompensationSchema(String schemaName) throws DataAccessException, BusinessException {
		Flexible_compensation_schemaModel schemaModel = (Flexible_compensation_schemaModel) getBean("flexible_compensation_schemaModel");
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
			getAgreementTemplateMaintenanceService().insertFlexible_compensation_schemas(schemaModel, buildServiceParam());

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

	private int getMaxSchemaId(String schemaName) throws DataAccessException, BusinessException {
		Flexible_compensation_schemaModel schemaModel = (Flexible_compensation_schemaModel) getBean("flexible_compensation_schemaModel");
		List<Flexible_compensation_schemaModel> schemaList = getAgreementTemplateMaintenanceService().inquireMaxSchemaId(schemaModel, buildServiceParam());
		if (schemaList.size() > 0)
			schemaModel = schemaList.get(0);
		else
			return 0;

		return schemaModel.getSchemaId().intValue();
	}

	private void createFlexibleCompensationPercent(Flexible_compensation_schemaModel schemaModel)
			throws DataAccessException, BusinessException {
		StringTokenizer schemaNames = new StringTokenizer(schemaModel.getSchemaName(), "-");
		int i = 1;
		while (schemaNames.hasMoreTokens()) {
			Flexible_compensation_percentModel percentModel = (Flexible_compensation_percentModel) getBean("flexible_compensation_percentModel");
			percentModel.setSchemaId(schemaModel.getSchemaId());
			percentModel.setHierarchyPercent(Double.valueOf(schemaNames.nextToken()));
			percentModel.setHierarchyPosition(Integer.valueOf(i));
			percentModel.setSequenceNumber(Integer.valueOf(i));
			getAgreementTemplateMaintenanceService().insertLevelPercentage(percentModel, buildServiceParam());
			i++;
		}
	}

	/**
	 * 
	 * @param schemaName
	 * @return Schema Id
	 * @throws BusinessException
	 * @throws DataAccessException
	 */
	private Integer getSchemaIdBySchemaName(String schemaName) throws DataAccessException, BusinessException {
		Flexible_compensation_schemaModel schemaModel = (Flexible_compensation_schemaModel) getBean("flexible_compensation_schemaModel");
		schemaModel.setSchemaName(schemaName);
		List<Flexible_compensation_schemaModel> schemaModelList = getAgreementTemplateMaintenanceService()
				.inquireSchemaNames(schemaModel, buildServiceParam());
		if (schemaModelList.size() > 0)
			schemaModel = schemaModelList.get(0);
		else
			return new Integer(0);

		return schemaModel.getSchemaId();
	}

	private String getSchemaTypeDisplayValue(String schemaTypeCoreValue) {
		Map<String, String> schemaTypeMap = getAllowableValues("SCHEMA_TYPE");
		return schemaTypeMap.get(schemaTypeCoreValue);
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

	@SuppressWarnings("unchecked")
	private void populateFlexCompSchemaTable(ArrayList<SchemaColumnData> schemaColumns) {

		columns = (List<SchemaColumnData>) schemaColumns.clone();
		// build Flex comp schema data table columns dynamically
		flexCompSchemaDataTableModel = new ArrayList<FlexCompSchemaData>();

		boolean isSchemaDataValid = true;
		for (SchemaColumnData columnData : schemaColumns) {
			// If Schema Id exists but Schema Name does not exist, get the
			// Schema Name from the database.
			if ((columnData.getSchemaId() != null && columnData.getSchemaId() != 0) && !StringUtils.hasText(columnData.getSchemaName())) {
				Flexible_compensation_schemaModel model = (Flexible_compensation_schemaModel) getBean("flexible_compensation_schemaModel");
				model.setSchemaId(columnData.getSchemaId().intValue());
				try {
					model = getAgreementTemplateMaintenanceService().getSchemaNameBySchemaId(model, buildServiceParam());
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
						schemaCell.setOnBlurJSFunction("cellValueChanged(this," + "'" + schemaColumns.get(columnCount).getColumnHeader() + "'"
										+ "," + schemaColumns.get(columnCount).getLength() + ","
										+ schemaColumns.get(columnCount).getPrecision() + ");");
					}
					if (StringUtils.hasText(schemaColumns.get(columnCount).getSchemaName())) {
						String schemaValues[] = schemaColumns.get(columnCount).getSchemaName().split("-");
						if (i >= flexCompSchemaData.size() - schemaValues.length)
							schemaCell.setCellValue(schemaValues[(schemaValues.length - 1) - (i - (flexCompSchemaData.size() - schemaValues.length))]);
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
			ProductGroupingSchemaData prodGroupingSchemaData = (ProductGroupingSchemaData) productGroupingSchemaData.get(i);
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
				ArrayList<SchemaCellData> schemaCells = ((FlexCompSchemaData) flexCompSchemaDataTableModel.get(i)).getCells();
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
						schemaName.replace(0, schemaName.indexOf("-"), convertDoubleToFormattedString(Double.valueOf(hierLevelOneValue)));
					}
				} // End Inner For Loop
			} // End Outer For Loop

			// Get the Schema Names and associate them to the product grouping
			// data.
			for (int i = 0; i < prodGroupingData.getSchemaGroupColumnsMap().get(schemaGroup).size(); i++) {
				if (schemaNameMap.get(i) != null)
					prodGroupingData.getSchemaGroupColumnsMap().get(schemaGroup).get(i).setSchemaName(schemaNameMap.get(i).toString());
			}
		}
	}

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
			ArrayList<SchemaCellData> schemaCells = ((FlexCompSchemaData) flexCompSchemaDataTableModel.get(i)).getCells();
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
		/*if (productGroupingSchemaData.size() == 0)
			setAttachFlexCompSchemaData("N");
		else
			setAttachFlexCompSchemaData("Y");*/
		setAttachFlexCompSchemaData("Y");
		resetFlexCompData();
		return null;
	}

	private void removeProductGroupingSchemaData() {
		if (productGroupingSchemaData.size() > 0) {
			Iterator<ProductGroupingSchemaData> prodGroupingSchemaIterator = ((List<ProductGroupingSchemaData>) productGroupingSchemaData).iterator();
			while (prodGroupingSchemaIterator.hasNext()) {
				ProductGroupingSchemaData prodGroupingSchemaData = prodGroupingSchemaIterator.next();
				if (prodGroupingSchemaData.getProductGrouping().equals(availableProductGroups)) {
					prodGroupingSchemaIterator.remove();
					break;
				}
			}
		}
	}

	public void productGroupingSchemaDataSelectedRowChanged(ValueChangeEvent event) {

		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		String eventInvoked = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get(REQUEST_PARAM_KEY_PARTIAL_EVENT);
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
					prodGroupingSchemaData = (ProductGroupingSchemaData) productGroupingSchemaData.get(new Integer(rowIndex).intValue());
			} else
				prodGroupingSchemaData = getProductGroupingSchemaDataSelectedObject();
			try {
				if (prodGroupingSchemaData.getSchemaGroup() != null && prodGroupingSchemaData.getSchemaGroup().equals(TEMP_SCHEMA_GROUP)) {
					prodGroupingSchemaData.setSchemaGroup(getSchemaGroup(prodGroupingSchemaData));
					ArrayList<SchemaColumnData> schemaColumnsData = prodGroupingSchemaData.getSchemaGroupColumnsMap().get(TEMP_SCHEMA_GROUP);
					prodGroupingSchemaData.getSchemaGroupColumnsMap().put(prodGroupingSchemaData.getSchemaGroup(), schemaColumnsData);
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
		List<TobwoModel> schemaGroups = getAgreementTemplateMaintenanceService().getSchemaGroupsFromTOBWO(tobwoModel, getUserContext());

		if (schemaGroups != null && schemaGroups.size() > 0) {
			if (schemaGroups.size() == 1) {
				return String.valueOf(schemaGroups.get(0).getSchemaGroup());
			} else {
				for (int i = 0; i < schemaGroups.size(); i++) {
					boolean schemaTypeExist = true;
					tobwoModel.setSchemaGroup(schemaGroups.get(i).getSchemaGroup());
					List<TobwoModel> modelList = getAgreementTemplateMaintenanceService().inquireTOBWO(tobwoModel, getUserContext());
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

	@SuppressWarnings("deprecation")
	private boolean isCascadingAllowed() throws BusinessObjectException {
		boolean isCascadeAllowed = false;
		if (!agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().getAdvancePlanCode().equalsIgnoreCase("")
				|| !agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getAdvancePlanCode().equalsIgnoreCase("")) {
			if (!agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().getAdvancePlanCode()
					.equalsIgnoreCase(agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getAdvancePlanCode())) {
				agentCommissionTemplateUpdateObj.setAdvancePlanCodeInd("Y");
				isCascadeAllowed = true;
			} else {
				agentCommissionTemplateUpdateObj.setAdvancePlanCodeInd("N");
			}
		} else {
			agentCommissionTemplateUpdateObj.setAdvancePlanCodeInd("N");
		}
		if (!agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().getContractTypeCode()
				.equalsIgnoreCase(agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getContractTypeCode())) {
			agentCommissionTemplateUpdateObj.setContractTypeCodeInd("Y");
			isCascadeAllowed = true;
		} else {
			agentCommissionTemplateUpdateObj.setContractTypeCodeInd("N");
		}
		if (!agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().getTemplateSupId()
				.equalsIgnoreCase(agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getTemplateSupId())) {
			agentCommissionTemplateUpdateObj.setTemplateSupIdInd("Y");
			isCascadeAllowed = true;
		} else {
			agentCommissionTemplateUpdateObj.setTemplateSupIdInd("N");
		}
		if (!agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().getTemplateSupPro()
				.equalsIgnoreCase(agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getTemplateSupPro())) {
			agentCommissionTemplateUpdateObj.setTemplateSupProInd("Y");
			isCascadeAllowed = true;
		} else {
			agentCommissionTemplateUpdateObj.setTemplateSupProInd("N");
		}

		if (!agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().getSkipCalculationsInd()
				.equalsIgnoreCase(agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getSkipCalculationsInd())) {
			agentCommissionTemplateUpdateObj.setSkipCalcCascInd("Y");
			isCascadeAllowed = true;
		} else {
			agentCommissionTemplateUpdateObj.setSkipCalcCascInd("N");
		}
		if (!agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().getReferralFeeInd()
				.equalsIgnoreCase(agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getReferralFeeInd())) {
			agentCommissionTemplateUpdateObj.setReferralFeeCascInd("Y");
			isCascadeAllowed = true;
		} else {
			agentCommissionTemplateUpdateObj.setReferralFeeCascInd("N");
		}
		if (!agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().getExpenseAllowanceInd()
				.equalsIgnoreCase(agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getExpenseAllowanceInd())) {
			agentCommissionTemplateUpdateObj.setExpenseAllowCascInd("Y");
			isCascadeAllowed = true;
		} else {
			agentCommissionTemplateUpdateObj.setExpenseAllowCascInd("N");
		}
		if (!agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().getServiceFeeInd()
				.equalsIgnoreCase(agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getServiceFeeInd())) {
			agentCommissionTemplateUpdateObj.setServiceFeeCascInd("Y");
			isCascadeAllowed = true;
		} else {
			agentCommissionTemplateUpdateObj.setServiceFeeCascInd("N");
		}
		if (!agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().getNetCommissionInd()
				.equalsIgnoreCase(agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getNetCommissionInd())) {
			agentCommissionTemplateUpdateObj.setNetCommissionCascInd("Y");
			isCascadeAllowed = true;
		} else {
			agentCommissionTemplateUpdateObj.setNetCommissionCascInd("N");
		}
		if (!agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().getNetCommEligibilityDate()
				.equals(agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getNetCommEligibilityDate())) {
			agentCommissionTemplateUpdateObj.setNetCommEligDteInd("Y");
			isCascadeAllowed = true;
		} else {
			agentCommissionTemplateUpdateObj.setNetCommEligDteInd("N");
		}
		if (!agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().getWaccIndicator()
				.equalsIgnoreCase(agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getWaccIndicator())) {
			agentCommissionTemplateUpdateObj.setWaccInd("Y");
			isCascadeAllowed = true;
		} else {
			agentCommissionTemplateUpdateObj.setWaccInd("N");
		}
		if (!agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().getServiceDate()
				.equals(agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getServiceDate())) {
			agentCommissionTemplateUpdateObj.setServiceDateInd("Y");
			isCascadeAllowed = true;
		} else {
			agentCommissionTemplateUpdateObj.setServiceDateInd("N");
		}
		
		if (agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().getDartEffectiveDate() == null
				&& agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData()
						.getDartEffectiveDate() != null) {
			agentCommissionTemplateUpdateObj.setDartEffectiveDteInd("Y");
			isCascadeAllowed = true;
		} else if (agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData()
				.getDartEffectiveDate() != null
				&& agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData()
						.getDartEffectiveDate() != null) {
			if (agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().getDartEffectiveDate()
					.compareTo(agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData()
							.getDartEffectiveDate()) == 0) {
				agentCommissionTemplateUpdateObj.setDartEffectiveDteInd("N");
			} else {
				agentCommissionTemplateUpdateObj.setDartEffectiveDteInd("Y");
				isCascadeAllowed = true;
			}

		} else if (agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData()
				.getDartEffectiveDate() != null
				&& agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData()
						.getDartEffectiveDate() == null) {
			agentCommissionTemplateUpdateObj.setDartEffectiveDteInd("Y");
			isCascadeAllowed = true;
		}
		
		if (!agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().getReversionCode().equalsIgnoreCase("")
				|| !agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getReversionCode().equalsIgnoreCase("")) {
			if (!agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().getReversionCode().equals(
					agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getReversionCode())) {
				agentCommissionTemplateUpdateObj.setReversionCodeInd("Y");
				isCascadeAllowed = true;
			} else {
				agentCommissionTemplateUpdateObj.setReversionCodeInd("N");
			}
		} else {
			agentCommissionTemplateUpdateObj.setReversionCodeInd("N");
		}

		if (!agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().getRevertLevel()
				.equals(agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getRevertLevel())) {
			agentCommissionTemplateUpdateObj.setRevertLevelInd("Y");
			isCascadeAllowed = true;
		} else {
			agentCommissionTemplateUpdateObj.setRevertLevelInd("N");
		}

		if (!agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().getRevertAgentId()
				.equals(agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getRevertAgentId())) {
			agentCommissionTemplateUpdateObj.setRevertAgentIdInd("Y");
			isCascadeAllowed = true;
		} else {
			agentCommissionTemplateUpdateObj.setRevertAgentIdInd("N");
		}

		if (!agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().getRevertAgentPro()
				.equals(agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getRevertAgentPro())) {
			agentCommissionTemplateUpdateObj.setRevertAgentProInd("Y");
			isCascadeAllowed = true;
		} else {
			agentCommissionTemplateUpdateObj.setRevertAgentProInd("N");
		}

		if (!agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().getPositionTypeInd().equalsIgnoreCase("")
				|| !agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getPositionTypeInd().equalsIgnoreCase("")) {
			if (!agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().getPositionTypeInd()
					.equalsIgnoreCase(agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getPositionTypeInd())) {
				agentCommissionTemplateUpdateObj.setPositionTypeCascInd("Y");
				isCascadeAllowed = true;
			} else {
				agentCommissionTemplateUpdateObj.setPositionTypeCascInd("N");
			}
		} else {
			agentCommissionTemplateUpdateObj.setPositionTypeCascInd("N");
		}

		if (!agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().getUserArea1().equalsIgnoreCase(
				agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getUserArea1())) {
			agentCommissionTemplateUpdateObj.setUserArea1Ind("Y");
			isCascadeAllowed = true;
		} else {
			agentCommissionTemplateUpdateObj.setUserArea1Ind("N");
		}

		if (!agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().getUserArea2().equalsIgnoreCase(
				agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getUserArea2())) {
			agentCommissionTemplateUpdateObj.setUserArea2Ind("Y");
			isCascadeAllowed = true;
		} else {
			agentCommissionTemplateUpdateObj.setUserArea2Ind("N");
		}

		if (agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().getDartTerminDate() == null
				&& agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData()
						.getDartTerminDate() != null) {
			agentCommissionTemplateUpdateObj.setDartTerminDteInd("Y");
			isCascadeAllowed = true;
		} else if (agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData()
				.getDartTerminDate() != null
				&& agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData()
						.getDartTerminDate() != null) {
			if (agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData().getDartTerminDate()
					.compareTo(agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData()
							.getDartTerminDate()) == 0) {
				agentCommissionTemplateUpdateObj.setDartTerminDteInd("N");
			} else {
				agentCommissionTemplateUpdateObj.setDartTerminDteInd("Y");
				isCascadeAllowed = true;
			}

		} else if (agentCommissionTemplateOld.getAgentCommissionTemplateAgentCommissionData()
				.getDartTerminDate() != null
				&& agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData()
						.getDartTerminDate() == null) {
			agentCommissionTemplateUpdateObj.setDartTerminDteInd("Y");
			isCascadeAllowed = true;
		}
		return isCascadeAllowed;
	}

	public String search() {
		if (aprAprPfContractAcrAddrModel != null && aprAprPfContractAcrAddrModel.size() > 0)
			aprAprPfContractAcrAddrModel.clear();
		setSelectAll(false);

		getAprAprPfContractAcrAddrModelTableComponent().setFirst(0);
		AprAprPfContractAcrAddrModel model = (AprAprPfContractAcrAddrModel) getBean("aprAprPfContractAcrAddrModel");
		model.setCompanyCode(((PPlusUserContext) getUserContext()).getCompanyCode());
		// model.setTemplateId(DAOUtils.getJustifiedString(((PPlusUserContext)
		// getUserContext()).getCurrentAgentTemplate().getAgentId().trim(),
		// 10).toUpperCase());
		// model.setTemplateId(((PPlusUserContext)
		// getUserContext()).getCurrentAgentTemplate().getAgentId());
		/*
		 * if(agentCommissionTemplate.
		 * getAgentCommissionTemplateAgentCommissionData().getContractTypeCode()
		 * != null || !agentCommissionTemplate.
		 * getAgentCommissionTemplateAgentCommissionData().getContractTypeCode()
		 * .equalsIgnoreCase("")){
		 * model.setContractType(agentCommissionTemplate.
		 * getAgentCommissionTemplateAgentCommissionData().getContractTypeCode()
		 * ); }
		 */
		if (agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getAgentProfile() != null
				|| !agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getAgentProfile().equalsIgnoreCase("")) {
			model.setProfile(agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getAgentProfile());
		}
		if (searchType != null && !searchType.equalsIgnoreCase("A")) {
			// Scope of the search all functionalities
			if (validateSearch().equalsIgnoreCase("success")) {
				if (getProducerIdFrom() != null && !getProducerIdFrom().trim().isEmpty()) {
					model.setProducerIdFrom(DAOUtils.getJustifiedString(getProducerIdFrom().trim(), 10).toUpperCase());
				}
				if (getProducerIdTo() != null && !getProducerIdTo().trim().isEmpty()) {
					model.setProducerIdTo(DAOUtils.getJustifiedString(getProducerIdTo().trim(), 10).toUpperCase());
				}
				if (getEffDateFrom() != null && getEffDateTo() != null) {
					model.setEffectiveDteFrom(getEffDateFrom());
					model.setEffectiveDteTo(getEffDateTo());
				}
				if (getRegion() != null && !getRegion().trim().isEmpty()) {
					model.setRegion(getRegion());
				}
				if (getPaymentMode() != null && !getPaymentMode().trim().isEmpty()) {
					model.setPaymentMethod(getPaymentMode());
				}
				if (getStatus() != null && !getStatus().trim().isEmpty()) {
					model.setAgentStatus(getStatus());
				}
				if (getProducerType() != null && !getProducerType().trim().isEmpty()) {
					model.setProducerType(getProducerType());
				}
				if (getOfficeId() != null && !getOfficeId().trim().isEmpty()) {
					model.setOfficeId(DAOUtils.getJustifiedString(getOfficeId().trim(), 6).toUpperCase());
				}
				if(getContractType() != null && !getContractType().toString().trim().isEmpty()){
					model.setContractType(getContractType().getValue().toString().trim());
				}
				if(getHierarchyLevel() != null && !getHierarchyLevel().toString().trim().isEmpty()){
					if(getHierarchyLevel() != 0){	
						model.setHierarchyLevel(getHierarchyLevel());
					}
					if(getHierarchyLevel() == 0){
						setHierarchyLevel(null);
					}
				}
			} else {
				if(getHierarchyLevel() == 0){
					setHierarchyLevel(null);
				}
				return "failure";
			}

		} else {
			// Scope of the search all specific functionalities

		}
		try {
			if (methodIdentifier != null && methodIdentifier == "UPDATE") {
				model.setTemplateId(DAOUtils
						.getJustifiedString(((PPlusUserContext) getUserContext()).getCurrentAgentTemplate().getAgentId().trim(), 10).toUpperCase());
				aprAprPfContractAcrAddrModel = getAgreementTemplateMaintenanceService()
						.getAgreementTemplateProducerFilterData((PPlusUserContext) getUserContext(), model);
			} else if (methodIdentifier != null && methodIdentifier == "ADD") {
				if (agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getContractTypeCode() != null
						|| !agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getContractTypeCode().equalsIgnoreCase("")) {
					model.setContractType(agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getContractTypeCode());
				}
				model.setTemplateId(DAOUtils
						.getJustifiedString(((PPlusUserContext) getUserContext()).getCurrentAgentTemplate().getAgentId().trim(), 10).toUpperCase());
				aprAprPfContractAcrAddrModel = getAgreementTemplateMaintenanceService()
						.getAgreementTemplateProducerFilterDataAddSearch((PPlusUserContext) getUserContext(), model);
				filterProducerList();
			}

			if (aprAprPfContractAcrAddrModel != null && aprAprPfContractAcrAddrModel.size() > 0) {
				totalRecordCount = Integer.valueOf(aprAprPfContractAcrAddrModel.size()).longValue();
			} else {
				FacesUtils.addErrorMessage(errorUtil.getMessage("no_record"));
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
		return null;
	}

	private void filterProducerList() {
		Map<String, String> agentIdProfileMap = new HashMap<>();

		Map<String, String> agentIdMap = new HashMap<>();
		Iterator<AprAprPfContractAcrAddrModel> itr = aprAprPfContractAcrAddrModel.iterator();
		while (itr.hasNext()) {
			boolean isRemove = false;
			AprAprPfContractAcrAddrModel tempModel = itr.next();
			if (agentIdMap.get(tempModel.getProducerId()) == null) {
				agentIdMap.put(tempModel.getProducerId(), "");
			} else {
				isRemove = true;
			}
			if (agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getAgentProfile()
					.equalsIgnoreCase(tempModel.getProfile())) {
				isRemove = true;
				agentIdProfileMap.put(tempModel.getProducerId(), tempModel.getProfile());
			}
			if (isRemove) {
				itr.remove();
			}
		}

		itr = aprAprPfContractAcrAddrModel.iterator();
		while (itr.hasNext()) {
			AprAprPfContractAcrAddrModel updatedModel = itr.next();
			updatedModel.setProfile("");
			if (agentIdProfileMap.get(updatedModel.getProducerId()) != null) {
				itr.remove();
			}
		}
	}

	@Override
	public List<SelectItem> getPaymentModeOptions() {
		List<SelectItem> paymentModeItems = SelectHelper.setUpSelectItem(getUserContext(), "PaymentMethod");
		SelectItem blankItem = new SelectItem("", "");
		paymentModeItems.add(0, blankItem);
		return paymentModeItems;
	}

	/**
	 * Get a list of suggestions for ContractTypeSuggestions.
	 *
	 * @param partialInput
	 *            The partial input accumulated in the text control associated
	 *            with the suggestion box, from which this method call is
	 *            originating.
	 *
	 * @return The list of items used to populate the suggestion box associated
	 *         with ContractTypeSuggestions.
	 */
	@Override
	public List<SelectItem> getContractTypeSuggestions(String partialInput) {

		List<SelectItem> visibleOptions = new ArrayList<SelectItem>();
		String input = (String) partialInput;

		if (StringUtils.hasText(input)) {
			List<SelectItem> allOptions = getAllContractTypeOptions();
			if (input.matches("^[\\*]+$")) {
				visibleOptions.addAll(allOptions);
			} else {
				input = input.toUpperCase();
				for (SelectItem option : allOptions)
					if (option.getLabel().toUpperCase().startsWith(input))
						visibleOptions.add(option);
			}

			PropertyComparator.sort(visibleOptions, new MutableSortDefinition("label", true, true));
		}

		return visibleOptions;
	}

	/**
	 * @return A list of all valid contract types, as defined in AVM.
	 */
	private List<SelectItem> getAllContractTypeOptions() {
		List<SelectItem> allOptions = SelectHelper.setUpSelectItem(getUserContext(), "ContractTypeCode");
		return allOptions;
	}

	private void resetCounts() {
		setTotalRecordCount(0l);
		setSelectedRecordCount(0l);
	}

	public void searchTypeChanged(ValueChangeEvent event) {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		resetCounts();
		setSelectAll(false);
		if (aprAprPfContractAcrAddrModel != null && aprAprPfContractAcrAddrModel.size() > 0)
			aprAprPfContractAcrAddrModel.clear();
		if (event.getNewValue().equals("A")) {
			resetSearchCriteria();
			try {
				PPlusUserContext userContext = (PPlusUserContext) getUserContext();
				AprAprPfContractAcrAddrModel model = (AprAprPfContractAcrAddrModel) getBean(
						"aprAprPfContractAcrAddrModel");
				model.setCompanyCode(userContext.getCompanyCode());
				String templateIdAll = userContext.getCurrentAgentTemplate().getAgentId();
				model.setTemplateId(DAOUtils.getJustifiedString(templateIdAll.trim(), 10).toUpperCase());
				if (agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getAgentProfile() != null
						|| !agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getAgentProfile().equals("")) {
					model.setProfile(agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getAgentProfile());
				}
				if (methodIdentifier != null && methodIdentifier == "UPDATE") {
					model.setTemplateId(DAOUtils.getJustifiedString(
							((PPlusUserContext) getUserContext()).getCurrentAgentTemplate().getAgentId().trim(), 10).toUpperCase());
					model.setContractType("");
					aprAprPfContractAcrAddrModel = getAgreementTemplateMaintenanceService()
							.getAgreementTemplateProducerFilterData((PPlusUserContext) getUserContext(), model);
					
				} else if (methodIdentifier != null && methodIdentifier == "ADD") {
					if (agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getContractTypeCode() != null
							|| !agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getContractTypeCode().equals("")) {
						model.setContractType(agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getContractTypeCode());
					}
					aprAprPfContractAcrAddrModel = getAgreementTemplateMaintenanceService()
							.getAgreementTemplateProducerFilterDataAddSearch((PPlusUserContext) getUserContext(), model);
					filterProducerList();
				}

				if (aprAprPfContractAcrAddrModel != null && aprAprPfContractAcrAddrModel.size() > 0) {
					totalRecordCount = Integer.valueOf(aprAprPfContractAcrAddrModel.size()).longValue();
				} else {
					FacesUtils.addErrorMessage(errorUtil.getMessage("no_record"));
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
			setFieldChangeInd(true);
		}
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null, "AgreementProducerFilter");
		FacesContext.getCurrentInstance().renderResponse();
	}

	private void resetSearchCriteria() {
		setProducerIdFrom("");
		setProducerIdTo("");
		setRegion("");
		setEffDateFrom(null);
		setEffDateTo(null);
		setPaymentMode(null);
		setStatus("");
		setContractType(null);
		setProducerType("");
		setHierarchyLevel(null);
		setOfficeId("");
	}

	private String validateSearch() {
		if ((getProducerIdFrom() == null || getProducerIdFrom().trim().equals("")) && getProducerIdTo() != null
				&& !getProducerIdTo().trim().equals("")) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_prod_id_from"));
			return "failure";
		}

		if ((getProducerIdFrom() != null && !getProducerIdFrom().trim().equals(""))
				&& (getProducerIdTo() == null || getProducerIdTo().trim().equals(""))) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_prod_id_to"));
			return "failure";
		}

		if ((getProducerIdFrom() != null && !getProducerIdFrom().trim().equals(""))
				&& (getProducerIdTo() != null && !getProducerIdTo().trim().equals(""))) {
			int compareProd = getProducerIdFrom().trim().compareToIgnoreCase(getProducerIdTo().trim());
			if (compareProd > 0) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("invalid_prod_num_range"));
				return "failure";
			}
		}

		if (getEffDateFrom() == null && getEffDateTo() != null) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_eff_dte_from"));
			return "failure";
		}

		if (getEffDateTo() == null && getEffDateFrom() != null) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_eff_dte_to"));
			return "failure";
		}

		if (getEffDateTo() != null && getEffDateFrom() != null) {
			if (getEffDateTo().before(getEffDateFrom())) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("eff_dte_to_bef_frm"));
				return "failure";
			}
		}

		return "success";
	}

	public void selectAllChanged(ValueChangeEvent event) throws BusinessObjectException {
		if (event.getPhaseId() == PhaseId.ANY_PHASE) {
			event.setPhaseId(PhaseId.UPDATE_MODEL_VALUES);
			event.queue();
		}

		if (event.getPhaseId() == PhaseId.UPDATE_MODEL_VALUES) {
			if (selectAllClicked != null && selectAllClicked.equals("Y")) {
				if (event.getNewValue() != null && !event.getNewValue().toString().trim().equals("")) {
					if (event.getNewValue().equals(true)) {
						for (int i = 0; i < aprAprPfContractAcrAddrModel.size(); i++) {
							AprAprPfContractAcrAddrModel model = (AprAprPfContractAcrAddrModel) aprAprPfContractAcrAddrModel.get(i);
							model.setProducerSelected(true);
						}
						selectedRecordCount = Integer.valueOf(aprAprPfContractAcrAddrModel.size()).longValue();
					}
					if (event.getOldValue() != null && event.getOldValue().equals(true) && event.getNewValue().equals(false)) {
						for (int i = 0; i < aprAprPfContractAcrAddrModel.size(); i++) {
							AprAprPfContractAcrAddrModel model = (AprAprPfContractAcrAddrModel) aprAprPfContractAcrAddrModel.get(i);
							model.setProducerSelected(false);
						}
						selectedRecordCount = 0l;
					}
					selectAllClicked = null;
				}
			}
		}
	}

	public void producerSelected(ValueChangeEvent event) throws BusinessObjectException {
		if(selectedRecordCount == null)	
			selectedRecordCount = (long) 0;
		
		if (event.getNewValue() != null && !event.getNewValue().toString().trim().equals("")) {
			if (event.getNewValue().equals(true))
				selectedRecordCount = selectedRecordCount + 1;

			if (event.getOldValue() != null && event.getOldValue().equals(true) && event.getNewValue().equals(false))
				selectedRecordCount = selectedRecordCount - 1;

			if (selectedRecordCount == totalRecordCount)
				setSelectAll(true);
			else 
				setSelectAll(false);

		}
	}

	public String getEffectiveDate() throws DataAccessException, BusinessException {
		AprModel model = (AprModel) getBean("aprModel");
		model.setAgentId(agentId);
		model.setCompanyCode(companyCode);
		List<AprModel> aprModel = getAgreementTemplateMaintenanceService().getEffDateFromAPR(model, getUserContext());
		if (aprModel != null) {
			for (AprModel tempModelForEffectiveDate : aprModel) {
				if (tempModelForEffectiveDate.getEffectiveDte() != null) {
					if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getEffectiveDate()
							.before(tempModelForEffectiveDate.getEffectiveDte())) {
						return "failure";
					}
				}
			}
		}
		return "success";
	}

	private String updateAgreementTemplateData(ServiceParam param) {

		if (methodIdentifier != null && methodIdentifier == "UPDATE") {
			if (update()) {
				methodIdentifier = null;
				if (currentPage.equalsIgnoreCase("ProducerFilter")) {
					setCurrentPage("");
					return "AgreementTemplateMaintenance";
				} else
					return "AgreementTemplateMaintenance";
			}
		} else if (methodIdentifier != null && methodIdentifier == "ADD") {
			if (add()) {
				methodIdentifier = null;
				if (currentPage.equalsIgnoreCase("ProducerFilter")) {
					setCurrentPage("");
					return "AgreementTemplateMaintenance";
				} else
					return "AgreementTemplateMaintenance";
			}
		}

		return "success";
	}

	/**
	 * Returns the JSF UI component for the CascadingErrorRecord table.
	 * @return the JSF UI component for the CascadingErrorRecord table.
	 */
	@Override
	public CustomHtmlDataTable getCascadingErrorRecordTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("cascadingUpdateReportModalDialogForm:CascadingErrorRecord"); 
	}
	
	@Override
	public String generateExcelFileToExportAprAprPfContractAcrAddrModelData() {
		Workbook workbook = new XSSFWorkbook();
		Sheet sheet = workbook.createSheet("AgreementFilter");
		addColumnsInExcelSheet(sheet, 0);
		addRowsInExcelSheet(sheet, 1);
		try {
			OutputStream os = getOutputStreamToExportFile("application/ms-excel", "Agreement Filter Data.xlsx");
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
	 * @param rowNum
	 *            row number in which columns need to be added.
	 */
	private void addColumnsInExcelSheet(Sheet sheet, int rowNum) {
		List<String> columnNames = new ArrayList<String>();
		columnNames.add("Producer ID");
		columnNames.add("Producer Name");
		columnNames.add("Tax ID");
		columnNames.add("Producer Effective Date");
		columnNames.add("Producer Status");
		columnNames.add("Producer Type");
		columnNames.add("Office ID");
		columnNames.add("Contract Type");
		columnNames.add("Profile");
		columnNames.add("Hierarchy Level");
		columnNames.add("State Code");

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
	 * @param rowNum
	 *            Starting index of row from which all rows need to be added.
	 */
	private void addRowsInExcelSheet(Sheet sheet, int rowNum) {

		@SuppressWarnings("unchecked")
		List<AprAprPfContractAcrAddrModel> aprAprPfContractAcrAddrModelList = getAprAprPfContractAcrAddrModel();
		Row row = null;
		Cell cell = null;
		for (int i = 0; i < aprAprPfContractAcrAddrModelList.size(); i++) {
			if(((AprAprPfContractAcrAddrModel) aprAprPfContractAcrAddrModelList.get(i)).isProducerSelected() == true){
				int colNum = 0;
				row = sheet.createRow(rowNum++);
				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(((AprAprPfContractAcrAddrModel) aprAprPfContractAcrAddrModelList.get(i)).getProducerId());

				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(((AprAprPfContractAcrAddrModel) aprAprPfContractAcrAddrModelList.get(i)).getProducerName());

				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(((AprAprPfContractAcrAddrModel) aprAprPfContractAcrAddrModelList.get(i)).getTaxId());

				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(DateHelper.toFormattedString(aprAprPfContractAcrAddrModelList.get(i).getEffectiveDte()));

				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(SelectHelper.getDisplayValue(getUserContext(), "StatusCode", aprAprPfContractAcrAddrModelList.get(i).getAgentStatus()).toUpperCase());

				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(SelectHelper.getDisplayValue(getUserContext(), "AgentType", aprAprPfContractAcrAddrModelList.get(i).getProducerType()).toUpperCase());

				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(((AprAprPfContractAcrAddrModel) aprAprPfContractAcrAddrModelList.get(i)).getOfficeId());
				
				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(((AprAprPfContractAcrAddrModel) aprAprPfContractAcrAddrModelList.get(i)).getContractType());
				
				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(((AprAprPfContractAcrAddrModel) aprAprPfContractAcrAddrModelList.get(i)).getProfile());
				
				if(((AprAprPfContractAcrAddrModel) aprAprPfContractAcrAddrModelList.get(i)).getHierarchyLevel() != null ){
					cell = row.createCell(colNum++);
					cell.setCellType(CellType.STRING);
					cell.setCellValue(((AprAprPfContractAcrAddrModel) aprAprPfContractAcrAddrModelList.get(i)).getHierarchyLevel());
					}else{
						cell = row.createCell(colNum++);
						cell.setCellType(CellType.STRING);
						cell.setCellValue("");
					}
				
				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(((AprAprPfContractAcrAddrModel) aprAprPfContractAcrAddrModelList.get(i)).getStateCode());

			}
		}
	}
}
