/**
 * 
 */
package com.csc.fsg.life.webapp.pplus.producer;

import java.util.ArrayList;
import java.util.List;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequestDistributorProductLineArea;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.DistributorProductLineRecords;
import com.csc.fsg.life.pplus.producer.bo.DistributorProductLineRecordsDistributorProductLineIndex;
import com.csc.fsg.life.pplus.producer.bo.ProductTrainingRecords;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/**
 * @author aprasad23
 * 
 */
public class ProducerDistributorProductLinesCustomBackingBean extends
	ProducerDistributorProductLinesBackingBean {
	
	private FacesErrorUtil errorUtil = null;
	

		/**
	 * Default constructor.
	 */
	public ProducerDistributorProductLinesCustomBackingBean() {
		errorUtil = new FacesErrorUtil(
				"com.csc.fsg.life.webapp.pplus.rules.ProducerDistributorProductLinesCustom");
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
		setProducerDistributorProductLineIndex();
	}

	private void setProducerDistributorProductLineIndex() {
		ServiceParam param = buildServiceParam();
		InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
		
		try {
			inquiryRequest.init(getUserContext());
			inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
			inquiryRequest.setMasterAgentId(((PPlusUserContext) getUserContext())
							.getCurrentProducer().getMstrAgentId());
			distributorProductLineRecords = ((DistributorProductLineRecords) getProducerDistributorProductLinesService().
					inquire(param, inquiryRequest));
			if (distributorProductLineRecords.getHierarchyIssuesInd()){
				FacesUtils.addErrorMessage(errorUtil.getMessage("hierarchy_issues"));
			}else if (distributorProductLineRecords.getNoDistributorsInd()) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("no_distributors"));
			}else if(distributorProductLineRecords.getNoProductLinesInd()) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("no_product_lines"));
			}
		} catch (BusinessObjectException e1) {
			FacesUtils.addErrorMessage(e1.getMessage());
			e1.printStackTrace();
		} catch (ServiceManagerException e) {
			FacesUtils.addErrorMessage(e.getMessage());
			e.printStackTrace();
		} catch (BusinessException e) {
			FacesUtils.addErrorMessage(e.getMessage());
			e.printStackTrace();
		}
	}
	
	/**
	 * Respond to a click on the <em>Search</em> button.
	 */
	public void search() {
		ServiceParam param = buildServiceParam();
		InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
		try {
			inquiryRequest.init(getUserContext());
			inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
			inquiryRequest.setAgentId(((PPlusUserContext) getUserContext())
							.getCurrentProducer().getProducerId());
			inquiryRequest.setStateCode(state);
			for(Object productLineRecord : this.getDistributorProductLineRecords().getDistributorProductLineRecordsDistributorProductLineIndex()) {
				InquiryRequestDistributorProductLineArea inquiryRequestDistrbutorProductLineArea = inquiryRequest.createInquiryRequestDistributorProductLineArea();
				inquiryRequestDistrbutorProductLineArea.setDistributorProductLine(((DistributorProductLineRecordsDistributorProductLineIndex)productLineRecord).getDistributorProductLine());
				inquiryRequest.getInquiryRequestDistributorProductLineArea().add(inquiryRequestDistrbutorProductLineArea);
			}
			productTrainingRecords = (ProductTrainingRecords) getProducerDistributorProductLinesService().inquireProductTrainingRecords(param, inquiryRequest);
			reciprocityStatesArea = productTrainingRecords.getReciprocityStatesArea();
			if ( productTrainingRecords.getNoRequirementsInd()) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("no_requirements"));
			}else if(productTrainingRecords.getNoCoursesInd()) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("no_courses"));
			}
			setFieldChangeInd(false);
		} catch (BusinessObjectException e1) {
			FacesUtils.addErrorMessage(e1.getMessage());
			e1.printStackTrace();
		} catch (ServiceManagerException e) {
			FacesUtils.addErrorMessage(e.getMessage());
			e.printStackTrace();
		} catch (BusinessException e) {
			FacesUtils.addErrorMessage(e.getMessage());
			e.printStackTrace();
		}
	}
	
	/**
	 * Returns the data model for the productTrainingRecordsTrainingCourseIndex table.
	 * @return the data model for the productTrainingRecordsTrainingCourseIndex table.
	 */
	public List getProductTrainingRecordsTrainingCourseIndexTableModel()
	{	
		if(getProductTrainingRecords() != null) {
			List valuesBO = getProductTrainingRecords().getProductTrainingRecordsTrainingCourseIndex();
	
			// Build a new list so sorting doesn't affect business object.
			productTrainingRecordsTrainingCourseIndexTableModel = new ArrayList();
			for(int i = 0; i < valuesBO.size(); i++) {
				productTrainingRecordsTrainingCourseIndexTableModel.add(valuesBO.get(i));
			}
	
			// Sort list
			productTrainingRecordsTrainingCourseIndexSorter.sort(productTrainingRecordsTrainingCourseIndexTableModel);
		}
		return productTrainingRecordsTrainingCourseIndexTableModel;
	}
	
	
	
	/**
	 * Returns the data model for the productTrainingRecordsContinuingEducationIndex table.
	 * @return the data model for the productTrainingRecordsContinuingEducationIndex table.
	 */
	public List getProductTrainingRecordsContinuingEducationIndexTableModel()
	{	
		if(getProductTrainingRecords() != null) {
			List valuesBO = getProductTrainingRecords().getProductTrainingRecordsContinuingEducationIndex();
	
			// Build a new list so sorting doesn't affect business object.
			productTrainingRecordsContinuingEducationIndexTableModel = new ArrayList();
			for(int i = 0; i < valuesBO.size(); i++) {
				productTrainingRecordsContinuingEducationIndexTableModel.add(valuesBO.get(i));
			}
	
			// Sort list
			productTrainingRecordsContinuingEducationIndexSorter.sort(productTrainingRecordsContinuingEducationIndexTableModel);
		}
		return productTrainingRecordsContinuingEducationIndexTableModel;
	}
	
	/**
	 * Returns the data model for the distributorProductLineRecordsDistributorProductLineIndex table.
	 * @return the data model for the distributorProductLineRecordsDistributorProductLineIndex table.
	 */
	public List getDistributorProductLineRecordsDistributorProductLineIndexTableModel()
	{	
		if(getDistributorProductLineRecords() != null) {
			List valuesBO = getDistributorProductLineRecords().getDistributorProductLineRecordsDistributorProductLineIndex();
	
			// Build a new list so sorting doesn't affect business object.
			distributorProductLineRecordsDistributorProductLineIndexTableModel = new ArrayList();
			for(int i = 0; i < valuesBO.size(); i++) {
				distributorProductLineRecordsDistributorProductLineIndexTableModel.add(valuesBO.get(i));
			}
	
			// Sort list
			distributorProductLineRecordsDistributorProductLineIndexSorter.sort(distributorProductLineRecordsDistributorProductLineIndexTableModel);
		}
		return distributorProductLineRecordsDistributorProductLineIndexTableModel;
	}
}
