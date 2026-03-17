package com.csc.fsg.life.webapp.pplus.search;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

import jakarta.faces.model.SelectItem;

import org.springframework.beans.support.MutableSortDefinition;
import org.springframework.beans.support.PropertyComparator;
import org.springframework.dao.DataAccessException;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.Agency;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.PrhiModel;
import com.csc.fsg.life.pplus.arch.bo.RulesLookup;
import com.csc.fsg.life.pplus.arch.bo.RulesLookupImpl;
import com.csc.fsg.life.pplus.arch.service.ProductGroupIndexService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.ContractInq;
import com.csc.fsg.life.pplus.producer.bo.MasterRecordChange;
import com.csc.fsg.life.webapp.pplus.common.PPlusSessionData;
import com.csc.fsg.life.webapp.sliders.QuickTabBackingBean;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;

/* Modifications: T0180, ENH1260, ENH1261, T0202, PPLUS-2507, PPLUS-2147, PPLUSDEV-5647,PPLUSDEV-21568 */

public class CompRuleLookupCustomBackingBean extends CompRuleLookupBackingBean {

	private FacesErrorUtil errorUtil = null;

	// Inquiry
	InquiryRequest inquiryReq;
	MasterRecordChange masterRecordChange;

	private QuickTabBackingBean quickTabBackingBean;

	public QuickTabBackingBean getQuickTabBackingBean() {
		return quickTabBackingBean;
	}

	public void setQuickTabBackingBean(QuickTabBackingBean qt) {
		quickTabBackingBean = qt;
	}

	private List<SelectItem> rulesLookupPlanCodeOptions = null;

	ContractInq contractInq;

	/** Non-Business Object field for property ob2RulesMessage. */
	protected String ob2RulesMessage;

	/** Non-Business Object field for property ob3RulesMessage. */
	protected String ob3RulesMessage;

	/** Non-Business Object field for property obDRulesMessage. */
	protected String obDRulesMessage;

	/** Non-Business Object field for property ob8RulesMessage. */
	protected String ob8RulesMessage;

	/** Non-Business Object field for property ob9RulesMessage. */
	protected String ob9RulesMessage;

	/** Non-Business Object field for property obqRulesMessage. */
	protected String obqRulesMessage;

	/** Non-Business Object field for property obbRulesMessage. */
	protected String obbRulesMessage;

	/** Non-Business Object field for property ob4RulesMessage. */
	protected String ob4RulesMessage;

	/** Non-Business Object field for property obfRulesMessage. */
	protected String obfRulesMessage;

	/** Non-Business Object field for property obgRulesMessage. */
	protected String obgRulesMessage;

	/** Non-Business Object field for property obhRulesMessage. */
	protected String obhRulesMessage;

	/** Non-Business Object field for property ob4RulesMessage. */
	protected String obiRulesMessage;

	/** Non-Business Object field for property ob4RulesMessage. */
	protected String objRulesMessage;

	/** Non-Business Object field for property rulesLookupTrxType. */
	protected String rulesLookupTrxType;

	/** List supporting table for object RateOverrides. */
	protected List rateOverrides = new ArrayList();

	public boolean selectOverride;

	protected String rulesLookupAdvTrx;

	public boolean expenseAllownce;
	/** Non-Business Object field for property rulesLookupCommRateElement. */
	protected String rulesLookupCommRateElement;
	protected String rulesLookupCommRatePercent;

	protected boolean terminated;
	protected boolean select1;
	protected boolean select2;
	/** Non-Business Object field for property isRulesLookupInputDialogVisible. */
	protected boolean isRulesLookupInputDialogVisible;
	/** Non-Business Object field for property isRulesLookupPageVisible. */
	protected boolean isRulesLookupPageVisible;
	/** Non-Business Object field for property idChangeDisplay. */
	protected boolean idChangeDisplay;
	/** Non-Business Object field for property rulesLookupTrxType. */
	protected List<SelectItem> rulesLookupTrxTypeOptions;

	/** Non-Business Object field for property rulesLookupPayCode. */
	protected List<SelectItem> rulesLookupPayCodeOptions;

	/** Non-Business Object field for property rulesLookupPaynameType. */
	protected List<SelectItem> rulesLookupPaynameTypeOptions;

	/** Non-Business Object field for property rulesLookupStatutoryCompanyCode. */
	protected List<SelectItem> rulesLookupStatutoryCompanyCodeOptions;

	/** Non-Business Object field for property rulesLookupBusinessType. */
	protected List<SelectItem> rulesLookupBusinessTypeOptions;

	/** Non-Business Object field for property rulesLookupPremClassCode. */
	protected List<SelectItem> rulesLookupPremClassCodeOptions;

	/** Non-Business Object field for property rulesLookupTermReason. */
	protected List<SelectItem> rulesLookupTermReasonOptions;

	/** Non-Business Object field for property rulesLookupPayType. */
	protected List<SelectItem> rulesLookupPayTypeOptions;

	/** Non-Business Object field for property rulesLookupIntpremiumIndicator. */
	protected List<SelectItem> rulesLookupIntpremiumIndicatorOptions;

	/** Non-Business Object field for property rulesLookupChargebackEvent. */
	protected List<SelectItem> rulesLookupChargebackEventOptions;

	protected List<SelectItem> rulesLookupAdvTrxOptions;

	protected boolean tobcoModelTableModelRendered;

	/** List supporting table for object PrhiModel. */
	protected List<PrhiModel> prhiModelList = new ArrayList<PrhiModel>();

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
	 * Returns the IdChangeDisplay presentation only field. This field is not
	 * directly associated with a business object.
	 * 
	 * @return the IdChangeDisplay presentation only field.
	 * @see #setIdChangeDisplay
	 */
	public boolean getIdChangeDisplay() {
		return idChangeDisplay;
	}

	/**
	 * Sets the IdChangeDisplay presentation only field. This field is not directly
	 * associated with a business object.
	 * 
	 * @param value the new value for the IdChangeDisplay presentation only field.
	 * @see #getIdChangeDisplay
	 */
	public void setIdChangeDisplay(boolean value) {
		idChangeDisplay = value;
	}

	/**
	 * @return the select1
	 */
	public boolean getSelect1() {
		return select1;
	}

	/**
	 * @param select1 the select1 to set
	 */
	public void setSelect1(boolean select1) {
		this.select1 = select1;
	}

	/**
	 * @return the select2
	 */
	public boolean getSelect2() {
		return select2;
	}

	/**
	 * @param select2 the select2 to set
	 */
	public void setSelect2(boolean select2) {
		this.select2 = select2;
	}

	/**
	 * @return the terminated
	 */
	public boolean getTerminated() {
		return terminated;
	}

	/**
	 * @param terminated the terminated to set
	 */
	public void setTerminated(boolean terminated) {
		this.terminated = terminated;
	}

	/**
	 * @return the rulesLookupCommRatePercent
	 */
	public String getRulesLookupCommRatePercent() {
		return rulesLookupCommRatePercent;
	}

	/**
	 * @param rulesLookupCommRatePercent the rulesLookupCommRatePercent to set
	 */
	public void setRulesLookupCommRatePercent(String rulesLookupCommRatePercent) {
		this.rulesLookupCommRatePercent = rulesLookupCommRatePercent;
	}

	public String getRulesLookupCommRateElement() {
		return rulesLookupCommRateElement;
	}

	public void setRulesLookupCommRateElement(String rulesLookupCommRateElement) {
		this.rulesLookupCommRateElement = rulesLookupCommRateElement;
	}

	/**
	 * @return the expenseAllownce
	 */
	public boolean getExpenseAllownce() {
		return expenseAllownce;
	}

	/**
	 * @param expenseAllownce the expenseAllownce to set
	 */
	public void setExpenseAllownce(boolean expenseAllownce) {
		this.expenseAllownce = expenseAllownce;
	}

	/**
	 * @return the rulesLookupTrxType
	 */
	public String getRulesLookupTrxType() {
		return rulesLookupTrxType;
	}

	/**
	 * @param rulesLookupTrxType the rulesLookupTrxType to set
	 */
	public void setRulesLookupTrxType(String rulesLookupTrxType) {
		this.rulesLookupTrxType = rulesLookupTrxType;
	}

	public boolean isTobcoModelTableModelRendered() {
		return tobcoModelTableModelRendered;
	}

	public void setTobcoModelTableModelRendered(boolean tobcoModelTableModelRendered) {
		this.tobcoModelTableModelRendered = tobcoModelTableModelRendered;
	}

	/**
	 * @return the rulesLookupAdvTrx
	 */
	public String getRulesLookupAdvTrx() {
		return rulesLookupAdvTrx;
	}

	/**
	 * @param rulesLookupAdvTrx the rulesLookupAdvTrx to set
	 */
	public void setRulesLookupAdvTrx(String rulesLookupAdvTrx) {
		this.rulesLookupAdvTrx = rulesLookupAdvTrx;
	}

	public boolean getSelectOverride() {
		return selectOverride;
	}

	public void setSelectOverride(boolean selectOverride) {
		this.selectOverride = selectOverride;
	}

	/**
	 */
	public CompRuleLookupCustomBackingBean() {
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.search.DetailedSearchCustom");
	}

	/**
	 * Perform Office Search. Add Agency to the Context
	 * 
	 * @param agency
	 * @param compCode
	 * @return
	 * @throws DataAccessException
	 * @throws BusinessException
	 */
	private String performAgencySearch(String agency, String compCode) throws DataAccessException, BusinessException {
		ServiceParam param = buildServiceParam();

		PPlusSessionData sessionData = (PPlusSessionData) getSessionData();

		Agency requestData = (Agency) getBean("agency");
		requestData.setAgencyNumber(agency);
		requestData.setCompanyCode(compCode);

		Agency office = (Agency) getBean("agency");

		office = getCompRuleLookupService().findOfficeAgency(param, requestData);

		// Deal with null office id.
		if (office == null) {
			errorUtil.addBundleMessage("no_office");
			return "DETAILED_SEARCH";
		}

		// Set Type Of Search info of the application
		((PPlusUserContext) getUserContext()).setTypeOfSearch("OFFICEMAINTENAN");
		((PPlusUserContext) getUserContext()).clearContext();
		sessionData.initAgency(office);

		// If the Office slider isn't the currently open one, then open it.
		String activeTab = quickTabBackingBean.getActiveTab();
		if ((activeTab == null) || (activeTab.trim().length() == 0))
			quickTabBackingBean.setActiveTab("ProducerSlider");
		quickTabBackingBean.setActiveTab("ClassicSearchSlider");

		return "OFFICEMAINTENAN";
	}

	/**
	 * @return the inquiryRequest
	 */
	public InquiryRequest getInquiryReq() {
		return inquiryReq;
	}

	/**
	 * @param inquiryRequest the inquiryRequest to set
	 */
	public void setInquiryReq(InquiryRequest inquiryReq) {
		this.inquiryReq = inquiryReq;
	}

	public String searchCompRuleData() {
		try {

			if (contractType != null)
				rulesLookup.setContractsType(contractType.getValue().toString());
			if (planCode != null)
				rulesLookup.setPlanCode(planCode.getValue().toString());

			if (isBusinessRulesLookupDataValid()) {

				isRulesLookupInputDialogVisible = false;
				isRulesLookupPageVisible = true;
				// setSelectedPanel(null);
				retrieveIndicatedBusinessRules();
				setIdChangeDisplay(false);
				FacesUtils.setSessionAttribute("RulesLookUp", rulesLookup);
				return "COMPENSATION_BUSINESS_RULE_LOOKUP";
			}
		} catch (Exception e) {
			FacesUtils.addErrorMessage("Some error occured while searching the business rule");
			e.printStackTrace();
		}
		return "COMPRULE_SEARCH";
	}

	/**
	 * @return A flag indicating whether the data entered in the Business Rules
	 *         Lookup input dialog is valid.
	 */

	private boolean isBusinessRulesLookupDataValid() {
		boolean isValid = true;

		if (!StringUtils.hasText(rulesLookup.getTrxType())) {
			isValid = false;
			String message = "Please Select Transaction Type.";
			FacesUtils.addErrorMessage("rulesLookupTrxType", message);
		}

		if (rulesLookup.getEffDate() == null || rulesLookup.getEffDate().equals("")) {
			isValid = false;
			String message = "Please Enter the Effective Date.";
			FacesUtils.addErrorMessage("rulesLookupEffDate", message);
		}
		return isValid;
	}

	/**
	 * Retrieve business rules matching the input criteria indicated in the Rules
	 * Lookup Input modal dialog.
	 */

	private void retrieveIndicatedBusinessRules() throws Exception {
		// By default show OB4, and do not display
		// the related advisory message.
		isAdvancePlanFound = true;
		// buildBusinessRulesContentsDisplay();
	}

	/**
	 * @return Value of <em>Commission Option</em> translated to value taking a
	 *         possible blank selection into consideration.
	 */
	private String getCommissionOptionSelection() {
		String rulesLookupCommOption = rulesLookup.getCommOption();
		if (StringUtils.hasText(rulesLookupCommOption))
			return rulesLookupCommOption;
		else
			return "";
	}

	private String getCompanyCodeSelection() {
		String rulesLookupCompanyCode = rulesLookup.getCompanyCode();
		if (StringUtils.hasText(rulesLookupCompanyCode))
			return rulesLookupCompanyCode;
		else
			return "";
	}

	/**
	 * @return Value of <em>Role</em> translated to value taking a possible blank
	 *         selection into consideration.
	 */
	private String getRoleSelection() {
		String rulesLookupRole = rulesLookup.getRole();
		if (StringUtils.hasText(rulesLookupRole))
			return rulesLookupRole;
		else
			return "";
	}

	private String getPayNameCode() {
		String rulesLookupPayCode = rulesLookup.getPayCode();
		if (StringUtils.hasText(rulesLookupPayCode))
			return rulesLookupPayCode;
		else
			return "";
	}

	private boolean isAdvancePlanFound = false;

	/**
	 * @return A flag indicating whether Advance Plan information is found in the
	 *         currently selected agreement.
	 */
	public boolean isAdvancePlanFound() {
		return isAdvancePlanFound;
	}

	/**
	 * @return A flag indicating whether there is a message associated with table
	 *         TOB4O.
	 */
	public boolean isOb4RulesTableMessageFound() {
		return StringUtils.hasText(ob4RulesMessage);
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
	 *         TOB2O.
	 */
	public boolean isOb2RulesTableMessageFound() {
		return StringUtils.hasText(ob2RulesMessage);
	}

	/*
	 * private String caseSelectionTobco(TobcoModel tobco) { String returnTble = "";
	 * if (rulesLookup.getPremiumCategory() == null) return returnTble; if
	 * (rulesLookup.getPremiumCategory() != null &&
	 * rulesLookup.getPremiumCategory().equalsIgnoreCase("")) return
	 * rulesLookup.getPremiumCategory(); switch
	 * (Integer.parseInt(rulesLookup.getPremiumCategory())) { case 1: returnTble =
	 * tobco.getCommRateTbl1(); break; case 2: returnTble = tobco.getCommRateTbl2();
	 * break; case 3: returnTble = tobco.getCommRateTbl3(); break;
	 * 
	 * } return returnTble; }
	 * 
	 * private String caseSelectionTob2o(Tob2oModel tob2o) { String returnTble = "";
	 * if (rulesLookup.getPremiumCategory() == null) return returnTble; if
	 * (rulesLookup.getPremiumCategory() != null &&
	 * rulesLookup.getPremiumCategory().equalsIgnoreCase("")) return
	 * rulesLookup.getPremiumCategory(); switch
	 * (Integer.parseInt(rulesLookup.getPremiumCategory())) { case 1: returnTble =
	 * tob2o.getCommRateTbl1(); break; case 2: returnTble = tob2o.getCommRateTbl2();
	 * break; case 3: returnTble = tob2o.getCommRateTbl3(); break;
	 * 
	 * } return returnTble; }
	 */

	public String submitModalDialog() throws BusinessObjectException {

		try {
			isRulesLookupInputDialogVisible = false;
			isRulesLookupPageVisible = true;
			// setSelectedPanel(null);
			retrieveIndicatedBusinessRules();
			setIdChangeDisplay(false);
		} catch (Exception e) {
			FacesUtils.addErrorMessage("Some error occured while submitting");
			e.printStackTrace();
		}
		return "COMPENSATION_BUSINESS_RULE_LOOKUP";
	}

	public String cancelModalDialog() {

		setIdChangeDisplay(false);
		return null;
	}

	/**
	 * @param rulesLookupAdvTrxOptions the rulesLookupAdvTrxOptions to set
	 */
	public void setRulesLookupAdvTrxOptions(List<SelectItem> rulesLookupAdvTrxOptions) {
		this.rulesLookupAdvTrxOptions = rulesLookupAdvTrxOptions;
	}

	/**
	 * Build list of choices for rulesLookupTrxType.
	 * 
	 * @return the list of choices.
	 */
	public List<SelectItem> getRulesLookupTrxTypeOptions() {
		// return SelectHelper.setUpSelectItem(getUserContext(), "TrxType");

		rulesLookupTrxTypeOptions = new ArrayList<SelectItem>();

		SelectItem defaultItem = new SelectItem("ALL", "Default-****");
		SelectItem item1 = new SelectItem("", "--Select Transaction Type--");
		SelectItem itemPAC = new SelectItem("", "--Policy Add and Coverages--");
		SelectItem itemPPC = new SelectItem("", "--Policy/Producer Changes--");
		// SelectItem itemPD = new SelectItem("", "--Policy Delete--");
		SelectItem itemPE = new SelectItem("", "--Payments Events--");
		SelectItem itemAE = new SelectItem("", "--Advance Events--");
		SelectItem itemTER = new SelectItem("", "--Termination Events--");
		SelectItem itemCOI = new SelectItem("", "--Cost of Insurance--");
		SelectItem itemBC = new SelectItem("", "--Contract/Billing Change--");
		// Policy Add and Coverages

		SelectItem item3 = new SelectItem("EA", "EA");
		SelectItem item4 = new SelectItem("ER", "ER");
		SelectItem item5 = new SelectItem("GS", "GS");
		SelectItem item6 = new SelectItem("NEA", "NEA");
		SelectItem item7 = new SelectItem("NGS", "NGS");
		SelectItem item8 = new SelectItem("RPEA", "RPEA");

		// Policy/Producer Changes

		SelectItem item9 = new SelectItem("CHR", "CHR");
		SelectItem item10 = new SelectItem("CPH", "CPH");
		SelectItem item11 = new SelectItem("CPW", "CPW");

		// Policy Delete
		/*
		 * SelectItem item9 = new SelectItem("BE", "BE"); SelectItem item10 = new
		 * SelectItem("BR", "BR"); SelectItem item11 = new SelectItem("NBE", "NBE");
		 * SelectItem item12 = new SelectItem("NBR", "NBR"); SelectItem item13 = new
		 * SelectItem("NQR", "NQR"); SelectItem item14 = new SelectItem("PB", "PB");
		 * SelectItem item15 = new SelectItem("QR", "QR");
		 */

		// Payments
		SelectItem item16 = new SelectItem("ABC", "ABC");
		SelectItem item17 = new SelectItem("MA", "MA");
		SelectItem item18 = new SelectItem("ME", "ME");
		SelectItem item19 = new SelectItem("NA", "NA");
		SelectItem item20 = new SelectItem("NAI", "NAI");
		SelectItem item21 = new SelectItem("ND", "ND");
		SelectItem item22 = new SelectItem("NF", "NF");
		SelectItem item23 = new SelectItem("NP", "NP");
		SelectItem item24 = new SelectItem("NV", "NV");
		SelectItem item25 = new SelectItem("RA", "RA");

		// Advances

		SelectItem item26 = new SelectItem("AA", "AA");
		SelectItem item27 = new SelectItem("FA", "FA");
		SelectItem item28 = new SelectItem("NAA", "NAA");

		// Terminations
		SelectItem item29 = new SelectItem("NQA", "NQA");
		SelectItem item30 = new SelectItem("PA", "PA");
		SelectItem item31 = new SelectItem("PHF", "PHF");
		SelectItem item32 = new SelectItem("PJ", "PJ");
		SelectItem item33 = new SelectItem("QA", "QA");
		SelectItem item34 = new SelectItem("TA", "TA");
		SelectItem item35 = new SelectItem("TB", "TB");
		SelectItem item36 = new SelectItem("TL", "TL");
		SelectItem item37 = new SelectItem("TQ", "TQ");
		SelectItem item38 = new SelectItem("TY", "TY");
		SelectItem item39 = new SelectItem("TZ", "TZ");

		// Cost of Insurance

		SelectItem item40 = new SelectItem("XA", "XA");

		// Billing Change
		SelectItem item41 = new SelectItem("LBI", "LBI");
		SelectItem item42 = new SelectItem("LCI", "LCI");

		rulesLookupTrxTypeOptions.add(item1);
		rulesLookupTrxTypeOptions.add(defaultItem);
		rulesLookupTrxTypeOptions.add(itemPAC);
		rulesLookupTrxTypeOptions.add(item3);
		rulesLookupTrxTypeOptions.add(item4);
		rulesLookupTrxTypeOptions.add(item5);
		rulesLookupTrxTypeOptions.add(item6);
		rulesLookupTrxTypeOptions.add(item7);
		rulesLookupTrxTypeOptions.add(item8);
		rulesLookupTrxTypeOptions.add(itemPPC);
		rulesLookupTrxTypeOptions.add(item9);
		rulesLookupTrxTypeOptions.add(item10);
		rulesLookupTrxTypeOptions.add(item11);
		/*
		 * rulesLookupTrxTypeOptions.add(itemPD); rulesLookupTrxTypeOptions.add(item9);
		 * rulesLookupTrxTypeOptions.add(item10); rulesLookupTrxTypeOptions.add(item11);
		 * rulesLookupTrxTypeOptions.add(item12); rulesLookupTrxTypeOptions.add(item13);
		 * rulesLookupTrxTypeOptions.add(item14); rulesLookupTrxTypeOptions.add(item15);
		 */
		rulesLookupTrxTypeOptions.add(itemPE);
		rulesLookupTrxTypeOptions.add(item16);
		rulesLookupTrxTypeOptions.add(item17);
		rulesLookupTrxTypeOptions.add(item18);
		rulesLookupTrxTypeOptions.add(item19);
		rulesLookupTrxTypeOptions.add(item20);
		rulesLookupTrxTypeOptions.add(item21);
		rulesLookupTrxTypeOptions.add(item22);
		rulesLookupTrxTypeOptions.add(item23);
		rulesLookupTrxTypeOptions.add(item24);
		rulesLookupTrxTypeOptions.add(item25);
		rulesLookupTrxTypeOptions.add(itemAE);
		rulesLookupTrxTypeOptions.add(item26);
		rulesLookupTrxTypeOptions.add(item27);
		rulesLookupTrxTypeOptions.add(item28);
		rulesLookupTrxTypeOptions.add(itemTER);
		rulesLookupTrxTypeOptions.add(item29);
		rulesLookupTrxTypeOptions.add(item30);
		rulesLookupTrxTypeOptions.add(item31);
		rulesLookupTrxTypeOptions.add(item32);
		rulesLookupTrxTypeOptions.add(item33);
		rulesLookupTrxTypeOptions.add(item34);
		rulesLookupTrxTypeOptions.add(item35);
		rulesLookupTrxTypeOptions.add(item36);
		rulesLookupTrxTypeOptions.add(item37);
		rulesLookupTrxTypeOptions.add(item38);
		rulesLookupTrxTypeOptions.add(item39);
		rulesLookupTrxTypeOptions.add(itemCOI);
		rulesLookupTrxTypeOptions.add(item40);
		rulesLookupTrxTypeOptions.add(itemBC);
		rulesLookupTrxTypeOptions.add(item41);
		rulesLookupTrxTypeOptions.add(item42);

		if (rulesLookup.getTrxType() == null || rulesLookup.getTrxType().equalsIgnoreCase(""))
			rulesLookup.setTrxType(rulesLookupTrxTypeOptions.get(0).getLabel());

		return rulesLookupTrxTypeOptions;

	}

	/**
	 * Override in derived class if necessary to programmatically determine when the
	 * submit button is rendered.
	 * 
	 * @return true unless the page has been successfully submitted.
	 */
	@Override
	public boolean isSubmitRendered() {
		return false;
	}

	/**
	 * Override in derived class if necessary to programmatically determine when the
	 * delete button is rendered.
	 * 
	 * @return true unless the page has been successfully submitted.
	 */
	@Override
	public boolean isDeleteRendered() {
		return false;
	}

	/**
	 * Override in derived class if necessary to programmatically determine when the
	 * cancel button is rendered.
	 * 
	 * @return always true, override to change this behavior.
	 */
	@Override
	public boolean isCancelRendered() {
		return false;
	}

	/**
	 * Build list of choices for rulesLookupIssueState.
	 * 
	 * @return the list of choices.
	 */
	@Override
	public List<SelectItem> getRulesLookupIssueStateOptions() {
		List<SelectItem> issueStateList = new ArrayList<SelectItem>();
		issueStateList.add(new SelectItem("", "Not a Factor"));
		issueStateList.addAll(SelectHelper.setUpSelectItem(getUserContext(), getRulesLookup(), "issueState",
				getRulesLookup().getIssueState()));
		return issueStateList;
	}

	/**
	 * Get a list of suggestions for ContractTypeSuggestions.
	 *
	 * @param partialInput The partial input accumulated in the text control
	 *                     associated with the suggestion box, from which this
	 *                     method call is originating.
	 *
	 * @return The list of items used to populate the suggestion box associated with
	 *         ContractTypeSuggestions.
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

	/**
	 * Gets the ProductGroupIndexService business service.
	 * 
	 * @return The service.
	 */
	public ProductGroupIndexService getProductGroupIndexService() {
		return (ProductGroupIndexService) getService("productGroupIndexService");
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<SelectItem> getPlanCodeSuggestions(String partialInput) {
		PrhiModel prhiModel = (PrhiModel)getBean("prhiModel");
		List<PrhiModel> prhiList = new ArrayList<PrhiModel>();
		prhiModel.setCompanyCode(getUserContext().getCompanyCode());
		try {
			prhiList = getProductGroupIndexService().selectPlanCodeListFromPrhi(getUserContext(), prhiModel);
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
		prhiModelList = prhiList;
		List<String> plancodes = new ArrayList<String>();
		List<SelectItem> visibleOptions = new ArrayList<SelectItem>();
		try {
			Iterator<PrhiModel> it = prhiModelList.iterator();
			
			while (it.hasNext()) {
				plancodes.add(it.next().getPlanCode());
			}
			List<SelectItem> allOptions=SelectHelper.setUpSelectItem(plancodes);
			String input = (String) partialInput;
			input = input.toUpperCase();

			for (SelectItem option : allOptions) {
				if (option.getLabel().toUpperCase().startsWith(input))
					visibleOptions.add(option);
			}
			PropertyComparator.sort(visibleOptions, new MutableSortDefinition("label", true, true));
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
		}
		/*
		 * if (StringUtils.hasText(input)) { List<SelectItem> allOptions =
		 * getplanCodeOptions(); if (input.matches("^[\\*]+$")) {
		 * visibleOptions.addAll(allOptions); } else { input = input.toUpperCase(); for
		 * (SelectItem option : allOptions) if
		 * (option.getLabel().toUpperCase().startsWith(input))
		 * visibleOptions.add(option); }
		 * 
		 * PropertyComparator.sort(visibleOptions, new MutableSortDefinition("label",
		 * true, true)); }
		 */

		return visibleOptions;
	}

	/**
	 * @return A list of all valid contract types, as defined in AVM.
	 *//*
		 * private List<SelectItem> getplanCodeOptions() { List<SelectItem> allOptions =
		 * SelectHelper.setUpSelectItem(getUserContext(), "PlanCodes"); return
		 * allOptions; }
		 */
}
