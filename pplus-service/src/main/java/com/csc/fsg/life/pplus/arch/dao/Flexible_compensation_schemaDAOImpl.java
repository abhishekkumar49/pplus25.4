package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.Flexible_compensation_schemaModel;

/* Modifications: ENH1146, T0190, T0199 */
/**
	Data access class for table FLEXIBLE_COMPENSATION_SCHEMA.
**/
public class Flexible_compensation_schemaDAOImpl 
	extends BaseSqlSessionSupport
	implements Flexible_compensation_schemaDAO
{
	
	/**
	   Creates a new Flexible_compensation_schemaDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public Flexible_compensation_schemaDAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query FLEXIBLE_COMPENSATION_SCHEMA by using the primary keys in the given model.
     *    schemaId
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public Flexible_compensation_schemaModel selectByPrimaryKey(Flexible_compensation_schemaModel model)
	{
		return (Flexible_compensation_schemaModel)getSqlSession().selectOne("selectByPrimaryKeyFromFLEXIBLE_COMPENSATION_SCHEMA", model);
	}
	
	/**
	 *	Query FLEXIBLE_COMPENSATION_SCHEMA for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromFLEXIBLE_COMPENSATION_SCHEMA(Flexible_compensation_schemaModel model)
	{
		return getSqlSession().selectList("selectListFromFlexibleCompensationSchema", model);
	}


	@Override
	public void insert(Flexible_compensation_schemaModel model) throws DataAccessException {
		getSqlSession().insert("insertFLEXIBLE_COMPENSATION_SCHEMA", model);
	}


	@Override
	public List selectMaxSchemaIdFromFLEXIBLE_COMPENSATION_SCHEMA(Flexible_compensation_schemaModel model) {
		return  getSqlSession().selectList("inquireMaxSchemaIdFromFLEXIBLE_COMPENSATION_SCHEMA", model);
	}
}
