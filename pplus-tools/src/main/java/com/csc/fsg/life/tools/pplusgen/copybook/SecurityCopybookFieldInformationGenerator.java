package com.csc.fsg.life.tools.pplusgen.copybook;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.StringWriter;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.apache.velocity.Template;
import org.apache.velocity.VelocityContext;
import org.apache.velocity.app.VelocityEngine;
import org.apache.velocity.runtime.RuntimeConstants;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

import com.csc.fsg.life.tools.FieldMetaData;
import com.csc.fsg.life.tools.copybook.CopyBookToObjectTool;
import com.csc.fsg.life.tools.copybook.PropertyLoader;
import com.csc.fsg.life.tools.copybook.model.ClassData;
import com.csc.fsg.life.tools.copybook.model.CopybookFieldGenInfo;
import com.csc.fsg.life.tools.copybook.model.CopybookInfo;
import com.csc.fsg.life.tools.copybook.model.EventInfo;
import com.csc.fsg.life.tools.copybook.model.FieldData;
import com.csc.fsg.life.tools.copybook.model.GlobalFieldGenInfo;
import com.csc.fsg.life.tools.copybook.parser.CopybookInterpreter;
import com.csc.fsg.life.tools.meta.MetaDataParser;
import com.csc.fsg.life.tools.xgen2.model.NavigationItemSpec;

/* Modifications: ENH1220P, WMA-2626 */

public class SecurityCopybookFieldInformationGenerator 
{
    private List<File> copybookListPath = new ArrayList<File>();
    private String metadataFilename;
    private String rootDir;
    
    private VelocityEngine ve;
    
    // project properties
    private String copyObjectMapCodeDirectory;
    private CopyBookToObjectTool copyBookToObjectTool;
    List<File> sourcePathList = new ArrayList<File>();
    private List<EventInfo> eventInfoList = new ArrayList<EventInfo>();
    private Map<String, FieldMetaData> metadataEventInfoMap;
    private HashMap<String, GlobalFieldGenInfo> globalFieldGenInfoMap = new HashMap<String, GlobalFieldGenInfo>();

    private Map<String, NavigationItemSpec> maskCopybookMap = null;

    private ApplicationContext applicationContext = null;
    private String outputFileLocation = null;

    public static void main(String[] args)
            throws Exception
    {
		if (!areArgumentsValid(args))
			return;

        PropertyLoader props = PropertyLoader.getInstance(args[0]);
        String copybookListFilename = args[1];
        String metadataFilename = args[2];
        String rootDir = args[3];
        String outputFileLocation = args[4];
        SecurityCopybookFieldInformationGenerator gen = 
        		new SecurityCopybookFieldInformationGenerator(copybookListFilename,
        												  metadataFilename, 
        												  rootDir,
        												  outputFileLocation);
        try {
        	gen.generate(props);
        } catch(Exception e) {
        	e.printStackTrace();
        	throw e;
        }
    }
    
	protected static boolean areArgumentsValid(String[] args)
	{
		if (args.length < 5) {
			System.out.println("Usage <props-file> <xml copybook list> <xml metadata> <root directory> <output file location> (5 Required) ");
			return false;
		}

		return true;
	}

    public SecurityCopybookFieldInformationGenerator(String copybookListFilenamePath, 
    											 String metadataFilename, 
    											 String rootDir,
    											 String outputFileLocation)
    {
    	String[] pathComponents = copybookListFilenamePath.split(";");
    	for (String pathComponent : pathComponents)
    		this.copybookListPath.add(new File(pathComponent));

        this.metadataFilename = metadataFilename;
        this.rootDir = rootDir;
        this.outputFileLocation = outputFileLocation;
        this.applicationContext = new ClassPathXmlApplicationContext("/com/csc/fsg/life/dataaccess/config/GeneratorContext.xml",
                													 "/com/csc/fsg/life/dataaccess/*config/GeneratorContext.xml");
    }

    public void generate(PropertyLoader props)
            throws Exception
    {
    	init(props);

    	for (File pathComponent : copybookListPath) {
    		if (pathComponent.exists()) {
		        // if the given path is a directory, scan it for copybook list files, otherwise,
		    	// parse the file and generate copy objects
		    	if (pathComponent.isDirectory()) {
		        	System.out.println("No copybook list provided.  Searching in " + pathComponent.getAbsolutePath());
		        	
		        	// look for copybook list files in this directory and any sub-directories
		        	findCopybooklistFiles(pathComponent);
		        } else {
			        handleCopybookList(pathComponent);
		        }
    		}
    	}
    	
    	generateObjects();
    	
    	//write out file
        Template t = ve.getTemplate("/com/csc/fsg/life/tools/copybook/codegen_templates/CopybookFieldExtract.vm");

        VelocityContext context = new VelocityContext();
        context.put("maskCpybkInfo", maskCopybookMap);
       
        // write template as string
        StringWriter maskCopybookFieldData = new StringWriter();
        t.merge(context, maskCopybookFieldData);
        

        // check to see it directory exists
        File dir = new File(outputFileLocation);
        if (!dir.exists())
            dir.mkdirs();

        DateFormat df = new SimpleDateFormat("yyyyMMdd-HHmmss-SSS");
        String timestamp = df.format(new Date());

        String maskCopybookFieldFileName = outputFileLocation + File.separator;
        maskCopybookFieldFileName += "CopybookFieldExtract-" + timestamp + ".xml";

        System.out.println("filename : " + maskCopybookFieldFileName);
        
        FileWriter fileWriter = new FileWriter(maskCopybookFieldFileName);
        fileWriter.write(maskCopybookFieldData.toString());
        fileWriter.flush();
        fileWriter.close();
    }

    /**
     * Initialize the Velocity Engine and the project properties.
     */
	private void init(PropertyLoader props) throws Exception {
		// VelocityTemplate can be a comma separated list of directories so
    	// we need to loop through and prepend the root directory to each
    	String velocityTemplate = props.getProperty("VelocityTemplate");
    	StringBuffer templateDirectories = new StringBuffer();
    	String[] directories = velocityTemplate.split(",");
    	if (directories.length > 0)
    		templateDirectories.append(rootDir + File.separator + directories[0].trim());
    	
    	for (int i = 1; i < directories.length; i++) {
    		templateDirectories.append(", ");
    		templateDirectories.append(rootDir + File.separator + directories[i].trim());
    	}

		ve = new VelocityEngine();
		ve.setProperty(RuntimeConstants.RESOURCE_LOADER, "class");
		ve.setProperty("class.resource.loader.class",
				"org.apache.velocity.runtime.resource.loader.ClasspathResourceLoader");
		ve.setProperty("class.resource.loader.cache", "true");
		ve.init();

        // CopyObjectMap location
        copyObjectMapCodeDirectory = rootDir + File.separator + props.getProperty("CopyObjectMapCodeDirectory");

        // Create instance of copyobjgen class.
        String copybookToObjectToolClass = props.getProperty("CopybookToObjectTool");
        Class<?> copybookToObjectTool = Class.forName(copybookToObjectToolClass);
        copyBookToObjectTool = (CopyBookToObjectTool) copybookToObjectTool.newInstance();
        copyBookToObjectTool.init(applicationContext);

        // Build Event MetaData information
        metadataEventInfoMap = parseMetadataFile(metadataFilename);
	}

	protected Map<String, FieldMetaData> parseMetadataFile(String fileName)
		throws IOException, ParserConfigurationException, SAXException
	{
		return MetaDataParser.parse(fileName);
	}
	
	/**
	 * Scan the given directory and all sub-directories and load any "copybooklist.xml" files.
	 * 
	 * @param dir	Directory to scan for copybook list files
	 */
	private void findCopybooklistFiles(File dir) 
		throws Exception
	{ 
		File[] files = dir.listFiles();
		
		for (int i = 0; i < files.length; i++) {
			File file = files[i];
			
			if (file.isDirectory()) {
				findCopybooklistFiles(file);
			} else {
				String filename = file.getName();
				
				// is this a copybook list file?
				if (filename.startsWith("copybooklist") && filename.endsWith(".xml"))
					handleCopybookList(file);
			}
		}
	}
    
	/**
	 * Parse the given copybook list file and generate all necessary copyobjects
	 * 
	 * @param copybookListFile	File representing the copybook list
	 */
	private void handleCopybookList(File copybookListFile) 
		throws Exception
	{
		// parse the copybooklist file
		System.out.println("Loading copybook list: " + copybookListFile.getAbsolutePath());
		Document copybookListInfoDoc = getDocument(copybookListFile);
		
		// get the global element
		NodeList globalList = copybookListInfoDoc.getDocumentElement().getElementsByTagName("global");
		if (globalList != null && globalList.getLength() > 0) {
		    Element globalElement = (Element)globalList.item(0);
		    NodeList globalFieldGenInfoList = globalElement.getElementsByTagName("field.geninfo");
		    if (globalFieldGenInfoList != null) {
		        Element globalFieldGenInfoElement = (Element)globalFieldGenInfoList.item(0);
		        NodeList globalFieldGenInfos = globalFieldGenInfoElement.getChildNodes();
		        for (int i = 0; i < globalFieldGenInfos.getLength(); i++) {
		            if (globalFieldGenInfos.item(i).getNodeType() != Node.ELEMENT_NODE)
		                continue;
		            
		            Element ele = (Element) globalFieldGenInfos.item(i);
		            String fieldName = ele.getAttribute("name");
		            String justification = ele.getAttribute("justification");
		            String defaultValue = ele.getAttribute("default");
		            GlobalFieldGenInfo globalFieldGenInfo = new GlobalFieldGenInfo();
		            globalFieldGenInfo.setJustification(justification);
		            globalFieldGenInfo.setDefaultValue(defaultValue);
		            globalFieldGenInfoMap.put(fieldName, globalFieldGenInfo);
		        }
		    }
		}
		
		// Get sourcepath elements
		File dir = copybookListFile.getParentFile();
		NodeList sourcepathNodeList = 
		    copybookListInfoDoc.getDocumentElement().getElementsByTagName("dir");
		for(int sourceIdx = 0; sourceIdx < sourcepathNodeList.getLength(); sourceIdx++) {
			Element nextSource = (Element)sourcepathNodeList.item(sourceIdx);
			String path = nextSource.getAttribute("name");
			File pathFile = null;

			// If it is a relative path then it is relative to this copybooklist file
			if (path.startsWith("."))
				pathFile = new File(dir, path);
			else
				pathFile = new File(path);

			// Skip it if it doesn't exist.
			if (!pathFile.exists()) {
				System.out.println("Skipping source path: " + path + " it doesn't exist.");
				continue;
			}

			// Skip it if it isn't a directory
			if (!pathFile.isDirectory()) {
				System.out.println("Skipping source path: " + path + " it isn't a directory");
				continue;
			}

			sourcePathList.add(pathFile);
		}

		// get all event elements
		NodeList eventList = copybookListInfoDoc.getDocumentElement().getElementsByTagName("event");
		for (int i = 0; i < eventList.getLength(); i++) {
		    Element ele = (Element) eventList.item(i);	    
		    String eventName = ele.getAttribute("name");
			String eventInterfaces = ele.getAttribute("interfaces");
			
			// build EventInfo model
		    EventInfo event = new EventInfo();
		    event.setName(eventName);
		    event.setInterfaces(eventInterfaces);

			// For each copybook in the event, gather information and parse copybook.
		    NodeList copybookList = ele.getElementsByTagName("copybook");
		    for (int j = 0; j < copybookList.getLength(); j++) {
		        Element element = (Element) copybookList.item(j);
		        String name = element.getAttribute("name");
				String packageLocation = element.getAttribute("package");
		        if (packageLocation != null && packageLocation.trim().length() == 0)
		            packageLocation = null;
		        
		     // build this event's CopybookInfo model
	        	CopybookInfo copybookInfo = getCopybookInfoInstance();
	        	copybookInfo.setName(name);
	        	copybookInfo.setPkg(packageLocation);
	        	
	        	buildOptionalAttributes(copybookInfo, element);
	        	event.setCopybookInfo(copybookInfo);
	        	
	        	// check for field generation information element (assume only one)
	        	NodeList fieldGenInfoElements = element.getElementsByTagName("field.geninfo");
	        	if (fieldGenInfoElements != null && fieldGenInfoElements.getLength() > 0) {
	        		Element fieldGenInfoElement = (Element) fieldGenInfoElements.item(0);
	        		NodeList fieldGenInfoFields = fieldGenInfoElement.getChildNodes();
	        		for (int k = 0; k < fieldGenInfoFields.getLength(); k++) {
	        			if (fieldGenInfoFields.item(k).getNodeType() == Node.ELEMENT_NODE) {
	        				Element fieldInfo = (Element) fieldGenInfoFields.item(k);
	        				String fullQualName = fieldInfo.getAttribute("fullqualname");
	        				if (fullQualName != null && fullQualName.trim().length() != 0) {
	        					String bypassField = fieldInfo.getAttribute("bypassField");
	        					String generateGroupLevel = fieldInfo.getAttribute("generateGroupLevel");
	        					String genGrpLvlBypassField = fieldInfo.getAttribute("genGrpLvlBypassField");
	        					String externalGroup = fieldInfo.getAttribute("externalGroup");
	        					String interfaces = fieldInfo.getAttribute("interfaces");
	        					String treatAsDate = fieldInfo.getAttribute("treatAsDate");
	        					String treatAsBoolean = fieldInfo.getAttribute("treatAsBoolean");
	        					String treatAsBinary = fieldInfo.getAttribute("treatAsBinary");
								String dateFormat = fieldInfo.getAttribute("dateFormat");
	        					String stringValueOfTrue = fieldInfo.getAttribute("stringValueOfTrue");
	        					String stringValueOfFalse = fieldInfo.getAttribute("stringValueOfFalse");
	        					String flatten = fieldInfo.getAttribute("flatten");
	        					String aliasName = fieldInfo.getAttribute("aliasname").trim();
	        					String redefineCreateTrigger = fieldInfo.getAttribute("redefineCreateTrigger");
	        					
	        					// build FieldGenInfo model
	        					CopybookFieldGenInfo fieldGenInfo = 
	        							new CopybookFieldGenInfo(bypassField,
								                                 generateGroupLevel,
								                                 genGrpLvlBypassField,
								                                 externalGroup,
								                                 interfaces,
								                                 treatAsDate,
								                                 treatAsBoolean,
								                                 treatAsBinary,
									                             dateFormat,
								                                 stringValueOfTrue,
								                                 stringValueOfFalse,
								                                 flatten,
								                                 aliasName,
								                                 redefineCreateTrigger);
	                        
	        					copybookInfo.addFieldGenInfo(fullQualName, fieldGenInfo);
	        				}
	        			}
	        		}
	        	}
		    }
		    eventInfoList.add(event);
		}
	}

	@SuppressWarnings({ "rawtypes", "unchecked" })
	private void generateObjects() 
		throws Exception
	{
		// parse the copybooklist file
		System.out.println("Generating Copy Objects for " + eventInfoList.size() + " events");
		
		// get all event elements
		Map copyObjectMap = new HashMap();
		for (int i = 0; i < eventInfoList.size(); i++) {
			EventInfo eventInfo = eventInfoList.get(i);
		    System.out.println((i + 1) + ". Generating USI Copybook Field for " + eventInfo.getName());
		    
		    // Build the copy book data structures.
		    CopybookInfo copybookInfo = eventInfo.getCopybookInfo();
		    if (copybookInfo != null) {
		    	File copybookFile = CopybookInterpreter.getCopybookFile(sourcePathList, copybookInfo.getName()); 
		    	String copybookName = buildCopybookName(copybookFile);
		    	String packageLocation = copybookInfo.getPkg();
		    	
		    	// parse the copybook and build object map
		    	Map objectMap = copyBookToObjectTool.parseCopybook(copybookFile, 
	        												       copybookName,
	        												       eventInfo.getName(), 
	        												       packageLocation, 
	        												       copybookInfo.getFieldGenInfoMap(), 
	        												       metadataEventInfoMap,
	        												       globalFieldGenInfoMap, 
	        												       sourcePathList);
		        	
		    	// All copybook objects in list.
		    	copyObjectMap.put(copybookName, objectMap);
		    }
		}
		
		maskCopybookMap = new TreeMap<String, NavigationItemSpec>();
        
        // Build map from navigationItems file.
        String maskCopybookFieldInformationFile = copyObjectMapCodeDirectory + File.separator +  "CopybookFieldExtract.xml";
        //System.out.println("file name : " + maskCopybookFieldInformationFile);
        File f = new File(maskCopybookFieldInformationFile);

        if (f.exists()) {
            FileInputStream fis = null;
            try {
                fis = new FileInputStream(f);
                InputSource input = new InputSource(fis);

                DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
                DocumentBuilder docBuilder = dbf.newDocumentBuilder();
                Document document = docBuilder.parse(input);

                NodeList nodes = document.getDocumentElement().getElementsByTagName("bean");
                if (nodes == null)
                    return;
                for (int nodeIdx = 0; nodeIdx < nodes.getLength(); nodeIdx++) {
                    String beanId = null;
                    Node nextNode = nodes.item(nodeIdx);
                    if (nextNode.getNodeType() == Node.ELEMENT_NODE) {
                        Element e = (Element) nextNode;
                        beanId = e.getAttribute("id");
                    }

                    NavigationItemSpec navigationItemSpec = null;
                    NodeList children = nextNode.getChildNodes();

                    String navigationId = null;
                    String navigationLabel = null;
                    String navigationUrl = null;
                    String functionalIdentifier = null;
                    String businessEventType = null;
                    String eventConditionHandler = null;

                    for (int childIdx = 0; childIdx < children.getLength(); childIdx++) {
                        Node nextChildNode = children.item(childIdx);
                        if (nextChildNode.getNodeType() == Node.ELEMENT_NODE) {
                            Element e = (Element) children.item(childIdx);
                            if (e.getAttribute("name") != null
                                    && e.getAttribute("name").trim().length() > 0) {
                                if (e.getAttribute("name").equals("id"))
                                    navigationId = e.getAttribute("value");
                                if (e.getAttribute("name").equals("label"))
                                    navigationLabel = e.getAttribute("value");
                                if (e.getAttribute("name").equals("url"))
                                    navigationUrl = e.getAttribute("value");
                                if (e.getAttribute("name").equals("functionalIdentifier"))
                                    functionalIdentifier = e.getAttribute("value");
                                if (e.getAttribute("name").equals("businessEventType"))
                                    businessEventType = e.getAttribute("value");
                                if (e.getAttribute("name").equals("fieldReferenceHandler"))
                                    eventConditionHandler = e.getAttribute("value");
                            }

                        }
                    }
                    navigationItemSpec = new NavigationItemSpec();
                    navigationItemSpec.setNavigationBeanId(beanId);
                    navigationItemSpec.setNavigationId(navigationId);
                    navigationItemSpec.setNavigationLabel(navigationLabel);
                    navigationItemSpec.setNavigationUrl(navigationUrl);
                    navigationItemSpec.setFunctionalIdentifier(functionalIdentifier);
                    navigationItemSpec.setBusinessEventType(businessEventType);
                    navigationItemSpec.setEventConditionHandler(eventConditionHandler);
                    
                    if (navigationId != null)
                    	maskCopybookMap.put(beanId, navigationItemSpec);
                }
           } finally {
                if (fis != null)
                    fis.close();
            }
        }

	    //copyObjectMap.put(copybookName, objectMap);

        // build a map of the base copy object classes keyed by copybook name
        Iterator baseCopyObjectIter = copyObjectMap.entrySet().iterator();
        while (baseCopyObjectIter.hasNext()) {
        	Map.Entry entry = (Map.Entry)baseCopyObjectIter.next();
            String copybookName = (String)entry.getKey();
            Map<String,ClassData> objectMap = (Map)entry.getValue();
            
            Iterator objectMapItt = objectMap.values().iterator();
            while (objectMapItt.hasNext()) {
                ClassData classData = (ClassData)objectMapItt.next();
                if (classData.getClassType().equals(ClassData.BaseClass)) {
                	String classObjectName = classData.getName();
            	
                	// build list of all fields (including fields in external groups)
                	List<FieldData> allFields = new ArrayList<FieldData>();
                	Iterator<ClassData> allFieldsIter = objectMap.values().iterator();
                	while (allFieldsIter.hasNext()) {
                		ClassData cd = (ClassData) allFieldsIter.next();
                		allFields.addAll(cd.getFields());
                	}
                
                	NavigationItemSpec navigationItemSpec = new NavigationItemSpec();
                	navigationItemSpec.setNavigationBeanId(copybookName);
                	navigationItemSpec.setNavigationLabel(classObjectName);
                	navigationItemSpec.setFunctionalIdentifier(classData.getPkg());
            	
                	navigationItemSpec.setEventConditionHandler(getFieldReferences(allFields));
            	
                	maskCopybookMap.put(copybookName, navigationItemSpec);
                }
            }
        }
        
	}
	
    /**
     * Build a String of field label and name value references.
     */
	public String getFieldReferences(List<FieldData> fieldList)
    {
        StringBuffer fieldInformationReferencesSB = new StringBuffer();
        boolean firstRefAdded = false;

        Iterator<FieldData> fieldIter = fieldList.iterator();
        while (fieldIter.hasNext()) {
        	FieldData field = fieldIter.next();
        	if (field.getIsString()
        	 && field.getFieldLength() > 0) {
        		if (!(field.getName().equalsIgnoreCase("FILLER"))) {
        			if (firstRefAdded)
        				fieldInformationReferencesSB.append(";;");
        			fieldInformationReferencesSB.append(field.getName() + "~~"
                                                      + field.getFullQualName() + "~~"
                                                      + "S" + "~~" 
                                                      + field.getFieldLength() + "~~"
                                                      + buildFieldUsecaseName(field));
        			firstRefAdded = true;
        		}
            }
        }

        return fieldInformationReferencesSB.toString();
    }
    
	private String buildFieldUsecaseName(FieldData field)
	{
		String fieldUsecaseName = field.getName();
		ClassData fieldParentClassData = field.getParentClassData();
		while (fieldParentClassData != null) {
			fieldUsecaseName = fieldParentClassData.getName() 
					         + "."
					         + fieldUsecaseName;
			fieldParentClassData = fieldParentClassData.getParent();
		}
		
		return fieldUsecaseName;
	}
    
	private String buildCopybookName(File copybookFile)
	{
		String copybookName = copybookFile.getName();
		int idx = copybookName.lastIndexOf(".");
		if (idx > 0)
			copybookName = copybookName.substring(0, idx);
		copybookName = copybookName.toUpperCase();
		return copybookName;
	}

    /**
     * Gets the file as an XML Document.
     */
    public Document getDocument(File file)
    	throws Exception
    {
        // Parse the file.
		DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
		DocumentBuilder parser = dbf.newDocumentBuilder();
		Document doc = parser.parse(file);

        return doc;
    }	

	/**
	 * Default implementation, to be overridden with application-specific logic
	 */
	protected CopybookInfo getCopybookInfoInstance()
	{
		return new CopybookInfo();
	}

	/**
	 * Default implementation, to be overridden with application-specific logic
	 */
	protected void buildOptionalAttributes(CopybookInfo copybookInfo,
										   Element element)
	{
	}

	/**
	 * Default implementation, to be overridden with application-specific logic
	 */
	protected String buildDestination(CopybookInfo copybookInfo, String destination)
	{
		return destination;
	}

}
