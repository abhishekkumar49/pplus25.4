package com.csc.fsg.life.pplus.arch.dao;

import java.util.*;
import java.sql.*;

// Spring Framework
import org.springframework.dao.*;

// Data Models
import com.csc.fsg.life.pplus.arch.bo.*;

/**
	Data access interface for table TOBPO.
**/
public interface TobpoDAO
{

	/**
	 *	Query TOBPO by using the primary keys in the given model.
	 *  Primary Keys are:
     *    companyCode
     *    stateCode
     *    variationCode1
     *    variationCode2
     *    planCode
     *    productLine
     *    trainingType
     *    effectiveDate
     *    userArea
     *    coursePointer1
     *    coursePointer2
     *    coursePointer3
     *    coursePointer4
     *    coursePointer5
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public TobpoModel selectByPrimaryKey(TobpoModel model);
	
	/**
	 *	Query TOBPO for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromTOBPO(TobpoModel model);

	public List<TobpoModel> selectWildcardFromTOBPO(TobpoModel model);
}
