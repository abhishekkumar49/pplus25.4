
package com.csc.fsg.life.webapp.pplus.organization;

import java.beans.IntrospectionException;
import java.beans.PropertyDescriptor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AcrModel;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.TeamsAcrModel;
import com.csc.fsg.life.pplus.arch.bo.TeamsModel;
import com.csc.fsg.life.pplus.arch.service.TeamsService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications: ENH0789 */

public class TeamIDCustomBackingBean extends TeamIDBackingBean {
	/**
	 * Gets the PendingEventsService business service.
	 * 
	 * @return The service.
	 */
	private FacesErrorUtil errorUtil = null;
	private String producerAgentId;
	List<TeamsAcrModel> teamsAcrList = new ArrayList<TeamsAcrModel>();
	List<TeamsAcrModel> oldTeamsAcrList = new ArrayList<TeamsAcrModel>();
	private final static String COMPANY_CODE = "CCODE";
	private final static String TEAMID = "TID";
	private boolean searchButtonPressed = false;
	
	/**
	 * Constructor.
	 */
	public TeamIDCustomBackingBean() {
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.organization.TeamIDCustom");
	}
	
	public TeamsService getTeamsService() {
		return (TeamsService) getService("teamsService");
	}

	public void init() throws BusinessException {
		super.init();
		PPlusUserContext context = (PPlusUserContext) getUserContext();
		TeamsModel teamsModel = (TeamsModel) getBean("teamsModel");
		teamsModel.setCompanyCode(context.getCompanyCode());

		if (operation == null){
			setOperation("INQUIRY");
		}
		if(operation=="INQUIRY"){
			if (FacesUtils.getRequestAttribute(COMPANY_CODE) != null && FacesUtils.getRequestAttribute(TEAMID) != null) {
				TeamsModel tmModel=(TeamsModel)getBean("teamsModel");
				tmModel.setCompanyCode(FacesUtils.getRequestAttribute(COMPANY_CODE).toString());
				tmModel.setTeamID(DAOUtils.getJustifiedString(FacesUtils.getRequestAttribute(TEAMID).toString(), 10));
				fetchTeams(tmModel);
			}
		
		}
		if (getPage() != null)
			setPage(getPage());
		else
			setPage("TeamID");
	}

	public void fetchTeams(TeamsModel requestModel) {
		try {
			teamsModel = getTeamsService().getTeamsData(getUserContext(), requestModel);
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
	}

	public String searchBtnClick() {
		PPlusUserContext context = (PPlusUserContext) getUserContext();
		TeamsModel model = (TeamsModel) getBean("teamsModel");
		searchButtonPressed = true;
		if ((teamIdSearchInput != null && teamIdSearchInput.trim().length() > 0)
				&& (searchingTeamName != null && searchingTeamName.trim().length() > 0)) {
			FacesUtils.addInfoMessage(errorUtil.getMessage("both_search_key_entered"));
			teamsModel.removeAll(teamsModel);
		} else {
			if (teamIdSearchInput != null && teamIdSearchInput != "") {
				if (teamIdSearchInput.trim().isEmpty())
					model.setTeamID(null);
				else
					model.setTeamID(DAOUtils.getJustifiedString(teamIdSearchInput.trim().toUpperCase(), 10));
			}
			if (searchingTeamName != null && searchingTeamName != "") {
				if (searchingTeamName.trim().isEmpty())
					model.setTeamName(null);
				else
					model.setTeamName(searchingTeamName.trim());
			}
			model.setCompanyCode(context.getCompanyCode());
			setOperation("SEARCH");
			fetchTeams(model);
		}
		setPage("TeamID");
		resetSearchFields();
		return "TEAM_ID";
	}

	private void resetSearchFields() {
		if (!searchButtonPressed) {
			setTeamIdSearchInput("");
			setSearchingTeamName("");
		} else {
			searchButtonPressed = false;
		}
		setTeamDetailID("");
		setTeamName("");
		setEffectiveDate(null);
		setEndDate(null);
		setTeamsModelSelectedRows(null);
	}

	public String updateProducerListBtnClick() throws ParseException {
		PPlusUserContext context = (PPlusUserContext) getUserContext();
		TeamsModel teamsModel = (TeamsModel) getBean("teamsModel");
		teamsModel.setTeamID(DAOUtils.getJustifiedString(getTeamDetailID().toUpperCase(), 10));
		teamsModel.setCompanyCode(context.getCompanyCode());
		teamsModel.setTeamName(getTeamName());
		if (getEffectiveDate() == null)
			teamsModel.setEndDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
		else
			teamsModel.setEffectiveDate(getEffectiveDate());
		if (getEndDate() == null)
			teamsModel.setEndDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
		else
			teamsModel.setEndDate(getEndDate());
		if (!validate(teamsModel)) {
			setPage("TeamProducerGroupPage");
			setPreviousPage("TeamID");
			setTeamProducerId(getTeamDetailID().toUpperCase());
			setTeamProducerName(getTeamName().toUpperCase());
			setTeamEffectiveDate(getEffectiveDate());
			setLastChgOperator(getUserContext().getUserId().toUpperCase());
			setLastChangeDte(new Date(System.currentTimeMillis()));
			if (getOperation().equalsIgnoreCase("TEAM_UPDATE")
					|| getOperation().equalsIgnoreCase("TEAM_UPDATE_ON_CLICK")) {
				if (getTeamsModelSelectedObject() != null) {
					try {
						populateTeamsAcrData(getTeamsModelSelectedObject());
						return "TEAM_PRODUCER_GROUP";
					} catch (Exception e) {
						e.printStackTrace();
						String message = "Error ocurred while processing: " + e.getMessage();
						FacesUtils.addInfoMessage(message);
					}
				}
			}

			return "TEAM_PRODUCER_GROUP";
		}
		return "TEAM_ID";
	}

	public void addRecordBtnClick() {
		resetSearchFields();
		setPage("TeamID");
		setOperation("TEAM_ADD");
	}

	public void updateRecordBtnClick() {
		setPage("TeamID");
		setOperation("TEAM_UPDATE_ON_CLICK");
	}

	public String processIndexPageSubmit() throws BusinessException, ParseException {
		boolean status = false;
		boolean result = false;
		PPlusUserContext context = (PPlusUserContext) getUserContext();
		TeamsModel teamsModel = (TeamsModel) getBean("teamsModel");
		teamsModel.setTeamID(DAOUtils.getJustifiedString(getTeamDetailID().toUpperCase(), 10));
		teamsModel.setCompanyCode(context.getCompanyCode());
		teamsModel.setTeamName(getTeamName());
		teamsModel.setEffectiveDate(getEffectiveDate());
		if (getEndDate() == null)
			teamsModel.setEndDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
		else
			teamsModel.setEndDate(getEndDate());
		
		if (!validate(teamsModel)) {
			if (operation.equalsIgnoreCase("TEAM_ADD") && getPreviousPage().equalsIgnoreCase("TeamID")) {
				if (validateHierarchy()) {
					// method to add
					status = processAdd(teamsModel);
					result = processTeamHiearchyAdd();
					if (status && result) {
						FacesUtils.addInfoMessage(errorUtil.getMessage("transaction_successful"));
						FacesUtils.resetManagedBean("TeamIDBackingBean");
					} else if (!status) {
						return "TEAM_ID";
					} else if (!result) {
						return "TEAM_PRODUCER_GROUP";
					}
				} else {
					return "TEAM_PRODUCER_GROUP";

				}
			} else if (operation.equalsIgnoreCase("TEAM_ADD")) {
				status = processAdd(teamsModel);
				if (status) {
					FacesUtils.addInfoMessage(errorUtil.getMessage("transaction_successful"));
					FacesUtils.resetManagedBean("TeamIDBackingBean");
				}
			}
			if (operation.equalsIgnoreCase("TEAM_UPDATE") && getPreviousPage().equalsIgnoreCase("TeamID")) {
				if (validateHierarchy()) {
					// method to update
					status = processTeamHiearchyUpdate();
					if (status) {
						FacesUtils.addInfoMessage(errorUtil.getMessage("transaction_successful"));
						FacesUtils.resetManagedBean("TeamIDBackingBean");
					} else if (!status) {
						return "TEAM_ID";
					} else if (!result) {
						return "TEAM_PRODUCER_GROUP";
					}
				} else {
					return "TEAM_PRODUCER_GROUP";

				}

			} else if (operation.equalsIgnoreCase("TEAM_UPDATE_ON_CLICK")
					&& getPreviousPage().equalsIgnoreCase("TeamID")) {

				status = processUpdate(teamsModel);
				if (status == true) {
					if (validateHierarchy()) {
						// method to update
						status = processTeamHiearchyUpdate();
						if (status) {
							FacesUtils.addInfoMessage(errorUtil.getMessage("transaction_successful"));
							FacesUtils.resetManagedBean("TeamIDBackingBean");
						} else if (!status) {
							return "TEAM_ID";
						} else if (!result) {
							return "TEAM_PRODUCER_GROUP";
						}
					} else {
						return "TEAM_PRODUCER_GROUP";

					}

				}
			} else if (operation.equalsIgnoreCase("TEAM_UPDATE_ON_CLICK")) {
				// method to update
				status = processUpdate(teamsModel);
				if (status) {
					FacesUtils.addInfoMessage(errorUtil.getMessage("transaction_successful"));
					FacesUtils.resetManagedBean("TeamIDBackingBean");
				}
			}
		}
		FacesUtils.setRequestAttribute(COMPANY_CODE, teamsModel.getCompanyCode().trim());
		FacesUtils.setRequestAttribute(TEAMID, teamsModel.getTeamID().trim());
		return "TEAM_ID";
	}
	
	private boolean processAdd(TeamsModel teamsModel) {
		boolean result = false;
		try {
			getTeamsService().insertTEAMS(teamsModel, getUserContext());
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				e.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
			teamsModel = null;
		} catch (BusinessException e) {
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
		}
		if (teamsModel != null)
			result = true;
		return result;

	}

	private boolean processUpdate(TeamsModel teamsModel) {
		boolean result = false;
		List<TeamsModel> localTeamList = null;
		try {
			TeamsModel model = (TeamsModel) getBean("teamsModel");
			model.setTeamID(DAOUtils.getJustifiedString(teamsModel.getTeamID().trim().toUpperCase(), 10));
			model.setCompanyCode(teamsModel.getCompanyCode());
			localTeamList = fetchTeamsBasedOnKey(model);
			if (localTeamList != null && localTeamList.size() > 0) {
				if (isDataChanged(teamsModel, localTeamList.get(0)))
					getTeamsService().updateTEAMS(teamsModel, getUserContext());
				else {
					FacesUtils.addErrorMessage(errorUtil.getMessage("no_data_change"));
					return false;
				}
			}

		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				e.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
			teamsModel = null;
		} catch (BusinessException e) {
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
		}
		if (teamsModel != null)
			result = true;
		return result;

	}

	private boolean isDataChanged(TeamsModel newTeamModel, TeamsModel teamsModelFromDb) {
		boolean status = false;
		if (!newTeamModel.getTeamName().equalsIgnoreCase(teamsModelFromDb.getTeamName())) {
			status = true;
			return status;
		}
		if (!newTeamModel.getEffectiveDate().equals(teamsModelFromDb.getEffectiveDate())) {
			status = true;
			return status;
		}
		if (!newTeamModel.getEndDate().equals(teamsModelFromDb.getEndDate())) {
			status = true;
			return status;
		}

		return status;
	}

	private boolean validate(TeamsModel teamsModel) {
		boolean errorStatus = false;
		if (teamsModel.getEffectiveDate().after(teamsModel.getEndDate())) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("effective_date_before"));
			errorStatus = true;
		}
		if (operation.equalsIgnoreCase("TEAM_ADD")) {
			if (teamIdExist(teamsModel)) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("record_exist"));
				errorStatus = true;
			}
		}
		if (isTeamTermDatePriorToTeamAcrsEffectiveDate(teamsModel)) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("team_endDate_prior_to_TeamAcr_effDate"));
			errorStatus = true;
		}
		
		return errorStatus;
	} 

	private boolean teamIdExist(TeamsModel teamsModel) {
		List<TeamsModel> teamsList = null;
		TeamsModel teamsLocalModel = (TeamsModel) getBean("teamsModel");
		teamsLocalModel.setCompanyCode(teamsModel.getCompanyCode());
		teamsLocalModel.setTeamID(teamsModel.getTeamID());
		teamsList = fetchTeamsBasedOnKey(teamsLocalModel);
		if (teamsList != null)
			return true;
		else
			return false;
	}

	public String processIndexPageCancel() {
		FacesUtils.resetManagedBean("TeamIDBackingBean");
		return "TEAM_ID";
	}

	private List<TeamsModel> fetchTeamsBasedOnKey(TeamsModel requestModel) {
		List<TeamsModel> teamsList = null;
		try {
			teamsList = getTeamsService().getTeamsData(getUserContext(), requestModel);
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
		if (teamsList.size() > 0)
			return teamsList;
		else
			return null;
	}

	public String processIndexPageDelete() {
        try {
            TeamsModel model = getTeamsModelSelectedObject();
            TeamsAcrModel teamAcrModel = (TeamsAcrModel) getBean("teamsAcrModel");
            if (getPage().equalsIgnoreCase("TeamID")) {
				teamAcrModel.setCompanyCode(getUserContext().getCompanyCode());
				teamAcrModel.setTeamID(DAOUtils.getJustifiedString(model.getTeamID().trim().toUpperCase(), 10));
				List<TeamsAcrModel> teamAcrLst = getTeamsService().selectListFromTeams_Acr(teamAcrModel,
						getUserContext());
				if (teamAcrLst.size() == 0 || teamAcrLst == null) {
					model.setTeamID(DAOUtils.getJustifiedString(model.getTeamID().trim().toUpperCase(), 10));
					getTeamsService().deleteTEAMS(model, getUserContext());
					setOperation("");
					FacesUtils.addInfoMessage(errorUtil.getMessage("transaction_successful"));
					FacesUtils.resetManagedBean("TeamIDBackingBean");
				} else {
					FacesUtils.addErrorMessage(errorUtil.getMessage("acr_record_exist"));
				}
			} else if (getPage().equalsIgnoreCase("TeamProducerGroupPage")) {
                teamAcrModel.setTeamID(DAOUtils.getJustifiedString(model.getTeamID().trim().toUpperCase(), 10));
                teamAcrModel.setCompanyCode(getUserContext().getCompanyCode());
                getTeamsService().deleteTeamsAcrData(getUserContext(), teamAcrModel);
                setOperation("");
                FacesUtils.addInfoMessage(errorUtil.getMessage("transaction_successful"));
                FacesUtils.resetManagedBean("TeamIDBackingBean");
            }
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
        return "TEAM_ID";
    }
	
	public void teamsModelSelectedRowChanged(ValueChangeEvent event) throws ServiceManagerException, BusinessException, ClassNotFoundException, NoSuchMethodException, SecurityException {

		if (event.getNewValue() != null && !event.getNewValue().toString().equals("")) {
			UIComponent component = event.getComponent();
			if (component instanceof UIInput) {
				UIInput input = (UIInput) component;
				input.updateModel(FacesContext.getCurrentInstance());
			}

			if (getTeamsModelSelectedObject() != null) {
				populateDetailFields(getTeamsModelSelectedObject());
				setOperation("TEAM_UPDATE");

			}
			FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
					.handleNavigation(FacesContext.getCurrentInstance(), null, "TEAM_ID");
			FacesContext.getCurrentInstance().renderResponse();
		}
	}

	private void populateDetailFields(TeamsModel teamsModelSelectedObject) {
		setTeamDetailID(teamsModelSelectedObject.getTeamID());
		setTeamName(teamsModelSelectedObject.getTeamName());
		setEffectiveDate(teamsModelSelectedObject.getEffectiveDate());
		setEndDate(teamsModelSelectedObject.getEndDate());
	}
	
	public void populateTeamsAcrData(TeamsModel record) {

		TeamsAcrModel teamAcrModel = (TeamsAcrModel) getBean("teamsAcrModel");
		teamAcrModel.setTeamID(DAOUtils.getJustifiedString(teamProducerId.toUpperCase(), 10));
		teamAcrModel.setCompanyCode(getUserContext().getCompanyCode());
		Class delegateClass;
		try {
			delegateClass = Class.forName("com.csc.fsg.life.webapp.pplus.organization.TeamIDCustomBackingBean");
			int count = 0;
			if (teamsAcrList != null)
				teamsAcrList.clear();

			try {
				teamsAcrList = getTeamsService().selectListFromTeamsAcrByHighestEffDate(teamAcrModel, getUserContext());
				oldTeamsAcrList.addAll(teamsAcrList);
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
			count = teamsAcrList.size();
			
				for (int i = 0; i < count; i++) {
					String setAgentId = "setProdRecAgentId" + (i + 1);
					String setAgentProfile = "setProdRecAgentProfile" + (i + 1);
					String setAgentName = "setProdRecAgentName" + (i + 1);
					String setCommSplit1st = "setCommFirstYear" + (i + 1);
					String setCommSplitRen = "setCommSplitRen" + (i + 1);
					String setProdSplit1st = "setProdFirstYear" + (i + 1);
					String setProdSplitRen = "setProdSplitRen" + (i + 1);

					Method method1 = delegateClass.getMethod(setAgentId, new Class[] { String.class });
					Method method2 = delegateClass.getMethod(setAgentProfile, new Class[] { String.class });
					Method method3 = delegateClass.getMethod(setAgentName, new Class[] { String.class });
					Method method4 = delegateClass.getMethod(setCommSplit1st, new Class[] { Double.class });
					Method method5 = delegateClass.getMethod(setCommSplitRen, new Class[] { Double.class });
					Method method6 = delegateClass.getMethod(setProdSplit1st, new Class[] { Double.class });
					Method method7 = delegateClass.getMethod(setProdSplitRen, new Class[] { Double.class });

					method1.invoke(this, (String) teamsAcrList.get(i).getAgentId());
					method2.invoke(this, (String) teamsAcrList.get(i).getAgentProfile());
					method3.invoke(this, fetchAgentName(teamsAcrList.get(i).getAgentId()));
					method4.invoke(this, teamsAcrList.get(i).getCommPctSplit1st()/100);
					method5.invoke(this, teamsAcrList.get(i).getCommPctSplitRnl()/100);
					method6.invoke(this, teamsAcrList.get(i).getProdPctSplit1st()/100);
					method7.invoke(this, teamsAcrList.get(i).getProdPctSplitRnl()/100);
					setTeamEffectiveDate(teamsAcrList.get(i).getEffectiveDte());
					setLastChgOperator(teamsAcrList.get(i).getLastChgOperator());
					setLastChangeDte(teamsAcrList.get(i).getLastChangeDte());

				}
				checkProducerIdsForNull();
		} catch (Exception e) {
			e.printStackTrace();
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
		}
	}

	public String processBackToIndex() throws BusinessException {
		setPage("TeamID");
		setPreviousPage("TeamProducerGroupPage");
		resetSearchFields();
		resetMainFromIndex();
		setOperation("INQUIRY");
		return "TEAM_ID";
	}
	
	public void resetMainFromIndex() {
		setTeamProducerId("");
		setTeamProducerName("");
		setTeamEffectiveDate(null);
		for (int index = 1; index <= 10; index++) {
			callSetter(this, "prodRecAgentId" + index, null);
			callSetter(this, "prodRecAgentProfile" + index, null);
			callSetter(this, "prodRecAgentName" + index,null);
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
	
	public void getProducerName(ValueChangeEvent event) throws BusinessObjectException {
		UIComponent component = event.getComponent();
		String oldAgentId1;
		String oldAgentId2;
		String oldAgentId3;
		String oldAgentId4;
		String oldAgentId5;
		String oldAgentId6;
		String oldAgentId7;
		String oldAgentId8;
		String oldAgentId9;
		String oldAgentId10;

		oldAgentId1 = getProdRecAgentId1();
		oldAgentId2 = getProdRecAgentId2();
		oldAgentId3 = getProdRecAgentId3();
		oldAgentId4 = getProdRecAgentId4();
		oldAgentId5 = getProdRecAgentId5();
		oldAgentId6 = getProdRecAgentId6();
		oldAgentId7 = getProdRecAgentId7();
		oldAgentId8 = getProdRecAgentId8();
		oldAgentId9 = getProdRecAgentId9();
		oldAgentId10 = getProdRecAgentId10();

		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		String newAgentId = null;
		String agentName = null;
		producerAgentId = null;
		AprModel request = (AprModel) getBean("aprModel");
		request.setCompanyCode(getUserContext().getCompanyCode());
		if (getProdRecAgentId1() != null || getProdRecAgentId2() != null || getProdRecAgentId3() != null
				|| getProdRecAgentId4() != null || getProdRecAgentId5() != null || getProdRecAgentId6() != null
				|| getProdRecAgentId7() != null || getProdRecAgentId8() != null || getProdRecAgentId9() != null
				|| getProdRecAgentId10() != null) {
			if (getProdRecAgentId1() != null && !getProdRecAgentId1().equalsIgnoreCase("")) {
				newAgentId = getProdRecAgentId1();
				if (getProdRecAgentId1() != null && !getProdRecAgentId1().equalsIgnoreCase("")) {
					if (oldAgentId1 != newAgentId)
						producerAgentId = newAgentId;
				}
			}

			if (getProdRecAgentId2() != null && !getProdRecAgentId2().equalsIgnoreCase("")) {
				newAgentId = getProdRecAgentId2();
				if (newAgentId != null && !newAgentId.equalsIgnoreCase("")) {
					if (oldAgentId2 != newAgentId)
						producerAgentId = newAgentId;
				}
			}

			if (getProdRecAgentId3() != null && !getProdRecAgentId3().equalsIgnoreCase("")) {
				newAgentId = getProdRecAgentId3();
				if (newAgentId != null && !newAgentId.equalsIgnoreCase("")) {
					if (oldAgentId3 != newAgentId)
						producerAgentId = newAgentId;
				}
			}

			if (getProdRecAgentId4() != null && !getProdRecAgentId4().equalsIgnoreCase("")) {
				newAgentId = getProdRecAgentId4();
				if (newAgentId != null && !newAgentId.equalsIgnoreCase("")) {
					if (oldAgentId4 != newAgentId)
						producerAgentId = newAgentId;
				}
			}

			if (getProdRecAgentId5() != null && !getProdRecAgentId5().equalsIgnoreCase("")) {
				newAgentId = getProdRecAgentId5();
				if (newAgentId != null && !newAgentId.equalsIgnoreCase("")) {
					if (oldAgentId5 != newAgentId)
						producerAgentId = newAgentId;
				}
			}

			if (getProdRecAgentId6() != null && !getProdRecAgentId6().equalsIgnoreCase("")) {
				newAgentId = getProdRecAgentId6();
				if (newAgentId != null && !newAgentId.equalsIgnoreCase("")) {
					if (oldAgentId6 != newAgentId)
						producerAgentId = newAgentId;
				}
			}

			if (getProdRecAgentId7() != null && !getProdRecAgentId7().equalsIgnoreCase("")) {
				newAgentId = getProdRecAgentId7();
				if (newAgentId != null && !newAgentId.equalsIgnoreCase("")) {
					if (oldAgentId7 != newAgentId)
						producerAgentId = newAgentId;
				}
			}

			if (getProdRecAgentId8() != null && !getProdRecAgentId8().equalsIgnoreCase("")) {
				newAgentId = getProdRecAgentId8();
				if (newAgentId != null && !newAgentId.equalsIgnoreCase("")) {
					if (oldAgentId8 != newAgentId)
						producerAgentId = newAgentId;
				}
			}

			if (getProdRecAgentId9() != null && !getProdRecAgentId9().equalsIgnoreCase("")) {
				newAgentId = getProdRecAgentId9();
				if (newAgentId != null && !newAgentId.equalsIgnoreCase("")) {
					if (oldAgentId9 != newAgentId)
						producerAgentId = newAgentId;
				}
			}

			if (getProdRecAgentId10() != null && !getProdRecAgentId10().equalsIgnoreCase("")) {
				newAgentId = getProdRecAgentId10();
				if (newAgentId != null && !newAgentId.equalsIgnoreCase("")) {
					if (oldAgentId10 != newAgentId)
						producerAgentId = newAgentId;
				}
			}
		}
	
		AprModel apr = null;
		try {
			request.setAgentId(DAOUtils.getJustifiedString(producerAgentId, 10));
			apr = getTeamsService().inquireProducerNameFromAPR(request, getUserContext());
			if (apr != null) {
				if (apr.getSexCode().equalsIgnoreCase("E"))
					agentName = apr.getCorporateName();
				else
					agentName = apr.getFirstName() + " " + apr.getLastName();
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

		if (getProdRecAgentId1() != null && !getProdRecAgentId1().equalsIgnoreCase("")) {
			if (producerAgentId == getProdRecAgentId1()) {
				setProdRecAgentName1(agentName);
				agentName = null;
			}
		}

		if (getProdRecAgentId2() != null && !getProdRecAgentId2().equalsIgnoreCase("")) {
			if (producerAgentId == getProdRecAgentId2()) {
				setProdRecAgentName2(agentName);
				agentName = null;
			}
		}

		if (getProdRecAgentId3() != null && !getProdRecAgentId3().equalsIgnoreCase("")) {
			if (producerAgentId == getProdRecAgentId3()) {
				setProdRecAgentName3(agentName);
				agentName = null;
			}
		}

		if (getProdRecAgentId4() != null && !getProdRecAgentId4().equalsIgnoreCase("")) {
			if (producerAgentId == getProdRecAgentId4()) {
				setProdRecAgentName4(agentName);
				agentName = null;
			}
		}

		if (getProdRecAgentId5() != null && !getProdRecAgentId5().equalsIgnoreCase("")) {
			if (producerAgentId == getProdRecAgentId5()) {
				setProdRecAgentName5(agentName);
				agentName = null;
			}
		}

		if (getProdRecAgentId6() != null && !getProdRecAgentId6().equalsIgnoreCase("")) {
			if (producerAgentId == getProdRecAgentId6()) {
				setProdRecAgentName6(agentName);
				agentName = null;
			}
		}

		if (getProdRecAgentId7() != null && !getProdRecAgentId7().equalsIgnoreCase("")) {
			if (producerAgentId == getProdRecAgentId7()) {
				setProdRecAgentName7(agentName);
				agentName = null;
			}
		}

		if (getProdRecAgentId8() != null && !getProdRecAgentId8().equalsIgnoreCase("")) {
			if (producerAgentId == getProdRecAgentId8()) {
				setProdRecAgentName8(agentName);
				agentName = null;
			}
		}

		if (getProdRecAgentId9() != null && !getProdRecAgentId9().equalsIgnoreCase("")) {
			if (producerAgentId == getProdRecAgentId9()) {
				setProdRecAgentName9(agentName);
				agentName = null;
			}
		}

		if (getProdRecAgentId10() != null && !getProdRecAgentId10().equalsIgnoreCase("")) {
			if (producerAgentId == getProdRecAgentId10()) {
				setProdRecAgentName10(agentName);
				agentName = null;
			}
		}

		FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null, null);
		FacesContext.getCurrentInstance().renderResponse();
	}
	
	public String fetchAgentName(String agentId){
		AprModel request = (AprModel) getBean("aprModel");
		request.setCompanyCode(getUserContext().getCompanyCode());
		request.setAgentId(DAOUtils.getJustifiedString(agentId, 10));
		AprModel apr = null;
		String agentName = null;
		try {
			apr = getTeamsService().inquireProducerNameFromAPR(request, getUserContext());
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
		if (apr != null) {
			if (apr.getSexCode().equalsIgnoreCase("E"))
				agentName = apr.getCorporateName();
			else
				agentName = apr.getFirstName() + " " + apr.getLastName();
		}
		return agentName;
	}
	
	private boolean validateHierarchy() throws BusinessException, ParseException {
		if (getProdRecAgentId1().trim().length() != 0) {
			if (getProdRecAgentName1() == null) {
				FacesUtils.addErrorMessage("prodrecagentid", errorUtil.getMessage("apr_not_found"));
				return false;
			}
		} 
		
		if (getProdRecAgentId2().trim().length() != 0) {
			if (getProdRecAgentName2() == null) {
				FacesUtils.addErrorMessage("prodrecagentid", errorUtil.getMessage("apr_not_found"));
				return false;
			}
		} 
		
		if (getProdRecAgentId3().trim().length() != 0) {
			if (getProdRecAgentName3() == null) {
				FacesUtils.addErrorMessage("prodrecagentid", errorUtil.getMessage("apr_not_found"));
				return false;
			}
		} 
		
		if (getProdRecAgentId4().trim().length() != 0) {
			if (getProdRecAgentName4() == null) {
				FacesUtils.addErrorMessage("prodrecagentid", errorUtil.getMessage("apr_not_found"));
				return false;
			}
		} 
		
		if (getProdRecAgentId5().trim().length() != 0) {
			if (getProdRecAgentName5() == null) {
				FacesUtils.addErrorMessage("prodrecagentid", errorUtil.getMessage("apr_not_found"));
				return false;
			}
		} 
		
		if (getProdRecAgentId6().trim().length() != 0) {
			if (getProdRecAgentName6() == null) {
				FacesUtils.addErrorMessage("prodrecagentid", errorUtil.getMessage("apr_not_found"));
				return false;
			}
		} 
		
		if (getProdRecAgentId7().trim().length() != 0) {
			if (getProdRecAgentName7() == null) {
				FacesUtils.addErrorMessage("prodrecagentid", errorUtil.getMessage("apr_not_found"));
				return false;
			}
		} 
		
		if (getProdRecAgentId8().trim().length() != 0) {
			if (getProdRecAgentName8() == null) {
			FacesUtils.addErrorMessage("prodrecagentid", errorUtil.getMessage("apr_not_found"));
				return false;
			}
		}
		
		if (getProdRecAgentId9().trim().length() != 0) {
			if (getProdRecAgentName9() == null) {
				FacesUtils.addErrorMessage("prodrecagentid", errorUtil.getMessage("apr_not_found"));
				return false;
			}
		} 
		
		if (getProdRecAgentId10().trim().length() != 0) {
			if (getProdRecAgentName10() == null) {
				FacesUtils.addErrorMessage("prodrecagentid", errorUtil.getMessage("apr_not_found"));
				return false;
			}
		}

		if (!inquireACR() || !validateGrid() || !validateDate()) {
			return false;
		}

		return true;
	}
	
	private boolean processTeamHiearchyAdd() throws BusinessException, ParseException {
		boolean result = false;
		List<TeamsAcrModel> teamsAcrList = buildTeamAcrData();
		try{
		for (TeamsAcrModel model : teamsAcrList) {
			getTeamsService().insertTeamsAcr(getUserContext(), model);
		} 
		}catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
				result = false;
			} else {
				e.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
				result = false;
			}
		}
		result =  true;
		return result;
	}

	private boolean processTeamHiearchyUpdate() throws BusinessException, ParseException {
		boolean result = false;
		List<TeamsAcrModel> teamsAcrList = buildTeamAcrData();
		try {
			if (getTeamEffectiveDate().equals(getEffectiveDate())) {
				TeamsAcrModel teamAcrModel = (TeamsAcrModel) getBean("teamsAcrModel");
				teamAcrModel.setTeamID(DAOUtils
						.getJustifiedString(getTeamsModelSelectedObject().getTeamID().trim().toUpperCase(), 10));
				teamAcrModel.setCompanyCode(getUserContext().getCompanyCode());
				getTeamsService().deleteTeamsAcrData(getUserContext(), teamAcrModel);
				for (TeamsAcrModel model : teamsAcrList) {
					getTeamsService().insertTeamsAcr(getUserContext(), model);
				}
			} else {
				for (TeamsAcrModel model : teamsAcrList) {
					TeamsAcrModel teamsAcrModel = (TeamsAcrModel) getBean("teamsAcrModel");
					teamsAcrModel.setCompanyCode(getUserContext().getCompanyCode());
					teamsAcrModel.setTeamID(DAOUtils.getJustifiedString(getTeamProducerId().toUpperCase(), 10));
					teamsAcrModel.setAgentId(DAOUtils.getJustifiedString(model.getAgentId().toUpperCase(), 10));
					teamsAcrModel.setAgentProfile(model.getAgentProfile().toUpperCase());
					List<TeamsAcrModel> dbTeamsAcrList = fetchTeamsAcrBasedOnCompanyCdAndTeamId(teamsAcrModel);

					if (dbTeamsAcrList.size() > 0) {

						if (!model.getEffectiveDte().equals(dbTeamsAcrList.get(0).getEffectiveDte())) {
							TeamsAcrModel teamsAcrUpdateModel = (TeamsAcrModel) getBean("teamsAcrModel");
							teamsAcrUpdateModel
									.setTeamID(DAOUtils.getJustifiedString(dbTeamsAcrList.get(0).getTeamID(), 10));
							teamsAcrUpdateModel
									.setAgentId(DAOUtils.getJustifiedString(dbTeamsAcrList.get(0).getAgentId(), 10));
							teamsAcrUpdateModel.setAgentProfile(dbTeamsAcrList.get(0).getAgentProfile());
							teamsAcrUpdateModel.setCompanyCode(dbTeamsAcrList.get(0).getCompanyCode());
							teamsAcrUpdateModel.setCommPctSplit1st(dbTeamsAcrList.get(0).getCommPctSplit1st());
							teamsAcrUpdateModel.setCommPctSplitRnl(dbTeamsAcrList.get(0).getCommPctSplitRnl());
							teamsAcrUpdateModel.setProdPctSplit1st(dbTeamsAcrList.get(0).getProdPctSplit1st());
							teamsAcrUpdateModel.setProdPctSplitRnl(dbTeamsAcrList.get(0).getProdPctSplitRnl());
							teamsAcrUpdateModel.setLastChgOperator(getUserContext().getUserId8());
							teamsAcrUpdateModel.setLastChangeDte(new Date(System.currentTimeMillis()));
							teamsAcrUpdateModel.setEffectiveDte(dbTeamsAcrList.get(0).getEffectiveDte());
							if (dbTeamsAcrList.get(0).getTermDate()
									.compareTo(DateHelper.parseDate9s("99999999", "yyyyMMdd")) == 0)
								teamsAcrUpdateModel.setTermDate(dateIncrement(getTeamEffectiveDate()));
							else
								teamsAcrUpdateModel.setTermDate(dbTeamsAcrList.get(0).getTermDate());

							getTeamsService().updateTeamsAcrByEffectiveDate(getUserContext(), teamsAcrUpdateModel);
							// insert same
							model.setEffectiveDte(getTeamEffectiveDate());
							if (getEndDate() == null)
								model.setTermDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
							else
								model.setTermDate(getEndDate());
							getTeamsService().insertTeamsAcr(getUserContext(), model);
						} else {
							model.setEffectiveDte(dbTeamsAcrList.get(0).getEffectiveDte());
							model.setTermDate(dbTeamsAcrList.get(0).getTermDate());
							model.setAgentProfile(dbTeamsAcrList.get(0).getAgentProfile().toUpperCase());
							getTeamsService().updateTeamsAcrByEffectiveDate(getUserContext(), model);
						}
					} else {
						model.setEffectiveDte(getTeamEffectiveDate());
						if (getEndDate() == null)
							model.setTermDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
						else
							model.setTermDate(getEndDate());
						getTeamsService().insertTeamsAcr(getUserContext(), model);
					}
				}
				
				// Terminate the existing records
				if (oldTeamsAcrList.size() > 0) {
					List<TeamsAcrModel> teamsAcrList3 = new ArrayList<TeamsAcrModel>();
					boolean ifDiff = false;
					for (TeamsAcrModel allRecords : oldTeamsAcrList) {
						if (!getTeamEffectiveDate().equals(allRecords.getEffectiveDte())) {
							ifDiff = true;
						}
					}
					if (ifDiff) {
						teamsAcrList3.addAll(oldTeamsAcrList);
					}

					for (TeamsAcrModel allRecords : oldTeamsAcrList) {
						for (TeamsAcrModel model : teamsAcrList) {
							if (model.getAgentId().equalsIgnoreCase(allRecords.getAgentId())
									&& model.getAgentProfile().equalsIgnoreCase(allRecords.getAgentProfile())) {
								teamsAcrList3.remove(allRecords);

							}
						}
					}

					if (teamsAcrList3.size() > 0) {
						for (TeamsAcrModel model : teamsAcrList3) {
							TeamsAcrModel insertModel = (TeamsAcrModel) getBean("teamsAcrModel");
							insertModel.setCompanyCode(getUserContext().getCompanyCode());
							insertModel.setTeamID(DAOUtils.getJustifiedString(getTeamProducerId().toUpperCase(), 10));
							insertModel.setEffectiveDte(model.getEffectiveDte());
							insertModel.setAgentId(DAOUtils.getJustifiedString(model.getAgentId().toUpperCase(), 10));
							insertModel.setAgentProfile(model.getAgentProfile());
							List<TeamsAcrModel> dbTeamsAcrList = getTeamsService().selectListFromTeams_Acr(insertModel,
									getUserContext());
							if (dbTeamsAcrList.size() > 0) {
								for (TeamsAcrModel model1 : dbTeamsAcrList) {
									TeamsAcrModel updateAcrModel = (TeamsAcrModel) getBean("teamsAcrModel");
									updateAcrModel.setCompanyCode(getUserContext().getCompanyCode());
									updateAcrModel.setTeamID(
											DAOUtils.getJustifiedString(getTeamProducerId().toUpperCase(), 10));
									updateAcrModel.setAgentId(
											DAOUtils.getJustifiedString(model1.getAgentId().toUpperCase(), 10));
									updateAcrModel.setEffectiveDte(model1.getEffectiveDte());
									if (model1.getTermDate()
											.compareTo(DateHelper.parseDate9s("99999999", "yyyyMMdd")) == 0)
										updateAcrModel.setTermDate(dateIncrement(getTeamEffectiveDate()));
									else
										updateAcrModel.setTermDate(model1.getTermDate());
									updateAcrModel.setAgentProfile(model1.getAgentProfile());
									updateAcrModel.setCommPctSplit1st(model1.getCommPctSplit1st());
									updateAcrModel.setCommPctSplitRnl(model1.getCommPctSplitRnl());
									updateAcrModel.setProdPctSplit1st(model1.getProdPctSplit1st());
									updateAcrModel.setProdPctSplitRnl(model1.getProdPctSplitRnl());
									updateAcrModel.setLastChgOperator(getUserContext().getUserId8());
									updateAcrModel.setLastChangeDte(new Date(System.currentTimeMillis()));
									getTeamsService().updateTeamsAcrByEffectiveDate(getUserContext(), updateAcrModel);
								}
							} else {
								TeamsAcrModel insertModel2 = (TeamsAcrModel) getBean("teamsAcrModel");
								insertModel2.setCompanyCode(getUserContext().getCompanyCode());
								insertModel2
										.setTeamID(DAOUtils.getJustifiedString(getTeamProducerId().toUpperCase(), 10));
								insertModel2
										.setAgentId(DAOUtils.getJustifiedString(model.getAgentId().toUpperCase(), 10));
								insertModel2.setEffectiveDte(model.getEffectiveDte());
								if (model.getTermDate().compareTo(DateHelper.parseDate9s("99999999", "yyyyMMdd")) == 0)
									insertModel2.setTermDate(dateIncrement(getTeamEffectiveDate()));
								insertModel2.setAgentProfile(model.getAgentProfile());
								insertModel2.setCommPctSplit1st(model.getCommPctSplit1st());
								insertModel2.setCommPctSplitRnl(model.getCommPctSplitRnl());
								insertModel2.setProdPctSplit1st(model.getProdPctSplit1st());
								insertModel2.setProdPctSplitRnl(model.getProdPctSplitRnl());
								insertModel2.setLastChgOperator(getUserContext().getUserId8());
								insertModel2.setLastChangeDte(new Date(System.currentTimeMillis()));
								// getTeamsService().updateTeamsAcrByEffectiveDate(getUserContext(),
								// model);
								getTeamsService().insertTeamsAcr(getUserContext(), insertModel2);
							}
						}
					}
				}
			}
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
				result = false;
			} else {
				e.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
				result = false;
			}
		}
		result = true;
		return result;
	}
	
	private List<TeamsAcrModel> buildTeamAcrData() throws ParseException {
		List<TeamsAcrModel> teamsAcrList = new ArrayList<TeamsAcrModel>();
		teamsAcrList.clear();
		for (int index = 1; index <= 10; index++) {
			String agentId = (String) callGetter(this, "prodRecAgentId" + index);
			if (agentId != null && agentId.trim().length() != 0) {
				TeamsAcrModel model = (TeamsAcrModel) getBean("teamsAcrModel");
				String agentProfile = (String) callGetter(this, "prodRecAgentProfile" + index);
				Double commSplit1st = (Double) callGetter(this, "commFirstYear" + index);
				Double commSplitRen = (Double) callGetter(this, "commSplitRen" + index);
				Double prodSplit1st = (Double) callGetter(this, "prodFirstYear" + index);
				Double prodSplitRen = (Double) callGetter(this, "prodSplitRen" + index);

				model.setAgentId(DAOUtils.getJustifiedString(agentId.toUpperCase(), 10));
				model.setAgentProfile(agentProfile == null ? "" : agentProfile);
				model.setCommPctSplit1st(commSplit1st == null ? 0.0 : commSplit1st*100);
				model.setCommPctSplitRnl(commSplitRen == null ? 0.0 : commSplitRen*100);
				model.setProdPctSplit1st(prodSplit1st == null ? 0.0 : prodSplit1st*100);
				model.setProdPctSplitRnl(prodSplitRen == null ? 0.0 : prodSplitRen*100);
				model.setCompanyCode(getUserContext().getCompanyCode());
				model.setTeamID(DAOUtils.getJustifiedString(getTeamProducerId().trim().toUpperCase(), 10));
				model.setEffectiveDte(getTeamEffectiveDate());
				
					if (getEndDate() == null)
						model.setTermDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
					else
						model.setTermDate(getEndDate());
				model.setLastChgOperator(getUserContext().getUserId8());
				model.setLastChangeDte(new Date(System.currentTimeMillis()));
				teamsAcrList.add(model);
			}
		}
		return teamsAcrList;
	}
	
	public Date dateIncrement(Date effectiveDate){
		Date newDate=null;
		Calendar c = Calendar.getInstance(); 
		c.setTime(effectiveDate); 
		c.add(Calendar.DATE, -1);
		newDate = c.getTime();
		return newDate;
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
	
	public boolean inquireACR() {
		AcrModel acrModel = (AcrModel) getBean("acrModel");
		HashMap<String, String> map = new HashMap<String, String>();
		map.put(getProdRecAgentId1(), getProdRecAgentProfile1());
		map.put(getProdRecAgentId2(), getProdRecAgentProfile2());
		map.put(getProdRecAgentId3(), getProdRecAgentProfile3());
		map.put(getProdRecAgentId4(), getProdRecAgentProfile4());
		map.put(getProdRecAgentId5(), getProdRecAgentProfile5());
		map.put(getProdRecAgentId6(), getProdRecAgentProfile6());
		map.put(getProdRecAgentId7(), getProdRecAgentProfile7());
		map.put(getProdRecAgentId8(), getProdRecAgentProfile8());
		map.put(getProdRecAgentId9(), getProdRecAgentProfile9());
		map.put(getProdRecAgentId10(), getProdRecAgentProfile10());
		for (Map.Entry<String, String> m : map.entrySet()) {
			if (m.getKey() != null && m.getKey().trim().length() > 0) {
				String agentId = m.getKey();
				String agentProfile = m.getValue();
				acrModel.setAgentId(DAOUtils.getJustifiedString(agentId.toUpperCase(), 10));
				acrModel.setAgentProfile(agentProfile.toUpperCase());
				acrModel.setCompanyCode(getUserContext().getCompanyCode());
				List<AcrModel> model = null;
				
				try {
					model = getTeamsService().selectListFromACR(acrModel, getUserContext());
					if (model == null || model.size() == 0) {
						FacesUtils.addErrorMessage("prodrecagentid", errorUtil.getMessage("acr_not_found"));
						return false;
					} else {
						if (model.size() == 1) {
							if(!(model.get(0).getHierarchyLevel() == 1)){
                                FacesUtils.addErrorMessage("profile", errorUtil.getMessage("profile_not_01"));
                                return false;
                            }
							
							if (getTeamEffectiveDate().after(model.get(0).getTerminationDte())) {
								FacesUtils.addErrorMessage("acr", errorUtil.getMessage("acr_is_term"));
								return false;
							}
							
							if (getTeamEffectiveDate().before(model.get(0).getEffectiveDte())) {
								FacesUtils.addErrorMessage("acr", errorUtil.getMessage("acr_not_exist"));
								return false;
							}
						} else if (model.size() > 1) {
							boolean ifTermBefore = false;
							boolean ifEffectveDtBefore = false;
							for (int i = 0; i < model.size(); i++) {
								ifTermBefore = false;
								if(!(model.get(i).getHierarchyLevel() == 1)){
	                                FacesUtils.addErrorMessage("profile", errorUtil.getMessage("profile_not_01"));
	                                return false;
	                            }
								if (model.get(i).getTerminationDte().compareTo(getTeamEffectiveDate()) <= 0) {
									ifTermBefore = true;
								}
								if (getTeamEffectiveDate().before(model.get(i).getEffectiveDte())) {
									ifEffectveDtBefore = true;
								}
							}
							
							if (ifEffectveDtBefore) {
								FacesUtils.addErrorMessage("acr", errorUtil.getMessage("acr_not_exist"));
								return false;
							}
							if (ifTermBefore) {
								FacesUtils.addErrorMessage("acr", errorUtil.getMessage("acr_is_term"));
								return false;
							}
						}
					}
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
			}
		}
		return true;
	}
	
	private boolean validateGrid() {
		if ((getProdRecAgentId1() != null && !getProdRecAgentId1().isEmpty())
				|| (getProdRecAgentProfile1() != null && !getProdRecAgentProfile1().isEmpty())) {
			if (getProdRecCommSplit1st_Total() < new Double("100")) {
				FacesUtils.addErrorMessage("commission1stTot", errorUtil.getMessage("percent_less_than_100"));
				return false;
			} else if (getProdRecCommSplit1st_Total() > new Double("100")) {
				FacesUtils.addErrorMessage("commission1stTot", errorUtil.getMessage("percent_greater_than_100"));
				return false;
			}

			if (getProdRecCommSplitRen_Total() < new Double("100")) {
				FacesUtils.addErrorMessage("commissionRnlTot", errorUtil.getMessage("percent_less_than_100"));
				return false;
			} else if (getProdRecCommSplitRen_Total() > new Double("100")) {
				FacesUtils.addErrorMessage("commission1stTot", errorUtil.getMessage("percent_greater_than_100"));
				return false;
			}
			if (getProdRecProdSplit1st_Total() < new Double("100")) {
				FacesUtils.addErrorMessage("production1stTot", errorUtil.getMessage("percent_less_than_100"));
				return false;
			} else if (getProdRecProdSplit1st_Total() > new Double("100")) {
				FacesUtils.addErrorMessage("commission1stTot", errorUtil.getMessage("percent_greater_than_100"));
				return false;
			}

			if (getProdRecProdSplitRen_Total() < new Double("100")) {
				FacesUtils.addErrorMessage("productionRnlTot", errorUtil.getMessage("percent_less_than_100"));
				return false;
			} else if (getProdRecProdSplitRen_Total() > new Double("100")) {
				FacesUtils.addErrorMessage("commission1stTot", errorUtil.getMessage("percent_greater_than_100"));
				return false;
			}
		}
		return true;
	}

	private boolean validateDate() {
		if (getTeamEffectiveDate() == null) {
			FacesUtils.addErrorMessage("effectiveDate", errorUtil.getMessage("team_eff_date_not_found"));
			return false;
		}

		if (getTeamEffectiveDate().before(getEffectiveDate())) {
			FacesUtils.addErrorMessage("effectiveDate", errorUtil.getMessage("team_eff_date"));
			return false;
		}

		if (getEndDate() == null) {
			try {
				setEndDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
			} catch (ParseException e) {
				e.printStackTrace();
			}
		}
		
		if (getTeamEffectiveDate().after(getEndDate())) {
			FacesUtils.addErrorMessage("effectiveDate", errorUtil.getMessage("team_eff_date_after"));
			return false;
		}
		return true;
	}
	
	public List<TeamsAcrModel> fetchTeamsAcrBasedOnCompanyCdAndTeamId(TeamsAcrModel teamsAcrModel) {
		List<TeamsAcrModel> teamsAcrModelList = null;
		try {
			teamsAcrModelList = getTeamsService().selectListFromTeamsAcrByHighestEffDate(teamsAcrModel,
					getUserContext());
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

		return teamsAcrModelList;
	}

	public void checkProducerIdsForNull() {
		if (getProdRecAgentId1() == null) {
			setProdRecAgentId1("");
		}
		if (getProdRecAgentId2() == null) {
			setProdRecAgentId2("");
		}
		if (getProdRecAgentId3() == null) {
			setProdRecAgentId3("");
		}
		if (getProdRecAgentId4() == null) {
			setProdRecAgentId4("");
		}
		if (getProdRecAgentId5() == null) {
			setProdRecAgentId5("");
		}
		if (getProdRecAgentId6() == null) {
			setProdRecAgentId6("");
		}
		if (getProdRecAgentId7() == null) {
			setProdRecAgentId7("");
		}
		if (getProdRecAgentId8() == null) {
			setProdRecAgentId8("");
		}
		if (getProdRecAgentId9() == null) {
			setProdRecAgentId9("");
		}
		if (getProdRecAgentId10() == null) {
			setProdRecAgentId10("");
		}
	}
	
	public boolean isTeamTermDatePriorToTeamAcrsEffectiveDate(TeamsModel teamsModel) {
		boolean status = false;
		List<TeamsAcrModel> teamAcrList = null;
		try {
			TeamsAcrModel tmAcrMode = (TeamsAcrModel) getBean("teamsAcrModel");
			tmAcrMode.setCompanyCode(teamsModel.getCompanyCode());
			tmAcrMode.setTeamID(DAOUtils.getJustifiedString(teamsModel.getTeamID().trim().toUpperCase(), 10));

			teamAcrList = getTeamsService().selectListFromTeams_Acr(tmAcrMode, getUserContext());
			for (TeamsAcrModel teamsAcrModel : teamAcrList) {
				if (teamsModel.getEndDate().before(teamsAcrModel.getEffectiveDte())) {
					status = true;
					break;
				}
			}
		} catch (DataAccessException | BusinessException e) {
			e.printStackTrace();
			status = true;
		}
		return status;
	}
}
