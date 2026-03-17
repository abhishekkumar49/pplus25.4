package com.csc.fsg.life.webapp.pplus.csvimport;

import com.csc.fsg.life.webapp.csvimport.engine.*;

/* Modifications: ENH1273 */

public class CsvImportReportPresentationImpl
	implements CsvImportReportPresentation
{
	private CsvEntityType entityType = null;
	private Integer validCount = null;
	private Integer warningCount = null;
	private Integer invalidCount = null;

	/**
	 * Constructor.
	 */
	CsvImportReportPresentationImpl(CsvEntityType entityType, int validCount, int warningCount, int invalidCount)
	{
		this.entityType = entityType;
		this.validCount = new Integer(validCount);
		this.warningCount = new Integer(warningCount);
		this.invalidCount = new Integer(invalidCount);
	}

	/**
	 * @return Current value of the property <em>entityType</em>.
	 */
	public CsvEntityType getEntityType()
	{
		return entityType;
	}

	/**
	 * @return Textual representation of the current value of property
	 *         <em>entityType</em>.
	 */
	public String getEntityTypeText()
	{
		return (entityType == null) ? " " : entityType.toString();
	}

	/**
	 * @return Current value of the property <em>validCount</em>.
	 */
	public String getValidCount()
	{
		return String.valueOf(validCount);
	}
	
	/**
	 * @return Current value of the property <em>warningCount</em>.
	 */
	public String getWarningCount()
	{
		return String.valueOf(warningCount);
	}

	/**
	 * @return Current value of the property <em>invalidCount</em>.
	 */
	public String getInvalidCount()
	{
		return String.valueOf(invalidCount);
	}
}
