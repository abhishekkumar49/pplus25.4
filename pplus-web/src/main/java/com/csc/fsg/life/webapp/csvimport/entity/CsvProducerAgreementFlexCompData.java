package com.csc.fsg.life.webapp.csvimport.entity;

import static com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType.ACRS3;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.dao.DataAccessException;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.bo.BatchInputItem;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.pplus.arch.bo.Flexible_compensation_schemaModel;
import com.csc.fsg.life.pplus.arch.bo.TobwoModel;
import com.csc.fsg.life.pplus.arch.service.AgreementInquiryMaintenanceService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.AgreementFlexCompDataFlexCompData;
import com.csc.fsg.life.pplus.producer.copyobject.AgreementFlexCompDataCopyObject;
import com.csc.fsg.life.pplus.producer.copyobject.AgreementFlexCompDataFlexCompDataCopyObject;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntity;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType;
import com.csc.fsg.life.webapp.csvimport.engine.ManagedBeanFactory;
import com.csc.fsg.life.webapp.csvimport.engine.ValueTracker;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;

/* Modifications: ENH1146, ENH1146B, PP1402-67, T0202, PPLUSDEV-7741 */

public class CsvProducerAgreementFlexCompData
	extends CsvEntity
{
	private static final long serialVersionUID = -5687610806540317970L;
	
	private FacesErrorUtil	errorUtil = null;
	private transient AgreementFlexCompDataCopyObject agreementFlexCompData = null;

	/**
	 * Constructor.
	 * 
	 * @param userContext
	 *        Encapsulation of user-related information in the current session.
	 * 
	 * @param beanFactory
	 *        An object, which facilitates access to the framework-provided
	 *        managed bean functionality.
	 * 
	 * @param headers
	 *        An array of strings, whose values reflect column headers, as
	 *        specified in the first line of the input csv file.<br>
	 *        Length of this array represents number of columns in the imported
	 *        file.
	 * 
	 * @param inputLine
	 *        A text line holding a series of comma-separated values, which will
	 *        be used to populate fields of this Entity.
	 * 
	 * @param lineNbr
	 *        Line number indicating current position in the input csv file.
	 * 
	 * @exception IOException
	 */
	public CsvProducerAgreementFlexCompData(PPlusUserContext userContext, ManagedBeanFactory beanFactory, String[] headers, String inputLine, int lineNbr)
		throws IOException
	{
		super(headers, inputLine);
		logParseActivity(ACRS3, lineNbr);

		if (isComment())
			return;
		
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.producer.AgreementInquiryMaintenanceCustom");
		try
		{
			buildBusinessTransaction(userContext, beanFactory, lineNbr);
		}
		catch (BusinessObjectException e)
		{
			e.printStackTrace();
		}
	}

	/**
	 * Create an instance of the business object, which will be submitted to the
	 * Service Manager as a representation of the corresponding line in the
	 * input file.
	 * 
	 * @param userContext
	 *        Encapsulation of user-related information in the current session.
	 * 
	 * @param beanFactory
	 *        An object, which provides access to the framework-provided managed
	 *        bean functionality.
	 * 
	 * @param lineNbr
	 *        Line number indicating position of <em>inputLine</em> in the input
	 *        csv file.
	 */
	private void buildBusinessTransaction(PPlusUserContext userContext, ManagedBeanFactory beanFactory, int lineNbr)
		throws BusinessObjectException
	{
		agreementFlexCompData = (AgreementFlexCompDataCopyObject) beanFactory.getManagedBean("agreementFlexCompData");
		agreementFlexCompData.init(userContext);
		buildCustomDefaultValues();

		ValueTracker values = new ValueTracker(fieldValues);

		setPropertyValue(agreementFlexCompData, "companyCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(agreementFlexCompData, "agentId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(agreementFlexCompData, "agentProfile", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(agreementFlexCompData, "terminationDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		
		while (true) {			
			AgreementFlexCompDataFlexCompDataCopyObject flexCompData = (AgreementFlexCompDataFlexCompDataCopyObject) agreementFlexCompData.createAgreementFlexCompDataFlexCompData();
			String productGrouping =  values.getNextValue();
			String flexCompSchemaType =  values.getNextValue();
			String flexCompSchemaId =  values.getNextValue();
			
			if (!StringUtils.hasText(productGrouping) && !StringUtils.hasText(flexCompSchemaType) && !StringUtils.hasText(flexCompSchemaId))
				break;
			else {
				setPropertyValue(flexCompData, "productGrouping", productGrouping, lineNbr, values.getLatest1BasedColumn());
				setPropertyValue(flexCompData, "flexCompSchemaType", flexCompSchemaType, lineNbr, values.getLatest1BasedColumn());
				setPropertyValue(flexCompData, "flexCompSchemaId", flexCompSchemaId, lineNbr, values.getLatest1BasedColumn());
				agreementFlexCompData.getAgreementFlexCompDataFlexCompData().add(flexCompData);
			}
		}
		validate();
	}
	
	/**
	 * Validates the input data.
	 */
	private void validate() {

		super.checkAllRequiredValues(agreementFlexCompData);

		List<TobwoModel> tobwoModels = null;
		Set<String> prodGroupingSet = new HashSet<String>();
		List<String> schemaTypes = new ArrayList<String>();
		Set<String> schemaTypeSet = new HashSet<String>();

		for (int i = 0; i < agreementFlexCompData.getAgreementFlexCompDataFlexCompData().size(); i++) {
			AgreementFlexCompDataFlexCompData flexCompData = agreementFlexCompData.getAgreementFlexCompDataFlexCompData().get(i);
			
			// ProductGrouping validations
			if (!StringUtils.hasText(flexCompData.getProductGrouping()))
				indicateMissingRequiredValue("productGrouping" + (i + 1));
			else
				prodGroupingSet.add(flexCompData.getProductGrouping());
			
			// FlexCompSchemaType validations
			if (!StringUtils.hasText(flexCompData.getFlexCompSchemaType()))
				indicateMissingRequiredValue("flexCompSchemaType" + (i + 1));
			else if (flexCompData.getFlexCompSchemaType().trim().length() == 1)
				indicateFailure(errorUtil.getMessage("invalid_flexCompSchemaType", (i + 1)));
			else if (flexCompData.getFlexCompSchemaType().trim().length() == 2) {
				// Check whether the FlexCompSchemaType value is valid or not.
				tobwoModels = inquireTOBWO(null, flexCompData.getFlexCompSchemaType());
				if (tobwoModels == null || tobwoModels.isEmpty())
					indicateFailure(errorUtil.getMessage("invalid_flexCompSchemaType", (i + 1)));
				else {
					schemaTypes.add(flexCompData.getFlexCompSchemaType());
					schemaTypeSet.add(flexCompData.getFlexCompSchemaType());
				}
			}
			
			// FlexCompSchemaId validation
			if(flexCompData.getFlexCompSchemaId() == 0 || !schemaIdExistInFLEXIBLE_COMPENSATION_SCHEMA(flexCompData.getFlexCompSchemaId()))
				indicateFailure(errorUtil.getMessage("invalid_flexCompSchemaId", (i + 1)));
			
		} // End For loop

		if (prodGroupingSet.size() > 1)
			indicateFailure(errorUtil.getMessage("more_than_one_prodGrouping"));
		else if (prodGroupingSet.size() == 1) {
			
			// Check whether the ProductGrouping value is valid or not.
			if (prodGroupingSet.iterator().next().trim().length() == 1)
				indicateFailure(errorUtil.getMessage("invalid_prodGrouping"));
			else if (prodGroupingSet.iterator().next().trim().length() == 2) {
				tobwoModels = inquireTOBWO(prodGroupingSet.iterator().next(), null);
				if (tobwoModels == null || tobwoModels.isEmpty())
					indicateFailure(errorUtil.getMessage("invalid_prodGrouping"));
				else if (agreementFlexCompData.getAgreementFlexCompDataFlexCompData().size() == schemaTypes.size()) { // Indicates all the schema types are non-blank and valid.
					if (!matchingSchemaGroupExistInTOBWO(prodGroupingSet.iterator().next(), schemaTypes, schemaTypeSet))
						indicateFailure(errorUtil.getMessage("prodGrouping_schemaType_combinations_not_matching_with_tobwo_entries"));
				}
			}
		}
	}
	
	/**
	 * Check whether productGrouping/schema type combinations match exactly with
	 * the entries of a Schema Group in TOBWO in terms of both content and
	 * number.
	 * 
	 * @param productGrouping
	 * @param schemaTypes
	 * @param schemaTypeSet
	 * @return <code>true</code> if the matching schema group exists
	 *         <code>false</code> otherwise.
	 */
	private boolean matchingSchemaGroupExistInTOBWO(String productGrouping, List<String> schemaTypes, Set<String> schemaTypeSet) {
		
		boolean schemaGroupExist = false;
		TobwoModel tobwoModel = (TobwoModel) getBean("tobwoModel");
		tobwoModel.setCompanyCode(getUserContext().getCompanyCode());
		tobwoModel.setProductGrouping(productGrouping);
		tobwoModel.setSchemaTypes(schemaTypes);
		tobwoModel.setFlexCompSchemaType(schemaTypes.get(0));
		try {
			List<TobwoModel> schemaGroups = getAgreementInquiryMaintenanceService().getSchemaGroupsFromTOBWO(tobwoModel, getUserContext());
			
			if (schemaGroups != null && schemaGroups.size() > 0) {
				for (int i = 0; i < schemaGroups.size(); i++) {
					boolean allSchemaTypesExist = true;
					tobwoModel.setSchemaGroup(schemaGroups.get(i).getSchemaGroup());
					List<TobwoModel> modelList = getAgreementInquiryMaintenanceService().inquireTOBWO(tobwoModel, getUserContext());
					
					if (modelList.size() == schemaTypes.size()) {
						for (TobwoModel model : modelList) {
							if (!schemaTypeSet.contains(model.getFlexCompSchemaType())) {
								allSchemaTypesExist = false;
								break;
							}
						} // End Inner For loop
						if (allSchemaTypesExist) {
							schemaGroupExist = true;
							break;
						}
					}
				} // End Outer For loop
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
			indicateFailure(e.getMessage());
		} catch (BusinessException e) {
			e.printStackTrace();
			indicateFailure(e.getMessage());
		}
		
		return schemaGroupExist;
	}
	
	/**
	 * Fetch the data from the TOBWO.
	 * 
	 * @param productGrouping
	 * @param flexCompSchemaType
	 * @return List
	 */
	private List<TobwoModel> inquireTOBWO(String productGrouping, String flexCompSchemaType) {

		TobwoModel tobwoModel = (TobwoModel) getBean("tobwoModel");
		tobwoModel.setCompanyCode(getUserContext().getCompanyCode());
		
		if (StringUtils.hasText(productGrouping))
			tobwoModel.setProductGrouping(productGrouping);
		
		if (StringUtils.hasText(flexCompSchemaType))
			tobwoModel.setFlexCompSchemaType(flexCompSchemaType);
		
		List<TobwoModel> tobwoList = null;
		try {
			tobwoList = getAgreementInquiryMaintenanceService().inquireTOBWO(tobwoModel, getUserContext());
		} catch (DataAccessException e) {
			e.printStackTrace();
			indicateFailure(e.getMessage());
		} catch (BusinessException e) {
			e.printStackTrace();
			indicateFailure(e.getMessage());
		}
		return tobwoList;
	}
	
	/**
	 * 
	 * @param schemaId
	 * @return <code>true</code> if Schema Id exists <code>false</code>
	 *         otherwise.
	 */
	private boolean schemaIdExistInFLEXIBLE_COMPENSATION_SCHEMA(Long schemaId) {
		boolean schemaIdExist = false;
		
		try {
			Flexible_compensation_schemaModel schemaModel = (Flexible_compensation_schemaModel) getBean("flexible_compensation_schemaModel");
			schemaModel.setSchemaId(schemaId.intValue());
			schemaModel = getAgreementInquiryMaintenanceService()
					.selectBySchemaIdFromFLEXIBLE_COMPENSATION_SCHEMA(schemaModel, getUserContext());
			if (schemaModel != null)
				schemaIdExist = true;
		} catch (DataAccessException e) {
			e.printStackTrace();
			indicateFailure(e.getMessage());
		} catch (BusinessException e) {
			e.printStackTrace();
			indicateFailure(e.getMessage());
		}
		
		
		return schemaIdExist;
	}

	/**
	 * Gets the AgreementInquiryMaintenanceService business service.
	 * @return The service.
	 */
	public AgreementInquiryMaintenanceService getAgreementInquiryMaintenanceService() {
		return (AgreementInquiryMaintenanceService)getService("agreementInquiryMaintenanceService");
	}
	
	/**
	 * Indicate whether copy object in this Entity represents root level of the
	 * corresponding copybook. Only copy object from root-level Entities are
	 * directly submitted to Service Manager. Copy objects from other Entities
	 * may be submitted only when referenced as child objects of root-level copy
	 * objects.
	 * 
	 * @return A flag indicating whether the copy object in this Entity is at
	 *         root level of the copybook.
	 */
	@Override
	public boolean isRootCopybook()
	{
		return true;
	}

	/**
	 * @return Type of <code>CsvEntity</code> associated with this object.
	 */
	@Override
	public CsvEntityType getEntityType()
	{
		return ACRS3;
	}

	/**
	 * This method is used to obtain the instance of copy object of applicable
	 * type, populated with data extracted from the csv file line corresponding
	 * to this object.
	 * 
	 * @return The initialized and populated value of the copy object.
	 */
	@Override
	public CopyObject getCopyObject()
	{
		return agreementFlexCompData;
	}

	/**
	 * This method is used to obtain the output of the method
	 * <code>getCopyObject()</code> wrapped in a container object, along with
	 * associated data, such as Event Id.
	 * 
	 * @return The container with copy object and associated data.
	 */
	@Override
	public BatchInputItem getImportInputItem()
	{
		return new BatchInputItem("E0322", getCopyObject(), getTrxType());
	}

	/**
	 * A custom implementation of the <em>toString</em> method, used primarily
	 * for debugging.
	 */
	@Override
	public String toString()
	{
		if (agreementFlexCompData != null)
			return agreementFlexCompData.toString();
		else if (fieldValues != null)
			return toCsv();
		else
			return super.toString();
	}
}
