package com.csc.fsg.life.tools.bwgen.parser;

import org.w3c.dom.Element;

import com.csc.fsg.life.tools.bwgen.model.BWUseCaseSpec;
import com.csc.fsg.life.tools.xgen2.parser.AbstractTagHandler;
import com.csc.fsg.life.tools.xgen2.parser.ParseException;
import com.csc.fsg.life.tools.xgen2.parser.ParserHandlerFactory;

/**
 */
public class BWUseCaseHandler
	extends AbstractTagHandler
{
	public BWUseCaseHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	public void handle(Element tag, Object userData)
		throws ParseException
	{
		BWUseCaseSpec spec = (BWUseCaseSpec)userData;
		
		// handle bw specific attributes.
		spec.setBannerType   ( getOptionalValue(tag, "bannerType") );
		spec.setSearchType   ( getOptionalValue(tag, "searchType") );
		spec.setResetSearch  ( getOptionalBooleanValue(tag, "resetSearch", false) );
		spec.setIndexDetailPage ( getOptionalBooleanValue(tag, "indexDetailPage", false) );
		spec.setNoOfTabRow   ( getOptionalValue(tag,"noOfTabRow") );
		spec.setMenu   ( getOptionalValue(tag,"menu") );
	}
}
