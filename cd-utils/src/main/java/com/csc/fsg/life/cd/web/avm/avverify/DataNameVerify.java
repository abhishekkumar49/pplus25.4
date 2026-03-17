package com.csc.fsg.life.cd.web.avm.avverify;

import java.sql.*;
import java.util.*;

import com.csc.fsg.life.pw.web.utils.RowDescUtils;

/* Modifications: T0129, T0106 */

public class DataNameVerify {
     
	public final String db_schema = "VCSTSTNT";

	public HashMap<String, ArrayList<String>> getBusinessRuleInfo() throws Exception {
		
		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;
		ResultSetMetaData rsmd = null;
		
		HashMap<String, ArrayList<String>> busRuleInfo = new HashMap<String, ArrayList<String>>();

		try 
		{
			Class.forName("mf.jdbc.DFDriver").newInstance();
			conn = DriverManager.getConnection("jdbc:mf://IPADDRESS:PORT@MFEDB?timeout=600000","username", "password");
			
			stmt = conn.createStatement();
			ArrayList<String> tableNames = RowDescUtils.getTableList();
			for (String element : tableNames) {

				rs = stmt.executeQuery("SELECT * FROM "+ db_schema + "." + element.trim()+" FETCH FIRST ROW ONLY ");
				
				rsmd = rs.getMetaData();
				
				int colCount = rsmd.getColumnCount();

				ArrayList<String> colNames = new ArrayList<String>();
				for (int cc = 1; cc <= colCount; cc++)
					colNames.add(rsmd.getColumnName(cc));

				busRuleInfo.put(element.trim(), colNames);
				
				rs.close();
			}
		} catch (Exception e) {
			throw e;
		} finally {
			if (rs!=null)
				rs.close();
			if (stmt!=null)
				stmt.close();
			if (conn!=null)
				conn.close();
		}
		return busRuleInfo;
	}

	public HashMap<String, ArrayList<String>> getDataNameInfo() throws Exception {

		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;

		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
	
		try {

			Class.forName("com.ibm.db2.jcc.DB2Driver").newInstance();
			conn = DriverManager.getConnection("jdbc:db2://IPADDRESS:PORT/CDDB","username", "password");
			
			stmt = conn.createStatement();
		
			rs = stmt.executeQuery("SELECT STPTABLE,DDLNAME FROM APPL.DATANAME WHERE SYSTEM = 'PPLUS' AND ENVIRONMENT = 'BASE' ORDER BY STPTABLE");
			
			ArrayList<String> colList = null;
			String tableName = null;
			String prevTableName = null;

			while (rs.next()) {
				tableName = rs.getString("STPTABLE");
				String columnName = rs.getString("DDLNAME");

				if (prevTableName == null) {
					prevTableName = tableName;
					colList = new ArrayList<String>();
				}

				if (!prevTableName.equals(tableName)) {
					map.put(prevTableName.trim(), colList);
					colList = new ArrayList<String>();
					prevTableName = tableName;
				}
				colList.add(columnName.trim());
			}

			map.put(tableName.trim(), colList);

		} catch (Exception e) {
			throw e;
		} finally {
			if (rs!=null)
				rs.close();
			if (stmt!=null)
				stmt.close();
			if (conn!=null)
				conn.close();
		}
		return map;
	}

	public StringBuffer verifyDataName(HashMap dataName, HashMap tableInfo) {
		Set dataNameSet = dataName.keySet();

		StringBuffer msg = new StringBuffer();

		Set<Map.Entry<String, ArrayList>> entries = tableInfo.entrySet();
		for ( Map.Entry<String, ArrayList> entry : entries ) {
			String tableName = entry.getKey();
			ArrayList colList = entry.getValue();

			if (!dataNameSet.contains(tableName)) {
				msg.append(" Table '" + tableName + "' not found in DATANAME\n");
			} else {
				ArrayList dataNameColList = (ArrayList) dataName.get(tableName);
				for (int i = 0; i < colList.size(); i++) {
					String colName = (String) colList.get(i);
					if (!dataNameColList.contains(colName))
						msg.append("Column '" + colName + "' not found in DATANAME for table  '"+ tableName + "'\n");
				}
			}
		}

		return msg;
	}

	 public static void main(String[] args) {
		 try {
				 DataNameVerify avv = new DataNameVerify();
				 HashMap tablesInfo = avv.getBusinessRuleInfo();
				 HashMap dataNameInfo = avv.getDataNameInfo();
				
				 StringBuffer sb = avv.verifyDataName(dataNameInfo, tablesInfo);
				
				 if (sb.toString().trim().length() == 0)
				 System.out.println("Data Name search is successful");
				 else
				 System.out.println(sb.toString());
		
		 } catch (Exception e) {
			 e.printStackTrace();
		 }
	 }

}
