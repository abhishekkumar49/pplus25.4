package com.csc.fsg.life.webapp.aa.common;

import java.io.IOException;
import java.io.OutputStream;
import java.io.Serializable;
import java.util.Iterator;

import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.servlet.http.HttpServletResponse;

import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.webapp.aa.summarybar.AaSummary;
import com.csc.fsg.life.webapp.common.BaseBackingBean;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

public abstract class AaBaseBackingBean extends BaseBackingBean implements Serializable {
	
	// utility for retrieving error messages
	protected FacesErrorUtil baseErrorUtil = null;
	 // utility for retrieving error messages
    protected FacesErrorUtil sqlErrorUtil = null;
    
	public AaBaseBackingBean() {
		baseErrorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.aa.common.AaBase");
		sqlErrorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.aa.common.SQLErrorMessages");
	}

	/**
	 * Builds the parameter object required for invoking business services.
	 * 
	 * @return ServiceParam
	 */
	protected ServiceParam buildServiceParam() {
		ServiceParam param = super.buildServiceParam();
		return param;
	}
	
	/**
	 * 
	 * @param contentType
	 *            Type of the file to be exported.
	 * @param fileName
	 *            Name of the file to be exported.
	 * @return OutputStream
	 * @throws IOException
	 */
	public OutputStream getOutputStreamToExportFile(String contentType , String fileName) throws IOException {
		HttpServletResponse response = (HttpServletResponse) FacesContext.getCurrentInstance().getExternalContext().getResponse();
		response.setContentType(contentType);
		response.setHeader("Expires", "0");
		response.setHeader("Cache-Control", "must-revalidate, post-check=0, pre-check=0");
		response.setHeader("Pragma", "public");
		response.setHeader("Content-disposition", "attachment;filename=" + fileName);
		return response.getOutputStream();
	}

	public void pageClear() {
		if (getSessionData() != null) {
			
			// Reset the navigation tabs
			resetNavigationState();
		}
	}

	public void resetNavigationState() {
		FacesUtils.resetManagedBean("NavigationBackingBean");
	}

    /**
     * Build the summary object that will be used to build the summary bar.
     */
    public void buildSummary() {
        AaSummary summary = new AaSummary();
        AaSessionData sessionData = (AaSessionData)getSessionData();
        sessionData.setSummary(summary);
    }
    
    /**
     * Clear the summary object.
     */
    public void clearSummary() {
        AaSessionData sessionData = (AaSessionData)getSessionData();
        sessionData.setSummary(null);
    }
    
    public AaSummary getSummary() {
        AaSessionData sessionData = (AaSessionData)getSessionData();
        return sessionData.getSummary();
    }
    
	/**
	 * @param root
	 * @param id
	 * @return UIComponent
	 */
	protected UIComponent findJSFComponent(UIComponent root, String id) {
		if (root.getId() != null && root.getId().equals(id))
			return root;

		if (root.getChildCount() == 0)
			return null;

		for (Iterator<UIComponent> i = root.getChildren().iterator(); i.hasNext();) {
			UIComponent comp = findJSFComponent((UIComponent) i.next(), id);
			if (comp != null)
				return comp;
		}

		return null;
	}

}