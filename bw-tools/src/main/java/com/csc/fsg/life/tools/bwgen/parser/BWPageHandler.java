package com.csc.fsg.life.tools.bwgen.parser;

import org.w3c.dom.Element;

import com.csc.fsg.life.tools.bwgen.model.BWPageSpec;
import com.csc.fsg.life.tools.xgen2.model.PageSpec;
import com.csc.fsg.life.tools.xgen2.model.PresentationSpec;
import com.csc.fsg.life.tools.xgen2.parser.PageHandler;
import com.csc.fsg.life.tools.xgen2.parser.ParserHandlerFactory;

/**
 */
public class BWPageHandler
	extends PageHandler
{
	public BWPageHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	protected PageSpec createPageSpec(Element tag, PresentationSpec pspec)
	{
		BWPageSpec page = new BWPageSpec( getRequiredValue(tag, "title") );

		// handle bw specific attributes.
		page.setDelete    ( getOptionalBooleanValue(tag, "delete",    false) );
		page.setTopOfPage ( getOptionalBooleanValue(tag, "topOfPage", false) );
		page.setPageType  ( getOptionalValue(tag,"pageType") );
		
		return page;
	}
}
