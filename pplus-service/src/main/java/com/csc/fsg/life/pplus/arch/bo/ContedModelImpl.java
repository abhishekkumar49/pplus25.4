package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;
import java.util.Date;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/* Modifications: T0199 */

/**
   Data transfer class that represents data in the CONTED table.
**/
@Alias("CONTED")
public class ContedModelImpl 
	extends BaseBusinessObject
	implements ContedModel
{

	private String mstrCompanyCode;
	private String mstrAgentId;
	private String stateCode;
	private String productTraining;
	private Date ceuEffectiveDt;
	private Date ceuExpirationDt;
	private Integer courseHours;
	private String lastChangeOper;
	private Date lastChangeDte;
	private String userArea;
	private Timestamp timeStamp;
	
	private String agentId;
	private String agentName;
	private String nationalProdNo;
	
	private String firstName;
	private String lastName;
	private String corporateName;
	private String sexCode;
	
	private String taxId;
	private Date startDate;
	private Date endDate;
	private Date startEffDate;
	private Date endEffDate;
	private String companyCode;
	protected Date regSubmitDate;
	private String middleName;
	private String productTrainingDesc;
	private String companyName;
	private String userId;
	
	
	
	public String getProductTrainingDesc() {
		return productTrainingDesc;
	}

	public void setProductTrainingDesc(String productTrainingDesc) {
		this.productTrainingDesc = productTrainingDesc;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getMiddleName() {
		return middleName;
	}

	public void setMiddleName(String middleName) {
		this.middleName = middleName;
	}

	public Date getRegSubmitDate() {
		return regSubmitDate;
	}

	public void setRegSubmitDate(Date regSubmitDate) {
		this.regSubmitDate = regSubmitDate;
	}

	public String getRegistrationStatus() {
		return registrationStatus;
	}

	public void setRegistrationStatus(String registrationStatus) {
		this.registrationStatus = registrationStatus;
	}

	public Date getCourCompDate() {
		return courCompDate;
	}

	public void setCourCompDate(Date courCompDate) {
		this.courCompDate = courCompDate;
	}


	protected String registrationStatus;
	protected Date courCompDate;
	

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public Date getStartEffDate() {
		return startEffDate;
	}

	public void setStartEffDate(Date startEffDate) {
		this.startEffDate = startEffDate;
	}

	public Date getEndEffDate() {
		return endEffDate;
	}

	public void setEndEffDate(Date endEffDate) {
		this.endEffDate = endEffDate;
	}

	public String getTaxId() {
		return taxId;
	}

	public void setTaxId(String taxId) {
		this.taxId = taxId;
	}

	public Date getStartDate() {
		return startDate;
	}

	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}

	public Date getEndDate() {
		return endDate;
	}

	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}
	
	

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getCorporateName() {
		return corporateName;
	}

	public void setCorporateName(String corporateName) {
		this.corporateName = corporateName;
	}

	public String getSexCode() {
		return sexCode;
	}

	public void setSexCode(String sexCode) {
		this.sexCode = sexCode;
	}

	/**
	   Creates a new ContedModelImpl object.
	**/
	public ContedModelImpl()
	{
	}

	/**
	   Creates this object and initializes all fields
	   and sub-objects with default values.   In addition, initializes 
	   the user context.
	   @param userContext the user context.
	   @throws BusinessObjectException If there is an initialization problem.
	**/
    public void init(UserContext userContext) 
        throws BusinessObjectException
    {
        if (isInitialized())
        	return;
        	
        setUserContext(userContext);

		// Initialize all fields to their default values from AVM.
	}

	/**
	   Creates a new ContedModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public ContedModelImpl(ContedModel model)
	{
		mstrCompanyCode = model.getMstrCompanyCode();
		mstrAgentId = model.getMstrAgentId();
		stateCode = model.getStateCode();
		productTraining = model.getProductTraining();
		ceuEffectiveDt = model.getCeuEffectiveDt();
		ceuExpirationDt = model.getCeuExpirationDt();
		courseHours = model.getCourseHours();
		lastChangeOper = model.getLastChangeOper();
		lastChangeDte = model.getLastChangeDte();
		userArea = model.getUserArea();
		timeStamp = model.getTimeStamp();
		agentId = model.getAgentId();
		agentName = model.getAgentName();
		nationalProdNo = model.getNationalProdNo();
		firstName = model.getFirstName();
		lastName = model.getLastName();
		corporateName = model.getCorporateName();
		sexCode = model.getSexCode();
		taxId = model.getTaxId();
		startDate = model.getStartDate();
		endDate = model.getEndDate();
		startEffDate = model.getStartEffDate();
		endEffDate = model.getEndEffDate();
		companyCode = model.getCompanyCode();
		regSubmitDate = model.getRegSubmitDate();
		middleName = model.getMiddleName();
		productTrainingDesc = model.getProductTrainingDesc();
		companyName = model.getCompanyName();
	}

	/**
	 *  Sets a new value to the mstrCompanyCode property.
	 *	@param value New value for mstrCompanyCode property.
	 *  @see #getMstrCompanyCode
	 */
	public void setMstrCompanyCode(String value)
	{
		this.mstrCompanyCode = value;
	}

	/**
	 *  Returns the current value of the mstrCompanyCode property.
#renderdoc($columnData)
	 *	@return The value of the mstrCompanyCode property.
	 *  @see #setMstrCompanyCode
	 */
	public String getMstrCompanyCode()
	{
		return this.mstrCompanyCode;
	}	
	
	/**
	 *  Sets a new value to the mstrAgentId property.
	 *	@param value New value for mstrAgentId property.
	 *  @see #getMstrAgentId
	 */
	public void setMstrAgentId(String value)
	{
		this.mstrAgentId = value;
	}

	/**
	 *  Returns the current value of the mstrAgentId property.
#renderdoc($columnData)
	 *	@return The value of the mstrAgentId property.
	 *  @see #setMstrAgentId
	 */
	public String getMstrAgentId()
	{
		return this.mstrAgentId;
	}	
	
	/**
	 *  Sets a new value to the stateCode property.
	 *	@param value New value for stateCode property.
	 *  @see #getStateCode
	 */
	public void setStateCode(String value)
	{
		this.stateCode = value;
	}

	/**
	 *  Returns the current value of the stateCode property.
#renderdoc($columnData)
	 *	@return The value of the stateCode property.
	 *  @see #setStateCode
	 */
	public String getStateCode()
	{
		return this.stateCode;
	}	
	
	/**
	 *  Sets a new value to the productTraining property.
	 *	@param value New value for productTraining property.
	 *  @see #getProductTraining
	 */
	public void setProductTraining(String value)
	{
		this.productTraining = value;
	}

	/**
	 *  Returns the current value of the productTraining property.
#renderdoc($columnData)
	 *	@return The value of the productTraining property.
	 *  @see #setProductTraining
	 */
	public String getProductTraining()
	{
		return this.productTraining;
	}	
	
	/**
	 *  Sets a new value to the ceuEffectiveDt property.
	 *	@param value New value for ceuEffectiveDt property.
	 *  @see #getCeuEffectiveDt
	 */
	public void setCeuEffectiveDt(Date value)
	{
		this.ceuEffectiveDt = value;
	}

	/**
	 *  Returns the current value of the ceuEffectiveDt property.
#renderdoc($columnData)
	 *	@return The value of the ceuEffectiveDt property.
	 *  @see #setCeuEffectiveDt
	 */
	public Date getCeuEffectiveDt()
	{
		return this.ceuEffectiveDt;
	}	
	
	/**
	 *  Sets a new value to the ceuExpirationDt property.
	 *	@param value New value for ceuExpirationDt property.
	 *  @see #getCeuExpirationDt
	 */
	public void setCeuExpirationDt(Date value)
	{
		this.ceuExpirationDt = value;
	}

	/**
	 *  Returns the current value of the ceuExpirationDt property.
#renderdoc($columnData)
	 *	@return The value of the ceuExpirationDt property.
	 *  @see #setCeuExpirationDt
	 */
	public Date getCeuExpirationDt()
	{
		return this.ceuExpirationDt;
	}	
	
	/**
	 *  Sets a new value to the courseHours property.
	 *	@param value New value for courseHours property.
	 *  @see #getCourseHours
	 */
	public void setCourseHours(Integer value)
	{
		this.courseHours = value;
	}

	/**
	 *  Returns the current value of the courseHours property.
#renderdoc($columnData)
	 *	@return The value of the courseHours property.
	 *  @see #setCourseHours
	 */
	public Integer getCourseHours()
	{
		return this.courseHours;
	}	
	
	/**
	 *  Sets a new value to the lastChangeOper property.
	 *	@param value New value for lastChangeOper property.
	 *  @see #getLastChangeOper
	 */
	public void setLastChangeOper(String value)
	{
		this.lastChangeOper = value;
	}

	/**
	 *  Returns the current value of the lastChangeOper property.
#renderdoc($columnData)
	 *	@return The value of the lastChangeOper property.
	 *  @see #setLastChangeOper
	 */
	public String getLastChangeOper()
	{
		return this.lastChangeOper;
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
	
	/**
	 *  Sets a new value to the userArea property.
	 *	@param value New value for userArea property.
	 *  @see #getUserArea
	 */
	public void setUserArea(String value)
	{
		this.userArea = value;
	}

	/**
	 *  Returns the current value of the userArea property.
#renderdoc($columnData)
	 *	@return The value of the userArea property.
	 *  @see #setUserArea
	 */
	public String getUserArea()
	{
		return this.userArea;
	}	
	
	/**
	 *  Sets a new value to the timeStamp property.
	 *	@param value New value for timeStamp property.
	 *  @see #getTimeStamp
	 */
	public void setTimeStamp(Timestamp value)
	{
		this.timeStamp = value;
	}

	/**
	 *  Returns the current value of the timeStamp property.
#renderdoc($columnData)
	 *	@return The value of the timeStamp property.
	 *  @see #setTimeStamp
	 */
	public Timestamp getTimeStamp()
	{
		return this.timeStamp;
	}	
	public String getAgentId() {
		return agentId;
	}

	public void setAgentId(String agentId) {
		this.agentId = agentId;
	}

	public String getAgentName() {
		return agentName;
	}

	public void setAgentName(String agentName) {
		this.agentName = agentName;
	}

	public String getNationalProdNo() {
		return nationalProdNo;
	}

	public void setNationalProdNo(String nationalProdNo) {
		this.nationalProdNo = nationalProdNo;
	}


	/**
	   Dumps model class to a string.
    **/
    public String toString()
    {
        StringBuffer buf = new StringBuffer();
		buf.append("\nmstrCompanyCode: ");
        buf.append(mstrCompanyCode);
		buf.append("\nmstrAgentId: ");
        buf.append(mstrAgentId);
		buf.append("\nstateCode: ");
        buf.append(stateCode);
		buf.append("\nproductTraining: ");
        buf.append(productTraining);
		buf.append("\nceuEffectiveDt: ");
        buf.append(ceuEffectiveDt);
		buf.append("\nceuExpirationDt: ");
        buf.append(ceuExpirationDt);
		buf.append("\ncourseHours: ");
        buf.append(courseHours);
		buf.append("\nlastChangeOper: ");
        buf.append(lastChangeOper);
		buf.append("\nlastChangeDte: ");
        buf.append(lastChangeDte);
		buf.append("\nuserArea: ");
        buf.append(userArea);
		buf.append("\ntimeStamp: ");
        buf.append(timeStamp);
        buf.append("\nuserId: ");
        buf.append(userId);
        return buf.toString();
    }

	@Override
	public void setUserId(String value) {
		userId = value;
	}

	@Override
	public String getUserId() {
		return userId;
	}
}
