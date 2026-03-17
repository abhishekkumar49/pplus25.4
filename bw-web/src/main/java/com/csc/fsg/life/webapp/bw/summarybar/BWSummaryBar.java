package com.csc.fsg.life.webapp.bw.summarybar;

import java.io.IOException;

import jakarta.faces.context.ResponseWriter;

import com.csc.fsg.life.bw.context.BWUserContext;
import com.csc.fsg.life.bw.plan.bo.PlanInfo;
import com.csc.fsg.life.bw.tablemanagement.bo.TableData;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.webapp.bw.common.FormulaBuilderSessionData;
import com.csc.fsg.life.webapp.bw.common.SummaryBarViewHelper;
import com.csc.fsg.life.webapp.summarybar.SummaryBar;
import com.csc.fsg.life.webapp.summarybar.SummaryBarBackingBean;


/**
 */
public class BWSummaryBar
	extends SummaryBar
{

	/**
	 * @param writer
	 * @param bean
	 * @exception IOException
	 */
	protected void renderSummaryBar(ResponseWriter writer, SummaryBarBackingBean bean) 
		throws IOException
	{
		StringBuffer buf = new StringBuffer(1024);
		BWSummaryBarBackingBean bwbean = (BWSummaryBarBackingBean)bean;
		SummaryBarViewHelper view = bwbean.getViewHelper();
		BWUserContext userContext = (BWUserContext)bwbean.getUserContext();
		
		boolean disabledByNoSession = false;
		String message = "";
		String colSpanStr = "";
		
		if (view == null)
			disabledByNoSession = true;

		if (disabledByNoSession)
			buf.append(renderNoSummaryBar(colSpanStr, message));
		else if(userContext.getMode() == BWUserContext.MODE_GENERAL) {
			buf.append(renderGeneral(view));
		} else if(userContext.getMode() == BWUserContext.MODE_PLAN) {
			buf.append(renderPlan(view));
		} else if(userContext.getMode() == BWUserContext.MODE_TABLE_MGMT) {
			buf.append(renderTable(view));
		}  else if(userContext.getMode() == BWUserContext.MODE_FORMULA_BUILDER) {
			buf.append(renderFormulaBuilder(view));
		} else if(userContext.getMode() == BWUserContext.MODE_PLAN_EXTRACT) {
			buf.append(renderGeneral(view));
		}
		writer.write(buf.toString());
	}
     
	private String renderGeneral(SummaryBarViewHelper view) {
    	
        StringBuffer buf = new StringBuffer(1024);
		
		String companyCode = view.getCompanyCode();
			
        buf.append("<tr height=\"20px\">");
        buf.append("<td width=\"100%\" colspan=\"4\">");
        buf.append("<table width=\"100%\" cellspacing=\"0px\" cellpadding=\"0px\" style=\"border-bottom: 2 solid #000000; padding: 0px; margin: 0px;\">");
		
        buf.append("  <tr>\n");
        buf.append("  <td>\n");
        buf.append("      " + TABLE_START);
        buf.append("        <tr>\n");

		buf.append(renderSBText(renderSBLabel("Company:", companyCode)));
        buf.append("    </tr>\n");
        buf.append("    </table>\n");
        buf.append("  </td>\n");
        buf.append("  </tr>\n");

        buf.append("</table>");
        buf.append("</td>");
        buf.append("</tr>");
		
        return buf.toString();
    }
	
	private String renderPlan(SummaryBarViewHelper view) {
    	
        StringBuffer buf = new StringBuffer(1024);
		
		String companyCode = view.getCompanyCode();
		String planID = view.getPlanID();
		String planName = view.getPlanName();
			
        buf.append("<tr height=\"20px\">");
        buf.append("<td width=\"100%\" colspan=\"4\">");
        buf.append("<table width=\"100%\" cellspacing=\"0px\" cellpadding=\"0px\" style=\"border-bottom: 2 solid #000000; padding: 0px; margin: 0px;\">");
		
        buf.append("  <tr>\n");
        buf.append("  <td>\n");
        buf.append("      " + TABLE_START);
        buf.append("        <tr>\n");

		buf.append(renderSBText(renderSBLabel("Company:", companyCode)));
		buf.append(renderSBText(renderSBLabel("Plan ID:", planID)));
		buf.append(renderSBText(renderSBLabel("Plan Name:", planName)));
        buf.append("    </tr>\n");
        buf.append("    </table>\n");
        buf.append("  </td>\n");
        buf.append("  </tr>\n");

        buf.append("</table>");
        buf.append("</td>");
        buf.append("</tr>");
		
        return buf.toString();
    }
	
	private String renderTable(SummaryBarViewHelper view) {
    	
        StringBuffer buf = new StringBuffer(1024);
			
        buf.append("<tr height=\"20px\">");
        buf.append("<td width=\"100%\" colspan=\"4\">");
        buf.append("<table width=\"100%\" cellspacing=\"0px\" cellpadding=\"0px\" style=\"border-bottom: 2 solid #000000; padding: 0px; margin: 0px;\">");
		
        buf.append("  <tr>\n");
        buf.append("  <td>\n");
        buf.append("      " + TABLE_START);
        buf.append("        <tr>\n");

		buf.append(renderSBText(renderSBLabel("Company:", view.getCompanyCode())));
		buf.append(renderSBText(renderSBLabel("Table ID:", view.getTableId())));
		buf.append(renderSBText(renderSBLabel("Table ID Name:", view.getTableIdName())));
        buf.append("    </tr>\n");
        buf.append("    </table>\n");
        buf.append("  </td>\n");
        buf.append("  </tr>\n");

        buf.append("</table>");
        buf.append("</td>");
        buf.append("</tr>");
		
        return buf.toString();
    }
	
	private String renderFormulaBuilder(SummaryBarViewHelper view) {
    	
        StringBuffer buf = new StringBuffer(1024);
		
		String companyCode = view.getCompanyCode();
		String planID = view.getPlanID();
		String planName = view.getPlanName();
			
        buf.append("<tr height=\"20px\">");
        buf.append("<td width=\"100%\" colspan=\"4\">");
        buf.append("<table width=\"100%\" cellspacing=\"0px\" cellpadding=\"0px\" style=\"border-bottom: 2 solid #000000; padding: 0px; margin: 0px;\">");
		
        buf.append("  <tr>\n");
        buf.append("  <td>\n");
        buf.append("      " + TABLE_START);
        buf.append("        <tr>\n");

		buf.append(renderSBText(renderSBLabel("Company:", companyCode)));
		if (planID != null && !planID.equals(""))
			buf.append(renderSBText(renderSBLabel("Plan ID:", planID)));
		if (planName != null && !planName.equals(""))
			buf.append(renderSBText(renderSBLabel("Plan Name:", planName)));
		
        buf.append("    </tr>\n");
        buf.append("    </table>\n");
        buf.append("  </td>\n");
        buf.append("  </tr>\n");

        buf.append("</table>");
        buf.append("</td>");
        buf.append("</tr>");
		
        return buf.toString();
    }
	
	public SummaryBarViewHelper buildSummaryBar(BWUserContext userContext) {
        SummaryBarViewHelper summaryBar = new SummaryBarViewHelper();
        summaryBar.setCompanyCode(DAOUtils.safeString(userContext.getCompanyCode()).trim());

        return summaryBar;
	}
	
	/**
     * @return SummaryBarViewHelper
     */
    public SummaryBarViewHelper buildSummaryBar(BWUserContext userContext, PlanInfo planInfo) 
    {
        SummaryBarViewHelper summaryBar = new SummaryBarViewHelper();
        summaryBar.setCompanyCode(DAOUtils.safeString(userContext.getCompanyCode()).trim());
        summaryBar.setPlanID(DAOUtils.safeString(planInfo.getSourceInfoId()).trim());
        summaryBar.setPlanName(DAOUtils.safeString(planInfo.getSourceInfoName()).trim());
        return summaryBar;
    }
    
    /**
     * @return SummaryBarViewHelper
     */
    public SummaryBarViewHelper buildSummaryBar(BWUserContext userContext, TableData tableData) 
    {
        SummaryBarViewHelper summaryBar = new SummaryBarViewHelper();
        summaryBar.setCompanyCode(DAOUtils.safeString(userContext.getCompanyCode()).trim());
        summaryBar.setTableId(DAOUtils.safeString(tableData.getCode()).trim());
        summaryBar.setTableIdName(DAOUtils.safeString(tableData.getLabel()).trim());
        return summaryBar;
    }
    
    /**
     * @return SummaryBarViewHelper
     */
    public SummaryBarViewHelper buildSummaryBar(BWUserContext userContext, FormulaBuilderSessionData formulaBuilderData) 
    {
        SummaryBarViewHelper summaryBar = new SummaryBarViewHelper();
        summaryBar.setCompanyCode(DAOUtils.safeString(userContext.getCompanyCode()).trim());
		if (formulaBuilderData != null && formulaBuilderData.getPlanInfo() != null) {
        	summaryBar.setPlanID(DAOUtils.safeString(formulaBuilderData.getPlanInfo().getSourceInfoId()).trim());
            summaryBar.setPlanName(DAOUtils.safeString(formulaBuilderData.getPlanInfo().getSourceInfoName()).trim());
        }
        return summaryBar;
    }
}
