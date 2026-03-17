package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.common.util.ToStringBuilder;

/* Modifications: T0199, PPLUS-2806 */

/**
 * Data object representing outcome of Hierarchy Management Name Search.
 */
@Alias("NameSearchModel")
public class HmNameSearchModelImpl
	extends BaseBusinessObject
	implements HmNameSearchModel
{
	private static final long serialVersionUID = -8409418299022628494L;

	private Date effectiveDate;
	private String companyCode;
	private String name;
	private String recordId;
	private String recordType;
	private String agentProfile;

	/**
	 * Default constructor.
	 */
	public HmNameSearchModelImpl()
	{
		super();
	}

	/**
	 * Copy constructor
	 */
	public HmNameSearchModelImpl(HmNameSearchModel ns)
	{
		super();

		effectiveDate = ns.getEffectiveDate();
		companyCode = ns.getCompanyCode();
		name = ns.getName();
		recordId = ns.getRecordId();
		recordType = ns.getRecordType();
		agentProfile = ns.getAgentProfile();
	}

	/**
	 * @return Value of the property <em>effectiveDate</em>.
	 */
	public Date getEffectiveDate()
	{
		return this.effectiveDate;
	}

	/**
	 * @param effectiveDate
	 *        New value of the property <em>effectiveDate</em>.
	 */
	public void setEffectiveDate(Date effectiveDate)
	{
		this.effectiveDate = effectiveDate;
	}

	/**
	 * @return Value of the property <em>companyCode</em>.
	 */
	public String getCompanyCode()
	{
		return this.companyCode;
	}

	/**
	 * @param companyCode
	 *        New value of the property <em>companyCode</em>.
	 */
	public void setCompanyCode(String companyCode)
	{
		this.companyCode = companyCode;
	}

	/**
	 * @return Value of the property <em>name</em>.
	 */
	public String getName()
	{
		return this.name;
	}

	/**
	 * @param name
	 *        New value of the property <em>name</em>.
	 */
	public void setName(String name)
	{
		this.name = name;
	}

	/**
	 * @return Value of the property <em>recordId</em>.
	 */
	public String getRecordId()
	{
		return this.recordId;
	}

	/**
	 * @param recordId
	 *        New value of the property <em>recordId</em>.
	 */
	public void setRecordId(String recordId)
	{
		this.recordId = recordId;
	}

	/**
	 * @return Value of the property <em>recordType</em>.
	 */
	public String getRecordType()
	{
		return this.recordType;
	}

	/**
	 * @param recordType
	 *        New value of the property <em>recordType</em>.
	 */
	public void setRecordType(String recordType)
	{
		this.recordType = recordType;
	}

	/**
	 * @return Value of the property <em>agentProfile</em>.
	 */
	public String getAgentProfile()
	{
		return this.agentProfile;
	}

	/**
	 * @param agentProfile
	 *        New value of the property <em>agentProfile</em>.
	 */
	public void setAgentProfile(String agentProfile)
	{
		this.agentProfile = agentProfile;
	}

	@Override
	public String toString()
	{
		ToStringBuilder builder = new ToStringBuilder(this);
		builder.append("effectiveDate", effectiveDate);
		builder.append("companyCode", companyCode);
		builder.append("name", name);
		builder.append("recordId", recordId);
		builder.append("recordType", recordType);
		builder.append("agentProfile", agentProfile);
		return builder.toString();
	}
}