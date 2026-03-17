package com.csc.fsg.life.webapp.pplus.producer;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import jakarta.faces.convert.ConverterException;

import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AgthistModel;
import com.csc.fsg.life.pplus.arch.bo.InfohistModel;
import com.csc.fsg.life.pplus.arch.bo.InfohistModelImpl;
import com.csc.fsg.life.pplus.arch.bo.ProdHistDetail;
import com.csc.fsg.life.pplus.arch.bo.SearchRequest;
import com.csc.fsg.life.pplus.arch.service.ProducerHistoryDetailService;
import com.csc.fsg.life.webapp.pplus.common.PPlusSessionData;
import com.csc.fsg.life.webapp.pplus.search.DetailedSearchCustomBackingBean;
import com.csc.fsg.life.webapp.pplus.session.PPlusNavigationHistory;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;

/* Modifications: PPREL14-945, PP1402-75, PP1402-31, T0202, ENH1275 */

/**
 * Custom backing bean for the Producer History Detail page.
 */
public class ProducerHistoryDetailCustomBackingBean
	extends ProducerHistoryDetailBackingBean
{
	private static final long serialVersionUID = -5958602130213738421L;
	private static final List<String> preCalcCompensationEvents = Arrays.asList("AX", "AU");

	public static final String PRODUCER_DETAIL_KEY = "com.csc.fsg.life.webapp.pplus.producer.ProducerHistoryDetailCustomBackingBean.PRODUCER_DETAIL_KEY";
	public static final String PRODUCER_SEARCH_CRITERIA_KEY = "com.csc.fsg.life.webapp.pplus.producer.ProducerHistoryDetailCustomBackingBean.PRODUCER_SEARCH_CRITERIA_KEY";
	private FacesErrorUtil errorUtil = null;

	private Map<String, Object> parameterMap = null;

	/**
	 * Default constructor.
	 */
	public ProducerHistoryDetailCustomBackingBean()
	{
		super();
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.producer.ProducerHistoryDetailCustom");
	}

	/**
	 * Lifecycle method used for initialization.
	 */
	@Override
	public void init()
		throws BusinessException
	{
		if (isInitialized())
			return;

		super.init();

		if (isParameterMapPresent())
			retrieveHistory();
		else
			errorUtil.addBundleMessage("missing_key_data");
	}

	/**
	 * Retrieve the history detail information corresponding to the received
	 * input key data.
	 */
	@SuppressWarnings("unchecked")
	private void retrieveHistory()
	{
		try
		{
			parameterMap = (Map<String, Object>) getParametersMap();
			AgthistModel model = (AgthistModel) parameterMap.get(PRODUCER_DETAIL_KEY);

			ProducerHistoryDetailService service = (ProducerHistoryDetailService) getService("producerHistoryDetailService");
			agthistModel = service.retrieveDetail(buildServiceParam(), model);
			
			if (agthistModel == null)
				errorUtil.addBundleMessage("unable_to_retrieve");
			else {	
				if(agthistModel.getAccountType()!=null && !agthistModel.getAccountType().isEmpty())
					agthistModel.setAccountType(SelectHelper.getDisplayValue(getUserContext(), "EFT_ACCOUNT_TYPE", agthistModel.getAccountType()));
				if (agthistModel.getPctMonUseCode() != null && agthistModel.getPctMonUseCode().equals("M")) {
					if (agthistModel.getPctPdNumMonPd() != null)
						setAdvRateOrNumOfMths(agthistModel.getPctPdNumMonPd().toString().substring(0, agthistModel.getPctPdNumMonPd().toString().indexOf('.')));
				} else {
					setAdvRateOrNumOfMths(formatDoubleAsPercentString(agthistModel.getPctPdNumMonPd(), 2));
				}
				
				if(!agthistModel.getTransId().trim().equalsIgnoreCase("AX"))
				agthistModel.setBonusPlanId("");
				if(model.getBonusPlanId() != null && (model.getBonusPlanId().trim().equalsIgnoreCase("BN1")||model.getBonusPlanId().trim().equalsIgnoreCase("BN2"))){
				
				//begin *** abansal21 ***requirement changed
				/*getAgthistModel().setCommissionRate(new Double(0));
				getAgthistModel().setPremiumAmount(new Double(0));
				getAgthistModel().setCommPctSplit(new Double(0));
				getAgthistModel().setCoveragePlanCode("");*/
				//End *** abansal21 ***requirement changed
				
				InfohistModelImpl infoModel = (InfohistModelImpl) getBean("infohistModel");
				infoModel.setCompanyCode(agthistModel.getCompanyCode());
				infoModel.setAgentId(DAOUtils.getJustifiedString(agthistModel.getAgentId().trim().toUpperCase(), 10));
				//List infoHistList = new ArrayList();
				
				try {
					List<InfohistModel>infoHistList = service.getInfohistRecords(infoModel, getUserContext());
					if(infoHistList.size()!=0)
					{
						for (int i=0;i<infoHistList.size();i++){
							
							ProdHistDetail tempObj = (ProdHistDetail) getBean("prodHistDetail");
							tempObj.setReceiverId(infoHistList.get(i).getPolicyNumber());
							tempObj.setStatCompany(infoHistList.get(i).getStatCompanyCd());
							tempObj.setAmountPaid(infoHistList.get(i).getAmountPaid());
							tempObj.setBasicAmount(infoHistList.get(i).getBasisAmount());
							tempObj.setWritingAgentId(infoHistList.get(i).getWritingAgentId());
							tempObj.setWritingAgentProfile(infoHistList.get(i).getWritingAgentPro());
							tempObj.setPaidProducerProfile(infoHistList.get(i).getPaidAgentProfile());
							if(infoHistList.get(i).getReversalCode() != null && infoHistList.get(i).getReversalCode().equalsIgnoreCase("R")){
								tempObj.setDebitCreditCode("D");
							}else {
								tempObj.setDebitCreditCode("C");
							}
							prodHistDetail.add(tempObj);
							
						}
							
					}
				} catch (BusinessException e) {
					e.printStackTrace();
				}
				}
			}
		}
		catch (BusinessException e)
		{
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}
	}

	/**
	 * Respond to click on the <em>Policy History</em> button.
	 * 
	 * @return String literal used to indicate navigation to the Policy History
	 *         page.
	 */
	public String showPolicyHistory()
	{
		if (preCalcCompensationEvents.contains(agthistModel.getTransId()))
			return showPreCalcCompensationHistoryIndex();
		else
			return showPolicyHistoryIndex();
	}

	/**
	 * In response to click on the <em>Policy History</em> button, navigate to
	 * Pre-Calculated Compensation History page.
	 * 
	 * @return String literal used to indicate navigation to the Pre-Calculated
	 *         Compensation History page.
	 */
	public String showPreCalcCompensationHistoryIndex()
	{
		PPlusSessionData sessionData = (PPlusSessionData) getSessionData();
		PPlusNavigationHistory navHistory = sessionData.getNavigationHistory();

		// If arrived here directly from Pre-Calculated Compensation History,
		// then state of the Pre-Calculated Compensation History backing bean
		// will be automatically restored, and thus no further action is needed
		// here. Otherwise indicate that this state needs to be established.
		if (!navHistory.hasArrivedFromPreCalcCompHistory())
		{
			DetailedSearchCustomBackingBean searchBean = (DetailedSearchCustomBackingBean) FacesUtils.getManagedBean("DetailedSearchBackingBean");
			try
			{
				searchBean.init();
			}
			catch (BusinessException e)
			{
				FacesUtils.addErrorMessages(e);
				e.printStackTrace();
			}

			AgthistModel model = (AgthistModel) parameterMap.get(PRODUCER_DETAIL_KEY);
			model.setEffectiveDte(agthistModel.getEffectiveDte());
			SearchRequest searchRequest = prepareSearchRequest(searchBean);
			searchRequest.setCompanyCode(model.getCompanyCode());
			searchRequest.setAccountId(model.getPolicyNumber());
			searchBean.setAccountTypeOfSearch("CAJXHISTORY");

			searchBean.search();
		}
		bindParametersMap(parameterMap);
		return "CAJXHISTORY";
	}

	/**
	 * In response to click on the <em>Policy History</em> button, navigate to
	 * Policy History page.
	 * 
	 * @return String literal used to indicate navigation to the Policy History
	 *         page.
	 */
	public String showPolicyHistoryIndex()
	{
		PPlusSessionData sessionData = (PPlusSessionData) getSessionData();
		PPlusNavigationHistory navHistory = sessionData.getNavigationHistory();

		// If arrived here directly from Policy History, then state of the
		// Policy History backing bean will be automatically restored, and thus
		// no further action is needed here. Otherwise indicate that this state
		// needs to be established.
		if (!navHistory.hasArrivedFromPolicyHistory())
		{
			DetailedSearchCustomBackingBean searchBean = (DetailedSearchCustomBackingBean) FacesUtils.getManagedBean("DetailedSearchBackingBean");

			try
			{
				searchBean.init();
			}
			catch (BusinessException e)
			{
				FacesUtils.addErrorMessages(e);
				e.printStackTrace();
			}

			AgthistModel model = (AgthistModel) parameterMap.get(PRODUCER_DETAIL_KEY);
			SearchRequest searchRequest = prepareSearchRequest(searchBean);
			searchRequest.setCompanyCode(model.getCompanyCode());
			searchRequest.setAccountId(model.getPolicyNumber());

			searchBean.search();
			bindParametersMap(parameterMap);
		}

		return "POLHISTORY";
	}

	/**
	 * Respond to click on the <em>Producer History</em> button.
	 * 
	 * @return String literal used to indicate navigation to the Producer
	 *         History page.
	 */
	public String showProducerHistoryIndex()
	{
		PPlusSessionData sessionData = (PPlusSessionData) getSessionData();
		PPlusNavigationHistory navHistory = sessionData.getNavigationHistory();

		// If arrived here directly from Producer History, then state of the
		// Producer History backing bean will be automatically restored, and
		// thus no further action is needed here. Otherwise indicate that this
		// state needs to be established.
		if (!navHistory.hasArrivedFromProducerHistory())
		{
			DetailedSearchCustomBackingBean searchBean = (DetailedSearchCustomBackingBean) FacesUtils.getManagedBean("DetailedSearchBackingBean");

			try
			{
				searchBean.init();
			}
			catch (BusinessException e)
			{
				FacesUtils.addErrorMessages(e);
				e.printStackTrace();
			}

			AgthistModel model = (AgthistModel) parameterMap.get(PRODUCER_DETAIL_KEY);
			SearchRequest searchRequest = prepareSearchRequest(searchBean);
			searchRequest.setCompanyCode(model.getCompanyCode());
			searchRequest.setProducerId(model.getAgentId());

			searchBean.search();
			bindParametersMap(parameterMap);
		}

		return "HISTORY";
	}

	/**
	 * @return An instance of search request bean with key fields initialized to
	 *         empty strings.
	 */
	private SearchRequest prepareSearchRequest(DetailedSearchCustomBackingBean searchBean)
	{
		SearchRequest searchRequest = searchBean.getSearchRequest();
		searchRequest.setCompanyCode("");
		searchRequest.setProducerId("");
		searchRequest.setAccountId("");
		searchRequest.setOfficeId("");
		searchRequest.setSocialSecurityNumber("");
		return searchRequest;
	}

	/**
	 * @return A flag indicating whether
	 *         <em>Show Policy History<em> button should be disabled.
	 */
	public boolean isShowPolicyHistoryDisabled()
	{
		return agthistModel == null || !StringUtils.hasText(agthistModel.getPolicyNumber());
	}
	
	/**
	 * 
	 * @param value
	 * @param scale
	 * @return double as a string suffixed with a percent sign.
	 */
	private String formatDoubleAsPercentString(Double value, int scale) {
		// format the value as a percent
        NumberFormat numberFormat = NumberFormat.getPercentInstance();
        numberFormat.setMinimumFractionDigits(scale); 
        numberFormat.setMaximumFractionDigits(scale);
        if (numberFormat instanceof DecimalFormat) {
            DecimalFormat df = (DecimalFormat) numberFormat;
            df.setNegativePrefix("(");
            df.setNegativeSuffix("%)");
        }
        String doubleStr = null;
        try {
        	doubleStr = numberFormat.format(value / 100);
        } catch(Exception e) {
           e.printStackTrace();
           throw new ConverterException("Unable to format " + value, e);
        }
        return doubleStr;
	}
}
