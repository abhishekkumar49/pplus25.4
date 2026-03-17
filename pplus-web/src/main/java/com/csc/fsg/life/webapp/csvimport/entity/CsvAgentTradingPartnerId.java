package com.csc.fsg.life.webapp.csvimport.entity;

import static com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType.TPID;

import java.io.IOException;
import java.text.ParseException;
import java.util.List;
import java.util.ResourceBundle;

import com.csc.fsg.life.biz.bo.BatchInputItem;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.copyobject.CopyObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.service.ProducerTemplateAddInitService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalBrokerDealerData;
import com.csc.fsg.life.pplus.producer.copyobject.AMITradingPartnerCopyObject;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntity;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType;
import com.csc.fsg.life.webapp.csvimport.engine.ManagedBeanFactory;
import com.csc.fsg.life.webapp.csvimport.engine.ValueTracker;

/* Modifications: PPLUS-2566, PPLUS-2563, ENH1312, PPLUSDEV-11096	
 */

public class CsvAgentTradingPartnerId extends CsvEntity {
	private static final long serialVersionUID = -950234859487202345L;
	private static final ResourceBundle messages = ResourceBundle
			.getBundle("com.csc.fsg.life.webapp.pplus.producer.ProducerMaintenanceTradingPartnerCustom");
	private transient AMITradingPartnerCopyObject tradingPartnerId = null;
	String startDate;
	String endDate;
	private AgentPersonal agentPersonal = null;
	List<AgentPersonal> list = null;
	private  boolean isExisting = false;

	/**
	 * Constructor.
	 * 
	 * @param userContext
	 *            Encapsulation of user-related information in the current
	 *            session.
	 * 
	 * @param beanFactory
	 *            An object, which facilitates access to the framework-provided
	 *            managed bean functionality.
	 * 
	 * @param headers
	 *            An array of strings, whose values reflect column headers, as
	 *            specified in the first line of the input csv file.<br>
	 *            Length of this array represents number of columns in the
	 *            imported file.
	 * 
	 * @param inputLine
	 *            A text line holding a series of comma-separated values, which
	 *            will be used to populate fields of this Entity.
	 * 
	 * @param lineNbr
	 *            Line number indicating current position in the input csv file.
	 * 
	 * @exception IOException
	 * 
	 */
	public CsvAgentTradingPartnerId(PPlusUserContext userContext, ManagedBeanFactory beanFactory, String[] headers,
			String inputLine, int lineNbr) throws IOException {
		super(headers, inputLine);
		logParseActivity(TPID, lineNbr);

		if (isComment())
			return;

		try {
			buildBusinessTransaction(userContext, beanFactory, lineNbr);
		} catch (BusinessObjectException e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create an instance of the business object, which will be submitted to the
	 * Service Manager as a representation of the corresponding line in the
	 * input file.
	 * 
	 * @param userContext
	 *            Encapsulation of user-related information in the current
	 *            session.
	 * 
	 * @param beanFactory
	 *            An object, which provides access to the framework-provided
	 *            managed bean functionality.
	 * 
	 * @param lineNbr
	 *            Line number indicating position of <em>inputLine</em> in the
	 *            input csv file.
	 * @throws BusinessException 
	 * @throws ServiceManagerException 
	 */
	private void buildBusinessTransaction(PPlusUserContext userContext, ManagedBeanFactory beanFactory, int lineNbr)
			throws BusinessObjectException {
		tradingPartnerId = (AMITradingPartnerCopyObject) beanFactory.getManagedBean("amiTradingPartner");

		buildCustomDefaultValues();

		ValueTracker values = new ValueTracker(fieldValues);

		setPropertyValue(tradingPartnerId, "companyCode", values.getNextValue(), lineNbr,
				values.getLatest1BasedColumn());
		setPropertyValue(tradingPartnerId, "agentId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(tradingPartnerId, "clearinghouseName", values.getNextValue(), lineNbr,
				values.getLatest1BasedColumn());
		
		try {
			getAgentPersonalInfo(tradingPartnerId.getCompanyCode(), tradingPartnerId.getAgentId());
		} catch (ServiceManagerException e) {
			e.printStackTrace();
		} catch (BusinessException e) {
			indicateFailure(e.getMessage());
			return;
		}
		
		try {
			for (int i = 0; i < agentPersonal.getAgentPersonalBrokerDealerData().size(); i++) {
				AgentPersonalBrokerDealerData one = agentPersonal.getAgentPersonalBrokerDealerData().get(i);
				if (one.getClearinghouseName().equalsIgnoreCase(tradingPartnerId.getClearinghouseName())) {
					setNonKeyFields(values, lineNbr);
				}
			}
		} catch (ParseException pe) {
			pe.printStackTrace();
		}
		if (!isExisting) {
			setPropertyValue(tradingPartnerId, "tradePartnerIdNum", values.getNextValue(), lineNbr,
					values.getLatest1BasedColumn());
			setPropertyValue(tradingPartnerId, "startDate", values.getNextValue(), lineNbr,
					values.getLatest1BasedColumn());

			String endDate = values.getNextValue();
			if (endDate != null && !endDate.trim().equals(""))
				setPropertyValue(tradingPartnerId, "eendDate", endDate, lineNbr, values.getLatest1BasedColumn());
			else {
				try {
					tradingPartnerId.setEendDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
				} catch (ParseException e) {
					e.printStackTrace();
				}
			}
		}

		checkAllRequiredValues(tradingPartnerId);
		validate();

	}

	public AgentPersonal getAgentPersonalInfo(String companyCode, String agentId)
			throws ServiceManagerException, BusinessException {

		InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
		inquiryRequest.init(getUserContext());

		if (companyCode != null && agentId != null) {
			inquiryRequest.setCompanyCode(companyCode);
			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(agentId.trim(), 10));
			agentPersonal = (AgentPersonal) ((ProducerTemplateAddInitService) getService(
					"producerTemplateAddInitService")).inquireAgent(buildServiceParam(), inquiryRequest);
		} else {
			agentPersonal = (AgentPersonal) getBean("agentPersonal");
			agentPersonal.init(getUserContext());
		}
		// Set the producer information in the user context.
		((PPlusUserContext) getUserContext()).setCurrentAgentPersonal(agentPersonal);
		
		return agentPersonal;
	}
	
	@SuppressWarnings("unused")
	private void setNonKeyFields(ValueTracker values, int lineNbr) throws CopyObjectException, ParseException {
		isExisting = true;
		String tradingPartnerNum = null;
		String startDte = null;
		String endDte = null;

		tradingPartnerNum = values.getNextValue();
		if (agentPersonal != null && tradingPartnerNum.equals("*")) {
			tradingPartnerId.setAmiTradingPtnrIdInd("N");
			tradingPartnerId.setTradePartnerIdNum(
					agentPersonal.getAgentPersonalBrokerDealerData().get(0).getTradePartnerIdNum());
		} else {
			tradingPartnerId.setAmiTradingPtnrIdInd("Y");
			setPropertyValue(tradingPartnerId, "tradePartnerIdNum", tradingPartnerNum, lineNbr,
					values.getLatest1BasedColumn());
		}

		startDte = values.getNextValue();
		if (agentPersonal != null && startDte.equals("*")) {
			tradingPartnerId.setAmiTradingPtnrStartInd("N");
			tradingPartnerId.setStartDate(agentPersonal.getAgentPersonalBrokerDealerData().get(0).getStartDate());
		} else {
			tradingPartnerId.setAmiTradingPtnrStartInd("Y");
			setPropertyValue(tradingPartnerId, "startDate", startDte, lineNbr, values.getLatest1BasedColumn());
		}

		endDte = values.getNextValue();
		if (agentPersonal != null && endDte.equals("*")) {
			tradingPartnerId.setAmiEndDateInd("N");
			if (agentPersonal.getAgentPersonalBrokerDealerData().get(0).getEendDate() != null
					&& !agentPersonal.getAgentPersonalBrokerDealerData().get(0).getEendDate().equals("")) {
				tradingPartnerId.setEendDate(agentPersonal.getAgentPersonalBrokerDealerData().get(0).getEendDate());
			} else {
				tradingPartnerId.setEendDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
			}
		} else if (endDte.trim().equalsIgnoreCase("")) {
			tradingPartnerId.setAmiEndDateInd("Y");
			tradingPartnerId.setEendDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
		} else if (endDte != null && !endDte.trim().equalsIgnoreCase("")) {
			tradingPartnerId.setAmiEndDateInd("Y");
			setPropertyValue(tradingPartnerId, "eendDate", endDte, lineNbr, values.getLatest1BasedColumn());
		}
	}

	private void validate() {
		if (tradingPartnerId.getTradePartnerIdNum() == null || tradingPartnerId.getTradePartnerIdNum().isEmpty())
			indicateFailure(messages.getString("invalid_trading_partner_id"));
		if (!tradingPartnerId.getCompanyCode().isEmpty())
			checkAllowableValue("CompanyCode", "companyCode", tradingPartnerId.getCompanyCode());
		else
			indicateMissingRequiredValue("COMPANY-CODE");
		if (tradingPartnerId.getStartDate() == null)
			indicateMissingRequiredValue("startDate");
		if (tradingPartnerId.getStartDate() != null && tradingPartnerId.getEendDate() != null
				&& tradingPartnerId.getStartDate().after(tradingPartnerId.getEendDate()))
			indicateFailure(messages.getString("end_dte_lt_strt_dte"));
		if (tradingPartnerId.getClearinghouseName() != null && !(tradingPartnerId.getClearinghouseName().isEmpty()))
			checkAllowableValue("ClearingHouseName", "CLRING-HOUSE-NAME", tradingPartnerId.getClearinghouseName());
		else
			indicateFailure(messages.getString("invalid_clearing_house"));
		
		if (tradingPartnerId.getClearinghouseName().trim().equalsIgnoreCase("NSCC")) {
			if (tradingPartnerId.getTradePartnerIdNum().trim().length() > 4)
				indicateFailure(messages.getString("trading_partner_length"));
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
	public boolean isRootCopybook() {
		return true;
	}

	/**
	 * @return Type of <code>CsvEntity</code> associated with this object.
	 */
	@Override
	public CsvEntityType getEntityType() {
		return TPID;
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
		return tradingPartnerId;
	}

	/**
	 * This method is used to obtain the output of the method
	 * <code>getCopyObject()</code> wrapped in a container object, along with
	 * associated data, such as Event Id.
	 * 
	 * @return The container with copy object and associated data.
	 */
	@Override
	public BatchInputItem getImportInputItem() {
		return new BatchInputItem("E0306", getCopyObject(), getTrxType());
	}

	/**
	 * A custom implementation of the <em>toString</em> method, used primarily
	 * for debugging.
	 */
	@Override
	public String toString() {
		if (tradingPartnerId != null)
			return tradingPartnerId.toString();
		else if (fieldValues != null)
			return toCsv();
		else
			return super.toString();
	}
}
