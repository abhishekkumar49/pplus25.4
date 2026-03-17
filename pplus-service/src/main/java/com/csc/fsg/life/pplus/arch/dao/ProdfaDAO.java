package com.csc.fsg.life.pplus.arch.dao;

import java.util.*;
import java.sql.*;

// Spring Framework
import org.springframework.dao.*;

// Data Models
import com.csc.fsg.life.pplus.arch.bo.*;

/**
	Data access interface for table PRODFA.
**/
public interface ProdfaDAO
{

	/**
	 *	Query PRODFA by using the primary keys in the given model.
	 *  Primary Keys are:
     *    companyCode
     *    producerId
     *    agtAcctId
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public ProdfaModel selectByPrimaryKey(ProdfaModel model);
	
	/**
	 *	Query PRODFA for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromPRODFA(ProdfaModel model);
	
	public void updatePRODFA(ProdfaModel model)
	throws DataAccessException;
	
	public void insertPRODFA(ProdfaModel model)
	throws DataAccessException;
	
	public  void deletePRODFA(ProdfaModel model)
	throws DataAccessException;
	
}
