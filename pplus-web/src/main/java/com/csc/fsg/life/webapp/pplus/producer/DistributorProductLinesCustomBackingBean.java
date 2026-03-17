package com.csc.fsg.life.webapp.pplus.producer;

import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.Distributor_product_lineModel;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.DistributorProdLineRecord;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications: T0199, PPLUSDEV-8004, PPLUSDEV-8240 */


/**
 * @author aprasad23
 *  
 */
public class DistributorProductLinesCustomBackingBean extends
	DistributorProductLinesBackingBean {
	private static final String OPERATION_ADD = "ADD";
	private static final String OPERATION_UPDATE = "UPDATE";
	/** DistributorProdLineRecord Business Object. */
	protected DistributorProdLineRecord distributorProdLineRecord;

	
	/**
	 * Returns the DistributorProdLineRecord business object.
	 * @return the DistributorProdLineRecord business object.
	 * @see #setDistributorProdLineRecord
	 */
	public DistributorProdLineRecord getDistributorProdLineRecord()
	{
		return distributorProdLineRecord;
	}
	
	/**
	 * Sets the DistributorProdLineRecord business object.
	 * @param distributorProdLineRecord the new value for the DistributorProdLineRecord business object.
	 * @see #getDistributorProdLineRecord
	 */
	public void setDistributorProdLineRecord(DistributorProdLineRecord distributorProdLineRecord)
	{
		this.distributorProdLineRecord = distributorProdLineRecord;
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
		
		super.init();
		distributorProdLineRecord = (DistributorProdLineRecord)initObject(distributorProdLineRecord, DistributorProdLineRecord.class);
		setDistributorProductLinesIndex();
	}
	
	/**
	 * 	Sets DistributorProductLine Index List box with the current records from the 
	 * 	DISTRIBUTOR_PRODUCT_LINE Table
	 */
	private void setDistributorProductLinesIndex()
	{
		Distributor_product_lineModel model = (Distributor_product_lineModel)getBean("distributor_product_lineModel");
		model.setMstrCompanyCode("TCC");
		model.setMstrAgentId(((PPlusUserContext) getUserContext())
				.getCurrentProducer().getMstrAgentId());
		setDistributor_product_lineModelSelectedRows("");
		try {
			distributor_product_lineModel = getDistributorProductLinesService().getDistributorProductLineList(getUserContext(), model);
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
	
	/**
	 * Value Change Event for the Row clicked by user.
	 */
	public void distributor_product_lineModelSelectedRowChanged(ValueChangeEvent event) throws ServiceManagerException, BusinessException
	{
		if (event.getNewValue() != null && !event.getNewValue().toString().equals("")) {
			UIComponent component = event.getComponent();
			if (component instanceof UIInput) {
				UIInput input = (UIInput) component;
				input.updateModel(FacesContext.getCurrentInstance());
			}
				
			if (getDistributor_product_lineModelSelectedObject() != null)
				populateDetailFields(getDistributor_product_lineModelSelectedObject());
			
			setOperation(OPERATION_UPDATE);
			FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
					.handleNavigation(FacesContext.getCurrentInstance(), null, "DISTPRODUCTLINE");

			FacesContext.getCurrentInstance().renderResponse();
		}
	}
	
	/**
	 * Populate the data entry fields on the selection of particular row on
	 * the Distributor Definition Index List box
	 * 
	 * @param model
	 *            Model corresponding to the Table DISTRIBUTOR_DEFINITION
	 */
	private void populateDetailFields(Distributor_product_lineModel model) {
		setProductLine(model.getProductLine().toString());
		setLastChangeDate(model.getLastChangeDte());
		setLastChangeOperator(model.getLastChgOperator());
	}
	
	/**
	 * Respond to a click on the <em>Add Product Line</em> button.
	 * 
	 */
	public void processAdd() {
		setProductLine("");
		setLastChangeDate(null);
		setLastChangeOperator("");
		setOperation(OPERATION_ADD);
		setDistributor_product_lineModelSelectedRows("");
	 	fieldChangeInd = true;	
	}
	/**
	 * Respond to a click on the <em>Submit</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public void processSubmit() {

		if (operation.equalsIgnoreCase(OPERATION_ADD)) {
			ServiceParam param = buildServiceParam();
			try {
				distributorProdLineRecord = (DistributorProdLineRecord) getBean("distributorProdLineRecord");
				distributorProdLineRecord.setMstrCompanyCode("TCC");
				distributorProdLineRecord.setMstrAgentId(((PPlusUserContext) getUserContext())
						.getCurrentProducer().getMstrAgentId());
				distributorProdLineRecord.setProductLine(getProductLine());
				getDistributorProductLinesService().addDistributorProductLine(param, distributorProdLineRecord);
				setSuccessful(true);
				FacesUtils.resetManagedBean("DistributorProductLinesBackingBean");
				FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
			} catch (BusinessObjectException e) {
				FacesUtils.addErrorMessages(e);
			} catch (ServiceManagerException e) {
				FacesUtils.addErrorMessages(e);
			} catch (BusinessException e) {
				FacesUtils.addErrorMessages(e);
			}
		} 
		setFieldChangeInd(false);
		setDistributorProductLinesIndex();
	}
	

	

	/**
	 * Invoke the business service to perform the delete.
	 * @return The JSF navigation ID to forward to.  Returns 'failure' on 
	 * error, and 'success' on success.
	 */
	public void processDelete() {
		// delegate to business service for delete processing
		if (operation.equalsIgnoreCase(OPERATION_UPDATE)) {
	 		try {
	 			ServiceParam param = buildServiceParam();
	 			distributorProdLineRecord = (DistributorProdLineRecord) getBean("distributorProdLineRecord");
	 			distributorProdLineRecord.setMstrAgentId(getDistributor_product_lineModelSelectedObject().getMstrAgentId());
				distributorProdLineRecord.setMstrCompanyCode(getDistributor_product_lineModelSelectedObject() .getMstrCompanyCode());
				distributorProdLineRecord.setProductLine(getDistributor_product_lineModelSelectedObject().getProductLine().toString());
				distributorProdLineRecord.setTimeStamp(format(getDistributor_product_lineModelSelectedObject().getTimeStamp(),getDistributor_product_lineModelSelectedObject().getTimeStamp().getNanos()));
				distributorProdLineRecord.setLastChangeDate(getDistributor_product_lineModelSelectedObject().getLastChangeDte());
				distributorProdLineRecord.setLastChangeOperator(getDistributor_product_lineModelSelectedObject().getLastChgOperator());
	 			getDistributorProductLinesService().deleteDistributorProductLine(param, distributorProdLineRecord);
				// transaction processed successfully
				setSuccessful(true);
				setFieldChangeInd(false);
				FacesUtils.resetManagedBean("DistributorProductLinesBackingBean");
				FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
				setDistributorProductLinesIndex();
		 	} catch (BusinessException e) {
		 		FacesUtils.addErrorMessages(e);
	            saveMessages();
		 	} catch (Exception e) {
				e.printStackTrace();
				FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
	            saveMessages();
			}
		}
 	}

	/**
	 * Respond to a click on the <em>Cancel</em> button.
	 * Reset the page to its initial state
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processCancel(){
		FacesUtils.resetManagedBean("DistributorProductLinesBackingBean");
		return "DISTPRODUCTLINE";
	}
	
	private String format(Date date , int nanos) {
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd-HH.mm.ss");
		String[] zeroes={"0","0","0","0","0","0"};
		String zeroesString="";
		char [] nanoSec=(date.toString().substring(date.toString().lastIndexOf(".")+1)).toCharArray();
		for(int i=0;i<nanoSec.length;i++)
			zeroes[i]=(nanoSec[i]+"").trim();
		for (int i=0;i<zeroes.length;i++)
			zeroesString+=zeroes[i];
		return dateFormat.format(date) +  "."+ zeroesString.trim();
	}
}
