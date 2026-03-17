package com.csc.fsg.life.webapp.pplus.portal.summarybar;

import java.io.IOException;

import jakarta.faces.context.ResponseWriter;

import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.portal.context.PPlusPortalUserContext;
import com.csc.fsg.life.webapp.pplus.portal.common.SummaryBarViewHelper;
import com.csc.fsg.life.webapp.summarybar.SummaryBar;
import com.csc.fsg.life.webapp.summarybar.SummaryBarBackingBean;


/**
 */
public class PPlusSummaryBar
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
		PPlusSummaryBarBackingBean pplusbean = (PPlusSummaryBarBackingBean)bean;
		SummaryBarViewHelper view = pplusbean.getViewHelper();
		PPlusPortalUserContext userContext = (PPlusPortalUserContext)pplusbean.getUserContext();
		
		boolean disabledByNoSession = false;
		String message = "";
		String colSpanStr = "";
		
		if (view == null)
			disabledByNoSession = true;

		if (disabledByNoSession)
			buf.append(renderNoSummaryBar(colSpanStr, message));
		else if(userContext.getMode() == PPlusPortalUserContext.MODE_GENERAL){
			buf.append(renderGeneral(view));
		}
		
		
		writer.write(buf.toString());
	}
	
	private String renderGeneral(SummaryBarViewHelper view) {
    	
        StringBuffer buf = new StringBuffer(1024);
		
		String companyCode = view.getCompanyCode();
		String userId = view.getUserId();
		String name = view.getProducerName();	
 		String npn = view.getNationalProdNo();
		String id = view.getProducerID();
			
        buf.append("<tr height=\"20px\">");
        buf.append("<td width=\"100%\" colspan=\"4\">");
        buf.append("<table width=\"100%\" cellspacing=\"0px\" cellpadding=\"0px\" style=\"border-bottom: 2 solid #000000; padding: 0px; margin: 0px;\">");
		
        buf.append("  <tr>\n");
        buf.append("  <td>\n");
        buf.append("      " + TABLE_START);
        buf.append("        <tr>\n");

        buf.append(renderSBText(renderSBLabel("Company: ", companyCode)));
        if(name != null && !name.trim().equalsIgnoreCase(""))
 			buf.append(renderSBText(renderSBLabel("Producer Name:", name)));
        
        buf.append(renderSBText(renderSBLabel("SSN/Tax ID: ", userId)));

		if (npn != null && npn.equalsIgnoreCase("0")) {
			npn = "";
			buf.append(renderSBText(renderSBLabel("NPN:", npn)));
		} else if (npn != null && !npn.trim().equals(""))
			buf.append(renderSBText(renderSBLabel("NPN:", npn)));

		if (id != null && !id.trim().equals(""))
			buf.append(renderSBText(renderSBLabel("Producer ID: ", id)));
 		
        buf.append("    </tr>\n");
        buf.append("    </table>\n");
        buf.append("  </td>\n");
        buf.append("  </tr>\n");

        buf.append("</table>");
        buf.append("</td>");
        buf.append("</tr>");
		
        return buf.toString();
    }	
	
	public SummaryBarViewHelper buildSummaryBar(PPlusPortalUserContext userContext) {
        SummaryBarViewHelper summaryBar = new SummaryBarViewHelper();
        summaryBar.setCompanyCode(DAOUtils.safeString(userContext.getCompanyCode()).trim());
        summaryBar.setUserId(DAOUtils.safeString(userContext.getTaxId()));
        if (userContext.getProducerListAgtList() != null) {
        	 summaryBar.setNationalProdNo(userContext.getProducerListAgtList().getAgentNPN());
             summaryBar.setProducerName(userContext.getProducerListAgtList().getAgentName());
             summaryBar.setProducerID(DAOUtils.safeString(userContext.getProducerListAgtList().getAgentId()).trim());
        }
        return summaryBar;
	}	
}
