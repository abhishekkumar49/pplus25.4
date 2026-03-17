package com.csc.fsg.life.webapp.pplus.logging;

import java.util.ArrayList;
import java.util.List;

import jakarta.faces.model.SelectItem;

import org.springframework.util.StringUtils;

import com.csc.fsg.life.avm.AllowableValuesHelper;
import com.csc.fsg.life.biz.bo.HistoryDetailItem;
import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManager;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.VlogModel;
import com.csc.fsg.life.pplus.arch.bo.VlogModelImpl;
import com.csc.fsg.life.pplus.arch.bo.VlogaModel;
import com.csc.fsg.life.pplus.arch.bo.VlogaModelImpl;
import com.csc.fsg.life.pplus.arch.bo.VlogeModel;
import com.csc.fsg.life.pplus.arch.bo.VlogeModelImpl;
import com.csc.fsg.life.pplus.arch.bo.VlogsModel;
import com.csc.fsg.life.pplus.arch.bo.VlogsModelImpl;
import com.csc.fsg.life.pplus.arch.bo.VlogtModel;
import com.csc.fsg.life.pplus.arch.bo.VlogtModelImpl;
import com.csc.fsg.life.security.SecurityException;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications: T0190, PPLUS-659 */

public class HostLoggingCustomBackingBean 
	extends HostLoggingBackingBean
{
	boolean refreshHostLog = true;
	List<SelectItem> logLabelOptions = null;
	
	// Business rules search options
	private List<SelectItem> logItaxRequestTypeOptions = null;
	private List<SelectItem> logItaxReturnStatusOptions = null;
	private List<SelectItem> logItaxTableIdOptions = null;
	
	@Override
    public void init() 
		throws BusinessException
    {   	
        if (isInitialized())
            return;
        
        super.init();
        if (FacesUtils.getRequestAttribute("transaction.log") != null)
        	fetchTransactionLogItems();
        else if (FacesUtils.getRequestAttribute("MaintenanceEvent.log") != null)
        	fetchMaintenanceEventLogItems();
        else {
        	if (refreshHostLog)
        		fetchLogItems();
        }
    }
    
	/**
	 * Build list of choices for logLabel.
	 * @return the list of choices.
	 */
	@Override
    public List<SelectItem> getLogLabelOptions() {
		return logLabelOptions;
	}
	
	/**
	 * Build the options used for the logLevel dropdown.
	 */
	private void buildLogLevelOptions()
	{
		logLabelOptions = new ArrayList<SelectItem>();
		List<String> usedLabels = new ArrayList<String>();
		
		logLabelOptions.add(new SelectItem("", "ALL"));
		usedLabels.add("");
		for (int i = 0; i < logItems.size(); i++) {
			VlogModel model = (VlogModel)logItems.get(i);
			String label = model.getLogLabel();
			if (!usedLabels.contains(label)) {
				logLabelOptions.add(new SelectItem(label, label));
				usedLabels.add(label);
			}
		}
	}
	
    public String fetchLogItems() 
    	throws SecurityException
    {
    	setLogItemsSelectedRows("");
    	logItemsDataClearSelectedPage();
    	
        // delegate to business service to fetch log items
        try {           
            ServiceParam param = buildServiceParam();
            
            // build the model using screen input
        	VlogModel model = new VlogModelImpl();
        	if (StringUtils.hasText(logLabel))
        		model.setLogLabel(logLabel);
        	if (StringUtils.hasText(logMsgImage))
        		model.setLogMsgImage(logMsgImage);
        	
            logItems = getHostLoggingService().fetchLogItems(param, model);
            
            // only rebuild dropdown if no search criteria selected
        	if (!StringUtils.hasText(logLabel) && !StringUtils.hasText(logMsgImage))
        		buildLogLevelOptions();
            
        	refreshHostLog = false;
            setSuccessful(true);
        } catch (SecurityException e) {
			throw e;
		} catch (BusinessException e) {
            e.printStackTrace();
            FacesUtils.addErrorMessages(e);
            return "failure";
        } catch (Exception e) {
            e.printStackTrace();
            FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
            return "failure";
        }
        
        return "success";
    }
    
    public String viewDetails()
    {
    	vlogModel = getLogItemsSelectedObject();
    	logDetails = vlogModel.getLogMsgImage();
    	return "VIEW_DETAILS";
    }
    
    public String hostDetailBack() {
    	return "HOST_LOG";
    }
    
    public boolean isSelectedLogItemRendered() {
    	return vlogModel != null;
    }
    
    public boolean isSelectedTrxItemRendered() {
    	return vlogaModel != null;
    }
    
    public boolean isSelectedMaintenanceEventItemRendered() {
    	return vlogsModel != null;
    }
    
    public String fetchTransactionLogItems()
    {    	
    	trxLogItemsDataClearSelectedPage();

        // delegate to business service to fetch log items
        try {           
        	// build the model using screen input
        	VlogaModel model = new VlogaModelImpl();
        	if (StringUtils.hasText(logTrxOriginatorCode))
        		model.setLogTrxOriginatorCode(logTrxOriginatorCode);
        	if (StringUtils.hasText(logTrxCode))
        		model.setLogTrxCode(logTrxCode);
        	if (StringUtils.hasText(logTrxPolicyNumber))
        		model.setLogTrxPolicyNumber(logTrxPolicyNumber);
        	if (StringUtils.hasText(logTrxAgentId))
        		model.setLogTrxAgentId(logTrxAgentId);
        	
            trxLogItems = getHostLoggingService().fetchTransactionLogItems(buildServiceParam(), model);
            
            setSuccessful(true);
            setFieldChangeInd(false);
        } catch (BusinessException e) {
            e.printStackTrace();
            FacesUtils.addErrorMessages(e);
            return "failure";
        } catch (Exception e) {
            e.printStackTrace();
            
            FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
            return "failure";
        }
        
        return "success";
    }
    
    public String fetchMaintenanceEventLogItems()
    {    	
    	maintenanceEventLogItemsDataClearSelectedPage();

        // delegate to business service to fetch maintenance event log items
        try {           
        	// build the model using screen input
        	VlogsModel model = new VlogsModelImpl();
        	if (StringUtils.hasText(logSegOriginatorCode))
        		model.setLogSegOriginatorCode(logSegOriginatorCode);
        	if (StringUtils.hasText(logSegPolicyNumber))
        		model.setLogSegPolicyNumber(logSegPolicyNumber);
        	if (StringUtils.hasText(logSegAgentId))
        		model.setLogSegAgentId(logSegAgentId);
        	
        	maintenanceEventLogItems = getHostLoggingService().fetchMaintenanceEventLogItems(buildServiceParam(), model);
            
            setSuccessful(true);
            setFieldChangeInd(false);
        } catch (BusinessException e) {
            e.printStackTrace();
            FacesUtils.addErrorMessages(e);
            return "failure";
        } catch (Exception e) {
            e.printStackTrace();
            
            FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
            return "failure";
        }
        
        return "success";
    }
    
    public String viewTransactions()
    {
    	vlogModel = getLogItemsSelectedObject();
    	try {
    		VlogaModel model = new VlogaModelImpl();
    		model.setLogTaskId(vlogModel.getLogTaskId());
    		trxLogItems = getHostLoggingService().fetchTransactionLogItems(buildServiceParam(), model);
    	} catch (BusinessException e) {
            e.printStackTrace();
            FacesUtils.addErrorMessages(e);
            return "failure";
        } catch (Exception e) {
            e.printStackTrace();
            FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
            return "failure";
        }
        
    	return "VIEW_TRX_LOG";
    }
    
    public String viewTransactionDetails()
    {
    	transactionLoggingDetailItemDataClearSelectedPage();
    	vlogaModel = getTrxLogItemsSelectedObject();
    	String copybookName = vlogaModel.getLogTrxCopybook();
    	byte[] image = vlogaModel.getLogTrxImage();
    	transactionLoggingDetailItem = getDetailList(copybookName, image);
    	return "VIEW_DETAILS";
    }
    
    public String trxDetailBack() {
    	return "VIEW_TRX";
    }
    
    public String viewMaintenanceEvents()
    {
    	vlogModel = getLogItemsSelectedObject();
    	try {
    		VlogsModel model = new VlogsModelImpl();
    		model.setLogTaskId(vlogModel.getLogTaskId());
    		maintenanceEventLogItems = getHostLoggingService().fetchMaintenanceEventLogItems(buildServiceParam(), model);
    	} catch (BusinessException e) {
            e.printStackTrace();
            FacesUtils.addErrorMessages(e);
            return "failure";
        } catch (Exception e) {
            e.printStackTrace();
            FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
            return "failure";
        }
        
    	return "VIEW_MAINTENANCE_EVENT_LOG";
    }
    
    public String viewMaintenanceEventDetails()
    {
    	maintenanceEventLoggingDetailItemDataClearSelectedPage();
    	vlogsModel = getMaintenanceEventLogItemsSelectedObject();
    	String copybookName = vlogsModel.getLogSegCopybook();
    	maintenanceEventLoggingDetailItem = getDetailList(copybookName, vlogsModel.getLogSegImage());
    	return "VIEW_DETAILS";
    }
    
    public String maintenanceEventDetailBack() {
    	return "VIEW_MAINTENANCE_EVENT";
    }
    
    public String fetchBusinessRuleLogItems()
    {
    	setBusinessRuleLogItemsSelectedRows("");
    	businessRuleLogItemsDataClearSelectedPage();
    	
    	// delegate to business service to fetch log items
        try {           
            VlogtModel model = new VlogtModelImpl();
        	
			model.setLogTaskId(vlogModel.getLogTaskId());
			model.setLogSequenceNo(vlogModel.getLogSequenceNo());
        	
        	if (logItaxRequestType == null)
        		logItaxRequestType = "";
        	if (logItaxReturnStatus == null)
        		logItaxReturnStatus = "";
        	
        	if (!isWildcard(logItaxRequestType))
        		model.setLogItaxRequestType(logItaxRequestType);
        	if (!isWildcard(logItaxReturnStatus))
        		model.setLogItaxReturnStatus(logItaxReturnStatus);
        	if (!isWildcard(logItaxTableId))
        		model.setLogItaxTableId(logItaxTableId);
        	
            businessRuleLogItems = getHostLoggingService().fetchBusinessRuleLogItems(buildServiceParam(), model);
            
            // only rebuild dropdowns if no search criteria selected
        	if (isWildcard(logItaxRequestType) && isWildcard(logItaxReturnStatus) &&
        			isWildcard(logItaxTableId)) {
        		buildLogItaxRequestTypeOptions();
        		buildLogItaxReturnStatusOptions();
        		buildLogItaxTableIdOptions();
        	}
        	
            setSuccessful(true);
            setFieldChangeInd(false);
        } catch (BusinessException e) {
            e.printStackTrace();
            FacesUtils.addErrorMessages(e);
            return "failure";
        } catch (Exception e) {
            e.printStackTrace();
            FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
            return "failure";
        }
        
        return "success";
    }
    
    private boolean isWildcard(String val)
    {
    	return val != null && val.equals("*");
    }
    
    /**
     * Invoked when the user clicks on the button in order to view the business rule log items.
     */
    public String viewRules()
    {
    	setBusinessRuleLogItemsSelectedRows("");
    	businessRuleLogItemsDataClearSelectedPage();
    	try {
    		VlogtModel model = new VlogtModelImpl();
    		
        	// could be coming from either the host log or the trx log screens
    		if (getTrxLogItemsSelectedObject() != null) {
    			vlogaModel = getTrxLogItemsSelectedObject();
				model.setLogTaskId(vlogaModel.getLogTaskId());
    			model.setLogSequenceNo(vlogaModel.getLogSequenceNo());
    		} else if (getMaintenanceEventLogItemsSelectedObject() != null) {
    			vlogsModel = getMaintenanceEventLogItemsSelectedObject();
				model.setLogTaskId(vlogsModel.getLogTaskId());
    			model.setLogSequenceNo(vlogsModel.getLogSequenceNo());
    		} else {
    			if (getLogItemsSelectedObject() != null) {
    				vlogModel = getLogItemsSelectedObject();
    				model.setLogTaskId(vlogModel.getLogTaskId());
        			model.setLogSequenceNo(vlogModel.getLogSequenceNo());
    			}
    		}
    		
    		businessRuleLogItems = getHostLoggingService().fetchBusinessRuleLogItems(buildServiceParam(), model);
    		buildLogItaxTableIdOptions();
    		buildLogItaxRequestTypeOptions();
    		buildLogItaxReturnStatusOptions();
    	} catch (BusinessException e) {
            e.printStackTrace();
            FacesUtils.addErrorMessages(e);
            return "failure";
        } catch (Exception e) {
            e.printStackTrace();
            FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
            return "failure";
        }
        
    	return "VIEW_RULES";
    }
    
    public String viewRulesDetails()
    {
    	businessRuleLoggingDetailItemDataClearSelectedPage();
    	vlogtModel = getBusinessRuleLogItemsSelectedObject();
    	String copybookName = vlogtModel.getLogItaxCopybook();
    	byte[] image = vlogtModel.getLogItaxImage();
    	businessRuleLoggingDetailItem = getDetailList(copybookName, image);
    	return "VIEW_DETAILS";
    }
    
    public String rulesDetailBack() {
    	return "VIEW_RULES";
    }
    
    /**
     * Invoked when the user clicks on the button in order to view the extract log items.
     */
    public String viewExtracts()
    {
    	setExtractLogItemsSelectedRows("");
    	extractLogItemsDataClearSelectedPage();
    	try {
    		VlogeModel model = new VlogeModelImpl();
    		
        	// could be coming from either the host log or the trx log screens
    		if (getTrxLogItemsSelectedObject() != null) {
    			vlogaModel = getTrxLogItemsSelectedObject();
    			model.setLogSequenceTrx(vlogaModel.getLogSequenceTrx());
    		} else if (getMaintenanceEventLogItemsSelectedObject() != null) {
    			vlogsModel = getMaintenanceEventLogItemsSelectedObject();
    			model.setLogSequenceTrx(vlogsModel.getLogSequenceTrx());
    		} else {
    			if (getLogItemsSelectedObject() != null) {
    				vlogModel = getLogItemsSelectedObject();
    				model.setLogSequenceUow(vlogModel.getLogSequenceUow());
    			}
    		}

    		extractLogItems = getHostLoggingService().fetchExtractLogItems(buildServiceParam(), model);
    	} catch (BusinessException e) {
            e.printStackTrace();
            FacesUtils.addErrorMessages(e);
            return "failure";
        } catch (Exception e) {
            e.printStackTrace();
            
            FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
            return "failure";
        }
        
    	return "VIEW_EXTRACTS";
    }
    
    public String viewExtractDetails()
    {
    	extractLoggingDetailItemDataClearSelectedPage();
    	vlogeModel = getExtractLogItemsSelectedObject();
    	String copybookName = vlogeModel.getLogExtrCopybook();
    	byte[] image = vlogeModel.getLogExtrImage();
    	extractLoggingDetailItem = getDetailList(copybookName, image);
    	return "VIEW_DETAILS";
    }
    
    public String extractBack()
    {
    	if (vlogaModel != null)
    		return "TRX_LOG";
    	else if (vlogsModel != null)
    		return "MAINTENANCE_EVENT_LOG";
    	else
    		return "HOST_LOG";
    }
    
    public String extractDetailBack() {
    	return "VIEW_EXTRACTS";
    }
    
    protected List<HistoryDetailItem> getDetailList(String copybookName, byte[] image)
    {
    	List<HistoryDetailItem> detailList = new ArrayList<HistoryDetailItem>();
    	try {
	    	UserContext userContext = getUserContext();
	    	ServiceManager serviceManager = userContext.getApplicationEnvironment().getServiceManager();
	    	CopyObject co = serviceManager.getCopyObject(copybookName, userContext, image);
	    	detailList = co.toDetailList("");
    	} catch(ServiceManagerException e) {
    		log.error(e.getMessage(), e);
    		FacesUtils.addErrorMessages(e);
    	}
    	
    	return detailList;
    }
    
    @Override
    public List<SelectItem> getLogItaxRequestTypeOptions() {
    	return logItaxRequestTypeOptions;
    }
    
	/**
	 * Build the options used for the logItaxRequestType dropdown.
	 */
	private void buildLogItaxRequestTypeOptions()
	{
		logItaxRequestTypeOptions = new ArrayList<SelectItem>();
		List<String> usedLabels = new ArrayList<String>();
		logItaxRequestTypeOptions.add(new SelectItem("*", "ALL"));
		usedLabels.add("*");
		
		for (int i = 0; i < businessRuleLogItems.size(); i++) {
			VlogtModel model = (VlogtModel)businessRuleLogItems.get(i);
			String core = model.getLogItaxRequestType();
			if (!usedLabels.contains(core)) {
				String label = AllowableValuesHelper.getDisplayValue(getUserContext(), VlogtModel.class, "logItaxRequestType", core);
				logItaxRequestTypeOptions.add(new SelectItem(core, label));
				usedLabels.add(core);
			}
		}
	}
    
    @Override
    public List<SelectItem> getLogItaxTableIdOptions() {
    	return logItaxTableIdOptions;
    }
    
	/**
	 * Build the options used for the logItaxTableId dropdown.
	 */
	private void buildLogItaxTableIdOptions()
	{
		logItaxTableIdOptions = new ArrayList<SelectItem>();
		List<String> usedLabels = new ArrayList<String>();
		logItaxTableIdOptions.add(new SelectItem("*", "ALL"));
		usedLabels.add("*");
		
		for (int i = 0; i < businessRuleLogItems.size(); i++) {
			VlogtModel model = (VlogtModel)businessRuleLogItems.get(i);
			String label = model.getLogItaxTableId();
			if (!usedLabels.contains(label)) {
				logItaxTableIdOptions.add(new SelectItem(label, label));
				usedLabels.add(label);
			}
		}
	}
	
    @Override
    public List<SelectItem> getLogItaxReturnStatusOptions() {
    	return logItaxReturnStatusOptions;
    }
    
	/**
	 * Build the options used for the logItaxReturnStatus dropdown.
	 */
	private void buildLogItaxReturnStatusOptions()
	{
		logItaxReturnStatusOptions = new ArrayList<SelectItem>();
		List<String> usedLabels = new ArrayList<String>();
		logItaxReturnStatusOptions.add(new SelectItem("*", "ALL"));
		usedLabels.add("*");
		
		for (int i = 0; i < businessRuleLogItems.size(); i++) {
			VlogtModel model = (VlogtModel)businessRuleLogItems.get(i);
			String core = model.getLogItaxReturnStatus();
			if (!usedLabels.contains(core)) {
				String label = AllowableValuesHelper.getDisplayValue(getUserContext(), VlogtModel.class, "logItaxReturnStatus", core);
				logItaxReturnStatusOptions.add(new SelectItem(core, label));
				usedLabels.add(core);
			}
		}
	}
    
    public String hostBack() {
    	return "SESSION_HISTORY";
    }
    
    public String trxBack()
    {
    	vlogaModel = null;
    	setTrxLogItemsSelectedRows("");
    	if (vlogModel != null)
    		return "HOST_LOG";
    	else
    		return "SESSION_HISTORY";
    }
    
    public String maintenanceEventBack()
    {
    	vlogsModel = null;
    	setMaintenanceEventLogItemsSelectedRows("");
    	if (vlogModel != null)
    		return "HOST_LOG";
    	else
    		return "SESSION_HISTORY";
    }
    
    public String rulesBack()
    {
    	if (vlogaModel != null)
    		return "TRX_LOG";
    	else if (vlogsModel != null)
    		return "MAINTENANCE_EVENT_LOG";
    	else
    		return "HOST_LOG";
    }
    
    public String clearLog()
    {
    	// delegate to business service to clear log items for the current user
        try {
        	
        	if (getTrxLogItemsSelectedObject() != null) {
        		VlogaModel selectedTrxModel = getTrxLogItemsSelectedObject();
        		
        		if (selectedTrxModel.getLogTrxPolicyNumber() != null && !selectedTrxModel.getLogTrxPolicyNumber().trim().equals("")) {
        			getHostLoggingService().clearLogForTransactionPolicyNumber(buildServiceParam(), selectedTrxModel.getLogTrxPolicyNumber());
        		} else if (selectedTrxModel.getLogTrxAgentId() != null && !selectedTrxModel.getLogTrxAgentId().trim().equals("")) {
        			getHostLoggingService().clearLogForTransactionAgentId(buildServiceParam(), selectedTrxModel.getLogTrxAgentId());
        		}
        			
        	} else if (getMaintenanceEventLogItemsSelectedObject() != null) {
        		VlogsModel selectedSegModel = getMaintenanceEventLogItemsSelectedObject();
        		
        		if (selectedSegModel.getLogSegPolicyNumber() != null && !selectedSegModel.getLogSegPolicyNumber().trim().equals("")) {
        			getHostLoggingService().clearLogForSegmentPolicyNumber(buildServiceParam(), selectedSegModel.getLogSegPolicyNumber());
        		} else if (selectedSegModel.getLogSegAgentId() != null && !selectedSegModel.getLogSegAgentId().trim().equals("")) {
        			getHostLoggingService().clearLogForSegmentAgentId(buildServiceParam(), selectedSegModel.getLogSegAgentId());
        		} else if (selectedSegModel.getLogSegAgencyId() != null && !selectedSegModel.getLogSegAgencyId().trim().equals("")) {
        			getHostLoggingService().clearLogForSegmentAgencyId(buildServiceParam(), selectedSegModel.getLogSegAgencyId());
        		} else if (selectedSegModel.getLogSegTaxId() != null && !selectedSegModel.getLogSegTaxId().trim().equals("")) {
        			getHostLoggingService().clearLogForSegmentTaxId(buildServiceParam(), selectedSegModel.getLogSegTaxId());
        		}
        	}
        	
        	setSuccessful(true);
        	refreshHostLog = true;
        	FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
        	
        	if (getTrxLogItemsSelectedObject() != null)
        		return fetchTransactionLogItems();
        	else if (getMaintenanceEventLogItemsSelectedObject() != null)
        		return fetchMaintenanceEventLogItems();
        		
        } catch (BusinessException e) {
            e.printStackTrace();
            FacesUtils.addErrorMessages(e);
            return "failure";
        } catch (Exception e) {
            e.printStackTrace();
            FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
            return "failure";
        }
        return null;
    }
}
