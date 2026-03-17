package com.csc.fsg.life.tools.bwgen.parser;

import org.springframework.context.ApplicationContext;

import com.csc.fsg.life.tools.xgen2.parser.AbstractTagHandler;
import com.csc.fsg.life.tools.xgen2.parser.BWFieldHandler;
import com.csc.fsg.life.tools.xgen2.parser.ParserHandlerFactory;
import com.csc.fsg.life.tools.xgen2.parser.UseCaseHandler;

/* Modifications: ENH1220P */

public class BWParserHandler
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
            return new BWPageHandler(this);
        
        // Extra attribute on root usecase element.
        if (tagName.equals("bwusecase")
        &&  childTagName == null)
            return new BWUseCaseHandler(this);
			
        // Extra attribute on specification usecase element.
        if (tagName.equals("bwusecase")
        &&  childTagName.equals("specification"))
            return new BWSpecificationHandler(this);
		
        // Over group developer details.
        if (tagName.equals("group")
        &&  childTagName.equals("dev.details.g"))
            return new BWGroupDevDetailsHandler(this);
		
        // Override field handler
        if (tagName.equals("group")
        &&  childTagName.equals("field"))
            return new BWFieldHandler(this);
        
        if ("usecase".equals(tagName) && childTagName == null)
			return new UseCaseHandler(this, applicationContext);

		if ("field".equals(childTagName))
			return new BWFieldHandler(this, applicationContext);
        
        // If we get here, just use the base handler.
        return null;
    }									 
}
