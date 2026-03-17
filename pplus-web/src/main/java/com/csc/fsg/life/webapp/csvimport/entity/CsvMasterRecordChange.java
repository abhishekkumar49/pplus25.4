package com.csc.fsg.life.webapp.csvimport.entity;

import static com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType.MPRCHG;

import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.ResourceBundle;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.bo.BatchInputItem;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.copyobject.CopyObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.MprModel;
import com.csc.fsg.life.pplus.arch.service.ClassicSearchService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.copyobject.MasterRecordChangeCopyObject;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntity;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType;
import com.csc.fsg.life.webapp.csvimport.engine.ManagedBeanFactory;
import com.csc.fsg.life.webapp.csvimport.engine.ValueTracker;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;

/* Modifications: PPLUS-790, ENH1243, PPLUS-1324, ENH1312 */

public class CsvMasterRecordChange extends CsvEntity {

	private static final long serialVersionUID = -9068867721206639445L;
	private transient MasterRecordChangeCopyObject masterRecordChange = null;
	private static final ResourceBundle messages = ResourceBundle.getBundle("com.csc.fsg.life.webapp.pplus.producer.ProducerDemographicsCustom");
	private FacesErrorUtil errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.producer.MassProducerTerminationCustom");
	
	public ClassicSearchService getClassicSearchService(){
		return (ClassicSearchService)getService("classicSearchService");
		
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
	public CsvMasterRecordChange(PPlusUserContext userContext, ManagedBeanFactory beanFactory, String[] headers, String inputLine, int lineNbr)
		throws IOException
	{
		super(headers, inputLine);
		logParseActivity(MPRCHG, lineNbr);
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
		masterRecordChange = (MasterRecordChangeCopyObject) beanFactory.getManagedBean("masterRecordChange");
		masterRecordChange.init(userContext);
		buildCustomDefaultValues();

		ValueTracker values = new ValueTracker(fieldValues);

		String masterAgentId = DAOUtils.getJustifiedString(values.getNextValue(), 10);
		setPropertyValue(masterRecordChange, "masterAgentId", masterAgentId, lineNbr, values.getLatest1BasedColumn());
		try {
			MprModel mpr = fetchMprRecord(masterRecordChange);
			if (mpr != null) {
				setNonKeyFields(values, lineNbr, mpr);
				checkAllRequiredValues(masterRecordChange);
				validate();
			} else
				indicateFailure(errorUtil.getMessage("No_Master_Agent"));
			
		} catch (DataAccessException e) {
			e.printStackTrace();
		} catch (BusinessException e) {
			indicateFailure(e.getMessage());
			return;
		}
	}
	
	private void setNonKeyFields(ValueTracker values, int lineNbr, MprModel masterRecordChange2) {
		String sexCd = null;
		String payNameCd = null;
		String ntnlProdNo = null;
		String ovrCtrNo = null;
		String namePrefx = null;
		String fstName = null;
		String mdlName = null;
		String lstName = null;
		String namSufix = null;
		String corpName = null;
		String birthDte = null;
		String nickNam = null;
		String spsName = null;
		String userAra1 = null;
		String mprEligibile = null;
		try {
			sexCd = values.getNextValue();
			if (sexCd.equalsIgnoreCase("*")) {
				masterRecordChange.setGenderCodeInd("N");
				setPropertyValue(masterRecordChange, "sexCode", masterRecordChange2.getSexCode(), lineNbr, values.getLatest1BasedColumn());
			} else {
				masterRecordChange.setGenderCodeInd("Y");
				setPropertyValue(masterRecordChange, "sexCode", sexCd, lineNbr, values.getLatest1BasedColumn());
			}
			payNameCd = values.getNextValue();
			if (payNameCd.equalsIgnoreCase("*")) {
				masterRecordChange.setPayNameCodeInd("N");
				setPropertyValue(masterRecordChange, "payNameCode",masterRecordChange2.getPayNameCode(), lineNbr, values.getLatest1BasedColumn());
			} else {
				masterRecordChange.setPayNameCodeInd("Y");
				setPropertyValue(masterRecordChange, "payNameCode", payNameCd, lineNbr, values.getLatest1BasedColumn());
			}

			ntnlProdNo = values.getNextValue();
			if (ntnlProdNo.equalsIgnoreCase("*")) {
				masterRecordChange.setNpnNumberInd("N");
				setPropertyValue(masterRecordChange, "nationalProdNo", masterRecordChange2.getNationalProdNo(), lineNbr, values.getLatest1BasedColumn());
			} else {
				masterRecordChange.setNpnNumberInd("Y");
				setPropertyValue(masterRecordChange, "nationalProdNo", ntnlProdNo, lineNbr,
						values.getLatest1BasedColumn());
			}

			ovrCtrNo = values.getNextValue();
			if (ovrCtrNo.equalsIgnoreCase("*")) {
				masterRecordChange.setBrkDealerIdInd("N");
				setPropertyValue(masterRecordChange, "overCtrNumber", masterRecordChange2.getOverCtrNumber(), lineNbr, values.getLatest1BasedColumn());
			} else {
				masterRecordChange.setBrkDealerIdInd("Y");
				setPropertyValue(masterRecordChange, "overCtrNumber", ovrCtrNo, lineNbr,
						values.getLatest1BasedColumn());
			}

			namePrefx = values.getNextValue();
			if (namePrefx.equalsIgnoreCase("*")) {
				masterRecordChange.setNamePrefixInd("N");
				setPropertyValue(masterRecordChange, "namePrefix", masterRecordChange2.getNamePrefix(), lineNbr, values.getLatest1BasedColumn());
			} else {
				masterRecordChange.setNamePrefixInd("Y");
				setPropertyValue(masterRecordChange, "namePrefix", namePrefx, lineNbr, values.getLatest1BasedColumn());
			}

			fstName = values.getNextValue();
			if (fstName.equalsIgnoreCase("*")) {
				masterRecordChange.setFirstNameInd("N");
				setPropertyValue(masterRecordChange, "firstName",masterRecordChange2.getFirstName(), lineNbr, values.getLatest1BasedColumn());
			} else {
				masterRecordChange.setFirstNameInd("Y");
				setPropertyValue(masterRecordChange, "firstName", fstName, lineNbr, values.getLatest1BasedColumn());
			}

			mdlName = values.getNextValue();
			if (mdlName.equalsIgnoreCase("*")) {
				masterRecordChange.setMiddleNameInd("N");
				setPropertyValue(masterRecordChange, "middleName",masterRecordChange2.getMiddleName(), lineNbr, values.getLatest1BasedColumn());
			} else {
				masterRecordChange.setMiddleNameInd("Y");
				setPropertyValue(masterRecordChange, "middleName", mdlName, lineNbr, values.getLatest1BasedColumn());
			}

			lstName = values.getNextValue();
			if (lstName.equalsIgnoreCase("*")) {
				masterRecordChange.setLastNameInd("N");
				setPropertyValue(masterRecordChange, "lastName", masterRecordChange2.getLastName(), lineNbr, values.getLatest1BasedColumn());
			} else {
				masterRecordChange.setLastNameInd("Y");
				setPropertyValue(masterRecordChange, "lastName", lstName, lineNbr, values.getLatest1BasedColumn());
			}

			namSufix = values.getNextValue();
			if (namSufix.equalsIgnoreCase("*")) {
				masterRecordChange.setNameSuffixInd("N");
				setPropertyValue(masterRecordChange, "nameSuffix", masterRecordChange2.getNameSuffix(), lineNbr, values.getLatest1BasedColumn());
			} else {
				masterRecordChange.setNameSuffixInd("Y");
				setPropertyValue(masterRecordChange, "nameSuffix", namSufix, lineNbr, values.getLatest1BasedColumn());
			}

			corpName = values.getNextValue();
			if (corpName.equalsIgnoreCase("*")) {
				masterRecordChange.setCorpNameInd("N");
				setPropertyValue(masterRecordChange, "corporateName", masterRecordChange2.getCorporateName(), lineNbr, values.getLatest1BasedColumn());
			} else {
				masterRecordChange.setCorpNameInd("Y");
				setPropertyValue(masterRecordChange, "corporateName", corpName, lineNbr,
						values.getLatest1BasedColumn());
			}

			birthDte = values.getNextValue();
			if (birthDte.equalsIgnoreCase("*")) {
				masterRecordChange.setBirthDateInd("N");
				setPropertyValue(masterRecordChange, "birthDate", formatDate(masterRecordChange2.getBirthDte()), lineNbr, values.getLatest1BasedColumn());
			} else {
				masterRecordChange.setBirthDateInd("Y");
				setPropertyValue(masterRecordChange, "birthDate", birthDte, lineNbr, values.getLatest1BasedColumn());
			}

			nickNam = values.getNextValue();
			if (nickNam.equalsIgnoreCase("*")) {
				masterRecordChange.setNickNameInd("N");
				setPropertyValue(masterRecordChange, "nickName", masterRecordChange2.getNaickName(), lineNbr, values.getLatest1BasedColumn());
			} else {
				masterRecordChange.setNickNameInd("Y");
				setPropertyValue(masterRecordChange, "nickName", nickNam, lineNbr, values.getLatest1BasedColumn());
			}

			spsName = values.getNextValue();
			if (spsName.equalsIgnoreCase("*")) {
				masterRecordChange.setSpouseNameInd("N");
				setPropertyValue(masterRecordChange, "spouseName", masterRecordChange2.getSpouseName(), lineNbr, values.getLatest1BasedColumn());
			} else {
				masterRecordChange.setSpouseNameInd("Y");
				setPropertyValue(masterRecordChange, "spouseName", spsName, lineNbr, values.getLatest1BasedColumn());
			}

			userAra1 = values.getNextValue();
			if (userAra1.equalsIgnoreCase("*")) {
				masterRecordChange.setUserArea1Ind("N");
				setPropertyValue(masterRecordChange, "userArea1", masterRecordChange2.getUserArea1(), lineNbr, values.getLatest1BasedColumn());
			} else {
				masterRecordChange.setUserArea1Ind("Y");
				setPropertyValue(masterRecordChange, "userArea1", userAra1, lineNbr, values.getLatest1BasedColumn());
			}

			mprEligibile = values.getNextValue();
			if (mprEligibile.equalsIgnoreCase("*")) {
				masterRecordChange.setPodEligibilityInd("N");
				setPropertyValue(masterRecordChange, "mprPodEligibility", masterRecordChange2.getPodEligibility(), lineNbr, values.getLatest1BasedColumn());
			} else {
				masterRecordChange.setPodEligibilityInd("Y");
				setPropertyValue(masterRecordChange, "mprPodEligibility", mprEligibile, lineNbr,
						values.getLatest1BasedColumn());
			}

		} catch (CopyObjectException e) {
			e.printStackTrace();
		}
	}
	
	MprModel fetchMprRecord(MasterRecordChangeCopyObject masterRecordChange)
			throws DataAccessException, BusinessException {
		MprModel model = (MprModel) getBean("mprModel");
		model.setMstrAgentId(DAOUtils.getJustifiedString(masterRecordChange.getMasterAgentId().trim(), 10));
		List<MprModel> list = getClassicSearchService().inquireMPR(model, getUserContext());
		if (list.size() > 0)
			return list.get(0);
		else
			return null;
	}
	
	private void checkAllRequiredValues(MasterRecordChangeCopyObject masterRecordChange) throws BusinessObjectException {
		
		super.checkAllRequiredValues(masterRecordChange);
	}
	
	private void validate() {
		if (masterRecordChange.getSexCode().equals("E") && masterRecordChange.getNickName().trim().length() > 0) {
			indicateFailure(messages.getString("nick_name_not_allowed_for_corporation"));
		}
		
		if (masterRecordChange.getSexCode().equals("E") && masterRecordChange.getSpouseName().trim().length() > 0) {
			indicateFailure(messages.getString("spouse_name_not_allowed_for_corporation"));
		}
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
		return MPRCHG;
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
		return masterRecordChange;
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
		return new BatchInputItem("E0325", getCopyObject(),getTrxType());
	}

	/**
	 * A custom implementation of the <em>toString</em> method, used primarily
	 * for debugging.
	 */
	@Override
	public String toString()
	{
		if (masterRecordChange != null)
			return masterRecordChange.toString();
		else if (fieldValues != null)
			return toCsv();
		else
			return super.toString();
	}

	public String formatDate(Date date) {
		String birthDate = "";
		if (date != null) {
			DateFormat dateFormat = new SimpleDateFormat("yyyyMMdd");
			birthDate = dateFormat.format(date);
			return birthDate;
		}
		return birthDate;
	}
}
