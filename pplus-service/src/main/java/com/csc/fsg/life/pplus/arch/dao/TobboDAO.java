package com.csc.fsg.life.pplus.arch.dao;

import java.util.*;
import java.sql.*;

// Spring Framework
import org.springframework.dao.*;

// Data Models
import com.csc.fsg.life.pplus.arch.bo.*;

/**
	Data access interface for table TOBBO.
**/
public interface TobboDAO
{

	/**
	 *	Query TOBBO by using the primary keys in the given model.
	 *  Primary Keys are:
     *    companyCode
     *    tableSubset
     *    variationCode1
     *    variationCode2
     *    basePlanCode
     *    coveragePlanCd
     *    effectiveDate
     *    userArea
     *    spClsCommCode
     *    spClsDuration
     *    spClsLimitInd
     *    ratFctrCommCode
     *    ratFctrDuration
     *    ratFctrDurLimI
     *    ratFctrAmtInd
     *    ratFctrAmtPct
     *    ratFctrAmtLimI
     *    flatExCommCode
     *    flatExDur
     *    flatExDurLimI
     *    flatExAccumInd
     *    flatExAmount
     *    flatExAmtLimI
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public TobboModel selectByPrimaryKey(TobboModel model);
	
	/**
	 *	Query TOBBO for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromTOBBO(TobboModel model);
}
