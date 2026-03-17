package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.apache.ibatis.session.ExecutorType;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.biz.dao.SqlSessionTemplateDelegate;
import com.csc.fsg.life.biz.service.BatchId;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.XgbatchTempModel;

/* Modifications: T0190, T0199 */

/**
 * Data access class for table XGBATCH_TEMP.
 */
public class XgbatchTempDAOImpl
	extends BaseSqlSessionSupport
	implements XgbatchTempDAO
{
	/**
	 * Creates a new XgbatchTempDAOImpl for the specified user context.
	 * 
	 * @param context
	 *        The user context.
	 */
	public XgbatchTempDAOImpl(UserContext context)
	{
		super(context);
	}
	
	/**
	 * Create a new XgbatchTempDAOImpl for the specified user context, using the
	 * provided executor type.
	 * 
	 * @param context
	 *        The user context.
	 * @param executorType
	 *        SQL executor type
	 */
    public XgbatchTempDAOImpl(UserContext context, ExecutorType executorType)
    {
    	super(context, executorType);
    }

	/**
	 * Query XGBATCH_TEMP by using the primary keys in the given model.
	 * messageKey sequenceNo dataArea
	 * 
	 * @param model
	 *        The object containing key values to query on.
	 * @return the row object that matched the query.
	 */
	public XgbatchTempModel selectByPrimaryKey(XgbatchTempModel model)
	{
		return (XgbatchTempModel) getSqlSession().selectOne("selectByPrimaryKeyFromXGBATCHTEMP", model);
	}

	/**
	 * Query XGBATCH_TEMP for one or more rows. The query will be dynamically
	 * created based upon the populated attributes in the given model.
	 * 
	 * @param model
	 *        The object containing values to query on.
	 * @return the list of rows that matched the query.
	 */
	public List<XgbatchTempModel> selectListFromXGBATCHTEMP(XgbatchTempModel model)
	{
		@SuppressWarnings("unchecked")
		List<XgbatchTempModel> results = getSqlSession().selectList("selectListFromXGBATCHTEMP", model);
		return results;
	}

	/**
	 * Insert a collection of rows filled with data supplied in <em>rowList</em>
	 * into XGBATCH_TEMP.
	 * 
	 * @param rowList
	 *        A list of table row model objects containing data to be inserted.
	 */
	public void insertXGBATCHTEMP(final List<XgbatchTempModel> rowList)
	{
		SqlSessionTemplateDelegate sqlSessionTemplateDelegate = getSqlSessionTemplateDelegate();

		try {
			sqlSessionTemplateDelegate.beginBatch();
			for (XgbatchTempModel model : rowList) {
				sqlSessionTemplateDelegate.insert("insertXGBATCHTEMP", model);
			}
		}
		finally {
			sqlSessionTemplateDelegate.endBatch();
		}
	}

	/**
	 * Delete XGBATCH_TEMP rows representing a specific Batch Event.
	 * 
	 * @param batchId
	 *        Key information used to uniquely identify the invoked Batch Event.
	 */
	public void deleteXGBATCHTEMP(BatchId batchId)
	{
		getSqlSession().delete("deleteBatchEventFromXGBATCHTEMP", batchId);
	}
}
