package com.csc.fsg.life.tools.pplusgen.parser;

import org.springframework.context.ApplicationContext;

import com.csc.fsg.life.tools.xgen2.parser.AbstractTagHandler;
import com.csc.fsg.life.tools.xgen2.parser.PPlusFieldHandler;
import com.csc.fsg.life.tools.xgen2.parser.ParserHandlerFactory;

/* Modifications: ENH1220P */

public class PPlusParserHandler
    implements ParserHandlerFactory
{	
	
	private ApplicationContext applicationContext = null;

	public void setApplicationContext(ApplicationContext applicationContext)
	{
		this.applicationContext = applicationContext;
	}
	
    /**
       Get a project  specific handler for the specified
       tag's child tag.
       @param tagName the parent tagname.
       @param childTagName The child tag to handle.
    **/
    public AbstractTagHandler getHandler(String tagName,
                                         String childTagName)
    {
        // Override page handler
        if (tagName.equals("pages")
        &&  childTagName.equals("page"))
            return new PPlusPageHandler(this);
        
        // Extra attribute on root usecase element.
        if (tagName.equals("pplususecase") &&  childTagName == null)
        	return new PPlusUseCaseHandler(this, applicationContext);
			
        // Extra attribute on specification usecase element.
        if (tagName.equals("pplususecase")
        &&  childTagName.equals("specification"))
            return new PPlusSpecificationHandler(this);
		
        // Over group developer details.
        if (tagName.equals("group")
        &&  childTagName.equals("dev.details.g"))
            return new PPlusGroupDevDetailsHandler(this);
		
        // Override field handler
        if (tagName.equals("group") &&  childTagName.equals("field"))
        	return new PPlusFieldHandler(this, applicationContext);
        
		if ("field".equals(childTagName))
			return new PPlusFieldHandler(this, applicationContext);
        
        // If we get here, just use the base handler.
        return null;
    }									 
}
