package com.csc.fsg.life.webapp.bw.search;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.primefaces.component.tabview.Tab;
import org.primefaces.event.FileUploadEvent;
import org.primefaces.event.TabChangeEvent;
import org.primefaces.model.file.UploadedFile;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.bw.arch.bo.UserAuthRequest;
import com.csc.fsg.life.bw.context.BWUserContext;
import com.csc.fsg.life.bw.export.bo.Export;
import com.csc.fsg.life.bw.export.bo.ExportClasses;
import com.csc.fsg.life.bw.export.bo.ExportEnvironments;
import com.csc.fsg.life.bw.export.bo.ExportItemsClass;
import com.csc.fsg.life.bw.export.bo.ExportRequest;
import com.csc.fsg.life.bw.export.bo.ExportRequestInfo;
import com.csc.fsg.life.bw.export.bo.ExportResponse;
import com.csc.fsg.life.bw.export.bo.ExportResponseResult;
import com.csc.fsg.life.bw.export.bo.FileContent;
import com.csc.fsg.life.bw.export.bo.FileContentExportItemsClass;
import com.csc.fsg.life.bw.export.bo.SourceInfoExportItems;
import com.csc.fsg.life.bw.export.bo.SourceInfoUpdateField;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.security.authorization.permissions.PermissionsList;
import com.csc.fsg.life.security.authorization.resourceidentity.ButtonAclIdentity;
import com.csc.fsg.life.security.authorization.resourceidentity.FieldAclIdentity;
import com.csc.fsg.life.webapp.bw.common.BWBaseBackingBean;
import com.csc.fsg.life.webapp.security.authorization.AuthorizationLevel;
import com.csc.fsg.life.webapp.util.CustomHtmlDataTable;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.LifeInitBean;
import com.csc.fsg.life.webapp.util.SortHelper;

import jakarta.faces.context.FacesContext;
import jakarta.faces.model.SelectItem;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Unmarshaller;

/* Modifications: T0180, ENH1220P, ENH1281, T0234,ENH1346 */

/**
 * Basic backing bean for the ImportExport .
 */
public class ImportExportBackingBean 
    extends BWBaseBackingBean  implements LifeInitBean 
{
    private static final long serialVersionUID = 1L;
    
    /** Use Case ID for the page. */
	public static final String USE_CASE_ID = "ImportExport";

	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY";
	
	private final static String MCT = "$table:cd_tbl_multi_crt";
	private final static String CP = "$pims:cd_compensation_plan";
	private final static String DT = "$doc:cd_doc";
	private static final String RETRIEVE = "retrieve";
	private static final String INITIAL = "initial";
	private static final String IMPORT = "import";
	private static final String EXPORT = "export";
	private static final String FROM_EXPORT = "FROM_EXPORT";
	private static final String TO_EXPORT = "TO_EXPORT";
	private static final String CODE = "code";
	private static final String NAME = "name";
	private static final String IDENTIFIER = "idntfr";
	private static final String LABEL = "label";
	
	private static final String EXPORT_TAB_INDEX = "0";
	private static final String IMPORT_TAB_INDEX = "1";
	
	// Utility to retrieve the index of the selected Accordion Panel Tab.
    protected String selectedPanelIndex = "0";
    
	protected String importToEnvironment;	
	protected String classSelection;
	protected String currentId;
	protected String newId;
	protected String currentName;
	protected String newName;
	protected String newIdMaxSize;
	
	private boolean selectAllDisabled = true;
	private boolean enableUpdateDisabled = true;
	private boolean importDisabled;
	protected boolean selectAll;
	protected boolean enableUpdate;
	
	
	private FacesErrorUtil errorUtil = null;
	private ExportEnvironments[] environmentList;
	private ExportClasses[] classList;
	private ExportRequestInfo exportRequestInfo;
	private FileContent fileContent;
	protected UploadedFile uploadedFile;
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	protected ExportItemsClass[] exportItemsClass ;
	protected FileContentExportItemsClass[] fileContentExportItemsClass;
	

	public ImportExportBackingBean() {
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.bw.search.ImportExport");
	}
	
	/**
	 * Lifecycle method used to initialize any beans prior to page load.
	 * @throws BusinessException If there is an exception during initialization.
	 */
	@Override
	public void init() throws BusinessException	{
		if (isInitialized())
			return;

		super.init();
		submitAuthority = checkAuthority();		
		setInitialized(true);
		initializePageElements();
		importDisabled = true;
		setSelectedPanelIndex(EXPORT_TAB_INDEX);
	}
	
	private void initializePageElements() {
		fetchInitialValues();
		BWUserContext userContext = (BWUserContext) getSessionData().getUserContext();
		if(FacesUtils.getRequestAttribute(TO_EXPORT) != null ? (Boolean) FacesUtils.getRequestAttribute(TO_EXPORT): false) {
			if (userContext.getPlanInfo() != null) {
				setClassSelection(CP);
				setNewIdMaxSize("8");
				setCurrentId(userContext.getPlanInfo().getSourceInfoId());
				setCurrentName(userContext.getPlanInfo().getSourceInfoName());
				populateExportInstanceDataTable(userContext.getPlanInfo()
						.getSourceInfoOid(), userContext.getPlanInfo().getSourceInfoDate());
				userContext.setPlanInfo(null);
			} else if (userContext.getTableData() != null) {
				setClassSelection(MCT);
				setNewIdMaxSize("15");
				setCurrentId(userContext.getTableData().getCode());
				setCurrentName(userContext.getTableData().getLabel());
				populateExportInstanceDataTable(userContext.getTableData()
						.getTableOid(), userContext.getTableData().getEffectiveDate());
				userContext.setTableData(null);
			}
			if (FacesUtils.getSessionAttribute("selectedEnv")!= null) {
				importToEnvironment = (String) FacesUtils.getSessionAttribute("selectedEnv");
				FacesUtils.removeSessionAttribute("selectedEnv");
				fieldChangeInd = true;
			} else 
				importToEnvironment = "sameexprts";
			
		}
		userContext.setMode(BWUserContext.MODE_GENERAL);
	}

	/**
	 * Upload Event triggers on uploading a file by user.
	 * 
	 * @param event
	 */
	public void handleFileUpload(FileUploadEvent event) {
		uploadedFile = event.getFile();
		if (uploadedFile != null)
			convertUploadedFile(uploadedFile.getContent());
	}

	/**
	 * 
	 * 
	 * @exception IOException
	 */
	private void convertUploadedFile(byte[] bs) {
		
		JAXBContext jaxbContext;
		InputStream input  = null;
		try {
			jaxbContext = JAXBContext.newInstance(new Class[] {Export.class, ExportResponse.class, FileContent.class});
			Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();	
			input = new ByteArrayInputStream(bs);
			Export export = (Export) unmarshaller.unmarshal(input);
			fileContent = export.getExportResponse().getFileContent();
			if (fileContent != null && fileContent.getExportedItems() != null) 
				fileContentExportItemsClass = fileContent.getExportedItems();				
			if ( fileContentExportItemsClass == null || fileContent.getIdents() == null) 
				FacesUtils.addErrorMessage(errorUtil.getMessage("invalid_File"));
			else 
				importDisabled = false;
		
		} catch (Exception e) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("import_error"));
			e.printStackTrace();
		} finally {
			try {
				input.close();						
			} catch (IOException e) {
				e.printStackTrace();
			}
		}

	}	
	
	public static Document bytesToXml(byte[] xml) 
            throws SAXException, ParserConfigurationException, IOException {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        return builder.parse(new ByteArrayInputStream(xml));
    }
	
	public void onTabChange(TabChangeEvent event) {
		Tab activeTab = event.getTab();
		if (activeTab != null && activeTab.getTitle().trim().equalsIgnoreCase(EXPORT))
			resetExportPanel();
		else if (activeTab != null && activeTab.getTitle().trim().equalsIgnoreCase(IMPORT))
			resetImportPanel();
	}
	
	/**
	 * Resets the Import tab to its initial state.
	 */
	private void resetImportPanel() {
		uploadedFile = null;
		fileContentExportItemsClass = null;
		fileContentExportItemsClassTableModel = null;
		importDisabled = true;
		enableUpdate=false;
		enableUpdateDisabled=true;
	}
	
	/**
	 * Resets the Export tab to its initial state.
	 */
	private void resetExportPanel() {
		importToEnvironment = "othr";
		classSelection = "";
		currentId = "";
		currentName = "";
		newId = "";
		newName = "";
		exportItemsClass = null;
		exportItemsClassTableModel = null;
		selectAllDisabled = true;
		selectAll = false;
		
	}
	
	/**
	 * resets the New ID
	 */
	public void resetNewId() {
		newId = "";
		if (classSelection != null && classSelection.equals(CP))
			setNewIdMaxSize("8");
		else
			setNewIdMaxSize("15");
	}
	
	/**
	 * Respond to a click on the <em>Import</em> button.
	 * 
	 */
	public void importFile1() {
		try {
				Export request = (Export) getBean(EXPORT);
				UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
				request.setUserAuthRequest(userAuthRequest);
				ExportRequest exportRequest = (ExportRequest) getBean("exportRequest");

				exportRequest.setTransRefGUID("ImportExport");
				exportRequest.setTransType("100");
				exportRequest.setTransSubType(IMPORT);
				ExportRequestInfo exportRequestInfo = (ExportRequestInfo) getBean("exportRequestInfo");				
				exportRequestInfo.setSourceInfoTarget(fileContent.getExportedTarget());
				fileContent.setExportedItems(null);
				exportRequestInfo.setFileContent(fileContent);
				exportRequest.setSourceInfo(exportRequestInfo);
				request.setExportRequest(exportRequest);
				Export response = (Export) getStub().process(request);
				
				if (response.getExportResponse() != null && response.getExportResponse().getResult() != null) {
					
					if (response.getExportResponse().getResult().getError_message() != null) {
						FacesUtils.addErrorMessage(response.getExportResponse().getResult().getError_message());
					} else if (response.getExportResponse().getResult().getStatus().equals("successful"))
						FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
					
					resetImportPanel();
				}
			} catch (Exception e) {
				FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_error"));
				e.printStackTrace();
			} 
		setSelectedPanelIndex(IMPORT_TAB_INDEX); 
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null,	"IMPORTEXPORT");
		FacesContext.getCurrentInstance().renderResponse();
	}
	
	/**
	 * Respond to a click on the <em>Import</em> button.
	 * 
	 */
	public void importFile() {
		try {
			Document requestDoc = bytesToXml(uploadedFile.getContent());	
			//build import request
			Node userAuthRequest = requestDoc.createElement("UserAuthRequest");
			Node userLoginName = requestDoc.createElement("userLoginName");
			userLoginName.setTextContent(((BWUserContext) getUserContext()).getUserId());
			userAuthRequest.appendChild(userLoginName);	
			
			Node sourceInfo = requestDoc.createElement("SourceInfo");
			Node sourceInfoTarget = requestDoc.createElement("sourceInfoTarget");
			sourceInfoTarget.setTextContent(fileContent.getExportedTarget());
			Node fileContentNode = (Node) requestDoc.getElementsByTagName("FileContent").item(0);
			sourceInfo.appendChild(sourceInfoTarget);
			sourceInfo.appendChild(fileContentNode);
			
			requestDoc.getElementsByTagName("transSubType").item(0).setTextContent("import");
			
			Node node = (Node) requestDoc.getElementsByTagName("TXLifeResponse").item(0);
			node.appendChild(sourceInfo);
			requestDoc.getDocumentElement().insertBefore(userAuthRequest, node);
			requestDoc.renameNode(node, "", "TXLifeRequest");	
			
			Document responseDoc =  getStub().process(requestDoc);
			
			JAXBContext	jaxbContext = JAXBContext.newInstance(new Class[] {Export.class, ExportResponse.class, ExportResponseResult.class});
			Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();	
			Export response = (Export) unmarshaller.unmarshal(responseDoc);
			if (response.getExportResponse() != null && response.getExportResponse().getResult() != null) {
				if (response.getExportResponse().getResult().getError_message() != null) {
					FacesUtils.addErrorMessage(response.getExportResponse().getResult().getError_message());
				} else if (response.getExportResponse().getResult().getStatus().equals("successful"))
					FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
					resetImportPanel();
				}
			} catch (Exception e) {
				FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_error"));
				e.printStackTrace();
			} 
		setSelectedPanelIndex(IMPORT_TAB_INDEX); 
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null,	"IMPORTEXPORT");
		FacesContext.getCurrentInstance().renderResponse();
	}
	

	private void populateExportInstanceDataTable(String sourceInfoOid,	String sourceInfoDate) {
		Export request = (Export) getBean(EXPORT);
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);
		ExportRequest exportRequest = (ExportRequest) getBean("exportRequest");
		exportRequest.setTransSubType(RETRIEVE);

		exportRequestInfo = (ExportRequestInfo) getBean("exportRequestInfo");
		exportRequestInfo.setSourceInfoOid(sourceInfoOid);
		if (sourceInfoDate == null)
			sourceInfoDate = DateHelper.toFormattedNumericString(new Date());
		
		exportRequestInfo.setSourceInfoDate(sourceInfoDate);
		exportRequest.setSourceInfo(exportRequestInfo);
		request.setExportRequest(exportRequest);
		try {
			Export response = (Export) getStub().process(request);
			if (response.getExportResponse() != null && response.getExportResponse()
					.get_return() != null && response.getExportResponse().get_return().getExportItems() != null) {
				exportItemsClass = response.getExportResponse().get_return().getExportItems();
				selectAllDisabled = false;
				selectAll = true;
			} else 
				selectAllDisabled = true;
			
		} catch (Exception e) {
				e.printStackTrace();
		} 
	}

	private void fetchInitialValues() {
		Export request = (Export) getBean(EXPORT);
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);
		ExportRequest exportRequest = (ExportRequest) getBean("exportRequest");
		exportRequest.setTransSubType(INITIAL);
		request.setExportRequest(exportRequest);
		try {
			Export response = (Export) getStub().process(request);
			if (response != null && response.getExportResponse() != null && response.getExportResponse().get_return() != null) {
				environmentList = response.getExportResponse().get_return().getEnvironmentList();
				classList = response.getExportResponse().get_return().getClassList();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Search button click event
	 * 
	 */
	public String search() {
		if (classSelection != null && classSelection.equals(CP)) {
			FacesUtils.setRequestAttribute(FROM_EXPORT, true);
			FacesUtils.setSessionAttribute("selectedEnv", importToEnvironment);
			return "HOME";
		} else if (classSelection != null && classSelection.equals(MCT)) {
			FacesUtils.setRequestAttribute(FROM_EXPORT, true);
			FacesUtils.setSessionAttribute("selectedEnv", importToEnvironment);
			return "MULTICRITERIONSEARCH";
		} else
			return null;
	}
	
	/**
	 * Export button click event
	 * 
	 */
	public void export() {
		if (validate())
			try {
				String  export = fetchExportXML();
				if (export != null) {
					String encodingType = "UTF-8";
					/*FacesContext facesContext = FacesContext.getCurrentInstance();
					HttpServletResponse httpResponse = (HttpServletResponse) facesContext.getExternalContext().getResponse();
					OutputStreamWriter writer = new OutputStreamWriter(httpResponse.getOutputStream(), encodingType);
					writer.append(export);
					httpResponse.setContentType("text/xml");
					httpResponse.setHeader("Expires", "0");
					httpResponse.setHeader("Cache-Control",	"must-revalidate, post-check=0, pre-check=0");
					httpResponse.setHeader("Pragma", "public");
					httpResponse.setHeader("Content-disposition", "attachment;filename=export.xml");
					writer.flush();
					httpResponse.getOutputStream().flush();
					writer.close()*/;
					FacesContext facesContext = FacesContext.getCurrentInstance();
					HttpServletResponse response = (HttpServletResponse) facesContext.getExternalContext().getResponse(); 
					response.setContentType("text/xml");
					response.setHeader("Content-Disposition", "attachment;filename=export.xml");
					ServletOutputStream out = response.getOutputStream();
					out.write(export.getBytes());  
					out.flush(); 
					if (facesContext.getMessages().hasNext())
						facesContext.getMessages().remove();
					facesContext.responseComplete();
				}
			} catch (Exception e) {
					e.printStackTrace();
					FacesUtils.addErrorMessage(errorUtil.getMessage("export_error"));
		}
	}

	/**
	 * 
	 * @return
	 * @throws Exception
	 */
	private String fetchExportXML() throws Exception {

			Export request = (Export) getBean(EXPORT);
			UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
			request.setUserAuthRequest(userAuthRequest);
			ExportRequest exportRequest = (ExportRequest) getBean("exportRequest");
			exportRequest.setTransSubType(EXPORT);
			populateExportRequest();
			exportRequest.setSourceInfo(exportRequestInfo);
			request.setExportRequest(exportRequest);
			Document doc = (Document) getStub().marshalAndProcess(request);
			if (extractErrors(doc)) {				
				return convertDocumentToString(doc);
			} else {
				return null;
			}
	}
	
	private static String convertDocumentToString(Document doc) {   
		TransformerFactory tf = TransformerFactory.newInstance();   
		Transformer transformer; 
		 StringWriter writer = null;
		try {   
         transformer = tf.newTransformer();  
          writer = new StringWriter(); 
         transformer.transform(new DOMSource(doc), new StreamResult(writer)); 
         String output = writer.getBuffer().toString();  
         writer.flush();
         return output;      
         } catch (TransformerException e) {  
        	 e.printStackTrace();    
         } finally {
        	 try {
				writer.close();				
			} catch (IOException e) {
				e.printStackTrace();
			}
         }
		return null;
	}
	
	private void populateExportRequest() {

		// populate included export Instances
		List<SourceInfoExportItems> exportItems = new ArrayList<SourceInfoExportItems>();
		
		int index = 0;
		for (ExportItemsClass item :  exportItemsClass) {
			if (item.isInclude()) {
				SourceInfoExportItems exportItem = (SourceInfoExportItems)getBean("sourceInfoExportItems");
				exportItem.setOid(item.getOid());
				exportItem.setDisplay(item.getDisplay());
				exportItems.add(exportItem);
				index++;
			}
		}
		exportRequestInfo.setSourceInfoTarget(importToEnvironment);
		exportRequestInfo.setSourceInfoExportItems(exportItems.toArray(new SourceInfoExportItems[index]));
		SourceInfoUpdateField[] fields = new SourceInfoUpdateField[]{(SourceInfoUpdateField) getBean("sourceInfoUpdateField"),(SourceInfoUpdateField) getBean("sourceInfoUpdateField")};
		
		if (classSelection.equals(CP)) {
			fields[0].setCode(CODE);
			fields[1].setCode(NAME);
		} else if(classSelection.equals(MCT)) {
			fields[0].setCode(IDENTIFIER);
			fields[1].setCode(LABEL);
		}
		if (importToEnvironment.equals("othr")) {
			fields[0].setValue(currentId.toUpperCase());
			fields[1].setValue(currentName.toUpperCase());
		} else {
			fields[0].setValue(newId.toUpperCase());
			fields[1].setValue(newName.toUpperCase());
		}
		
		exportRequestInfo.setSourceInfoUpdate(fields);
	}

	private boolean extractErrors(Document doc) throws Exception {
		if (doc != null) {
			NodeList nodeList = doc.getElementsByTagName("TXLife").item(0).getFirstChild()
					.getNextSibling().getChildNodes();
			for (int i = 0; i < nodeList.getLength(); i++) {
		        NodeList childList = nodeList.item(i).getChildNodes();
		        for (int j = 0; j < childList.getLength(); j++) {
		            Node childNode = childList.item(j);		            
		            if ("error_message".equals(childNode.getNodeName())) {
		            	FacesUtils.addErrorMessage(childList.item(j).getTextContent().trim());
		            	return false;
		            }
		            
		        }
			}
		}
		return true;
	}

	/**
	 * @return the exportRequestInfo
	 */
	public ExportRequestInfo getExportRequestInfo() {
		return exportRequestInfo;
	}

	/**
	 * @param exportRequestInfo
	 *            the exportRequestInfo to set
	 */
	public void setExportRequestInfo(ExportRequestInfo exportRequestInfo) {
		this.exportRequestInfo = exportRequestInfo;
	}

	private boolean validate() {
		if (importToEnvironment.equals("sameexprts")) {
			if(newId == null || newId.equals("")){
				FacesUtils.addErrorMessage("Please enter the New ID");
				return false;
			}else if(newId.equals(currentId)){
				FacesUtils.addErrorMessage("Provided new table/plan Id already exists");
				return false;
			}
//			if(newName == null || newName.equals("")){
//				FacesUtils.addErrorMessage("Please enter the New Name");
//				return false;
//			}
		}
		
		return true;
	}
	
	/**
	 * @return the selectedPanelIndex
	 */
	public String getSelectedPanelIndex() {
		return selectedPanelIndex;
	}

	/**
	 * @param selectedPanelIndex
	 *            the selectedPanelIndex to set
	 */
	public void setSelectedPanelIndex(String selectedPanelIndex) {
		this.selectedPanelIndex = selectedPanelIndex;
	}

	/**
	 * Returns the list of ExportItemsClass objects. 
	 * @return the list of ExportItemsClass objects. 
	 */
	public ExportItemsClass[] getExportItemsClass()
	{
		return exportItemsClass;
	}

	/**
	 * Returns the list of FileContentExportItemsClass objects. 
	 * @return the list of FileContentExportItemsClass objects. 
	 */
	public FileContentExportItemsClass[] getFileContentExportItemsClass()
	{
		return fileContentExportItemsClass;
	}
	
	/**
	 * Returns the ImportToEnvironment presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ImportToEnvironment presentation only field.
	 * @see #setImportToEnvironment
	 */
	public String getImportToEnvironment()
	{
		return importToEnvironment;
	}
		
	/**
	 * Sets the ImportToEnvironment presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ImportToEnvironment presentation only field.
	 * @see #getImportToEnvironment
	 */
	public void setImportToEnvironment(String value)
	{
		importToEnvironment = value;
	}

	/**
	 * @return the environmentList
	 */
	public ExportEnvironments[] getEnvironmentList() {
		return environmentList;
	}
	
	/**
	 * @param environmentList the environmentList to set
	 */
	public void setEnvironmentList(ExportEnvironments[] environmentList) {
		this.environmentList = environmentList;
	}
	
	/**
	 * @return the classList
	 */
	public ExportClasses[] getClassList() {
		return classList;
	}
	
	/**
	 * @param classList the classList to set
	 */
	public void setClassList(ExportClasses[] classList) {
		this.classList = classList;
	}
	
	/**
	 * @return the selectAllDisabled
	 */
	public boolean isSelectAllDisabled() {
		return selectAllDisabled;
	}
	
	/**
	 * @param selectAllDisabled the selectAllDisabled to set
	 */
	public void setSelectAllDisabled(boolean selectAllDisabled) {
		this.selectAllDisabled = selectAllDisabled;
	}
	
	/**
	 * @return the fileContent
	 */
	public FileContent getFileContent() {
		return fileContent;
	}
	
	/**
	 * @param fileContent the fileContent to set
	 */
	public void setFileContent(FileContent fileContent) {
		this.fileContent = fileContent;
	}
	
	/**
	 * @return the importDisabled
	 */
	public boolean isImportDisabled() {
		return importDisabled;
	}
	
	/**
	 * @param importDisabled the importDisabled to set
	 */
	public void setImportDisabled(boolean importDisabled) {
		this.importDisabled = importDisabled;
	}
	
	/**
	 * Returns the ClassSelection presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ClassSelection presentation only field.
	 * @see #setClassSelection
	 */
	public String getClassSelection()
	{
		return classSelection;
	}
		
	/**
	 * Sets the ClassSelection presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ClassSelection presentation only field.
	 * @see #getClassSelection
	 */
	public void setClassSelection(String value)
	{
		classSelection = value;
	}

	/**
	 * Returns the CurrentId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CurrentId presentation only field.
	 * @see #setCurrentId
	 */
	public String getCurrentId()
	{
		return currentId;
	}
		
	/**
	 * Sets the CurrentId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CurrentId presentation only field.
	 * @see #getCurrentId
	 */
	public void setCurrentId(String value)
	{
		currentId = value;
	}

	/**
	 * Returns the NewId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NewId presentation only field.
	 * @see #setNewId
	 */
	public String getNewId()
	{
		return newId;
	}
		
	/**
	 * Sets the NewId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NewId presentation only field.
	 * @see #getNewId
	 */
	public void setNewId(String value)
	{
		newId = value;
	}

	/**
	 * Returns the CurrentName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CurrentName presentation only field.
	 * @see #setCurrentName
	 */
	public String getCurrentName()
	{
		return currentName;
	}
		
	/**
	 * Sets the CurrentName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CurrentName presentation only field.
	 * @see #getCurrentName
	 */
	public void setCurrentName(String value)
	{
		currentName = value;
	}

	/**
	 * Returns the NewName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NewName presentation only field.
	 * @see #setNewName
	 */
	public String getNewName()
	{
		return newName;
	}
		
	/**
	 * Sets the NewName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NewName presentation only field.
	 * @see #getNewName
	 */
	public void setNewName(String value)
	{
		newName = value;
	}
	public boolean getEnableUpdate() {
		return enableUpdate;
	}

	public void setEnableUpdate(boolean enableUpdate) {
		this.enableUpdate = enableUpdate;
	}
	/**
	 * Returns the SelectAll presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SelectAll presentation only field.
	 * @see #setSelectAll
	 */
	public boolean getSelectAll()
	{
		return selectAll;
	}
		
	/**
	 * Sets the SelectAll presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SelectAll presentation only field.
	 * @see #getSelectAll
	 */
	public void setSelectAll(boolean value)
	{
		selectAll = value;
	}

	/**
	 * Returns the UploadFile presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the UploadFile presentation only field.
	 * @see #setUploadFile
	 */
	public UploadedFile getUploadedFile()
	{
		return uploadedFile;
	}
		
	/**
	 * Sets the UploadFile presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the UploadFile presentation only field.
	 * @see #getUploadFile
	 */
	public void setUploadedFile(UploadedFile value)
	{
		uploadedFile = value;
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getExportItemsClassColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left");
		
		return buf.toString();
	}

    public int getExportItemsClassDataScrollerPage()
    {
    	return getExportItemsClassTableComponent().getPage();
    }
    
    public void setExportItemsClassDataScrollerPage(int page)
    {
    	getExportItemsClassTableComponent().setPage(page);
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void exportItemsClassDataClearSelectedPage()
    {
    	getExportItemsClassTableComponent().setPage(1);
    }
    
    /**
     *	Set the ExportItemsClassDataScroller to the last page.
     */
    public void setExportItemsClassDataScrollerToLastPage()
    {		
    	getExportItemsClassTableComponent().gotoLastPage();
    }
    
	/**
	 * Sorter for exportItemsClass table.
	 */
	protected SortHelper exportItemsClassSorter = new SortHelper();

    /**
	 * @return the SortHelper object for the ExportItemsClass table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getExportItemsClassSorter()
	{
		return exportItemsClassSorter;
	}
	
   /**
	 * Data model for exportItemsClass table.
	 */
	protected List<ExportItemsClass> exportItemsClassTableModel = null;

    /**
	 * Returns the data model for the exportItemsClass table.
	 * @return the data model for the exportItemsClass table.
	 */
	public List<ExportItemsClass> getExportItemsClassTableModel()
	{	
		if(getExportItemsClass() != null) {
			exportItemsClassTableModel = Arrays.asList(getExportItemsClass());
			exportItemsClassSorter.sort(exportItemsClassTableModel);
		}
		return exportItemsClassTableModel;
	}
	
	/**
	 * Returns the JSF UI component for the ExportItemsClass table.
	 * 
	 * @return the JSF UI component for the ExportItemsClass table.
	 */
	public CustomHtmlDataTable getExportItemsClassTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:ExportItemsClass");
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getFileContentExportItemsClassColumnClasses()
	{
		String buf = "list-column-left";
		return buf;
	}

    public int getFileContentExportItemsClassDataScrollerPage()
    {
    	return getFileContentExportItemsClassTableComponent().getPage();
    }
    
    public void setFileContentExportItemsClassDataScrollerPage(int page)
    {
    	getFileContentExportItemsClassTableComponent().setPage(page);
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void fileContentExportItemsClassDataClearSelectedPage()
    {
    	getFileContentExportItemsClassTableComponent().setPage(1);
    }
    
    /**
     *	Set the FileContentExportItemsClassDataScroller to the last page.
     */
    public void setFileContentExportItemsClassDataScrollerToLastPage()
    {		
    	getFileContentExportItemsClassTableComponent().gotoLastPage();
    }
   	
	/**
	 * Sorter for fileContentExportItemsClass table.
	 */
	protected SortHelper fileContentExportItemsClassSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the FileContentExportItemsClass table.
	 * @return the SortHelper object for the FileContentExportItemsClass table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getFileContentExportItemsClassSorter()
	{
		return fileContentExportItemsClassSorter;
	}
	
   /**
	 * Data model for fileContentExportItemsClass table.
	 */
	protected List<FileContentExportItemsClass> fileContentExportItemsClassTableModel = null;

	/**
	 * Returns the data model for the fileContentExportItemsClass table.
	 * 
	 * @return the data model for the fileContentExportItemsClass table.
	 */
	public List<FileContentExportItemsClass> getFileContentExportItemsClassTableModel() {
		if (fileContentExportItemsClass != null) {
			fileContentExportItemsClassTableModel = Arrays.asList(fileContentExportItemsClass);
			fileContentExportItemsClassSorter.sort(fileContentExportItemsClassTableModel);
		}
		return fileContentExportItemsClassTableModel;
	}
	
	/**
	 * Returns the JSF UI component for the FileContentExportItemsClass table.
	 * 
	 * @return the JSF UI component for the FileContentExportItemsClass table.
	 */
	public CustomHtmlDataTable getFileContentExportItemsClassTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:FileContentExportItemsClass");
	}
	

	/**
	 * Build list of choices for importToEnvironment.
	 * @return the list of choices.
	 */
	public List<SelectItem> getImportToEnvironmentOptions()
	{
		// create list of select items with core and display values
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		// create a JSF select item for each value
		if (environmentList != null)
			for (ExportEnvironments item : environmentList)
				selectItemsList.add(new SelectItem(item.getCode(), item.getDisplay()));
		return selectItemsList;
	}
	

	/**
	 * Build list of choices for classSelection.
	 * @return the list of choices.
	 */
	public List<SelectItem> getClassSelectionOptions() {
		// create list of select items with core and display values
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		// create a JSF select item for each value
		selectItemsList.add(new SelectItem("", ""));
		if (classList != null)
			for (ExportClasses item : classList)
				selectItemsList.add(new SelectItem(item.getCode(), item	.getDisplay()));
		return selectItemsList;
	}

	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the submit button is rendered.
	 * @return true unless the page has been successfully submitted.
	 */
	public boolean isSubmitRendered() {	return !isSuccessful(); }

	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the delete button is rendered.
	 * @return true unless the page has been successfully submitted.
	 */
	public boolean isDeleteRendered() {	return !isSuccessful(); }
	

	/**
	 * Returns Use Case ID used for security for this page.
	 * 
	 * @return Use Case ID used for security for this page.
	 */
	@Override
	public String getUseCaseId()
	{
		return USE_CASE_ID;
	}

	/**
	 * Returns the business event type for this event.
	 * 
	 * @return the business event type for this event.
	 */
	@Override
	public String getBusinessEventType() {
		return BUSINESS_EVENT_TYPE;
	}

	/**
	 * @return the newIdMaxSize
	 */
	public String getNewIdMaxSize() {
		return newIdMaxSize;
	}

	/**
	 * @param newIdMaxSize the newIdMaxSize to set
	 */
	public void setNewIdMaxSize(String newIdMaxSize) {
		this.newIdMaxSize = newIdMaxSize;
	}
	
	/**
	 * Perform security check to see if the field {@code importToEnvironment}
	 * should be disabled/enabled/hidden.
	 */
	public String getImportToEnvironmentAuth()
	{
		FieldAclIdentity fieldAclIdentity = FieldAclIdentity.getInstance(getUserContext(), USE_CASE_ID, "importToEnvironment");
		AuthorizationLevel authorizationLevel = getAuthorizationLevel(fieldAclIdentity, true);
		return authorizationLevel.toString();
	}
	
	/**
	 * Perform security check to see if the field {@code classSelection}
	 * should be disabled/enabled/hidden.
	 */
	public String getClassSelectionAuth()
	{
		FieldAclIdentity fieldAclIdentity = FieldAclIdentity.getInstance(getUserContext(), USE_CASE_ID, "classSelection");
		AuthorizationLevel authorizationLevel = getAuthorizationLevel(fieldAclIdentity, true);
		return authorizationLevel.toString();
	}
	
	/**
	 * Perform security check to see if the field {@code currentId}
	 * should be rendered.
	 */
	public boolean isCurrentIdAllowed()
	{
		FieldAclIdentity fieldInquiryAclIdentity = FieldAclIdentity.getInstance(getUserContext(), USE_CASE_ID, "currentId");
		boolean isAuthorizedToView = performSecurityCheck(fieldInquiryAclIdentity, PermissionsList.READ, true);
		return isAuthorizedToView;
	}
	
	/**
	 * Perform security check to see if the field {@code newId}
	 * should be disabled/enabled/hidden.
	 */
	public String getNewIdAuth()
	{
		FieldAclIdentity fieldAclIdentity = FieldAclIdentity.getInstance(getUserContext(), USE_CASE_ID, "newId");
		AuthorizationLevel authorizationLevel = getAuthorizationLevel(fieldAclIdentity, true);
		return authorizationLevel.toString();
	}
	
	/**
	 * Perform security check to see if the field {@code currentName}
	 * should be rendered.
	 */
	public boolean isCurrentNameAllowed()
	{
		FieldAclIdentity fieldInquiryAclIdentity = FieldAclIdentity.getInstance(getUserContext(), USE_CASE_ID, "currentName");
		boolean isAuthorizedToView = performSecurityCheck(fieldInquiryAclIdentity, PermissionsList.READ, true);
		return isAuthorizedToView;
	}
	
	/**
	 * Perform security check to see if the field {@code newName}
	 * should be disabled/enabled/hidden.
	 */
	public String getNewNameAuth()
	{
		FieldAclIdentity fieldAclIdentity = FieldAclIdentity.getInstance(getUserContext(), USE_CASE_ID, "newName");
		AuthorizationLevel authorizationLevel = getAuthorizationLevel(fieldAclIdentity, true);
		return authorizationLevel.toString();
	}
	
	/**
	 * Perform security check to see if the field {@code selectAll}
	 * should be rendered.
	 */
	public boolean isSelectAllAllowed()
	{
		FieldAclIdentity fieldInquiryAclIdentity = FieldAclIdentity.getInstance(getUserContext(), USE_CASE_ID, "selectAll");
		boolean isAuthorizedToView = performSecurityCheck(fieldInquiryAclIdentity, PermissionsList.READ, true);
		return isAuthorizedToView;
	}
	
	/**
	 * Perform security check to see if the field {@code exportItemsClassInclude}
	 * should be rendered.
	 */
	public boolean isExportItemsClassIncludeAllowed()
	{
		FieldAclIdentity fieldInquiryAclIdentity = FieldAclIdentity.getInstance(getUserContext(), USE_CASE_ID, "exportItemsClassInclude");
		boolean isAuthorizedToView = performSecurityCheck(fieldInquiryAclIdentity, PermissionsList.READ, true);
		return isAuthorizedToView;
	}
	
	/**
	 * Perform security check to see if the field {@code exportItemsClassDisplay}
	 * should be rendered.
	 */
	public boolean isExportItemsClassDisplayAllowed()
	{
		FieldAclIdentity fieldInquiryAclIdentity = FieldAclIdentity.getInstance(getUserContext(), USE_CASE_ID, "exportItemsClassDisplay");
		boolean isAuthorizedToView = performSecurityCheck(fieldInquiryAclIdentity, PermissionsList.READ, true);
		return isAuthorizedToView;
	}
	
	/**
	 * Perform security check to see if the field {@code uploadFile}
	 * should be rendered.
	 */
	public boolean isUploadFileAllowed()
	{
		FieldAclIdentity fieldInquiryAclIdentity = FieldAclIdentity.getInstance(getUserContext(), USE_CASE_ID, "uploadFile");
		boolean isAuthorizedToView = performSecurityCheck(fieldInquiryAclIdentity, PermissionsList.READ, true);
		return isAuthorizedToView;
	}
	
	/**
	 * Perform security check to see if the field {@code fileContentExportItemsClassDisplay}
	 * should be rendered.
	 */
	public boolean isFileContentExportItemsClassDisplayAllowed()
	{
		FieldAclIdentity fieldInquiryAclIdentity = FieldAclIdentity.getInstance(getUserContext(), USE_CASE_ID, "fileContentExportItemsClassDisplay");
		boolean isAuthorizedToView = performSecurityCheck(fieldInquiryAclIdentity, PermissionsList.READ, true);
		return isAuthorizedToView;
	}
	
	public boolean isSearchAllowed() {
		ButtonAclIdentity aclIdentity = ButtonAclIdentity.getInstance(getUserContext(), USE_CASE_ID, "search");
		boolean isAuthorizedToUse = performSecurityCheck(aclIdentity, PermissionsList.GENERAL, true);
		return isAuthorizedToUse;
	}
	
	public boolean isExportBtnAllowed() {
		ButtonAclIdentity aclIdentity = ButtonAclIdentity.getInstance(getUserContext(), USE_CASE_ID, "exportBtn");
		boolean isAuthorizedToUse = performSecurityCheck(aclIdentity, PermissionsList.GENERAL, true);
		return isAuthorizedToUse;
	}
	
	public boolean isImportBtnAllowed() {
		ButtonAclIdentity aclIdentity = ButtonAclIdentity.getInstance(getUserContext(), USE_CASE_ID, "importBtn");
		boolean isAuthorizedToUse = performSecurityCheck(aclIdentity, PermissionsList.GENERAL, true);
		return isAuthorizedToUse;
	}
	/**
	 * Perform security check to see if the field {@code selectAll}
	 * should be rendered.
	 */
	public boolean isEnableUpdateAllowed()
	{
		FieldAclIdentity fieldInquiryAclIdentity = FieldAclIdentity.getInstance(getUserContext(), USE_CASE_ID, "enableUpdate");
		boolean isAuthorizedToView = performSecurityCheck(fieldInquiryAclIdentity, PermissionsList.READ, true);
		return isAuthorizedToView;
	}
	
	public boolean isEnableUpdateDisabled() {
		return enableUpdateDisabled;
	}

	public void setEnableUpdateDisabled(boolean enableUpdateDisabled) {
		this.enableUpdateDisabled = enableUpdateDisabled;
	}
	
}