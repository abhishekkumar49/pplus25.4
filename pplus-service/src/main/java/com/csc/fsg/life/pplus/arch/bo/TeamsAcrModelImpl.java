package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/* Modifications: ENH0789 */

@Alias("TEAMS_ACR")
public class TeamsAcrModelImpl extends BaseBusinessObject implements TeamsAcrModel {

	private String teamID;
	private String companyCode;
	private Date termDate;
	private String agentId;
	private String agentProfile;
	private Date effectiveDte;
	private Double commPctSplit1st;
	private Double commPctSplitRnl;
	private Double prodPctSplit1st;
	private Double prodPctSplitRnl;
	private String lastChgOperator;
	private Date lastChangeDte;

	/**
	 * Creates a new TeamsAcrModelImpl object.
	 **/
	public TeamsAcrModelImpl() {
	}

	/**
	 * Creates this object and initializes all fields and sub-objects with
	 * default values. In addition, initializes the user context.
	 * 
	 * @param userContext
	 *            the user context.
	 * @throws BusinessObjectException
	 *             If there is an initialization problem.
	 **/
	public void init(UserContext userContext) throws BusinessObjectException {
		if (isInitialized())
			return;

		setUserContext(userContext);

		// Initialize all fields to their default values from AVM.
	}

	/**
	 * Creates a new TeamsAcrModelImpl object as a clone of the specified model.
	 * 
	 * @param model
	 *            the model object to copy.
	 **/
	public TeamsAcrModelImpl(TeamsAcrModel model) {
		companyCode = model.getCompanyCode();
		teamID = model.getTeamID();
		termDate = model.getTermDate();
		agentId = model.getAgentId();
		agentProfile = model.getAgentProfile();
		effectiveDte = model.getEffectiveDte();
		commPctSplit1st = model.getCommPctSplit1st();
		commPctSplitRnl = model.getCommPctSplitRnl();
		prodPctSplit1st = model.getProdPctSplit1st();
		prodPctSplitRnl = model.getProdPctSplitRnl();
		lastChgOperator = model.getLastChgOperator();
		lastChangeDte = model.getLastChangeDte();
	}

	/**
	 * Sets a new value to the companyCode property.
	 * 
	 * @param value
	 *            New value for companyCode property.
	 * @see #getCompanyCode
	 */
	public void setCompanyCode(String value) {
		this.companyCode = value;
	}

	public String getCompanyCode() {
		return this.companyCode;
	}

	public String getTeamID() {
		return teamID;
	}

	public void setTeamID(String teamID) {
		this.teamID = teamID;
	}

	public void setTermDate(Date value) {
		this.termDate = value;
	}

	public Date getTermDate() {
		return this.termDate;
	}

	public void setAgentId(String value) {
		this.agentId = value;
	}

	public String getAgentId() {
		return this.agentId;
	}

	public void setAgentProfile(String value) {
		this.agentProfile = value;
	}

	public String getAgentProfile() {
		return this.agentProfile;
	}

	public void setEffectiveDte(Date value) {
		this.effectiveDte = value;
	}

	public Date getEffectiveDte() {
		return this.effectiveDte;
	}

	public void setCommPctSplit1st(Double value) {
		this.commPctSplit1st = value;
	}

	public Double getCommPctSplit1st() {
		return this.commPctSplit1st;
	}

	public void setCommPctSplitRnl(Double value) {
		this.commPctSplitRnl = value;
	}

	public Double getCommPctSplitRnl() {
		return this.commPctSplitRnl;
	}

	public void setProdPctSplit1st(Double value) {
		this.prodPctSplit1st = value;
	}

	public Double getProdPctSplit1st() {
		return this.prodPctSplit1st;
	}

	public void setProdPctSplitRnl(Double value) {
		this.prodPctSplitRnl = value;
	}

	public Double getProdPctSplitRnl() {
		return this.prodPctSplitRnl;
	}

	public void setLastChgOperator(String value) {
		this.lastChgOperator = value;
	}

	public String getLastChgOperator() {
		return this.lastChgOperator;
	}

	public void setLastChangeDte(Date value) {
		this.lastChangeDte = value;
	}

	public Date getLastChangeDte() {
		return this.lastChangeDte;
	}

	/**
	 * Dumps model class to a string.
	 **/
	public String toString() {
		StringBuffer buf = new StringBuffer();
		buf.append("\ncompanyCode: ");
		buf.append(companyCode);
		buf.append("\nteamID: ");
		buf.append(teamID);
		buf.append("\ntermDate: ");
		buf.append(termDate);
		buf.append("\nagentId: ");
		buf.append(agentId);
		buf.append("\nagentProfile: ");
		buf.append(agentProfile);
		buf.append("\neffectiveDte: ");
		buf.append(effectiveDte);
		buf.append("\nlastChgOperator: ");
		buf.append(lastChgOperator);
		buf.append("\nlastChangeDte: ");
		buf.append(lastChangeDte);
		buf.append("\neffectiveDte: ");
		buf.append(effectiveDte);
		buf.append("\ncommPctSplit1st: ");
		buf.append(commPctSplit1st);
		buf.append("\ncommPctSplitRnl: ");
		buf.append(commPctSplitRnl);
		buf.append("\nprodPctSplit1st: ");
		buf.append(prodPctSplit1st);
		buf.append("\nprodPctSplitRnl: ");
		buf.append(prodPctSplitRnl);
		return buf.toString();
	}

}
