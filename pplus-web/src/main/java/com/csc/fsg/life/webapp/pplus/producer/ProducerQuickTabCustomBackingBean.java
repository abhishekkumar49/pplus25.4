package com.csc.fsg.life.webapp.pplus.producer;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;
import jakarta.faces.model.SelectItem;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.BusinessMessage;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AddrMprAprpfModel;
import com.csc.fsg.life.pplus.arch.bo.AgtccModel;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.PcrxrefModel;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.bo.SearchRequest;
import com.csc.fsg.life.pplus.arch.service.ClassicSearchService;
import com.csc.fsg.life.pplus.arch.service.OfficeNotepadService;
import com.csc.fsg.life.pplus.arch.service.ProducerQuickTabService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.pplus.producer.bo.NotepadMain;
import com.csc.fsg.life.webapp.pplus.common.PPlusSessionData;
import com.csc.fsg.life.webapp.pplus.search.DetailedSearchCustomBackingBean;
import com.csc.fsg.life.webapp.sliders.QuickTabBackingBean;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications: ENH1160, T0202, T0199, PPLUS-2501, PPLUS-2489, PPLUS-2502 */

/**
 **/
public class ProducerQuickTabCustomBackingBean extends
		ProducerQuickTabBackingBean {
	private QuickTabBackingBean quickTabBackingBean;
	Map<String, String> quickTabValues = null;
	public AprModel firstRecord;	

	public QuickTabBackingBean getQuickTabBackingBean() {
		return quickTabBackingBean;
	}

	public void setQuickTabBackingBean(QuickTabBackingBean qt) {
		quickTabBackingBean = qt;
	}	

	/**
	 * Lifecycle method used to initialize any beans prior to page load.
	 * 
	 * @throws BusinessException
	 *             If there is an exception during initialization.
	 */
	@Override
	public void init() throws BusinessException {
		if (!isInitialized()) {
			super.init();

			if (FacesUtils.getSessionAttribute("quickTabValues") != null) {
				quickTabValues = (HashMap<String, String>) FacesUtils
						.getSessionAttribute("quickTabValues");
			} else {
				quickTabValues = new HashMap<String, String>();
				FacesUtils
						.setSessionAttribute("quickTabValues", quickTabValues);
			}

			if (!quickTabValues.containsKey("pcrxrefModel_SelectedRow_Pos")) {
				quickTabValues.put("pcrxrefModel_SelectedRow_Pos",
						"PcrxrefModel_0");
			}
			if (!quickTabValues.containsKey("aprModel_SelectedRow_Pos")) {
				quickTabValues.put("aprModel_SelectedRow_Pos", "AprModel_0");
			}

			// Populate presentation-only fields via context.
			PPlusUserContext pplusUserContext = (PPlusUserContext) getUserContext();
			Producer producer = pplusUserContext.getCurrentProducer();

			// Now get all APRs with the same MSTR_AGENT_ID
			AprModel requestData = (AprModel) getBean("aprModel");
			requestData = (AprModel) getBean("aprModel");
			requestData.setCompanyCode(producer.getCompanyCode());
			requestData.setMstrAgentId(producer.getMstrAgentId());
			try {
				aprModel = ((ProducerQuickTabService) getService("producerQuickTabService"))
						.selectListFromAPR(getUserContext(), requestData);
				if (aprModel != null && aprModel.size() > 0) {
					for(int i=0; i<aprModel.size(); i++){
						if(((AprModel)aprModel.get(i)).getAgentId().equalsIgnoreCase(producer.getProducerId())){
							aprModel.add(0, aprModel.get(i));
							aprModel.remove(i+1);
							break;
						}
					}
					firstRecord = (AprModel) aprModel.get(0);
				}
				getPopulatedAprItem(((PPlusUserContext) getUserContext())
						.getCurrentProducer().getProducerId());
			} catch (DataAccessException e) {
                if (e.getCause() instanceof SQLException) {
                    String sqlState = ((SQLException) e.getCause()).getSQLState();
                    FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
                } else {
                    e.printStackTrace();
                    FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
                }
			}

			getPopulatedAccountList(producer.getProducerId());
		} else {
			/**
			 * Already initialized, just selecting another Agent ID and
			 * displaying the detail information
			 */

			if(getAprModelSelectedObject()!=null) {
				getPopulatedAprItem(getAprModelSelectedObject().getAgentId());
				
				// If we select any another agent id, clear the session object to
				// fetch the new policy records from the database.
				FacesUtils.removeSessionAttribute("pcrxrefModelSessionObj"); 
				// Get list of account
				getPopulatedAccountList(getAprModelSelectedObject().getAgentId());
			}
		}
		/**
		 * Setting item selection and retaining previous selected items.
		 */
		setAprModelSelectedRows(quickTabValues.get("aprModel_SelectedRow_Pos"));
		setPcrxrefModelSelectedRows(quickTabValues.get("pcrxrefModel_SelectedRow_Pos"));		
	}	

	private void getPopulatedAccountList(String agtId) {

		PcrxrefModel pcrXrefModelI = (PcrxrefModel) getBean("pcrXrefModel");
		pcrXrefModelI.setCompanyCode(getUserContext().getCompanyCode());
		pcrXrefModelI.setAgentID(agtId);

		try {
			if (FacesUtils.getSessionAttribute("pcrxrefModelSessionObj") != null) {
				pcrxrefModel = (List) FacesUtils.getSessionAttribute("pcrxrefModelSessionObj");
			} else {
				pcrxrefModel = ((ProducerQuickTabService) getService("producerQuickTabService"))
						.selectListFromPcrxref(pcrXrefModelI, getUserContext());
				FacesUtils.setSessionAttribute("pcrxrefModelSessionObj",pcrxrefModel);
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

	public String accountListLink() {
		producerSearch();
		// Display Producer Policy List page.
		return "POLICYLIST";
	}

	public String viewAccountLink() throws BusinessObjectException {

		PcrxrefModel ac = getPcrxrefModelSelectedObject();
		
		InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");

		inquiryRequest.setMasterId(DAOUtils.getJustifiedString(ac.getPolNumber().trim(),15));
		inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
		ServiceParam param = buildServiceParam();

		PolicyCommission polComm = null;
		try {
			polComm = (PolicyCommission) ((ClassicSearchService) getService("classicSearchService"))
					.findPolicy(param, inquiryRequest);
		} catch (DataAccessException e) {
            if (e.getCause() instanceof SQLException) {
                String sqlState = ((SQLException) e.getCause()).getSQLState();
                FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
            } else {
                e.printStackTrace();
                FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
            }
			return "";
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			return "";
		}
		
		// Set Note Severity of the selected Policy
		setNoteSeverity(ac.getPolNumber());

		// Set MODE info of the application
		PPlusSessionData sessionData = (PPlusSessionData) getSessionData();
		sessionData.initPolicy(polComm);

		// Quick Tabs need to be shown only on demand
		//quickTabBackingBean.setActiveTab("PolicyProducerSlider");
		quickTabBackingBean.setActiveTab(null);
		quickTabBackingBean.setWidth(23);
		return "GENERAL";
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
		AprModel selectedProducer = getAprModelSelectedObject();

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
		searchRequest.setProducerId(selectedProducer.getAgentId());
		searchRequest.setAccountId("");
		searchRequest.setOfficeId("");
		searchRequest.setSocialSecurityNumber("");
		return searchBean.search();		
	}

	public void aprModelSelectedRowChanged(ValueChangeEvent event) {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}

		// Update the detail
		if (getAprModelSelectedRows().trim().equalsIgnoreCase("")) {
			setAprModelSelectedRows(quickTabValues
					.get("aprModel_SelectedRow_Pos"));
		} else {
			quickTabValues.put("aprModel_SelectedRow_Pos",
					getAprModelSelectedRows());
		}
		
	}

	/**
	 * Row selection event
	 * @param event
	 */
	public void pcrxrefModelSelectedRowChanged(ValueChangeEvent event) {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}

		// Update the detail
		if (getPcrxrefModelSelectedRows().trim().equalsIgnoreCase("")) {
			setPcrxrefModelSelectedRows(quickTabValues
					.get("pcrxrefModel_SelectedRow_Pos"));
		} else {
			quickTabValues.put("pcrxrefModel_SelectedRow_Pos",
					getPcrxrefModelSelectedRows());
		}
		
	}

	public void getPopulatedAprItem(String agtId) {

		AddrMprAprpfModel model = (AddrMprAprpfModel) getBean("addrMprAprpfModel");
		AgtccModel agtccMod = (AgtccModel) getBean("agtccModel");

		if (getAprModelSelectedObject() != null) {

			model.setAgentId(getAprModelSelectedObject().getAgentId());
			model.setMstrAgentId(getAprModelSelectedObject().getMstrAgentId());

			setOffice(getAprModelSelectedObject().getAgencyNumber());
			setSexCode(getAprModelSelectedObject().getSexCode());
			if(getAprModelSelectedObject().getSexCode().trim().equalsIgnoreCase("E"))
				setTaxID(getAprModelSelectedObject().getCorpTaxNumber());
			else
				setTaxID(getAprModelSelectedObject().getTaxNumber());

			agtccMod.setAgentId(getAprModelSelectedObject().getAgentId());

		} else {
			model.setAgentId(firstRecord.getAgentId());
			model.setMstrAgentId(firstRecord.getMstrAgentId());

			setOffice(firstRecord.getAgencyNumber());
			setSexCode(firstRecord.getSexCode());
			
			if(firstRecord.getSexCode().trim().equalsIgnoreCase("E"))
				setTaxID(firstRecord.getCorpTaxNumber());
			else
				setTaxID(firstRecord.getTaxNumber());

			agtccMod.setAgentId(firstRecord.getAgentId());
		}

		setName(getFullName());

		agtccMod.setCompanyCode(getUserContext().getCompanyCode());
		model.setCompanyCode(getUserContext().getCompanyCode());
		
		try {
			addrMprAprpfModel = ((ProducerQuickTabService) getService("producerQuickTabService"))
					.selectFromAddrMprAprpf(model, getUserContext());

			/*String line5 = addrMprAprpfModel.getAddressLine5();
			if (line5 == null)
				line5 = "";
			else
				line5 = line5.trim();
			if (line5.length() > 30) {
				setCity(line5.substring(0, 30).trim());
				setState(line5.substring(30));
			} else {
				setCity(line5);
			}*/
			if (addrMprAprpfModel.getZipPostalCode() != null && addrMprAprpfModel.getZipPostalCode().length() > 5)
				addrMprAprpfModel.setZipPostalCode(addrMprAprpfModel.getZipPostalCode().substring(0, 5) + "-"
						+ addrMprAprpfModel.getZipPostalCode().substring(5));
			setCity(addrMprAprpfModel.getCityCode());
			setState(addrMprAprpfModel.getStateCode());
			setHomePhone("");
			setWorkPhone("");
			setEmail("");

			List<AgtccModel> agtCCList = new ArrayList<AgtccModel>();
			agtCCList = ((ProducerQuickTabService) getService("producerQuickTabService"))
					.selectListFromAGTCC(agtccMod, getUserContext());

			for (int i = 0; i < agtCCList.size(); i++) {
				if (agtCCList.get(i).getCommType().equalsIgnoreCase("HP"))
					setHomePhone(agtCCList.get(i).getCommNum());
				else if (agtCCList.get(i).getCommType().equalsIgnoreCase("WP"))
					setWorkPhone(agtCCList.get(i).getCommNum());
				else if (agtCCList.get(i).getCommType().equalsIgnoreCase("EM"))
					setEmail(agtCCList.get(i).getCommNum());
			}
			
			getDisplayName();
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

	public String getFullName() {
		StringBuffer name = new StringBuffer();
		AprModel selectedRow;
		if (getAprModelSelectedObject() != null) {
			selectedRow = getAprModelSelectedObject();
		} else {
			selectedRow = firstRecord;
		}

		// If corp, just return it.
		if (selectedRow.getCorporateName() != null)
		{
			if(selectedRow.getCorporateName().trim().length()>0)
				return selectedRow.getCorporateName();
		}

		// Build full name for individual
		if (selectedRow.getNamePrefix() != null) {
			name.append(selectedRow.getNamePrefix());
			name.append(" ");
		}
		if (selectedRow.getFirstName() != null) {
			name.append(selectedRow.getFirstName());
			name.append(" ");
		}
		if (selectedRow.getMiddleName() != null) {
			name.append(selectedRow.getMiddleName());
			name.append(" ");
		}
		if (selectedRow.getLastName() != null) {
			name.append(selectedRow.getLastName());
			name.append(" ");
		}
		if (selectedRow.getNameSuffix() != null)
			name.append(selectedRow.getNameSuffix());

		return name.toString();
	}
	
	public void getDisplayName(){
		List<SelectItem> states = getStateOptions();
		List<SelectItem> sexList = getSexCodeOptions();
		List<SelectItem> payFreqList = getAddrMprAprpfModelFrequencyCodeOptions();
		List<SelectItem> payMethodList = getAddrMprAprpfModelPaymentMethodOptions();
		for(int i=0;i<states.size();i++){
			SelectItem selectedEvent = states.get(i);
			if(selectedEvent.getValue().equals(getState())){
				setState(selectedEvent.getLabel());
				break;
			}
		}
		for(int i=0;i<sexList.size();i++){
			SelectItem selectedEvent = sexList.get(i);
			if(selectedEvent.getValue().equals(getSexCode())){
				setSexCode(selectedEvent.getLabel());
				break;
			}
		}
		for(int i=0;i<payFreqList.size();i++){
			SelectItem selectedEvent = payFreqList.get(i);
			if(selectedEvent.getValue().equals(addrMprAprpfModel.getFrequencyCode().trim())){
				addrMprAprpfModel.setFrequencyCode(selectedEvent.getLabel());
				break;
			}
		}
		for(int i=0;i<payMethodList.size();i++){
			SelectItem selectedEvent = payMethodList.get(i);
			if(selectedEvent.getValue().equals(addrMprAprpfModel.getPaymentMethod())){
				addrMprAprpfModel.setPaymentMethod(selectedEvent.getLabel());
				break;
			}
		}
	}
	
	public boolean isNavigationDisabled()
	{
		if(!pcrxrefModelTableModel.isEmpty())
			return getPcrxrefModelSelectedObject() == null;
		else
			return true;
	}
	
	public boolean isProducerNavigationDisabled() {
		if (getAprModelSelectedRows() != null && !getAprModelSelectedRows().equals(""))
			return getAprModelSelectedObject() == null;
		else
			return true;
	}
	
	public void setNoteSeverity(String polNumber) throws BusinessObjectException
	{
		NotepadMain notepadMain=(NotepadMain)getBean("notepadMain");
		InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
		ServiceParam param = buildServiceParam();
		inquiryRequest.init(getUserContext());
		
		inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
		inquiryRequest.setPplusPolNum(DAOUtils.getJustifiedString(polNumber, 15));  
		try{
			notepadMain = (NotepadMain)((OfficeNotepadService)getService("officeNotepadService")).inquireNotepads(param, inquiryRequest);
			int x=0;
		for(int i=0;i<notepadMain.getNotepadMainNotepadArea().size();i++)
		{
			if(notepadMain.getNotepadMainNotepadArea().get(i).getEndDate()==null || notepadMain.getNotepadMainNotepadArea().get(i).getEndDate().after(new Date())){	
				String severity = notepadMain.getNotepadMainNotepadArea().get(i).getNoteSeverity();
				if(severity.equalsIgnoreCase("C"))
					severity="3";
				else if (severity.equalsIgnoreCase("M"))
					severity="2";
				else if (severity.equalsIgnoreCase("G"))
					severity="1";
				 x=(severity != null && Integer.parseInt(severity) > x)? (Integer.parseInt(severity)):x;
			}
		}
		
		FacesUtils.setSessionAttribute("colourSeverity", x);
		}
		catch (BusinessException e)
		{
	 		String errorCode = ((BusinessMessage)(e.getMessages().get(0))).getCode();
	 		if(errorCode == null || !errorCode.equalsIgnoreCase("S888"))
	 			FacesUtils.addErrorMessages(e);
	 		else
	 			FacesUtils.setSessionAttribute("colourSeverity", 0);
		}
	}	
	
	/**
	 * An override of the base class is provided in order to add logic required to sort
	 * the dropdown options.
	 * 
	 * @return A list of options to populate the dropdown <em>Page To View</em>
	 *         in the Producer Quick.
	 */
	@Override
	public List<SelectItem> getNavigateToOptions()
	{
		DetailedSearchCustomBackingBean detailedSearchBean = (DetailedSearchCustomBackingBean) FacesUtils
				.getManagedBean("DetailedSearchBackingBean");
		return detailedSearchBean.getProducerTypeOfSearchOptions();
	}
}