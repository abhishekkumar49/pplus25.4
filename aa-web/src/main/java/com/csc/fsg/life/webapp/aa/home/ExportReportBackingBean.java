package com.csc.fsg.life.webapp.aa.home;

import java.util.List;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.webapp.aa.common.AaBaseBackingBean;
import com.csc.fsg.life.webapp.export.ExportReport;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.LifeInitBean;

public class ExportReportBackingBean extends AaBaseBackingBean implements LifeInitBean {
	private static final long serialVersionUID = 4145123423495872004L;

	private FacesErrorUtil errorUtil = null;
	private String cycleIdentifier;
	private List<ExportReport> report = null;
	
	/**
	 * Constructor
	 */
	public ExportReportBackingBean() {
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.aa.home.ExportReport");
	}

	/**
	 * Lifecycle method used to initialize this bean prior to page load.
	 * 
	 * @exception BusinessException
	 */
	public void init() throws BusinessException {
		if (isInitialized())
			return;

		setInitialized(true);
		buildReport();
	}
	
	public String getCycleIdentifier() {
		return cycleIdentifier;
	}

	public void setCycleIdentifier(String cycleIdentifier) {
		this.cycleIdentifier = cycleIdentifier;
	}

	/**
	 * @return the report
	 */
	public List<ExportReport> getReport() {
		return report;
	}

	/**
	 * @param report
	 *            the report to set
	 */
	public void setReport(List<ExportReport> report) {
		this.report = report;
	}

	private void buildReport() throws BusinessObjectException {
		report = (List<ExportReport>)FacesUtils.getSessionAttribute("Report");
		cycleIdentifier = (String)FacesUtils.getSessionAttribute("CycleIdentifier");
		FacesUtils.removeSessionAttribute("Report");
		FacesUtils.removeSessionAttribute("CycleIdentifier");
	}
}