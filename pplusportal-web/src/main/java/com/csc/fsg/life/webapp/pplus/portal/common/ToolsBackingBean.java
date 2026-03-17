package com.csc.fsg.life.webapp.pplus.portal.common;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.avm.environments.AVMConfigBean;
import com.csc.fsg.life.pplus.portal.context.PPlusPortalApplicationConfigBean;

public class ToolsBackingBean 
    extends PPlusPortalBaseBackingBean
{
    private AVMConfigBean avmConfigBean = null;
	private PPlusPortalApplicationConfigBean pplusConfigBean = null;

    public void setAvmConfigBean(AVMConfigBean bean)
    {
        avmConfigBean = bean;
    }

	public void setPplusConfigBean(PPlusPortalApplicationConfigBean bean)
	{
		pplusConfigBean = bean;
	}
    
    public String getAvmLink()
    {
        return avmConfigBean.getAvmServerlink();
        //return avmConfigBean.getAvmServerlink() + 
		//  "&appKey=+" + getUserContext().getPasswordE() + 
		 // "!$" + getUserContext().getUserId();
    }
    
    public String getPwLink()
    {
        return pplusConfigBean.getCdLink();
       // return pplusConfigBean.getCdLink() + 
       // "&appKey=+" + getUserContext().getPasswordE() + 
       // "!$" + getUserContext().getUserId();
    }
}
