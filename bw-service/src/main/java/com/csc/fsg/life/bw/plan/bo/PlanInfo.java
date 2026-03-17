package com.csc.fsg.life.bw.plan.bo;

import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;

/* Modifications: T0180, PPLUSDEV-12458 */

@XmlRootElement(name = "SourceInfo")
public class PlanInfo implements Serializable {    
	
	private String sourceInfoAction;	
    private String sourceInfoNum;	
    private PlanInfoOverride[] sourceInfoOverride;
	private String sourceInfoDate;
	private String sourceInfoName;
	private String sourceInfoId;	
    private String sourceInfoDate2;	
    private String sourceInfoOid;	
    private String sourceInfoTimeOid;	
    private String sourceInfoFirst;
    private String sourceInfoLast;
    private String sourceInfoNoteOid;
    private String sourceInfoUser;
    private String sourceInfoLine;
    private String planType;
    private String planTypeLabel;
    private String noteDate;
    private String historyDate;
    private String sourceProcessType;
    
    /** Oid of the selected hierarchy **/
    private String hierSelectedOid;
    
    // Field added to check the Detail level for enabling the AdditionalConstraints tab
    private String agentDetailLevel;
	private List<String> sourceInfoType;
    private Date planEffDate;
    private String sourceInfoAgentID;
    private String sourceInfoAgentFirst;
    private String sourceInfoAgentLast;
    private String sourceInfoAgency; 
    private String sourceInfoConstraint;
    private boolean sigmaPlan;
    
    private AgentHierarchyConstraintsSourceInfo sourceAgentHierarchy;
    private LOBHierarchyConstraintsSourceInfo sourceLOBHierarchy;
    private StatusConstraintsSourceInfo sourceStatus;
    private TimingConstraintsSourceInfo sourceTiming;
   
    private List<String> sourceRole;
    private BypassFieldConstraintsSourceInfo sourceBypassField;  
   
    private OtherConstraintSourceInfo[] sourceOther;
    
    // Fields Added for Plan Construction Pages
    private String sourceInfoCode;
    private String sourceInfoLabel;
    private String sourceInfoDateEnd;
    private String sourceInfoPlanType;
    private String sourceInfoPlanPurpose;
    private String sourceInfoReverseSearch;
    private String sourceInfoFlowInd;
    private String sourceInfoAccountNumber;
    private String sourceInfoOutputTrx;
    
    private String noteUser;
    private String noteText;
    
    public static final String ACTION_GET    = "get";
    public static final String ACTION_ADD    = "add";
	public static final String ACTION_UPDATE = "update";
	public static final String ACTION_DELETE = "delete";

    public PlanInfo() {
    	// Default Value
    	sourceInfoType = new ArrayList<String>();
    	sourceInfoDate = "20110607";
    }
    
    /**
	 * @return the noteDate
	 */
	public String getNoteDate() {
		return noteDate;
	}

	/**
	 * @param noteDate the noteDate to set
	 */
	public void setNoteDate(String noteDate) {
		this.noteDate = noteDate;
	}
	
	/**
	 * @return the historyDate
	 */
	public String getHistoryDate() {
		return historyDate;
	}

	/**
	 * @param historyDate the historyDate to set
	 */
	public void setHistoryDate(String historyDate) {
		this.historyDate = historyDate;
	}
	
	/**
	 * @param agentDetailLevel the agentDetailLevel to set
	 */
	public void setAgentDetailLevel(String agentDetailLevel) {
		this.agentDetailLevel = agentDetailLevel;
	}

	/**
	 * @return the agentDetailLevel
	 */
	public String getAgentDetailLevel() {
		return agentDetailLevel;
	}

    /**
	 * @return the planType
	 */
	public String getPlanType() {
		return planType;
	}

	/**
	 * @param planType the planType to set
	 */
	public void setPlanType(String planType) {
		this.planType = planType;
	}
	
	/**
	 * @return the planTypeLabel
	 */
	public String getPlanTypeLabel() {
		return planTypeLabel;
	}

	/**
	 * @param planTypeLabel the planTypeLabel to set
	 */
	public void setPlanTypeLabel(String planTypeLabel) {
		this.planTypeLabel = planTypeLabel;
	}

    /**
     * Gets the sourceInfoAction value for this PlanInfo.
     * 
     * @return sourceInfoAction
     */
    public String getSourceInfoAction() {
        return sourceInfoAction;
    }


    /**
     * Sets the sourceInfoAction value for this PlanInfo.
     * 
     * @param sourceInfoAction
     */
    @XmlElement(name = "noteAction")
    public void setSourceInfoAction(String sourceInfoAction) {
        this.sourceInfoAction = sourceInfoAction;
    }

    /**
     * Gets the sourceInfoOverride value for this PlanInfo.
     * 
     * @return sourceInfoOverride
     */
    public PlanInfoOverride[] getSourceInfoOverride() {
        return sourceInfoOverride;
    }

    /**
     * Sets the sourceInfoOverride value for this PlanInfo.
     * 
     * @param sourceInfoOverride
     */
    @XmlElement(name = "SourceInfoOverride")
    public void setSourceInfoOverride(PlanInfoOverride[] sourceInfoOverride) {
        this.sourceInfoOverride = sourceInfoOverride;
    }   

    /**
     * Gets the sourceInfoNum value for this PlanInfo.
     * 
     * @return sourceInfoNum
     */
    public String getSourceInfoNum() {
        return sourceInfoNum;
    }

    /**
     * Sets the sourceInfoNum value for this PlanInfo.
     * 
     * @param sourceInfoNum
     */
    public void setSourceInfoNum(String sourceInfoNum) {
        this.sourceInfoNum = sourceInfoNum;
    }

    /**
     * Gets the sourceInfoDate value for this PlanInfo.
     * 
     * @return sourceInfoDate
     */
    public String getSourceInfoDate() {
        return sourceInfoDate;
    }

    /**
     * Sets the sourceInfoDate value for this PlanInfo.
     * 
     * @param sourceInfoDate
     */
    public void setSourceInfoDate(String sourceInfoDate) {
        this.sourceInfoDate = sourceInfoDate;
    }

    /**
     * Gets the sourceInfoName value for this PlanInfo.
     * 
     * @return sourceInfoName
     */
    public String getSourceInfoName() {
        return sourceInfoName;
    }

    /**
     * Sets the sourceInfoName value for this PlanInfo.
     * 
     * @param sourceInfoName
     */
    public void setSourceInfoName(String sourceInfoName) {
        this.sourceInfoName = sourceInfoName;
    }

    /**
     * Gets the sourceInfoId value for this PlanInfo.
     * 
     * @return sourceInfoId
     */
    public String getSourceInfoId() {
        return sourceInfoId;
    }

    /**
     * Sets the sourceInfoId value for this PlanInfo.
     * 
     * @param sourceInfoId
     */
    public void setSourceInfoId(String sourceInfoId) {
        this.sourceInfoId = sourceInfoId;
    }

    /**
     * Gets the sourceInfoDate2 value for this PlanInfo.
     * 
     * @return sourceInfoDate2
     */
    public String getSourceInfoDate2() {
        return sourceInfoDate2;
    }

    /**
     * Sets the sourceInfoDate2 value for this PlanInfo.
     * 
     * @param sourceInfoDate2
     */
    public void setSourceInfoDate2(String sourceInfoDate2) {
        this.sourceInfoDate2 = sourceInfoDate2;
    }

    /**
     * Gets the sourceInfoOid value for this PlanInfo.
     * 
     * @return sourceInfoOid
     */
    public String getSourceInfoOid() {
        return sourceInfoOid;
    }

    /**
     * Sets the sourceInfoOid value for this PlanInfo.
     * 
     * @param sourceInfoOid
     */
    public void setSourceInfoOid(String sourceInfoOid) {
        this.sourceInfoOid = sourceInfoOid;
    }

    /**
     * Gets the sourceInfoTimeOid value for this PlanInfo.
     * 
     * @return sourceInfoTimeOid
     */
    public String getSourceInfoTimeOid() {
        return sourceInfoTimeOid;
    }

    /**
     * Sets the sourceInfoTimeOid value for this PlanInfo.
     * 
     * @param sourceInfoTimeOid
     */
    public void setSourceInfoTimeOid(String sourceInfoTimeOid) {
        this.sourceInfoTimeOid = sourceInfoTimeOid;
    }

    /**
     * Gets the sourceInfoFirst value for this PlanInfo.
     * 
     * @return sourceInfoFirst
     */
    public String getSourceInfoFirst() {
        return sourceInfoFirst;
    }

    /**
     * Sets the sourceInfoFirst value for this PlanInfo.
     * 
     * @param sourceInfoFirst
     */
    public void setSourceInfoFirst(String sourceInfoFirst) {
        this.sourceInfoFirst = sourceInfoFirst;
    }

    /**
     * Gets the sourceInfoLast value for this PlanInfo.
     * 
     * @return sourceInfoLast
     */
    public String getSourceInfoLast() {
        return sourceInfoLast;
    }

    /**
     * Sets the sourceInfoLast value for this PlanInfo.
     * 
     * @param sourceInfoLast
     */
    public void setSourceInfoLast(String sourceInfoLast) {
        this.sourceInfoLast = sourceInfoLast;
    }

    /**
	 * @return the sourceInfoAgentLast
	 */
	public String getSourceInfoAgentLast() {
		return sourceInfoAgentLast;
	}

	/**
	 * @param sourceInfoAgentLast the sourceInfoAgentLast to set
	 */
	public void setSourceInfoAgentLast(String sourceInfoAgentLast) {
		this.sourceInfoAgentLast = sourceInfoAgentLast;
	}

	/**
	 * @return the sourceInfoAgentFirst
	 */
	public String getSourceInfoAgentFirst() {
		return sourceInfoAgentFirst;
	}

	/**
	 * @param sourceInfoAgentFirst the sourceInfoAgentFirst to set
	 */
	public void setSourceInfoAgentFirst(String sourceInfoAgentFirst) {
		this.sourceInfoAgentFirst = sourceInfoAgentFirst;
	}

	/**
	 * @return the sourceInfoAgency
	 */
	public String getSourceInfoAgency() {
		return sourceInfoAgency;
	}

	/**
	 * @param sourceInfoAgency the sourceInfoAgency to set
	 */
	public void setSourceInfoAgency(String sourceInfoAgency) {
		this.sourceInfoAgency = sourceInfoAgency;
	}

	/**
     * Gets the sourceInfoNoteOid value for this PlanInfo.
     * 
     * @return sourceInfoNoteOid
	 */
    public String getSourceInfoNoteOid() {
        return sourceInfoNoteOid;
	}

	/**
     * Sets the sourceInfoNoteOid value for this PlanInfo.
     * 
     * @param sourceInfoNoteOid
     */
    @XmlElement(name = "noteOid")
    public void setSourceInfoNoteOid(String sourceInfoNoteOid) {
        this.sourceInfoNoteOid = sourceInfoNoteOid;
    }

    /**
     * Gets the sourceInfoUser value for this PlanInfo.
     * 
     * @return sourceInfoUser
	 */
    
    public String getSourceInfoUser() {
        return sourceInfoUser;
    }

    /**
     * Sets the sourceInfoUser value for this PlanInfo.
     * 
     * @param sourceInfoUser
     */
    public void setSourceInfoUser(String sourceInfoUser) {
        this.sourceInfoUser = sourceInfoUser;
    }

    /**
     * Gets the sourceInfoLine value for this PlanInfo.
     * 
     * @return sourceInfoLine
     */
    public String getSourceInfoLine() {
        return sourceInfoLine;
    }

    /**
     * Sets the sourceInfoLine value for this PlanInfo.
     * 
     * @param sourceInfoLine
     */
    public void setSourceInfoLine(String sourceInfoLine) {
        this.sourceInfoLine = sourceInfoLine;
    }

    /**
     * Gets the sourceInfoType value for this PlanInfo.
     * 
     * @return sourceInfoType
     */
    public List<String> getSourceInfoType() {
        return sourceInfoType;
    }

    /**
     * Sets the sourceInfoType value for this PlanInfo.
     * 
     * @param sourceInfoType
     */
    public void setSourceInfoType(List<String> sourceInfoType) {
        this.sourceInfoType = sourceInfoType;
    }
    
	/**
	 * @return the sourceInfoAgentID
	 */
	public String getSourceInfoAgentID() {
		return sourceInfoAgentID;
	}

	/**
	 * @param sourceInfoAgentID the sourceInfoAgentID to set
	 */
	public void setSourceInfoAgentID(String sourceInfoAgentID) {
		this.sourceInfoAgentID = sourceInfoAgentID;
	}

    /**
	 * @return the planEffDate
	 */
	public Date getPlanEffDate() {
		return planEffDate;
	}

	/**
	 * @param planEffDate the planEffDate to set
	 */
	@XmlTransient
	public void setPlanEffDate(Date planEffDate) {
		this.planEffDate = planEffDate;
	}
	
	/**
     * Gets the sourceInfoConstraint value for this PlanInfo.
     * 
     * @return sourceInfoConstraint
     */
    public String getSourceInfoConstraint() {
        return sourceInfoConstraint;
    }

    /**
     * Sets the sourceInfoConstraint value for this PlanInfo.
     * 
     * @param sourceInfoConstraint
     */
    public void setSourceInfoConstraint(String sourceInfoConstraint) {
        this.sourceInfoConstraint = sourceInfoConstraint;
    }

    /**
	 * @return the sigmaPlan
	 */
    @XmlTransient
	public boolean isSigmaPlan() {
		return sigmaPlan;
	}
	
	/**
     * Gets the sourceAgentHierarchy value for this PlanInfo.
     * 
     * @return sourceAgentHierarchy
     */
    public AgentHierarchyConstraintsSourceInfo getSourceAgentHierarchy() {
        return sourceAgentHierarchy;
    }

    /**
     * Sets the sourceAgentHierarchy value for this PlanInfo.
     * 
     * @param sourceAgentHierarchy
     */
    @XmlElement(name = "SourceAgentHierarchy")
    public void setSourceAgentHierarchy(AgentHierarchyConstraintsSourceInfo sourceAgentHierarchy) {
        this.sourceAgentHierarchy = sourceAgentHierarchy;
    }

    /**
     * Gets the sourceLOBHierarchy value for this PlanInfo.
     * 
     * @return sourceLOBHierarchy
     */
    public LOBHierarchyConstraintsSourceInfo getSourceLOBHierarchy() {
        return sourceLOBHierarchy;
    }

    /**
     * Sets the sourceLOBHierarchy value for this PlanInfo.
     * 
     * @param sourceLOBHierarchy
     */
    @XmlElement(name = "SourceLOBHierarchy")
    public void setSourceLOBHierarchy(LOBHierarchyConstraintsSourceInfo sourceLOBHierarchy) {
        this.sourceLOBHierarchy = sourceLOBHierarchy;
    }

    /**
     * Gets the sourceStatus value for this PlanInfo.
     * 
     * @return sourceStatus
     */
    public StatusConstraintsSourceInfo getSourceStatus() {
        return sourceStatus;
    }

    /**
     * Sets the sourceStatus value for this PlanInfo.
     * 
     * @param sourceStatus
     */
    @XmlElement(name = "SourceStatus")
    public void setSourceStatus(StatusConstraintsSourceInfo sourceStatus) {
        this.sourceStatus = sourceStatus;
    }

    /**
     * Gets the sourceTiming value for this PlanInfo.
     * 
     * @return sourceTiming
     */
    public TimingConstraintsSourceInfo getSourceTiming() {
        return sourceTiming;
    }

    /**
     * Sets the sourceTiming value for this PlanInfo.
     * 
     * @param sourceTiming
     */
    @XmlElement(name = "SourceTiming")
    public void setSourceTiming(TimingConstraintsSourceInfo sourceTiming) {
        this.sourceTiming = sourceTiming;
    }

    /**
     * Gets the sourceRole value for this PlanInfo.
     * 
     * @return sourceRole
     */
    public List<String> getSourceRole() {
        return sourceRole;
    }

    /**
     * Sets the sourceRole value for this PlanInfo.
     * 
     * @param sourceRole
     */
    @XmlElement(name = "roleSelected")
    public void setSourceRole(List<String> sourceRole) {
        this.sourceRole = sourceRole;
    }

    /**
     * Gets the sourceBypassField value for this PlanInfo.
     * 
     * @return sourceBypassField
     */
    public BypassFieldConstraintsSourceInfo getSourceBypassField() {
        return sourceBypassField;
    }


    /**
     * Sets the sourceBypassField value for this PlanInfo.
     * 
     * @param sourceBypassField
     */
    @XmlElement(name = "SourceBypassField")
    public void setSourceBypassField(BypassFieldConstraintsSourceInfo sourceBypassField) {
        this.sourceBypassField = sourceBypassField;
    }

    /**
     * Gets the sourceOther value for this PlanInfo.
     * 
     * @return sourceOther
     */
    public OtherConstraintSourceInfo[] getSourceOther() {
        return sourceOther;
    }

    /**
     * Sets the sourceOther value for this PlanInfo.
     * 
     * @param sourceOther
     */
    @XmlElementWrapper(name = "SourceOther")
    @XmlElement(name = "OtherConstraint")
    public void setSourceOther(OtherConstraintSourceInfo[] sourceOther) {
        this.sourceOther = sourceOther;
    }

	/**
	 * @param sigmaPlan the sigmaPlan to set
	 */
	public void setSigmaPlan(boolean sigmaPlan) {
		this.sigmaPlan = sigmaPlan;
	}
	
	/**
     * Gets the sourceInfoCode value for this TXLifeTXLifeRequestSourceInfo.
     * 
     * @return sourceInfoCode
     */
    public String getSourceInfoCode() {
        return sourceInfoCode;
    }

    /**
     * Sets the sourceInfoCode value for this TXLifeTXLifeRequestSourceInfo.
     * 
     * @param sourceInfoCode
     */
    public void setSourceInfoCode(String sourceInfoCode) {
        this.sourceInfoCode = sourceInfoCode;
    }

    /**
     * Gets the sourceInfoLabel value for this TXLifeTXLifeRequestSourceInfo.
     * 
     * @return sourceInfoLabel
     */
    public String getSourceInfoLabel() {
        return sourceInfoLabel;
    }

    /**
     * Sets the sourceInfoLabel value for this TXLifeTXLifeRequestSourceInfo.
     * 
     * @param sourceInfoLabel
     */
    public void setSourceInfoLabel(String sourceInfoLabel) {
        this.sourceInfoLabel = sourceInfoLabel;
    }

    /**
     * Gets the sourceInfoDateEnd value for this TXLifeTXLifeRequestSourceInfo.
     * 
     * @return sourceInfoDateEnd
     */
    public String getSourceInfoDateEnd() {
        return sourceInfoDateEnd;
    }

    /**
     * Sets the sourceInfoDateEnd value for this TXLifeTXLifeRequestSourceInfo.
     * 
     * @param sourceInfoDateEnd
     */
    public void setSourceInfoDateEnd(String sourceInfoDateEnd) {
        this.sourceInfoDateEnd = sourceInfoDateEnd;
    }

    /**
     * Gets the sourceInfoPlanType value for this TXLifeTXLifeRequestSourceInfo.
     * 
     * @return sourceInfoPlanType
     */
    public String getSourceInfoPlanType() {
        return sourceInfoPlanType;
    }

    /**
     * Sets the sourceInfoPlanType value for this TXLifeTXLifeRequestSourceInfo.
     * 
     * @param sourceInfoPlanType
     */
    public void setSourceInfoPlanType(String sourceInfoPlanType) {
        this.sourceInfoPlanType = sourceInfoPlanType;
    }

    /**
     * Gets the sourceInfoPlanPurpose value for this TXLifeTXLifeRequestSourceInfo.
     * 
     * @return sourceInfoPlanPurpose
     */
    public String getSourceInfoPlanPurpose() {
        return sourceInfoPlanPurpose;
    }

    /**
     * Sets the sourceInfoPlanPurpose value for this TXLifeTXLifeRequestSourceInfo.
     * 
     * @param sourceInfoPlanPurpose
     */
    public void setSourceInfoPlanPurpose(String sourceInfoPlanPurpose) {
        this.sourceInfoPlanPurpose = sourceInfoPlanPurpose;
    }

    /**
     * Gets the sourceInfoReverseSearch value for this TXLifeTXLifeRequestSourceInfo.
     * 
     * @return sourceInfoReverseSearch
     */
    public String getSourceInfoReverseSearch() {
        return sourceInfoReverseSearch;
    }

    /**
     * Sets the sourceInfoReverseSearch value for this TXLifeTXLifeRequestSourceInfo.
     * 
     * @param sourceInfoReverseSearch
     */
    public void setSourceInfoReverseSearch(String sourceInfoReverseSearch) {
        this.sourceInfoReverseSearch = sourceInfoReverseSearch;
    }

    /**
     * Gets the sourceInfoFlowInd value for this TXLifeTXLifeRequestSourceInfo.
     * 
     * @return sourceInfoFlowInd
     */
    public java.lang.String getSourceInfoFlowInd() {
        return sourceInfoFlowInd;
    }

    /**
     * Sets the sourceInfoFlowInd value for this TXLifeTXLifeRequestSourceInfo.
     * 
     * @param sourceInfoFlowInd
     */
    public void setSourceInfoFlowInd(java.lang.String sourceInfoFlowInd) {
        this.sourceInfoFlowInd = sourceInfoFlowInd;
    }

	/**
	 * @param sourceInfoAccountNumber the sourceInfoAccountNumber to set
	 */
	public void setSourceInfoAccountNumber(String sourceInfoAccountNumber) {
		this.sourceInfoAccountNumber = sourceInfoAccountNumber;
	}

	/**
	 * @return the sourceInfoAccountNumber
	 */
	public String getSourceInfoAccountNumber() {
		return sourceInfoAccountNumber;
	}

	/**
	 * @param sourceInfoOutputTrx the sourceInfoOutputTrx to set
	 */
	public void setSourceInfoOutputTrx(String sourceInfoOutputTrx) {
		this.sourceInfoOutputTrx = sourceInfoOutputTrx;
	}

	/**
	 * @return the sourceInfoOutputTrx
	 */
	public String getSourceInfoOutputTrx() {
		return sourceInfoOutputTrx;
	}

	/**
	 * @return the sourceProcessType
	 */
	public String getSourceProcessType() {
		return sourceProcessType;
	}
	
	/**
     * Gets the hierSelectedOid value for this PlanInfo.
     * 
     * @return hierSelectedOid
     */
    public String getHierSelectedOid() {
        return hierSelectedOid;
    }

    /**
     * Sets the hierSelectedOid value for this PlanInfo.
     * 
     * @param hierSelectedOid
     */
    public void setHierSelectedOid(String hierSelectedOid) {
        this.hierSelectedOid = hierSelectedOid;
    }
    
    /**
	 * @return the noteUser
	 */
	public String getNoteUser() {
		return noteUser;
	}

	/**
	 * @param noteUser the noteUser to set
	 */
	public void setNoteUser(String noteUser) {
		this.noteUser = noteUser;
	}

	/**
	 * @return the textArea
	 */
	public String getNoteText() {
		return noteText;
	}

	/**
	 * @param noteText the noteText to set
	 */
	public void setNoteText(String noteText) {
		this.noteText = noteText;
	}

    @XmlTransient
	private Object __equalsCalc = null;
    public synchronized boolean equals(Object obj) {
        if (!(obj instanceof PlanInfo)) return false;
        PlanInfo other = (PlanInfo) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
        ((this.sourceInfoAction==null && other.getSourceInfoAction()==null) || 
                (this.sourceInfoAction!=null &&
                 this.sourceInfoAction.equals(other.getSourceInfoAction()))) &&
              
            ((this.sourceInfoOverride==null && other.getSourceInfoOverride()==null) || 
             (this.sourceInfoOverride!=null &&
              java.util.Arrays.equals(this.sourceInfoOverride, other.getSourceInfoOverride()))) &&
            ((this.sourceInfoNum==null && other.getSourceInfoNum()==null) || 
             (this.sourceInfoNum!=null &&
              this.sourceInfoNum.equals(other.getSourceInfoNum()))) &&
            ((this.sourceInfoDate==null && other.getSourceInfoDate()==null) || 
             (this.sourceInfoDate!=null &&
              this.sourceInfoDate.equals(other.getSourceInfoDate()))) &&
            ((this.sourceInfoName==null && other.getSourceInfoName()==null) || 
             (this.sourceInfoName!=null &&
              this.sourceInfoName.equals(other.getSourceInfoName()))) &&
            ((this.sourceInfoId==null && other.getSourceInfoId()==null) || 
             (this.sourceInfoId!=null &&
              this.sourceInfoId.equals(other.getSourceInfoId()))) &&
            ((this.sourceInfoDate2==null && other.getSourceInfoDate2()==null) || 
             (this.sourceInfoDate2!=null &&
              this.sourceInfoDate2.equals(other.getSourceInfoDate2()))) &&
            ((this.sourceInfoOid==null && other.getSourceInfoOid()==null) || 
             (this.sourceInfoOid!=null &&
              this.sourceInfoOid.equals(other.getSourceInfoOid()))) &&
            ((this.sourceInfoTimeOid==null && other.getSourceInfoTimeOid()==null) || 
             (this.sourceInfoTimeOid!=null &&
              this.sourceInfoTimeOid.equals(other.getSourceInfoTimeOid()))) &&
            ((this.sourceInfoFirst==null && other.getSourceInfoFirst()==null) || 
             (this.sourceInfoFirst!=null &&
              this.sourceInfoFirst.equals(other.getSourceInfoFirst()))) &&
            ((this.sourceInfoLast==null && other.getSourceInfoLast()==null) || 
             (this.sourceInfoLast!=null &&
              this.sourceInfoLast.equals(other.getSourceInfoLast()))) &&
            ((this.sourceInfoAgency==null && other.getSourceInfoAgency()==null) || 
             (this.sourceInfoAgency!=null &&
              this.sourceInfoAgency.equals(other.getSourceInfoAgency()))) &&
            ((this.sourceInfoNoteOid==null && other.getSourceInfoNoteOid()==null) || 
             (this.sourceInfoNoteOid!=null &&
              this.sourceInfoNoteOid.equals(other.getSourceInfoNoteOid()))) &&
            ((this.sourceInfoUser==null && other.getSourceInfoUser()==null) || 
             (this.sourceInfoUser!=null &&
              this.sourceInfoUser.equals(other.getSourceInfoUser()))) &&
            ((this.sourceInfoLine==null && other.getSourceInfoLine()==null) || 
             (this.sourceInfoLine!=null &&
              this.sourceInfoLine.equals(other.getSourceInfoLine()))) &&
            ((this.sourceInfoType==null && other.getSourceInfoType()==null) || 
             (this.sourceInfoType!=null &&
            		 sourceInfoType.equals(other.getSourceInfoType()))&&
            ((this.sourceInfoAgentID==null && other.getSourceInfoAgentID()==null) || 
             (this.sourceInfoAgentID!=null &&
              this.sourceInfoAgentID.equals(other.getSourceInfoAgentID())))) &&
            ((this.sourceInfoAgentFirst==null && other.getSourceInfoAgentFirst()==null) || 
             (this.sourceInfoAgentFirst!=null &&
              this.sourceInfoAgentFirst.equals(other.getSourceInfoAgentFirst()))) &&
            ((this.sourceInfoAgentLast==null && other.getSourceInfoAgentLast()==null) || 
             (this.sourceInfoAgentLast!=null &&
              this.sourceInfoAgentLast.equals(other.getSourceInfoAgentLast()))) &&
        	((this.sourceInfoConstraint==null && other.getSourceInfoConstraint()==null) || 
             (this.sourceInfoConstraint!=null &&
              this.sourceInfoConstraint.equals(other.getSourceInfoConstraint()))) &&
            ((this.sourceAgentHierarchy==null && other.getSourceAgentHierarchy()==null) || 
	         (this.sourceAgentHierarchy!=null &&
	          this.sourceAgentHierarchy.equals(other.getSourceAgentHierarchy()))) &&
	        ((this.sourceLOBHierarchy==null && other.getSourceLOBHierarchy()==null) || 
	         (this.sourceLOBHierarchy!=null &&
	          this.sourceLOBHierarchy.equals(other.getSourceLOBHierarchy()))) &&
	        ((this.sourceStatus==null && other.getSourceStatus()==null) || 
	         (this.sourceStatus!=null &&
	          this.sourceStatus.equals(other.getSourceStatus()))) &&
	        ((this.sourceTiming==null && other.getSourceTiming()==null) || 
	         (this.sourceTiming!=null &&
	          this.sourceTiming.equals(other.getSourceTiming()))) &&
	        ((this.sourceRole==null && other.getSourceRole()==null) || 
	         (this.sourceRole!=null &&
	        		 sourceRole.equals(other.getSourceRole()))) &&
	        ((this.sourceBypassField==null && other.getSourceBypassField()==null) || 
	         (this.sourceBypassField!=null &&
	          this.sourceBypassField.equals(other.getSourceBypassField()))) &&
	        ((this.sourceOther==null && other.getSourceOther()==null) || 
	         (this.sourceOther!=null &&
	            java.util.Arrays.equals(this.sourceOther, other.getSourceOther()))) &&
	        ((this.sourceInfoCode==null && other.getSourceInfoCode()==null) || 
            (this.sourceInfoCode!=null &&
             this.sourceInfoCode.equals(other.getSourceInfoCode()))) &&
           ((this.sourceInfoLabel==null && other.getSourceInfoLabel()==null) || 
            (this.sourceInfoLabel!=null &&
             this.sourceInfoLabel.equals(other.getSourceInfoLabel()))) &&
           ((this.sourceInfoDateEnd==null && other.getSourceInfoDateEnd()==null) || 
            (this.sourceInfoDateEnd!=null &&
             this.sourceInfoDateEnd.equals(other.getSourceInfoDateEnd()))) &&
           ((this.sourceInfoPlanType==null && other.getSourceInfoPlanType()==null) || 
            (this.sourceInfoPlanType!=null &&
             this.sourceInfoPlanType.equals(other.getSourceInfoPlanType()))) &&
           ((this.sourceInfoPlanPurpose==null && other.getSourceInfoPlanPurpose()==null) || 
            (this.sourceInfoPlanPurpose!=null &&
             this.sourceInfoPlanPurpose.equals(other.getSourceInfoPlanPurpose()))) &&
           ((this.sourceInfoReverseSearch==null && other.getSourceInfoReverseSearch()==null) || 
            (this.sourceInfoReverseSearch!=null &&
             this.sourceInfoReverseSearch.equals(other.getSourceInfoReverseSearch()))) &&
           ((this.sourceInfoFlowInd==null && other.getSourceInfoFlowInd()==null) || 
            (this.sourceInfoFlowInd!=null &&
             this.sourceInfoFlowInd.equals(other.getSourceInfoAccountNumber()))) &&
             ((this.sourceInfoAccountNumber==null && other.getSourceInfoAccountNumber()==null) || 
              (this.sourceInfoAccountNumber!=null &&
               this.sourceInfoAccountNumber.equals(other.getSourceInfoAccountNumber())))&&
               ((this.sourceInfoOutputTrx==null && other.getSourceInfoOutputTrx()==null) || 
                (this.sourceInfoOutputTrx!=null &&
                 this.sourceInfoOutputTrx.equals(other.getSourceInfoOutputTrx())));

        __equalsCalc = null;
        return _equals;
    }

    @XmlTransient
    private boolean __hashCodeCalc = false;
	
    public synchronized int hashCode() {
        if (__hashCodeCalc) {
            return 0;
        }
        __hashCodeCalc = true;
        int _hashCode = 1;
        if (getSourceInfoAction() != null) {
            _hashCode += getSourceInfoAction().hashCode();
        }
        if (getSourceInfoOverride() != null) {
            for (int i=0;
                 i<Array.getLength(getSourceInfoOverride());
                 i++) {
                Object obj = Array.get(getSourceInfoOverride(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getSourceInfoNum() != null) {
            _hashCode += getSourceInfoNum().hashCode();
        }
        if (getSourceInfoDate() != null) {
            _hashCode += getSourceInfoDate().hashCode();
        }
        if (getSourceInfoName() != null) {
            _hashCode += getSourceInfoName().hashCode();
        }
        if (getSourceInfoId() != null) {
            _hashCode += getSourceInfoId().hashCode();
        }
        if (getSourceInfoDate2() != null) {
            _hashCode += getSourceInfoDate2().hashCode();
        }
        if (getSourceInfoOid() != null) {
            _hashCode += getSourceInfoOid().hashCode();
        }
        if (getSourceInfoTimeOid() != null) {
            _hashCode += getSourceInfoTimeOid().hashCode();
        }
        if (getSourceInfoFirst() != null) {
            _hashCode += getSourceInfoFirst().hashCode();
        }
        if (getSourceInfoLast() != null) {
            _hashCode += getSourceInfoLast().hashCode();
        }
        if (getSourceInfoNoteOid() != null) {
            _hashCode += getSourceInfoNoteOid().hashCode();
        }
        if (getSourceInfoUser() != null) {
            _hashCode += getSourceInfoUser().hashCode();
        }
        if (getSourceInfoLine() != null) {
            _hashCode += getSourceInfoLine().hashCode();
        }
        if (getSourceInfoAgentID() != null) {
            _hashCode += getSourceInfoAgentID().hashCode();
        }
        if (getSourceInfoAgentFirst() != null) {
            _hashCode += getSourceInfoAgentFirst().hashCode();
        }
        if (getSourceInfoAgentLast() != null) {
            _hashCode += getSourceInfoAgentLast().hashCode();
        }
        if (getSourceInfoAgency() != null) {
            _hashCode += getSourceInfoAgency().hashCode();
        }
        if (getSourceInfoType() != null) {
            for (int i=0;
                 i<Array.getLength(getSourceInfoType());
                 i++) {
                Object obj = Array.get(getSourceInfoType(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getSourceInfoConstraint() != null) {
            _hashCode += getSourceInfoConstraint().hashCode();
        }
        if (getSourceAgentHierarchy() != null) {
            _hashCode += getSourceAgentHierarchy().hashCode();
        }
        if (getSourceLOBHierarchy() != null) {
            _hashCode += getSourceLOBHierarchy().hashCode();
        }
        if (getSourceStatus() != null) {
            _hashCode += getSourceStatus().hashCode();
        }
        if (getSourceTiming() != null) {
            _hashCode += getSourceTiming().hashCode();
        }
        if (getSourceRole() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getSourceRole());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getSourceRole(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getSourceBypassField() != null) {
            _hashCode += getSourceBypassField().hashCode();
        }
        if (getSourceOther() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getSourceOther());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getSourceOther(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getSourceInfoCode() != null) {
            _hashCode += getSourceInfoCode().hashCode();
        }
        if (getSourceInfoLabel() != null) {
            _hashCode += getSourceInfoLabel().hashCode();
        }
        if (getSourceInfoDateEnd() != null) {
            _hashCode += getSourceInfoDateEnd().hashCode();
        }
        if (getSourceInfoPlanType() != null) {
            _hashCode += getSourceInfoPlanType().hashCode();
        }
        if (getSourceInfoPlanPurpose() != null) {
            _hashCode += getSourceInfoPlanPurpose().hashCode();
        }
        if (getSourceInfoReverseSearch() != null) {
            _hashCode += getSourceInfoReverseSearch().hashCode();
        }
        if (getSourceInfoFlowInd() != null) {
            _hashCode += getSourceInfoFlowInd().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(PlanInfo.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>TXLife>TXLifeRequest>SourceInfo"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoAction");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "noteAction"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//          elemField.setFieldName("sourceInfoOverride");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "SourceInfoOverride"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeRequest>SourceInfo>SourceInfoOverride"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoNum");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoNum"));
//        elemField.setXmlType(new javax.xml.namespace.QName("", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoDate");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoDate"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("noteDate");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "noteDate"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("historyDate");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "historyDate"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);       
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("agentDetailLevel");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "agentDetailLevel"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoName");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoName"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoId");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoId"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoOid");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoOid"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoTimeOid");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoTimeOid"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoFirst");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoFirst"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoLast");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoLast"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoNoteOid");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "noteOid"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoUser");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "noteUser"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoLine");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "noteText"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoAgentID");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoAgentID"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoAgentFirst");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoAgentFirst"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoAgentLast");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoAgentLast"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoAgency");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoAgency"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoType");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "SourceInfoType"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setNillable(true);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "item"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoConstraint");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoConstraint"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceAgentHierarchy");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "SourceAgentHierarchy"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeRequest>SourceInfo>SourceAgentHierarchy"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceLOBHierarchy");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "SourceLOBHierarchy"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeRequest>SourceInfo>SourceLOBHierarchy"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceStatus");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "SourceStatus"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeRequest>SourceInfo>SourceStatus"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceTiming");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "SourceTiming"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeRequest>SourceInfo>SourceTiming"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceRole");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "SourceRole"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "roleSelected"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceBypassField");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "SourceBypassField"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeRequest>SourceInfo>SourceBypassField"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceOther");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "SourceOther"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeRequest>SourceInfo>SourceOther>OtherConstraint"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "OtherConstraint"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoCode");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoCode"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoLabel");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoLabel"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoDateEnd");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoDateEnd"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoPlanType");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoPlanType"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoPlanPurpose");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoPlanPurpose"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoReverseSearch");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoReverseSearch"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoFlowInd");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoFlowInd"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoAccountNumber");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoAccountNumber"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoOutputTrx");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoOutputTrx"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceProcessType");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceProcessType"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("hierSelectedOid");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "hierSelectedOid"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//    }
//
//    /**
//     * Return type metadata object
//     */
//    public static org.apache.axis.description.TypeDesc getTypeDesc() {
//        return typeDesc;
//    }
//
//    /**
//     * Get Custom Serializer
//     */
//    public static org.apache.axis.encoding.Serializer getSerializer(
//           String mechType, 
//           Class _javaType,  
//           javax.xml.namespace.QName _xmlType) {
//        return 
//          new  org.apache.axis.encoding.ser.BeanSerializer(
//            _javaType, _xmlType, typeDesc);
//    }
//
//    /**
//     * Get Custom Deserializer
//     */
//    public static org.apache.axis.encoding.Deserializer getDeserializer(
//           String mechType, 
//           Class _javaType,  
//           javax.xml.namespace.QName _xmlType) {
//        return 
//          new  org.apache.axis.encoding.ser.BeanDeserializer(
//            _javaType, _xmlType, typeDesc);
//    }

	public void setSourceProcessType(String sourceProcessType) {
		this.sourceProcessType = sourceProcessType;
		
	}

}
