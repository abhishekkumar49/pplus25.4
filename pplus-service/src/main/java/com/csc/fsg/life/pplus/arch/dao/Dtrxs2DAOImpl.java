package com.csc.fsg.life.pplus.arch.dao;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.Dtrxs2Model;

/* Modifications: ENH1271 */

/**
	Data access class for table DTRXS2.
**/
public class Dtrxs2DAOImpl 
	extends BaseSqlSessionSupport
	implements Dtrxs2DAO
{
	
	/**
	   Creates a new Dtrxs2DAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public Dtrxs2DAOImpl(UserContext context)
    {
        super(context);
    }
    
    @Override
	public Dtrxs2Model selectMaxSequenceId() {
		return  getSqlSession().selectOne("selectMaxSequenceIdFromDTRXS2");
	}
}
