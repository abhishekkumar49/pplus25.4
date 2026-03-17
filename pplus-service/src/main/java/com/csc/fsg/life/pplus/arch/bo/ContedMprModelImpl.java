package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;
import java.util.Date;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/* Modifications: ENH1246, T0199, ENH1220P, ENH1291 */

/**
 * Data transfer class that represents data in the CONTED and MPR tables.
 **/
@Alias("CONTED_MPR")
public class ContedMprModelImpl extends BaseBusinessObject implements
		ContedMprModelExtension, ContedMprModel {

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
	private String agentName;
	private String nationalProdNo;
	private String firstName;
	private String lastName;
	private String corporateName;
	private String sexCode;
	private String payNameCode;
	private Date startCeuExpirationDt;
	private Date endCeuExpirationDt;
	private Date startCeuEffectiveDt;
	private Date endCeuEffectiveDt;
	private Date regSubmitDate;
	private String registrationStatus;
	private Date courCompDate;
	private String page;
	private String mstrAgentIdPagingKey;
	private String stateCodePagingKey;
	private String productTrainingPagingKey;
	private Date ceuEffectiveDtPagingKey;
	
	
	/**
	 * Creates a new ContedModelImpl object.
	 **/
	public ContedMprModelImpl() {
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
	public ContedMprModelImpl(ContedMprModel model)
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
		agentName = model.getAgentName();
		nationalProdNo = model.getNationalProdNo();
		firstName = model.getFirstName();
		lastName = model.getLastName();
		corporateName = model.getCorporateName();
		sexCode = model.getSexCode();
		payNameCode = model.getPayNameCode();
		startCeuExpirationDt = model.getStartCeuExpirationDt();
		endCeuExpirationDt = model.getEndCeuExpirationDt();
		startCeuEffectiveDt = model.getStartCeuEffectiveDt();
		endCeuEffectiveDt = model.getEndCeuEffectiveDt();
		registrationStatus = model.getRegistrationStatus();
		regSubmitDate = model.getRegSubmitDate();
		courCompDate = model.getCourCompDate();
	}

	/**
	 * @return the mstrCompanyCode
	 */
	public String getMstrCompanyCode() {
		return mstrCompanyCode;
	}

	/**
	 * @param mstrCompanyCode the mstrCompanyCode to set
	 */
	public void setMstrCompanyCode(String mstrCompanyCode) {
		this.mstrCompanyCode = mstrCompanyCode;
	}

	/**
	 * @return the mstrAgentId
	 */
	public String getMstrAgentId() {
		return mstrAgentId;
	}

	/**
	 * @param mstrAgentId the mstrAgentId to set
	 */
	public void setMstrAgentId(String mstrAgentId) {
		this.mstrAgentId = mstrAgentId;
	}
	
	/**
	 * @return the stateCode
	 */
	public String getStateCode() {
		return stateCode;
	}

	/**
	 * @param stateCode the stateCode to set
	 */
	public void setStateCode(String stateCode) {
		this.stateCode = stateCode;
	}

	/**
	 * @return the productTraining
	 */
	public String getProductTraining() {
		return productTraining;
	}

	/**
	 * @param productTraining the productTraining to set
	 */
	public void setProductTraining(String productTraining) {
		this.productTraining = productTraining;
	}

	/**
	 * @return the ceuEffectiveDt
	 */
	public Date getCeuEffectiveDt() {
		return ceuEffectiveDt;
	}

	/**
	 * @param ceuEffectiveDt the ceuEffectiveDt to set
	 */
	public void setCeuEffectiveDt(Date ceuEffectiveDt) {
		this.ceuEffectiveDt = ceuEffectiveDt;
	}

	/**
	 * @return the ceuExpirationDt
	 */
	public Date getCeuExpirationDt() {
		return ceuExpirationDt;
	}

	/**
	 * @param ceuExpirationDt the ceuExpirationDt to set
	 */
	public void setCeuExpirationDt(Date ceuExpirationDt) {
		this.ceuExpirationDt = ceuExpirationDt;
	}

	/**
	 * @return the courseHours
	 */
	public Integer getCourseHours() {
		return courseHours;
	}

	/**
	 * @param courseHours the courseHours to set
	 */
	public void setCourseHours(Integer courseHours) {
		this.courseHours = courseHours;
	}

	/**
	 * @return the lastChangeOper
	 */
	public String getLastChangeOper() {
		return lastChangeOper;
	}

	/**
	 * @param lastChangeOper the lastChangeOper to set
	 */
	public void setLastChangeOper(String lastChangeOper) {
		this.lastChangeOper = lastChangeOper;
	}

	/**
	 * @return the lastChangeDte
	 */
	public Date getLastChangeDte() {
		return lastChangeDte;
	}

	/**
	 * @param lastChangeDte the lastChangeDte to set
	 */
	public void setLastChangeDte(Date lastChangeDte) {
		this.lastChangeDte = lastChangeDte;
	}

	/**
	 * @return the userArea
	 */
	public String getUserArea() {
		return userArea;
	}

	/**
	 * @param userArea the userArea to set
	 */
	public void setUserArea(String userArea) {
		this.userArea = userArea;
	}

	/**
	 * @return the timeStamp
	 */
	public Timestamp getTimeStamp() {
		return timeStamp;
	}

	/**
	 * @param timeStamp the timeStamp to set
	 */
	public void setTimeStamp(Timestamp timeStamp) {
		this.timeStamp = timeStamp;
	}

	/**
	 * @return the agentName
	 */
	public String getAgentName() {
		return agentName;
	}

	/**
	 * @param agentName the agentName to set
	 */
	public void setAgentName(String agentName) {
		this.agentName = agentName;
	}

	/**
	 * @return the nationalProdNo
	 */
	public String getNationalProdNo() {
		return nationalProdNo;
	}

	/**
	 * @param nationalProdNo the nationalProdNo to set
	 */
	public void setNationalProdNo(String nationalProdNo) {
		this.nationalProdNo = nationalProdNo;
	}

	/**
	 * @return the firstName
	 */
	public String getFirstName() {
		return firstName;
	}

	/**
	 * @param firstName the firstName to set
	 */
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	/**
	 * @return the lastName
	 */
	public String getLastName() {
		return lastName;
	}

	/**
	 * @param lastName the lastName to set
	 */
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	/**
	 * @return the corporateName
	 */
	public String getCorporateName() {
		return corporateName;
	}

	/**
	 * @param corporateName the corporateName to set
	 */
	public void setCorporateName(String corporateName) {
		this.corporateName = corporateName;
	}

	/**
	 * @return the sexCode
	 */
	public String getSexCode() {
		return sexCode;
	}
	
	/**
	 * @return the payNameCode
	 */
	public String getPayNameCode() {
		return payNameCode;
	}

	/**
	 * @param payNameCode the payNameCode to set
	 */
	public void setPayNameCode(String payNameCode) {
		this.payNameCode = payNameCode;
	}

	/**
	 * @param sexCode the sexCode to set
	 */
	public void setSexCode(String sexCode) {
		this.sexCode = sexCode;
	}

	/**
	 * @return the startCeuExpirationDt
	 */
	public Date getStartCeuExpirationDt() {
		return startCeuExpirationDt;
	}

	/**
	 * @param startCeuExpirationDt the startCeuExpirationDt to set
	 */
	public void setStartCeuExpirationDt(Date startDate) {
		this.startCeuExpirationDt = startDate;
	}

	/**
	 * @return the endCeuExpirationDt
	 */
	public Date getEndCeuExpirationDt() {
		return endCeuExpirationDt;
	}

	/**
	 * @param endCeuExpirationDt the endCeuExpirationDt to set
	 */
	public void setEndCeuExpirationDt(Date endCeuExpirationDt) {
		this.endCeuExpirationDt = endCeuExpirationDt;
	}

	/**
	 * @return the startCeuEffectiveDt
	 */
	public Date getStartCeuEffectiveDt() {
		return startCeuEffectiveDt;
	}

	/**
	 * @param startCeuEffectiveDt the startCeuEffectiveDt to set
	 */
	public void setStartCeuEffectiveDt(Date startCeuEffectiveDt) {
		this.startCeuEffectiveDt = startCeuEffectiveDt;
	}

	/**
	 * @return the endCeuEffectiveDt
	 */
	public Date getEndCeuEffectiveDt() {
		return endCeuEffectiveDt;
	}

	/**
	 * @param endEffDate the endEffDate to set
	 */
	public void setEndCeuEffectiveDt(Date endCeuEffectiveDt) {
		this.endCeuEffectiveDt = endCeuEffectiveDt;
	}
	
	/**
	 * @return the regSubmitDate
	 */
	public Date getRegSubmitDate() {
		return regSubmitDate;
	}

	/**
	 * @param regSubmitDate the regSubmitDate to set
	 */
	public void setRegSubmitDate(Date regSubmitDate) {
		this.regSubmitDate = regSubmitDate;
	}

	/**
	 * @return the registrationStatus
	 */
	public String getRegistrationStatus() {
		return registrationStatus;
	}

	/**
	 * @param registrationStatus the registrationStatus to set
	 */
	public void setRegistrationStatus(String registrationStatus) {
		this.registrationStatus = registrationStatus;
	}

	/**
	 * @return the courCompDate
	 */
	public Date getCourCompDate() {
		return courCompDate;
	}

	/**
	 * @param courCompDate the courCompDate to set
	 */
	public void setCourCompDate(Date courCompDate) {
		this.courCompDate = courCompDate;
	}
	
	/**
	 * @return the page
	 */
	public String getPage() {
		return page;
	}

	/**
	 * @param page the page to set
	 */
	public void setPage(String page) {
		this.page = page;
	}

	/**
	 * @return the mstrAgentId
	 */
	public String getMstrAgentIdPagingKey() {
		return mstrAgentIdPagingKey;
	}

	/**
	 * @param mstrAgentId the mstrAgentId to set
	 */
	public void setMstrAgentIdPagingKey(String mstrAgentId) {
		this.mstrAgentIdPagingKey = mstrAgentId;
	}
	
	/**
	 * @return the stateCode
	 */
	public String getStateCodePagingKey() {
		return stateCodePagingKey;
	}

	/**
	 * @param stateCode the stateCode to set
	 */
	public void setStateCodePagingKey(String stateCode) {
		this.stateCodePagingKey = stateCode;
	}

	/**
	 * @return the productTraining
	 */
	public String getProductTrainingPagingKey() {
		return productTrainingPagingKey;
	}

	/**
	 * @param productTraining the productTraining to set
	 */
	public void setProductTrainingPagingKey(String productTraining) {
		this.productTrainingPagingKey = productTraining;
	}

	/**
	 * @return the ceuEffectiveDt
	 */
	public Date getCeuEffectiveDtPagingKey() {
		return ceuEffectiveDtPagingKey;
	}

	/**
	 * @param ceuEffectiveDt the ceuEffectiveDt to set
	 */
	public void setCeuEffectiveDtPagingKey(Date ceuEffectiveDt) {
		this.ceuEffectiveDtPagingKey = ceuEffectiveDt;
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
        buf.append("\nlastName: ");
        buf.append(lastName);
		buf.append("\nfirstName: ");
        buf.append(firstName);
		buf.append("\nsexCode: ");
        buf.append(sexCode);
		buf.append("\ncorporateName: ");
        buf.append(corporateName);
		buf.append("\nnationalProdNo: ");
        buf.append(nationalProdNo);
        buf.append("\npayNameCode: ");
        buf.append(payNameCode);
        buf.append("\npage: ");
        buf.append(page);
        return buf.toString();
    }
}
