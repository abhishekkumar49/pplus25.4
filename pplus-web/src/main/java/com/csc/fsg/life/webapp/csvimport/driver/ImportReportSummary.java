package com.csc.fsg.life.webapp.csvimport.driver;

/* Modifications: ENH1273 */

/**
 * This class serves as a container for summary report of result of an import
 * operation.
 */
public class ImportReportSummary
{
	private int totalCount = 0;
	private int successCount = 0;
	private int warningCount = 0;
	private int failureCount = 0;

	/**
	 * Constructor.
	 */
	ImportReportSummary(int totalCount, int successCount, int warningCount, int failureCount)
	{
		this.totalCount = totalCount;
		this.successCount = successCount;
		this.warningCount = warningCount;
		this.failureCount = failureCount;
	}

	/**
	 * @return Current value of the property <em>totalCount</em>.
	 */
	public int getTotalCount()
	{
		return totalCount;
	}

	/**
	 * @return Current value of the property <em>successCount</em>.
	 */
	public int getSuccessCount()
	{
		return successCount;
	}
	
	/**
	 * @return Current value of the property <em>warningCount</em>.
	 */
	public int getWarningCount()
	{
		return warningCount;
	}

	/**
	 * @return Current value of the property <em>failureCount</em>.
	 */
	public int getFailureCount()
	{
		return failureCount;
	}
}
