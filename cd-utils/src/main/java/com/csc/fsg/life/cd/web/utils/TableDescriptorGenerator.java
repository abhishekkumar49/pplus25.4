package com.csc.fsg.life.cd.web.utils;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import com.csc.fsg.life.exceptions.WrapperException;
import com.csc.fsg.life.pw.common.util.Utils;
import com.csc.fsg.life.pw.web.avm.FieldMetaData;

/* Modifications: T0091, T0129, WMA-427, T0136, T0106, T0157 */

public class TableDescriptorGenerator 
{
	private int numberOfColumns;
	private Connection con;
	private DatabaseMetaData dbm;
	private String schemaName;
	private String tableName;
	private ArrayList<String> primaryKeyList;
	private ArrayList<ColumnInfo> columns;
	private HashMap<String, Integer> columnDataTypes = null;
	private BusinessRuleColumnInformationReader brColumnReader = null;

	public TableDescriptorGenerator() 
		throws ClassNotFoundException, SQLException 
	{
		initConnection();
	}

	private void initConnection() 
		throws ClassNotFoundException, SQLException 
	{
		Class.forName(RowDescUtils.BR_DRIVER);
		con = DriverManager.getConnection(RowDescUtils.BR_URL,
										  RowDescUtils.BR_USER, 
										  RowDescUtils.BR_PASSWORD);
		System.out.println("Connection Opened.");
		schemaName = RowDescUtils.BR_SCHEMA.toUpperCase();
		dbm = con.getMetaData();
	}

	public void drive(String tableName) 
		throws Exception 
	{
		init();
		this.tableName = tableName;
		this.loadColumnInfo();
		this.loadPrimaryKeys();
		this.genTableDescp();
		this.genTableRowDescp();
	}

	private void init() 
	{
		numberOfColumns = 0;
		tableName = null;
		if (columns != null)
			columns.clear();
		else
			columns = new ArrayList<ColumnInfo>();
		
		if (primaryKeyList != null)
			primaryKeyList.clear();
		else
			primaryKeyList = new ArrayList<String>();
		
		if (columnDataTypes != null)
			columnDataTypes.clear();
		else
			columnDataTypes = new HashMap<String, Integer>();
	}

	private void loadColumnInfo() 
	{
		ResultSet rs = null;
		try {
			if (schemaName.indexOf(".") != -1)
				schemaName = schemaName.substring(schemaName.indexOf(".") + 1);
			
			rs = dbm.getColumns(null, null, tableName, null);
			while (rs.next()) {
				if ( schemaName.equals(rs.getString(2)) ) {
					ColumnInfo colInfo = getColumnInfo(rs);
					columns.add(colInfo);
				}
			}
			numberOfColumns = columns.size();
		} catch (Exception e) {
			throw WrapperException.wrap(e);
		} finally {
			Utils.closeResultSet(rs);
		}
	}

	private ColumnInfo getColumnInfo(ResultSet rs) 
		throws SQLException 
	{
		ColumnInfo columnInfo = new ColumnInfo();
		columnInfo.setColumnName( rs.getString( 4 ) );
		columnInfo.setDataType( rs.getShort( 5 ) );
		columnInfo.setColumnSize( rs.getInt( 7 ) );
		columnInfo.setDecimalDigits( rs.getShort( 9 ) );

		// MFE always returning DATA_TYPE of 0.  Use TYPE_NAME (= 6).
		String typeName = rs.getString(6).trim();
		columnInfo.setDataType( translateDataTypeName(typeName) );
		// MFE had DATE size of 6?
		if (typeName.equals("DATE"))
			columnInfo.setColumnSize(10);
		
		return columnInfo;
	}

	private void loadPrimaryKeys() 
		throws Exception 
	{
		ResultSet pkeylist = dbm.getPrimaryKeys(null, schemaName, tableName);
		String primaryKey = "";
		if (pkeylist != null) {
			while (pkeylist.next()) {
				primaryKey = pkeylist.getString(4);
				if (primaryKey != null) {
					primaryKeyList.add(primaryKey);
				}
			}
		}
	}

	private void genTableDescp() 
		throws Exception 
	{
		columnDataTypes.clear();
		RowDescWriter descOut = new RowDescWriter(tableName + "Descriptor.java");
		descOut.write("package com.csc.fsg.life.pw.web.io.descriptor."+RowDescUtils.PRODUCT_SYSTEM.toLowerCase()+";\r\n");
		descOut.write("import com.csc.fsg.life.pw.web.io.*;\r\n");
		descOut.write("public class " + tableName + "Descriptor");
		descOut.write("    extends TableDescriptor");
		descOut.write("{");
		String pagingSql = getPagingSql();
		descOut.write("    private static final String pagingSql = \""
					+ pagingSql + "\";\r\n    ");
		descOut.write("    public void initialize()\r\n    {");
		if (tableName.equals("T000X"))
			descOut.write("        setRowClass(PlanRow.class);");
		else
			descOut.write("        setRowClass(" + tableName + "Row.class);");
		
		descOut.write("        setTableName(\"" + tableName + "\");");
		if (tableName.length() < 4)
			throw new Exception("Table DDLName invalid");
		
		descOut.write("        setTableId(\""
					+ tableName.substring(tableName.length() - 4, tableName.length() - 1) + "\");");
		descOut.write("        super.initialize();");
		descOut.write("    }\r\n    ");
		String xCap = null;
		String x = null;
		descOut.write("    public void initializeColumnDescriptors()\r\n    {");
		descOut.write("        super.initializeColumnDescriptors();");
		int _dataType = -1;
		int _columnSize = -1;
		int _decimalDigits = -1;
		String colName = null;
		for (int i = 0; i < numberOfColumns; i++) {
			ColumnInfo colInfo = columns.get(i);
			colName = colInfo.getColumnName();

			x = colName.toLowerCase();
			_dataType = colInfo.getDataType();
			columnDataTypes.put(colName, Integer.valueOf(_dataType));
			_columnSize = colInfo.getColumnSize();
			_decimalDigits = colInfo.getDecimalDigits();
				
			if ((_dataType == -1) 
			 || (_columnSize == -1)
			 || (_decimalDigits == -1))
				System.out.println("TableDescriptor is wrong for " + tableName);
			
			xCap = replaceWithFirstCap(x, true);
			boolean isKeyField = isPrimaryKey(colName.toLowerCase());
			FieldMetaData metaData = brColumnReader.getMetaData(tableName, colName,
					_dataType, _columnSize, _decimalDigits, i, isKeyField);

			descOut.write("        addColumnDescriptor(new ColumnDescriptor(this,"
							+ "\"get" + xCap + "\"," 
							+ "\"set" + xCap + "\","
							+ "\"" + metaData + "\"" + "));");
		}

		descOut.write("    }\r\n    ");
		descOut.write("    public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator)\r\n    {");
		descOut.write("        String pagingWhere = null;");
		descOut.write("        String order = null;");

		descOut.write("        if (isNext) {");
		descOut.write("            if (isSubsetMode)");
		descOut.write("                if (locator)");
		descOut.write("                    pagingWhere = \"" + getPagingWhere(true, true, true) + "\";");
		descOut.write("                else ");
		descOut.write("                    pagingWhere = \"" + getPagingWhere(true, true, false) + "\";");

		descOut.write("            else");
		descOut.write("                if (locator)");
		descOut.write("                    pagingWhere = \"" + getPagingWhere(true, false, true) + "\";");
		descOut.write("                else");
		descOut.write("                    pagingWhere = \"" + getPagingWhere(true, false, false) + "\";");
		descOut.write("            order = \"" + getOrderByClause(true) + "\";");
		descOut.write("        }");
		
		descOut.write("        else {");
		descOut.write("            if (isSubsetMode)");
		descOut.write("                pagingWhere = \"" + getPagingWhere(false, true, false) + "\";");
		descOut.write("            else");
		descOut.write("                pagingWhere = \"" + getPagingWhere(false, false, false) + "\";");
		descOut.write("            order = \"" + getOrderByClause(false) + "\";");
		descOut.write("        }");
		
		descOut.write("        return pagingSql + schemaName + pagingWhere + order;");
		descOut.write("    }\r\n    ");
		
		descOut.write(addPrepareInsertStmt());
		descOut.write(addPrepareUpdateStmt());
		descOut.write(addPrepareDeleteStmt());

		descOut.write("}");
		descOut.closeWriter();
	}

	private String getPagingSql() 
		throws Exception 
	{
		StringBuffer sb = new StringBuffer();
		sb.append("SELECT ");
		for (int i = 0; i < numberOfColumns; i++) {
			ColumnInfo colInfo = columns.get(i);
			sb.append(colInfo.getColumnName());
			if (i != (numberOfColumns - 1))
				sb.append(",");
			
			sb.append(" ");
		}
		sb.append("FROM ");
		return sb.toString();
	}

	private String addPrepareInsertStmt() 
		throws Exception 
	{
		StringBuffer sb = new StringBuffer();
		sb.append("    public String prepareInsertStmt(String schemaName) {\r\n");
		sb.append("        StringBuffer sb = new StringBuffer();\r\n");
		sb.append("        sb.append(\"INSERT INTO \").append(schemaName);\r\n");
		sb.append("        sb.append(\".").append(tableName).append(" ( \");\r\n");
		sb.append("        sb.append(\"");
		for (int i = 0; i < numberOfColumns; i++) {
			ColumnInfo colInfo = columns.get(i);
			sb.append(colInfo.getColumnName());
			if (i != (numberOfColumns - 1))
				sb.append(",");
			
			sb.append(" ");
		}
		sb.append(")\");\r\n        sb.append(\" VALUES (");
		for (int i = 0; i < numberOfColumns; i++) {
			sb.append("?");

			if (i != (numberOfColumns - 1))
				sb.append(",");
			
			sb.append(" ");
		}
		sb.append(")\");\r\n        return sb.toString();\r\n    }\r\n    ");
		return sb.toString();
	}

	private String addPrepareUpdateStmt() 
		throws Exception 
	{
		StringBuffer sb = new StringBuffer();
		sb.append("    public String prepareUpdateStmt(String schemaName)\r\n    {\r\n");
		sb.append("        StringBuffer sb = new StringBuffer();\r\n");
		sb.append("        sb.append(\"UPDATE \").append(schemaName);\r\n");
		sb.append("        sb.append(\".").append(tableName).append(" \");\r\n");
		sb.append("        sb.append(\" SET ");

		for (int i = 0; i < numberOfColumns; i++) {
			ColumnInfo colInfo = columns.get(i);
			sb.append(colInfo.getColumnName());
			if (i != (numberOfColumns - 1))
				sb.append(" = ?, ");
			else
				sb.append(" = ?");
		}
		
		sb.append("\");\r\n        sb.append(\" WHERE ");
		StringBuffer whereClause = new StringBuffer();
		for (int i = 0; i < numberOfColumns; i++) {
			ColumnInfo colInfo = columns.get(i);
			String columnName = colInfo.getColumnName();
			if (!isPrimaryKey(columnName))
				continue;
			
			if (whereClause.toString().trim().length() > 0)
				whereClause.append(" AND ");

			whereClause.append(columnName + " = ?");
		}

		sb.append(whereClause.toString());
		sb.append("\");\r\n        return sb.toString();\r\n    }\r\n    ");
		return sb.toString();
	}

	private String addPrepareDeleteStmt() 
		throws Exception 
	{
		StringBuffer sb = new StringBuffer();
		sb.append("    public String prepareDeleteStmt(String schemaName)\r\n    {\r\n");
		sb.append("        StringBuffer sb = new StringBuffer();\r\n");
		sb.append("        sb.append(\"DELETE FROM \").append(schemaName);\r\n");
		sb.append("        sb.append(\".").append(tableName).append(" \");\r\n");
		sb.append("        sb.append(\" WHERE ");

		StringBuffer whereClause = new StringBuffer();
		for (int i = 0; i < numberOfColumns; i++) {
			ColumnInfo colInfo = columns.get(i);
			String columnName = colInfo.getColumnName();
			if (!isPrimaryKey(columnName))
				continue;

			if (whereClause.toString().trim().length() > 0)
				whereClause.append(" AND ");

			whereClause.append(columnName + " = ?");
		}

		sb.append(whereClause.toString());
		sb.append("\");\r\n        return sb.toString();\r\n    }");
		return sb.toString();
	}

	private String getPagingWhere(boolean next, 
								  boolean subsetMode,
								  boolean locator) 
	{
		String op = " > ";
		if (!next)
			op = " < ";
		
		boolean hasProductPrefix= false;
		boolean hasTableSubset = false;
		List<String> keys = new ArrayList<String>();
		for (int i = 0; i < columns.size(); i++){
			ColumnInfo colInfo = columns.get(i);
			String columnName = colInfo.getColumnName();
			if (primaryKeyList.contains(columnName))
				keys.add(columnName);
			
			if (columnName.equalsIgnoreCase("TABLE_SUBSET"))
				hasTableSubset = true;
			
			if (columnName.equalsIgnoreCase("PRODUCT_PREFIX"))
				hasProductPrefix = true;
		}
		
		StringBuffer sb = new StringBuffer();
		sb.append(".").append(tableName);
		sb.append(" WHERE (COMPANY_CODE = :company_code)");
		
		keys.remove("COMPANY_CODE");

		if (subsetMode) {
			if (hasProductPrefix) {
				sb.append(" AND (PRODUCT_PREFIX = :product_prefix)");
				keys.remove("PRODUCT_PREFIX");
			}
			
			if (hasTableSubset){ 
				sb.append(" AND (TABLE_SUBSET = :table_subset)");
				keys.remove("TABLE_SUBSET");
			}	
		}
		
		if (keys.size()==0)
			return sb.toString();

		sb.append(" AND (");
		for (int i=0;i<keys.size();i++) {
			sb.append("(");
			for (int j=0;j<=i;j++){
				String keyCol = keys.get(j);
				if (j!=i) {
					sb.append(keyCol+" = "+":"+keyCol.toLowerCase());
					sb.append(" AND " );
				}
				else
					sb.append(keyCol+op+":"+keyCol.toLowerCase() );
			}
			sb.append(")");
			if (i!=(keys.size()-1))
				sb.append(" OR ");
		}
		
		if (locator){
			sb.append(" OR (");
			for (int i=0;i<keys.size();i++) {
				sb.append(keys.get(i)+" = "+":"+keys.get(i).toString().toLowerCase());
				if ( i!=(keys.size()-1))
					sb.append(" AND " );
			}
			sb.append(")");
		}
		sb.append(") ");
		return sb.toString();
	}

	private String getOrderByClause(boolean isAsc) 
		throws Exception 
	{
		StringBuffer sb = new StringBuffer();
		sb.append(" ORDER BY ");

		StringBuffer orderClause = new StringBuffer();
		for (int i = 0; i < numberOfColumns; i++) {
			ColumnInfo colInfo = columns.get(i);
			String columnName = colInfo.getColumnName();
			int dType = colInfo.getDataType();
			if (!isPrimaryKey(columnName))
				continue;

			if (orderClause.toString().trim().length() > 0)
				orderClause.append(", ");

			orderClause.append(columnName);

			if (!isAsc)
				orderClause.append(" DESC");
		}
		sb.append(orderClause);
		return sb.toString();
	}

	private void genTableRowDescp() 
		throws Exception 
	{
		RowDescWriter rowOut = new RowDescWriter(tableName + "Row.java");
		rowOut.write("package com.csc.fsg.life.pw.web.io.descriptor."+RowDescUtils.PRODUCT_SYSTEM.toLowerCase()+";\r\n");
		rowOut.write("import com.csc.fsg.life.pw.web.io.Row;\r\n");
		rowOut.write("public class " + tableName + "Row\r\n    extends Row\r\n{");
		String xCap = null;
		String xNoCap = null;
		String x = null;
		String xDataType = "String";
		for (int i = 0; i < numberOfColumns; i++) {
			ColumnInfo colInfo = columns.get(i);
			x = colInfo.getColumnName().toLowerCase();
			xCap = replaceWithFirstCap(x, true);
			xNoCap = replaceWithFirstCap(x, false);
			rowOut.write("    public " + xDataType + " " + xNoCap + ";");
		}
		
		for (int i = 0; i < numberOfColumns; i++) {
			ColumnInfo colInfo = columns.get(i);
			x = colInfo.getColumnName().toLowerCase();
			xCap = replaceWithFirstCap(x, true);
			xNoCap = replaceWithFirstCap(x, false);
			//Produce Getter
			rowOut.write("    \r\n    public " + xDataType + " get" + xCap  + "() {");
			rowOut.write("        return " + xNoCap + ";\r\n    }");
			//Produce Setter
			rowOut.write("    public void set" + xCap + "(" + xDataType + " new" + xCap + ")\r\n    {");
			rowOut.write("        " + xNoCap + " = new" + xCap + ";\r\n    }");
		}
		
		rowOut.write("}");
		rowOut.closeWriter();
	}

	private String replaceWithFirstCap(String src, boolean firstCap) 
	{
		char in[] = src.toLowerCase().toCharArray();
		int no = 0;
		for (int i = 0; i < in.length; i++) {
			if (i == 0 && firstCap)
				in[i] = Character.toUpperCase(in[i]);
			
			if (in[i] == '_') {
				no++;
				for (int j = i; j < in.length - 1; j++) {
					if (i == j)
						in[j + 1] = Character.toUpperCase(in[j + 1]);
					
					in[j] = in[j + 1];
				}
			}
		}
		
		char fin[] = new char[in.length - no];
		for (int x = 0; x < fin.length; x++) {
			fin[x] = in[x];
		}
		
		return new String(fin);
	}

	private boolean isPrimaryKey(String columnName) 
	{
		boolean res = false;
		for (int i = 0; i < primaryKeyList.size(); i++) {
			if (!columnName.equalsIgnoreCase(primaryKeyList.get(i)))
				continue;
			
			res = true;
			break;
		}
		return res;
	}

	public static void main(String[] args) 
	{
        if (args.length < 1) {
            System.out.println("Usage <xml table column list> (1 Required) ");
            return;
        }

        TableDescriptorGenerator trdg = null;
		try {
			ArrayList<String> tableNames = RowDescUtils.getTableList();
			trdg = new TableDescriptorGenerator();
			trdg.loadTableDefinitionInfo(args[0]);
			for (int i = 0; i < tableNames.size(); i++) {
				long start = System.currentTimeMillis();
				String tableName = tableNames.get(i);
				System.out.println((i + 1)
						+ ". Generating Desc and Row for Table '" + tableName
						+ "'");
				trdg.drive(tableName);
				System.gc();
				System.out.println("    Generated: " + tableName);
				System.out.println("    Time taken: "
								 + ((System.currentTimeMillis() - start) / 1000)
								 + "sec");
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (trdg != null)
				trdg.destroy();
		}
	}

	public void destroy() 
	{
		if (con != null) {
			try {
				con.close();
			} catch (Exception e) {
			}
			System.out.println("Connection Closed.");
		}
	}

	private void loadTableDefinitionInfo(String businessRulesTableColumnFilename) 
		throws Exception 
	{
		brColumnReader = new BusinessRuleColumnInformationReader(businessRulesTableColumnFilename);
		brColumnReader.init();
	}
	
	public short translateDataTypeName(String dataTypeName) 
	{
		if (dataTypeName.equals("CHAR"))
			return java.sql.Types.CHAR;
		if (dataTypeName.equals("VARCHAR"))
			return java.sql.Types.VARCHAR;
		if (dataTypeName.equals("DATE"))
			return java.sql.Types.DATE;
		if (dataTypeName.equals("BIGINT"))
			return java.sql.Types.BIGINT;
		if (dataTypeName.equals("INTEGER"))
			return java.sql.Types.INTEGER;
		if (dataTypeName.equals("SMALLINT"))
			return java.sql.Types.SMALLINT;
		if (dataTypeName.equals("DOUBLE"))
			return java.sql.Types.DOUBLE;
		if (dataTypeName.equals("DECIMAL"))
			return java.sql.Types.DECIMAL;
		
		return java.sql.Types.NULL;
	}
}