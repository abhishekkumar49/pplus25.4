package com.csc.fsg.life.pplus.arch.service;

import org.springframework.stereotype.Service;

import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.biz.service.BusinessServiceException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.config.ApplicationEnvironmentBean;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.Tob1oModel;
import com.csc.fsg.life.pplus.arch.bo.Tob1oModelImpl;
import com.csc.fsg.life.pplus.arch.dao.Tob1oDAO;
import com.csc.fsg.life.pplus.arch.dao.Tob1oDAOImpl;

/* Modifications: T0199 */

@Service("highValueDiscoveryService")
public class HighValueDiscoveryServiceImpl
	extends BusinessService
	implements HighValueDiscoveryService
{
	private static final long serialVersionUID = 985452756530842541L;

	private static final Log log = LogFactory.getLog("com.csc.fsg");
	private static final String TEST_COMPANY_CODE = "ZZZ";

	/**
	 * This method is used to determine actual value of the high-value
	 * character, given Java environment's current file encoding, and target
	 * database's code page.<br>
	 * The high-value character, when written to a CHAR field in the database,
	 * will result in actual value of 0xff.
	 * 
	 * @return The discovered value of the high-value character.
	 */
	public synchronized char discoverHighValueCharacter(ServiceParam param)
		throws BusinessException
	{
		
		char highValueCharacter = 0;

		try
		{
			deleteTestRow(param.getUserContext());
			insertTestRow(param.getUserContext());
			Tob1oModel testRow = retrieveTestRow(param.getUserContext());

			String highValueString = testRow.getUserArea().toLowerCase();
			highValueCharacter = highValueString.charAt(0);
		}
		catch (DataAccessException e)
		{
			e.printStackTrace();
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}
		finally
		{
			try
			{
				deleteTestRow(param.getUserContext());
			}
			catch (DataAccessException e)
			{
				e.printStackTrace();
				throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
			}
		}

		logDiscoveredCharacter(param.getUserContext(), highValueCharacter);
		return highValueCharacter;
	}

	/**
	 * Insert a test row into TOBO1O.
	 */
	private void insertTestRow(UserContext context)
	{
		byte[] highValueBytes = new byte[8];
		Arrays.fill(highValueBytes, (byte) 0xff);

		Tob1oDAO dao = new Tob1oDAOImpl(context);
		Tob1oModel model = new Tob1oModelImpl();

		model.setCompanyCode(TEST_COMPANY_CODE);
		try {
			if(ApplicationEnvironmentBean.getEnvironment().getHighValueEncoding() != null)
				model.setUserArea(new String(highValueBytes,ApplicationEnvironmentBean.getEnvironment().getHighValueEncoding()));
			else
				model.setUserArea(new String(highValueBytes));
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}
		//model.setUserAreaBytes(highValueBytes);
		model.setCompanyName("");
		model.setCompanyNameAbbrv("");
		dao.insertTOB1OFromBytes(model);
	}

	/**
	 * @return Contents of the test row retrieved from TOBO1O.
	 */
	private Tob1oModel retrieveTestRow(UserContext context)
	{
		Tob1oDAO dao = new Tob1oDAOImpl(context);
		Tob1oModel model = new Tob1oModelImpl();

		model.setCompanyCode(TEST_COMPANY_CODE);
		List<Tob1oModel> results = dao.selectListFromTOB1O(model);

		assert results.size() == 1;
		return results.get(0);
	}

	/**
	 * Delete the test row from TOBO1O.
	 */
	private void deleteTestRow(UserContext context)
	{
		Tob1oDAO dao = new Tob1oDAOImpl(context);
		Tob1oModel model = new Tob1oModelImpl();

		model.setCompanyCode(TEST_COMPANY_CODE);
		dao.deleteFromTOB1O(model);
	}

	/**
	 * Echo value of the newly-discovered high-value character on the system
	 * log.
	 */
	private void logDiscoveredCharacter(UserContext context, char highValueCharacter)
	{
		StringBuffer buf = new StringBuffer("Discovered value of the High-Value character in ");
		buf.append(context.getApplicationEnvironmentName());
		buf.append(" is '\\u");

		String hexString = Integer.toHexString(highValueCharacter);
		if (hexString.length() < 4)
			buf.append("0000".substring(0, 4 - hexString.length()));

		buf.append(hexString);
		buf.append("\'.");

		log.info(buf.toString());
	}
}
