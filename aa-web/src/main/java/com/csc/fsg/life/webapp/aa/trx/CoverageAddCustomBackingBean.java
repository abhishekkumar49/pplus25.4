package com.csc.fsg.life.webapp.aa.trx;

import java.beans.IntrospectionException;
import java.beans.PropertyDescriptor;
import java.lang.reflect.InvocationTargetException;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.aa.arch.bo.GstrxAgtModel;
import com.csc.fsg.life.aa.arch.bo.GstrxModel;
import com.csc.fsg.life.aa.arch.service.CoverageAddService;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.webapp.aa.common.AaSessionData;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;

/* Modification: ENH0789, PPLUSDEV-15756, ENH1524 */

public class CoverageAddCustomBackingBean extends CoverageAddBackingBean{

	private FacesErrorUtil errorUtil = null;
	private static final String OPERATION_ADD = "ADD";
	private static final String OPERATION_UPDATE = "UPDATE";
	private static final String OPERATION_CLONE = "CLONE";
	List<GstrxAgtModel> gstrxAgtModelList = new ArrayList<GstrxAgtModel>();
	/**
	 * Default constructor.
	 */
	public CoverageAddCustomBackingBean() {
	
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.aa.trx.CoverageAddCustom");
	}
	/**
	 * Lifecycle method used to initialize any beans prior to page load.
	 * 
	 * @throws BusinessException
	 *             If there is an exception during initialization.
	 */
	@Override
	public void init() throws BusinessException {
		if (isInitialized())
			return;

		super.init();
		setCoverageAddIndex();
	}
	/**
	 * Sets Policy Add Transaction Index List box with the current records from
	 * the EATRX Table
	 */
	private void setCoverageAddIndex() {
		AaSessionData session = (AaSessionData) getSessionData();
		GstrxModel model = (GstrxModel) getBean("gstrxModel");

		try {
			if (session.getSeqNum() != null && session.getSeqNum() > 0) {
				this.gstrxModel.add(getCoverageAddService().getCoverageAddRecord(getUserContext(), session.getSeqNum()));
			} else {
				model.setPolicyNumber(session.getPolicyNumber());
				model.setCoveragePlan(session.getPlanCode());
				model.setCyclNo(session.getCycleIdentifier());
				model.setL1AgentId(session.getProducerId());
				model.setL1AgentProfile(session.getProfile());
				this.gstrxModel = getCoverageAddService().getCoverageAddData(getUserContext(), model);
				if (gstrxModel != null && gstrxModel.size() == 1)
					selectRow = "Y";
				else
					selectRow = "N";
			}
			
			if (gstrxModel.size() > 200) {
				errorUtil.addBundleMessage("search_refinement_required");
				gstrxModel.remove(200);
			}

		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				e.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	/**
	 * Respond to a click on the <em>Submit</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 * @throws BusinessException 
	 */
	public String processSubmit() throws BusinessException {

		if (validateGrid()) {
			boolean result = true;
			if (operation.equalsIgnoreCase(OPERATION_ADD))
				result = processMainAdd();
			else if (operation.equalsIgnoreCase(OPERATION_UPDATE))
				result = processUpdate();
			else if (operation.equalsIgnoreCase(OPERATION_CLONE))
				result = processClone();
			

			if (result) {
				postSuccessFulTransaction();
			}
		}
		return "COVADD";
	}
	
	/**
	 * Value Change Event for the Row clicked by user.
	 */
	public void gstrxModelSelectedRowChanged(ValueChangeEvent event) throws ServiceManagerException, BusinessException {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		if (getGstrxModelSelectedObject() != null) {
			populateDetailFields(getGstrxModelSelectedObject());
			populateAgtDetailFields(getGstrxModelSelectedObject());
			setOperation(OPERATION_UPDATE);
			setIsIssueStateChanged(false);
		} else {
			resetCoverageData();
			resetAgentData();
			setOperation("");
			setIsIssueStateChanged(true);
		}
		
		if (selectRow != null && selectRow == "Y")
			selectRow = "N";
		
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null, "COVADD");

		FacesContext.getCurrentInstance().renderResponse();
	}
	
	/**
	 * validate the entered data
	 * 
	 * @return boolean
	 */

	private boolean validateGrid() {
		if ((getProdRecAgentId1() != null && !getProdRecAgentId1().isEmpty())
				|| (getProdRecAgentProfile1() != null && !getProdRecAgentProfile1().isEmpty())) {
			if (getProdRecCommSplit1st_Total().compareTo(new Double("100")) != 0) {
				FacesUtils.addErrorMessage("commission1stTot", errorUtil.getMessage("first_yr_split_lt_100"));
				return false;
			}
			if (getProdRecCommSplitRen_Total().compareTo(new Double("100")) != 0) {
				FacesUtils.addErrorMessage("commissionRnlTot", errorUtil.getMessage("ren_splits_lt_100"));
				return false;
			}
			if (getProdRecProdSplit1st_Total().compareTo(new Double("100")) != 0) {
				FacesUtils.addErrorMessage("production1stTot", errorUtil.getMessage("first_yr_prod_splits_lt_100"));
				return false;
			}
			if (getProdRecProdSplitRen_Total().compareTo(new Double("100")) != 0) {
				FacesUtils.addErrorMessage("productionRnlTot", errorUtil.getMessage("ren_prod_splits_lt_100"));
				return false;
			}
		}
		return true;
	}
	
	public String initiateAddProcess() {

		setOperation(OPERATION_ADD);
		resetCoverageData();
		resetAgentData();
		setGstrxModelSelectedRows("");
		if (selectRow != null && selectRow == "Y")
			selectRow = "N";
		
		return "COVADD";
	}
	
	/**
	 * Populate the data entry fields on the selection of particular row on the
	 * Policy Add Transaction List box
	 * 
	 * @param eatrxModel
	 *            Model corresponding to the Table EATRX
	
	 */
	private void populateDetailFields(GstrxModel  record) {
		
		setCyclNo(record.getCyclNo());
		setCompanyCode(record.getCompanyCode());
		setPolicyNumber(record.getPolicyNumber());
		setCoveragePlan(record.getCoveragePlan());
		setTrxCode(record.getTrxCode());
		setIssueState(record.getIssueState());
		setResidentState(record.getResidentState());
		setApplicationState(record.getApplicationState());
		setDeliveryState(record.getDeliveryState());
		setIssueCounty(record.getIssueCounty());
		setEffectiveDate(record.getEffectiveDate());
		setProcessDate(record.getProcessDate());
		setOrigProcessDate(record.getOrigProcessDate());
		setIssueDate(record.getIssueDate());
		setAppSignedDate(record.getAppSignedDate());
		setHomeOffcRecDate(record.getHomeOffcRecDate());
		setProductCode1(record.getProductCode1());
		setCoverageQualifier(record.getCoverageQualifier());
		setIssueAge(record.getIssueAge().longValue());
		setInsuredLastName(record.getInsuredLastName());
		setInsuredDob(record.getInsuredDob());
		setOriginatorCode(record.getOriginatorCode());
		setTrxAmt(record.getTrxAmt());
		setCoverageFace(record.getCoverageFace());
		setModelPremium(record.getModelPremium());
		setSystemSourceCode(record.getSystemSourceCode());
		
		if (record.getConfirmationIdind().equalsIgnoreCase("Y"))
			setConfirmationIdind(true);
		else
			setConfirmationIdind(false);
		setConfirmationIdName(record.getConfirmationIdName());
		
		if (record.getAdvanceInd().equalsIgnoreCase("Y"))
			setAdvanceInd(true);
		else
			setAdvanceInd(false);
		
		
		setSigningAgt(record.getSigningAgt());
		setPlanId(record.getPlanId());
		setGroupProcessesInd(record.getGroupProcessesInd());
		setProducerGroupCode(record.getProducerGroupCode());
		setTeamId(record.getTeamId());
		setCoverageType(record.getCoverageType());
		setConfirmationIdName(record.getConfirmationIdName());
	}
	
	private void populateAgtDetailFields(GstrxModel record) {
		GstrxAgtModel gstrxAgtModel = (GstrxAgtModel) getBean("gstrxAgtModel");
		gstrxAgtModel.setSeqNum((long) record.getSeqNum().intValue());
		if (gstrxAgtModelList != null)
			gstrxAgtModelList.clear();
		
		try {
			gstrxAgtModelList = getCoverageAddService().getCoverageAddAgentData(getUserContext(), gstrxAgtModel);
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				e.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
		} catch (BusinessException e) {
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
		}

		if (gstrxAgtModelList != null && gstrxAgtModelList.size() > 0) {
			for (int i = 0; i < gstrxAgtModelList.size(); i++) {
				if (i == 0 && gstrxAgtModelList.get(i).getL1AgtId().trim().length() != 0) {
					setProdRecAgentId1(gstrxAgtModelList.get(i).getL1AgtId());
					setProdRecAgentProfile1(gstrxAgtModelList.get(i).getL1AgtPro());
					setCommFirstYear1(gstrxAgtModelList.get(i).getCommPct1st());
					setCommSplitRen1(gstrxAgtModelList.get(i).getCommPctRnl());
					setProdFirstYear1(gstrxAgtModelList.get(i).getProdPct1st());
					setProdSplitRen1(gstrxAgtModelList.get(i).getProdPctRnl());
					continue;
				} else if (i == 0 && gstrxAgtModelList.get(i).getL1AgtId().equalsIgnoreCase("")) {
					setCommFirstYear1(0.0);
					setCommSplitRen1(0.0);
					setProdFirstYear1(0.0);
					setProdSplitRen1(0.0);
				}
				if (i == 1 && !gstrxAgtModelList.get(i).getL1AgtId().equalsIgnoreCase("")) {
					setProdRecAgentId2(gstrxAgtModelList.get(i).getL1AgtId());
					setProdRecAgentProfile2(gstrxAgtModelList.get(i).getL1AgtPro());
					setCommFirstYear2(gstrxAgtModelList.get(i).getCommPct1st());
					setCommSplitRen2(gstrxAgtModelList.get(i).getCommPctRnl());
					setProdFirstYear2(gstrxAgtModelList.get(i).getProdPct1st());
					setProdSplitRen2(gstrxAgtModelList.get(i).getProdPctRnl());
					continue;
				} else if (i == 1 && gstrxAgtModelList.get(i).getL1AgtId().equalsIgnoreCase("")) {
					setCommFirstYear2(0.0);
					setCommSplitRen2(0.0);
					setProdFirstYear2(0.0);
					setProdSplitRen2(0.0);
				}
				if (i == 2 && !gstrxAgtModelList.get(i).getL1AgtId().equalsIgnoreCase("")) {
					setProdRecAgentId3(gstrxAgtModelList.get(i).getL1AgtId());
					setProdRecAgentProfile3(gstrxAgtModelList.get(i).getL1AgtPro());
					setCommFirstYear3(gstrxAgtModelList.get(i).getCommPct1st());
					setCommSplitRen3(gstrxAgtModelList.get(i).getCommPctRnl());
					setProdFirstYear3(gstrxAgtModelList.get(i).getProdPct1st());
					setProdSplitRen3(gstrxAgtModelList.get(i).getProdPctRnl());
					continue;
				} else if (i == 2 && gstrxAgtModelList.get(i).getL1AgtId().equalsIgnoreCase("")) {
					setCommFirstYear3(0.0);
					setCommSplitRen3(0.0);
					setProdFirstYear3(0.0);
					setProdSplitRen3(0.0);
				}
				if (i == 3 && !gstrxAgtModelList.get(i).getL1AgtId().equalsIgnoreCase("")) {
					setProdRecAgentId4(gstrxAgtModelList.get(i).getL1AgtId());
					setProdRecAgentProfile4(gstrxAgtModelList.get(i).getL1AgtPro());
					setCommFirstYear4(gstrxAgtModelList.get(i).getCommPct1st());
					setCommSplitRen4(gstrxAgtModelList.get(i).getCommPctRnl());
					setProdFirstYear4(gstrxAgtModelList.get(i).getProdPct1st());
					setProdSplitRen4(gstrxAgtModelList.get(i).getProdPctRnl());
					continue;
				} else if (i == 3 && gstrxAgtModelList.get(i).getL1AgtId().equalsIgnoreCase("")) {
					setCommFirstYear4(0.0);
					setCommSplitRen4(0.0);
					setProdFirstYear4(0.0);
					setProdSplitRen4(0.0);
				}
				if (i == 4 && !gstrxAgtModelList.get(i).getL1AgtId().equalsIgnoreCase("")) {
					setProdRecAgentId5(gstrxAgtModelList.get(i).getL1AgtId());
					setProdRecAgentProfile5(gstrxAgtModelList.get(i).getL1AgtPro());
					setCommFirstYear5(gstrxAgtModelList.get(i).getCommPct1st());
					setCommSplitRen5(gstrxAgtModelList.get(i).getCommPctRnl());
					setProdFirstYear5(gstrxAgtModelList.get(i).getProdPct1st());
					setProdSplitRen5(gstrxAgtModelList.get(i).getProdPctRnl());
					continue;
				} else if (i == 4 && gstrxAgtModelList.get(i).getL1AgtId().equalsIgnoreCase("")) {
					setCommFirstYear5(0.0);
					setCommSplitRen5(0.0);
					setProdFirstYear5(0.0);
					setProdSplitRen5(0.0);
				}
				if (i == 5 && !gstrxAgtModelList.get(i).getL1AgtId().equalsIgnoreCase("")) {
					setProdRecAgentId6(gstrxAgtModelList.get(i).getL1AgtId());
					setProdRecAgentProfile6(gstrxAgtModelList.get(i).getL1AgtPro());
					setCommFirstYear6(gstrxAgtModelList.get(i).getCommPct1st());
					setCommSplitRen6(gstrxAgtModelList.get(i).getCommPctRnl());
					setProdFirstYear6(gstrxAgtModelList.get(i).getProdPct1st());
					setProdSplitRen6(gstrxAgtModelList.get(i).getProdPctRnl());
					continue;
				} else if (i == 5 && gstrxAgtModelList.get(i).getL1AgtId().equalsIgnoreCase("")) {
					setCommFirstYear6(0.0);
					setCommSplitRen6(0.0);
					setProdFirstYear6(0.0);
					setProdSplitRen6(0.0);
				}
				if (i == 6 && !gstrxAgtModelList.get(i).getL1AgtId().equalsIgnoreCase("")) {
					setProdRecAgentId7(gstrxAgtModelList.get(i).getL1AgtId());
					setProdRecAgentProfile7(gstrxAgtModelList.get(i).getL1AgtPro());
					setCommFirstYear7(gstrxAgtModelList.get(i).getCommPct1st());
					setCommSplitRen7(gstrxAgtModelList.get(i).getCommPctRnl());
					setProdFirstYear7(gstrxAgtModelList.get(i).getProdPct1st());
					setProdSplitRen7(gstrxAgtModelList.get(i).getProdPctRnl());
					continue;
				} else if (i == 6 && gstrxAgtModelList.get(i).getL1AgtId().equalsIgnoreCase("")) {
					setCommFirstYear7(0.0);
					setCommSplitRen7(0.0);
					setProdFirstYear7(0.0);
					setProdSplitRen7(0.0);
				}
				if (i == 7 && !gstrxAgtModelList.get(i).getL1AgtId().equalsIgnoreCase("")) {
					setProdRecAgentId8(gstrxAgtModelList.get(i).getL1AgtId());
					setProdRecAgentProfile8(gstrxAgtModelList.get(i).getL1AgtPro());
					setCommFirstYear8(gstrxAgtModelList.get(i).getCommPct1st());
					setCommSplitRen8(gstrxAgtModelList.get(i).getCommPctRnl());
					setProdFirstYear8(gstrxAgtModelList.get(i).getProdPct1st());
					setProdSplitRen8(gstrxAgtModelList.get(i).getProdPctRnl());
					continue;
				} else if (i == 7 && gstrxAgtModelList.get(i).getL1AgtId().equalsIgnoreCase("")) {
					setCommFirstYear8(0.0);
					setCommSplitRen8(0.0);
					setProdFirstYear8(0.0);
					setProdSplitRen8(0.0);
				}
				if (i == 8 && !gstrxAgtModelList.get(i).getL1AgtId().equalsIgnoreCase("")) {
					setProdRecAgentId9(gstrxAgtModelList.get(i).getL1AgtId());
					setProdRecAgentProfile9(gstrxAgtModelList.get(i).getL1AgtPro());
					setCommFirstYear9(gstrxAgtModelList.get(i).getCommPct1st());
					setCommSplitRen9(gstrxAgtModelList.get(i).getCommPctRnl());
					setProdFirstYear9(gstrxAgtModelList.get(i).getProdPct1st());
					setProdSplitRen9(gstrxAgtModelList.get(i).getProdPctRnl());
					continue;
				} else if (i == 8 && gstrxAgtModelList.get(i).getL1AgtId().equalsIgnoreCase("")) {
					setCommFirstYear9(0.0);
					setCommSplitRen9(0.0);
					setProdFirstYear9(0.0);
					setProdSplitRen9(0.0);
				}
				if (i == 9 && !gstrxAgtModelList.get(i).getL1AgtId().equalsIgnoreCase("")) {
					setProdRecAgentId10(gstrxAgtModelList.get(i).getL1AgtId());
					setProdRecAgentProfile10(gstrxAgtModelList.get(i).getL1AgtPro());
					setCommFirstYear10(gstrxAgtModelList.get(i).getCommPct1st());
					setCommSplitRen10(gstrxAgtModelList.get(i).getCommPctRnl());
					setProdFirstYear10(gstrxAgtModelList.get(i).getProdPct1st());
					setProdSplitRen10(gstrxAgtModelList.get(i).getProdPctRnl());
					continue;
				} else if (i == 9 && gstrxAgtModelList.get(i).getL1AgtId().equalsIgnoreCase("")) {
					setCommFirstYear10(0.0);
					setCommSplitRen10(0.0);
					setProdFirstYear10(0.0);
					setProdSplitRen10(0.0);
				}
			}

			if (gstrxAgtModelList.size() == 0) {
				setProdRecCommSplit1st_Total(0.00);
				setProdRecCommSplitRen_Total(0.00);
				setProdRecProdSplit1st_Total(0.00);
				setProdRecProdSplitRen_Total(0.00);
			} else if (gstrxAgtModelList.size() == 1) {
				setProdRecCommSplit1st_Total(getCommFirstYear1());
				setProdRecCommSplitRen_Total(getCommSplitRen1());
				setProdRecProdSplit1st_Total(getProdFirstYear1());
				setProdRecProdSplitRen_Total(getProdSplitRen1());
			} else if (gstrxAgtModelList.size() == 2) {
				setProdRecCommSplit1st_Total(getCommFirstYear1() + getCommFirstYear2());
				setProdRecCommSplitRen_Total(getCommSplitRen1() + getCommSplitRen2());
				setProdRecProdSplit1st_Total(getProdFirstYear1() + getProdFirstYear1());
				setProdRecProdSplitRen_Total(getProdSplitRen1() + getProdSplitRen1());
			} else if (gstrxAgtModelList.size() == 3) {
				setProdRecCommSplit1st_Total(getCommFirstYear1() + getCommFirstYear2() + getCommFirstYear3());
				setProdRecCommSplitRen_Total(getCommSplitRen1() + getCommSplitRen2() + getCommSplitRen3());
				setProdRecProdSplit1st_Total(getProdFirstYear1() + getProdFirstYear2() + getProdFirstYear3());
				setProdRecProdSplitRen_Total(getProdSplitRen1() + getProdSplitRen2() + getProdSplitRen3());
			} else if (gstrxAgtModelList.size() == 4) {
				setProdRecCommSplit1st_Total(
						getCommFirstYear1() + getCommFirstYear2() + getCommFirstYear3() + getCommFirstYear4());
				setProdRecCommSplitRen_Total(
						getCommSplitRen1() + getCommSplitRen2() + getCommSplitRen3() + getCommSplitRen4());
				setProdRecProdSplit1st_Total(
						getProdFirstYear1() + getProdFirstYear2() + getProdFirstYear3() + getProdFirstYear4());
				setProdRecProdSplitRen_Total(
						getProdSplitRen1() + getProdSplitRen2() + getProdSplitRen3() + getProdSplitRen4());
			} else if (gstrxAgtModelList.size() == 5) {
				setProdRecCommSplit1st_Total(getCommFirstYear1() + getCommFirstYear2() + getCommFirstYear3()
						+ getCommFirstYear4() + getCommFirstYear5());
				setProdRecCommSplitRen_Total(getCommSplitRen1() + getCommSplitRen2() + getCommSplitRen3()
						+ getCommSplitRen4() + getCommSplitRen5());
				setProdRecProdSplit1st_Total(getProdFirstYear1() + getProdFirstYear2() + getProdFirstYear3()
						+ getProdFirstYear4() + getProdFirstYear5());
				setProdRecProdSplitRen_Total(getProdSplitRen1() + getProdSplitRen2() + getProdSplitRen3()
						+ getProdSplitRen4() + getProdSplitRen5());
			} else if (gstrxAgtModelList.size() == 6) {
				setProdRecCommSplit1st_Total(getCommFirstYear1() + getCommFirstYear2() + getCommFirstYear3()
						+ getCommFirstYear4() + getCommFirstYear5() + getCommFirstYear6());
				setProdRecCommSplitRen_Total(getCommSplitRen1() + getCommSplitRen2() + getCommSplitRen3()
						+ getCommSplitRen4() + getCommSplitRen5() + getCommSplitRen6());
				setProdRecProdSplit1st_Total(getProdFirstYear1() + getProdFirstYear2() + getProdFirstYear3()
						+ getProdFirstYear4() + getProdFirstYear5() + getProdFirstYear6());
				setProdRecProdSplitRen_Total(getProdSplitRen1() + getProdSplitRen2() + getProdSplitRen3()
						+ getProdSplitRen4() + getProdSplitRen5() + getProdSplitRen6());
			} else if (gstrxAgtModelList.size() == 7) {
				setProdRecCommSplit1st_Total(getCommFirstYear1() + getCommFirstYear2() + getCommFirstYear3()
						+ getCommFirstYear4() + getCommFirstYear5() + getCommFirstYear6() + getCommFirstYear7());
				setProdRecCommSplitRen_Total(getCommSplitRen1() + getCommSplitRen2() + getCommSplitRen3()
						+ getCommSplitRen4() + getCommSplitRen5() + getCommSplitRen6() + getCommSplitRen7());
				setProdRecProdSplit1st_Total(getProdFirstYear1() + getProdFirstYear2() + getProdFirstYear3()
						+ getProdFirstYear4() + getProdFirstYear5() + getProdFirstYear6() + getProdFirstYear7());
				setProdRecProdSplitRen_Total(getProdSplitRen1() + getProdSplitRen2() + getProdSplitRen3()
						+ getProdSplitRen4() + getProdSplitRen5() + getProdSplitRen6() + getProdFirstYear7());
			} else if (gstrxAgtModelList.size() == 8) {
				setProdRecCommSplit1st_Total(getCommFirstYear1() + getCommFirstYear2() + getCommFirstYear3()
						+ getCommFirstYear4() + getCommFirstYear5() + getCommFirstYear6() + getCommFirstYear7()
						+ getCommFirstYear8());
				setProdRecCommSplitRen_Total(
						getCommSplitRen1() + getCommSplitRen2() + getCommSplitRen3() + getCommSplitRen4()
								+ getCommSplitRen5() + getCommSplitRen6() + getCommSplitRen7() + getCommSplitRen8());
				setProdRecProdSplit1st_Total(getProdFirstYear1() + getProdFirstYear2() + getProdFirstYear3()
						+ getProdFirstYear4() + getProdFirstYear5() + getProdFirstYear6() + getProdFirstYear7()
						+ getProdFirstYear8());
				setProdRecProdSplitRen_Total(
						getProdSplitRen1() + getProdSplitRen2() + getProdSplitRen3() + getProdSplitRen4()
								+ getProdSplitRen5() + getProdSplitRen6() + getProdFirstYear7() + getProdFirstYear8());
			} else if (gstrxAgtModelList.size() == 9) {
				setProdRecCommSplit1st_Total(getCommFirstYear1() + getCommFirstYear2() + getCommFirstYear3()
						+ getCommFirstYear4() + getCommFirstYear5() + getCommFirstYear6() + getCommFirstYear7()
						+ getCommFirstYear8() + getCommFirstYear9());
				setProdRecCommSplitRen_Total(getCommSplitRen1() + getCommSplitRen2() + getCommSplitRen3()
						+ getCommSplitRen4() + getCommSplitRen5() + getCommSplitRen6() + getCommSplitRen7()
						+ getCommSplitRen8() + getCommSplitRen9());
				setProdRecProdSplit1st_Total(getProdFirstYear1() + getProdFirstYear2() + getProdFirstYear3()
						+ getProdFirstYear4() + getProdFirstYear5() + getProdFirstYear6() + getProdFirstYear7()
						+ getProdFirstYear8() + getProdFirstYear9());
				setProdRecProdSplitRen_Total(getProdSplitRen1() + getProdSplitRen2() + getProdSplitRen3()
						+ getProdSplitRen4() + getProdSplitRen5() + getProdSplitRen6() + getProdFirstYear7()
						+ getProdFirstYear8() + getProdFirstYear9());
			} else if (gstrxAgtModelList.size() == 10) {
				setProdRecCommSplit1st_Total(getCommFirstYear1() + getCommFirstYear2() + getCommFirstYear3()
						+ getCommFirstYear4() + getCommFirstYear5() + getCommFirstYear6() + getCommFirstYear7()
						+ getCommFirstYear8() + getCommFirstYear9() + getCommFirstYear10());
				setProdRecCommSplitRen_Total(getCommSplitRen1() + getCommSplitRen2() + getCommSplitRen3()
						+ getCommSplitRen4() + getCommSplitRen5() + getCommSplitRen6() + getCommSplitRen7()
						+ getCommSplitRen8() + getCommSplitRen9() + getCommSplitRen10());
				setProdRecProdSplit1st_Total(getProdFirstYear1() + getProdFirstYear2() + getProdFirstYear3()
						+ getProdFirstYear4() + getProdFirstYear5() + getProdFirstYear6() + getProdFirstYear7()
						+ getProdFirstYear8() + getProdFirstYear9() + getProdFirstYear10());
				setProdRecProdSplitRen_Total(getProdSplitRen1() + getProdSplitRen2() + getProdSplitRen3()
						+ getProdSplitRen4() + getProdSplitRen5() + getProdSplitRen6() + getProdFirstYear7()
						+ getProdFirstYear8() + getProdFirstYear9() + getProdFirstYear10());
			}

		}
	}
	
	private void resetCoverageData() {
		setCyclNo(null);
		setCompanyCode("");
		setPolicyNumber("");
		setCoveragePlan("");
		setTrxAmt(null);
		setCoverageFace(null);
		setModelPremium(null);
		setEffectiveDate(null);
		setProcessDate(null);
		setOrigProcessDate(null);
		setIssueDate(null);
		setAppSignedDate(null);
		setHomeOffcRecDate(null);
		setCoverageQualifier("");
		setIssueAge(null);
		setInsuredLastName("");
		setInsuredDob(null);
		setOriginatorCode("");
		setAdvanceInd(false);
		setConfirmationIdind(false);
		setConfirmationIdName("");
		setSigningAgt("");
		setPlanId("");
		setProducerGroupCode("");
		setTeamId("");
		
		trxCode = SelectHelper.getDefaultValue(getUserContext(), "AACovAddTrx");
		coverageType = SelectHelper.getDefaultValue(getUserContext(), "AACovType");
		issueState = SelectHelper.getDefaultValue(getUserContext(), "StateCode");
		applicationState = SelectHelper.getDefaultValue(getUserContext(), "StateCode");
		residentState = SelectHelper.getDefaultValue(getUserContext(), "StateCode");
		deliveryState = SelectHelper.getDefaultValue(getUserContext(), "StateCode");
		issueCounty = SelectHelper.getDefaultValue(getUserContext(), "IssueCounty");
		productCode1 = SelectHelper.getDefaultValue(getUserContext(), "ProductCode");
		systemSourceCode = SelectHelper.getDefaultValue(getUserContext(), "SystemSourceCode");
		groupProcessesInd = SelectHelper.getDefaultValue(getUserContext(), "GroupProcessIndicator");
		
	}
	
	private void resetAgentData() {
		for (int index = 1; index <= 10; index++) {
			callSetter(this, "prodRecAgentId" + index, null);
			callSetter(this, "prodRecAgentProfile" + index, null);
			callSetter(this, "commFirstYear" + index, null);
			callSetter(this, "commSplitRen" + index, null);
			callSetter(this, "prodFirstYear" + index, null);
			callSetter(this, "prodSplitRen" + index, null);
		}

		prodRecCommSplit1st_Total = null;
		prodRecCommSplitRen_Total = null;
		prodRecProdSplit1st_Total = null;
		prodRecProdSplitRen_Total = null;
	}
	
	private void callSetter(Object obj, String fieldName, Object value) {
		try {
			PropertyDescriptor pd = new PropertyDescriptor(fieldName, obj.getClass());
			pd.getWriteMethod().invoke(obj, value);
		} catch (IntrospectionException | IllegalAccessException | IllegalArgumentException
				| InvocationTargetException e) {
			e.printStackTrace();
		}
	}
	
	/**
	 * Execute Add new record process in the Tables GSTRX and GSTRX_AGT
	 * 
	 * @return boolean to indicate whether Add process is successful or not
	 */
	private boolean processMainAdd() {
		boolean result = false;
		GstrxModel gstrxmodel = (GstrxModel) getBean("gstrxModel");
		buildInputData(gstrxmodel);
		try {
			getCoverageAddService().insertCoverageAddData(getUserContext(), gstrxmodel);
			Long seqNum = getCoverageAddService().getMaxSequenceNumber(getUserContext());
			List<GstrxAgtModel> agentModelList = buildAgentData(seqNum);
			for (GstrxAgtModel model : agentModelList) {
				getCoverageAddService().addCoverageAddAgentData(getUserContext(), model);
			}
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				e.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
			gstrxmodel = null;
		} catch (BusinessException e) {
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
			gstrxmodel = null;
		}
		if (gstrxmodel != null)
			result = true;
		return result;
	}
	/**
	 * Build the input data to be added/updated to the Table GSTRX
	 * 
	 * @param model
	 *            Model corresponding to the Table GSTRX
	 */
	private void buildInputData(GstrxModel selectedObj) {
		
		selectedObj.setSeqNum(selectedObj.getSeqNum());
		selectedObj.setCyclNo(getCyclNo());
		selectedObj.setCompanyCode(getCompanyCode());
		selectedObj.setPolicyNumber(DAOUtils.getJustifiedString(getPolicyNumber(), 15));
		selectedObj.setTrxCode(getTrxCode());
		selectedObj.setCoverageType(getCoverageType());
		selectedObj.setCoveragePlan(getCoveragePlan());
		
		if (getTrxAmt() != null)
			selectedObj.setTrxAmt(getTrxAmt());
		else
			selectedObj.setTrxAmt(0.0);
		
		if (getCoverageFace() != null)
			selectedObj.setCoverageFace(getCoverageFace());
		else
			selectedObj.setCoverageFace(0.0);
		
		if (getModelPremium() != null)
			selectedObj.setModelPremium(getModelPremium());
		else
			selectedObj.setModelPremium(0.0);
		
		selectedObj.setIssueState(getIssueState());
		selectedObj.setApplicationState(getApplicationState());
		selectedObj.setResidentState(getResidentState());
		selectedObj.setDeliveryState(getDeliveryState());
		selectedObj.setIssueCounty(getIssueCounty());
		selectedObj.setEffectiveDate(getEffectiveDate());
		selectedObj.setProcessDate(getProcessDate());
		if(getOrigProcessDate()== null) {
			try {
				selectedObj.setOrigProcessDate(DateHelper.parseDate9s("00010101", "yyyyMMdd"));
			} catch (ParseException e) {
				e.printStackTrace();
			}
		}else
			selectedObj.setOrigProcessDate(getOrigProcessDate());
		selectedObj.setIssueDate(getIssueDate());
		selectedObj.setAppSignedDate(getAppSignedDate());
		selectedObj.setHomeOffcRecDate(getHomeOffcRecDate());
		selectedObj.setProductCode1(getProductCode1());
		selectedObj.setCoverageQualifier(getCoverageQualifier());
		selectedObj.setIssueAge(getIssueAge().intValue());
		selectedObj.setInsuredLastName(getInsuredLastName());
		selectedObj.setInsuredDob(getInsuredDob());
		
		if (getOriginatorCode() != null && !getOriginatorCode().equalsIgnoreCase(""))
			selectedObj.setOriginatorCode(getOriginatorCode());
		else
			selectedObj.setOriginatorCode(" ");
		
		selectedObj.setSystemSourceCode(getSystemSourceCode());
		
		if (getAdvanceInd())
			selectedObj.setAdvanceInd("Y");
		else
			selectedObj.setAdvanceInd("N");
		
		if (getGroupProcessesInd() != null)
			selectedObj.setGroupProcessesInd(getGroupProcessesInd());
		else
			selectedObj.setGroupProcessesInd("");
		
		if (getConfirmationIdind())
			selectedObj.setConfirmationIdind("Y");
		else
			selectedObj.setConfirmationIdind("N");
		
		if (getConfirmationIdName() != null && !getConfirmationIdName().equalsIgnoreCase(""))
			selectedObj.setConfirmationIdName(getConfirmationIdName());
		else
			selectedObj.setConfirmationIdName(" ");
		
		if (getSigningAgt() != null && !getSigningAgt().equalsIgnoreCase(""))
			selectedObj.setSigningAgt(getSigningAgt());
		else
			selectedObj.setSigningAgt(" ");
		
		if (getPlanId() != null && !getPlanId().equalsIgnoreCase(""))
			selectedObj.setPlanId(getPlanId());
		else
			selectedObj.setPlanId(" ");
		
		selectedObj.setProducerGroupCode(getProducerGroupCode());
		
		if (getTeamId() != null)
			selectedObj.setTeamId(DAOUtils.getJustifiedString(getTeamId(), 10));
		else
			selectedObj.setTeamId(DAOUtils.getJustifiedString("", 10));
		
		selectedObj.setAdminSeqNo(0.0);
		selectedObj.setTotalAdvances(0.0);
		selectedObj.setTotalRecoupments(0.0);
		selectedObj.setNonStandardPrem(0.0);
		selectedObj.setSpecialClassPrem(0.0);
		selectedObj.setRateFactPrem(0.0);
		selectedObj.setFlatExtraPremium(0.0);
		selectedObj.setPolicyStatus(" ");	}
	
	/**
	 * Build the input data to be added/updated to the Table EATRX_AGT
	 * 
	 * @param model
	 *            Model corresponding to the Table EATRX_AGT
	 */
	private List<GstrxAgtModel> buildAgentData(Long seqNum) {
		List<GstrxAgtModel> agentModelList = new ArrayList<GstrxAgtModel>();
		for (int index = 1; index <= 10; index++) {
			String agentId = (String) callGetter(this, "prodRecAgentId" + index);
			if (agentId != null && agentId.trim().length() != 0) {
				GstrxAgtModel model = (GstrxAgtModel) getBean("gstrxAgtModel");
				String agentProfile = (String) callGetter(this, "prodRecAgentProfile" + index);
				Double commSplit1st = (Double) callGetter(this, "commFirstYear" + index);
				Double commSplitRen = (Double) callGetter(this, "commSplitRen" + index);
				Double prodSplit1st = (Double) callGetter(this, "prodFirstYear" + index);
				Double prodSplitRen = (Double) callGetter(this, "prodSplitRen" + index);

				model.setSeqNum((long) seqNum.intValue());
				model.setL1AgtId(DAOUtils.getJustifiedString(agentId, 10));
				model.setL1AgtPro(agentProfile == null ? "" : agentProfile);
				model.setCommPct1st(commSplit1st == null ? 0.0 : commSplit1st);
				model.setCommPctRnl(commSplitRen == null ? 0.0 : commSplitRen);
				model.setProdPct1st(prodSplit1st == null ? 0.0 : prodSplit1st);
				model.setProdPctRnl(prodSplitRen == null ? 0.0 : prodSplitRen);
				agentModelList.add(model);
			}
		}

		return agentModelList;
	}
	
	private Object callGetter(Object obj, String fieldName) {
		try {
			PropertyDescriptor pd = new PropertyDescriptor(fieldName, obj.getClass());
			return pd.getReadMethod().invoke(obj);
		} catch (IntrospectionException | IllegalAccessException | IllegalArgumentException
				| InvocationTargetException e) {
			e.printStackTrace();
		}
		return null;
	}
	
	private void postSuccessFulTransaction() {
		AaSessionData session = (AaSessionData) getSessionData();
		session.reset();
		if (operation.equalsIgnoreCase(OPERATION_ADD) || operation.equalsIgnoreCase(OPERATION_CLONE))
			session.setSeqNum(getCoverageAddService().getMaxSequenceNumber(getUserContext()));
		else if (operation.equalsIgnoreCase(OPERATION_UPDATE))
			session.setSeqNum(getGstrxModelSelectedObject().getSeqNum().longValue());
		
		setFieldChangeInd(false);
		FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
		FacesUtils.resetManagedBean("CoverageAddBackingBean");
	}
	
	/**
	 * Execute Update existing record process in the Tables EATRX and EATRX_AGT
	 * 
	 * @return boolean to indicate whether Update process is successful or not
	 * @throws BusinessException 
	 */
	private boolean processUpdate() throws BusinessException {
		GstrxModel selectedObj = getGstrxModelSelectedObject();
		buildInputData(selectedObj);
		try {
			getCoverageAddService().updateCoverageAddData(getUserContext(), selectedObj);
			List<GstrxAgtModel> agentModelList = buildAgentData(selectedObj.getSeqNum().longValue());
			
			GstrxAgtModel agentModel = (GstrxAgtModel) getBean("gstrxAgtModel");
			agentModel.setSeqNum(selectedObj.getSeqNum());
			getCoverageAddService().deleteCoverageAddAgentData(getUserContext(), selectedObj.getSeqNum().longValue());

			/** Add current agent data */
			for (GstrxAgtModel model : agentModelList) {
				getCoverageAddService().addCoverageAddAgentData(getUserContext(), model);
			}

		} catch (DataAccessException de) {
			if(de.getCause() instanceof SQLException){
				String sqlState = ((SQLException) de.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState)); 
				System.out.println(sqlState);
			} else {
				de.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + de.getMessage());
			} 
		}
		gstrxAgtModelList.clear();
		return true;
	}
	
	public void initiateCloneProcess() {
		setOperation(OPERATION_CLONE);
	}
	
	private boolean processClone(){
		boolean result = false;
		GstrxModel gstrxModelObj = (GstrxModel) getBean("gstrxModel");
		buildInputData(gstrxModelObj);
		try {
			getCoverageAddService().insertCoverageAddData(getUserContext(), gstrxModelObj);
			Long newseqNumGenerated = getCoverageAddService().getMaxSequenceNumber(getUserContext());
			List<GstrxAgtModel> agentModelList = buildAgentData(newseqNumGenerated);
			for (GstrxAgtModel model : agentModelList) {
				getCoverageAddService().addCoverageAddAgentData(getUserContext(), model);
			}

			result = true;
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				e.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
		}catch (BusinessException e) {
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
		}
		return result;
	}
	/**
	 * Respond to a click on the <em>Delete</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processDelete() {
		GstrxModel selectedObj = getGstrxModelSelectedObject();
		try {
			getCoverageAddService().deleteCoverageAddAgentData(getUserContext(), selectedObj.getSeqNum());
			getCoverageAddService().deleteCoverageAddData(getUserContext(), selectedObj.getSeqNum());
			setOperation("");
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
			FacesUtils.resetManagedBean("CoverageAddBackingBean");
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				e.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
		}
		return "COVADD";
	}
	
	/**
	 * Respond to a click on the <em>Cancel</em> button. Reset the page to its
	 * initial state
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processCancel() {
		FacesUtils.resetManagedBean("CoverageAddBackingBean");
		return "COVADD";
	}
	
	/**
	 * Gets the Policy Add business service.
	 * 
	 * @return The service.
	 */
	public CoverageAddService getCoverageAddService() {
		return (CoverageAddService) getService("coverageAddService");
	}
}
