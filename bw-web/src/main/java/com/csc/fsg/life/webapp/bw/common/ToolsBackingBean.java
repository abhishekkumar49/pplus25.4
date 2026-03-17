package com.csc.fsg.life.webapp.bw.common;


import com.csc.fsg.life.avm.environments.AVMConfigBean;
import com.csc.fsg.life.bw.context.BWApplicationConfigBean;

public class ToolsBackingBean 
    extends BWBaseBackingBean
{
    private AVMConfigBean avmConfigBean = null;
	private BWApplicationConfigBean bwConfigBean = null;

    public void setAvmConfigBean(AVMConfigBean bean)
    {
        avmConfigBean = bean;
    }

	public void setBWConfigBean(BWApplicationConfigBean bean)
	{
		bwConfigBean = bean;
	}
    
    public String getAvmLink()
    {
        return avmConfigBean.getAvmServerlink();
    }
    
}
