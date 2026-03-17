package com.csc.fsg.life.tools.aadaogen.create;

import java.util.*;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;

import com.csc.fsg.life.tools.daogen.create.*;
import com.csc.fsg.life.tools.daogen.exception.*;

public class AADAOGenerator
	extends DAOGenerator
{
    public AADAOGenerator()
		throws SrcGenBaseException 
	{
		super();
		st = new AAStatementText();
	}

	/**
	   Get column data.
	   @param tableName The table the columns exist on,
	   empty string means multiple tables or unknown.
	   @param columnMetaData SQL meta data returned from SQL call.
	   @return List of ColumnHolder objects.
	**/
	protected List<ColumnHolder> getColumnHolders(String tableName, ResultSetMetaData columnMetaData)
		throws SQLException,
			 SrcGenBaseException 
	{
		List<ColumnHolder> cols = super.getColumnHolders(tableName, columnMetaData);
		return cols;
	}
}

