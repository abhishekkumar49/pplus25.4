package com.csc.fsg.life.webapp.pplus.policy;

import java.sql.SQLException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.PolhierPprModel;
import com.csc.fsg.life.pplus.arch.bo.PolhierPprModelImpl;
import com.csc.fsg.life.pplus.arch.bo.PolicyProducerDetails;
import com.csc.fsg.life.pplus.arch.bo.PolicyProducerOverview;
import com.csc.fsg.life.pplus.arch.bo.SearchRequest;
import com.csc.fsg.life.pplus.arch.service.PolicyProducerQTService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.webapp.pplus.search.DetailedSearchCustomBackingBean;
import com.csc.fsg.life.webapp.sliders.QuickTabBackingBean;
import com.csc.fsg.life.webapp.util.FacesUtils;

/*Modifications: ENH1160, PPLUS-1816, T0199, PPLUSDEV-8004 */

public class PolicyProducerQTCustomBackingBean extends
PolicyProducerQTBackingBean {
	
	private List<PolhierPprModel> results =null;
	private QuickTabBackingBean quickTabBackingBean;
	public QuickTabBackingBean getQuickTabBackingBean() { return quickTabBackingBean; }
	public void setQuickTabBackingBean(QuickTabBackingBean qt) { quickTabBackingBean = qt; }

	@Override
	public void init() throws BusinessException {
		if (!isInitialized()) {
			super.init();
			quickTabBackingBean.setActiveTab("PolicyProducerSlider");
			//if(policyProducerOverview == null){
				loadDefaultValues();
				try {
					initialize();
				} catch (ParseException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			//}
		}
	}

	/**
	 * Loads the default values on startup
	 * @throws BusinessObjectException 
	 */
	private void loadDefaultValues() throws BusinessObjectException{
		if (policyProducerOverview == null) {
			policyProducerOverview = (PolicyProducerOverview)getBean("policyProducerOverview");
			policyProducerOverview.init(getUserContext());
		}
		if (policyProducerDetails == null) {
			policyProducerDetails = (PolicyProducerDetails)getBean("policyProducerDetails");
			policyProducerDetails.init(getUserContext());
		}
	}

	/**
	 * Initialization Block
	 * @throws BusinessObjectException	 * 
	 */
	private void initialize() throws BusinessObjectException, ParseException {

		ServiceParam param = buildServiceParam();
		PolicyProducerQTService policyProducerQTService = getPolicyProducerQTService();
		PolicyCommission policyCommission = ((PPlusUserContext)getUserContext()).getCurrentPolicy();

		PolhierPprModel polhierPprModel = new PolhierPprModelImpl();
		polhierPprModel.init(getUserContext());
		polhierPprModel.setCompanyCode(policyCommission.getCompanyCode());
		polhierPprModel.setPolicyNumber(DAOUtils.getJustifiedString(policyCommission.getPolicyNumber(),15));
		
		try {
			results = policyProducerQTService.findPolicyProducer(polhierPprModel, param);
		} catch (DataAccessException e) {
            if (e.getCause() instanceof SQLException) {
                String sqlState = ((SQLException) e.getCause()).getSQLState();
                FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
            } else {
                e.printStackTrace();
                FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
            }
		} catch(Exception e) {
			FacesUtils.addErrorMessage(e.getMessage());
		}
		populateDetails();
	}

	/**
	 * Populates the detailed BO with the Model
	 * @throws BusinessObjectException
	 * @throws ParseException 
	 */
	private void populateDetails() throws BusinessObjectException, ParseException {
		List<PolicyProducerDetails> policyProducerDetailsList = null;; 

		if (results!=null) {
			policyProducerDetailsList = new ArrayList<PolicyProducerDetails>();
			for (Iterator<PolhierPprModel> iterator = results.iterator(); iterator.hasNext();) {
				PolhierPprModel resultPolhierPprModel = (PolhierPprModel) iterator.next();
				
				if (resultPolhierPprModel.getTerminationDte().equals(DateHelper.parseDate("12/31/9999", "mmddyyyy")))
					resultPolhierPprModel.setTerminationDte(null);							
				{
					PolicyProducerDetails policyProducerDetailsLocal = (PolicyProducerDetails)getBean("policyProducerDetails");
					policyProducerDetailsLocal.setFySplit(resultPolhierPprModel.getCommPctSplit1st().longValue());
					policyProducerDetailsLocal.setLevel(resultPolhierPprModel.getHierarchyLevel());
					policyProducerDetailsLocal.setProducerGroup(resultPolhierPprModel.getProducerGrpCode());
					policyProducerDetailsLocal.setProducerID(resultPolhierPprModel.getAgentId());
					policyProducerDetailsLocal.setProfile(resultPolhierPprModel.getAgentProfile());
					policyProducerDetailsLocal.setRenSplit(resultPolhierPprModel.getCommPctSplitRnl().longValue());
					policyProducerDetailsLocal.setRole(resultPolhierPprModel.getLvl1AgentRoleCd());
					policyProducerDetailsLocal.setWaProducerID(resultPolhierPprModel.getLevel1AgentId());
					policyProducerDetailsLocal.setWaProfile(resultPolhierPprModel.getLevel1AgentPro());				
					
					policyProducerDetailsLocal.setAbcCommisions(resultPolhierPprModel.getAssetBasedComm());
				    policyProducerDetailsLocal.setCoiCommissions(resultPolhierPprModel.getCoiCommissions());
				    
				    String formattedCommRateOvveride = formatCommRateOverride(resultPolhierPprModel.getCommRate().toString());
					policyProducerDetailsLocal.setCommRateOverride(Double.valueOf(formattedCommRateOvveride));
					policyProducerDetailsLocal.setExpenseAllowance(resultPolhierPprModel.getExpenseAllowances());
					Double fyCommissions = resultPolhierPprModel.getCat1Comm()+resultPolhierPprModel.getCat2Comm()+resultPolhierPprModel.getCat3Comm()+resultPolhierPprModel.getDumpInComm();
					policyProducerDetailsLocal.setFyCommissions(fyCommissions);
					Double renCommissions = resultPolhierPprModel.getRenewCat1Comm()+resultPolhierPprModel.getRenewCat2Comm()+resultPolhierPprModel.getRenewCat3Comm()+resultPolhierPprModel.getRenewDumpinComm();
					policyProducerDetailsLocal.setRenCommissions(renCommissions);
					Double serviceFees = resultPolhierPprModel.getSfeeCat1Comm()+resultPolhierPprModel.getSfeeCat2Comm()+resultPolhierPprModel.getSfeeCat3Comm()+resultPolhierPprModel.getSfeeDumpInComm();
					policyProducerDetailsLocal.setServiceFees(serviceFees);
					policyProducerDetailsLocal.setSurrenderedCommissions(resultPolhierPprModel.getSurrenderedComm());
					policyProducerDetailsLocal.setSurrenderedExpAllowance(resultPolhierPprModel.getSurrExpAllowance());
					policyProducerDetailsLocal.setTableEntryOverride(resultPolhierPprModel.getTblEntryOride());
					policyProducerDetailsLocal.setSkipCommissionCalc(resultPolhierPprModel.getSkipCalcInd());
					policyProducerDetailsList.add(policyProducerDetailsLocal);
				}
			}
		}
		policyProducerOverview.setPolicyProducerDetails(policyProducerDetailsList);
	}
	
	private String formatCommRateOverride(String commRateOverride) {
		if (commRateOverride.length() < 9) {
			commRateOverride = leftPad(commRateOverride, (9 - commRateOverride.length()), '0');
		}
		return commRateOverride.substring(0, 3) + "." + commRateOverride.substring(3, 6);
	}
	
	/**
     * Left pad a String with a specified character..</p>
     *
     * @param str  the String to pad out, may be null
     * @param size  the size to pad to
     * @param padChar  the character to pad with
     * @return left padded String 
     */
	private String leftPad(String str, int size, char padChar) {
		StringBuffer buffer = new StringBuffer();
		for (int i = 0; i < size; i++)
			buffer.append(padChar);
		return buffer.toString() + str.trim();
	}

	/**
	 * Value Change Event for the Row clicked by user.
	 * 
	 * @param ValueChangeEvent
	 * @throws ServiceManagerException,
	 *             BusinessException
	 */
	public void policyProducerDetailsSelectedRowChanged(ValueChangeEvent event)
		throws ServiceManagerException, BusinessException {
		if (event.getNewValue() != null && !event.getNewValue().toString().equals("")) {
			UIComponent component = event.getComponent();
			if (component instanceof UIInput) {
				UIInput input = (UIInput) component;
				input.updateModel(FacesContext.getCurrentInstance());
			}

			if (getPolicyProducerDetailsSelectedObject() != null) {
				PolicyProducerDetails policyProducerDetailsLocal = getPolicyProducerDetailsSelectedObject();
				policyProducerDetails.setAbcCommisions(policyProducerDetailsLocal.getAbcCommisions());
				policyProducerDetails.setCoiCommissions(policyProducerDetailsLocal.getCoiCommissions());
				policyProducerDetails.setCommRateOverride(policyProducerDetailsLocal.getCommRateOverride());
				policyProducerDetails.setExpenseAllowance(policyProducerDetailsLocal.getExpenseAllowance());
				policyProducerDetails.setFyCommissions(policyProducerDetailsLocal.getFyCommissions());
				policyProducerDetails.setRenCommissions(policyProducerDetailsLocal.getRenCommissions());
				policyProducerDetails.setServiceFees(policyProducerDetailsLocal.getServiceFees());
				policyProducerDetails.setSurrenderedCommissions(policyProducerDetailsLocal.getSurrenderedCommissions());
				policyProducerDetails.setSurrenderedExpAllowance(policyProducerDetailsLocal.getSurrenderedExpAllowance());
				policyProducerDetails.setTableEntryOverride(policyProducerDetailsLocal.getTableEntryOverride());
				setSkipCommissionCalc(policyProducerDetailsLocal.getSkipCommissionCalc());
			}
			FacesContext
			.getCurrentInstance()
			.getApplication()
			.getNavigationHandler()
			.handleNavigation(FacesContext.getCurrentInstance(), null, null);

			FacesContext.getCurrentInstance().renderResponse();
		}
	}
	
	/**
	 * When the user selects a record from the producer ID index,
	 * selects a page to view and clicks on the View Producer button, 
	 * a Producer ID search will be invoked using the Producer ID selected. 
	 * As a result, the corresponding data for that Producer ID 
	 * and the page selected by the user will be displayed
	 * @return The JSF navigation ID to forward to.  
	 */
	public String viewProducer() {
		producerSearch();		
		quickTabBackingBean.setActiveTab(null);
		quickTabBackingBean.setWidth(23);
		return navigateTo;
	}
	
	private String producerSearch() {
		PolicyProducerDetails selectedProducer = getPolicyProducerDetailsSelectedObject();

		// This should never happen, since the page forces a Producer row to be
		// selected at all times.
		if (selectedProducer == null)
			return null;

		// Use Detailed Search backing bean to establish session context
		// matching the selected producer.
		DetailedSearchCustomBackingBean searchBean = (DetailedSearchCustomBackingBean) FacesUtils
				.getManagedBean("DetailedSearchBackingBean");

		try {
			searchBean.init();
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}

		SearchRequest searchRequest = searchBean.getSearchRequest();
		searchRequest.setCompanyCode(getUserContext().getCompanyCode());
		searchRequest.setProducerId(selectedProducer.getProducerID());
		searchRequest.setAccountId("");
		searchRequest.setOfficeId("");
		searchRequest.setSocialSecurityNumber("");
		return searchBean.search();		
	}		
}