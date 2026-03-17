package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/* Modifications: ENH1301 */

@Alias("CYCLE_PARM")
public class CycleParmModelImpl extends BaseBusinessObject implements CycleParmModel{
	
	private String activeInd;
	private String cycleQualifier;
	private String sourceDB;
	private String targetDB;
	private Date  cycleDate;
	private String almostAdminFile;
	private String payInd;
	private String rolloverInd;
	private String tax1099Ind;
	private String assetBasedCommInd;
	private String pendingPayPurgeInd;
	private String accuredCommOrLiabilityExp;
	private String zeroCommDelInd;
	private String contEdConsolidInd;
	private String contEdExtInd;
	private String apptExtractInd;
	private String bgCheckInd;
	private String lastChgOperator;
	private Date lastChangeDte; 
	private String compRuleSource;
	private String masterCompanyCode;
	
	/**
	 * Creates a new CycleControlsModelImpl object.
	 **/
	public CycleParmModelImpl() {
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
	 * Creates a new PolhistValidationModelImpl object as a clone of the
	 * specified model.
	 * 
	 * @param model
	 *            the model object to copy.
	 **/
	public CycleParmModelImpl(CycleParmModel model) {
		activeInd=model.getActiveInd();
		cycleQualifier=model.getCycleQualifier();
		sourceDB = model.getSourceDB();
		targetDB = model.getTargetDB();
		cycleDate = model.getCycleDate();
		payInd = model.getPayInd();
		rolloverInd = model.getRolloverInd();
		tax1099Ind = model.getTax1099Ind();
		assetBasedCommInd = model.getAssetBasedCommInd();
		pendingPayPurgeInd = model.getPendingPayPurgeInd();
		accuredCommOrLiabilityExp=model.getAccuredCommOrLiabilityExp();
		zeroCommDelInd=model.getZeroCommDelInd();
		almostAdminFile=model.getAlmostAdminFile();
		contEdConsolidInd = model.getContEdConsolidInd();
		contEdExtInd = model.getContEdExtInd();
		apptExtractInd = model.getApptExtractInd();
		bgCheckInd= model.getBgCheckInd();
		lastChgOperator = model.getLastChgOperator();
		lastChangeDte = model.getLastChangeDte();
		compRuleSource = model.getCompRuleSource();
		masterCompanyCode = model.getMasterCompanyCode();
	}
	
	public String getSourceDB() {
		return sourceDB;
	}

	public void setSourceDB(String sourceDB) {
		this.sourceDB = sourceDB;
	}
		
	public String getTargetDB() {
			return targetDB;
	}

	public void setTargetDB(String targetDB) {
			this.targetDB = targetDB;
	}
	
	public void setCycleDate(Date value) {
		this.cycleDate = value;

	}

	public Date getCycleDate() {
		return this.cycleDate;
	}
	
	public String getPayInd() {
		return payInd;
	}

	public void setPayInd(String payInd) {
		this.payInd = payInd;
	}
	
	public String getRolloverInd() {
		return rolloverInd;
	}

	public void setRolloverInd(String rolloverInd) {
		this.rolloverInd = rolloverInd;
	}
	
	public String getTax1099Ind() {
		return tax1099Ind;
	}

	public void setTax1099Ind(String tax1099Ind) {
		this.tax1099Ind = tax1099Ind;
	}

	public String getAssetBasedCommInd() {
		return assetBasedCommInd;
	}

	public void setAssetBasedCommInd(String assetBasedCommInd) {
		this.assetBasedCommInd = assetBasedCommInd;
	}
	
	public String getPendingPayPurgeInd() {
		return pendingPayPurgeInd;
	}

	public void setPendingPayPurgeInd(String pendingPayPurgeInd) {
		this.pendingPayPurgeInd = pendingPayPurgeInd;
	}

	public String getActiveInd() {
		return activeInd;
	}

	public void setActiveInd(String activeInd) {
		this.activeInd = activeInd;
	}

	public String getCycleQualifier() {
		return cycleQualifier;
	}

	public void setCycleQualifier(String cycleQualifier) {
		this.cycleQualifier = cycleQualifier;
	}

	public String getAccuredCommOrLiabilityExp() {
		return accuredCommOrLiabilityExp;
	}

	public void setAccuredCommOrLiabilityExp(String accuredCommOrLiabilityExp) {
		this.accuredCommOrLiabilityExp = accuredCommOrLiabilityExp;
	}

	public String getZeroCommDelInd() {
		return zeroCommDelInd;
	}

	public void setZeroCommDelInd(String zeroCommDelInd) {
		this.zeroCommDelInd = zeroCommDelInd;
	}

	public String getAlmostAdminFile() {
		return almostAdminFile;
	}

	public void setAlmostAdminFile(String almostAdminFile) {
		this.almostAdminFile = almostAdminFile;
	}
	
	public String getContEdConsolidInd() {
		return contEdConsolidInd;
	}

	public void setContEdConsolidInd(String contEdConsolidInd) {
		this.contEdConsolidInd = contEdConsolidInd;
	}
	
	public String getContEdExtInd() {
		return contEdExtInd;
	}

	public void setContEdExtInd(String contEdExtInd) {
		this.contEdExtInd = contEdExtInd;
	}
	
	public String getApptExtractInd() {
		return apptExtractInd;
	}

	public void setApptExtractInd(String apptExtractInd) {
		this.apptExtractInd = apptExtractInd;
	}
	
	public String getBgCheckInd() {
		return bgCheckInd;
	}

	public void setBgCheckInd(String bgCheckInd) {
		this.bgCheckInd = bgCheckInd;
	}
	
	public void setLastChgOperator(String value)
	{
		this.lastChgOperator = value;
	}

	/**
	 *  Returns the current value of the lastChgOperator property.
#renderdoc($columnData)
	 *	@return The value of the lastChgOperator property.
	 *  @see #setLastChgOperator
	 */
	public String getLastChgOperator()
	{
		return this.lastChgOperator;
	}	
	
	/**
	 *  Sets a new value to the lastChangeDte property.
	 *	@param value New value for lastChangeDte property.
	 *  @see #getLastChangeDte
	 */
	public void setLastChangeDte(Date value)
	{
		this.lastChangeDte = value;
	}

	/**
	 *  Returns the current value of the lastChangeDte property.
#renderdoc($columnData)
	 *	@return The value of the lastChangeDte property.
	 *  @see #setLastChangeDte
	 */
	public Date getLastChangeDte()
	{
		return this.lastChangeDte;
	}
	
	public String getCompRuleSource() {
		return compRuleSource;
	}

	public void setCompRuleSource(String compRuleSource) {
		this.compRuleSource = compRuleSource;
	}
	
	public String getMasterCompanyCode() {
		return masterCompanyCode;
	}

	public void setMasterCompanyCode(String masterCompanyCode) {
		this.masterCompanyCode = masterCompanyCode;
	}
}
