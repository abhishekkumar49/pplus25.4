package com.csc.fsg.life.pw.web.controller;

import java.io.*;
import java.util.*;

import javax.servlet.*;
import javax.servlet.http.*;

import com.csc.fsg.life.pw.common.util.Utils;
import com.csc.fsg.life.pw.web.utils.*;

/* Modifications: ENH959, T0177 */
// ENH959 - use Utils.getStackTrace
// T0177 - Remove obsolete code

/**
 * @version 1.0
 * @author R.Scranton
 */
public class LogServlet extends HttpServlet {

	ServletConfig servletConfig;

	public void doGet(HttpServletRequest req, HttpServletResponse resp)
			throws ServletException, IOException {
		doPost(req, resp);
	}

	/**
	 * TODO: Move to another servlet
	 */
	protected boolean processCmd(HttpServletRequest req,
			HttpServletResponse resp) throws IOException, ServletException {
		String cmd = req.getParameter("cmd");

		if (cmd == null) {
			return false;
		}

		else if (cmd.equalsIgnoreCase("sql")) {
			sql("/jsp/perf_mon.jsp", req, resp);
			return true;
		}

		else if (cmd.equalsIgnoreCase("conn")) {
			String details = null;
			try{
				details = DBConnMgr.getInstance().getConnDetails().toString();
			}catch (Exception e) {
				details = Utils.getStackTrace(e);
			}
			resp.setContentType("text/html");
			PrintWriter out = resp.getWriter();
			out.println("<html>");
			out.println("<head>");
			out.println("</head>");
			out.println("<body>");
			out.println("<pre>");
			out.println("<h2><C>WMA-Product Wizard-Connections Log</C></h2>");
			out	.println("<h2>" + new Date(System.currentTimeMillis())+ "</h2>");
			out.println(details);
			out.println("</pre>");
			out.println("</body>");
			out.println("</html>");
			return true;
		}else if (cmd.equalsIgnoreCase("clear")) {
			String details = "Cleared the cache";
			try{
				DBConnMgr.getInstance().clearConnMap();
			}catch (Exception e) {
				details = Utils.getStackTrace(e);
			}
			resp.setContentType("text/html");
			PrintWriter out = resp.getWriter();
			out.println("<html>");
			out.println("<head>");
			out.println("</head>");
			out.println("<body>");
			out.println("<pre>");
			out.println("<h2><C>WMA-Product Wizard-Connections Log</C></h2>");
			out	.println("<h2>" + new Date(System.currentTimeMillis())+ "</h2>");
			out.println(details);
			out.println("</pre>");
			out.println("</body>");
			out.println("</html>");
			return true;
		}

		else
			return false;
	}

	public void doPost(HttpServletRequest req, HttpServletResponse resp)
			throws ServletException, IOException {

		boolean reqFound = processCmd(req, resp);

	}

	/**
	 * Redirect or forward to a new page.
	 * 
	 * @param fwd
	 *            Defines the page location and whether to redirect or forward
	 * @see ActionForward
	 */
	protected void sql(String path, HttpServletRequest req,
			HttpServletResponse resp) throws IOException, ServletException {
		String mode = req.getParameter("mode");
		if (mode != null && mode.equals("reset"))
			SqlPWMonitor.inst().reset();
		forward(path, req, resp);
	}

	/**
	 * Redirect or forward to a new page.
	 * 
	 * @param fwd
	 *            Defines the page location and whether to redirect or forward
	 * @see ActionForward
	 */
	protected void forward(String path, HttpServletRequest req,
			HttpServletResponse resp) throws IOException, ServletException {
		if (path != null) {
			RequestDispatcher dispatcher = servletConfig.getServletContext()
					.getRequestDispatcher(path);
			if (dispatcher != null)
				dispatcher.forward(req, resp);
		}
	}

	/**
	 * Called by container during servlet initialization.
	 */
	public void init(ServletConfig config) throws ServletException {
		//super(config);
		servletConfig = config;
	}
}

