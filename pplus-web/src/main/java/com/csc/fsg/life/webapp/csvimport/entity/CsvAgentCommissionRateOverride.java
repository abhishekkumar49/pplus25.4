package com.csc.fsg.life.webapp.csvimport.entity;

import static com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType.ACROVR;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.ResourceBundle;

import com.csc.fsg.life.biz.bo.BatchInputItem;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.copyobject.CopyObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.Acrs1Model;
import com.csc.fsg.life.pplus.arch.service.AgreementInquiryMaintenanceService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.copyobject.AMICommissionOverrideCopyObject;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntity;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType;
import com.csc.fsg.life.webapp.csvimport.engine.ManagedBeanFactory;
import com.csc.fsg.life.webapp.csvimport.engine.ValueTracker;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications: PPLUS-2795, PPLUS-2792, PPLUSDEV-2589, ENH1312, PPLUSDEV-11098 */

public class CsvAgentCommissionRateOverride
	extends CsvEntity
{
	private static final long serialVersionUID = -5466579851654054674L;
	private static final ResourceBundle messages = ResourceBundle.getBundle("com.csc.fsg.life.webapp.pplus.producer.AgreementInquiryMaintenanceCustom");
	private transient AMICommissionOverrideCopyObject commissionRateOverride = null;
	
	List<Acrs1Model> acrs1Model = null;
	private  boolean isExisting = false;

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
	public CsvAgentCommissionRateOverride(PPlusUserContext userContext, ManagedBeanFactory beanFactory, String[] headers, String inputLine, int lineNbr)
		throws IOException
	{
		super(headers, inputLine);
		logParseActivity(ACROVR, lineNbr);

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
			throws BusinessObjectException {
		commissionRateOverride = (AMICommissionOverrideCopyObject) beanFactory.getManagedBean("amiCommissionOverride");
		buildCustomDefaultValues();

		ValueTracker values = new ValueTracker(fieldValues);

		// String companyCode = values.getNextValue();
		// String agentId = values.getNextValue();
		// String profile = values.getNextValue();

		setPropertyValue(commissionRateOverride, "companyCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionRateOverride, "agentId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionRateOverride, "agentProfile", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionRateOverride, "coveragePlanCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionRateOverride, "productCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());

		String terminationDate = values.getNextValue();
		if (terminationDate != null && !terminationDate.trim().equalsIgnoreCase(""))
			setPropertyValue(commissionRateOverride, "terminationDate", terminationDate, lineNbr,
					values.getLatest1BasedColumn());

		fetchAgentCommission();
		if (acrs1Model != null && acrs1Model.size() > 0) {
			setNonKeyFields(values, lineNbr);
		}

		if (!isExisting) {
			setPropertyValue(commissionRateOverride, "commissionRateOverride", values.getNextValue(), lineNbr,
					values.getLatest1BasedColumn());
			setPropertyValue(commissionRateOverride, "tableEntryOverride", values.getNextValue(), lineNbr,
					values.getLatest1BasedColumn());
			setPropertyValue(commissionRateOverride, "overrideIndicator", values.getNextValue(), lineNbr,
					values.getLatest1BasedColumn());
			
			if (commissionRateOverride.getOverrideIndicator().equalsIgnoreCase("")) {
				if (commissionRateOverride.getCommissionRateOverride() != null
						&& !commissionRateOverride.getCommissionRateOverride().equals(0.0)) {
					commissionRateOverride.setOverrideIndicator("R");
				}
				if (commissionRateOverride.getTableEntryOverride() != null
						&& !commissionRateOverride.getTableEntryOverride().trim().equals("")) {
					commissionRateOverride.setOverrideIndicator("T");
				}
			}
		}
		checkAllRequiredValues(commissionRateOverride);
		validate();
	}

	private List<Acrs1Model> fetchAgentCommission() {
		ServiceParam param = buildServiceParam();
		Acrs1Model input = (Acrs1Model) getBean("acrs1Model");

		input.setCompanyCode(commissionRateOverride.getCompanyCode());
		input.setAgentId(commissionRateOverride.getAgentId());
		input.setAgentProfile(commissionRateOverride.getAgentProfile());

		Date termDate = commissionRateOverride.getTerminationDate();
		input.setTerminationDte(termDate);

		input.setCoveragePlanCode(commissionRateOverride.getCoveragePlanCode());
		input.setProductCode(commissionRateOverride.getProductCode());
		try {
			acrs1Model = getAgreementInquiryMaintenanceService().lookupCommissionRateOverrides(param, input);
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}
		if (acrs1Model == null)
			return new ArrayList<Acrs1Model>();
		else
			return acrs1Model;
	}
	
	private void setNonKeyFields(ValueTracker values, int lineNbr) throws CopyObjectException {
		isExisting = true;
		String commRteOverride = null;
		String tableEntryOverride = null;
		String overrideInd = null;

		if (acrs1Model != null) {
			for (int i = 0; i < acrs1Model.size(); i++) {
				commRteOverride = values.getNextValue();
				if (commRteOverride.equals("*")) {
					commissionRateOverride.setCommRateOverrideInd("N");
					commissionRateOverride.setCommissionRateOverride(acrs1Model.get(i).getCommRateOride());
				} else {
					commissionRateOverride.setCommRateOverrideInd("Y");
					setPropertyValue(commissionRateOverride, "commissionRateOverride", commRteOverride, lineNbr,
							values.getLatest1BasedColumn());
				}

				tableEntryOverride = values.getNextValue();
				if (tableEntryOverride.equals("*")) {
					commissionRateOverride.setTblEntryOverrideInd("N");
					commissionRateOverride.setTableEntryOverride(acrs1Model.get(i).getTblEntOride());
				} else {
					commissionRateOverride.setTblEntryOverrideInd("Y");
					setPropertyValue(commissionRateOverride, "tableEntryOverride", tableEntryOverride, lineNbr,
							values.getLatest1BasedColumn());
				}

				overrideInd = values.getNextValue();
				if (overrideInd.equals("*")) {
					commissionRateOverride.setAmiOverrideInd("N");
					commissionRateOverride.setOverrideIndicator(acrs1Model.get(i).getOverrideIndicator());
				} else {
					commissionRateOverride.setAmiOverrideInd("Y");
					setPropertyValue(commissionRateOverride, "overrideIndicator", overrideInd, lineNbr,
							values.getLatest1BasedColumn());
				}
			}
		}
	}
	
	private void validate() {
		if (commissionRateOverride.getProductCode().isEmpty())
			indicateMissingRequiredValue("no_product_cde");
		else
			checkAllowableValue("ProductCode", "productCode", commissionRateOverride.getProductCode());

		if (commissionRateOverride.getCoveragePlanCode().isEmpty())
			indicateMissingRequiredValue("no_plan_cde");

		if ((commissionRateOverride.getCommissionRateOverride() == null
				|| commissionRateOverride.getCommissionRateOverride().equals(0.0))
				&& (commissionRateOverride.getTableEntryOverride() == null
						|| commissionRateOverride.getTableEntryOverride().trim().equals("")))
			indicateFailure(messages.getString("no_comm_rte_or_tbl_entry"));
		else if ((commissionRateOverride.getCommissionRateOverride() != null
				&& !commissionRateOverride.getCommissionRateOverride().equals(0.0))
				&& (commissionRateOverride.getTableEntryOverride() != null
				&& !commissionRateOverride.getTableEntryOverride().trim().equals("")))
			indicateFailure(messages.getString("both_comm_rte_and_tbl_entry"));

		if (commissionRateOverride.getCommissionRateOverride() != null
				&& (commissionRateOverride.getCommissionRateOverride() < 0.00
						|| commissionRateOverride.getCommissionRateOverride() > 200.00))
			indicateFailure(messages.getString("invalid_comm_rte"));

		if (commissionRateOverride.getTableEntryOverride() != null
				&& !commissionRateOverride.getTableEntryOverride().trim().equals("")
				&& (commissionRateOverride.getTableEntryOverride().length() < 3))
			indicateFailure(messages.getString("invalid_table_rte"));

		if (!commissionRateOverride.getOverrideIndicator().isEmpty())
			checkAllowableValue("ProducerOverrideIndicator", "overrideIndicator",
					commissionRateOverride.getOverrideIndicator());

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
		return ACROVR;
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
		return commissionRateOverride;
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
		return new BatchInputItem("E0309", getCopyObject(),getTrxType());
	}
	
	/**
	 * A custom implementation of the <em>toString</em> method, used primarily
	 * for debugging.
	 */
	@Override
	public String toString()
	{
		if (commissionRateOverride != null)
			return commissionRateOverride.toString();
		else if (fieldValues != null)
			return toCsv();
		else
			return super.toString();
	}
	
	public AgreementInquiryMaintenanceService getAgreementInquiryMaintenanceService() {
		return (AgreementInquiryMaintenanceService) getService("agreementInquiryMaintenanceService");
	}
}
