package com.csc.fsg.life.pplus.arch.bo;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/* Modifications: T0199 */

/**
   Data transfer class that represents data in the TOBBO table.
**/
@Alias("TOBBO")
public class TobboModelImpl 
	extends BusinessRuleModelImpl
	implements TobboModel
{
	private List<String> tableSubsetList = new ArrayList<String>();

	private String companyCode;
	private String tableSubset;
	private String variationCode1;
	private String variationCode2;
	private String basePlanCode;
	private String coveragePlanCd;
	private Date effectiveDate;
	private String userArea;
	private String spClsCommCode;
	private Integer spClsDuration;
	private String spClsLimitInd;
	private String ratFctrCommCode;
	private Integer ratFctrDuration;
	private String ratFctrDurLimI;
	private String ratFctrAmtInd;
	private Double ratFctrAmtPct;
	private String ratFctrAmtLimI;
	private String flatExCommCode;
	private Integer flatExDur;
	private String flatExDurLimI;
	private String flatExAccumInd;
	private Double flatExAmount;
	private String flatExAmtLimI;

	/**
	   Creates a new TobboModelImpl object.
	**/
	public TobboModelImpl()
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
	   Creates a new TobboModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public TobboModelImpl(TobboModel model)
	{
		tableSubsetList.clear();
		tableSubsetList.addAll(model.getTableSubsetList());
		companyCode = model.getCompanyCode();
		tableSubset = model.getTableSubset();
		variationCode1 = model.getVariationCode1();
		variationCode2 = model.getVariationCode2();
		basePlanCode = model.getBasePlanCode();
		coveragePlanCd = model.getCoveragePlanCd();
		effectiveDate = model.getEffectiveDate();
		userArea = model.getUserArea();
		spClsCommCode = model.getSpClsCommCode();
		spClsDuration = model.getSpClsDuration();
		spClsLimitInd = model.getSpClsLimitInd();
		ratFctrCommCode = model.getRatFctrCommCode();
		ratFctrDuration = model.getRatFctrDuration();
		ratFctrDurLimI = model.getRatFctrDurLimI();
		ratFctrAmtInd = model.getRatFctrAmtInd();
		ratFctrAmtPct = model.getRatFctrAmtPct();
		ratFctrAmtLimI = model.getRatFctrAmtLimI();
		flatExCommCode = model.getFlatExCommCode();
		flatExDur = model.getFlatExDur();
		flatExDurLimI = model.getFlatExDurLimI();
		flatExAccumInd = model.getFlatExAccumInd();
		flatExAmount = model.getFlatExAmount();
		flatExAmtLimI = model.getFlatExAmtLimI();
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
	 *  Sets a new value to the tableSubset property.
	 *	@param value New value for tableSubset property.
	 *  @see #getTableSubset
	 */
	public void setTableSubset(String value)
	{
		this.tableSubset = value;
	}

	/**
	 *  Returns the current value of the tableSubset property.
#renderdoc($columnData)
	 *	@return The value of the tableSubset property.
	 *  @see #setTableSubset
	 */
	public String getTableSubset()
	{
		return this.tableSubset;
	}	
	
	/**
	 *  Sets a new value to the variationCode1 property.
	 *	@param value New value for variationCode1 property.
	 *  @see #getVariationCode1
	 */
	public void setVariationCode1(String value)
	{
		this.variationCode1 = value;
	}

	/**
	 *  Returns the current value of the variationCode1 property.
#renderdoc($columnData)
	 *	@return The value of the variationCode1 property.
	 *  @see #setVariationCode1
	 */
	public String getVariationCode1()
	{
		return this.variationCode1;
	}	
	
	/**
	 *  Sets a new value to the variationCode2 property.
	 *	@param value New value for variationCode2 property.
	 *  @see #getVariationCode2
	 */
	public void setVariationCode2(String value)
	{
		this.variationCode2 = value;
	}

	/**
	 *  Returns the current value of the variationCode2 property.
#renderdoc($columnData)
	 *	@return The value of the variationCode2 property.
	 *  @see #setVariationCode2
	 */
	public String getVariationCode2()
	{
		return this.variationCode2;
	}	
	
	/**
	 *  Sets a new value to the basePlanCode property.
	 *	@param value New value for basePlanCode property.
	 *  @see #getBasePlanCode
	 */
	public void setBasePlanCode(String value)
	{
		this.basePlanCode = value;
	}

	/**
	 *  Returns the current value of the basePlanCode property.
#renderdoc($columnData)
	 *	@return The value of the basePlanCode property.
	 *  @see #setBasePlanCode
	 */
	public String getBasePlanCode()
	{
		return this.basePlanCode;
	}	
	
	/**
	 *  Sets a new value to the coveragePlanCd property.
	 *	@param value New value for coveragePlanCd property.
	 *  @see #getCoveragePlanCd
	 */
	public void setCoveragePlanCd(String value)
	{
		this.coveragePlanCd = value;
	}

	/**
	 *  Returns the current value of the coveragePlanCd property.
#renderdoc($columnData)
	 *	@return The value of the coveragePlanCd property.
	 *  @see #setCoveragePlanCd
	 */
	public String getCoveragePlanCd()
	{
		return this.coveragePlanCd;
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
	 *  Sets a new value to the spClsCommCode property.
	 *	@param value New value for spClsCommCode property.
	 *  @see #getSpClsCommCode
	 */
	public void setSpClsCommCode(String value)
	{
		this.spClsCommCode = value;
	}

	/**
	 *  Returns the current value of the spClsCommCode property.
#renderdoc($columnData)
	 *	@return The value of the spClsCommCode property.
	 *  @see #setSpClsCommCode
	 */
	public String getSpClsCommCode()
	{
		return this.spClsCommCode;
	}	
	
	/**
	 *  Sets a new value to the spClsDuration property.
	 *	@param value New value for spClsDuration property.
	 *  @see #getSpClsDuration
	 */
	public void setSpClsDuration(Integer value)
	{
		this.spClsDuration = value;
	}

	/**
	 *  Returns the current value of the spClsDuration property.
#renderdoc($columnData)
	 *	@return The value of the spClsDuration property.
	 *  @see #setSpClsDuration
	 */
	public Integer getSpClsDuration()
	{
		return this.spClsDuration;
	}	
	
	/**
	 *  Sets a new value to the spClsLimitInd property.
	 *	@param value New value for spClsLimitInd property.
	 *  @see #getSpClsLimitInd
	 */
	public void setSpClsLimitInd(String value)
	{
		this.spClsLimitInd = value;
	}

	/**
	 *  Returns the current value of the spClsLimitInd property.
#renderdoc($columnData)
	 *	@return The value of the spClsLimitInd property.
	 *  @see #setSpClsLimitInd
	 */
	public String getSpClsLimitInd()
	{
		return this.spClsLimitInd;
	}	
	
	/**
	 *  Sets a new value to the ratFctrCommCode property.
	 *	@param value New value for ratFctrCommCode property.
	 *  @see #getRatFctrCommCode
	 */
	public void setRatFctrCommCode(String value)
	{
		this.ratFctrCommCode = value;
	}

	/**
	 *  Returns the current value of the ratFctrCommCode property.
#renderdoc($columnData)
	 *	@return The value of the ratFctrCommCode property.
	 *  @see #setRatFctrCommCode
	 */
	public String getRatFctrCommCode()
	{
		return this.ratFctrCommCode;
	}	
	
	/**
	 *  Sets a new value to the ratFctrDuration property.
	 *	@param value New value for ratFctrDuration property.
	 *  @see #getRatFctrDuration
	 */
	public void setRatFctrDuration(Integer value)
	{
		this.ratFctrDuration = value;
	}

	/**
	 *  Returns the current value of the ratFctrDuration property.
#renderdoc($columnData)
	 *	@return The value of the ratFctrDuration property.
	 *  @see #setRatFctrDuration
	 */
	public Integer getRatFctrDuration()
	{
		return this.ratFctrDuration;
	}	
	
	/**
	 *  Sets a new value to the ratFctrDurLimI property.
	 *	@param value New value for ratFctrDurLimI property.
	 *  @see #getRatFctrDurLimI
	 */
	public void setRatFctrDurLimI(String value)
	{
		this.ratFctrDurLimI = value;
	}

	/**
	 *  Returns the current value of the ratFctrDurLimI property.
#renderdoc($columnData)
	 *	@return The value of the ratFctrDurLimI property.
	 *  @see #setRatFctrDurLimI
	 */
	public String getRatFctrDurLimI()
	{
		return this.ratFctrDurLimI;
	}	
	
	/**
	 *  Sets a new value to the ratFctrAmtInd property.
	 *	@param value New value for ratFctrAmtInd property.
	 *  @see #getRatFctrAmtInd
	 */
	public void setRatFctrAmtInd(String value)
	{
		this.ratFctrAmtInd = value;
	}

	/**
	 *  Returns the current value of the ratFctrAmtInd property.
#renderdoc($columnData)
	 *	@return The value of the ratFctrAmtInd property.
	 *  @see #setRatFctrAmtInd
	 */
	public String getRatFctrAmtInd()
	{
		return this.ratFctrAmtInd;
	}	
	
	/**
	 *  Sets a new value to the ratFctrAmtPct property.
	 *	@param value New value for ratFctrAmtPct property.
	 *  @see #getRatFctrAmtPct
	 */
	public void setRatFctrAmtPct(Double value)
	{
		this.ratFctrAmtPct = value;
	}

	/**
	 *  Returns the current value of the ratFctrAmtPct property.
#renderdoc($columnData)
	 *	@return The value of the ratFctrAmtPct property.
	 *  @see #setRatFctrAmtPct
	 */
	public Double getRatFctrAmtPct()
	{
		return this.ratFctrAmtPct;
	}	
	
	/**
	 *  Sets a new value to the ratFctrAmtLimI property.
	 *	@param value New value for ratFctrAmtLimI property.
	 *  @see #getRatFctrAmtLimI
	 */
	public void setRatFctrAmtLimI(String value)
	{
		this.ratFctrAmtLimI = value;
	}

	/**
	 *  Returns the current value of the ratFctrAmtLimI property.
#renderdoc($columnData)
	 *	@return The value of the ratFctrAmtLimI property.
	 *  @see #setRatFctrAmtLimI
	 */
	public String getRatFctrAmtLimI()
	{
		return this.ratFctrAmtLimI;
	}	
	
	/**
	 *  Sets a new value to the flatExCommCode property.
	 *	@param value New value for flatExCommCode property.
	 *  @see #getFlatExCommCode
	 */
	public void setFlatExCommCode(String value)
	{
		this.flatExCommCode = value;
	}

	/**
	 *  Returns the current value of the flatExCommCode property.
#renderdoc($columnData)
	 *	@return The value of the flatExCommCode property.
	 *  @see #setFlatExCommCode
	 */
	public String getFlatExCommCode()
	{
		return this.flatExCommCode;
	}	
	
	/**
	 *  Sets a new value to the flatExDur property.
	 *	@param value New value for flatExDur property.
	 *  @see #getFlatExDur
	 */
	public void setFlatExDur(Integer value)
	{
		this.flatExDur = value;
	}

	/**
	 *  Returns the current value of the flatExDur property.
#renderdoc($columnData)
	 *	@return The value of the flatExDur property.
	 *  @see #setFlatExDur
	 */
	public Integer getFlatExDur()
	{
		return this.flatExDur;
	}	
	
	/**
	 *  Sets a new value to the flatExDurLimI property.
	 *	@param value New value for flatExDurLimI property.
	 *  @see #getFlatExDurLimI
	 */
	public void setFlatExDurLimI(String value)
	{
		this.flatExDurLimI = value;
	}

	/**
	 *  Returns the current value of the flatExDurLimI property.
#renderdoc($columnData)
	 *	@return The value of the flatExDurLimI property.
	 *  @see #setFlatExDurLimI
	 */
	public String getFlatExDurLimI()
	{
		return this.flatExDurLimI;
	}	
	
	/**
	 *  Sets a new value to the flatExAccumInd property.
	 *	@param value New value for flatExAccumInd property.
	 *  @see #getFlatExAccumInd
	 */
	public void setFlatExAccumInd(String value)
	{
		this.flatExAccumInd = value;
	}

	/**
	 *  Returns the current value of the flatExAccumInd property.
#renderdoc($columnData)
	 *	@return The value of the flatExAccumInd property.
	 *  @see #setFlatExAccumInd
	 */
	public String getFlatExAccumInd()
	{
		return this.flatExAccumInd;
	}	
	
	/**
	 *  Sets a new value to the flatExAmount property.
	 *	@param value New value for flatExAmount property.
	 *  @see #getFlatExAmount
	 */
	public void setFlatExAmount(Double value)
	{
		this.flatExAmount = value;
	}

	/**
	 *  Returns the current value of the flatExAmount property.
#renderdoc($columnData)
	 *	@return The value of the flatExAmount property.
	 *  @see #setFlatExAmount
	 */
	public Double getFlatExAmount()
	{
		return this.flatExAmount;
	}	
	
	/**
	 *  Sets a new value to the flatExAmtLimI property.
	 *	@param value New value for flatExAmtLimI property.
	 *  @see #getFlatExAmtLimI
	 */
	public void setFlatExAmtLimI(String value)
	{
		this.flatExAmtLimI = value;
	}

	/**
	 *  Returns the current value of the flatExAmtLimI property.
#renderdoc($columnData)
	 *	@return The value of the flatExAmtLimI property.
	 *  @see #setFlatExAmtLimI
	 */
	public String getFlatExAmtLimI()
	{
		return this.flatExAmtLimI;
	}	
	

	/**
	   Dumps model class to a string.
    **/
    public String toString()
    {
        StringBuffer buf = new StringBuffer();
		buf.append("\ncompanyCode: ");
        buf.append(companyCode);
		buf.append("\ntableSubset: ");
        buf.append(tableSubset);
		buf.append("\nvariationCode1: ");
        buf.append(variationCode1);
		buf.append("\nvariationCode2: ");
        buf.append(variationCode2);
		buf.append("\nbasePlanCode: ");
        buf.append(basePlanCode);
		buf.append("\ncoveragePlanCd: ");
        buf.append(coveragePlanCd);
		buf.append("\neffectiveDate: ");
        buf.append(effectiveDate);
		buf.append("\nuserArea: ");
        buf.append(userArea);
		buf.append("\nspClsCommCode: ");
        buf.append(spClsCommCode);
		buf.append("\nspClsDuration: ");
        buf.append(spClsDuration);
		buf.append("\nspClsLimitInd: ");
        buf.append(spClsLimitInd);
		buf.append("\nratFctrCommCode: ");
        buf.append(ratFctrCommCode);
		buf.append("\nratFctrDuration: ");
        buf.append(ratFctrDuration);
		buf.append("\nratFctrDurLimI: ");
        buf.append(ratFctrDurLimI);
		buf.append("\nratFctrAmtInd: ");
        buf.append(ratFctrAmtInd);
		buf.append("\nratFctrAmtPct: ");
        buf.append(ratFctrAmtPct);
		buf.append("\nratFctrAmtLimI: ");
        buf.append(ratFctrAmtLimI);
		buf.append("\nflatExCommCode: ");
        buf.append(flatExCommCode);
		buf.append("\nflatExDur: ");
        buf.append(flatExDur);
		buf.append("\nflatExDurLimI: ");
        buf.append(flatExDurLimI);
		buf.append("\nflatExAccumInd: ");
        buf.append(flatExAccumInd);
		buf.append("\nflatExAmount: ");
        buf.append(flatExAmount);
		buf.append("\nflatExAmtLimI: ");
        buf.append(flatExAmtLimI);
        return buf.toString();
    }
    /**
	 * @return Current value of property <em>tableSubsetList</em>.
	 */
	public List<String> getTableSubsetList()
	{
		return tableSubsetList;
	}
    @Override
	public void setTableSubsetList(List<String> value) {
		// TODO Auto-generated method stub
		this.tableSubsetList = value;
		
	}
}
