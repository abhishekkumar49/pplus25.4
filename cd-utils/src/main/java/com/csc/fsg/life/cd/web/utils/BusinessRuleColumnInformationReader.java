package com.csc.fsg.life.cd.web.utils;

import java.io.File;
import java.util.*;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import com.csc.fsg.life.pw.common.rules.SpecialHandling;
import com.csc.fsg.life.pw.web.avm.*;

/* Modifications:  T0157, ENH1053 */

public class BusinessRuleColumnInformationReader 
{
	private HashMap<String, ArrayList<DataNameData>> tableColumnRecords = null;
	private File businessRulesTableColumnFile;
	
	public final static String REQUIRED = "REQUIRED";
	public final static String READ_ONLY = "READ_ONLY";
	public final static String HIDDEN = "HIDDEN";
	public final static String OPTIONAL = "OPTIONAL";

	public BusinessRuleColumnInformationReader(String businessRulesTableColumnFilename) {
		this.businessRulesTableColumnFile = new File(businessRulesTableColumnFilename);
	}

	public void init() 
		throws Exception 
	{
		// parse the business rule table data file
		System.out.println("Loading business rule table data file: " + businessRulesTableColumnFile.getAbsolutePath());
		Document copybookListInfoDoc = getDocument(businessRulesTableColumnFile);
		
		tableColumnRecords = new HashMap<String, ArrayList<DataNameData>>();

		// get all event elements
		NodeList eventList = copybookListInfoDoc.getDocumentElement().getElementsByTagName("table");
		for (int i = 0; i < eventList.getLength(); i++) {
		    Element ele = (Element) eventList.item(i);	    
		    String tableName = ele.getAttribute("name");
			ArrayList<DataNameData> columnInfolist = new ArrayList<DataNameData>();

			// For each column in the table, gather information and parse.
		    NodeList columnList = ele.getElementsByTagName("column");
		    for (int j = 0; j < columnList.getLength(); j++) {
		        Element element = (Element)columnList.item(j);
				String ddlName = element.getAttribute("ddlName");
				String productPrefix = element.getAttribute("productPrefix");
				if (productPrefix.equals("np"))
					productPrefix = "";
				String attributeString = element.getAttribute("attribute");
				Integer attribute = 4;
				if (attributeString.equalsIgnoreCase(REQUIRED))
					attribute = 0;
				else if (attributeString.equalsIgnoreCase(READ_ONLY))
					attribute = 1;
				else if (attributeString.equalsIgnoreCase(HIDDEN))
					attribute = 2;
				String tableId = element.getAttribute("childTableId");
				String tableZeroVariation = element.getAttribute("childVariation");
				String brccFilter = element.getAttribute("brccFilter");
				Integer displayOrder = Integer.valueOf(element.getAttribute("displayOrder"));

				//Build DataNameData
				DataNameData dataName = new DataNameData(tableName, ddlName, productPrefix, 
											displayOrder, null, attribute, tableId, tableZeroVariation,
											brccFilter, null);
				
				columnInfolist.add(dataName);
		    }
		    
		    tableColumnRecords.put(tableName, columnInfolist);
		}
	}

	private ArrayList<DataNameData> getColumnInformationForTable(String tableName) {
		return tableColumnRecords.get(tableName);
	}

	private ArrayList<DataNameData> getColumnInformationForColumn(String columnName,
			ArrayList<DataNameData>columnInformation4Table) 
	{
		ArrayList<DataNameData> list = new ArrayList<DataNameData>();
		for (int n = 0; n < columnInformation4Table.size(); n++) {
			DataNameData ad = columnInformation4Table.get(n);
			if (ad.getDdlName().trim().equals(columnName))
				list.add(ad);
		}
		return list;
	}

	public FieldMetaData getMetaData(String tableName, String colName,
			int dataType, int columnSize, int decimalDigits, int position,
			boolean isKey) 
		throws Exception
	{
		ArrayList<DataNameData> dnRecords4Col = 
			getColumnInformationForColumn(colName,
										  getColumnInformationForTable(tableName));
		
		for (int i=0;i<dnRecords4Col.size();i++) {
		    DataNameData dnd = dnRecords4Col.get(i);
		    dnd.setDataType(SpecialHandling.getInstance().translateDataType(dataType,columnSize,decimalDigits));
		    
		}
		
		FieldMetaData metaData = new FieldMetaData(colName, (position + 1),
				dataType, columnSize, decimalDigits, isKey, dnRecords4Col);
		return metaData;
	}

    public Document getDocument(File file)
    	throws Exception
    {
        // Parse the file.
		DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
		DocumentBuilder parser = dbf.newDocumentBuilder();
		Document doc = parser.parse(file);

        return doc;
    }	
}