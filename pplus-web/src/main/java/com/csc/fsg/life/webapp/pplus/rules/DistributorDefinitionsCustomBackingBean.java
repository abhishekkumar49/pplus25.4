package com.csc.fsg.life.webapp.pplus.rules;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Date;
import java.util.List;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.pplus.arch.bo.Distributor_definitionModel;
import com.csc.fsg.life.pplus.arch.service.DistributorDefinitionsService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications :PPREL14-938, T0199, PPLUSDEV-3855, PPLUSDEV-8570, PPLUSDEV-8491 */
/**
 * @author aprasad23
 * 
 */
public class DistributorDefinitionsCustomBackingBean extends
		DistributorDefinitionsBackingBean {
	private static final String OPERATION_ADD = "ADD";
	private static final String OPERATION_UPDATE = "UPDATE";
	private static final String OPERATION_EMPTY = "";
	private FacesErrorUtil errorUtil = null;

	/**
	 * Default constructor.
	 */
	public DistributorDefinitionsCustomBackingBean() {
		errorUtil = new FacesErrorUtil(
				"com.csc.fsg.life.webapp.pplus.rules.DistributorDefinitionsCustom");
	}

	/**
	 * Lifecycle method used to initialize any beans prior to page load.
	 * 
	 * @throws BusinessException
	 *             If there is an exception during initialization.
	 */
	@Override
	public void init() throws BusinessException {
		if (isInitialized())
			return;
		/**
		 * To avoid rendering of unwanted Summary Bar, clear context
		 */
		((PPlusUserContext) getUserContext()).clearContext();
		super.init();
		setOperation(OPERATION_EMPTY);
		setDistributorDefinitionsIndex();

	}
	
	/**
	 * 	Sets DistributorDefinitions Index List box with the current records from the 
	 * 	DISTRIBUTOR_DEFINITION Table
	 */
	private void setDistributorDefinitionsIndex()
	{
		Distributor_definitionModel distributordefinitionModel = (Distributor_definitionModel)getBean("distributor_definitionModel");
		distributordefinitionModel.setCompanyCode(getUserContext().getCompanyCode());
		setDistributor_definitionModelSelectedRows("");
		try {
			setDistributor_definitionModel(getDistributorDefinitionsService().getDistributordefinitionsList(getUserContext(), distributordefinitionModel));
		} catch (DataAccessException e) {
            if (e.getCause() instanceof SQLException) {
                String sqlState = ((SQLException) e.getCause()).getSQLState();
                FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
            } else {
                e.printStackTrace();
                FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
            }
		} catch(Exception e){
			e.printStackTrace();
		}
	}
	
	private void setDistributor_definitionModel(
			List<Distributor_definitionModel> distributordefinitionsList) {
		this.distributor_definitionModel = distributordefinitionsList;
		
	}

	/**
	 * Value Change Event for the Row clicked by user.
	 */
	public void distributor_definitionModelSelectedRowChanged(ValueChangeEvent event) throws ServiceManagerException, BusinessException
	{
			UIComponent component = event.getComponent();
			if (component instanceof UIInput) {
				UIInput input = (UIInput) component;
				input.updateModel(FacesContext.getCurrentInstance());
			}
				
			if (getDistributor_definitionModelSelectedObject() != null)
				populateDetailFields(getDistributor_definitionModelSelectedObject());
			
			setOperation(OPERATION_UPDATE);
			setFieldChangeInd(false);
			FacesContext.getCurrentInstance().getApplication()
					.getNavigationHandler().handleNavigation(
							FacesContext.getCurrentInstance(), null,
							"DISTRIBUTIONDEFINITIONS");

			FacesContext.getCurrentInstance().renderResponse();
	}
	
	/**
	 * Populate the data entry fields on the selection of particular row on
	 * the Distributor Definition Index List box
	 * 
	 * @param model
	 *            Model corresponding to the Table DISTRIBUTOR_DEFINITION
	 */
	private void populateDetailFields(Distributor_definitionModel model) {
		setHierarchyLevel(model.getHierarchyLevel().longValue());
		setProducerType(model.getProducerType());
	}
	
	/**
	 * Invoke the business service to perform the add/Update.
	 * @return The JSF navigation ID to forward to.  
	 */
	public String processSubmit() {
		if(validateData()){
		// delegate to business service for add processing
			Distributor_definitionModel model = (Distributor_definitionModel)getBean("distributor_definitionModel");
	 		try {
	 			model.setCompanyCode(getUserContext().getCompanyCode());
	 			model.setHierarchyLevel(new Integer(hierarchyLevel.intValue()));
	 			model.setLastChangeDte(new Date());
 				model.setLastChgOperator(((PPlusUserContext)getUserContext()).getUserId().toUpperCase());
 				model.setTimeStamp(new Timestamp(System.currentTimeMillis()));
	 			if(operation.equals(OPERATION_ADD)){
	 				model.setProducerType(producerType);
	 				getDistributorDefinitionsService().addDistributorDefinition(getUserContext(), model);
	 			}else if(operation.equals(OPERATION_UPDATE)){
	 				model.setProducerType(getDistributor_definitionModelSelectedObject().getProducerType());
	 	 			getDistributorDefinitionsService().updateDistributorDefinition(getUserContext(), model);
	 			}
	 			// transaction processed successfully
				setSuccessful(true);
				setFieldChangeInd(false);
				setOperation(OPERATION_EMPTY);
				setDistributor_definitionModelSelectedRows("");
				setHierarchyLevel(null);
				FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
		 	} catch (BusinessException e) {
		 		FacesUtils.addErrorMessages(e);
	            saveMessages();
		 	} catch (Exception e) {
				e.printStackTrace();
				FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
	            saveMessages();
			}
		}	
		FacesUtils.resetManagedBean("DistributorDefinitionsBackingBean");
		return "DISTRIBUTIONDEFINITIONS";
	}

	private boolean validateData() {
		// primary keys constraint check
		if (distributor_definitionModel != null
				&& operation.equals(OPERATION_ADD)) {
			if(producerType == null || producerType.trim().isEmpty()){
				FacesUtils.addErrorMessage(errorUtil.getMessage("producer_type_empty"));
				return false;
			}
			for (int index = 0; index < distributor_definitionModel.size(); index++) {
				if (producerType.trim().equals(((Distributor_definitionModel) distributor_definitionModel
						.get(index)).getProducerType().trim())) {
					FacesUtils.addErrorMessage(errorUtil.getMessage("producer_type_exists"));
					return false;
				}

			}

		}
		
		if (hierarchyLevel == null || hierarchyLevel == 0) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("hierarchyLevel_empty"));
			return false;
		}
		return true;
	}

	/**
	 * Invoke the business service to perform the delete.
	 * @return The JSF navigation ID to forward to.  Returns 'failure' on 
	 * error, and 'success' on success.
	 */
	public String processDelete() {
		
		// delegate to business service for delete processing
 		try {
 			Distributor_definitionModel model = (Distributor_definitionModel)getBean("distributor_definitionModel");
 			model.setCompanyCode(getUserContext().getCompanyCode());
 			model.setProducerType(getDistributor_definitionModelSelectedObject().getProducerType());
			getDistributorDefinitionsService().deleteDistributorDefinition(getUserContext(), model);

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
	 	} catch (BusinessException e) {
	 		FacesUtils.addErrorMessages(e);
            saveMessages();
	 		
		} catch (Exception e) {
			e.printStackTrace();
			
	 		FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
            saveMessages();
			
		}
 		
		FacesUtils.resetManagedBean("DistributorDefinitionsBackingBean");
		return "DISTRIBUTIONDEFINITIONS";
	}

	/**
	 * Respond to a click on the <em>Add</em> button.
	 */
	public void processAdd(){
		setOperation(OPERATION_ADD);
		setDistributor_definitionModelSelectedRows("");
		setHierarchyLevel(null);
		setProducerType("");
		setFieldChangeInd(true);
	}
	
	/**
	 * Respond to a click on the <em>Cancel</em> button.
	 * Reset the page to its initial state
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processCancel(){
		FacesUtils.resetManagedBean("DistributorDefinitionsBackingBean");
		return "DISTRIBUTIONDEFINITIONS";
	}
	
	/**
	 * Gets the DistributorDefinitionsService business service
	 * @return The service
	 */
	private DistributorDefinitionsService getDistributorDefinitionsService() {
		return (DistributorDefinitionsService)getService("distributorDefinitionsService");
	}

	
}
