package com.csc.fsg.life.tools.aagen.parser;

import com.csc.fsg.life.tools.xgen2.parser.*;

public class AAParserHandler
	implements ParserHandlerFactory
{
	
	/**
	   Get a project  specific handler for the specified
	   tag's child tag.
	   @param tagName the parent tagname.
	   @param childTagName The child tag to handle.
	**/
	public AbstractTagHandler getHandler(String tagName,
										 String childTagName)
	{
		// Over group developer details.
		if (tagName.equals("group") 
        && 	childTagName.equals("dev.details.g"))
			return new AAGroupDevDetailsHandler(this);
		
		// If we get here, just use the base handler.
		return null;
	}
										 
}
