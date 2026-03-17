package com.csc.fsg.life.pplus.arch.dao;

import java.util.*;
import java.sql.*;

// Spring Framework
import org.springframework.dao.*;

// Data Models
import com.csc.fsg.life.pplus.arch.bo.*;
/* Modifications: ENH1247 */

/**
	Data access interface for table VENEXT.
**/
public interface VenextDAO
{

	/**
	 *	Query VENEXT by using the primary keys in the given model.
	 *  Primary Keys are:
     *    vendorId
     *    extractType
     *    courseId
     *    vendorCourseId
     *    extractFrequency
     *    nextExtractDate
     *    lastExtractDate
     *    lastChgOperator
     *    lastChgDate
     *    timeStamp
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public VenextModel selectByPrimaryKey(VenextModel model);
	
	/**
	 *	Query VENEXT for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromVENEXT(VenextModel model);
	/**
	 *	Query VENEXT to Insert a new record.
	 *
	 *  @param model The object containing values to be inserted.
	 *  @return the object model containing the inserted values.
	 */
	public VenextModel insertVENEXT(VenextModel model) throws DataAccessException;
	
	/**
	 *	Query VENEXT to Update an existing record.
	 *
	 *  @param model The object containing values to be updated.
	 *  @return integer to indicate whether update is successful or not.
	 */
	public int updateVENEXT(VenextModel model) throws DataAccessException;
	
	/**
	 * Query VENEXT to Delete an existing record.
	 * 
	 * @param model
	 *            The object containing key values corresponding to the table
	 *            row to be deleted.
	 * @return integer to indicate whether delete is successful or not.
	 */
	public int deleteVENEXT(VenextModel model) throws DataAccessException;
}
