package com.csc.fsg.life.tools.bwgen.parser;

import org.w3c.dom.Element;

import com.csc.fsg.life.tools.bwgen.model.BWUseCaseSpec;
import com.csc.fsg.life.tools.xgen2.parser.AbstractTagHandler;
import com.csc.fsg.life.tools.xgen2.parser.ParseException;
import com.csc.fsg.life.tools.xgen2.parser.ParserHandlerFactory;
import com.csc.fsg.life.tools.xgen2.parser.TagHandler;

/**
 */
public class BWTrxHistoryHandler
	extends AbstractTagHandler
	implements TagHandler
{

	public BWTrxHistoryHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	public void handle(Element tag, Object userData)
		throws ParseException 
    {	
        BWUseCaseSpec useCase = (BWUseCaseSpec)userData;
        
        // process Trx History Reversable Attribute
        useCase.setTrxHistoryReversable(getBooleanValue(tag,"reversable", false));
	}
}
