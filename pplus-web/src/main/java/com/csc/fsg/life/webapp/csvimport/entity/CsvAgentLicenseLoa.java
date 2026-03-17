package com.csc.fsg.life.webapp.csvimport.entity;

import static com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType.LICLOA;

import java.io.IOException;
import java.text.ParseException;
import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.bo.BatchInputItem;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.copyobject.CopyObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.LicloaModel;
import com.csc.fsg.life.pplus.arch.service.ProducerLicenseQTService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.copyobject.ProducerLicenseLoaSegmentCopyObject;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntity;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType;
import com.csc.fsg.life.webapp.csvimport.engine.ManagedBeanFactory;
import com.csc.fsg.life.webapp.csvimport.engine.ValueTracker;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;

/* Modifications: ENH1312 */

public class CsvAgentLicenseLoa
	extends CsvEntity
{
	private static final long serialVersionUID = 7876546516716388367L;

	private transient ProducerLicenseLoaSegmentCopyObject licenseLoa = null;

	// utility for retrieving error messages
    protected FacesErrorUtil sqlErrorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.common.SQLErrorMessages");

    String newLicLoaTermDate;
	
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
	public CsvAgentLicenseLoa(PPlusUserContext userContext, ManagedBeanFactory beanFactory, String[] headers, String inputLine, int lineNbr)
		throws IOException
	{
		super(headers, inputLine);
		logParseActivity(LICLOA, lineNbr);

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
		licenseLoa = (ProducerLicenseLoaSegmentCopyObject) beanFactory.getManagedBean("producerLicenseLoaSegment");
		licenseLoa.init(userContext);
		buildCustomDefaultValues();

		ValueTracker values = new ValueTracker(fieldValues);

		setPropertyValue(licenseLoa, "mstrAgentId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(licenseLoa, "stateCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(licenseLoa, "licenseType", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(licenseLoa, "licenseLoa", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(licenseLoa, "licLoaEffDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(licenseLoa, "licenseLoaStatus", values.getNextValue(), lineNbr,
				values.getLatest1BasedColumn());
		try {
			String oldLicLoaTermDate = values.getNextValue();
			if (oldLicLoaTermDate != null && !oldLicLoaTermDate.trim().equals(""))
				setPropertyValue(licenseLoa, "oldLicLoaTermDate", oldLicLoaTermDate, lineNbr,
						values.getLatest1BasedColumn());
			else {

				licenseLoa.setOldLicLoaTermDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
			}

		} catch (ParseException e) {
			e.printStackTrace();
		} 
		
		setPropertyValue(licenseLoa, "loaTermReason", values.getNextValue(), lineNbr,values.getLatest1BasedColumn());
		
		newLicLoaTermDate=values.getNextValue();
		try {
			if (newLicLoaTermDate.equals("*")) {
				setPropertyValue(licenseLoa, "licLoaTermDate", "", lineNbr, values.getLatest1BasedColumn());
			} else if (newLicLoaTermDate.trim().equals("")) {
				licenseLoa.setLicLoaTermDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
			} else {
				setPropertyValue(licenseLoa, "licLoaTermDate", newLicLoaTermDate, lineNbr,
						values.getLatest1BasedColumn());
			}
		} catch (ParseException e) {
			e.printStackTrace();
		}
		setPropertyValue(licenseLoa, "userArea", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
	
		LicloaModel licLoaModel = fetchLicLoaRecord(licenseLoa);
		if (licLoaModel != null) {
			setOldValues(licLoaModel);
			setNonKeyFields(licLoaModel);
		}
		licenseLoa.setRecordType("LICLOA");
		licenseLoa.setMstrCompanyCode("TCC");
		checkAllRequiredValues(licenseLoa);
	}

	private void setNonKeyFields(LicloaModel licLoaModel) throws BusinessObjectException {
		if (licenseLoa.getLicenseLoaStatus().equals("*")) {
			licenseLoa.setAmiLicloaStatusInd("N");
			licenseLoa.setLicenseLoaStatus(licLoaModel.getLicenseLoaStatus());
		} else {
			licenseLoa.setAmiLicloaStatusInd("Y");
		}

		if (licenseLoa.getLoaTermReason().equals("*")) {
			licenseLoa.setAmiLicloaTermReasonInd("N");
			licenseLoa.setLoaTermReason(licLoaModel.getTermLoaReason());
		} else {
			licenseLoa.setAmiLicloaTermReasonInd("Y");
		}

		if (newLicLoaTermDate.equals("*")) {
			licenseLoa.setAmiLicloaTermDateInd("N");
			licenseLoa.setLicLoaTermDate(licLoaModel.getLicLoaTermDt());
		} else {
			licenseLoa.setAmiLicloaTermDateInd("Y");
		}

		if (licenseLoa.getUserArea().equals("*")) {
			licenseLoa.setAmiLicloaUserAreaInd("N");
			licenseLoa.setUserArea(licLoaModel.getUserArea());
		} else {
			licenseLoa.setAmiLicloaUserAreaInd("Y");
		}
	}

	private void setOldValues(LicloaModel licLoaModel) throws BusinessObjectException {
		if (licenseLoa.getOldLicLoaTermDate() != null && !licenseLoa.getOldLicLoaTermDate().equals("")) {
			licenseLoa.setOldMstrCompanyCode("TCC");
			licenseLoa.setOldMstrAgentId(DAOUtils.getJustifiedString(licenseLoa.getMstrAgentId(), 10));
			licenseLoa.setOldStateCode(licenseLoa.getStateCode());
			licenseLoa.setOldLicenseLoa(licenseLoa.getLicenseLoa());
			licenseLoa.setOldLicenseType(licenseLoa.getLicenseType());
		}
	}

	private LicloaModel fetchLicLoaRecord(ProducerLicenseLoaSegmentCopyObject licenseLoa2) {

		LicloaModel liclaoModel = (LicloaModel) getBean("licloaModel");

		List<LicloaModel> indexList = null;
		liclaoModel.setMstrCompanyCode("TCC");
		liclaoModel.setMstrAgentId(licenseLoa2.getMstrAgentId());
		liclaoModel.setLicenseType(licenseLoa2.getLicenseType());
		liclaoModel.setLicenseLoa(licenseLoa2.getLicenseLoa());
		liclaoModel.setLicLoaEffDt(licenseLoa2.getLicLoaEffDate());
		liclaoModel.setLicLoaTermDt(licenseLoa2.getOldLicLoaTermDate());
		try {
			indexList = ((ProducerLicenseQTService) getService("producerLicenseQTService"))
					.selectListFromLICLOA(getUserContext(), liclaoModel);
		} catch (DataAccessException e) {
			e.printStackTrace();
		} catch (BusinessException e) {
			indicateFailure(e.getMessage());
		}
		if (indexList.size() > 0)
			return indexList.get(0);
		else
			return null;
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
		return LICLOA;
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
		return licenseLoa;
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
		return new BatchInputItem("E0511", getCopyObject(),getTrxType());
	}

	/**
	 * A custom implementation of the <em>toString</em> method, used primarily
	 * for debugging.
	 */
	@Override
	public String toString()
	{
		if (licenseLoa != null)
			return licenseLoa.toString();
		else if (fieldValues != null)
			return toCsv();
		else
			return super.toString();
	}
}
