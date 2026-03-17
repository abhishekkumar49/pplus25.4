package com.csc.fsg.life.webapp.csvimport.entity;

import java.io.IOException;

import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType;
import com.csc.fsg.life.webapp.csvimport.engine.ManagedBeanFactory;

public class CsvDistributorProductLineDelete
	extends CsvDistributorProductLine
{
	private static final long serialVersionUID = 5654631876541663484L;

	/**
	 * Constructor.
	 * 
	 * @param userContext
	 *        Encapsulation of user-related information in the current session.
	 * 
	 * @param beanFactory
	 *        An object, which facilitates access to the framework-provided
	 *        managed bean functionality.
	 * 
	 * @param headers
	 *        An array of strings, whose values reflect column headers, as
	 *        specified in the first line of the input csv file.<br>
	 *        Length of this array represents number of columns in the imported
	 *        file.
	 * 
	 * @param inputLine
	 *        A text line holding a series of comma-separated values, which will
	 *        be used to populate fields of this Entity.
	 * 
	 * @param lineNbr
	 *        Line number indicating current position in the input csv file.
	 * 
	 * @exception IOException
	 */
	public CsvDistributorProductLineDelete(PPlusUserContext userContext, ManagedBeanFactory beanFactory, String[] headers, String inputLine, int lineNbr)
		throws IOException
	{
		super(userContext, beanFactory, headers, inputLine, lineNbr);
		setTrxType(ServiceManagerInput.EVENT_MODE_DELETE);
	}

	
	/**
	 * @return Type of <code>CsvEntity</code> associated with this object.
	 */
	@Override
	public CsvEntityType getEntityType()
	{
		return CsvEntityType.DSTPRDLDEL;
	}

	
}
