package com.csc.fsg.life.webapp.pplus.policy;

import java.util.*;
import java.text.DecimalFormat;
import jakarta.faces.component.*;
import jakarta.faces.component.html.*;
import jakarta.faces.event.*;
import jakarta.faces.event.ActionEvent;
import jakarta.faces.model.*;

// logging
import org.apache.commons.logging.Log; 
import org.apache.commons.logging.LogFactory;

// security
import com.csc.fsg.life.security.authorization.permissions.*;
import com.csc.fsg.life.security.authorization.resourceidentity.*;
import com.csc.fsg.life.webapp.security.authorization.AuthorizationLevel;

// utilities
import com.csc.fsg.life.webapp.util.SelectHelper;
import com.csc.fsg.life.webapp.util.SortHelper;
import com.csc.fsg.life.webapp.util.LifeInitBean;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.CustomHtmlDataTable;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.avm.AllowableValuesHelper;
import com.csc.fsg.life.webapp.pplus.common.*;

// business objects
import com.csc.fsg.life.pplus.arch.bo.PcrModel;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;




/**
 * Basic backing bean for the PolicyDepositQT event.
 */
@SuppressWarnings("unused")
public class PolicyDepositQTBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "PolicyDepositQT";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY";
	
	/** PolicyCommission Business Object. */
	protected PolicyCommission policyCommission;
	
	/** PcrModel Business Object. */
	protected PcrModel pcrModel;
	
	/** Presentation only field for property policyEffectiveDate. */
	protected Date policyEffectiveDate;

	
	/** Presentation only field for property policyStatus. */
	protected String policyStatus;

	
	/** Presentation only field for property policyIssueDate. */
	protected Date policyIssueDate;

	
	/** Presentation only field for property policyDuration. */
	protected String policyDuration;

	
	/** Presentation only field for property applicationSignedDate. */
	protected String applicationSignedDate;

	
	/** Presentation only field for property issueAge. */
	protected String issueAge;

	
	/** Presentation only field for property paidToDate. */
	protected Date paidToDate;

	
	/** Presentation only field for property faceAmount. */
	protected Double faceAmount;

	
	/** Presentation only field for property modalPremium. */
	protected Double modalPremium;

	
	/** Presentation only field for property regularPremiums. */
	protected Double regularPremiums;

	
	/** Presentation only field for property renewRegPremium. */
	protected Double renewRegPremium;

	
	/** Presentation only field for property dumpInPremiums. */
	protected Double dumpInPremiums;

	
	/** Presentation only field for property renewDumpinPrem. */
	protected Double renewDumpinPrem;

	
	/** Presentation only field for property firstYrCommTotal. */
	protected Double firstYrCommTotal;

	
	/** Presentation only field for property renewCommTotal. */
	protected Double renewCommTotal;

	
	/** Presentation only field for property cat1Prem. */
	protected Double cat1Prem;

	
	/** Presentation only field for property renewCat1Prem. */
	protected Double renewCat1Prem;

	
	/** Presentation only field for property cat2Prem. */
	protected Double cat2Prem;

	
	/** Presentation only field for property renewCat2Prem. */
	protected Double renewCat2Prem;

	
	/** Presentation only field for property cat3Prem. */
	protected Double cat3Prem;

	
	/** Presentation only field for property renewCat3Prem. */
	protected Double renewCat3Prem;

	
	/** Presentation only field for property catPremTotal. */
	protected Double catPremTotal;

	
	/** Presentation only field for property renewCatPremTotal. */
	protected Double renewCatPremTotal;

	
	/** Presentation only field for property nonCommPrem. */
	protected Double nonCommPrem;

	
	/** Presentation only field for property renNonCommPrem. */
	protected Double renNonCommPrem;

	
	/** Presentation only field for property coiBasis. */
	protected Double coiBasis;

	

	/**
	 * Lifecycle method used to initialize any beans prior to page load.
	 * @throws BusinessException If there is an exception during initialization.
	 */
	@Override
	public void init() throws BusinessException
	{
		if (isInitialized())
			return;

		super.init();
		submitAuthority = checkAuthority();
		
		policyCommission = (PolicyCommission)initObject(policyCommission, PolicyCommission.class);
		pcrModel = (PcrModel)initObject(pcrModel, PcrModel.class);

		setInitialized(true);	
	}

	/**
	 * This method is used to indicate that the page is displayed 
	 * in a quick view tab.
	 * 
	 * @return A flag indicating that the page supported by this  
	 *         backing bean is rendered in a quick view tab.
	 */
	@Override
	protected boolean isQuickView()
	{
		return true;
	}


	/**
	 * Returns the PolicyCommission business object.
	 * @return the PolicyCommission business object.
	 * @see #setPolicyCommission
	 */
	public PolicyCommission getPolicyCommission() {
		return policyCommission;
	}
	
	/**
	 * Sets the PolicyCommission business object.
	 * @param policyCommission the new value for the PolicyCommission business object.
	 * @see #getPolicyCommission
	 */
	public void setPolicyCommission(PolicyCommission policyCommission) {
		this.policyCommission = policyCommission;
	}

	/**
	 * Returns the PcrModel business object.
	 * @return the PcrModel business object.
	 * @see #setPcrModel
	 */
	public PcrModel getPcrModel() {
		return pcrModel;
	}
	
	/**
	 * Sets the PcrModel business object.
	 * @param pcrModel the new value for the PcrModel business object.
	 * @see #getPcrModel
	 */
	public void setPcrModel(PcrModel pcrModel) {
		this.pcrModel = pcrModel;
	}

	/**
	 * Returns the PolicyEffectiveDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PolicyEffectiveDate presentation only field.
	 * @see #setPolicyEffectiveDate
	 */
	public Date getPolicyEffectiveDate()
	{
		return policyEffectiveDate;
	}
		
	/**
	 * Sets the PolicyEffectiveDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PolicyEffectiveDate presentation only field.
	 * @see #getPolicyEffectiveDate
	 */
	public void setPolicyEffectiveDate(Date value) {
		policyEffectiveDate = value;
	}

	/**
	 * Returns the PolicyStatus presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PolicyStatus presentation only field.
	 * @see #setPolicyStatus
	 */
	public String getPolicyStatus()
	{
		return policyStatus;
	}
		
	/**
	 * Sets the PolicyStatus presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PolicyStatus presentation only field.
	 * @see #getPolicyStatus
	 */
	public void setPolicyStatus(String value) {
		policyStatus = value;
	}

	/**
	 * Returns the PolicyIssueDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PolicyIssueDate presentation only field.
	 * @see #setPolicyIssueDate
	 */
	public Date getPolicyIssueDate()
	{
		return policyIssueDate;
	}
		
	/**
	 * Sets the PolicyIssueDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PolicyIssueDate presentation only field.
	 * @see #getPolicyIssueDate
	 */
	public void setPolicyIssueDate(Date value) {
		policyIssueDate = value;
	}

	/**
	 * Returns the PolicyDuration presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PolicyDuration presentation only field.
	 * @see #setPolicyDuration
	 */
	public String getPolicyDuration()
	{
		return policyDuration;
	}
		
	/**
	 * Sets the PolicyDuration presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PolicyDuration presentation only field.
	 * @see #getPolicyDuration
	 */
	public void setPolicyDuration(String value) {
		policyDuration = value;
	}

	/**
	 * Returns the ApplicationSignedDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ApplicationSignedDate presentation only field.
	 * @see #setApplicationSignedDate
	 */
	public String getApplicationSignedDate()
	{
		return applicationSignedDate;
	}
		
	/**
	 * Sets the ApplicationSignedDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ApplicationSignedDate presentation only field.
	 * @see #getApplicationSignedDate
	 */
	public void setApplicationSignedDate(String value) {
		applicationSignedDate = value;
	}

	/**
	 * Returns the IssueAge presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IssueAge presentation only field.
	 * @see #setIssueAge
	 */
	public String getIssueAge()
	{
		return issueAge;
	}
		
	/**
	 * Sets the IssueAge presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IssueAge presentation only field.
	 * @see #getIssueAge
	 */
	public void setIssueAge(String value) {
		issueAge = value;
	}

	/**
	 * Returns the PaidToDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PaidToDate presentation only field.
	 * @see #setPaidToDate
	 */
	public Date getPaidToDate()
	{
		return paidToDate;
	}
		
	/**
	 * Sets the PaidToDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PaidToDate presentation only field.
	 * @see #getPaidToDate
	 */
	public void setPaidToDate(Date value) {
		paidToDate = value;
	}

	/**
	 * Returns the FaceAmount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FaceAmount presentation only field.
	 * @see #setFaceAmount
	 */
	public Double getFaceAmount()
	{
		return faceAmount;
	}
		
	/**
	 * Sets the FaceAmount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FaceAmount presentation only field.
	 * @see #getFaceAmount
	 */
	public void setFaceAmount(Double value) {
		faceAmount = value;
	}

	/**
	 * Returns the ModalPremium presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ModalPremium presentation only field.
	 * @see #setModalPremium
	 */
	public Double getModalPremium()
	{
		return modalPremium;
	}
		
	/**
	 * Sets the ModalPremium presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ModalPremium presentation only field.
	 * @see #getModalPremium
	 */
	public void setModalPremium(Double value) {
		modalPremium = value;
	}

	/**
	 * Returns the RegularPremiums presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RegularPremiums presentation only field.
	 * @see #setRegularPremiums
	 */
	public Double getRegularPremiums()
	{
		return regularPremiums;
	}
		
	/**
	 * Sets the RegularPremiums presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RegularPremiums presentation only field.
	 * @see #getRegularPremiums
	 */
	public void setRegularPremiums(Double value) {
		regularPremiums = value;
	}

	/**
	 * Returns the RenewRegPremium presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RenewRegPremium presentation only field.
	 * @see #setRenewRegPremium
	 */
	public Double getRenewRegPremium()
	{
		return renewRegPremium;
	}
		
	/**
	 * Sets the RenewRegPremium presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RenewRegPremium presentation only field.
	 * @see #getRenewRegPremium
	 */
	public void setRenewRegPremium(Double value) {
		renewRegPremium = value;
	}

	/**
	 * Returns the DumpInPremiums presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DumpInPremiums presentation only field.
	 * @see #setDumpInPremiums
	 */
	public Double getDumpInPremiums()
	{
		return dumpInPremiums;
	}
		
	/**
	 * Sets the DumpInPremiums presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DumpInPremiums presentation only field.
	 * @see #getDumpInPremiums
	 */
	public void setDumpInPremiums(Double value) {
		dumpInPremiums = value;
	}

	/**
	 * Returns the RenewDumpinPrem presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RenewDumpinPrem presentation only field.
	 * @see #setRenewDumpinPrem
	 */
	public Double getRenewDumpinPrem()
	{
		return renewDumpinPrem;
	}
		
	/**
	 * Sets the RenewDumpinPrem presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RenewDumpinPrem presentation only field.
	 * @see #getRenewDumpinPrem
	 */
	public void setRenewDumpinPrem(Double value) {
		renewDumpinPrem = value;
	}

	/**
	 * Returns the FirstYrCommTotal presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FirstYrCommTotal presentation only field.
	 * @see #setFirstYrCommTotal
	 */
	public Double getFirstYrCommTotal()
	{
		return firstYrCommTotal;
	}
		
	/**
	 * Sets the FirstYrCommTotal presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FirstYrCommTotal presentation only field.
	 * @see #getFirstYrCommTotal
	 */
	public void setFirstYrCommTotal(Double value) {
		firstYrCommTotal = value;
	}

	/**
	 * Returns the RenewCommTotal presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RenewCommTotal presentation only field.
	 * @see #setRenewCommTotal
	 */
	public Double getRenewCommTotal()
	{
		return renewCommTotal;
	}
		
	/**
	 * Sets the RenewCommTotal presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RenewCommTotal presentation only field.
	 * @see #getRenewCommTotal
	 */
	public void setRenewCommTotal(Double value) {
		renewCommTotal = value;
	}

	/**
	 * Returns the Cat1Prem presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Cat1Prem presentation only field.
	 * @see #setCat1Prem
	 */
	public Double getCat1Prem()
	{
		return cat1Prem;
	}
		
	/**
	 * Sets the Cat1Prem presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Cat1Prem presentation only field.
	 * @see #getCat1Prem
	 */
	public void setCat1Prem(Double value) {
		cat1Prem = value;
	}

	/**
	 * Returns the RenewCat1Prem presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RenewCat1Prem presentation only field.
	 * @see #setRenewCat1Prem
	 */
	public Double getRenewCat1Prem()
	{
		return renewCat1Prem;
	}
		
	/**
	 * Sets the RenewCat1Prem presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RenewCat1Prem presentation only field.
	 * @see #getRenewCat1Prem
	 */
	public void setRenewCat1Prem(Double value) {
		renewCat1Prem = value;
	}

	/**
	 * Returns the Cat2Prem presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Cat2Prem presentation only field.
	 * @see #setCat2Prem
	 */
	public Double getCat2Prem()
	{
		return cat2Prem;
	}
		
	/**
	 * Sets the Cat2Prem presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Cat2Prem presentation only field.
	 * @see #getCat2Prem
	 */
	public void setCat2Prem(Double value) {
		cat2Prem = value;
	}

	/**
	 * Returns the RenewCat2Prem presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RenewCat2Prem presentation only field.
	 * @see #setRenewCat2Prem
	 */
	public Double getRenewCat2Prem()
	{
		return renewCat2Prem;
	}
		
	/**
	 * Sets the RenewCat2Prem presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RenewCat2Prem presentation only field.
	 * @see #getRenewCat2Prem
	 */
	public void setRenewCat2Prem(Double value) {
		renewCat2Prem = value;
	}

	/**
	 * Returns the Cat3Prem presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Cat3Prem presentation only field.
	 * @see #setCat3Prem
	 */
	public Double getCat3Prem()
	{
		return cat3Prem;
	}
		
	/**
	 * Sets the Cat3Prem presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Cat3Prem presentation only field.
	 * @see #getCat3Prem
	 */
	public void setCat3Prem(Double value) {
		cat3Prem = value;
	}

	/**
	 * Returns the RenewCat3Prem presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RenewCat3Prem presentation only field.
	 * @see #setRenewCat3Prem
	 */
	public Double getRenewCat3Prem()
	{
		return renewCat3Prem;
	}
		
	/**
	 * Sets the RenewCat3Prem presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RenewCat3Prem presentation only field.
	 * @see #getRenewCat3Prem
	 */
	public void setRenewCat3Prem(Double value) {
		renewCat3Prem = value;
	}

	/**
	 * Returns the CatPremTotal presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CatPremTotal presentation only field.
	 * @see #setCatPremTotal
	 */
	public Double getCatPremTotal()
	{
		return catPremTotal;
	}
		
	/**
	 * Sets the CatPremTotal presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CatPremTotal presentation only field.
	 * @see #getCatPremTotal
	 */
	public void setCatPremTotal(Double value) {
		catPremTotal = value;
	}

	/**
	 * Returns the RenewCatPremTotal presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RenewCatPremTotal presentation only field.
	 * @see #setRenewCatPremTotal
	 */
	public Double getRenewCatPremTotal()
	{
		return renewCatPremTotal;
	}
		
	/**
	 * Sets the RenewCatPremTotal presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RenewCatPremTotal presentation only field.
	 * @see #getRenewCatPremTotal
	 */
	public void setRenewCatPremTotal(Double value) {
		renewCatPremTotal = value;
	}

	/**
	 * Returns the NonCommPrem presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NonCommPrem presentation only field.
	 * @see #setNonCommPrem
	 */
	public Double getNonCommPrem()
	{
		return nonCommPrem;
	}
		
	/**
	 * Sets the NonCommPrem presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NonCommPrem presentation only field.
	 * @see #getNonCommPrem
	 */
	public void setNonCommPrem(Double value) {
		nonCommPrem = value;
	}

	/**
	 * Returns the RenNonCommPrem presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RenNonCommPrem presentation only field.
	 * @see #setRenNonCommPrem
	 */
	public Double getRenNonCommPrem()
	{
		return renNonCommPrem;
	}
		
	/**
	 * Sets the RenNonCommPrem presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RenNonCommPrem presentation only field.
	 * @see #getRenNonCommPrem
	 */
	public void setRenNonCommPrem(Double value) {
		renNonCommPrem = value;
	}

	/**
	 * Returns the CoiBasis presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CoiBasis presentation only field.
	 * @see #setCoiBasis
	 */
	public Double getCoiBasis()
	{
		return coiBasis;
	}
		
	/**
	 * Sets the CoiBasis presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CoiBasis presentation only field.
	 * @see #getCoiBasis
	 */
	public void setCoiBasis(Double value) {
		coiBasis = value;
	}



	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the submit button is rendered.
	 * @return true unless the page has been successfully submitted.
	 */
	public boolean isSubmitRendered() {	return !isSuccessful(); }

	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the delete button is rendered.
	 * @return true unless the page has been successfully submitted.
	 */
	public boolean isDeleteRendered() {	return !isSuccessful(); }
	
    

    /**
	 * Returns Use Case ID used for security for this use case.
	 * @return Use Case ID used for security for this use case.
	 */
	@Override
	public String getUseCaseId() {
		return USE_CASE_ID;
	}

    /**
	 * Returns the business event type for this event.
	 * @return the business event type for this event.
	 */
	@Override
	public String getBusinessEventType() {
		return BUSINESS_EVENT_TYPE;
	}
	
}