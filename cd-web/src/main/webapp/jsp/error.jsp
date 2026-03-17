<%-- Modifications: T0177 --%>
<%@ page language="java" isErrorPage="true" import="java.util.*" %>
<%@ page import="java.io.*" %>
<%@ page import="org.springframework.web.util.*"  %>
<%@ page import="com.csc.fsg.life.pw.web.log.PWServerLogManager" %>
<%@ page import="org.apache.commons.logging.Log" %>

<%!protected void logException(HttpServletRequest req, Throwable t) {
		Log log = PWServerLogManager.getLog("com.csc.fsg");
		StringBuffer sb = new StringBuffer("JSP exception: ");
		sb.append(t.getMessage());
		log.error(sb);
		log.error(getStackTrace(t));
		String name;
		String _values[];
		Enumeration _enum = req.getParameterNames();
		while (_enum.hasMoreElements()) {
			name = HtmlUtils.htmlEscape((String) _enum.nextElement());
			_values = req.getParameterValues(name);
			sb = new StringBuffer("Request parameter: ");
			sb.append(name);
			sb.append(", ");
			sb.append(_values);
			log.error(sb);
		}
	}%>

<%!protected String getStackTrace(Throwable t) {
		String s = null;
		ByteArrayOutputStream bos = new ByteArrayOutputStream(512);
		PrintWriter pw = new PrintWriter(bos);

		try {
			t.printStackTrace(pw);
			pw.flush();
			s = bos.toString();
			pw.close();
			bos.close();
		} catch (IOException e) {
			//ignore
		}
		return s;
	}%>

<HTML>
<HEAD><TITLE>Error Page</TITLE></HEAD>
<BODY>
<H4>Exception Details</H4>
<%="An unexpected error was encountered. Please note date and time and contact your technical support."%>
<HR>
<H4>Stack Trace</H4>
<%= ((exception != null) ? getStackTrace( exception ) : "" ) %>
<% logException( request, exception ); %>
<HR>
</BODY></HTML>
