
package com.csc.fsg.life.pw.web.environment;

import java.util.*;

import com.csc.fsg.life.common.config.*;
import com.csc.fsg.life.convert.*;
import com.csc.fsg.life.pw.web.config.AppConfig;
import com.csc.fsg.life.pw.web.io.InfoException;
import com.csc.fsg.life.pw.web.io.StructureTableCache;
import com.csc.fsg.life.security.SecurityManager;

/* Modifications: T0091 ,T0115, T0113, ENH1220P */
// ENH961 - use InfoException

public class EnvironmentManager {
	
	private Map<String, Environment> environments = new TreeMap<String, Environment>();		
	
    private static EnvironmentManager envMgr = null;
    
    private SecurityManager securityManager = null;
    
        
    private EnvironmentManager()   {
    	envMgr = this;
    }
    
    public static EnvironmentManager getInstance() {
    	if (envMgr==null)
    		envMgr = new EnvironmentManager();
        return envMgr;
    }
    
	public Map<String, Environment> getEnvironments() {
		return environments;
	}

	public void setEnvironments(Map<String, Environment> environments) {
		this.environments = environments;
	}

	public Environment getEnvironment(String key){
		if (key!=null)
			return environments.get(key.trim());
		return null;
	}
	
	public void setEnvironment(String key,Environment env){
		environments.put(key,env);
	}
	
	public SecurityManager getSecurityManager() {
		return securityManager;
	}
	
	public void setSecurityManager(SecurityManager securityManager) {
		this.securityManager = securityManager;
	}
	
	public void init() throws Exception{
		
		Map cenvs = CommonApplicationConfigBean.getInstance().getEnvironments();
		Iterator iter = cenvs.keySet().iterator();
		while (iter.hasNext()){
			try{
				ApplicationEnvironmentBean bean = (ApplicationEnvironmentBean)cenvs.get(iter.next());
				String envId = bean.getName();
				String hv = bean.getHighValueEncoding();
				if (hv==null)
					throw new InfoException("HighValue Encoding is not set for "+envId);
				
				Environment env = new Environment();
				env.setId(envId);
				env.setDescription(bean.getDisplayName());
				env.setBrDatasource(bean.getJndiDataSource());
				env.setSchema(((EnvDbInfoBean)bean.getDefaultEnvDbInfo(EnvDbInfoBean.TYPE_RULE)).getSchema());
				env.setProps(AppConfig.getEnvProps(envId));
				env.setNexEnv(bean.getConverter() instanceof ASCIIConverter);
				env.setHighValueEncoding(bean.getHighValueEncoding());
				environments.put(envId, env);
				env.initialize();
				
			}catch (Exception e) {
				//continue loading other environments
				e.printStackTrace();
			}
		}
		StructureTableCache.getInstance();
	}
}
