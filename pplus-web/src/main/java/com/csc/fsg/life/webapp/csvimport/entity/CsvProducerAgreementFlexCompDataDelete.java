package com.csc.fsg.life.webapp.csvimport.entity;

import static com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType.ACRS3DEL;

import java.io.IOException;
import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.bo.BatchInputItem;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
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

/* Modifications: ENH1146B, T0202 */

public class CsvProducerAgreementFlexCompDataDelete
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
	public CsvProducerAgreementFlexCompDataDelete(PPlusUserContext userContext, ManagedBeanFactory beanFactory, String[] headers, String inputLine, int lineNbr)
		throws IOException
	{
		super(headers, inputLine);
		logParseActivity(ACRS3DEL, lineNbr);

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
		setTrxType(ServiceManagerInput.EVENT_MODE_DELETE);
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
		
		AgreementFlexCompDataFlexCompDataCopyObject flexCompData = (AgreementFlexCompDataFlexCompDataCopyObject) agreementFlexCompData.createAgreementFlexCompDataFlexCompData();
		setPropertyValue(flexCompData, "productGrouping", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		agreementFlexCompData.getAgreementFlexCompDataFlexCompData().add(flexCompData);
		
		validate();
	}
	
	/**
	 * Validates the input data.
	 */
	private void validate() {

		super.checkAllRequiredValues(agreementFlexCompData);
		List<TobwoModel> tobwoModels = null;

		if (agreementFlexCompData.getAgreementFlexCompDataFlexCompData().size() > 0) {
			AgreementFlexCompDataFlexCompData flexCompData = agreementFlexCompData.getAgreementFlexCompDataFlexCompData().get(0);
			if (!StringUtils.hasText(flexCompData.getProductGrouping()))
				indicateMissingRequiredValue("productGrouping");
			else if (flexCompData.getProductGrouping().trim().length() == 1)
				indicateFailure(errorUtil.getMessage("invalid_prodGrouping"));
			else if (flexCompData.getProductGrouping().trim().length() == 2) {
				try {
					tobwoModels = inquireTOBWO(flexCompData.getProductGrouping());
				} catch (DataAccessException e) {
					e.printStackTrace();
					indicateFailure(e.getMessage());
					return;
				} catch (BusinessException e) {
					e.printStackTrace();
					indicateFailure(e.getMessage());
					return;
				}
				if (tobwoModels == null || tobwoModels.isEmpty())
					indicateFailure(errorUtil.getMessage("invalid_prodGrouping"));
			}
		}
	}
	
	/**
	 * Fetch the data from the TOBWO.
	 * 
	 * @param productGrouping
	 * @return List
	 * @throws BusinessException 
	 * @throws DataAccessException 
	 */
	private List<TobwoModel> inquireTOBWO(String productGrouping) throws DataAccessException, BusinessException {

		TobwoModel tobwoModel = (TobwoModel) getBean("tobwoModel");
		tobwoModel.setCompanyCode(getUserContext().getCompanyCode());
		
		if (StringUtils.hasText(productGrouping))
			tobwoModel.setProductGrouping(productGrouping);
		
		return getAgreementInquiryMaintenanceService().inquireTOBWO(tobwoModel, getUserContext());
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
		return ACRS3DEL;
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
