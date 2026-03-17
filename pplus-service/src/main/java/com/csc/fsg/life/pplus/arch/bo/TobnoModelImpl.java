package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/* Modifications: T0199 */

/**
   Data transfer class that represents data in the TOBNO table.
**/
@Alias("TOBNO")
public class TobnoModelImpl 
	extends BusinessRuleModelImpl
	implements TobnoModel
{

	private String companyCode;
	private String stateCode;
	private String payNameCode;
	private Date effectiveDate;
	private String regulation;
	private String userArea;
	private String participation;
	private Date participationEffDte;
	private Integer windowsDays;
	private String stateReciprocity1;
	private String stateReciprocity2;
	private String stateReciprocity3;
	private String stateReciprocity4;
	private String stateReciprocity5;
	private String stateReciprocity6;
	private String stateReciprocity7;
	private String stateReciprocity8;
	private String stateReciprocity9;
	private String stateReciprocity10;
	private String stateReciprocity11;
	private String stateReciprocity12;
	private String stateReciprocity13;
	private String stateReciprocity14;
	private String stateReciprocity15;
	private String stateReciprocity16;
	private String stateReciprocity17;
	private String stateReciprocity18;
	private String stateReciprocity19;
	private String stateReciprocity20;
	private String stateReciprocity21;
	private String stateReciprocity22;
	private String stateReciprocity23;
	private String stateReciprocity24;
	private String stateReciprocity25;
	private String stateReciprocity26;
	private String stateReciprocity27;
	private String stateReciprocity28;
	private String stateReciprocity29;
	private String stateReciprocity30;
	private String stateReciprocity31;
	private String stateReciprocity32;
	private String stateReciprocity33;
	private String stateReciprocity34;
	private String stateReciprocity35;
	private String stateReciprocity36;
	private String stateReciprocity37;
	private String stateReciprocity38;
	private String stateReciprocity39;
	private String stateReciprocity40;
	private String stateReciprocity41;
	private String stateReciprocity42;
	private String stateReciprocity43;
	private String stateReciprocity44;
	private String stateReciprocity45;
	private String stateReciprocity46;
	private String stateReciprocity47;
	private String stateReciprocity48;
	private String stateReciprocity49;
	private String stateReciprocity50;
	private String stateReciprocity51;
	private String stateReciprocity52;
	private String stateReciprocity53;
	private String stateReciprocity54;
	private String stateReciprocity55;
	private String stateReciprocity56;
	private String stateReciprocity57;
	private String stateReciprocity58;
	private String stateReciprocity59;
	private String stateReciprocity60;

	/**
	   Creates a new TobnoModelImpl object.
	**/
	public TobnoModelImpl()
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
	   Creates a new TobnoModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public TobnoModelImpl(TobnoModel model)
	{
		companyCode = model.getCompanyCode();
		stateCode = model.getStateCode();
		payNameCode = model.getPayNameCode();
		effectiveDate = model.getEffectiveDate();
		regulation = model.getRegulation();
		userArea = model.getUserArea();
		participation = model.getParticipation();
		participationEffDte = model.getParticipationEffDte();
		windowsDays = model.getWindowsDays();
		stateReciprocity1 = model.getStateReciprocity1();
		stateReciprocity2 = model.getStateReciprocity2();
		stateReciprocity3 = model.getStateReciprocity3();
		stateReciprocity4 = model.getStateReciprocity4();
		stateReciprocity5 = model.getStateReciprocity5();
		stateReciprocity6 = model.getStateReciprocity6();
		stateReciprocity7 = model.getStateReciprocity7();
		stateReciprocity8 = model.getStateReciprocity8();
		stateReciprocity9 = model.getStateReciprocity9();
		stateReciprocity10 = model.getStateReciprocity10();
		stateReciprocity11 = model.getStateReciprocity11();
		stateReciprocity12 = model.getStateReciprocity12();
		stateReciprocity13 = model.getStateReciprocity13();
		stateReciprocity14 = model.getStateReciprocity14();
		stateReciprocity15 = model.getStateReciprocity15();
		stateReciprocity16 = model.getStateReciprocity16();
		stateReciprocity17 = model.getStateReciprocity17();
		stateReciprocity18 = model.getStateReciprocity18();
		stateReciprocity19 = model.getStateReciprocity19();
		stateReciprocity20 = model.getStateReciprocity20();
		stateReciprocity21 = model.getStateReciprocity21();
		stateReciprocity22 = model.getStateReciprocity22();
		stateReciprocity23 = model.getStateReciprocity23();
		stateReciprocity24 = model.getStateReciprocity24();
		stateReciprocity25 = model.getStateReciprocity25();
		stateReciprocity26 = model.getStateReciprocity26();
		stateReciprocity27 = model.getStateReciprocity27();
		stateReciprocity28 = model.getStateReciprocity28();
		stateReciprocity29 = model.getStateReciprocity29();
		stateReciprocity30 = model.getStateReciprocity30();
		stateReciprocity31 = model.getStateReciprocity31();
		stateReciprocity32 = model.getStateReciprocity32();
		stateReciprocity33 = model.getStateReciprocity33();
		stateReciprocity34 = model.getStateReciprocity34();
		stateReciprocity35 = model.getStateReciprocity35();
		stateReciprocity36 = model.getStateReciprocity36();
		stateReciprocity37 = model.getStateReciprocity37();
		stateReciprocity38 = model.getStateReciprocity38();
		stateReciprocity39 = model.getStateReciprocity39();
		stateReciprocity40 = model.getStateReciprocity40();
		stateReciprocity41 = model.getStateReciprocity41();
		stateReciprocity42 = model.getStateReciprocity42();
		stateReciprocity43 = model.getStateReciprocity43();
		stateReciprocity44 = model.getStateReciprocity44();
		stateReciprocity45 = model.getStateReciprocity45();
		stateReciprocity46 = model.getStateReciprocity46();
		stateReciprocity47 = model.getStateReciprocity47();
		stateReciprocity48 = model.getStateReciprocity48();
		stateReciprocity49 = model.getStateReciprocity49();
		stateReciprocity50 = model.getStateReciprocity50();
		stateReciprocity51 = model.getStateReciprocity51();
		stateReciprocity52 = model.getStateReciprocity52();
		stateReciprocity53 = model.getStateReciprocity53();
		stateReciprocity54 = model.getStateReciprocity54();
		stateReciprocity55 = model.getStateReciprocity55();
		stateReciprocity56 = model.getStateReciprocity56();
		stateReciprocity57 = model.getStateReciprocity57();
		stateReciprocity58 = model.getStateReciprocity58();
		stateReciprocity59 = model.getStateReciprocity59();
		stateReciprocity60 = model.getStateReciprocity60();
	}

	/**
	 *  Sets a new value to the companyCode property.
	 *	@param value New value for companyCode property.
	 *  @see #getCompanyCode
	 */
	public void setCompanyCode(String value)
	{
		this.companyCode = value;
	}

	/**
	 *  Returns the current value of the companyCode property.
#renderdoc($columnData)
	 *	@return The value of the companyCode property.
	 *  @see #setCompanyCode
	 */
	public String getCompanyCode()
	{
		return this.companyCode;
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
	 *  Sets a new value to the payNameCode property.
	 *	@param value New value for payNameCode property.
	 *  @see #getPayNameCode
	 */
	public void setPayNameCode(String value)
	{
		this.payNameCode = value;
	}

	/**
	 *  Returns the current value of the payNameCode property.
#renderdoc($columnData)
	 *	@return The value of the payNameCode property.
	 *  @see #setPayNameCode
	 */
	public String getPayNameCode()
	{
		return this.payNameCode;
	}	
	
	/**
	 *  Sets a new value to the effectiveDate property.
	 *	@param value New value for effectiveDate property.
	 *  @see #getEffectiveDate
	 */
	public void setEffectiveDate(Date value)
	{
		this.effectiveDate = value;
	}

	/**
	 *  Returns the current value of the effectiveDate property.
#renderdoc($columnData)
	 *	@return The value of the effectiveDate property.
	 *  @see #setEffectiveDate
	 */
	public Date getEffectiveDate()
	{
		return this.effectiveDate;
	}	
	
	/**
	 *  Sets a new value to the regulation property.
	 *	@param value New value for regulation property.
	 *  @see #getRegulation
	 */
	public void setRegulation(String value)
	{
		this.regulation = value;
	}

	/**
	 *  Returns the current value of the regulation property.
#renderdoc($columnData)
	 *	@return The value of the regulation property.
	 *  @see #setRegulation
	 */
	public String getRegulation()
	{
		return this.regulation;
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
	 *  Sets a new value to the participation property.
	 *	@param value New value for participation property.
	 *  @see #getParticipation
	 */
	public void setParticipation(String value)
	{
		this.participation = value;
	}

	/**
	 *  Returns the current value of the participation property.
#renderdoc($columnData)
	 *	@return The value of the participation property.
	 *  @see #setParticipation
	 */
	public String getParticipation()
	{
		return this.participation;
	}	
	
	/**
	 *  Sets a new value to the participationEffDte property.
	 *	@param value New value for participationEffDte property.
	 *  @see #getParticipationEffDte
	 */
	public void setParticipationEffDte(Date value)
	{
		this.participationEffDte = value;
	}

	/**
	 *  Returns the current value of the participationEffDte property.
#renderdoc($columnData)
	 *	@return The value of the participationEffDte property.
	 *  @see #setParticipationEffDte
	 */
	public Date getParticipationEffDte()
	{
		return this.participationEffDte;
	}	
	
	/**
	 *  Sets a new value to the windowsDays property.
	 *	@param value New value for windowsDays property.
	 *  @see #getWindowsDays
	 */
	public void setWindowsDays(Integer value)
	{
		this.windowsDays = value;
	}

	/**
	 *  Returns the current value of the windowsDays property.
#renderdoc($columnData)
	 *	@return The value of the windowsDays property.
	 *  @see #setWindowsDays
	 */
	public Integer getWindowsDays()
	{
		return this.windowsDays;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity1 property.
	 *	@param value New value for stateReciprocity1 property.
	 *  @see #getStateReciprocity1
	 */
	public void setStateReciprocity1(String value)
	{
		this.stateReciprocity1 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity1 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity1 property.
	 *  @see #setStateReciprocity1
	 */
	public String getStateReciprocity1()
	{
		return this.stateReciprocity1;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity2 property.
	 *	@param value New value for stateReciprocity2 property.
	 *  @see #getStateReciprocity2
	 */
	public void setStateReciprocity2(String value)
	{
		this.stateReciprocity2 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity2 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity2 property.
	 *  @see #setStateReciprocity2
	 */
	public String getStateReciprocity2()
	{
		return this.stateReciprocity2;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity3 property.
	 *	@param value New value for stateReciprocity3 property.
	 *  @see #getStateReciprocity3
	 */
	public void setStateReciprocity3(String value)
	{
		this.stateReciprocity3 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity3 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity3 property.
	 *  @see #setStateReciprocity3
	 */
	public String getStateReciprocity3()
	{
		return this.stateReciprocity3;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity4 property.
	 *	@param value New value for stateReciprocity4 property.
	 *  @see #getStateReciprocity4
	 */
	public void setStateReciprocity4(String value)
	{
		this.stateReciprocity4 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity4 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity4 property.
	 *  @see #setStateReciprocity4
	 */
	public String getStateReciprocity4()
	{
		return this.stateReciprocity4;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity5 property.
	 *	@param value New value for stateReciprocity5 property.
	 *  @see #getStateReciprocity5
	 */
	public void setStateReciprocity5(String value)
	{
		this.stateReciprocity5 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity5 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity5 property.
	 *  @see #setStateReciprocity5
	 */
	public String getStateReciprocity5()
	{
		return this.stateReciprocity5;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity6 property.
	 *	@param value New value for stateReciprocity6 property.
	 *  @see #getStateReciprocity6
	 */
	public void setStateReciprocity6(String value)
	{
		this.stateReciprocity6 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity6 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity6 property.
	 *  @see #setStateReciprocity6
	 */
	public String getStateReciprocity6()
	{
		return this.stateReciprocity6;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity7 property.
	 *	@param value New value for stateReciprocity7 property.
	 *  @see #getStateReciprocity7
	 */
	public void setStateReciprocity7(String value)
	{
		this.stateReciprocity7 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity7 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity7 property.
	 *  @see #setStateReciprocity7
	 */
	public String getStateReciprocity7()
	{
		return this.stateReciprocity7;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity8 property.
	 *	@param value New value for stateReciprocity8 property.
	 *  @see #getStateReciprocity8
	 */
	public void setStateReciprocity8(String value)
	{
		this.stateReciprocity8 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity8 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity8 property.
	 *  @see #setStateReciprocity8
	 */
	public String getStateReciprocity8()
	{
		return this.stateReciprocity8;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity9 property.
	 *	@param value New value for stateReciprocity9 property.
	 *  @see #getStateReciprocity9
	 */
	public void setStateReciprocity9(String value)
	{
		this.stateReciprocity9 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity9 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity9 property.
	 *  @see #setStateReciprocity9
	 */
	public String getStateReciprocity9()
	{
		return this.stateReciprocity9;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity10 property.
	 *	@param value New value for stateReciprocity10 property.
	 *  @see #getStateReciprocity10
	 */
	public void setStateReciprocity10(String value)
	{
		this.stateReciprocity10 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity10 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity10 property.
	 *  @see #setStateReciprocity10
	 */
	public String getStateReciprocity10()
	{
		return this.stateReciprocity10;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity11 property.
	 *	@param value New value for stateReciprocity11 property.
	 *  @see #getStateReciprocity11
	 */
	public void setStateReciprocity11(String value)
	{
		this.stateReciprocity11 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity11 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity11 property.
	 *  @see #setStateReciprocity11
	 */
	public String getStateReciprocity11()
	{
		return this.stateReciprocity11;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity12 property.
	 *	@param value New value for stateReciprocity12 property.
	 *  @see #getStateReciprocity12
	 */
	public void setStateReciprocity12(String value)
	{
		this.stateReciprocity12 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity12 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity12 property.
	 *  @see #setStateReciprocity12
	 */
	public String getStateReciprocity12()
	{
		return this.stateReciprocity12;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity13 property.
	 *	@param value New value for stateReciprocity13 property.
	 *  @see #getStateReciprocity13
	 */
	public void setStateReciprocity13(String value)
	{
		this.stateReciprocity13 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity13 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity13 property.
	 *  @see #setStateReciprocity13
	 */
	public String getStateReciprocity13()
	{
		return this.stateReciprocity13;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity14 property.
	 *	@param value New value for stateReciprocity14 property.
	 *  @see #getStateReciprocity14
	 */
	public void setStateReciprocity14(String value)
	{
		this.stateReciprocity14 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity14 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity14 property.
	 *  @see #setStateReciprocity14
	 */
	public String getStateReciprocity14()
	{
		return this.stateReciprocity14;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity15 property.
	 *	@param value New value for stateReciprocity15 property.
	 *  @see #getStateReciprocity15
	 */
	public void setStateReciprocity15(String value)
	{
		this.stateReciprocity15 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity15 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity15 property.
	 *  @see #setStateReciprocity15
	 */
	public String getStateReciprocity15()
	{
		return this.stateReciprocity15;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity16 property.
	 *	@param value New value for stateReciprocity16 property.
	 *  @see #getStateReciprocity16
	 */
	public void setStateReciprocity16(String value)
	{
		this.stateReciprocity16 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity16 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity16 property.
	 *  @see #setStateReciprocity16
	 */
	public String getStateReciprocity16()
	{
		return this.stateReciprocity16;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity17 property.
	 *	@param value New value for stateReciprocity17 property.
	 *  @see #getStateReciprocity17
	 */
	public void setStateReciprocity17(String value)
	{
		this.stateReciprocity17 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity17 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity17 property.
	 *  @see #setStateReciprocity17
	 */
	public String getStateReciprocity17()
	{
		return this.stateReciprocity17;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity18 property.
	 *	@param value New value for stateReciprocity18 property.
	 *  @see #getStateReciprocity18
	 */
	public void setStateReciprocity18(String value)
	{
		this.stateReciprocity18 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity18 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity18 property.
	 *  @see #setStateReciprocity18
	 */
	public String getStateReciprocity18()
	{
		return this.stateReciprocity18;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity19 property.
	 *	@param value New value for stateReciprocity19 property.
	 *  @see #getStateReciprocity19
	 */
	public void setStateReciprocity19(String value)
	{
		this.stateReciprocity19 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity19 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity19 property.
	 *  @see #setStateReciprocity19
	 */
	public String getStateReciprocity19()
	{
		return this.stateReciprocity19;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity20 property.
	 *	@param value New value for stateReciprocity20 property.
	 *  @see #getStateReciprocity20
	 */
	public void setStateReciprocity20(String value)
	{
		this.stateReciprocity20 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity20 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity20 property.
	 *  @see #setStateReciprocity20
	 */
	public String getStateReciprocity20()
	{
		return this.stateReciprocity20;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity21 property.
	 *	@param value New value for stateReciprocity21 property.
	 *  @see #getStateReciprocity21
	 */
	public void setStateReciprocity21(String value)
	{
		this.stateReciprocity21 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity21 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity21 property.
	 *  @see #setStateReciprocity21
	 */
	public String getStateReciprocity21()
	{
		return this.stateReciprocity21;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity22 property.
	 *	@param value New value for stateReciprocity22 property.
	 *  @see #getStateReciprocity22
	 */
	public void setStateReciprocity22(String value)
	{
		this.stateReciprocity22 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity22 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity22 property.
	 *  @see #setStateReciprocity22
	 */
	public String getStateReciprocity22()
	{
		return this.stateReciprocity22;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity23 property.
	 *	@param value New value for stateReciprocity23 property.
	 *  @see #getStateReciprocity23
	 */
	public void setStateReciprocity23(String value)
	{
		this.stateReciprocity23 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity23 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity23 property.
	 *  @see #setStateReciprocity23
	 */
	public String getStateReciprocity23()
	{
		return this.stateReciprocity23;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity24 property.
	 *	@param value New value for stateReciprocity24 property.
	 *  @see #getStateReciprocity24
	 */
	public void setStateReciprocity24(String value)
	{
		this.stateReciprocity24 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity24 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity24 property.
	 *  @see #setStateReciprocity24
	 */
	public String getStateReciprocity24()
	{
		return this.stateReciprocity24;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity25 property.
	 *	@param value New value for stateReciprocity25 property.
	 *  @see #getStateReciprocity25
	 */
	public void setStateReciprocity25(String value)
	{
		this.stateReciprocity25 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity25 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity25 property.
	 *  @see #setStateReciprocity25
	 */
	public String getStateReciprocity25()
	{
		return this.stateReciprocity25;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity26 property.
	 *	@param value New value for stateReciprocity26 property.
	 *  @see #getStateReciprocity26
	 */
	public void setStateReciprocity26(String value)
	{
		this.stateReciprocity26 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity26 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity26 property.
	 *  @see #setStateReciprocity26
	 */
	public String getStateReciprocity26()
	{
		return this.stateReciprocity26;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity27 property.
	 *	@param value New value for stateReciprocity27 property.
	 *  @see #getStateReciprocity27
	 */
	public void setStateReciprocity27(String value)
	{
		this.stateReciprocity27 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity27 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity27 property.
	 *  @see #setStateReciprocity27
	 */
	public String getStateReciprocity27()
	{
		return this.stateReciprocity27;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity28 property.
	 *	@param value New value for stateReciprocity28 property.
	 *  @see #getStateReciprocity28
	 */
	public void setStateReciprocity28(String value)
	{
		this.stateReciprocity28 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity28 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity28 property.
	 *  @see #setStateReciprocity28
	 */
	public String getStateReciprocity28()
	{
		return this.stateReciprocity28;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity29 property.
	 *	@param value New value for stateReciprocity29 property.
	 *  @see #getStateReciprocity29
	 */
	public void setStateReciprocity29(String value)
	{
		this.stateReciprocity29 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity29 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity29 property.
	 *  @see #setStateReciprocity29
	 */
	public String getStateReciprocity29()
	{
		return this.stateReciprocity29;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity30 property.
	 *	@param value New value for stateReciprocity30 property.
	 *  @see #getStateReciprocity30
	 */
	public void setStateReciprocity30(String value)
	{
		this.stateReciprocity30 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity30 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity30 property.
	 *  @see #setStateReciprocity30
	 */
	public String getStateReciprocity30()
	{
		return this.stateReciprocity30;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity31 property.
	 *	@param value New value for stateReciprocity31 property.
	 *  @see #getStateReciprocity31
	 */
	public void setStateReciprocity31(String value)
	{
		this.stateReciprocity31 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity31 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity31 property.
	 *  @see #setStateReciprocity31
	 */
	public String getStateReciprocity31()
	{
		return this.stateReciprocity31;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity32 property.
	 *	@param value New value for stateReciprocity32 property.
	 *  @see #getStateReciprocity32
	 */
	public void setStateReciprocity32(String value)
	{
		this.stateReciprocity32 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity32 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity32 property.
	 *  @see #setStateReciprocity32
	 */
	public String getStateReciprocity32()
	{
		return this.stateReciprocity32;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity33 property.
	 *	@param value New value for stateReciprocity33 property.
	 *  @see #getStateReciprocity33
	 */
	public void setStateReciprocity33(String value)
	{
		this.stateReciprocity33 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity33 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity33 property.
	 *  @see #setStateReciprocity33
	 */
	public String getStateReciprocity33()
	{
		return this.stateReciprocity33;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity34 property.
	 *	@param value New value for stateReciprocity34 property.
	 *  @see #getStateReciprocity34
	 */
	public void setStateReciprocity34(String value)
	{
		this.stateReciprocity34 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity34 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity34 property.
	 *  @see #setStateReciprocity34
	 */
	public String getStateReciprocity34()
	{
		return this.stateReciprocity34;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity35 property.
	 *	@param value New value for stateReciprocity35 property.
	 *  @see #getStateReciprocity35
	 */
	public void setStateReciprocity35(String value)
	{
		this.stateReciprocity35 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity35 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity35 property.
	 *  @see #setStateReciprocity35
	 */
	public String getStateReciprocity35()
	{
		return this.stateReciprocity35;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity36 property.
	 *	@param value New value for stateReciprocity36 property.
	 *  @see #getStateReciprocity36
	 */
	public void setStateReciprocity36(String value)
	{
		this.stateReciprocity36 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity36 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity36 property.
	 *  @see #setStateReciprocity36
	 */
	public String getStateReciprocity36()
	{
		return this.stateReciprocity36;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity37 property.
	 *	@param value New value for stateReciprocity37 property.
	 *  @see #getStateReciprocity37
	 */
	public void setStateReciprocity37(String value)
	{
		this.stateReciprocity37 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity37 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity37 property.
	 *  @see #setStateReciprocity37
	 */
	public String getStateReciprocity37()
	{
		return this.stateReciprocity37;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity38 property.
	 *	@param value New value for stateReciprocity38 property.
	 *  @see #getStateReciprocity38
	 */
	public void setStateReciprocity38(String value)
	{
		this.stateReciprocity38 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity38 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity38 property.
	 *  @see #setStateReciprocity38
	 */
	public String getStateReciprocity38()
	{
		return this.stateReciprocity38;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity39 property.
	 *	@param value New value for stateReciprocity39 property.
	 *  @see #getStateReciprocity39
	 */
	public void setStateReciprocity39(String value)
	{
		this.stateReciprocity39 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity39 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity39 property.
	 *  @see #setStateReciprocity39
	 */
	public String getStateReciprocity39()
	{
		return this.stateReciprocity39;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity40 property.
	 *	@param value New value for stateReciprocity40 property.
	 *  @see #getStateReciprocity40
	 */
	public void setStateReciprocity40(String value)
	{
		this.stateReciprocity40 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity40 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity40 property.
	 *  @see #setStateReciprocity40
	 */
	public String getStateReciprocity40()
	{
		return this.stateReciprocity40;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity41 property.
	 *	@param value New value for stateReciprocity41 property.
	 *  @see #getStateReciprocity41
	 */
	public void setStateReciprocity41(String value)
	{
		this.stateReciprocity41 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity41 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity41 property.
	 *  @see #setStateReciprocity41
	 */
	public String getStateReciprocity41()
	{
		return this.stateReciprocity41;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity42 property.
	 *	@param value New value for stateReciprocity42 property.
	 *  @see #getStateReciprocity42
	 */
	public void setStateReciprocity42(String value)
	{
		this.stateReciprocity42 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity42 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity42 property.
	 *  @see #setStateReciprocity42
	 */
	public String getStateReciprocity42()
	{
		return this.stateReciprocity42;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity43 property.
	 *	@param value New value for stateReciprocity43 property.
	 *  @see #getStateReciprocity43
	 */
	public void setStateReciprocity43(String value)
	{
		this.stateReciprocity43 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity43 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity43 property.
	 *  @see #setStateReciprocity43
	 */
	public String getStateReciprocity43()
	{
		return this.stateReciprocity43;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity44 property.
	 *	@param value New value for stateReciprocity44 property.
	 *  @see #getStateReciprocity44
	 */
	public void setStateReciprocity44(String value)
	{
		this.stateReciprocity44 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity44 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity44 property.
	 *  @see #setStateReciprocity44
	 */
	public String getStateReciprocity44()
	{
		return this.stateReciprocity44;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity45 property.
	 *	@param value New value for stateReciprocity45 property.
	 *  @see #getStateReciprocity45
	 */
	public void setStateReciprocity45(String value)
	{
		this.stateReciprocity45 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity45 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity45 property.
	 *  @see #setStateReciprocity45
	 */
	public String getStateReciprocity45()
	{
		return this.stateReciprocity45;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity46 property.
	 *	@param value New value for stateReciprocity46 property.
	 *  @see #getStateReciprocity46
	 */
	public void setStateReciprocity46(String value)
	{
		this.stateReciprocity46 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity46 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity46 property.
	 *  @see #setStateReciprocity46
	 */
	public String getStateReciprocity46()
	{
		return this.stateReciprocity46;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity47 property.
	 *	@param value New value for stateReciprocity47 property.
	 *  @see #getStateReciprocity47
	 */
	public void setStateReciprocity47(String value)
	{
		this.stateReciprocity47 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity47 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity47 property.
	 *  @see #setStateReciprocity47
	 */
	public String getStateReciprocity47()
	{
		return this.stateReciprocity47;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity48 property.
	 *	@param value New value for stateReciprocity48 property.
	 *  @see #getStateReciprocity48
	 */
	public void setStateReciprocity48(String value)
	{
		this.stateReciprocity48 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity48 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity48 property.
	 *  @see #setStateReciprocity48
	 */
	public String getStateReciprocity48()
	{
		return this.stateReciprocity48;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity49 property.
	 *	@param value New value for stateReciprocity49 property.
	 *  @see #getStateReciprocity49
	 */
	public void setStateReciprocity49(String value)
	{
		this.stateReciprocity49 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity49 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity49 property.
	 *  @see #setStateReciprocity49
	 */
	public String getStateReciprocity49()
	{
		return this.stateReciprocity49;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity50 property.
	 *	@param value New value for stateReciprocity50 property.
	 *  @see #getStateReciprocity50
	 */
	public void setStateReciprocity50(String value)
	{
		this.stateReciprocity50 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity50 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity50 property.
	 *  @see #setStateReciprocity50
	 */
	public String getStateReciprocity50()
	{
		return this.stateReciprocity50;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity51 property.
	 *	@param value New value for stateReciprocity51 property.
	 *  @see #getStateReciprocity51
	 */
	public void setStateReciprocity51(String value)
	{
		this.stateReciprocity51 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity51 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity51 property.
	 *  @see #setStateReciprocity51
	 */
	public String getStateReciprocity51()
	{
		return this.stateReciprocity51;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity52 property.
	 *	@param value New value for stateReciprocity52 property.
	 *  @see #getStateReciprocity52
	 */
	public void setStateReciprocity52(String value)
	{
		this.stateReciprocity52 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity52 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity52 property.
	 *  @see #setStateReciprocity52
	 */
	public String getStateReciprocity52()
	{
		return this.stateReciprocity52;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity53 property.
	 *	@param value New value for stateReciprocity53 property.
	 *  @see #getStateReciprocity53
	 */
	public void setStateReciprocity53(String value)
	{
		this.stateReciprocity53 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity53 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity53 property.
	 *  @see #setStateReciprocity53
	 */
	public String getStateReciprocity53()
	{
		return this.stateReciprocity53;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity54 property.
	 *	@param value New value for stateReciprocity54 property.
	 *  @see #getStateReciprocity54
	 */
	public void setStateReciprocity54(String value)
	{
		this.stateReciprocity54 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity54 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity54 property.
	 *  @see #setStateReciprocity54
	 */
	public String getStateReciprocity54()
	{
		return this.stateReciprocity54;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity55 property.
	 *	@param value New value for stateReciprocity55 property.
	 *  @see #getStateReciprocity55
	 */
	public void setStateReciprocity55(String value)
	{
		this.stateReciprocity55 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity55 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity55 property.
	 *  @see #setStateReciprocity55
	 */
	public String getStateReciprocity55()
	{
		return this.stateReciprocity55;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity56 property.
	 *	@param value New value for stateReciprocity56 property.
	 *  @see #getStateReciprocity56
	 */
	public void setStateReciprocity56(String value)
	{
		this.stateReciprocity56 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity56 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity56 property.
	 *  @see #setStateReciprocity56
	 */
	public String getStateReciprocity56()
	{
		return this.stateReciprocity56;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity57 property.
	 *	@param value New value for stateReciprocity57 property.
	 *  @see #getStateReciprocity57
	 */
	public void setStateReciprocity57(String value)
	{
		this.stateReciprocity57 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity57 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity57 property.
	 *  @see #setStateReciprocity57
	 */
	public String getStateReciprocity57()
	{
		return this.stateReciprocity57;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity58 property.
	 *	@param value New value for stateReciprocity58 property.
	 *  @see #getStateReciprocity58
	 */
	public void setStateReciprocity58(String value)
	{
		this.stateReciprocity58 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity58 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity58 property.
	 *  @see #setStateReciprocity58
	 */
	public String getStateReciprocity58()
	{
		return this.stateReciprocity58;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity59 property.
	 *	@param value New value for stateReciprocity59 property.
	 *  @see #getStateReciprocity59
	 */
	public void setStateReciprocity59(String value)
	{
		this.stateReciprocity59 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity59 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity59 property.
	 *  @see #setStateReciprocity59
	 */
	public String getStateReciprocity59()
	{
		return this.stateReciprocity59;
	}	
	
	/**
	 *  Sets a new value to the stateReciprocity60 property.
	 *	@param value New value for stateReciprocity60 property.
	 *  @see #getStateReciprocity60
	 */
	public void setStateReciprocity60(String value)
	{
		this.stateReciprocity60 = value;
	}

	/**
	 *  Returns the current value of the stateReciprocity60 property.
#renderdoc($columnData)
	 *	@return The value of the stateReciprocity60 property.
	 *  @see #setStateReciprocity60
	 */
	public String getStateReciprocity60()
	{
		return this.stateReciprocity60;
	}	
	

	/**
	   Dumps model class to a string.
    **/
    public String toString()
    {
        StringBuffer buf = new StringBuffer();
		buf.append("\ncompanyCode: ");
        buf.append(companyCode);
		buf.append("\nstateCode: ");
        buf.append(stateCode);
		buf.append("\npayNameCode: ");
        buf.append(payNameCode);
		buf.append("\neffectiveDate: ");
        buf.append(effectiveDate);
		buf.append("\nregulation: ");
        buf.append(regulation);
		buf.append("\nuserArea: ");
        buf.append(userArea);
		buf.append("\nparticipation: ");
        buf.append(participation);
		buf.append("\nparticipationEffDte: ");
        buf.append(participationEffDte);
		buf.append("\nwindowsDays: ");
        buf.append(windowsDays);
		buf.append("\nstateReciprocity1: ");
        buf.append(stateReciprocity1);
		buf.append("\nstateReciprocity2: ");
        buf.append(stateReciprocity2);
		buf.append("\nstateReciprocity3: ");
        buf.append(stateReciprocity3);
		buf.append("\nstateReciprocity4: ");
        buf.append(stateReciprocity4);
		buf.append("\nstateReciprocity5: ");
        buf.append(stateReciprocity5);
		buf.append("\nstateReciprocity6: ");
        buf.append(stateReciprocity6);
		buf.append("\nstateReciprocity7: ");
        buf.append(stateReciprocity7);
		buf.append("\nstateReciprocity8: ");
        buf.append(stateReciprocity8);
		buf.append("\nstateReciprocity9: ");
        buf.append(stateReciprocity9);
		buf.append("\nstateReciprocity10: ");
        buf.append(stateReciprocity10);
		buf.append("\nstateReciprocity11: ");
        buf.append(stateReciprocity11);
		buf.append("\nstateReciprocity12: ");
        buf.append(stateReciprocity12);
		buf.append("\nstateReciprocity13: ");
        buf.append(stateReciprocity13);
		buf.append("\nstateReciprocity14: ");
        buf.append(stateReciprocity14);
		buf.append("\nstateReciprocity15: ");
        buf.append(stateReciprocity15);
		buf.append("\nstateReciprocity16: ");
        buf.append(stateReciprocity16);
		buf.append("\nstateReciprocity17: ");
        buf.append(stateReciprocity17);
		buf.append("\nstateReciprocity18: ");
        buf.append(stateReciprocity18);
		buf.append("\nstateReciprocity19: ");
        buf.append(stateReciprocity19);
		buf.append("\nstateReciprocity20: ");
        buf.append(stateReciprocity20);
		buf.append("\nstateReciprocity21: ");
        buf.append(stateReciprocity21);
		buf.append("\nstateReciprocity22: ");
        buf.append(stateReciprocity22);
		buf.append("\nstateReciprocity23: ");
        buf.append(stateReciprocity23);
		buf.append("\nstateReciprocity24: ");
        buf.append(stateReciprocity24);
		buf.append("\nstateReciprocity25: ");
        buf.append(stateReciprocity25);
		buf.append("\nstateReciprocity26: ");
        buf.append(stateReciprocity26);
		buf.append("\nstateReciprocity27: ");
        buf.append(stateReciprocity27);
		buf.append("\nstateReciprocity28: ");
        buf.append(stateReciprocity28);
		buf.append("\nstateReciprocity29: ");
        buf.append(stateReciprocity29);
		buf.append("\nstateReciprocity30: ");
        buf.append(stateReciprocity30);
		buf.append("\nstateReciprocity31: ");
        buf.append(stateReciprocity31);
		buf.append("\nstateReciprocity32: ");
        buf.append(stateReciprocity32);
		buf.append("\nstateReciprocity33: ");
        buf.append(stateReciprocity33);
		buf.append("\nstateReciprocity34: ");
        buf.append(stateReciprocity34);
		buf.append("\nstateReciprocity35: ");
        buf.append(stateReciprocity35);
		buf.append("\nstateReciprocity36: ");
        buf.append(stateReciprocity36);
		buf.append("\nstateReciprocity37: ");
        buf.append(stateReciprocity37);
		buf.append("\nstateReciprocity38: ");
        buf.append(stateReciprocity38);
		buf.append("\nstateReciprocity39: ");
        buf.append(stateReciprocity39);
		buf.append("\nstateReciprocity40: ");
        buf.append(stateReciprocity40);
		buf.append("\nstateReciprocity41: ");
        buf.append(stateReciprocity41);
		buf.append("\nstateReciprocity42: ");
        buf.append(stateReciprocity42);
		buf.append("\nstateReciprocity43: ");
        buf.append(stateReciprocity43);
		buf.append("\nstateReciprocity44: ");
        buf.append(stateReciprocity44);
		buf.append("\nstateReciprocity45: ");
        buf.append(stateReciprocity45);
		buf.append("\nstateReciprocity46: ");
        buf.append(stateReciprocity46);
		buf.append("\nstateReciprocity47: ");
        buf.append(stateReciprocity47);
		buf.append("\nstateReciprocity48: ");
        buf.append(stateReciprocity48);
		buf.append("\nstateReciprocity49: ");
        buf.append(stateReciprocity49);
		buf.append("\nstateReciprocity50: ");
        buf.append(stateReciprocity50);
		buf.append("\nstateReciprocity51: ");
        buf.append(stateReciprocity51);
		buf.append("\nstateReciprocity52: ");
        buf.append(stateReciprocity52);
		buf.append("\nstateReciprocity53: ");
        buf.append(stateReciprocity53);
		buf.append("\nstateReciprocity54: ");
        buf.append(stateReciprocity54);
		buf.append("\nstateReciprocity55: ");
        buf.append(stateReciprocity55);
		buf.append("\nstateReciprocity56: ");
        buf.append(stateReciprocity56);
		buf.append("\nstateReciprocity57: ");
        buf.append(stateReciprocity57);
		buf.append("\nstateReciprocity58: ");
        buf.append(stateReciprocity58);
		buf.append("\nstateReciprocity59: ");
        buf.append(stateReciprocity59);
		buf.append("\nstateReciprocity60: ");
        buf.append(stateReciprocity60);
        return buf.toString();
    }
}
