package com.csc.fsg.life.webapp.csvimport.entity;

import static com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType.ALTNAME;

import java.io.IOException;
import java.util.ResourceBundle;

import com.csc.fsg.life.biz.bo.BatchInputItem;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.copyobject.CopyObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.service.ProducerAlternateNameService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.ProducerAlternateNames;
import com.csc.fsg.life.pplus.producer.bo.ProducerAlternateNamesNameRecords;
import com.csc.fsg.life.pplus.producer.copyobject.ProducerAlternateNamesNameRecordsCopyObject;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntity;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType;
import com.csc.fsg.life.webapp.csvimport.engine.ManagedBeanFactory;
import com.csc.fsg.life.webapp.csvimport.engine.ValueTracker;

/* Modifications: ENH1260, PPLUS-916, ENH1312, PPLUSDEV-11030 */

public class CsvProducerAlternateName extends CsvEntity {
	
	private static final long serialVersionUID = 56278739450221641L;
	private transient ProducerAlternateNamesNameRecordsCopyObject alternateNameRecord = null;
	private static final ResourceBundle messages = ResourceBundle.getBundle("com.csc.fsg.life.webapp.pplus.producer.ProducerDemographicsCustom");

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
	public CsvProducerAlternateName(PPlusUserContext userContext, ManagedBeanFactory beanFactory, String[] headers, String inputLine, int lineNbr)
		throws IOException
	{
		super(headers, inputLine);
		logParseActivity(ALTNAME, lineNbr);
		setTrxType(ServiceManagerInput.EVENT_MODE_ADD);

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
		alternateNameRecord = (ProducerAlternateNamesNameRecordsCopyObject) beanFactory.getManagedBean("producerAlternateNamesNameRecords");
		alternateNameRecord.init(userContext);
		buildCustomDefaultValues();

		ValueTracker values = new ValueTracker(fieldValues);

		setPropertyValue(alternateNameRecord, "companyCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		
		String recordId = DAOUtils.getJustifiedString(values.getNextValue(), 10);
		setPropertyValue(alternateNameRecord, "recordId", recordId, lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(alternateNameRecord, "recordType", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(alternateNameRecord, "aprNameTypeR", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(alternateNameRecord, "indvCorpAgcyInd", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(alternateNameRecord, "prefix", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(alternateNameRecord, "firstName", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(alternateNameRecord, "middleName", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(alternateNameRecord, "lastName", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(alternateNameRecord, "suffix", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(alternateNameRecord, "corporateName", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		
		try {
			ProducerAlternateNames currentRecord = inquireForAlternateNames(alternateNameRecord);
			if (currentRecord.getProducerAlternateNamesNameRecords() != null) {
				for (ProducerAlternateNamesNameRecords record : currentRecord.getProducerAlternateNamesNameRecords()) {
					if ((record.getCompanyCode().equals(alternateNameRecord.getCompanyCode()))
							&& (record.getRecordId().equals(alternateNameRecord.getRecordId()))
							&& (record.getAprNameTypeR().equals(alternateNameRecord.getAprNameTypeR()))) {
						setNonKeyFields(record);
					}
				}
			}
		} catch (ServiceManagerException e) {
			e.printStackTrace();
		} catch (BusinessException e) {
			indicateFailure(e.getMessage());
			return;
		}
		checkAllRequiredValues(alternateNameRecord);
	}
	
	/**
	 * To get Producer Alternate Names
	 */
	public ProducerAlternateNames inquireForAlternateNames(ProducerAlternateNamesNameRecords alternateNameRecord) throws BusinessException {
		ServiceParam param = buildServiceParam();
		InquiryRequest altNamesInquiryRequest;
		altNamesInquiryRequest = (InquiryRequest) getBean("inquiryRequest");
		altNamesInquiryRequest.init(getUserContext());
		altNamesInquiryRequest.setCompanyCode(alternateNameRecord.getCompanyCode());
		altNamesInquiryRequest.setNameId(DAOUtils.getJustifiedString(alternateNameRecord.getRecordId(), 10));
		altNamesInquiryRequest.setNameRecordType(1L);

		return (ProducerAlternateNames) ((ProducerAlternateNameService) getService(
				"producerAlternateNameService")).inquire(param, altNamesInquiryRequest);
	}
	
	private void setNonKeyFields(ProducerAlternateNamesNameRecords currentRecord) {
		try {
			if (alternateNameRecord.getIndvCorpAgcyInd().equals("*")) {
				alternateNameRecord.setAmiIndvCorpInd("N");
				alternateNameRecord.setIndvCorpAgcyInd(currentRecord.getIndvCorpAgcyInd());
			} else {
				alternateNameRecord.setAmiIndvCorpInd("Y");
			}
			
			if (alternateNameRecord.getIndvCorpAgcyInd().equals("I")) {
				if (alternateNameRecord.getPrefix().equals("*")) {
					alternateNameRecord.setPrefixInd("N");
					alternateNameRecord.setPrefix(currentRecord.getPrefix());
				} else {
					alternateNameRecord.setPrefixInd("Y");
				}
				if (alternateNameRecord.getFirstName().equals("*")) {
					alternateNameRecord.setFirstNameInd("N");
					alternateNameRecord.setFirstName(currentRecord.getFirstName());
				} else {
					alternateNameRecord.setFirstNameInd("Y");
				}
				if (alternateNameRecord.getMiddleName().equals("*")) {
					alternateNameRecord.setMiddleNameInd("N");
					alternateNameRecord.setMiddleName(currentRecord.getMiddleName());
				} else {
					alternateNameRecord.setMiddleNameInd("Y");
				}
				if (alternateNameRecord.getLastName().equals("*")) {
					alternateNameRecord.setLastNameInd("N");
					alternateNameRecord.setLastName(currentRecord.getLastName());
				} else {
					alternateNameRecord.setLastNameInd("Y");
				}
				if (alternateNameRecord.getSuffix().equals("*")) {
					alternateNameRecord.setSuffixInd("N");
					alternateNameRecord.setSuffix(currentRecord.getSuffix());
				} else {
					alternateNameRecord.setSuffixInd("Y");
				}
				alternateNameRecord.setCorporateName("");
				alternateNameRecord.setCorporateNameInd("Y");
			} else if (alternateNameRecord.getIndvCorpAgcyInd().equals("C")) {
				alternateNameRecord.setPrefix("");
				alternateNameRecord.setPrefixInd("Y");
				alternateNameRecord.setFirstName("");
				alternateNameRecord.setFirstNameInd("Y");
				alternateNameRecord.setMiddleName("");
				alternateNameRecord.setMiddleNameInd("Y");
				alternateNameRecord.setLastName("");
				alternateNameRecord.setLastNameInd("Y");
				alternateNameRecord.setSuffix("");
				alternateNameRecord.setSuffixInd("Y");
				if (alternateNameRecord.getCorporateName().equals("*")) {
					alternateNameRecord.setCorporateNameInd("N");
					alternateNameRecord.setCorporateName(currentRecord.getCorporateName());
				} else {
					alternateNameRecord.setCorporateNameInd("Y");
				}
			}
		} catch (CopyObjectException e) {
			e.printStackTrace();
		}
	}
	
	private void checkAllRequiredValues(ProducerAlternateNamesNameRecordsCopyObject alternateNameRecord) throws BusinessObjectException {
		
		if (alternateNameRecord.getCompanyCode().isEmpty())
			indicateMissingRequiredValue("companyCode");
		
		if (alternateNameRecord.getRecordId().isEmpty())
			indicateMissingRequiredValue("recordId");
		
		if (alternateNameRecord.getRecordType().toString().isEmpty())
			indicateMissingRequiredValue("recordType");
		else if (alternateNameRecord.getRecordType().toString().equals("2") || alternateNameRecord.getRecordType().toString().equals("02"))
			indicateFailure(messages.getString("cannot_add_office_name"));
		
		if (alternateNameRecord.getAprNameTypeR().isEmpty())
			indicateMissingRequiredValue("aprNameTypeR");
		else
			checkAllowableValue("ProdNameType", "aprNameTypeR", alternateNameRecord.getAprNameTypeR());
		
		if (alternateNameRecord.getIndvCorpAgcyInd().isEmpty())
			indicateMissingRequiredValue("indvCorpAgcyInd");
		else if (!(alternateNameRecord.getIndvCorpAgcyInd().equalsIgnoreCase("C") || alternateNameRecord.getIndvCorpAgcyInd().equalsIgnoreCase("I"))) {
			String message = messages.getString("invalid_indvCorpAgcyInd");
			message = message.replaceFirst("\\{0\\}", alternateNameRecord.getIndvCorpAgcyInd());
			indicateFailure(message);
		}else if(alternateNameRecord.getIndvCorpAgcyInd().equalsIgnoreCase("C")){
			alternateNameRecord.setPrefix("");
			alternateNameRecord.setFirstName("");
			alternateNameRecord.setMiddleName("");
			alternateNameRecord.setLastName("");
			alternateNameRecord.setSuffix("");
		}else{
			alternateNameRecord.setCorporateName("");
		}
		
		super.checkAllRequiredValues(alternateNameRecord);
	}

	/**
	 * Build default values, which are not maintained through AVM.
	 */
	@Override
	protected void buildCustomDefaultValues()
		throws BusinessObjectException
	{
		super.buildCustomDefaultValues();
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
		return ALTNAME;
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
		return alternateNameRecord;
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
		return new BatchInputItem("E0323", getCopyObject(),getTrxType());
	}

	/**
	 * A custom implementation of the <em>toString</em> method, used primarily
	 * for debugging.
	 */
	@Override
	public String toString()
	{
		if (alternateNameRecord != null)
			return alternateNameRecord.toString();
		else if (fieldValues != null)
			return toCsv();
		else
			return super.toString();
	}
}
