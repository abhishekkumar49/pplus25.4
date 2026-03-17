package com.csc.fsg.life.tools.xgen2.parser;

import org.springframework.context.ApplicationContext;
import org.w3c.dom.Element;

import com.csc.fsg.life.tools.xgen2.model.FieldSpec;

/* Modifications: ENH1220P */

public class BWFieldHandler
	extends FieldHandler
{
	public BWFieldHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}
	
	public BWFieldHandler(ParserHandlerFactory factory, ApplicationContext applicationContext)
    {
        super(factory, applicationContext);
    }

    /**
     * For numeric fields, set the flag indicating whether zero values
     * should be displayed as zero, or left blank.
     */
	@Override
    protected void setZeroDisplayAttribute(Element tag, FieldSpec field, int dataType)
    {
		if (dataType == FieldSpec.DATATYPE_CURRENCY || dataType == FieldSpec.DATATYPE_INT)      
            field.setDisplayZeroes(getOptionalBooleanValue(tag, "displayZeroes", true));
        else
        	field.setDisplayZeroes(getOptionalBooleanValue(tag, "displayZeroes", false));
    }
}
