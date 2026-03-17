package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;
import java.sql.Timestamp;
import java.sql.Time;

import com.csc.fsg.life.biz.meta.*;
import com.csc.fsg.life.context.UserContextAware;


/**'
   Data transfer interface that represents data in the TOBNO table.
**/
public interface TobnoModel 
	extends UserContextAware{

	/**
	 *  Sets a new value to the companyCode property.  
	 *  @param value New value for companyCode property.
	 *  @see #getCompanyCode
	 */
	public void setCompanyCode(String value);
	
	/**
	 *  Returns the current value of the companyCode property.
	 *  @return The value of the companyCode property.
	 *  @see #setCompanyCode
	 */
	@MetaData (size=3)	
	public String getCompanyCode();
	
	/**
	 *  Sets a new value to the stateCode property.  
	 *  @param value New value for stateCode property.
	 *  @see #getStateCode
	 */
	public void setStateCode(String value);
	
	/**
	 *  Returns the current value of the stateCode property.
	 *  @return The value of the stateCode property.
	 *  @see #setStateCode
	 */
	@MetaData (size=3)	
	public String getStateCode();
	
	/**
	 *  Sets a new value to the payNameCode property.  
	 *  @param value New value for payNameCode property.
	 *  @see #getPayNameCode
	 */
	public void setPayNameCode(String value);
	
	/**
	 *  Returns the current value of the payNameCode property.
	 *  @return The value of the payNameCode property.
	 *  @see #setPayNameCode
	 */
	@MetaData (size=1)	
	public String getPayNameCode();
	
	/**
	 *  Sets a new value to the effectiveDate property.  
	 *  @param value New value for effectiveDate property.
	 *  @see #getEffectiveDate
	 */
	public void setEffectiveDate(Date value);
	
	/**
	 *  Returns the current value of the effectiveDate property.
	 *  @return The value of the effectiveDate property.
	 *  @see #setEffectiveDate
	 */
	public Date getEffectiveDate();
	
	/**
	 *  Sets a new value to the regulation property.  
	 *  @param value New value for regulation property.
	 *  @see #getRegulation
	 */
	public void setRegulation(String value);
	
	/**
	 *  Returns the current value of the regulation property.
	 *  @return The value of the regulation property.
	 *  @see #setRegulation
	 */
	@MetaData (size=6)	
	public String getRegulation();
	
	/**
	 *  Sets a new value to the userArea property.  
	 *  @param value New value for userArea property.
	 *  @see #getUserArea
	 */
	public void setUserArea(String value);
	
	/**
	 *  Returns the current value of the userArea property.
	 *  @return The value of the userArea property.
	 *  @see #setUserArea
	 */
	@MetaData (size=8)	
	public String getUserArea();
	
	/**
	 *  Sets a new value to the participation property.  
	 *  @param value New value for participation property.
	 *  @see #getParticipation
	 */
	public void setParticipation(String value);
	
	/**
	 *  Returns the current value of the participation property.
	 *  @return The value of the participation property.
	 *  @see #setParticipation
	 */
	@MetaData (size=1)	
	public String getParticipation();
	
	/**
	 *  Sets a new value to the participationEffDte property.  
	 *  @param value New value for participationEffDte property.
	 *  @see #getParticipationEffDte
	 */
	public void setParticipationEffDte(Date value);
	
	/**
	 *  Returns the current value of the participationEffDte property.
	 *  @return The value of the participationEffDte property.
	 *  @see #setParticipationEffDte
	 */
	public Date getParticipationEffDte();
	
	/**
	 *  Sets a new value to the windowsDays property.  
	 *  @param value New value for windowsDays property.
	 *  @see #getWindowsDays
	 */
	public void setWindowsDays(Integer value);
	
	/**
	 *  Returns the current value of the windowsDays property.
	 *  @return The value of the windowsDays property.
	 *  @see #setWindowsDays
	 */
	@MetaData (size=5)	
	public Integer getWindowsDays();
	
	/**
	 *  Sets a new value to the stateReciprocity1 property.  
	 *  @param value New value for stateReciprocity1 property.
	 *  @see #getStateReciprocity1
	 */
	public void setStateReciprocity1(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity1 property.
	 *  @return The value of the stateReciprocity1 property.
	 *  @see #setStateReciprocity1
	 */
	@MetaData (size=4)	
	public String getStateReciprocity1();
	
	/**
	 *  Sets a new value to the stateReciprocity2 property.  
	 *  @param value New value for stateReciprocity2 property.
	 *  @see #getStateReciprocity2
	 */
	public void setStateReciprocity2(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity2 property.
	 *  @return The value of the stateReciprocity2 property.
	 *  @see #setStateReciprocity2
	 */
	@MetaData (size=4)	
	public String getStateReciprocity2();
	
	/**
	 *  Sets a new value to the stateReciprocity3 property.  
	 *  @param value New value for stateReciprocity3 property.
	 *  @see #getStateReciprocity3
	 */
	public void setStateReciprocity3(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity3 property.
	 *  @return The value of the stateReciprocity3 property.
	 *  @see #setStateReciprocity3
	 */
	@MetaData (size=4)	
	public String getStateReciprocity3();
	
	/**
	 *  Sets a new value to the stateReciprocity4 property.  
	 *  @param value New value for stateReciprocity4 property.
	 *  @see #getStateReciprocity4
	 */
	public void setStateReciprocity4(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity4 property.
	 *  @return The value of the stateReciprocity4 property.
	 *  @see #setStateReciprocity4
	 */
	@MetaData (size=4)	
	public String getStateReciprocity4();
	
	/**
	 *  Sets a new value to the stateReciprocity5 property.  
	 *  @param value New value for stateReciprocity5 property.
	 *  @see #getStateReciprocity5
	 */
	public void setStateReciprocity5(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity5 property.
	 *  @return The value of the stateReciprocity5 property.
	 *  @see #setStateReciprocity5
	 */
	@MetaData (size=4)	
	public String getStateReciprocity5();
	
	/**
	 *  Sets a new value to the stateReciprocity6 property.  
	 *  @param value New value for stateReciprocity6 property.
	 *  @see #getStateReciprocity6
	 */
	public void setStateReciprocity6(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity6 property.
	 *  @return The value of the stateReciprocity6 property.
	 *  @see #setStateReciprocity6
	 */
	@MetaData (size=4)	
	public String getStateReciprocity6();
	
	/**
	 *  Sets a new value to the stateReciprocity7 property.  
	 *  @param value New value for stateReciprocity7 property.
	 *  @see #getStateReciprocity7
	 */
	public void setStateReciprocity7(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity7 property.
	 *  @return The value of the stateReciprocity7 property.
	 *  @see #setStateReciprocity7
	 */
	@MetaData (size=4)	
	public String getStateReciprocity7();
	
	/**
	 *  Sets a new value to the stateReciprocity8 property.  
	 *  @param value New value for stateReciprocity8 property.
	 *  @see #getStateReciprocity8
	 */
	public void setStateReciprocity8(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity8 property.
	 *  @return The value of the stateReciprocity8 property.
	 *  @see #setStateReciprocity8
	 */
	@MetaData (size=4)	
	public String getStateReciprocity8();
	
	/**
	 *  Sets a new value to the stateReciprocity9 property.  
	 *  @param value New value for stateReciprocity9 property.
	 *  @see #getStateReciprocity9
	 */
	public void setStateReciprocity9(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity9 property.
	 *  @return The value of the stateReciprocity9 property.
	 *  @see #setStateReciprocity9
	 */
	@MetaData (size=4)	
	public String getStateReciprocity9();
	
	/**
	 *  Sets a new value to the stateReciprocity10 property.  
	 *  @param value New value for stateReciprocity10 property.
	 *  @see #getStateReciprocity10
	 */
	public void setStateReciprocity10(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity10 property.
	 *  @return The value of the stateReciprocity10 property.
	 *  @see #setStateReciprocity10
	 */
	@MetaData (size=4)	
	public String getStateReciprocity10();
	
	/**
	 *  Sets a new value to the stateReciprocity11 property.  
	 *  @param value New value for stateReciprocity11 property.
	 *  @see #getStateReciprocity11
	 */
	public void setStateReciprocity11(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity11 property.
	 *  @return The value of the stateReciprocity11 property.
	 *  @see #setStateReciprocity11
	 */
	@MetaData (size=4)	
	public String getStateReciprocity11();
	
	/**
	 *  Sets a new value to the stateReciprocity12 property.  
	 *  @param value New value for stateReciprocity12 property.
	 *  @see #getStateReciprocity12
	 */
	public void setStateReciprocity12(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity12 property.
	 *  @return The value of the stateReciprocity12 property.
	 *  @see #setStateReciprocity12
	 */
	@MetaData (size=4)	
	public String getStateReciprocity12();
	
	/**
	 *  Sets a new value to the stateReciprocity13 property.  
	 *  @param value New value for stateReciprocity13 property.
	 *  @see #getStateReciprocity13
	 */
	public void setStateReciprocity13(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity13 property.
	 *  @return The value of the stateReciprocity13 property.
	 *  @see #setStateReciprocity13
	 */
	@MetaData (size=4)	
	public String getStateReciprocity13();
	
	/**
	 *  Sets a new value to the stateReciprocity14 property.  
	 *  @param value New value for stateReciprocity14 property.
	 *  @see #getStateReciprocity14
	 */
	public void setStateReciprocity14(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity14 property.
	 *  @return The value of the stateReciprocity14 property.
	 *  @see #setStateReciprocity14
	 */
	@MetaData (size=4)	
	public String getStateReciprocity14();
	
	/**
	 *  Sets a new value to the stateReciprocity15 property.  
	 *  @param value New value for stateReciprocity15 property.
	 *  @see #getStateReciprocity15
	 */
	public void setStateReciprocity15(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity15 property.
	 *  @return The value of the stateReciprocity15 property.
	 *  @see #setStateReciprocity15
	 */
	@MetaData (size=4)	
	public String getStateReciprocity15();
	
	/**
	 *  Sets a new value to the stateReciprocity16 property.  
	 *  @param value New value for stateReciprocity16 property.
	 *  @see #getStateReciprocity16
	 */
	public void setStateReciprocity16(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity16 property.
	 *  @return The value of the stateReciprocity16 property.
	 *  @see #setStateReciprocity16
	 */
	@MetaData (size=4)	
	public String getStateReciprocity16();
	
	/**
	 *  Sets a new value to the stateReciprocity17 property.  
	 *  @param value New value for stateReciprocity17 property.
	 *  @see #getStateReciprocity17
	 */
	public void setStateReciprocity17(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity17 property.
	 *  @return The value of the stateReciprocity17 property.
	 *  @see #setStateReciprocity17
	 */
	@MetaData (size=4)	
	public String getStateReciprocity17();
	
	/**
	 *  Sets a new value to the stateReciprocity18 property.  
	 *  @param value New value for stateReciprocity18 property.
	 *  @see #getStateReciprocity18
	 */
	public void setStateReciprocity18(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity18 property.
	 *  @return The value of the stateReciprocity18 property.
	 *  @see #setStateReciprocity18
	 */
	@MetaData (size=4)	
	public String getStateReciprocity18();
	
	/**
	 *  Sets a new value to the stateReciprocity19 property.  
	 *  @param value New value for stateReciprocity19 property.
	 *  @see #getStateReciprocity19
	 */
	public void setStateReciprocity19(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity19 property.
	 *  @return The value of the stateReciprocity19 property.
	 *  @see #setStateReciprocity19
	 */
	@MetaData (size=4)	
	public String getStateReciprocity19();
	
	/**
	 *  Sets a new value to the stateReciprocity20 property.  
	 *  @param value New value for stateReciprocity20 property.
	 *  @see #getStateReciprocity20
	 */
	public void setStateReciprocity20(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity20 property.
	 *  @return The value of the stateReciprocity20 property.
	 *  @see #setStateReciprocity20
	 */
	@MetaData (size=4)	
	public String getStateReciprocity20();
	
	/**
	 *  Sets a new value to the stateReciprocity21 property.  
	 *  @param value New value for stateReciprocity21 property.
	 *  @see #getStateReciprocity21
	 */
	public void setStateReciprocity21(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity21 property.
	 *  @return The value of the stateReciprocity21 property.
	 *  @see #setStateReciprocity21
	 */
	@MetaData (size=4)	
	public String getStateReciprocity21();
	
	/**
	 *  Sets a new value to the stateReciprocity22 property.  
	 *  @param value New value for stateReciprocity22 property.
	 *  @see #getStateReciprocity22
	 */
	public void setStateReciprocity22(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity22 property.
	 *  @return The value of the stateReciprocity22 property.
	 *  @see #setStateReciprocity22
	 */
	@MetaData (size=4)	
	public String getStateReciprocity22();
	
	/**
	 *  Sets a new value to the stateReciprocity23 property.  
	 *  @param value New value for stateReciprocity23 property.
	 *  @see #getStateReciprocity23
	 */
	public void setStateReciprocity23(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity23 property.
	 *  @return The value of the stateReciprocity23 property.
	 *  @see #setStateReciprocity23
	 */
	@MetaData (size=4)	
	public String getStateReciprocity23();
	
	/**
	 *  Sets a new value to the stateReciprocity24 property.  
	 *  @param value New value for stateReciprocity24 property.
	 *  @see #getStateReciprocity24
	 */
	public void setStateReciprocity24(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity24 property.
	 *  @return The value of the stateReciprocity24 property.
	 *  @see #setStateReciprocity24
	 */
	@MetaData (size=4)	
	public String getStateReciprocity24();
	
	/**
	 *  Sets a new value to the stateReciprocity25 property.  
	 *  @param value New value for stateReciprocity25 property.
	 *  @see #getStateReciprocity25
	 */
	public void setStateReciprocity25(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity25 property.
	 *  @return The value of the stateReciprocity25 property.
	 *  @see #setStateReciprocity25
	 */
	@MetaData (size=4)	
	public String getStateReciprocity25();
	
	/**
	 *  Sets a new value to the stateReciprocity26 property.  
	 *  @param value New value for stateReciprocity26 property.
	 *  @see #getStateReciprocity26
	 */
	public void setStateReciprocity26(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity26 property.
	 *  @return The value of the stateReciprocity26 property.
	 *  @see #setStateReciprocity26
	 */
	@MetaData (size=4)	
	public String getStateReciprocity26();
	
	/**
	 *  Sets a new value to the stateReciprocity27 property.  
	 *  @param value New value for stateReciprocity27 property.
	 *  @see #getStateReciprocity27
	 */
	public void setStateReciprocity27(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity27 property.
	 *  @return The value of the stateReciprocity27 property.
	 *  @see #setStateReciprocity27
	 */
	@MetaData (size=4)	
	public String getStateReciprocity27();
	
	/**
	 *  Sets a new value to the stateReciprocity28 property.  
	 *  @param value New value for stateReciprocity28 property.
	 *  @see #getStateReciprocity28
	 */
	public void setStateReciprocity28(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity28 property.
	 *  @return The value of the stateReciprocity28 property.
	 *  @see #setStateReciprocity28
	 */
	@MetaData (size=4)	
	public String getStateReciprocity28();
	
	/**
	 *  Sets a new value to the stateReciprocity29 property.  
	 *  @param value New value for stateReciprocity29 property.
	 *  @see #getStateReciprocity29
	 */
	public void setStateReciprocity29(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity29 property.
	 *  @return The value of the stateReciprocity29 property.
	 *  @see #setStateReciprocity29
	 */
	@MetaData (size=4)	
	public String getStateReciprocity29();
	
	/**
	 *  Sets a new value to the stateReciprocity30 property.  
	 *  @param value New value for stateReciprocity30 property.
	 *  @see #getStateReciprocity30
	 */
	public void setStateReciprocity30(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity30 property.
	 *  @return The value of the stateReciprocity30 property.
	 *  @see #setStateReciprocity30
	 */
	@MetaData (size=4)	
	public String getStateReciprocity30();
	
	/**
	 *  Sets a new value to the stateReciprocity31 property.  
	 *  @param value New value for stateReciprocity31 property.
	 *  @see #getStateReciprocity31
	 */
	public void setStateReciprocity31(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity31 property.
	 *  @return The value of the stateReciprocity31 property.
	 *  @see #setStateReciprocity31
	 */
	@MetaData (size=4)	
	public String getStateReciprocity31();
	
	/**
	 *  Sets a new value to the stateReciprocity32 property.  
	 *  @param value New value for stateReciprocity32 property.
	 *  @see #getStateReciprocity32
	 */
	public void setStateReciprocity32(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity32 property.
	 *  @return The value of the stateReciprocity32 property.
	 *  @see #setStateReciprocity32
	 */
	@MetaData (size=4)	
	public String getStateReciprocity32();
	
	/**
	 *  Sets a new value to the stateReciprocity33 property.  
	 *  @param value New value for stateReciprocity33 property.
	 *  @see #getStateReciprocity33
	 */
	public void setStateReciprocity33(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity33 property.
	 *  @return The value of the stateReciprocity33 property.
	 *  @see #setStateReciprocity33
	 */
	@MetaData (size=4)	
	public String getStateReciprocity33();
	
	/**
	 *  Sets a new value to the stateReciprocity34 property.  
	 *  @param value New value for stateReciprocity34 property.
	 *  @see #getStateReciprocity34
	 */
	public void setStateReciprocity34(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity34 property.
	 *  @return The value of the stateReciprocity34 property.
	 *  @see #setStateReciprocity34
	 */
	@MetaData (size=4)	
	public String getStateReciprocity34();
	
	/**
	 *  Sets a new value to the stateReciprocity35 property.  
	 *  @param value New value for stateReciprocity35 property.
	 *  @see #getStateReciprocity35
	 */
	public void setStateReciprocity35(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity35 property.
	 *  @return The value of the stateReciprocity35 property.
	 *  @see #setStateReciprocity35
	 */
	@MetaData (size=4)	
	public String getStateReciprocity35();
	
	/**
	 *  Sets a new value to the stateReciprocity36 property.  
	 *  @param value New value for stateReciprocity36 property.
	 *  @see #getStateReciprocity36
	 */
	public void setStateReciprocity36(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity36 property.
	 *  @return The value of the stateReciprocity36 property.
	 *  @see #setStateReciprocity36
	 */
	@MetaData (size=4)	
	public String getStateReciprocity36();
	
	/**
	 *  Sets a new value to the stateReciprocity37 property.  
	 *  @param value New value for stateReciprocity37 property.
	 *  @see #getStateReciprocity37
	 */
	public void setStateReciprocity37(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity37 property.
	 *  @return The value of the stateReciprocity37 property.
	 *  @see #setStateReciprocity37
	 */
	@MetaData (size=4)	
	public String getStateReciprocity37();
	
	/**
	 *  Sets a new value to the stateReciprocity38 property.  
	 *  @param value New value for stateReciprocity38 property.
	 *  @see #getStateReciprocity38
	 */
	public void setStateReciprocity38(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity38 property.
	 *  @return The value of the stateReciprocity38 property.
	 *  @see #setStateReciprocity38
	 */
	@MetaData (size=4)	
	public String getStateReciprocity38();
	
	/**
	 *  Sets a new value to the stateReciprocity39 property.  
	 *  @param value New value for stateReciprocity39 property.
	 *  @see #getStateReciprocity39
	 */
	public void setStateReciprocity39(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity39 property.
	 *  @return The value of the stateReciprocity39 property.
	 *  @see #setStateReciprocity39
	 */
	@MetaData (size=4)	
	public String getStateReciprocity39();
	
	/**
	 *  Sets a new value to the stateReciprocity40 property.  
	 *  @param value New value for stateReciprocity40 property.
	 *  @see #getStateReciprocity40
	 */
	public void setStateReciprocity40(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity40 property.
	 *  @return The value of the stateReciprocity40 property.
	 *  @see #setStateReciprocity40
	 */
	@MetaData (size=4)	
	public String getStateReciprocity40();
	
	/**
	 *  Sets a new value to the stateReciprocity41 property.  
	 *  @param value New value for stateReciprocity41 property.
	 *  @see #getStateReciprocity41
	 */
	public void setStateReciprocity41(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity41 property.
	 *  @return The value of the stateReciprocity41 property.
	 *  @see #setStateReciprocity41
	 */
	@MetaData (size=4)	
	public String getStateReciprocity41();
	
	/**
	 *  Sets a new value to the stateReciprocity42 property.  
	 *  @param value New value for stateReciprocity42 property.
	 *  @see #getStateReciprocity42
	 */
	public void setStateReciprocity42(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity42 property.
	 *  @return The value of the stateReciprocity42 property.
	 *  @see #setStateReciprocity42
	 */
	@MetaData (size=4)	
	public String getStateReciprocity42();
	
	/**
	 *  Sets a new value to the stateReciprocity43 property.  
	 *  @param value New value for stateReciprocity43 property.
	 *  @see #getStateReciprocity43
	 */
	public void setStateReciprocity43(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity43 property.
	 *  @return The value of the stateReciprocity43 property.
	 *  @see #setStateReciprocity43
	 */
	@MetaData (size=4)	
	public String getStateReciprocity43();
	
	/**
	 *  Sets a new value to the stateReciprocity44 property.  
	 *  @param value New value for stateReciprocity44 property.
	 *  @see #getStateReciprocity44
	 */
	public void setStateReciprocity44(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity44 property.
	 *  @return The value of the stateReciprocity44 property.
	 *  @see #setStateReciprocity44
	 */
	@MetaData (size=4)	
	public String getStateReciprocity44();
	
	/**
	 *  Sets a new value to the stateReciprocity45 property.  
	 *  @param value New value for stateReciprocity45 property.
	 *  @see #getStateReciprocity45
	 */
	public void setStateReciprocity45(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity45 property.
	 *  @return The value of the stateReciprocity45 property.
	 *  @see #setStateReciprocity45
	 */
	@MetaData (size=4)	
	public String getStateReciprocity45();
	
	/**
	 *  Sets a new value to the stateReciprocity46 property.  
	 *  @param value New value for stateReciprocity46 property.
	 *  @see #getStateReciprocity46
	 */
	public void setStateReciprocity46(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity46 property.
	 *  @return The value of the stateReciprocity46 property.
	 *  @see #setStateReciprocity46
	 */
	@MetaData (size=4)	
	public String getStateReciprocity46();
	
	/**
	 *  Sets a new value to the stateReciprocity47 property.  
	 *  @param value New value for stateReciprocity47 property.
	 *  @see #getStateReciprocity47
	 */
	public void setStateReciprocity47(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity47 property.
	 *  @return The value of the stateReciprocity47 property.
	 *  @see #setStateReciprocity47
	 */
	@MetaData (size=4)	
	public String getStateReciprocity47();
	
	/**
	 *  Sets a new value to the stateReciprocity48 property.  
	 *  @param value New value for stateReciprocity48 property.
	 *  @see #getStateReciprocity48
	 */
	public void setStateReciprocity48(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity48 property.
	 *  @return The value of the stateReciprocity48 property.
	 *  @see #setStateReciprocity48
	 */
	@MetaData (size=4)	
	public String getStateReciprocity48();
	
	/**
	 *  Sets a new value to the stateReciprocity49 property.  
	 *  @param value New value for stateReciprocity49 property.
	 *  @see #getStateReciprocity49
	 */
	public void setStateReciprocity49(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity49 property.
	 *  @return The value of the stateReciprocity49 property.
	 *  @see #setStateReciprocity49
	 */
	@MetaData (size=4)	
	public String getStateReciprocity49();
	
	/**
	 *  Sets a new value to the stateReciprocity50 property.  
	 *  @param value New value for stateReciprocity50 property.
	 *  @see #getStateReciprocity50
	 */
	public void setStateReciprocity50(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity50 property.
	 *  @return The value of the stateReciprocity50 property.
	 *  @see #setStateReciprocity50
	 */
	@MetaData (size=4)	
	public String getStateReciprocity50();
	
	/**
	 *  Sets a new value to the stateReciprocity51 property.  
	 *  @param value New value for stateReciprocity51 property.
	 *  @see #getStateReciprocity51
	 */
	public void setStateReciprocity51(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity51 property.
	 *  @return The value of the stateReciprocity51 property.
	 *  @see #setStateReciprocity51
	 */
	@MetaData (size=4)	
	public String getStateReciprocity51();
	
	/**
	 *  Sets a new value to the stateReciprocity52 property.  
	 *  @param value New value for stateReciprocity52 property.
	 *  @see #getStateReciprocity52
	 */
	public void setStateReciprocity52(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity52 property.
	 *  @return The value of the stateReciprocity52 property.
	 *  @see #setStateReciprocity52
	 */
	@MetaData (size=4)	
	public String getStateReciprocity52();
	
	/**
	 *  Sets a new value to the stateReciprocity53 property.  
	 *  @param value New value for stateReciprocity53 property.
	 *  @see #getStateReciprocity53
	 */
	public void setStateReciprocity53(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity53 property.
	 *  @return The value of the stateReciprocity53 property.
	 *  @see #setStateReciprocity53
	 */
	@MetaData (size=4)	
	public String getStateReciprocity53();
	
	/**
	 *  Sets a new value to the stateReciprocity54 property.  
	 *  @param value New value for stateReciprocity54 property.
	 *  @see #getStateReciprocity54
	 */
	public void setStateReciprocity54(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity54 property.
	 *  @return The value of the stateReciprocity54 property.
	 *  @see #setStateReciprocity54
	 */
	@MetaData (size=4)	
	public String getStateReciprocity54();
	
	/**
	 *  Sets a new value to the stateReciprocity55 property.  
	 *  @param value New value for stateReciprocity55 property.
	 *  @see #getStateReciprocity55
	 */
	public void setStateReciprocity55(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity55 property.
	 *  @return The value of the stateReciprocity55 property.
	 *  @see #setStateReciprocity55
	 */
	@MetaData (size=4)	
	public String getStateReciprocity55();
	
	/**
	 *  Sets a new value to the stateReciprocity56 property.  
	 *  @param value New value for stateReciprocity56 property.
	 *  @see #getStateReciprocity56
	 */
	public void setStateReciprocity56(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity56 property.
	 *  @return The value of the stateReciprocity56 property.
	 *  @see #setStateReciprocity56
	 */
	@MetaData (size=4)	
	public String getStateReciprocity56();
	
	/**
	 *  Sets a new value to the stateReciprocity57 property.  
	 *  @param value New value for stateReciprocity57 property.
	 *  @see #getStateReciprocity57
	 */
	public void setStateReciprocity57(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity57 property.
	 *  @return The value of the stateReciprocity57 property.
	 *  @see #setStateReciprocity57
	 */
	@MetaData (size=4)	
	public String getStateReciprocity57();
	
	/**
	 *  Sets a new value to the stateReciprocity58 property.  
	 *  @param value New value for stateReciprocity58 property.
	 *  @see #getStateReciprocity58
	 */
	public void setStateReciprocity58(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity58 property.
	 *  @return The value of the stateReciprocity58 property.
	 *  @see #setStateReciprocity58
	 */
	@MetaData (size=4)	
	public String getStateReciprocity58();
	
	/**
	 *  Sets a new value to the stateReciprocity59 property.  
	 *  @param value New value for stateReciprocity59 property.
	 *  @see #getStateReciprocity59
	 */
	public void setStateReciprocity59(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity59 property.
	 *  @return The value of the stateReciprocity59 property.
	 *  @see #setStateReciprocity59
	 */
	@MetaData (size=4)	
	public String getStateReciprocity59();
	
	/**
	 *  Sets a new value to the stateReciprocity60 property.  
	 *  @param value New value for stateReciprocity60 property.
	 *  @see #getStateReciprocity60
	 */
	public void setStateReciprocity60(String value);
	
	/**
	 *  Returns the current value of the stateReciprocity60 property.
	 *  @return The value of the stateReciprocity60 property.
	 *  @see #setStateReciprocity60
	 */
	@MetaData (size=4)	
	public String getStateReciprocity60();
	

}
