package com.csc.fsg.life.webapp.csvimport.entity;

import static com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType.CONTED;

import java.io.IOException;

import com.csc.fsg.life.biz.bo.BatchInputItem;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.copyobject.CopyObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.ContedModel;
import com.csc.fsg.life.pplus.arch.service.ProducerAuthorizationContEducationService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.ProducerContEducationSegment;
import com.csc.fsg.life.pplus.producer.copyobject.ProducerContEducationSegmentCopyObject;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntity;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType;
import com.csc.fsg.life.webapp.csvimport.engine.ManagedBeanFactory;
import com.csc.fsg.life.webapp.csvimport.engine.ValueTracker;

/* Modifications: ENH1248, ENH1312 */

public class CsvAgentContinuingEducation
	extends CsvEntity
{
	private static final long serialVersionUID = 7845465453218730650L;
	
	private transient ProducerContEducationSegmentCopyObject contEducation = null;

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
	public CsvAgentContinuingEducation(PPlusUserContext userContext, ManagedBeanFactory beanFactory, String[] headers, String inputLine, int lineNbr)
		throws IOException
	{
		super(headers, inputLine);
		logParseActivity(CONTED, lineNbr);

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
	 * Gets the ContinouedEducation Service business service.
	 * @return The service.
	 */
	public ProducerAuthorizationContEducationService getContinuingEducationService() {
		return (ProducerAuthorizationContEducationService) getService("producerAuthorizationContEducationService");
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
		contEducation = (ProducerContEducationSegmentCopyObject) beanFactory.getManagedBean("producerContEducationSegment");
		contEducation.init(userContext);
		buildCustomDefaultValues();
		contEducation.setMstrCompanyCode("TCC");

		ValueTracker values = new ValueTracker(fieldValues);

		setPropertyValue(contEducation, "mstrAgentId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(contEducation, "ceuEffectiveDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(contEducation, "stateCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(contEducation, "productTraining", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		try {
			ContedModel currentData = fetchCurrentRecord(contEducation);
			if (currentData != null) {
				setNonKeyFields(values, lineNbr, currentData);
			} else {
				setPropertyValue(contEducation, "ceuExpirationDate", values.getNextValue(), lineNbr,
						values.getLatest1BasedColumn());
				setPropertyValue(contEducation, "courseHours", values.getNextValue(), lineNbr,
						values.getLatest1BasedColumn());
			}
		} catch (BusinessException e) {
			indicateFailure(e.getMessage());
			return;
		}
		setPropertyValue(contEducation, "registrationSubmitDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(contEducation, "registrationStatus", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(contEducation, "courseCompletionDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(contEducation, "userId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		checkAllRequiredValues(contEducation);
	}
	
	private ContedModel fetchCurrentRecord(ProducerContEducationSegment contEducation) throws BusinessException {
		ContedModel model = (ContedModel) getBean("contedModel");
			model.setMstrCompanyCode(contEducation.getMstrCompanyCode());
			model.setStateCode(contEducation.getStateCode());
			model.setMstrAgentId(DAOUtils.getJustifiedString(contEducation.getMstrAgentId(), 10));
			model.setProductTraining(contEducation.getProductTraining());
			model.setCeuEffectiveDt(contEducation.getCeuEffectiveDate());
		return (ContedModel) getContinuingEducationService().getContinuedEducationRecord(getUserContext(), model);
	}
	
	private void setNonKeyFields(ValueTracker values, int lineNbr, ContedModel record) {
		try {
			String ceuExpirationDate = null;
			String courseHours = null;

			ceuExpirationDate = values.getNextValue();
			if (ceuExpirationDate.equals("*")) {
				contEducation.setAmiExpirationDateInd("N");
				if (contEducation != null) {
					contEducation.setCeuExpirationDate(record.getCeuExpirationDt());
				} else {
					setPropertyValue(contEducation, "ceuExpirationDate", "", lineNbr, values.getLatest1BasedColumn());
				}
			} else {
				contEducation.setAmiExpirationDateInd("Y");
				setPropertyValue(contEducation, "ceuExpirationDate", ceuExpirationDate, lineNbr,
						values.getLatest1BasedColumn());
			}

			courseHours = values.getNextValue();
			if (courseHours.equals("*")) {
				contEducation.setAmiCourseHoursInd("N");
				courseHours = "0";
				if (contEducation != null) {
					contEducation.setCourseHours(record.getCourseHours().longValue());
				} else {
					setPropertyValue(contEducation, "courseHours", "", lineNbr, values.getLatest1BasedColumn());
				}

			} else {
				contEducation.setAmiCourseHoursInd("Y");
				setPropertyValue(contEducation, "courseHours", courseHours, lineNbr, values.getLatest1BasedColumn());
			}
		} catch (CopyObjectException e) {
			e.printStackTrace();
		}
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
		return CONTED;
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
		return contEducation;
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
		return new BatchInputItem("E0514", getCopyObject(),getTrxType());
	}

	/**
	 * A custom implementation of the <em>toString</em> method, used primarily
	 * for debugging.
	 */
	@Override
	public String toString()
	{
		if (contEducation != null)
			return contEducation.toString();
		else if (fieldValues != null)
			return toCsv();
		else
			return super.toString();
	}
}
