package com.csc.fsg.life.pplus.performance.dao;

import java.util.List;
import java.util.Properties;

import jakarta.annotation.PostConstruct;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.ibatis.session.ExecutorType;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.mybatis.spring.SqlSessionFactoryBean;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.core.io.support.ResourcePatternResolver;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.stereotype.Component;
import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.support.TransactionCallback;
import org.springframework.transaction.support.TransactionTemplate;

import com.csc.fsg.life.biz.dao.BaseSqlSessionDaoSupport;
import com.csc.fsg.life.common.config.PerformanceLogConfigBean;
import com.csc.fsg.life.pplus.performance.bo.VlogjModel;

/* Modifications: T0190, T0199, T0247 */

/**
 * Data access class for table VLOGJ.
 */
@Component
public class VlogjDAOImpl
	extends BaseSqlSessionDaoSupport
	implements VlogjDAO
{
	protected static final Log log = LogFactory.getLog("com.csc.fsg");

	@Autowired
	private PerformanceLogConfigBean logConfigBean = null;
	private SqlSessionFactory sqlSessionFactory = null;

	@PostConstruct
	protected void initializeFramework()
	{
		try {
			ResourcePatternResolver resolver = new PathMatchingResourcePatternResolver();
			Resource resource = resolver.getResource("classpath:com/csc/fsg/life/pplus/performance/mappers/mapper-config-performance.xml");

			Properties props = new Properties();
			props.setProperty("performanceSchema", logConfigBean.getPerformanceSchema());

			SqlSessionFactoryBean factory = new SqlSessionFactoryBean();
			factory.setConfigLocation(resource);
			factory.setDataSource(logConfigBean.getDataSource());
			factory.setConfigurationProperties(props);

			factory.afterPropertiesSet();
			sqlSessionFactory = factory.getObject();
			setSqlSessionTemplate(new SqlSessionTemplate(sqlSessionFactory));
		}
		catch (Exception e) {
			log.error("Unable to create SqlSessionTemplate for performance logging. Failed with error: " + e.getMessage());
		}
	}

	private void fixupSelectColumns(VlogjModel model)
	{
		String activityId = model.getLogActivityId();
		if (activityId != null)
			model.setLogActivityId(activityId.toUpperCase());

		String userId = model.getLogUserId();
		if (userId != null)
			model.setLogUserId(userId.toUpperCase());

		String environment = model.getLogEnvironment();
		if (environment != null)
			model.setLogEnvironment(environment.toUpperCase());
	}

	/**
	 * Query VLOGJ by using the primary keys in the given model.
	 * 
	 * @param model
	 *        The object containing primary key values to query on.
	 * @return the row object that matched the query.
	 */
	public VlogjModel selectByPrimaryKey(VlogjModel model)
	{
		fixupSelectColumns(model);
		return (VlogjModel) getSqlSession().selectOne("selectByPrimaryKeyFromVLOGJ", model);
	}

	/**
	 * Query VLOGJ for one or many records. The query will be dynamically
	 * created based upon the populated attributes in the given model.
	 * 
	 * @param model
	 *        The object containing values to query on.
	 * @return the list of rows that matched the query.
	 */
	@SuppressWarnings("unchecked")
	public List<VlogjModel> selectListFromVLOGJ(VlogjModel model)
	{
		fixupSelectColumns(model);
		return getSqlSession().selectList("selectListFromVLOGJ", model);
	}

	/**
	 * Query VLOGJ for one or many records. The query will be dynamically
	 * created based upon the populated attributes in the given model.
	 * <p>
	 * Any rows matching the currently-active Activity will be omitted from the
	 * returned list.
	 * 
	 * @param model
	 *        The object containing values to query on.
	 * @return the list of rows that matched the query.
	 */
	@SuppressWarnings("unchecked")
	public List<VlogjModel> selectInactiveListFromVLOGJ(VlogjModel model)
	{
		fixupSelectColumns(model);
		return getSqlSession().selectList("selectInactiveListFromVLOGJ", model);
	}

	/**
	 * Delete one or more rows from VLOGJ, not including rows matching the
	 * currently-active Activity.
	 * 
	 * @param model
	 *        The object containing primary key values to query on.
	 */
	public void deleteInactive(VlogjModel model)
	{
		fixupSelectColumns(model);
		getSqlSession().delete("deleteInactiveFromVLOGJ", model);
	}

	/**
	 * Insert a list of rows into VLOGJ utilizing the data in the given model
	 * list.
	 */
	public void insertVLOGJ(final List<VlogjModel> modelList)
	{
		// Note: The session must be used directly, rather than through
		// getSqlSessionTemplateDelegate(), in order to avoid race condition as
		// the performance log attempts to write metrics captured at each
		// iteration if writing performance log table rows.

		DataSourceTransactionManager trxManager = new DataSourceTransactionManager(logConfigBean.getDataSource());
		TransactionTemplate tt = new TransactionTemplate(trxManager);

		tt.execute(new TransactionCallback<Void>() {
			public Void doInTransaction(TransactionStatus status)
			{
				SqlSession batchSession = sqlSessionFactory.openSession(ExecutorType.BATCH);
				try {
					for (VlogjModel model : modelList)
						batchSession.insert("insertVLOGJ", model);
					return null;
				}
				finally {
					batchSession.flushStatements();
					batchSession.close();
				}
			}
		});
	}
}
