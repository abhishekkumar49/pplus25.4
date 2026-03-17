package com.csc.fsg.life.tools.pplusgen.gen;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.apache.velocity.app.VelocityEngine;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

import com.csc.fsg.life.tools.xgen2.common.TargetExistsException;
import com.csc.fsg.life.tools.xgen2.common.TemplateEditor;
import com.csc.fsg.life.tools.xgen2.gen.AbstractCodeGenerator;
import com.csc.fsg.life.tools.xgen2.model.AbstractCodeSpec;
import com.csc.fsg.life.tools.xgen2.model.AbstractGroupSpec;
import com.csc.fsg.life.tools.xgen2.model.ButtonFieldSpec;
import com.csc.fsg.life.tools.xgen2.model.CheckboxFieldSpec;
import com.csc.fsg.life.tools.xgen2.model.ComponentGroupSpec;
import com.csc.fsg.life.tools.xgen2.model.DateFieldSpec;
import com.csc.fsg.life.tools.xgen2.model.DropdownFieldSpec;
import com.csc.fsg.life.tools.xgen2.model.FieldSpec;
import com.csc.fsg.life.tools.xgen2.model.FileUploadFieldSpec;
import com.csc.fsg.life.tools.xgen2.model.GroupSpec;
import com.csc.fsg.life.tools.xgen2.model.LayoutFieldSpec;
import com.csc.fsg.life.tools.xgen2.model.NavigationItemSpec;
import com.csc.fsg.life.tools.xgen2.model.PageSpec;
import com.csc.fsg.life.tools.xgen2.model.PresentationGroupSpec;
import com.csc.fsg.life.tools.xgen2.model.RadioButtonGroupFieldSpec;
import com.csc.fsg.life.tools.xgen2.model.TextFieldSpec;
import com.csc.fsg.life.tools.xgen2.model.UseCaseSpec;
import com.csc.fsg.life.tools.xgen2.parser.ParseException;

/* Modifications: ENH1220P */

public class PageFieldButtonInformationGenerator 
	extends AbstractCodeGenerator
{
    private Map<String, NavigationItemSpec> maskPageMap = null;
    
    public PageFieldButtonInformationGenerator(VelocityEngine velocityEngine)
    {
        super(velocityEngine);
    }

    /**
     * Generate AVM page and field details for this spec.
     */
    @Override
	public void generate(UseCaseSpec spec, AbstractCodeGenerator shell) 
		throws Exception 
	{
        // Build Maps
        buildPageMap();

        // title of first page will be used as the label
        // if there is no page title then usecase name will be used as label
        List<PageSpec> pages = spec.getPresentationSpec().getPages();
        
        String id = spec.getId();
        String beanId = id;
        String pageId = id + "_ID";
        String pageDescription = spec.getDescription();
        if (pageDescription == null
         || pageDescription.trim().length() == 0)
            pageDescription = spec.getName();

        NavigationItemSpec navigationItemSpec = new NavigationItemSpec();
        navigationItemSpec.setNavigationBeanId(beanId);
        navigationItemSpec.setNavigationId(pageId);
        navigationItemSpec.setNavigationLabel(pageDescription);
        navigationItemSpec.setProductCode(spec.getProductCode());

        //build functional identifiers to support conversion of authorization spreadsheets
        boolean nodeExists = false;
        String functionalIdentifier = "";
        if (spec.getFunctionalArea() != null
         && spec.getFunctionalArea().trim().length() > 0) {
        	functionalIdentifier = spec.getFunctionalArea().trim();
        	nodeExists = true;
        }
        
        if (spec.getBusinessFunction() != null
         && spec.getBusinessFunction().trim().length() > 0) {
        	if (nodeExists)
           		functionalIdentifier = functionalIdentifier + ".";

        	functionalIdentifier = functionalIdentifier
       				             + spec.getBusinessFunction().trim();
           	nodeExists = true;
        }

        if (spec.getBusinessEvent() != null
         && spec.getBusinessEvent().trim().length() > 0) {
        	if (nodeExists)
           		functionalIdentifier = functionalIdentifier + ".";

        	functionalIdentifier = functionalIdentifier
			          			 + spec.getBusinessEvent().trim();
        }
        		
        navigationItemSpec.setFunctionalIdentifier(functionalIdentifier);
        
        navigationItemSpec.setBusinessEventType(spec.getBusinessEventType());
        int bizpecLocation = 0;
        String usecaseFullPathFileName = spec.getUseCaseFileName();
        if (usecaseFullPathFileName.contains("pplus-biz-spec"))
        	bizpecLocation = usecaseFullPathFileName.indexOf("pplus-biz-spec");
        
        navigationItemSpec.setNavigationUrl(spec.getUseCaseFileName().substring(bizpecLocation));
        navigationItemSpec.setEventConditionHandler(getFieldReferences(spec));

        maskPageMap.put(beanId, navigationItemSpec);
    }

	private String getMaskPageFieldInformationFile()
	{
		String outputFileLocation = m_props.getUsiExportFileLocation();
		File dir = new File(outputFileLocation);
		if (!dir.exists())
			dir.mkdirs();

		DateFormat df = new SimpleDateFormat("yyyyMMdd-HHmmss-SSS");
		String timestamp = df.format(new Date());

		String outputFileName = outputFileLocation
							  + File.separator
							  + "PageFieldButtonExtract-"
							  + timestamp +
							  ".xml";
		return outputFileName;
	}

    private void buildPageMap() throws IOException, ParserConfigurationException, SAXException {
        if (maskPageMap != null)
            return;

        // Build map from navigationItems file.
        String maskPageFieldInformationFile = getMaskPageFieldInformationFile();
        System.out.println("file name : " + maskPageFieldInformationFile);
        File f = new File(maskPageFieldInformationFile);

        // if file doesn't exist, then build the map.
        maskPageMap = new TreeMap<String, NavigationItemSpec>();
        if (f.exists()) {
            FileInputStream fis = null;
            try {
                fis = new FileInputStream(f);
                InputSource input = new InputSource(fis);

                DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
                DocumentBuilder docBuilder = dbf.newDocumentBuilder();
                Document document = docBuilder.parse(input);
                buildMap(document);
            } finally {
                if (fis != null)
                    fis.close();
            }
        }
    }

    /**
     * Build a map from the given xml document.
     */
    private void buildMap(Document document) {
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
            String useCaseId = null;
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
                        if (e.getAttribute("name").equals("useCaseId"))
                            useCaseId = e.getAttribute("value");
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
            navigationItemSpec.setUseCaseId(useCaseId);
            navigationItemSpec.setFunctionalIdentifier(functionalIdentifier);
            navigationItemSpec.setBusinessEventType(businessEventType);
            navigationItemSpec.setEventConditionHandler(eventConditionHandler);
            
            if (navigationId != null)
            	maskPageMap.put(beanId, navigationItemSpec);
        }
    }

    /**
     * This saves the map information to the file system. This should be called
     * from the master CodeGenerator.finish()
     */
    public void saveMap() throws IOException, TargetExistsException {
        // Bail if we never built the map info.
        if (maskPageMap == null)
            return;

        String templateName = "PageFieldButtonExtract";

        TemplateEditor template = new TemplateEditor();
        template.setTemplate(getTemplateDir(), templateName);
        template.replace("maskPageInfo", maskPageMap);
        
        String maskPageFieldInformationFile = getMaskPageFieldInformationFile();
        File f = new File(maskPageFieldInformationFile);
        template.save(f, true);
    }
    
    /**
     * Build a String of field label and name value references.
     */
    @SuppressWarnings("unchecked")
	public String getFieldReferences(UseCaseSpec spec)
    {
        StringBuffer fieldInformationReferencesSB = new StringBuffer();
        boolean firstRefAdded = false;

        Iterator<AbstractGroupSpec> groupIter = spec.getDataSpec().getGroups().iterator();
        while (groupIter.hasNext()) {
            AbstractGroupSpec abstractGroupspec = (AbstractGroupSpec) groupIter.next();
            Iterator<LayoutFieldSpec> fieldsItt = null;
            if (abstractGroupspec instanceof GroupSpec)
                fieldsItt = ((GroupSpec)abstractGroupspec).getAllFields().iterator();
            else
                fieldsItt = ((ComponentGroupSpec)abstractGroupspec).getAllFields().iterator();

            // loop through fields to find the fields
            while (fieldsItt.hasNext()) {
            	LayoutFieldSpec field = fieldsItt.next();
                if (field instanceof TextFieldSpec ||
                		field instanceof CheckboxFieldSpec ||
                		field instanceof DateFieldSpec ||
                		field instanceof DropdownFieldSpec||
                		field instanceof FileUploadFieldSpec||
                		field instanceof RadioButtonGroupFieldSpec) {
                	if (firstRefAdded)
                		fieldInformationReferencesSB.append(";;");
                	
                	FieldSpec fieldSpec = (FieldSpec)field;
                	String fieldLabel = fieldSpec.getLabel().replaceAll("&", "&amp;");
                	fieldInformationReferencesSB.append("F~~" + fieldLabel + "~~" 
        					                          		  + fieldSpec.getName() + "~~"  
        					                          		  + fieldSpec.getDataType() + "~~"  
        					                          		  + fieldSpec.getControlType() + "~~" 
        					                          		  + fieldSpec.getBOFieldName() + "~~" 
        					                          		  + fieldSpec.getPicSize() + "~~" 
        					                          		  + fieldSpec.getFunctionalArea().trim() + "."
        					                          		  + fieldSpec.getBusinessFunction().trim() + "."
        					                          		  + fieldSpec.getBusinessEvent().trim());
                	firstRefAdded = true;
                }
            }
        }

        List<PageSpec> pages = spec.getPresentationSpec().getPages();
        Iterator<PageSpec> pagesItt = pages.iterator();
        while (pagesItt.hasNext()) {
            PageSpec pageSpec = pagesItt.next();
            Iterator<PresentationGroupSpec> presentationGroupIter = pageSpec.getAllPgroups().iterator();
            try {
            	while (presentationGroupIter.hasNext()) {
                   	PresentationGroupSpec presGroupSpec = presentationGroupIter.next();
                   	Iterator<AbstractCodeSpec> presGroupFieldIter = presGroupSpec.getAllFieldsInLayoutOrder().iterator();
                   	while (presGroupFieldIter.hasNext()) {
                   		AbstractCodeSpec abstractCodeSpec = presGroupFieldIter.next();
                   	    if (abstractCodeSpec instanceof ButtonFieldSpec) {
                   	    	if (firstRefAdded)
                   	    		fieldInformationReferencesSB.append(";;");

                   	    	ButtonFieldSpec buttonFieldSpec = (ButtonFieldSpec)abstractCodeSpec;
                        	fieldInformationReferencesSB.append("B~~" + buttonFieldSpec.getLabel() + "~~" 
            												          + buttonFieldSpec.getName() + "~~" 
            	        					                          + buttonFieldSpec.getFunctionalArea().trim() + "."
            	        					                          + buttonFieldSpec.getBusinessFunction().trim() + "."
            	        					                          + buttonFieldSpec.getBusinessEvent().trim() + "~~" 
            	      					                          	  + buttonFieldSpec.getBusinessEventType());
                   	    	firstRefAdded = true;
                   	    }
                   	}
            	}
            } 
        	catch(ParseException e) {
        		e.printStackTrace();
        	}
        }
        
        return fieldInformationReferencesSB.toString();
    }
}
