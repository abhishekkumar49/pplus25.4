package com.csc.fsg.life.webapp.csvimport.entity;

import static com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType.FINRACHG;

import java.io.IOException;
import java.text.ParseException;

import com.csc.fsg.life.biz.bo.BatchInputItem;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.FinraModel;
import com.csc.fsg.life.pplus.arch.service.ProducerAuthorizationFinraService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.ProducerFinraLicenseSegment;
import com.csc.fsg.life.pplus.producer.copyobject.ProducerFinraLicenseSegmentCopyObject;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntity;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType;
import com.csc.fsg.life.webapp.csvimport.engine.ManagedBeanFactory;
import com.csc.fsg.life.webapp.csvimport.engine.ValueTracker;

/* Modifications : PPLUS-2568, ENH1312  */

public class CsvAgentFinraLicenseChange
	extends CsvEntity
{

	private static final long serialVersionUID = -2717894387373834169L;
	private transient ProducerFinraLicenseSegmentCopyObject finraLicense = null;
	
	/**
	 * Gets the FinraService business service.
	 * @return The service.
	 */
	public ProducerAuthorizationFinraService getProducerAuthorizationFinraService() {
		return (ProducerAuthorizationFinraService) getService("producerAuthorizationFinraService");
	}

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
	public CsvAgentFinraLicenseChange(PPlusUserContext userContext, ManagedBeanFactory beanFactory, String[] headers, String inputLine, int lineNbr)
		throws IOException
	{
		super(headers, inputLine);
		setTrxType(ServiceManagerInput.EVENT_MODE_UPDATE);
		if (isComment())
			return;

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
		finraLicense = (ProducerFinraLicenseSegmentCopyObject) beanFactory.getManagedBean("producerFinraLicenseSegment");
		finraLicense.init(userContext);
		buildCustomDefaultValues();

		ValueTracker values = new ValueTracker(fieldValues);

		finraLicense.setMstrCompanyCode("TCC");
		setPropertyValue(finraLicense, "mstrAgentId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(finraLicense, "finraSeriesCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(finraLicense, "stateCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(finraLicense, "licenseNumber", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(finraLicense, "finraEffDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		try {
			FinraModel currentData = fetchCurrentRecord(finraLicense);
			if (currentData != null) {
				setNonKeyFields(values, lineNbr, currentData);
			} else {
				setPropertyValue(finraLicense, "userArea", values.getNextValue(), lineNbr,
						values.getLatest1BasedColumn());
				setPropertyValue(finraLicense, "oldFinraTermDate", values.getNextValue(), lineNbr,
						values.getLatest1BasedColumn());

				String finraTermDate = values.getNextValue();
				if (finraTermDate != null && !finraTermDate.equalsIgnoreCase(""))
					setPropertyValue(finraLicense, "finraTermDate", finraTermDate, lineNbr,
							values.getLatest1BasedColumn());
				else {
					try {
						finraLicense.setFinraTermDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
					} catch (ParseException e) {
						e.printStackTrace();
					}
				}
				setPropertyValue(finraLicense, "finraTermReasonCode", values.getNextValue(), lineNbr,
						values.getLatest1BasedColumn());
			}
		} catch (BusinessException e) {
			indicateFailure(e.getMessage());
			return;
		}
		if(finraLicense.getOldFinraTermDate() != null && !finraLicense.getOldFinraTermDate().equals("")){
			finraLicense.setOldMstrCompanyCode("TCC");
			finraLicense.setOldMstrAgentId(DAOUtils.getJustifiedString(finraLicense.getMstrAgentId(), 10));
			finraLicense.setOldStateCode(finraLicense.getStateCode());
			finraLicense.setOldFinraSeriesCode(finraLicense.getFinraSeriesCode());
		}
		/*try {
			finraLicense.setFinraTermDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
		} catch (ParseException e) {
			e.printStackTrace();
		}*/

		checkAllRequiredValues(finraLicense);
	}
	
	private FinraModel fetchCurrentRecord(ProducerFinraLicenseSegment finra) throws BusinessException {
		FinraModel model = (FinraModel) getBean("finraModel");
		model.setMstrCompanyCode(finra.getMstrCompanyCode());
		model.setMstrAgentId(DAOUtils.getJustifiedString(finra.getMstrAgentId(), 10));
		model.setFinraSeriesCode((finra.getFinraSeriesCode() > 0 && finra.getFinraSeriesCode() < 10)
				? "0" + finra.getFinraSeriesCode().toString() : finra.getFinraSeriesCode().toString());
		model.setStateCode(finra.getStateCode());
		return (FinraModel) getProducerAuthorizationFinraService().getAmiFinraRecordbyKeyFields(getUserContext(), model);
	}
	
	private void setNonKeyFields(ValueTracker values, int lineNbr, FinraModel fetchedRecord) {
		try {
			String userArea = null;
			String finraTermDate = null;
			String finraTermReasonCode = null;

			userArea = values.getNextValue();
			if (userArea.equals("*")) {
				finraLicense.setAmiUserAreaInd("N");
				if (finraLicense != null) {
					setPropertyValue(finraLicense, "userArea", fetchedRecord.getUserArea(), lineNbr,
							values.getLatest1BasedColumn());
				} else
					setPropertyValue(finraLicense, "userArea", "", lineNbr, values.getLatest1BasedColumn());
			} else {
				finraLicense.setAmiUserAreaInd("Y");
				setPropertyValue(finraLicense, "userArea", userArea, lineNbr, values.getLatest1BasedColumn());
			}

			setPropertyValue(finraLicense, "oldFinraTermDate", values.getNextValue(), lineNbr,
					values.getLatest1BasedColumn());

			finraTermDate = values.getNextValue();
			if (finraTermDate.equals("*")) {
				finraLicense.setAmiFinraTermDateInd("N");
				if (finraLicense != null) {
					finraLicense.setFinraTermDate(fetchedRecord.getFinraTermDt());
				} else
					setPropertyValue(finraLicense, "finraTermDate", "", lineNbr, values.getLatest1BasedColumn());
			} else {
				finraLicense.setAmiFinraTermDateInd("Y");
				setPropertyValue(finraLicense, "finraTermDate", finraTermDate, lineNbr, values.getLatest1BasedColumn());
			}

			finraTermReasonCode = values.getNextValue();
			if (finraTermReasonCode.equals("*")) {
				finraLicense.setAmiFinraTermReasonInd("N");
				if (finraLicense != null) {
					setPropertyValue(finraLicense, "finraTermReasonCode", fetchedRecord.getFinraTermReason(), lineNbr,
							values.getLatest1BasedColumn());
				} else
					setPropertyValue(finraLicense, "finraTermReasonCode", "", lineNbr, values.getLatest1BasedColumn());
			} else {
				finraLicense.setAmiFinraTermReasonInd("Y");
				setPropertyValue(finraLicense, "finraTermReasonCode", finraTermReasonCode, lineNbr,
						values.getLatest1BasedColumn());
			}
		}

		catch (BusinessException e) {
			e.printStackTrace();
		}
	}

	/**
	 * @return Type of <code>CsvEntity</code> associated with this object.
	 */
	@Override
	public CsvEntityType getEntityType()
	{
		return FINRACHG;
	}
	
	@Override
	public boolean isRootCopybook()
	{
		return true;
	}
	
	/**
	 * This method is used to obtain the instance of copy object of applicable
	 * type, populated with data extracted from the csv file line corresponding
	 * to this object.
	 * 
	 * @return The initialized and populated value of the copy object.
	 */
	@Override
	public CopyObject getCopyObject() {
		return finraLicense;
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
		return new BatchInputItem("E0515", getCopyObject(),getTrxType());
	}

	/**
	 * A custom implementation of the <em>toString</em> method, used primarily
	 * for debugging.
	 */
	@Override
	public String toString()
	{
		if (finraLicense != null)
			return finraLicense.toString();
		else if (fieldValues != null)
			return toCsv();
		else
			return super.toString();
	}

}
