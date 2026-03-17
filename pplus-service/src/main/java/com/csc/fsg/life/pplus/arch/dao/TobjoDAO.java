package com.csc.fsg.life.pplus.arch.dao;

import java.util.*;
import java.sql.*;

// Spring Framework
import org.springframework.dao.*;

// Data Models
import com.csc.fsg.life.pplus.arch.bo.*;

/**
	Data access interface for table TOBJO.
**/
public interface TobjoDAO
{

	/**
	 *	Query TOBJO by using the primary keys in the given model.
	 *  Primary Keys are:
     *    companyCode
     *    stateCode
     *    variationCode1
     *    variationCode2
     *    planCode
     *    effectiveDate
     *    licenseAloa1Code
     *    licenseAloa2Code
     *    licenseAloa3Code
     *    licenseAloa4Code
     *    licenseAloa5Code
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public TobjoModel selectByPrimaryKey(TobjoModel model);
	
	/**
	 *	Query TOBJO for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromTOBJO(TobjoModel model);
}
