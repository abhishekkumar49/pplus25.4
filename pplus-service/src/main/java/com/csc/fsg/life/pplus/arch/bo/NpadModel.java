package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;
import java.sql.Timestamp;
import java.sql.Time;

import com.csc.fsg.life.biz.meta.*;
import com.csc.fsg.life.context.UserContextAware;


/**'
   Data transfer interface that represents data in the NPAD table.
**/
public interface NpadModel 
	extends UserContextAware{

	/**
	 *  Sets a new value to the companyCd property.  
	 *  @param value New value for companyCd property.
	 *  @see #getCompanyCd
	 */
	public void setCompanyCd(String value);
	
	/**
	 *  Returns the current value of the companyCd property.
	 *  @return The value of the companyCd property.
	 *  @see #setCompanyCd
	 */
	@MetaData (size=3)	
	public String getCompanyCd();
	
	/**
	 *  Sets a new value to the policyNumber property.  
	 *  @param value New value for policyNumber property.
	 *  @see #getPolicyNumber
	 */
	public void setPolicyNumber(String value);
	
	/**
	 *  Returns the current value of the policyNumber property.
	 *  @return The value of the policyNumber property.
	 *  @see #setPolicyNumber
	 */
	@MetaData (size=15)	
	public String getPolicyNumber();
	
	/**
	 *  Sets a new value to the agencyNum property.  
	 *  @param value New value for agencyNum property.
	 *  @see #getAgencyNum
	 */
	public void setAgencyNum(String value);
	
	/**
	 *  Returns the current value of the agencyNum property.
	 *  @return The value of the agencyNum property.
	 *  @see #setAgencyNum
	 */
	@MetaData (size=6)	
	public String getAgencyNum();
	
	/**
	 *  Sets a new value to the agentId property.  
	 *  @param value New value for agentId property.
	 *  @see #getAgentId
	 */
	public void setAgentId(String value);
	
	/**
	 *  Returns the current value of the agentId property.
	 *  @return The value of the agentId property.
	 *  @see #setAgentId
	 */
	@MetaData (size=10)	
	public String getAgentId();
	
	/**
	 *  Sets a new value to the noteType property.  
	 *  @param value New value for noteType property.
	 *  @see #getNoteType
	 */
	public void setNoteType(String value);
	
	/**
	 *  Returns the current value of the noteType property.
	 *  @return The value of the noteType property.
	 *  @see #setNoteType
	 */
	@MetaData (size=4)	
	public String getNoteType();
	
	/**
	 *  Sets a new value to the originalOperid property.  
	 *  @param value New value for originalOperid property.
	 *  @see #getOriginalOperid
	 */
	public void setOriginalOperid(String value);
	
	/**
	 *  Returns the current value of the originalOperid property.
	 *  @return The value of the originalOperid property.
	 *  @see #setOriginalOperid
	 */
	@MetaData (size=8)	
	public String getOriginalOperid();
	
	/**
	 *  Sets a new value to the originalDtR property.  
	 *  @param value New value for originalDtR property.
	 *  @see #getOriginalDtR
	 */
	public void setOriginalDtR(Date value);
	
	/**
	 *  Returns the current value of the originalDtR property.
	 *  @return The value of the originalDtR property.
	 *  @see #setOriginalDtR
	 */
	public Date getOriginalDtR();
	
	/**
	 *  Sets a new value to the changedOperid property.  
	 *  @param value New value for changedOperid property.
	 *  @see #getChangedOperid
	 */
	public void setChangedOperid(String value);
	
	/**
	 *  Returns the current value of the changedOperid property.
	 *  @return The value of the changedOperid property.
	 *  @see #setChangedOperid
	 */
	@MetaData (size=8)	
	public String getChangedOperid();
	
	/**
	 *  Sets a new value to the changedDtR property.  
	 *  @param value New value for changedDtR property.
	 *  @see #getChangedDtR
	 */
	public void setChangedDtR(Date value);
	
	/**
	 *  Returns the current value of the changedDtR property.
	 *  @return The value of the changedDtR property.
	 *  @see #setChangedDtR
	 */
	public Date getChangedDtR();
	
	/**
	 *  Sets a new value to the beginDtR property.  
	 *  @param value New value for beginDtR property.
	 *  @see #getBeginDtR
	 */
	public void setBeginDtR(Date value);
	
	/**
	 *  Returns the current value of the beginDtR property.
	 *  @return The value of the beginDtR property.
	 *  @see #setBeginDtR
	 */
	public Date getBeginDtR();
	
	/**
	 *  Sets a new value to the endDtR property.  
	 *  @param value New value for endDtR property.
	 *  @see #getEndDtR
	 */
	public void setEndDtR(Date value);
	
	/**
	 *  Returns the current value of the endDtR property.
	 *  @return The value of the endDtR property.
	 *  @see #setEndDtR
	 */
	public Date getEndDtR();
	
	/**
	 *  Sets a new value to the noteOrigination property.  
	 *  @param value New value for noteOrigination property.
	 *  @see #getNoteOrigination
	 */
	public void setNoteOrigination(String value);
	
	/**
	 *  Returns the current value of the noteOrigination property.
	 *  @return The value of the noteOrigination property.
	 *  @see #setNoteOrigination
	 */
	@MetaData (size=1)	
	public String getNoteOrigination();
	
	/**
	 *  Sets a new value to the noteResolution property.  
	 *  @param value New value for noteResolution property.
	 *  @see #getNoteResolution
	 */
	public void setNoteResolution(String value);
	
	/**
	 *  Returns the current value of the noteResolution property.
	 *  @return The value of the noteResolution property.
	 *  @see #setNoteResolution
	 */
	@MetaData (size=50)	
	public String getNoteResolution();
	
	/**
	 *  Sets a new value to the noteSeverity property.  
	 *  @param value New value for noteSeverity property.
	 *  @see #getNoteSeverity
	 */
	public void setNoteSeverity(String value);
	
	/**
	 *  Returns the current value of the noteSeverity property.
	 *  @return The value of the noteSeverity property.
	 *  @see #setNoteSeverity
	 */
	@MetaData (size=1)	
	public String getNoteSeverity();
	
	/**
	 *  Sets a new value to the notepadData property.  
	 *  @param value New value for notepadData property.
	 *  @see #getNotepadData
	 */
	public void setNotepadData(String value);
	
	/**
	 *  Returns the current value of the notepadData property.
	 *  @return The value of the notepadData property.
	 *  @see #setNotepadData
	 */
	@MetaData (size=19000)	
	public String getNotepadData();
	
	/**
	 *  Sets a new value to the timeStamp property.  
	 *  @param value New value for timeStamp property.
	 *  @see #getTimeStamp
	 */
	public void setTimeStamp(Timestamp value);
	
	/**
	 *  Returns the current value of the timeStamp property.
	 *  @return The value of the timeStamp property.
	 *  @see #setTimeStamp
	 */
	@MetaData (size=26)	
	public Timestamp getTimeStamp();
	

}
