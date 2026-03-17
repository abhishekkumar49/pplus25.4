package com.csc.fsg.life.webapp.pplus.hierarchy;

import java.util.List;

import org.springframework.util.*;

import com.csc.fsg.life.pplus.arch.bo.*;

/**
 * This class contains multiple agreements hierarchy report to be displayed on the Entire
 * Hierarchy report page.
 */

public class HierarchyEntireReportRows
{
	private List<HierarchyEntireReportRow> report;

	/**
	 * @return Current value of the property <em>reportLabel</em>.
	 */
	public String getReportLabel()
	{
		if (report.size() == 0)
			return "";

		StringBuffer buf = new StringBuffer();
		HmReportModel model = report.get(0).getModel();
		String corporateName = model.getSubCorpName();

		if (StringUtils.hasText(corporateName))
		{
			buf.append(corporateName);
		}
		else
		{
			buf.append(model.getSubFirstName());
			buf.append(' ');
			buf.append(model.getSubLastName());
		}

		buf.append(" (");
		buf.append(model.getSubordAgentId());
		buf.append('-');
		buf.append(model.getSubordAgentPro());
		buf.append(')');

		return buf.toString();
	}
	
	/**
	 * @return Current value of the property <em>report</em>.<br>
	 *         The returned object is a list of report lines - each element will
	 *         provide information to render one line of the report.
	 */
	public List<HierarchyEntireReportRow> getReport() {
		return report;
	}

	public void setReport(List<HierarchyEntireReportRow> report) {
		this.report = report;
	}
	 
}
