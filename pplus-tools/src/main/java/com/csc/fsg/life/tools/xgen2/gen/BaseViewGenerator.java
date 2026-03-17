package com.csc.fsg.life.tools.xgen2.gen;

import java.beans.Introspector;
import java.io.File;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.Vector;

import org.apache.velocity.app.VelocityEngine;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.common.util.TagHelper;
import com.csc.fsg.life.tools.xgen2.common.GenException;
import com.csc.fsg.life.tools.xgen2.common.TemplateEditor;
import com.csc.fsg.life.tools.xgen2.model.AbstractCodeSpec;
import com.csc.fsg.life.tools.xgen2.model.AbstractConditionSpec;
import com.csc.fsg.life.tools.xgen2.model.AbstractGroupSpec;
import com.csc.fsg.life.tools.xgen2.model.BlankFieldSpec;
import com.csc.fsg.life.tools.xgen2.model.BookmarkFieldSpec;
import com.csc.fsg.life.tools.xgen2.model.ButtonFieldSpec;
import com.csc.fsg.life.tools.xgen2.model.CheckboxFieldSpec;
import com.csc.fsg.life.tools.xgen2.model.ComponentGroupSpec;
import com.csc.fsg.life.tools.xgen2.model.CurrencyFieldSpec;
import com.csc.fsg.life.tools.xgen2.model.CustomConditionSpec;
import com.csc.fsg.life.tools.xgen2.model.DateFieldSpec;
import com.csc.fsg.life.tools.xgen2.model.DropdownFieldSpec;
import com.csc.fsg.life.tools.xgen2.model.FieldSpec;
import com.csc.fsg.life.tools.xgen2.model.FileUploadFieldSpec;
import com.csc.fsg.life.tools.xgen2.model.GraphicImageFieldSpec;
import com.csc.fsg.life.tools.xgen2.model.GroupSpec;
import com.csc.fsg.life.tools.xgen2.model.HelpBoxFieldSpec;
import com.csc.fsg.life.tools.xgen2.model.HyperlinkFieldSpec;
import com.csc.fsg.life.tools.xgen2.model.InhibitConfirmSpec;
import com.csc.fsg.life.tools.xgen2.model.LabelFieldSpec;
import com.csc.fsg.life.tools.xgen2.model.LayoutFieldSpec;
import com.csc.fsg.life.tools.xgen2.model.MenuItemSpec;
import com.csc.fsg.life.tools.xgen2.model.PageSpec;
import com.csc.fsg.life.tools.xgen2.model.PercentAmountFieldSpec;
import com.csc.fsg.life.tools.xgen2.model.PercentFieldSpec;
import com.csc.fsg.life.tools.xgen2.model.PresentationGroupSpec;
import com.csc.fsg.life.tools.xgen2.model.RadioButtonGroupFieldSpec;
import com.csc.fsg.life.tools.xgen2.model.SplitButtonSpec;
import com.csc.fsg.life.tools.xgen2.model.TableGroupSpec;
import com.csc.fsg.life.tools.xgen2.model.TextAreaFieldSpec;
import com.csc.fsg.life.tools.xgen2.model.TextFieldSpec;
import com.csc.fsg.life.tools.xgen2.model.UnitFieldSpec;
import com.csc.fsg.life.tools.xgen2.model.UseCaseSpec;
import com.csc.fsg.life.tools.xgen2.model.ZipcodeFieldSpec;
import com.csc.fsg.life.tools.xgen2.parser.ParseException;

/* Modifications: ENH907, WMA-844, T0180, T0179, ENH1220P,PPLUSDEV-18713,ENH1395 */

/**
 * Base class for any generators responsible for generating the view.
 */
public abstract class BaseViewGenerator 
	extends AbstractCodeGenerator
{
    public BaseViewGenerator(VelocityEngine velocityEngine)
    {
        super(velocityEngine);
    }

//    private static Set<String> generatedFunctions = new HashSet<>();
    
    public abstract String getTemplatePrefix();
    
    protected abstract String getFileExtension();
    
    protected abstract boolean mergePages();
    
    @Override
    public void generate(UseCaseSpec useCaseSpec, AbstractCodeGenerator genShell)
    throws GenException
{

    	this.useCaseSpec = useCaseSpec;

    	String targetPage = null;
    	try {
    		// Iterate over all fields of usecase
    		Vector<FieldSpec> fields = useCaseSpec.getAllFields();
    		Iterator<FieldSpec> fieldsIter = fields.iterator();
    		while (fieldsIter.hasNext()) {
    			FieldSpec fieldSpec = fieldsIter.next();
    			int dataType = fieldSpec.getDataType();
    			if(dataType == FieldSpec.DATATYPE_PERCENT_AMOUNT){
    				PercentAmountFieldSpec pAFieldSpec = (PercentAmountFieldSpec)fieldSpec;
    				FieldSpec controller = pAFieldSpec.getController();
    				Iterator<FieldSpec> temp = fields.iterator();
    				while(temp.hasNext()){
    					FieldSpec field = temp.next();
    					if(field.equals(controller)){
    						RadioButtonGroupFieldSpec radioField = (RadioButtonGroupFieldSpec)field;
    						radioField.setPercentCurrencyController(true);
    						break;
    					}
    				}
    			}
    		}
    		// Iterate over each page generating each one.
    		List<PageSpec> pages = useCaseSpec.getPresentationSpec().getPages();
    		if (mergePages())
    			generatePages(useCaseSpec, genShell, pages);
    		else {
    			Iterator<PageSpec> pagesItt = pages.iterator();
    			while (pagesItt.hasNext()) {
    				PageSpec pageSpec = pagesItt.next();
    				// generate a view
    				generatePage(useCaseSpec, genShell, pageSpec);
    			}
    		}
    	} catch (Exception e) {
    		reportGenFailure(targetPage, e);
    		throw new GenException(e);
    	}
	}

    /**
     * Given a list of pages, merge all of the pages into a single html file.
     * This is used by the xgen server to give a preview of multi page events.
     */
    protected void generatePages(UseCaseSpec useCaseSpec, AbstractCodeGenerator genShell, List<PageSpec> pages)
        throws Exception
    {
        genShell.bumpNumGenerateRequests();
        
        // get template
        String templateName = getTemplatePrefix();
        
		TemplateEditor template = new TemplateEditor();
		template.setTemplate(getTemplateDir(), templateName);

        // replace template tags
        template.replace("eventName", useCaseSpec.getName());
        
        template.replace("useCase", useCaseSpec);
        template.replace("pages", pages);
        template.replace("customCondFieldList", getCustomConditionFieldList());
        template.replace("abstractCondFieldList", 
						 useCaseSpec.getPresentationSpec().getAllFieldsWithClientCondtiions());
        template.replace("generator", this);
        template.replace("package", useCaseSpec.getPtPackage());

        // save the generated code to the file system
        String target = useCaseSpec.getId() + getFileExtension();
        
        m_props.getGenOutput().addToResults(target, target, template.getTemplate());
        
        genShell.bumpNumGenerated();
    }

    /**
     * Returns the code required to render a CurrencyFieldSpec.
     */
    public String renderPage(PageSpec pageSpec)
    {
        // get template
        try {
            String templateName = getTemplatePrefix() + "Page";
			TemplateEditor template = new TemplateEditor();
			template.setTemplate(getTemplateDir(), templateName);
			
            template.replace("eventName", useCaseSpec.getName());
            template.replace("pageTitle", pageSpec.getName());
            template.replace("useCase", useCaseSpec);
            template.replace("page", pageSpec);
            template.replace("groupList", pageSpec.getPgroups());
            template.replace("generator", this);
            template.replace("package", useCaseSpec.getPtPackage());

            // write template as string
            return template.getTemplate();

        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }
    
    /**
     * Generate the view for each PageSpec in the presentation section.
     */
    protected void generatePage(UseCaseSpec useCaseSpec,
                                AbstractCodeGenerator genShell,
                                PageSpec pageSpec)
            throws Exception
    {       
        genShell.bumpNumGenerateRequests();

        // get template
        String templateName = getTemplatePrefix();

		TemplateEditor template = new TemplateEditor();
		template.setTemplate(getTemplateDir(), templateName);
        
        // replace template tags
        template.replace("eventName", useCaseSpec.getName());
        template.replace("pageTitle", pageSpec.getName());
        template.replace("useCase", useCaseSpec);
        template.replace("page", pageSpec);
        template.replace("groupList", pageSpec.getPgroups());
        template.replace("allGroupList", pageSpec.getAllPgroups());
        template.replace("customCondFieldList", pageSpec.getCustomConditionFieldList());
        template.replace("abstractCondFieldList", pageSpec.getAllFieldsWithClientCondtiions());
        template.replace("maskedFieldList", pageSpec.getAllMaskedFields());
        template.replace("generator", this);
        template.replace("package", useCaseSpec.getPtPackage());

        // save the generated code to the file system
        String outputDir = getWebOutputDir(useCaseSpec.getPtSubPackage());
        if (isDebug())
            System.out.println("     " + outputDir);
        String target = pageSpec.getId() + getFileExtension();
        File saveFile = new File(outputDir + File.separator + target);
        template.save(saveFile, true);
        
        genShell.bumpNumGenerated();
    }

    /**
     * Invoke the the appropriate render method based on the control type.
     */
    public String renderField(LayoutFieldSpec field)
    {
        String controlCode = "";
        try {
            Method method = this.getClass().getMethod("renderControl",
                    new Class[] { field.getClass() });
            controlCode = (String) method.invoke(this, new Object[] { field });

        } catch (Exception e) {
            e.printStackTrace();
        }

        return controlCode;
    }
    
    /**
     * Returns the code required to render a field's label
     */
    public String renderLabel(LayoutFieldSpec field)
    {
        if (!hasLabel(field))
            return "";
        
		Map<String, Object> additionalValues = new HashMap<String, Object>();
		additionalValues.put("useCase", useCaseSpec);
		return renderControl("FieldLabel", field, additionalValues);
    }
    
    public String renderErrorMessage(LayoutFieldSpec field)
    {
        if (!hasLabel(field))
            return "";
        
		return renderControl("ErrorMessage", field);
    }
    
    /**
     * Returns the code required to render a CurrencyFieldSpec.
     */
    public String renderControl(CurrencyFieldSpec field) { 
		Map<String, Object> additionalValues = new HashMap<String, Object>();
		additionalValues.put("useCase", useCaseSpec);
		return renderControl("Currency", field, additionalValues); 
	}

    /**
     * Returns the code required to render a PercentFieldSpec.
     */
    public String renderControl(PercentFieldSpec field) {
		Map<String, Object> additionalValues = new HashMap<String, Object>();
		additionalValues.put("useCase", useCaseSpec);
		return renderControl("Percent", field, additionalValues);
	}

    /**
     * Returns the code required to render a UnitFieldSpec.
     */
    public String renderControl(UnitFieldSpec field) {
		Map<String, Object> additionalValues = new HashMap<String, Object>();
		additionalValues.put("useCase", useCaseSpec);
		return renderControl("Unit", field, additionalValues);
	}
    
    /**
     * Returns the code required to render a ZipcodeFieldSpec.
     */
    public String renderControl(ZipcodeFieldSpec field) {
		Map<String, Object> additionalValues = new HashMap<String, Object>();
		additionalValues.put("useCase", useCaseSpec);
		return renderControl("Zip", field, additionalValues);
    }

	/**
	 * Returns the code required to render a TextFieldSpec.
	 */
	public String renderControl(TextFieldSpec field)
	{
		Map<String, Object> additionalValues = new HashMap<String, Object>();
		additionalValues.put("useCase", useCaseSpec);
		int size = upSize(field.getMaxLength(), field);
		additionalValues.put("size", String.valueOf(size));

		if (field.getSuggestionBox() == null) {
			return renderControl("Text", field, additionalValues);
		}
		else {
			@SuppressWarnings("unchecked")
			List<TextFieldSpec> suggestionBoxColumns = useCaseSpec.getGroup(field.getSuggestionBox().getListOfSuggestions()).getChildren();
			additionalValues.put("suggestionBoxColumns", suggestionBoxColumns);

			additionalValues.put("doesSuggestionBoxHaveHeader", Boolean.FALSE);
			for (TextFieldSpec suggestionBoxColumn : suggestionBoxColumns) {
				String label = suggestionBoxColumn.getLabel();
				if (label != null && label.trim().length() > 0) {
					additionalValues.put("doesSuggestionBoxHaveHeader", Boolean.TRUE);
					break;
				}
			}

			String actionProperty = field.getMethodId() + "Suggestions";
			additionalValues.put("actionProperty", actionProperty.toString());

			String resultFetchValue = null;
			String fetchValueFullName = field.getSuggestionBox().getFetchValue();
			for (TextFieldSpec suggestionBoxColumn : suggestionBoxColumns) {
				if (suggestionBoxColumn.getName().equals(fetchValueFullName)) {
					resultFetchValue = getFieldLeaf(suggestionBoxColumn);
					break;
				}
			}
			additionalValues.put("resultFetchValue", resultFetchValue);

			return renderControl("AutoComplete", field, additionalValues);
		}
	}

    /**
     * Returns the code required to render a PPlusFileUploadFieldSpec.
     */
    public String renderControl(FileUploadFieldSpec field) {
		return renderControl("FileUpload", field);
    }
    
    /**
     * Returns the code required to render a TextAreaFieldSpec.
     */
    public String renderControl(TextAreaFieldSpec field) 
	{
		Map<String, Object> additionalValues = new HashMap<String, Object>();
		additionalValues.put("useCase", useCaseSpec);
		
		// add rows and columns
		String picSize = field.getPicSize().toString();
		int indexOfdot = picSize.indexOf(".");
		if (indexOfdot != -1) {
			additionalValues.put("rows", picSize.substring(0, indexOfdot));
			additionalValues.put("cols", picSize.substring(indexOfdot+1, picSize.length()));
		}
            
		return renderControl("TextArea", field, additionalValues);
	}

    /**
     * Returns the code required to render a DropdownFieldSpec.
     */
    public String renderControl(DropdownFieldSpec field)
    {
		String templateName = null;
 
		// use different template if the control is multi-select
		if (field.isMultiSelect())
			templateName = "MultiDropdown";
		else
			templateName = "Dropdown";

		Map<String, Object> additionalValues = new HashMap<String, Object>();
		additionalValues.put("useCase", useCaseSpec);
		return renderControl(templateName, field, additionalValues);
	}

    /**
     * Returns the code required to render a DateFieldSpec.
     */
    public String renderControl(DateFieldSpec field) {
		Map<String, Object> additionalValues = new HashMap<String, Object>();
		additionalValues.put("useCase", useCaseSpec);
		return renderControl("Date", field, additionalValues);
	}

    /**
     * Returns the code required to render a ButtonFieldSpec.
     */
    public String renderControl(ButtonFieldSpec field) 
	{
		Map<String, Object> additionalValues = new HashMap<String, Object>();
		additionalValues.put("useCase", useCaseSpec);
		additionalValues.put("onclick", field.getOnclick());
		return renderControl("Button", field, additionalValues);
	}

	/**
	 * Returns the code required to render a ButtonFieldSpec.
	 */
	public String renderControl(SplitButtonSpec splitButton)
	{
		Map<String, Object> additionalValues = new HashMap<String, Object>();
		additionalValues.put("useCase", useCaseSpec);
		additionalValues.put("onclick", splitButton.getOnclick());
		return renderControl("SplitButton", splitButton, additionalValues);
	}

    /**
	 * Returns the code required to render a GraphicImageFieldSpec.
	 */
	public String renderControl(GraphicImageFieldSpec image)
	{
		Map<String, Object> additionalValues = new HashMap<String, Object>();
		additionalValues.put("url", image.getUrl());
		return renderControl("GraphicImage", image, additionalValues);
	}

	/**
     * Returns the code required to render a HelpBoxFieldSpec.
     */
    public String renderControl(HelpBoxFieldSpec field) 
	{
		Map<String, Object> additionalValues = new HashMap<String, Object>();
		return renderControl("HelpBox", field, additionalValues);
	}
    
    /**
     * Returns the code required to render a BookmarkFieldSpec.
     */
    public String renderControl(BookmarkFieldSpec field)
    {
		return renderControl("Bookmark", field);
	}

    /**
     * Returns the code required to render a BlankFieldSpec.
     */
    public String renderControl(BlankFieldSpec field)
    {
		return renderControl("Blank", field);
	}

    /**
     * Returns the code required to render a CheckboxFieldSpec.
     */
    public String renderControl(CheckboxFieldSpec field)
    {
		Map<String, Object> additionalValues = new HashMap<String, Object>();
		additionalValues.put("useCase", useCaseSpec);
		return renderControl("Checkbox", field, additionalValues);
	}

    /**
     * Returns the code required to render a InhibitConfirmSpec.
     */
    public String renderControl(InhibitConfirmSpec field)
    {
		Map<String, Object> additionalValues = new HashMap<String, Object>();
		additionalValues.put("useCase", useCaseSpec);
		return renderControl("Checkbox", field, additionalValues);
	}
    
    /**
     * Returns the code required to render a RadioButtonGroupFieldSpec.
     */
    public String renderControl(RadioButtonGroupFieldSpec field)
    {
		Map<String, Object> additionalValues = new HashMap<String, Object>();
		additionalValues.put("useCase", useCaseSpec);
		return renderControl("Radio", field, additionalValues);
	}
    
    /**
     * Returns the code required to render a LabelFieldSpec.
     */
    public String renderControl(LabelFieldSpec field)
    {
		Map<String, Object> additionalValues = new HashMap<String, Object>();
		additionalValues.put("useCase", useCaseSpec);
		return renderControl("Label", field, additionalValues);
	}

    /**
     * Returns the code required to render a PercentAmountFieldSpec.
     */
    public String renderControl(PercentAmountFieldSpec field)
    {
    	Map<String, Object> additionalValues = new HashMap<String, Object>();
		additionalValues.put("useCase", useCaseSpec);
		return renderControl("PercentCurrency", field, additionalValues);
    }
    
    public String renderControl(HyperlinkFieldSpec field)
	{
		Map<String, Object> additionalValues = new HashMap<String, Object>();
		additionalValues.put("useCase", useCaseSpec);
		return renderControl("Hyperlink", field, additionalValues);
	}
    
	protected String renderControl(String templateId, LayoutFieldSpec field)
	{
		return renderControl(templateId, field, null);
	}

	protected String renderControl(String templateId, LayoutFieldSpec field, Map<String, Object> additionalValues)
	{
		return renderControl(templateId, field, additionalValues, true);
	}

	/**
	 * Generic method used to render a control. 
	 * @param templateId The ID for the control's template.
	 * @param field The field
	 * @param additionalValues any additional values to add to the context.
	 */
	protected String renderControl(String templateId, LayoutFieldSpec field, Map<String, Object> additionalValues, boolean prefix)
	{
        try  {
            String templateName = (prefix ? getTemplatePrefix() : "") + templateId;
			TemplateEditor template = new TemplateEditor();
			template.setTemplate(getTemplateDir(), templateName);
			
            // build velocity context
            buildFieldContext(template, field);

			// Add any additional values to the context.
			if (additionalValues != null) {
				Set<Entry<String,Object>> entries = additionalValues.entrySet();
				for(Iterator<Entry<String, Object>> itt = entries.iterator(); itt.hasNext();) {
					Entry<String,Object> nextEntry = itt.next();
					template.replace(nextEntry.getKey(), nextEntry.getValue());
				}
			}

            // write template as string
			return template.getTemplate();

        } catch (Exception e) {
            e.printStackTrace();
			return "";
        }
    }

    /**
     * Create the Velocity Context for a given field and add common elements.
     */
    protected void buildFieldContext(TemplateEditor template, LayoutFieldSpec field)
    {
        template.replace("field", field);
        template.replace("backingBean", getBackingBeanName());
        template.replace("generator", this);
		template.replace("group", field.getParent());
		
		// If there is a tab index, then set it.
		int tabIndex = field.getTabIndex();
		if (tabIndex > 0)
			template.replace("fieldIndex", Integer.valueOf(tabIndex));

        if (field.getName() != null)  {
            String value = buildFieldValue(field);
            template.replace("value", value);
            
            String id = buildFieldId(field);
            template.replace("id", id);
    
            String fieldLeaf = getFieldLeaf(field);
            template.replace("fieldLeaf", fieldLeaf);
        }
    }
    
    public String buildFieldValue(LayoutFieldSpec field)
    {
        String value = null;
        String qualifiedFieldName = getQualifiedFieldName(field);
        
        if (field.getMapping() != null)
            value = getFieldNameAsId(qualifiedFieldName);
        else
            value = Introspector.decapitalize(qualifiedFieldName);
        
        return value;
    }
    
    /**
     * Calculate the colspan for a given field.
     */
    public int getColSpan(LayoutFieldSpec field)
    {
        int colspan = 1;
        if (field.getColSpan() > 1)
            colspan = (field.getColSpan() * 2) - 1;
        return colspan;
    }

    /**
     * Render the heading for the given group.
     */
    public String renderGroupHeading(PresentationGroupSpec group)
    {        
        // get template
        try {
            String templateName = getTemplatePrefix() + "GroupHeading";
			TemplateEditor template = new TemplateEditor();
			template.setTemplate(getTemplateDir(), templateName);
            
            // replace template tags
            template.replace("useCase", useCaseSpec);
            template.replace("group", group);
            template.replace("generator", this);
            template.replace("groupId", getFieldNameAsId(group.getLabel()));
            template.replace("backingBean", getBackingBeanName());

            // write template as string
			return template.getTemplate();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }
    
    /**
     * Render the view for the given group.
     */
    public String renderGroup(AbstractGroupSpec group)
    {
		PresentationGroupSpec pgroup = (PresentationGroupSpec)group;
		
        // get template
        try {
			String templateName = "Group";
			if (group instanceof TableGroupSpec)
				templateName = getTemplatePrefix() + "Table" + templateName;
			
			TemplateEditor template = new TemplateEditor();
			template.setTemplate(getTemplateDir(), templateName);

            template.replace("useCase", useCaseSpec);
            template.replace("group", group);
            template.replace("generator", this);
            template.replace("backingBean", getBackingBeanName());

            // write template as string
            return template.getTemplate();

        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /**
     * Build a list of fields with custom conditions.
     */
    @SuppressWarnings("unchecked")
	public List<LayoutFieldSpec> getCustomConditionFieldList()
    {
        List<LayoutFieldSpec> customCondFieldList = new ArrayList<LayoutFieldSpec>();
        Iterator<AbstractGroupSpec> groupIter = useCaseSpec.getDataSpec().getGroups().iterator();
        while (groupIter.hasNext()) {
            AbstractGroupSpec spec = groupIter.next();
            Iterator<LayoutFieldSpec> fieldsItt = null;
            if (spec instanceof GroupSpec)
                fieldsItt = ((GroupSpec)spec).getAllFields().iterator();
            else
                fieldsItt = ((ComponentGroupSpec)spec).getAllFields().iterator();

            // loop through fields to find fields with conditions
            while (fieldsItt.hasNext()) {
                LayoutFieldSpec field = fieldsItt.next();
                if (field.hasAbstractFieldConditions())
                    customCondFieldList.add(field);
            }
        }
        return customCondFieldList;
    }

    /**
     * Build a list of conditions evaluated client-side.
     */
    @SuppressWarnings("unchecked")
	public List<AbstractConditionSpec> getClientConditions()
    {
        List<AbstractConditionSpec> clientConditionsList = new ArrayList<AbstractConditionSpec>();
        Iterator<AbstractGroupSpec> groupIter = useCaseSpec.getDataSpec().getGroups().iterator();
        while (groupIter.hasNext()) {
            AbstractGroupSpec spec = groupIter.next();
            Iterator<LayoutFieldSpec> fieldsItt = null;
            if (spec instanceof GroupSpec)
                fieldsItt = ((GroupSpec) spec).getAllFields().iterator();
            else
                fieldsItt = ((ComponentGroupSpec) spec).getAllFields().iterator();

            // loop through fields to find fields with conditions
            while (fieldsItt.hasNext()) {
                LayoutFieldSpec field = fieldsItt.next();
				clientConditionsList.addAll(field.getClientConditions());
            }
        }
        return clientConditionsList;
    }

	/**
	   Accepts a list of fields that have conditions on them and organizes
	   them into a group by tables.
	**/
	public Map<String, List<LayoutFieldSpec>> organizeByTables(List<LayoutFieldSpec> fieldsWithConditions)
	{
		Map<String, List<LayoutFieldSpec>> tableConditions = new HashMap<String, List<LayoutFieldSpec>>();
		for(Iterator<LayoutFieldSpec> itt = fieldsWithConditions.iterator(); itt.hasNext();){
			LayoutFieldSpec field = itt.next();

			// Skip fields not in tables.
			if (field.isInTable() == false)
				continue;

			// Get table name.
            String name = field.getBOListName();

			List<LayoutFieldSpec> tableList = tableConditions.get(name);
			if (tableList == null){
				tableList = new ArrayList<LayoutFieldSpec>();
				tableConditions.put(name, tableList);
			}
			tableList.add(field);
		}
		return tableConditions;
	}

    /**
     * Render the custom condition call for a field.
     */
    public String renderCustomConditionCall(LayoutFieldSpec field)
    {
    	List<LayoutFieldSpec> fields = new ArrayList<>();
    	fields.add(field);
        return renderCustomConditionCall(fields, true); 
    }
    
    /**
     * Render the custom condition call for a field.
     */
    public String renderCustomConditionCall(List<LayoutFieldSpec> fields, boolean includeOnMain)
    {
    	Set<String> generatedFunctions = new HashSet<>();
    	StringBuilder customCondCall = new StringBuilder();
    	for(LayoutFieldSpec field:fields) {
        if (field.hasCustomConditions()) {
            List<Object> custConds = field.getCustomConditions();
            for (int i=0; i<custConds.size(); i++) {
                CustomConditionSpec custCond = (CustomConditionSpec)custConds.get(i);
				if (custCond.isClientCondition()) {
                    if (includeOnMain || custCond.getOnload()) {
                    	String functionCall = custCond.getFunction();
                    	if (!generatedFunctions.contains(functionCall)) {
                            // Add to global set before generating function call
                            generatedFunctions.add(functionCall);
                            if (!includeOnMain)
                            	functionCall = "          " + functionCall;
                            // Generate function call logic
                            customCondCall.append(functionCall);                           
                            if (functionCall.indexOf("(") == -1) {
                                if (includeOnMain && field.isInTable()) {
                                    customCondCall.append("(this)");
                                } else {
                                    customCondCall.append("()");
                                }
                            }
                            customCondCall.append(";\n");
                    	}
                    }
                }
            }
        }
    	}
        return customCondCall.toString();
    }

    /**
     * Render the abstract condition call for a field.
     */
    public String renderAbstractFieldConditionCall(LayoutFieldSpec field)
	{ 
        return renderAbstractFieldConditionCall(field, false); 
    }
    
    public String renderAbstractFieldConditionCall(LayoutFieldSpec field, boolean init)
    {
        if (field.hasAbstractFieldConditions()) {
			// If in table then ....
			if (field.isInTable()) {
				return field.getScopedId() + "_changed(control)";
			}
			else {
				if (field instanceof RadioButtonGroupFieldSpec) {
					if (init)
						return field.getScopedId() +
							"_changed(getCheckedRadioByName(\"" + field.getScopedId() + "\"))";
					else
						return field.getScopedId() + "_changed(obj)";
				}
				else {
					return field.getScopedId() + "_changed()";
				}
			}
        }
        return "";
    }

    /**
     * Render the abstract condition code for a field.
     */
    public String renderAbstractFieldConditionCode(LayoutFieldSpec field)
    {
        // get template
        try {
            String templateName = "AbstractCondition";
			if (field.isInTable())
				templateName = "AbstractTableCondition";

			TemplateEditor template = new TemplateEditor();
			template.setTemplate(getTemplateDir(), templateName);
            
            // replace template tags
            template.replace("useCase", useCaseSpec);
            template.replace("field", field);
            template.replace("generator", this);

            // write template as string
            return template.getTemplate();
        } 
        catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /**
     * Returns the code required to render a AbstractConditionSpec.
     */
    public String renderAbstractCondition(LayoutFieldSpec field, 
                                          AbstractConditionSpec cond)
    {
        try {
            String templateName = "JSFAbstractConditionFieldSpec";
			TemplateEditor template = new TemplateEditor();
			template.setTemplate(getTemplateDir(), templateName);
            
			template.replace("field", field);
			template.replace("cond", cond);
			template.replace("backingBean", getBackingBeanName());
			template.replace("generator", this);
            
            // write template as string
            return template.getTemplate();

        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public boolean isPresentationGroupSpec(AbstractCodeSpec spec)
    {
        if (spec instanceof PresentationGroupSpec)
            return true;
        return false;
    }

	public String getQualifiedBoName(LayoutFieldSpec field)
	{
		String name = getQualifiedFieldName(field);
        if (name != null && name.indexOf('.') >= 0){
			int idx = name.lastIndexOf('.');
			name = name.substring(0, idx);
		}
		return name;
	}
   
    /**
     * Append colon to field label.
     */
    public String getFieldLabel(LayoutFieldSpec field)
    {
        String label = field.getLabel();
        
        if (!(field instanceof ButtonFieldSpec) &&
                !(field instanceof SplitButtonSpec) &&
                !(field instanceof MenuItemSpec) &&
                !(field instanceof BookmarkFieldSpec) &&
                !(field instanceof LabelFieldSpec) &&
                !field.isInTable()) {
            if (label != null && label.trim().length() > 0 && !field.getFlip())
                label = label.trim() + ":";
        }
        
        return label;
    }
    
    /**
     * @return Tooltip associated with the given <code>field</code>.
     *         Each contiguous sequence of white space characters is
     *         changed into a single space character in the returned 
     *         tooltip contents.  Also, markup tags originating from 
     *         the use case are converted to valid html tags, where
     *         applicable.
     */
    public String getFieldTooltip(LayoutFieldSpec field)
    {
    	if (!field.hasTooltip())
    		return null;
    	
		String tooltip = field.getTooltip();
		tooltip = tooltip.replaceAll("\\s+", " ");
		
		tooltip = tooltip.replaceAll("<P", "<p");
		tooltip = tooltip.replaceAll("</P", "</p");
		
		tooltip = tooltip.replaceAll("<UL", "<ul");
		tooltip = tooltip.replaceAll("</UL", "</ul");
		
		tooltip = tooltip.replaceAll("<OL", "<ol");
		tooltip = tooltip.replaceAll("</OL", "</ol");
		
		tooltip = tooltip.replaceAll("<LI", "<li");
		tooltip = tooltip.replaceAll("</LI", "</li");
		
		tooltip = tooltip.replaceAll("<TABLE", "<table");
		tooltip = tooltip.replaceAll("</TABLE", "</table");
		
		tooltip = tooltip.replaceAll("<TR", "<tr");
		tooltip = tooltip.replaceAll("</TR", "</tr");
		
		tooltip = tooltip.replaceAll("<TD", "<td");
		tooltip = tooltip.replaceAll("</TD", "</td");
		
		tooltip = tooltip.replaceAll("<BOLD", "<b");
		tooltip = tooltip.replaceAll("</BOLD", "</b");
		
		tooltip = tooltip.replaceAll("<ITALICS", "<em");
		tooltip = tooltip.replaceAll("</ITALICS", "</em");
		
    	return tooltip;
    }
    
    public int upSize(int len, TextFieldSpec fs)
    {
        // If the size is specified then use that instead
        // of length.
        if (fs.hasVisiblePicSize())
            len = fs.getVisiblePicSize();

        // HTML size:
        // Add 75% to length for large fields.
        if (len > 15)
            return len + 1 + ((int)(len * 0.75));
        // Add 20% to length for small fields.
        else
            return len + 1 + (len/5);
    }
    
    /**
     * Returns whether or not the field displays a label in addition
     * to the control.
     */
    public boolean hasLabel(LayoutFieldSpec field)
    {
        if (field instanceof BookmarkFieldSpec ||
                field instanceof ButtonFieldSpec ||
                field instanceof HelpBoxFieldSpec ||
                field instanceof BlankFieldSpec ||
                field instanceof LabelFieldSpec ||
                field instanceof SplitButtonSpec)
            return false;
        
        return true;
    }

	/**
	 * Utility method accessible from temples to HTML encode a string.
	 */
	public String normalize(String s)
	{
		return TagHelper.normalize(s);
	}

    /**
     * Retrieve a list of groups, which contain fields that require a "total".
     */
	public List<PresentationGroupSpec> getGroupsWithSumTotal(String pageName)
	{
        Set<PresentationGroupSpec> result = new LinkedHashSet<PresentationGroupSpec>();
        try {
        	for (PresentationGroupSpec group : useCaseSpec.getAllPresentationGroups()) {
    			if (!StringUtils.hasText(pageName) || group.getPageName().equals(pageName)) {
    				for (AbstractCodeSpec codeSpec : group.getAllFieldsInLayoutOrder()) {
    					if (codeSpec instanceof LayoutFieldSpec) {
    						LayoutFieldSpec field = (LayoutFieldSpec) codeSpec;
    						if (field.getTotal() == LayoutFieldSpec.SUM)
    							result.add(group);
    					}
				    }
        		}
			}
        } 
        catch(ParseException e) {
            e.printStackTrace();
        }
        
        return new ArrayList<PresentationGroupSpec>(result);
	}

    /**
     * Retrieve a list of fields, which are part of the given group, and require a "total".
     */
	public List<LayoutFieldSpec> getFieldsWithSumTotal(PresentationGroupSpec group)
	{
        List<LayoutFieldSpec> result = new ArrayList<LayoutFieldSpec>();
        try {
			for (AbstractCodeSpec codeSpec : group.getAllFieldsInLayoutOrder()) {
			    if (codeSpec instanceof LayoutFieldSpec) {
			        LayoutFieldSpec field = (LayoutFieldSpec) codeSpec;
			        if (field.getTotal() == LayoutFieldSpec.SUM)
			            result.add(field);
			    }
			}
        } 
        catch(ParseException e) {
            e.printStackTrace();
        }
        
        return result;
	}

    public int getTotalType(LayoutFieldSpec field)
    {
        if (field instanceof CurrencyFieldSpec)
            return 0;
        else if (field instanceof PercentFieldSpec)
            return 1;
        else
            return 3;
    }

	/**
	   Returns true if there is at least one filter condition in this spec.
	**/
	public boolean hasFilterCondition()
	{
		List<LayoutFieldSpec> fields = useCaseSpec.getPresentationSpec().getAllFieldsWithClientCondtiions();
		for(Iterator<LayoutFieldSpec> itt = fields.iterator(); itt.hasNext();) {
			LayoutFieldSpec f = itt.next();
			if (f.hasFilterCondition())
				return true;
		}
		return false;
	}

}
