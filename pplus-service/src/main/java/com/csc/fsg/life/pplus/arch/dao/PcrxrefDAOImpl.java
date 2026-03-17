package  com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.PcrxrefModel;

/* Modifications: T0190, T0199 */

/**
	Data access class for table MPRFC.
**/
public class PcrxrefDAOImpl
	extends BaseSqlSessionSupport
	implements PcrxrefDAO
{

	/**
	   Creates a new MprfcDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public PcrxrefDAOImpl(UserContext context)
    {
        super(context);
    }
    
    /**
	 * Fixes select columns. Handles performing upper-case, right justification,
	 * etc.
	 * 
	 * @param model
	 *        The object to fixup values in.
	 */
	private void fixupSelectColumns(PcrxrefModel model)
	{
		String companyCode = model.getCompanyCode();
		if (StringUtils.hasText(companyCode))
			model.setCompanyCode(companyCode.trim().toUpperCase());

		String agentId = model.getAgentID();
		if (StringUtils.hasText(agentId))
			model.setAgentID(DAOUtils.getJustifiedString(agentId.trim(), 10).toUpperCase());
		
	}

	/**
	 *	Query MPRFC for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List <PcrxrefModel> selectListFromPcrxref(PcrxrefModel model)
	throws DataAccessException
	{
		fixupSelectColumns(model);
		return getSqlSession().selectList("selectListFromPcrxref", model);
	}
}
