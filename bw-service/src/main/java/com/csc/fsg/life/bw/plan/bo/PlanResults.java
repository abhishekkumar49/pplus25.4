/*Modifications: T0180*/
package com.csc.fsg.life.bw.plan.bo;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;

import com.csc.fsg.life.common.util.DateHelper;

@XmlRootElement
public class PlanResults implements java.io.Serializable {

	private List<PlanResult> planResult;
	private List<TimePeriod> timePeriod;
	private String returnNotestatus;
	private Note returnNote;

	// Fields Added for Plan Construction Pages
	private String accountNumber;
	private String outputTrx;
	private String historyDate;
	private String planOid;
	private String planTypeValue;
	private String planID;
	private String planName;
	private String batchInd;
	private String bypassInd;
	private String reverseSearch;
	private String effectiveDate;
	private String endDate;
	private String planStatus;
	private String error_message;
	private String flowInd;	
	
	private List<PlanType> planTypes;	
	private List<PlanBatchType> batchTypes;	
	private List<String> historyDateList;
	private PlanResultsTiming returnTiming;
	
	private List<PlanOutputTrxList> planOutputTrxList;
	private Date planStartDate;
	private Date planEndDate;
	private boolean flowBasedPlan;
	private boolean planReverseSearch;	

	private Constraints constraints;

	private String formula;
	private String formulaOid;
	private String formulaDisplay;
	private String moreIndicator;

	private SimpleDateFormat decoratedFormat = new SimpleDateFormat(
			"MM/dd/yyyy");

	/**
	 * @return the planResult
	 */
	public List<PlanResult> getPlanResult() {
		return planResult;
	}

	/**
	 * @param planResult
	 *            the planResult to set
	 */	
	@XmlElement(name = "PlanResult")
	public void setPlanResult(List<PlanResult> planResult) {
		this.planResult = planResult;
	}


    /**
     * Sets the planResult value for this PlanResults.
     * 
     * @param planResult
     */
    public void setPlanResult(int i, PlanResult _value) {
        this.planResult.set(i, _value) ;
    }
    
    /**
     * Gets the planResult value for this PlanResults.
     * 
     * @return planResult
     */
    public PlanResult getPlanResult(int i) {
        return this.planResult.get(i);
    }
	
	/**
	 * @return the timePeriod
	 */
	public List<TimePeriod> getTimePeriod() {
		return timePeriod;
	}

	/**
	 * @param timePeriod
	 *            the timePeriod to set
	 */	
	@XmlElement(name = "TimePeriod")
	public void setTimePeriod(List<TimePeriod> timePeriod) {
		this.timePeriod = timePeriod;
	}

	/**
	 * Gets the returnNotestatus value for this PlanResults.
	 * 
	 * @return returnNotestatus
	 */
	public String getReturnNotestatus() {
		return returnNotestatus;
	}

	/**
	 * Sets the returnNotestatus value for this PlanResults.
	 * 
	 * @param returnNotestatus
	 */
	@XmlElement(name = "notestatus")
	public void setReturnNotestatus(String returnNotestatus) {
		this.returnNotestatus = returnNotestatus;
	}

	/**
	 * Gets the Note value for this PlanResults.
	 * 
	 * @return Note
	 */
	public Note getReturnNote() {
		return returnNote;
	}

	/**
	 * Sets the returnNote value for this PlanResults.
	 * 
	 * @param returnNote
	 */
	@XmlElement(name = "Note")
	public void setReturnNote(Note returnNote) {
		this.returnNote = returnNote;
	}

	/**
	 * Gets the planTypes value for this PlanResults.
	 * 
	 * @return planTypes
	 */
	public List<PlanType> getPlanTypes() {
		return planTypes;
	}

	/**
	 * Sets the planTypes value for this PlanResults.
	 * 
	 * @param planTypes
	 */	
	@XmlElementWrapper(name = "PlanTypes")
	@XmlElement(name = "PlanType")
	public void setPlanTypes(List<PlanType> planTypes) {
		this.planTypes = planTypes;
	}

	/**
	 * Gets the planTypeValue value for this PlanResults.
	 * 
	 * @return planTypeValue
	 */
	public String getPlanTypeValue() {
		return planTypeValue;
	}

	/**
	 * Sets the planTypeValue value for this PlanResults.
	 * 
	 * @param planTypeValue
	 */
	@XmlElement(name = "planTypeValue")
	public void setPlanTypeValue(String planTypeValue) {
		this.planTypeValue = planTypeValue;
	}

	/**
	 * Gets the planID value for this PlanResults.
	 * 
	 * @return planID
	 */
	public String getPlanID() {
		return planID;
	}

	/**
	 * Sets the planID value for this PlanResults.
	 * 
	 * @param planID
	 */
	@XmlElement
	public void setPlanID(String planID) {
		this.planID = planID;
	}

	/**
	 * Gets the planName value for this PlanResults.
	 * 
	 * @return planName
	 */
	public String getPlanName() {
		return planName;
	}

	/**
	 * Sets the planName value for this PlanResults.
	 * 
	 * @param planName
	 */
	@XmlElement
	public void setPlanName(String planName) {
		this.planName = planName;
	}

	/**
	 * Gets the batchInd value for this PlanResults.
	 * 
	 * @return batchInd
	 */
	public String getBatchInd() {
		return batchInd;
	}

	/**
	 * Sets the batchInd value for this PlanResults.
	 * 
	 * @param batchInd
	 */
	@XmlElement
	public void setBatchInd(String batchInd) {
		this.batchInd = batchInd;
	}

	/**
	 * Gets the batchTypes value for this PlanResults.
	 * 
	 * @return batchTypes
	 */
	public List<PlanBatchType> getBatchTypes() {
		return batchTypes;
	}

	/**
	 * Sets the batchTypes value for this PlanResults.
	 * 
	 * @param batchTypes
	 */
	@XmlElementWrapper(name = "BatchTypes")
	@XmlElement(name = "BatchType")
	public void setBatchTypes(List<PlanBatchType> batchTypes) {
		this.batchTypes = batchTypes;
	}

	/**
	 * Gets the bypassInd value for this PlanResults.
	 * 
	 * @return bypassInd
	 */
	public String getBypassInd() {
		return bypassInd;
	}

	/**
	 * Sets the bypassInd value for this PlanResults.
	 * 
	 * @param bypassInd
	 */
	public void setBypassInd(String bypassInd) {
		this.bypassInd = bypassInd;
	}

	/**
	 * Gets the reverseSearch value for this PlanResults.
	 * 
	 * @return reverseSearch
	 */
	public String getReverseSearch() {
		return reverseSearch;
	}

	/**
	 * Sets the reverseSearch value for this PlanResults.
	 * 
	 * @param reverseSearch
	 */
	public void setReverseSearch(String reverseSearch) {
		this.reverseSearch = reverseSearch;
	}

	/**
	 * Gets the effectiveDate value for this PlanResults.
	 * 
	 * @return effectiveDate
	 */
	public String getEffectiveDate() {
		if (effectiveDate != null)
			effectiveDate = decoratedFormat.format(DateHelper
					.parseDate(effectiveDate));
		return effectiveDate;
	}

	/**
	 * Sets the effectiveDate value for this PlanResults.
	 * 
	 * @param effectiveDate
	 */
	public void setEffectiveDate(String effectiveDate) {
		this.effectiveDate = effectiveDate;
	}

	/**
	 * Gets the endDate value for this PlanResults.
	 * 
	 * @return endDate
	 */
	public String getEndDate() {
		return endDate;
	}

	/**
	 * Sets the endDate value for this PlanResults.
	 * 
	 * @param endDate
	 */
	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}

	/**
	 * Gets the historyDateList value for this PlanResults.
	 * 
	 * @return historyDateList
	 */
	public List<String> getHistoryDateList() {
		return historyDateList;
	}

	/**
	 * Sets the historyDateList value for this PlanResults.
	 * 
	 * @param historyDateList
	 */
	@XmlElementWrapper(name = "HistoryDateList")
	@XmlElement(name = "historyDate")
	public void setHistoryDateList(List<String> historyDateList) {
		this.historyDateList = historyDateList;
	}

	/**
	 * Gets the returnTiming value for this PlanResults.
	 * 
	 * @return returnTiming
	 */
	public PlanResultsTiming getReturnTiming() {
		return returnTiming;
	}

	/**
	 * Sets the returnTiming value for this PlanResults.
	 * 
	 * @param returnTiming
	 */
	@XmlElement(name = "ReturnTiming")
	public void setReturnTiming(PlanResultsTiming returnTiming) {
		this.returnTiming = returnTiming;
	}

	/**
	 * Gets the planStatus value for this PlanResults.
	 * 
	 * @return planStatus
	 */
	public String getPlanStatus() {
		return planStatus;
	}

	/**
	 * Sets the planStatus value for this PlanResults.
	 * 
	 * @param planStatus
	 */
	public void setPlanStatus(String planStatus) {
		this.planStatus = planStatus;
	}

	/**
	 * Sets the outputTrxList value for this PlanResults.
	 * 
	 * @param outputTrxList
	 */
	@XmlElementWrapper(name = "OutputTrxList")
	@XmlElement(name = "OutputTrx")
	public void setPlanOutputTrxList(List<PlanOutputTrxList> planOutputTrxList) {
		this.planOutputTrxList = planOutputTrxList;
	}

	/**
	 * Gets the outputTrxList value for this PlanResults.
	 * 
	 * @return outputTrxList
	 */
	public List<PlanOutputTrxList> getPlanOutputTrxList() {		
		return planOutputTrxList;
	}	

	/**
	 * Gets the flowInd value for this PlanResults.
	 * 
	 * @return flowInd
	 */
	public String getFlowInd() {
		return flowInd;
	}

	/**
	 * Sets the flowInd value for this PlanResults.
	 * 
	 * @param flowInd
	 */
	public void setFlowInd(String flowInd) {
		this.flowInd = flowInd;
	}

	/**
	 * Gets the error_message value for this PlanResults.
	 * 
	 * @return error_message
	 */
	public String getError_message() {
		return error_message;
	}

	/**
	 * Sets the error_message value for this PlanResults.
	 * 
	 * @param error_message
	 */
	public void setError_message(String error_message) {
		this.error_message = error_message;
	}

	/**
	 * Gets the flowBasedPlan value for this PlanResults.
	 * 
	 * @return flowBasedPlan
	 */
	public boolean isFlowBasedPlan() {
		return flowBasedPlan;
	}

	/**
	 * Sets the flowBasedPlan value for this PlanResults.
	 * 
	 * @param flowBasedPlan
	 */
	@XmlTransient
	public void setFlowBasedPlan(boolean flowBasedPlan) {
		this.flowBasedPlan = flowBasedPlan;
	}

	/**
	 * Gets the planReverseSearch value for this PlanResults.
	 * 
	 * @return planReverseSearch
	 */
	public boolean isPlanReverseSearch() {
		return planReverseSearch;
	}

	/**
	 * Sets the planReverseSearch value for this PlanResults.
	 * 
	 * @param planReverseSearch
	 */
	@XmlTransient
	public void setPlanReverseSearch(boolean planReverseSearch) {
		this.planReverseSearch = planReverseSearch;
	}

	/**
	 * Gets the planStartDate value for this PlanResults.
	 * 
	 * @return planStartDate
	 */

	public Date getPlanStartDate() {
		return planStartDate;
	}

	/**
	 * Sets the planStartDate value for this PlanResults.
	 * 
	 * @param planStartDate
	 */
	public void setPlanStartDate(Date planStartDate) {
		this.planStartDate = planStartDate;
	}

	/**
	 * Gets the planEndDate value for this PlanResults.
	 * 
	 * @return planEndDate
	 */
	public Date getPlanEndDate() {
		return planEndDate;
	}

	/**
	 * Sets the planEndDate value for this PlanResults.
	 * 
	 * @param planEndDate
	 */
	public void setPlanEndDate(Date planEndDate) {
		this.planEndDate = planEndDate;
	}

	/**
	 * @return the accountNumber
	 */
	public String getAccountNumber() {
		return accountNumber;
	}

	/**
	 * @param accountNumber
	 *            the accountNumber to set
	 */
	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	/**
	 * @return the outputTrx
	 */
	public String getOutputTrx() {
		return outputTrx;
	}

	/**
	 * @param outputTrx
	 *            the outputTrx to set
	 */
	public void setOutputTrx(String outputTrx) {
		this.outputTrx = outputTrx;
	}

	/**
	 * @return the historyDate
	 */
	public String getHistoryDate() {
		return historyDate;
	}

	/**
	 * @param historyDate
	 *            the historyDate to set
	 */
	public void setHistoryDate(String historyDate) {
		this.historyDate = historyDate;
	}

	/**
	 * @param planOid
	 *            the planOid to set
	 */
	@XmlElement
	public void setPlanOid(String planOid) {
		this.planOid = planOid;
	}

	/**
	 * @return the planOid
	 */
	public String getPlanOid() {
		return planOid;
	}

	/**
	 * Gets the constraints value for this PlanResponse.
	 * 
	 * @return constraints
	 */
	public Constraints getConstraints() {
		return constraints;
	}

	/**
	 * Sets the constraints value for this PlanResponse.
	 * 
	 * @param constraints
	 */
	@XmlElement(name = "ReturnConstraints")
	public void setConstraints(Constraints constraints) {
		this.constraints = constraints;
	}

	/**
	 * @return the formula
	 */
	public String getFormula() {
		return formula;
	}

	/**
	 * @param formula
	 *            the formula to set
	 */
	public void setFormula(String formula) {
		this.formula = formula;
	}

	/**
	 * @return the formulaOid
	 */
	public String getFormulaOid() {
		return formulaOid;
	}

	/**
	 * @param formulaOid
	 *            the formulaOid to set
	 */
	public void setFormulaOid(String formulaOid) {
		this.formulaOid = formulaOid;
	}

	/**
	 * @return the formulaDisplay
	 */
	public String getFormulaDisplay() {
		return formulaDisplay;
	}

	/**
	 * @param formulaDisplay
	 *            the formulaDisplay to set
	 */
	public void setFormulaDisplay(String formulaDisplay) {
		this.formulaDisplay = formulaDisplay;
	}

	/**
	 * Gets the moreIndicator value for this PlanResults.
	 * 
	 * @return moreIndicator
	 */
	public String getMoreIndicator() {
		return moreIndicator;
	}

	/**
	 * Sets the moreIndicator value for this PlanResults.
	 * 
	 * @param moreIndicator
	 */
	public void setMoreIndicator(String moreIndicator) {
		this.moreIndicator = moreIndicator;
	}	

	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	

	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((accountNumber == null) ? 0 : accountNumber.hashCode());
		result = prime * result
				+ ((batchInd == null) ? 0 : batchInd.hashCode());
		result = prime * result + batchTypes.hashCode();
		result = prime * result
				+ ((bypassInd == null) ? 0 : bypassInd.hashCode());
		result = prime * result
				+ ((constraints == null) ? 0 : constraints.hashCode());
		result = prime * result
				+ ((decoratedFormat == null) ? 0 : decoratedFormat.hashCode());
		result = prime * result
				+ ((effectiveDate == null) ? 0 : effectiveDate.hashCode());
		result = prime * result + ((endDate == null) ? 0 : endDate.hashCode());
		result = prime * result
				+ ((error_message == null) ? 0 : error_message.hashCode());
		result = prime * result + (flowBasedPlan ? 1231 : 1237);
		result = prime * result + ((flowInd == null) ? 0 : flowInd.hashCode());
		result = prime * result + ((formula == null) ? 0 : formula.hashCode());
		result = prime * result
				+ ((formulaDisplay == null) ? 0 : formulaDisplay.hashCode());
		result = prime * result
				+ ((formulaOid == null) ? 0 : formulaOid.hashCode());
		result = prime * result
				+ ((historyDate == null) ? 0 : historyDate.hashCode());
		result = prime * result + historyDateList.hashCode();
		result = prime * result
				+ ((moreIndicator == null) ? 0 : moreIndicator.hashCode());
		result = prime * result
				+ ((outputTrx == null) ? 0 : outputTrx.hashCode());
		result = prime * result + planOutputTrxList.hashCode();
		result = prime * result
				+ ((planEndDate == null) ? 0 : planEndDate.hashCode());
		result = prime * result + ((planID == null) ? 0 : planID.hashCode());
		result = prime * result
				+ ((planName == null) ? 0 : planName.hashCode());
		result = prime * result + ((planOid == null) ? 0 : planOid.hashCode());
		result = prime
				* result
				+ ((planOutputTrxList == null) ? 0 : planOutputTrxList
						.hashCode());
		result = prime * result
				+ ((planResult == null) ? 0 : planResult.hashCode());
		result = prime * result + (planReverseSearch ? 1231 : 1237);
		result = prime * result
				+ ((planStartDate == null) ? 0 : planStartDate.hashCode());
		result = prime * result
				+ ((planStatus == null) ? 0 : planStatus.hashCode());
		result = prime * result
				+ ((planTypeValue == null) ? 0 : planTypeValue.hashCode());
		result = prime * result
				+ ((planTypes == null) ? 0 : planTypes.hashCode());
		result = prime * result
				+ ((returnNote == null) ? 0 : returnNote.hashCode());
		result = prime
				* result
				+ ((returnNotestatus == null) ? 0 : returnNotestatus.hashCode());
		result = prime * result
				+ ((returnTiming == null) ? 0 : returnTiming.hashCode());
		result = prime * result
				+ ((reverseSearch == null) ? 0 : reverseSearch.hashCode());
		result = prime * result
				+ ((timePeriod == null) ? 0 : timePeriod.hashCode());
		return result;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#equals(java.lang.Object)
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (!(obj instanceof PlanResults))
			return false;
		PlanResults other = (PlanResults) obj;
		if (accountNumber == null) {
			if (other.accountNumber != null)
				return false;
		} else if (!accountNumber.equals(other.accountNumber))
			return false;
		if (batchInd == null) {
			if (other.batchInd != null)
				return false;
		} else if (!batchInd.equals(other.batchInd))
			return false;
		if (!batchTypes.equals(other.batchTypes))
			return false;
		if (bypassInd == null) {
			if (other.bypassInd != null)
				return false;
		} else if (!bypassInd.equals(other.bypassInd))
			return false;
		if (constraints == null) {
			if (other.constraints != null)
				return false;
		} else if (!constraints.equals(other.constraints))
			return false;
		if (decoratedFormat == null) {
			if (other.decoratedFormat != null)
				return false;
		} else if (!decoratedFormat.equals(other.decoratedFormat))
			return false;
		if (effectiveDate == null) {
			if (other.effectiveDate != null)
				return false;
		} else if (!effectiveDate.equals(other.effectiveDate))
			return false;
		if (endDate == null) {
			if (other.endDate != null)
				return false;
		} else if (!endDate.equals(other.endDate))
			return false;
		if (error_message == null) {
			if (other.error_message != null)
				return false;
		} else if (!error_message.equals(other.error_message))
			return false;
		if (flowBasedPlan != other.flowBasedPlan)
			return false;
		if (flowInd == null) {
			if (other.flowInd != null)
				return false;
		} else if (!flowInd.equals(other.flowInd))
			return false;
		if (formula == null) {
			if (other.formula != null)
				return false;
		} else if (!formula.equals(other.formula))
			return false;
		if (formulaDisplay == null) {
			if (other.formulaDisplay != null)
				return false;
		} else if (!formulaDisplay.equals(other.formulaDisplay))
			return false;
		if (formulaOid == null) {
			if (other.formulaOid != null)
				return false;
		} else if (!formulaOid.equals(other.formulaOid))
			return false;
		if (historyDate == null) {
			if (other.historyDate != null)
				return false;
		} else if (!historyDate.equals(other.historyDate))
			return false;
		if (!historyDateList.equals(other.historyDateList))
			return false;
		if (moreIndicator == null) {
			if (other.moreIndicator != null)
				return false;
		} else if (!moreIndicator.equals(other.moreIndicator))
			return false;
		if (outputTrx == null) {
			if (other.outputTrx != null)
				return false;
		} else if (!outputTrx.equals(other.outputTrx))
			return false;
		if (!planOutputTrxList.equals(other.planOutputTrxList))
			return false;
		if (planEndDate == null) {
			if (other.planEndDate != null)
				return false;
		} else if (!planEndDate.equals(other.planEndDate))
			return false;
		if (planID == null) {
			if (other.planID != null)
				return false;
		} else if (!planID.equals(other.planID))
			return false;
		if (planName == null) {
			if (other.planName != null)
				return false;
		} else if (!planName.equals(other.planName))
			return false;
		if (planOid == null) {
			if (other.planOid != null)
				return false;
		} else if (!planOid.equals(other.planOid))
			return false;
		if (planOutputTrxList == null) {
			if (other.planOutputTrxList != null)
				return false;
		} else if (!planOutputTrxList.equals(other.planOutputTrxList))
			return false;
		if (planResult == null) {
			if (other.planResult != null)
				return false;
		} else if (!planResult.equals(other.planResult))
			return false;
		if (planReverseSearch != other.planReverseSearch)
			return false;
		if (planStartDate == null) {
			if (other.planStartDate != null)
				return false;
		} else if (!planStartDate.equals(other.planStartDate))
			return false;
		if (planStatus == null) {
			if (other.planStatus != null)
				return false;
		} else if (!planStatus.equals(other.planStatus))
			return false;
		if (planTypeValue == null) {
			if (other.planTypeValue != null)
				return false;
		} else if (!planTypeValue.equals(other.planTypeValue))
			return false;
		if (planTypes == null) {
			if (other.planTypes != null)
				return false;
		} else if (!planTypes.equals(other.planTypes))
			return false;
		if (returnNote == null) {
			if (other.returnNote != null)
				return false;
		} else if (!returnNote.equals(other.returnNote))
			return false;
		if (returnNotestatus == null) {
			if (other.returnNotestatus != null)
				return false;
		} else if (!returnNotestatus.equals(other.returnNotestatus))
			return false;
		if (returnTiming == null) {
			if (other.returnTiming != null)
				return false;
		} else if (!returnTiming.equals(other.returnTiming))
			return false;
		if (reverseSearch == null) {
			if (other.reverseSearch != null)
				return false;
		} else if (!reverseSearch.equals(other.reverseSearch))
			return false;
		if (timePeriod == null) {
			if (other.timePeriod != null)
				return false;
		} else if (!timePeriod.equals(other.timePeriod))
			return false;
		return true;
	}

	// Type metadata
	// private static org.apache.axis.description.TypeDesc typeDesc =
	// new org.apache.axis.description.TypeDesc(PlanResults.class, true);
	//
	// static {
	// typeDesc.setXmlType(new
	// javax.xml.namespace.QName("http://www.csc.com/graphtalk/",
	// ">>>TXLife>TXLifeResponse>PlanResults"));
	// org.apache.axis.description.ElementDesc elemField = new
	// org.apache.axis.description.ElementDesc();
	// elemField.setFieldName("planResultArray");
	// elemField.setXmlName(new javax.xml.namespace.QName("", "PlanResult"));
	// elemField.setXmlType(new javax.xml.namespace.QName("",
	// ">>>>TXLife>TXLifeResponse>PlanResults>PlanResult"));
	// elemField.setMinOccurs(0);
	// elemField.setNillable(false);
	// typeDesc.addFieldDesc(elemField);
	// elemField = new org.apache.axis.description.ElementDesc();
	// elemField.setFieldName("timePeriodArray");
	// elemField.setXmlName(new javax.xml.namespace.QName("", "TimePeriod"));
	// elemField.setXmlType(new javax.xml.namespace.QName("",
	// ">>>>TXLife>TXLifeResponse>PlanResults>TimePeriod"));
	// elemField.setMinOccurs(0);
	// elemField.setNillable(false);
	// typeDesc.addFieldDesc(elemField);
	// elemField = new org.apache.axis.description.ElementDesc();
	// elemField.setFieldName("returnNotestatus");
	// elemField.setXmlName(new javax.xml.namespace.QName("", "notestatus"));
	// elemField.setXmlType(new
	// javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
	// elemField.setMinOccurs(0);
	// elemField.setNillable(false);
	// typeDesc.addFieldDesc(elemField);
	// elemField = new org.apache.axis.description.ElementDesc();
	// elemField.setFieldName("returnNote");
	// elemField.setXmlName(new javax.xml.namespace.QName("", "Note"));
	// elemField.setXmlType(new
	// javax.xml.namespace.QName("http://www.csc.com/graphtalk/",
	// ">>>>TXLife>TXLifeResponse>PlanResults>Note"));
	// elemField.setMinOccurs(0);
	// elemField.setNillable(false);
	// typeDesc.addFieldDesc(elemField);
	// elemField = new org.apache.axis.description.ElementDesc();
	// elemField.setFieldName("planTypes");
	// elemField.setXmlName(new javax.xml.namespace.QName("", "PlanTypes"));
	// elemField.setXmlType(new
	// javax.xml.namespace.QName("http://www.csc.com/graphtalk/",
	// ">>>>>TXLife>TXLifeResponse>PlanResults>PlanTypes>PlanType"));
	// elemField.setMinOccurs(0);
	// elemField.setNillable(false);
	// elemField.setItemQName(new javax.xml.namespace.QName("", "PlanType"));
	// typeDesc.addFieldDesc(elemField);
	// elemField = new org.apache.axis.description.ElementDesc();
	// elemField.setFieldName("planTypeValue");
	// elemField.setXmlName(new javax.xml.namespace.QName("", "planTypeValue"));
	// elemField.setXmlType(new
	// javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
	// elemField.setMinOccurs(0);
	// elemField.setNillable(false);
	// typeDesc.addFieldDesc(elemField);
	// elemField = new org.apache.axis.description.ElementDesc();
	// elemField.setFieldName("planID");
	// elemField.setXmlName(new javax.xml.namespace.QName("", "planID"));
	// elemField.setXmlType(new
	// javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
	// elemField.setMinOccurs(0);
	// elemField.setNillable(false);
	// typeDesc.addFieldDesc(elemField);
	// elemField = new org.apache.axis.description.ElementDesc();
	// elemField.setFieldName("planName");
	// elemField.setXmlName(new javax.xml.namespace.QName("", "planName"));
	// elemField.setXmlType(new
	// javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
	// elemField.setMinOccurs(0);
	// elemField.setNillable(false);
	// typeDesc.addFieldDesc(elemField);
	// elemField = new org.apache.axis.description.ElementDesc();
	// elemField.setFieldName("batchInd");
	// elemField.setXmlName(new javax.xml.namespace.QName("", "batchInd"));
	// elemField.setXmlType(new
	// javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
	// elemField.setMinOccurs(0);
	// elemField.setNillable(false);
	// typeDesc.addFieldDesc(elemField);
	// elemField = new org.apache.axis.description.ElementDesc();
	// elemField.setFieldName("batchTypes");
	// elemField.setXmlName(new javax.xml.namespace.QName("", "BatchTypes"));
	// elemField.setXmlType(new
	// javax.xml.namespace.QName("http://www.csc.com/graphtalk/",
	// ">>>>>TXLife>TXLifeResponse>PlanResults>BatchTypes>BatchType"));
	// elemField.setMinOccurs(0);
	// elemField.setNillable(false);
	// elemField.setItemQName(new javax.xml.namespace.QName("", "BatchType"));
	// typeDesc.addFieldDesc(elemField);
	// elemField = new org.apache.axis.description.ElementDesc();
	// elemField.setFieldName("bypassInd");
	// elemField.setXmlName(new javax.xml.namespace.QName("", "bypassInd"));
	// elemField.setXmlType(new
	// javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
	// elemField.setMinOccurs(0);
	// elemField.setNillable(false);
	// typeDesc.addFieldDesc(elemField);
	// elemField = new org.apache.axis.description.ElementDesc();
	// elemField.setFieldName("reverseSearch");
	// elemField.setXmlName(new javax.xml.namespace.QName("", "reverseSearch"));
	// elemField.setXmlType(new
	// javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
	// elemField.setMinOccurs(0);
	// elemField.setNillable(false);
	// typeDesc.addFieldDesc(elemField);
	// elemField = new org.apache.axis.description.ElementDesc();
	// elemField.setFieldName("effectiveDate");
	// elemField.setXmlName(new javax.xml.namespace.QName("", "effectiveDate"));
	// elemField.setXmlType(new
	// javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
	// elemField.setMinOccurs(0);
	// elemField.setNillable(false);
	// typeDesc.addFieldDesc(elemField);
	// elemField = new org.apache.axis.description.ElementDesc();
	// elemField.setFieldName("endDate");
	// elemField.setXmlName(new javax.xml.namespace.QName("", "endDate"));
	// elemField.setXmlType(new
	// javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
	// elemField.setMinOccurs(0);
	// elemField.setNillable(false);
	// typeDesc.addFieldDesc(elemField);
	// elemField = new org.apache.axis.description.ElementDesc();
	// elemField.setFieldName("historyDateList");
	// elemField.setXmlName(new javax.xml.namespace.QName("",
	// "HistoryDateList"));
	// elemField.setXmlType(new
	// javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
	// elemField.setMinOccurs(0);
	// elemField.setNillable(false);
	// elemField.setItemQName(new javax.xml.namespace.QName("", "historyDate"));
	// typeDesc.addFieldDesc(elemField);
	// elemField = new org.apache.axis.description.ElementDesc();
	// elemField.setFieldName("returnTiming");
	// elemField.setXmlName(new javax.xml.namespace.QName("", "ReturnTiming"));
	// elemField.setXmlType(new
	// javax.xml.namespace.QName("http://www.csc.com/graphtalk/",
	// ">>>>TXLife>TXLifeResponse>PlanResults>ReturnTiming"));
	// elemField.setMinOccurs(0);
	// elemField.setNillable(false);
	// typeDesc.addFieldDesc(elemField);
	// elemField = new org.apache.axis.description.ElementDesc();
	// elemField.setFieldName("planStatus");
	// elemField.setXmlName(new javax.xml.namespace.QName("", "planStatus"));
	// elemField.setXmlType(new
	// javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
	// elemField.setMinOccurs(0);
	// elemField.setNillable(false);
	// typeDesc.addFieldDesc(elemField);
	// elemField = new org.apache.axis.description.ElementDesc();
	// elemField.setFieldName("error_message");
	// elemField.setXmlName(new javax.xml.namespace.QName("", "error_message"));
	// elemField.setXmlType(new
	// javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
	// elemField.setMinOccurs(0);
	// elemField.setNillable(false);
	// typeDesc.addFieldDesc(elemField);
	// elemField = new org.apache.axis.description.ElementDesc();
	// elemField.setFieldName("outputTrxList");
	// elemField.setXmlName(new javax.xml.namespace.QName("", "OutputTrxList"));
	// elemField.setXmlType(new
	// javax.xml.namespace.QName("http://www.csc.com/graphtalk/",
	// ">>>>>TXLife>TXLifeResponse>PlanResults>OutputTrxList>OutputTrx"));
	// elemField.setMinOccurs(0);
	// elemField.setNillable(false);
	// elemField.setItemQName(new javax.xml.namespace.QName("", "OutputTrx"));
	// typeDesc.addFieldDesc(elemField);
	// elemField = new org.apache.axis.description.ElementDesc();
	// elemField.setFieldName("accountNumber");
	// elemField.setXmlName(new javax.xml.namespace.QName("", "accountNumber"));
	// elemField.setXmlType(new
	// javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
	// elemField.setMinOccurs(0);
	// elemField.setNillable(false);
	// typeDesc.addFieldDesc(elemField);
	// elemField = new org.apache.axis.description.ElementDesc();
	// elemField.setFieldName("outputTrx");
	// elemField.setXmlName(new javax.xml.namespace.QName("", "outputTrx"));
	// elemField.setXmlType(new
	// javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
	// elemField.setMinOccurs(0);
	// elemField.setNillable(false);
	// typeDesc.addFieldDesc(elemField);
	// elemField = new org.apache.axis.description.ElementDesc();
	// elemField.setFieldName("historyDate");
	// elemField.setXmlName(new javax.xml.namespace.QName("", "historyDate"));
	// elemField.setXmlType(new
	// javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
	// elemField.setMinOccurs(0);
	// elemField.setNillable(false);
	// typeDesc.addFieldDesc(elemField);
	// elemField = new org.apache.axis.description.ElementDesc();
	// elemField.setFieldName("planOid");
	// elemField.setXmlName(new javax.xml.namespace.QName("", "planOid"));
	// elemField.setXmlType(new
	// javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
	// elemField.setMinOccurs(0);
	// elemField.setNillable(true);
	// typeDesc.addFieldDesc(elemField);
	// elemField = new org.apache.axis.description.ElementDesc();
	// elemField.setFieldName("constraints");
	// elemField.setXmlName(new javax.xml.namespace.QName("",
	// "ReturnConstraints"));
	// elemField.setXmlType(new
	// javax.xml.namespace.QName("http://www.csc.com/graphtalk/",
	// ">>>TXLife>TXLifeResponse>PlanResults>ReturnConstraints"));
	// elemField.setNillable(true);
	// typeDesc.addFieldDesc(elemField);
	// elemField = new org.apache.axis.description.ElementDesc();
	// elemField.setFieldName("formula");
	// elemField.setXmlName(new javax.xml.namespace.QName("", "formula"));
	// elemField.setXmlType(new
	// javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
	// elemField.setMinOccurs(0);
	// elemField.setNillable(true);
	// typeDesc.addFieldDesc(elemField);
	// elemField = new org.apache.axis.description.ElementDesc();
	// elemField.setFieldName("formulaOid");
	// elemField.setXmlName(new javax.xml.namespace.QName("", "formulaOid"));
	// elemField.setXmlType(new
	// javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
	// elemField.setMinOccurs(0);
	// elemField.setNillable(true);
	// typeDesc.addFieldDesc(elemField);
	// elemField = new org.apache.axis.description.ElementDesc();
	// elemField.setFieldName("formulaDisplay");
	// elemField.setXmlName(new javax.xml.namespace.QName("",
	// "formulaDisplay"));
	// elemField.setXmlType(new
	// javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
	// elemField.setMinOccurs(0);
	// elemField.setNillable(true);
	// typeDesc.addFieldDesc(elemField);
	// elemField = new org.apache.axis.description.ElementDesc();
	// elemField.setFieldName("moreIndicator");
	// elemField.setXmlName(new javax.xml.namespace.QName("", "moreIndicator"));
	// elemField.setXmlType(new
	// javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
	// elemField.setMinOccurs(0);
	// elemField.setNillable(false);
	// typeDesc.addFieldDesc(elemField);
	// }
	//
	// /**
	// * Return type metadata object
	// */
	// public static org.apache.axis.description.TypeDesc getTypeDesc() {
	// return typeDesc;
	// }
	//
	// /**
	// * Get Custom Serializer
	// */
	// public static org.apache.axis.encoding.Serializer getSerializer(
	// String mechType,
	// Class _javaType,
	// javax.xml.namespace.QName _xmlType) {
	// return
	// new org.apache.axis.encoding.ser.BeanSerializer(
	// _javaType, _xmlType, typeDesc);
	// }
	//
	// /**
	// * Get Custom Deserializer
	// */
	// public static org.apache.axis.encoding.Deserializer getDeserializer(
	// String mechType,
	// Class _javaType,
	// javax.xml.namespace.QName _xmlType) {
	// return
	// new org.apache.axis.encoding.ser.BeanDeserializer(
	// _javaType, _xmlType, typeDesc);
	// }
	//
	//
}
