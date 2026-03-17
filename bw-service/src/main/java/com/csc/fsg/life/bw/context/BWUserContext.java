package com.csc.fsg.life.bw.context;

import java.io.Serializable;

import com.csc.fsg.life.bw.formulabuilder.bo.FormulaBuilderInfo;
import com.csc.fsg.life.bw.plan.bo.PlanInfo;
import com.csc.fsg.life.bw.planextractmanagement.bo.PlanExtractInfo;
import com.csc.fsg.life.bw.tablemanagement.bo.TableData;
import com.csc.fsg.life.common.util.ApplicationContextUtils;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.security.SecurityManager;

/* Modifications: ENH1220P */

public class BWUserContext
	extends UserContext
{
	// Context information - Current search state
	private PlanInfo planInfo;
	private TableData tableData;
	private PlanExtractInfo planExtractInfo;
	private FormulaBuilderInfo formulaInfo;
	
	private int mode;	

	/** 
	 * <em>userData</em> can be used to store any serializable object
	 * in this instance of <code>BWUserContext</code>.  This can
	 * be useful in a situation, where passing information between pages
	 * by binding it to HTTP request is not feasible.
	 */
	private Serializable userData;

	private String defaultCompanyCode = null;
	
	/** BW password of the current user */
    private String password = null;
    
    private String maxRecordCount = null;
	
	public static final int MODE_GENERAL     	   = 0;
	public static final int MODE_PLAN   		   = 1;
	public static final int MODE_TABLE_MGMT  	   = 2;
	public static final int MODE_FORMULA_BUILDER   = 3;
	public static final int MODE_PLAN_EXTRACT	   = 4;
	
	public boolean isLoggedIn() { return (getUserId() != null); }
	
	public int getMode() { return mode;}
	public void setMode(int m) { mode = m;}
	
	public PlanInfo getPlanInfo() {
		return planInfo;
	}

	public void setPlanInfo(PlanInfo planInfo) {
		this.planInfo = planInfo;
	}
	
	public TableData getTableData() {
		return tableData;
	}

	public void setTableData(TableData tableData) {
		this.tableData = tableData;
	}

	/**
	 * @param planExtractInfo the planExtractInfo to set
	 */
	public void setPlanExtractInfo(PlanExtractInfo planExtractInfo) {
		this.planExtractInfo = planExtractInfo;
	}

	/**
	 * @return the planExtractInfo
	 */
	public PlanExtractInfo getPlanExtractInfo() {
		return planExtractInfo;
	}

	/**
	 * @return the formulaInfo
	 */
	public FormulaBuilderInfo getFormulaInfo() {
		return formulaInfo;
	}

	/**
	 * @param formulaInfo the formulaInfo to set
	 */
	public void setFormulaInfo(FormulaBuilderInfo formulaInfo) {
		this.formulaInfo = formulaInfo;
	}

	/**
	   Clears any current state information other than login information
	   for the context.
	**/
	public void clearContext()
	{
		planInfo = null;
		tableData = null;
		planExtractInfo = null;
		formulaInfo = null;
		userData = null;
		
		//default mode so that general banner shows with company code
		setMode(MODE_GENERAL);
	}
	
	/**
	   Dump details about user context.
	**/
	public String toString()
	{
		StringBuffer buf = new StringBuffer();
		buf.append(super.toString());
		buf.append("\n   userId: ");
		buf.append(getUserId());
		return buf.toString();
	}

	/**
	 * @return Current value of the property <em>userData</em>.
	 */
	public Serializable getUserData()
	{
		return userData;
	}

	/**
	 * @param userData
	 *        New value of the property <em>userData</em>.
	 */
	public void setUserData(Serializable userData)
	{
		this.userData = userData;
	}
	
	public String getDefaultCompanyCode() 
	{
        return defaultCompanyCode;
    }
	
    public void setDefaultCompanyCode(String defaultCompanyCode) 
    {
		this.defaultCompanyCode = defaultCompanyCode;
    }
    
    /**
	 * Gets the Password.
	 * 
	 * @return The Password value.
	 * @see #setPassword
	 */
    public String getPassword() {
        return password;
    }

    /**
	 * Sets the Password.
	 * 
	 * @param password The new Password value.
	 * @see #getPassword
	 */
    public void setPassword(String password) {
        this.password = password;
    }  
    
	/**
	 * Gets the maximum number of allowed record count to be returned from the
	 * back-end.
	 * 
	 * @return String.
	 */
	public String getMaxRecordCount() {
		
		if (maxRecordCount == null || maxRecordCount.trim().equals("")) {
			BWApplicationConfigBean appConfigBean = BWApplicationConfigBean.getInstance();
			if (appConfigBean != null && appConfigBean.getMaxRecordCount() != null
					&& !appConfigBean.getMaxRecordCount().trim().equals(""))
				maxRecordCount = appConfigBean.getMaxRecordCount();
			else
				maxRecordCount =  "200"; // Default maximum record count.
		}
		return maxRecordCount;
	}
    	
	@Override
	public SecurityManager getSecurityManager() {
    	SecurityManager securityManager = ApplicationContextUtils.getBean(SecurityManager.class);
		return securityManager;
	}
}