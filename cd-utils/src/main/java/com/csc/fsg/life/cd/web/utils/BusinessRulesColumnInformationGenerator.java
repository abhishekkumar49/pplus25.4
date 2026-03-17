package com.csc.fsg.life.cd.web.utils;

import java.io.FileWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pw.common.util.Utils;

/* Modifications: T0157 */

public class BusinessRulesColumnInformationGenerator 
{
	public static void main(String[] args) 
	{
		try {
			Connection conn = null;
			Statement stmt = null;
			ResultSet rs = null;

			String dbDriver = RowDescUtils.DN_DRIVER;
			String dbURL = RowDescUtils.DN_DBURL;
			String userName = RowDescUtils.DN_USER;
			String password = RowDescUtils.DN_PASSWORD;
			String schema = RowDescUtils.DN_SCHEMA;
			String mf_environment = RowDescUtils.BR_SCHEMA;
			String system = "PPLUS";

			ArrayList<String> tablesList = RowDescUtils.getTableList();

			try {
				Class.forName(dbDriver);
				conn = DriverManager.getConnection(dbURL, userName, password);
				stmt = conn.createStatement();

				String environment = mf_environment;

				// CHECK IF THE ENVIRONMENT EXISTS ..ELSE TAKE BASE AS ENVIRONMENT
				rs = stmt.executeQuery("SELECT ENVIRONMENT FROM " + schema
						+ ".DATANAME WHERE SYSTEM = '" + system
						+ "' AND ENVIRONMENT = '" + environment
						+ "' fetch first row only");
				
				if (!rs.next())
					environment = "BASE";
				
				Utils.closeResultSet(rs);

				StringBuffer query = new StringBuffer("SELECT * FROM " + schema
						+ ".DATANAME WHERE SYSTEM = '" + system
						+ "' AND ENVIRONMENT = '" + environment
						+ "' AND STPTABLE IN ( ");

				int size = tablesList.size();

				for (int i = 0; i < size; i++) {
					if (i < (size - 1))
						query.append(" '" + tablesList.get(i) + "',");
					else
						query.append(" '" + tablesList.get(i) + "'");
				}

				query.append(" ) ORDER BY STPTABLE ");

				rs = stmt.executeQuery(query.toString());

				FileWriter fw = new FileWriter("businessRuleColumnInformation.xml",	false);
				String saveTableName = "";
				fw.write("<?xml version=\"1.0\"?>\n");
				fw.write("<!DOCTYPE dataname SYSTEM \"businessRuleColumnInformation.dtd\">\n");
				fw.write("    <!-- Modifications:  -->\n");
				fw.write("\n");
				fw.write("<tableinfo system=\"PPLUS\" environment=\"BASE\">\n");
				fw.write("    <!-- Table specific metadata -->\n");

				while (rs.next()) {
					String tableName = DAOUtils.getString(rs.getString("STPTABLE"));
					String ddlName = DAOUtils.getString(rs.getString("DDLNAME"));
					String pp = DAOUtils.getString(rs.getString("PRODUCT_PREFIX"));
					int attr = rs.getInt("ATTRIBUTE");
					String tableId = DAOUtils.getString(rs.getString("TABLEID"));
					String tabZeroVar = DAOUtils.getString(rs
							.getString("TABLE_ZERO_VARIATION"));
					String brcc = DAOUtils.getString(rs.getString("BRCC_FILTER"));
					int displayOrder = rs.getInt("DISPLAY_ORDER");
					if (!saveTableName.equals(tableName)) {
						if (saveTableName.trim().length() != 0)
							fw.write("    </table>\n");
						fw.write("    <table name=\"");
						fw.write(tableName);
						fw.write("\">\n");
						saveTableName = tableName;
					}

					fw.write("        <column ddlName=\"");
					fw.write(ddlName);
					fw.write("\" productPrefix=\"");
					if (pp.trim().length() == 0)
						fw.write("np");
					else
						fw.write(pp);
					fw.write("\" attribute=\"");
					String attributeString = "";
					if (attr == 0)
						attributeString = "REQUIRED";
					else if (attr == 1)
						attributeString = "READ_ONLY";
					else if (attr == 2)
						attributeString = "HIDDEN";
					else if (attr == 4)
						attributeString = "OPTIONAL";
					fw.write(attributeString);
					fw.write("\" childTableId=\"");
					if (tableId == null)
						fw.write("null");
					else
						fw.write(tableId);
					fw.write("\" childVariation=\"");
					if (tabZeroVar == null)
						fw.write("null");
					else
						fw.write(tabZeroVar);
					fw.write("\" brccFilter=\"");
					if (brcc == null)
						fw.write("null");
					else
						fw.write(brcc);
					fw.write("\" displayOrder=\"");
					fw.write(String.valueOf(displayOrder));
					fw.write("\"/>\n");
				}

				fw.write("    </table>\n");
				fw.write("</tableinfo>");
				fw.close();
				
				System.out.println("\tGenerated: businessRuleColumnInformation.xml");
			} finally {
				Utils.closeResultSet(rs);
				Utils.closeStatement(stmt);
				if (conn != null)
					conn.close();
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
		}
	}
}