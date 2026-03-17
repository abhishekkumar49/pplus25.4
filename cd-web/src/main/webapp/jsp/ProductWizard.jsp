<%@ page language="java" session="true" errorPage="error.jsp" buffer="16kb"%>
<%@ page import="com.csc.fsg.life.pw.common.*"%>
<%@ page import="com.csc.fsg.life.pw.web.config.*"%>

<%-- Modifications: ENH1220P --%>

<%@ include file="loginTest.jsp"%>

<%
	User user = (User) session.getAttribute("pwUser");
	String system = user.getProductSelected();
	ProductObject productObj = ProductManager.getInstance().getProduct(system);
%>

<HTML>
<HEAD>
<TITLE><%=productObj.getName()%></TITLE>
<script src="pwjsp.js"></SCRIPT>
<script src="deployJava.js"></script>
</HEAD>

<BODY STYLE="margin: 0px 0px 0px 0px">

	<script>
	
		 var attributes = 
		{ 
			name:'wizard',
			codebase:'.',
			code:'com.csc.fsg.life.pw.client.ProductWizardApplet',
			archive: 'cd-client.jar,cd-common.jar,common-security.jar,life-common.jar,looks.jar,forms.jar,commons-logging.jar,jcalendar.jar',
			width:'100%',
			height:'100%'
		}

		var parameters = 
		{
			 user: '<%=user.getUserId()%>',
			 contextpath: '<%=request.getContextPath()%>',
			 colorTheme: '<%=productObj.getColorTheme()%>',
			 system: '<%=user.getProductSelected()%>',
			 productName: '<%=productObj.getName()%>',
			 productVersion: '<%=productObj.getVersion()%>',
			 buildIdentifier: '<%=ProductWizardVersion.getBuildIdentifier()%>',
			 v1mode: <%=productObj.getInstallBean().isV1mode()%>,
			 draggable: true

		}

		var version = '1.8.0'

		deployJava.runApplet(attributes, parameters, version); 
			
		//deployJava.createWebStartLaunchButton("app/launch.jnlp", "1.6.0");

	 </script>

</BODY>
</HTML>
